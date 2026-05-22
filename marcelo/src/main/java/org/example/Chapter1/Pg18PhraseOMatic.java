package org.example.Chapter1;

public class PhraseOMatic {
    public static void main(String[] args) {
        String[] wordsListOne = {
                "functional",
                "reactive",
                "AI enabled"
        };
        String[] wordsLisTwo = {
                "async",
                "serverless",
                "microservices"
        };
        String[] wordsLisThree = {
                "design",
                "library",
                "pipeline"
        };
        int oneLenght = wordsListOne.length;
        int twoLenght = wordsLisTwo.length;
        int threeLenght = wordsLisThree.length;

        java.util.Random randomGenerator = new java.util.Random();
        int rand1 = randomGenerator.nextInt(oneLenght);
        int rand2 = randomGenerator.nextInt(twoLenght);
        int rand3 = randomGenerator.nextInt(threeLenght);

        String phrase = wordsListOne[rand1] + " " + wordsLisTwo[rand2] + " " + wordsLisThree[rand3];

        System.out.print("We need " + phrase);
    }
}
