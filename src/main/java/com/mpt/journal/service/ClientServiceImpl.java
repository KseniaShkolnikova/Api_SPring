package com.mpt.journal.service.impl;

import com.mpt.journal.model.ClientModel;
import com.mpt.journal.repository.ClientRepository;
import com.mpt.journal.service.ClientService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ClientServiceImpl implements ClientService {

    private static final Logger logger = LoggerFactory.getLogger(ClientServiceImpl.class);

    @Autowired
    private ClientRepository clientRepository;

    @Override
    public List<ClientModel> findAllClients() {
        logger.info("Получение всех клиентов");
        return clientRepository.findAll();
    }

    @Override
    public Optional<ClientModel> findClientById(Long id) {
        logger.info("Получение клиента по ID: {}", id);
        return clientRepository.findById(id);
    }

    @Override
    public ClientModel createClient(ClientModel client) {
        logger.info("Создание клиента: {}", client.getName());
        return clientRepository.save(client);
    }

    @Override
    public ClientModel updateClient(ClientModel client) {
        logger.info("Обновление клиента с ID: {}", client.getId());
        if (clientRepository.existsById(client.getId())) {
            return clientRepository.save(client);
        }
        return null;
    }

    @Override
    public Void deleteClient(Long id) {
        logger.info("Удаление клиента с ID: {}", id);
        if (clientRepository.existsById(id)) {
            clientRepository.deleteById(id);
        }
        return null;
    }
}