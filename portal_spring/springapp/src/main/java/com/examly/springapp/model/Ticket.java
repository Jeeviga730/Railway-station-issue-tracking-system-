// // package com.examly.springapp.model;

// // import jakarta.persistence.Column;
// // import jakarta.persistence.Entity;
// // import jakarta.persistence.GeneratedValue;
// // import jakarta.persistence.GenerationType;
// // import jakarta.persistence.Id;
// // import jakarta.persistence.Table;

// // @Entity
// // @Table(name = "Ticket")
// // public class Ticket {
    
// //     @Id
// //     @GeneratedValue(strategy = GenerationType.IDENTITY)
// //     private Long ticketId;
    
// //     @Column(name = "subject", nullable = false)
// //     private String subject;
    
// //     @Column(name="description")
// //     private String description;
    
// //     @Column(name="status")
// //     private String status;
    
// //     @Column(name="assignedTo")
// //     private String assignedTo;
// //     public Ticket() {
// //     }

// //     public Ticket(Long ticketId, String subject, String description, String status, String assignedTo) {
// //         this.ticketId=ticketId;
        
// //         this.subject = subject;
// //         this.description = description;
// //         this.status = status;
// //         this.assignedTo = assignedTo;
// //     }

// //     public Long getTicketId() {
// //         return ticketId;
// //     }

// //     public void setTicketId(Long ticketId) {
// //         this.ticketId = ticketId;
// //     }

// //     public String getSubject() {
// //         return subject;
// //     }

// //     public void setSubject(String subject) {
// //         this.subject = subject;
// //     }

// //     public String getDescription() {
// //         return description;
// //     }

// //     public void setDescription(String description) {
// //         this.description = description;
// //     }

// //     public String getStatus() {
// //         return status;
// //     }

// //     public void setStatus(String status) {
// //         this.status = status;
// //     }

// //     public String getAssignedTo() {
// //         return assignedTo;
// //     }

// //     public void setAssignedTo(String assignedTo) {
// //         this.assignedTo = assignedTo;
// //     }
    

// // }


// package com.examly.springapp.model;

// import java.util.List;

// import jakarta.persistence.CascadeType;
// import jakarta.persistence.Entity;
// import jakarta.persistence.GeneratedValue;
// import jakarta.persistence.GenerationType;
// import jakarta.persistence.Id;
// import jakarta.persistence.JoinColumn;
// import jakarta.persistence.ManyToOne;
// import jakarta.persistence.OneToMany;

// @Entity
// public class Ticket {

//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long ticketId;

//     private String subject;
//     private String description;
//     private String status;

//     @ManyToOne
//     @JoinColumn(name = "user_id")
//     private User assignedTo;

//     @ManyToOne
//     @JoinColumn(name = "category_id")
//     private Category category;

//     @ManyToOne
//     @JoinColumn(name = "project_id")
//     private Project project;

//     @OneToMany(mappedBy = "ticket", cascade = CascadeType.ALL)
//     private List<Comment> comments;

//     public Ticket() {}

//     public Ticket(Long ticketId, String subject, String description, String status) {
//         this.ticketId = ticketId;
//         this.subject = subject;
//         this.description = description;
//         this.status = status;
//     }

//     // Getters and Setters
//     public Long getTicketId() { return ticketId; }
//     public void setTicketId(Long ticketId) { this.ticketId = ticketId; }
//     public String getSubject() { return subject; }
//     public void setSubject(String subject) { this.subject = subject; }
//     public String getDescription() { return description; }
//     public void setDescription(String description) { this.description = description; }
//     public String getStatus() { return status; }
//     public void setStatus(String status) { this.status = status; }
//     public User getAssignedTo() { return assignedTo; }
//     public void setAssignedTo(User assignedTo) { this.assignedTo = assignedTo; }
//     public Category getCategory() { return category; }
//     public void setCategory(Category category) { this.category = category; }
//     public Project getProject() { return project; }
//     public void setProject(Project project) { this.project = project; }
//     public List<Comment> getComments() { return comments; }
//     public void setComments(List<Comment> comments) { this.comments = comments; }
// }


package com.examly.springapp.model;

import jakarta.persistence.*;

@Entity
@Table(name = "ticket")
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long ticketId;

    private String subject;
    private String description;
    private String status;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User assignedTo;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;

    @ManyToOne
    @JoinColumn(name = "project_id")
    private Project project;

    public Ticket() {}

    // Getters and Setters
    public Long getTicketId() { return ticketId; }
    public void setTicketId(Long ticketId) { this.ticketId = ticketId; }
    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public User getAssignedTo() { return assignedTo; }
    public void setAssignedTo(User assignedTo) { this.assignedTo = assignedTo; }
    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }
    public Project getProject() { return project; }
    public void setProject(Project project) { this.project = project; }
}
