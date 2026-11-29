class Solution {
public:
    vector<bool> friendRequests(int n, vector<vector<int>>& restrictions, vector<vector<int>>& requests) {
        static bitset<1000> mem[1000], bad[1000];
        vector<int> par(n);
        for (int i = 0; i < n; ++i) { par[i] = i; mem[i].reset(); mem[i].set(i); bad[i].reset(); }
        for (auto& r : restrictions) { bad[r[0]].set(r[1]); bad[r[1]].set(r[0]); }
        auto find = [&](int x) { while (par[x] != x) x = par[x] = par[par[x]]; return x; };
        vector<bool> res;
        res.reserve(requests.size());
        for (auto& q : requests) {
            int a = find(q[0]), b = find(q[1]);
            if (a == b) { res.push_back(true); continue; }
            if ((bad[a] & mem[b]).any()) { res.push_back(false); continue; }
            par[b] = a;
            mem[a] |= mem[b];
            bad[a] |= bad[b];
            res.push_back(true);
        }
        return res;
    }
};