package com.tradplus.ads.common.serialization.parser;

import com.tradplus.ads.common.serialization.JSON;
import com.tradplus.ads.common.serialization.JSONException;
import com.tradplus.ads.common.serialization.util.IOUtils;
import java.io.Closeable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Locale;
import java.util.TimeZone;
import java.util.UUID;
import okio.internal._BufferKt;

/* JADX INFO: loaded from: classes4.dex */
public abstract class JSONLexerBase implements JSONLexer, Closeable {
    private static final ThreadLocal<char[]> SBUF_LOCAL = null;
    protected static final int[] digits = null;
    protected static final char[] typeFieldName = null;
    protected int bp;
    protected Calendar calendar;
    protected char ch;
    protected int eofPos;
    protected int features;
    protected boolean hasSpecial;
    protected Locale locale;
    public int matchStat;
    protected int nanos;
    protected int np;
    protected int pos;
    protected char[] sbuf;
    protected int sp;
    protected String stringDefaultValue;
    protected TimeZone timeZone;
    protected int token;

    static {
        SBUF_LOCAL = new ThreadLocal();
        typeFieldName = ("\"" + JSON.DEFAULT_TYPE_KEY + "\":\"").toCharArray();
        digits = new int[103];
        int r0 = 48;
    L4:
        if (r0 > 57) goto L6;
        digits[r0] = r0 - 48;
        r0 = r0 + 1;
        goto L4
    L6:
        int r1 = 97;
    L8:
        if (r1 > 102) goto L10;
        digits[r1] = (r1 - 97) + 10;
        r1 = r1 + 1;
        goto L8
    L10:
        int r2 = 65;
    L12:
        if (r2 > 70) goto L14;
        digits[r2] = (r2 - 65) + 10;
        r2 = r2 + 1;
        goto L12
    }

    public JSONLexerBase(int r3) {
        this.calendar = null;
        this.timeZone = JSON.defaultTimeZone;
        this.locale = JSON.defaultLocale;
        this.matchStat = 0;
        this.stringDefaultValue = null;
        this.nanos = 0;
        this.features = r3;
        if ((r3 & Feature.InitStringFieldAsEmpty.mask) == 0) goto L5;
        this.stringDefaultValue = "";
    L5:
        char[] r4 = SBUF_LOCAL.get();
        this.sbuf = r4;
        if (r4 != null) goto L9;
        this.sbuf = new char[512];
        return;
    }

    public static boolean isWhitespace(char r1) {
        if (r1 > ' ') goto L16;
        if (r1 != ' ') goto L6;
    L15:
        return true;
    L6:
        if (r1 == '\n') goto L15;
        if (r1 == '\r') goto L15;
        if (r1 == '\t') goto L15;
        if (r1 == '\f') goto L15;
        if (r1 == '\b') goto L15;
    L16:
        return false;
    }

    public static String readString(char[] r12, int r13) {
        char[] r0 = new char[r13];
        int r2 = 0;
        int r3 = 0;
    L3:
        if (r2 >= r13) goto L54;
        char r4 = r12[r2];
        if (r4 == '\\') goto L7;
        int r5 = r3 + 1;
        r0[r3] = r4;
    L51:
        r3 = r5;
    L52:
        r2 = r2 + 1;
        goto L3
    L7:
        r2 = r2 + 1;
        char r6 = r12[r2];
        if (r6 != '\"') goto L10;
        int r7 = r3 + 1;
        r0[r3] = '\"';
    L50:
        r5 = r7;
        goto L51
    L10:
        if (r6 != '\'') goto L12;
        r7 = r3 + 1;
        r0[r3] = '\'';
        goto L50
    L12:
        if (r6 == 'F') goto L47;
        if (r6 != '\\') goto L15;
        r7 = r3 + 1;
        r0[r3] = '\\';
        goto L50
    L15:
        if (r6 != 'b') goto L17;
        r7 = r3 + 1;
        r0[r3] = '\b';
        goto L50
    L17:
        if (r6 == 'f') goto L47;
        if (r6 != 'n') goto L21;
        r7 = r3 + 1;
        r0[r3] = '\n';
        goto L50
    L21:
        if (r6 != 'r') goto L23;
        r7 = r3 + 1;
        r0[r3] = '\r';
        goto L50
    L23:
        if (r6 != 'x') goto L25;
        int r8 = r3 + 1;
        int[] r9 = digits;
        int r10 = r2 + 1;
        int r11 = r9[r12[r10]] * 16;
        r2 = r10 + 1;
        r0[r3] = (char) (r11 + r9[r12[r2]]);
    L42:
        r3 = r8;
        goto L52
    L25:
        switch(r6) {
            case 47: goto L37;
            case 48: goto L36;
            case 49: goto L35;
            case 50: goto L34;
            case 51: goto L33;
            case 52: goto L32;
            case 53: goto L31;
            case 54: goto L30;
            case 55: goto L29;
            default: goto L26;
        };
    L26:
        switch(r6) {
            case 116: goto L40;
            case 117: goto L39;
            case 118: goto L38;
            default: goto L28;
        };
    L38:
        r7 = r3 + 1;
        r0[r3] = 11;
        goto L50
    L39:
        r8 = r3 + 1;
        int r14 = r2 + 1;
        int r15 = r14 + 1;
        int r16 = r15 + 1;
        r2 = r16 + 1;
        r0[r3] = (char) Integer.parseInt(new String(new char[]{r12[r14], r12[r15], r12[r16], r12[r2]}), 16);
        goto L42
    L40:
        r7 = r3 + 1;
        r0[r3] = '\t';
        goto L50
    L28:
        throw new JSONException("unclosed.str.lit");
    L29:
        r7 = r3 + 1;
        r0[r3] = 7;
        goto L50
    L30:
        r7 = r3 + 1;
        r0[r3] = 6;
        goto L50
    L31:
        r7 = r3 + 1;
        r0[r3] = 5;
        goto L50
    L32:
        r7 = r3 + 1;
        r0[r3] = 4;
        goto L50
    L33:
        r7 = r3 + 1;
        r0[r3] = 3;
        goto L50
    L34:
        r7 = r3 + 1;
        r0[r3] = 2;
        goto L50
    L35:
        r7 = r3 + 1;
        r0[r3] = 1;
        goto L50
    L36:
        r7 = r3 + 1;
        r0[r3] = 0;
        goto L50
    L37:
        r7 = r3 + 1;
        r0[r3] = '/';
    L47:
        r7 = r3 + 1;
        r0[r3] = '\f';
        goto L50
    L54:
        return new String(r0, 0, r3);
    }

    private void scanStringSingleQuote() {
        this.np = this.bp;
        this.hasSpecial = false;
    L3:
        char r1 = next();
        if (r1 == '\'') goto L5;
        boolean r10 = true;
        if (r1 == 26) goto L10;
        if (r1 == '\\') goto L16;
        if (this.hasSpecial == true) goto L86;
        this.sp++;
        goto L3
    L86:
        int r2 = this.sp;
        char[] r3 = this.sbuf;
        if (r2 == r3.length) goto L88;
        this.sp = r2 + 1;
        r3[r2] = r1;
    L88:
        putChar(r1);
        goto L3
    L16:
        if (this.hasSpecial == true) goto L21;
        this.hasSpecial = true;
        int r4 = this.sp;
        char[] r7 = this.sbuf;
        if (r4 <= r7.length) goto L20;
        char[] r5 = new char[r4 * 2];
        System.arraycopy(r7, 0, r5, 0, r7.length);
        this.sbuf = r5;
    L20:
        copyTo(this.np + 1, this.sp, this.sbuf);
    L21:
        char r6 = next();
        if (r6 == '\"') goto L82;
        if (r6 != '\'') goto L25;
        r1 = '\'';
        goto L88
    L25:
        if (r6 == 'F') goto L80;
        if (r6 != '\\') goto L28;
        r1 = '\\';
        goto L88
    L28:
        if (r6 != 'b') goto L30;
        r1 = '\b';
        goto L88
    L30:
        if (r6 == 'f') goto L80;
        if (r6 != 'n') goto L34;
        r1 = '\n';
        goto L88
    L34:
        if (r6 != 'r') goto L36;
        r1 = '\r';
        goto L88
    L36:
        if (r6 == 'x') goto L54;
        switch(r6) {
            case 47: goto L49;
            case 48: goto L48;
            case 49: goto L47;
            case 50: goto L46;
            case 51: goto L45;
            case 52: goto L44;
            case 53: goto L43;
            case 54: goto L42;
            case 55: goto L41;
            default: goto L38;
        };
    L38:
        switch(r6) {
            case 116: goto L53;
            case 117: goto L51;
            case 118: goto L50;
            default: goto L39;
        };
    L50:
        r1 = 11;
        goto L88
    L51:
        int r8 = Integer.parseInt(new String(new char[]{next(), next(), next(), next()}), 16);
    L52:
        r1 = (char) r8;
        goto L88
    L53:
        r1 = '\t';
        goto L88
    L39:
        this.ch = r6;
        throw new JSONException("unclosed single-quote string");
    L41:
        r1 = 7;
        goto L88
    L42:
        r1 = 6;
        goto L88
    L43:
        r1 = 5;
        goto L88
    L44:
        r1 = 4;
        goto L88
    L45:
        r1 = 3;
        goto L88
    L46:
        r1 = 2;
        goto L88
    L47:
        r1 = 1;
        goto L88
    L48:
        r1 = 0;
        goto L88
    L49:
        r1 = '/';
        goto L88
    L54:
        char r9 = next();
        char r11 = next();
        if (r9 < '0') goto L57;
        if (r9 > '9') goto L57;
    L61:
        boolean r12 = true;
    L63:
        if (r11 < '0') goto L65;
        if (r11 > '9') goto L65;
    L71:
        if (r12 == false) goto L75;
        if (r10 == false) goto L75;
        int[] r13 = digits;
        r8 = (r13[r9] * 16) + r13[r11];
    L75:
        throw new JSONException("invalid escape character \\x" + r9 + r11);
    L65:
        if (r11 < 'a') goto L67;
        if (r11 <= 'f') goto L71;
    L67:
        if (r11 < 'A') goto L70;
        if (r11 <= 'F') goto L71;
    L70:
        r10 = false;
    L57:
        if (r9 < 'a') goto L59;
        if (r9 <= 'f') goto L61;
    L59:
        if (r9 < 'A') goto L62;
        if (r9 <= 'F') goto L61;
    L62:
        r12 = false;
    L80:
        r1 = '\f';
        goto L88
    L82:
        r1 = '\"';
        goto L88
    L10:
        if (isEOF() == true) goto L13;
        r1 = 26;
        goto L88
    L13:
        throw new JSONException("unclosed single-quote string");
    L5:
        this.token = 4;
        next();
    }

    public abstract String addSymbol(int r1, int r2, int r3, SymbolTable r4);

    protected abstract void arrayCopy(int r1, char[] r2, int r3, int r4);

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexer
    public abstract byte[] bytesValue();

    protected abstract boolean charArrayCompare(char[] r1);

