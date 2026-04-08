class Solution:
    def uniquePaths(self, m: int, n: int) -> int:
        routes = [[0 for i in range(m)] for j in range(n)]
        routes[0][0] = 1
        for i in range(0,max(n*2,m*2)):
            for j in range(0,i+1):
                if(i-j < n and j < m):
                    cur = routes[i-j][j]
                    if(j+1 < m):
                        routes[i-j][j+1] += cur
                    if(i-j+1 < n):
                        routes[i-j+1][j] += cur
        return routes[n-1][m-1]