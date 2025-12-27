
// // package com.examly.springapp.model;

// // import jakarta.persistence.*;

// // @Entity
// // public class Project {

// //     @Id
// //     @GeneratedValue(strategy = GenerationType.IDENTITY)
// //     private Long id;

// //     private String projectName;
// //     private String status;

// //     public Project() {}

// //     public Long getId() { return id; }
// //     public void setId(Long id) { this.id = id; }

// //     public String getProjectName() { return projectName; }
// //     public void setProjectName(String projectName) { this.projectName = projectName; }

// //     public String getStatus() { return status; }
// //     public void setStatus(String status) { this.status = status; }
// // }


// package com.examly.springapp.model;

// import jakarta.persistence.*;
// import java.util.List;

// @Entity
// public class Project {

//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long projectId;

//     private String projectName;
//     private String status;

//     @OneToMany(mappedBy = "project")
//     private List<Ticket> tickets;

//     public Project() {}

//     // Getters and Setters
//     public Long getProjectId() { return projectId; }
//     public void setProjectId(Long projectId) { this.projectId = projectId; }
//     public String getProjectName() { return projectName; }
//     public void setProjectName(String projectName) { this.projectName = projectName; }
//     public String getStatus() { return status; }
//     public void setStatus(String status) { this.status = status; }
//     public List<Ticket> getTickets() { return tickets; }
//     public void setTickets(List<Ticket> tickets) { this.tickets = tickets; }
// }

package com.examly.springapp.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "project")
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String projectName;
    private String status;

    @OneToMany(mappedBy = "project", cascade = CascadeType.ALL)
    private List<Ticket> tickets;

    public Project() {}

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getProjectName() { return projectName; }
    public void setProjectName(String projectName) { this.projectName = projectName; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
