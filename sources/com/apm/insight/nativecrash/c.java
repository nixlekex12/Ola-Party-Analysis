package com.apm.insight.nativecrash;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashFilter;
import com.apm.insight.entity.Header;
import com.apm.insight.i;
import com.apm.insight.l.k;
import com.apm.insight.l.o;
import com.apm.insight.l.s;
import com.apm.insight.l.v;
import com.apm.insight.l.w;
import com.apm.insight.runtime.q;
import com.huawei.hms.framework.common.hianalytics.HianalyticsBaseData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    private static Boolean d;
    private final Context a;
    private JSONObject b;
    private b c;

    private static class a {
        static /* synthetic */ String a(File r0) {
            return b(r0);
        }

        private static String b(File r6) {
            BufferedReader r2 = null;
            BufferedReader r3 = new BufferedReader(new FileReader(r6));     // Catch: Throwable -> L22
            String r7 = r3.readLine();     // Catch: Throwable -> L20
            if (r7 != null) goto L9;
            k.a(r3);
            return "";
        L9:
            if (r7.startsWith("[FATAL:jni_android.cc") == true) goto L11;
        L19:
            k.a(r3);
        L25:
            return "";
        L11:
            if (r7.contains("Please include Java exception stack in crash report ttwebview:") == false) goto L19;
            StringBuilder r4 = new StringBuilder();     // Catch: Throwable -> L20
            int r5 = r7.indexOf(" ttwebview:");     // Catch: Throwable -> L20
            r4.append("Caused by: ");     // Catch: Throwable -> L20
            r4.append("Please include Java exception stack in crash report");     // Catch: Throwable -> L20
            r4.append("\n");     // Catch: Throwable -> L20
            r4.append(r7.substring(r5 + 11));     // Catch: Throwable -> L20
        L13:
            r4.append("\n");     // Catch: Throwable -> L20
            String r8 = r3.readLine();     // Catch: Throwable -> L20
            if (r8 == null) goto L16;
            r4.append(r8);     // Catch: Throwable -> L20
            goto L13
        L16:
            String r9 = r4.toString();     // Catch: Throwable -> L20
            k.a(r3);
            return r9;
        L20:
            th = th;
            r2 = r3;
        L31:
            com.apm.insight.c.a().a("NPTH_CATCH", th);     // Catch: Throwable -> L26
            k.a(r2);
        L26:
            th = move-exception;
            k.a(r2);
            throw th;
        L22:
            th = th;
            goto L31
        }
    }

    private class b {
        final /* synthetic */ c a;
        private final com.apm.insight.nativecrash.e b;
        private final com.apm.insight.nativecrash.a c;
        private final File d;
        private final File e;

        public b(c r2, File r3) {
            this.a = r2;
            this.d = r3;
            this.e = o.a(i.g(), r3.getName());
            com.apm.insight.nativecrash.a r4 = new com.apm.insight.nativecrash.a(r3);
            this.c = r4;
            com.apm.insight.nativecrash.e r0 = new com.apm.insight.nativecrash.e(r3);
            this.b = r0;
            if (r4.a() == true) goto L5;
            return;
        L5:
            if (r0.a() != null) goto L9;
            r0.a(r3);
            return;
        }

        static /* synthetic */ com.apm.insight.nativecrash.a a(b r0) {
            return r0.c;
        }

        static /* synthetic */ com.apm.insight.nativecrash.e b(b r0) {
            return r0.b;
        }

        static /* synthetic */ File c(b r0) {
            return r0.d;
        }

        public long a() {
            Map<String, String> r0 = this.c.c();
            if (r0 != null) goto L16;
        L9:
            String r1 = null;
        L10:
            if (r1 == null) goto L15;
            return Long.parseLong(r1);
        L7:
            th = move-exception;
            com.apm.insight.c.a().a("NPTH_CATCH", th);
        L15:
            return System.currentTimeMillis();
        L16:
            if (r0.isEmpty() == true) goto L9;
            r1 = r0.get("start_time");     // Catch: Throwable -> L7
            goto L10
        }

        public File b() {
            return this.d;
        }

        public boolean c() {
            return this.c.a();
        }
    }

    /* JADX INFO: renamed from: com.apm.insight.nativecrash.c$c, reason: collision with other inner class name */
    public class C0108c extends e {
        final /* synthetic */ c a;

        C0108c(c r2) {
            this.a = r2;
            super(r2);
            this.c = "Total FD Count:";
            this.b = o.i(c.a(r2).b());
            this.d = ":";
            this.e = -2;
        }
    }

    public class d extends e {
        final /* synthetic */ c a;

        d(c r2) {
            this.a = r2;
            super(r2);
            this.c = "VmSize:";
            this.b = o.k(c.a(r2).b());
            this.d = "\\s+";
            this.e = -1;
        }
    }

    public class e {
        protected File b;
        protected String c;
        protected String d;
        protected int e;
        final /* synthetic */ c f;

        public e(c r1) {
            this.f = r1;
        }

        public int a() {
            if (this.b.exists() == true) goto L5;
        L29:
            return -1;
        L5:
            if (this.b.isFile() == false) goto L29;
            BufferedReader r0 = null;
            BufferedReader r3 = new BufferedReader(new FileReader(this.b));     // Catch: Throwable -> L18
            int r1 = -1;
        L30:
            String r2 = r3.readLine();     // Catch: Throwable -> L16
            if (r2 == null) goto L15;
            r1 = a(r2);     // Catch: Throwable -> L16
            if (r1 == (-1)) goto L30;
        L15:
            k.a(r3);
            return r1;
        L16:
            Throwable th = th;
            int r4 = r1;
            r0 = r3;
        L34:
            com.apm.insight.c.a().a("NPTH_CATCH", th);     // Catch: Throwable -> L25
            if (r0 == null) goto L24;
            k.a(r0);
        L24:
            return r4;
        L25:
            th = move-exception;
            if (r0 == null) goto L28;
            k.a(r0);
        L28:
            throw th;
        L18:
            th = move-exception;
            th = th;
            r4 = -1;
            goto L34
        }

        public int a(String r4) {
            int r0 = this.e;
            if (r4.startsWith(this.c) == true) goto L12;
            return r0;
        L12:
            r0 = Integer.parseInt(r4.split(this.d)[1].trim());     // Catch: NumberFormatException -> L7
        L9:
            if (r0 >= 0) goto L15;
            return -2;
        L15:
            return r0;
        L7:
            e = move-exception;
            com.apm.insight.c.a().a("NPTH_CATCH", e);
            goto L9
        }
    }

    public class f extends e {
        final /* synthetic */ c a;

        f(c r2) {
            this.a = r2;
            super(r2);
            this.c = "Total Threads Count:";
            this.b = o.j(c.a(r2).b());
            this.d = ":";
            this.e = -2;
        }
    }

    static {
    }

    public c(Context r1) {
        this.a = r1;
    }

    static /* synthetic */ b a(c r0) {
        return r0.c;
    }

    private String a(String r5) {
        StringBuilder r0 = new StringBuilder();
    L10:
        th = move-exception;
        com.apm.insight.c.a().a("NPTH_CATCH", th);
    L13:
        return r0.toString().toUpperCase();
    L4:
        if (r5.length() >= 16) goto L6;
        r0.append(r5);     // Catch: Throwable -> L10
    L14:
        goto L13
    L6:
        r0.append(r5.charAt(6));     // Catch: Throwable -> L10
        r0.append(r5.charAt(7));     // Catch: Throwable -> L10
        r0.append(r5.charAt(4));     // Catch: Throwable -> L10
        r0.append(r5.charAt(5));     // Catch: Throwable -> L10
        r0.append(r5.charAt(2));     // Catch: Throwable -> L10
        r0.append(r5.charAt(3));     // Catch: Throwable -> L10
        r0.append(r5.charAt(0));     // Catch: Throwable -> L10
        r0.append(r5.charAt(1));     // Catch: Throwable -> L10
        r0.append(r5.charAt(10));     // Catch: Throwable -> L10
        r0.append(r5.charAt(11));     // Catch: Throwable -> L10
        r0.append(r5.charAt(8));     // Catch: Throwable -> L10
        r0.append(r5.charAt(9));     // Catch: Throwable -> L10
        r0.append(r5.charAt(14));     // Catch: Throwable -> L10
        r0.append(r5.charAt(15));     // Catch: Throwable -> L10
        r0.append(r5.charAt(12));     // Catch: Throwable -> L10
        r0.append(r5.charAt(13));     // Catch: Throwable -> L10
        if (r5.length() < 32) goto L14;
        r0.append(r5, 16, 32);     // Catch: Throwable -> L10
        r0.append('0');     // Catch: Throwable -> L10
        goto L14
    }

    private void a(com.apm.insight.entity.a r3) {
        r3.a(n());
        r3.a("is_native_crash", 1);
        r3.a("repack_time", Long.valueOf(System.currentTimeMillis()));
        r3.a("crash_uuid", this.c.b().getName());
        r3.a("jiffy", Long.valueOf(q.a.a()));
    }

    private void a(Map<String, String> r8) {
        String r1 = "true";
        if (o.i(this.c.b()).exists() == false) goto L5;
        String r0 = "true";
    L6:
        r8.put("has_fds_file", r0);
        File r2 = o.h(this.c.b());
        if (r2.exists() == true) goto L9;
    L11:
        String r3 = "false";
    L12:
        r8.put("has_logcat_file", r3);
        if (o.d(this.c.b()).exists() == false) goto L15;
        String r4 = "true";
    L16:
        r8.put("has_maps_file", r4);
        if (o.b(this.c.b()).exists() == false) goto L19;
        String r5 = "true";
    L20:
        r8.put("has_tombstone_file", r5);
        if (o.k(this.c.b()).exists() == false) goto L23;
        String r6 = "true";
    L24:
        r8.put("has_meminfo_file", r6);
        if (o.j(this.c.b()).exists() == true) goto L28;
        r1 = "false";
    L28:
        r8.put("has_threads_file", r1);
        return;
    L23:
        r6 = "false";
        goto L24
    L19:
        r5 = "false";
        goto L20
    L15:
        r4 = "false";
        goto L16
    L9:
        if (r2.length() <= 128) goto L11;
        r3 = "true";
        goto L12
    L5:
        r0 = "false";
        goto L6
    }

    private void b(com.apm.insight.entity.a r11) {
        com.apm.insight.entity.d.b(r11.h());
        HashMap r0 = new HashMap();
        if (m() == false) goto L5;
        r0.put("is_root", "true");
        r11.a("is_root", "true");
    L6:
        a(r0);
        int r1 = o();
        if (r1 > 0) goto L9;
    L13:
        int r2 = p();
        if (r2 > 0) goto L16;
    L20:
        int r3 = q();
        if (r3 > 0) goto L23;
    L27:
        r0.put(HianalyticsBaseData.SDK_VERSION, "1.3.8.nourl-alpha.19");
        if (r11.h().opt("java_data") == null) goto L30;
        boolean r4 = true;
    L31:
        r0.put("has_java_stack", String.valueOf(r4));
        JSONArray r5 = com.apm.insight.nativecrash.d.a(o.l(b.c(this.c)), o.m(b.c(this.c)));
        r0.put("leak_threads_count", String.valueOf(r5.length()));
        if (r5.length() > 0) goto L37;
    L34:
        r11.b();
        r11.c();
        r11.c(r0);
        return;
    L37:
        com.apm.insight.l.i.a(o.n(b.c(this.c)), r5, false);     // Catch: Throwable -> L36
        goto L34
    L30:
        r4 = false;
        goto L31
    L23:
        if (r3 <= i()) goto L25;
        r0.put("memory_leak", "true");
    L26:
        r11.a("memory_size", Integer.valueOf(r3));
        goto L27
    L25:
        r0.put("memory_leak", "false");
        goto L26
    L16:
        if (r2 <= 350) goto L18;
        r0.put("threads_leak", "true");
    L19:
        r11.a("threads_count", Integer.valueOf(r2));
        goto L20
    L18:
        r0.put("threads_leak", "false");
        goto L19
    L9:
        if (r1 <= 960) goto L11;
        r0.put("fd_leak", "true");
    L12:
        r11.a("fd_count", Integer.valueOf(r1));
        goto L13
    L11:
        r0.put("fd_leak", "false");
        goto L12
    L5:
        r0.put("is_root", "false");
        r11.a("is_root", "false");
        goto L6
    }

    private void c(com.apm.insight.entity.a r8) {
        Map<String, String> r0 = b.b(this.c).b();
        if (r0.isEmpty() == false) goto L5;
        return;
    L5:
        JSONArray r1 = new JSONArray();
        Iterator<String> r2 = r0.keySet().iterator();
    L7:
        if (r2.hasNext() == false) goto L13;
        String r3 = r2.next();
        String r4 = a(r0.get(r3));
        JSONObject r5 = new JSONObject();     // Catch: JSONException -> L11
        r5.put("lib_name", r3);     // Catch: JSONException -> L11
        r5.put("lib_uuid", r4);     // Catch: JSONException -> L11
        r1.put(r5);     // Catch: JSONException -> L11
    L11:
        e = move-exception;
        com.apm.insight.c.a().a("NPTH_CATCH", e);
        goto L7
    L13:
        r8.a("crash_lib_uuid", r1);
    }

    private void d(com.apm.insight.entity.a r9) {
        File r1 = o.e(this.c.b());
        if (r1.exists() == false) goto L5;
    L26:
        JSONObject r2 = this.b;     // Catch: Throwable -> L16
        if (r2 != null) goto L11;
        r2 = new JSONObject(com.apm.insight.l.i.c(r1.getAbsolutePath()));     // Catch: Throwable -> L16
    L11:
        r9.c(r2);     // Catch: Throwable -> L16
        r9.a("has_callback", "true");     // Catch: Throwable -> L16
        if (r9.h().opt("storage") != null) goto L14;
        r9.b(w.a(i.g()));     // Catch: Throwable -> L16
    L14:
        s.a(r9, r9.i(), CrashType.NATIVE);     // Catch: Throwable -> L16
    L18:
        long r3 = -1;
        long r4 = r9.h().optLong("crash_time", -1);
        long r5 = r9.h().optLong("java_end", -1);
        if (r5 != (-1)) goto L21;
    L28:
        r9.b("total_cost", String.valueOf(r3));     // Catch: Throwable -> L25
        r9.a("total_cost", String.valueOf(r3 / 1000));     // Catch: Throwable -> L25
        return;
    L30:
        return;
    L21:
        if (r4 == (-1)) goto L28;
        r3 = r5 - r4;
    L16:
        th = move-exception;
        com.apm.insight.c.a().a("NPTH_CATCH", th);
        goto L18
    L5:
        if (this.b != null) goto L26;
        r9.b(w.a(i.g()));
        r9.a("has_callback", "false");
    }

    private void e(com.apm.insight.entity.a r5) {
        File r0 = o.g(this.c.b());
        if (r0.exists() == true) goto L24;
    L8:
        String r1 = "";
    L9:
        File r2 = o.o(this.c.b());
        if (r2.exists() == false) goto L22;
        String r3 = a.a(r2);
        if (r1.isEmpty() == true) goto L14;
        r1 = r1 + "\n" + r3;
        goto L22
    L14:
        r1 = r3;
    L22:
    L19:
        th = move-exception;
        com.apm.insight.c.a().a("NPTH_CATCH", th);
        return;
    L16:
        if (r1.isEmpty() == true) goto L26;
        r5.a("java_data", r1);     // Catch: Throwable -> L19
        return;
    L26:
        return;
    L24:
        r1 = v.a(r0.getAbsolutePath());     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        com.apm.insight.c.a().a("NPTH_CATCH", th);
        goto L8
    }

    private void f(com.apm.insight.entity.a r4) {
        File r1 = o.a(this.c.b());
        if (r1.exists() == true) goto L10;
        return;
    L10:
        r4.a("native_log", com.apm.insight.l.i.b(com.apm.insight.l.i.a(r1.getAbsolutePath(), "\n"), "\n"));     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.apm.insight.c.a().a("NPTH_CATCH", th);
    }

    private void g(com.apm.insight.entity.a r10) {
        File r0 = o.h(this.c.b());
        if (r0.exists() == true) goto L5;
        NativeImpl.a(r0.getAbsolutePath(), String.valueOf(i.i().getLogcatDumpCount()), String.valueOf(i.i().getLogcatLevel()));
    L5:
        BufferedReader r1 = null;
        JSONArray r2 = new JSONArray();
        String r3 = " " + b.a(this.c).c().get("pid") + " ";
        BufferedReader r4 = new BufferedReader(new FileReader(r0));     // Catch: Throwable -> L25
    L21:
        r1 = r4;
        goto L22
    L8:
        if (r0.length() <= 512000) goto L10;
        r4.skip(r0.length() - 512000);     // Catch: Throwable -> L21
    L10:
        String r5 = r4.readLine();     // Catch: Throwable -> L21
        if (r5 == null) goto L20;
        if (r5.length() <= 32) goto L15;
        String r6 = r5.substring(0, 31);     // Catch: Throwable -> L21
    L17:
        if (r6.contains(r3) == false) goto L10;
        r2.put(r5);     // Catch: Throwable -> L21
        goto L10
    L15:
        r6 = r5;
        goto L17
    L20:
        k.a(r4);
    L23:
        r10.a("logcat", r2);
        return;
    L22:
        k.a(r1);
        goto L23
    }

    private void h(com.apm.insight.entity.a r6) {
        Map<String, String> r0 = a();
        if (r0 == null) goto L38;
        if (r6 == null) goto L39;
        String r2 = r0.get("process_name");
        if (r2 == null) goto L9;
        r6.a("process_name", r2);
    L9:
        String r1 = r0.get("start_time");
        if (r1 != null) goto L36;
    L15:
        String r3 = r0.get("pid");
        if (r3 != null) goto L34;
    L21:
        String r4 = r0.get("crash_thread_name");
        if (r4 == null) goto L24;
        r6.a("crash_thread_name", r4);
    L24:
        String r5 = r0.get("crash_time");
        if (r5 != null) goto L32;
    L30:
        r6.a(RemoteMessageConst.DATA, b());
        return;
    L32:
        r6.a("crash_time", Long.decode(r5));     // Catch: Throwable -> L28
    L28:
        th = move-exception;
        com.apm.insight.c.a().a("NPTH_CATCH", th);
        goto L30
    L34:
        r6.a("pid", Long.decode(r3));     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        com.apm.insight.c.a().a("NPTH_CATCH", th);
        goto L21
    L36:
        r6.a(Long.decode(r1).longValue());     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        com.apm.insight.c.a().a("NPTH_CATCH", th);
        goto L15
    L39:
        return;
    }

    public static long i() {
        if (NativeImpl.e() == false) goto L7;
        return Long.MAX_VALUE;
    L7:
        if (Header.a() == false) goto L9;
        return 3891200;
    L9:
        return 2867200;
    }

    public static boolean m() {
        Boolean r0 = d;
        if (r0 != null) goto L5;
        String[] r1 = {"/data/local/su", "/data/local/bin/su", "/data/local/xbin/su", "/system/xbin/su", "/system/bin/su", "/system/bin/.ext/su", "/system/bin/failsafe/su", "/system/sd/xbin/su", "/system/usr/we-need-root/su", "/sbin/su", "/su/bin/su"};
        int r3 = 0;
    L7:
        if (r3 >= 11) goto L17;
    L14:
        th = move-exception;
        com.apm.insight.c.a().a("NPTH_CATCH", th);
    L16:
        r3 = r3 + 1;
        goto L7
    L10:
        if (new File(r1[r3]).exists() == false) goto L16;
        d = Boolean.TRUE;     // Catch: Throwable -> L14
        return true;
    L17:
        d = Boolean.FALSE;
        return false;
    L5:
        return r0.booleanValue();
    }

    private Header n() {
        Header r0 = new Header(this.a);
        JSONObject r1 = com.apm.insight.runtime.s.a().a(this.c.a());
        if (r1 == null) goto L5;
        r0.a(r1);
        r0.d();
        r0.e();
    L5:
        Header.b(r0);
        return r0;
    }

    private int o() {
        return new C0108c(this).a();
    }

    private int p() {
        return new f(this).a();
    }

    private int q() {
        return new d(this).a();
    }

    public Map<String, String> a() {
        b r0 = this.c;
        if (r0 != null) goto L5;
        return null;
    L5:
        return b.a(r0).c();
    }

    public void a(File r2) {
        this.c = new b(this, r2);
    }

    @Nullable
    public String b() {
        b r0 = this.c;
        if (r0 == null) goto L10;
        String r1 = b.b(r0).c();
        if (r1 == null) goto L9;
        if (r1.isEmpty() == true) goto L9;
        return r1;
    L9:
        return b.a(this.c).b();
    L10:
        return null;
    }

    public boolean c() {
        b r0 = this.c;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.c();
    }

    public JSONObject d() {
        File r0 = o.f(this.c.b());
        if (r0.exists() == true) goto L14;
        return null;
    L14:
        String r1 = com.apm.insight.l.i.c(r0.getAbsolutePath());     // Catch: Throwable -> L11
        if (r1 != null) goto L8;
    L13:
        return null;
    L8:
        if (r1.isEmpty() == true) goto L13;
        return new JSONObject(r1);
    L11:
        th = move-exception;
        com.apm.insight.c.a().a("NPTH_CATCH", th);
        goto L13
    }

    public void e() {
        File r1 = o.e(this.c.b());     // Catch: IOException -> L45
        File r2 = new File(r1.getAbsolutePath() + ".tmp'");     // Catch: IOException -> L45
        if (r2.exists() == false) goto L6;
        r2.delete();     // Catch: IOException -> L45
    L6:
        int r5 = 0;
        if (r1.exists() == true) goto L9;
        com.apm.insight.entity.a r3 = new com.apm.insight.entity.a();     // Catch: IOException -> L45
        int r6 = 0;
    L16:
        if (r6 >= com.apm.insight.nativecrash.b.a()) goto L29;
        File r7 = new File(r1.getAbsolutePath() + '.' + r6);     // Catch: IOException -> L45
        if (r7.exists() == false) goto L28;
        String r8 = com.apm.insight.l.i.c(r7.getAbsolutePath());     // Catch: JSONException -> L26 IOException -> L45
        if (TextUtils.isEmpty(r8) == true) goto L28;
        JSONObject r9 = new JSONObject(r8);     // Catch: JSONException -> L26 IOException -> L45
        if (r9.length() <= 0) goto L28;
        r3.c(r9);     // Catch: JSONException -> L26 IOException -> L45
    L26:
        e = move-exception;
        com.apm.insight.c.a().a("NPTH_CATCH", e);     // Catch: IOException -> L45
    L28:
        r6 = r6 + 1;     // Catch: IOException -> L45
        goto L16
    L29:
        JSONObject r4 = r3.h();     // Catch: IOException -> L45
        if (r4.length() == 0) goto L36;
        if (r4.opt("storage") != null) goto L36;
        com.apm.insight.entity.a.a(r4, w.a(i.g()));     // Catch: Throwable -> L48
    L36:
        if (r4.length() == 0) goto L66;
        this.b = r4;     // Catch: IOException -> L45
        com.apm.insight.l.i.b(r2, r4, false);     // Catch: IOException -> L45
        if (r2.renameTo(r1) == true) goto L40;
        return;
    L40:
        if (r5 >= com.apm.insight.nativecrash.b.a()) goto L69;
        File r10 = new File(r1.getAbsolutePath() + '.' + r5);     // Catch: IOException -> L45
        if (r10.exists() == false) goto L44;
        r10.delete();     // Catch: IOException -> L45
    L44:
        r5 = r5 + 1;
        goto L40
    L69:
        return;
    L66:
        return;
    L9:
        if (r5 >= com.apm.insight.nativecrash.b.a()) goto L68;
        File r11 = new File(r1.getAbsolutePath() + '.' + r5);     // Catch: IOException -> L45
        if (r11.exists() == false) goto L13;
        r11.delete();     // Catch: IOException -> L45
    L13:
        r5 = r5 + 1;     // Catch: IOException -> L45
        goto L9
    L68:
        return;
    L45:
        e = move-exception;
        com.apm.insight.c.a().a("NPTH_CATCH", e);
    }

    public boolean f() {
        ICrashFilter r0 = i.b().b();
        if (r0 == null) goto L14;
        if (r0.onNativeCrashFilter(b(), "") == true) goto L15;
        return false;
    L15:
        return true;
    L8:
        th = move-exception;
        com.apm.insight.c.a().a("NPTH_CATCH", th);
        return true;
    L14:
        return true;
    }

    public boolean g() {
        File r0 = o.f(this.c.b());
        return com.apm.insight.e.a.a().a(r0.getAbsolutePath());
    }

    public void h() {
        com.apm.insight.e.a.a r0 = com.apm.insight.e.a.a.a(o.f(this.c.b()).getAbsolutePath());
        com.apm.insight.e.a.a().a(r0);
    }

    public JSONObject j() {
        com.apm.insight.entity.a r0 = new com.apm.insight.entity.a();     // Catch: Throwable -> L4
        a(r0);     // Catch: Throwable -> L4
        h(r0);     // Catch: Throwable -> L4
        c(r0);     // Catch: Throwable -> L4
        d(r0);     // Catch: Throwable -> L4
        e(r0);     // Catch: Throwable -> L4
        g(r0);     // Catch: Throwable -> L4
        f(r0);     // Catch: Throwable -> L4
        b(r0);     // Catch: Throwable -> L4
        File r1 = o.f(this.c.b());     // Catch: Throwable -> L4
        JSONObject r2 = r0.h();     // Catch: Throwable -> L4
        com.apm.insight.l.i.a(r1, r2, false);     // Catch: Throwable -> L4
        return r2;
    L4:
        th = move-exception;
        com.apm.insight.c.a().a("NPTH_CATCH", th);
        return null;
    }

    public boolean k() {
        return com.apm.insight.l.i.a(this.c.b());
    }

    public void l() {
        com.apm.insight.l.i.c(this.c.b().getAbsolutePath(), Environment.getExternalStorageDirectory().getAbsolutePath() + "/localDebug/" + i.g().getPackageName() + "/" + this.c.b().getName() + ".zip");     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        com.apm.insight.c.a().a("NPTH_CATCH", th);
    }
}
