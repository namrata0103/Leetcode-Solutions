class Solution {
    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        List<List<String>> ans = new ArrayList<>();
        int n = accounts.size();
        Disjoint ds = new Disjoint(n);
        HashMap<String, Integer> map = new HashMap<>();
        for(int i=0; i<n; i++){
            for(int j=1; j<accounts.get(i).size(); j++){
                String email = accounts.get(i).get(j);
                if(!map.containsKey(email)){
                    map.put(email, i);
                }
                else{
                    ds.unionBySize(i, map.get(email));
                }
            }
        }
        ArrayList<String>[] mail = new ArrayList[n];
        for(int i=0; i<n; i++){
            mail[i] = new ArrayList<>();
        }
        for(String email: map.keySet()){
            int node = map.get(email);
            int root = ds.findUPar(node);
            mail[root].add(email);
        }
        for(int i=0; i<n; i++){
            if(mail[i].size() == 0) continue;
            Collections.sort(mail[i]);
            List<String> temp = new ArrayList<>();
            temp.add(accounts.get(i).get(0));
            temp.addAll(mail[i]);
            ans.add(temp);
        }
        return ans;
    }
    class Disjoint{
        List<Integer> parent;
        List<Integer> size;

        Disjoint(int n){
            parent = new ArrayList<>();
            size = new ArrayList<>();

            for(int i=0; i<n; i++){
                parent.add(i);
                size.add(1);
            }
        }

        public int findUPar(int node){
            if(node == parent.get(node)){
                return node;
            }
            int ulp = findUPar(parent.get(node));
            parent.set(node, ulp);
            return ulp;
        }

        public void unionBySize(int u, int v){
            int ulpU = findUPar(u);
            int ulpV = findUPar(v);

            if(ulpU == ulpV) return;
            if(size.get(ulpU) < size.get(ulpV)){
                parent.set(ulpU, ulpV);
                size.set(ulpV, size.get(ulpV) + size.get(ulpU));
            }
            else{
                parent.set(ulpV, ulpU);
                size.set(ulpU, size.get(ulpU) + size.get(ulpV));
            }
        }
    }
}