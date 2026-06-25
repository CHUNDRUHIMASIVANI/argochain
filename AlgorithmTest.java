package com.agrochain.main;

import com.agrochain.algorithms.MergeSort;
import com.agrochain.algorithms.BinarySearch;
import com.agrochain.algorithms.BFS;
import com.agrochain.algorithms.Dijkstra;

import java.util.*;

public class AlgorithmTest {

    public static void main(String[] args) {

        System.out.println("===== MERGE SORT =====");

        String[] farmers = {
                "Ravi",
                "Anil",
                "Suresh",
                "Kiran"
        };

        MergeSort.sort(
                farmers,
                0,
                farmers.length - 1
        );

        for(String farmer : farmers) {

            System.out.println(farmer);

        }

        System.out.println("\n===== BINARY SEARCH =====");

        int index =
                BinarySearch.search(
                        farmers,
                        "Ravi"
                );

        System.out.println(
                "Ravi Found At Index : "
                + index
        );

        System.out.println("\n===== BFS =====");

        Map<String,List<String>> graph =
                new HashMap<>();

        graph.put(
                "Tanuku",
                Arrays.asList(
                        "Bhimavaram",
                        "Rajahmundry"
                )
        );

        graph.put(
                "Bhimavaram",
                Arrays.asList(
                        "Vijayawada"
                )
        );

        graph.put(
                "Rajahmundry",
                Arrays.asList(
                        "Hyderabad"
                )
        );

        BFS.traverse(
                graph,
                "Tanuku"
        );

        System.out.println(
                "\n===== DIJKSTRA ====="
        );

        int[][] routeGraph = {

                {0,220,0,0},

                {220,0,120,0},

                {0,120,0,270},

                {0,0,270,0}
        };

        int distance =
                Dijkstra.shortestDistance(
                        routeGraph,
                        0,
                        3
                );

        System.out.println(
                "Shortest Distance = "
                + distance
        );
    }
}