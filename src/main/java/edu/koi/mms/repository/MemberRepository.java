package edu.koi.mms.repository;

import edu.koi.mms.model.Member;
import java.util.*;

public class MemberRepository {
    private final List<Member> members = new ArrayList<>();
    private final Map<String, Member> index = new HashMap<>();

    public synchronized boolean add(Member m){
        if (index.containsKey(m.getId())) return false;
        members.add(m);
        index.put(m.getId(), m);
        return true;
    }

    public synchronized Member get(String id){ return index.get(id); }

    public synchronized boolean remove(String id){
        Member m = index.remove(id);
        if (m == null) return false;
        members.remove(m);
        return true;
    }

    public synchronized List<Member> list(){
        return new ArrayList<>(members);
    }

    public synchronized void replaceAll(List<Member> newList){
        members.clear();
        index.clear();
        for (Member m : newList) {
            members.add(m);
            index.put(m.getId(), m);
        }
    }
}