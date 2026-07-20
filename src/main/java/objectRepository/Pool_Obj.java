package objectRepository;

import org.openqa.selenium.By;

public class Pool_Obj {
	
	//Btn
		public By Btn_Home(String id) { return By.xpath("//option[@value='"+id+"']");}
		public By Btn_select(String id) { return By.xpath("//li[@title='"+id+"']");}
		public By Btn_Create(String path,String Field) { return By.xpath("//button[@type='"+path+"']/..//button[text()='"+Field+"']");}
		public By Btn_PoolDots(String text) {return By.xpath("//a[text()='"+text+"']/../../..//button[@id='dropdownMenuButton1']"); }
		public By Btn_ButtonCreate(String pool) {return By.xpath("//button[@class='"+pool+"']");}
		public By Btn_PoolUpdate(String text) {return By.xpath("//div[@class='modal-footer border-0 flex-column1']//button[text()='"+text+"']"); }
		public By Btn_MultiDropdown() {return By.xpath("//div[@class='games-selecting-div']//button[@id='dropdownMenuButton1']");}
		public By Btn_OpenPool(String poolname) {return By.xpath("//a[text()='"+poolname+"']");}
		public By okButton(String text) {  return By.xpath("//button[normalize-space()='"+text+"']");}  
		public By poolName() { return By.xpath("(//td[contains(@class,'future_game_collapse')]//a)[1]");}	       
	    public static By Btn_MyPool() { return By.xpath("//button[contains(@id,'my_pool')]"); }
	    public static By Btn_PoolName() { return By.xpath("//button[contains(@id,'pool_game_name')]");}
	    public static By Lnk_LatestPool() {  return By.xpath("(//a[contains(@href,'poolFilm?pool_id')])[1]"); }
	    public static By addGameButton(String text) {  return By.xpath("//span[normalize-space()='" + text + "']");}
	    public static By PoolGameName(String id) { return By.xpath("//input[@id='" + id + "']"); }
	    public static By PoolGameVideo(String id) {return By.xpath("//input[@id='" + id + "']");}
	        
	    public static By Btn_Create(String text) {return By.xpath("//button[normalize-space()='" + text + "']");}
	    public static By Txt_PoolGame(String gameName) { return By.xpath("//div[contains(@class,'today')]//*[normalize-space()='" + gameName + "']");}
	       
	    public static By Btn_PoolDropdown(String poolName) {
	        return By.xpath(
	            "//tr[.//a[normalize-space()='" + poolName + "']]//button[contains(@class,'dropdown-toggle')]"
	        );
	    }
	    public static By Drp_MenuOption(String text) {
	        return By.xpath("//div[contains(@class,'dropdown-menu') and contains(@class,'show')]//a[contains(@class,'dropdown-item') and normalize-space()='" + text + "']");
	    }
	    public static By Btn_Confirmation(String text) { return By.xpath("//button[normalize-space()='" + text + "']");}
	       
	    public static By Txt_SuccessMessage(String text) {
	        return By.xpath("//div[contains(@class,'swal-text') and normalize-space()='" + text + "']");
	    }
	  
		
		//Ele
		public By Ele_CreatePool(String Field) { return By.xpath("//h5[text()='"+Field+"']");}
		public By Ele_PoolTypeDropDown(String Path) { return By.xpath("//select[@id='"+Path+"']");}

		public By Ele_SelectPoolType(String field) { return By.xpath("//option[text()='"+field+"']");}
		public By Ele_PoolTitle(String text) { return By.xpath("//th[text()='"+text+"']"); }
		public By Ele_PoolPopUp(String text) { return By.xpath("//a[text()='"+text+"']/../..//a[text()='Edit']"); }
		public By Ele_PoolLeftMenuOptions(String PoolName, String Option) { return By.xpath("//a[text()='"+PoolName+"']/../../..//td//div//li//a[text()='"+Option+"']"); }
		public By Ele_PoolDeleteConfirmationPopUp(String text) { return By.xpath("//div[contains(text(),'"+text+"')]"); }
		public By Ele_DropdownOptions() { return By.xpath("//div[@class='dropdown-menu dropdown-menu-center show']//ul[@class='left-menu-list']");}
		public By Ele_DropdownOptionsClick(String text) { return By.xpath("//div[@class='dropdown-menu dropdown-menu-center show']//ul[@class='left-menu-list']//a[text()='"+text+"']");}
		public By Ele_MoveToPoolPopUp(String text) { return By.xpath("//h5[text()='"+text+"']");}
		public By Ele_SelectPool(String poolname) { return By.xpath("//label[contains(normalize-space(text()), '"+poolname+"')]//span[@class='checkmark']");}
		public By Btn_CREATE(String text1, String text){return By.xpath("//div[@class='"+text1+"']//button[text()='"+text+"']");}
		//Ddl
		public By Ddl_TeamDropdwn(String text)  { return By.xpath("//select[@class='"+text+"']");  } 
		public By Ddl_PoolMenu(String text) { return By.xpath("//div[@class='dropdown-menu dropdown-menu-center show']/..//ul[@class='"+text+"']"); }
		public By Ddl_CreatePool(String create) {return By.xpath("//h5[@id='"+create+"']");}


}
