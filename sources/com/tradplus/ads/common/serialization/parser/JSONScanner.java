package com.tradplus.ads.common.serialization.parser;

import com.tradplus.ads.common.serialization.JSON;
import com.tradplus.ads.common.serialization.JSONException;
import com.tradplus.ads.common.serialization.util.ASMUtils;
import com.tradplus.ads.common.serialization.util.IOUtils;
import com.yy.pushsvc.BuildConfig;
import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.SimpleTimeZone;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes4.dex */
public final class JSONScanner extends JSONLexerBase {
    private final int len;
    private final String text;

    public JSONScanner(String r2) {
        this(r2, JSON.DEFAULT_PARSER_FEATURE);
    }

    public JSONScanner(String r1, int r2) {
        super(r2);
        this.text = r1;
        this.len = r1.length();
        this.bp = -1;
        next();
        if (this.ch != 65279) goto L6;
        next();
        return;
    }

    public JSONScanner(char[] r2, int r3) {
        this(r2, r3, JSON.DEFAULT_PARSER_FEATURE);
    }

    public JSONScanner(char[] r3, int r4, int r5) {
        this(new String(r3, 0, r4), r5);
    }

    static boolean charArrayCompare(String r5, int r6, char[] r7) {
        int r0 = r7.length;
        if ((r0 + r6) <= r5.length()) goto L5;
        return false;
    L5:
        int r1 = 0;
    L6:
        if (r1 >= r0) goto L11;
        if (r7[r1] != r5.charAt(r6 + r1)) goto L9;
        r1 = r1 + 1;
        goto L6
    L9:
        return false;
    L11:
        return true;
    }

    static boolean checkDate(char r3, char r4, char r5, char r6, char r7, char r8, int r9, int r10) {
        if (r3 >= '0') goto L5;
    L43:
        return false;
    L5:
        if (r3 > '9') goto L43;
        if (r4 < '0') goto L43;
        if (r4 > '9') goto L43;
        if (r5 < '0') goto L43;
        if (r5 > '9') goto L43;
        if (r6 < '0') goto L43;
        if (r6 > '9') goto L43;
        if (r7 != '0') goto L21;
        if (r8 < '1') goto L20;
        if (r8 > '9') goto L20;
    L26:
        if (r9 != 48) goto L30;
        if (r10 < 49) goto L29;
        if (r10 > 57) goto L29;
        return true;
    L29:
        return false;
    L30:
        if (r9 == 49) goto L38;
        if (r9 == 50) goto L38;
        if (r9 != 51) goto L37;
        if (r10 == 48) goto L44;
        if (r10 != 49) goto L37;
        return true;
    L44:
        return true;
    L37:
        return false;
    L38:
        if (r10 < 48) goto L43;
        if (r10 > 57) goto L43;
        return true;
    L20:
        return false;
    L21:
        if (r7 != '1') goto L43;
        if (r8 == '0') goto L26;
        if (r8 == '1') goto L26;
        if (r8 == '2') goto L26;
        return false;
    }

    private boolean checkTime(char r5, char r6, char r7, char r8, char r9, char r10) {
        if (r5 != '0') goto L8;
        if (r6 < '0') goto L6;
        if (r6 > '9') goto L6;
    L19:
        if (r7 < '0') goto L24;
        if (r7 > '5') goto L24;
        if (r8 < '0') goto L23;
        if (r8 > '9') goto L23;
    L27:
        if (r9 < '0') goto L32;
        if (r9 > '5') goto L32;
        if (r10 < '0') goto L31;
        if (r10 > '9') goto L31;
        return true;
    L31:
        return false;
    L32:
        if (r9 != '6') goto L37;
        if (r10 == '0') goto L38;
        return false;
    L38:
        return true;
    L37:
        return false;
    L23:
        return false;
    L24:
        if (r7 != '6') goto L37;
        if (r8 == '0') goto L27;
        return false;
    L6:
        return false;
    L8:
        if (r5 != '1') goto L13;
        if (r6 < '0') goto L11;
        if (r6 <= '9') goto L19;
    L11:
        return false;
    L13:
        if (r5 != '2') goto L37;
        if (r6 < '0') goto L37;
        if (r6 <= '4') goto L19;
        goto L37
    }

