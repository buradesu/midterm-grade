/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package printgrades;

/**
 *
 * @author sivagamasrinivasan
 */



public class Grades {

  public enum Grade {
    A,
    A_PLUS,
    B,
    C,
    INVALID;
    public static Grade toGrade(String string) {
                for (Grade grade : Grade.values()) {
                if (grade.toString().equals(string.trim().toUpperCase())) {
                    return grade;
                }
                }
        return Grade.INVALID;
    }
  }
  public void gradeDetail(Grade code)
{
  switch(code)
        {
        case A_PLUS: System.out.println("EXCELLENT");
        break;
        case A: System.out.println("VERY GOOD");
        break;
        case B:
        System.out.println("GOOD");
        break;
        case C: 
            System.out.println("SATISFACTORY");
        break;
        case INVALID:
         System.out.println("NOT VALID CODE");
        break;
        }
}
}
