package org.example;


import config.ComponentScanConfig;
import data_access.StudentDao;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import service.StudentManagement;
import service.StudentManagementConsoleImpl;
import services.ScannerInputService;
import services.UserInputService;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(ComponentScanConfig.class, ScannerInputService.class, StudentManagementConsoleImpl.class);

        UserInputService userInputService = context.getBean(UserInputService.class);

        StudentDao studentDao = context.getBean(StudentDao.class);

        StudentManagement management = context.getBean(StudentManagement.class);
    }
}