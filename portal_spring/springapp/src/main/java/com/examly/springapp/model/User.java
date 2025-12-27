
// package com.examly.springapp.model;

// import jakarta.persistence.*;

// @Entity
// public class User {

//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long id;

//     private String username;
//     private String fullName;
//     private String email;
//     private String role;

//     public User() {}

//     // getters & setters
//     public Long getId() { return id; }
//     public void setId(Long id) { this.id = id; }

//     public String getUsername() { return username; }
//     public void setUsername(String username) { this.username = username; }

//     public String getFullName() { return fullName; }
//     public void setFullName(String fullName) { this.fullName = fullName; }

//     public String getEmail() { return email; }
//     public void setEmail(String email) { this.email = email; }

//     public String getRole() { return role; }
//     public void setRole(String role) { this.role = role; }
// }


// package com.examly.springapp.model;

// import java.util.List;

// import jakarta.persistence.Entity;
// import jakarta.persistence.GeneratedValue;
// import jakarta.persistence.GenerationType;
// import jakarta.persistence.Id;
// import jakarta.persistence.OneToMany;

// @Entity
// public class User {

//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long userId;

//     private String username;
//     private String email;
//     private String role;

//     @OneToMany(mappedBy = "assignedTo")
//     private List<Ticket> tickets;

//     public User() {}

//     // Getters and Setters
//     public Long getUserId() { return userId; }
//     public void setUserId(Long userId) { this.userId = userId; }
//     public String getUsername() { return username; }
//     public void setUsername(String username) { this.username = username; }
//     public String getEmail() { return email; }
//     public void setEmail(String email) { this.email = email; }
//     public String getRole() { return role; }
//     public void setRole(String role) { this.role = role; }
//     public List<Ticket> getTickets() { return tickets; }
//     public void setTickets(List<Ticket> tickets) { this.tickets = tickets; }
// }
// package com.examly.springapp.model;

// import java.util.List;
// import jakarta.persistence.*;

// @Entity
// @Table(name = "users")  // Avoid using reserved keyword "user"
// public class User {

//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     @Column(name = "user_id")  // Explicit column mapping
//     private Long userId;

//     @Column(name = "username", nullable = false)
//     private String username;

//     @Column(name = "email", nullable = false, unique = true)
//     private String email;

//     @Column(name = "role", nullable = false)
//     private String role;

//     @OneToMany(mappedBy = "assignedTo", cascade = CascadeType.ALL)
//     private List<Ticket> tickets;

//     public User() {}

//     // Getters and Setters
//     public Long getUserId() {
//         return userId;
//     }

//     public void setUserId(Long userId) {
//         this.userId = userId;
//     }

//     public String getUsername() {
//         return username;
//     }

//     public void setUsername(String username) {
//         this.username = username;
//     }

//     public String getEmail() {
//         return email;
//     }

//     public void setEmail(String email) {
//         this.email = email;
//     }

//     public String getRole() {
//         return role;
//     }

//     public void setRole(String role) {
//         this.role = role;
//     }

//     public List<Ticket> getTickets() {
//         return tickets;
//     }

//     public void setTickets(List<Ticket> tickets) {
//         this.tickets = tickets;
//     }
// }

package com.examly.springapp.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    private String username;
    private String email;
    private String role;

    @OneToMany(mappedBy = "assignedTo", cascade = CascadeType.ALL)
    private List<Ticket> tickets;

    public User() {}

    // Getters and Setters
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}
