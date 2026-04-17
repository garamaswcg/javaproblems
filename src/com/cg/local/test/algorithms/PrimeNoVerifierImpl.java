package com.cg.local.test.algorithms;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class PrimeNoVerifierImpl implements PrimeNoVerifier {

    public static void main(String[] args) throws Exception {
        try {
            PrimeNoVerifierImpl primeNoVerifierImpl = new PrimeNoVerifierImpl();
            System.out.println("IsPrime No " + primeNoVerifierImpl.isNoPrime(2520));
            System.out.println(" ");
            primeNoVerifierImpl.getNumbersDivided(2520).forEach(System.out::println);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }

    public boolean isNoPrime(int no) throws Exception {
        if (no < 2)
            throw new Exception("Please Enter number above 1");
        boolean isPrimeNumber = true;
        int halfOfNum = no / 2;
        if (halfOfNum > 1) //For 2 and 3 halfOfNum == 1, hence this check
            isPrimeNumber = IntStream.rangeClosed(2, halfOfNum)
                    .noneMatch(num -> no % num == 0);
        return isPrimeNumber;
    }

    public List<Integer> getNumbersDivided(int no) throws Exception {
        if (no < 2)
            throw new Exception("Please Enter number above 1");
        List<Integer> diviserList = new ArrayList<>();
        diviserList.add(Integer.valueOf(no));
        int halfOfNum = no/2;
        if(halfOfNum>1)
            diviserList = IntStream.rangeClosed(2,halfOfNum)
                    .filter(num->no%num==0)
                    .boxed()
                    .collect(Collectors.toList());
        return diviserList;
    }

}

