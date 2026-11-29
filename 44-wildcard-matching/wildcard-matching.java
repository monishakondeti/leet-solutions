class Solution {
    public boolean isMatch(String s, String p) {
        Boolean[][] dp = new Boolean[s.length()+1][p.length()+1];
        return check(s,p,0,0,dp);
    }
    boolean check(String s,String p,int i,int j,Boolean[][] dp){
        if(dp[i][j] != null){
            return dp[i][j];
        }
        if(i==s.length()){
            if(j==p.length()){
                return true;
            }else{
                //check whether p contains *
                if(p.charAt(j) =='*'){
                    dp[i][j] = check(s,p,i,j+1,dp);
                    return dp[i][j];
                }else{
                    return false;
                }
            }
        }else{
            if(j==p.length()){
                return false;
            }
        }
        if(i<s.length()){
            if(s.charAt(i)==p.charAt(j) || p.charAt(j)=='?'){
               dp[i][j] = check(s,p,i+1,j+1,dp);
               return dp[i][j];
            }
        }
        //* can match multiple characters,not a single one
        if(p.charAt(j)=='*'){
            //can take empty sequence or multiple
            dp[i][j] = check(s,p,i,j+1,dp) || check(s,p,i+1,j,dp);
            return dp[i][j];
        }
        return false;
    }
}