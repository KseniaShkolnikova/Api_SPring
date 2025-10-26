package com.mpt.journal.service;

import com.mpt.journal.model.SubscriptionModel;
import com.mpt.journal.repository.SubscriptionRepository;
import com.mpt.journal.service.SubscriptionService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class SubscriptionServiceImpl implements SubscriptionService {

    private static final Logger logger = LoggerFactory.getLogger(SubscriptionServiceImpl.class);

    @Autowired
    private SubscriptionRepository subscriptionRepository;

    @Override
    public List<SubscriptionModel> findAllSubscriptions() {
        logger.info("Получение всех абонементов");
        return subscriptionRepository.findAll();
    }

    @Override
    public Optional<SubscriptionModel> findSubscriptionById(Long id) {
        logger.info("Получение абонемента по ID: {}", id);
        return subscriptionRepository.findById(id);
    }

    @Override
    public SubscriptionModel createSubscription(SubscriptionModel subscription) {
        logger.info("Создание абонемента: {}", subscription.getName());
        return subscriptionRepository.save(subscription);
    }

    @Override
    public SubscriptionModel updateSubscription(SubscriptionModel subscription) {
        logger.info("Обновление абонемента с ID: {}", subscription.getId());
        if (subscriptionRepository.existsById(subscription.getId())) {
            return subscriptionRepository.save(subscription);
        }
        return null;
    }

    @Override
    public Void deleteSubscription(Long id) {
        logger.info("Удаление абонемента с ID: {}", id);
        if (subscriptionRepository.existsById(id)) {
            subscriptionRepository.deleteById(id);
        }
        return null;
    }
}