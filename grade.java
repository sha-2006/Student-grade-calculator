import java.util.Scanner;
class grade{
public static void main(String[] args){
  Scanner sc=new Scanner(System.in);
  int subjects=5;
  int[] marks=new int[5];
  float average;
  int total=0;
  System.out.println("Enter the 5 subjects marks:");
  for(int i=0;i<5;i++){
    marks[i]=sc.nextInt();
    total=total+marks[i];
  }
  average=(float)total/subjects;
  System.out.println("total marks:"+total);
  System.out.println("Average is:"+average);
char grade;
  if(average>=90){
         grade='A';}
  else if(average>=80){
        grade='B';}
  else if(average>=70){
    grade='C';}
  else if(average>=60){
     grade='D';}
  else if(average>=50){
    grade='E';}
  else{
      grade='F';}
System.out.println("Grade is:"+grade);
}
}
