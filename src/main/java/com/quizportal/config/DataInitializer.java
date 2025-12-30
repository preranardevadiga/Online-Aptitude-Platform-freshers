package com.quizportal.config;

import com.quizportal.model.Category;
import com.quizportal.model.Role;
import com.quizportal.model.User;
import com.quizportal.repository.CategoryRepository;
import com.quizportal.repository.RoleRepository;
import com.quizportal.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import java.util.HashSet;
import java.util.Set;

@Component
public class DataInitializer implements CommandLineRunner {
    
    @Autowired
    private RoleRepository roleRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private CategoryRepository categoryRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private com.quizportal.service.QuestionSeedService questionSeedService;
    
    @Override
    public void run(String... args) throws Exception {
        // Create roles if they don't exist
        if (roleRepository.count() == 0) {
            Role userRole = new Role();
            userRole.setName(Role.RoleName.ROLE_USER);
            roleRepository.save(userRole);
            
            Role adminRole = new Role();
            adminRole.setName(Role.RoleName.ROLE_ADMIN);
            roleRepository.save(adminRole);
            
            System.out.println("Roles created successfully");
        }
        
        // Create default admin user if doesn't exist
        if (!userRepository.existsByUsername("admin")) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setEmail("admin@quiz.com");
            admin.setFullName("Admin User");
            
            Set<Role> roles = new HashSet<>();
            Role adminRole = roleRepository.findByName(Role.RoleName.ROLE_ADMIN)
                .orElseThrow(() -> new RuntimeException("Admin role not found"));
            roles.add(adminRole);
            admin.setRoles(roles);
            
            userRepository.save(admin);
            System.out.println("Default admin created - Username: admin, Password: admin123");
        }
        
        // Create default categories if they don't exist
        if (categoryRepository.count() == 0) {
            createCategory("Quantitative Aptitude", "Test your numerical and mathematical skills", "🔢", 1);
            createCategory("Logical Reasoning", "Enhance your logical thinking and problem-solving abilities", "🧩", 2);
            createCategory("Verbal Ability", "Improve your language and communication skills", "📝", 3);
            createCategory("Data Interpretation", "Analyze and interpret data effectively", "📊", 4);
            createCategory("Puzzles", "Challenge yourself with brain teasers and puzzles", "🎯", 5);
            createCategory("Number Series", "Master patterns and sequences in numbers", "🔢", 6);
            
            System.out.println("Default categories created successfully");
        }
        
        // Seed questions for all categories
        questionSeedService.seedQuestionsIfNeeded();
    }
    
    private void createCategory(String name, String description, String icon, int displayOrder) {
        Category category = new Category();
        category.setName(name);
        category.setDescription(description);
        category.setIcon(icon);
        category.setDisplayOrder(displayOrder);
        category.setActive(true);
        categoryRepository.save(category);
    }
}
