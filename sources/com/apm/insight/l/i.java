package com.apm.insight.l;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.apm.insight.CrashType;
import com.apm.insight.entity.Header;
import com.apm.insight.nativecrash.NativeImpl;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import okio.Segment;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class i {
    public static com.apm.insight.entity.a a(File r17, boolean r18) {
        com.apm.insight.entity.a r1 = new com.apm.insight.entity.a();
        String r3 = "InvalidStack.NoStackAvailable: Catch a OOM Exception without stack.\n";
        if (r17.exists() == true) goto L77;
        if (r18 == true) goto L74;
    L73:
        r3 = "InvalidStack.NoStackAvailable: Catch a crash not OOM without stack.\n";
    L74:
        String r0 = null;
        String r5 = null;
    L75:
        r1.a(RemoteMessageConst.DATA, r3);
        r1.a("process_name", r5);
        r1.a("crash_thread_name", r0);
        r1.a("isOOM", Boolean.valueOf(r18));
        return r1;
    L77:
        String r2 = a(r17.getAbsolutePath(), "\n");     // Catch: IOException -> L6
    L8:
        if (TextUtils.isEmpty(r2) == false) goto L11;
        if (r18 == false) goto L73;
    L11:
        String[] r4 = r2.split("\n");
        ArrayList r6 = new ArrayList();
        StringBuilder r7 = new StringBuilder();
        StringBuilder r8 = new StringBuilder();
        int r9 = r4.length;
        int r11 = 0;
        boolean r12 = false;
        boolean r13 = false;
    L13:
        if (r11 >= r9) goto L30;
        String r15 = r4[r11];
        if (r12 == false) goto L17;
    L19:
        if (r13 == false) goto L21;
    L23:
        if (r13 == false) goto L25;
        r8.append(r15);
        r8.append("\n");
    L28:
        r11 = r11 + 1;
        goto L13
    L25:
        if (r12 == false) goto L27;
        r7.append(r15);
        r7.append("\n");
        goto L28
    L27:
        r6.add(r15);
        goto L28
    L21:
        if (r15.startsWith("err:") == false) goto L23;
        r13 = true;
        goto L28
    L17:
        if (r15.startsWith("stack:") == false) goto L19;
        r12 = true;
        goto L28
    L30:
        if (r6.size() < 1) goto L32;
        String r10 = (String) r6.get(0);
    L34:
        if (r6.size() < 2) goto L36;
        String r14 = (String) r6.get(1);
    L38:
        if (r6.size() < 3) goto L40;
        String r16 = (String) r6.get(2);
    L42:
        if (r6.size() < 4) goto L44;
        String r19 = (String) r6.get(3);
    L45:
        if (r12 == false) goto L50;
        if (r7.length() <= 0) goto L50;
        String r20 = r7.toString();
    L66:
        if (r13 == true) goto L68;
    L70:
        r3 = r20;
        r5 = r10;
        r0 = r19;
        goto L75
    L68:
        if (r8.length() <= 0) goto L70;
        r20 = r20 + "\nCaused by: InvalidStack.CrashWhenWriteStack: Npth error when dumpping the stack:\n" + r8;
    L50:
        if (r16 == null) goto L56;
        StringBuilder r21 = new StringBuilder();
        r21.append(r16);
        r21.append("\nCaused by: ");
        if (r18 == true) goto L55;
        r3 = "InvalidStack.NoStackAvailable: Catch a crash not OOM without stack.\n";
    L55:
        r21.append(r3);
        r20 = r21.toString();
        goto L66
    L56:
        if (r14 == null) goto L62;
        StringBuilder r22 = new StringBuilder();
        r22.append(r14);
        r22.append("\nCaused by: ");
        if (r18 == true) goto L61;
        r3 = "InvalidStack.NoStackAvailable: Catch a crash not OOM without stack.\n";
    L61:
        r22.append(r3);
        r20 = r22.toString();
        goto L66
    L62:
        if (r18 == true) goto L65;
        r3 = "InvalidStack.NoStackAvailable: Catch a crash not OOM without stack.\n";
    L65:
        r20 = r3;
        goto L66
    L44:
        r19 = null;
        goto L45
    L40:
        r16 = null;
        goto L42
    L36:
        r14 = null;
        goto L38
    L32:
        r10 = null;
    L6:
        r2 = null;
        goto L8
    }

    public static com.apm.insight.entity.e a(File r6, CrashType r7) {
        com.apm.insight.entity.a r1 = d(r6);
        String r8 = r6.getName();
        String r9 = r8.substring(r8.lastIndexOf(95) + 1);
        JSONObject r2 = r1.h().optJSONObject("header");
        if (r2.optString("unique_key", null) == null) goto L13;
    L7:
        com.apm.insight.entity.e r10 = new com.apm.insight.entity.e();
        if (r7 != CrashType.LAUNCH) goto L10;
        String r11 = com.apm.insight.k.e.e();
    L11:
        r10.a(r11);
        r10.a(r1.h());
        r10.a(com.apm.insight.k.e.a());
        return r10;
    L10:
        r11 = com.apm.insight.k.e.c();
        goto L11
    L13:
        r2.put("unique_key", "android_" + com.apm.insight.i.c().a() + "_" + r9 + "_" + CrashType.LAUNCH);     // Catch: Throwable -> L6
        goto L7
    }

    public static String a(File r2, String r3) {
        return a(r2, r3, -1);
    }

    public static String a(File r5, String r6, long r7) {
        StringBuilder r0 = new StringBuilder();
        BufferedReader r1 = null;
        BufferedReader r2 = new BufferedReader(new FileReader(r5));     // Catch: Throwable -> L19
        if (r7 <= 0) goto L7;
        r2.skip(r7);     // Catch: Throwable -> L17
        r2.readLine();     // Catch: Throwable -> L17
    L17:
        th = th;
        r1 = r2;
    L20:
        k.a(r1);
        throw th;
    L7:
        String r8 = r2.readLine();     // Catch: Throwable -> L17
        if (r8 == null) goto L15;
        if (r0.length() == 0) goto L13;
        if (r6 == null) goto L13;
        r0.append(r6);     // Catch: Throwable -> L17
    L13:
        r0.append(r8);     // Catch: Throwable -> L17
        goto L7
    L15:
        k.a(r2);
        return r0.toString();
    L19:
        th = th;
        goto L20
    }

    public static String a(File r1, String r2, String r3, JSONObject r4, String r5, boolean r6) {
        if (r1.exists() == true) goto L5;
        r1.mkdirs();
    L5:
        File r0 = new File(r1, r2);
        JSONObject r7 = new JSONObject();
        r7.put(RemoteMessageConst.Notification.URL, r3);     // Catch: IOException -> L11 Throwable -> L13
        r7.put("body", r4);     // Catch: IOException -> L11 Throwable -> L13
        if (r5 != null) goto L9;
        r5 = "";
    L9:
        r7.put("dump_file", r5);     // Catch: IOException -> L11 Throwable -> L13
        r7.put("encrypt", r6);     // Catch: IOException -> L11 Throwable -> L13
        a(r0, r7, false);     // Catch: IOException -> L11 Throwable -> L13
    L16:
        return r0.getAbsolutePath();
    L13:
        e = move-exception;
        e.printStackTrace();
        goto L16
    }

    public static String a(File r6, String r7, String r8, JSONObject r9, boolean r10) {
        return a(r6, r7, r8, r9, null, r10);
    }

    public static String a(String r1, String r2) {
        if (TextUtils.isEmpty(r1) == false) goto L7;
        return null;
    L7:
        return a(new File(r1), r2);
    }

    public static JSONArray a(@NonNull File r5, long r6) {
        JSONArray r0 = new JSONArray();
        BufferedReader r1 = null;
        BufferedReader r2 = new BufferedReader(new FileReader(r5));     // Catch: Throwable -> L15
        if (r6 <= 0) goto L7;
        r2.skip(r6);     // Catch: Throwable -> L13
        r2.readLine();     // Catch: Throwable -> L13
    L13:
        th = th;
        r1 = r2;
    L16:
        k.a(r1);
        throw th;
    L7:
        String r7 = r2.readLine();     // Catch: Throwable -> L13
        if (r7 == null) goto L11;
        r0.put(r7);     // Catch: Throwable -> L13
        goto L7
    L11:
        k.a(r2);
        return r0;
    L15:
        th = th;
        goto L16
    }

    public static void a(File r3, File r4) {
        if (r3 == null) goto L36;
        if (r4 == null) goto L47;
        FileInputStream r0 = null;
        r4.getParentFile().mkdirs();     // Catch: Throwable -> L25 Exception -> L27
        FileInputStream r1 = new FileInputStream(r3);     // Catch: Throwable -> L25 Exception -> L27
    L43:
        FileOutputStream r5 = new FileOutputStream(r4);     // Catch: Throwable -> L19 Exception -> L22
    L39:
        byte[] r6 = new byte[Segment.SIZE];     // Catch: Throwable -> L15 Exception -> L17
    L10:
        int r2 = r1.read(r6);     // Catch: Throwable -> L15 Exception -> L17
        if (r2 <= 0) goto L14;
        r5.write(r6, 0, r2);     // Catch: Throwable -> L15 Exception -> L17
    L14:
        k.a(r1);
    L31:
        k.a(r5);
        return;
    L17:
        e = e;
    L24:
        r0 = r1;
    L37:
        e.printStackTrace();     // Catch: Throwable -> L33
        k.a(r0);
    L33:
        th = th;
    L34:
        k.a(r0);
        k.a(r5);
        throw th;
    L15:
        th = th;
    L21:
        r0 = r1;
    L22:
        e = e;
        r5 = null;
    L19:
        th = th;
        r5 = null;
    L27:
        e = e;
        r5 = null;
    L25:
        th = th;
        r5 = null;
        goto L34
    L47:
        return;
    }

    public static void a(@NonNull File r2, @NonNull String r3, boolean r4) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return;
    L5:
        r2.getParentFile().mkdirs();
        FileOutputStream r0 = null;
        FileOutputStream r1 = new FileOutputStream(r2, r4);     // Catch: Throwable -> L12
        r1.write(r3.getBytes());     // Catch: Throwable -> L10
        r1.flush();     // Catch: Throwable -> L10
        k.a(r1);
        return;
    L10:
        th = th;
        r0 = r1;
    L13:
        k.a(r0);
        throw th;
    L12:
        th = th;
        goto L13
    }

    @Nullable
    public static void a(File r3, Map<String, String> r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r4.isEmpty() == true) goto L34;
        FileOutputStream r0 = null;
        Properties r1 = new Properties();     // Catch: Throwable -> L18 IOException -> L20
        FileOutputStream r2 = new FileOutputStream(r3);     // Catch: Throwable -> L18 IOException -> L20
        Iterator<Map.Entry<String, String>> r5 = r4.entrySet().iterator();     // Catch: Throwable -> L14 IOException -> L16
    L10:
        if (r5.hasNext() == false) goto L12;
        Map.Entry<String, String> r6 = r5.next();     // Catch: Throwable -> L14 IOException -> L16
        r1.setProperty(r6.getKey(), r6.getValue());     // Catch: Throwable -> L14 IOException -> L16
        goto L10
    L12:
        r1.store(r2, "no");     // Catch: Throwable -> L14 IOException -> L16
        k.a(r2);
        return;
    L16:
        e = e;
        r0 = r2;
    L21:
        q.b(e);     // Catch: Throwable -> L18
        k.a(r0);
        return;
    L14:
        th = th;
        r0 = r2;
    L24:
        k.a(r0);
        throw th;
    L20:
        e = e;
    L18:
        th = th;
        goto L24
    }

    public static void a(@NonNull File r2, @NonNull JSONArray r3, boolean r4) {
        if (r3 != null) goto L4;
        return;
    L4:
        r2.getParentFile().mkdirs();
        BufferedWriter r5 = null;
        BufferedWriter r0 = new BufferedWriter(new FileWriter(r2));     // Catch: Throwable -> L11
        m.a(r3, r0);     // Catch: Throwable -> L8
        k.a(r0);
        return;
    L8:
        r5 = r0;
    L9:
        k.a(r5);
    }

    public static void a(@NonNull File r2, @NonNull JSONObject r3, boolean r4) {
        if (r3 != null) goto L4;
        return;
    L4:
        r2.getParentFile().mkdirs();
        BufferedWriter r5 = null;
        BufferedWriter r0 = new BufferedWriter(new FileWriter(r2));     // Catch: Throwable -> L11
        m.a(r3, r0);     // Catch: Throwable -> L8
        k.a(r0);
        return;
    L8:
        r5 = r0;
    L9:
        k.a(r5);
    }

    public static void a(OutputStream r3, File... r4) {
        ZipOutputStream r0 = null;
        ZipOutputStream r1 = new ZipOutputStream(r3);     // Catch: Throwable -> L12
        r1.putNextEntry(new ZipEntry("/"));     // Catch: Throwable -> L10
        int r5 = r4.length;     // Catch: Throwable -> L10
        int r2 = 0;
    L5:
        if (r2 >= r5) goto L8;
        a(r1, r4[r2]);     // Catch: Throwable -> L10
        r2 = r2 + 1;
        goto L5
    L8:
        k.a(r1);
        return;
    L10:
        th = th;
        r0 = r1;
    L13:
        k.a(r0);
        throw th;
    L12:
        th = th;
        goto L13
    }

    private static void a(String r3, File r4) {
        ZipOutputStream r0 = null;
        new File(r3).getParentFile().mkdirs();     // Catch: Throwable -> L9
        ZipOutputStream r1 = new ZipOutputStream(new FileOutputStream(r3));     // Catch: Throwable -> L9
        a(r1, r4, "");     // Catch: Throwable -> L7
        k.a(r1);
        return;
    L7:
        th = th;
        r0 = r1;
    L10:
        k.a(r0);
        throw th;
    L9:
        th = th;
        goto L10
    }

    private static void a(ZipOutputStream r3, File r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r4.exists() == false) goto L17;
        int r1 = 0;
        if (r4.isDirectory() == false) goto L9;
        File[] r5 = r4.listFiles();
    L10:
        if (r5 != null) goto L13;
        return;
    L13:
        if (r1 >= r5.length) goto L18;
        File r0 = r5[r1];
        a(r3, r0, r0.getName());
        r1 = r1 + 1;
        goto L13
    L18:
        return;
    L9:
        r5 = new File[]{r4};
        goto L10
    }

    private static void a(ZipOutputStream r4, File r5, String r6) {
        if (r5 != null) goto L4;
        return;
    L4:
        if (r5.exists() == false) goto L43;
        int r1 = 0;
        if (r5.isDirectory() == false) goto L18;
        File[] r7 = r5.listFiles();
        if (r7 != null) goto L11;
        return;
    L11:
        r4.putNextEntry(new ZipEntry(r6 + "/"));
        if (r6.length() != 0) goto L14;
        String r8 = "";
    L16:
        if (r1 >= r7.length) goto L42;
        a(r4, r7[r1], r8 + r7[r1].getName());
        r1 = r1 + 1;
        goto L16
    L42:
        return;
    L14:
        r8 = r6 + "/";
        goto L16
    L18:
        r4.putNextEntry(new ZipEntry(r6));
        FileInputStream r9 = null;
        FileInputStream r0 = new FileInputStream(r5);     // Catch: Throwable -> L30
        byte[] r10 = new byte[4096];     // Catch: Throwable -> L28
    L22:
        int r2 = r0.read(r10);     // Catch: Throwable -> L28
        if ((-1) == r2) goto L26;
        r4.write(r10, 0, r2);     // Catch: Throwable -> L28
        goto L22
    L26:
        k.a(r0);
        return;
    L28:
        th = th;
        r9 = r0;
    L31:
        k.a(r9);
        throw th;
    L30:
        th = th;
        goto L31
    }

    public static boolean a(@NonNull File r5) {
        boolean r1 = true;
        if (r5.exists() == true) goto L6;
        return true;
    L6:
        if (r5.canWrite() == true) goto L9;
        return false;
    L9:
        if (r5.isFile() == false) goto L13;
        return r5.delete();
    L13:
        if (r5.isDirectory() == false) goto L33;
        File[] r0 = r5.listFiles();
        int r3 = 0;
    L15:
        if (r0 == null) goto L28;
        if (r3 >= r0.length) goto L28;
        if (r0[r3].isFile() == true) goto L21;
        boolean r4 = a(r0[r3]);
    L25:
        r1 = r1 & r4;
    L26:
        r3 = r3 + 1;
        goto L15
    L21:
        if (r0[r3].canWrite() == false) goto L23;
        r4 = r0[r3].delete();
        goto L25
    L23:
        r1 = false;
    L28:
        return r1 & r5.delete();
    L33:
        return true;
    }

    public static boolean a(String r1) {
        if (TextUtils.isEmpty(r1) == false) goto L7;
        return false;
    L7:
        return a(new File(r1));
    }

    public static boolean a(JSONArray r0) {
        if (r0 != null) goto L4;
    L7:
        return true;
    L4:
        if (r0.length() == 0) goto L7;
        return false;
    }

    public static JSONArray b(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L7;
        return null;
    L7:
        return a(new File(r3), -1);
    }

    public static JSONArray b(String r3, String r4) {
        JSONArray r0 = new JSONArray();
        if (r3 == null) goto L8;
        if (r4 == null) goto L8;
        String[] r5 = r3.split(r4);
        int r6 = r5.length;
        int r1 = 0;
    L6:
        if (r1 >= r6) goto L8;
        r0.put(r5[r1]);
        r1 = r1 + 1;
    L8:
        return r0;
    }

    public static void b(@NonNull File r3, @NonNull JSONObject r4, boolean r5) {
        if (r4 != null) goto L5;
        return;
    L5:
        r3.getParentFile().mkdirs();
        BufferedWriter r0 = null;
        BufferedWriter r1 = new BufferedWriter(new FileWriter(r3));     // Catch: Throwable -> L11
        m.a(r4, r1);     // Catch: Throwable -> L9
        k.a(r1);
        return;
    L9:
        th = th;
        r0 = r1;
    L24:
        r4.put("err_write", th.toString());     // Catch: Throwable -> L14 JSONException -> L21
        com.apm.insight.entity.a.a(r4, "filters", "err_write", th.getLocalizedMessage());     // Catch: Throwable -> L14 JSONException -> L21
    L14:
        th = move-exception;
        k.a(r0);
        throw th;
    L16:
        com.apm.insight.c.a().a("NPTH_CATCH", th);     // Catch: Throwable -> L14
        k.a(r0);
        return;
    L11:
        th = th;
        goto L24
    }

    public static boolean b(File r0) {
        String[] r1 = r0.list();
        if (r1 != null) goto L5;
    L8:
        return true;
    L5:
        if (r1.length == 0) goto L8;
        return false;
    }

    public static String c(File r1) {
        return a(r1, "\n");
    }

    public static String c(String r1) {
        return a(r1, "\n");
    }

    public static void c(String r1, String r2) {
        a(r2, new File(r1));
    }

    public static com.apm.insight.entity.a d(File r6) {
        com.apm.insight.entity.a r0 = a(new File(r6, "logEventStack"), r6.getName().contains("oom"));
        int r1 = 0;
        boolean r2 = false;
    L4:
        if (r1 >= com.apm.insight.g.d.a()) goto L10;
        File r3 = o.a(r6, "." + r1);
        if (r3.exists() == false) goto L9;
        r0.c(new JSONObject(c(r3.getAbsolutePath())));     // Catch: Throwable -> L18
        r2 = true;
    L9:
        r1 = r1 + 1;
        goto L4
    L10:
        if (r2 == false) goto L12;
        String r7 = "step";
    L13:
        r0.a(CrashHianalyticsData.CRASH_TYPE, r7);
        JSONObject r8 = r0.h().optJSONObject("header");
        JSONObject r4 = Header.a(com.apm.insight.i.g(), r0.h().optLong("crash_time", 0)).f();
        if (r8 != null) goto L16;
        r0.a(r4);
    L17:
        return r0;
    L16:
        l.a(r8, r4);
        goto L17
    L12:
        r7 = "simple";
        goto L13
    }

    public static com.apm.insight.entity.e d(String r4) {
        String r5 = c(r4);     // Catch: Throwable -> L8
        if (r5 != null) goto L6;
        return null;
    L6:
        JSONObject r1 = new JSONObject(r5);     // Catch: Throwable -> L8
        com.apm.insight.entity.e r6 = new com.apm.insight.entity.e();     // Catch: Throwable -> L8
        r6.a(r1.optString(RemoteMessageConst.Notification.URL));     // Catch: Throwable -> L8
        r6.a(r1.optJSONObject("body"));     // Catch: Throwable -> L8
        r6.b(r1.optString("dump_file"));     // Catch: Throwable -> L8
        r6.a(r1.optBoolean("encrypt", false));     // Catch: Throwable -> L8
        return r6;
    L8:
        return null;
    }

    public static com.apm.insight.entity.e e(String r4) {
        JSONObject r0 = new JSONObject(c(r4));     // Catch: Throwable -> L10 IOException -> L12
        com.apm.insight.entity.e r5 = new com.apm.insight.entity.e();     // Catch: Throwable -> L10 IOException -> L12
        r5.d(r0.optString("aid"));     // Catch: Throwable -> L10 IOException -> L12
        r5.c(r0.optString("did"));     // Catch: Throwable -> L10 IOException -> L12
        r5.e(r0.optString("processName"));     // Catch: Throwable -> L10 IOException -> L12
        ArrayList r1 = new ArrayList();     // Catch: Throwable -> L10 IOException -> L12
        JSONArray r2 = r0.optJSONArray("alogFiles");     // Catch: Throwable -> L10 IOException -> L12
        if (r2 == null) goto L9;
        int r3 = 0;
    L6:
        if (r3 >= r2.length()) goto L8;
        r1.add(r2.getString(r3));     // Catch: Throwable -> L10 IOException -> L12
        r3 = r3 + 1;     // Catch: Throwable -> L10 IOException -> L12
        goto L6
    L8:
        r5.a(r1);     // Catch: Throwable -> L10 IOException -> L12
    L9:
        return r5;
    L10:
        e = move-exception;
        e.printStackTrace();
        return null;
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0041: MOVE (r0 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:21:0x0041 */
    @Nullable
    public static Map<String, String> e(File r6) {
        Closeable r0 = null;
        Properties r1 = new Properties();     // Catch: Throwable -> L13 IOException -> L15
        FileInputStream r2 = new FileInputStream(r6);     // Catch: Throwable -> L13 IOException -> L15
        r1.load(r2);     // Catch: IOException -> L11 Throwable -> L20
        Set<String> r7 = r1.stringPropertyNames();     // Catch: IOException -> L11 Throwable -> L20
        HashMap r3 = new HashMap();     // Catch: IOException -> L11 Throwable -> L20
        Iterator<String> r8 = r7.iterator();     // Catch: IOException -> L11 Throwable -> L20
    L6:
        if (r8.hasNext() == false) goto L9;
        String r4 = r8.next();     // Catch: IOException -> L11 Throwable -> L20
        r3.put(r4, r1.getProperty(r4));     // Catch: IOException -> L11 Throwable -> L20
        goto L6
    L9:
        k.a(r2);
        return r3;
    L11:
        e = e;
    L17:
        q.b(e);     // Catch: Throwable -> L20
        k.a(r2);
        return null;
    L20:
        th = th;
        r0 = r2;
    L22:
        k.a(r0);
        throw th;
    L15:
        e = e;
        r2 = null;
    L13:
        th = th;
        goto L22
    }

    public static void f(File r2) {
        File r0 = new File(r2, "lock");
        r0.createNewFile();     // Catch: Throwable -> L5
        NativeImpl.c(r0.getAbsolutePath());     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        com.apm.insight.c.a().a("NPTH_CATCH", th);
    }

    public static boolean g(File r3) {
        if (r3.isFile() == true) goto L7;
        r3 = new File(r3, "lock");
    L7:
        if (r3.exists() == true) goto L19;
        return false;
    L19:
        int r4 = NativeImpl.c(r3.getAbsolutePath());     // Catch: Throwable -> L16
        if (r4 <= 0) goto L13;
        NativeImpl.a(r4);     // Catch: Throwable -> L16
        return false;
    L13:
        if (r4 >= 0) goto L18;
        return true;
    L18:
        return false;
    L16:
        th = move-exception;
        com.apm.insight.c.a().a("NPTH_CATCH", th);
        goto L18
    }
}
