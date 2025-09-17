package edu.koi.mms.util;

import edu.koi.mms.model.Member;
import java.util.*;

public final class Algorithms {
    private Algorithms(){}

    public static List<Member> linearSearchByName(List<Member> list, String needle){
        String n = needle == null ? "" : needle.toLowerCase();
        List<Member> res = new ArrayList<>();
        for (Member m : list)
            if (m.getName() != null && m.getName().toLowerCase().contains(n)) res.add(m);
        return res;
    }

    public static void bubbleSortByName(List<Member> list){
        boolean swapped;
        int n = list.size();
        do {
            swapped = false;
            for (int i=1;i<n;i++){
                if (list.get(i-1).getName().compareToIgnoreCase(list.get(i).getName()) > 0){
                    Collections.swap(list, i-1, i);
                    swapped = true;
                }
            }
            n--;
        } while (swapped);
    }

    public static void selectionSortByFee(List<Member> list){
        for (int i=0;i<list.size();i++){
            int min = i;
            for (int j=i+1;j<list.size();j++){
                if (list.get(j).getFeeDetail().getAmount() < list.get(min).getFeeDetail().getAmount())
                    min = j;
            }
            Collections.swap(list, i, min);
        }
    }

    public static void sortById(List<Member> list){
        list.sort(Comparator.comparing(Member::getId));
    }

    public static Member binarySearchById(List<Member> list, String id){
        int low=0, high=list.size()-1;
        while (low<=high){
            int mid=(low+high)/2;
            int cmp = list.get(mid).getId().compareTo(id);
            if (cmp==0) return list.get(mid);
            if (cmp<0) low=mid+1; else high=mid-1;
        }
        return null;
    }
}