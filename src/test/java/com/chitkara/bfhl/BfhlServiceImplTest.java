package com.chitkara.bfhl;

import com.chitkara.bfhl.dto.BfhlRequest;
import com.chitkara.bfhl.dto.BfhlResponse;
import com.chitkara.bfhl.service.impl.BfhlServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Unit tests for {@link BfhlServiceImpl}.
 *
 * <p>Covers all three examples from the Chitkara BFHL problem brief plus
 * edge-case scenarios.</p>
 */
class BfhlServiceImplTest {

    private BfhlServiceImpl service;

    @BeforeEach
    void setUp() {
        service = new BfhlServiceImpl();
    }

    // ── Example A ──────────────────────────────────────────────────────────────

    @Test
    @DisplayName("Example A: [a, 1, 334, 4, R, $] – basic mixed input")
    void testExampleA() {
        BfhlRequest req = new BfhlRequest();
        req.setData(List.of("a", "1", "334", "4", "R", "$"));

        BfhlResponse res = service.process(req);

        assertThat(res.isSuccess()).isTrue();

        // Numbers
        assertThat(res.getOddNumbers()).containsExactly("1");
        assertThat(res.getEvenNumbers()).containsExactly("334", "4");

        // Alphabets (uppercase)
        assertThat(res.getAlphabets()).containsExactly("A", "R");

        // Special characters
        assertThat(res.getSpecialCharacters()).containsExactly("$");

        // Sum  1 + 334 + 4 = 339
        assertThat(res.getSum()).isEqualTo("339");

        // concat_string: chars from alphabets in order = "a", "R" → "aR"
        // Reversed → "Ra"
        // Alternating caps (0=UPPER,1=lower) → "Ra"
        assertThat(res.getConcatString()).isEqualTo("Ra");
    }

    // ── Example B ──────────────────────────────────────────────────────────────

    @Test
    @DisplayName("Example B: [2, a, y, 4, &, -, *, 5, 92, b] – multiple special chars")
    void testExampleB() {
        BfhlRequest req = new BfhlRequest();
        req.setData(List.of("2", "a", "y", "4", "&", "-", "*", "5", "92", "b"));

        BfhlResponse res = service.process(req);

        assertThat(res.isSuccess()).isTrue();

        // Numbers
        assertThat(res.getOddNumbers()).containsExactly("5");
        assertThat(res.getEvenNumbers()).containsExactly("2", "4", "92");

        // Alphabets (uppercase)
        assertThat(res.getAlphabets()).containsExactly("A", "Y", "B");

        // Special characters
        assertThat(res.getSpecialCharacters()).containsExactly("&", "-", "*");

        // Sum  2 + 4 + 5 + 92 = 103
        assertThat(res.getSum()).isEqualTo("103");

        // chars from alphabets in order: a, y, b → "ayb"
        // Reversed → "bya"
        // Alt-caps → B(0) y(1) A(2) → "ByA"
        assertThat(res.getConcatString()).isEqualTo("ByA");
    }

    // ── Example C ──────────────────────────────────────────────────────────────

    @Test
    @DisplayName("Example C: [A, ABCD, DOE] – only alphabets, multi-char elements")
    void testExampleC() {
        BfhlRequest req = new BfhlRequest();
        req.setData(List.of("A", "ABCD", "DOE"));

        BfhlResponse res = service.process(req);

        assertThat(res.isSuccess()).isTrue();

        // No numbers
        assertThat(res.getOddNumbers()).isEmpty();
        assertThat(res.getEvenNumbers()).isEmpty();

        // Alphabets (all already uppercase)
        assertThat(res.getAlphabets()).containsExactly("A", "ABCD", "DOE");

        // No special characters
        assertThat(res.getSpecialCharacters()).isEmpty();

        // Sum  0
        assertThat(res.getSum()).isEqualTo("0");

        // chars in order: A, A, B, C, D, D, O, E → "AABCDDOE"
        // Reversed → "EODDCBAA"
        // Alt-caps (0=U,1=l,2=U,…): E(U) o(l) D(U) d(l) C(U) b(l) A(U) a(l) → "EoDdCbAa"
        assertThat(res.getConcatString()).isEqualTo("EoDdCbAa");
    }

    // ── Edge cases ─────────────────────────────────────────────────────────────

    @Test
    @DisplayName("Edge: empty data array returns zeros and empty lists")
    void testEmptyData() {
        BfhlRequest req = new BfhlRequest();
        req.setData(List.of());

        BfhlResponse res = service.process(req);

        assertThat(res.isSuccess()).isTrue();
        assertThat(res.getOddNumbers()).isEmpty();
        assertThat(res.getEvenNumbers()).isEmpty();
        assertThat(res.getAlphabets()).isEmpty();
        assertThat(res.getSpecialCharacters()).isEmpty();
        assertThat(res.getSum()).isEqualTo("0");
        assertThat(res.getConcatString()).isEmpty();
    }

    @Test
    @DisplayName("Edge: only special characters")
    void testOnlySpecialChars() {
        BfhlRequest req = new BfhlRequest();
        req.setData(List.of("@", "#", "!"));

        BfhlResponse res = service.process(req);

        assertThat(res.isSuccess()).isTrue();
        assertThat(res.getSpecialCharacters()).containsExactly("@", "#", "!");
        assertThat(res.getOddNumbers()).isEmpty();
        assertThat(res.getEvenNumbers()).isEmpty();
        assertThat(res.getAlphabets()).isEmpty();
        assertThat(res.getSum()).isEqualTo("0");
        assertThat(res.getConcatString()).isEmpty();
    }

    @Test
    @DisplayName("Edge: number 0 is even")
    void testZeroIsEven() {
        BfhlRequest req = new BfhlRequest();
        req.setData(List.of("0"));

        BfhlResponse res = service.process(req);

        assertThat(res.getEvenNumbers()).containsExactly("0");
        assertThat(res.getOddNumbers()).isEmpty();
        assertThat(res.getSum()).isEqualTo("0");
    }

    @Test
    @DisplayName("Edge: single alphabet returned uppercase with correct concat")
    void testSingleAlphabet() {
        BfhlRequest req = new BfhlRequest();
        req.setData(List.of("z"));

        BfhlResponse res = service.process(req);

        assertThat(res.getAlphabets()).containsExactly("Z");
        // chars = "z", reversed = "z", alt-caps index 0 → UPPER → "Z"
        assertThat(res.getConcatString()).isEqualTo("Z");
    }

    @Test
    @DisplayName("Edge: numbers must be returned as strings (not coerced to int)")
    void testNumbersReturnedAsStrings() {
        BfhlRequest req = new BfhlRequest();
        req.setData(List.of("1", "2"));

        BfhlResponse res = service.process(req);

        // Should be String "1" in oddNumbers, not integer
        assertThat(res.getOddNumbers()).containsExactly("1");
        assertThat(res.getEvenNumbers()).containsExactly("2");
    }
}
