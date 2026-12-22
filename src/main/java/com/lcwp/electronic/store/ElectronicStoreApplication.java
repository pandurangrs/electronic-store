package com.lcwp.electronic.store;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.PropertySource;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.lcwp.electronic.store.user.entity.Role;
import com.lcwp.electronic.store.user.repository.RoleRepository;

import lombok.extern.slf4j.Slf4j;

@SpringBootApplication
@Slf4j
@EnableJpaAuditing
@PropertySource(value = "classpath:profiles/${spring.profiles.active}/application.properties")
public class ElectronicStoreApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(ElectronicStoreApplication.class, args);

		log.info("Application started successfully...");

	}

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Autowired
	private RoleRepository roleRepository;

	@Override
	public void run(String... args) throws Exception {
		// TODO Auto-generated method stub
//		System.out.println("Password for 'Pandurang@123' is: " + passwordEncoder.encode("Pandurang@123"));

//		RoleRepository

		List<Role> roles = roleRepository.findAll();

		if (roles.isEmpty()) {
			Role roleAdmin = Role.builder().roleName("ROLE_ADMIN").build();
			Role roleNormal = Role.builder().roleName("ROLE_NORMAL").build();
			roleRepository.save(roleAdmin);
			roleRepository.save(roleNormal);
		}

	}

}
