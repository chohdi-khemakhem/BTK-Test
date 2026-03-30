package com.btk.clientapi.service;

import com.btk.clientapi.entity.Client;
import com.btk.clientapi.exception.ClientNotFoundException;
import com.btk.clientapi.exception.DuplicateEmailException;
import com.btk.clientapi.repository.ClientRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClientService {

    private final ClientRepository clientRepository;

    public ClientService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    public List<Client> getAllClients() {
        return clientRepository.findAll();
    }

    public Client getClientById(Long id) {
        return clientRepository.findById(id)
                .orElseThrow(() -> new ClientNotFoundException("Client avec l'id " + id + " introuvable"));
    }

    public Client createClient(Client client) {
        if (clientRepository.existsByEmail(client.getEmail())) {
            throw new DuplicateEmailException("Un client avec cet email existe déjà");
        }
        return clientRepository.save(client);
    }
}