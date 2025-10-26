package com.mpt.journal.service;

import com.mpt.journal.model.ClientModel;
import java.util.List;
import java.util.Optional;

public interface ClientService {
    List<ClientModel> findAllClients();
    Optional<ClientModel> findClientById(Long id);
    ClientModel createClient(ClientModel client);
    ClientModel updateClient(ClientModel client);
    Void deleteClient(Long id);
}