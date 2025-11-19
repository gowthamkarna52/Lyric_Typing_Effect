class English_Song{
    public static void main(String[] args)throws Exception{
        String[] Song={
            "Maybe im Foolish, Maybe im Blind",
            "Thinking I can see through this",
            "and see what's Behind",
            "Got no way to prove it so Maybe im Blind",
            "",

            "But im only Human after all",
            "Im only Human after all",
            "Don't put your Blame on me",
            "Don't put your Blame on me",
            "",

            "Take a look in the Mirror",
            "and what do you see?",
            "Do you see it clearer",
            "or are you deceived",
            "in what you Believe",
            "",

            "Cos im only Human after all",
            "You're only Human after all",
            "Don't put the Blame on me",
            "Don't put your Blame on me",
            "",

            "Some People got the REAL Problems",
            "Some People out of Luck",
            "Some People think I can solve them",
            "Lord Heavens above",
            "Im only Human after all",
            "Im only Human after all",
            "Don't put the Blame on me",
            "Don't put the Blame on me",
            "",

            "Don't ask my Opinion",
            "Don't ask me to Lie",
            "Then beg for Forgiveness",
            "for making you cry",
            "Making you cry",
            "",

            "Cos im only Human after all",
            "Im only Human after all",
            "Don't put your Blame on me",
            "Don't put the Blame on me",
            "",

            "ohh!",
            "Some People got the REAL Problems",
            "Some People out of Luck",
            "Some People think I can solve them",
            "Lord Heavens above",
            "",

            "Im only Human after all",
            "Im only Human after all",
            "Don't put the Blame on me",
            "Don't put the Blame on meee....",
            "",

        };        

        for(String line:Song){
            for(char g:line.toCharArray()){
                System.out.print(g);
                System.out.flush();
                Thread.sleep(110);
            }
            System.out.println();
        }
    }
}