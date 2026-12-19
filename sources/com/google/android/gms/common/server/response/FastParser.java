package com.google.android.gms.common.server.response;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.server.response.FastJsonResponse;
import com.google.android.gms.common.util.Base64Utils;
import com.google.android.gms.common.util.JsonUtils;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;
import okio.Segment;
import okio.internal._BufferKt;

/* JADX INFO: loaded from: classes2.dex */
@ShowFirstParty
@KeepForSdk
public class FastParser<T extends FastJsonResponse> {
    private static final char[] zaa = null;
    private static final char[] zab = null;
    private static final char[] zac = null;
    private static final char[] zad = null;
    private static final char[] zae = null;
    private static final char[] zaf = null;
    private static final zai zag = null;
    private static final zai zah = null;
    private static final zai zai = null;
    private static final zai zaj = null;
    private static final zai zak = null;
    private static final zai zal = null;
    private static final zai zam = null;
    private static final zai zan = null;
    private final char[] zao;
    private final char[] zap;
    private final char[] zaq;
    private final StringBuilder zar;
    private final StringBuilder zas;
    private final Stack zat;

    @ShowFirstParty
    @KeepForSdk
    public static class ParseException extends Exception {
        public ParseException(@NonNull String r1) {
            super(r1);
        }

        public ParseException(@NonNull String r1, @NonNull Throwable r2) {
            super("Error instantiating inner object", r2);
        }

        public ParseException(@NonNull Throwable r1) {
            super(r1);
        }
    }

    static {
        zaa = new char[]{'u', 'l', 'l'};
        zab = new char[]{'r', 'u', 'e'};
        zac = new char[]{'r', 'u', 'e', '\"'};
        zad = new char[]{'a', 'l', 's', 'e'};
        zae = new char[]{'a', 'l', 's', 'e', '\"'};
        zaf = new char[]{'\n'};
        zag = new zaa();
        zah = new zab();
        zai = new zac();
        zaj = new zad();
        zak = new zae();
        zal = new zaf();
        zam = new zag();
        zan = new zah();
    }

    public FastParser() {
        this.zao = new char[1];
        this.zap = new char[32];
        this.zaq = new char[Segment.SHARE_MINIMUM];
        this.zar = new StringBuilder(32);
        this.zas = new StringBuilder(Segment.SHARE_MINIMUM);
        this.zat = new Stack();
    }

    private static final String zaA(BufferedReader r8, char[] r9, StringBuilder r10, @Nullable char[] r11) throws ParseException, IOException {
        r10.setLength(0);
        r8.mark(r9.length);
        boolean r1 = false;
        boolean r2 = false;
    L3:
        int r3 = r8.read(r9);
        if (r3 == (-1)) goto L32;
        int r4 = 0;
    L6:
        if (r4 >= r3) goto L30;
        char r5 = r9[r4];
        if (Character.isISOControl(r5) == false) goto L19;
        if (r11 == null) goto L17;
        int r6 = 0;
    L11:
        if (r6 > 0) goto L17;
        if (r11[r6] == r5) goto L19;
        r6 = r6 + 1;
    L17:
        throw new ParseException("Unexpected control character while reading string");
    L19:
        if (r5 != '\"') goto L26;
        if (r1 == false) goto L21;
    L28:
        r1 = false;
    L29:
        r4 = r4 + 1;
        goto L6
    L21:
        r10.append(r9, 0, r4);
        r8.reset();
        r8.skip(r4 + 1);
        String r12 = r10.toString();
        if (r2 == true) goto L24;
        return r12;
    L24:
        return JsonUtils.unescapeString(r12);
    L26:
        if (r5 != '\\') goto L28;
        r1 = !r1;
        r2 = true;
        goto L29
    L30:
        r10.append(r9, 0, r3);
        r8.mark(r9.length);
        goto L3
    L32:
        throw new ParseException("Unexpected EOF while parsing string");
    }

    static /* bridge */ /* synthetic */ double zaa(FastParser r0, BufferedReader r1) {
        return r0.zaj(r1);
    }

    static /* bridge */ /* synthetic */ float zab(FastParser r0, BufferedReader r1) {
        return r0.zak(r1);
    }

