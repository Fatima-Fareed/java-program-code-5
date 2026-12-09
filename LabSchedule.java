import java.util.Scanner;
public class LabSchedule{
	public static void main(String []args){
	Scanner input = new Scanner(System.in);
	boolean isValid = true;
	int day1 = 0, lab1 = 0, inst1 = 0, start1 = 0, end1 = 0;
	int day2 = 0, lab2 = 0, inst2 = 0, start2 = 0, end2 = 0;
	int day3 = 0, lab3 = 0, inst3 = 0, start3 = 0, end3 = 0;
	int day4 = 0, lab4 = 0, inst4 = 0, start4 = 0, end4 = 0;
	System.out.println("Enter detail for Session 1:");
	System.out.println("Day: ");
	 day1 =input.nextInt();
	System.out.println("Lab Number: ");
	 lab1 = input.nextInt();
	System.out.println("Instructor ID: ");
	 inst1 = input.nextInt();
	System.out.println("Starting hour: ");
	 start1 = input.nextInt();
	System.out.println("Ending hour: ");
	 end1 = input.nextInt();
	

	if(day1 < 1|| day1 > 5 || lab1 < 1 || lab1 > 3 ||inst1 <1 ||inst1 >10||
start1 < 8 || start1 > 17 || end1 < 9 || end1 > 18 || end1 <= start1){
		System.out.println("Invalid input for Session 1! ");
	isValid = false;
	}

	if(isValid){
		System.out.println("Enter detail for Session 2:");
	System.out.println("Day: ");
	 day2 =input.nextInt();
	System.out.println("Lab Number: ");
	 lab2 = input.nextInt();
	System.out.println("Instructor ID: ");
	 inst2 = input.nextInt();
	System.out.println("Starting hour: ");
	 start2 = input.nextInt();
	System.out.println("Ending hour: ");
	 end2 = input.nextInt();
	

	if(day2 < 1|| day2 > 5 || lab2 < 1 || lab2 > 3 ||inst2 <1 ||inst2 >10||
start2 < 8 || start2 > 17 || end2 < 9 || end2 > 18 || end2 <= start2){
		System.out.println("Invalid input for Session 2! ");
	isValid = false;
	}
}

if(isValid){
		System.out.println("Enter detail for Session 3:");
	System.out.println("Day: ");
	 day3 =input.nextInt();
	System.out.println("Lab Number: ");
	 lab3 = input.nextInt();
	System.out.println("Instructor ID: ");
	 inst3 = input.nextInt();
	System.out.println("Starting hour: ");
	 start3 = input.nextInt();
	System.out.println("Ending hour: ");
	 end3 = input.nextInt();
	

	if(day3 < 1|| day3 > 5 || lab3 < 1 || lab3 > 3 ||inst3 <1 ||inst3 >10||
start3 < 8 || start3 > 17 || end3 < 9 || end3 > 18 || end3 <= start3){
		System.out.println("Invalid input for Session 3! ");
	isValid = false;

	}
}

if(isValid){
		System.out.println("Enter detail for Session 4:");
	System.out.println("Day: ");
	 day4 =input.nextInt();
	System.out.println("Lab Number: ");
	 lab4 = input.nextInt();
	System.out.println("Instructor ID: ");
	 inst4 = input.nextInt();
	System.out.println("Starting hour: ");
	 start4 = input.nextInt();
	System.out.println("Ending hour: ");
	 end4 = input.nextInt();
	

	if(day4 < 1|| day4 > 5 || lab4 < 1 || lab4 > 3 ||inst4 <1 ||inst4 >10||
start4 < 8 || start4 > 17 || end4 < 9 || end4 > 18 || end4 <= start4){
		System.out.println("Invalid input for Session 4! ");
	isValid = false;
	}	
}
	if(isValid){
System.out.println("Checking Timetable Conflicts.");
	boolean anyConflict = true; 
	if(day1 == day2 && start1< end2 && start2 < end1 && lab1 == lab2 && inst1 == inst2){
	System.out.println("Session 1 and Session 2: Both");
	anyConflict = true;
}
		else if(day1 == day2 && start1< end2 && start2 < end1 &&lab1 == lab2){
	System.out.println("Session 1 ans Session 2: Lab Conflict");
	anyConflict = true;
}
		else if(day1 == day2 && start1< end2 && start2 < end1 && inst1 == inst2){
	System.out.println("Session 1 and Session 2: Instructor Conflict");
	anyConflict = true;
}
		else {
System.out.println("Session 1 and Session 2: No Conflict");
}




if(day1 == day3 && start1< end3 && start3 < end1 && lab1 == lab3 && inst1 == inst3){
	System.out.println("Session 1 and Session 3: Both");
	anyConflict = true;
}
		else if(day1 == day3 && start1< end3 && start3 < end1 && lab1 == lab3){
	System.out.println("Session 1 and Session 3: Lab Conflict");
	anyConflict = true;
}
		else if(day1 == day3 && start1< end3 && start3 < end1 && inst1 == inst2){
	System.out.println("Session 1 and Session 3: Instructor Conflict");
	anyConflict = true;
}
		else {
System.out.println("Session 1 and Session 3: No Conflict");
}



if(day1 == day4 && start1< end4 && start4 < end1 && lab1 == lab4 && inst1 == inst4){
	System.out.println("Session 1 and Session 4: Both");
	anyConflict = true;
}
		else if(day1 == day4 && start1< end4 && start4 < end1 && lab1 == lab4){
	System.out.println("Session 1 and Session 4: Lab Conflict");
	anyConflict = true;
}
		else if(day1 == day4 && start1 < end4 && start4 < end1 && inst1 == inst4){
	System.out.println("Session 1 and Session 4: Instructor Conflict");
	anyConflict = true;
}
		else {
System.out.println("Session 1 and Session 4: No Conflict");
}



if(day2 == day3 && start2< end3 && start3 < end2 && lab2 == lab3 && inst2 == inst3){
	System.out.println("Session 2 and Session 3: Both");
	anyConflict = true;
}
		else if(day2 == day3 && start2< end3 && start3 < end2 && lab2 == lab3){
	System.out.println("Session 2 ans Session 3: Lab Conflict");
	anyConflict = true;
}
		else if(day2 == day3 && start2< end3 && start3 < end2 && inst2 == inst3){
	System.out.println("Session 2 and Session 3: Instructor Conflict");
	anyConflict = true;
}
		else {
System.out.println("Session 2 and Session 3: No Conflict");
}


if(day2 == day4 && start2< end4 && start4 < end2 && lab2 == lab4 && inst2 == inst4){
	System.out.println("Session 2 and Session 4: Both");
	anyConflict = true;
}
		else if(day2 == day4 && start2< end4 && start4 < end2 && lab2 == lab4){
	System.out.println("Session 2 and Session 4: Lab Conflict");
	anyConflict = true;
}
		else if(day2 == day4 && start2< end4 && start4 < end2 && inst2 == inst4){
	System.out.println("Session 2 and Session 4: Instructor Conflict");
	anyConflict = true;
}
		else {
System.out.println("Session 2 and Session 4: No Conflict");
}



if(day3 == day4 && start3< end4 && start4 < end3 && lab3 == lab4 && inst3 == inst4){
	System.out.println("Session 3 and Session 4: Both");
	anyConflict = true;
}
		else if(day3 == day4 && start3< end4 && start4 < end3 && lab3 == lab4){
	System.out.println("Session 3 and Session 4: Lab Conflict"); 
	anyConflict = true;
}
		else if(day3 == day4 && start3< end4 && start4 < end3 && inst3 == inst4){
	System.out.println("Session 3 and Session 4: Instructor Conflict");
	anyConflict = true;
}
		else {
System.out.println("Session 3 and Session 4: No Conflict");
}



if(anyConflict){
System.out.println("Times Conflicts Detected.");
}
else{
System.out.println("The laboratory timetable conflict-free.");
}
	}

		}
	
}
