HOW TO RUN THE CODE - RUN THESE COMMANDS IN THE FOLLOWING ORDER:

Command 1

To compile all the classes:

javac -d bin src/*.java 

or

To compile specific classes only:

javac -d bin src/FILENAME.java src/FILENAME2.java 

Command 2

jar -cvf MyGame.jar -C bin/ . -C src/ images/

Command 3

jar -cvfm MyGame.jar manifest.txt -C bin/ . -C src/ images/

Command 4

java -jar MyGame.jar

IMPORTANT - READ:

After execturing these command, a bin folder with many .class files, along with a MyGame.jar file is going to be created on your local device.

It is important that you DO NOT add these to your commit when pushing code into the main branch.
DO NOT PUSH the .class files.
DO NOT PUSH the MyGame.jar file

These files are the executables - they are modified every time code is changed, and are therefore also subject to change so it is imperative that these files stay only on your local.

Re-run each of the 4 commands every time you change something in the code and want to test it out.

IF GETTING THE FOLLOWING ERROR WHEN PUSHING CODE:

 ! [rejected]        main -> main (fetch first)
error: failed to push some refs to 'ssh://gitlab.sci.uwo.ca:7999/courses/2025/01/COMPSCI2212/group52.git'

Run these commands in the following orders:

Command 1 

git stash -a

Command 2

git pull --rebase origin main

Command 3

git push origin main