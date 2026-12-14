package com.edutech.progressive.service.impl;
import com.edutech.progressive.entity.Accounts;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;


public class AccountServiceImplArraylist {
    public class AccountServiceImplArrayList {

    private List<Accounts> accountsList = new ArrayList<>();

    public AccountServiceImplArrayList() {
    }

    public List<Accounts> getAllAccounts() {
        return accountsList;
    }

    public List<Accounts> getAllAccountsSortedByBalance() {
        List<Accounts> sortedList = new ArrayList<>(accountsList);
        Collections.sort(sortedList);
        return sortedList;
    }

    public int addAccount(Accounts accounts) {
        accountsList.add(accounts);
        return accountsList.size();
    }

    public void emptyArrayList() {
        accountsList = new ArrayList<>();
    }
}
}