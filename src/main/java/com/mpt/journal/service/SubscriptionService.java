package com.mpt.journal.service;

import com.mpt.journal.model.SubscriptionModel;
import java.util.List;
import java.util.Optional;

public interface SubscriptionService {
    List<SubscriptionModel> findAllSubscriptions();
    Optional<SubscriptionModel> findSubscriptionById(Long id);
    SubscriptionModel createSubscription(SubscriptionModel subscription);
    SubscriptionModel updateSubscription(SubscriptionModel subscription);
    Void deleteSubscription(Long id);
}