package net.kingproductions.splitbornAPI.VoidGateContainer;

public enum VOID_GATE_ID {

    //1
    CAPRICORN("§aCapricorn"),
    //2
    AQUARIUS("§bAquarius"),
    //3
    PISCES("§6Pisces");

    private final String displayName;

    VOID_GATE_ID(String s){
        displayName = s;
    }

    public String getDisplayName(){
        return displayName;
    }

}
