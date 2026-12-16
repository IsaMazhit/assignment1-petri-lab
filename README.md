# assignment1-petri-lab 
# What Program does 
The model is a simulation of microorganisms existing in a Petri Dish using the programming language Java. Every microbe in the simulation possesses certain characteristics such as the name of the microbe, the species to which the microbe belongs, energy levels, size and generations. These microorganisms can feed on the food, use energy, reproduce and die when there is no energy left.
# How to compile and run
we open the terminal and choosing the file to run. In the left side next to the number there is a green dot, and we click it. We can choose the main to run entire code, or petriTest to test the code and see that everythig works correctly
# why is there no setter for species, energy and generation?
There is no setter for species, because microbe do not change its species and it stay still thought out its life. For energy setter is not needed, because it changes because of metabolism and eating, and we have a code for that, so setter is not needed for energy. For generation is not needed, cause generation changes automatically when a microbe divides, so it souldn't be changed manually.
# Why does tick() save the count before processing?
The reason is that we only need living microbes at the beginning, so it saves oroginal number oof microbes to procces them. It keeps the logic of the simulation and prevents early proccesing of the newly created microbes.
# One bug you met and how you fixed it.
In "PetriTests" i wrote "getname. getenergy, getsize,getalive" instead of "getName, getSize,geteEnergy,getAlive", so my code couldn't run, and then when I compared PertiTests and Microbe I spotted diffrences. Also there was a lot syntax error that I fixed by myself, and some of them with the AI.
# AI use 
public void printReport() {
        System.out.println("--- " + label + " | tick " + tickNumber + " | " + countAlive() + " alive / " + count + " in dish (capacity " + slots.length + ") ---");
    public String toString() {
        return label + ": " + count + "/" + slots.length + " microbes, " + countAlive() + " alive, avg energy " + String.format(java.util.Locale.US, "%.1f", averageEnergy());
    }"  this part was partly made my AI because i got really confused and lost. Other parts is not touched. 
