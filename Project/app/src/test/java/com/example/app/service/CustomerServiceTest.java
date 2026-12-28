package com.example.app.service;

import com.example.app.dto.CustomerRequest;
import com.example.app.dto.CustomerResponse;
import com.example.app.model.Customer;
import com.example.app.repository.CustomerRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CustomerServiceTest {

    private static final String DEFAULT_ADDRESS = "123 Main St";

    @Mock
    private CustomerRepository customerRepository;

    @InjectMocks
    private CustomerService customerService;

    @Captor
    private ArgumentCaptor<Customer> customerCaptor;

    private CustomerRequest validRequest;

    @BeforeAll
    static void initAll() {
        // Runs once before any test in this class
    }

    @BeforeEach
    void setUp() {
        validRequest = new CustomerRequest("Alice", "9876543210", DEFAULT_ADDRESS);
    }

    @AfterEach
    void tearDown() {
        validRequest = null;
    }

    @Test
    @DisplayName("createCustomer saves customer and returns response when phone is unique")
    void createCustomer_whenPhoneIsUnique_savesAndReturnsResponse() {
        when(customerRepository.existsByPhoneNumber(validRequest.phoneNumber())).thenReturn(false);
        when(customerRepository.save(any(Customer.class)))
            .thenAnswer(invocation -> invocation.getArgument(0));

        CustomerResponse response = customerService.createCustomer(validRequest);

        assertNotNull(response);
        assertEquals("Alice", response.name());
        assertEquals("9876543210", response.phoneNumber());

        verify(customerRepository).save(customerCaptor.capture());
        Customer captured = customerCaptor.getValue();
        assertEquals(DEFAULT_ADDRESS, captured.getAddress());
    }

    @Test
    @DisplayName("createCustomer throws IllegalArgumentException when phone already exists")
    void createCustomer_whenPhoneExists_throwsException() {
        when(customerRepository.existsByPhoneNumber(validRequest.phoneNumber())).thenReturn(true);

        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> customerService.createCustomer(validRequest)
        );

        assertEquals("Phone number already registered", exception.getMessage());
        verify(customerRepository, never()).save(any(Customer.class));
    }

    @ParameterizedTest(name = "Create customer {0} with phone {1}")
    @CsvSource({
        "Bob, 1112223333, 45 Oak Ave",
        "Charlie, 4445556666, 78 Pine Rd"
    })
    void createCustomer_withMultipleValidInputs_succeeds(String name, String phone, String address) {
        CustomerRequest request = new CustomerRequest(name, phone, address);
        when(customerRepository.existsByPhoneNumber(phone)).thenReturn(false);
        when(customerRepository.save(any(Customer.class)))
            .thenAnswer(invocation -> invocation.getArgument(0));

        CustomerResponse response = customerService.createCustomer(request);

        assertEquals(name, response.name());
        assertEquals(phone, response.phoneNumber());
        verify(customerRepository).existsByPhoneNumber(phone);
    }
}
