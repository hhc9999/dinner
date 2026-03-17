package com.order.order;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Scanner;

@SpringBootTest
public class orderTest {

    public String orderTest(){
        int num=0;
        Scanner sc=new Scanner(System.in);

        System.out.println("请输入数字：");
        num=sc.nextInt();

        System.out.println("胡怀志吃了"+num+"斤屎");
        return "nb";
    }
}
