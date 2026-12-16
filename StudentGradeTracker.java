package com.codealpha.studentgradetracker;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		ArrayList <String> names = new ArrayList<>();
		ArrayList <Integer> marks = new ArrayList<>();
		ArrayList <String> grades = new ArrayList<>();
		
		System.out.println("Enter number of students : ");
		int n = sc.nextInt();
		sc.nextLine();
		
		for(int i = 0; i < n; i++) {
			
			System.out.print("Enter Student Name : ");
			String name = sc.nextLine();
			
			int mark;
			
			while(true) {
				
				System.out.println("Entudent Marks(0-100) :");
				mark = sc.nextInt();
				sc.nextLine();
				
				if(mark >= 0 && mark <= 100) {
					break;
				}else {
					
					System.out.println("Invalid Marks!! Enter marks between 0 and 100");
				}
			}
			
			names.add(name);
			marks.add(mark);
		}
		
		System.out.println("--------------------------------------------------");
		
		System.out.println("======== STUDENT GRADE TRACKER =========");
		
		for(int i = 0; i < names.size(); i++) {
			
			int mark = marks.get(i);
			String grade = "";
			
			if(mark >= 90 && mark <= 100) {
				grade = " A+ ";
			}
			else if(mark >= 80) {
				grade = " A ";
			}
			else if(mark >= 70) {
				grade = " B ";
			}
			else if(mark >= 60) {
				grade = " C ";
			}
			else if (mark >= 0){
				grade = " FAIL ";
			}
			else {
				grade = " Invalid Marks ";
			}
			
			grades.add(grade);
			
			System.out.println("--------------------------------------");
			
			
			System.out.println("Student Name : " + names.get(i));
			System.out.println("Student Marks : " + mark);
			System.out.println("Student Grade : " + grade);
			
		}
		
		
		System.out.println("-------------------------------------------");
		
		
		int sum = 0;
		
		for(int j=0; j<marks.size(); j++) {
			sum = sum + marks.get(j);
		}
		
		double average = (double)sum/marks.size();
		
		System.out.println("Total Marks" + sum);
		System.out.println("Average Marks" + average);
		
		int highest = marks.get(0);
		int lowest = marks.get(0);
		
		int highestIndex = 0;
		int lowestIndex = 0;
		
		for(int k = 1; k < marks.size(); k++) {
			if(marks.get(k) > highest) {
				highest = marks.get(k);
				highestIndex = k;
			}
			
			if(marks.get(k) < lowest) {
				lowest = marks.get(k);
				lowestIndex = k;
			}
		}
		
		
		// Display Topper
		
		System.out.println("============ CLASS TOPPER ==============");
		
		System.out.println("Student Name : " + names.get(highestIndex));
		
		//Highest Marks
		System.out.println("Highest Marks: " + highest);
		
		//Display Lowest Scorer
		System.out.println("============= LOWEST SCORER =============");
		
		System.out.println("Student Name : " + names.get(lowestIndex));
		
		//Lowest Marks
		System.out.println("Lowest Marks : " + lowest);
		
		// Search Student By Name
		
		System.out.println("Enter Student Name to Search : ");
		String searchName = sc.nextLine();
		
		boolean found = false;
		
		for(int m = 0; m < names.size(); m++) {
			
			if(names.get(m).equalsIgnoreCase(searchName)) {
				
				System.out.println("--------- STUDENT FOUND -----------");
				
				System.out.println("Student Name : " + names.get(m));
				System.out.println("Student Marks : " + marks.get(m));
				
				found = true;
				break;
			}
		}
		
		if(found == false) {
			System.out.println("Student Not Found !!");
		}
		
		System.out.println("Enter Student Name to Update : ");
		String updateName = sc.nextLine();
		
		boolean updateFound = false;
		
		for (int u = 0; u < names.size(); u++) {
			
			if(names.get(u).equalsIgnoreCase(updateName)) {
				
				System.out.println("Student Found !!");
				
				System.out.println("Curennt Marks : " + marks.get(u));
				
				System.out.println("Enter New Marks(0-100) : ");
				int newMarks = sc.nextInt();
				sc.nextLine();
				
				if(newMarks >= 0 && newMarks <= 100) {
					
					String newGrade = "";
					
					if(newMarks >= 90 && newMarks <= 100) {
						newGrade = "A+";
					}
					else if(newMarks >= 80) {
						newGrade = "A";
					}
					else if(newMarks >= 70) {
						newGrade = "B";
					}
					else if(newMarks >= 60) {
						newGrade = "C";
					}
					else {
						newGrade = "FAIL";
					}
					
					marks.set(u, newMarks);
					grades.set(u, newGrade);
					
					System.out.println("Marks Updated Successfully !");
					System.out.println("Updated Marks : " + marks.get(u));
					System.out.println("Updated Grade : " + newGrade);
					
				}else {
					
					System.out.println("Invalid Marks! Enter Marks between 0 and 100");
				}
				
				updateFound = true;
				
				break;
			}
		}
		
		if(updateFound == false) {
			
			System.out.println("Student Not Found !!");
		}
	}

}
