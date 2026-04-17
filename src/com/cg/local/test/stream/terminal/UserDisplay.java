package com.cg.local.test.stream.terminal;

import com.cg.local.test.vo.Users;
import java.util.List;
import java.util.stream.Collectors;

public class UserDisplay {

    public static void main(String args[]) {
        List<String> emailList = getUsers().stream()
                .map(a-> a.getEmails())
                .flatMap(List::stream)
                .collect(Collectors.toList());
        System.out.println(emailList);
    }

    private static List<Users> getUsers() {
        List<Users> usersList = List.of(
                new Users("Manoj", List.of("manoj@gmail.com", "manoj@company.com")),
                new Users("Ravi", List.of("ravi@gmail.com")),
                new Users("Asha", List.of("asha@gmail.com", "asha@corp.com"))
        );
        return  usersList;
    }

}
