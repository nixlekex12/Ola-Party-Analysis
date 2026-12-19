package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.facebook.ads.internal.util.process.ProcessUtils;
import com.google.android.gms.location.LocationRequest;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import okio.Segment;
import okio.Utf8;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8C, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8C {
    public static AtomicInteger A00;
    public static byte[] A01;
    public static String[] A02;
    public static final Object A03 = null;
    public static final String A04 = null;
    public static final Map<String, Integer> A05 = null;
    public static final Set<String> A06 = null;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 9 out of bounds for length 9
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static C8E A01(String r6, C31087f r7, Map<String, String> r8) {
        C8E r5 = null;
        C31227y r0 = new C31227y(r6, r8, true);     // Catch: Exception -> L5
        r5 = new C8E(r7.A08().A01(), r7.A08().A02(), r0.A02());     // Catch: Exception -> L5
        A0C(r5, r7);     // Catch: Exception -> L5
        return r5;
    L8:
        return r5;
    }

    public static String A02(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 124);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static JSONArray A04(C31087f r11, int r12) {
        JSONArray r2 = new JSONArray();
        Object r10 = A03;
        monitor-enter(r10);
        FileInputStream r3 = null;
        InputStreamReader r4 = null;
        BufferedReader r9 = null;
    L31:
        e = move-exception;
        r11.A07().A3c(e);     // Catch: Throwable -> L46
        if (r9 != null) goto L63;
    L37:
        if (r4 == null) goto L39;
        r4.close();     // Catch: IOException -> L41 Throwable -> L56
    L39:
        if (r3 == null) goto L44;
        r3.close();     // Catch: IOException -> L41 Throwable -> L56
    L41:
        e = e;
        AnonymousClass89 r0 = r11.A07();     // Catch: Throwable -> L56
    L43:
        r0.A3c(e);     // Catch: Throwable -> L56
    L44:
        monitor-exit(r10);     // Catch: Throwable -> L56
        return r2;
    L63:
        r9.close();     // Catch: IOException -> L41 Throwable -> L56
        goto L37
    L6:
        if (new File(r11.getFilesDir(), ProcessUtils.getProcessSpecificName(A02(281, 9, 51), r11)).exists() == false) goto L23;
        r3 = r11.openFileInput(ProcessUtils.getProcessSpecificName(A02(281, 9, 51), r11));     // Catch: Throwable -> L31 IOException -> L33 Throwable -> L46
        r4 = new InputStreamReader(r3);     // Catch: Throwable -> L31 IOException -> L33 Throwable -> L46
        r9 = new BufferedReader(r4);     // Catch: Throwable -> L31 IOException -> L33 Throwable -> L46
    L8:
        String r1 = r9.readLine();     // Catch: Throwable -> L31 IOException -> L33 Throwable -> L46
        if (r1 == null) goto L23;
        if (r12 == 0) goto L23;
        JSONObject r6 = new JSONObject(r1);     // Catch: Throwable -> L31 IOException -> L33 Throwable -> L46
        if (r6.has(A02(260, 7, 27)) == true) goto L14;
        r6.put(A02(260, 7, 27), String.valueOf(0));     // Catch: Throwable -> L31 IOException -> L33 Throwable -> L46
    L14:
        String r8 = r6.getString(A02(343, 2, 126));     // Catch: Throwable -> L31 IOException -> L33 Throwable -> L46
        if (A06.contains(r8) == true) goto L8;
        int r5 = r6.getInt(A02(260, 7, 27));     // Catch: Throwable -> L31 IOException -> L33 Throwable -> L46
        Map<String, Integer> r7 = A05;     // Catch: Throwable -> L31 IOException -> L33 Throwable -> L46
        if (r7.containsKey(r8) == false) goto L20;
        r6.put(A02(260, 7, 27), String.valueOf(r7.get(r8)));     // Catch: Throwable -> L31 IOException -> L33 Throwable -> L46
    L19:
        r2.put(r6);     // Catch: Throwable -> L31 IOException -> L33 Throwable -> L46
        if (r12 <= 0) goto L8;
        r12 = r12 - 1;     // Catch: Throwable -> L31 IOException -> L33 Throwable -> L46
        goto L8
    L20:
        A0E(r8, r5);     // Catch: Throwable -> L31 IOException -> L33 Throwable -> L46
    L23:
        if (r9 != null) goto L65;
    L25:
        if (r4 == null) goto L27;
        r4.close();     // Catch: IOException -> L29 Throwable -> L56
    L27:
        if (r3 == null) goto L44;
        r3.close();     // Catch: IOException -> L29 Throwable -> L56
    L29:
        e = e;
        r0 = r11.A07();     // Catch: Throwable -> L56
        goto L43
    L65:
        r9.close();     // Catch: IOException -> L29 Throwable -> L56
    L46:
        th = move-exception;
        if (0 != 0) goto L59;
    L49:
        if (0 == 0) goto L51;
        r4.close();     // Catch: IOException -> L53 Throwable -> L56
    L51:
        if (0 == 0) goto L55;
        r3.close();     // Catch: IOException -> L53 Throwable -> L56
    L53:
        e = move-exception;
        r11.A07().A3c(e);     // Catch: Throwable -> L56
    L55:
        throw th;     // Catch: Throwable -> L56
    L59:
        r9.close();     // Catch: IOException -> L53 Throwable -> L56
    L56:
        th = move-exception;
        throw th;
    }

    public static void A06() {
        A01 = new byte[]{7, 95, 83, 55, 1, 28, 3, 48, 28, 6, 29, 7, 22, 1, 73, 83, Utf8.REPLACEMENT_BYTE, 29, 18, 91, 8, 92, 24, 25, 16, 25, 8, 25, 92, 24, 25, 30, 9, 27, 92, 25, 10, 25, 18, 8, 15, 92, 26, 21, 16, 25, 82, 14, 44, 35, 106, 57, 109, 41, 40, 33, 40, 57, 40, 109, 43, 36, 33, 40, 108, 119, 118, 113, 102, 116, 108, 99, 97, 118, 117, 42, 25, 10, 1, 27, 44, 0, 26, 1, 27, 41, 45, 46, 26, 11, 6, 10, 1, 12, 10, 33, 10, 27, 24, 0, 29, 4, 31, 58, 61, 40, 42, 111, 43, 42, 45, 58, 40, 111, 42, 57, 42, 33, 59, 60, 111, 41, 38, 35, 42, 97, 69, 9, 38, 35, 42, 111, 60, 38, 53, 42, 117, 111, 111, 87, 85, 76, 76, 89, 88, 28, 89, 74, 89, 82, 72, 79, 18, 40, 16, 18, 11, 11, 18, 21, 28, 91, 24, 20, 9, 9, 14, 11, 15, 30, 31, 91, 31, 30, 25, 14, 28, 91, 30, 13, 30, 21, 15, 91, 23, 18, 21, 30, 85, 98, 68, 79, 95, 88, 81, 22, 66, 89, 22, 67, 70, 82, 87, 66, 83, 22, 67, 88, 68, 83, 85, 89, 68, 82, 83, 82, 22, 82, 83, 84, 67, 81, 122, 89, 81, 115, 64, 83, 88, 66, 24, 22, 87, 82, 82, 95, 88, 81, 22, 66, 89, 22, 121, 88, 81, 89, 95, 88, 81, 115, 64, 83, 88, 66, 24, 58, 17, 0, 8, 21, 6, 19, 19, 2, 10, 23, 19, 88, 93, 72, 93, 127, 126, 68, 119, 116, 124, 124, 114, 117, 124, 43, 42, 45, 58, 40, 35, 32, 40, 60, 91, 84, 83, 84, 78, 85, 88, 89, 29, 88, 75, 88, 83, 73, 29, 78, 85, 82, 72, 81, 89, 29, 83, 82, 73, 29, 95, 88, 29, 72, 77, 89, 92, 73, 88, 89, 29, 73, 82, 29, 114, 83, 90, 82, 84, 83, 90, 120, 75, 88, 83, 73, 19, 107, 102, 126, 104, 126, 126, 100, 98, 99, 82, 100, 105, 72, 94, 72, 72, 82, 84, 85, 100, 79, 82, 86, 94, 105, 113, 115, 106, 106, 127, 126, 95, 108, 127, 116, 110, 105, 58, 39, 58, 49, 55, 32, 54, 59, 50, 39, 75, 77, 90, 76, 65, 72, 93, 103, 91, 87, 92, 93, 119, 106, 110, 102, 85, 88, 81, 68};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static boolean A0G(C31087f r14) {
        JSONArray r8 = new JSONArray();
        Object r13 = A03;
        monitor-enter(r13);
        int r7 = 0;
        FileInputStream r4 = null;
        InputStreamReader r5 = null;
        BufferedReader r12 = null;
        FileOutputStream r3 = null;
    L64:
        th = move-exception;
        if (0 != 0) goto L81;
    L67:
        if (0 == 0) goto L69;
        r5.close();     // Catch: IOException -> L73 Throwable -> L77
    L69:
        if (0 == 0) goto L71;
        r4.close();     // Catch: IOException -> L73 Throwable -> L77
    L71:
        if (0 == 0) goto L75;
        r3.close();     // Catch: IOException -> L73 Throwable -> L77
    L73:
        e = move-exception;
        r14.A07().A3c(e);     // Catch: Throwable -> L77
    L75:
        A06.clear();     // Catch: Throwable -> L77
        A05.clear();     // Catch: Throwable -> L77
        throw th;     // Catch: Throwable -> L77
    L81:
        r12.close();     // Catch: IOException -> L73 Throwable -> L77
    L48:
        e = move-exception;
        r14.A07().A3c(e);     // Catch: Throwable -> L64
        if (r12 != null) goto L86;
    L52:
        if (r5 == null) goto L54;
        r5.close();     // Catch: IOException -> L58 Throwable -> L77
    L54:
        if (r4 == null) goto L56;
        r4.close();     // Catch: IOException -> L58 Throwable -> L77
    L56:
        if (r3 == null) goto L60;
        r3.close();     // Catch: IOException -> L58 Throwable -> L77
    L58:
        e = move-exception;
        r14.A07().A3c(e);     // Catch: Throwable -> L77
    L60:
        A06.clear();     // Catch: Throwable -> L77
        A05.clear();     // Catch: Throwable -> L77
        monitor-exit(r13);     // Catch: Throwable -> L77
        return false;
    L86:
        r12.close();     // Catch: IOException -> L58 Throwable -> L77
        goto L52
    L6:
        if (new File(r14.getFilesDir(), ProcessUtils.getProcessSpecificName(A02(281, 9, 51), r14)).exists() == false) goto L29;
        r4 = r14.openFileInput(ProcessUtils.getProcessSpecificName(A02(281, 9, 51), r14));     // Catch: JSONException -> L46 Throwable -> L48 Throwable -> L64
        r5 = new InputStreamReader(r4);     // Catch: JSONException -> L46 Throwable -> L48 Throwable -> L64
        r12 = new BufferedReader(r5);     // Catch: JSONException -> L46 Throwable -> L48 Throwable -> L64
    L8:
        String r0 = r12.readLine();     // Catch: JSONException -> L46 Throwable -> L48 Throwable -> L64
        if (r0 == null) goto L25;
        JSONObject r6 = new JSONObject(r0);     // Catch: JSONException -> L46 Throwable -> L48 Throwable -> L64
        String r10 = r6.getString(A02(343, 2, 126));     // Catch: JSONException -> L46 Throwable -> L48 Throwable -> L64
        if (A06.contains(r10) == true) goto L8;
        Map<String, Integer> r1 = A05;     // Catch: JSONException -> L46 Throwable -> L48 Throwable -> L64
        if (r1.containsKey(r10) == true) goto L14;
        r8.put(r6);     // Catch: JSONException -> L46 Throwable -> L48 Throwable -> L64
        goto L8
    L14:
        Integer r2 = r1.get(r10);     // Catch: JSONException -> L46 Throwable -> L48 Throwable -> L64
        if (r2 == null) goto L23;
        int r9 = r2.intValue();     // Catch: JSONException -> L46 Throwable -> L48 Throwable -> L64
    L17:
        Integer r11 = Integer.valueOf(r9);     // Catch: JSONException -> L46 Throwable -> L48 Throwable -> L64
        int r15 = Ij.A02(r14);     // Catch: JSONException -> L46 Throwable -> L48 Throwable -> L64
        if (r15 <= (-1)) goto L22;
        if (r11.intValue() <= (r15 - 1)) goto L22;
        A0D(r10);     // Catch: JSONException -> L46 Throwable -> L48 Throwable -> L64
        r7 = r7 + 1;     // Catch: JSONException -> L46 Throwable -> L48 Throwable -> L64
    L22:
        r6.put(A02(260, 7, 27), String.valueOf(r11));     // Catch: JSONException -> L46 Throwable -> L48 Throwable -> L64
        r8.put(r6);     // Catch: JSONException -> L46 Throwable -> L48 Throwable -> L64
        goto L8
    L23:
        r9 = 0;
        goto L17
    L25:
        StringBuilder r16 = new StringBuilder();     // Catch: JSONException -> L46 Throwable -> L48 Throwable -> L64
        int r17 = r8.length();     // Catch: JSONException -> L46 Throwable -> L48 Throwable -> L64
        int r18 = 0;
    L26:
        if (r18 >= r17) goto L28;
        r16.append(r8.getJSONObject(r18).toString()).append('\n');     // Catch: JSONException -> L46 Throwable -> L48 Throwable -> L64
        r18 = r18 + 1;     // Catch: JSONException -> L46 Throwable -> L48 Throwable -> L64
        goto L26
    L28:
        r3 = r14.openFileOutput(ProcessUtils.getProcessSpecificName(A02(281, 9, 51), r14), 0);     // Catch: JSONException -> L46 Throwable -> L48 Throwable -> L64
        r3.write(r16.toString().getBytes());     // Catch: JSONException -> L46 Throwable -> L48 Throwable -> L64
    L29:
        A09(r14, A00(r14));     // Catch: JSONException -> L46 Throwable -> L48 Throwable -> L64
        if (r7 <= 0) goto L32;
        r14.A07().A9a(A02(271, 10, 103), C8A.A2W, new C8B(A02(138, 15, 64), A02(367, 16, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY) + r7));     // Catch: JSONException -> L46 Throwable -> L48 Throwable -> L64
    L32:
        if (r12 != null) goto L83;
    L34:
        if (r5 == null) goto L36;
        r5.close();     // Catch: IOException -> L40 Throwable -> L77
    L36:
        if (r4 == null) goto L38;
        r4.close();     // Catch: IOException -> L40 Throwable -> L77
    L38:
        if (r3 == null) goto L42;
        r3.close();     // Catch: IOException -> L40 Throwable -> L77
    L40:
        e = move-exception;
        r14.A07().A3c(e);     // Catch: Throwable -> L77
    L42:
        A06.clear();     // Catch: Throwable -> L77
        A05.clear();     // Catch: Throwable -> L77
        monitor-exit(r13);     // Catch: Throwable -> L77
        return true;
    L83:
        r12.close();     // Catch: IOException -> L40 Throwable -> L77
    L77:
        th = move-exception;
        throw th;
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static boolean A0H(C31087f r17) {
        Object r16 = A03;
        monitor-enter(r16);
        int r9 = 0;
        FileInputStream r5 = null;
        InputStreamReader r8 = null;
        BufferedReader r15 = null;
        FileOutputStream r3 = null;
        FileInputStream r4 = null;
        FileOutputStream r7 = null;
        String r2 = ProcessUtils.getProcessSpecificName(A02(281, 9, 51), r17);     // Catch: IOException -> L91 Throwable -> L111
        File r1 = new File(r17.getFilesDir(), r2);     // Catch: IOException -> L91 Throwable -> L111
        String r10 = r2 + A02(255, 5, 25);     // Catch: IOException -> L91 Throwable -> L111
        A0A(r17, r10);     // Catch: IOException -> L91 Throwable -> L111
        if (r1.exists() == false) goto L70;
        r7 = r17.openFileOutput(r10, 32768);     // Catch: IOException -> L91 Throwable -> L111
        r5 = r17.openFileInput(r2);     // Catch: IOException -> L91 Throwable -> L111
        r8 = new InputStreamReader(r5);     // Catch: Throwable -> L66 IOException -> L68
    L152:
        r15 = new BufferedReader(r8);     // Catch: Throwable -> L62 IOException -> L64
    L148:
        String r0 = r15.readLine();     // Catch: Throwable -> L58 IOException -> L60
        if (r0 == null) goto L49;
        JSONObject r11 = new JSONObject(r0);     // Catch: JSONException -> L35 Throwable -> L58 IOException -> L60
        String r14 = r11.getString(A02(343, 2, 126));     // Catch: JSONException -> L35 Throwable -> L58 IOException -> L60
        if (A06.contains(r14) == true) goto L148;
        Map<String, Integer> r6 = A05;     // Catch: JSONException -> L35 Throwable -> L58 IOException -> L60
        if (r6.containsKey(r14) == false) goto L32;
        Integer r12 = r6.get(r14);     // Catch: JSONException -> L30 Throwable -> L45 IOException -> L47
        if (r12 != null) goto L156;
        int r13 = 0;
    L22:
        Integer r18 = Integer.valueOf(r13);     // Catch: JSONException -> L30 Throwable -> L45 IOException -> L47
        int r19 = Ij.A02(r17);     // Catch: JSONException -> L30 Throwable -> L45 IOException -> L47
        if (r19 <= (-1)) goto L29;
        if (r18.intValue() <= (r19 - 1)) goto L29;
        A0D(r14);     // Catch: JSONException -> L33 Throwable -> L54 IOException -> L56
        r9 = r9 + 1;     // Catch: JSONException -> L33 Throwable -> L54 IOException -> L56
    L33:
        e = e;
    L37:
        if (r17.A04().A8z() == false) goto L148;
        Log.e(A04, A02(153, 36, 7), e);     // Catch: Throwable -> L54 IOException -> L56
    L56:
        e = e;
    L92:
        r17.A07().A3c(e);     // Catch: Throwable -> L111
        if (r15 != null) goto L137;
    L95:
        if (r8 == null) goto L97;
        r8.close();     // Catch: IOException -> L105 Throwable -> L130
    L97:
        if (r5 == null) goto L99;
        r5.close();     // Catch: IOException -> L105 Throwable -> L130
    L99:
        if (r3 == null) goto L101;
        r3.close();     // Catch: IOException -> L105 Throwable -> L130
    L101:
        if (r4 == null) goto L103;
        r4.close();     // Catch: IOException -> L105 Throwable -> L130
    L103:
        if (r7 == null) goto L107;
        r7.close();     // Catch: IOException -> L105 Throwable -> L130
    L105:
        e = move-exception;
        r17.A07().A3c(e);     // Catch: Throwable -> L130
    L107:
        A06.clear();     // Catch: Throwable -> L130
        A05.clear();     // Catch: Throwable -> L130
        monitor-exit(r16);     // Catch: Throwable -> L130
        return false;
    L137:
        r15.close();     // Catch: IOException -> L105 Throwable -> L130
    L54:
        th = th;
    L114:
        if (r15 != null) goto L139;
    L116:
        if (r8 == null) goto L118;
        r8.close();     // Catch: IOException -> L126 Throwable -> L130
    L118:
        if (r5 == null) goto L120;
        r5.close();     // Catch: IOException -> L126 Throwable -> L130
    L120:
        if (r3 == null) goto L122;
        r3.close();     // Catch: IOException -> L126 Throwable -> L130
    L122:
        if (r4 == null) goto L124;
        r4.close();     // Catch: IOException -> L126 Throwable -> L130
    L124:
        if (r7 == null) goto L128;
        r7.close();     // Catch: IOException -> L126 Throwable -> L130
    L126:
        e = move-exception;
        r17.A07().A3c(e);     // Catch: Throwable -> L130
    L128:
        A06.clear();     // Catch: Throwable -> L130
        A05.clear();     // Catch: Throwable -> L130
        throw th;     // Catch: Throwable -> L130
    L139:
        r15.close();     // Catch: IOException -> L126 Throwable -> L130
        goto L116
    L43:
        e = e;
    L27:
        e = e;
    L113:
        th = th;
    L29:
        r11.put(A02(260, 7, 27), String.valueOf(r18));     // Catch: JSONException -> L33 Throwable -> L54 IOException -> L56
        r7.write((r11.toString() + '\n').getBytes());     // Catch: JSONException -> L33 Throwable -> L54 IOException -> L56
        goto L148
    L156:
        r13 = r12.intValue();     // Catch: JSONException -> L19 Throwable -> L39 IOException -> L41
    L41:
        e = e;
    L19:
        e = e;
    L39:
        th = th;
    L47:
        e = e;
    L30:
        e = e;
    L45:
        th = th;
        goto L114
    L32:
        r7.write((r11.toString() + '\n').getBytes());     // Catch: JSONException -> L33 Throwable -> L54 IOException -> L56
        goto L148
    L35:
        e = e;
        goto L37
    L49:
        r4 = r17.openFileInput(r10);     // Catch: Throwable -> L54 IOException -> L56
        r3 = r17.openFileOutput(r2, 0);     // Catch: Throwable -> L54 IOException -> L56
        byte[] r20 = new byte[Segment.SHARE_MINIMUM];     // Catch: Throwable -> L54 IOException -> L56
    L50:
        int r21 = r4.read(r20);     // Catch: Throwable -> L54 IOException -> L56
        if (r21 <= 0) goto L53;
        r3.write(r20, 0, r21);     // Catch: Throwable -> L54 IOException -> L56
        goto L50
    L53:
        r4.close();     // Catch: Throwable -> L54 IOException -> L56
        r7.close();     // Catch: Throwable -> L54 IOException -> L56
        A0A(r17, r10);     // Catch: Throwable -> L54 IOException -> L56
    L60:
        e = e;
    L58:
        th = th;
        goto L114
    L64:
        e = e;
    L62:
        th = th;
    L68:
        e = e;
    L66:
        th = th;
    L70:
        A09(r17, A00(r17));     // Catch: IOException -> L91 Throwable -> L111
        if (r9 <= 0) goto L73;
        r17.A07().A9a(A02(271, 10, 103), C8A.A2W, new C8B(A02(138, 15, 64), A02(367, 16, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY) + r9));     // Catch: IOException -> L91 Throwable -> L111
    L73:
        if (r15 != null) goto L141;
    L75:
        if (r8 == null) goto L77;
        r8.close();     // Catch: IOException -> L85 Throwable -> L130
    L77:
        if (r5 == null) goto L79;
        r5.close();     // Catch: IOException -> L85 Throwable -> L130
    L79:
        if (r3 == null) goto L81;
        r3.close();     // Catch: IOException -> L85 Throwable -> L130
    L81:
        if (r4 == null) goto L83;
        r4.close();     // Catch: IOException -> L85 Throwable -> L130
    L83:
        if (r7 == null) goto L87;
        r7.close();     // Catch: IOException -> L85 Throwable -> L130
    L85:
        e = move-exception;
        r17.A07().A3c(e);     // Catch: Throwable -> L130
    L87:
        A06.clear();     // Catch: Throwable -> L130
        A05.clear();     // Catch: Throwable -> L130
        monitor-exit(r16);     // Catch: Throwable -> L130
        return true;
    L141:
        r15.close();     // Catch: IOException -> L85 Throwable -> L130
    L130:
        th = move-exception;
        throw th;
    L91:
        e = e;
    L111:
        th = th;
        goto L114
    }

    static {
        A02 = new String[]{"TEIgz1GSUxi0w6HxI", "WqDufwBE7AlvD41n6qdN4YbCXU2LtDad", "95AkSvnB6didgYS0", "q9Pm9O4XheyxpjJIaV85netzFUNpUTJ1", "laKi0sQOm1cRNFPmXQKezZzTFfBBOlTJ", "R9By8R7rHrFXxi8d0eZrOpOQKJFwFXXr", "DNKj97yZe49oXEmfRz7aINNiwqbkjDQZ", "HsAQREGxpVIGFVt11mTJ2r8ajNtMZb1h"};
        A06();
        A04 = C8C.class.getName();
        A03 = new Object();
        A06 = Collections.synchronizedSet(new HashSet());
        A05 = Collections.synchronizedMap(new HashMap());
        A00 = new AtomicInteger();
    }

    public C8C() {
    }

    public static int A00(Context r5) {
        return r5.getSharedPreferences(ProcessUtils.getProcessSpecificName(A02(65, 10, 79), r5), 0).getInt(A02(75, 10, 19), 0) - A06.size();
    }

    public static JSONArray A03(C31087f r1) {
        return A04(r1, -1);
    }

    public static JSONObject A05(C8E r5) throws JSONException {
        JSONObject r4 = new JSONObject();
        String r3 = UUID.randomUUID().toString();
        r4.put(A02(343, 2, 126), r3);
        r4.put(A02(406, 4, 93), r5.A03());
        String r6 = C3438Lf.A02(r5.A01());
        r4.put(A02(402, 4, 127), r6);
        String r7 = C3438Lf.A02(r5.A00());
        r4.put(A02(355, 12, 71), r7);
        r4.put(A02(345, 10, 113), r5.A02());
        if (r5.A04() == null) goto L7;
        JSONObject r8 = new JSONObject(r5.A04());
    L5:
        r4.put(A02(267, 4, 64), r8);
        String r9 = String.valueOf(0);
        r4.put(A02(260, 7, 27), r9);
        return r4;
    L7:
        r8 = new JSONObject();
        goto L5
    }

    public static void A07(Context r5) {
        Object r4 = A03;
        monitor-enter(r4);
        File r0 = new File(r5.getFilesDir(), ProcessUtils.getProcessSpecificName(A02(281, 9, 51), r5));     // Catch: Throwable -> L10
        if (r0.exists() == false) goto L7;
        r0.delete();     // Catch: Throwable -> L10
    L7:
        A09(r5, 0);     // Catch: Throwable -> L10
        A06.clear();     // Catch: Throwable -> L10
        A05.clear();     // Catch: Throwable -> L10
        monitor-exit(r4);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public static void A08(Context r5) {
        A09(r5, r5.getSharedPreferences(ProcessUtils.getProcessSpecificName(A02(65, 10, 79), r5), 0).getInt(A02(75, 10, 19), 0) + 1);
    }

    public static void A09(Context r5, int r6) {
        int r4 = 0;
        SharedPreferences sharedPreferences = r5.getSharedPreferences(ProcessUtils.getProcessSpecificName(A02(65, 10, 79), r5), 0);
        SharedPreferences.Editor r3 = sharedPreferences.edit();
        if (r6 >= 0) goto L6;
    L4:
        r3.putInt(A02(75, 10, 19), r4).apply();
        return;
    L6:
        r4 = r6;
        goto L4
    }

    public static void A0A(C31087f r2, String r3) {
        File r1 = new File(r2.getFilesDir(), r3);
        if (r1.exists() == true) goto L5;
        return;
    L5:
        if (r1.delete() == true) goto L9;
        r2.A07().A3c(new RuntimeException(A02(47, 18, 49)));
        return;
    }

    public static void A0B(C3779Ym r5, String r6) {
        Map<String, Integer> r4 = A05;
        Integer r0 = r4.get(r6);
        if (r0 == null) goto L5;
        r4.remove(r6);
    L8:
        r4.put(r6, Integer.valueOf(r0.intValue() + 1));
        return;
    L5:
        if (r5.A04().A8z() == false) goto L7;
        Log.e(A04, A02(189, 66, 74));
    L7:
        r0 = 0;
        goto L8
    }

    public static void A0C(C8E r8, C31087f r9) {
        if (r8 == null) goto L27;
        if (r9 == null) goto L30;
        Object r7 = A03;
        monitor-enter(r7);
        String r4 = ProcessUtils.getProcessSpecificName(A02(281, 9, 51), r9);     // Catch: Exception -> L20 Throwable -> L24
        File r0 = new File(r9.getFilesDir(), r4);     // Catch: Exception -> L20 Throwable -> L24
        if (r0.exists() == false) goto L19;
        int debugLogFileSizeLimit = Ij.A07(r9);     // Catch: Exception -> L20 Throwable -> L24
        long r1 = r0.length();     // Catch: Exception -> L20 Throwable -> L24
        if (debugLogFileSizeLimit <= 0) goto L19;
        if (r1 <= debugLogFileSizeLimit) goto L19;
        boolean r3 = r0.delete();     // Catch: Exception -> L20 Throwable -> L24
        A09(r9, 0);     // Catch: Exception -> L20 Throwable -> L24
        A06.clear();     // Catch: Exception -> L20 Throwable -> L24
        A05.clear();     // Catch: Exception -> L20 Throwable -> L24
        if (r3 == false) goto L18;
        Map<String, String> r5 = r9.A03().A4n();     // Catch: Exception -> L20 Throwable -> L24
        r5.put(A02(383, 7, 62), A02(271, 10, 103));     // Catch: Exception -> L20 Throwable -> L24
        r5.put(A02(390, 12, 68), String.valueOf(2401));     // Catch: Exception -> L20 Throwable -> L24
        A01(A02(LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, 36, 51) + r1 + A02(1, 15, 15) + A00.getAndIncrement(), r9, r5);     // Catch: Exception -> L20 Throwable -> L24
        monitor-exit(r7);     // Catch: Throwable -> L24
        return;
    L18:
        String processSpecificName = A02(85, 17, 19);     // Catch: Exception -> L20 Throwable -> L24
        Log.e(processSpecificName, A02(16, 31, 0));     // Catch: Exception -> L20 Throwable -> L24
    L19:
        JSONObject r2 = A05(r8);     // Catch: Exception -> L20 Throwable -> L24
        FileOutputStream outputStream = r9.openFileOutput(r4, 32768);     // Catch: Exception -> L20 Throwable -> L24
        outputStream.write((r2.toString() + A02(0, 1, 113)).getBytes());     // Catch: Exception -> L20 Throwable -> L24
        outputStream.close();     // Catch: Exception -> L20 Throwable -> L24
        A08(r9);     // Catch: Exception -> L20 Throwable -> L24
    L22:
        monitor-exit(r7);     // Catch: Throwable -> L24
        return;
    L20:
        e = move-exception;
        r9.A07().A3c(e);     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        throw th;
    L30:
        return;
    }

    public static void A0D(String r1) {
        A05.remove(r1);
        A06.add(r1);
    }

    public static void A0E(String r5, int r6) {
        if (A06.contains(r5) == true) goto L14;
        Map<String, Integer> r4 = A05;
        boolean r3 = r4.containsKey(r5);
        if (A02[7].charAt(23) == 'F') goto L12;
        A02[6] = "rEqe91lv7lznGuMpeMm8YlOivWfc8wjs";
        if (r3 == false) goto L9;
        r4.remove(r5);
    L9:
        r4.put(r5, Integer.valueOf(r6));
        return;
    L12:
        throw new RuntimeException();
    L14:
        throw new RuntimeException(A02(290, 53, 65));
    }

    public static boolean A0F(C31087f r3) {
        if (Ij.A0O(r3) == true) goto L5;
        boolean r4 = A0G(r3);
        String[] r2 = A02;
        String r1 = r2[0];
        String r0 = r2[5];
        if (r1.length() == r0.length()) goto L11;
        String[] r5 = A02;
        r5[3] = "3ABJ1YchwKShiC4YrWnTlA0erUDCQvCN";
        r5[1] = "wuaZskSkctYpKQ1vHIoiu3NDqUJM9HRQ";
        return r4;
    L11:
        throw new RuntimeException();
    L5:
        return A0H(r3);
    }

    public static boolean A0I(String r1) {
        if (A06.contains(r1) == false) goto L5;
    L6:
        return true;
    L5:
        if (A05.containsKey(r1) == true) goto L6;
        return false;
    }
}
