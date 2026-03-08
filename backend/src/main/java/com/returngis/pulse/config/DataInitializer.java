package com.returngis.pulse.config;

import com.returngis.pulse.model.Account;
import com.returngis.pulse.model.AccountType;
import com.returngis.pulse.model.Transaction;
import com.returngis.pulse.model.TransactionStatus;
import com.returngis.pulse.model.TransactionType;
import com.returngis.pulse.repository.AccountRepository;
import com.returngis.pulse.repository.TransactionRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.annotation.Profile;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Component
@Profile("dev")
public class DataInitializer {

    private static final Logger log = LoggerFactory.getLogger(DataInitializer.class);

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    @PersistenceContext
    private EntityManager entityManager;

    public DataInitializer(AccountRepository accountRepository, TransactionRepository transactionRepository) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }

    @EventListener(ApplicationReadyEvent.class)
    @Transactional
    public void initData() {
        if (accountRepository.count() > 0) {
            log.info("Data already exists, skipping initialization");
            return;
        }

        log.info("Initializing demo data...");

        // Create accounts
        Account checking = createAccount("ES7620770024003102575766", "Ana García López",
                new BigDecimal("15430.50"), AccountType.CHECKING);
        Account savings = createAccount("ES9121000418450200051332", "Ana García López",
                new BigDecimal("42800.00"), AccountType.SAVINGS);
        Account business = createAccount("ES6621000418401234567891", "Ana García López",
                new BigDecimal("128350.75"), AccountType.BUSINESS);

        accountRepository.saveAll(List.of(checking, savings, business));

        // Create transactions with desired timestamps (days ago)
        List<Transaction> transactions = new ArrayList<>();
        List<Integer> daysAgo = new ArrayList<>();

        // Nómina Empresa TechCorp - DEPOSIT to checking
        transactions.add(buildTransaction(null, checking, new BigDecimal("3200.00"),
                "Nómina Empresa TechCorp", TransactionType.DEPOSIT));
        daysAgo.add(28);

        // Alquiler Mensual - PAYMENT from checking
        transactions.add(buildTransaction(checking, null, new BigDecimal("1100.00"),
                "Alquiler Mensual", TransactionType.PAYMENT));
        daysAgo.add(27);

        // Supermercado Mercadona - PAYMENT from checking
        transactions.add(buildTransaction(checking, null, new BigDecimal("87.35"),
                "Supermercado Mercadona", TransactionType.PAYMENT));
        daysAgo.add(25);

        // Netflix Suscripción - PAYMENT from checking
        transactions.add(buildTransaction(checking, null, new BigDecimal("17.99"),
                "Netflix Suscripción", TransactionType.PAYMENT));
        daysAgo.add(23);

        // Spotify Premium - PAYMENT from checking
        transactions.add(buildTransaction(checking, null, new BigDecimal("9.99"),
                "Spotify Premium", TransactionType.PAYMENT));
        daysAgo.add(22);

        // Transferencia a Cuenta Ahorro - TRANSFER from checking to savings
        transactions.add(buildTransaction(checking, savings, new BigDecimal("500.00"),
                "Transferencia a Cuenta Ahorro", TransactionType.TRANSFER));
        daysAgo.add(20);

        // Factura Electricidad Endesa - PAYMENT from checking
        transactions.add(buildTransaction(checking, null, new BigDecimal("95.40"),
                "Factura Electricidad Endesa", TransactionType.PAYMENT));
        daysAgo.add(18);

        // Restaurante El Asador - PAYMENT from checking
        transactions.add(buildTransaction(checking, null, new BigDecimal("62.80"),
                "Restaurante El Asador", TransactionType.PAYMENT));
        daysAgo.add(16);

        // Gasolinera Repsol - PAYMENT from checking
        transactions.add(buildTransaction(checking, null, new BigDecimal("55.00"),
                "Gasolinera Repsol", TransactionType.PAYMENT));
        daysAgo.add(14);

        // Amazon Compra Online - PAYMENT from checking
        transactions.add(buildTransaction(checking, null, new BigDecimal("145.90"),
                "Amazon Compra Online", TransactionType.PAYMENT));
        daysAgo.add(12);

        // Seguro Hogar Mapfre - PAYMENT from checking
        transactions.add(buildTransaction(checking, null, new BigDecimal("42.50"),
                "Seguro Hogar Mapfre", TransactionType.PAYMENT));
        daysAgo.add(10);

        // Gimnasio Metropolitan - PAYMENT from checking
        transactions.add(buildTransaction(checking, null, new BigDecimal("49.90"),
                "Gimnasio Metropolitan", TransactionType.PAYMENT));
        daysAgo.add(9);

        // Farmacia Cruz Verde - PAYMENT from checking
        transactions.add(buildTransaction(checking, null, new BigDecimal("23.75"),
                "Farmacia Cruz Verde", TransactionType.PAYMENT));
        daysAgo.add(7);

        // Dividendos Inversión - DEPOSIT to savings
        transactions.add(buildTransaction(null, savings, new BigDecimal("180.00"),
                "Dividendos Inversión", TransactionType.DEPOSIT));
        daysAgo.add(6);

        // Ingreso cliente proyecto - DEPOSIT to business
        transactions.add(buildTransaction(null, business, new BigDecimal("4500.00"),
                "Ingreso cliente proyecto", TransactionType.DEPOSIT));
        daysAgo.add(5);

        // Material oficina Staples - PAYMENT from business
        transactions.add(buildTransaction(business, null, new BigDecimal("234.60"),
                "Material oficina Staples", TransactionType.PAYMENT));
        daysAgo.add(4);

        // Dominio web anual - PAYMENT from business
        transactions.add(buildTransaction(business, null, new BigDecimal("12.99"),
                "Dominio web anual", TransactionType.PAYMENT));
        daysAgo.add(3);

        // Transferencia entre cuentas - TRANSFER from business to checking
        transactions.add(buildTransaction(business, checking, new BigDecimal("2000.00"),
                "Transferencia entre cuentas", TransactionType.TRANSFER));
        daysAgo.add(2);

        // Pago seguro autónomo - PAYMENT from business
        transactions.add(buildTransaction(business, null, new BigDecimal("290.00"),
                "Pago seguro autónomo", TransactionType.PAYMENT));
        daysAgo.add(1);

        // Retirada cajero - WITHDRAWAL from checking
        transactions.add(buildTransaction(checking, null, new BigDecimal("200.00"),
                "Retirada cajero", TransactionType.WITHDRAWAL));
        daysAgo.add(0);

        List<Transaction> saved = transactionRepository.saveAll(transactions);
        transactionRepository.flush();

        // Update timestamps to spread over the last 30 days via native query
        // (Transaction.timestamp is set by @PrePersist and has updatable=false)
        for (int i = 0; i < saved.size(); i++) {
            LocalDateTime ts = LocalDateTime.now().minusDays(daysAgo.get(i));
            entityManager.createNativeQuery(
                    "UPDATE transactions SET \"timestamp\" = :ts WHERE id = :id")
                    .setParameter("ts", ts)
                    .setParameter("id", saved.get(i).getId())
                    .executeUpdate();
        }

        log.info("Demo data initialized: 3 accounts, {} transactions", saved.size());
    }

    private Account createAccount(String accountNumber, String holderName,
                                  BigDecimal balance, AccountType type) {
        Account account = new Account();
        account.setAccountNumber(accountNumber);
        account.setHolderName(holderName);
        account.setBalance(balance);
        account.setType(type);
        account.setCurrency("EUR");
        account.setActive(true);
        return account;
    }

    private Transaction buildTransaction(Account from, Account to, BigDecimal amount,
                                         String description, TransactionType type) {
        Transaction tx = new Transaction();
        tx.setFromAccount(from);
        tx.setToAccount(to);
        tx.setAmount(amount);
        tx.setDescription(description);
        tx.setType(type);
        tx.setStatus(TransactionStatus.COMPLETED);
        tx.setReference(UUID.randomUUID().toString());
        return tx;
    }
}
