package ma.ensaf.data;

import java.util.Set;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import ma.ensaf.model.Role;
import ma.ensaf.model.User;
import ma.ensaf.repository.RoleRepository;
import ma.ensaf.repository.UserRepository;


public class DataInit {

    private final RoleRepository roleRepository;

    DataInit(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

	@Bean
    CommandLineRunner init(RoleRepository roleRepo, UserRepository userRepo, PasswordEncoder encoder) {
		return args -> {
			Role roleUser = new Role();
			roleUser.setName("USER");
			Role roleAdmin = new Role();
			roleAdmin.setName("ADMIN");
			roleRepo.save(roleUser);
			roleRepo.save(roleAdmin);
			
			User user = new User();
			user.setUsername("user");
			user.setPassword(encoder.encode("user"));
			user.setRoles(Set.of(roleUser));
			
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(encoder.encode("admin123"));
            admin.setRoles(Set.of(roleAdmin));

            userRepo.save(user);
            userRepo.save(admin);
		};
	}
}
