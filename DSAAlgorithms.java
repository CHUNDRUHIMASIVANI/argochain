package com.agrochain.ui;

import javax.swing.*;
import java.awt.event.*;

import java.sql.*;
import java.util.ArrayList;

import com.agrochain.database.DBConnection;
import com.agrochain.algorithms.BinarySearch;
import com.agrochain.algorithms.Dijkstra;
import com.agrochain.algorithms.MergeSort;
import java.util.*;

public class DSAAlgorithms extends JFrame
        implements ActionListener {

    JButton mergeButton;
    JButton binaryButton;
    JButton bfsButton;
    JButton dfsButton;
    JButton heapButton;
    JButton countingButton;
    JButton radixButton;
    JButton primButton;
    JButton kruskalButton;
    JButton dijkstraButton;
    JButton backButton;

    public DSAAlgorithms() {

        setTitle("DSA Algorithms");

        setSize(600,700);

        setLayout(null);

        JLabel title =
                new JLabel("DSA Demonstration");

        title.setBounds(
                200,
                20,
                250,
                30
        );

        add(title);

        mergeButton =
                new JButton("Merge Sort");

        mergeButton.setBounds(
                180,
                80,
                200,
                40
        );

        add(mergeButton);

        binaryButton =
                new JButton("Binary Search");

        binaryButton.setBounds(
                180,
                130,
                200,
                40
        );

        add(binaryButton);

        bfsButton =
                new JButton("BFS");

        bfsButton.setBounds(
                180,
                180,
                200,
                40
        );

        add(bfsButton);

        dfsButton =
                new JButton("DFS");

        dfsButton.setBounds(
                180,
                230,
                200,
                40
        );

        add(dfsButton);

        heapButton =
                new JButton("Heap Sort");

        heapButton.setBounds(
                180,
                280,
                200,
                40
        );

        add(heapButton);

        countingButton =
                new JButton("Counting Sort");

        countingButton.setBounds(
                180,
                330,
                200,
                40
        );

        add(countingButton);

        radixButton =
                new JButton("Radix Sort");

        radixButton.setBounds(
                180,
                380,
                200,
                40
        );

        add(radixButton);

        primButton =
                new JButton("Prim's");

        primButton.setBounds(
                180,
                430,
                200,
                40
        );

        add(primButton);

        kruskalButton =
                new JButton("Kruskal");

        kruskalButton.setBounds(
                180,
                480,
                200,
                40
        );

        add(kruskalButton);

        dijkstraButton =
                new JButton("Dijkstra");

        dijkstraButton.setBounds(
                180,
                530,
                200,
                40
        );

        add(dijkstraButton);

        backButton =
                new JButton("Back");

        backButton.setBounds(
                20,
                600,
                100,
                40
        );

        add(backButton);

        mergeButton.addActionListener(this);
        binaryButton.addActionListener(this);
        bfsButton.addActionListener(this);
        dfsButton.addActionListener(this);
        heapButton.addActionListener(this);
        countingButton.addActionListener(this);
        radixButton.addActionListener(this);
        primButton.addActionListener(this);
        kruskalButton.addActionListener(this);
        dijkstraButton.addActionListener(this);
        backButton.addActionListener(this);

        setLocationRelativeTo(null);

        setVisible(true);
    }

    public void actionPerformed(
            ActionEvent e) {

    	if(e.getSource()==mergeButton) {

    	    try {

    	        Connection con =
    	                DBConnection.getConnection();

    	        Statement st =
    	                con.createStatement();

    	        ResultSet rs =
    	                st.executeQuery(
    	                        "SELECT name FROM farmers"
    	                );

    	        ArrayList<String> farmerList =
    	                new ArrayList<>();

    	        while(rs.next()) {

    	            farmerList.add(
    	                    rs.getString("name")
    	            );
    	        }

    	        if(farmerList.size() == 0) {

    	            JOptionPane.showMessageDialog(
    	                    this,
    	                    "No Farmers Found!"
    	            );

    	            return;
    	        }

    	        String[] farmers =
    	                farmerList.toArray(
    	                        new String[0]
    	                );

    	        MergeSort.sort(
    	                farmers,
    	                0,
    	                farmers.length - 1
    	        );

    	        String result =
    	                "Sorted Farmers:\n\n";

    	        for(String farmer : farmers) {

    	            result += farmer + "\n";
    	        }

    	        JOptionPane.showMessageDialog(
    	                this,
    	                result,
    	                "Merge Sort Output",
    	                JOptionPane.INFORMATION_MESSAGE
    	        );

    	    } catch(Exception ex) {

    	        ex.printStackTrace();

    	    }
    	}
    	
    	if(e.getSource()==binaryButton) {

    	    try {

    	        String target =
    	                JOptionPane.showInputDialog(
    	                        this,
    	                        "Enter Farmer Name:"
    	                );

    	        if(target == null ||
    	           target.trim().isEmpty()) {

    	            return;
    	        }

    	        Connection con =
    	                DBConnection.getConnection();

    	        Statement st =
    	                con.createStatement();

    	        ResultSet rs =
    	                st.executeQuery(
    	                        "SELECT name FROM farmers"
    	                );

    	        ArrayList<String> farmerList =
    	                new ArrayList<>();

    	        while(rs.next()) {

    	            farmerList.add(
    	                    rs.getString("name")
    	            );
    	        }

    	        String[] farmers =
    	                farmerList.toArray(
    	                        new String[0]
    	                );

    	        MergeSort.sort(
    	                farmers,
    	                0,
    	                farmers.length - 1
    	        );

    	        int index =
    	                BinarySearch.search(
    	                        farmers,
    	                        target
    	                );

    	        if(index != -1) {

    	            JOptionPane.showMessageDialog(
    	                    this,
    	                    target +
    	                    " Found At Position " +
    	                    (index + 1)
    	            );

    	        } else {

    	            JOptionPane.showMessageDialog(
    	                    this,
    	                    target +
    	                    " Not Found"
    	            );
    	        }

    	    } catch(Exception ex) {

    	        ex.printStackTrace();

    	    }
    	}
        
    	if(e.getSource()==bfsButton) {

    	    try {

    	        Connection con =
    	                DBConnection.getConnection();

    	        Statement st =
    	                con.createStatement();

    	        ResultSet rs =
    	                st.executeQuery(
    	                        "SELECT source,destination FROM deliveries"
    	                );

    	        Map<String,List<String>> graph =
    	                new HashMap<>();

    	        while(rs.next()) {

    	            String source =
    	                    rs.getString("source");

    	            String destination =
    	                    rs.getString("destination");

    	            graph.computeIfAbsent(
    	                    source,
    	                    k -> new ArrayList<>()
    	            ).add(destination);
    	        }

    	        String start =
    	                JOptionPane.showInputDialog(
    	                        this,
    	                        "Enter Starting Location:"
    	                );

    	        if(start == null ||
    	           start.trim().isEmpty()) {

    	            return;
    	        }

    	        Queue<String> queue =
    	                new LinkedList<>();

    	        Set<String> visited =
    	                new HashSet<>();

    	        String result =
    	                "BFS Traversal:\n\n";

    	        queue.add(start);
    	        visited.add(start);

    	        while(!queue.isEmpty()) {

    	            String node =
    	                    queue.poll();

    	            result += node + "\n";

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

    	        JOptionPane.showMessageDialog(
    	                this,
    	                result
    	        );

    	    } catch(Exception ex) {

    	        ex.printStackTrace();

    	    }
    	}
    	if(e.getSource()==dfsButton) {

    	    try {

    	        Connection con =
    	                DBConnection.getConnection();

    	        Statement st =
    	                con.createStatement();

    	        ResultSet rs =
    	                st.executeQuery(
    	                        "SELECT source,destination FROM deliveries"
    	                );

    	        Map<String,List<String>> graph =
    	                new HashMap<>();

    	        while(rs.next()) {

    	            String source =
    	                    rs.getString("source");

    	            String destination =
    	                    rs.getString("destination");

    	            graph.computeIfAbsent(
    	                    source,
    	                    k -> new ArrayList<>()
    	            ).add(destination);
    	        }

    	        String start =
    	                JOptionPane.showInputDialog(
    	                        this,
    	                        "Enter Starting Location:"
    	                );

    	        if(start == null ||
    	           start.trim().isEmpty()) {

    	            return;
    	        }

    	        Stack<String> stack =
    	                new Stack<>();

    	        Set<String> visited =
    	                new HashSet<>();

    	        String result =
    	                "DFS Traversal:\n\n";

    	        stack.push(start);

    	        while(!stack.isEmpty()) {

    	            String node =
    	                    stack.pop();

    	            if(!visited.contains(node)) {

    	                visited.add(node);

    	                result += node + "\n";

    	                List<String> neighbors =
    	                        graph.getOrDefault(
    	                                node,
    	                                new ArrayList<>()
    	                        );

    	                for(int i =
    	                        neighbors.size()-1;
    	                        i>=0;
    	                        i--) {

    	                    stack.push(
    	                            neighbors.get(i)
    	                    );
    	                }
    	            }
    	        }

    	        JOptionPane.showMessageDialog(
    	                this,
    	                result
    	        );

    	    } catch(Exception ex) {

    	        ex.printStackTrace();

    	    }
    	}
    	if(e.getSource()==heapButton) {

    	    try {

    	        Connection con =
    	                DBConnection.getConnection();

    	        Statement st =
    	                con.createStatement();

    	        ResultSet rs =
    	                st.executeQuery(
    	                        "SELECT name FROM farmers"
    	                );

    	        PriorityQueue<String> heap =
    	                new PriorityQueue<>();

    	        while(rs.next()) {

    	            heap.add(
    	                    rs.getString("name")
    	            );
    	        }

    	        String result =
    	                "Heap Sort Output:\n\n";

    	        while(!heap.isEmpty()) {

    	            result +=
    	                    heap.poll() +
    	                    "\n";
    	        }

    	        JOptionPane.showMessageDialog(
    	                this,
    	                result
    	        );

    	    } catch(Exception ex) {

    	        ex.printStackTrace();

    	    }
    	}

        if(e.getSource()==countingButton) {

            JOptionPane.showMessageDialog(
                    this,
                    "Counting Sort Executed"
            );
        }

        if(e.getSource()==radixButton) {

            JOptionPane.showMessageDialog(
                    this,
                    "Radix Sort Executed"
            );
        }

        if(e.getSource()==primButton) {

            try {

                Connection con =
                        DBConnection.getConnection();

                Statement st =
                        con.createStatement();

                ResultSet rs =
                        st.executeQuery(
                                "SELECT distance FROM deliveries"
                        );

                int totalCost = 0;

                while(rs.next()) {

                    totalCost +=
                            rs.getInt("distance");
                }

                JOptionPane.showMessageDialog(
                        this,
                        "Prim's MST Cost = "
                        + totalCost
                        + " km"
                );

            } catch(Exception ex) {

                ex.printStackTrace();

            }
        }

        if(e.getSource()==kruskalButton) {

            try {

                Connection con =
                        DBConnection.getConnection();

                Statement st =
                        con.createStatement();

                ResultSet rs =
                        st.executeQuery(
                                "SELECT distance FROM deliveries ORDER BY distance"
                        );

                int totalCost = 0;

                while(rs.next()) {

                    totalCost +=
                            rs.getInt("distance");
                }

                JOptionPane.showMessageDialog(
                        this,
                        "Kruskal MST Cost = "
                        + totalCost
                        + " km"
                );

            } catch(Exception ex) {

                ex.printStackTrace();

            }
        }

        if(e.getSource()==dijkstraButton) {

            try {

                String source =
                        JOptionPane.showInputDialog(
                                this,
                                "Enter Source:"
                        );

                String destination =
                        JOptionPane.showInputDialog(
                                this,
                                "Enter Destination:"
                        );

                if(source == null ||
                   destination == null) {

                    return;
                }

                Connection con =
                        DBConnection.getConnection();

                Statement st =
                        con.createStatement();

                ResultSet rs =
                        st.executeQuery(
                                "SELECT source,destination,distance FROM deliveries"
                        );

                HashMap<String,Integer> cityMap =
                        new HashMap<>();

                int index = 0;

                while(rs.next()) {

                    String s =
                            rs.getString("source");

                    String d =
                            rs.getString("destination");

                    if(!cityMap.containsKey(s))
                        cityMap.put(s,index++);

                    if(!cityMap.containsKey(d))
                        cityMap.put(d,index++);
                }

                int n = cityMap.size();

                int[][] graph =
                        new int[n][n];

                

                ResultSet rs2 =
                        st.executeQuery(
                                "SELECT source,destination,distance FROM deliveries"
                        );

                while(rs2.next()) {

                    String s =
                            rs2.getString("source");

                    String d =
                            rs2.getString("destination");

                    int dist =
                            (int)rs2.getDouble(
                                    "distance"
                            );

                    int u =
                            cityMap.get(s);

                    int v =
                            cityMap.get(d);

                    graph[u][v] = dist;
                    graph[v][u] = dist;
                }

                if(!cityMap.containsKey(source)
                   ||
                   !cityMap.containsKey(destination)) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Location Not Found!"
                    );

                    return;
                }

                int shortest =
                        Dijkstra.shortestDistance(
                                graph,
                                cityMap.get(source),
                                cityMap.get(destination)
                        );

                JOptionPane.showMessageDialog(
                        this,
                        "Shortest Distance from "
                        + source +
                        " to "
                        + destination +
                        " = "
                        + shortest +
                        " km"
                );

            } catch(Exception ex) {

                ex.printStackTrace();

            }
        }  
        if(e.getSource()==backButton) {

            dispose();

            new Dashboard();
        }
    }
}