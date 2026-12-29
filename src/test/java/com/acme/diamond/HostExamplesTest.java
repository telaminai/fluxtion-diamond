package com.acme.diamond;

import com.acme.diamond.host.Main;
import com.acme.diamond.host.DomainMain;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.api.io.TempDir;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import static org.junit.jupiter.api.Assertions.*;

class HostExamplesTest {
    @TempDir Path temp;

    @ParameterizedTest(name = "command line: {0}")
    @CsvSource({"java,d.value,106:109:109:212", "spring,d.value,106:109:109:212",
            "mathematics,recombination,4:5:5:7", "accounting,total,480:720:720:1320",
            "logistics,dispatch,16:19:19:35", "trading,risk,216:206:206:202"})
    void printsCalculatedValuesAndWritesCompleteAudit(String variant, String label, String values) throws Exception {
        Path audit = temp.resolve(variant + ".yaml");
        var bytes = new ByteArrayOutputStream();
        PrintStream previous = System.out;
        try (var out = new PrintStream(bytes, true, StandardCharsets.UTF_8)) {
            System.setOut(out);
            if (variant.equals("java") || variant.equals("spring"))
                Main.main(new String[]{audit.toString(), variant});
            else DomainMain.main(new String[]{variant, audit.toString()});
        } finally { System.setOut(previous); }
        var lines = bytes.toString(StandardCharsets.UTF_8).lines().toList();
        assertEquals(5, lines.size());
        String[] expected = values.split(":");
        for (int i = 0; i < 4; i++) {
            assertTrue(lines.get(i).contains(label + "=" + expected[i] + " "), lines.get(i));
            assertTrue(lines.get(i).endsWith("ran " + (i == 2 ? 0 : 1) + " time(s) for this event"), lines.get(i));
        }
        assertTrue(Files.readString(audit).contains("streamEnd: normal"));
    }
}
