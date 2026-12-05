import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class PriceAggregator {

    private final List<PriceSupplier> suppliers;

    public PriceAggregator(List<PriceSupplier> suppliers) {
        this.suppliers = suppliers;
    }

    public List<Quote> fetchSequentially(String product) {
        List<Quote> quotes = new ArrayList<>();
        for (PriceSupplier supplier : suppliers) {
            try {
                quotes.add(Quote.ok(supplier.name(), supplier.fetchPrice(product)));
            } catch (Exception e) {
                quotes.add(Quote.failed(supplier.name(), e.getMessage()));
            }
        }
        return quotes;
    }

    public List<Quote> fetchWithExecutor(String product) throws InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(suppliers.size());
        try {
            List<Callable<Quote>> tasks = new ArrayList<>();
            for (PriceSupplier supplier : suppliers) {
                tasks.add(() -> Quote.ok(supplier.name(), supplier.fetchPrice(product)));
            }
            List<Future<Quote>> futures = executor.invokeAll(tasks);

            List<Quote> quotes = new ArrayList<>();
            for (int i = 0; i < futures.size(); i++) {
                try {
                    quotes.add(futures.get(i).get());
                } catch (ExecutionException e) {
                    quotes.add(Quote.failed(suppliers.get(i).name(), e.getCause().getMessage()));
                }
            }
            return quotes;
        } finally {
            executor.shutdown();
        }
    }

    public List<Quote> fetchWithCompletableFuture(String product) {
        ExecutorService executor = Executors.newFixedThreadPool(suppliers.size());
        try {
            List<CompletableFuture<Quote>> futures = suppliers.stream()
                    .map(supplier -> CompletableFuture
                            .supplyAsync(() -> fetchQuote(supplier, product), executor)
                            .exceptionally(error -> Quote.failed(supplier.name(), rootMessage(error))))
                    .toList();

            CompletableFuture.allOf(futures.toArray(new CompletableFuture[0])).join();

            return futures.stream()
                    .map(CompletableFuture::join)
                    .toList();
        } finally {
            executor.shutdown();
        }
    }

    private static Quote fetchQuote(PriceSupplier supplier, String product) {
        try {
            return Quote.ok(supplier.name(), supplier.fetchPrice(product));
        } catch (Exception e) {
            throw new CompletionException(e);
        }
    }

    private static String rootMessage(Throwable error) {
        Throwable cause = error;
        while (cause.getCause() != null) {
            cause = cause.getCause();
        }
        return cause.getMessage();
    }
}
