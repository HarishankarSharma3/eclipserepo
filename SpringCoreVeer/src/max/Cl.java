package max;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Cl {
	public static void main(String[] args) throws Exception {
		
		/*Resource r=new ClassPathResource("spring-core.xml");
		BeanFactory bf=new XmlBeanFactory(r);*/
		
	ApplicationContext bf=new ClassPathXmlApplicationContext("max/spring-core.xml");
		A a=(A) bf.getBean("ob");
		a.m1();
		B bbb=(B) bf.getBean("b");
		bbb.m2();
		
	}

}
