package com.apm.insight.l;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.apm.insight.nativecrash.NativeImpl;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public final class v {
    private static final StackTraceElement a = null;

    public static class a {
        public int a;
        public int b;

        public a(int r1, int r2) {
            this.a = r1;
            this.b = r2;
        }

        public JSONObject a() {
            JSONObject r0 = new JSONObject();
            r0.put("start", this.a);     // Catch: Throwable -> L5
            r0.put("end", this.b);     // Catch: Throwable -> L5
        L4:
            return r0;
        }
    }

    static {
        a = new StackTraceElement("", "", "", 0);
    }

    public static String a(String r8) {
        BufferedReader r1 = null;
        if (TextUtils.isEmpty(r8) == false) goto L5;
        return null;
    L5:
        File r0 = new File(r8);
        if (r0.exists() == true) goto L8;
        return null;
    L8:
        LinkedList r9 = new LinkedList();
        LinkedList r2 = new LinkedList();
        StringBuilder r3 = new StringBuilder();
        int r5 = 0;
        BufferedReader r6 = new BufferedReader(new FileReader(r0));     // Catch: Throwable -> L34
        int r4 = 0;
    L35:
        String r7 = r6.readLine();     // Catch: Throwable -> L22
        if (r7 == null) goto L21;
        if (r4 > 256) goto L16;
        r9.add(r7);     // Catch: Throwable -> L22
        r3.append(r7);     // Catch: Throwable -> L22
        r3.append('\n');     // Catch: Throwable -> L22
    L20:
        r4 = r4 + 1;
        goto L35
    L16:
        r2.add(r7);     // Catch: Throwable -> L22
        if (r2.size() <= 256) goto L20;
        r2.poll();     // Catch: Throwable -> L22
        r5 = r5 + 1;
        goto L20
    L21:
        k.a(r6);
    L25:
        if (r2.isEmpty() == true) goto L33;
        if (r5 == 0) goto L28;
        r3.append("\t... skip ");
        r3.append(r5);
        r3.append(" lines\n");
    L28:
        Iterator r10 = r2.iterator();
    L30:
        if (r10.hasNext() == false) goto L33;
        r3.append((String) r10.next());
        r3.append('\n');
    L33:
        return r3.toString();
    L22:
        r1 = r6;
    L23:
        k.a(r1);
        goto L25
    }

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    @NonNull
    public static String a(@NonNull Throwable r2) {
        StringWriter r0 = new StringWriter();
        PrintWriter r1 = new PrintWriter(r0);
        a(r2, r1);     // Catch: Throwable -> L6
        String r3 = r0.toString();     // Catch: Throwable -> L6
        r1.close();
        return r3;
    L7:
        r1.close();
        return "";
    }

    @NonNull
    public static String a(@NonNull Throwable r2, Thread r3, PrintStream r4, e.a r5) {
        MessageDigest r0 = MessageDigest.getInstance("MD5");     // Catch: Throwable -> L5
    L6:
        e r1 = new e(r4, r0, r5);
        a(r2, r1);     // Catch: Throwable -> L13
    L8:
        r1.close();
        if (r0 != null) goto L11;
        return null;
    L11:
        return a(r0.digest());
    L5:
        r0 = null;
        goto L6
    }

    private static String a(byte[] r8) {
        if (r8 != null) goto L4;
        return "";
    L4:
        if (r8.length <= 0) goto L14;
        char[] r0 = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        char[] r1 = new char[r8.length * 2];
        int r2 = r8.length;
        int r3 = 0;
        int r4 = 0;
    L7:
        if (r3 >= r2) goto L10;
        byte r5 = r8[r3];
        int r6 = r4 + 1;
        r1[r4] = r0[(r5 >>> 4) & 15];
        r4 = r6 + 1;
        r1[r6] = r0[r5 & 15];
        r3 = r3 + 1;
        goto L7
    L10:
        return new String(r1);
    L14:
        return "";
    }

    public static String a(StackTraceElement[] r4) {
        StringBuilder r0 = new StringBuilder();
        int r1 = r4.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L6;
        a(r4[r2], r0);
        r2 = r2 + 1;
        goto L3
    L6:
        return r0.toString();
    }

    public static StringBuilder a(StackTraceElement r2, StringBuilder r3) {
        String r0 = r2.getClassName();
        r3.append("  at ");
        r3.append(r0);
        r3.append(".");
        r3.append(r2.getMethodName());
        r3.append("(");
        r3.append(r2.getFileName());
        r3.append(":");
        r3.append(r2.getLineNumber());
        r3.append(")\n");
        return r3;
    }

    public static JSONArray a(StackTraceElement[] r5, String[] r6) {
        a r0 = new a(-1, -1);
        JSONArray r2 = new JSONArray();
        int r3 = 0;
    L4:
        if (r3 >= r5.length) goto L15;
        if (r0.a != (-1)) goto L11;
        if (a(r5[r3].getClassName(), r6) == false) goto L13;
        r0.a = r3;
        r0.b = r3;
    L13:
        r3 = r3 + 1;
        goto L4
    L11:
        if (a(r5[r3].getClassName(), r6) == true) goto L13;
        r0.b = r3;
        r2.put(r0.a());
        r0 = new a(-1, -1);
        goto L13
    L15:
        if (r0.a == (-1)) goto L17;
        r0.b = r5.length;
        r2.put(r0.a());
    L17:
        return r2;
    }

    public static JSONArray a(String[] r5, String[] r6) {
        a r0 = new a(-1, -1);
        JSONArray r2 = new JSONArray();
        int r3 = 0;
    L4:
        if (r3 >= r5.length) goto L15;
        if (r0.a != (-1)) goto L11;
        if (a(r5[r3], r6) == false) goto L13;
        r0.a = r3;
        r0.b = r3;
    L13:
        r3 = r3 + 1;
        goto L4
    L11:
        if (a(r5[r3], r6) == true) goto L13;
        r0.b = r3;
        r2.put(r0.a());
        r0 = new a(-1, -1);
        goto L13
    L15:
        if (r0.a == (-1)) goto L17;
        r0.b = r5.length;
        r2.put(r0.a());
    L17:
        return r2;
    }

    private static void a(StackTraceElement r3, int r4) {
        a("\tat ", r4);     // Catch: Throwable -> L21
        a(r3.getClassName(), r4);     // Catch: Throwable -> L21
        a(".", r4);     // Catch: Throwable -> L21
        a(r3.getMethodName(), r4);     // Catch: Throwable -> L21
        if (r3.isNativeMethod() == false) goto L8;
        String r5 = "(Native Method)";
    L5:
        a(r5, r4);     // Catch: Throwable -> L21
    L19:
        a("\n", r4);     // Catch: Throwable -> L21
        return;
    L8:
        if (r3.getFileName() == null) goto L16;
        if (r3.getLineNumber() < 0) goto L14;
        a("(", r4);     // Catch: Throwable -> L21
        a(r3.getFileName(), r4);     // Catch: Throwable -> L21
        a(":", r4);     // Catch: Throwable -> L21
        String r6 = String.valueOf(r3.getLineNumber());     // Catch: Throwable -> L21
    L13:
        a(r6, r4);     // Catch: Throwable -> L21
        a(")", r4);     // Catch: Throwable -> L21
        goto L19
    L14:
        a("(", r4);     // Catch: Throwable -> L21
        r6 = r3.getFileName();     // Catch: Throwable -> L21
        goto L13
    L16:
        if (r3.getLineNumber() < 0) goto L18;
        a("(Unknown Source:", r4);     // Catch: Throwable -> L21
        r6 = String.valueOf(r3.getLineNumber());     // Catch: Throwable -> L21
        goto L13
    L18:
        r5 = "(Unknown Source)";
    }

    private static void a(String r0, int r1) {
        NativeImpl.a(r1, r0);
    }

    public static void a(@NonNull Throwable r0, int r1) {
        c(r0, r1);     // Catch: Throwable -> L4
        return;
    }

    private static void a(Throwable r5, int r6, String r7, String r8) {
        StackTraceElement[] r0 = r5.getStackTrace();
        NativeImpl.a(r6, r8);     // Catch: Throwable -> L14
        NativeImpl.a(r6, r7);     // Catch: Throwable -> L14
    L4:
        b(r5, r6);
        int r9 = r0.length;
        int r1 = 0;
        int r2 = 0;
    L5:
        if (r2 >= r9) goto L7;
        a(r0[r2], r6);
        r2 = r2 + 1;
        goto L5
    L7:
        Throwable[] r10 = r5.getSuppressed();
        int r3 = r10.length;
    L8:
        if (r1 >= r3) goto L10;
        a(r10[r1], r6, "Suppressed: ", r8 + "\t");
        r1 = r1 + 1;
        goto L8
    L10:
        Throwable r11 = r5.getCause();
        if (r11 == null) goto L19;
        a(r11, r6, "Caused by: ", r8);
        return;
    }

    private static void a(Throwable r12, PrintWriter r13) {
        if (r12 == null) goto L36;
        if (r13 == null) goto L38;
        Set r0 = Collections.newSetFromMap(new IdentityHashMap());
        r0.add(r12);
        r13.println(r12);
        StackTraceElement[] r8 = r12.getStackTrace();
        if (r8.length <= 384) goto L8;
        boolean r1 = true;
    L9:
        int r2 = r8.length;
        int r4 = 0;
        int r5 = 0;
    L11:
        if (r4 >= r2) goto L18;
        StackTraceElement r7 = r8[r4];
        if (r1 == false) goto L17;
        if (r5 <= 256) goto L17;
        StringBuilder r3 = new StringBuilder();
        r3.append("\t... skip ");
        r3.append((r8.length - r5) - 128);
        r3.append(" lines");
        r13.println(r3.toString());
    L17:
        r13.println("\tat " + r7);
        r5 = r5 + 1;
        r4 = r4 + 1;
    L18:
        if (r1 == false) goto L23;
        int r6 = r8.length - 128;
    L21:
        if (r6 >= r8.length) goto L23;
        r13.println("\tat " + r8[r6]);
        r6 = r6 + 1;
    L23:
        Throwable[] r9 = r12.getSuppressed();
        int r10 = r9.length;
        int r11 = 0;
    L24:
        if (r11 >= r10) goto L26;
        a(r9[r11], r13, r8, "Suppressed: ", "\t", r0, TJ.FLAG_FORCESSE3);
        r11 = r11 + 1;
        goto L24
    L26:
        Throwable r14 = r12.getCause();
        if (r14 == null) goto L37;
        a(r14, r13, r8, "Caused by: ", "", r0, TJ.FLAG_FORCESSE3);
        return;
    L37:
        return;
    L8:
        r1 = false;
        goto L9
    L38:
        return;
    }

    private static void a(Throwable r9, PrintWriter r10, StackTraceElement[] r11, String r12, String r13, Set<Throwable> r14, int r15) {
        if (r14.contains(r9) == false) goto L5;
        r10.println("\t[CIRCULAR REFERENCE:" + r9 + "]");
        return;
    L5:
        r14.add(r9);
        StackTraceElement[] r16 = r9.getStackTrace();
        if (r16.length <= r15) goto L8;
        boolean r0 = true;
    L9:
        r10.println(r13 + r12 + r9);
        int r17 = r16.length;
        int r2 = 0;
        int r3 = 0;
    L11:
        if (r2 >= r17) goto L17;
        StackTraceElement r5 = r16[r2];
        if (r0 == false) goto L16;
        if (r3 <= r15) goto L16;
        r10.println("\t... skip " + ((r16.length - r3) - (r15 / 2)) + " lines");
    L16:
        r10.println("\tat " + r5);
        r3 = r3 + 1;
        r2 = r2 + 1;
    L17:
        if (r0 == false) goto L22;
        int r18 = r16.length - (r15 / 2);
    L20:
        if (r18 >= r16.length) goto L22;
        r10.println("\tat " + r16[r18]);
        r18 = r18 + 1;
    L22:
        Throwable[] r19 = r9.getSuppressed();
        int r7 = r19.length;
        int r8 = 0;
    L24:
        if (r8 >= r7) goto L30;
        Throwable r1 = r19[r8];
        String r4 = r13 + "\t";
        int r6 = r15 / 2;
        if (r6 <= 10) goto L28;
        int r20 = r6;
    L29:
        a(r1, r10, r16, "Suppressed: ", r4, r14, r20);
        r8 = r8 + 1;
        goto L24
    L28:
        r20 = 10;
        goto L29
    L30:
        Throwable r21 = r9.getCause();
        if (r21 == null) goto L47;
        int r110 = r15 / 2;
        if (r110 <= 10) goto L35;
        int r22 = r110;
    L36:
        a(r21, r10, r16, "Caused by: ", r13, r14, r22);
        return;
    L35:
        r22 = 10;
        goto L36
    L47:
        return;
    L8:
        r0 = false;
        goto L9
    }

    private static void a(Throwable r12, List<StackTraceElement> r13) {
        if (r12 == null) goto L35;
        if (r13 == null) goto L37;
        Set r0 = Collections.newSetFromMap(new IdentityHashMap());
        r0.add(r12);
        r13.add(a);
        StackTraceElement[] r8 = r12.getStackTrace();
        if (r8.length <= 384) goto L8;
        boolean r1 = true;
    L9:
        int r2 = r8.length;
        int r4 = 0;
        int r5 = 0;
    L10:
        if (r4 >= r2) goto L17;
        StackTraceElement r6 = r8[r4];
        if (r1 == false) goto L16;
        if (r5 <= 256) goto L16;
        r13.add(a);
    L16:
        r13.add(r6);
        r5 = r5 + 1;
        r4 = r4 + 1;
    L17:
        if (r1 == false) goto L22;
        int r3 = r8.length - 128;
    L20:
        if (r3 >= r8.length) goto L22;
        r13.add(r8[r3]);
        r3 = r3 + 1;
    L22:
        Throwable[] r9 = r12.getSuppressed();
        int r10 = r9.length;
        int r11 = 0;
    L23:
        if (r11 >= r10) goto L25;
        a(r9[r11], r13, r8, "Suppressed: ", "\t", r0, TJ.FLAG_FORCESSE3);
        r11 = r11 + 1;
        goto L23
    L25:
        Throwable r7 = r12.getCause();
        if (r7 == null) goto L36;
        a(r7, r13, r8, "Caused by: ", "", r0, TJ.FLAG_FORCESSE3);
        return;
    L36:
        return;
    L8:
        r1 = false;
        goto L9
    L37:
        return;
    }

    private static void a(Throwable r9, List<StackTraceElement> r10, StackTraceElement[] r11, String r12, String r13, Set<Throwable> r14, int r15) {
        if (r14.contains(r9) == false) goto L5;
        r10.add(a);
        return;
    L5:
        r14.add(r9);
        StackTraceElement[] r16 = r9.getStackTrace();
        if (r16.length <= r15) goto L8;
        boolean r17 = true;
    L9:
        r10.add(a);
        int r1 = r16.length;
        int r2 = 0;
        int r3 = 0;
    L10:
        if (r2 >= r1) goto L16;
        StackTraceElement r4 = r16[r2];
        if (r17 == false) goto L15;
        if (r3 <= r15) goto L15;
        r10.add(a);
    L15:
        r10.add(r4);
        r3 = r3 + 1;
        r2 = r2 + 1;
    L16:
        if (r17 == false) goto L21;
        int r18 = r16.length - (r15 / 2);
    L19:
        if (r18 >= r16.length) goto L21;
        r10.add(r16[r18]);
        r18 = r18 + 1;
    L21:
        Throwable[] r19 = r9.getSuppressed();
        int r7 = r19.length;
        int r8 = 0;
    L23:
        if (r8 >= r7) goto L29;
        Throwable r5 = r19[r8];
        String r6 = r13 + "\t";
        int r20 = r15 / 2;
        if (r20 <= 10) goto L27;
        int r21 = r20;
    L28:
        a(r5, r10, r16, "Suppressed: ", r6, r14, r21);
        r8 = r8 + 1;
        goto L23
    L27:
        r21 = 10;
        goto L28
    L29:
        Throwable r22 = r9.getCause();
        if (r22 == null) goto L46;
        int r110 = r15 / 2;
        if (r110 <= 10) goto L34;
        int r23 = r110;
    L35:
        a(r22, r10, r16, "Caused by: ", r13, r14, r23);
        return;
    L34:
        r23 = 10;
        goto L35
    L46:
        return;
    L8:
        r17 = false;
        goto L9
    }

    public static boolean a(String r4, String[] r5) {
        if (r5 != null) goto L5;
    L14:
        return false;
    L5:
        if (TextUtils.isEmpty(r4) == true) goto L14;
        int r1 = r5.length;
        int r2 = 0;
    L8:
        if (r2 >= r1) goto L14;
        if (r4.contains(r5[r2]) == true) goto L11;
        r2 = r2 + 1;
        goto L8
    L11:
        return true;
    }

    @Nullable
    public static JSONObject b(String r16) {
        Map<Thread, StackTraceElement[]> r4 = Thread.getAllStackTraces();     // Catch: Throwable -> L33
        JSONObject r5 = new JSONObject();     // Catch: Throwable -> L33
        if (r4 != null) goto L6;
        return null;
    L6:
        r5.put("thread_all_count", r4.size());     // Catch: Throwable -> L33
        JSONArray r6 = new JSONArray();     // Catch: Throwable -> L33
        Iterator<Map.Entry<Thread, StackTraceElement[]>> r7 = r4.entrySet().iterator();     // Catch: Throwable -> L33
    L8:
        if (r7.hasNext() == false) goto L31;
        Map.Entry<Thread, StackTraceElement[]> r8 = r7.next();     // Catch: Throwable -> L33
        JSONObject r9 = new JSONObject();     // Catch: Throwable -> L33
        Thread r10 = r8.getKey();     // Catch: Throwable -> L33
        String r11 = r10.getName();     // Catch: Throwable -> L33
        if (c(r11) == true) goto L8;
        if (r16 == null) goto L19;
        if (r16.equals(r11) == true) goto L8;
        if (r11.startsWith(r16) == true) goto L8;
        if (r11.endsWith(r16) == true) goto L8;
    L19:
        r9.put(CrashHianalyticsData.THREAD_NAME, r10.getName() + "(" + r10.getId() + ")");     // Catch: Throwable -> L33
        StackTraceElement[] r12 = r8.getValue();     // Catch: Throwable -> L33
        if (r12 == null) goto L28;
        JSONArray r13 = new JSONArray();     // Catch: Throwable -> L33
        int r14 = r12.length;     // Catch: Throwable -> L33
        int r15 = 0;
    L22:
        if (r15 >= r14) goto L24;
        StackTraceElement r17 = r12[r15];     // Catch: Throwable -> L33
        r13.put(r17.getClassName() + "." + r17.getMethodName() + "(" + r17.getLineNumber() + ")");     // Catch: Throwable -> L33
        r15 = r15 + 1;     // Catch: Throwable -> L33
        goto L22
    L24:
        r9.put("thread_stack", r13);     // Catch: Throwable -> L33
        if (r13.length() > 0) goto L28;
        boolean r18 = false;
    L29:
        if (r18 == false) goto L8;
        r6.put(r9);     // Catch: Throwable -> L33
    L28:
        r18 = true;
        goto L29
    L31:
        r5.put("thread_stacks", r6);     // Catch: Throwable -> L33
        return r5;
    L33:
        return null;
    }

    private static void b(Throwable r1, int r2) {
        r1.getClass();
        String r0 = r1.getLocalizedMessage();
        a(r1.getClass().getName(), r2);     // Catch: Throwable -> L8
        if (r0 == null) goto L6;
        a(": ", r2);     // Catch: Throwable -> L8
        a(r0, r2);     // Catch: Throwable -> L8
    L6:
        a("\n", r2);     // Catch: Throwable -> L8
        return;
    }

    public static StackTraceElement[] b(@NonNull Throwable r1) {
        ArrayList r0 = new ArrayList();
        a(r1, r0);     // Catch: Throwable -> L6
    L5:
        return (StackTraceElement[]) r0.toArray(new StackTraceElement[r0.size()]);
    }

    private static void c(Throwable r6, int r7) {
        if (r6 == null) goto L17;
        if (r7 <= 0) goto L19;
        b(r6, r7);
        StackTraceElement[] r0 = r6.getStackTrace();
        int r1 = r0.length;
        int r2 = 0;
        int r3 = 0;
    L6:
        if (r3 >= r1) goto L8;
        a(r0[r3], r7);
        r3 = r3 + 1;
        goto L6
    L8:
        Throwable[] r4 = r6.getSuppressed();
        int r5 = r4.length;
    L9:
        if (r2 >= r5) goto L11;
        a(r4[r2], r7, "Suppressed: ", "\t");
        r2 = r2 + 1;
        goto L9
    L11:
        Throwable r8 = r6.getCause();
        if (r8 == null) goto L18;
        a(r8, r7, "Caused by: ", "");
        return;
    L18:
        return;
    L19:
        return;
    }

    private static boolean c(String r4) {
        Set<String> r0 = j.a();
        if (r0.contains(r4) == true) goto L21;
        Iterator<String> r1 = r0.iterator();
    L7:
        if (r1.hasNext() == false) goto L13;
        String r2 = r1.next();
        if (TextUtils.isEmpty(r4) == true) goto L7;
        if (r4.startsWith(r2) == false) goto L7;
        return true;
    L13:
        return false;
    L21:
        return true;
    }

    public static boolean c(Throwable r3) {
        if (r3 != null) goto L5;
        return false;
    L5:
        int r1 = 0;
    L6:
        if (r3 == null) goto L16;
        if ((r3 instanceof OutOfMemoryError) == true) goto L9;
        if (r1 > 20) goto L13;
        r1 = r1 + 1;     // Catch: Throwable -> L17
        r3 = r3.getCause();     // Catch: Throwable -> L17
    L13:
        return false;
    L9:
        return true;
    L16:
        return false;
    }

    public static boolean d(Throwable r5) {
        if (r5 != null) goto L5;
        return false;
    L5:
        int r1 = 0;
    L6:
        if (r5 == null) goto L21;
        if ((r5 instanceof OutOfMemoryError) == false) goto L16;
        if (r5.getMessage().contains("allocate") == true) goto L14;
        if (r5.getMessage().contains("thrown") == false) goto L16;
    L14:
        return true;
    L16:
        if (r1 > 20) goto L17;
        r1 = r1 + 1;     // Catch: Throwable -> L20
        r5 = r5.getCause();     // Catch: Throwable -> L20
        goto L6
    L17:
        return false;
    L20:
        return true;
    L21:
        return false;
    }
}
