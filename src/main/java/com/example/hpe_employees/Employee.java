package com.example.hpe_employees;

public class Employee {

         // Stores the employee ID
        private String employee_id;

        // Stores the employee's first name
        private String first_name;

        // Stores the employee's last name
        private String last_name;

        // Stores the employee's email address
        private String email;

       private String title;

         public Employee() {}

        // Parameterized constructor for initializing employee details
        public Employee(String employee_id, String first_name, String last_name, String email, String title) {
            this.employee_id = employee_id;
            this.first_name = first_name;
            this.last_name = last_name;
            this.email = email;
            this.title = title;
        }

        // Returns the employee ID
        public String getEmployee_id() {
             return employee_id;
        }

        public void setEmployee_id(String employee_id) {
             this.employee_id = employee_id;
        }
        // Returns the employee's first name
        public String getFirst_name() {
            return first_name;
         }
         public void setFirst_name(String first_name) {
           this.first_name = first_name;
         }


        // Returns the employee's last name
        public String getLast_name() {
            return last_name;
        }

        public void setLast_name(String last_name) {
          this.last_name= last_name;
        }


        // Returns the employee's email
        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
        this.email = email;
        }
        // Returns the employee's Title
        public String getTitle() {
        return title;
        }
        public void setTitle(String title) {
          this.title = title;
       }







    }

