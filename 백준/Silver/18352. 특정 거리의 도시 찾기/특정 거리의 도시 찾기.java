import java.util.*;

public class Main {

    static class City{
        int number;
        List<Integer> con;
        City(int number, List<Integer> con){
            this.number = number;
            this.con =con;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt(); // 도시의개수
        int M = sc.nextInt(); //도로의개수
        int K = sc.nextInt(); //거리정보 최소 거리
        int X = sc.nextInt(); //출발
        City[] cities = new City[N];
        for(int i=0;i<N;i++){
            cities[i] = new City(i+1,new ArrayList<>());
        }
        for(int i=0;i<M;i++){
            int number = sc.nextInt();
            int connect = sc.nextInt();
            int idx = number-1;
            cities[idx].number =number;
            cities[idx].con.add(connect);
        }

        //출발지에서 갈수있는곳 순회
        Queue<City> q = new ArrayDeque<>();

        int[] dist = new int[N];
        Arrays.fill(dist, -1);

        dist[X-1] = 0;
        q.add(cities[X-1]);

        while(!q.isEmpty()){
            City cur = q.poll();

            for(int next : cur.con){
                if(dist[next-1] == -1){
                    dist[next-1] = dist[cur.number-1] + 1;
                    q.add(cities[next-1]);
                }
            }
        }

        boolean found = false;

        for(int i=0; i<N; i++){
            if(dist[i] == K){
                System.out.println(i+1);
                found = true;
            }
        }

        if(!found){
            System.out.println(-1);
        }
    }

}