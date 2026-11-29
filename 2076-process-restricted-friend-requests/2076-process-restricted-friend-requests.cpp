class DSU{
    public:
    vector<int> up,size;
    DSU(int n){
        up.resize(n);
        size.resize(n,1);
        for(int i=0; i<n; i++) up[i]=i;
    }
    int findUparent(int n){
        if(up[n]==n) return n;
        return up[n]=findUparent(up[n]);
    }
    void UnionBySize(int a,int b){
        int pa=findUparent(a);
        int pb=findUparent(b);
        if(pa==pb) return;
        if(size[pa]>size[pb]){
            size[pa]+=size[pb];
            up[pb]=pa;
        }
        else{
            size[pb]+=size[pa];
            up[pa]=pb;
        }
    }

};
class Solution {
public:
    bool check(int u,int v,vector<vector<int>>& restrictions,DSU& ds){
        for(auto it: restrictions){
            int x=ds.findUparent(it[0]);
            int y=ds.findUparent(it[1]);
            int pu=ds.findUparent(u);
            int pv=ds.findUparent(v);
            if(x==pu && y==pv) return false;
            if(x==pv && y==pu) return false;

        }
        return true;
    }
    vector<bool> friendRequests(int n, vector<vector<int>>& restrictions, vector<vector<int>>& requests) {
        DSU ds(n);
        int kk=requests.size();
        vector<bool> ans(kk);
        for(int i=0; i<requests.size(); i++){
            int u=requests[i][0];
            int v=requests[i][1];
            if(check(u,v,restrictions,ds)){
                ds.UnionBySize(u,v);
                ans[i]=true;
            }
            else{
                ans[i]=false;
            }
        }
        return ans;
        
    }
};