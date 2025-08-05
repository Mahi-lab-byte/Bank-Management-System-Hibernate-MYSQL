package com.bank;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

import com.bank.DAO.AccountDAO;
import com.bank.DAO.AdminDAO;
import com.bank.DAO.CustomerDAO;
import com.bank.DAO.TransactionDAO;
import com.bank.entity.Account;
import com.bank.entity.Customer;
import com.bank.entity.Transaction;
import com.bank.exception.BankException;
import com.bank.util.JPAUtil;

public class App {

    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        CustomerDAO customerDAO = new CustomerDAO();
        AccountDAO accountDAO = new AccountDAO();
        TransactionDAO transactionDAO = new TransactionDAO();
        AdminDAO adminDAO = new AdminDAO();
        
        System.out.println("========== Bank Management System =========");
        System.out.println("1. Admin Login");
        System.out.println("2. Customer Login");
        System.out.println("3. Exit");
        
        while(true)
        {
        	System.out.print("Enter choice: ");
        	int adminOrCust;
        	try 
        	{
				adminOrCust = Integer.parseInt(sc.nextLine());
			} 
        	catch (NumberFormatException e) 
        	{
        		System.out.println("❌ Invalid input. Please enter a number.");
				continue;
			}
        	
        	switch (adminOrCust) 
        	{
        	case 1:
        	    System.out.println("------ Admin Login ------");
        	    System.out.print("Enter Username: ");
        	    String adminUsername = sc.next();

        	    System.out.print("Enter Password: ");
        	    String adminPassword = sc.next();
        	    sc.nextLine();

        	    if (adminDAO.validateAdmin(adminUsername, adminPassword)) 
        	    {
        	        System.out.println("✅ Admin login successful.");

        	        // You can add nested menu here for admin-specific actions if needed
        	        while (true) 
        	        {
        	            System.out.println("1. Register Customer");
        	            System.out.println("2. Update Customer");
        	            System.out.println("3. Get All Customers");
        	            System.out.println("4. Delete Customer");
        	            System.out.println("5. Create Account");
        	            System.out.println("6. Update Account Balance");
        	            System.out.println("7. Get Specified Account");
        	            System.out.println("8. Delete Account");
        	            System.out.println("9. Deposite Money");
        	            System.out.println("10. Withdraw Money");
        	            System.out.println("11. Transfer Fund");
        	            System.out.println("12. Get Specified Transaction");
        	            System.out.println("13. Mini Statement");
        	            System.out.println("14. Deposit/Withdraw Summary");
        	            System.out.println("0. Exit");
        	            
        	            System.out.print("Enter choice: ");
        	            int choice;
        	            
        	            try 
        	            {
        	            	choice = Integer.parseInt(sc.nextLine());
        				} 
        	            catch (NumberFormatException e) 
        	            {
        	            	System.out.println("❌ Invalid input. Please enter a number.");                
        	            	continue;
        				}

        	            switch (choice) 
        	            {
        	            case 1:
        	                System.out.println("===== Register New Customer =====");
        	                while (true) 
        	                {
        	                    try 
        	                    {
        	                        System.out.print("Enter name: ");
        	                        String name = sc.nextLine();
        	                        if (name.trim().isEmpty()) throw new Exception("Name cannot be empty.");

        	                        System.out.print("Enter email: ");
        	                        String email = sc.nextLine();
        	                        if (email.trim().isEmpty()) throw new Exception("Email cannot be empty.");
        	                        if (!email.matches("^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$"))
        	                            throw new Exception("Invalid email format.");

        	                        System.out.print("Enter mobile (10 digits): ");
        	                        String mobile = sc.nextLine();
        	                        if (!mobile.matches("\\d{10}")) throw new Exception("Mobile must be 10 digits.");

        	                        System.out.print("Enter password: ");
        	                        String password = sc.nextLine();
        	                        if (password.trim().isEmpty()) throw new Exception("Password cannot be empty.");

        	                        Customer newCustomer = new Customer();
        	                        newCustomer.setName(name);
        	                        newCustomer.setEmail(email);
        	                        newCustomer.setMobile(mobile);
        	                        newCustomer.setPassword(password);
        	                        newCustomer.setCreated_at(LocalDateTime.now());

        	                        customerDAO.registerCustomer(newCustomer);
        	                        System.out.println("✅ Customer registered successfully.");
        	                        break;

        	                    } 
        	                    catch (Exception e) 
        	                    {
        	                        System.out.println("❌ Error: " + e.getMessage());
        	                        System.out.println("🔁 Please re-enter all customer details.\n");
        	                    }
        	                }
        	                break;

        	                    
        	            case 2:
        	                System.out.println("===== Update Customer Details =====");

        	                while (true) 
        	                {
        	                    try 
        	                    {
        	                        System.out.print("Enter Customer ID: ");
        	                        int updateId = Integer.parseInt(sc.nextLine().trim());
        	                        if (updateId <= 0) throw new Exception("Invalid Customer ID.");

        	                        System.out.print("Enter New Name: ");
        	                        String newName = sc.nextLine();
        	                        if (newName.trim().isEmpty()) throw new Exception("Name cannot be empty.");

        	                        System.out.print("Enter New Email: ");
        	                        String newEmail = sc.nextLine();
        	                        if (newEmail.trim().isEmpty()) throw new Exception("Email cannot be empty.");
        	                        if (!newEmail.matches("^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$"))
        	                            throw new Exception("Invalid email format.");

        	                        System.out.print("Enter New Mobile (10 digits): ");
        	                        String newMobile = sc.nextLine();
        	                        if (!newMobile.matches("\\d{10}")) throw new Exception("Mobile must be 10 digits.");

        	                        customerDAO.updateCustomer(updateId, newName, newEmail, newMobile);
        	                        System.out.println("✅ Customer updated successfully.");
        	                        break;

        	                    } 
        	                    catch (NumberFormatException e) 
        	                    {
        	                        System.out.println("❌ Customer ID must be a number.");
        	                    } 
        	                    catch (BankException e) 
        	                    {
        	                        System.out.println("❌ " + e.getMessage());
        	                        break;  // Exit loop on DAO-level exception
        	                    } 
        	                    catch (Exception e) 
        	                    {
        	                        System.out.println("❌ Error: " + e.getMessage());
        	                        System.out.println("🔁 Please re-enter all customer details.\n");
        	                    }
        	                }
        	                break;


        	            case 3:
        	                boolean viewMenu = true;
        	                while (viewMenu) 
        	                {
        	                    System.out.println("\n=== View Customer ===");
        	                    System.out.println("1. Get All Customers");
        	                    System.out.println("2. By Customer ID");
        	                    System.out.println("3. By Email");
        	                    System.out.println("4. By Mobile");
        	                    System.out.println("5. Exit to Main Menu");

        	                    System.out.print("Enter your choice: ");
        	                    int viewChoice;

        	                    try 
        	                    {
        	                        viewChoice = Integer.parseInt(sc.nextLine().trim());
        	                    } 
        	                    catch (NumberFormatException e) 
        	                    {
        	                        System.out.println("❌ Invalid input. Please enter a number.");
        	                        continue;
        	                    }

        	                    switch (viewChoice) 
        	                    {

        	                        case 1:
        	                            System.out.println("===== All Customers =====");
        	                            try 
        	                            {
        	                                List<Customer> customers = customerDAO.getAllCustomers();
        	                                if (customers.isEmpty()) 
        	                                {
        	                                    System.out.println("⚠️ No customers found.");
        	                                } 
        	                                else 
        	                                {
        	                                    System.out.printf("%-5s %-20s %-25s %-15s %-20s\n", "ID", "Name", "Email", "Mobile", "Created At");
        	                                    System.out.println("---------------------------------------------------------------------------------------");
        	                                    for (Customer c : customers) 
        	                                    {
        	                                        System.out.printf("%-5d %-20s %-25s %-15s %-20s\n",
        	                                                c.getId(), c.getName(), c.getEmail(), c.getMobile(), c.getCreated_at());
        	                                    }
        	                                }
        	                            } 
        	                            catch (BankException e) 
        	                            {
        	                                System.out.println("❌ " + e.getMessage());
        	                            }
        	                            break;

        	                        case 2:
        	                            System.out.print("Enter Customer ID: ");
        	                            try 
        	                            {
        	                                int viewId = Integer.parseInt(sc.nextLine().trim());
        	                                Customer customerById = customerDAO.getCustomerById(viewId);
        	                                System.out.printf("%-5s %-20s %-25s %-15s %-20s\n", "ID", "Name", "Email", "Mobile", "Created At");
        	                                System.out.println("---------------------------------------------------------------------------------------");
        	                                System.out.printf("%-5d %-20s %-25s %-15s %-20s\n",
        	                                        customerById.getId(), customerById.getName(), customerById.getEmail(),
        	                                        customerById.getMobile(), customerById.getCreated_at());
        	                            } 
        	                            catch (NumberFormatException e) 
        	                            {
        	                                System.out.println("❌ Customer ID must be a number.");
        	                            } 
        	                            catch (BankException e) 
        	                            {
        	                                System.out.println("❌ " + e.getMessage());
        	                            }
        	                            break;

        	                        case 3:
        	                            System.out.print("Enter Email: ");
        	                            String viewEmail = sc.nextLine().trim();
        	                            try {
        	                                if (!viewEmail.matches("^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$")) 
        	                                {
        	                                    throw new Exception("Invalid email format.");
        	                                }
        	                                Customer customerByEmail = customerDAO.getCustomerByEmail(viewEmail);
        	                                System.out.printf("%-5s %-20s %-25s %-15s %-20s\n", "ID", "Name", "Email", "Mobile", "Created At");
        	                                System.out.println("---------------------------------------------------------------------------------------");
        	                                System.out.printf("%-5d %-20s %-25s %-15s %-20s\n",
        	                                        customerByEmail.getId(), customerByEmail.getName(), customerByEmail.getEmail(),
        	                                        customerByEmail.getMobile(), customerByEmail.getCreated_at());
        	                            } 
        	                            catch (BankException e) 
        	                            {
        	                                System.out.println("❌ " + e.getMessage());
        	                            } 
        	                            catch (Exception e) 
        	                            {
        	                                System.out.println("❌ " + e.getMessage());
        	                            }
        	                            break;

        	                        case 4:
        	                            System.out.print("Enter Mobile (10 digits): ");
        	                            String viewMobile = sc.nextLine().trim();
        	                            try 
        	                            {
        	                                if (!viewMobile.matches("\\d{10}")) 
        	                                {
        	                                    throw new Exception("Mobile number must be 10 digits.");
        	                                }
        	                                Customer customerByMobile = customerDAO.getCustomerByMobile(viewMobile);
        	                                System.out.printf("%-5s %-20s %-25s %-15s %-20s\n", "ID", "Name", "Email", "Mobile", "Created At");
        	                                System.out.println("---------------------------------------------------------------------------------------");
        	                                System.out.printf("%-5d %-20s %-25s %-15s %-20s\n",
        	                                        customerByMobile.getId(), customerByMobile.getName(), customerByMobile.getEmail(),
        	                                        customerByMobile.getMobile(), customerByMobile.getCreated_at());
        	                            } 
        	                            catch (BankException e) 
        	                            {
        	                                System.out.println("❌ " + e.getMessage());
        	                            } 
        	                            catch (Exception e) 
        	                            {
        	                                System.out.println("❌ " + e.getMessage());
        	                            }
        	                            break;

        	                        case 5:
        	                            viewMenu = false;
        	                            break;

        	                        default:
        	                            System.out.println("❌ Invalid view option. Please try again.");
        	                    }
        	                }
        	                break;


        	            case 4:
        	                boolean deleteMenu = true;
        	                while (deleteMenu) 
        	                {
        	                    System.out.println("\n=== Delete Customer ===");
        	                    System.out.println("1. Delete by Customer ID");
        	                    System.out.println("2. Delete by Email");
        	                    System.out.println("3. Delete by Mobile");
        	                    System.out.println("4. Exit to Main Menu");
        	                    System.out.print("Enter your choice: ");

        	                    int deleteChoice;
        	                    try 
        	                    {
        	                        deleteChoice = Integer.parseInt(sc.nextLine());
        	                    } 
        	                    catch (NumberFormatException e) 
        	                    {
        	                        System.out.println("❌ Invalid input. Please enter a number.");
        	                        continue;
        	                    }

        	                    switch (deleteChoice) 
        	                    {
        	                        case 1:
        	                            System.out.print("Enter Customer ID to delete: ");
        	                            try 
        	                            {
        	                                int id = Integer.parseInt(sc.nextLine());
        	                                customerDAO.deleteCustomerById(id);
        	                                System.out.println("✅ Customer deleted by ID.");
        	                            } 
        	                            catch (NumberFormatException e) 
        	                            {
        	                                System.out.println("❌ Invalid ID format.");
        	                            } 
        	                            catch (BankException e) 
        	                            {
        	                                System.out.println("❌ " + e.getMessage());
        	                            }
        	                            break;

        	                        case 2:
        	                            System.out.print("Enter Email to delete: ");
        	                            String delEmail = sc.nextLine();

        	                            if (!delEmail.matches("^[\\w.-]+@[\\w.-]+\\.[A-Za-z]{2,6}$")) 
        	                            {
        	                                System.out.println("❌ Invalid email format.");
        	                                break;
        	                            }

        	                            try 
        	                            {
        	                                customerDAO.deleteCustomerByEmail(delEmail);
        	                                System.out.println("✅ Customer deleted by Email.");
        	                            } 
        	                            catch (BankException e) 
        	                            {
        	                                System.out.println("❌ " + e.getMessage());
        	                            }
        	                            break;


        	                        case 3:
        	                            System.out.print("Enter Mobile to delete: ");
        	                            String delMobile = sc.nextLine();

        	                            if (!delMobile.matches("^\\d{10}$")) 
        	                            {
        	                                System.out.println("❌ Invalid mobile number. It should be 10 digits.");
        	                                break;
        	                            }

        	                            try 
        	                            {
        	                                customerDAO.deleteCustomerByMobile(delMobile);
        	                                System.out.println("✅ Customer deleted by Mobile.");
        	                            } 
        	                            catch (BankException e) 
        	                            {
        	                                System.out.println("❌ " + e.getMessage());
        	                            }
        	                            break;


        	                        case 4:
        	                            deleteMenu = false;
        	                            System.out.println("🔙 Returning to main menu...");
        	                            break;

        	                        default:
        	                            System.out.println("❌ Invalid delete option. Please try again.");
        	                    }
        	                }
        	                break;
        	                
        	            case 5:
        	                System.out.println("===== Create Account =====");

        	                System.out.print("Enter Customer ID: ");
        	                if (!sc.hasNextInt()) 
        	                {
        	                    System.out.println("❌ Invalid input. Customer ID must be a number.");
        	                    sc.nextLine(); // clear invalid input
        	                    break;
        	                }
        	                int customerId = sc.nextInt();
        	                sc.nextLine(); // clear buffer

        	                System.out.print("Enter Initial Balance: ");
        	                if (!sc.hasNextDouble()) 
        	                {
        	                    System.out.println("❌ Invalid input. Balance must be a number.");
        	                    sc.nextLine(); // clear invalid input
        	                    break;
        	                }
        	                double initialBalance = sc.nextDouble();
        	                sc.nextLine(); // clear buffer

        	                try 
        	                {
        	                    Customer customer = customerDAO.getCustomerById(customerId);
        	                    if (customer == null) 
        	                    {
        	                        System.out.println("❌ Customer not found.");
        	                    } 
        	                    else 
        	                    {
        	                        accountDAO.createAccount(customer, initialBalance);
        	                        System.out.println("✅ Account created successfully.");
        	                    }
        	                } 
        	                catch (BankException e) 
        	                {
        	                    System.out.println("❌ " + e.getMessage());
        	                }
        	                break;
        	                
        	            case 6:
        	                System.out.println("===== Update Account Balance =====");

        	                System.out.print("Enter Account ID: ");
        	                if (!sc.hasNextInt()) 
        	                {
        	                    System.out.println("❌ Invalid input. Account ID must be a number.");
        	                    sc.nextLine(); // clear buffer
        	                    break;
        	                }
        	                int accountId = sc.nextInt();
        	                sc.nextLine(); // clear buffer

        	                System.out.print("Enter New Balance: ");
        	                if (!sc.hasNextDouble()) 
        	                {
        	                    System.out.println("❌ Invalid input. Balance must be a number.");
        	                    sc.nextLine(); // clear buffer
        	                    break;
        	                }
        	                double newBalance = sc.nextDouble();
        	                sc.nextLine(); // clear buffer

        	                try 
        	                {
        	                    accountDAO.updateAccountBalance(accountId, newBalance);
        	                    System.out.println("✅ Account balance updated successfully.");
        	                } 
        	                catch (BankException e) 
        	                {
        	                    System.out.println("❌ " + e.getMessage());
        	                }
        	                break;
        	                
        	            case 7:
        	                System.out.println("===== View Accounts =====");
        	                System.out.println("1. View All Accounts");
        	                System.out.println("2. View Account by Account ID");
        	                System.out.println("3. View Account by Customer ID");
        	                System.out.print("Choose an option: ");
        	                
        	                if (!sc.hasNextInt()) 
        	                {
        	                    System.out.println("❌ Invalid input. Please enter a number.");
        	                    sc.nextLine();
        	                    break;
        	                }

        	                int viewOption = sc.nextInt();
        	                sc.nextLine(); // clear buffer

        	                switch (viewOption) 
        	                {
        	                    case 1:
        	                        // View all accounts
        	                        try 
        	                        {
        	                            List<Account> accounts = accountDAO.getAllAccounts();
        	                            if (accounts.isEmpty()) 
        	                            {
        	                                System.out.println("No accounts found.");
        	                            } 
        	                            else 
        	                            {
        	                                for (Account acc : accounts) 
        	                                {
        	                                    System.out.println("Account ID: " + acc.getAccountId() +
        	                                                       ", Customer Name: " + acc.getCustomer().getName() +
        	                                                       ", Balance: " + acc.getBalance() +
        	                                                       ", Created At: " + acc.getCreatedAt());
        	                                }
        	                            }
        	                        } 
        	                        catch (BankException e) 
        	                        {
        	                            System.out.println("❌ " + e.getMessage());
        	                        }
        	                        break;

        	                    case 2:
        	                        System.out.print("Enter Account ID: ");
        	                        if (!sc.hasNextInt()) 
        	                        {
        	                            System.out.println("❌ Invalid Account ID.");
        	                            sc.nextLine();
        	                            break;
        	                        }
        	                        int accountId1 = sc.nextInt();
        	                        sc.nextLine();

        	                        try 
        	                        {
        	                            Account acc = accountDAO.getAccountById(accountId1);
        	                            if (acc == null) 
        	                            {
        	                                System.out.println("❌ Account not found.");
        	                            } 
        	                            else 
        	                            {
        	                                System.out.println("Account ID: " + acc.getAccountId() +
        	                                                   ", Customer Name: " + acc.getCustomer().getName() +
        	                                                   ", Balance: " + acc.getBalance() +
        	                                                   ", Created At: " + acc.getCreatedAt());
        	                            }
        	                        } 
        	                        catch (BankException e) 
        	                        {
        	                            System.out.println("❌ " + e.getMessage());
        	                        }
        	                        break;

        	                    case 3:
        	                        System.out.print("Enter Customer ID: ");
        	                        if (!sc.hasNextInt()) 
        	                        {
        	                            System.out.println("❌ Invalid Customer ID.");
        	                            sc.nextLine();
        	                            break;
        	                        }
        	                        int customerId1 = sc.nextInt();
        	                        sc.nextLine();

        	                        try 
        	                        {
        	                            Account acc = accountDAO.getAccountByCustomerId(customerId1);
        	                            if (acc == null) 
        	                            {
        	                                System.out.println("❌ Account not found for this customer.");
        	                            } 
        	                            else 
        	                            {
        	                                System.out.println("Account ID: " + acc.getAccountId() +
        	                                                   ", Customer Name: " + acc.getCustomer().getName() +
        	                                                   ", Balance: " + acc.getBalance() +
        	                                                   ", Created At: " + acc.getCreatedAt());
        	                            }
        	                        } 
        	                        catch (BankException e) 
        	                        {
        	                            System.out.println("❌ " + e.getMessage());
        	                        }
        	                        break;

        	                    default:
        	                        System.out.println("❌ Invalid option.");
        	                }
        	                break;
        	                
        	            case 8:
        	                System.out.println("===== Delete Account =====");
        	                System.out.println("1. Delete Account by Account ID");
        	                System.out.println("2. Delete Account by Customer ID");
        	                System.out.print("Choose an option: ");
        	                
        	                if (!sc.hasNextInt()) 
        	                {
        	                    System.out.println("❌ Invalid input. Please enter a number.");
        	                    sc.nextLine();
        	                    break;
        	                }

        	                int deleteOption = sc.nextInt();
        	                sc.nextLine(); // clear buffer

        	                switch (deleteOption) 
        	                {
        	                    case 1:
        	                        System.out.print("Enter Account ID: ");
        	                        if (!sc.hasNextInt()) 
        	                        {
        	                            System.out.println("❌ Invalid Account ID.");
        	                            sc.nextLine();
        	                            break;
        	                        }
        	                        int accountId1 = sc.nextInt();
        	                        sc.nextLine();

        	                        try 
        	                        {
        	                            accountDAO.deleteAccountById(accountId1);
        	                            System.out.println("✅ Account deleted successfully.");
        	                        } 
        	                        catch (BankException e) 
        	                        {
        	                            System.out.println("❌ " + e.getMessage());
        	                        }
        	                        break;

        	                    case 2:
        	                        System.out.print("Enter Customer ID: ");
        	                        if (!sc.hasNextInt()) 
        	                        {
        	                            System.out.println("❌ Invalid Customer ID.");
        	                            sc.nextLine();
        	                            break;
        	                        }
        	                        int customerId1 = sc.nextInt();
        	                        sc.nextLine();

        	                        try 
        	                        {
        	                            accountDAO.deleteAccountByCustomerId(customerId1);
        	                            System.out.println("✅ Account deleted successfully.");
        	                        } 
        	                        catch (BankException e) 
        	                        {
        	                            System.out.println("❌ " + e.getMessage());
        	                        }
        	                        break;

        	                    default:
        	                        System.out.println("❌ Invalid option.");
        	                }
        	                break;
        	                
        	            case 9:
        	                System.out.println("------ Deposit Money ------");

        	                int depositAccId;
        	                
        	                double depositAmount;
        	                

        	                // Validate Account ID input
        	                System.out.print("Enter Account ID: ");
        	                if (sc.hasNextInt()) 
        	                {
        	                    depositAccId = sc.nextInt();
        	                    sc.nextLine();
        	                } 
        	                else 
        	                {
        	                    System.out.println("❌ Invalid input. Account ID must be a number.");
        	                    sc.nextLine(); // clear the invalid input
        	                    break;
        	                }

        	                // Validate Deposit Amount input
        	                System.out.print("Enter Amount to Deposit: ");
        	                if (sc.hasNextDouble()) 
        	                {
        	                    depositAmount = sc.nextDouble();
        	                    sc.nextLine();
        	                } 
        	                else 
        	                {
        	                    System.out.println("❌ Invalid input. Amount must be a numeric value.");
        	                    sc.nextLine(); // clear the invalid input
        	                    break;
        	                }

        	                try 
        	                {
        	                    transactionDAO.deposit(depositAccId, depositAmount);
        	                    System.out.println("✅ Deposit successful.");
        	                } 
        	                catch (BankException e) 
        	                {
        	                    System.out.println("❌ " + e.getMessage());
        	                }
        	                break;
        	                
        	            case 10:
        	                System.out.println("=== Withdraw Money ===");
        	                try 
        	                {
        	                    System.out.print("Enter your Account ID: ");
        	                    if (!sc.hasNextInt()) 
        	                    {
        	                        System.out.println("Invalid Account ID. Please enter a number.");
        	                        sc.nextLine(); // clear buffer
        	                        break;
        	                    }
        	                    int accountId1 = sc.nextInt();
        	                    sc.nextLine();
        	                    System.out.print("Enter amount to withdraw: ");
        	                    if (!sc.hasNextDouble()) 
        	                    {
        	                        System.out.println("Invalid amount. Please enter a valid number.");
        	                        sc.nextLine(); // clear buffer
        	                        break;
        	                    }
        	                    double amount = sc.nextDouble();
        	                    sc.nextLine();
        	                    TransactionDAO transactionDAO1 = new TransactionDAO();
        	                    transactionDAO1.withdraw(accountId1, amount);

        	                    System.out.println("Withdrawal successful!");
        	                } 
        	                catch (BankException e) 
        	                {
        	                    System.out.println("Error: " + e.getMessage());
        	                } 
        	                catch (Exception e) 
        	                {
        	                    System.out.println("Something went wrong. Please try again.");
        	                    sc.nextLine(); // clear buffer
        	                }
        	                break;

        	            case 11:
        	                System.out.println("=== Transfer Funds ===");

        	                try 
        	                {
        	                    System.out.print("Enter source Account ID: ");
        	                    if (!sc.hasNextInt()) 
        	                    {
        	                        System.out.println("Invalid input. Please enter a numeric Account ID.");
        	                        sc.nextLine();
        	                        break;
        	                    }
        	                    int fromId = sc.nextInt();
        	                    sc.nextLine();
        	                    System.out.print("Enter destination Account ID: ");
        	                    if (!sc.hasNextInt()) 
        	                    {
        	                        System.out.println("Invalid input. Please enter a numeric Account ID.");
        	                        sc.nextLine();
        	                        break;
        	                    }
        	                    int toId = sc.nextInt();
        	                    sc.nextLine();
        	                    System.out.print("Enter amount to transfer: ");
        	                    if (!sc.hasNextDouble()) 
        	                    {
        	                        System.out.println("Invalid input. Please enter a valid amount.");
        	                        sc.nextLine();
        	                        break;
        	                    }
        	                    double amount = sc.nextDouble();
        	                    sc.nextLine();
        	                    TransactionDAO transactionDAO1 = new TransactionDAO();
        	                    transactionDAO1.transferFunds(fromId, toId, amount);

        	                    System.out.println("Funds transferred successfully!");
        	                } 
        	                catch (BankException e) 
        	                {
        	                    System.out.println("Error: " + e.getMessage());
        	                } 
        	                catch (Exception e) 
        	                {
        	                    System.out.println("Something went wrong.");
        	                    sc.nextLine(); // clear input
        	                }
        	                break;
        	                
        	            case 12:
        	                System.out.println("=== View Transactions ===");
        	                System.out.println("1. All Transactions");
        	                System.out.println("2. By Type (DEPOSIT, WITHDRAW, TRANSFER_IN, TRANSFER_OUT)");
        	                System.out.println("3. By Account ID");
        	                System.out.println("4. By Customer ID");
        	                System.out.println("5. Transaction By Date Range");
        	                
        	                System.out.print("Enter your choice: ");
        	                int choice12 = 0;
        	                if (sc.hasNextInt()) 
        	                {
        	                    choice12 = sc.nextInt();
        	                    sc.nextLine(); // clear newline
        	                } 
        	                else 
        	                {
        	                    System.out.println("Invalid input. Please enter a number.");
        	                    sc.nextLine();
        	                    break;
        	                }

        	                TransactionDAO txnDAO = new TransactionDAO();
        	                List<Transaction> transactions = null;

        	                switch (choice12) 
        	                {
        	                    case 1:
        	                        transactions = txnDAO.getAllTransactions();
        	                        break;

        	                    case 2:
        	                        System.out.print("Enter Transaction Type (DEPOSIT, WITHDRAW, TRANSFER_IN, TRANSFER_OUT): ");
        	                        String type = sc.nextLine().toUpperCase();
        	                        transactions = txnDAO.getTransactionsByType(type);
        	                        break;

        	                    case 3:
        	                        System.out.print("Enter Account ID: ");
        	                        if (sc.hasNextInt()) 
        	                        {
        	                            int accId = sc.nextInt();
        	                            transactions = txnDAO.getTransactionsByAccountId(accId);
        	                        } 
        	                        else 
        	                        {
        	                            System.out.println("Invalid Account ID.");
        	                            sc.nextLine();
        	                        }
        	                        break;

        	                    case 4:
        	                        System.out.print("Enter Customer ID: ");
        	                        if (sc.hasNextInt()) {
        	                            int custId = sc.nextInt();
        	                            transactions = txnDAO.getTransactionsByCustomerId(custId);
        	                        } 
        	                        else 
        	                        {
        	                            System.out.println("Invalid Customer ID.");
        	                            sc.nextLine();
        	                        }
        	                        break;
        	                        
        	                    case 5:
        	                        System.out.println("=== Transactions by Date Range ===");

        	                        System.out.print("Enter Account ID: ");
        	                        int accId14 = 0;
        	                        if (sc.hasNextInt()) 
        	                        {
        	                            accId14 = sc.nextInt();
        	                            sc.nextLine();
        	                        } 
        	                        else 
        	                        {
        	                            System.out.println("Invalid Account ID.");
        	                            sc.nextLine();
        	                            break;
        	                        }

        	                        try 
        	                        {
        	                            System.out.print("Enter Start Date-Time (yyyy-MM-dd HH:mm): ");
        	                            String startStr = sc.nextLine();
        	                            LocalDateTime startDate = LocalDateTime.parse(startStr.replace(" ", "T"));

        	                            System.out.print("Enter End Date-Time (yyyy-MM-dd HH:mm): ");
        	                            String endStr = sc.nextLine();
        	                            LocalDateTime endDate = LocalDateTime.parse(endStr.replace(" ", "T"));

        	                            TransactionDAO txnDao14 = new TransactionDAO();
        	                            List<Transaction> result = txnDao14.getTransactionsByDateRange(accId14, startDate, endDate);

        	                            if (result != null && !result.isEmpty()) 
        	                            {
        	                                System.out.println("Transactions between " + startDate + " and " + endDate + ":");
        	                                for (Transaction t : result) 
        	                                {
        	                                    System.out.println("ID: " + t.getTransactionId()
        	                                                     + " | Type: " + t.getType()
        	                                                     + " | Amount: " + t.getAmount()
        	                                                     + " | Time: " + t.getTransactionTime());
        	                                }
        	                            } 
        	                            else 
        	                            {
        	                                System.out.println("No transactions found for this range.");
        	                            }

        	                        } 
        	                        catch (Exception e) 
        	                        {
        	                            System.out.println("❌ Invalid date format. Use yyyy-MM-dd HH:mm");
        	                        }

        	                        break;


        	                    default:
        	                        System.out.println("Invalid choice.");
        	                        break;
        	                }

        	                if (transactions != null && !transactions.isEmpty()) 
        	                {
        	                    for (Transaction t : transactions) 
        	                    {
        	                        System.out.println("ID: " + t.getTransactionId() +
        	                                           " | Type: " + t.getType() +
        	                                           " | Amount: " + t.getAmount() +
        	                                           " | Account ID: " + t.getAccount().getAccountId() +
        	                                           " | Time: " + t.getTransactionTime());
        	                    }
        	                } 
        	                else if (transactions != null) 
        	                {
        	                    System.out.println("No transactions found.");
        	                }

        	                break;
        	                
        	            case 13:
        	                System.out.println("=== Mini Statement ===");
        	                System.out.print("Enter Account ID: ");
        	                int accId13 = 0;
        	                if (sc.hasNextInt()) 
        	                {
        	                    accId13 = sc.nextInt();
        	                    sc.nextLine();
        	                } 
        	                else 
        	                {
        	                    System.out.println("Invalid Account ID.");
        	                    sc.nextLine();
        	                    break;
        	                }

        	                System.out.print("How many recent transactions did you need: ");
        	                int limit = 0;
        	                if (sc.hasNextInt()) 
        	                {
        	                    limit = sc.nextInt();
        	                    sc.nextLine();
        	                } 
        	                else 
        	                {
        	                    System.out.println("Invalid number.");
        	                    sc.nextLine();
        	                    break;
        	                }

        	                TransactionDAO txnDao13 = new TransactionDAO();
        	                List<Transaction> miniStatement = txnDao13.getMiniStatement(accId13, limit);

        	                if (miniStatement != null && !miniStatement.isEmpty()) 
        	                {
        	                    System.out.println("Last " + limit + " Transactions for Account ID: " + accId13);
        	                    for (Transaction t : miniStatement) 
        	                    {
        	                        System.out.println("ID: " + t.getTransactionId()
        	                                         + " | Type: " + t.getType()
        	                                         + " | Amount: " + t.getAmount()
        	                                         + " | Time: " + t.getTransactionTime());
        	                    }
        	                } 
        	                else 
        	                {
        	                    System.out.println("No transactions found for this account.");
        	                }

        	                break;

        	            case 14:
        	                System.out.println("=== Deposit/Withdraw Summary ===");

        	                System.out.print("Enter Account ID: ");
        	                int accId15 = 0;
        	                if (sc.hasNextInt()) 
        	                {
        	                    accId15 = sc.nextInt();
        	                    sc.nextLine();
        	                } 
        	                else 
        	                {
        	                    System.out.println("Invalid Account ID.");
        	                    sc.nextLine();
        	                    break;
        	                }

        	                TransactionDAO txnDao15 = new TransactionDAO();
        	                Map<String, Double> summary = txnDao15.getDepositWithdrawSummaryByAccountId(accId15);

        	                System.out.println("Summary for Account ID: " + accId15);
        	                System.out.println("Total Deposits  : ₹ " + summary.getOrDefault("DEPOSIT", 0.0));
        	                System.out.println("Total Withdrawals: ₹ " + summary.getOrDefault("WITHDRAW", 0.0));
        	                break;

        	                
        	                case 0:
        	                    System.out.println("🚪 Exiting...");
        	                    return;

        	                default:
        	                    System.out.println("❌ Invalid choice. Try again.");
        	            }
        	        }

        	    } 
        	    else 
        	    {
        	        System.out.println("❌ Invalid admin credentials.");
        	    }
        	    break;
        	    
        	case 2:
        	    System.out.println("------ Customer Login ------");

        	    System.out.print("Enter Email: ");
        	    String email = sc.next();

        	    System.out.print("Enter Password: ");
        	    String password = sc.next();
        	    sc.nextLine();
        	    
        	    try 
        	    {
        	        Customer customer = customerDAO.login(email, password);
        	        System.out.println("✅ Login successful. Welcome, " + customer.getName());

        	        while (true) 
        	        {
        	            System.out.println("\n========== Bank Management ==========");
        	            System.out.println("1. Register Customer");
        	            System.out.println("2. Update Customer");
        	            System.out.println("3. Get All Customers");
        	            System.out.println("4. Delete Customer");
        	            System.out.println("5. Create Account");
        	            System.out.println("6. Update Account Balance");
        	            System.out.println("7. Get Specified Account");
        	            System.out.println("8. Delete Account");
        	            System.out.println("9. Deposite Money");
        	            System.out.println("10. Withdraw Money");
        	            System.out.println("11. Transfer Fund");
        	            System.out.println("12. Get Specified Transaction");
        	            System.out.println("13. Mini Statement");
        	            System.out.println("14. Deposit/Withdraw Summary");
        	            System.out.println("0. Exit");
        	            
        	            System.out.print("Enter choice: ");
        	            int choice;
        	            
        	            try 
        	            {
        	            	choice = Integer.parseInt(sc.nextLine());
        				} 
        	            catch (NumberFormatException e) 
        	            {
        	            	System.out.println("❌ Invalid input. Please enter a number.");                
        	            	continue;
        				}

        	            switch (choice) 
        	            {
        	            case 1:
        	                System.out.println("===== Register New Customer =====");
        	                while (true) 
        	                {
        	                    try 
        	                    {
        	                        System.out.print("Enter name: ");
        	                        String name = sc.nextLine();
        	                        if (name.trim().isEmpty()) throw new Exception("Name cannot be empty.");

        	                        System.out.print("Enter email: ");
        	                        String email1 = sc.nextLine();
        	                        if (email1.trim().isEmpty()) throw new Exception("Email cannot be empty.");
        	                        if (!email1.matches("^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$"))
        	                            throw new Exception("Invalid email format.");

        	                        System.out.print("Enter mobile (10 digits): ");
        	                        String mobile = sc.nextLine();
        	                        if (!mobile.matches("\\d{10}")) throw new Exception("Mobile must be 10 digits.");

        	                        System.out.print("Enter password: ");
        	                        String password1 = sc.nextLine();
        	                        if (password1.trim().isEmpty()) throw new Exception("Password cannot be empty.");

        	                        Customer newCustomer = new Customer();
        	                        newCustomer.setName(name);
        	                        newCustomer.setEmail(email1);
        	                        newCustomer.setMobile(mobile);
        	                        newCustomer.setPassword(password1);
        	                        newCustomer.setCreated_at(LocalDateTime.now());

        	                        customerDAO.registerCustomer(newCustomer);
        	                        System.out.println("✅ Customer registered successfully.");
        	                        break;

        	                    } 
        	                    catch (Exception e) 
        	                    {
        	                        System.out.println("❌ Error: " + e.getMessage());
        	                        System.out.println("🔁 Please re-enter all customer details.\n");
        	                    }
        	                }
        	                break;

        	                    
        	            case 2:
        	                System.out.println("===== Update Customer Details =====");

        	                while (true) 
        	                {
        	                    try 
        	                    {
        	                        System.out.print("Enter Customer ID: ");
        	                        int updateId = Integer.parseInt(sc.nextLine().trim());
        	                        if (updateId <= 0) throw new Exception("Invalid Customer ID.");

        	                        System.out.print("Enter New Name: ");
        	                        String newName = sc.nextLine();
        	                        if (newName.trim().isEmpty()) throw new Exception("Name cannot be empty.");

        	                        System.out.print("Enter New Email: ");
        	                        String newEmail = sc.nextLine();
        	                        if (newEmail.trim().isEmpty()) throw new Exception("Email cannot be empty.");
        	                        if (!newEmail.matches("^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$"))
        	                            throw new Exception("Invalid email format.");

        	                        System.out.print("Enter New Mobile (10 digits): ");
        	                        String newMobile = sc.nextLine();
        	                        if (!newMobile.matches("\\d{10}")) throw new Exception("Mobile must be 10 digits.");

        	                        customerDAO.updateCustomer(updateId, newName, newEmail, newMobile);
        	                        System.out.println("✅ Customer updated successfully.");
        	                        break;

        	                    } 
        	                    catch (NumberFormatException e) 
        	                    {
        	                        System.out.println("❌ Customer ID must be a number.");
        	                    } 
        	                    catch (BankException e) 
        	                    {
        	                        System.out.println("❌ " + e.getMessage());
        	                        break;  // Exit loop on DAO-level exception
        	                    } 
        	                    catch (Exception e) 
        	                    {
        	                        System.out.println("❌ Error: " + e.getMessage());
        	                        System.out.println("🔁 Please re-enter all customer details.\n");
        	                    }
        	                }
        	                break;


        	            case 3:
        	                boolean viewMenu = true;
        	                while (viewMenu) 
        	                {
        	                    System.out.println("\n=== View Customer ===");
        	                    System.out.println("1. Get All Customers");
        	                    System.out.println("2. By Customer ID");
        	                    System.out.println("3. By Email");
        	                    System.out.println("4. By Mobile");
        	                    System.out.println("5. Exit to Main Menu");

        	                    System.out.print("Enter your choice: ");
        	                    int viewChoice;

        	                    try 
        	                    {
        	                        viewChoice = Integer.parseInt(sc.nextLine().trim());
        	                    } 
        	                    catch (NumberFormatException e) 
        	                    {
        	                        System.out.println("❌ Invalid input. Please enter a number.");
        	                        continue;
        	                    }

        	                    switch (viewChoice) 
        	                    {

        	                        case 1:
        	                            System.out.println("===== All Customers =====");
        	                            try 
        	                            {
        	                                List<Customer> customers = customerDAO.getAllCustomers();
        	                                if (customers.isEmpty()) 
        	                                {
        	                                    System.out.println("⚠️ No customers found.");
        	                                } 
        	                                else 
        	                                {
        	                                    System.out.printf("%-5s %-20s %-25s %-15s %-20s\n", "ID", "Name", "Email", "Mobile", "Created At");
        	                                    System.out.println("---------------------------------------------------------------------------------------");
        	                                    for (Customer c : customers) 
        	                                    {
        	                                        System.out.printf("%-5d %-20s %-25s %-15s %-20s\n",
        	                                                c.getId(), c.getName(), c.getEmail(), c.getMobile(), c.getCreated_at());
        	                                    }
        	                                }
        	                            } 
        	                            catch (BankException e) 
        	                            {
        	                                System.out.println("❌ " + e.getMessage());
        	                            }
        	                            break;

        	                        case 2:
        	                            System.out.print("Enter Customer ID: ");
        	                            try 
        	                            {
        	                                int viewId = Integer.parseInt(sc.nextLine().trim());
        	                                Customer customerById = customerDAO.getCustomerById(viewId);
        	                                System.out.printf("%-5s %-20s %-25s %-15s %-20s\n", "ID", "Name", "Email", "Mobile", "Created At");
        	                                System.out.println("---------------------------------------------------------------------------------------");
        	                                System.out.printf("%-5d %-20s %-25s %-15s %-20s\n",
        	                                        customerById.getId(), customerById.getName(), customerById.getEmail(),
        	                                        customerById.getMobile(), customerById.getCreated_at());
        	                            } 
        	                            catch (NumberFormatException e) 
        	                            {
        	                                System.out.println("❌ Customer ID must be a number.");
        	                            } 
        	                            catch (BankException e) 
        	                            {
        	                                System.out.println("❌ " + e.getMessage());
        	                            }
        	                            break;

        	                        case 3:
        	                            System.out.print("Enter Email: ");
        	                            String viewEmail = sc.nextLine().trim();
        	                            try 
        	                            {
        	                                if (!viewEmail.matches("^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$")) 
        	                                {
        	                                    throw new Exception("Invalid email format.");
        	                                }
        	                                Customer customerByEmail = customerDAO.getCustomerByEmail(viewEmail);
        	                                System.out.printf("%-5s %-20s %-25s %-15s %-20s\n", "ID", "Name", "Email", "Mobile", "Created At");
        	                                System.out.println("---------------------------------------------------------------------------------------");
        	                                System.out.printf("%-5d %-20s %-25s %-15s %-20s\n",
        	                                        customerByEmail.getId(), customerByEmail.getName(), customerByEmail.getEmail(),
        	                                        customerByEmail.getMobile(), customerByEmail.getCreated_at());
        	                            } 
        	                            catch (BankException e) 
        	                            {
        	                                System.out.println("❌ " + e.getMessage());
        	                            } 
        	                            catch (Exception e) 
        	                            {
        	                                System.out.println("❌ " + e.getMessage());
        	                            }
        	                            break;

        	                        case 4:
        	                            System.out.print("Enter Mobile (10 digits): ");
        	                            String viewMobile = sc.nextLine().trim();
        	                            try 
        	                            {
        	                                if (!viewMobile.matches("\\d{10}")) 
        	                                {
        	                                    throw new Exception("Mobile number must be 10 digits.");
        	                                }
        	                                Customer customerByMobile = customerDAO.getCustomerByMobile(viewMobile);
        	                                System.out.printf("%-5s %-20s %-25s %-15s %-20s\n", "ID", "Name", "Email", "Mobile", "Created At");
        	                                System.out.println("---------------------------------------------------------------------------------------");
        	                                System.out.printf("%-5d %-20s %-25s %-15s %-20s\n",
        	                                        customerByMobile.getId(), customerByMobile.getName(), customerByMobile.getEmail(),
        	                                        customerByMobile.getMobile(), customerByMobile.getCreated_at());
        	                            } 
        	                            catch (BankException e) 
        	                            {
        	                                System.out.println("❌ " + e.getMessage());
        	                            } 
        	                            catch (Exception e) 
        	                            {
        	                                System.out.println("❌ " + e.getMessage());
        	                            }
        	                            break;

        	                        case 5:
        	                            viewMenu = false;
        	                            break;

        	                        default:
        	                            System.out.println("❌ Invalid view option. Please try again.");
        	                    }
        	                }
        	                break;


        	            case 4:
        	                boolean deleteMenu = true;
        	                while (deleteMenu) 
        	                {
        	                    System.out.println("\n=== Delete Customer ===");
        	                    System.out.println("1. Delete by Customer ID");
        	                    System.out.println("2. Delete by Email");
        	                    System.out.println("3. Delete by Mobile");
        	                    System.out.println("4. Exit to Main Menu");
        	                    System.out.print("Enter your choice: ");

        	                    int deleteChoice;
        	                    try 
        	                    {
        	                        deleteChoice = Integer.parseInt(sc.nextLine());
        	                    } 
        	                    catch (NumberFormatException e) 
        	                    {
        	                        System.out.println("❌ Invalid input. Please enter a number.");
        	                        continue;
        	                    }

        	                    switch (deleteChoice) 
        	                    {
        	                        case 1:
        	                            System.out.print("Enter Customer ID to delete: ");
        	                            try 
        	                            {
        	                                int id = Integer.parseInt(sc.nextLine());
        	                                customerDAO.deleteCustomerById(id);
        	                                System.out.println("✅ Customer deleted by ID.");
        	                            } 
        	                            catch (NumberFormatException e) 
        	                            {
        	                                System.out.println("❌ Invalid ID format.");
        	                            } 
        	                            catch (BankException e) 
        	                            {
        	                                System.out.println("❌ " + e.getMessage());
        	                            }
        	                            break;

        	                        case 2:
        	                            System.out.print("Enter Email to delete: ");
        	                            String delEmail = sc.nextLine();

        	                            if (!delEmail.matches("^[\\w.-]+@[\\w.-]+\\.[A-Za-z]{2,6}$")) 
        	                            {
        	                                System.out.println("❌ Invalid email format.");
        	                                break;
        	                            }

        	                            try 
        	                            {
        	                                customerDAO.deleteCustomerByEmail(delEmail);
        	                                System.out.println("✅ Customer deleted by Email.");
        	                            } 
        	                            catch (BankException e) 
        	                            {
        	                                System.out.println("❌ " + e.getMessage());
        	                            }
        	                            break;


        	                        case 3:
        	                            System.out.print("Enter Mobile to delete: ");
        	                            String delMobile = sc.nextLine();

        	                            if (!delMobile.matches("^\\d{10}$")) 
        	                            {
        	                                System.out.println("❌ Invalid mobile number. It should be 10 digits.");
        	                                break;
        	                            }

        	                            try 
        	                            {
        	                                customerDAO.deleteCustomerByMobile(delMobile);
        	                                System.out.println("✅ Customer deleted by Mobile.");
        	                            } 
        	                            catch (BankException e) 
        	                            {
        	                                System.out.println("❌ " + e.getMessage());
        	                            }
        	                            break;


        	                        case 4:
        	                            deleteMenu = false;
        	                            System.out.println("🔙 Returning to main menu...");
        	                            break;

        	                        default:
        	                            System.out.println("❌ Invalid delete option. Please try again.");
        	                    }
        	                }
        	                break;
        	                
        	            case 5:
        	                System.out.println("===== Create Account =====");

        	                System.out.print("Enter Customer ID: ");
        	                if (!sc.hasNextInt()) 
        	                {
        	                    System.out.println("❌ Invalid input. Customer ID must be a number.");
        	                    sc.nextLine(); // clear invalid input
        	                    break;
        	                }
        	                int customerId = sc.nextInt();
        	                sc.nextLine(); // clear buffer

        	                System.out.print("Enter Initial Balance: ");
        	                if (!sc.hasNextDouble()) 
        	                {
        	                    System.out.println("❌ Invalid input. Balance must be a number.");
        	                    sc.nextLine(); // clear invalid input
        	                    break;
        	                }
        	                double initialBalance = sc.nextDouble();
        	                sc.nextLine(); // clear buffer

        	                try 
        	                {
        	                    Customer customer1 = customerDAO.getCustomerById(customerId);
        	                    if (customer1 == null) 
        	                    {
        	                        System.out.println("❌ Customer not found.");
        	                    } 
        	                    else 
        	                    {
        	                        accountDAO.createAccount(customer1, initialBalance);
        	                        System.out.println("✅ Account created successfully.");
        	                    }
        	                } 
        	                catch (BankException e) 
        	                {
        	                    System.out.println("❌ " + e.getMessage());
        	                }
        	                break;
        	                
        	            case 6:
        	                System.out.println("===== Update Account Balance =====");

        	                System.out.print("Enter Account ID: ");
        	                if (!sc.hasNextInt()) 
        	                {
        	                    System.out.println("❌ Invalid input. Account ID must be a number.");
        	                    sc.nextLine(); // clear buffer
        	                    break;
        	                }
        	                int accountId = sc.nextInt();
        	                sc.nextLine(); // clear buffer

        	                System.out.print("Enter New Balance: ");
        	                if (!sc.hasNextDouble()) 
        	                {
        	                    System.out.println("❌ Invalid input. Balance must be a number.");
        	                    sc.nextLine(); // clear buffer
        	                    break;
        	                }
        	                double newBalance = sc.nextDouble();
        	                sc.nextLine(); // clear buffer

        	                try 
        	                {
        	                    accountDAO.updateAccountBalance(accountId, newBalance);
        	                    System.out.println("✅ Account balance updated successfully.");
        	                } 
        	                catch (BankException e) 
        	                {
        	                    System.out.println("❌ " + e.getMessage());
        	                }
        	                break;
        	                
        	            case 7:
        	                System.out.println("===== View Accounts =====");
        	                System.out.println("1. View All Accounts");
        	                System.out.println("2. View Account by Account ID");
        	                System.out.println("3. View Account by Customer ID");
        	                System.out.print("Choose an option: ");
        	                
        	                if (!sc.hasNextInt()) 
        	                {
        	                    System.out.println("❌ Invalid input. Please enter a number.");
        	                    sc.nextLine();
        	                    break;
        	                }

        	                int viewOption = sc.nextInt();
        	                sc.nextLine(); // clear buffer

        	                switch (viewOption) 
        	                {
        	                    case 1:
        	                        // View all accounts
        	                        try 
        	                        {
        	                            List<Account> accounts = accountDAO.getAllAccounts();
        	                            if (accounts.isEmpty()) 
        	                            {
        	                                System.out.println("No accounts found.");
        	                            } 
        	                            else 
        	                            {
        	                                for (Account acc : accounts) 
        	                                {
        	                                    System.out.println("Account ID: " + acc.getAccountId() +
        	                                                       ", Customer Name: " + acc.getCustomer().getName() +
        	                                                       ", Balance: " + acc.getBalance() +
        	                                                       ", Created At: " + acc.getCreatedAt());
        	                                }
        	                            }
        	                        } 
        	                        catch (BankException e) 
        	                        {
        	                            System.out.println("❌ " + e.getMessage());
        	                        }
        	                        break;

        	                    case 2:
        	                        System.out.print("Enter Account ID: ");
        	                        if (!sc.hasNextInt()) {
        	                            System.out.println("❌ Invalid Account ID.");
        	                            sc.nextLine();
        	                            break;
        	                        }
        	                        int accountId1 = sc.nextInt();
        	                        sc.nextLine();

        	                        try 
        	                        {
        	                            Account acc = accountDAO.getAccountById(accountId1);
        	                            if (acc == null) 
        	                            {
        	                                System.out.println("❌ Account not found.");
        	                            } 
        	                            else 
        	                            {
        	                                System.out.println("Account ID: " + acc.getAccountId() +
        	                                                   ", Customer Name: " + acc.getCustomer().getName() +
        	                                                   ", Balance: " + acc.getBalance() +
        	                                                   ", Created At: " + acc.getCreatedAt());
        	                            }
        	                        } 
        	                        catch (BankException e) 
        	                        {
        	                            System.out.println("❌ " + e.getMessage());
        	                        }
        	                        break;

        	                    case 3:
        	                        System.out.print("Enter Customer ID: ");
        	                        if (!sc.hasNextInt()) 
        	                        {
        	                            System.out.println("❌ Invalid Customer ID.");
        	                            sc.nextLine();
        	                            break;
        	                        }
        	                        int customerId1 = sc.nextInt();
        	                        sc.nextLine();

        	                        try 
        	                        {
        	                            Account acc = accountDAO.getAccountByCustomerId(customerId1);
        	                            if (acc == null) 
        	                            {
        	                                System.out.println("❌ Account not found for this customer.");
        	                            } 
        	                            else 
        	                            {
        	                                System.out.println("Account ID: " + acc.getAccountId() +
        	                                                   ", Customer Name: " + acc.getCustomer().getName() +
        	                                                   ", Balance: " + acc.getBalance() +
        	                                                   ", Created At: " + acc.getCreatedAt());
        	                            }
        	                        } 
        	                        catch (BankException e) 
        	                        {
        	                            System.out.println("❌ " + e.getMessage());
        	                        }
        	                        break;

        	                    default:
        	                        System.out.println("❌ Invalid option.");
        	                }
        	                break;
        	                
        	            case 8:
        	                System.out.println("===== Delete Account =====");
        	                System.out.println("1. Delete Account by Account ID");
        	                System.out.println("2. Delete Account by Customer ID");
        	                System.out.print("Choose an option: ");
        	                
        	                if (!sc.hasNextInt()) 
        	                {
        	                    System.out.println("❌ Invalid input. Please enter a number.");
        	                    sc.nextLine();
        	                    break;
        	                }

        	                int deleteOption = sc.nextInt();
        	                sc.nextLine(); // clear buffer

        	                switch (deleteOption) 
        	                {
        	                    case 1:
        	                        System.out.print("Enter Account ID: ");
        	                        if (!sc.hasNextInt()) 
        	                        {
        	                            System.out.println("❌ Invalid Account ID.");
        	                            sc.nextLine();
        	                            break;
        	                        }
        	                        int accountId1 = sc.nextInt();
        	                        sc.nextLine();

        	                        try 
        	                        {
        	                            accountDAO.deleteAccountById(accountId1);
        	                            System.out.println("✅ Account deleted successfully.");
        	                        } 
        	                        catch (BankException e) 
        	                        {
        	                            System.out.println("❌ " + e.getMessage());
        	                        }
        	                        break;

        	                    case 2:
        	                        System.out.print("Enter Customer ID: ");
        	                        if (!sc.hasNextInt()) 
        	                        {
        	                            System.out.println("❌ Invalid Customer ID.");
        	                            sc.nextLine();
        	                            break;
        	                        }
        	                        int customerId1 = sc.nextInt();
        	                        sc.nextLine();

        	                        try 
        	                        {
        	                            accountDAO.deleteAccountByCustomerId(customerId1);
        	                            System.out.println("✅ Account deleted successfully.");
        	                        } 
        	                        catch (BankException e) 
        	                        {
        	                            System.out.println("❌ " + e.getMessage());
        	                        }
        	                        break;

        	                    default:
        	                        System.out.println("❌ Invalid option.");
        	                }
        	                break;
        	                
        	            case 9:
        	                System.out.println("------ Deposit Money ------");

        	                int depositAccId;
        	                
        	                double depositAmount;
        	                

        	                // Validate Account ID input
        	                System.out.print("Enter Account ID: ");
        	                if (sc.hasNextInt()) 
        	                {
        	                    depositAccId = sc.nextInt();
        	                    sc.nextLine();
        	                } 
        	                else 
        	                {
        	                    System.out.println("❌ Invalid input. Account ID must be a number.");
        	                    sc.nextLine(); // clear the invalid input
        	                    break;
        	                }

        	                // Validate Deposit Amount input
        	                System.out.print("Enter Amount to Deposit: ");
        	                if (sc.hasNextDouble()) 
        	                {
        	                    depositAmount = sc.nextDouble();
        	                    sc.nextLine();
        	                } 
        	                else 
        	                {
        	                    System.out.println("❌ Invalid input. Amount must be a numeric value.");
        	                    sc.nextLine(); // clear the invalid input
        	                    break;
        	                }

        	                try 
        	                {
        	                    transactionDAO.deposit(depositAccId, depositAmount);
        	                    System.out.println("✅ Deposit successful.");
        	                } 
        	                catch (BankException e) 
        	                {
        	                    System.out.println("❌ " + e.getMessage());
        	                }
        	                break;
        	                
        	            case 10:
        	                System.out.println("=== Withdraw Money ===");
        	                try 
        	                {
        	                    System.out.print("Enter your Account ID: ");
        	                    if (!sc.hasNextInt()) 
        	                    {
        	                        System.out.println("Invalid Account ID. Please enter a number.");
        	                        sc.nextLine(); // clear buffer
        	                        break;
        	                    }
        	                    int accountId1 = sc.nextInt();
        	                    sc.nextLine();
        	                    System.out.print("Enter amount to withdraw: ");
        	                    if (!sc.hasNextDouble()) 
        	                    {
        	                        System.out.println("Invalid amount. Please enter a valid number.");
        	                        sc.nextLine(); // clear buffer
        	                        break;
        	                    }
        	                    double amount = sc.nextDouble();
        	                    sc.nextLine();
        	                    TransactionDAO transactionDAO1 = new TransactionDAO();
        	                    transactionDAO1.withdraw(accountId1, amount);

        	                    System.out.println("Withdrawal successful!");
        	                } 
        	                catch (BankException e) 
        	                {
        	                    System.out.println("Error: " + e.getMessage());
        	                } 
        	                catch (Exception e) 
        	                {
        	                    System.out.println("Something went wrong. Please try again.");
        	                    sc.nextLine(); // clear buffer
        	                }
        	                break;

        	            case 11:
        	                System.out.println("=== Transfer Funds ===");

        	                try 
        	                {
        	                    System.out.print("Enter source Account ID: ");
        	                    if (!sc.hasNextInt()) 
        	                    {
        	                        System.out.println("Invalid input. Please enter a numeric Account ID.");
        	                        sc.nextLine();
        	                        break;
        	                    }
        	                    int fromId = sc.nextInt();
        	                    sc.nextLine();
        	                    System.out.print("Enter destination Account ID: ");
        	                    if (!sc.hasNextInt()) 
        	                    {
        	                        System.out.println("Invalid input. Please enter a numeric Account ID.");
        	                        sc.nextLine();
        	                        break;
        	                    }
        	                    int toId = sc.nextInt();
        	                    sc.nextLine();
        	                    System.out.print("Enter amount to transfer: ");
        	                    if (!sc.hasNextDouble()) 
        	                    {
        	                        System.out.println("Invalid input. Please enter a valid amount.");
        	                        sc.nextLine();
        	                        break;
        	                    }
        	                    double amount = sc.nextDouble();
        	                    sc.nextLine();
        	                    TransactionDAO transactionDAO1 = new TransactionDAO();
        	                    transactionDAO1.transferFunds(fromId, toId, amount);

        	                    System.out.println("Funds transferred successfully!");
        	                } 
        	                catch (BankException e) 
        	                {
        	                    System.out.println("Error: " + e.getMessage());
        	                } 
        	                catch (Exception e) 
        	                {
        	                    System.out.println("Something went wrong.");
        	                    sc.nextLine(); // clear input
        	                }
        	                break;
        	                
        	            case 12:
        	                System.out.println("=== View Transactions ===");
        	                System.out.println("1. All Transactions");
        	                System.out.println("2. By Type (DEPOSIT, WITHDRAW, TRANSFER_IN, TRANSFER_OUT)");
        	                System.out.println("3. By Account ID");
        	                System.out.println("4. By Customer ID");
        	                System.out.println("5. Transaction By Date Range");
        	                
        	                System.out.print("Enter your choice: ");
        	                int choice12 = 0;
        	                if (sc.hasNextInt()) 
        	                {
        	                    choice12 = sc.nextInt();
        	                    sc.nextLine(); // clear newline
        	                } 
        	                else 
        	                {
        	                    System.out.println("Invalid input. Please enter a number.");
        	                    sc.nextLine();
        	                    break;
        	                }

        	                TransactionDAO txnDAO = new TransactionDAO();
        	                List<Transaction> transactions = null;

        	                switch (choice12) 
        	                {
        	                    case 1:
        	                        transactions = txnDAO.getAllTransactions();
        	                        break;

        	                    case 2:
        	                        System.out.print("Enter Transaction Type (DEPOSIT, WITHDRAW, TRANSFER_IN, TRANSFER_OUT): ");
        	                        String type = sc.nextLine().toUpperCase();
        	                        transactions = txnDAO.getTransactionsByType(type);
        	                        break;

        	                    case 3:
        	                        System.out.print("Enter Account ID: ");
        	                        if (sc.hasNextInt()) 
        	                        {
        	                            int accId = sc.nextInt();
        	                            transactions = txnDAO.getTransactionsByAccountId(accId);
        	                        } 
        	                        else 
        	                        {
        	                            System.out.println("Invalid Account ID.");
        	                            sc.nextLine();
        	                        }
        	                        break;

        	                    case 4:
        	                        System.out.print("Enter Customer ID: ");
        	                        if (sc.hasNextInt()) 
        	                        {
        	                            int custId = sc.nextInt();
        	                            transactions = txnDAO.getTransactionsByCustomerId(custId);
        	                        } 
        	                        else 
        	                        {
        	                            System.out.println("Invalid Customer ID.");
        	                            sc.nextLine();
        	                        }
        	                        break;
        	                        
        	                    case 5:
        	                        System.out.println("=== Transactions by Date Range ===");

        	                        System.out.print("Enter Account ID: ");
        	                        int accId14 = 0;
        	                        if (sc.hasNextInt()) 
        	                        {
        	                            accId14 = sc.nextInt();
        	                            sc.nextLine();
        	                        } 
        	                        else 
        	                        {
        	                            System.out.println("Invalid Account ID.");
        	                            sc.nextLine();
        	                            break;
        	                        }

        	                        try 
        	                        {
        	                            System.out.print("Enter Start Date-Time (yyyy-MM-dd HH:mm): ");
        	                            String startStr = sc.nextLine();
        	                            LocalDateTime startDate = LocalDateTime.parse(startStr.replace(" ", "T"));

        	                            System.out.print("Enter End Date-Time (yyyy-MM-dd HH:mm): ");
        	                            String endStr = sc.nextLine();
        	                            LocalDateTime endDate = LocalDateTime.parse(endStr.replace(" ", "T"));

        	                            TransactionDAO txnDao14 = new TransactionDAO();
        	                            List<Transaction> result = txnDao14.getTransactionsByDateRange(accId14, startDate, endDate);

        	                            if (result != null && !result.isEmpty()) 
        	                            {
        	                                System.out.println("Transactions between " + startDate + " and " + endDate + ":");
        	                                for (Transaction t : result) 
        	                                {
        	                                    System.out.println("ID: " + t.getTransactionId()
        	                                                     + " | Type: " + t.getType()
        	                                                     + " | Amount: " + t.getAmount()
        	                                                     + " | Time: " + t.getTransactionTime());
        	                                }
        	                            } 
        	                            else 
        	                            {
        	                                System.out.println("No transactions found for this range.");
        	                            }

        	                        } 
        	                        catch (Exception e) 
        	                        {
        	                            System.out.println("❌ Invalid date format. Use yyyy-MM-dd HH:mm");
        	                        }

        	                        break;


        	                    default:
        	                        System.out.println("Invalid choice.");
        	                        break;
        	                }

        	                if (transactions != null && !transactions.isEmpty()) 
        	                {
        	                    for (Transaction t : transactions) 
        	                    {
        	                        System.out.println("ID: " + t.getTransactionId() +
        	                                           " | Type: " + t.getType() +
        	                                           " | Amount: " + t.getAmount() +
        	                                           " | Account ID: " + t.getAccount().getAccountId() +
        	                                           " | Time: " + t.getTransactionTime());
        	                    }
        	                } 
        	                else if (transactions != null) 
        	                {
        	                    System.out.println("No transactions found.");
        	                }

        	                break;
        	                
        	            case 13:
        	                System.out.println("=== Mini Statement ===");
        	                System.out.print("Enter Account ID: ");
        	                int accId13 = 0;
        	                if (sc.hasNextInt()) 
        	                {
        	                    accId13 = sc.nextInt();
        	                    sc.nextLine();
        	                } 
        	                else 
        	                {
        	                    System.out.println("Invalid Account ID.");
        	                    sc.nextLine();
        	                    break;
        	                }

        	                System.out.print("How many recent transactions did you need: ");
        	                int limit = 0;
        	                if (sc.hasNextInt()) 
        	                {
        	                    limit = sc.nextInt();
        	                    sc.nextLine();
        	                } 
        	                else 
        	                {
        	                    System.out.println("Invalid number.");
        	                    sc.nextLine();
        	                    break;
        	                }

        	                TransactionDAO txnDao13 = new TransactionDAO();
        	                List<Transaction> miniStatement = txnDao13.getMiniStatement(accId13, limit);

        	                if (miniStatement != null && !miniStatement.isEmpty()) 
        	                {
        	                    System.out.println("Last " + limit + " Transactions for Account ID: " + accId13);
        	                    for (Transaction t : miniStatement) 
        	                    {
        	                        System.out.println("ID: " + t.getTransactionId()
        	                                         + " | Type: " + t.getType()
        	                                         + " | Amount: " + t.getAmount()
        	                                         + " | Time: " + t.getTransactionTime());
        	                    }
        	                } 
        	                else 
        	                {
        	                    System.out.println("No transactions found for this account.");
        	                }

        	                break;

        	            case 14:
        	                System.out.println("=== Deposit/Withdraw Summary ===");

        	                System.out.print("Enter Account ID: ");
        	                int accId15 = 0;
        	                if (sc.hasNextInt()) 
        	                {
        	                    accId15 = sc.nextInt();
        	                    sc.nextLine();
        	                } 
        	                else 
        	                {
        	                    System.out.println("Invalid Account ID.");
        	                    sc.nextLine();
        	                    break;
        	                }

        	                TransactionDAO txnDao15 = new TransactionDAO();
        	                Map<String, Double> summary = txnDao15.getDepositWithdrawSummaryByAccountId(accId15);

        	                System.out.println("Summary for Account ID: " + accId15);
        	                System.out.println("Total Deposits  : ₹ " + summary.getOrDefault("DEPOSIT", 0.0));
        	                System.out.println("Total Withdrawals: ₹ " + summary.getOrDefault("WITHDRAW", 0.0));
        	                break;

        	                
        	                case 0:
        	                    System.out.println("🚪 Exiting...");
        	                    return;

        	                default:
        	                    System.out.println("❌ Invalid choice. Try again.");
        	            }
        	        }

        	    } 
        	    catch (BankException e) 
        	    {
        	        System.out.println("❌ " + e.getMessage());
        	    }
        	    break;
        	    
        	case 3:
                System.out.println("🚪 Exiting...");
                return;
        	    
			default:
				System.out.println("❌ Invalid choice. Try again.");
				break;
			}
        }
    }
}