    static /* bridge */ /* synthetic */ int zac(FastParser r0, BufferedReader r1) {
        return r0.zal(r1);
    }

    static /* bridge */ /* synthetic */ long zad(FastParser r0, BufferedReader r1) {
        return r0.zan(r1);
    }

    static /* bridge */ /* synthetic */ String zae(FastParser r0, BufferedReader r1) {
        return r0.zao(r1);
    }

    static /* bridge */ /* synthetic */ BigDecimal zaf(FastParser r0, BufferedReader r1) {
        return r0.zas(r1);
    }

    static /* bridge */ /* synthetic */ BigInteger zag(FastParser r0, BufferedReader r1) {
        return r0.zat(r1);
    }

    static /* bridge */ /* synthetic */ boolean zah(FastParser r0, BufferedReader r1, boolean r2) {
        return r0.zay(r1, false);
    }

    private final char zai(BufferedReader r4) throws ParseException, IOException {
        if (r4.read(this.zao) != (-1)) goto L5;
        return 0;
    L5:
        if (Character.isWhitespace(this.zao[0]) == false) goto L10;
        if (r4.read(this.zao) != (-1)) goto L5;
        return 0;
    L10:
        return this.zao[0];
    }

    private final double zaj(BufferedReader r4) throws ParseException, IOException {
        int r5 = zam(r4, this.zaq);
        if (r5 != 0) goto L7;
        return 0.0d;
    L7:
        return Double.parseDouble(new String(this.zaq, 0, r5));
    }

    private final float zak(BufferedReader r4) throws ParseException, IOException {
        int r5 = zam(r4, this.zaq);
        if (r5 != 0) goto L7;
        return 0.0f;
    L7:
        return Float.parseFloat(new String(this.zaq, 0, r5));
    }

    private final int zal(BufferedReader r12) throws ParseException, IOException {
        int r13 = zam(r12, this.zaq);
        if (r13 != 0) goto L5;
        return 0;
    L5:
        char[] r1 = this.zaq;
        if (r13 <= 0) goto L45;
        char r2 = r1[0];
        if (r2 != '-') goto L10;
        int r4 = Integer.MIN_VALUE;
    L12:
        if (r2 != '-') goto L14;
        int r3 = 1;
    L16:
        if (r3 >= r13) goto L22;
        int r0 = r3 + 1;
        int r7 = Character.digit(r1[r3], 10);
        if (r7 < 0) goto L21;
        int r8 = -r7;
    L23:
        if (r0 >= r13) goto L37;
        int r9 = r0 + 1;
        int r5 = Character.digit(r1[r0], 10);
        if (r5 < 0) goto L36;
        if (r8 < (-214748364)) goto L34;
        int r10 = r8 * 10;
        if (r10 < (r4 + r5)) goto L32;
        r8 = r10 - r5;
        r0 = r9;
        goto L23
    L32:
        throw new ParseException("Number too large");
    L34:
        throw new ParseException("Number too large");
    L36:
        throw new ParseException("Unexpected non-digit character");
    L37:
        if (r3 == 0) goto L43;
        if (r0 <= 1) goto L41;
        return r8;
    L41:
        throw new ParseException("No digits to parse");
    L43:
        return -r8;
    L21:
        throw new ParseException("Unexpected non-digit character");
    L22:
        r0 = r3;
        r8 = 0;
        goto L23
    L14:
        r3 = 0;
        goto L16
    L10:
        r4 = -2147483647;
        goto L12
    L45:
        throw new ParseException("No number to parse");
    }

