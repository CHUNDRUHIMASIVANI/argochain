package com.agrochain.algorithms;

public class MergeSort {

    public static void sort(String[] arr, int left, int right) {

        if(left < right) {

            int mid = (left + right) / 2;

            sort(arr, left, mid);

            sort(arr, mid + 1, right);

            merge(arr, left, mid, right);
        }
    }

    private static void merge(String[] arr,
                              int left,
                              int mid,
                              int right) {

        int n1 = mid - left + 1;
        int n2 = right - mid;

        String[] L = new String[n1];
        String[] R = new String[n2];

        for(int i=0;i<n1;i++)
            L[i] = arr[left+i];

        for(int j=0;j<n2;j++)
            R[j] = arr[mid+1+j];

        int i=0,j=0,k=left;

        while(i<n1 && j<n2) {

            if(L[i].compareTo(R[j]) <= 0)
                arr[k++] = L[i++];
            else
                arr[k++] = R[j++];
        }

        while(i<n1)
            arr[k++] = L[i++];

        while(j<n2)
            arr[k++] = R[j++];
    }
}