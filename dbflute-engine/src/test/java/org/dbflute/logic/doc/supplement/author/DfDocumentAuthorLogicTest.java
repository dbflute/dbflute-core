package org.dbflute.logic.doc.supplement.author;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.List;

import org.dbflute.unit.EngineTestCase;

/**
 * @author jflute
 */
public class DfDocumentAuthorLogicTest extends EngineTestCase {

    public void test_gitBranch_basic() {
        // ## Arrange ##
        DfDocumentAuthorLogic logic = new DfDocumentAuthorLogic();

        // ## Act ##
        String gitBranch = logic.getGitBranch().orElse("*notFound");

        // ## Assert ##
        log(gitBranch); // e.g. develop
    }

    public void test_gitBranch_research() throws Exception {
        List<String> commandList = newArrayList();
        commandList.add("git");
        commandList.add("symbolic-ref");
        commandList.add("--short");
        commandList.add("HEAD");
        ProcessBuilder builder = new ProcessBuilder(commandList);
        builder.redirectErrorStream(true);
        Process process = builder.start();

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream(), Charset.forName("UTF-8")))) {
            String line = reader.readLine();
            log("line:" + ln() + line);
        } catch (IOException e) {
            throw new IllegalStateException("fail to read execute command result.", e);
        }
        // #thinking jflute GitBranch, arm64/x86_64 headache (2027/01/02)
        /*
        xcrun: error: unable to load libxcrun (dlopen(/Library/Developer/CommandLineTools/usr/lib/libxcrun.dylib, 0x0005):
        tried: '/Library/Developer/CommandLineTools/usr/lib/libxcrun.dylib'
        (fat file, but missing compatible architecture (have 'arm64,arm64e', need 'x86_64'))
        , '/System/Volumes/Preboot/Cryptexes/OS/Library/Developer/CommandLineTools/usr/lib/libxcrun.dylib' (no such file)
        , '/Library/Developer/CommandLineTools/usr/lib/libxcrun.dylib'
        (fat file, but missing compatible architecture (have 'arm64,arm64e', need 'x86_64'))).
         */
    }
}
