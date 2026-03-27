package AdminService;
import BorrowerService.Borrower;
import LibraryService.Library;
import LibraryService.User;

public class Admin extends User {

      private Library libDao;


      public Admin(String name , String emailaddress , String password){
          super(name, emailaddress , password);
          if(this.libDao == null) this.libDao = Library.getInstance();
      }

      public Admin(){
      }

      public void addAdmin(String name , String emailAddress , String password){
          try {
              Admin temp = new Admin(name, emailAddress, password);
              libDao.addAdmin(temp);
              System.out.println("Admin Added Successfully");
          }catch (Exception e){
              System.out.println(e.getMessage());
          }
      }

      public void addBorrower(String name , String emailAddress , String password){
        try {
            Borrower temp = new Borrower(name, emailAddress, password);
            libDao.addBorrower(temp);
            System.out.println("Borrower Added Successfully !");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
      }

      public void removeBorrower(String emailAddress){
          try{
              Borrower toRemove = null;
              for(Borrower iter : libDao.getBorrowers()){
                  if(iter.getEmailAddress().equals(emailAddress)){
                      toRemove = iter;
                      break;
                  }
              }
              if(toRemove == null){
                  System.out.println("No borrower exists with given Email Id");
                  return;
              }
              libDao.removeBorrower(toRemove);
          }catch (Exception e){
              System.out.println(e.getMessage());
          }
      }
}
