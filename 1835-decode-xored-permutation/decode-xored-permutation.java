class Solution {
    public int[] decode(int[] encoded) {
        int n=encoded.length;
        int m=n+1;
        int[] perm=new int[m];
        int nxor=0;
        int axor=0;
        for(int i=1;i<=m;i++){
            nxor=nxor^i;
        }
        for(int i=0;i<n;i=i+2){
            axor=axor^encoded[i];
        }

        int last=axor^nxor;
        perm[n]=last;
        for(int i=n-1;i>=0;i--){
            perm[i]=perm[i+1]^encoded[i];
        }
        return perm;
    }
}