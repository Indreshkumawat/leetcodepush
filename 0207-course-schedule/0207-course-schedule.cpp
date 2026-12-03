class Solution {
public:
    void createList( vector<vector<int>>& prerequisites,vector<vector<int>> &adj){
        int m = prerequisites.size();
        for(int i = 0;i<m;i++) {
            int u = prerequisites[i][1];
            int v = prerequisites[i][0];
            adj[u].push_back(v);
        }
    }
    bool canFinish(int numCourses, vector<vector<int>>& prerequisites) {
        vector<vector<int>> adj(numCourses);
        createList( prerequisites,adj);
        vector<int> indegree(numCourses,0);
		for (int i = 0; i < numCourses; i++) {
			for (auto it : adj[i]) {
				indegree[it]++;
			}
		}
        queue<int> q;
        for(int i = 0;i<numCourses;i++) {
            if(indegree[i] == 0)
            q.push(i);
        }
        int count  = 0;
        while(!q.empty()) {
            int node = q.front();
            q.pop();
            count++;
            for (auto it : adj[node]) {
				indegree[it]--;
				if (indegree[it] == 0) q.push(it);
			}
        }
        if(count == numCourses)
        return true;
        
        return false;

    }
};