    private boolean scanISO8601DateIfMatch(boolean r34, int r35) {
        if (r35 >= 8) goto L5;
        return false;
    L5:
        char r13 = charAt(this.bp);
        char r15 = charAt(this.bp + 1);
        char r0 = charAt(this.bp + 2);
        int r16 = 3;
        char r7 = charAt(this.bp + 3);
        char r1 = charAt(this.bp + 4);
        char r2 = charAt(this.bp + 5);
        char r3 = charAt(this.bp + 6);
        char r4 = charAt(this.bp + 7);
        if (r34 == true) goto L42;
        if (r35 <= 13) goto L42;
        char r6 = charAt((this.bp + r35) - 1);
        char r14 = charAt((this.bp + r35) - 2);
        if (r13 != '/') goto L42;
        if (r15 != 'D') goto L42;
        if (r0 != 'a') goto L42;
        if (r7 != 't') goto L42;
        if (r1 != 'e') goto L42;
        if (r2 != '(') goto L42;
        if (r6 != '/') goto L42;
        if (r14 != ')') goto L42;
        int r5 = -1;
        int r8 = 6;
    L26:
        if (r8 >= r35) goto L35;
        char r9 = charAt(this.bp + r8);
        if (r9 != '+') goto L30;
        r5 = r8;
    L33:
        r8 = r8 + 1;
        goto L26
    L30:
        if (r9 < '0') goto L35;
        if (r9 <= '9') goto L33;
    L35:
        if (r5 != (-1)) goto L37;
        return false;
    L37:
        int r10 = this.bp;
        int r11 = r10 + 6;
        long r12 = Long.parseLong(subString(r11, (r10 + r5) - r11));
        Calendar r17 = Calendar.getInstance(this.timeZone, this.locale);
        this.calendar = r17;
        r17.setTimeInMillis(r12);
        this.token = 5;
        return true;
    L42:
        if (r35 == 8) goto L321;
        if (r35 == 14) goto L321;
        if (r35 != 16) goto L50;
        char r18 = charAt(this.bp + 10);
        if (r18 == 'T') goto L321;
        if (r18 == ' ') goto L321;
    L50:
        if (r35 != 17) goto L55;
        if (charAt(this.bp + 6) != '-') goto L321;
    L55:
        if (r35 >= 9) goto L58;
        return false;
    L58:
        r4 = charAt(this.bp + 8);
        char r19 = charAt(this.bp + 9);
        if (r1 != '-') goto L64;
        if (r4 != '-') goto L64;
    L68:
        r1 = r2;
        r2 = r3;
        if (r19 != ' ') goto L72;
        r3 = '0';
    L71:
        int r20 = 9;
    L133:
        char r21 = r2;
        char r22 = r15;
        r15 = r4;
        char r23 = r7;
        char r24 = r3;
        char r25 = r0;
        int r32 = r20;
        char r26 = r1;
        char r27 = r13;
        int r110 = r32;
    L135:
        if (checkDate(r27, r22, r25, r23, r26, r21, r24, r15) == true) goto L138;
        return false;
    L138:
        int r111 = 5;
        setCalendar(r27, r22, r25, r23, r26, r21, r24, r15);
        char r28 = charAt(this.bp + r110);
        char r29 = 'T';
        if (r28 == 'T') goto L141;
    L156:
        if (r28 == r29) goto L194;
        if (r28 != ' ') goto L162;
        if (r34 == false) goto L194;
    L162:
        if (r28 != '\"') goto L164;
    L191:
        this.calendar.set(11, 0);
        this.calendar.set(12, 0);
        this.calendar.set(13, 0);
        this.calendar.set(14, 0);
    L192:
        int r30 = this.bp + r110;
        this.bp = r30;
        this.ch = charAt(r30);
    L154:
        this.token = r111;
        return true;
    L164:
        if (r28 == 26) goto L191;
        if (r28 == 26085) goto L191;
        if (r28 == 51068) goto L191;
        if (r28 == '+') goto L177;
        if (r28 == '-') goto L177;
        return false;
    L177:
        if (this.len == (r110 + 6)) goto L179;
        return false;
    L179:
        if (charAt((this.bp + r110) + 3) == ':') goto L181;
        return false;
    L181:
        if (charAt((this.bp + r110) + 4) == '0') goto L183;
        return false;
    L183:
        if (charAt((this.bp + r110) + 5) != '0') goto L405;
        setTime('0', '0', '0', '0', '0', '0');
        this.calendar.set(14, 0);
        setTimeZone(r28, charAt((this.bp + r110) + 1), charAt((this.bp + r110) + 2));
        return true;
    L405:
        return false;
    L194:
        if (r35 >= (r110 + 9)) goto L198;
        return false;
    L198:
        if (charAt((this.bp + r110) + 3) == ':') goto L201;
        return false;
    L201:
        if (charAt((this.bp + r110) + 6) == ':') goto L203;
        return false;
    L203:
        char r31 = charAt((this.bp + r110) + 1);
        char r33 = charAt((this.bp + r110) + 2);
        char r112 = charAt((this.bp + r110) + 4);
        char r113 = charAt((this.bp + r110) + 5);
        char r210 = charAt((this.bp + r110) + 7);
        char r114 = charAt((this.bp + r110) + 8);
        if (checkTime(r31, r33, r112, r113, r210, r114) == true) goto L207;
        return false;
    L207:
        setTime(r31, r33, r112, r113, r210, r114);
        int r36 = -1;
        if (charAt((this.bp + r110) + 9) != '.') goto L234;
        int r37 = r110 + 11;
        if (r35 >= r37) goto L213;
        return false;
    L213:
        char r38 = charAt((this.bp + r110) + 10);
        if (r38 >= '0') goto L216;
        return false;
    L216:
        if (r38 > '9') goto L406;
        int r39 = r38 - '0';
        if (r35 <= r37) goto L224;
        char r40 = charAt((this.bp + r110) + 11);
        if (r40 < '0') goto L224;
        if (r40 > '9') goto L224;
        r39 = (r39 * 10) + (r40 - '0');
        int r41 = 2;
    L225:
        if (r41 != 2) goto L231;
        char r42 = charAt((this.bp + r110) + 12);
        if (r42 < '0') goto L231;
        if (r42 > '9') goto L231;
        int r43 = r42 - '0';
        int r44 = r43 + (r39 * 10);
        r36 = 3;
    L235:
        this.calendar.set(14, r44);
        char r45 = charAt(((this.bp + r110) + 10) + r36);
        if (r45 != ' ') goto L238;
        r36 = r36 + 1;
        r45 = charAt(((this.bp + r110) + 10) + r36);
    L238:
        int r46 = r36;
        char r47 = r45;
        if (r47 != '+') goto L241;
    L252:
        char r48 = charAt((((this.bp + r110) + 10) + r46) + 1);
        if (r48 >= '0') goto L255;
        return false;
    L255:
        if (r48 > '1') goto L409;
        char r49 = charAt((((this.bp + r110) + 10) + r46) + 2);
        if (r49 >= '0') goto L260;
        return false;
    L260:
        if (r49 > '9') goto L408;
        char r50 = charAt((((this.bp + r110) + 10) + r46) + 3);
        char r51 = '3';
        if (r50 != ':') goto L291;
        char r52 = charAt((((this.bp + r110) + 10) + r46) + 4);
        char r53 = charAt((((this.bp + r110) + 10) + r46) + 5);
        if (r52 != '4') goto L284;
        if (r53 != '5') goto L284;
        if (r48 != '1') goto L275;
        if (r49 == '2') goto L289;
        if (r49 != '3') goto L275;
    L289:
        r51 = r52;
        r16 = 6;
    L310:
        setTimeZone(r47, r48, r49, r51, r53);
    L311:
        r110 = ((r110 + 10) + r46) + r16;
        char r54 = charAt(this.bp + r110);
        if (r54 == 26) goto L192;
        if (r54 == '\"') goto L192;
        return false;
    L275:
        if (r48 == '0') goto L277;
        return false;
    L277:
        if (r49 == '5') goto L289;
        if (r49 == '8') goto L289;
        return false;
    L284:
        if (r52 == '0') goto L287;
        if (r52 == '3') goto L287;
        return false;
    L287:
        if (r53 == '0') goto L289;
        return false;
    L291:
        if (r50 != '0') goto L300;
        char r55 = charAt((((this.bp + r110) + 10) + r46) + 4);
        if (r55 == '0') goto L297;
        if (r55 == '3') goto L297;
        return false;
    L297:
        r51 = r55;
    L298:
        r53 = '0';
    L299:
        r16 = 5;
        goto L310
    L300:
        if (r50 != '3') goto L305;
        if (charAt((((this.bp + r110) + 10) + r46) + 4) == '0') goto L298;
    L305:
        if (r50 == '4') goto L307;
    L309:
        r51 = '0';
        r53 = '0';
        goto L310
    L307:
        if (charAt((((this.bp + r110) + 10) + r46) + 4) != '5') goto L309;
        r51 = '4';
        r53 = '5';
        goto L299
    L408:
        return false;
    L409:
        return false;
    L241:
        if (r47 == '-') goto L252;
        if (r47 == 'Z') goto L246;
        r16 = 0;
        goto L311
    L246:
        if (this.calendar.getTimeZone().getRawOffset() == 0) goto L250;
        String[] r56 = TimeZone.getAvailableIDs(0);
        if (r56.length <= 0) goto L250;
        TimeZone r57 = TimeZone.getTimeZone(r56[0]);
        this.calendar.setTimeZone(r57);
    L250:
        r16 = 1;
    L231:
        r44 = r39;
        r36 = r41;
    L224:
        r41 = 1;
        goto L225
    L406:
        return false;
    L234:
        r44 = 0;
        goto L235
    L141:
        if (r35 == 16) goto L143;
    L155:
        r29 = 'T';
        goto L156
    L143:
        if (r110 != 8) goto L155;
        if (charAt(this.bp + 15) != 'Z') goto L155;
        char r58 = charAt((this.bp + r110) + 1);
        char r59 = charAt((this.bp + r110) + 2);
        char r115 = charAt((this.bp + r110) + 3);
        char r116 = charAt((this.bp + r110) + 4);
        char r117 = charAt((this.bp + r110) + 5);
        char r118 = charAt((this.bp + r110) + 6);
        if (checkTime(r58, r59, r115, r116, r117, r118) == true) goto L149;
        return false;
    L149:
        setTime(r58, r59, r115, r116, r117, r118);
        this.calendar.set(14, 0);
        if (this.calendar.getTimeZone().getRawOffset() == 0) goto L154;
        String[] r60 = TimeZone.getAvailableIDs(0);
        if (r60.length <= 0) goto L154;
        TimeZone r61 = TimeZone.getTimeZone(r60[0]);
        this.calendar.setTimeZone(r61);
        goto L154
    L72:
        r4 = r19;
        r3 = r4;
    L73:
        r20 = 10;
    L64:
        if (r1 != '/') goto L75;
        if (r4 == '/') goto L68;
    L75:
        if (r1 != '-') goto L82;
        if (r3 != '-') goto L82;
        if (r4 != ' ') goto L80;
        r1 = '0';
        r3 = '0';
    L79:
        r20 = 8;
        goto L133
    L80:
        r3 = r4;
        r1 = '0';
    L82:
        if (r0 == '.') goto L84;
    L85:
        if (r0 != '-') goto L89;
        if (r2 != '-') goto L89;
    L87:
        r22 = r4;
        r23 = r19;
        r26 = r7;
        r24 = r13;
        r110 = 10;
        r21 = r1;
        r27 = r3;
        r25 = r4;
    L89:
        if (r4 == 'T') goto L79;
        if (r1 == 24180) goto L99;
        if (r1 == 45380) goto L99;
        return false;
    L99:
        if (r4 != 26376) goto L101;
    L120:
        if (r19 == 26085) goto L131;
        if (r19 == 51068) goto L131;
        if (charAt(this.bp + 10) != 26085) goto L126;
    L130:
        r1 = r2;
        r2 = r3;
        r4 = r19;
        r3 = r4;
        r20 = 11;
        goto L133
    L126:
        if (charAt(this.bp + 10) == 51068) goto L130;
        return false;
    L131:
        r1 = r2;
        r2 = r3;
        r4 = r4;
    L132:
        r3 = '0';
        goto L73
    L101:
        if (r4 == 50900) goto L120;
        if (r3 == 26376) goto L111;
        if (r3 == 50900) goto L111;
        return false;
    L111:
        if (r4 == 26085) goto L119;
        if (r4 == 51068) goto L119;
        if (r19 == 26085) goto L118;
        if (r19 == 51068) goto L118;
        return false;
    L118:
        r3 = r4;
        r4 = r4;
        r1 = '0';
    L119:
        r1 = '0';
        goto L132
    L84:
        if (r2 == '.') goto L87;
    L321:
        r111 = 5;
        if (r34 == false) goto L324;
        return false;
    L324:
        char r119 = charAt(this.bp + 8);
        if (r1 != '-') goto L328;
        if (r4 != '-') goto L328;
        boolean r62 = true;
    L329:
        if (r62 == true) goto L331;
    L333:
        boolean r120 = false;
    L334:
        if (r62 == true) goto L336;
    L338:
        boolean r121 = false;
    L339:
        if (r121 == true) goto L347;
        if (r120 == true) goto L347;
        if (r1 != '-') goto L346;
        if (r3 != '-') goto L346;
        char r211 = r2;
        char r212 = r4;
        char r122 = '0';
        char r213 = '0';
    L349:
        if (checkDate(r13, r15, r0, r7, r122, r211, r213, r212) == true) goto L352;
        return false;
    L352:
        setCalendar(r13, r15, r0, r7, r122, r211, r213, r212);
        if (r35 == 8) goto L396;
        char r63 = charAt(this.bp + 9);
        char r64 = charAt(this.bp + 10);
        char r65 = charAt(this.bp + 11);
        char r66 = charAt(this.bp + 12);
        char r67 = charAt(this.bp + 13);
        if (r121 == true) goto L357;
    L361:
        if (r120 == true) goto L363;
    L368:
        char r68 = r63;
        char r69 = r64;
        char r123 = r65;
        char r124 = r66;
        char r125 = r119;
        char r126 = r67;
    L370:
        if (checkTime(r125, r68, r69, r123, r124, r126) == true) goto L374;
        return false;
    L374:
        if (r35 != 17) goto L394;
        if (r121 == true) goto L394;
        char r70 = charAt(this.bp + 14);
        char r71 = charAt(this.bp + 15);
        char r72 = charAt(this.bp + 16);
        if (r70 >= '0') goto L379;
        return false;
    L379:
        if (r70 > '9') goto L412;
        if (r71 < '0') goto L390;
        if (r71 > '9') goto L411;
        if (r72 < '0') goto L388;
        if (r72 > '9') goto L410;
        int r73 = (((r70 - '0') * 100) + ((r71 - '0') * 10)) + (r72 - '0');
    L395:
        int r127 = r126 - '0';
        int r74 = r127 + ((r124 - '0') * 10);
        int r128 = ((r125 - '0') * 10) + (r68 - '0');
        int r75 = r73;
        int r76 = ((r69 - '0') * 10) + (r123 - '0');
    L397:
        this.calendar.set(11, r128);
        this.calendar.set(12, r76);
        this.calendar.set(13, r74);
        this.calendar.set(14, r75);
        goto L154
    L410:
        return false;
    L388:
        return false;
    L411:
        return false;
    L390:
        return false;
    L412:
        return false;
    L394:
        r73 = 0;
        goto L395
    L363:
        if (r64 != ' ') goto L365;
    L366:
        if (r67 != ':') goto L368;
    L367:
        char r77 = charAt(this.bp + 14);
        r123 = charAt(this.bp + 15);
        r69 = r77;
        r125 = r65;
        r68 = r66;
        r124 = '0';
        r126 = '0';
        goto L370
    L365:
        if (r64 != 'T') goto L368;
    L357:
        if (r64 != 'T') goto L361;
        if (r67 != ':') goto L361;
        if (charAt(this.bp + 16) == 'Z') goto L367;
    L396:
        r76 = 0;
        r74 = 0;
        r75 = 0;
        r128 = 0;
    L346:
        r122 = r1;
        r211 = r2;
        r213 = r3;
        r212 = r4;
    L347:
        r212 = charAt(this.bp + 9);
        r122 = r2;
        r211 = r3;
        r213 = r119;
        goto L349
    L336:
        if (r35 != 17) goto L338;
        r121 = true;
        goto L339
    L331:
        if (r35 != 16) goto L333;
        r120 = true;
    L328:
        r62 = false;
        goto L329
    }

