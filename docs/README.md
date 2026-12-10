# Project Title: 'TaskStack'
* Student: Brady Swencak
* Instructor: Ken Smith
* Class: IST261 - App Development Studio I
* Semester: Fall '26
* Project Description: A productivity app where you can track your tasks, notes, 
and calendar all-in-one with a customizable view
## Current Assignment Name: 'M08-A02: Identify and Implement a Collection in your Project'
## Assignment Accomplishments - Added multiple classes and implemented a HashMap to keep Category titles and colors in key value pairs
* Created 'CategoryCntl.java'
  * Setups the HashMap for Category key value pairs
  * Creates test categories in the HashMap
  * Instantiates a blank category for any new project
  * Setups all functions needed for working with the HashMap in other files
* Updated 'TaskController.java'
  * Added functions to take care of all HashMap operations
    * Staging changes using other HashMaps to store the changes so that when a user deletes, edits, or creates a new Category pair the changes are updated globally until saved, just visually in that menu
    * Clears HashMaps when user exits menu
  * Ensures no errors, by returning and having default data if user exits out of a prompt or doesn't have an entry
  * Ensures no user can edit the blank category
  * Added ability to color pick the color of a category
* Created 'CategoryRenderer.java' to help category color changing/management in 'TaskListUI.java'
* Updated 'TaskUI.java'
  * Changed category and priority to be a dropdown
  * Added functions for color change ability on Category dropdowns
  * Added function to instantiate default priority choices
  * Implemented functions to help manage the new category dropdown
  * Added new buttons to create, delete, and edit categories
* Updated 'TaskListUI.java'
  * Made Category and Priority (default options for priority) dropdowns
  * Added a category filter to the top of the UI
  * Implemented color changing categories with help from 'CategoryRenderer.java'
## Running the Project
These are instructions on how to run the project once loaded into IntelliJ.
### Steps
Step-by-step instructions on how to run your application.
1. Run 'Main.java' to see the UI with the new changes