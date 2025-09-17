package edu.koi.mms.service;

import edu.koi.mms.model.*;
import edu.koi.mms.repository.CsvStorage;
import edu.koi.mms.repository.MemberRepository;
import edu.koi.mms.util.Algorithms;
import edu.koi.mms.util.Validators;

import java.nio.file.Path;
import java.util.*;

public class MemberService {
    private final MemberRepository repo;
    private final CsvStorage storage;
    private final Path csvPath;
    private final Path outDir;

    public MemberService(MemberRepository repo, CsvStorage storage, Path csvPath, Path outDir){
        this.repo = repo; this.storage = storage; this.csvPath = csvPath; this.outDir = outDir;
    }

    // CRUD
    public void addRegular(String id, String name, String email, double baseFee){
        Validators.requireId(id);
        Validators.requireName(name);
        Validators.requireEmail(email);
        Validators.requireNonNegative(baseFee, "baseFee");
        boolean ok = repo.add(new RegularMember(id, name, email, baseFee));
        if (!ok) throw new DomainException("Duplicate ID: " + id);
        save();
    }

    public void addTrainer(String id, String name, String email, double baseFee, double trainerFee){
        Validators.requireId(id);
        Validators.requireName(name);
        Validators.requireEmail(email);
        Validators.requireNonNegative(baseFee, "baseFee");
        Validators.requireNonNegative(trainerFee, "trainerFee");
        boolean ok = repo.add(new PersonalTrainerMember(id, name, email, baseFee, trainerFee));
        if (!ok) throw new DomainException("Duplicate ID: " + id);
        save();
    }

    public boolean delete(String id){
        boolean ok = repo.remove(id);
        if (ok) save();
        return ok;
    }

    public List<Member> list(){ return repo.list(); }
    public Member get(String id){
        Member m = repo.get(id);
        if (m == null) throw new DomainException("Member not found: " + id);
        return m;
    }

    public void updateBaseFee(String id, double newFee){
        Validators.requireNonNegative(newFee, "baseFee");
        Member m = get(id);
        m.setBaseFee(newFee);
        m.calculateFee();
        save();
    }

    public void setPerformance(String id, boolean achieved){
        Member m = get(id);
        m.getPerformance().setAchievedGoal(achieved);
        m.calculateFee();
        save();
    }

    // Searching & Sorting
    public List<Member> searchByNameLinear(String needle){
        return Algorithms.linearSearchByName(repo.list(), needle);
    }
    public List<Member> sortByNameBubble(){
        var copy = new ArrayList<>(repo.list());
        Algorithms.bubbleSortByName(copy);
        return copy;
    }
    public List<Member> sortByFeeSelection(){
        var copy = new ArrayList<>(repo.list());
        Algorithms.selectionSortByFee(copy);
        return copy;
    }
    public Member binarySearchById(String id){
        var copy = new ArrayList<>(repo.list());
        Algorithms.sortById(copy);
        return Algorithms.binarySearchById(copy, id);
    }

    public void save(){ storage.saveMembers(csvPath, repo.list()); }
    public Path lettersDir(){ return outDir; }
}