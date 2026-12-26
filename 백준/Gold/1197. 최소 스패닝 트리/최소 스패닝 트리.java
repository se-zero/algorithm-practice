import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.StringTokenizer;

class Main {
    static int[] parent;
    public static void main(String args[]) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int V = Integer.parseInt(st.nextToken());
        int E = Integer.parseInt(st.nextToken());

        // 간선 정보
        Queue<int[]> q = new PriorityQueue<>((a,b)-> a[2] - b[2]);

        // Union-Find 초기화
        parent = new int[V+1];
        for (int i = 1; i <= V; i++) {
            parent[i] = i;
        }

        // 간선 입력
        for (int i = 0; i < E; i++) {
            st = new StringTokenizer(br.readLine());

            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            int weight = Integer.parseInt(st.nextToken());

            q.offer(new int[]{a,b,weight});
        }

        long totalWeight = 0;
        int edgeCount = 0;

        while(!q.isEmpty()){
            int[] cur = q.poll();
            int a = cur[0];
            int b = cur[1];
            int weight = cur[2];

            if(union(a,b)){
                totalWeight += weight;
                edgeCount++;
            }

            if (edgeCount == V - 1) {
                break;
            }
        }
        System.out.println(totalWeight);
    }

    static private boolean union(int a, int b){
        int rootA = find(a);
        int rootB = find(b);

        if(rootA == rootB) {
            return false;
        }
        parent[rootB] = rootA;
        return true;
    }
    static private int find(int a){
        if(parent[a] == a) {
            return a;
        }
        return parent[a] = find(parent[a]);
    }

}