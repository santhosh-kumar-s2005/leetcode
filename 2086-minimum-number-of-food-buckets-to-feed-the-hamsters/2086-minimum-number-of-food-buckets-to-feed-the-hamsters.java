class Solution {
    public int minimumBuckets(String hamsters) {
        char arr[]=hamsters.toCharArray();
        int count=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]=='H')
            {
                boolean canplaceleft=false,canplaceright=false;
                if(i-1>=0 )
                {
                    if(arr[i-1]=='F'){
                         continue;
                    }
                    if(arr[i-1]=='.'){
                        canplaceleft=true;
                    }
                }

                if(i+1<arr.length){
                    if(arr[i+1]=='F'){
                        continue;
                    }
                    if(arr[i+1]=='.'){
                        canplaceright=true;
                    }
                }
                if(canplaceright){
                    arr[i+1]='F';
                    count++;
                    continue;
                }
                if(canplaceleft){
                    count++;
                    continue;
                }
                return -1;
            
            }
        }
        return count;
        
    }
}