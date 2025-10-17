
public class Task {
	String title;
	String deadline;
	int priority;//1=低,2=中,3=高
	
	public Task() {
		title = "未設定";
		deadline = "未定";
		priority = -1;
		System.out.println("未設定のタスクを作成しました");
	}
	
	public Task(String title) {
		this.title = title;
		this.deadline = "未定";
		this.priority = -1;
	}
	
	public Task(int priority) {
		this.title = "未設定";
		this.deadline = "未定";
		this.priority = priority;
	}
	
	public Task(String title,int priority) {
		this.title = title;
		this.deadline = "未定";
		this.priority = priority;
	}
	
	public Task(String title,String deadline) {
		this.title = title;
		this.deadline = deadline;
		this.priority = -1;
	}
	
	public Task(String title,String deadline,int priority) {
		this.title = title;
		this.deadline = deadline;
		this.priority = priority;
	}
	
	public void showTask() {
		System.out.println("【タスク】" + title + 
				" / 締め切り: " + deadline + 
				" / 優先度: " + priority);
	}
}
