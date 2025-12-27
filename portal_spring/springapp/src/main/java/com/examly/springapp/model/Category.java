
// // package com.examly.springapp.model;

// // import jakarta.persistence.*;

// // @Entity
// // public class Category {

// //     @Id
// //     @GeneratedValue(strategy = GenerationType.IDENTITY)
// //     private Long categoryId;

// //     private String categoryName;

// //     public Category() {}

// //     public Long getCategoryId() {
// //         return categoryId;
// //     }

// //     public void setCategoryId(Long categoryId) {
// //         this.categoryId = categoryId;
// //     }

// //     public String getCategoryName() {
// //         return categoryName;
// //     }

// //     public void setCategoryName(String categoryName) {
// //         this.categoryName = categoryName;
// //     }

    

   



    
// // }

// package com.examly.springapp.model;

// import java.util.List;

// import jakarta.persistence.Entity;
// import jakarta.persistence.GeneratedValue;
// import jakarta.persistence.GenerationType;
// import jakarta.persistence.Id;
// import jakarta.persistence.OneToMany;

// @Entity
// public class Category {

//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long categoryId;

//     private String categoryName;

//     @OneToMany(mappedBy = "category")
//     private List<Ticket> tickets;

//     public Category() {}

//     // Getters and Setters
//     public Long getCategoryId() { return categoryId; }
//     public void setCategoryId(Long categoryId) { this.categoryId = categoryId; }
//     public String getCategoryName() { return categoryName; }
//     public void setCategoryName(String categoryName) { this.categoryName = categoryName; }
//     public List<Ticket> getTickets() { return tickets; }
//     public void setTickets(List<Ticket> tickets) { this.tickets = tickets; }
// }


package com.examly.springapp.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "category")
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long categoryId;

    private String name;

    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL)
    private List<Ticket> tickets;

    public Category() {}

    // Getters and Setters
    public Long getCategoryId() { return categoryId; }
    public void setCategoryId(Long categoryId) { this.categoryId = categoryId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
