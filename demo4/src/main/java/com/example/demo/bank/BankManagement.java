package com.example.demo.bank;

import com.example.demo.customers.Customers;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("api/v1/customers")
public class BankManagement {

        ArrayList<Customers> customers = new ArrayList<>();

        @GetMapping("/get")
        public ArrayList<Customers> getCustomers() {
            return customers;
        }

        @PostMapping("/add")
        public String addCustomer(@RequestBody Customers customer) {

            for (Customers c : customers) {
                if (c.getID() .equals(customer.getID())) {
                    return "Customer already exists";
                }
            }

            customers.add(customer);
            return "Customer added successfully";
        }

        @PutMapping("/update/{ID}")
        public String updateCustomer(@PathVariable String ID, @RequestBody Customers customer) {

            for (Customers c : customers) {

                if (c.getID().equals(ID)) {

                    c.setUsername(customer.getUsername());
                    c.setBalance(customer.getBalance());

                    return "Customer updated successfully";
                }
            }

            return "Customer not found";
        }

        @DeleteMapping("/delete/{ID}")
        public String deleteCustomer(@PathVariable String ID) {

            for (int i = 0; i < customers.size(); i++) {

                if (customers.get(i).getID().equals(ID)) {

                    customers.remove(i);
                    return "Customer deleted successfully";
                }
            }

            return "Customer not found";
        }

        @PutMapping("/deposit/{ID}/{amount}")
        public String deposit(@PathVariable String ID, @PathVariable double amount) {

            if (amount <= 0) {
                return "Amount must be greater than zero";
            }

            for (Customers c : customers) {

                if (c.getID().equals(ID)) {

                    c.setBalance(c.getBalance() + amount);

                    return "Deposit successful. Balance: "
                            + c.getBalance();
                }
            }

            return "Customer not found";
        }

        @PutMapping("/withdraw/{ID}/{amount}")
        public String withdraw(@PathVariable String ID, @PathVariable double amount) {

            if (amount <= 0) {
                return "Amount must be greater than zero";
            }

            for (Customers c : customers) {

                if (c.getID().equals(ID) ) {

                    if (c.getBalance() >= amount) {

                        c.setBalance(c.getBalance() - amount);

                        return "Withdraw successful. Balance: "
                                + c.getBalance();

                    } else {
                        return "Insufficient balance";
                    }
                }
            }

            return "Customer not found";
        }

        @GetMapping("/balance/{ID}")
        public String getBalance(@PathVariable String ID) {

            for (Customers c : customers) {

                if (c.getID().equals(ID)) {

                    return "Your balance is: "
                            + c.getBalance();
                }
            }

            return "Customer not found";
        }

    }