    @ResultIgnorabilityUnspecified
    private final int zam(BufferedReader r11, char[] r12) throws ParseException, IOException {
        char r0 = zai(r11);
        if (r0 == 0) goto L54;
        if (r0 == ',') goto L52;
        if (r0 != 'n') goto L10;
        zax(r11, zaa);
        return 0;
    L10:
        r11.mark(Segment.SHARE_MINIMUM);
        if (r0 != '\"') goto L30;
        int r1 = 0;
        boolean r2 = false;
    L13:
        if (r1 >= 1024) goto L46;
        if (r11.read(r12, r1, 1) == (-1)) goto L46;
        char r8 = r12[r1];
        if (Character.isISOControl(r8) == true) goto L29;
        if (r8 != '\"') goto L24;
        if (r2 == false) goto L21;
    L26:
        r2 = false;
    L27:
        r1 = r1 + 1;
        goto L13
    L21:
        r11.reset();
        r11.skip(r1 + 1);
        return r1;
    L24:
        if (r8 != '\\') goto L26;
        r2 = !r2;
        goto L27
    L29:
        throw new ParseException("Unexpected control character while reading string");
    L46:
        if (r1 != 1024) goto L50;
        throw new ParseException("Absurdly long value");
    L50:
        throw new ParseException("Unexpected EOF");
    L30:
        r12[0] = r0;
        r1 = 1;
    L31:
        if (r1 >= 1024) goto L46;
        if (r11.read(r12, r1, 1) == (-1)) goto L46;
        char r5 = r12[r1];
        if (r5 == '}') goto L43;
        if (r5 == ',') goto L43;
        if (Character.isWhitespace(r5) == true) goto L43;
        if (r12[r1] == ']') goto L43;
        r1 = r1 + 1;
    L43:
        r11.reset();
        r11.skip(r1 - 1);
        r12[r1] = 0;
        return r1;
    L52:
        throw new ParseException("Missing value");
    L54:
        throw new ParseException("Unexpected EOF");
    }

    private final long zan(BufferedReader r19) throws ParseException, IOException {
        int r1 = zam(r19, this.zaq);
        if (r1 != 0) goto L5;
        return 0;
    L5:
        char[] r4 = this.zaq;
        if (r1 <= 0) goto L44;
        int r5 = 0;
        char r6 = r4[0];
        if (r6 != '-') goto L10;
        long r8 = Long.MIN_VALUE;
    L12:
        if (r6 != '-') goto L15;
        r5 = 1;
    L15:
        if (r5 >= r1) goto L21;
        int r2 = r5 + 1;
        int r3 = Character.digit(r4[r5], 10);
        if (r3 < 0) goto L20;
        long r11 = -r3;
    L22:
        if (r2 >= r1) goto L36;
        int r7 = r2 + 1;
        int r9 = Character.digit(r4[r2], 10);
        if (r9 < 0) goto L35;
        if (r11 < _BufferKt.OVERFLOW_ZONE) goto L33;
        long r12 = r11 * 10;
        long r13 = r9;
        if (r12 < (r8 + r13)) goto L31;
        r11 = r12 - r13;
        r2 = r7;
        goto L22
    L31:
        throw new ParseException("Number too large");
    L33:
        throw new ParseException("Number too large");
    L35:
        throw new ParseException("Unexpected non-digit character");
    L36:
        if (r5 == 0) goto L42;
        if (r2 <= 1) goto L40;
        return r11;
    L40:
        throw new ParseException("No digits to parse");
    L42:
        return -r11;
    L20:
        throw new ParseException("Unexpected non-digit character");
    L21:
        r11 = 0;
        r2 = r5;
        goto L22
    L10:
        r8 = -9223372036854775807L;
        goto L12
    L44:
        throw new ParseException("No number to parse");
    }

    @Nullable
    private final String zao(BufferedReader r4) throws ParseException, IOException {
        return zap(r4, this.zap, this.zar, null);
    }

    @Nullable
    private final String zap(BufferedReader r3, char[] r4, StringBuilder r5, @Nullable char[] r6) throws ParseException, IOException {
        char r0 = zai(r3);
        if (r0 == '\"') goto L11;
        if (r0 != 'n') goto L9;
        zax(r3, zaa);
        return null;
    L9:
        throw new ParseException("Expected string");
    L11:
        return zaA(r3, r4, r5, r6);
    }

    @Nullable
    @ResultIgnorabilityUnspecified
    private final String zaq(BufferedReader r5) throws ParseException, IOException {
        this.zat.push(2);
        char r0 = zai(r5);
        if (r0 != '\"') goto L5;
        this.zat.push(3);
        String r1 = zaA(r5, this.zap, this.zar, null);
        zaw(3);
        if (zai(r5) != ':') goto L18;
        return r1;
    L18:
        throw new ParseException("Expected key/value separator");
    L5:
        if (r0 != ']') goto L7;
        zaw(2);
        zaw(1);
        zaw(5);
        return null;
    L7:
        if (r0 != '}') goto L11;
        zaw(2);
        return null;
    L11:
        throw new ParseException("Unexpected token: " + r0);
    }

