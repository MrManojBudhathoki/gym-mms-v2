package edu.koi.mms;

import edu.koi.mms.model.Performance;
import edu.koi.mms.model.RegularMember;
import edu.koi.mms.model.PersonalTrainerMember;
import edu.koi.mms.repository.CsvStorage;
import edu.koi.mms.repository.MemberRepository;
import edu.koi.mms.service.MemberService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

public class MemberServiceTests {

    private MemberRepository repo;
    private CsvStorage storage;
    private MemberService service;
    private Path dataPath;
    private Path outPath;

    @BeforeEach
    void setup() throws Exception {
        repo = new MemberRepository();
        storage = new CsvStorage();

        dataPath = Path.of("data/member_data.csv");
        outPath = Path.of("out");
        if (!Files.exists(outPath)) {
            Files.createDirectories(outPath);
        }

        service = new MemberService(repo, storage, dataPath, outPath);
    }

    @Test
    void testAddRegular() {
        service.addRegular("T100", "Test User", "t@test.com", 100.0);
        assertEquals(1, service.list().size());
    }

    @Test
    void testFeeCalculation() {
        // Regular member with goal achieved
        RegularMember reg = new RegularMember("R200", "Regular User", "r@test.com", 100.0);
        reg.setPerformance(new Performance(true));
        assertEquals(95.0, reg.calculateFee(), 0.01); // 5% discount

        // Trainer member with trainer fee
        PersonalTrainerMember trainer = new PersonalTrainerMember("T200", "Trainer User", "tr@test.com", 120.0, 50.0);
        trainer.setPerformance(new Performance(true));
        assertEquals(153.0, trainer.calculateFee(), 0.01); // 10% discount
    }

    @Test
    void testSearchManual() {
        service.addRegular("T101", "Alice", "alice@test.com", 90.0);
        service.addRegular("T102", "Bob", "bob@test.com", 110.0);

        boolean found = service.list().stream()
                .anyMatch(m -> m.getName().equalsIgnoreCase("Alice"));
        assertTrue(found);
    }
}