
public class Main {

	public static void main(String[] args) {
		
		Task task1 = new Task();
		Task task2 = new Task();
		
		task1.title = "環境データベースⅠ課題";  
        	task1.deadline = "10 ⽉ 18 ⽇"; 
        	task1.priority = 3; 

        	task2.title = "環境プログラミングⅠ課題";  
        	task2.deadline = "10 ⽉ 30 ⽇"; 
        	task2.priority = 1;
         
        	Task task3 = new Task("Javaブロンズ資格試験勉強","12月31日",3);
 		Task task4 = new Task("大学祭準備","10月30日",2);
		
		task1.showTask();
		task2.showTask();
		task3.showTask();
		task4.showTask();
	}

}