    @Nullable
    private final String zar(BufferedReader r15) throws ParseException, IOException {
        r15.mark(Segment.SHARE_MINIMUM);
        char r0 = zai(r15);
        int r7 = 1;
        if (r0 == '\"') goto L51;
        if (r0 == ',') goto L49;
        if (r0 != '[') goto L8;
        this.zat.push(5);
        r15.mark(32);
        if (zai(r15) != ']') goto L23;
    L22:
        zaw(5);
    L56:
        char r1 = zai(r15);
        if (r1 == ',') goto L63;
        if (r1 != '}') goto L62;
        zaw(2);
        return null;
    L62:
        throw new ParseException("Unexpected token " + r1);
    L63:
        zaw(2);
        return zaq(r15);
    L23:
        r15.reset();
        boolean r2 = false;
    L24:
        boolean r11 = false;
    L25:
        if (r7 <= 0) goto L22;
        char r12 = zai(r15);
        if (r12 == 0) goto L47;
        if (Character.isISOControl(r12) == true) goto L45;
        if (r12 != '\"') goto L34;
        if (r11 == true) goto L33;
        r2 = !r2;
    L33:
        r12 = '\"';
    L34:
        if (r12 != '[') goto L38;
        if (r2 == true) goto L37;
        r7 = r7 + 1;
    L37:
        r12 = '[';
    L38:
        if (r12 != ']') goto L41;
        if (r2 == true) goto L41;
        r7 = r7 - 1;
    L41:
        if (r12 != '\\') goto L24;
        if (r2 == false) goto L24;
        r11 = !r11;
        goto L25
    L45:
        throw new ParseException("Unexpected control character while reading array");
    L47:
        throw new ParseException("Unexpected EOF while parsing array");
    L8:
        if (r0 == '{') goto L10;
        r15.reset();
        zam(r15, this.zaq);
        goto L56
    L10:
        this.zat.push(1);
        r15.mark(32);
        char r3 = zai(r15);
        if (r3 != '}') goto L13;
    L12:
        zaw(1);
        goto L56
    L13:
        if (r3 != '\"') goto L19;
        r15.reset();
        zaq(r15);
    L16:
        if (zar(r15) != null) goto L16;
    L19:
        throw new ParseException("Unexpected token " + r3);
    L49:
        throw new ParseException("Missing value");
    L51:
        if (r15.read(this.zao) == (-1)) goto L78;
        char r4 = this.zao[0];
        boolean r10 = false;
    L53:
        if (r4 != '\"') goto L65;
        if (r10 == false) goto L56;
        r4 = '\"';
        r10 = true;
    L65:
        if (r4 != '\\') goto L67;
        r10 = !r10;
    L69:
        if (r15.read(this.zao) == (-1)) goto L76;
        r4 = this.zao[0];
        if (Character.isISOControl(r4) == false) goto L53;
        throw new ParseException("Unexpected control character while reading string");
    L76:
        throw new ParseException("Unexpected EOF while parsing string");
    L67:
        r10 = false;
        goto L69
    L78:
        throw new ParseException("Unexpected EOF while parsing string");
    }

    @Nullable
    private final BigDecimal zas(BufferedReader r5) throws ParseException, IOException {
        int r6 = zam(r5, this.zaq);
        if (r6 != 0) goto L7;
        return null;
    L7:
        return new BigDecimal(new String(this.zaq, 0, r6));
    }

    @Nullable
    private final BigInteger zat(BufferedReader r5) throws ParseException, IOException {
        int r6 = zam(r5, this.zaq);
        if (r6 != 0) goto L7;
        return null;
    L7:
        return new BigInteger(new String(this.zaq, 0, r6));
    }

