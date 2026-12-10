class Solution {
    public int diagonalSum(int[][] mat)
    {
        int s1=0;
       for (int i=0;i<mat.length;i++) 
        {
            
            s1 = s1 + mat[i][i] + mat[i][mat.length-i-1];
        }
        if (mat.length%2 == 0)
        return s1 ; 
        else 
    return s1 - mat[mat.length/2][mat.length/2] ;
    }
}