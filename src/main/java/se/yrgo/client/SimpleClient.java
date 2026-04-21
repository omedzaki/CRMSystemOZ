package se.yrgo.client;

import java.util.ArrayList;
import java.util.Collection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import se.yrgo.domain.Action;
import se.yrgo.domain.Call;
import se.yrgo.domain.Customer;
import se.yrgo.services.calls.CallHandlingService;
import se.yrgo.services.customers.CustomerManagementService;

public class SimpleClient {

    public static void main(String[] args) throws Exception {
        ApplicationContext container = new ClassPathXmlApplicationContext("application.xml");

        CustomerManagementService customerManagement =
                (CustomerManagementService) container.getBean("customerManagement");

        CallHandlingService callHandling =
                (CallHandlingService) container.getBean("callHandling");

        Customer customer = new Customer("OB74", "Fargo Ltd", "test@fargo.com", "0701234567", "some notes");
        customerManagement.newCustomer(customer);

        Call call = new Call("Test call");

        Collection<Action> actions = new ArrayList<>();
        actions.add(new Action("Follow up", new java.util.GregorianCalendar(), "Omed"));

        callHandling.recordCall("OB74", call, actions);

        System.out.println(customerManagement.getFullCustomerDetail("OB74"));
        System.out.println(customerManagement.getFullCustomerDetail("OB74").getCalls());
        System.out.println("Call and actions recorded successfully!");
    }
}