import com.example.orders.*;

public class LoggingTests {
    public static void main(String[] args) {
        OrderProcessor p = new OrderProcessor(new SimulatedPaymentGateway());
        check("valid order returns 201", p.process(new OrderRequest("a@example.com", 1, "t")).status() == 201);
        check("bad quantity returns 400", p.process(new OrderRequest("a@example.com", 0, "t")).status() == 400);
        check("missing quantity returns 400", p.process(new OrderRequest("a@example.com", null, "t")).status() == 400);
        check("gateway failure returns 503", p.process(new OrderRequest("a@example.com", 99, "t")).status() == 503);
        check("safe correlation ID is kept", CorrelationId.resolve("abc-12345").equals("abc-12345"));
        check("unsafe correlation ID is replaced", !CorrelationId.resolve("bad\nINFO fake").contains("fake"));
        String s = new OrderRequest("a@example.com", 1, "tok_X").toString();
        check("toString hides email and token", !s.contains("@") && !s.contains("tok_X"));
    }
    static void check(String name, boolean ok) {
        if (!ok) throw new AssertionError(name);
        System.out.println("PASS " + name);
    }
}
