package com.cg.local.test.vo;

import java.util.List;

public class Users {
    String name;
    List<String> emails;

    public Users(String name, List<String> emails) {
        this.name = name;
        this.emails = emails;
    }

    public List<String> getEmails() {
        return emails;
    }
}
