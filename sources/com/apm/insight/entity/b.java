package com.apm.insight.entity;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.apm.insight.CrashType;
import com.apm.insight.h;
import com.apm.insight.l.i;
import com.apm.insight.l.l;
import com.apm.insight.l.q;
import com.apm.insight.l.v;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    private static ConcurrentLinkedQueue<h> a;
    private static ConcurrentHashMap<Integer, h> b;

    public interface a {
        void a(JSONObject r1);
    }

    static {
        a = new ConcurrentLinkedQueue();
        b = new ConcurrentHashMap();
    }

    public static File a(File r2) {
        return new File(r2, "all_data.json");
    }

    @NonNull
    public static JSONArray a() {
        JSONArray r0 = new JSONArray();
        Iterator<h> r1 = a.iterator();
    L4:
        if (r1.hasNext() == false) goto L8;
        h r2 = r1.next();
        if (r2 == null) goto L8;
        r0.put(r2.c());
    L8:
        return r0;
    }

    @NonNull
    public static JSONArray a(Object r4) {
        JSONArray r0 = new JSONArray();
        Iterator<h> r1 = a.iterator();
    L4:
        if (r1.hasNext() == false) goto L10;
        h r2 = r1.next();
        if (r2 == null) goto L4;
        if (r2.a(r4) == false) goto L4;
        r0.put(r2.a(CrashType.JAVA, null));
    L10:
        return r0;
    }

    public static JSONArray a(Object r3, Throwable r4, StackTraceElement[] r5) {
        Iterator<h> r0 = a.iterator();
    L4:
        if (r0.hasNext() == false) goto L12;
        h r1 = r0.next();
        if (r1 == null) goto L4;
        if (r1.a(r3) == false) goto L4;
        JSONArray r6 = r1.a(r5, r4);
        JSONArray r7 = new JSONArray();
        JSONObject r8 = new JSONObject();     // Catch: Throwable -> L14
        r8.put("aid", r1.b());     // Catch: Throwable -> L14
        r8.put("lines", r6);     // Catch: Throwable -> L14
        r7.put(r8);     // Catch: Throwable -> L14
    L11:
        return r7;
    L12:
        return null;
    }

    @NonNull
    public static JSONArray a(String r5) {
        JSONArray r0 = new JSONArray();
        String[] r6 = r5.split("\n");
        Iterator<h> r1 = a.iterator();
    L4:
        if (r1.hasNext() == false) goto L13;
        h r2 = r1.next();
        if (r2 == null) goto L13;
        if (com.apm.insight.runtime.a.b(r2.b()) == false) goto L4;
        JSONArray r3 = r2.a(r6);
        if (l.a(r3) == true) goto L4;
        r0.put(r2.a(CrashType.ANR, r3));
    L13:
        return r0;
    }

    @NonNull
    public static JSONArray a(String r6, String r7, JSONArray r8) {
        JSONArray r0 = new JSONArray();
        int r1 = 0;
    L4:
        if (r1 >= r8.length()) goto L21;
        JSONObject r2 = r8.optJSONObject(r1);
        if (r2 == null) goto L20;
        JSONObject r3 = r2.optJSONObject("header");
        if (r3 == null) goto L20;
        if (com.apm.insight.runtime.a.c(String.valueOf(r3.opt("aid"))) == false) goto L20;
        if (TextUtils.isEmpty(r3.optString("package")) == false) goto L18;
    L16:
        r0.put(r2);
        goto L20
    L18:
        if (a(r6, r3.optJSONArray("so_list"), r7, r3.optJSONArray("so_list")) == true) goto L16;
    L20:
        r1 = r1 + 1;
        goto L4
    L21:
        return r0;
    }

    @Nullable
    public static JSONArray a(Throwable r6, Thread r7, @Nullable File r8) {
        JSONArray r0 = new JSONArray();
        StackTraceElement[] r1 = v.b(r6);
        Iterator<h> r2 = a.iterator();
    L3:
        String r4 = null;
        if (r2.hasNext() == false) goto L17;
        h r3 = r2.next();
        if (r3 == null) goto L17;
        if (com.apm.insight.runtime.a.a(r3.b()) == false) goto L9;
        if (r7 == null) goto L13;
        r4 = r7.getName();
    L13:
        JSONArray r5 = r3.a(r1, r6, r4);
        if (l.a(r5) == true) goto L3;
        r0.put(r3.a(CrashType.JAVA, r5));
        goto L3
    L9:
        q.a("not enable javaCrash aid: " + r3.b());
    L17:
        if (l.a(r0) == false) goto L19;
        return null;
    L19:
        if (r8 != null) goto L23;
    L21:
        return r0;
    L23:
        i.a(new File(r8, "all_data.json"), r0, false);     // Catch: IOException -> L22
        goto L21
    }

    public static void a(@NonNull h r2) {
        a.add(r2);
        if (r2.d() == false) goto L6;
        b.put(4444, r2);
        return;
    }

    public static void a(JSONObject r6, JSONArray r7, a r8) {
        q.a("uploadFromFile with allData " + r7);
        JSONArray r0 = new JSONArray();
        int r2 = 0;
    L4:
        if (r2 >= r7.length()) goto L14;
        JSONObject r3 = r7.optJSONObject(r2);
        if (r3 == null) goto L14;
        if (l.a(r3, 0, new String[]{"header", "single_upload"}) != 1) goto L11;
        JSONObject r4 = new JSONObject();
        com.apm.insight.entity.a.b(r4, r6);
        com.apm.insight.entity.a.b(r4, r3);
        r8.a(r4);
    L12:
        r2 = r2 + 1;
        goto L4
    L11:
        r0.put(r3);
    L14:
        if (r0.length() != 0) goto L16;
        return;
    L16:
        JSONObject r9 = new JSONObject();
        com.apm.insight.entity.a.b(r9, r6);
        r9.put("all_data", r0);     // Catch: JSONException -> L19
    L21:
        r8.a(r9);
        return;
    L19:
        e = move-exception;
        e.printStackTrace();
        goto L21
    }

    public static boolean a(String r4, JSONArray r5, String r6, JSONArray r7) {
        if (l.a(r5) == true) goto L12;
        int r0 = 0;
    L6:
        if (r0 >= r5.length()) goto L12;
        if (r4.contains(r5.optString(r0)) == true) goto L9;
        r0 = r0 + 1;
        goto L6
    L9:
        return true;
    L12:
        if (l.a(r7) == true) goto L22;
        int r8 = 0;
    L15:
        if (r8 >= r7.length()) goto L22;
        String r9 = r7.optString(r8);
        if (r9 == null) goto L21;
        if (r9.contains(r6) == false) goto L21;
        return true;
    L21:
        r8 = r8 + 1;
    L22:
        return false;
    }

    @Nullable
    public static String b(Object r3) {
        Iterator<h> r0 = a.iterator();
    L4:
        if (r0.hasNext() == false) goto L11;
        h r1 = r0.next();
        if (r1 == null) goto L4;
        if (r1.a(r3) == false) goto L4;
        return r1.b();
    L11:
        return null;
    }

    @NonNull
    public static JSONArray b() {
        JSONArray r0 = new JSONArray();
        Iterator<h> r1 = a.iterator();
    L4:
        if (r1.hasNext() == false) goto L8;
        h r2 = r1.next();
        if (r2 == null) goto L8;
        r0.put(r2.a(null));
    L8:
        return r0;
    }

    public static int c() {
        return a.size();
    }

    public static List<String> d() {
        ArrayList r0 = new ArrayList();
        Iterator<h> r1 = a.iterator();
    L4:
        if (r1.hasNext() == false) goto L8;
        h r2 = r1.next();
        if (r2 == null) goto L8;
        r0.add(r2.b());
    L8:
        return r0;
    }
}