    @Nullable
    private final ArrayList zau(BufferedReader r5, zai r6) throws ParseException, IOException {
        char r0 = zai(r5);
        if (r0 != 'n') goto L7;
        zax(r5, zaa);
        return null;
    L7:
        if (r0 != '[') goto L21;
        this.zat.push(5);
        ArrayList r1 = new ArrayList();
    L9:
        r5.mark(Segment.SHARE_MINIMUM);
        char r2 = zai(r5);
        if (r2 == 0) goto L19;
        if (r2 == ',') goto L9;
        if (r2 == ']') goto L16;
        r5.reset();
        r1.add(r6.zaa(this, r5));
        goto L9
    L16:
        zaw(5);
        return r1;
    L19:
        throw new ParseException("Unexpected EOF");
    L21:
        throw new ParseException("Expected start of array");
    }

    @Nullable
    private final ArrayList zav(BufferedReader r10, FastJsonResponse.Field r11) throws ParseException, IOException {
        ArrayList r1 = new ArrayList();
        char r2 = zai(r10);
        if (r2 != ']') goto L5;
        zaw(5);
        return r1;
    L5:
        if (r2 != 'n') goto L7;
        zax(r10, zaa);
        zaw(5);
        return null;
    L7:
        if (r2 != '{') goto L33;
        Stack r3 = this.zat;
    L9:
        r3.push(1);
        FastJsonResponse r4 = r11.zad();     // Catch: IllegalAccessException -> L26 InstantiationException -> L29
        if (zaz(r10, r4) == false) goto L25;
        r1.add(r4);     // Catch: IllegalAccessException -> L26 InstantiationException -> L29
        char r5 = zai(r10);
        if (r5 != ',') goto L15;
        if (zai(r10) != '{') goto L24;
        r3 = this.zat;
        goto L9
    L24:
        throw new ParseException("Expected start of next object in array");
    L15:
        if (r5 != ']') goto L19;
        zaw(5);
        return r1;
    L19:
        throw new ParseException("Unexpected token: " + r5);
    L25:
        return r1;
    L26:
        e = move-exception;
        throw new ParseException("Error instantiating inner object", e);
    L29:
        e = move-exception;
        throw new ParseException("Error instantiating inner object", e);
    L33:
        throw new ParseException("Unexpected token: " + r2);
    }

    private final void zaw(int r5) throws ParseException {
        if (this.zat.isEmpty() == true) goto L10;
        int r0 = ((Integer) this.zat.pop()).intValue();
        if (r0 != r5) goto L8;
        return;
    L8:
        throw new ParseException("Expected state " + r5 + " but had " + r0);
    L10:
        throw new ParseException("Expected state " + r5 + " but had empty stack");
    }

    private final void zax(BufferedReader r7, char[] r8) throws ParseException, IOException {
        int r1 = 0;
    L3:
        int r2 = r8.length;
        if (r1 >= r2) goto L17;
        int r3 = r7.read(this.zap, 0, r2 - r1);
        if (r3 == (-1)) goto L16;
        int r4 = 0;
    L8:
        if (r4 >= r3) goto L14;
        if (r8[r4 + r1] != this.zap[r4]) goto L13;
        r4 = r4 + 1;
        goto L8
    L13:
        throw new ParseException("Unexpected character");
    L14:
        r1 = r1 + r3;
        goto L3
    L16:
        throw new ParseException("Unexpected EOF");
    }

