class Create {

    int suits = 4;
    int cards = 13;
    String [] suitNames = {"Cloves, Diamonds, Heart, Spade"};
    String [] cardNames = {"Ace, Jack, Queen, King"};

    String [][]Decks = new String[suits][cards];

    public String [][] getCards() {
        for(int i = 0; i < suits; i++){
            Decks[i][0] = suitNames[i];

            for(int j = 1; j < cards; j++){
                int x = 0;

                if(j > 10){
                    Decks[i][j] = cardNames[x];
                    x++;
                }else{
                    Decks[i][j] = Integer.toString(j);
                }
            }
        }
        return Decks;
    }

}
