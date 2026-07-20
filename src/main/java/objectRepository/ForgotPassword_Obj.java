package objectRepository;

import org.openqa.selenium.By;

public class ForgotPassword_Obj {
	
	//Ele
		public By Ele_FilmPage() {
			return By.xpath("//nav[@class='navbar navbar-expand-md navbar-dark bg-white']");
			}

		//Img
		public By Img_SnipImg(String text){ 
			return By.xpath("(//img[@alt='"+text+"'])[1]");  
			} 

}
