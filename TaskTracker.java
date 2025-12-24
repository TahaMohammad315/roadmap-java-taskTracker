import java.time.*;
public class TaskTracker{
    public static class Task{
		int id;
		String description;
		String status;
		LocalDateTime createdAt;
		LocalDateTime updatedAt;

		public Task(int id,String description){
			this.id = id;
			this.description = description;
			this.status = "todo";
			createdAt = LocalDateTime.now();
			updatedAt = LocalDateTime.now();
		}
		public String getLine(){
			String line = ""+id+"|"+status+"|"+description+"|"+createdAt.toString()+"|"+updatedAt.toString();
			return line;
		}
	}

	public static void main(String[] args){
         

		if(args.length > 0){

	        String command = args[0];
	        System.out.println("arg 0 is "+ command);

	        switch(command){
		        case "list":
		            list();
		        break;
				
		        case "delete":
		            delete();
		        break;

		        case "update":
		            update();
		        break;

		        case "add":
		            add(args);
		        break;
		    }
	    }else {
	        System.out.println("Task tracker <command> ");
	    }
    }
    public static void list(){
    	System.out.println("list function");
    }
    public static void delete(){
	    System.out.println("delete function");
    }

    public static void update(){
	    System.out.println("update function");
	}
	
    public static void add(String[] args){
	    System.out.println("add function");
		if( args.length > 1){
			String TaskDescription = args[1];
			Task task = new Task(1,TaskDescription);
			
			System.out.println("a task have been added : "+task.getLine());			


		}else{ 
			System.out.println("TaskTracker add <task description>");
		}

	}
}