    public abstract char charAt(int r1);

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        char[] r0 = this.sbuf;
        if (r0.length > 8192) goto L5;
        SBUF_LOCAL.set(r0);
    L5:
        this.sbuf = null;
    }

    protected abstract void copyTo(int r1, int r2, char[] r3);

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexer
    public final Number decimalValue(boolean r3) {
        char r0 = charAt((this.np + this.sp) - 1);
        if (r0 != 'F') goto L9;
        return Float.valueOf(Float.parseFloat(numberString()));
    L9:
        if (r0 == 'D') goto L11;
        if (r3 == false) goto L16;
        return decimalValue();
    L16:
        return Double.valueOf(doubleValue());
    L11:
        return Double.valueOf(Double.parseDouble(numberString()));
    L6:
        e = move-exception;
        throw new JSONException(e.getMessage() + ", " + info());
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexer
    public abstract BigDecimal decimalValue();

    public double doubleValue() {
        return Double.parseDouble(numberString());
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexer
    public float floatValue() {
        String r0 = numberString();
        float r1 = Float.parseFloat(r0);
        if (r1 != 0.0f) goto L5;
    L6:
        char r2 = r0.charAt(0);
        if (r2 > '0') goto L9;
    L13:
        return r1;
    L9:
        if (r2 > '9') goto L13;
        throw new JSONException("float overflow : " + r0);
    L5:
        if (r1 != Float.POSITIVE_INFINITY) goto L13;
        goto L6
    }

    public Calendar getCalendar() {
        return this.calendar;
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexer
    public final char getCurrent() {
        return this.ch;
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexer
    public int getFeatures() {
        return this.features;
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexer
    public Locale getLocale() {
        return this.locale;
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexer
    public TimeZone getTimeZone() {
        return this.timeZone;
    }

    public abstract int indexOf(char r1, int r2);

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexer
    public String info() {
        return "";
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexer
    public final int intValue() {
        int r1 = 0;
        if (this.np != (-1)) goto L5;
        this.np = 0;
    L5:
        int r0 = this.np;
        int r2 = this.sp + r0;
        if (charAt(r0) != '-') goto L8;
        int r3 = Integer.MIN_VALUE;
        r0 = r0 + 1;
        boolean r4 = true;
    L10:
        if (r0 >= r2) goto L12;
        r1 = -(charAt(r0) - '0');
        r0 = r0 + 1;
    L12:
        if (r0 >= r2) goto L30;
        int r8 = r0 + 1;
        char r5 = charAt(r0);
        if (r5 == 'L') goto L29;
        if (r5 == 'S') goto L29;
        if (r5 == 'B') goto L29;
        int r6 = r5 - '0';
        if (r1 < (-214748364)) goto L28;
        int r7 = r1 * 10;
        if (r7 < (r3 + r6)) goto L26;
        r1 = r7 - r6;
        r0 = r8;
        goto L12
    L26:
        throw new NumberFormatException(numberString());
    L28:
        throw new NumberFormatException(numberString());
    L29:
        r0 = r8;
    L30:
        if (r4 == false) goto L37;
        if (r0 <= (this.np + 1)) goto L35;
        return r1;
    L35:
        throw new NumberFormatException(numberString());
    L37:
        return -r1;
    L8:
        r3 = -2147483647;
        r4 = false;
        goto L10
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexer
    public final Number integerValue() {
        boolean r2 = false;
        if (this.np != (-1)) goto L5;
        this.np = 0;
    L5:
        int r1 = this.np;
        int r3 = this.sp + r1;
        char r4 = ' ';
        char r5 = charAt(r3 - 1);
        if (r5 == 'B') goto L12;
        if (r5 == 'L') goto L11;
        if (r5 != 'S') goto L14;
        r3 = r3 - 1;
        r4 = 'S';
    L14:
        if (charAt(this.np) != '-') goto L16;
        long r11 = Long.MIN_VALUE;
        r1 = r1 + 1;
        r2 = true;
    L17:
        long r13 = _BufferKt.OVERFLOW_ZONE;
        if (r1 >= r3) goto L20;
        long r8 = -(charAt(r1) - '0');
        r1 = r1 + 1;
    L21:
        if (r1 >= r3) goto L31;
        int r6 = r1 + 1;
        int r7 = charAt(r1) - '0';
        if (r8 < r13) goto L25;
        long r9 = r8 * 10;
        long r14 = r7;
        if (r9 < (r11 + r14)) goto L29;
        r8 = r9 - r14;
        r1 = r6;
        r13 = _BufferKt.OVERFLOW_ZONE;
        goto L21
    L29:
        return new BigInteger(numberString(), 10);
    L25:
        return new BigInteger(numberString(), 10);
    L31:
        if (r2 == true) goto L33;
        long r10 = -r8;
        if (r10 > 2147483647L) goto L63;
        if (r4 == 'L') goto L63;
        if (r4 == 'S') goto L55;
        int r12 = (int) r10;
        if (r4 != 'B') goto L61;
        return Byte.valueOf((byte) r12);
    L61:
        return Integer.valueOf(r12);
    L55:
        return Short.valueOf((short) r10);
    L63:
        return Long.valueOf(r10);
    L33:
        if (r1 <= (this.np + 1)) goto L49;
        if (r8 < (-2147483648L)) goto L47;
        if (r4 == 'L') goto L47;
        if (r4 != 'S') goto L41;
        return Short.valueOf((short) r8);
    L41:
        if (r4 != 'B') goto L45;
        return Byte.valueOf((byte) r8);
    L45:
        return Integer.valueOf((int) r8);
    L47:
        return Long.valueOf(r8);
    L49:
        throw new NumberFormatException(numberString());
    L20:
        r8 = 0;
        goto L21
    L16:
        r11 = -9223372036854775807L;
        goto L17
    L11:
        r3 = r3 - 1;
        r4 = 'L';
        goto L14
    L12:
        r3 = r3 - 1;
        r4 = 'B';
        goto L14
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexer
    public boolean isBlankInput() {
        int r1 = 0;
    L3:
        char r2 = charAt(r1);
        if (r2 == 26) goto L5;
        if (isWhitespace(r2) == false) goto L9;
        r1 = r1 + 1;
        goto L3
    L9:
        return false;
    L5:
        this.token = 20;
        return true;
    }

    public abstract boolean isEOF();

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexer
    public final boolean isEnabled(int r2) {
        if ((r2 & this.features) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean isEnabled(int r2, int r3) {
        if ((this.features & r3) == 0) goto L5;
    L8:
        return true;
    L5:
        if ((r2 & r3) != 0) goto L8;
        return false;
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexer
    public final boolean isEnabled(Feature r1) {
        return isEnabled(r1.mask);
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexer
    public final boolean isRef() {
        if (this.sp == 4) goto L6;
        return false;
    L6:
        if (charAt(this.np + 1) == '$') goto L8;
        return false;
    L8:
        if (charAt(this.np + 2) == 'r') goto L10;
        return false;
    L10:
        if (charAt(this.np + 3) == 'e') goto L12;
        return false;
    L12:
        if (charAt(this.np + 4) != 'f') goto L18;
        return true;
    L18:
        return false;
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexer
    public void jsonCfg(Feature r2, boolean r3) {
        int r4 = Feature.jsonCfg(this.features, r2, r3);
        this.features = r4;
        if ((r4 & Feature.InitStringFieldAsEmpty.mask) == 0) goto L6;
        this.stringDefaultValue = "";
        return;
    }

    protected void lexError(String r1, Object... r2) {
        this.token = 1;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x005c -> B:12:0x0032). Please report as a decompilation issue!!! */
    @Override // com.tradplus.ads.common.serialization.parser.JSONLexer
    public final long longValue() {
        boolean r1 = false;
        if (this.np != (-1)) goto L5;
        this.np = 0;
    L5:
        int r0 = this.np;
        int r2 = this.sp + r0;
        if (charAt(r0) != '-') goto L8;
        long r3 = Long.MIN_VALUE;
        r0 = r0 + 1;
        r1 = true;
    L10:
        if (r0 >= r2) goto L13;
        int r8 = r0 + 1;
        long r9 = -(charAt(r0) - '0');
    L12:
        r0 = r8;
    L14:
        if (r0 >= r2) goto L32;
        r8 = r0 + 1;
        char r4 = charAt(r0);
        if (r4 != 'L') goto L18;
    L31:
        r0 = r8;
        goto L32
    L18:
        if (r4 == 'S') goto L31;
        if (r4 == 'B') goto L31;
        int r5 = r4 - '0';
        if (r9 < _BufferKt.OVERFLOW_ZONE) goto L30;
        long r10 = r9 * 10;
        long r11 = r5;
        if (r10 < (r3 + r11)) goto L28;
        r9 = r10 - r11;
        goto L12
    L28:
        throw new NumberFormatException(numberString());
    L30:
        throw new NumberFormatException(numberString());
    L32:
        if (r1 == false) goto L39;
        if (r0 <= (this.np + 1)) goto L37;
        return r9;
    L37:
        throw new NumberFormatException(numberString());
    L39:
        return -r9;
    L13:
        r9 = 0;
        goto L14
    L8:
        r3 = -9223372036854775807L;
        goto L10
    }

    public int matchField(long r1) {
        throw new UnsupportedOperationException();
    }

    public final boolean matchField(char[] r4) {
    L3:
        if (charArrayCompare(r4) == true) goto L9;
        if (isWhitespace(this.ch) == false) goto L7;
        next();
        goto L3
    L7:
        return false;
    L9:
        int r0 = this.bp + r4.length;
        this.bp = r0;
        char r5 = charAt(r0);
        this.ch = r5;
        if (r5 != '{') goto L14;
        next();
        int r6 = 12;
    L12:
        this.token = r6;
    L26:
        return true;
    L14:
        if (r5 != '[') goto L17;
        next();
        r6 = 14;
        goto L12
    L17:
        if (r5 == 'S') goto L19;
    L25:
        nextToken();
        goto L26
    L19:
        if (charAt(this.bp + 1) != 'e') goto L25;
        if (charAt(this.bp + 2) != 't') goto L25;
        if (charAt(this.bp + 3) != '[') goto L25;
        int r7 = this.bp + 3;
        this.bp = r7;
        this.ch = charAt(r7);
        r6 = 21;
        goto L12
    }

    public boolean matchField2(char[] r1) {
        throw new UnsupportedOperationException();
    }

    public final int matchStat() {
        return this.matchStat;
    }

    public Collection<String> newCollectionByType(Class<?> r3) {
        if (r3.isAssignableFrom(HashSet.class) == false) goto L7;
        return new HashSet();
    L7:
        if (r3.isAssignableFrom(ArrayList.class) == false) goto L11;
        return new ArrayList();
    L11:
        if (r3.isAssignableFrom(LinkedList.class) == true) goto L13;
        return (Collection) r3.newInstance();
    L16:
        e = move-exception;
        throw new JSONException(e.getMessage(), e);
    L13:
        return new LinkedList();
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexer
    public abstract char next();

    public final void nextIdent() {
    L3:
        if (isWhitespace(this.ch) == false) goto L5;
        next();
        goto L3
    L5:
        char r0 = this.ch;
        if (r0 != '_') goto L8;
    L13:
        scanIdent();
        return;
    L8:
        if (r0 == '$') goto L13;
        if (Character.isLetter(r0) == true) goto L13;
        nextToken();
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexer
    public final void nextToken() {
        this.sp = 0;
    L3:
        this.pos = this.bp;
        char r1 = this.ch;
        if (r1 == '/') goto L5;
        if (r1 == '\"') goto L8;
        if (r1 == ',') goto L12;
        if (r1 < '0') goto L21;
        if (r1 > '9') goto L21;
        scanNumber();
        return;
    L21:
        if (r1 == '-') goto L22;
        switch(r1) {
            case 8: goto L75;
            case 9: goto L75;
            case 10: goto L75;
            case 12: goto L75;
            case 13: goto L75;
            case 32: goto L75;
            case 39: goto L61;
            case 40: goto L58;
            case 41: goto L56;
            case 43: goto L54;
            case 46: goto L52;
            case 58: goto L50;
            case 59: goto L48;
            case 78: goto L46;
            case 83: goto L46;
            case 84: goto L46;
            case 91: goto L44;
            case 93: goto L42;
            case 102: goto L40;
            case 110: goto L38;
            case 116: goto L36;
            case 117: goto L46;
            case 120: goto L34;
            case 123: goto L32;
            case 125: goto L30;
            default: goto L26;
        };
    L75:
        next();
        goto L3
    L26:
        if (isEOF() == true) goto L28;
        char r2 = this.ch;
        if (r2 <= 31) goto L75;
        if (r2 == 127) goto L75;
        lexError("illegal.char", new Object[]{String.valueOf(r2)});
        next();
        return;
    L28:
        if (this.token == 20) goto L67;
        this.token = 20;
        int r0 = this.bp;
        this.pos = r0;
        this.eofPos = r0;
        return;
    L67:
        throw new JSONException("EOF error");
    L30:
        next();
        this.token = 13;
        return;
    L32:
        next();
        this.token = 12;
        return;
    L34:
        scanHex();
        return;
    L36:
        scanTrue();
        return;
    L38:
        scanNullOrNew();
        return;
    L40:
        scanFalse();
        return;
    L42:
        next();
        this.token = 15;
        return;
    L44:
        next();
        this.token = 14;
        return;
    L46:
        scanIdent();
        return;
    L48:
        next();
        this.token = 24;
        return;
    L50:
        next();
        this.token = 17;
        return;
    L52:
        next();
        this.token = 25;
        return;
    L54:
        next();
        scanNumber();
        return;
    L56:
        next();
        this.token = 11;
        return;
    L58:
        next();
        this.token = 10;
        return;
    L61:
        if (isEnabled(Feature.AllowSingleQuotes) == false) goto L65;
        scanStringSingleQuote();
        return;
    L65:
        throw new JSONException("Feature.AllowSingleQuotes is false");
    L22:
        scanNumber();
        return;
    L12:
        next();
        this.token = 16;
        return;
    L8:
        scanString();
        return;
    L5:
        skipComment();
        goto L3
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexer
    public final void nextToken(int r11) {
        this.sp = 0;
    L4:
        if (r11 != 2) goto L6;
        char r1 = this.ch;
        if (r1 < '0') goto L76;
        if (r1 > '9') goto L76;
        this.pos = this.bp;
        scanNumber();
        return;
    L76:
        if (r1 == '\"') goto L77;
        if (r1 == '[') goto L80;
        if (r1 == '{') goto L83;
    L85:
        char r2 = this.ch;
        if (r2 == ' ') goto L98;
        if (r2 == '\n') goto L98;
        if (r2 == '\r') goto L98;
        if (r2 == '\t') goto L98;
        if (r2 == '\f') goto L98;
        if (r2 == '\b') goto L98;
        nextToken();
        return;
    L98:
        next();
        goto L4
    L83:
        this.token = 12;
        next();
        return;
    L80:
        this.token = 14;
        next();
        return;
    L77:
        this.pos = this.bp;
        scanString();
        return;
    L6:
        if (r11 == 4) goto L57;
        if (r11 != 12) goto L9;
        char r3 = this.ch;
        if (r3 == '{') goto L52;
        if (r3 != '[') goto L85;
        this.token = 14;
        next();
        return;
    L52:
        this.token = 12;
        next();
        return;
    L9:
        if (r11 == 18) goto L48;
        if (r11 == 20) goto L45;
        switch(r11) {
            case 14: goto L37;
            case 15: goto L34;
            case 16: goto L15;
            default: goto L85;
        };
    L15:
        char r6 = this.ch;
        if (r6 == ',') goto L17;
        if (r6 == '}') goto L21;
        if (r6 == ']') goto L24;
        if (r6 == 26) goto L27;
        if (r6 != 'n') goto L85;
        scanNullOrNew(false);
        return;
    L27:
        this.token = 20;
        return;
    L24:
        this.token = 15;
        next();
        return;
    L21:
        this.token = 13;
        next();
        return;
    L17:
        this.token = 16;
        next();
        return;
    L37:
        char r4 = this.ch;
        if (r4 == '[') goto L39;
        if (r4 != '{') goto L85;
        this.token = 12;
        next();
        return;
    L39:
        this.token = 14;
        next();
        return;
    L34:
        if (this.ch != ']') goto L45;
        this.token = 15;
        next();
        return;
    L45:
        if (this.ch != 26) goto L85;
        this.token = 20;
        return;
    L48:
        nextIdent();
        return;
    L57:
        char r5 = this.ch;
        if (r5 == '\"') goto L59;
        if (r5 < '0') goto L65;
        if (r5 > '9') goto L65;
        this.pos = this.bp;
        scanNumber();
        return;
    L65:
        if (r5 == '[') goto L66;
        if (r5 != '{') goto L85;
        this.token = 12;
        next();
        return;
    L66:
        this.token = 14;
        next();
        return;
    L59:
        this.pos = this.bp;
        scanString();
    }

    public final void nextTokenWithChar(char r4) {
        this.sp = 0;
    L3:
        char r0 = this.ch;
        if (r0 == r4) goto L5;
        if (r0 == ' ') goto L22;
        if (r0 == '\n') goto L22;
        if (r0 == '\r') goto L22;
        if (r0 == '\t') goto L22;
        if (r0 == '\f') goto L22;
        if (r0 == '\b') goto L22;
        throw new JSONException("not match " + r4 + " - " + this.ch + ", info : " + info());
    L22:
        next();
        goto L3
    L5:
        next();
        nextToken();
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexer
    public final void nextTokenWithColon() {
        nextTokenWithChar(':');
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexer
    public final void nextTokenWithColon(int r1) {
        nextTokenWithChar(':');
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexer
    public abstract String numberString();

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexer
    public final int pos() {
        return this.pos;
    }

    protected final void putChar(char r5) {
        int r0 = this.sp;
        char[] r1 = this.sbuf;
        if (r0 != r1.length) goto L5;
        char[] r2 = new char[r1.length * 2];
        System.arraycopy(r1, 0, r2, 0, r1.length);
        this.sbuf = r2;
    L5:
        char[] r3 = this.sbuf;
        int r4 = this.sp;
        this.sp = r4 + 1;
        r3[r4] = r5;
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexer
    public final void resetStringPosition() {
        this.sp = 0;
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexer
    public boolean scanBoolean(char r10) {
        boolean r0 = false;
        this.matchStat = 0;
        char r1 = charAt(this.bp + 0);
        int r3 = 5;
        if (r1 != 't') goto L14;
        if (charAt(this.bp + 1) == 'r') goto L7;
    L11:
        this.matchStat = -1;
        return false;
    L7:
        if (charAt((this.bp + 1) + 1) != 'u') goto L11;
        if (charAt((this.bp + 1) + 2) != 'e') goto L11;
        r1 = charAt(this.bp + 4);
        r0 = true;
    L34:
        if (r1 == r10) goto L35;
        if (isWhitespace(r1) == false) goto L40;
        r1 = charAt(this.bp + r3);
        r3 = r3 + 1;
        goto L34
    L40:
        this.matchStat = -1;
        return r0;
    L35:
        int r11 = this.bp + r3;
        this.bp = r11;
        this.ch = charAt(r11);
        this.matchStat = 3;
        return r0;
    L14:
        if (r1 != 'f') goto L27;
        if (charAt(this.bp + 1) == 'a') goto L18;
    L24:
        this.matchStat = -1;
        return false;
    L18:
        if (charAt((this.bp + 1) + 1) != 'l') goto L24;
        if (charAt((this.bp + 1) + 2) != 's') goto L24;
        if (charAt((this.bp + 1) + 3) != 'e') goto L24;
        r1 = charAt(this.bp + 5);
        r3 = 6;
        goto L34
    L27:
        if (r1 != '1') goto L31;
        r1 = charAt(this.bp + 1);
        r0 = true;
    L29:
        r3 = 2;
        goto L34
    L31:
        if (r1 != '0') goto L33;
        r1 = charAt(this.bp + 1);
        goto L29
    L33:
        r3 = 1;
        goto L34
    }

    public Date scanDate(char r18) {
        boolean r0 = false;
        this.matchStat = 0;
        char r2 = charAt(this.bp + 0);
        int r4 = 5;
        if (r2 != '\"') goto L30;
        int r3 = indexOf('\"', this.bp + 1);
        if (r3 == (-1)) goto L29;
        int r5 = this.bp + 1;
        String r6 = subString(r5, r3 - r5);
        if (r6.indexOf(92) == (-1)) goto L17;
    L8:
        int r7 = r3 - 1;
        int r10 = 0;
    L9:
        if (r7 < 0) goto L14;
        if (charAt(r7) != '\\') goto L14;
        r10 = r10 + 1;
        r7 = r7 - 1;
    L14:
        if ((r10 % 2) == 0) goto L15;
        r3 = indexOf('\"', r3 + 1);
        goto L8
    L15:
        int r8 = this.bp + 1;
        int r9 = r3 - r8;
        r6 = readString(sub_chars(r8, r9), r9);
    L17:
        int r11 = this.bp;
        int r12 = ((r3 - (r11 + 1)) + 1) + 1;
        int r13 = r12 + 1;
        r2 = charAt(r11 + r12);
        JSONScanner r14 = new JSONScanner(r6);
    L25:
        th = move-exception;
        r14.close();
        throw th;
    L19:
        if (r14.scanISO8601DateIfMatch(false) == false) goto L22;
        Date r1 = r14.getCalendar().getTime();     // Catch: Throwable -> L25
        r14.close();
        r4 = r13;
    L66:
        if (r2 != ',') goto L70;
        int r15 = this.bp + r4;
        this.bp = r15;
        this.ch = charAt(r15);
        this.matchStat = 3;
        this.token = 16;
        return r1;
    L70:
        if (r2 != ']') goto L88;
        int r16 = r4 + 1;
        char r17 = charAt(this.bp + r4);
        if (r17 != ',') goto L75;
        this.token = 16;
    L74:
        int r19 = this.bp + r16;
        this.bp = r19;
        this.ch = charAt(r19);
    L84:
        this.matchStat = 4;
        return r1;
    L75:
        if (r17 != ']') goto L79;
        int r20 = 15;
    L77:
        this.token = r20;
        goto L74
    L79:
        if (r17 != '}') goto L82;
        r20 = 13;
        goto L77
    L82:
        if (r17 != 26) goto L86;
        this.token = 20;
        this.bp += r16 - 1;
        this.ch = 26;
        goto L84
    L86:
        this.matchStat = -1;
        return null;
    L88:
        this.matchStat = -1;
        return null;
    L22:
        this.matchStat = -1;     // Catch: Throwable -> L25
        r14.close();
        return null;
    L29:
        throw new JSONException("unclosed str");
    L30:
        char r21 = '9';
        int r110 = 2;
        if (r2 == '-') goto L46;
        if (r2 < '0') goto L36;
        if (r2 <= '9') goto L46;
    L36:
        if (r2 == 'n') goto L38;
    L44:
        this.matchStat = -1;
        return null;
    L38:
        if (charAt(this.bp + 1) != 'u') goto L44;
        if (charAt((this.bp + 1) + 1) != 'l') goto L44;
        if (charAt((this.bp + 1) + 2) != 'l') goto L44;
        this.matchStat = 5;
        r2 = charAt(this.bp + 4);
        r1 = null;
    L46:
        if (r2 != '-') goto L48;
        r2 = charAt(this.bp + 1);
        r0 = true;
    L50:
        if (r2 < '0') goto L57;
        if (r2 > '9') goto L57;
        long r111 = r2 - '0';
    L53:
        int r112 = r110 + 1;
        r2 = charAt(this.bp + r110);
        if (r2 < '0') goto L59;
        if (r2 > r21) goto L59;
        r111 = (r111 * 10) + ((long) (r2 - '0'));
        r110 = r112;
        r21 = '9';
    L59:
        if (r111 >= 0) goto L62;
        this.matchStat = -1;
        return null;
    L62:
        if (r0 == false) goto L64;
        r111 = -r111;
    L64:
        r1 = new Date(r111);
        r4 = r112;
    L57:
        r111 = 0;
        r112 = r110;
        goto L59
    L48:
        r110 = 1;
        goto L50
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:115:0x01c0 -> B:116:0x01c2). Please report as a decompilation issue!!! */
    @Override // com.tradplus.ads.common.serialization.parser.JSONLexer
    public BigDecimal scanDecimal(char r20) {
        this.matchStat = 0;
        char r2 = charAt(this.bp + 0);
        if (r2 != '\"') goto L5;
        boolean r5 = true;
    L7:
        if (r5 == false) goto L9;
        r2 = charAt(this.bp + 1);
        int r7 = 2;
    L11:
        if (r2 != '-') goto L13;
        boolean r9 = true;
    L14:
        if (r9 == false) goto L17;
        r2 = charAt(this.bp + r7);
        r7 = r7 + 1;
    L17:
        if (r2 < '0') goto L95;
        if (r2 > '9') goto L95;
    L20:
        int r17 = r7 + 1;
        char r3 = charAt(this.bp + r7);
        if (r3 < '0') goto L25;
        if (r3 > '9') goto L25;
        r7 = r17;
    L25:
        if (r3 != '.') goto L27;
        boolean r8 = true;
    L28:
        if (r8 == false) goto L39;
        int r10 = r17 + 1;
        char r4 = charAt(this.bp + r17);
        if (r4 < '0') goto L36;
        if (r4 > '9') goto L36;
    L32:
        r17 = r10 + 1;
        r3 = charAt(this.bp + r10);
        if (r3 < '0') goto L39;
        if (r3 > '9') goto L39;
        r10 = r17;
    L36:
        this.matchStat = -1;
        return null;
    L39:
        if (r3 != 'e') goto L41;
    L44:
        boolean r11 = true;
    L45:
        if (r11 == false) goto L57;
        int r12 = r17 + 1;
        r3 = charAt(this.bp + r17);
        if (r3 == '+') goto L121;
        if (r3 == '-') goto L121;
        int r13 = r12;
        boolean r14 = r5;
        JSONLexerBase r6 = this;
    L53:
        if (r3 < '0') goto L56;
        if (r3 > '9') goto L56;
        JSONLexerBase r15 = r6;
        boolean r16 = r14;
        int r18 = r13;
        r13 = r18 + 1;
        r6 = r15;
        r3 = r15.charAt(r15.bp + r18);
        r14 = r16;
    L56:
        r17 = r13;
        boolean r19 = r14;
        JSONLexerBase r21 = r6;
        r5 = r19;
    L58:
        if (r5 == false) goto L63;
        if (r3 == '\"') goto L62;
        r21.matchStat = -1;
        return null;
    L62:
        int r22 = r17 + 1;
        r3 = r21.charAt(r21.bp + r17);
        int r23 = r21.bp;
        int r24 = r23 + 1;
        int r25 = ((r23 + r22) - r24) - 2;
        r17 = r22;
    L65:
        if (r25 > 65535) goto L93;
        char[] r26 = r21.sub_chars(r24, r25);
        BigDecimal r27 = new BigDecimal(r26, 0, r26.length, MathContext.UNLIMITED);
        if (r3 != ',') goto L71;
        int r1 = r21.bp + r17;
        r21.bp = r1;
        r21.ch = r21.charAt(r1);
        r21.matchStat = 3;
        r21.token = 16;
        return r27;
    L71:
        if (r3 != ']') goto L90;
        int r28 = r17 + 1;
        char r29 = r21.charAt(r21.bp + r17);
        if (r29 != ',') goto L77;
        r21.token = 16;
    L75:
        int r30 = r21.bp + r28;
        r21.bp = r30;
        char r31 = r21.charAt(r30);
    L76:
        r21.ch = r31;
        r21.matchStat = 4;
        return r27;
    L77:
        if (r29 != ']') goto L81;
        int r32 = 15;
    L79:
        r21.token = r32;
        goto L75
    L81:
        if (r29 != '}') goto L83;
        r32 = 13;
        goto L79
    L83:
        r31 = 26;
        if (r29 != 26) goto L88;
        r21.token = 20;
        r21.bp += r28 - 1;
        goto L76
    L88:
        r21.matchStat = -1;
        return null;
    L90:
        r21.matchStat = -1;
        return null;
    L93:
        throw new JSONException("decimal overflow");
    L63:
        r24 = r21.bp;
        r25 = ((r24 + r17) - r24) - 1;
    L121:
        r13 = r12 + 1;
        boolean r110 = r5;
        r6 = this;
        r3 = charAt(this.bp + r12);
        r14 = r110;
        goto L53
    L57:
        r21 = this;
        goto L58
    L41:
        if (r3 == 'E') goto L44;
        r11 = false;
        goto L45
    L27:
        r8 = false;
    L95:
        if (r2 == 'n') goto L97;
    L119:
        this.matchStat = -1;
        return null;
    L97:
        if (charAt(this.bp + r7) != 'u') goto L119;
        if (charAt((this.bp + r7) + 1) != 'l') goto L119;
        if (charAt((this.bp + r7) + 2) != 'l') goto L119;
        this.matchStat = 5;
        int r33 = r7 + 3;
        int r34 = r33 + 1;
        char r35 = charAt(this.bp + r33);
        if (r5 == false) goto L106;
        if (r35 != '\"') goto L106;
        JSONLexerBase r36 = this;
    L116:
        r35 = r36.charAt(r36.bp + r34);
        r34 = r34 + 1;
    L107:
        if (r35 != ',') goto L111;
        int r37 = r36.bp + r34;
        r36.bp = r37;
        r36.ch = r36.charAt(r37);
        r36.matchStat = 5;
        r36.token = 16;
        return null;
    L111:
        if (r35 != '}') goto L115;
        int r38 = r36.bp + r34;
        r36.bp = r38;
        r36.ch = r36.charAt(r38);
        r36.matchStat = 5;
        r36.token = 13;
        return null;
    L115:
        if (isWhitespace(r35) == true) goto L116;
        r36.matchStat = -1;
        return null;
    L106:
        r36 = this;
        goto L107
    L13:
        r9 = false;
        goto L14
    L9:
        r7 = 1;
        goto L11
    L5:
        r5 = false;
        goto L7
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:102:0x01ab -> B:103:0x01ad). Please report as a decompilation issue!!! */
    @Override // com.tradplus.ads.common.serialization.parser.JSONLexer
    public double scanDouble(char r23) {
        this.matchStat = 0;
        char r2 = charAt(this.bp + 0);
        if (r2 != '\"') goto L5;
        boolean r5 = true;
    L6:
        if (r5 == false) goto L8;
        r2 = charAt(this.bp + 1);
        int r7 = 2;
    L10:
        if (r2 != '-') goto L12;
        boolean r9 = true;
    L13:
        if (r9 == false) goto L16;
        r2 = charAt(this.bp + r7);
        r7 = r7 + 1;
    L16:
        if (r2 >= '0') goto L18;
    L79:
        boolean r20 = r5;
        if (r2 == 'n') goto L82;
    L106:
        this.matchStat = -1;
        return 0.0d;
    L82:
        if (charAt(this.bp + r7) != 'u') goto L106;
        if (charAt((this.bp + r7) + 1) != 'l') goto L106;
        if (charAt((this.bp + r7) + 2) != 'l') goto L106;
        this.matchStat = 5;
        int r8 = r7 + 3;
        int r3 = r8 + 1;
        char r4 = charAt(this.bp + r8);
        if (r20 == true) goto L90;
    L92:
        JSONLexerBase r6 = this;
    L94:
        if (r4 != ',') goto L98;
        int r10 = r6.bp + r3;
        r6.bp = r10;
        r6.ch = r6.charAt(r10);
        r6.matchStat = 5;
        r6.token = 16;
        return 0.0d;
    L98:
        if (r4 != ']') goto L102;
        int r11 = r6.bp + r3;
        r6.bp = r11;
        r6.ch = r6.charAt(r11);
        r6.matchStat = 5;
        r6.token = 15;
        return 0.0d;
    L102:
        if (isWhitespace(r4) == false) goto L104;
    L103:
        r4 = r6.charAt(r6.bp + r3);
        r3 = r3 + 1;
        goto L94
    L104:
        r6.matchStat = -1;
        return 0.0d;
    L90:
        if (r4 != '\"') goto L92;
        r6 = this;
        goto L103
    L18:
        if (r2 > '9') goto L79;
        long r12 = r2 - '0';
    L20:
        int r17 = r7 + 1;
        char r13 = charAt(this.bp + r7);
        if (r13 < '0') goto L24;
        if (r13 > '9') goto L24;
        r12 = (r12 * 10) + ((long) (r13 - '0'));
        r7 = r17;
        r5 = r5;
    L24:
        boolean r21 = r5;
        long r14 = 1;
        if (r13 != '.') goto L27;
        boolean r15 = true;
    L28:
        if (r15 == false) goto L41;
        int r16 = r17 + 1;
        char r18 = charAt(this.bp + r17);
        if (r18 < '0') goto L38;
        if (r18 > '9') goto L38;
        r12 = (r12 * 10) + ((long) (r18 - '0'));
        long r19 = 10;
    L33:
        r17 = r16 + 1;
        r13 = charAt(this.bp + r16);
        if (r13 < '0') goto L37;
        if (r13 > '9') goto L37;
        r12 = (r12 * 10) + ((long) (r13 - '0'));
        r19 = r19 * 10;
        r16 = r17;
    L37:
        r14 = r19;
    L38:
        this.matchStat = -1;
        return 0.0d;
    L41:
        if (r13 != 'e') goto L43;
    L46:
        boolean r110 = true;
    L47:
        if (r110 == false) goto L59;
        int r22 = r17 + 1;
        r13 = charAt(this.bp + r17);
        if (r13 == '+') goto L53;
        if (r13 == '-') goto L53;
        JSONLexerBase r24 = this;
        int r25 = r22;
        char r26 = r23;
    L55:
        if (r13 < '0') goto L58;
        if (r13 > '9') goto L58;
        char r27 = r26;
        int r28 = r25;
        r25 = r28 + 1;
        char r29 = r24.charAt(r24.bp + r28);
        r26 = r27;
        r13 = r29;
    L58:
        r17 = r25;
    L60:
        if (r21 == true) goto L62;
        int r30 = r24.bp;
        int r31 = ((r30 + r17) - r30) - 1;
    L67:
        if (r110 == false) goto L69;
    L73:
        double r32 = Double.parseDouble(r24.subString(r30, r31));
    L74:
        if (r13 != r26) goto L77;
        int r1 = r24.bp + r17;
        r24.bp = r1;
        r24.ch = r24.charAt(r1);
        r24.matchStat = 3;
        r24.token = 16;
        return r32;
    L77:
        r24.matchStat = -1;
        return r32;
    L69:
        if (r31 >= 17) goto L73;
        r32 = r12 / r14;
        if (r9 == false) goto L74;
        r32 = -r32;
        goto L74
    L62:
        if (r13 == '\"') goto L65;
        r24.matchStat = -1;
        return 0.0d;
    L65:
        int r33 = r17 + 1;
        char r34 = r24.charAt(r24.bp + r17);
        int r35 = r24.bp;
        r30 = r35 + 1;
        r31 = ((r35 + r33) - r30) - 2;
        r17 = r33;
        r13 = r34;
    L53:
        r24 = this;
        r25 = r22 + 1;
        char r36 = r24.charAt(r24.bp + r22);
        r26 = r23;
        r13 = r36;
        goto L55
    L59:
        r26 = r23;
        r24 = this;
        goto L60
    L43:
        if (r13 == 'E') goto L46;
        r110 = false;
        goto L47
    L27:
        r15 = false;
        goto L28
    L12:
        r9 = false;
        goto L13
    L8:
        r7 = 1;
        goto L10
    L5:
        r5 = false;
        goto L6
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexer
    public Enum<?> scanEnum(Class<?> r1, SymbolTable r2, char r3) {
        String r4 = scanSymbolWithSeperator(r2, r3);
        if (r4 != null) goto L7;
        return null;
    L7:
        return Enum.valueOf(r1, r4);
    }

    public long scanEnumSymbol(char[] r11) {
        this.matchStat = 0;
        if (charArrayCompare(r11) == true) goto L6;
        this.matchStat = -2;
        return 0;
    L6:
        int r12 = r11.length;
        int r3 = r12 + 1;
        if (charAt(this.bp + r12) == '\"') goto L10;
        this.matchStat = -1;
        return 0;
    L10:
        long r5 = -3750763034362895579L;
    L11:
        int r7 = r3 + 1;
        char r13 = charAt(this.bp + r3);
        if (r13 == '\"') goto L13;
        if (r13 >= 'A') goto L40;
    L42:
        int r4 = r13;
    L43:
        r5 = (r5 ^ ((long) r4)) * 1099511628211L;
        if (r13 == '\\') goto L45;
        r3 = r7;
        goto L11
    L45:
        this.matchStat = -1;
        return 0;
    L40:
        if (r13 > 'Z') goto L42;
        r4 = r13 + ' ';
        goto L43
    L13:
        int r0 = r7 + 1;
        char r14 = charAt(this.bp + r7);
        if (r14 != ',') goto L19;
        int r15 = this.bp + r0;
        this.bp = r15;
        this.ch = charAt(r15);
        int r16 = 3;
    L16:
        this.matchStat = r16;
        return r5;
    L19:
        if (r14 != '}') goto L35;
        int r8 = r0 + 1;
        char r17 = charAt(this.bp + r0);
        if (r17 != ',') goto L25;
        int r18 = 16;
    L23:
        this.token = r18;
        int r19 = this.bp + r8;
        this.bp = r19;
        this.ch = charAt(r19);
    L32:
        r16 = 4;
        goto L16
    L25:
        if (r17 != ']') goto L27;
        r18 = 15;
        goto L23
    L27:
        if (r17 != '}') goto L30;
        r18 = 13;
        goto L23
    L30:
        if (r17 != 26) goto L33;
        this.token = 20;
        this.bp += r8 - 1;
        this.ch = 26;
        goto L32
    L33:
        this.matchStat = -1;
        return 0;
    L35:
        this.matchStat = -1;
        return 0;
    }

    public final void scanFalse() {
        if (this.ch != 'f') goto L50;
        next();
        if (this.ch != 'a') goto L48;
        next();
        if (this.ch != 'l') goto L46;
        next();
        if (this.ch != 's') goto L44;
        next();
        if (this.ch != 'e') goto L42;
        next();
        char r0 = this.ch;
        if (r0 != ' ') goto L15;
    L39:
        this.token = 7;
        return;
    L15:
        if (r0 == ',') goto L39;
        if (r0 == '}') goto L39;
        if (r0 == ']') goto L39;
        if (r0 == '\n') goto L39;
        if (r0 == '\r') goto L39;
        if (r0 == '\t') goto L39;
        if (r0 == 26) goto L39;
        if (r0 == '\f') goto L39;
        if (r0 == '\b') goto L39;
        if (r0 == ':') goto L39;
        if (r0 == '/') goto L39;
        throw new JSONException("scan false error");
    L42:
        throw new JSONException("error parse false");
    L44:
        throw new JSONException("error parse false");
    L46:
        throw new JSONException("error parse false");
    L48:
        throw new JSONException("error parse false");
    L50:
        throw new JSONException("error parse false");
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:96:0x0199 -> B:97:0x019b). Please report as a decompilation issue!!! */
    public BigInteger scanFieldBigInteger(char[] r21) {
        this.matchStat = 0;
        if (charArrayCompare(r21) == true) goto L6;
        this.matchStat = -2;
        return null;
    L6:
        int r3 = r21.length;
        int r6 = r3 + 1;
        char r4 = charAt(this.bp + r3);
        if (r4 != '\"') goto L9;
        boolean r8 = true;
    L10:
        if (r8 == false) goto L13;
        r4 = charAt(this.bp + r6);
        r6 = r6 + 1;
    L13:
        if (r4 != '-') goto L15;
        boolean r9 = true;
    L16:
        if (r9 == false) goto L19;
        r4 = charAt(this.bp + r6);
        r6 = r6 + 1;
    L19:
        if (r4 < '0') goto L76;
        char r10 = '9';
        if (r4 > '9') goto L76;
        long r12 = r4 - '0';
    L23:
        int r17 = r6 + 1;
        char r5 = charAt(this.bp + r6);
        if (r5 < '0') goto L30;
        if (r5 > r10) goto L30;
        long r11 = (10 * r12) + ((long) (r5 - '0'));
        if (r11 < r12) goto L28;
        r12 = r11;
        r6 = r17;
        r10 = '9';
        goto L23
    L28:
        boolean r16 = true;
    L31:
        if (r8 == false) goto L36;
        if (r5 == '\"') goto L35;
        this.matchStat = -1;
        return null;
    L35:
        int r7 = r17 + 1;
        r5 = charAt(this.bp + r17);
        int r13 = this.bp;
        int r1 = (r21.length + r13) + 1;
        int r14 = ((r13 + r7) - r1) - 2;
        r17 = r7;
    L38:
        if (r16 == true) goto L47;
        if (r14 < 20) goto L43;
        if (r9 == false) goto L47;
        if (r14 >= 21) goto L47;
    L43:
        if (r9 == false) goto L45;
        r12 = -r12;
    L45:
        BigInteger r2 = BigInteger.valueOf(r12);
    L49:
        if (r5 != ',') goto L52;
        int r15 = this.bp + r17;
        this.bp = r15;
        this.ch = charAt(r15);
        this.matchStat = 3;
        this.token = 16;
        return r2;
    L52:
        int r18 = 16;
        if (r5 != '}') goto L71;
        int r19 = r17 + 1;
        char r20 = charAt(this.bp + r17);
        if (r20 != ',') goto L59;
    L56:
        this.token = r18;
    L57:
        int r22 = this.bp + r19;
        this.bp = r22;
        this.ch = charAt(r22);
    L67:
        this.matchStat = 4;
        return r2;
    L59:
        if (r20 != ']') goto L62;
        this.token = 15;
        goto L57
    L62:
        if (r20 != '}') goto L65;
        r18 = 13;
        goto L56
    L65:
        if (r20 != 26) goto L69;
        this.token = 20;
        this.bp += r19 - 1;
        this.ch = 26;
        goto L67
    L69:
        this.matchStat = -1;
        return null;
    L71:
        this.matchStat = -1;
        return null;
    L47:
        if (r14 > 65535) goto L74;
        r2 = new BigInteger(subString(r1, r14), 10);
        goto L49
    L74:
        throw new JSONException("scanInteger overflow");
    L36:
        int r23 = this.bp;
        r1 = r21.length + r23;
        r14 = ((r23 + r17) - r1) - 1;
    L30:
        r16 = false;
    L76:
        if (r4 == 'n') goto L78;
    L100:
        this.matchStat = -1;
        return null;
    L78:
        if (charAt(this.bp + r6) != 'u') goto L100;
        if (charAt((this.bp + r6) + 1) != 'l') goto L100;
        if (charAt((this.bp + r6) + 2) != 'l') goto L100;
        this.matchStat = 5;
        int r24 = r6 + 3;
        int r25 = r24 + 1;
        char r26 = charAt(this.bp + r24);
        if (r8 == false) goto L87;
        if (r26 != '\"') goto L87;
        JSONLexerBase r27 = this;
    L97:
        r26 = r27.charAt(r27.bp + r25);
        r25 = r25 + 1;
    L88:
        if (r26 != ',') goto L92;
        int r28 = r27.bp + r25;
        r27.bp = r28;
        r27.ch = r27.charAt(r28);
        r27.matchStat = 5;
        r27.token = 16;
        return null;
    L92:
        if (r26 != '}') goto L96;
        int r29 = r27.bp + r25;
        r27.bp = r29;
        r27.ch = r27.charAt(r29);
        r27.matchStat = 5;
        r27.token = 13;
        return null;
    L96:
        if (isWhitespace(r26) == true) goto L97;
        r27.matchStat = -1;
        return null;
    L87:
        r27 = this;
        goto L88
    L15:
        r9 = false;
        goto L16
    L9:
        r8 = false;
        goto L10
    }

    public boolean scanFieldBoolean(char[] r10) {
        this.matchStat = 0;
        if (charArrayCompare(r10) == true) goto L6;
        this.matchStat = -2;
        return false;
    L6:
        int r11 = r10.length;
        int r2 = r11 + 1;
        char r12 = charAt(this.bp + r11);
        if (r12 != 't') goto L22;
        int r1 = r2 + 1;
        if (charAt(this.bp + r2) == 'r') goto L12;
        this.matchStat = -1;
        return false;
    L12:
        int r3 = r1 + 1;
        if (charAt(this.bp + r1) == 'u') goto L16;
        this.matchStat = -1;
        return false;
    L16:
        int r4 = r3 + 1;
        if (charAt(this.bp + r3) == 'e') goto L20;
        this.matchStat = -1;
        return false;
    L20:
        boolean r13 = true;
    L40:
        int r5 = r4 + 1;
        char r6 = charAt(this.bp + r4);
        if (r6 != ',') goto L45;
        int r0 = this.bp + r5;
        this.bp = r0;
        this.ch = charAt(r0);
        this.matchStat = 3;
        this.token = 16;
        return r13;
    L45:
        if (r6 != '}') goto L63;
        int r8 = r5 + 1;
        char r7 = charAt(this.bp + r5);
        if (r7 != ',') goto L51;
        this.token = 16;
    L49:
        int r9 = this.bp + r8;
        this.bp = r9;
        this.ch = charAt(r9);
    L59:
        this.matchStat = 4;
        return r13;
    L51:
        if (r7 != ']') goto L54;
        int r14 = 15;
    L53:
        this.token = r14;
        goto L49
    L54:
        if (r7 != '}') goto L57;
        r14 = 13;
        goto L53
    L57:
        if (r7 != 26) goto L61;
        this.token = 20;
        this.bp += r8 - 1;
        this.ch = 26;
        goto L59
    L61:
        this.matchStat = -1;
        return false;
    L63:
        this.matchStat = -1;
        return false;
    L22:
        if (r12 != 'f') goto L65;
        int r15 = r2 + 1;
        if (charAt(this.bp + r2) == 'a') goto L27;
        this.matchStat = -1;
        return false;
    L27:
        int r16 = r15 + 1;
        if (charAt(this.bp + r15) == 'l') goto L31;
        this.matchStat = -1;
        return false;
    L31:
        int r17 = r16 + 1;
        if (charAt(this.bp + r16) == 's') goto L35;
        this.matchStat = -1;
        return false;
    L35:
        int r18 = r17 + 1;
        if (charAt(this.bp + r17) == 'e') goto L39;
        this.matchStat = -1;
        return false;
    L39:
        r4 = r18;
        r13 = false;
        goto L40
    L65:
        this.matchStat = -1;
        return false;
    }

    public Date scanFieldDate(char[] r18) {
        boolean r2 = false;
        this.matchStat = 0;
        if (charArrayCompare(r18) == true) goto L6;
        this.matchStat = -2;
        return null;
    L6:
        int r3 = r18.length;
        int r6 = r3 + 1;
        char r4 = charAt(this.bp + r3);
        if (r4 != '\"') goto L35;
        int r5 = indexOf('\"', (this.bp + r18.length) + 1);
        if (r5 == (-1)) goto L33;
        int r9 = (this.bp + r18.length) + 1;
        String r10 = subString(r9, r5 - r9);
        if (r10.indexOf(92) == (-1)) goto L21;
    L12:
        int r11 = r5 - 1;
        int r12 = 0;
    L13:
        if (r11 < 0) goto L18;
        if (charAt(r11) != '\\') goto L18;
        r12 = r12 + 1;
        r11 = r11 - 1;
    L18:
        if ((r12 % 2) == 0) goto L19;
        r5 = indexOf('\"', r5 + 1);
        goto L12
    L19:
        int r7 = this.bp;
        int r13 = r5 - ((r18.length + r7) + 1);
        r10 = readString(sub_chars((r7 + r18.length) + 1, r13), r13);
    L21:
        int r8 = this.bp;
        int r14 = r6 + ((r5 - ((r18.length + r8) + 1)) + 1);
        int r0 = r14 + 1;
        r4 = charAt(r8 + r14);
        JSONScanner r15 = new JSONScanner(r10);
    L29:
        th = move-exception;
        r15.close();
        throw th;
    L23:
        if (r15.scanISO8601DateIfMatch(false) == false) goto L26;
        Date r16 = r15.getCalendar().getTime();     // Catch: Throwable -> L29
        r15.close();
    L61:
        if (r4 != ',') goto L66;
        int r17 = this.bp + r0;
        this.bp = r17;
        this.ch = charAt(r17);
        int r1 = 3;
    L63:
        this.matchStat = r1;
        return r16;
    L66:
        if (r4 != '}') goto L82;
        int r19 = r0 + 1;
        char r20 = charAt(this.bp + r0);
        if (r20 != ',') goto L72;
        int r21 = 16;
    L70:
        this.token = r21;
        int r22 = this.bp + r19;
        this.bp = r22;
        this.ch = charAt(r22);
    L79:
        r1 = 4;
        goto L63
    L72:
        if (r20 != ']') goto L74;
        r21 = 15;
        goto L70
    L74:
        if (r20 != '}') goto L77;
        r21 = 13;
        goto L70
    L77:
        if (r20 != 26) goto L80;
        this.token = 20;
        this.bp += r19 - 1;
        this.ch = 26;
        goto L79
    L80:
        this.matchStat = -1;
        return null;
    L82:
        this.matchStat = -1;
        return null;
    L26:
        this.matchStat = -1;     // Catch: Throwable -> L29
        r15.close();
        return null;
    L33:
        throw new JSONException("unclosed str");
    L35:
        if (r4 == '-') goto L41;
        if (r4 < '0') goto L39;
        if (r4 <= '9') goto L41;
    L39:
        this.matchStat = -1;
        return null;
    L41:
        if (r4 != '-') goto L44;
        r4 = charAt(this.bp + r6);
        r6 = r6 + 1;
        r2 = true;
    L44:
        if (r4 < '0') goto L52;
        if (r4 > '9') goto L52;
        long r110 = r4 - '0';
    L47:
        int r23 = r6 + 1;
        char r24 = charAt(this.bp + r6);
        if (r24 < '0') goto L51;
        if (r24 > '9') goto L51;
        r110 = (r110 * 10) + ((long) (r24 - '0'));
        r6 = r23;
    L51:
        r4 = r24;
        r0 = r23;
    L54:
        if (r110 >= 0) goto L57;
        this.matchStat = -1;
        return null;
    L57:
        if (r2 == false) goto L59;
        r110 = -r110;
    L59:
        r16 = new Date(r110);
    L52:
        r0 = r6;
        r110 = 0;
        goto L54
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:116:0x01d2 -> B:117:0x01d4). Please report as a decompilation issue!!! */
    public BigDecimal scanFieldDecimal(char[] r19) {
        this.matchStat = 0;
        if (charArrayCompare(r19) == true) goto L6;
        this.matchStat = -2;
        return null;
    L6:
        int r4 = r19.length;
        int r6 = r4 + 1;
        char r5 = charAt(this.bp + r4);
        if (r5 != '\"') goto L9;
        boolean r8 = true;
    L10:
        if (r8 == false) goto L13;
        r5 = charAt(this.bp + r6);
        r6 = r6 + 1;
    L13:
        if (r5 != '-') goto L15;
        boolean r10 = true;
    L16:
        if (r10 == false) goto L19;
        r5 = charAt(this.bp + r6);
        r6 = r6 + 1;
    L19:
        if (r5 < '0') goto L96;
        if (r5 > '9') goto L96;
    L22:
        int r16 = r6 + 1;
        char r7 = charAt(this.bp + r6);
        if (r7 < '0') goto L27;
        if (r7 > '9') goto L27;
        r6 = r16;
    L27:
        if (r7 != '.') goto L29;
        boolean r9 = true;
    L30:
        if (r9 == false) goto L41;
        int r11 = r16 + 1;
        char r12 = charAt(this.bp + r16);
        if (r12 < '0') goto L38;
        if (r12 > '9') goto L38;
    L34:
        r16 = r11 + 1;
        r7 = charAt(this.bp + r11);
        if (r7 < '0') goto L41;
        if (r7 > '9') goto L41;
        r11 = r16;
    L38:
        this.matchStat = -1;
        return null;
    L41:
        if (r7 != 'e') goto L43;
    L46:
        boolean r13 = true;
    L47:
        if (r13 == false) goto L59;
        int r14 = r16 + 1;
        r7 = charAt(this.bp + r16);
        if (r7 == '+') goto L122;
        if (r7 == '-') goto L122;
        int r15 = r14;
        JSONLexerBase r17 = this;
    L55:
        if (r7 < '0') goto L58;
        if (r7 > '9') goto L58;
        JSONLexerBase r18 = r17;
        int r20 = r15;
        r15 = r20 + 1;
        char r21 = r18.charAt(r18.bp + r20);
        r17 = r18;
        r7 = r21;
    L58:
        r16 = r15;
    L60:
        if (r8 == false) goto L65;
        if (r7 == '\"') goto L64;
        r17.matchStat = -1;
        return null;
    L64:
        int r22 = r16 + 1;
        r7 = r17.charAt(r17.bp + r16);
        int r23 = r17.bp;
        int r2 = (r19.length + r23) + 1;
        int r24 = ((r23 + r22) - r2) - 2;
        r16 = r22;
    L67:
        if (r24 > 65535) goto L94;
        char[] r3 = r17.sub_chars(r2, r24);
        BigDecimal r25 = new BigDecimal(r3, 0, r3.length, MathContext.UNLIMITED);
        if (r7 != ',') goto L72;
        int r1 = r17.bp + r16;
        r17.bp = r1;
        r17.ch = r17.charAt(r1);
        r17.matchStat = 3;
        r17.token = 16;
        return r25;
    L72:
        int r26 = 16;
        if (r7 != '}') goto L91;
        int r27 = r16 + 1;
        char r28 = r17.charAt(r17.bp + r16);
        if (r28 != ',') goto L79;
    L76:
        r17.token = r26;
        int r29 = r17.bp + r27;
        r17.bp = r29;
        char r30 = r17.charAt(r29);
    L77:
        r17.ch = r30;
        r17.matchStat = 4;
        return r25;
    L79:
        if (r28 != ']') goto L82;
        r26 = 15;
        goto L76
    L82:
        if (r28 != '}') goto L84;
        r26 = 13;
        goto L76
    L84:
        r30 = 26;
        if (r28 != 26) goto L89;
        r17.token = 20;
        r17.bp += r27 - 1;
        goto L77
    L89:
        r17.matchStat = -1;
        return null;
    L91:
        r17.matchStat = -1;
        return null;
    L94:
        throw new JSONException("scan decimal overflow");
    L65:
        int r31 = r17.bp;
        r2 = r19.length + r31;
        r24 = ((r31 + r16) - r2) - 1;
    L122:
        r15 = r14 + 1;
        char r32 = charAt(this.bp + r14);
        r17 = this;
        r7 = r32;
        goto L55
    L59:
        r17 = this;
        goto L60
    L43:
        if (r7 == 'E') goto L46;
        r13 = false;
        goto L47
    L29:
        r9 = false;
    L96:
        if (r5 == 'n') goto L98;
    L120:
        this.matchStat = -1;
        return null;
    L98:
        if (charAt(this.bp + r6) != 'u') goto L120;
        if (charAt((this.bp + r6) + 1) != 'l') goto L120;
        if (charAt((this.bp + r6) + 2) != 'l') goto L120;
        this.matchStat = 5;
        int r33 = r6 + 3;
        int r34 = r33 + 1;
        char r35 = charAt(this.bp + r33);
        if (r8 == false) goto L107;
        if (r35 != '\"') goto L107;
        JSONLexerBase r36 = this;
    L117:
        r35 = r36.charAt(r36.bp + r34);
        r34 = r34 + 1;
    L108:
        if (r35 != ',') goto L112;
        int r37 = r36.bp + r34;
        r36.bp = r37;
        r36.ch = r36.charAt(r37);
        r36.matchStat = 5;
        r36.token = 16;
        return null;
    L112:
        if (r35 != '}') goto L116;
        int r38 = r36.bp + r34;
        r36.bp = r38;
        r36.ch = r36.charAt(r38);
        r36.matchStat = 5;
        r36.token = 13;
        return null;
    L116:
        if (isWhitespace(r35) == true) goto L117;
        r36.matchStat = -1;
        return null;
    L107:
        r36 = this;
        goto L108
    L15:
        r10 = false;
        goto L16
    L9:
        r8 = false;
        goto L10
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:124:0x0222 -> B:125:0x0224). Please report as a decompilation issue!!! */
    public final double scanFieldDouble(char[] r24) {
        this.matchStat = 0;
        if (charArrayCompare(r24) == true) goto L6;
        this.matchStat = -2;
        return 0.0d;
    L6:
        int r5 = r24.length;
        int r7 = r5 + 1;
        char r6 = charAt(this.bp + r5);
        if (r6 != '\"') goto L9;
        boolean r9 = true;
    L10:
        if (r9 == false) goto L13;
        r6 = charAt(this.bp + r7);
        r7 = r7 + 1;
    L13:
        if (r6 != '-') goto L15;
        boolean r11 = true;
    L16:
        if (r11 == false) goto L19;
        r6 = charAt(this.bp + r7);
        r7 = r7 + 1;
    L19:
        if (r6 >= '0') goto L21;
    L102:
        boolean r20 = r9;
        if (r6 == 'n') goto L105;
    L128:
        this.matchStat = -1;
        return 0.0d;
    L105:
        if (charAt(this.bp + r7) != 'u') goto L128;
        if (charAt((this.bp + r7) + 1) != 'l') goto L128;
        if (charAt((this.bp + r7) + 2) != 'l') goto L128;
        this.matchStat = 5;
        int r8 = r7 + 3;
        int r10 = r8 + 1;
        char r2 = charAt(this.bp + r8);
        if (r20 == true) goto L113;
    L115:
        JSONLexerBase r12 = this;
        char r13 = ',';
    L116:
        if (r2 != r13) goto L120;
        int r3 = r12.bp + r10;
        r12.bp = r3;
        r12.ch = r12.charAt(r3);
        r12.matchStat = 5;
        r12.token = 16;
        return 0.0d;
    L120:
        if (r2 != '}') goto L124;
        int r4 = r12.bp + r10;
        r12.bp = r4;
        r12.ch = r12.charAt(r4);
        r12.matchStat = 5;
        r12.token = 13;
        return 0.0d;
    L124:
        if (isWhitespace(r2) == false) goto L126;
    L125:
        r2 = r12.charAt(r12.bp + r10);
        r10 = r10 + 1;
        goto L116
    L126:
        r12.matchStat = -1;
        return 0.0d;
    L113:
        if (r2 != '\"') goto L115;
        r12 = this;
        r13 = ',';
        goto L125
    L21:
        if (r6 > '9') goto L102;
        long r1 = r6 - '0';
    L23:
        int r17 = r7 + 1;
        char r14 = charAt(this.bp + r7);
        if (r14 < '0') goto L27;
        if (r14 > '9') goto L27;
        r1 = (r1 * 10) + ((long) (r14 - '0'));
        r7 = r17;
        r9 = r9;
    L27:
        boolean r21 = r9;
        long r15 = 1;
        if (r14 != '.') goto L30;
        boolean r16 = true;
    L31:
        if (r16 == false) goto L44;
        int r18 = r17 + 1;
        char r19 = charAt(this.bp + r17);
        if (r19 < '0') goto L41;
        if (r19 > '9') goto L41;
        r1 = (r1 * 10) + ((long) (r19 - '0'));
        long r22 = 10;
    L36:
        r17 = r18 + 1;
        r14 = charAt(this.bp + r18);
        if (r14 < '0') goto L40;
        if (r14 > '9') goto L40;
        r1 = (r1 * 10) + ((long) (r14 - '0'));
        r22 = r22 * 10;
        r18 = r17;
    L40:
        r15 = r22;
    L41:
        this.matchStat = -1;
        return 0.0d;
    L44:
        if (r14 != 'e') goto L46;
    L49:
        boolean r110 = true;
    L50:
        if (r110 == false) goto L62;
        int r23 = r17 + 1;
        r14 = charAt(this.bp + r17);
        if (r14 == '+') goto L56;
        if (r14 == '-') goto L56;
        JSONLexerBase r111 = this;
        int r25 = r23;
        long r26 = r1;
    L58:
        if (r14 < '0') goto L61;
        if (r14 > '9') goto L61;
        r21 = r21;
        r15 = r15;
        r26 = r26;
        r14 = r111.charAt(r111.bp + r25);
        r25 = r25 + 1;
    L61:
        r17 = r25;
    L63:
        if (r21 == true) goto L65;
        int r27 = r111.bp;
        int r28 = r24.length + r27;
        int r112 = ((r27 + r17) - r28) - 1;
    L70:
        if (r110 == false) goto L72;
    L76:
        double r29 = Double.parseDouble(r111.subString(r28, r112));
    L78:
        if (r14 != ',') goto L81;
        int r30 = r111.bp + r17;
        r111.bp = r30;
        r111.ch = r111.charAt(r30);
        r111.matchStat = 3;
        r111.token = 16;
        return r29;
    L81:
        int r31 = 16;
        if (r14 != '}') goto L100;
        int r32 = r17 + 1;
        char r33 = r111.charAt(r111.bp + r17);
        if (r33 != ',') goto L88;
    L85:
        r111.token = r31;
    L86:
        int r34 = r111.bp + r32;
        r111.bp = r34;
        r111.ch = r111.charAt(r34);
    L96:
        r111.matchStat = 4;
        return r29;
    L88:
        if (r33 != ']') goto L91;
        r111.token = 15;
        goto L86
    L91:
        if (r33 != '}') goto L94;
        r31 = 13;
        goto L85
    L94:
        if (r33 != 26) goto L98;
        r111.token = 20;
        r111.bp += r32 - 1;
        r111.ch = 26;
        goto L96
    L98:
        r111.matchStat = -1;
        return 0.0d;
    L100:
        r111.matchStat = -1;
        return 0.0d;
    L72:
        if (r112 >= 17) goto L76;
        r29 = r26 / r15;
        if (r11 == false) goto L78;
        r29 = -r29;
        goto L78
    L65:
        if (r14 == '\"') goto L68;
        r111.matchStat = -1;
        return 0.0d;
    L68:
        int r35 = r17 + 1;
        char r36 = r111.charAt(r111.bp + r17);
        int r113 = r111.bp;
        r28 = (r24.length + r113) + 1;
        r112 = ((r113 + r35) - r28) - 2;
        r17 = r35;
        r14 = r36;
    L56:
        r111 = this;
        long r210 = r1;
        int r114 = r23 + 1;
        char r37 = r111.charAt(r111.bp + r23);
        r21 = r21;
        r26 = r210;
        r14 = r37;
        r25 = r114;
        goto L58
    L62:
        r111 = this;
        r15 = r15;
        r26 = r1;
        r24 = r24;
        goto L63
    L46:
        if (r14 == 'E') goto L49;
        r110 = false;
        goto L50
    L30:
        r16 = false;
        goto L31
    L15:
        r11 = false;
        goto L16
    L9:
        r9 = false;
        goto L10
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:122:0x0208 -> B:123:0x020a). Please report as a decompilation issue!!! */
    public final float scanFieldFloat(char[] r23) {
        this.matchStat = 0;
        if (charArrayCompare(r23) == true) goto L6;
        this.matchStat = -2;
        return 0.0f;
    L6:
        int r4 = r23.length;
        int r6 = r4 + 1;
        char r5 = charAt(this.bp + r4);
        if (r5 != '\"') goto L9;
        boolean r8 = true;
    L10:
        if (r8 == false) goto L13;
        r5 = charAt(this.bp + r6);
        r6 = r6 + 1;
    L13:
        if (r5 != '-') goto L15;
        boolean r10 = true;
    L16:
        if (r10 == false) goto L19;
        r5 = charAt(this.bp + r6);
        r6 = r6 + 1;
    L19:
        if (r5 >= '0') goto L21;
    L100:
        boolean r20 = r8;
        if (r5 == 'n') goto L103;
    L126:
        this.matchStat = -1;
        return 0.0f;
    L103:
        if (charAt(this.bp + r6) != 'u') goto L126;
        if (charAt((this.bp + r6) + 1) != 'l') goto L126;
        if (charAt((this.bp + r6) + 2) != 'l') goto L126;
        this.matchStat = 5;
        int r7 = r6 + 3;
        int r9 = r7 + 1;
        char r11 = charAt(this.bp + r7);
        if (r20 == true) goto L111;
    L113:
        JSONLexerBase r12 = this;
    L114:
        if (r11 != ',') goto L118;
        int r1 = r12.bp + r9;
        r12.bp = r1;
        r12.ch = r12.charAt(r1);
        r12.matchStat = 5;
        r12.token = 16;
        return 0.0f;
    L118:
        if (r11 != '}') goto L122;
        int r2 = r12.bp + r9;
        r12.bp = r2;
        r12.ch = r12.charAt(r2);
        r12.matchStat = 5;
        r12.token = 13;
        return 0.0f;
    L122:
        if (isWhitespace(r11) == false) goto L124;
    L123:
        r11 = r12.charAt(r12.bp + r9);
        r9 = r9 + 1;
        goto L114
    L124:
        r12.matchStat = -1;
        return 0.0f;
    L111:
        if (r11 != '\"') goto L113;
        r12 = this;
        goto L123
    L21:
        if (r5 > '9') goto L100;
        long r13 = r5 - '0';
    L23:
        int r17 = r6 + 1;
        char r14 = charAt(this.bp + r6);
        if (r14 < '0') goto L27;
        if (r14 > '9') goto L27;
        r13 = (r13 * 10) + ((long) (r14 - '0'));
        r6 = r17;
        r8 = r8;
    L27:
        boolean r21 = r8;
        long r15 = 1;
        if (r14 != '.') goto L30;
        boolean r16 = true;
    L31:
        if (r16 == false) goto L44;
        int r18 = r17 + 1;
        char r19 = charAt(this.bp + r17);
        if (r19 < '0') goto L41;
        if (r19 > '9') goto L41;
        r13 = (r13 * 10) + ((long) (r19 - '0'));
        long r22 = 10;
    L36:
        r17 = r18 + 1;
        r14 = charAt(this.bp + r18);
        if (r14 < '0') goto L40;
        if (r14 > '9') goto L40;
        r13 = (r13 * 10) + ((long) (r14 - '0'));
        r22 = r22 * 10;
        r18 = r17;
    L40:
        r15 = r22;
    L41:
        this.matchStat = -1;
        return 0.0f;
    L44:
        if (r14 != 'e') goto L46;
    L49:
        boolean r110 = true;
    L50:
        if (r110 == false) goto L61;
        int r24 = r17 + 1;
        r14 = charAt(this.bp + r17);
        if (r14 == '+') goto L128;
        if (r14 == '-') goto L128;
        r17 = r24;
        JSONLexerBase r25 = this;
    L58:
        if (r14 < '0') goto L62;
        if (r14 > '9') goto L62;
        JSONLexerBase r26 = r25;
        int r27 = r17;
        r17 = r27 + 1;
        char r28 = r26.charAt(r26.bp + r27);
        r25 = r26;
        r14 = r28;
    L62:
        if (r21 == true) goto L64;
        int r29 = r25.bp;
        int r3 = r23.length + r29;
        int r30 = ((r29 + r17) - r3) - 1;
    L69:
        if (r110 == false) goto L71;
    L75:
        float r31 = Float.parseFloat(r25.subString(r3, r30));
    L76:
        if (r14 != ',') goto L79;
        int r32 = r25.bp + r17;
        r25.bp = r32;
        r25.ch = r25.charAt(r32);
        r25.matchStat = 3;
        r25.token = 16;
        return r31;
    L79:
        int r33 = 16;
        if (r14 != '}') goto L98;
        int r34 = r17 + 1;
        char r35 = r25.charAt(r25.bp + r17);
        if (r35 != ',') goto L86;
    L83:
        r25.token = r33;
    L84:
        int r36 = r25.bp + r34;
        r25.bp = r36;
        r25.ch = r25.charAt(r36);
    L94:
        r25.matchStat = 4;
        return r31;
    L86:
        if (r35 != ']') goto L89;
        r25.token = 15;
        goto L84
    L89:
        if (r35 != '}') goto L92;
        r33 = 13;
        goto L83
    L92:
        if (r35 != 26) goto L96;
        r25.bp += r34 - 1;
        r25.token = 20;
        r25.ch = 26;
        goto L94
    L96:
        r25.matchStat = -1;
        return 0.0f;
    L98:
        r25.matchStat = -1;
        return 0.0f;
    L71:
        if (r30 >= 17) goto L75;
        r31 = (float) (r13 / r15);
        if (r10 == false) goto L76;
        r31 = -r31;
        goto L76
    L64:
        if (r14 == '\"') goto L67;
        r25.matchStat = -1;
        return 0.0f;
    L67:
        int r37 = r17 + 1;
        r14 = r25.charAt(r25.bp + r17);
        int r38 = r25.bp;
        r3 = (r23.length + r38) + 1;
        r30 = ((r38 + r37) - r3) - 2;
        r17 = r37;
    L128:
        r17 = r24 + 1;
        char r39 = charAt(this.bp + r24);
        r25 = this;
        r14 = r39;
        goto L58
    L61:
        r25 = this;
        r21 = r21;
        goto L62
    L46:
        if (r14 == 'E') goto L49;
        r110 = false;
        goto L50
    L30:
        r16 = false;
        goto L31
    L15:
        r10 = false;
        goto L16
    L9:
        r8 = false;
        goto L10
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x00d2 -> B:54:0x00c4). Please report as a decompilation issue!!! */
    public final float[] scanFieldFloatArray(char[] r20) {
        this.matchStat = 0;
        float[] r4 = null;
        if (charArrayCompare(r20) == true) goto L6;
        this.matchStat = -2;
        return null;
    L6:
        int r2 = r20.length;
        int r6 = r2 + 1;
        if (charAt(this.bp + r2) == '[') goto L10;
        this.matchStat = -2;
        return null;
    L10:
        int r3 = r6 + 1;
        char r5 = charAt(this.bp + r6);
        float[] r7 = new float[16];
        int r8 = 0;
    L11:
        int r9 = this.bp + r3;
        int r10 = r9 - 1;
        if (r5 != '-') goto L14;
        boolean r13 = true;
    L15:
        if (r13 == false) goto L18;
        r3 = r3 + 1;
        r5 = charAt(r9);
    L18:
        if (r5 < '0') goto L103;
        if (r5 > '9') goto L103;
        int r11 = r5 - '0';
    L22:
        int r16 = r3 + 1;
        char r12 = charAt(this.bp + r3);
        if (r12 < '0') goto L27;
        if (r12 > '9') goto L27;
        r11 = (r11 * 10) + (r12 - '0');
        r3 = r16;
    L27:
        if (r12 != '.') goto L29;
        boolean r14 = true;
    L30:
        if (r14 == false) goto L42;
        int r15 = r16 + 1;
        char r17 = charAt(this.bp + r16);
        if (r17 < '0') goto L40;
        if (r17 > '9') goto L40;
        r11 = (r11 * 10) + (r17 - '0');
        int r18 = 10;
    L35:
        r16 = r15 + 1;
        char r1 = charAt(this.bp + r15);
        if (r1 < '0') goto L39;
        if (r1 > '9') goto L39;
        r11 = (r11 * 10) + (r1 - '0');
        r18 = r18 * 10;
        r15 = r16;
    L39:
        int r19 = r18;
        r12 = r1;
        int r21 = r19;
    L44:
        if (r12 != 'e') goto L46;
    L49:
        boolean r22 = true;
    L50:
        if (r22 == false) goto L59;
        int r110 = r16 + 1;
        r12 = charAt(this.bp + r16);
        if (r12 == '+') goto L54;
        if (r12 == '-') goto L54;
    L55:
        if (r12 < '0') goto L58;
        if (r12 <= '9') goto L54;
    L58:
        r16 = r110;
    L54:
        r12 = charAt(this.bp + r110);
        r110 = r110 + 1;
    L59:
        int r23 = ((this.bp + r16) - r10) - 1;
        if (r22 == false) goto L62;
    L66:
        float r24 = Float.parseFloat(subString(r10, r23));
    L68:
        if (r8 < r7.length) goto L70;
        float[] r25 = new float[(r7.length * 3) / 2];
        System.arraycopy(r7, 0, r25, 0, r8);
        r7 = r25;
    L70:
        int r26 = r8 + 1;
        r7[r8] = r24;
        if (r12 != ',') goto L74;
        char r27 = charAt(this.bp + r16);
        r16 = r16 + 1;
        r12 = r27;
        float[] r28 = null;
    L102:
        r8 = r26;
        r4 = r28;
        r5 = r12;
        r3 = r16;
        goto L11
    L74:
        if (r12 == ']') goto L75;
        r28 = null;
        goto L102
    L75:
        int r29 = r16 + 1;
        char r30 = charAt(this.bp + r16);
        if (r26 == r7.length) goto L78;
        float[] r111 = new float[r26];
        System.arraycopy(r7, 0, r111, 0, r26);
        r7 = r111;
    L78:
        if (r30 != ',') goto L82;
        this.bp += r29 - 1;
        next();
        this.matchStat = 3;
        this.token = 16;
        return r7;
    L82:
        if (r30 != '}') goto L99;
        int r112 = r29 + 1;
        char r31 = charAt(this.bp + r29);
        if (r31 != ',') goto L87;
        this.token = 16;
    L86:
        this.bp += r112 - 1;
        next();
    L95:
        this.matchStat = 4;
        return r7;
    L87:
        if (r31 != ']') goto L90;
        int r32 = 15;
    L89:
        this.token = r32;
        goto L86
    L90:
        if (r31 != '}') goto L93;
        r32 = 13;
        goto L89
    L93:
        if (r31 != 26) goto L97;
        this.bp += r112 - 1;
        this.token = 20;
        this.ch = 26;
        goto L95
    L97:
        this.matchStat = -1;
        return null;
    L99:
        this.matchStat = -1;
        return null;
    L62:
        if (r23 >= 10) goto L66;
        r24 = r11 / r21;
        if (r13 == false) goto L68;
        r24 = -r24;
        goto L68
    L46:
        if (r12 == 'E') goto L49;
        r22 = false;
    L40:
        this.matchStat = -1;
        return r4;
    L42:
        r21 = 1;
        goto L44
    L29:
        r14 = false;
    L103:
        float[] r33 = r4;
        this.matchStat = -1;
        return r33;
    L14:
        r13 = false;
        goto L15
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x00e1 -> B:54:0x00d2). Please report as a decompilation issue!!! */
    public final float[][] scanFieldFloatArray2(char[] r23) {
        this.matchStat = 0;
        float[][] r4 = null;
        if (charArrayCompare(r23) == true) goto L6;
        this.matchStat = -2;
        return null;
    L6:
        int r2 = r23.length;
        int r6 = r2 + 1;
        char r5 = '[';
        if (charAt(this.bp + r2) == '[') goto L10;
        this.matchStat = -2;
        return null;
    L10:
        int r3 = r6 + 1;
        char r7 = charAt(this.bp + r6);
        int r8 = 16;
        float[][] r9 = new float[16][];
        int r10 = 0;
    L12:
        if (r7 != r5) goto L95;
        int r15 = r3 + 1;
        char r11 = charAt(this.bp + r3);
        float[] r12 = new float[r8];
        int r16 = 0;
    L14:
        int r13 = this.bp + r15;
        int r17 = r13 - 1;
        if (r11 != '-') goto L17;
        boolean r18 = true;
    L18:
        if (r18 == false) goto L21;
        r15 = r15 + 1;
        r11 = charAt(r13);
    L21:
        if (r11 < '0') goto L92;
        if (r11 > '9') goto L92;
        int r14 = r11 - '0';
    L25:
        int r19 = r15 + 1;
        char r110 = charAt(this.bp + r15);
        if (r110 < '0') goto L30;
        if (r110 > '9') goto L30;
        r14 = (r14 * 10) + (r110 - '0');
        r15 = r19;
    L30:
        if (r110 != '.') goto L42;
        int r111 = r19 + 1;
        char r112 = charAt(this.bp + r19);
        if (r112 < '0') goto L40;
        if (r112 > '9') goto L40;
        r14 = (r14 * 10) + (r112 - '0');
        int r113 = 10;
    L35:
        r19 = r111 + 1;
        char r114 = charAt(this.bp + r111);
        if (r114 < '0') goto L39;
        if (r114 > '9') goto L39;
        r14 = (r14 * 10) + (r114 - '0');
        r113 = r113 * 10;
        r111 = r19;
    L39:
        int r21 = r113;
        r110 = r114;
        int r115 = r21;
    L44:
        if (r110 != 'e') goto L46;
    L49:
        boolean r116 = true;
    L50:
        if (r116 == false) goto L60;
        int r20 = r19 + 1;
        r110 = charAt(this.bp + r19);
        if (r110 == '+') goto L54;
        if (r110 == '-') goto L54;
    L55:
        if (r110 < '0') goto L58;
        if (r110 <= '9') goto L54;
    L58:
        r19 = r20;
    L54:
        r110 = charAt(this.bp + r20);
        r20 = r20 + 1;
    L60:
        int r22 = ((this.bp + r19) - r17) - 1;
        if (r116 == true) goto L66;
        if (r22 >= 10) goto L66;
        float r1 = r14 / r115;
        if (r18 == false) goto L68;
        r1 = -r1;
    L68:
        if (r16 < r12.length) goto L70;
        float[] r24 = new float[(r12.length * 3) / 2];
        System.arraycopy(r12, 0, r24, 0, r16);
        r12 = r24;
    L70:
        int r25 = r16 + 1;
        r12[r16] = r1;
        if (r110 != ',') goto L74;
        char r26 = charAt(this.bp + r19);
        r15 = r19 + 1;
    L91:
        r16 = r25;
        r4 = null;
        r11 = r26;
        goto L14
    L74:
        if (r110 == ']') goto L75;
        r26 = r110;
        r15 = r19;
        goto L91
    L75:
        int r27 = r19 + 1;
        char r28 = charAt(this.bp + r19);
        if (r25 == r12.length) goto L78;
        float[] r29 = new float[r25];
        int r30 = 0;
        System.arraycopy(r12, 0, r29, 0, r25);
        r12 = r29;
    L80:
        if (r10 < r9.length) goto L82;
        float[][] r31 = new float[(r9.length * 3) / 2][];
        System.arraycopy(r12, r30, r31, r30, r25);
        r9 = r31;
    L82:
        int r32 = r10 + 1;
        r9[r10] = r12;
        if (r28 != ',') goto L86;
        r3 = r27 + 1;
        r28 = charAt(this.bp + r27);
    L89:
        r10 = r32;
        r4 = null;
        r5 = '[';
        r8 = 16;
        r7 = r28;
        goto L12
    L86:
        if (r28 == ']') goto L87;
        r3 = r27;
        goto L89
    L87:
        r3 = r27 + 1;
        r10 = r32;
        r7 = charAt(this.bp + r27);
        goto L95
    L78:
        r30 = 0;
    L66:
        r1 = Float.parseFloat(subString(r17, r22));
        goto L68
    L46:
        if (r110 == 'E') goto L49;
        r116 = false;
    L40:
        this.matchStat = -1;
        return r4;
    L42:
        r115 = 1;
    L92:
        this.matchStat = -1;
        return null;
    L17:
        r18 = false;
    L95:
        if (r10 == r9.length) goto L98;
        float[][] r33 = new float[r10][];
        System.arraycopy(r9, 0, r33, 0, r10);
        r9 = r33;
    L98:
        if (r7 != ',') goto L101;
        this.bp += r3 - 1;
        next();
        this.matchStat = 3;
        this.token = 16;
        return r9;
    L101:
        int r34 = 16;
        if (r7 != '}') goto L118;
        int r35 = r3 + 1;
        char r36 = charAt(this.bp + r3);
        if (r36 != ',') goto L107;
    L105:
        this.token = r34;
        this.bp += r35 - 1;
        next();
    L114:
        this.matchStat = 4;
        return r9;
    L107:
        if (r36 != ']') goto L109;
        r34 = 15;
        goto L105
    L109:
        if (r36 != '}') goto L112;
        r34 = 13;
        goto L105
    L112:
        if (r36 != 26) goto L116;
        this.bp += r35 - 1;
        this.token = 20;
        this.ch = 26;
        goto L114
    L116:
        this.matchStat = -1;
        return null;
    L118:
        this.matchStat = -1;
        return null;
    }

    public int scanFieldInt(char[] r11) {
        this.matchStat = 0;
        if (charArrayCompare(r11) == true) goto L6;
        this.matchStat = -2;
        return 0;
    L6:
        int r1 = r11.length;
        int r3 = r1 + 1;
        char r2 = charAt(this.bp + r1);
        if (r2 != '-') goto L9;
        boolean r4 = true;
    L10:
        if (r4 == false) goto L13;
        r2 = charAt(this.bp + r3);
        r3 = r3 + 1;
    L13:
        if (r2 >= '0') goto L15;
    L64:
        this.matchStat = -1;
        return 0;
    L15:
        if (r2 > '9') goto L64;
        int r5 = r2 - '0';
    L17:
        int r9 = r3 + 1;
        char r6 = charAt(this.bp + r3);
        if (r6 < '0') goto L22;
        if (r6 > '9') goto L22;
        r5 = (r5 * 10) + (r6 - '0');
        r3 = r9;
    L22:
        if (r6 != '.') goto L25;
        this.matchStat = -1;
        return 0;
    L25:
        if (r5 < 0) goto L29;
        if (r9 > (r11.length + 14)) goto L29;
    L34:
        int r12 = 16;
        if (r6 != ',') goto L41;
        int r0 = this.bp + r9;
        this.bp = r0;
        this.ch = charAt(r0);
        this.matchStat = 3;
        this.token = 16;
        if (r4 == true) goto L39;
        return r5;
    L39:
        return -r5;
    L41:
        if (r6 != '}') goto L60;
        int r8 = r9 + 1;
        char r7 = charAt(this.bp + r9);
        if (r7 != ',') goto L47;
    L44:
        this.token = r12;
        int r13 = this.bp + r8;
        this.bp = r13;
        char r14 = charAt(r13);
    L45:
        this.ch = r14;
        this.matchStat = 4;
        if (r4 == true) goto L57;
        return r5;
    L57:
        return -r5;
    L47:
        if (r7 != ']') goto L49;
        r12 = 15;
        goto L44
    L49:
        if (r7 != '}') goto L51;
        r12 = 13;
        goto L44
    L51:
        r14 = 26;
        if (r7 != 26) goto L58;
        this.token = 20;
        this.bp += r8 - 1;
        goto L45
    L58:
        this.matchStat = -1;
        return 0;
    L60:
        this.matchStat = -1;
        return 0;
    L29:
        if (r5 == Integer.MIN_VALUE) goto L31;
    L62:
        this.matchStat = -1;
        return 0;
    L31:
        if (r9 != 17) goto L62;
        if (r4 == true) goto L34;
    L9:
        r4 = false;
        goto L10
    }

    public final int[] scanFieldIntArray(char[] r18) {
        this.matchStat = 0;
        int[] r4 = null;
        if (charArrayCompare(r18) == true) goto L6;
        this.matchStat = -2;
        return null;
    L6:
        int r2 = r18.length;
        int r6 = r2 + 1;
        if (charAt(this.bp + r2) == '[') goto L10;
        this.matchStat = -2;
        return null;
    L10:
        int r3 = r6 + 1;
        char r5 = charAt(this.bp + r6);
        int[] r7 = new int[16];
        if (r5 != ']') goto L13;
        int r12 = r3 + 1;
        char r8 = charAt(this.bp + r3);
        int r9 = 0;
    L40:
        if (r9 == r7.length) goto L42;
        int[] r10 = new int[r9];
        System.arraycopy(r7, 0, r10, 0, r9);
        r7 = r10;
    L42:
        if (r8 != ',') goto L46;
        this.bp += r12 - 1;
        next();
        this.matchStat = 3;
        this.token = 16;
        return r7;
    L46:
        if (r8 != '}') goto L63;
        int r11 = r12 + 1;
        char r13 = charAt(this.bp + r12);
        if (r13 != ',') goto L51;
        this.token = 16;
    L50:
        this.bp += r11 - 1;
        next();
    L59:
        this.matchStat = 4;
        return r7;
    L51:
        if (r13 != ']') goto L54;
        int r1 = 15;
    L53:
        this.token = r1;
        goto L50
    L54:
        if (r13 != '}') goto L57;
        r1 = 13;
        goto L53
    L57:
        if (r13 != 26) goto L61;
        this.bp += r11 - 1;
        this.token = 20;
        this.ch = 26;
        goto L59
    L61:
        this.matchStat = -1;
        return null;
    L63:
        this.matchStat = -1;
        return null;
    L13:
        int r14 = 0;
    L15:
        if (r5 != '-') goto L17;
        r5 = charAt(this.bp + r3);
        r3 = r3 + 1;
        boolean r15 = true;
    L19:
        if (r5 < '0') goto L66;
        if (r5 > '9') goto L66;
        int r16 = r5 - '0';
    L23:
        int r17 = r3 + 1;
        char r19 = charAt(this.bp + r3);
        if (r19 < '0') goto L28;
        if (r19 > '9') goto L28;
        r16 = (r16 * 10) + (r19 - '0');
        r3 = r17;
    L28:
        if (r14 < r7.length) goto L30;
        int[] r20 = new int[(r7.length * 3) / 2];
        System.arraycopy(r7, 0, r20, 0, r14);
        r7 = r20;
    L30:
        r9 = r14 + 1;
        if (r15 == false) goto L33;
        r16 = -r16;
    L33:
        r7[r14] = r16;
        if (r19 != ',') goto L37;
        char r21 = charAt(this.bp + r17);
        r17 = r17 + 1;
        r19 = r21;
    L65:
        r14 = r9;
        r4 = null;
        r5 = r19;
        r3 = r17;
        goto L15
    L37:
        if (r19 != ']') goto L65;
        r12 = r17 + 1;
        r8 = charAt(this.bp + r17);
    L66:
        int[] r22 = r4;
        this.matchStat = -1;
        return r22;
    L17:
        r15 = false;
        goto L19
    }

    public long scanFieldLong(char[] r18) {
        this.matchStat = 0;
        if (charArrayCompare(r18) == true) goto L6;
        this.matchStat = -2;
        return 0;
    L6:
        int r3 = r18.length;
        int r7 = r3 + 1;
        char r4 = charAt(this.bp + r3);
        if (r4 != '-') goto L9;
        r4 = charAt(this.bp + r7);
        r7 = r7 + 1;
        boolean r6 = true;
    L11:
        if (r4 >= '0') goto L13;
    L63:
        this.matchStat = -1;
        return 0;
    L13:
        if (r4 > '9') goto L63;
        long r12 = r4 - '0';
    L15:
        int r14 = r7 + 1;
        char r5 = charAt(this.bp + r7);
        if (r5 < '0') goto L20;
        if (r5 > '9') goto L20;
        r12 = (r12 * 10) + ((long) (r5 - '0'));
        r7 = r14;
    L20:
        if (r5 != '.') goto L24;
        this.matchStat = -1;
        return 0;
    L24:
        if ((r14 - r18.length) < 21) goto L26;
    L31:
        boolean r2 = false;
    L32:
        if (r2 == true) goto L35;
        this.matchStat = -1;
        return 0;
    L35:
        int r1 = 16;
        if (r5 != ',') goto L42;
        int r8 = this.bp + r14;
        this.bp = r8;
        this.ch = charAt(r8);
        this.matchStat = 3;
        this.token = 16;
        if (r6 == true) goto L40;
        return r12;
    L40:
        return -r12;
    L42:
        if (r5 != '}') goto L61;
        int r9 = r14 + 1;
        char r10 = charAt(this.bp + r14);
        if (r10 != ',') goto L48;
    L45:
        this.token = r1;
        int r11 = this.bp + r9;
        this.bp = r11;
        char r13 = charAt(r11);
    L46:
        this.ch = r13;
        this.matchStat = 4;
        if (r6 == true) goto L58;
        return r12;
    L58:
        return -r12;
    L48:
        if (r10 != ']') goto L50;
        r1 = 15;
        goto L45
    L50:
        if (r10 != '}') goto L52;
        r1 = 13;
        goto L45
    L52:
        r13 = 26;
        if (r10 != 26) goto L59;
        this.token = 20;
        this.bp += r9 - 1;
        goto L46
    L59:
        this.matchStat = -1;
        return 0;
    L61:
        this.matchStat = -1;
        return 0;
    L26:
        if (r12 < 0) goto L28;
    L30:
        r2 = true;
        goto L32
    L28:
        if (r12 != Long.MIN_VALUE) goto L31;
        if (r6 == false) goto L31;
    L9:
        r6 = false;
        goto L11
    }

    public String scanFieldString(char[] r10) {
        this.matchStat = 0;
        if (charArrayCompare(r10) == true) goto L7;
        this.matchStat = -2;
    L6:
        return stringDefaultValue();
    L7:
        int r1 = r10.length;
        int r3 = r1 + 1;
        if (charAt(this.bp + r1) == '\"') goto L10;
    L9:
        this.matchStat = -1;
        goto L6
    L10:
        int r2 = indexOf('\"', (this.bp + r10.length) + 1);
        if (r2 == (-1)) goto L44;
        int r5 = (this.bp + r10.length) + 1;
        String r6 = subString(r5, r2 - r5);
        if (r6.indexOf(92) == (-1)) goto L23;
    L14:
        int r7 = r2 - 1;
        int r8 = 0;
    L15:
        if (r7 < 0) goto L20;
        if (charAt(r7) != '\\') goto L20;
        r8 = r8 + 1;
        r7 = r7 - 1;
    L20:
        if ((r8 % 2) == 0) goto L21;
        r2 = indexOf('\"', r2 + 1);
        goto L14
    L21:
        int r0 = this.bp;
        int r4 = r2 - ((r10.length + r0) + 1);
        r6 = readString(sub_chars((r0 + r10.length) + 1, r4), r4);
    L23:
        int r9 = this.bp;
        int r11 = r3 + ((r2 - ((r10.length + r9) + 1)) + 1);
        int r12 = r11 + 1;
        char r13 = charAt(r9 + r11);
        if (r13 != ',') goto L29;
        int r14 = this.bp + r12;
        this.bp = r14;
        this.ch = charAt(r14);
        int r15 = 3;
    L26:
        this.matchStat = r15;
        return r6;
    L29:
        if (r13 != '}') goto L9;
        int r16 = r12 + 1;
        char r17 = charAt(this.bp + r12);
        if (r17 != ',') goto L35;
        int r18 = 16;
    L33:
        this.token = r18;
        int r19 = this.bp + r16;
        this.bp = r19;
        this.ch = charAt(r19);
    L42:
        r15 = 4;
        goto L26
    L35:
        if (r17 != ']') goto L37;
        r18 = 15;
        goto L33
    L37:
        if (r17 != '}') goto L40;
        r18 = 13;
        goto L33
    L40:
        if (r17 != 26) goto L9;
        this.token = 20;
        this.bp += r16 - 1;
        this.ch = 26;
        goto L42
    L44:
        throw new JSONException("unclosed str");
    }

    public Collection<String> scanFieldStringArray(char[] r12, Class<?> r13) {
        this.matchStat = 0;
        if (charArrayCompare(r12) == true) goto L6;
        this.matchStat = -2;
        return null;
    L6:
        Collection<String> r14 = newCollectionByType(r13);
        int r15 = r12.length;
        int r3 = r15 + 1;
        if (charAt(this.bp + r15) == '[') goto L10;
        this.matchStat = -1;
        return null;
    L10:
        int r1 = r3 + 1;
        char r16 = charAt(this.bp + r3);
        if (r16 != '\"') goto L29;
        int r17 = indexOf('\"', this.bp + r1);
        if (r17 == (-1)) goto L27;
        int r7 = this.bp + r1;
        String r8 = subString(r7, r17 - r7);
        if (r8.indexOf(92) == (-1)) goto L25;
    L16:
        int r9 = r17 - 1;
        int r10 = 0;
    L17:
        if (r9 < 0) goto L22;
        if (charAt(r9) != '\\') goto L22;
        r10 = r10 + 1;
        r9 = r9 - 1;
    L22:
        if ((r10 % 2) == 0) goto L23;
        r17 = indexOf('\"', r17 + 1);
        goto L16
    L23:
        int r6 = this.bp + r1;
        int r11 = r17 - r6;
        r8 = readString(sub_chars(r6, r11), r11);
    L25:
        int r18 = this.bp;
        int r2 = r1 + ((r17 - (r18 + r1)) + 1);
        int r19 = r2 + 1;
        char r4 = charAt(r18 + r2);
        r14.add(r8);
    L37:
        if (r4 != ',') goto L39;
        r3 = r19;
        goto L10
    L39:
        if (r4 != ']') goto L41;
        r1 = r19;
    L46:
        int r0 = r1 + 1;
        char r110 = charAt(this.bp + r1);
        if (r110 != ',') goto L52;
        int r111 = this.bp + r0;
        this.bp = r111;
        this.ch = charAt(r111);
        int r112 = 3;
    L49:
        this.matchStat = r112;
        return r14;
    L52:
        if (r110 != '}') goto L67;
        int r20 = r0 + 1;
        char r113 = charAt(this.bp + r0);
        if (r113 != ',') goto L57;
        int r114 = 16;
    L56:
        this.token = r114;
        int r115 = this.bp + r20;
        this.bp = r115;
        this.ch = charAt(r115);
    L64:
        r112 = 4;
        goto L49
    L57:
        if (r113 != ']') goto L59;
        r114 = 15;
        goto L56
    L59:
        if (r113 != '}') goto L62;
        r114 = 13;
        goto L56
    L62:
        if (r113 != 26) goto L65;
        this.bp += r20 - 1;
        this.token = 20;
        this.ch = 26;
        goto L64
    L65:
        this.matchStat = -1;
        return null;
    L67:
        this.matchStat = -1;
        return null;
    L41:
        this.matchStat = -1;
        return null;
    L27:
        throw new JSONException("unclosed str");
    L29:
        if (r16 != 'n') goto L43;
        if (charAt(this.bp + r1) != 'u') goto L43;
        if (charAt((this.bp + r1) + 1) != 'l') goto L43;
        if (charAt((this.bp + r1) + 2) != 'l') goto L43;
        int r5 = r1 + 3;
        int r21 = r5 + 1;
        r4 = charAt(this.bp + r5);
        r14.add(null);
        r19 = r21;
    L43:
        if (r16 != ']') goto L70;
        if (r14.size() == 0) goto L46;
    L70:
        throw new JSONException("illega str");
    }

    public String[] scanFieldStringArray(char[] r1, int r2, SymbolTable r3) {
        throw new UnsupportedOperationException();
    }

    public long scanFieldSymbol(char[] r11) {
        this.matchStat = 0;
        if (charArrayCompare(r11) == true) goto L6;
        this.matchStat = -2;
        return 0;
    L6:
        int r12 = r11.length;
        int r3 = r12 + 1;
        if (charAt(this.bp + r12) == '\"') goto L10;
        this.matchStat = -1;
        return 0;
    L10:
        long r5 = -3750763034362895579L;
    L11:
        int r7 = r3 + 1;
        char r13 = charAt(this.bp + r3);
        if (r13 == '\"') goto L13;
        r5 = (r5 ^ ((long) r13)) * 1099511628211L;
        if (r13 == '\\') goto L39;
        r3 = r7;
        goto L11
    L39:
        this.matchStat = -1;
        return 0;
    L13:
        int r0 = r7 + 1;
        char r14 = charAt(this.bp + r7);
        if (r14 != ',') goto L19;
        int r15 = this.bp + r0;
        this.bp = r15;
        this.ch = charAt(r15);
        int r16 = 3;
    L16:
        this.matchStat = r16;
        return r5;
    L19:
        if (r14 != '}') goto L35;
        int r8 = r0 + 1;
        char r17 = charAt(this.bp + r0);
        if (r17 != ',') goto L25;
        int r18 = 16;
    L23:
        this.token = r18;
        int r19 = this.bp + r8;
        this.bp = r19;
        this.ch = charAt(r19);
    L32:
        r16 = 4;
        goto L16
    L25:
        if (r17 != ']') goto L27;
        r18 = 15;
        goto L23
    L27:
        if (r17 != '}') goto L30;
        r18 = 13;
        goto L23
    L30:
        if (r17 != 26) goto L33;
        this.token = 20;
        this.bp += r8 - 1;
        this.ch = 26;
        goto L32
    L33:
        this.matchStat = -1;
        return 0;
    L35:
        this.matchStat = -1;
        return 0;
    }

    public UUID scanFieldUUID(char[] r23) {
        this.matchStat = 0;
        if (charArrayCompare(r23) == true) goto L6;
        this.matchStat = -2;
        return null;
    L6:
        int r3 = r23.length;
        int r7 = r3 + 1;
        char r4 = charAt(this.bp + r3);
        char r11 = 4;
        if (r4 != '\"') goto L156;
        int r5 = indexOf('\"', (this.bp + r23.length) + 1);
        if (r5 == (-1)) goto L154;
        int r8 = (this.bp + r23.length) + 1;
        int r12 = r5 - r8;
        char r2 = 'F';
        char r14 = 'f';
        char r10 = 'A';
        char r6 = '0';
        if (r12 != 36) goto L106;
        int r13 = 0;
        long r19 = 0;
    L14:
        if (r13 >= 8) goto L29;
        char r15 = charAt(r8 + r13);
        if (r15 < '0') goto L19;
        if (r15 > '9') goto L19;
        int r16 = r15 - '0';
    L26:
        r19 = (r19 << 4) | ((long) r16);
        r13 = r13 + 1;
        r5 = r5;
        r2 = 'F';
    L19:
        if (r15 < 'a') goto L23;
        if (r15 > 'f') goto L23;
        int r17 = r15 - 'a';
    L22:
        r16 = r17 + 10;
    L23:
        if (r15 < 'A') goto L27;
        if (r15 > r2) goto L27;
        r17 = r15 - 'A';
    L27:
        this.matchStat = -2;
        return null;
    L29:
        int r21 = r5;
        int r9 = 9;
        int r18 = 13;
    L30:
        if (r9 >= r18) goto L46;
        char r20 = charAt(r8 + r9);
        if (r20 < '0') goto L35;
        if (r20 > '9') goto L35;
        int r22 = r20 - '0';
    L43:
        r19 = (r19 << r11) | ((long) r22);
        r9 = r9 + 1;
        r18 = 13;
        r10 = 'A';
        r11 = 4;
    L35:
        if (r20 < 'a') goto L39;
        if (r20 > 'f') goto L39;
        int r24 = r20 - 'a';
    L38:
        r22 = r24 + 10;
    L39:
        if (r20 < r10) goto L44;
        if (r20 > 'F') goto L44;
        r24 = r20 - 'A';
    L44:
        this.matchStat = -2;
        return null;
    L46:
        int r25 = 14;
        long r110 = r19;
    L48:
        if (r25 >= 18) goto L66;
        char r26 = charAt(r8 + r25);
        if (r26 < '0') goto L54;
        if (r26 > '9') goto L54;
        int r27 = r26 - '0';
    L63:
        r110 = (r110 << 4) | ((long) r27);
        r25 = r25 + 1;
    L54:
        if (r26 < 'a') goto L59;
        if (r26 > 'f') goto L59;
        int r28 = r26 - 'a';
    L57:
        r27 = r28 + 10;
    L59:
        if (r26 < 'A') goto L64;
        if (r26 > 'F') goto L64;
        r28 = r26 - 'A';
    L64:
        this.matchStat = -2;
        return null;
    L66:
        int r29 = 19;
        long r111 = 0;
    L68:
        if (r29 >= 23) goto L86;
        char r30 = charAt(r8 + r29);
        if (r30 < '0') goto L74;
        if (r30 > '9') goto L74;
        int r31 = r30 - '0';
    L83:
        r111 = (r111 << 4) | ((long) r31);
        r29 = r29 + 1;
    L74:
        if (r30 < 'a') goto L79;
        if (r30 > 'f') goto L79;
        int r32 = r30 - 'a';
    L77:
        r31 = r32 + 10;
    L79:
        if (r30 < 'A') goto L84;
        if (r30 > 'F') goto L84;
        r32 = r30 - 'A';
    L84:
        this.matchStat = -2;
        return null;
    L86:
        int r33 = 24;
        long r112 = r111;
        int r34 = 36;
    L87:
        if (r33 >= r34) goto L105;
        char r35 = charAt(r8 + r33);
        if (r35 < r6) goto L93;
        if (r35 > '9') goto L93;
        int r36 = r35 - '0';
    L102:
        r112 = (r112 << 4) | ((long) r36);
        r33 = r33 + 1;
        r7 = r7;
        r34 = 36;
        r6 = '0';
        r14 = 'f';
    L93:
        if (r35 < 'a') goto L98;
        if (r35 > r14) goto L98;
        int r37 = r35 - 'a';
    L96:
        r36 = r37 + 10;
    L98:
        if (r35 < 'A') goto L103;
        if (r35 > 'F') goto L103;
        r37 = r35 - 'A';
    L103:
        this.matchStat = -2;
        return null;
    L105:
        int r113 = r7;
        UUID r38 = new UUID(r110, r112);
    L150:
        int r39 = this.bp;
        int r40 = r113 + ((r21 - ((r23.length + r39) + 1)) + 1);
        int r1 = r40 + 1;
        char r41 = charAt(r39 + r40);
    L165:
        if (r41 != ',') goto L169;
        int r42 = this.bp + r1;
        this.bp = r42;
        this.ch = charAt(r42);
        this.matchStat = 3;
        return r38;
    L169:
        if (r41 == '}') goto L170;
    L151:
        this.matchStat = -1;
        return null;
    L170:
        int r43 = r1 + 1;
        char r44 = charAt(this.bp + r1);
        if (r44 != ',') goto L177;
        int r45 = 16;
    L173:
        this.token = r45;
    L174:
        int r46 = this.bp + r43;
        this.bp = r46;
        char r47 = charAt(r46);
    L175:
        this.ch = r47;
        this.matchStat = 4;
        return r38;
    L177:
        if (r44 != ']') goto L179;
        this.token = 15;
        goto L174
    L179:
        if (r44 != '}') goto L182;
        r45 = 13;
        goto L173
    L182:
        if (r44 != 26) goto L151;
        this.token = 20;
        this.bp += r43 - 1;
        r47 = 26;
        goto L175
    L106:
        r21 = r5;
        r113 = r7;
        int r48 = 32;
        if (r12 != 32) goto L151;
        int r49 = 0;
        long r50 = 0;
    L110:
        if (r49 >= 16) goto L129;
        char r114 = charAt(r8 + r49);
        if (r114 < '0') goto L116;
        if (r114 > '9') goto L116;
        int r115 = r114 - '0';
    L126:
        r50 = (r50 << 4) | ((long) r115);
        r49 = r49 + 1;
    L116:
        if (r114 < 'a') goto L122;
        if (r114 > 'f') goto L122;
        int r116 = r114 - 'a';
    L120:
        r115 = r116 + 10;
    L122:
        if (r114 < 'A') goto L127;
        if (r114 > 'F') goto L127;
        r116 = r114 - 'A';
    L127:
        this.matchStat = -2;
        return null;
    L129:
        int r117 = 16;
        long r118 = 0;
    L130:
        if (r117 >= r48) goto L149;
        char r51 = charAt(r8 + r117);
        if (r51 < '0') goto L137;
        if (r51 > '9') goto L137;
        int r52 = r51 - '0';
    L146:
        r118 = (r118 << 4) | ((long) r52);
        r117 = r117 + 1;
        r48 = 32;
    L137:
        if (r51 < 'a') goto L142;
        if (r51 > 'f') goto L142;
        r52 = (r51 - 'a') + 10;
    L142:
        if (r51 < 'A') goto L147;
        if (r51 > 'F') goto L147;
        r52 = (r51 - 'A') + 10;
    L147:
        this.matchStat = -2;
        return null;
    L149:
        r38 = new UUID(r50, r118);
        goto L150
    L154:
        throw new JSONException("unclosed str");
    L156:
        if (r4 != 'n') goto L186;
        int r53 = r7 + 1;
        if (charAt(this.bp + r7) != 'u') goto L186;
        int r54 = r53 + 1;
        if (charAt(this.bp + r53) != 'l') goto L186;
        int r55 = r54 + 1;
        if (charAt(this.bp + r54) != 'l') goto L186;
        r41 = charAt(this.bp + r55);
        r1 = r55 + 1;
        r38 = null;
    L186:
        this.matchStat = -1;
        return null;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:100:0x01ac -> B:101:0x01ae). Please report as a decompilation issue!!! */
    @Override // com.tradplus.ads.common.serialization.parser.JSONLexer
    public final float scanFloat(char r23) {
        this.matchStat = 0;
        char r2 = charAt(this.bp + 0);
        if (r2 != '\"') goto L5;
        boolean r5 = true;
    L7:
        if (r5 == false) goto L9;
        r2 = charAt(this.bp + 1);
        int r7 = 2;
    L11:
        if (r2 != '-') goto L13;
        boolean r9 = true;
    L14:
        if (r9 == false) goto L17;
        r2 = charAt(this.bp + r7);
        r7 = r7 + 1;
    L17:
        if (r2 >= '0') goto L19;
    L78:
        boolean r20 = r5;
        if (r2 == 'n') goto L81;
    L104:
        this.matchStat = -1;
        return 0.0f;
    L81:
        if (charAt(this.bp + r7) != 'u') goto L104;
        if (charAt((this.bp + r7) + 1) != 'l') goto L104;
        if (charAt((this.bp + r7) + 2) != 'l') goto L104;
        this.matchStat = 5;
        int r8 = r7 + 3;
        int r4 = r8 + 1;
        char r3 = charAt(this.bp + r8);
        if (r20 == false) goto L90;
        if (r3 != '\"') goto L90;
        JSONLexerBase r6 = this;
    L101:
        r3 = r6.charAt(r6.bp + r4);
        r4 = r4 + 1;
    L92:
        if (r3 != ',') goto L96;
        int r10 = r6.bp + r4;
        r6.bp = r10;
        r6.ch = r6.charAt(r10);
        r6.matchStat = 5;
        r6.token = 16;
        return 0.0f;
    L96:
        if (r3 != ']') goto L100;
        int r11 = r6.bp + r4;
        r6.bp = r11;
        r6.ch = r6.charAt(r11);
        r6.matchStat = 5;
        r6.token = 15;
        return 0.0f;
    L100:
        if (isWhitespace(r3) == true) goto L101;
        r6.matchStat = -1;
        return 0.0f;
    L90:
        r6 = this;
        goto L92
    L19:
        if (r2 > '9') goto L78;
        long r1 = r2 - '0';
    L21:
        int r17 = r7 + 1;
        char r12 = charAt(this.bp + r7);
        if (r12 < '0') goto L25;
        if (r12 > '9') goto L25;
        r1 = (r1 * 10) + ((long) (r12 - '0'));
        r7 = r17;
        r5 = r5;
    L25:
        boolean r21 = r5;
        if (r12 != '.') goto L28;
        boolean r13 = true;
    L29:
        if (r13 == false) goto L40;
        int r14 = r17 + 1;
        char r15 = charAt(this.bp + r17);
        if (r15 < '0') goto L38;
        if (r15 > '9') goto L38;
        r1 = (r1 * 10) + ((long) (r15 - '0'));
        int r16 = r14;
        long r18 = 10;
    L34:
        r17 = r16 + 1;
        r12 = charAt(this.bp + r16);
        if (r12 < '0') goto L42;
        if (r12 > '9') goto L42;
        r1 = (r1 * 10) + ((long) (r12 - '0'));
        r18 = r18 * 10;
        r16 = r17;
    L42:
        if (r12 != 'e') goto L44;
    L47:
        boolean r19 = true;
    L48:
        if (r19 == false) goto L59;
        int r110 = r17 + 1;
        r12 = charAt(this.bp + r17);
        if (r12 == '+') goto L54;
        if (r12 == '-') goto L54;
        r17 = r110;
        long r22 = r18;
        JSONLexerBase r24 = this;
    L56:
        if (r12 < '0') goto L60;
        if (r12 > '9') goto L60;
        long r25 = r22;
        boolean r26 = r9;
        int r111 = r17;
        r17 = r111 + 1;
        char r112 = r24.charAt(r24.bp + r111);
        r9 = r26;
        r22 = r25;
        r12 = r112;
    L60:
        if (r21 == false) goto L65;
        if (r12 == '\"') goto L64;
        r24.matchStat = -1;
        return 0.0f;
    L64:
        int r27 = r17 + 1;
        char r28 = r24.charAt(r24.bp + r17);
        int r113 = r24.bp;
        int r114 = r113 + 1;
        int r115 = ((r113 + r27) - r114) - 2;
        r17 = r27;
        r12 = r28;
    L66:
        if (r19 == false) goto L68;
    L72:
        float r29 = Float.parseFloat(r24.subString(r114, r115));
    L73:
        if (r12 != r23) goto L76;
        int r30 = r24.bp + r17;
        r24.bp = r30;
        r24.ch = r24.charAt(r30);
        r24.matchStat = 3;
        r24.token = 16;
        return r29;
    L76:
        r24.matchStat = -1;
        return r29;
    L68:
        if (r115 >= 17) goto L72;
        r29 = (float) (r1 / r22);
        if (r9 == false) goto L73;
        r29 = -r29;
        goto L73
    L65:
        r114 = r24.bp;
        r115 = ((r114 + r17) - r114) - 1;
    L54:
        r24 = this;
        r17 = r110 + 1;
        r22 = r18;
        r12 = r24.charAt(r24.bp + r110);
        goto L56
    L59:
        r9 = r9;
        r22 = r18;
        r1 = r1;
        r23 = r23;
        r24 = this;
        goto L60
    L44:
        if (r12 == 'E') goto L47;
        r19 = false;
    L38:
        this.matchStat = -1;
        return 0.0f;
    L40:
        r18 = 1;
        goto L42
    L28:
        r13 = false;
        goto L29
    L13:
        r9 = false;
        goto L14
    L9:
        r7 = 1;
        goto L11
    L5:
        r5 = false;
        goto L7
    }

    public final void scanHex() {
        if (this.ch != 'x') goto L26;
        next();
        if (this.ch != '\'') goto L24;
        this.np = this.bp;
        next();
        if (this.ch != '\'') goto L10;
    L8:
        next();
        this.token = 26;
        return;
    L10:
        char r0 = next();
        if (r0 < '0') goto L15;
        if (r0 > '9') goto L15;
    L18:
        this.sp++;
    L15:
        if (r0 < 'A') goto L19;
        if (r0 <= 'F') goto L18;
    L19:
        if (r0 != '\'') goto L22;
        this.sp++;
        goto L8
    L22:
        throw new JSONException("illegal state. " + r0);
    L24:
        throw new JSONException("illegal state. " + this.ch);
    L26:
        throw new JSONException("illegal state. " + this.ch);
    }

    public final void scanIdent() {
        this.np = this.bp - 1;
        this.hasSpecial = false;
    L3:
        this.sp++;
        next();
        if (Character.isLetterOrDigit(this.ch) == true) goto L3;
        String r0 = stringVal();
        if ("null".equalsIgnoreCase(r0) == false) goto L11;
        int r1 = 8;
    L9:
        this.token = r1;
        return;
    L11:
        if ("new".equals(r0) == false) goto L14;
        r1 = 9;
        goto L9
    L14:
        if ("true".equals(r0) == false) goto L17;
        r1 = 6;
        goto L9
    L17:
        if ("false".equals(r0) == false) goto L20;
        r1 = 7;
        goto L9
    L20:
        if ("undefined".equals(r0) == false) goto L23;
        r1 = 23;
        goto L9
    L23:
        if ("Set".equals(r0) == false) goto L26;
        r1 = 21;
        goto L9
    L26:
        if ("TreeSet".equals(r0) == false) goto L28;
        r1 = 22;
        goto L9
    L28:
        r1 = 18;
        goto L9
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x00f3 -> B:67:0x00f5). Please report as a decompilation issue!!! */
    @Override // com.tradplus.ads.common.serialization.parser.JSONLexer
    public int scanInt(char r14) {
        this.matchStat = 0;
        char r1 = charAt(this.bp + 0);
        if (r1 != '\"') goto L5;
        boolean r4 = true;
    L7:
        if (r4 == false) goto L9;
        r1 = charAt(this.bp + 1);
        int r6 = 2;
    L11:
        if (r1 != '-') goto L13;
        boolean r7 = true;
    L14:
        if (r7 == false) goto L17;
        r1 = charAt(this.bp + r6);
        r6 = r6 + 1;
    L17:
        if (r1 < '0') goto L45;
        if (r1 > '9') goto L45;
        int r2 = r1 - '0';
    L21:
        int r3 = r6 + 1;
        char r5 = charAt(this.bp + r6);
        if (r5 < '0') goto L26;
        if (r5 > '9') goto L26;
        r2 = (r2 * 10) + (r5 - '0');
        r6 = r3;
    L26:
        if (r5 != '.') goto L29;
        this.matchStat = -1;
        return 0;
    L29:
        if (r2 >= 0) goto L32;
        this.matchStat = -1;
        return 0;
    L32:
        if (r5 == r14) goto L33;
        if (isWhitespace(r5) == false) goto L40;
        char r0 = charAt(this.bp + r3);
        r3 = r3 + 1;
        r5 = r0;
        goto L32
    L40:
        this.matchStat = -1;
        if (r7 == true) goto L43;
        return r2;
    L43:
        return -r2;
    L33:
        int r15 = this.bp + r3;
        this.bp = r15;
        this.ch = charAt(r15);
        this.matchStat = 3;
        this.token = 16;
        if (r7 == true) goto L36;
        return r2;
    L36:
        return -r2;
    L45:
        if (r1 == 'n') goto L47;
    L70:
        this.matchStat = -1;
        return 0;
    L47:
        if (charAt(this.bp + r6) != 'u') goto L70;
        if (charAt((this.bp + r6) + 1) != 'l') goto L70;
        if (charAt((this.bp + r6) + 2) != 'l') goto L70;
        this.matchStat = 5;
        int r8 = r6 + 3;
        int r9 = r8 + 1;
        char r10 = charAt(this.bp + r8);
        if (r4 == false) goto L56;
        if (r10 != '\"') goto L56;
        JSONLexerBase r11 = this;
    L67:
        r10 = r11.charAt(r11.bp + r9);
        r9 = r9 + 1;
    L58:
        if (r10 != ',') goto L62;
        int r12 = r11.bp + r9;
        r11.bp = r12;
        r11.ch = r11.charAt(r12);
        r11.matchStat = 5;
        r11.token = 16;
        return 0;
    L62:
        if (r10 != ']') goto L66;
        int r13 = r11.bp + r9;
        r11.bp = r13;
        r11.ch = r11.charAt(r13);
        r11.matchStat = 5;
        r11.token = 15;
        return 0;
    L66:
        if (isWhitespace(r10) == true) goto L67;
        r11.matchStat = -1;
        return 0;
    L56:
        r11 = this;
        goto L58
    L13:
        r7 = false;
        goto L14
    L9:
        r6 = 1;
        goto L11
    L5:
        r4 = false;
        goto L7
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x00a1 -> B:51:0x00a3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:78:0x0129 -> B:79:0x012b). Please report as a decompilation issue!!! */
    @Override // com.tradplus.ads.common.serialization.parser.JSONLexer
    public long scanLong(char r21) {
        this.matchStat = 0;
        char r2 = charAt(this.bp + 0);
        if (r2 != '\"') goto L5;
        boolean r5 = true;
    L7:
        if (r5 == false) goto L9;
        r2 = charAt(this.bp + 1);
        int r7 = 2;
    L11:
        if (r2 != '-') goto L13;
        boolean r8 = true;
    L14:
        if (r8 == false) goto L17;
        r2 = charAt(this.bp + r7);
        r7 = r7 + 1;
    L17:
        if (r2 < '0') goto L57;
        if (r2 > '9') goto L57;
        long r1 = r2 - '0';
    L21:
        int r17 = r7 + 1;
        char r6 = charAt(this.bp + r7);
        if (r6 < '0') goto L26;
        if (r6 > '9') goto L26;
        r1 = (r1 * 10) + ((long) (r6 - '0'));
        r7 = r17;
    L26:
        if (r6 != '.') goto L30;
        this.matchStat = -1;
        return 0;
    L30:
        if (r1 < 0) goto L32;
    L36:
        boolean r16 = true;
    L37:
        if (r16 == false) goto L55;
        if (r5 == false) goto L43;
        if (r6 == '\"') goto L42;
        this.matchStat = -1;
        return 0;
    L42:
        JSONLexerBase r4 = this;
        long r3 = r1;
        char r9 = r21;
    L51:
        char r10 = r4.charAt(r4.bp + r17);
        r17 = r17 + 1;
        r6 = r10;
    L44:
        if (r6 != r9) goto L50;
        int r11 = r4.bp + r17;
        r4.bp = r11;
        r4.ch = r4.charAt(r11);
        r4.matchStat = 3;
        r4.token = 16;
        if (r8 == true) goto L48;
        return r3;
    L48:
        return -r3;
    L50:
        if (isWhitespace(r6) == true) goto L51;
        r4.matchStat = -1;
        return r3;
    L43:
        r4 = this;
        r3 = r1;
        r9 = r21;
        goto L44
    L55:
        throw new NumberFormatException(subString(this.bp, r17 - 1));
    L32:
        if (r1 != Long.MIN_VALUE) goto L35;
        if (r8 == true) goto L36;
    L35:
        r16 = false;
    L57:
        if (r2 == 'n') goto L59;
    L82:
        this.matchStat = -1;
        return 0;
    L59:
        if (charAt(this.bp + r7) != 'u') goto L82;
        if (charAt((this.bp + r7) + 1) != 'l') goto L82;
        if (charAt((this.bp + r7) + 2) != 'l') goto L82;
        this.matchStat = 5;
        int r12 = r7 + 3;
        int r13 = r12 + 1;
        char r14 = charAt(this.bp + r12);
        if (r5 == false) goto L68;
        if (r14 != '\"') goto L68;
        JSONLexerBase r15 = this;
    L79:
        r14 = r15.charAt(r15.bp + r13);
        r13 = r13 + 1;
    L70:
        if (r14 != ',') goto L74;
        int r18 = r15.bp + r13;
        r15.bp = r18;
        r15.ch = r15.charAt(r18);
        r15.matchStat = 5;
        r15.token = 16;
        return 0;
    L74:
        if (r14 != ']') goto L78;
        int r19 = r15.bp + r13;
        r15.bp = r19;
        r15.ch = r15.charAt(r19);
        r15.matchStat = 5;
        r15.token = 15;
        return 0;
    L78:
        if (isWhitespace(r14) == true) goto L79;
        r15.matchStat = -1;
        return 0;
    L68:
        r15 = this;
        goto L70
    L13:
        r8 = false;
        goto L14
    L9:
        r7 = 1;
        goto L11
    L5:
        r5 = false;
        goto L7
    }

    public final void scanNullOrNew() {
        scanNullOrNew(true);
    }

    public final void scanNullOrNew(boolean r14) {
        if (this.ch != 'n') goto L58;
        next();
        char r0 = this.ch;
        if (r0 != 'u') goto L34;
        next();
        if (this.ch != 'l') goto L32;
        next();
        if (this.ch != 'l') goto L30;
        next();
        char r1 = this.ch;
        if (r1 == ' ') goto L27;
        if (r1 == ',') goto L27;
        if (r1 == '}') goto L27;
        if (r1 == ']') goto L27;
        if (r1 == '\n') goto L27;
        if (r1 == '\r') goto L27;
        if (r1 == '\t') goto L27;
        if (r1 == 26) goto L27;
        if (r1 != ':') goto L22;
        if (r14 == true) goto L27;
    L22:
        if (r1 == '\f') goto L27;
        if (r1 == '\b') goto L27;
        throw new JSONException("scan null error");
    L27:
        this.token = 8;
        return;
    L30:
        throw new JSONException("error parse null");
    L32:
        throw new JSONException("error parse null");
    L34:
        if (r0 != 'e') goto L56;
        next();
        if (this.ch != 'w') goto L54;
        next();
        char r15 = this.ch;
        if (r15 == ' ') goto L51;
        if (r15 == ',') goto L51;
        if (r15 == '}') goto L51;
        if (r15 == ']') goto L51;
        if (r15 == '\n') goto L51;
        if (r15 == '\r') goto L51;
        if (r15 == '\t') goto L51;
        if (r15 == 26) goto L51;
        if (r15 == '\f') goto L51;
        if (r15 == '\b') goto L51;
        throw new JSONException("scan new error");
    L51:
        this.token = 9;
        return;
    L54:
        throw new JSONException("error parse new");
    L56:
        throw new JSONException("error parse new");
    L58:
        throw new JSONException("error parse null or new");
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x0089 -> B:44:0x007d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x0016 -> B:9:0x0018). Please report as a decompilation issue!!! */
    @Override // com.tradplus.ads.common.serialization.parser.JSONLexer
    public final void scanNumber() {
        this.np = this.bp;
        boolean r2 = true;
        if (this.ch != '-') goto L5;
        JSONLexerBase r0 = this;
    L9:
        r0.sp++;
        r0.next();
    L6:
        char r3 = r0.ch;
        if (r3 < '0') goto L10;
        if (r3 <= '9') goto L9;
    L10:
        boolean r6 = false;
        if (r3 != '.') goto L17;
    L12:
        r0.sp++;
        r0.next();
        char r4 = r0.ch;
        if (r4 < '0') goto L16;
        if (r4 <= '9') goto L12;
    L16:
        r6 = true;
    L17:
        int r5 = r0.sp;
        if (r5 > 65535) goto L58;
        char r7 = r0.ch;
        if (r7 != 'L') goto L23;
    L27:
        r0.sp = r5 + 1;
        r0.next();
    L40:
        r2 = r6;
    L52:
        if (r2 == false) goto L54;
        int r1 = 3;
    L55:
        r0.token = r1;
        return;
    L54:
        r1 = 2;
        goto L55
    L23:
        if (r7 == 'S') goto L27;
        if (r7 == 'B') goto L27;
        if (r7 != 'F') goto L32;
    L33:
        r0.sp = r5 + 1;
    L34:
        r0.next();
        goto L52
    L32:
        if (r7 == 'D') goto L33;
        if (r7 != 'e') goto L38;
    L41:
        r0.sp = r5 + 1;
        r0.next();
        char r8 = r0.ch;
        if (r8 == '+') goto L44;
        if (r8 == '-') goto L44;
    L45:
        char r9 = r0.ch;
        if (r9 < '0') goto L49;
        if (r9 <= '9') goto L44;
    L49:
        if (r9 == 'D') goto L51;
        if (r9 != 'F') goto L52;
    L51:
        r0.sp++;
    L44:
        r0.sp++;
        r0.next();
        goto L45
    L38:
        if (r7 != 'E') goto L40;
    L58:
        throw new JSONException("scanNumber overflow");
    L5:
        r0 = this;
        goto L6
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexer
    public String scanString(char r13) {
        this.matchStat = 0;
        char r1 = charAt(this.bp + 0);
        if (r1 == 'n') goto L5;
        int r5 = 1;
    L20:
        if (r1 == '\"') goto L21;
        if (isWhitespace(r1) == false) goto L50;
        r1 = charAt(this.bp + r5);
        r5 = r5 + 1;
        goto L20
    L50:
        this.matchStat = -1;
        return stringDefaultValue();
    L21:
        int r2 = this.bp + r5;
        int r7 = indexOf('\"', r2);
        if (r7 == (-1)) goto L46;
        String r8 = subString(this.bp + r5, r7 - r2);
        if (r8.indexOf(92) == (-1)) goto L34;
    L25:
        int r9 = r7 - 1;
        int r10 = 0;
    L26:
        if (r9 < 0) goto L31;
        if (charAt(r9) != '\\') goto L31;
        r10 = r10 + 1;
        r9 = r9 - 1;
    L31:
        if ((r10 % 2) == 0) goto L32;
        r7 = indexOf('\"', r7 + 1);
        goto L25
    L32:
        int r0 = r7 - r2;
        r8 = readString(sub_chars(this.bp + 1, r0), r0);
    L34:
        int r6 = r5 + ((r7 - r2) + 1);
        int r3 = r6 + 1;
        char r4 = charAt(this.bp + r6);
    L35:
        if (r4 == r13) goto L36;
        if (isWhitespace(r4) == false) goto L42;
        r4 = charAt(this.bp + r3);
        r3 = r3 + 1;
        goto L35
    L42:
        if (r4 != ']') goto L44;
        int r14 = this.bp + r3;
        this.bp = r14;
        this.ch = charAt(r14);
        this.matchStat = -1;
    L44:
        return r8;
    L36:
        int r15 = this.bp + r3;
        this.bp = r15;
        this.ch = charAt(r15);
        this.matchStat = 3;
        this.token = 16;
        return r8;
    L46:
        throw new JSONException("unclosed str");
    L5:
        if (charAt(this.bp + 1) == 'u') goto L7;
    L16:
        this.matchStat = -1;
        return null;
    L7:
        if (charAt((this.bp + 1) + 1) != 'l') goto L16;
        if (charAt((this.bp + 1) + 2) != 'l') goto L16;
        if (charAt(this.bp + 4) != r13) goto L14;
        int r16 = this.bp + 5;
        this.bp = r16;
        this.ch = charAt(r16);
        this.matchStat = 3;
        return null;
    L14:
        this.matchStat = -1;
        return null;
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexer
    public final void scanString() {
        this.np = this.bp;
        this.hasSpecial = false;
    L3:
        char r1 = next();
        if (r1 == '\"') goto L5;
        boolean r10 = true;
        if (r1 == 26) goto L10;
        if (r1 == '\\') goto L16;
        if (this.hasSpecial == true) goto L90;
        this.sp++;
        goto L3
    L90:
        int r2 = this.sp;
        char[] r3 = this.sbuf;
        if (r2 == r3.length) goto L92;
        this.sp = r2 + 1;
        r3[r2] = r1;
    L92:
        putChar(r1);
        goto L3
    L16:
        if (this.hasSpecial == true) goto L25;
        this.hasSpecial = true;
        int r4 = this.sp;
        char[] r7 = this.sbuf;
        if (r4 < r7.length) goto L24;
        int r11 = r7.length * 2;
        if (r4 > r11) goto L23;
        r4 = r11;
    L23:
        char[] r5 = new char[r4];
        System.arraycopy(r7, 0, r5, 0, r7.length);
        this.sbuf = r5;
    L24:
        copyTo(this.np + 1, this.sp, this.sbuf);
    L25:
        char r6 = next();
        if (r6 == '\"') goto L86;
        if (r6 != '\'') goto L29;
        r1 = '\'';
        goto L92
    L29:
        if (r6 == 'F') goto L84;
        if (r6 != '\\') goto L32;
        r1 = '\\';
        goto L92
    L32:
        if (r6 != 'b') goto L34;
        r1 = '\b';
        goto L92
    L34:
        if (r6 == 'f') goto L84;
        if (r6 != 'n') goto L38;
        r1 = '\n';
        goto L92
    L38:
        if (r6 != 'r') goto L40;
        r1 = '\r';
        goto L92
    L40:
        if (r6 == 'x') goto L58;
        switch(r6) {
            case 47: goto L53;
            case 48: goto L52;
            case 49: goto L51;
            case 50: goto L50;
            case 51: goto L49;
            case 52: goto L48;
            case 53: goto L47;
            case 54: goto L46;
            case 55: goto L45;
            default: goto L42;
        };
    L42:
        switch(r6) {
            case 116: goto L57;
            case 117: goto L55;
            case 118: goto L54;
            default: goto L43;
        };
    L54:
        r1 = 11;
        goto L92
    L55:
        int r8 = Integer.parseInt(new String(new char[]{next(), next(), next(), next()}), 16);
    L56:
        r1 = (char) r8;
        goto L92
    L57:
        r1 = '\t';
        goto L92
    L43:
        this.ch = r6;
        throw new JSONException("unclosed string : " + r6);
    L45:
        r1 = 7;
        goto L92
    L46:
        r1 = 6;
        goto L92
    L47:
        r1 = 5;
        goto L92
    L48:
        r1 = 4;
        goto L92
    L49:
        r1 = 3;
        goto L92
    L50:
        r1 = 2;
        goto L92
    L51:
        r1 = 1;
        goto L92
    L52:
        r1 = 0;
        goto L92
    L53:
        r1 = '/';
        goto L92
    L58:
        char r9 = next();
        char r12 = next();
        if (r9 < '0') goto L61;
        if (r9 > '9') goto L61;
    L65:
        boolean r13 = true;
    L67:
        if (r12 < '0') goto L69;
        if (r12 > '9') goto L69;
    L75:
        if (r13 == false) goto L79;
        if (r10 == false) goto L79;
        int[] r14 = digits;
        r8 = (r14[r9] * 16) + r14[r12];
    L79:
        throw new JSONException("invalid escape character \\x" + r9 + r12);
    L69:
        if (r12 < 'a') goto L71;
        if (r12 <= 'f') goto L75;
    L71:
        if (r12 < 'A') goto L74;
        if (r12 <= 'F') goto L75;
    L74:
        r10 = false;
    L61:
        if (r9 < 'a') goto L63;
        if (r9 <= 'f') goto L65;
    L63:
        if (r9 < 'A') goto L66;
        if (r9 <= 'F') goto L65;
    L66:
        r13 = false;
    L84:
        r1 = '\f';
        goto L92
    L86:
        r1 = '\"';
        goto L92
    L10:
        if (isEOF() == true) goto L13;
        r1 = 26;
        goto L92
    L13:
        throw new JSONException("unclosed string : " + r1);
    L5:
        this.token = 4;
        this.ch = next();
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexer
    public void scanStringArray(Collection<String> r17, char r18) {
        this.matchStat = 0;
        char r4 = charAt(this.bp + 0);
        char r5 = 'u';
        char r6 = 'n';
        if (r4 != 'n') goto L15;
        if (charAt(this.bp + 1) != 'u') goto L15;
        if (charAt((this.bp + 1) + 1) != 'l') goto L15;
        if (charAt((this.bp + 1) + 2) != 'l') goto L15;
        if (charAt((this.bp + 1) + 3) != r18) goto L15;
        int r1 = this.bp + 5;
        this.bp = r1;
        this.ch = charAt(r1);
        this.matchStat = 5;
        return;
    L15:
        if (r4 == '[') goto L18;
        this.matchStat = -1;
        return;
    L18:
        char r7 = charAt(this.bp + 1);
        int r10 = 2;
    L20:
        if (r7 == r6) goto L22;
    L28:
        if (r7 != ']') goto L33;
        if (r17.size() != 0) goto L33;
    L54:
        int r3 = r10 + 1;
        if (charAt(this.bp + r10) != r18) goto L58;
        int r2 = this.bp + r3;
        this.bp = r2;
        this.ch = charAt(r2);
        this.matchStat = 3;
        return;
    L58:
        this.matchStat = -1;
        return;
    L33:
        if (r7 != '\"') goto L34;
        int r8 = this.bp + r10;
        int r14 = indexOf('\"', r8);
        if (r14 == (-1)) goto L63;
        String r9 = subString(this.bp + r10, r14 - r8);
        if (r9.indexOf(92) == (-1)) goto L49;
    L40:
        int r11 = r14 - 1;
        int r12 = 0;
    L41:
        if (r11 < 0) goto L46;
        if (charAt(r11) != '\\') goto L46;
        r12 = r12 + 1;
        r11 = r11 - 1;
    L46:
        if ((r12 % 2) == 0) goto L47;
        r14 = indexOf('\"', r14 + 1);
        goto L40
    L47:
        int r13 = r14 - r8;
        r9 = readString(sub_chars(this.bp + r10, r13), r13);
    L49:
        int r15 = this.bp;
        int r16 = r10 + ((r14 - (r15 + r10)) + 1);
        char r19 = charAt(r15 + r16);
        r17.add(r9);
        r10 = r16 + 1;
    L51:
        if (r19 != ',') goto L53;
        char r20 = charAt(this.bp + r10);
        r10 = r10 + 1;
        r5 = 'u';
        r6 = 'n';
        r7 = r20;
        goto L20
    L53:
        if (r19 == ']') goto L54;
        this.matchStat = -1;
        return;
    L63:
        throw new JSONException("unclosed str");
    L34:
        this.matchStat = -1;
        return;
    L22:
        if (charAt(this.bp + r10) != r5) goto L28;
        if (charAt((this.bp + r10) + 1) != 'l') goto L28;
        if (charAt((this.bp + r10) + 2) != 'l') goto L28;
        int r110 = r10 + 3;
        r19 = charAt(this.bp + r110);
        r17.add(null);
        r10 = r110 + 1;
        goto L51
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexer
    public final String scanSymbol(SymbolTable r5) {
        skipWhitespace();
        char r0 = this.ch;
        if (r0 != '\"') goto L7;
        return scanSymbol(r5, '\"');
    L7:
        if (r0 != '\'') goto L15;
        if (isEnabled(Feature.AllowSingleQuotes) == false) goto L13;
        return scanSymbol(r5, '\'');
    L13:
        throw new JSONException("syntax error");
    L15:
        if (r0 != '}') goto L20;
        next();
        int r6 = 13;
    L17:
        this.token = r6;
        return null;
    L20:
        if (r0 != ',') goto L23;
        next();
        r6 = 16;
        goto L17
    L23:
        if (r0 != 26) goto L26;
        r6 = 20;
        goto L17
    L26:
        if (isEnabled(Feature.AllowUnQuotedFieldNames) == false) goto L30;
        return scanSymbolUnQuoted(r5);
    L30:
        throw new JSONException("syntax error");
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexer
    public final String scanSymbol(SymbolTable r19, char r20) {
        this.np = this.bp;
        this.sp = 0;
        boolean r3 = false;
        int r4 = 0;
    L3:
        char r5 = next();
        if (r5 == r20) goto L5;
        if (r5 == 26) goto L78;
        if (r5 == '\\') goto L19;
        r4 = (r4 * 31) + r5;
        if (r3 == true) goto L73;
        this.sp++;
        goto L3
    L73:
        int r6 = this.sp;
        char[] r7 = this.sbuf;
        if (r6 == r7.length) goto L61;
        this.sp = r6 + 1;
        r7[r6] = r5;
    L61:
        putChar(r5);
        goto L3
    L19:
        if (r3 == true) goto L28;
        int r8 = this.sp;
        char[] r9 = this.sbuf;
        if (r8 < r9.length) goto L27;
        int r10 = r9.length * 2;
        if (r8 > r10) goto L26;
        r8 = r10;
    L26:
        char[] r11 = new char[r8];
        System.arraycopy(r9, 0, r11, 0, r9.length);
        this.sbuf = r11;
    L27:
        arrayCopy(this.np + 1, this.sbuf, 0, this.sp);
        r3 = true;
    L28:
        char r12 = next();
        if (r12 == '\"') goto L69;
        if (r12 != '\'') goto L32;
        r4 = (r4 * 31) + 39;
        r5 = '\'';
        goto L61
    L32:
        if (r12 == 'F') goto L67;
        if (r12 != '\\') goto L35;
        r4 = (r4 * 31) + 92;
        r5 = '\\';
        goto L61
    L35:
        if (r12 != 'b') goto L37;
        int r13 = r4 * 31;
        r5 = '\b';
    L65:
        r4 = r13 + r5;
        goto L61
    L37:
        if (r12 == 'f') goto L67;
        if (r12 != 'n') goto L41;
        r13 = r4 * 31;
        r5 = '\n';
        goto L65
    L41:
        if (r12 != 'r') goto L43;
        r13 = r4 * 31;
        r5 = '\r';
        goto L65
    L43:
        if (r12 == 'x') goto L60;
        switch(r12) {
            case 47: goto L56;
            case 48: goto L55;
            case 49: goto L54;
            case 50: goto L53;
            case 51: goto L52;
            case 52: goto L51;
            case 53: goto L50;
            case 54: goto L49;
            case 55: goto L48;
            default: goto L45;
        };
    L45:
        switch(r12) {
            case 116: goto L59;
            case 117: goto L58;
            case 118: goto L57;
            default: goto L46;
        };
    L57:
        r4 = (r4 * 31) + 11;
        r5 = 11;
        goto L61
    L58:
        int r14 = Integer.parseInt(new String(new char[]{next(), next(), next(), next()}), 16);
        r4 = (r4 * 31) + r14;
        r5 = (char) r14;
        goto L61
    L59:
        r13 = r4 * 31;
        r5 = '\t';
        goto L65
    L46:
        this.ch = r12;
        throw new JSONException("unclosed.str.lit");
    L48:
        r4 = (r4 * 31) + r12;
        r5 = 7;
        goto L61
    L49:
        r4 = (r4 * 31) + r12;
        r5 = 6;
        goto L61
    L50:
        r4 = (r4 * 31) + r12;
        r5 = 5;
        goto L61
    L51:
        r4 = (r4 * 31) + r12;
        r5 = 4;
        goto L61
    L52:
        r4 = (r4 * 31) + r12;
        r5 = 3;
        goto L61
    L53:
        r4 = (r4 * 31) + r12;
        r5 = 2;
        goto L61
    L54:
        r4 = (r4 * 31) + r12;
        r5 = 1;
        goto L61
    L55:
        r4 = (r4 * 31) + r12;
        r5 = 0;
        goto L61
    L56:
        r4 = (r4 * 31) + 47;
        r5 = '/';
        goto L61
    L60:
        char r15 = next();
        this.ch = r15;
        char r16 = next();
        this.ch = r16;
        int[] r17 = digits;
        r5 = (char) ((r17[r15] * 16) + r17[r16]);
        r4 = (r4 * 31) + r5;
    L67:
        r4 = (r4 * 31) + 12;
        r5 = '\f';
        goto L61
    L69:
        r4 = (r4 * 31) + 34;
        r5 = '\"';
        goto L61
    L78:
        throw new JSONException("unclosed.str");
    L5:
        this.token = 4;
        if (r3 == true) goto L12;
        int r18 = this.np;
        if (r18 != (-1)) goto L10;
        int r21 = 0;
    L11:
        String r1 = addSymbol(r21, this.sp, r4, r19);
    L13:
        this.sp = 0;
        next();
        return r1;
    L10:
        r21 = r18 + 1;
        goto L11
    L12:
        r1 = r19.addSymbol(this.sbuf, 0, this.sp, r4);
        goto L13
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexer
    public final String scanSymbolUnQuoted(SymbolTable r6) {
        boolean r1 = false;
        if (this.token == 1) goto L5;
    L9:
        boolean[] r0 = IOUtils.firstIdentifierFlags;
        int r3 = this.ch;
        if (r3 < r0.length) goto L12;
    L13:
        r1 = true;
    L14:
        if (r1 == false) goto L41;
        boolean[] r2 = IOUtils.identifierFlags;
        this.np = this.bp;
        this.sp = 1;
    L16:
        char r4 = next();
        if (r4 >= r2.length) goto L39;
        if (r2[r4] == true) goto L39;
        this.ch = charAt(this.bp);
        this.token = 18;
        if (this.sp == 4) goto L23;
    L34:
        if (r6 != null) goto L38;
        return subString(this.np, this.sp);
    L38:
        return addSymbol(this.np, this.sp, r3, r6);
    L23:
        if (r3 != 3392903) goto L34;
        if (charAt(this.np) != 'n') goto L34;
        if (charAt(this.np + 1) != 'u') goto L34;
        if (charAt(this.np + 2) != 'l') goto L34;
        if (charAt(this.np + 3) != 'l') goto L34;
        return null;
    L39:
        r3 = (r3 * 31) + r4;
        this.sp++;
        goto L16
    L41:
        throw new JSONException("illegal identifier : " + this.ch + info());
    L12:
        if (r0[r3] == false) goto L14;
    L5:
        if (this.pos != 0) goto L9;
        if (this.bp != 1) goto L9;
        this.bp = 0;
        goto L9
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexer
    public String scanSymbolWithSeperator(SymbolTable r10, char r11) {
        int r0 = 0;
        this.matchStat = 0;
        char r1 = charAt(this.bp + 0);
        if (r1 != 'n') goto L19;
        if (charAt(this.bp + 1) == 'u') goto L7;
    L16:
        this.matchStat = -1;
        return null;
    L7:
        if (charAt((this.bp + 1) + 1) != 'l') goto L16;
        if (charAt((this.bp + 1) + 2) != 'l') goto L16;
        if (charAt(this.bp + 4) != r11) goto L14;
        int r12 = this.bp + 5;
        this.bp = r12;
        this.ch = charAt(r12);
        this.matchStat = 3;
        return null;
    L14:
        this.matchStat = -1;
        return null;
    L19:
        if (r1 == '\"') goto L22;
        this.matchStat = -1;
        return null;
    L22:
        int r2 = 1;
    L23:
        int r8 = r2 + 1;
        char r3 = charAt(this.bp + r2);
        if (r3 == '\"') goto L25;
        r0 = (r0 * 31) + r3;
        if (r3 == '\\') goto L36;
        r2 = r8;
        goto L23
    L36:
        this.matchStat = -1;
        return null;
    L25:
        int r4 = this.bp;
        int r5 = (r4 + 0) + 1;
        String r13 = addSymbol(r5, ((r4 + r8) - r5) - 1, r0, r10);
        int r6 = r8 + 1;
        char r7 = charAt(this.bp + r8);
    L26:
        if (r7 == r11) goto L27;
        if (isWhitespace(r7) == false) goto L32;
        r7 = charAt(this.bp + r6);
        r6 = r6 + 1;
        goto L26
    L32:
        this.matchStat = -1;
        return r13;
    L27:
        int r14 = this.bp + r6;
        this.bp = r14;
        this.ch = charAt(r14);
        this.matchStat = 3;
        return r13;
    }

    public final void scanTrue() {
        if (this.ch != 't') goto L46;
        next();
        if (this.ch != 'r') goto L44;
        next();
        if (this.ch != 'u') goto L42;
        next();
        if (this.ch != 'e') goto L40;
        next();
        char r0 = this.ch;
        if (r0 != ' ') goto L13;
    L37:
        this.token = 6;
        return;
    L13:
        if (r0 == ',') goto L37;
        if (r0 == '}') goto L37;
        if (r0 == ']') goto L37;
        if (r0 == '\n') goto L37;
        if (r0 == '\r') goto L37;
        if (r0 == '\t') goto L37;
        if (r0 == 26) goto L37;
        if (r0 == '\f') goto L37;
        if (r0 == '\b') goto L37;
        if (r0 == ':') goto L37;
        if (r0 == '/') goto L37;
        throw new JSONException("scan true error");
    L40:
        throw new JSONException("error parse true");
    L42:
        throw new JSONException("error parse true");
    L44:
        throw new JSONException("error parse true");
    L46:
        throw new JSONException("error parse true");
    }

    public final int scanType(String r7) {
        int r0 = 0;
        this.matchStat = 0;
        char[] r1 = typeFieldName;
        if (charArrayCompare(r1) == true) goto L6;
        return -2;
    L6:
        int r2 = this.bp + r1.length;
        int r3 = r7.length();
    L8:
        if (r0 >= r3) goto L13;
        if (r7.charAt(r0) != charAt(r2 + r0)) goto L11;
        r0 = r0 + 1;
        goto L8
    L11:
        return -1;
    L13:
        int r4 = r2 + r3;
        if (charAt(r4) == '\"') goto L16;
        return -1;
    L16:
        int r5 = r4 + 1;
        char r8 = charAt(r5);
        this.ch = r8;
        if (r8 != ',') goto L21;
        int r6 = r5 + 1;
        this.ch = charAt(r6);
        this.bp = r6;
        this.token = 16;
        return 3;
    L21:
        if (r8 != '}') goto L37;
        r5 = r5 + 1;
        char r9 = charAt(r5);
        this.ch = r9;
        if (r9 != ',') goto L27;
        this.token = 16;
    L25:
        r5 = r5 + 1;
        this.ch = charAt(r5);
    L35:
        this.matchStat = 4;
        goto L37
    L27:
        if (r9 != ']') goto L30;
        int r10 = 15;
    L29:
        this.token = r10;
        goto L25
    L30:
        if (r9 != '}') goto L33;
        r10 = 13;
        goto L29
    L33:
        if (r9 != 26) goto L36;
        this.token = 20;
        goto L35
    L36:
        return -1;
    L37:
        this.bp = r5;
        return this.matchStat;
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexer
    public String scanTypeName(SymbolTable r1) {
        return null;
    }

    public UUID scanUUID(char r21) {
        this.matchStat = 0;
        char r2 = charAt(this.bp + 0);
        int r3 = 13;
        char r8 = 4;
        if (r2 != '\"') goto L150;
        int r4 = indexOf('\"', this.bp + 1);
        if (r4 == (-1)) goto L148;
        int r5 = this.bp + 1;
        int r11 = r4 - r5;
        char r13 = 'f';
        char r6 = 'A';
        char r7 = 'a';
        if (r11 != 36) goto L101;
        int r12 = 0;
        long r18 = 0;
    L10:
        if (r12 >= 8) goto L25;
        char r10 = charAt(r5 + r12);
        if (r10 < '0') goto L15;
        if (r10 > '9') goto L15;
        int r14 = r10 - '0';
    L22:
        r18 = (r18 << 4) | ((long) r14);
        r12 = r12 + 1;
        r13 = 'f';
    L15:
        if (r10 < 'a') goto L19;
        if (r10 > r13) goto L19;
        int r15 = r10 - 'a';
    L18:
        r14 = r15 + 10;
    L19:
        if (r10 < 'A') goto L23;
        if (r10 > 'F') goto L23;
        r15 = r10 - 'A';
    L23:
        this.matchStat = -2;
        return null;
    L25:
        int r16 = 9;
    L26:
        if (r16 >= r3) goto L42;
        char r17 = charAt(r5 + r16);
        if (r17 < '0') goto L31;
        if (r17 > '9') goto L31;
        int r19 = r17 - '0';
    L39:
        r18 = (r18 << 4) | ((long) r19);
        r16 = r16 + 1;
        r3 = 13;
        r6 = 'A';
    L31:
        if (r17 >= 'a') goto L33;
    L36:
        if (r17 < r6) goto L40;
        if (r17 > 'F') goto L40;
        int r110 = r17 - 'A';
    L35:
        r19 = r110 + 10;
    L40:
        this.matchStat = -2;
        return null;
    L33:
        if (r17 > 'f') goto L36;
        r110 = r17 - 'a';
        goto L35
    L42:
        int r9 = 14;
        long r111 = r18;
    L44:
        if (r9 >= 18) goto L61;
        char r20 = charAt(r5 + r9);
        if (r20 < '0') goto L49;
        if (r20 > '9') goto L49;
        int r22 = r20 - '0';
    L58:
        r111 = (r111 << 4) | ((long) r22);
        r9 = r9 + 1;
    L49:
        if (r20 < 'a') goto L55;
        if (r20 > 'f') goto L55;
        int r23 = r20 - 'a';
    L53:
        r22 = r23 + 10;
    L55:
        if (r20 < 'A') goto L59;
        if (r20 > 'F') goto L59;
        r23 = r20 - 'A';
    L59:
        this.matchStat = -2;
        return null;
    L61:
        int r24 = 19;
        long r112 = 0;
    L63:
        if (r24 >= 23) goto L80;
        char r25 = charAt(r5 + r24);
        if (r25 < '0') goto L68;
        if (r25 > '9') goto L68;
        int r26 = r25 - '0';
    L77:
        r112 = (r112 << r8) | ((long) r26);
        r24 = r24 + 1;
        r7 = 'a';
        r8 = 4;
    L68:
        if (r25 < r7) goto L74;
        if (r25 > 'f') goto L74;
        int r27 = r25 - 'a';
    L72:
        r26 = r27 + 10;
    L74:
        if (r25 < 'A') goto L78;
        if (r25 > 'F') goto L78;
        r27 = r25 - 'A';
    L78:
        this.matchStat = -2;
        return null;
    L80:
        int r28 = 24;
        long r29 = r112;
    L81:
        if (r28 >= 36) goto L100;
        char r113 = charAt(r5 + r28);
        if (r113 < '0') goto L88;
        if (r113 > '9') goto L88;
        int r114 = r113 - '0';
    L97:
        r29 = (r29 << 4) | ((long) r114);
        r28 = r28 + 1;
    L88:
        if (r113 < 'a') goto L94;
        if (r113 > 'f') goto L94;
        int r115 = r113 - 'a';
    L92:
        r114 = r115 + 10;
    L94:
        if (r113 < 'A') goto L98;
        if (r113 > 'F') goto L98;
        r115 = r113 - 'A';
    L98:
        this.matchStat = -2;
        return null;
    L100:
        UUID r1 = new UUID(r111, r29);
    L144:
        int r30 = this.bp;
        int r116 = 1 + ((r4 - (r30 + 1)) + 1);
        int r31 = r116 + 1;
        char r32 = charAt(r30 + r116);
    L159:
        if (r32 != ',') goto L163;
        int r33 = this.bp + r31;
        this.bp = r33;
        this.ch = charAt(r33);
        this.matchStat = 3;
        return r1;
    L163:
        if (r32 == ']') goto L164;
    L145:
        this.matchStat = -1;
        return null;
    L164:
        int r34 = r31 + 1;
        char r35 = charAt(this.bp + r31);
        if (r35 != ',') goto L171;
        int r36 = 16;
    L167:
        this.token = r36;
    L168:
        int r37 = this.bp + r34;
        this.bp = r37;
        char r38 = charAt(r37);
    L169:
        this.ch = r38;
        this.matchStat = 4;
        return r1;
    L171:
        if (r35 != ']') goto L174;
        this.token = 15;
        goto L168
    L174:
        if (r35 != '}') goto L177;
        r36 = 13;
        goto L167
    L177:
        if (r35 != 26) goto L145;
        this.token = 20;
        this.bp += r34 - 1;
        r38 = 26;
        goto L169
    L101:
        int r39 = 32;
        if (r11 != 32) goto L145;
        int r40 = 0;
        long r41 = 0;
    L105:
        if (r40 >= 16) goto L124;
        char r117 = charAt(r5 + r40);
        if (r117 < '0') goto L112;
        if (r117 > '9') goto L112;
        int r118 = r117 - '0';
    L121:
        r41 = (r41 << 4) | ((long) r118);
        r40 = r40 + 1;
    L112:
        if (r117 < 'a') goto L118;
        if (r117 > 'f') goto L118;
        int r119 = r117 - 'a';
    L116:
        r118 = r119 + 10;
    L118:
        if (r117 < 'A') goto L122;
        if (r117 > 'F') goto L122;
        r119 = r117 - 'A';
    L122:
        this.matchStat = -2;
        return null;
    L124:
        int r120 = 16;
        long r121 = 0;
    L125:
        if (r120 >= r39) goto L143;
        char r42 = charAt(r5 + r120);
        if (r42 < '0') goto L132;
        if (r42 > '9') goto L132;
        int r43 = r42 - '0';
    L140:
        r121 = (r121 << 4) | ((long) r43);
        r120 = r120 + 1;
        r39 = 32;
    L132:
        if (r42 < 'a') goto L137;
        if (r42 > 'f') goto L137;
        r43 = (r42 - 'a') + 10;
    L137:
        if (r42 < 'A') goto L141;
        if (r42 > 'F') goto L141;
        r43 = (r42 - 'A') + 10;
    L141:
        this.matchStat = -2;
        return null;
    L143:
        r1 = new UUID(r41, r121);
        goto L144
    L148:
        throw new JSONException("unclosed str");
    L150:
        if (r2 == 'n') goto L152;
    L181:
        this.matchStat = -1;
        return null;
    L152:
        if (charAt(this.bp + 1) != 'u') goto L181;
        if (charAt(this.bp + 2) != 'l') goto L181;
        if (charAt(this.bp + 3) != 'l') goto L181;
        r31 = 5;
        r32 = charAt(this.bp + 4);
        r1 = null;
        goto L159
    }

    public boolean seekArrayToItem(int r1) {
        throw new UnsupportedOperationException();
    }

    public int seekObjectToField(long r1, boolean r3) {
        throw new UnsupportedOperationException();
    }

    public int seekObjectToField(long[] r1) {
        throw new UnsupportedOperationException();
    }

    public int seekObjectToFieldDeepScan(long r1) {
        throw new UnsupportedOperationException();
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexer
    public void setFeatures(int r1) {
        this.features = r1;
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexer
    public void setLocale(Locale r1) {
        this.locale = r1;
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexer
    public void setTimeZone(TimeZone r1) {
        this.timeZone = r1;
    }

    public void setToken(int r1) {
        this.token = r1;
    }

    public void skipArray() {
        throw new UnsupportedOperationException();
    }

    protected void skipComment() {
        next();
        char r0 = this.ch;
        if (r0 != '/') goto L11;
    L4:
        next();
        char r1 = this.ch;
        if (r1 == '\n') goto L6;
        if (r1 != 26) goto L4;
        return;
    L6:
        next();
        return;
    L11:
        if (r0 != '*') goto L21;
    L12:
        next();
    L13:
        char r2 = this.ch;
        if (r2 == 26) goto L29;
        if (r2 != '*') goto L12;
        next();
        if (this.ch != '/') goto L13;
        next();
        return;
    L29:
        return;
    L21:
        throw new JSONException("invalid comment");
    }

    public void skipObject() {
        throw new UnsupportedOperationException();
    }

    public void skipObject(boolean r1) {
        throw new UnsupportedOperationException();
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexer
    public final void skipWhitespace() {
    L2:
        char r0 = this.ch;
        if (r0 > '/') goto L20;
        if (r0 == ' ') goto L19;
        if (r0 == '\r') goto L19;
        if (r0 == '\n') goto L19;
        if (r0 == '\t') goto L19;
        if (r0 == '\f') goto L19;
        if (r0 == '\b') goto L19;
        if (r0 != '/') goto L33;
        skipComment();
        goto L2
    L33:
        return;
    L19:
        next();
        goto L2
    }

    public final String stringDefaultValue() {
        return this.stringDefaultValue;
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexer
    public abstract String stringVal();

    public abstract String subString(int r1, int r2);

    protected abstract char[] sub_chars(int r1, int r2);

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexer
    public final int token() {
        return this.token;
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexer
    public final String tokenName() {
        return JSONToken.name(this.token);
    }
}
