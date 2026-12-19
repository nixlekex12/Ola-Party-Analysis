package com.apm.insight.entity;

import android.content.Context;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.apm.insight.i;
import com.apm.insight.l.l;
import com.apm.insight.l.o;
import com.apm.insight.l.q;
import com.apm.insight.l.v;
import com.apm.insight.nativecrash.NativeImpl;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a {
    protected JSONObject a;
    protected Header b;

    public a() {
        this.a = new JSONObject();
    }

    public a(JSONObject r1) {
        this.a = r1;
    }

    public static a a(long r3, Context r5, String r6) {
        a r0 = new a();
        r0.a("is_dart", 1);
        r0.a("crash_time", Long.valueOf(r3));
        r0.a("process_name", com.apm.insight.l.a.c(r5));
        r0.a(RemoteMessageConst.DATA, r6);
        com.apm.insight.l.a.a(r5, r0.h());
        return r0;
    }

    public static a a(long r4, Context r6, @Nullable Thread r7, @NonNull Throwable r8) {
        if (r4 != 0) goto L5;
        r4 = System.currentTimeMillis();
    L5:
        a r0 = new a();
        r0.a("isJava", 1);
        r0.a(RemoteMessageConst.DATA, v.a(r8));
        r0.a("crash_time", Long.valueOf(r4));
        r0.a("process_name", com.apm.insight.l.a.c(r6));
        if (com.apm.insight.l.a.b(r6) == true) goto L8;
        r0.a("remote_process", 1);
    L8:
        if (r7 != null) goto L10;
        String r5 = null;
    L11:
        if (r5 == null) goto L13;
        r0.a("crash_thread_name", r5);
    L13:
        return r0;
    L10:
        r5 = r7.getName();
        goto L11
    }

    public static void a(JSONObject r1, String r2, String r3, String r4) {
        if (r1 != null) goto L4;
        return;
    L4:
        JSONObject r0 = r1.optJSONObject(r2);
        if (r0 == null) goto L10;
    L7:
        r0.put(r3, r4);     // Catch: Throwable -> L9
        return;
    L12:
        return;
    L10:
        r0 = new JSONObject();     // Catch: Throwable -> L9
        r1.put(r2, r0);     // Catch: Throwable -> L9
        goto L7
    }

    public static void a(JSONObject r3, Throwable r4) {
        String r0 = "npth_err_info";
        if (r3.opt("npth_err_info") != null) goto L6;
    L4:
        r3.put(r0, v.a(r4));     // Catch: Throwable -> L15
        return;
    L19:
        return;
    L6:
        int r1 = 0;
    L8:
        if (r1 >= 5) goto L20;
        if (r3.opt("npth_err_info" + r1) == null) goto L16;
        r1 = r1 + 1;
        goto L8
    L16:
        r0 = "npth_err_info" + r1;     // Catch: Throwable -> L15
        goto L4
    }

    public static void a(JSONObject r2, Map<? extends String, ? extends String> r3) {
        if (r3 != null) goto L10;
        return;
    L10:
        Iterator<Map.Entry<? extends String, ? extends String>> r4 = r3.entrySet().iterator();     // Catch: Throwable -> L9
    L5:
        if (r4.hasNext() == false) goto L15;
        Map.Entry<? extends String, ? extends String> r0 = r4.next();     // Catch: Throwable -> L9
        r2.put(r0.getKey(), r0.getValue());     // Catch: Throwable -> L9
    L15:
        return;
    }

    public static void a(JSONObject r27, JSONObject r28) {
        r27.put("storage", r28);     // Catch: Throwable -> L5
    L6:
        long r3 = r28.optLong("inner_free");
        long r6 = r28.optLong("sdcard_free");
        long r9 = r28.optLong("inner_free_real");
        String r1 = "1M - 64M";
        if (r3 > 1024) goto L10;
        String r4 = "0 - 1K";
    L23:
        if (r9 > 1024) goto L26;
        String r5 = "0 - 1K";
    L39:
        if (r6 > 1024) goto L42;
        r1 = "0 - 1K";
    L54:
        a(r27, "filters", "inner_free", r4);
        a(r27, "filters", "inner_free_real", r5);
        a(r27, "filters", "sdcard_free", r1);
        return;
    L42:
        if (r6 > 65536) goto L45;
        r1 = "1K - 64K";
        goto L54
    L45:
        if (r6 > PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED) goto L48;
        r1 = "64K - 512K";
        goto L54
    L48:
        if (r6 > 1048576) goto L51;
        r1 = "512K - 1M";
        goto L54
    L51:
        if (r6 <= 67108864) goto L54;
        r1 = "64M - ";
        goto L54
    L26:
        if (r9 > 65536) goto L29;
        r5 = "1K - 64K";
        goto L39
    L29:
        if (r9 > PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED) goto L32;
        r5 = "64K - 512K";
        goto L39
    L32:
        if (r9 > 1048576) goto L35;
        r5 = "512K - 1M";
        goto L39
    L35:
        if (r9 > 67108864) goto L37;
        r5 = "1M - 64M";
        goto L39
    L37:
        r5 = "64M - ";
        goto L39
    L10:
        if (r3 > 65536) goto L13;
        r4 = "1K - 64K";
        goto L23
    L13:
        if (r3 > PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED) goto L16;
        r4 = "64K - 512K";
        goto L23
    L16:
        if (r3 > 1048576) goto L19;
        r4 = "512K - 1M";
        goto L23
    L19:
        if (r3 > 67108864) goto L21;
        r4 = "1M - 64M";
        goto L23
    L21:
        r4 = "64M - ";
        goto L23
    }

    public static boolean a(String r0) {
        return o.d(r0).exists();
    }

    public static void b(JSONObject r6, JSONObject r7) {
        if (r6 == null) goto L55;
        if (r7 != null) goto L5;
        return;
    L5:
        if (r7.length() <= 0) goto L57;
        Iterator<String> r0 = r7.keys();     // Catch: JSONException -> L34
    L8:
        if (r0.hasNext() == false) goto L58;
        String r1 = r0.next();     // Catch: JSONException -> L34
        Object r2 = r6.opt(r1);     // Catch: JSONException -> L34
        if (r2 == null) goto L12;
        if ((r2 instanceof JSONObject) == true) goto L16;
        if ((r2 instanceof JSONArray) == false) goto L32;
        JSONArray r3 = r7.optJSONArray(r1);     // Catch: JSONException -> L34
        if (r3 == null) goto L8;
        JSONArray r4 = (JSONArray) r2;     // Catch: JSONException -> L34
        int r5 = 0;
        if (r4.length() != 1) goto L30;
        if ((r4.opt(0) instanceof JSONObject) == false) goto L30;
        if ((r3.opt(0) instanceof JSONObject) == false) goto L30;
        JSONObject r8 = r4.getJSONObject(0);     // Catch: JSONException -> L34
        JSONObject r9 = r3.getJSONObject(0);     // Catch: JSONException -> L34
    L17:
        b(r8, r9);     // Catch: JSONException -> L34
    L30:
        if (r5 >= r3.length()) goto L8;
        r4.put(r3.get(r5));     // Catch: JSONException -> L34
        r5 = r5 + 1;     // Catch: JSONException -> L34
        goto L30
    L32:
        Object r10 = r7.opt(r1);     // Catch: JSONException -> L34
    L13:
        r6.put(r1, r10);     // Catch: JSONException -> L34
        goto L8
    L16:
        r8 = r6.getJSONObject(r1);     // Catch: JSONException -> L34
        r9 = r7.getJSONObject(r1);     // Catch: JSONException -> L34
        goto L17
    L12:
        r10 = r7.opt(r1);     // Catch: JSONException -> L34
        goto L13
    L58:
        return;
    L34:
        e = move-exception;
        e.printStackTrace();
        return;
    L57:
        return;
    }

    public static boolean b(String r4) {
        if (com.apm.insight.nativecrash.d.c(r4) <= com.apm.insight.nativecrash.c.i()) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean c(String r1) {
        if (com.apm.insight.nativecrash.d.a(r1) <= 960) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean d(String r1) {
        if (com.apm.insight.nativecrash.d.b(r1) <= 350) goto L5;
        return true;
    L5:
        return false;
    }

    public a a(int r3, String r4) {
        this.a.put("miniapp_id", r3);     // Catch: JSONException -> L4
        this.a.put("miniapp_version", r4);     // Catch: JSONException -> L4
    L6:
        return this;
    L4:
        e = move-exception;
        e.printStackTrace();
        goto L6
    }

    public a a(long r4) {
        a("app_start_time", Long.valueOf(r4));     // Catch: Exception -> L4
        a("app_start_time_readable", new SimpleDateFormat("yyyy_MM_dd_HH_mm_ss", Locale.getDefault()).format(new Date(r4)));     // Catch: Exception -> L4
    L6:
        return this;
    L4:
        e = move-exception;
        e.printStackTrace();
        goto L6
    }

    public a a(Header r3) {
        a("header", r3.f());
        this.b = r3;
        return this;
    }

    public a a(com.apm.insight.runtime.a.b r3) {
        a("activity_trace", r3.g());
        a("activity_track", r3.i());
        return this;
    }

    public a a(String r4, String r5) {
        Object r0 = h().opt(RemoteMessageConst.DATA);
        if ((r0 instanceof JSONArray) == false) goto L5;
        JSONObject r1 = ((JSONArray) r0).optJSONObject(0);
    L6:
        a(r1, "filters", r4, r5);
        return this;
    L5:
        r1 = h();
        goto L6
    }

    public a a(String r3, JSONArray r4) {
        JSONObject r0 = h().optJSONObject("custom_long");
        if (r0 != null) goto L8;
        r0 = new JSONObject();
        a("custom_long", r0);
    L8:
        r0.put(r3, r4);     // Catch: JSONException -> L7
    L6:
        return this;
    }

    public a a(List<String> r4) {
        JSONArray r0 = new JSONArray();
        if (r4 != null) goto L5;
    L13:
        a("patch_info", r0);
        return this;
    L5:
        if (r4.isEmpty() == true) goto L13;
        Iterator<String> r5 = r4.iterator();
    L9:
        if (r5.hasNext() == false) goto L11;
        r0.put(r5.next());
        goto L9
    L11:
        a("patch_info", r0);
        return this;
    }

    public a a(Map<String, Integer> r7) {
        JSONArray r0 = new JSONArray();
        if (r7 != null) goto L6;
        this.a.put("plugin_info", r0);     // Catch: Exception -> L12
        return this;
    L6:
        Iterator<String> r2 = r7.keySet().iterator();     // Catch: Exception -> L12
    L8:
        if (r2.hasNext() == false) goto L10;
        String r3 = r2.next();     // Catch: Exception -> L12
        JSONObject r4 = new JSONObject();     // Catch: Exception -> L12
        r4.put("package_name", r3);     // Catch: Exception -> L12
        r4.put("version_code", r7.get(r3));     // Catch: Exception -> L12
        r0.put(r4);     // Catch: Exception -> L12
        goto L8
    L10:
        this.a.put("plugin_info", r0);     // Catch: Exception -> L12
    L11:
        return this;
    }

    public a a(JSONObject r2) {
        a("header", r2);
        return this;
    }

    public void a(@NonNull String r2, @Nullable Object r3) {
        this.a.put(r2, r3);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        q.b(e);
    }

    public boolean a() {
        Object r0 = h().opt(RemoteMessageConst.DATA);
        if ((r0 instanceof JSONArray) == false) goto L7;
        return !l.a(((JSONArray) r0).optJSONObject(0), "logcat");
    L7:
        return !l.a(this.a, "logcat");
    }

    public a b(String r4, String r5) {
        Object r0 = h().opt(RemoteMessageConst.DATA);
        if ((r0 instanceof JSONArray) == false) goto L5;
        JSONObject r1 = ((JSONArray) r0).optJSONObject(0);
    L6:
        a(r1, "custom", r4, r5);
        return this;
    L5:
        r1 = h();
        goto L6
    }

    public a b(Map<Integer, String> r5) {
        if (r5 != null) goto L4;
    L17:
        return this;
    L4:
        if (r5.size() <= 0) goto L17;
        JSONObject r0 = new JSONObject();
        Iterator<Integer> r1 = r5.keySet().iterator();
    L7:
        if (r1.hasNext() == false) goto L18;
        Integer r2 = r1.next();
        r0.put(String.valueOf(r2), r5.get(r2));     // Catch: JSONException -> L11
    L11:
        e = move-exception;
        q.b(e);
        goto L7
    L18:
        this.a.put("sdk_info", r0);     // Catch: JSONException -> L15
    L15:
        e = move-exception;
        e.printStackTrace();
        goto L17
    }

    public a b(JSONObject r2) {
        a(this.a, r2);
        return this;
    }

    public void b() {
        a("has_logcat", String.valueOf(a()));
    }

    public a c(Map<? extends String, ? extends String> r5) {
        if (r5 == null) goto L11;
        JSONObject r1 = e("filters");
        Iterator<Map.Entry<? extends String, ? extends String>> r6 = r5.entrySet().iterator();
    L5:
        if (r6.hasNext() == false) goto L10;
        Map.Entry<? extends String, ? extends String> r2 = r6.next();
        r1.put(r2.getKey(), r2.getValue());     // Catch: JSONException -> L9
        goto L5
    L10:
        a("filters", r1);
    L11:
        return this;
    }

    public void c() {
        a("is_64_devices", String.valueOf(Header.a()));
        a("is_64_runtime", String.valueOf(NativeImpl.e()));
        a("is_x86_devices", String.valueOf(Header.b()));
    }

    public void c(@NonNull JSONObject r2) {
        b(this.a, r2);
    }

    public boolean d() {
        return c(i.f());
    }

    public JSONObject e(String r3) {
        Object r0 = h().opt(RemoteMessageConst.DATA);
        if ((r0 instanceof JSONArray) == false) goto L5;
        JSONObject r1 = ((JSONArray) r0).optJSONObject(0);
    L6:
        if (r1 == null) goto L8;
        JSONObject r2 = r1.optJSONObject(r3);
        if (r2 != null) goto L13;
        JSONObject r4 = new JSONObject();
        a(r3, r4);
        return r4;
    L13:
        return r2;
    L8:
        return new JSONObject();
    L5:
        r1 = h();
        goto L6
    }

    public boolean e() {
        return d(i.f());
    }

    public boolean f() {
        return b(i.f());
    }

    public boolean g() {
        return a(i.f());
    }

    public JSONObject h() {
        return this.a;
    }

    public Header i() {
        if (this.b != null) goto L6;
        Header r0 = new Header(i.g());
        this.b = r0;
        a(r0);
    L6:
        return this.b;
    }
}
