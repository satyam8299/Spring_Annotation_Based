package cs.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import cs.stud.Stud;
import cs.repo.Studrepo;

public class SpringAnno{
	public static void main(String[] args) {

        ApplicationContext a =
                new AnnotationConfigApplicationContext(Studrepo.class);

        Stud s = (Stud) a.getBean("stud");
        s.display();
    }
}

