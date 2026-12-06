/*
 * Euler Circuit And Path
 * Platform: GeeksforGeeks
 * Difficulty: Not specified
 * Topic: Graph > Euler
 * Time complexity: O(V+E)
 * Space complexity: O(V)
 * Solved: 2026-12-06
 * URL: https://www.geeksforgeeks.org/problems/euler-circuit-and-path/1
 * Language: Java
 *
 * Problem statement:
 * Not captured.
 *
 * Notes:
 * None
 */

class Solution {
  public:
  
    void dfs(vector<vector<int>>&adj,vector<bool>&visited,int U){
        visited[U] = true;
        for(int &V:adj[U]){
            if(!visited[V]) dfs(adj,visited,V);
        }
    }
    bool isConnected(vector<vector<int>>&adj,int V){
        int nonZeroDegreeVertex = -1;
        for(int i=0;i<V;i++){
            if(adj[i].size()>0){
                nonZeroDegreeVertex=i;
                break;
            } 
        }
        if(nonZeroDegreeVertex==-1) return true;
        vector<bool> visited(V,false);
        dfs(adj,visited,nonZeroDegreeVertex);
        for(int i=0;i<V;i++){
            //check if a non zero degree node is visited or not
            if(adj[i].size()>0 && !visited[i]) return false;
        }
        return true;
    }
    int isEulerCircuit(vector<vector<int>>& adj) {
        
        //check is connected or not
        int V = adj.size();
        if(isConnected(adj,V)==false) return 0;
        int oddDegreeVertices = 0;
        for(int i=0;i<V;i++){
            if(adj[i].size()%2==1) oddDegreeVertices++;
        }
        if(oddDegreeVertices==2) return 1;
        else if(oddDegreeVertices==0) return 2;
        return 0;
        
        
    }
};
