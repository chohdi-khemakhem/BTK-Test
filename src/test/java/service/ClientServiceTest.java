package service;


import com.btk.clientapi.entity.Client;
import com.btk.clientapi.exception.ClientNotFoundException;
import com.btk.clientapi.exception.DuplicateEmailException;
import com.btk.clientapi.repository.ClientRepository;
import com.btk.clientapi.service.ClientService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ClientServiceTest {

    private final ClientRepository clientRepository = Mockito.mock(ClientRepository.class);
    private final ClientService clientService = new ClientService(clientRepository);

    @Test
    void shouldReturnClientById() {
        Client client = new Client(1L, "Test", "User", "test@mail.com");

        when(clientRepository.findById(1L)).thenReturn(Optional.of(client));

        Client result = clientService.getClientById(1L);

        assertEquals("Test", result.getNom());
    }

    @Test
    void shouldThrowExceptionWhenClientNotFound() {
        when(clientRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ClientNotFoundException.class, () -> {
            clientService.getClientById(1L);
        });
    }

    @Test
    void shouldCreateClient() {
        Client client = new Client(null, "Test", "User", "test@mail.com");

        when(clientRepository.existsByEmail(client.getEmail())).thenReturn(false);
        when(clientRepository.save(client)).thenReturn(new Client(1L, "Test", "User", "test@mail.com"));

        Client result = clientService.createClient(client);

        assertNotNull(result.getId());
    }

    @Test
    void shouldThrowExceptionWhenEmailExists() {
        Client client = new Client(null, "Test", "User", "test@mail.com");

        when(clientRepository.existsByEmail(client.getEmail())).thenReturn(true);

        assertThrows(DuplicateEmailException.class, () -> {
            clientService.createClient(client);
        });
    }
}