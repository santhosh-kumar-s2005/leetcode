class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        dsu obj=new dsu(n);
        boolean[] ans=new boolean[requests.length];
        int j=0;
        for(int i[]:requests){
            ans[j++]=obj.union(i[0],i[1],restrictions);
        }
        return ans;




        
    }
}
class dsu{
    int parent[];
    int size[];
    public dsu(int n){
        parent=new int[n];
        size=new int[n];
        for(int i=0;i<n;i++){
            parent[i]=i;
            size[i]=1;
        }
    }
    public int find(int x){
        if(parent[x]==x){
            return x;
        }
        parent[x]=find(parent[x]);
        return parent[x];
    }
    public boolean union(int u,int v,int restriction[][]){
        int pu=find(u);
        int pv=find(v);
        if(pu==pv){
            return true;
        }
        for(int i[]:restriction)
        {
            int x=find(i[0]);
            int y=find(i[1]);
            if((x==pu && y==pv)||(y==pu && x==pv)){
                return false;
            }
        }
        if(size[pu]<size[pv]){
            int temp=pu;
            pu=pv;
            pv=temp;
        }
        parent[pv]=pu;
        size[pu]+=size[pv];
        return true;
    }
}