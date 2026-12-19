package kotlinx.serialization.json.internal;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.util.ArrayList;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public abstract class a {

    @JvmField
    protected int a;

    @JvmField
    @NotNull
    public final x b;

    @Nullable
    private String c;

    @NotNull
    private StringBuilder d;

    public a() {
        this.b = new x();
        this.d = new StringBuilder();
    }

    private final int B(CharSequence r7, int r8) {
        char r9 = r7.charAt(r8);
        boolean r0 = true;
        if ('0' <= r9) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == true) goto L26;
        char r10 = 'a';
        if ('a' <= r9) goto L13;
    L15:
        boolean r3 = false;
    L16:
        if (r3 == true) goto L29;
        r10 = 'A';
        if ('A' <= r9) goto L21;
    L23:
        r0 = false;
    L24:
        if (r0 == true) goto L29;
        y(this, "Invalid toHexChar char '" + r9 + "' in unicode escape", 0, null, 6, null);
        throw new KotlinNothingValueException();
    L21:
        if (r9 >= 'G') goto L23;
    L29:
        return (r9 - r10) + 10;
    L13:
        if (r9 >= 'g') goto L15;
        r3 = true;
        goto L16
    L26:
        return r9 - '0';
    L5:
        if (r9 >= ':') goto L7;
        r2 = true;
        goto L8
    }

    private final String K() {
        String r0 = this.c;
        Intrinsics.e(r0);
        this.c = null;
        return r0;
    }

    private final boolean O() {
        if (C().charAt(this.a - 1) != '\"') goto L7;
        return false;
    L7:
        return true;
    }

    public static final /* synthetic */ int a(a r0) {
        return r0.a;
    }

    private final int b(int r8) {
        int r9 = G(r8);
        if (r9 == (-1)) goto L14;
        int r1 = r9 + 1;
        char r10 = C().charAt(r9);
        if (r10 == 'u') goto L7;
        char r0 = b.b(r10);
        if (r0 == 0) goto L12;
        this.d.append(r0);
        return r1;
    L12:
        y(this, "Invalid escaped char '" + r10 + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    L7:
        return d(C(), r1);
    L14:
        y(this, "Expected escape sequence to continue, got EOF", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    private final int c(int r1, int r2) {
        e(r1, r2);
        return b(r2 + 1);
    }

    private final int d(CharSequence r7, int r8) {
        int r0 = r8 + 4;
        if (r0 < r7.length()) goto L10;
        this.a = r8;
        v();
        if ((this.a + 4) < r7.length()) goto L7;
        y(this, "Unexpected EOF during unicode escape", 0, null, 6, null);
        throw new KotlinNothingValueException();
    L7:
        return d(r7, this.a);
    L10:
        this.d.append((char) ((((B(r7, r8) << 12) + (B(r7, r8 + 1) << 8)) + (B(r7, r8 + 2) << 4)) + B(r7, r8 + 3)));
        return r0;
    }

    private final boolean h(int r8) {
        int r9 = G(r8);
        if (r9 < C().length()) goto L5;
    L15:
        y(this, "EOF", 0, null, 6, null);
        throw new KotlinNothingValueException();
    L5:
        if (r9 == (-1)) goto L15;
        int r1 = r9 + 1;
        int r10 = C().charAt(r9) | ' ';
        if (r10 != 102) goto L9;
        j("alse", r1);
        return false;
    L9:
        if (r10 != 116) goto L11;
        j("rue", r1);
        return true;
    L11:
        y(this, "Expected valid boolean literal prefix, but had '" + s() + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    private final void j(String r7, int r8) {
        if ((C().length() - r8) < r7.length()) goto L13;
        int r0 = 0;
        int r1 = r7.length();
    L5:
        if (r0 >= r1) goto L11;
        if (r7.charAt(r0) != (C().charAt(r8 + r0) | ' ')) goto L9;
        r0 = r0 + 1;
        goto L5
    L9:
        y(this, "Expected valid boolean literal prefix, but had '" + s() + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    L11:
        this.a = r8 + r7.length();
        return;
    L13:
        y(this, "Unexpected end of boolean literal", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    private final String u(int r2, int r3) {
        e(r2, r3);
        String r4 = this.d.toString();
        Intrinsics.checkNotNullExpressionValue(r4, "escapedString.toString()");
        this.d.setLength(0);
        return r4;
    }

    public static /* synthetic */ Void y(a r0, String r1, int r2, String r3, int r4, Object r5) {
        if (r5 != null) goto L12;
        if ((r4 & 2) == 0) goto L7;
        r2 = r0.a;
    L7:
        if ((r4 & 4) == 0) goto L10;
        r3 = "";
    L10:
        return r0.x(r1, r2, r3);
    L12:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fail");
    }

    public final void A(@NotNull String r9) {
        Intrinsics.checkNotNullParameter(r9, "key");
        x("Encountered an unknown key '" + r9 + '\'', kotlin.text.h.n0(J(0, this.a), r9, 0, false, 6, null), "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.");
        throw new KotlinNothingValueException();
    }

    @NotNull
    protected abstract CharSequence C();

    protected final boolean D(char r4) {
        boolean r0 = false;
        if (r4 != '}') goto L6;
    L4:
        boolean r2 = true;
    L9:
        if (r2 == false) goto L12;
    L10:
        boolean r3 = true;
    L15:
        if (r3 == false) goto L18;
    L16:
        r0 = true;
    L21:
        return !r0;
    L18:
        if (r4 != ',') goto L21;
    L12:
        if (r4 == ':') goto L10;
        r3 = false;
        goto L15
    L6:
        if (r4 == ']') goto L4;
        r2 = false;
        goto L9
    }

    public final byte E() {
        CharSequence r0 = C();
        int r1 = this.a;
    L3:
        int r2 = G(r1);
        if (r2 == (-1)) goto L16;
        char r3 = r0.charAt(r2);
        if (r3 == ' ') goto L15;
        if (r3 == '\n') goto L15;
        if (r3 == '\r') goto L15;
        if (r3 == '\t') goto L15;
        this.a = r2;
        return b.a(r3);
    L15:
        r1 = r2 + 1;
        goto L3
    L16:
        this.a = r2;
        return 10;
    }

    @Nullable
    public final String F(boolean r4) {
        byte r0 = E();
        if (r4 == false) goto L8;
        if (r0 == 1) goto L7;
        if (r0 == 0) goto L7;
        return null;
    L7:
        String r5 = s();
    L11:
        this.c = r5;
        return r5;
    L8:
        if (r0 == 1) goto L10;
        return null;
    L10:
        r5 = q();
        goto L11
    }

    public abstract int G(int r1);

    public final void H(boolean r11) {
        ArrayList r0 = new ArrayList();
        byte r1 = E();
        if (r1 == 8) goto L7;
        if (r1 == 6) goto L7;
        s();
        return;
    L7:
        byte r2 = E();
        boolean r4 = true;
        if (r2 == 1) goto L9;
        if (r2 == 8) goto L17;
        if (r2 == 6) goto L17;
        r4 = false;
    L17:
        if (r4 == false) goto L20;
        r0.add(Byte.valueOf(r2));
    L35:
        m();
        if (r0.size() != 0) goto L7;
        return;
    L20:
        if (r2 != 9) goto L27;
        if (((Number) kotlin.collections.r.t0(r0)).byteValue() != 8) goto L25;
    L23:
        kotlin.collections.r.J(r0);
        goto L35
    L25:
        throw w.f(this.a, "found ] instead of } at path: " + this.b, C());
    L27:
        if (r2 != 7) goto L34;
        if (((Number) kotlin.collections.r.t0(r0)).byteValue() == 6) goto L23;
        throw w.f(this.a, "found } instead of ] at path: " + this.b, C());
    L34:
        if (r2 != 10) goto L35;
        y(this, "Unexpected end of input due to malformed JSON during ignoring unknown keys", 0, null, 6, null);
        throw new KotlinNothingValueException();
    L9:
        if (r11 == true) goto L10;
        k();
        goto L7
    L10:
        s();
        goto L7
    }

    public abstract int I();

    @NotNull
    public String J(int r2, int r3) {
        return C().subSequence(r2, r3).toString();
    }

    public abstract boolean L();

    public final boolean M() {
        int r0 = G(I());
        int r1 = C().length() - r0;
        if (r1 >= 4) goto L5;
    L19:
        return true;
    L5:
        if (r0 == (-1)) goto L19;
        int r5 = 0;
    L8:
        if (r5 >= 4) goto L13;
        if ("null".charAt(r5) != C().charAt(r0 + r5)) goto L11;
        r5 = r5 + 1;
        goto L8
    L11:
        return true;
    L13:
        if (r1 > 4) goto L15;
    L17:
        this.a = r0 + 4;
        return false;
    L15:
        if (b.a(C().charAt(r0 + 4)) != 0) goto L17;
        return true;
    }

    protected final void N(char r3) {
        int r0 = this.a - 1;
        this.a = r0;
        if (r0 >= 0) goto L5;
    L10:
        z(b.a(r3));
        throw new KotlinNothingValueException();
    L5:
        if (r3 != '\"') goto L10;
        if (Intrinsics.c(s(), "null") == false) goto L10;
        x("Expected string literal but 'null' literal was found", this.a - 4, "Use 'coerceInputValues = true' in 'Json {}` builder to coerce nulls to default values.");
        throw new KotlinNothingValueException();
    }

    protected void e(int r3, int r4) {
        this.d.append(C(), r3, r4);
    }

    public abstract boolean f();

    public final boolean g() {
        return h(I());
    }

    public final boolean i() {
        int r0 = I();
        if (r0 != C().length()) goto L5;
        y(this, "EOF", 0, null, 6, null);
        throw new KotlinNothingValueException();
    L5:
        if (C().charAt(r0) != '\"') goto L7;
        r0 = r0 + 1;
        boolean r1 = true;
    L8:
        boolean r2 = h(r0);
        if (r1 == true) goto L11;
    L19:
        return r2;
    L11:
        if (this.a != C().length()) goto L13;
        y(this, "EOF", 0, null, 6, null);
        throw new KotlinNothingValueException();
    L13:
        if (C().charAt(this.a) != '\"') goto L15;
        this.a++;
        goto L19
    L15:
        y(this, "Expected closing quotation mark", 0, null, 6, null);
        throw new KotlinNothingValueException();
    L7:
        r1 = false;
        goto L8
    }

    @NotNull
    public abstract String k();

    @Nullable
    public abstract String l(@NotNull String r1, boolean r2);

    public abstract byte m();

    public final byte n(byte r2) {
        byte r0 = m();
        if (r0 != r2) goto L5;
        return r0;
    L5:
        z(r2);
        throw new KotlinNothingValueException();
    }

    public abstract void o(char r1);

    public final long p() {
        int r0 = G(I());
        if (r0 < C().length()) goto L5;
    L65:
        y(this, "EOF", 0, null, 6, null);
        throw new KotlinNothingValueException();
    L5:
        if (r0 == (-1)) goto L65;
        if (C().charAt(r0) != '\"') goto L13;
        r0 = r0 + 1;
        if (r0 == C().length()) goto L11;
        boolean r1 = true;
    L14:
        int r9 = r0;
        long r11 = 0;
        boolean r5 = true;
        boolean r10 = false;
    L15:
        if (r5 == false) goto L41;
        char r13 = C().charAt(r9);
        if (r13 == '-') goto L18;
        if (b.a(r13) != 0) goto L41;
        r9 = r9 + 1;
        if (r9 == C().length()) goto L27;
        r5 = true;
    L28:
        int r14 = r13 - '0';
        if (r14 < 0) goto L32;
        if (r14 >= 10) goto L32;
        boolean r16 = true;
    L33:
        if (r16 == false) goto L39;
        r11 = (r11 * ((long) 10)) - ((long) r14);
        if (r11 <= 0) goto L15;
        y(this, "Numeric value overflow", 0, null, 6, null);
        throw new KotlinNothingValueException();
    L39:
        y(this, "Unexpected symbol '" + r13 + "' in numeric literal", 0, null, 6, null);
        throw new KotlinNothingValueException();
    L32:
        r16 = false;
        goto L33
    L27:
        r5 = false;
        goto L28
    L18:
        if (r9 != r0) goto L20;
        r9 = r9 + 1;
        r10 = true;
        goto L15
    L20:
        y(this, "Unexpected symbol '-' in numeric literal", 0, null, 6, null);
        throw new KotlinNothingValueException();
    L41:
        if (r0 == r9) goto L63;
        if (r10 == true) goto L44;
    L45:
        if (r1 == false) goto L54;
        if (r5 == true) goto L48;
        y(this, "EOF", 0, null, 6, null);
        throw new KotlinNothingValueException();
    L48:
        if (C().charAt(r9) != '\"') goto L50;
        r9 = r9 + 1;
        goto L54
    L50:
        y(this, "Expected closing quotation mark", 0, null, 6, null);
        throw new KotlinNothingValueException();
    L54:
        this.a = r9;
        if (r10 == false) goto L58;
        return r11;
    L58:
        if (r11 != Long.MIN_VALUE) goto L60;
        y(this, "Numeric value overflow", 0, null, 6, null);
        throw new KotlinNothingValueException();
    L60:
        return -r11;
    L44:
        if (r0 != (r9 - 1)) goto L45;
    L63:
        y(this, "Expected numeric literal", 0, null, 6, null);
        throw new KotlinNothingValueException();
    L11:
        y(this, "EOF", 0, null, 6, null);
        throw new KotlinNothingValueException();
    L13:
        r1 = false;
        goto L14
    }

    @NotNull
    public final String q() {
        if (this.c == null) goto L7;
        return K();
    L7:
        return k();
    }

    @NotNull
    protected final String r(@NotNull CharSequence r12, int r13, int r14) {
        Intrinsics.checkNotNullParameter(r12, "source");
        char r0 = r12.charAt(r14);
        boolean r1 = false;
    L4:
        if (r0 == '\"') goto L20;
        if (r0 != '\\') goto L12;
        int r7 = G(c(r13, r14));
        if (r7 == (-1)) goto L10;
    L9:
        r13 = r7;
        r14 = r13;
        r1 = true;
    L19:
        r0 = r12.charAt(r14);
        goto L4
    L10:
        y(this, "EOF", r7, null, 4, null);
        throw new KotlinNothingValueException();
    L12:
        r14 = r14 + 1;
        if (r14 < r12.length()) goto L19;
        e(r13, r14);
        r7 = G(r14);
        if (r7 != (-1)) goto L9;
        y(this, "EOF", r7, null, 4, null);
        throw new KotlinNothingValueException();
    L20:
        if (r1 == true) goto L22;
        String r15 = J(r13, r14);
    L23:
        this.a = r14 + 1;
        return r15;
    L22:
        r15 = u(r13, r14);
        goto L23
    }

    @NotNull
    public final String s() {
        if (this.c != null) goto L5;
        int r3 = I();
        if (r3 < C().length()) goto L9;
    L33:
        y(this, "EOF", r3, null, 4, null);
        throw new KotlinNothingValueException();
    L9:
        if (r3 == (-1)) goto L33;
        byte r1 = b.a(C().charAt(r3));
        if (r1 == 1) goto L13;
        if (r1 != 0) goto L31;
        boolean r4 = false;
    L17:
        if (b.a(C().charAt(r3)) != 0) goto L25;
        r3 = r3 + 1;
        if (r3 < C().length()) goto L17;
        e(this.a, r3);
        int r5 = G(r3);
        if (r5 == (-1)) goto L22;
        r3 = r5;
        r4 = true;
        goto L17
    L22:
        this.a = r3;
        return u(0, 0);
    L25:
        int r0 = this.a;
        if (r4 == true) goto L28;
        String r2 = J(r0, r3);
    L29:
        this.a = r3;
        return r2;
    L28:
        r2 = u(r0, r3);
        goto L29
    L31:
        y(this, "Expected beginning of the string, but got " + C().charAt(r3), 0, null, 6, null);
        throw new KotlinNothingValueException();
    L13:
        return q();
    L5:
        return K();
    }

    @NotNull
    public final String t() {
        String r0 = s();
        if (Intrinsics.c(r0, "null") == true) goto L5;
    L9:
        return r0;
    L5:
        if (O() == false) goto L9;
        y(this, "Unexpected 'null' value instead of string literal", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    @NotNull
    public String toString() {
        return "JsonReader(source='" + C() + "', currentPosition=" + this.a + ')';
    }

    public void v() {
    }

    public final void w() {
        if (m() != 10) goto L5;
        return;
    L5:
        y(this, "Expected EOF after parsing, but had " + C().charAt(this.a - 1) + " instead", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    @NotNull
    public final Void x(@NotNull String r3, int r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
        Intrinsics.checkNotNullParameter(r5, "hint");
        if (r5.length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        String r6 = "";
    L10:
        throw w.f(r4, r3 + " at path: " + this.b.a() + r6, C());
    L8:
        r6 = '\n' + r5;
        goto L10
    L5:
        r0 = false;
        goto L6
    }

    @NotNull
    public final Void z(byte r10) {
        if (r10 != 1) goto L6;
        String r11 = "quotation mark '\"'";
    L25:
        if (this.a != C().length()) goto L27;
    L30:
        String r1 = "EOF";
    L31:
        y(this, "Expected " + r11 + ", but had '" + r1 + "' instead", this.a - 1, null, 4, null);
        throw new KotlinNothingValueException();
    L27:
        if (this.a <= 0) goto L30;
        r1 = String.valueOf(C().charAt(this.a - 1));
        goto L31
    L6:
        if (r10 != 4) goto L9;
        r11 = "comma ','";
        goto L25
    L9:
        if (r10 != 5) goto L12;
        r11 = "colon ':'";
        goto L25
    L12:
        if (r10 != 6) goto L15;
        r11 = "start of the object '{'";
        goto L25
    L15:
        if (r10 != 7) goto L18;
        r11 = "end of the object '}'";
        goto L25
    L18:
        if (r10 != 8) goto L21;
        r11 = "start of the array '['";
        goto L25
    L21:
        if (r10 != 9) goto L23;
        r11 = "end of the array ']'";
        goto L25
    L23:
        r11 = "valid token";
        goto L25
    }
}