    private void setCalendar(char r3, char r4, char r5, char r6, char r7, char r8, char r9, char r10) {
        Calendar r0 = Calendar.getInstance(this.timeZone, this.locale);
        this.calendar = r0;
        r0.set(1, ((((r3 - '0') * 1000) + ((r4 - '0') * 100)) + ((r5 - '0') * 10)) + (r6 - '0'));
        this.calendar.set(2, (((r7 - '0') * 10) + (r8 - '0')) - 1);
        this.calendar.set(5, ((r9 - '0') * 10) + (r10 - '0'));
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexerBase
    public final String addSymbol(int r2, int r3, int r4, SymbolTable r5) {
        return r5.addSymbol(this.text, r2, r3, r4);
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexerBase
    protected final void arrayCopy(int r2, char[] r3, int r4, int r5) {
        this.text.getChars(r2, r5 + r2, r3, r4);
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexerBase, com.tradplus.ads.common.serialization.parser.JSONLexer
    public byte[] bytesValue() {
        int r1 = 0;
        if (this.token != 26) goto L21;
        int r0 = this.np + 1;
        int r2 = this.sp;
        if ((r2 % 2) != 0) goto L19;
        int r3 = r2 / 2;
        byte[] r4 = new byte[r3];
    L7:
        if (r1 >= r3) goto L17;
        int r5 = (r1 * 2) + r0;
        char r6 = this.text.charAt(r5);
        char r7 = this.text.charAt(r5 + 1);
        char r8 = '0';
        if (r6 > '9') goto L11;
        char r9 = '0';
    L12:
        int r10 = r6 - r9;
        if (r7 <= '9') goto L16;
        r8 = '7';
    L16:
        r4[r1] = (byte) ((r10 << 4) | (r7 - r8));
        r1 = r1 + 1;
        goto L7
    L11:
        r9 = '7';
        goto L12
    L17:
        return r4;
    L19:
        throw new JSONException("illegal state. " + r2);
    L21:
        if (this.hasSpecial == true) goto L25;
        return IOUtils.ddb(this.text, this.np + 1, this.sp);
    L25:
        return IOUtils.ddb(new String(this.sbuf, 0, this.sp));
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexerBase
    public final boolean charArrayCompare(char[] r3) {
        return charArrayCompare(this.text, this.bp, r3);
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexerBase
    public final char charAt(int r2) {
        if (r2 < this.len) goto L7;
        return 26;
    L7:
        return this.text.charAt(r2);
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexerBase
    protected final void copyTo(int r3, int r4, char[] r5) {
        this.text.getChars(r3, r4 + r3, r5, 0);
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexerBase, com.tradplus.ads.common.serialization.parser.JSONLexer
    public final BigDecimal decimalValue() {
        char r0 = charAt((this.np + this.sp) - 1);
        int r1 = this.sp;
        if (r0 != 'L') goto L5;
    L12:
        r1 = r1 - 1;
    L14:
        if (r1 > 65535) goto L22;
        int r2 = this.np;
        char[] r3 = this.sbuf;
        if (r1 >= r3.length) goto L19;
        this.text.getChars(r2, r2 + r1, r3, 0);
        return new BigDecimal(this.sbuf, 0, r1, MathContext.UNLIMITED);
    L19:
        char[] r4 = new char[r1];
        this.text.getChars(r2, r2 + r1, r4, 0);
        return new BigDecimal(r4, 0, r1, MathContext.UNLIMITED);
    L22:
        throw new JSONException("decimal overflow");
    L5:
        if (r0 == 'S') goto L12;
        if (r0 == 'B') goto L12;
        if (r0 == 'F') goto L12;
        if (r0 != 'D') goto L14;
        goto L12
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexerBase
    public final int indexOf(char r2, int r3) {
        return this.text.indexOf(r2, r3);
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexerBase, com.tradplus.ads.common.serialization.parser.JSONLexer
    public String info() {
        StringBuilder r0 = new StringBuilder();
        int r3 = 0;
        int r4 = 1;
        int r5 = 1;
    L4:
        if (r3 >= this.bp) goto L9;
        if (this.text.charAt(r3) != '\n') goto L8;
        r4 = r4 + 1;
        r5 = 1;
    L8:
        r3 = r3 + 1;
        r5 = r5 + 1;
        goto L4
    L9:
        r0.append("pos ");
        r0.append(this.bp);
        r0.append(", line ");
        r0.append(r4);
        r0.append(", column ");
        r0.append(r5);
        if (this.text.length() >= 65535) goto L12;
        String r1 = this.text;
    L13:
        r0.append(r1);
        return r0.toString();
    L12:
        r1 = this.text.substring(0, 65535);
        goto L13
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexerBase
    public boolean isEOF() {
        int r0 = this.bp;
        int r1 = this.len;
        if (r0 != r1) goto L5;
        return true;
    L5:
        if (this.ch == 26) goto L7;
    L9:
        return false;
    L7:
        if ((r0 + 1) < r1) goto L9;
        return true;
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexerBase
    public boolean matchField2(char[] r5) {
    L3:
        if (JSONLexerBase.isWhitespace(this.ch) == false) goto L6;
        next();
        goto L3
    L6:
        if (charArrayCompare(r5) == true) goto L9;
        this.matchStat = -2;
        return false;
    L9:
        int r0 = this.bp + r5.length;
        int r3 = r0 + 1;
        char r6 = this.text.charAt(r0);
    L11:
        if (JSONLexerBase.isWhitespace(r6) == false) goto L14;
        r6 = this.text.charAt(r3);
        r3 = r3 + 1;
        goto L11
    L14:
        if (r6 != ':') goto L17;
        this.bp = r3;
        this.ch = charAt(r3);
        return true;
    L17:
        this.matchStat = -2;
        return false;
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexerBase, com.tradplus.ads.common.serialization.parser.JSONLexer
    public final char next() {
        int r0 = this.bp + 1;
        this.bp = r0;
        if (r0 < this.len) goto L5;
        char r1 = 26;
    L6:
        this.ch = r1;
        return r1;
    L5:
        r1 = this.text.charAt(r0);
        goto L6
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexerBase, com.tradplus.ads.common.serialization.parser.JSONLexer
    public final String numberString() {
        char r0 = charAt((this.np + this.sp) - 1);
        int r1 = this.sp;
        if (r0 != 'L') goto L5;
    L12:
        r1 = r1 - 1;
    L14:
        return subString(this.np, r1);
    L5:
        if (r0 == 'S') goto L12;
        if (r0 == 'B') goto L12;
        if (r0 == 'F') goto L12;
        if (r0 != 'D') goto L14;
        goto L12
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexerBase
    public Date scanDate(char r20) {
        boolean r1 = false;
        this.matchStat = 0;
        int r2 = this.bp;
        char r3 = this.ch;
        int r4 = r2 + 1;
        char r5 = charAt(r2);
        if (r5 != '\"') goto L20;
        int r6 = indexOf('\"', r4);
        if (r6 == (-1)) goto L19;
        this.bp = r4;
        if (scanISO8601DateIfMatch(false, r6 - r4) == false) goto L15;
        Date r7 = this.calendar.getTime();
        char r8 = charAt(r6 + 1);
        this.bp = r2;
    L9:
        if (r8 == ',') goto L17;
        if (r8 == ']') goto L17;
        if (JSONLexerBase.isWhitespace(r8) == false) goto L15;
        r6 = r6 + 1;
        r8 = charAt(r6 + 1);
    L17:
        this.bp = r6 + 1;
        this.ch = r8;
    L54:
        if (r8 != ',') goto L58;
        int r9 = this.bp + 1;
        this.bp = r9;
        this.ch = charAt(r9);
        int r10 = 3;
    L56:
        this.matchStat = r10;
        return r7;
    L58:
        int r11 = this.bp + 1;
        this.bp = r11;
        char r12 = charAt(r11);
        if (r12 != ',') goto L62;
        int r13 = 16;
    L61:
        this.token = r13;
        int r14 = this.bp + 1;
        this.bp = r14;
        this.ch = charAt(r14);
    L70:
        r10 = 4;
        goto L56
    L62:
        if (r12 != ']') goto L65;
        r13 = 15;
        goto L61
    L65:
        if (r12 != '}') goto L68;
        r13 = 13;
        goto L61
    L68:
        if (r12 != 26) goto L15;
        this.ch = 26;
        this.token = 20;
    L15:
        this.bp = r2;
        this.ch = r3;
        this.matchStat = -1;
        return null;
    L19:
        throw new JSONException("unclosed str");
    L20:
        char r15 = '9';
        char r16 = '0';
        if (r5 == '-') goto L34;
        if (r5 < '0') goto L26;
        if (r5 <= '9') goto L34;
    L26:
        if (r5 != 'n') goto L15;
        int r17 = r4 + 1;
        if (charAt(r4) != 'u') goto L15;
        int r18 = r17 + 1;
        if (charAt(r17) != 'l') goto L15;
        int r19 = r18 + 1;
        if (charAt(r18) != 'l') goto L15;
        r8 = charAt(r19);
        this.bp = r19;
        r7 = null;
    L34:
        if (r5 != '-') goto L37;
        r5 = charAt(r4);
        r4 = r4 + 1;
        r1 = true;
    L37:
        if (r5 < '0') goto L47;
        if (r5 > '9') goto L47;
        long r21 = r5 - '0';
    L40:
        int r110 = r4 + 1;
        r8 = charAt(r4);
        if (r8 < r16) goto L44;
        if (r8 > r15) goto L44;
        r21 = (r21 * 10) + ((long) (r8 - '0'));
        r4 = r110;
        r15 = '9';
        r16 = '0';
    L44:
        if (r8 == ',') goto L46;
        if (r8 == ']') goto L46;
    L49:
        if (r21 < 0) goto L15;
        if (r1 == false) goto L53;
        r21 = -r21;
    L53:
        r7 = new Date(r21);
    L46:
        this.bp = r110 - 1;
    L47:
        r8 = r5;
        r21 = 0;
        goto L49
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:101:0x0170 -> B:102:0x0172). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x00c4 -> B:52:0x00b4). Please report as a decompilation issue!!! */
    @Override // com.tradplus.ads.common.serialization.parser.JSONLexerBase, com.tradplus.ads.common.serialization.parser.JSONLexer
    public double scanDouble(char r22) {
        this.matchStat = 0;
        int r2 = this.bp;
        int r3 = r2 + 1;
        char r4 = charAt(r2);
        if (r4 != '\"') goto L5;
        boolean r6 = true;
    L6:
        if (r6 == false) goto L9;
        int r5 = r3 + 1;
        char r7 = charAt(r3);
        r3 = r5;
        r4 = r7;
    L9:
        if (r4 != '-') goto L11;
        boolean r8 = true;
    L12:
        if (r8 == false) goto L15;
        int r9 = r3 + 1;
        char r10 = charAt(r3);
        r3 = r9;
        r4 = r10;
    L15:
        if (r4 < '0') goto L79;
        char r14 = '9';
        if (r4 > '9') goto L79;
        long r1 = r4 - '0';
    L19:
        int r15 = r3 + 1;
        char r11 = charAt(r3);
        if (r11 < '0') goto L24;
        if (r11 > '9') goto L24;
        r1 = (r1 * 10) + ((long) (r11 - '0'));
        r3 = r15;
    L24:
        if (r11 != '.') goto L26;
        boolean r12 = true;
    L27:
        if (r12 == false) goto L39;
        int r13 = r15 + 1;
        char r16 = charAt(r15);
        if (r16 < '0') goto L37;
        if (r16 > '9') goto L37;
        r1 = (r1 * 10) + ((long) (r16 - '0'));
        long r17 = 10;
    L32:
        int r18 = r13 + 1;
        r11 = charAt(r13);
        if (r11 < '0') goto L36;
        if (r11 > r14) goto L36;
        r1 = (r1 * 10) + ((long) (r11 - '0'));
        r17 = r17 * 10;
        r13 = r18;
        r14 = '9';
    L36:
        r15 = r18;
    L41:
        if (r11 != 'e') goto L43;
    L46:
        boolean r19 = true;
    L47:
        if (r19 == false) goto L58;
        int r20 = r15 + 1;
        char r110 = charAt(r15);
        if (r110 == '+') goto L53;
        if (r110 == '-') goto L53;
    L52:
        r15 = r20;
        r11 = r110;
    L54:
        if (r11 < '0') goto L58;
        if (r11 > '9') goto L58;
        r20 = r15 + 1;
        r110 = charAt(r15);
    L53:
        int r21 = r20 + 1;
        r11 = charAt(r20);
        r15 = r21;
    L58:
        if (r6 == true) goto L60;
        int r23 = this.bp;
        int r111 = (r15 - r23) - 1;
    L65:
        if (r19 == false) goto L67;
    L71:
        double r24 = Double.parseDouble(subString(r23, r111));
    L73:
        if (r11 != r22) goto L76;
        this.bp = r15;
        this.ch = charAt(r15);
        this.matchStat = 3;
        this.token = 16;
        return r24;
    L76:
        this.matchStat = -1;
        return r24;
    L67:
        if (r111 >= 18) goto L71;
        r24 = r1 / r17;
        if (r8 == false) goto L73;
        r24 = -r24;
        goto L73
    L60:
        if (r11 == '\"') goto L63;
        this.matchStat = -1;
        return 0.0d;
    L63:
        int r25 = r15 + 1;
        char r26 = charAt(r15);
        r23 = this.bp + 1;
        r111 = (r25 - r23) - 2;
        r15 = r25;
        r11 = r26;
        goto L65
    L43:
        if (r11 == 'E') goto L46;
        r19 = false;
    L37:
        this.matchStat = -1;
        return 0.0d;
    L39:
        r17 = 1;
        goto L41
    L26:
        r12 = false;
    L79:
        if (r4 != 'n') goto L105;
        int r27 = r3 + 1;
        if (charAt(r3) != 'u') goto L105;
        int r28 = r27 + 1;
        if (charAt(r27) != 'l') goto L105;
        int r29 = r28 + 1;
        if (charAt(r28) != 'l') goto L105;
        this.matchStat = 5;
        int r30 = r29 + 1;
        char r31 = charAt(r29);
        if (r6 == true) goto L89;
    L91:
        JSONScanner r32 = this;
    L93:
        if (r31 != ',') goto L97;
        r32.bp = r30;
        r32.ch = r32.charAt(r30);
        r32.matchStat = 5;
        r32.token = 16;
        return 0.0d;
    L97:
        if (r31 != ']') goto L101;
        r32.bp = r30;
        r32.ch = r32.charAt(r30);
        r32.matchStat = 5;
        r32.token = 15;
        return 0.0d;
    L101:
        if (JSONLexerBase.isWhitespace(r31) == false) goto L103;
    L102:
        int r33 = r30 + 1;
        char r34 = r32.charAt(r30);
        r30 = r33;
        r31 = r34;
        goto L93
    L103:
        r32.matchStat = -1;
        return 0.0d;
    L89:
        if (r31 != '\"') goto L91;
        r32 = this;
    L105:
        this.matchStat = -1;
        return 0.0d;
    L11:
        r8 = false;
        goto L12
    L5:
        r6 = false;
        goto L6
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexerBase
    public boolean scanFieldBoolean(char[] r11) {
        this.matchStat = 0;
        int r2 = -1;
        if (charArrayCompare(this.text, this.bp, r11) == true) goto L5;
        r2 = -2;
    L87:
        this.matchStat = r2;
        return false;
    L5:
        int r1 = this.bp;
        int r12 = r11.length + r1;
        int r3 = r12 + 1;
        char r13 = charAt(r12);
        if (r13 != '\"') goto L8;
        boolean r6 = true;
    L9:
        if (r6 == false) goto L12;
        int r14 = r3 + 1;
        char r4 = charAt(r3);
        r3 = r14;
        r13 = r4;
    L12:
        if (r13 != 't') goto L27;
        int r15 = r3 + 1;
        if (charAt(r3) != 'r') goto L87;
        int r5 = r15 + 1;
        if (charAt(r15) != 'u') goto L87;
        int r16 = r5 + 1;
        if (charAt(r5) != 'e') goto L87;
        if (r6 == false) goto L50;
        r3 = r16 + 1;
        if (charAt(r16) != '\"') goto L87;
    L51:
        this.bp = r3;
        char r17 = charAt(r3);
        boolean r7 = true;
    L61:
        if (r17 == ',') goto L62;
        if (r17 == '}') goto L65;
        if (JSONLexerBase.isWhitespace(r17) == false) goto L86;
        int r18 = this.bp + 1;
        this.bp = r18;
        r17 = charAt(r18);
        goto L61
    L86:
        this.bp = r1;
        charAt(r1);
    L65:
        int r19 = this.bp + 1;
        this.bp = r19;
        char r110 = charAt(r19);
        if (r110 == ',') goto L67;
        if (r110 == ']') goto L71;
        if (r110 == '}') goto L74;
        if (r110 == 26) goto L77;
        if (JSONLexerBase.isWhitespace(r110) == false) goto L87;
    L77:
        this.token = 20;
    L78:
        this.matchStat = 4;
    L79:
        return r7;
    L74:
        int r111 = 13;
    L72:
        this.token = r111;
    L68:
        int r112 = this.bp + 1;
        this.bp = r112;
        this.ch = charAt(r112);
        goto L78
    L71:
        r111 = 15;
        goto L72
    L67:
        this.token = 16;
        goto L68
    L62:
        int r113 = this.bp + 1;
        this.bp = r113;
        this.ch = charAt(r113);
        this.matchStat = 3;
        this.token = 16;
    L50:
        r3 = r16;
        goto L51
    L27:
        if (r13 != 'f') goto L45;
        int r114 = r3 + 1;
        if (charAt(r3) != 'a') goto L87;
        int r8 = r114 + 1;
        if (charAt(r114) != 'l') goto L87;
        int r115 = r8 + 1;
        if (charAt(r8) != 's') goto L87;
        r3 = r115 + 1;
        if (charAt(r115) != 'e') goto L87;
        if (r6 == false) goto L59;
        int r116 = r3 + 1;
        if (charAt(r3) != '\"') goto L87;
    L58:
        r3 = r116;
    L59:
        this.bp = r3;
        r17 = charAt(r3);
        r7 = false;
        goto L61
    L45:
        if (r13 != '1') goto L53;
        if (r6 == false) goto L51;
        r16 = r3 + 1;
        if (charAt(r3) == '\"') goto L50;
    L53:
        if (r13 != '0') goto L87;
        if (r6 == false) goto L59;
        r116 = r3 + 1;
        if (charAt(r3) == '\"') goto L58;
    L8:
        r6 = false;
        goto L9
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexerBase
    public Date scanFieldDate(char[] r20) {
        boolean r2 = false;
        this.matchStat = 0;
        int r3 = this.bp;
        char r4 = this.ch;
        if (charArrayCompare(this.text, r3, r20) == true) goto L6;
        this.matchStat = -2;
        return null;
    L6:
        int r5 = this.bp + r20.length;
        int r1 = r5 + 1;
        char r6 = charAt(r5);
        if (r6 != '\"') goto L26;
        int r7 = indexOf('\"', r1);
        if (r7 == (-1)) goto L25;
        this.bp = r1;
        if (scanISO8601DateIfMatch(false, r7 - r1) == false) goto L22;
        Date r8 = this.calendar.getTime();
        char r9 = charAt(r7 + 1);
        this.bp = r3;
    L13:
        if (r9 == ',') goto L21;
        if (r9 == '}') goto L21;
        if (JSONLexerBase.isWhitespace(r9) == false) goto L19;
        r7 = r7 + 1;
        r9 = charAt(r7 + 1);
        goto L13
    L19:
        this.matchStat = -1;
        return null;
    L21:
        this.bp = r7 + 1;
        this.ch = r9;
    L55:
        if (r9 != ',') goto L58;
        int r10 = this.bp + 1;
        this.bp = r10;
        this.ch = charAt(r10);
        this.matchStat = 3;
        this.token = 16;
        return r8;
    L58:
        int r11 = this.bp + 1;
        this.bp = r11;
        char r12 = charAt(r11);
        if (r12 != ',') goto L63;
        this.token = 16;
    L61:
        int r13 = this.bp + 1;
        this.bp = r13;
        this.ch = charAt(r13);
    L71:
        this.matchStat = 4;
        return r8;
    L63:
        if (r12 != ']') goto L66;
        int r14 = 15;
    L65:
        this.token = r14;
        goto L61
    L66:
        if (r12 != '}') goto L69;
        r14 = 13;
        goto L65
    L69:
        if (r12 != 26) goto L73;
        this.token = 20;
        goto L71
    L73:
        this.bp = r3;
        this.ch = r4;
        this.matchStat = -1;
        return null;
    L22:
        this.bp = r3;
        this.matchStat = -1;
        return null;
    L25:
        throw new JSONException("unclosed str");
    L26:
        char r15 = '9';
        char r16 = '0';
        if (r6 == '-') goto L33;
        if (r6 < '0') goto L31;
        if (r6 <= '9') goto L33;
    L31:
        this.matchStat = -1;
        return null;
    L33:
        if (r6 != '-') goto L36;
        r6 = charAt(r1);
        r1 = r1 + 1;
        r2 = true;
    L36:
        if (r6 < '0') goto L46;
        if (r6 > '9') goto L46;
        long r17 = r6 - '0';
    L39:
        int r18 = r1 + 1;
        char r19 = charAt(r1);
        if (r19 < r16) goto L43;
        if (r19 > r15) goto L43;
        r17 = (r17 * 10) + ((long) (r19 - '0'));
        r1 = r18;
        r15 = '9';
        r16 = '0';
    L43:
        if (r19 == ',') goto L45;
        if (r19 == '}') goto L45;
    L48:
        if (r17 >= 0) goto L51;
        this.matchStat = -1;
        return null;
    L51:
        if (r2 == false) goto L53;
        r17 = -r17;
    L53:
        r9 = r19;
        r8 = new Date(r17);
    L45:
        this.bp = r18 - 1;
    L46:
        r19 = r6;
        r17 = 0;
        goto L48
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x0086 -> B:50:0x0088). Please report as a decompilation issue!!! */
    @Override // com.tradplus.ads.common.serialization.parser.JSONLexerBase
    public int scanFieldInt(char[] r15) {
        this.matchStat = 0;
        int r1 = this.bp;
        char r2 = this.ch;
        if (charArrayCompare(this.text, r1, r15) == true) goto L6;
        this.matchStat = -2;
        return 0;
    L6:
        int r3 = this.bp + r15.length;
        int r16 = r3 + 1;
        char r4 = charAt(r3);
        if (r4 != '\"') goto L9;
        boolean r6 = true;
    L10:
        if (r6 == false) goto L13;
        r4 = charAt(r16);
        r16 = r16 + 1;
    L13:
        if (r4 != '-') goto L15;
        boolean r7 = true;
    L16:
        if (r7 == false) goto L19;
        r4 = charAt(r16);
        r16 = r16 + 1;
    L19:
        if (r4 >= '0') goto L21;
    L82:
        this.matchStat = -1;
        return 0;
    L21:
        if (r4 > '9') goto L82;
        int r5 = r4 - '0';
    L23:
        int r11 = r16 + 1;
        char r17 = charAt(r16);
        if (r17 < '0') goto L32;
        if (r17 > '9') goto L32;
        int r12 = r5 * 10;
        if (r12 < r5) goto L28;
        r5 = r12 + (r17 - '0');
        r16 = r11;
        goto L23
    L28:
        this.matchStat = -1;
        return 0;
    L32:
        if (r17 != '.') goto L35;
        this.matchStat = -1;
        return 0;
    L35:
        if (r5 >= 0) goto L38;
        this.matchStat = -1;
        return 0;
    L38:
        if (r6 == false) goto L43;
        if (r17 == '\"') goto L42;
        this.matchStat = -1;
        return 0;
    L42:
        JSONScanner r8 = this;
    L50:
        char r9 = r8.charAt(r11);
        r11 = r11 + 1;
        r17 = r9;
    L45:
        if (r17 == ',') goto L53;
        if (r17 == '}') goto L53;
        if (JSONLexerBase.isWhitespace(r17) == true) goto L50;
        r8.matchStat = -1;
        return 0;
    L53:
        int r13 = r11 - 1;
        r8.bp = r13;
        if (r17 != ',') goto L59;
        int r14 = r13 + 1;
        r8.bp = r14;
        r8.ch = r8.charAt(r14);
        r8.matchStat = 3;
        r8.token = 16;
        if (r7 == true) goto L58;
        return r5;
    L58:
        return -r5;
    L59:
        if (r17 != '}') goto L79;
        int r18 = r13 + 1;
        r8.bp = r18;
        char r19 = r8.charAt(r18);
    L61:
        if (r19 == ',') goto L62;
        if (r19 == ']') goto L66;
        if (r19 == '}') goto L69;
        if (r19 == 26) goto L72;
        if (JSONLexerBase.isWhitespace(r19) == false) goto L77;
        int r110 = r8.bp + 1;
        r8.bp = r110;
        r19 = r8.charAt(r110);
        goto L61
    L77:
        r8.bp = r1;
        r8.ch = r2;
        r8.matchStat = -1;
        return 0;
    L72:
        r8.token = 20;
    L73:
        r8.matchStat = 4;
        goto L79
    L69:
        int r111 = 13;
    L67:
        r8.token = r111;
    L63:
        int r112 = r8.bp + 1;
        r8.bp = r112;
        r8.ch = r8.charAt(r112);
        goto L73
    L66:
        r111 = 15;
        goto L67
    L62:
        r8.token = 16;
    L79:
        if (r7 == true) goto L81;
        return r5;
    L81:
        return -r5;
    L43:
        r8 = this;
        goto L45
    L15:
        r7 = false;
        goto L16
    L9:
        r6 = false;
        goto L10
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexerBase
    public long scanFieldLong(char[] r21) {
        this.matchStat = 0;
        int r3 = this.bp;
        char r4 = this.ch;
        if (charArrayCompare(this.text, r3, r21) == true) goto L6;
        this.matchStat = -2;
        return 0;
    L6:
        int r5 = this.bp + r21.length;
        int r1 = r5 + 1;
        char r6 = charAt(r5);
        if (r6 != '\"') goto L9;
        boolean r10 = true;
    L10:
        if (r10 == false) goto L13;
        r6 = charAt(r1);
        r1 = r1 + 1;
    L13:
        if (r6 != '-') goto L15;
        boolean r11 = true;
        r6 = charAt(r1);
        r1 = r1 + 1;
    L17:
        if (r6 < '0') goto L84;
        char r14 = '9';
        if (r6 > '9') goto L84;
        long r2 = r6 - '0';
    L21:
        int r7 = r1 + 1;
        char r8 = charAt(r1);
        if (r8 < '0') goto L26;
        if (r8 > r14) goto L26;
        r2 = (r2 * 10) + ((long) (r8 - '0'));
        r1 = r7;
        r14 = '9';
    L26:
        if (r8 != '.') goto L29;
        this.matchStat = -1;
        return 0;
    L29:
        if (r10 == false) goto L35;
        if (r8 == '\"') goto L33;
        this.matchStat = -1;
        return 0;
    L33:
        int r9 = r7 + 1;
        char r12 = charAt(r7);
        r7 = r9;
        r8 = r12;
    L35:
        if (r8 == ',') goto L37;
        if (r8 == '}') goto L37;
    L39:
        if (r2 < 0) goto L41;
    L45:
        boolean r17 = true;
    L47:
        if (r17 == true) goto L51;
        this.bp = r3;
        this.ch = r4;
        this.matchStat = -1;
        return 0;
    L51:
        if (r8 == ',') goto L52;
        if (r8 == '}') goto L57;
        if (JSONLexerBase.isWhitespace(r8) == false) goto L82;
        this.bp = r7;
        int r13 = r7 + 1;
        char r15 = charAt(r7);
        r7 = r13;
        r8 = r15;
        goto L51
    L82:
        this.matchStat = -1;
        return 0;
    L57:
        int r16 = this.bp + 1;
        this.bp = r16;
        char r18 = charAt(r16);
        if (r18 == ',') goto L59;
        if (r18 == ']') goto L63;
        if (r18 == '}') goto L66;
        if (r18 == 26) goto L69;
        if (JSONLexerBase.isWhitespace(r18) == true) goto L57;
        this.bp = r3;
        this.ch = r4;
        this.matchStat = -1;
        return 0;
    L69:
        this.token = 20;
    L70:
        this.matchStat = 4;
        if (r11 == true) goto L73;
        return r2;
    L73:
        return -r2;
    L66:
        int r19 = 13;
    L64:
        this.token = r19;
    L60:
        int r20 = this.bp + 1;
        this.bp = r20;
        this.ch = charAt(r20);
        goto L70
    L63:
        r19 = 15;
        goto L64
    L59:
        this.token = 16;
        goto L60
    L52:
        int r22 = this.bp + 1;
        this.bp = r22;
        this.ch = charAt(r22);
        this.matchStat = 3;
        this.token = 16;
        if (r11 == true) goto L55;
        return r2;
    L55:
        return -r2;
    L41:
        if (r2 != Long.MIN_VALUE) goto L44;
        if (r11 == true) goto L45;
    L44:
        r17 = false;
    L37:
        this.bp = r7 - 1;
    L84:
        this.bp = r3;
        this.ch = r4;
        this.matchStat = -1;
        return 0;
    L15:
        r11 = false;
        goto L17
    L9:
        r10 = false;
        goto L10
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexerBase
    public String scanFieldString(char[] r13) {
        this.matchStat = 0;
        int r1 = this.bp;
        char r2 = this.ch;
    L4:
        if (charArrayCompare(this.text, this.bp, r13) == true) goto L13;
        if (JSONLexerBase.isWhitespace(this.ch) == false) goto L10;
    L7:
        next();
        if (JSONLexerBase.isWhitespace(this.ch) == false) goto L4;
    L10:
        this.matchStat = -2;
    L12:
        return stringDefaultValue();
    L13:
        int r3 = this.bp + r13.length;
        int r4 = r3 + 1;
        char r5 = charAt(r3);
        int r7 = 0;
        if (r5 != '\"') goto L16;
    L20:
        int r6 = indexOf('\"', r4);
        if (r6 == (-1)) goto L63;
        String r8 = subString(r4, r6 - r4);
        if (r8.indexOf(92) == (-1)) goto L34;
    L24:
        int r9 = r6 - 1;
        int r10 = 0;
    L25:
        if (r9 < 0) goto L30;
        if (charAt(r9) != '\\') goto L30;
        r10 = r10 + 1;
        r9 = r9 - 1;
    L30:
        if ((r10 % 2) == 0) goto L31;
        r6 = indexOf('\"', r6 + 1);
        goto L24
    L31:
        int r0 = this.bp;
        int r11 = r6 - (((r13.length + r0) + 1) + r7);
        r8 = JSONLexerBase.readString(sub_chars(((r0 + r13.length) + 1) + r7, r11), r11);
    L34:
        if ((this.features & Feature.TrimStringFieldValue.mask) == 0) goto L36;
        r8 = r8.trim();
    L36:
        char r14 = charAt(r6 + 1);
        if (r14 == ',') goto L43;
        if (r14 == '}') goto L43;
        if (JSONLexerBase.isWhitespace(r14) == false) goto L19;
        r6 = r6 + 1;
    L19:
        this.matchStat = -1;
    L43:
        int r12 = r6 + 1;
        this.bp = r12;
        this.ch = r14;
        int r15 = r12 + 1;
        this.bp = r15;
        if (r14 != ',') goto L48;
        this.ch = charAt(r15);
        int r16 = 3;
    L46:
        this.matchStat = r16;
        return r8;
    L48:
        char r17 = charAt(r15);
        if (r17 != ',') goto L53;
        int r18 = 16;
    L51:
        this.token = r18;
        int r19 = this.bp + 1;
        this.bp = r19;
        this.ch = charAt(r19);
    L60:
        r16 = 4;
        goto L46
    L53:
        if (r17 != ']') goto L55;
        r18 = 15;
        goto L51
    L55:
        if (r17 != '}') goto L58;
        r18 = 13;
        goto L51
    L58:
        if (r17 != 26) goto L61;
        this.token = 20;
        goto L60
    L61:
        this.bp = r1;
        this.ch = r2;
        goto L19
    L63:
        throw new JSONException("unclosed str");
    L16:
        if (JSONLexerBase.isWhitespace(r5) == false) goto L18;
        r7 = r7 + 1;
        int r20 = r4 + 1;
        char r21 = charAt(r4);
        r4 = r20;
        r5 = r21;
        goto L16
    L18:
        if (r5 == '\"') goto L20;
        goto L19
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexerBase
    public Collection<String> scanFieldStringArray(char[] r18, Class<?> r19) {
        this.matchStat = 0;
    L3:
        char r3 = this.ch;
        if (r3 != '\n') goto L6;
    L88:
        int r2 = this.bp + 1;
        this.bp = r2;
        if (r2 < this.len) goto L91;
        char r5 = 26;
    L92:
        this.ch = r5;
        goto L3
    L91:
        r5 = this.text.charAt(r2);
        goto L92
    L6:
        if (r3 == ' ') goto L88;
        if (charArrayCompare(this.text, this.bp, r18) == true) goto L12;
        this.matchStat = -2;
        return null;
    L12:
        Collection<String> r4 = newCollectionByType(r19);
        int r7 = this.bp;
        char r8 = this.ch;
        int r1 = r18.length + r7;
        int r9 = r1 + 1;
        int r15 = -1;
        if (charAt(r1) != '[') goto L55;
        int r6 = r9 + 1;
        char r10 = charAt(r9);
    L16:
        if (r10 != '\"') goto L34;
        int r11 = indexOf('\"', r6);
        if (r11 == r15) goto L32;
        String r12 = subString(r6, r11 - r6);
        if (r12.indexOf(92) == r15) goto L30;
    L21:
        int r13 = r11 - 1;
        int r14 = 0;
    L22:
        if (r13 < 0) goto L27;
        if (charAt(r13) != '\\') goto L27;
        r14 = r14 + 1;
        r13 = r13 - 1;
    L27:
        if ((r14 % 2) == 0) goto L28;
        r11 = indexOf('\"', r11 + 1);
        goto L21
    L28:
        int r16 = r11 - r6;
        r12 = JSONLexerBase.readString(sub_chars(r6, r16), r16);
    L30:
        int r17 = r11 + 1;
        int r20 = r17 + 1;
        char r21 = charAt(r17);
        r4.add(r12);
    L38:
        if (r21 != ',') goto L40;
        r10 = charAt(r20);
        r6 = r20 + 1;
        r15 = -1;
        goto L16
    L40:
        if (r21 != ']') goto L45;
        int r22 = r20 + 1;
        char r23 = charAt(r20);
    L43:
        if (JSONLexerBase.isWhitespace(r23) == false) goto L51;
        int r24 = r22 + 1;
        char r25 = charAt(r22);
        r22 = r24;
        r23 = r25;
    L51:
        Collection<String> r26 = r4;
        char r27 = r23;
        int r28 = 3;
    L57:
        this.bp = r22;
        if (r27 != ',') goto L63;
        this.ch = charAt(r22);
    L60:
        this.matchStat = r28;
        return r26;
    L63:
        if (r27 != '}') goto L84;
        char r29 = charAt(r22);
    L65:
        if (r29 == ',') goto L66;
        if (r29 == ']') goto L69;
        if (r29 == '}') goto L71;
        if (r29 == 26) goto L74;
        boolean r30 = false;
    L78:
        if (JSONLexerBase.isWhitespace(r29) == false) goto L80;
        int r31 = r22 + 1;
        char r32 = charAt(r22);
        this.bp = r31;
        r30 = true;
        r29 = r32;
        r22 = r31;
        goto L78
    L80:
        if (r30 == true) goto L65;
        this.matchStat = -1;
        return null;
    L74:
        this.token = 20;
        this.ch = r29;
    L75:
        r28 = 4;
        goto L60
    L71:
        int r33 = 13;
    L67:
        this.token = r33;
        int r34 = this.bp + 1;
        this.bp = r34;
        this.ch = charAt(r34);
        goto L75
    L69:
        r33 = 15;
        goto L67
    L66:
        r33 = 16;
        goto L67
    L84:
        this.ch = r8;
        this.bp = r7;
        this.matchStat = -1;
        return null;
    L45:
        this.matchStat = -1;
        return null;
    L32:
        throw new JSONException("unclosed str");
    L34:
        if (r10 != 'n') goto L47;
        if (this.text.startsWith("ull", r6) == false) goto L47;
        int r35 = r6 + 3;
        r21 = charAt(r35);
        r4.add(null);
        r20 = r35 + 1;
    L47:
        if (r10 == ']') goto L49;
    L52:
        this.matchStat = -1;
        return null;
    L49:
        if (r4.size() != 0) goto L52;
        r22 = r6 + 1;
        r23 = charAt(r6);
        goto L51
    L55:
        if (this.text.startsWith("ull", r9) == false) goto L86;
        r28 = 3;
        int r36 = r9 + 3;
        r22 = r36 + 1;
        r27 = charAt(r36);
        r26 = null;
        goto L57
    L86:
        this.matchStat = -1;
        return null;
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexerBase
    public String[] scanFieldStringArray(char[] r9, int r10, SymbolTable r11) {
        int r0 = this.bp;
        char r1 = this.ch;
    L4:
        if (JSONLexerBase.isWhitespace(this.ch) == false) goto L7;
        next();
        goto L4
    L7:
        if (r9 == null) goto L23;
        this.matchStat = 0;
        if (charArrayCompare(r9) == true) goto L12;
        this.matchStat = -2;
        return null;
    L12:
        int r5 = this.bp + r9.length;
        int r6 = r5 + 1;
        char r12 = this.text.charAt(r5);
    L14:
        if (JSONLexerBase.isWhitespace(r12) == false) goto L17;
        r12 = this.text.charAt(r6);
        r6 = r6 + 1;
        goto L14
    L17:
        if (r12 != ':') goto L21;
    L18:
        int r7 = r6 + 1;
        char r13 = this.text.charAt(r6);
        if (JSONLexerBase.isWhitespace(r13) == false) goto L25;
        r6 = r7;
    L25:
        if (r13 != '[') goto L61;
        this.bp = r7;
        this.ch = this.text.charAt(r7);
        if (r10 < 0) goto L29;
        String[] r14 = new String[r10];
    L30:
        int r15 = 0;
    L32:
        if (JSONLexerBase.isWhitespace(this.ch) == true) goto L33;
        if (this.ch != '\"') goto L36;
        String r8 = scanSymbol(r11, '\"');
        if (r15 != r14.length) goto L41;
        String[] r16 = new String[(r14.length + (r14.length >> 1)) + 1];
        System.arraycopy(r14, 0, r16, 0, r14.length);
        r14 = r16;
    L41:
        int r17 = r15 + 1;
        r14[r15] = r8;
    L43:
        if (JSONLexerBase.isWhitespace(this.ch) == false) goto L46;
        next();
        goto L43
    L46:
        if (this.ch != ',') goto L49;
        next();
        r15 = r17;
        goto L32
    L49:
        if (r14.length == r17) goto L52;
        String[] r18 = new String[r17];
        System.arraycopy(r14, 0, r18, 0, r17);
        r14 = r18;
    L52:
        if (JSONLexerBase.isWhitespace(this.ch) == false) goto L55;
        next();
        goto L52
    L55:
        if (this.ch != ']') goto L58;
        next();
        return r14;
    L58:
        this.bp = r0;
        this.ch = r1;
        this.matchStat = -1;
        return null;
    L36:
        this.bp = r0;
        this.ch = r1;
        this.matchStat = -1;
        return null;
    L33:
        next();
        goto L32
    L29:
        r14 = new String[4];
        goto L30
    L61:
        if (r13 == 'n') goto L63;
    L66:
        this.matchStat = -1;
        return null;
    L63:
        if (this.text.startsWith("ull", this.bp + 1) == false) goto L66;
        int r19 = this.bp + 4;
        this.bp = r19;
        this.ch = this.text.charAt(r19);
        return null;
    L21:
        this.matchStat = -1;
        return null;
    L23:
        r7 = this.bp + 1;
        r13 = this.ch;
        goto L25
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexerBase
    public long scanFieldSymbol(char[] r11) {
        this.matchStat = 0;
    L4:
        if (charArrayCompare(this.text, this.bp, r11) == true) goto L12;
        if (JSONLexerBase.isWhitespace(this.ch) == false) goto L10;
    L7:
        next();
        if (JSONLexerBase.isWhitespace(this.ch) == false) goto L4;
    L10:
        this.matchStat = -2;
        return 0;
    L12:
        int r0 = this.bp + r11.length;
        int r12 = r0 + 1;
        char r1 = charAt(r0);
        if (r1 != '\"') goto L15;
    L20:
        long r5 = -3750763034362895579L;
    L21:
        int r2 = r12 + 1;
        char r13 = charAt(r12);
        if (r13 == '\"') goto L23;
        if (r2 > this.len) goto L53;
        r5 = (r5 ^ ((long) r13)) * 1099511628211L;
        r12 = r2;
        goto L21
    L53:
        this.matchStat = -1;
        return 0;
    L23:
        this.bp = r2;
        char r14 = charAt(r2);
        this.ch = r14;
    L25:
        if (r14 == ',') goto L26;
        if (r14 == '}') goto L31;
        if (JSONLexerBase.isWhitespace(r14) == false) goto L49;
        int r15 = this.bp + 1;
        this.bp = r15;
        r14 = charAt(r15);
        goto L25
    L49:
        this.matchStat = -1;
        return 0;
    L31:
        next();
        skipWhitespace();
        char r16 = getCurrent();
        if (r16 != ',') goto L36;
        int r17 = 16;
    L34:
        this.token = r17;
        int r18 = this.bp + 1;
        this.bp = r18;
        this.ch = charAt(r18);
    L43:
        int r19 = 4;
    L27:
        this.matchStat = r19;
        return r5;
    L36:
        if (r16 != ']') goto L38;
        r17 = 15;
        goto L34
    L38:
        if (r16 != '}') goto L41;
        r17 = 13;
        goto L34
    L41:
        if (r16 != 26) goto L44;
        this.token = 20;
        goto L43
    L44:
        this.matchStat = -1;
        return 0;
    L26:
        int r110 = this.bp + 1;
        this.bp = r110;
        this.ch = charAt(r110);
        r19 = 3;
    L15:
        if (JSONLexerBase.isWhitespace(r1) == false) goto L17;
        int r3 = r12 + 1;
        r1 = charAt(r12);
        r12 = r3;
        goto L15
    L17:
        if (r1 == '\"') goto L20;
        this.matchStat = -1;
        return 0;
    }

    public boolean scanISO8601DateIfMatch() {
        return scanISO8601DateIfMatch(true);
    }

    public boolean scanISO8601DateIfMatch(boolean r3) {
        return scanISO8601DateIfMatch(r3, this.len - this.bp);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:78:0x0119 -> B:79:0x011b). Please report as a decompilation issue!!! */
    @Override // com.tradplus.ads.common.serialization.parser.JSONLexerBase, com.tradplus.ads.common.serialization.parser.JSONLexer
    public final int scanInt(char r17) {
        this.matchStat = 0;
        int r2 = this.bp;
        int r3 = r2 + 1;
        char r4 = charAt(r2);
    L4:
        if (JSONLexerBase.isWhitespace(r4) == false) goto L7;
        r4 = charAt(r3);
        r3 = r3 + 1;
        goto L4
    L7:
        if (r4 != '\"') goto L9;
        boolean r7 = true;
    L10:
        if (r7 == false) goto L13;
        r4 = charAt(r3);
        r3 = r3 + 1;
    L13:
        if (r4 != '-') goto L15;
        boolean r8 = true;
    L16:
        if (r8 == false) goto L19;
        r4 = charAt(r3);
        r3 = r3 + 1;
    L19:
        if (r4 < '0') goto L57;
        if (r4 > '9') goto L57;
        int r5 = r4 - '0';
    L23:
        int r13 = r3 + 1;
        char r6 = charAt(r3);
        if (r6 < '0') goto L32;
        if (r6 > '9') goto L32;
        int r14 = r5 * 10;
        if (r14 < r5) goto L30;
        r5 = r14 + (r6 - '0');
        r3 = r13;
        goto L23
    L30:
        throw new JSONException("parseInt error : " + subString(r2, r13 - 1));
    L32:
        if (r6 != '.') goto L35;
        this.matchStat = -1;
        return 0;
    L35:
        if (r7 == false) goto L40;
        if (r6 == '\"') goto L39;
        this.matchStat = -1;
        return 0;
    L39:
        r6 = charAt(r13);
        r13 = r13 + 1;
    L40:
        if (r5 >= 0) goto L44;
        this.matchStat = -1;
        return 0;
    L44:
        if (r6 == r17) goto L45;
        if (JSONLexerBase.isWhitespace(r6) == false) goto L52;
        r6 = charAt(r13);
        r13 = r13 + 1;
        goto L44
    L52:
        this.matchStat = -1;
        if (r8 == true) goto L55;
        return r5;
    L55:
        return -r5;
    L45:
        this.bp = r13;
        this.ch = charAt(r13);
        this.matchStat = 3;
        this.token = 16;
        if (r8 == true) goto L48;
        return r5;
    L48:
        return -r5;
    L57:
        if (r4 != 'n') goto L82;
        int r9 = r3 + 1;
        if (charAt(r3) != 'u') goto L82;
        int r10 = r9 + 1;
        if (charAt(r9) != 'l') goto L82;
        int r11 = r10 + 1;
        if (charAt(r10) != 'l') goto L82;
        this.matchStat = 5;
        int r12 = r11 + 1;
        char r15 = charAt(r11);
        if (r7 == false) goto L68;
        if (r15 != '\"') goto L68;
        JSONScanner r16 = this;
    L79:
        int r18 = r12 + 1;
        char r19 = r16.charAt(r12);
        r12 = r18;
        r15 = r19;
    L70:
        if (r15 != ',') goto L74;
        r16.bp = r12;
        r16.ch = r16.charAt(r12);
        r16.matchStat = 5;
        r16.token = 16;
        return 0;
    L74:
        if (r15 != ']') goto L78;
        r16.bp = r12;
        r16.ch = r16.charAt(r12);
        r16.matchStat = 5;
        r16.token = 15;
        return 0;
    L78:
        if (JSONLexerBase.isWhitespace(r15) == true) goto L79;
        r16.matchStat = -1;
        return 0;
    L68:
        r16 = this;
    L82:
        this.matchStat = -1;
        return 0;
    L15:
        r8 = false;
        goto L16
    L9:
        r7 = false;
        goto L10
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:74:0x010e -> B:75:0x0110). Please report as a decompilation issue!!! */
    @Override // com.tradplus.ads.common.serialization.parser.JSONLexerBase, com.tradplus.ads.common.serialization.parser.JSONLexer
    public long scanLong(char r20) {
        boolean r1 = false;
        this.matchStat = 0;
        int r2 = this.bp;
        int r3 = r2 + 1;
        char r4 = charAt(r2);
        if (r4 != '\"') goto L5;
        boolean r6 = true;
    L6:
        if (r6 == false) goto L9;
        int r5 = r3 + 1;
        char r7 = charAt(r3);
        r3 = r5;
        r4 = r7;
    L9:
        if (r4 != '-') goto L11;
        boolean r8 = true;
    L12:
        if (r8 == false) goto L14;
        int r9 = r3 + 1;
        char r10 = charAt(r3);
        r3 = r9;
        r4 = r10;
    L14:
        char r11 = '0';
        if (r4 < '0') goto L53;
        if (r4 > '9') goto L53;
        long r14 = r4 - '0';
    L19:
        int r12 = r3 + 1;
        char r13 = charAt(r3);
        if (r13 < r11) goto L24;
        if (r13 > '9') goto L24;
        r14 = (r14 * 10) + ((long) (r13 - '0'));
        r3 = r12;
        r11 = '0';
    L24:
        if (r13 != '.') goto L27;
        this.matchStat = -1;
        return 0;
    L27:
        if (r6 == false) goto L33;
        if (r13 == '\"') goto L31;
        this.matchStat = -1;
        return 0;
    L31:
        r13 = charAt(r12);
        r12 = r12 + 1;
    L33:
        if (r14 < 0) goto L35;
    L37:
        r1 = true;
    L38:
        if (r1 == true) goto L42;
        this.matchStat = -1;
        return 0;
    L42:
        if (r13 == r20) goto L43;
        if (JSONLexerBase.isWhitespace(r13) == false) goto L50;
        r13 = charAt(r12);
        r12 = r12 + 1;
        goto L42
    L50:
        this.matchStat = -1;
        return r14;
    L43:
        this.bp = r12;
        this.ch = charAt(r12);
        this.matchStat = 3;
        this.token = 16;
        if (r8 == true) goto L46;
        return r14;
    L46:
        return -r14;
    L35:
        if (r14 != Long.MIN_VALUE) goto L38;
        if (r8 == false) goto L38;
    L53:
        if (r4 != 'n') goto L78;
        int r15 = r3 + 1;
        if (charAt(r3) != 'u') goto L78;
        int r16 = r15 + 1;
        if (charAt(r15) != 'l') goto L78;
        int r17 = r16 + 1;
        if (charAt(r16) != 'l') goto L78;
        this.matchStat = 5;
        int r18 = r17 + 1;
        char r19 = charAt(r17);
        if (r6 == false) goto L64;
        if (r19 != '\"') goto L64;
        JSONScanner r21 = this;
    L75:
        int r22 = r18 + 1;
        char r23 = r21.charAt(r18);
        r18 = r22;
        r19 = r23;
    L66:
        if (r19 != ',') goto L70;
        r21.bp = r18;
        r21.ch = r21.charAt(r18);
        r21.matchStat = 5;
        r21.token = 16;
        return 0;
    L70:
        if (r19 != ']') goto L74;
        r21.bp = r18;
        r21.ch = r21.charAt(r18);
        r21.matchStat = 5;
        r21.token = 15;
        return 0;
    L74:
        if (JSONLexerBase.isWhitespace(r19) == true) goto L75;
        r21.matchStat = -1;
        return 0;
    L64:
        r21 = this;
    L78:
        this.matchStat = -1;
        return 0;
    L11:
        r8 = false;
        goto L12
    L5:
        r6 = false;
        goto L6
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexerBase, com.tradplus.ads.common.serialization.parser.JSONLexer
    public String scanTypeName(SymbolTable r6) {
        if (this.text.startsWith("\"@type\":\"", this.bp) == false) goto L16;
        int r0 = this.text.indexOf(34, this.bp + 9);
        if (r0 == (-1)) goto L16;
        int r2 = this.bp + 9;
        this.bp = r2;
        int r3 = 0;
    L7:
        if (r2 >= r0) goto L9;
        r3 = (r3 * 31) + this.text.charAt(r2);
        r2 = r2 + 1;
        goto L7
    L9:
        int r4 = this.bp;
        String r7 = addSymbol(r4, r0 - r4, r3, r6);
        char r5 = this.text.charAt(r0 + 1);
        if (r5 != ',') goto L12;
    L14:
        int r1 = r0 + 2;
        this.bp = r1;
        this.ch = this.text.charAt(r1);
        return r7;
    L12:
        if (r5 == ']') goto L14;
        return null;
    L16:
        return null;
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexerBase
    public boolean seekArrayToItem(int r11) {
        if (r11 < 0) goto L59;
        int r0 = this.token;
        if (r0 != 20) goto L7;
        return false;
    L7:
        if (r0 != 14) goto L57;
        int r1 = 0;
    L9:
        boolean r3 = true;
        if (r1 >= r11) goto L54;
        skipWhitespace();
        char r4 = this.ch;
        if (r4 != '\"') goto L14;
    L45:
        skipString();
        char r5 = this.ch;
        if (r5 != ',') goto L49;
        next();
    L48:
        r1 = r1 + 1;
        goto L9
    L49:
        if (r5 != ']') goto L53;
        next();
        nextToken(16);
        return false;
    L53:
        throw new JSONException("illegal json.");
    L14:
        if (r4 == '\'') goto L45;
        if (r4 != '{') goto L20;
        next();
        this.token = 12;
        skipObject(false);
    L22:
        int r6 = this.token;
        if (r6 == 16) goto L48;
        if (r6 != 15) goto L29;
        return false;
    L29:
        throw new UnsupportedOperationException();
    L20:
        if (r4 != '[') goto L30;
        next();
        this.token = 14;
        skipArray(false);
        goto L22
    L30:
        int r7 = this.bp + 1;
    L32:
        if (r7 >= this.text.length()) goto L40;
        char r8 = this.text.charAt(r7);
        if (r8 == ',') goto L35;
        if (r8 == ']') goto L37;
        r7 = r7 + 1;
        goto L32
    L37:
        int r9 = r7 + 1;
        this.bp = r9;
        this.ch = charAt(r9);
        nextToken();
        return false;
    L35:
        int r10 = r7 + 1;
        this.bp = r10;
        this.ch = charAt(r10);
    L41:
        if (r3 == true) goto L48;
        throw new JSONException("illegal json.");
    L40:
        r3 = false;
        goto L41
    L54:
        nextToken();
        return true;
    L57:
        throw new UnsupportedOperationException();
    L59:
        throw new IllegalArgumentException("index must > 0, but " + r11);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:235:0x030b -> B:232:0x0304). Please report as a decompilation issue!!! */
    @Override // com.tradplus.ads.common.serialization.parser.JSONLexerBase
    public int seekObjectToField(long r19, boolean r21) {
        int r1 = this.token;
        int r2 = -1;
        if (r1 != 20) goto L6;
        return -1;
    L6:
        if (r1 == 13) goto L247;
        int r4 = 15;
        if (r1 == 15) goto L247;
        int r5 = 16;
        if (r1 == 12) goto L17;
        if (r1 == 16) goto L17;
        throw new UnsupportedOperationException(JSONToken.name(this.token));
    L17:
        char r10 = this.ch;
        if (r10 == '}') goto L19;
        if (r10 == 26) goto L23;
        if (r10 == '\"') goto L28;
        skipWhitespace();
    L28:
        if (this.ch != '\"') goto L246;
        long r14 = -3750763034362895579L;
        int r11 = this.bp + 1;
    L31:
        if (r11 >= this.text.length()) goto L47;
        char r12 = this.text.charAt(r11);
        if (r12 != '\\') goto L39;
        r11 = r11 + 1;
        if (r11 == this.text.length()) goto L38;
        r12 = this.text.charAt(r11);
        goto L39
    L38:
        throw new JSONException("unclosed str, " + info());
    L39:
        if (r12 == '\"') goto L40;
        r14 = 1099511628211L * (((long) r12) ^ r14);
        r11 = r11 + 1;
        goto L31
    L40:
        int r13 = r11 + 1;
        this.bp = r13;
        if (r13 < this.text.length()) goto L43;
        char r3 = 26;
    L44:
        this.ch = r3;
        goto L47
    L43:
        r3 = this.text.charAt(this.bp);
    L47:
        if (r14 == r19) goto L49;
        if (this.ch == ':') goto L88;
        skipWhitespace();
    L88:
        if (this.ch != ':') goto L244;
        int r15 = this.bp + 1;
        this.bp = r15;
        if (r15 < this.text.length()) goto L92;
        char r16 = 26;
    L93:
        this.ch = r16;
        if (r16 != '\"') goto L96;
    L120:
        char r6 = this.ch;
        if (r6 == '-') goto L216;
        if (r6 == '+') goto L216;
        if (r6 < '0') goto L127;
        if (r6 <= '9') goto L216;
    L127:
        if (r6 != '\"') goto L138;
        skipString();
        char r7 = this.ch;
        if (r7 == ',') goto L134;
        if (r7 == '}') goto L134;
        skipWhitespace();
    L134:
        if (this.ch == ',') goto L242;
    L212:
        r2 = -1;
        r4 = 15;
        r5 = 16;
    L242:
        next();
        goto L212
    L138:
        if (r6 != 't') goto L155;
        next();
        if (this.ch != 'r') goto L146;
        next();
        if (this.ch != 'u') goto L146;
        next();
        if (this.ch != 'e') goto L146;
        next();
    L146:
        char r8 = this.ch;
        if (r8 == ',') goto L152;
        if (r8 == '}') goto L152;
        skipWhitespace();
    L152:
        if (this.ch != ',') goto L212;
    L155:
        if (r6 != 'n') goto L172;
        next();
        if (this.ch != 'u') goto L163;
        next();
        if (this.ch != 'l') goto L163;
        next();
        if (this.ch != 'l') goto L163;
        next();
    L163:
        char r9 = this.ch;
        if (r9 == ',') goto L169;
        if (r9 == '}') goto L169;
        skipWhitespace();
    L169:
        if (this.ch != ',') goto L212;
    L172:
        if (r6 != 'f') goto L190;
        next();
        if (this.ch != 'a') goto L182;
        next();
        if (this.ch != 'l') goto L182;
        next();
        if (this.ch != 's') goto L182;
        next();
        if (this.ch != 'e') goto L182;
        next();
    L182:
        char r17 = this.ch;
        if (r17 == ',') goto L188;
        if (r17 == '}') goto L188;
        skipWhitespace();
    L188:
        if (this.ch != ',') goto L212;
    L190:
        if (r6 != '{') goto L204;
        int r18 = this.bp + 1;
        this.bp = r18;
        if (r18 < this.text.length()) goto L194;
        char r110 = 26;
    L195:
        this.ch = r110;
        if (r21 == true) goto L197;
        skipObject(false);
        if (this.token != 13) goto L212;
        return -1;
    L197:
        this.token = 12;
        return 1;
    L194:
        r110 = this.text.charAt(r18);
        goto L195
    L204:
        if (r6 != '[') goto L214;
        next();
        if (r21 == true) goto L207;
        skipArray(false);
        if (this.token != 13) goto L212;
        return -1;
    L207:
        this.token = 14;
        return 2;
    L214:
        throw new UnsupportedOperationException();
    L216:
        next();
        char r20 = this.ch;
        if (r20 < '0') goto L221;
        if (r20 <= '9') goto L216;
    L221:
        if (r20 != '.') goto L226;
    L222:
        next();
        char r22 = this.ch;
        if (r22 < '0') goto L226;
        if (r22 <= '9') goto L222;
    L226:
        char r23 = this.ch;
        if (r23 == 'E') goto L229;
        if (r23 == 'e') goto L229;
    L238:
        if (this.ch == ',') goto L241;
        skipWhitespace();
    L241:
        if (this.ch != ',') goto L212;
    L229:
        next();
        char r24 = this.ch;
        if (r24 == '-') goto L232;
        if (r24 == '+') goto L232;
    L233:
        char r25 = this.ch;
        if (r25 < '0') goto L238;
        if (r25 > '9') goto L238;
    L232:
        next();
        goto L233
    L96:
        if (r16 == '\'') goto L120;
        if (r16 == '{') goto L120;
        if (r16 == '[') goto L120;
        if (r16 == '0') goto L120;
        if (r16 == '1') goto L120;
        if (r16 == '2') goto L120;
        if (r16 == '3') goto L120;
        if (r16 == '4') goto L120;
        if (r16 == '5') goto L120;
        if (r16 == '6') goto L120;
        if (r16 == '7') goto L120;
        if (r16 == '8') goto L120;
        if (r16 == '9') goto L120;
        if (r16 == '+') goto L120;
        if (r16 == '-') goto L120;
        skipWhitespace();
        goto L120
    L92:
        r16 = this.text.charAt(r15);
        goto L93
    L244:
        throw new JSONException("illegal json, " + info());
    L49:
        if (this.ch == ':') goto L52;
        skipWhitespace();
    L52:
        if (this.ch != ':') goto L273;
        int r26 = this.bp + 1;
        this.bp = r26;
        if (r26 < this.text.length()) goto L56;
        char r27 = 26;
    L57:
        this.ch = r27;
        if (r27 != ',') goto L65;
        int r28 = this.bp + 1;
        this.bp = r28;
        if (r28 < this.text.length()) goto L62;
        char r111 = 26;
    L63:
        this.ch = r111;
        this.token = r5;
        return 3;
    L62:
        r111 = this.text.charAt(r28);
        goto L63
    L65:
        if (r27 != ']') goto L72;
        int r29 = this.bp + 1;
        this.bp = r29;
        if (r29 < this.text.length()) goto L69;
        char r112 = 26;
    L70:
        this.ch = r112;
        this.token = r4;
        return 3;
    L69:
        r112 = this.text.charAt(r29);
        goto L70
    L72:
        if (r27 != '}') goto L78;
        int r30 = this.bp + 1;
        this.bp = r30;
        if (r30 < this.text.length()) goto L76;
        char r113 = 26;
    L77:
        this.ch = r113;
        this.token = 13;
        return 3;
    L76:
        r113 = this.text.charAt(r30);
        goto L77
    L78:
        if (r27 < '0') goto L81;
        if (r27 > '9') goto L81;
        this.sp = 0;
        this.pos = this.bp;
        scanNumber();
        return 3;
    L81:
        nextToken(2);
        return 3;
    L56:
        r27 = this.text.charAt(r26);
        goto L57
    L273:
        return 3;
    L246:
        throw new UnsupportedOperationException();
    L23:
        return r2;
    L19:
        next();
        nextToken();
        return r2;
    L247:
        nextToken();
        return -1;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:166:0x0232 -> B:163:0x022b). Please report as a decompilation issue!!! */
    @Override // com.tradplus.ads.common.serialization.parser.JSONLexerBase
    public int seekObjectToField(long[] r17) {
        int r1 = this.token;
        int r2 = 16;
        if (r1 == 12) goto L9;
        if (r1 == 16) goto L9;
        throw new UnsupportedOperationException();
    L9:
        char r4 = this.ch;
        if (r4 == '}') goto L11;
        char r7 = 26;
        if (r4 == 26) goto L15;
        if (r4 == '\"') goto L21;
        skipWhitespace();
    L21:
        if (this.ch != '\"') goto L177;
        long r9 = -3750763034362895579L;
        int r5 = this.bp;
    L23:
        r5 = r5 + 1;
        if (r5 >= this.text.length()) goto L39;
        char r11 = this.text.charAt(r5);
        if (r11 != '\\') goto L32;
        r5 = r5 + 1;
        if (r5 == this.text.length()) goto L31;
        r11 = this.text.charAt(r5);
        goto L32
    L31:
        throw new JSONException("unclosed str, " + info());
    L32:
        if (r11 == '\"') goto L33;
        r9 = (r9 ^ ((long) r11)) * 1099511628211L;
        goto L23
    L33:
        int r6 = r5 + 1;
        this.bp = r6;
        if (r6 < this.text.length()) goto L36;
        char r8 = 26;
    L37:
        this.ch = r8;
        goto L39
    L36:
        r8 = this.text.charAt(this.bp);
    L39:
        int r12 = 0;
    L41:
        if (r12 >= r17.length) goto L46;
        if (r9 == r17[r12]) goto L48;
        r12 = r12 + 1;
    L48:
        if (r12 != (-1)) goto L50;
        if (this.ch == ':') goto L89;
        skipWhitespace();
    L89:
        if (this.ch != ':') goto L175;
        int r10 = this.bp + 1;
        this.bp = r10;
        if (r10 < this.text.length()) goto L93;
        char r13 = 26;
    L94:
        this.ch = r13;
        if (r13 != '\"') goto L97;
    L121:
        char r3 = this.ch;
        if (r3 == '-') goto L146;
        if (r3 == '+') goto L146;
        if (r3 < '0') goto L127;
        if (r3 <= '9') goto L146;
    L127:
        if (r3 != '\"') goto L135;
        skipString();
        char r14 = this.ch;
        if (r14 == ',') goto L133;
        if (r14 == '}') goto L133;
        skipWhitespace();
    L133:
        if (this.ch != ',') goto L143;
    L173:
        next();
    L143:
        r2 = 16;
        goto L9
    L135:
        if (r3 != '{') goto L141;
        int r15 = this.bp + 1;
        this.bp = r15;
        if (r15 >= this.text.length()) goto L140;
        r7 = this.text.charAt(r15);
    L140:
        this.ch = r7;
        skipObject(false);
        goto L143
    L141:
        if (r3 != '[') goto L145;
        next();
        skipArray(false);
        goto L143
    L145:
        throw new UnsupportedOperationException();
    L146:
        next();
        char r16 = this.ch;
        if (r16 < '0') goto L151;
        if (r16 <= '9') goto L146;
    L151:
        if (r16 != '.') goto L156;
    L152:
        next();
        char r18 = this.ch;
        if (r18 < '0') goto L156;
        if (r18 <= '9') goto L152;
    L156:
        char r19 = this.ch;
        if (r19 != 'E') goto L159;
    L160:
        next();
        char r20 = this.ch;
        if (r20 == '-') goto L163;
        if (r20 == '+') goto L163;
    L164:
        char r21 = this.ch;
        if (r21 < '0') goto L169;
        if (r21 <= '9') goto L163;
    L169:
        if (this.ch == ',') goto L172;
        skipWhitespace();
    L172:
        if (this.ch != ',') goto L143;
    L163:
        next();
        goto L164
    L159:
        if (r19 != 'e') goto L169;
    L97:
        if (r13 == '\'') goto L121;
        if (r13 == '{') goto L121;
        if (r13 == '[') goto L121;
        if (r13 == '0') goto L121;
        if (r13 == '1') goto L121;
        if (r13 == '2') goto L121;
        if (r13 == '3') goto L121;
        if (r13 == '4') goto L121;
        if (r13 == '5') goto L121;
        if (r13 == '6') goto L121;
        if (r13 == '7') goto L121;
        if (r13 == '8') goto L121;
        if (r13 == '9') goto L121;
        if (r13 == '+') goto L121;
        if (r13 == '-') goto L121;
        skipWhitespace();
        goto L121
    L93:
        r13 = this.text.charAt(r10);
        goto L94
    L175:
        throw new JSONException("illegal json, " + info());
    L50:
        if (this.ch == ':') goto L53;
        skipWhitespace();
    L53:
        if (this.ch != ':') goto L83;
        int r22 = this.bp + 1;
        this.bp = r22;
        if (r22 < this.text.length()) goto L57;
        char r23 = 26;
    L58:
        this.ch = r23;
        if (r23 != ',') goto L66;
        int r24 = this.bp + 1;
        this.bp = r24;
        if (r24 >= this.text.length()) goto L64;
        r7 = this.text.charAt(r24);
    L64:
        this.ch = r7;
        this.token = r2;
        goto L83
    L66:
        if (r23 != ']') goto L73;
        int r25 = this.bp + 1;
        this.bp = r25;
        if (r25 >= this.text.length()) goto L71;
        r7 = this.text.charAt(r25);
    L71:
        this.ch = r7;
        int r26 = 15;
    L72:
        this.token = r26;
        goto L83
    L73:
        if (r23 != '}') goto L79;
        int r27 = this.bp + 1;
        this.bp = r27;
        if (r27 >= this.text.length()) goto L78;
        r7 = this.text.charAt(r27);
    L78:
        this.ch = r7;
        r26 = 13;
        goto L72
    L79:
        if (r23 < '0') goto L82;
        if (r23 > '9') goto L82;
        this.sp = 0;
        this.pos = this.bp;
        scanNumber();
    L82:
        nextToken(2);
        goto L83
    L57:
        r23 = this.text.charAt(r22);
    L83:
        this.matchStat = 3;
        return r12;
    L46:
        r12 = -1;
        goto L48
    L177:
        throw new UnsupportedOperationException();
    L15:
        this.matchStat = -1;
        return -1;
    L11:
        next();
        nextToken();
        this.matchStat = -1;
        return -1;
    }

    protected void setTime(char r1, char r2, char r3, char r4, char r5, char r6) {
        this.calendar.set(11, ((r1 - '0') * 10) + (r2 - '0'));
        this.calendar.set(12, ((r3 - '0') * 10) + (r4 - '0'));
        this.calendar.set(13, ((r5 - '0') * 10) + (r6 - '0'));
    }

    protected void setTimeZone(char r7, char r8, char r9) {
        setTimeZone(r7, r8, r9, '0', '0');
    }

    protected void setTimeZone(char r1, char r2, char r3, char r4, char r5) {
        int r6 = (((((r2 - '0') * 10) + (r3 - '0')) * BuildConfig.VERSION_CODE) * 1000) + (((((r4 - '0') * 10) + (r5 - '0')) * 60) * 1000);
        if (r1 != '-') goto L6;
        r6 = -r6;
    L6:
        if (this.calendar.getTimeZone().getRawOffset() == r6) goto L9;
        this.calendar.setTimeZone(new SimpleTimeZone(r6, Integer.toString(r6)));
        return;
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexerBase
    public final void skipArray() {
        skipArray(false);
    }

    public final void skipArray(boolean r7) {
        int r0 = this.bp;
        boolean r1 = false;
        int r2 = 0;
    L4:
        if (r0 >= this.text.length()) goto L42;
        char r3 = this.text.charAt(r0);
        if (r3 != '\\') goto L13;
        if (r0 >= (this.len - 1)) goto L10;
        r0 = r0 + 1;
    L40:
        r0 = r0 + 1;
        goto L4
    L10:
        this.ch = r3;
        this.bp = r0;
        throw new JSONException("illegal str, " + info());
    L13:
        if (r3 != '\"') goto L16;
        r1 = !r1;
        goto L40
    L16:
        if (r3 != '[') goto L20;
        if (r1 == true) goto L40;
        r2 = r2 + 1;
        goto L40
    L20:
        char r5 = 26;
        if (r3 != '{') goto L29;
        if (r7 == false) goto L29;
        int r4 = this.bp + 1;
        this.bp = r4;
        if (r4 >= this.text.length()) goto L27;
        r5 = this.text.charAt(r4);
    L27:
        this.ch = r5;
        skipObject(r7);
    L29:
        if (r3 != ']') goto L40;
        if (r1 == true) goto L40;
        r2 = r2 - 1;
        if (r2 != (-1)) goto L40;
        int r6 = r0 + 1;
        this.bp = r6;
        if (r6 != this.text.length()) goto L38;
        this.ch = 26;
        this.token = 20;
        return;
    L38:
        this.ch = this.text.charAt(this.bp);
        nextToken(16);
        return;
    L42:
        if (r0 == this.text.length()) goto L45;
        return;
    L45:
        throw new JSONException("illegal str, " + info());
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexerBase
    public final void skipObject() {
        skipObject(false);
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexerBase
    public final void skipObject(boolean r7) {
        int r8 = this.bp;
        int r0 = 0;
        boolean r1 = false;
        int r2 = 0;
    L4:
        if (r8 >= this.text.length()) goto L49;
        char r3 = this.text.charAt(r8);
        if (r3 != '\\') goto L13;
        if (r8 >= (this.len - 1)) goto L10;
        r8 = r8 + 1;
    L47:
        r8 = r8 + 1;
        goto L4
    L10:
        this.ch = r3;
        this.bp = r8;
        throw new JSONException("illegal str, " + info());
    L13:
        if (r3 != '\"') goto L16;
        r1 = !r1;
        goto L47
    L16:
        if (r3 != '{') goto L21;
        if (r1 == true) goto L47;
        r2 = r2 + 1;
        goto L47
    L21:
        if (r3 != '}') goto L47;
        if (r1 == true) goto L47;
        r2 = r2 - 1;
        if (r2 != (-1)) goto L47;
        int r9 = r8 + 1;
        this.bp = r9;
        char r4 = 26;
        if (r9 != this.text.length()) goto L30;
        this.ch = 26;
        this.token = 20;
        return;
    L30:
        char r10 = this.text.charAt(this.bp);
        this.ch = r10;
        if (r10 != ',') goto L38;
        this.token = 16;
        int r11 = this.bp + 1;
        this.bp = r11;
        if (r11 >= this.text.length()) goto L36;
        r4 = this.text.charAt(r11);
    L36:
        this.ch = r4;
        return;
    L38:
        if (r10 != '}') goto L42;
        this.token = 13;
        next();
        return;
    L42:
        if (r10 != ']') goto L45;
        this.token = 15;
        next();
        return;
    L45:
        nextToken(16);
        return;
    L49:
        if (r0 >= this.bp) goto L57;
        if (r0 >= this.text.length()) goto L55;
        if (this.text.charAt(r0) != ' ') goto L55;
        r8 = r8 + 1;
    L55:
        r0 = r0 + 1;
        goto L49
    L57:
        if (r8 == this.text.length()) goto L60;
        return;
    L60:
        throw new JSONException("illegal str, " + info());
    }

    public final void skipString() {
        if (this.ch != '\"') goto L18;
        int r0 = this.bp;
    L5:
        r0 = r0 + 1;
        if (r0 >= this.text.length()) goto L16;
        char r2 = this.text.charAt(r0);
        if (r2 == '\\') goto L10;
        if (r2 != '\"') goto L5;
        String r1 = this.text;
        int r3 = r0 + 1;
        this.bp = r3;
        this.ch = r1.charAt(r3);
        return;
    L10:
        if (r0 >= (this.len - 1)) goto L5;
        r0 = r0 + 1;
        goto L5
    L16:
        throw new JSONException("unclosed str");
    L18:
        throw new UnsupportedOperationException();
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexerBase, com.tradplus.ads.common.serialization.parser.JSONLexer
    public final String stringVal() {
        if (this.hasSpecial == true) goto L7;
        return subString(this.np + 1, this.sp);
    L7:
        return new String(this.sbuf, 0, this.sp);
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexerBase
    public final String subString(int r5, int r6) {
        if (ASMUtils.IS_ANDROID == false) goto L11;
        char[] r0 = this.sbuf;
        if (r6 >= r0.length) goto L8;
        this.text.getChars(r5, r5 + r6, r0, 0);
        return new String(this.sbuf, 0, r6);
    L8:
        char[] r1 = new char[r6];
        this.text.getChars(r5, r6 + r5, r1, 0);
        return new String(r1);
    L11:
        return this.text.substring(r5, r6 + r5);
    }

    @Override // com.tradplus.ads.common.serialization.parser.JSONLexerBase
    public final char[] sub_chars(int r4, int r5) {
        if (ASMUtils.IS_ANDROID == false) goto L8;
        char[] r0 = this.sbuf;
        if (r5 >= r0.length) goto L8;
        this.text.getChars(r4, r5 + r4, r0, 0);
        return this.sbuf;
    L8:
        char[] r1 = new char[r5];
        this.text.getChars(r4, r5 + r4, r1, 0);
        return r1;
    }
}
