package com.example.main;

import com.example.HelloBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[]args){
           ApplicationContext context= new ClassPathXmlApplicationContext("applicationContext.xml");
   Object o =context.getBean("helloBean");
        HelloBean helloBean=(HelloBean) o;
        String str= helloBean.sayToHelloUser("Pavankumar");
        System.out.println(str);
    }
}
