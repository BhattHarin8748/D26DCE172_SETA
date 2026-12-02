Package club.model;
interface Freezable{
    static MAX_FREEZE_DAYS=30;
    void freeze throws FreezLimitException(int days){
    }
    void getFrozrndays(){
        System.out.println(days);
    }

}