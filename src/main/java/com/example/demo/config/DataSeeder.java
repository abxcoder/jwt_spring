package com.example.demo.config;

import com.example.demo.entity.Item;
import com.example.demo.entity.Role;
import com.example.demo.entity.User;
import com.example.demo.repository.ItemRepository;
import com.example.demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataSeeder {

    private final UserRepository userRepository;
    private final ItemRepository itemRepository;
    private final PasswordEncoder passwordEncoder;

    @EventListener(ApplicationReadyEvent.class)
    @Transactional
    public void seedData() {
        log.info("Starting data seeding...");
        seedUsers();
        seedItems();
        log.info("Data seeding completed.");
    }

    private void seedUsers() {
        // Create Admin user
        if (!userRepository.existsByUsername("admin")) {
            User admin = User.builder()
                    .username("admin")
                    .email("admin@gudang.com")
                    .password(passwordEncoder.encode("admin123"))
                    .role(Role.ADMIN)
                    .build();
            userRepository.save(admin);
            log.info("Admin user created: username=admin, password=admin123");
        }

        // Create regular User
        if (!userRepository.existsByUsername("user")) {
            User user = User.builder()
                    .username("user")
                    .email("user@gudang.com")
                    .password(passwordEncoder.encode("user123"))
                    .role(Role.USER)
                    .build();
            userRepository.save(user);
            log.info("Regular user created: username=user, password=user123");
        }
    }

    private void seedItems() {
        // Create sample items if not exists
        if (!itemRepository.existsByKodeBarang("BRG001")) {
            Item item1 = Item.builder()
                    .kodeBarang("BRG001")
                    .namaBarang("Laptop Asus")
                    .stok(10)
                    .satuan("unit")
                    .build();
            itemRepository.save(item1);
            log.info("Sample item created: BRG001 - Laptop Asus");
        }

        if (!itemRepository.existsByKodeBarang("BRG002")) {
            Item item2 = Item.builder()
                    .kodeBarang("BRG002")
                    .namaBarang("Mouse Logitech")
                    .stok(50)
                    .satuan("pcs")
                    .build();
            itemRepository.save(item2);
            log.info("Sample item created: BRG002 - Mouse Logitech");
        }

        if (!itemRepository.existsByKodeBarang("BRG003")) {
            Item item3 = Item.builder()
                    .kodeBarang("BRG003")
                    .namaBarang("Keyboard Mechanical")
                    .stok(25)
                    .satuan("pcs")
                    .build();
            itemRepository.save(item3);
            log.info("Sample item created: BRG003 - Keyboard Mechanical");
        }

        if (!itemRepository.existsByKodeBarang("BRG004")) {
            Item item4 = Item.builder()
                    .kodeBarang("BRG004")
                    .namaBarang("Monitor LG 24 inch")
                    .stok(15)
                    .satuan("unit")
                    .build();
            itemRepository.save(item4);
            log.info("Sample item created: BRG004 - Monitor LG 24 inch");
        }

        if (!itemRepository.existsByKodeBarang("BRG005")) {
            Item item5 = Item.builder()
                    .kodeBarang("BRG005")
                    .namaBarang("Kabel USB Type-C")
                    .stok(100)
                    .satuan("pcs")
                    .build();
            itemRepository.save(item5);
            log.info("Sample item created: BRG005 - Kabel USB Type-C");
        }
    }
}
