class Deal {

    int top = 0;


    String [][] temp;

    public String [][] theDeals(String [][] deck, int deal){
        for(int i = 0; i < deal; i++){

            temp [top][i] = deck[top][i];
        }
        return temp;
    }
}
