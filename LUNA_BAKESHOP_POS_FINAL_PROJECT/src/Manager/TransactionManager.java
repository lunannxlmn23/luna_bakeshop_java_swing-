package Manager;

import Model.Transaction;

import java.util.ArrayList;

//manage lists of all transactions
public class TransactionManager {
    private ArrayList<Transaction> transactions;//stores transactions objects

    public TransactionManager() {
        transactions = new ArrayList<>();//creates empty list of transaction
    }

    public void addTransaction(Transaction t) {
        transactions.add(t);//methods to add a transaction to the list
    }

    public ArrayList<Transaction> getTransactions() {
        return transactions;//return lists of transactions
    }

    //finds all transactions that contains the given date
    public ArrayList<Transaction> searchByDate(String date) {
        ArrayList<Transaction> result = new ArrayList<>();//create new list 
        for(Transaction t : transactions){//loops through each transactions
        	//if transaction date contains given date, add it to result
            if(t.getDate().contains(date)) result.add(t);
        }
        return result;//return result list
    }

    //calculate total sales for that date
    public double totalSalesByDate(String date) {
        double total = 0;
        //loops through all transactions returned by searchbyDate
        for(Transaction t : searchByDate(date)){
            total += t.getTotalAmount();//adds each transaction's total amount
        }
        return total;//returns final value
    }

    // ADDED: Remove transaction by ID method
    public boolean removeTransaction(int transactionId) {
    	//loops through the list
        for (int i = 0; i < transactions.size(); i++) {
        	//if transaction ID match
            if (transactions.get(i).getId() == transactionId) {
                transactions.remove(i);
                return true;
            }
        }
        return false;//if none match
    }

    // ADDED: Remove all transactions for a specific date
    public int removeTransactionsByDate(String date) {
        int count = 0;
        //loop backwards 
        for (int i = transactions.size() - 1; i >= 0; i--) {
        	//if date matches
            if (transactions.get(i).getDate().contains(date)) {
                transactions.remove(i);
                count++;
            }
        }
        return count;//how many were removed
    }
}
