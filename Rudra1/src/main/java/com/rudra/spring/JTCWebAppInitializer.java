package com.rudra.spring;



import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;


public class JTCWebAppInitializer extends AbstractAnnotationConfigDispatcherServletInitializer{
		
	@Override
	protected Class<?>[]getRootConfigClasses(){
		System.out.println("GetRootConfigClasses******");
		//Class cls[]= {JTCwebConfig.class};
		
		return new Class[] {JTCwebConfig.class};
	}
	 
	
	@Override
	
	protected Class<?>[] getServletConfigClasses(){
		System.out.println("gerServletConfigClasses");
		
		return new Class[] {JTCwebConfig.class};
}


	@Override
	protected String[] getServletMappings() {
		System.out.println("gerServletMappings*****");
		
		return new String[] {"*.jtc"} ; 
	}
}