    private final boolean zay(BufferedReader r5, boolean r6) throws ParseException, IOException {
        char r0 = zai(r5);
        if (r0 != '\"') goto L5;
        if (r6 == true) goto L28;
        return zay(r5, true);
    L28:
        throw new ParseException("No boolean value found in string");
    L5:
        if (r0 != 'f') goto L7;
        if (r6 == false) goto L21;
        char[] r7 = zae;
    L22:
        zax(r5, r7);
        return false;
    L21:
        r7 = zad;
        goto L22
    L7:
        if (r0 != 'n') goto L9;
        zax(r5, zaa);
        return false;
    L9:
        if (r0 != 't') goto L16;
        if (r6 == false) goto L12;
        char[] r8 = zac;
    L13:
        zax(r5, r8);
        return true;
    L12:
        r8 = zab;
        goto L13
    L16:
        throw new ParseException("Unexpected token: " + r0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @ResultIgnorabilityUnspecified
    private final boolean zaz(BufferedReader r17, FastJsonResponse r18) throws ParseException, IOException {
        Map<String, FastJsonResponse.Field<?, ?>> r4 = r18.getFieldMappings();
        String r5 = zaq(r17);
        if (r5 != null) goto L5;
        zaw(1);
        return false;
    L5:
        if (r5 == null) goto L112;
        FastJsonResponse.Field<?, ?> r6 = r4.get(r5);
        if (r6 == null) goto L8;
        this.zat.push(4);
        int r10 = r6.zaa;
        switch(r10) {
            case 0: goto L102;
            case 1: goto L98;
            case 2: goto L94;
            case 3: goto L90;
            case 4: goto L86;
            case 5: goto L82;
            case 6: goto L78;
            case 7: goto L74;
            case 8: goto L71;
            case 9: goto L70;
            case 10: goto L38;
            case 11: goto L14;
            default: goto L12;
        };
    L38:
        char r11 = zai(r17);
        if (r11 != 'n') goto L41;
        zax(r17, zaa);
        HashMap r12 = null;
    L58:
        r18.zaB(r6, r12);
    L105:
        zaw(4);
        zaw(2);
        char r7 = zai(r17);
        if (r7 != ',') goto L107;
        r5 = zaq(r17);
        goto L5
    L107:
        if (r7 != '}') goto L110;
        r5 = null;
        goto L5
    L110:
        throw new ParseException("Expected end of object or field separator, but found: " + r7);
    L41:
        if (r11 != '{') goto L69;
        this.zat.push(1);
        r12 = new HashMap();
    L43:
        char r13 = zai(r17);
        if (r13 == 0) goto L67;
        if (r13 != '\"') goto L47;
        String r14 = zaA(r17, this.zap, this.zar, null);
        if (zai(r17) != ':') goto L65;
        if (zai(r17) != '\"') goto L63;
        r12.put(r14, zaA(r17, this.zap, this.zar, null));
        char r8 = zai(r17);
        if (r8 == ',') goto L43;
        if (r8 != '}') goto L60;
    L49:
        zaw(1);
        goto L58
    L60:
        throw new ParseException("Unexpected character while parsing string map: " + r8);
    L63:
        throw new ParseException("Expected String value for key ".concat(String.valueOf(r14)));
    L65:
        throw new ParseException("No map value found for key ".concat(String.valueOf(r14)));
    L47:
        if (r13 == '}') goto L49;
    L67:
        throw new ParseException("Unexpected EOF");
    L69:
        throw new ParseException("Expected start of a map object");
    L70:
        r18.zal(r6, Base64Utils.decodeUrlSafe(zap(r17, this.zaq, this.zas, zaf)));
        goto L105
    L71:
        r18.zal(r6, Base64Utils.decode(zap(r17, this.zaq, this.zas, zaf)));
        goto L105
    L14:
        if (r6.zab == false) goto L23;
        char r15 = zai(r17);
        if (r15 != 'n') goto L18;
        zax(r17, zaa);
        r18.addConcreteTypeArrayInternal(r6, r6.zae, null);
        goto L105
    L18:
        this.zat.push(5);
        if (r15 != '[') goto L22;
        r18.addConcreteTypeArrayInternal(r6, r6.zae, zav(r17, r6));
        goto L105
    L22:
        throw new ParseException("Expected array start");
    L23:
        char r16 = zai(r17);
        if (r16 != 'n') goto L26;
        zax(r17, zaa);
        r18.addConcreteTypeInternal(r6, r6.zae, null);
        goto L105
    L26:
        this.zat.push(1);
        if (r16 != '{') goto L37;
        FastJsonResponse r19 = r6.zad();     // Catch: IllegalAccessException -> L30 InstantiationException -> L33
        zaz(r17, r19);     // Catch: IllegalAccessException -> L30 InstantiationException -> L33
        r18.addConcreteTypeInternal(r6, r6.zae, r19);     // Catch: IllegalAccessException -> L30 InstantiationException -> L33
    L30:
        e = move-exception;
        throw new ParseException("Error instantiating inner object", e);
    L33:
        e = move-exception;
        throw new ParseException("Error instantiating inner object", e);
    L37:
        throw new ParseException("Expected start of object");
    L74:
        if (r6.zab == false) goto L76;
        r18.zaC(r6, zau(r17, zal));
        goto L105
    L76:
        r18.zaA(r6, zao(r17));
        goto L105
    L78:
        if (r6.zab == false) goto L80;
        r18.zaj(r6, zau(r17, zak));
        goto L105
    L80:
        r18.zai(r6, zay(r17, false));
        goto L105
    L82:
        if (r6.zab == false) goto L84;
        r18.zac(r6, zau(r17, zan));
        goto L105
    L84:
        r18.zaa(r6, zas(r17));
        goto L105
    L86:
        if (r6.zab == false) goto L88;
        r18.zao(r6, zau(r17, zaj));
        goto L105
    L88:
        r18.zam(r6, zaj(r17));
        goto L105
    L90:
        if (r6.zab == false) goto L92;
        r18.zas(r6, zau(r17, zai));
        goto L105
    L92:
        r18.zaq(r6, zak(r17));
        goto L105
    L94:
        if (r6.zab == false) goto L96;
        r18.zay(r6, zau(r17, zah));
        goto L105
    L96:
        r18.zax(r6, zan(r17));
        goto L105
    L98:
        if (r6.zab == false) goto L100;
        r18.zag(r6, zau(r17, zam));
        goto L105
    L100:
        r18.zae(r6, zat(r17));
        goto L105
    L102:
        if (r6.zab == false) goto L104;
        r18.zav(r6, zau(r17, zag));
        goto L105
    L104:
        r18.zau(r6, zal(r17));
        goto L105
    L12:
        throw new ParseException("Invalid field type " + r10);
    L8:
        r5 = zar(r17);
        goto L5
    L112:
        zaw(1);
        return true;
    }

    @KeepForSdk
    public void parse(@NonNull InputStream r7, @NonNull T r8) throws ParseException {
        BufferedReader r2 = new BufferedReader(new InputStreamReader(r7), Segment.SHARE_MINIMUM);
        this.zat.push(0);     // Catch: Throwable -> L24 IOException -> L26
        char r9 = zai(r2);     // Catch: Throwable -> L24 IOException -> L26
        if (r9 == 0) goto L23;
        if (r9 != '[') goto L8;
        this.zat.push(5);     // Catch: Throwable -> L24 IOException -> L26
        Map<String, FastJsonResponse.Field<?, ?>> r10 = r8.getFieldMappings();     // Catch: Throwable -> L24 IOException -> L26
        if (r10.size() != 1) goto L21;
        FastJsonResponse.Field<?, ?> r11 = r10.entrySet().iterator().next().getValue();     // Catch: Throwable -> L24 IOException -> L26
        r8.addConcreteTypeArrayInternal(r11, r11.zae, zav(r2, r11));     // Catch: Throwable -> L24 IOException -> L26
    L15:
        zaw(0);     // Catch: Throwable -> L24 IOException -> L26
        r2.close();     // Catch: IOException -> L18
        return;
    L18:
        Log.w("FastParser", "Failed to close reader while parsing.");
        return;
    L21:
        throw new ParseException("Object array response class must have a single Field");     // Catch: Throwable -> L24 IOException -> L26
    L8:
        if (r9 != '{') goto L11;
        this.zat.push(1);     // Catch: Throwable -> L24 IOException -> L26
        zaz(r2, r8);     // Catch: Throwable -> L24 IOException -> L26
        goto L15
    L11:
        throw new ParseException("Unexpected token: " + r9);     // Catch: Throwable -> L24 IOException -> L26
    L23:
        throw new ParseException("No data to parse");     // Catch: Throwable -> L24 IOException -> L26
    L24:
        th = move-exception;
        r2.close();     // Catch: IOException -> L31
    L32:
        throw th;
    L31:
        Log.w("FastParser", "Failed to close reader while parsing.");
    L26:
        e = move-exception;
        throw new ParseException(e);     // Catch: Throwable -> L24
    }
}
