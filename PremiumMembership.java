Package club.model;
class PremiumMembership extends Membership implements Freezable{
    int freezedays=25;
    void fees(){
        return 2500;
    }
    if(freezdays>30){
        throw FreezLimitException(freezedays);
    }
    else{
        return
    }
}