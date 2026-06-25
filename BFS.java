package com.agrochain.algorithms;

import java.util.*;

public class BFS {

    public static void traverse(
            Map<String,List<String>> graph,
            String start) {

        Queue<String> queue =
                new LinkedList<>();

        Set<String> visited =
                new HashSet<>();

        queue.add(start);
        visited.add(start);

        while(!queue.isEmpty()) {

            String node = queue.poll();

            System.out.println(node);

            for(String neighbor :
                    graph.getOrDefault(
                            node,
                            new ArrayList<>())) {

                if(!visited.contains(neighbor)) {

                    visited.add(neighbor);

                    queue.add(neighbor);
                }
            }
        }
    }
}