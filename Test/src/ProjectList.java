import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ProjectList {
   List<projectObj> projectObjsList = new ArrayList<>();

   Scanner inscan = new Scanner(System.in);
    public void createproj(){
       int inputID = projectObjsList.size();
       System.out.println("input name ↓");
       String inputName = inscan.nextLine();
       System.out.println("input project contente ↓");
       String inputContent = inscan.nextLine();
       projectObjsList.add(new projectObj(inputID, inputName, inputContent));
    }
    public void viewProj(){
       for(int a = 0; a < projectObjsList.size(); a++){
          System.out.print(projectObjsList.get(a));
       }
    }
    //\\
   public class projectObj{
      int ProjID;
      String ProjName;
      String ProjContent;

      public projectObj(int projid, String projName, String projcontent){
         ProjContent = projcontent;
         ProjID = projid;
         ProjName = projName;
      }
      public String toString(){
         return "ID = " + ProjID + " Name = " + ProjName + " : " + ProjContent;
      }
   }
}
