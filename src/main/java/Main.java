import java.sql.DriverManager;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args){

        try {
            var connection= DriverManager.getConnection("jdbc:sqlite:task.db");
            String createDatabasesql="create table if not exists TASK(id INTEGER PRIMARY KEY AUTOINCREMENT,name TEXT NOT NULL)";
            var statement=connection.createStatement();
            statement.execute(createDatabasesql);


            //insert....(name) values (?)
            String insertstatement="insert into TASK (name) values (?)";
            var prepareStatement=connection.prepareStatement(insertstatement);
            prepareStatement.setString(1,"learning javaScript");
            prepareStatement.execute();

            //update task...set...where...
            String updateStatement="update TASK set name=? where name='Learning python'";
            prepareStatement=connection.prepareStatement(updateStatement);
            prepareStatement.setString(1,"Finished with python");
            prepareStatement.execute();

            //delete from...
            String deletestatement="delete from TASK where name='Learning c#'";
            statement.execute(deletestatement);

            String readall="select * from TASK";
            var all=statement.executeQuery(readall);
            while (all.next()){
                System.out.println("task is :"+all.getString("name"));
            }


            statement.close();
            prepareStatement.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
