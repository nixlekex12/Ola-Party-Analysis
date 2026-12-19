package com.apm.insight.k;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.apm.insight.CrashType;
import com.apm.insight.Npth;
import com.apm.insight.entity.Header;
import com.apm.insight.l.o;
import com.apm.insight.l.p;
import com.apm.insight.l.r;
import com.apm.insight.l.w;
import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.runtime.q;
import com.apm.insight.runtime.s;
import com.huawei.hms.framework.common.hianalytics.HianalyticsBaseData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    private static volatile b d;
    List<File> a;
    List<File> b;
    private Context c;
    private int e;
    private C0107b f;
    private HashMap<String, C0107b> g;
    private volatile boolean h;
    private Runnable i;
    private Runnable j;

    static class a {
        File a;
        long b;
        long c;

        @Nullable
        CrashType d;
        String e;

        a(File r3, long r4, @Nullable CrashType r6) {
            this.c = -1;
            this.a = r3;
            this.b = r4;
            this.d = r6;
            this.e = r3.getName();
        }

        a(File r3, @Nullable CrashType r4) {
            this.b = -1;
            this.c = -1;
            this.a = r3;
            this.d = r4;
            this.e = r3.getName();
        }
    }

    /* JADX INFO: renamed from: com.apm.insight.k.b$b, reason: collision with other inner class name */
    static class C0107b {
        String a;
        List<a> b;
        List<a> c;
        a d;
        a e;
        boolean f;
        int g;

        C0107b(String r2) {
            this.b = new ArrayList();
            this.c = new ArrayList();
            this.f = false;
            this.g = 0;
            this.a = r2;
        }
    }

    static {
    }

    private b(Context r2) {
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.e = -1;
        this.h = false;
        this.i = new AnonymousClass1(this);
        this.j = new AnonymousClass2(this);
        this.c = r2;
    }

    @Nullable
    private com.apm.insight.entity.e a(File r21, CrashType r22, String r23, long r24, long r26) {
    L64:
        th = th;
        com.apm.insight.entity.e r13 = null;
    L66:
        com.apm.insight.l.i.a(r21);
        com.apm.insight.c.a().a("NPTH_CATCH", th);
        return r13;
    L68:
        if (r21.isFile() == false) goto L10;
        com.apm.insight.l.i.a(r21);     // Catch: Throwable -> L7
        return null;
    L10:
        if (r22 != CrashType.LAUNCH) goto L12;
        boolean r14 = true;
    L13:
        if (r22 == null) goto L69;
        com.apm.insight.entity.e r15 = com.apm.insight.l.i.a(r21, r22);     // Catch: Throwable -> L64
        JSONObject r16 = r15.b();     // Catch: Throwable -> L62
        if (r15.b() != null) goto L24;
        com.apm.insight.l.i.a(r21);     // Catch: Throwable -> L62
    L77:
        return r15;
    L24:
        if (r22 != CrashType.ANR) goto L26;
        return r15;
    L26:
        r16.put("crash_time", r24);     // Catch: Throwable -> L62
        r16.put("app_start_time", r26);     // Catch: Throwable -> L62
        JSONObject r0 = r16.optJSONObject("header");     // Catch: Throwable -> L62
        if (r0 != null) goto L29;
        r0 = Header.a(this.c, r24).f();     // Catch: Throwable -> L62
    L31:
        String r4 = r0.optString("sdk_version_name", null);     // Catch: Throwable -> L62
        if (r4 != null) goto L34;
        r4 = "1.3.8.nourl-alpha.19";
    L34:
        com.apm.insight.entity.a.a(r16, "filters", HianalyticsBaseData.SDK_VERSION, r4);     // Catch: Throwable -> L62
        if (com.apm.insight.l.i.a(r16.optJSONArray("logcat")) == false) goto L37;
        r16.put("logcat", com.apm.insight.runtime.k.b(r23));     // Catch: Throwable -> L62
    L37:
        com.apm.insight.entity.a.a(r16, "filters", "has_dump", "true");     // Catch: Throwable -> L62
        if (com.apm.insight.l.l.a(r16, "logcat") == true) goto L40;
        boolean r17 = true;
    L41:
        com.apm.insight.entity.a.a(r16, "filters", "has_logcat", String.valueOf(r17));     // Catch: Throwable -> L62
        com.apm.insight.entity.a.a(r16, "filters", "memory_leak", String.valueOf(com.apm.insight.entity.a.b(r23)));     // Catch: Throwable -> L62
        com.apm.insight.entity.a.a(r16, "filters", "fd_leak", String.valueOf(com.apm.insight.entity.a.c(r23)));     // Catch: Throwable -> L62
        com.apm.insight.entity.a.a(r16, "filters", "threads_leak", String.valueOf(com.apm.insight.entity.a.d(r23)));     // Catch: Throwable -> L62
        com.apm.insight.entity.a.a(r16, "filters", "is_64_devices", String.valueOf(Header.a()));     // Catch: Throwable -> L62
        com.apm.insight.entity.a.a(r16, "filters", "is_64_runtime", String.valueOf(NativeImpl.e()));     // Catch: Throwable -> L62
        com.apm.insight.entity.a.a(r16, "filters", "is_x86_devices", String.valueOf(Header.b()));     // Catch: Throwable -> L62
        com.apm.insight.entity.a.a(r16, "filters", "has_meminfo_file", String.valueOf(com.apm.insight.entity.a.a(r23)));     // Catch: Throwable -> L62
        com.apm.insight.entity.a.a(r16, "filters", "is_root", String.valueOf(com.apm.insight.nativecrash.c.m()));     // Catch: Throwable -> L62
        r16.put("launch_did", com.apm.insight.i.a.a(this.c));     // Catch: Throwable -> L62
        r16.put("crash_uuid", r21.getName());     // Catch: Throwable -> L62
        r16.put("jiffy", q.a.a());     // Catch: Throwable -> L62
        long r5 = Long.parseLong(com.apm.insight.runtime.b.a(r24, r23));     // Catch: Throwable -> L49
        if (Math.abs(r5 - r24) >= 60000) goto L46;
        String r2 = "< 60s";
    L47:
        com.apm.insight.entity.a.a(r16, "filters", "lastAliveTime", r2);     // Catch: Throwable -> L49
        r16.put("lastAliveTime", String.valueOf(r5));     // Catch: Throwable -> L49
    L50:
        r16.put("has_dump", "true");     // Catch: Throwable -> L62
        if (r16.opt("storage") != null) goto L54;
        com.apm.insight.entity.a.a(r16, w.a(com.apm.insight.i.g()));     // Catch: Throwable -> L62
    L54:
        if (Header.b(r0) == false) goto L56;
        com.apm.insight.entity.a.a(r16, "filters", "unauthentic_version", "unauthentic_version");     // Catch: Throwable -> L62
    L56:
        com.apm.insight.entity.d.b(r16);     // Catch: Throwable -> L62
        r15.b().put("upload_scene", "launch_scan");     // Catch: Throwable -> L62
        if (r14 == false) goto L59;
        JSONObject r3 = new JSONObject();     // Catch: Throwable -> L62
        r16.put("event_type", "start_crash");     // Catch: Throwable -> L62
        r16.put("stack", r16.remove(RemoteMessageConst.DATA));     // Catch: Throwable -> L62
        r3.put(RemoteMessageConst.DATA, new JSONArray().put(r16));     // Catch: Throwable -> L62
        r3.put("header", r0);     // Catch: Throwable -> L62
        r15.a(r3);     // Catch: Throwable -> L62
        goto L77
    L59:
        r16.put("isJava", 1);     // Catch: Throwable -> L62
        goto L77
    L46:
        r2 = "> 60s";
    L49:
        r16.put("lastAliveTime", "unknown");     // Catch: Throwable -> L62
        com.apm.insight.entity.a.a(r16, "filters", "lastAliveTime", "unknown");     // Catch: Throwable -> L62
        goto L50
    L40:
        r17 = false;
        goto L41
    L29:
        if (r14 == false) goto L31;
        r16.remove("header");     // Catch: Throwable -> L62
    L62:
        th = th;
        r13 = r15;
        goto L66
    L69:
        return com.apm.insight.l.i.d(new File(r21, r21.getName()).getAbsolutePath());
    L18:
        th = th;
    L8:
        r13 = null;
        goto L66
    L12:
        r14 = false;
    L7:
        th = th;
        goto L8
    }

    public static b a() {
        if (d != null) goto L15;
        monitor-enter(b.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (d != null) goto L9;
        d = new b(com.apm.insight.i.g());     // Catch: Throwable -> L11
    L9:
        monitor-exit(b.class);     // Catch: Throwable -> L11
    L15:
        return d;
    }

    private JSONObject a(com.apm.insight.nativecrash.c r3) {
        JSONObject r0 = r3.d();
        if (r0 == null) goto L7;
        if (r0.length() == 0) goto L7;
        return r0;
    L7:
        if (com.apm.insight.i.d() == false) goto L10;
        r3.l();
    L10:
        if (r3.c() == true) goto L14;
        r3.k();
        return null;
    L14:
        if (r3.f() == true) goto L18;
        r3.k();
        return null;
    L18:
        if (r3.g() == false) goto L21;
        r3.k();
        return null;
    L21:
        r3.e();
        return r3.j();
    }

    private void a(C0107b r2) {
        com.apm.insight.l.i.a(o.a(this.c, r2.a));
    }

    private void a(final C0107b r21, boolean r22, @Nullable com.apm.insight.runtime.h r23) {
        if (r21.b.isEmpty() == false) goto L6;
        return;
    L6:
        if (r21.e != null) goto L8;
        r21.e = r21.d;
    L8:
        Iterator<a> r6 = r21.b.iterator();
    L10:
        if (r6.hasNext() == false) goto L79;
        a r7 = r6.next();
        File r14 = r7.a;     // Catch: Throwable -> L73
        CrashType r15 = r7.d;     // Catch: Throwable -> L73
        Iterator<a> r19 = r6;
        final com.apm.insight.entity.e r8 = a(r14, r15, r21.a, r7.b, r7.c);     // Catch: Throwable -> L71
        if (r8 != null) goto L17;
    L16:
        com.apm.insight.l.i.a(r14);     // Catch: Throwable -> L71
    L77:
        r6 = r19;
        goto L10
    L17:
        JSONObject r9 = r8.b();     // Catch: Throwable -> L71
        if (r9 == null) goto L16;
        JSONObject r0 = r9.optJSONObject("header");     // Catch: Throwable -> L71
        if (r0 == null) goto L16;
        if (r15 != null) goto L31;
        final File r12 = r14;
        if (new File(r12, r14.getName()).exists() == true) goto L29;
        if (r12.getName().split("_").length < 5) goto L29;
    L32:
        File r10 = com.apm.insight.entity.b.a(r12);     // Catch: Throwable -> L71
        if (r10.exists() == true) goto L90;
    L30:
        com.apm.insight.l.i.a(r12);     // Catch: Throwable -> L71
        goto L77
    L90:
        JSONArray r11 = new JSONArray(com.apm.insight.l.i.c(r10));     // Catch: Throwable -> L70
        if (r15 != CrashType.LAUNCH) goto L40;
        JSONObject r13 = ((JSONArray) r9.opt(RemoteMessageConst.DATA)).optJSONObject(0);     // Catch: Throwable -> L71
    L42:
        if (r22 == true) goto L46;
        if (r21.e == r7) goto L46;
    L86:
        com.apm.insight.entity.a.a(r13, "filters", "aid", String.valueOf(r0.opt("aid")));     // Catch: Throwable -> L53
        CrashType r16 = r15;
        com.apm.insight.entity.a.a(r13, "filters", "has_ignore", String.valueOf(r7.e.contains("ignore")));     // Catch: Throwable -> L51
        r0.put("aid", 2010);     // Catch: Throwable -> L51
    L61:
        com.apm.insight.entity.a.a(r13, "filters", "start_uuid", r21.a);     // Catch: Throwable -> L71
        com.apm.insight.entity.a.a(r13, "filters", "leak_threads_count", String.valueOf(r21.g));     // Catch: Throwable -> L71
        com.apm.insight.entity.a.a(r13, "filters", "crash_thread_name", r13.optString("crash_thread_name", "unknown"));     // Catch: Throwable -> L71
        r.a(r9);     // Catch: Throwable -> L71
        com.apm.insight.entity.b.a(r9, r11, new AnonymousClass3(this, r8, r12, r21));     // Catch: Throwable -> L68
        if (com.apm.insight.l.i.a(r12) == true) goto L66;
        com.apm.insight.e.a.a().a(com.apm.insight.e.a.a.a(r12.getAbsolutePath()));     // Catch: Throwable -> L68
    L66:
        c.a(r16, r9);     // Catch: Throwable -> L68
    L68:
        th = th;
    L76:
        com.apm.insight.c.a().a("NPTH_CATCH", th);
        com.apm.insight.l.i.a(r7.a);
    L51:
        th = th;
    L55:
        com.apm.insight.c.a().a("NPTH_CATCH", th);     // Catch: Throwable -> L71
    L53:
        th = th;
        r16 = r15;
    L46:
        if (r7.e.contains("ignore") == true) goto L86;
        r16 = r15;
        if (r23 == null) goto L61;
        if (r23.a(r13.optString("crash_md5", "default")) == true) goto L61;
        com.apm.insight.l.i.a(r7.a);     // Catch: Throwable -> L71
        goto L77
    L40:
        r13 = r9;
    L29:
        if (e.b(r8.a(), r9.toString()).a() == false) goto L77;
    L31:
        r12 = r14;
    L71:
        th = th;
    L73:
        th = th;
        r19 = r6;
        goto L76
    }

    static /* synthetic */ void a(b r0) {
        r0.g();
    }

    private void a(File r1, C0107b r2) {
    }

    private void a(HashMap<String, C0107b> r8) {
        File[] r0 = o.f(this.c).listFiles();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.length == 0) goto L40;
        int r2 = 0;
    L9:
        if (r2 >= r0.length) goto L41;
        if (r2 >= 5) goto L42;
        File r3 = r0[r2];
        if (r3.isDirectory() == true) goto L17;
    L15:
        com.apm.insight.l.i.a(r3);     // Catch: Throwable -> L25
    L27:
        r2 = r2 + 1;
        goto L9
    L17:
        if (r3.getName().endsWith("G") == false) goto L15;
        String r4 = r3.getName();     // Catch: Throwable -> L25
        C0107b r5 = r8.get(r4);     // Catch: Throwable -> L25
        if (r5 != null) goto L21;
        r5 = new C0107b(r4);     // Catch: Throwable -> L25
        r8.put(r4, r5);     // Catch: Throwable -> L25
    L21:
        JSONArray r6 = com.apm.insight.nativecrash.d.a(o.l(r3), o.m(r3));     // Catch: Throwable -> L25
        int r7 = r6.length();     // Catch: Throwable -> L25
        r5.g = r7;     // Catch: Throwable -> L25
        if (r7 <= 0) goto L27;
        com.apm.insight.l.i.a(o.n(r3), r6, false);     // Catch: Throwable -> L29
    L25:
        th = move-exception;
        com.apm.insight.c.a().a("NPTH_CATCH", th);
        com.apm.insight.l.i.a(r3);
        goto L27
    L42:
        return;
    L41:
        return;
    }

    private void a(HashMap<String, C0107b> r6, C0107b r7) {
        File[] r8 = o.d(this.c).listFiles();
        if (r8 != null) goto L5;
        return;
    L5:
        if (r8.length == 0) goto L34;
        int r0 = 0;
    L9:
        if (r0 >= r8.length) goto L35;
        if (r0 >= 5) goto L36;
        File r1 = r8[r0];
        if (r1.isDirectory() == true) goto L17;
    L15:
        com.apm.insight.l.i.a(r1);     // Catch: Throwable -> L23
    L25:
        r0 = r0 + 1;
        goto L9
    L17:
        if (r1.getName().endsWith("G") == false) goto L15;
        String r2 = r1.getName();     // Catch: Throwable -> L23
        C0107b r3 = r6.get(r2);     // Catch: Throwable -> L23
        if (r3 != null) goto L21;
        r3 = new C0107b(r2);     // Catch: Throwable -> L23
        r6.put(r2, r3);     // Catch: Throwable -> L23
    L21:
        r3.c.add(new a(r1, CrashType.NATIVE));     // Catch: Throwable -> L23
    L23:
        th = move-exception;
        com.apm.insight.c.a().a("NPTH_CATCH", th);
        com.apm.insight.l.i.a(r1);
        goto L25
    L36:
        return;
    L35:
        return;
    }

    private void a(HashMap<String, C0107b> r12, C0107b r13, File r14, String r15) {
        if (r15.endsWith("G") == false) goto L45;
        String[] r0 = r15.split("_");
        CrashType r3 = null;
        if (r0.length >= 5) goto L8;
        r13.b.add(new a(r14, null));
        return;
    L8:
        byte r1 = 0;
        long r4 = Long.parseLong(r0[0]);     // Catch: Throwable -> L43
        long r6 = Long.parseLong(r0[4]);     // Catch: Throwable -> L43
        String r2 = r0[2];
        String r5 = r0[1];
        r5.hashCode();
        switch(r5.hashCode()) {
            case -1109843021: goto L22;
            case 96741: goto L18;
            case 3254818: goto L14;
            default: goto L12;
        };
    L12:
        r1 = -1;
    L24:
        switch(r1) {
            case 0: goto L28;
            case 1: goto L27;
            case 2: goto L26;
            default: goto L29;
        };
    L26:
        r3 = CrashType.JAVA;
        goto L29
    L27:
        r3 = CrashType.ANR;
        goto L29
    L28:
        r3 = CrashType.LAUNCH;
    L29:
        C0107b r16 = r12.get(r2);
        if (r16 != null) goto L32;
        r16 = new C0107b(r2);
        r12.put(r2, r16);
    L32:
        a r17 = new a(r14, r4, r3);
        r17.c = r6;
        a r18 = r16.d;
        if (r18 != null) goto L35;
    L36:
        if (r3 != null) goto L38;
    L42:
        r16.b.add(r17);
        return;
    L38:
        if (r3 == CrashType.ANR) goto L42;
        if (r15.contains("ignore") == true) goto L42;
        r16.d = r17;
        goto L42
    L35:
        if (r18.b <= r17.b) goto L42;
    L14:
        if (r5.equals("java") == false) goto L12;
        r1 = 2;
        goto L24
    L18:
        if (r5.equals("anr") == false) goto L12;
        r1 = 1;
        goto L24
    L22:
        if (r5.equals("launch") == true) goto L24;
    L43:
        r13.b.add(new a(r14, null));
        com.apm.insight.c.a().a("NPTH_CATCH", new RuntimeException("err format crashTime:" + r15));
        return;
    L45:
        com.apm.insight.l.i.a(r14);
    }

    private boolean a(File r6) {
        String[] r7 = r6.list();
        if (r7 != null) goto L5;
        return false;
    L5:
        int r1 = r7.length;
        int r2 = 0;
    L6:
        if (r2 >= r1) goto L14;
        String r3 = r7[r2];
        if (TextUtils.isEmpty(r3) == true) goto L13;
        if (r3.endsWith("") == false) goto L13;
        return true;
    L13:
        r2 = r2 + 1;
        goto L6
    L14:
        return false;
    }

    private void b(final C0107b r21, boolean r22, @Nullable com.apm.insight.runtime.h r23) {
        if (r21.c.size() <= 1) goto L6;
    L9:
        boolean r8 = p.b(this.c);
        r21.e = r21.d;
        com.apm.insight.nativecrash.c r9 = new com.apm.insight.nativecrash.c(this.c);
        Iterator<a> r10 = r21.c.iterator();
    L11:
        if (r10.hasNext() == false) goto L85;
        a r0 = r10.next();
        final File r11 = r0.a;
        r9.a(r11);     // Catch: Throwable -> L80
        JSONObject r12 = a(r9);     // Catch: Throwable -> L80
        if (r12 == null) goto L75;
        if (r12.length() == 0) goto L75;
        if (r12.length() == 0) goto L74;
        if (r22 == true) goto L59;
        long r15 = r12.optLong("crash_time");     // Catch: Throwable -> L80
        a r7 = r21.e;     // Catch: Throwable -> L57
        if (r7 != null) goto L34;
        r21.e = r0;     // Catch: Throwable -> L57
        r21.f = true;     // Catch: Throwable -> L80
        if (r23 == null) goto L33;
        if (r23.a("default") == true) goto L33;
        r9.k();     // Catch: Throwable -> L57
    L33:
        r10 = r10;
        boolean r13 = r8;
    L90:
        com.apm.insight.entity.a.a(r12, "filters", "start_uuid", r21.a);     // Catch: Throwable -> L78
        com.apm.insight.entity.a.a(r12, "filters", "crash_thread_name", r12.optString("crash_thread_name", "unknown"));     // Catch: Throwable -> L78
        if (r13 == false) goto L73;
        c.a r1 = new c.a(r12, CrashType.NATIVE);     // Catch: Throwable -> L78
        s r14 = s.a();     // Catch: Throwable -> L78
        if (r1.b() != (-1)) goto L69;
        long r16 = System.currentTimeMillis();     // Catch: Throwable -> L78
    L70:
        JSONArray r17 = r14.b(r16);     // Catch: Throwable -> L78
        com.apm.insight.entity.b.a(r12, com.apm.insight.entity.b.a(r1.c(), r1.a(), r17), new AnonymousClass4(this, r11, r21));     // Catch: Throwable -> L78
        if (r9.k() == true) goto L73;
        r9.h();     // Catch: Throwable -> L78
        goto L73
    L69:
        r16 = r1.b();     // Catch: Throwable -> L78
    L73:
        c.a(CrashType.NATIVE, r12);     // Catch: Throwable -> L78
    L84:
        r8 = r13;
        r10 = r10;
    L78:
        th = th;
    L83:
        com.apm.insight.c.a().a("NPTH_CATCH", th);
        com.apm.insight.l.i.a(r11);
        goto L84
    L34:
        r10 = r10;
        if (r21.f == true) goto L52;
        r13 = r8;
        if (r15 >= r7.b) goto L53;
        r21.e = r0;     // Catch: Throwable -> L50
        if (r23 == null) goto L46;
        if (r23.a("default") == true) goto L46;
        r9.k();     // Catch: Throwable -> L50
        r8 = r13;
        r10 = r10;
    L46:
        if (a(r11) == true) goto L49;
        a(r11, r21);     // Catch: Throwable -> L50
    L49:
        r21.f = true;     // Catch: Throwable -> L78
    L53:
        com.apm.insight.entity.a.a(r12, "filters", "aid", String.valueOf(r12.optJSONObject("header").opt("aid")));     // Catch: Throwable -> L78
        r12.optJSONObject("header").put("aid", 2010);     // Catch: Throwable -> L78
    L50:
        th = th;
        goto L83
    L52:
        r13 = r8;
    L54:
        th = th;
        r13 = r8;
    L57:
        th = th;
    L82:
        r13 = r8;
        goto L83
    L59:
        r10 = r10;
        r13 = r8;
        if (r23 == null) goto L90;
        if (r23.a("default") == true) goto L90;
    L76:
        r9.k();     // Catch: Throwable -> L78
        goto L84
    L74:
        r10 = r10;
        r13 = r8;
    L75:
        r10 = r10;
        r13 = r8;
    L80:
        th = th;
        goto L82
    L85:
        return;
    L6:
        if (r21.c.isEmpty() == false) goto L9;
        r21.e = r21.d;
    }

    static /* synthetic */ void b(b r0) {
        r0.e();
    }

    private void b(HashMap<String, C0107b> r6, C0107b r7) {
        File[] r0 = o.a(this.c).listFiles();
        if (r0 != null) goto L5;
        return;
    L5:
        Arrays.sort(r0, Collections.reverseOrder());
        int r1 = 0;
    L7:
        if (r1 >= r0.length) goto L26;
        File r2 = r0[r1];
        if (com.apm.insight.e.a.a().a(r2.getAbsolutePath()) == false) goto L13;
    L11:
        com.apm.insight.l.i.a(r2);     // Catch: Throwable -> L23
    L25:
        r1 = r1 + 1;
        goto L7
    L13:
        if (com.apm.insight.l.i.g(r2) == true) goto L25;
        if (com.apm.insight.g.a.a().b(r2.getName()) == true) goto L25;
        if (r2.isFile() == true) goto L11;
        a(r6, r7, r2, r2.getName());     // Catch: Throwable -> L23
    L23:
        th = move-exception;
        com.apm.insight.c.a().a("NPTH_CATCH", th);
        goto L25
    }

    static /* synthetic */ Context c(b r0) {
        return r0.c;
    }

    private void c(HashMap<String, C0107b> r1, C0107b r2) {
        com.apm.insight.l.i.a(o.b(this.c));
    }

    private void d() {
        if (this.f == null) goto L5;
        return;
    L5:
        this.f = new C0107b("old_uuid");
        HashMap<String, C0107b> r0 = new HashMap();
        this.g = r0;
        a(r0);
        b(this.g, this.f);
        c(this.g, this.f);
        a(this.g, this.f);
        b(this.f, true, null);
        a(this.f, true, null);
        this.f = null;
        if (this.g.isEmpty() == false) goto L9;
        f();
        return;
    L9:
        g();
    }

    private void e() {
        if (this.h == false) goto L5;
        return;
    L5:
        if (this.g != null) goto L8;
        return;
    L8:
        if (p.b(this.c) == true) goto L10;
        f();
    L10:
        boolean r0 = h();
        com.apm.insight.runtime.h r1 = new com.apm.insight.runtime.h(this.c);
        Iterator<C0107b> r2 = this.g.values().iterator();
    L12:
        if (r2.hasNext() == false) goto L14;
        b(r2.next(), r0, r1);
        goto L12
    L14:
        Iterator<C0107b> r3 = this.g.values().iterator();
    L16:
        if (r3.hasNext() == false) goto L18;
        a(r3.next(), r0, r1);
        goto L16
    L18:
        Iterator<C0107b> r4 = this.g.values().iterator();
    L20:
        if (r4.hasNext() == false) goto L22;
        a(r4.next());
        goto L20
    L22:
        r1.a();
        com.apm.insight.runtime.b.a();
        f();
    }

    private void f() {
        this.h = true;
        this.g = null;
        NativeImpl.i();
    }

    private void g() {
        if (this.h == false) goto L6;
        return;
    L6:
        if (p.b(this.c) == true) goto L8;
    L14:
        com.apm.insight.runtime.p.b().a(this.i, 5000);
        return;
    L8:
        if ((System.currentTimeMillis() - com.apm.insight.i.j()) <= 5000) goto L10;
    L13:
        e();
        return;
    L10:
        if (com.apm.insight.i.i().isApmExists() == false) goto L13;
        if (Npth.hasCrash() == false) goto L14;
        goto L13
    }

    private boolean h() {
        if (this.e != (-1)) goto L11;
        if (com.apm.insight.runtime.a.b() == true) goto L8;
    L6:
        this.e = 0;
        goto L11
    L8:
        if (com.apm.insight.runtime.a.g() == false) goto L6;
        this.e = 1;
    L11:
        if (this.e != 1) goto L14;
        return true;
    L14:
        return false;
    }

    private void i() {
        File[] r0 = o.i(this.c).listFiles();
        if (r0 != null) goto L5;
        return;
    L5:
        int r1 = 0;
    L7:
        if (r1 >= r0.length) goto L26;
        if (r1 >= 5) goto L36;
        File r2 = r0[r1];
        if (r2.getName().endsWith(".atmp") == false) goto L27;
        com.apm.insight.a.a.a().a(r2.getAbsolutePath());
    L25:
        r1 = r1 + 1;
        goto L7
    L27:
        com.apm.insight.entity.e r3 = com.apm.insight.l.i.e(r2.getAbsolutePath());     // Catch: Throwable -> L23
        if (r3 != null) goto L16;
        com.apm.insight.l.i.a(r2);     // Catch: Throwable -> L23
        goto L25
    L16:
        if (r3.b() == null) goto L19;
        r3.b().put("upload_scene", "launch_scan");     // Catch: Throwable -> L23
    L19:
        if (e.a(e.d(), r3.e(), r3.d(), r3.f(), r3.g()) == false) goto L25;
        com.apm.insight.l.i.a(r2);     // Catch: Throwable -> L23
        com.apm.insight.l.i.a(r3.c());     // Catch: Throwable -> L23
    L23:
        th = move-exception;
        com.apm.insight.c.a().a("NPTH_CATCH", th);
        goto L25
    L36:
        return;
    }

    public void a(boolean r2) {
        if (Npth.isStopUpload() == false) goto L5;
        return;
    L5:
        if (r2 == false) goto L8;
        d();
        i();
        com.apm.insight.c.a.a();
        return;
    }

    public void b() {
        if (this.h == false) goto L5;
        return;
    L5:
        if (com.apm.insight.l.a.b(com.apm.insight.i.g()) == false) goto L13;
        com.apm.insight.runtime.p.b().a(this.j);     // Catch: Throwable -> L9
        return;
    L13:
        return;
    }

    public boolean c() {
        return this.h;
    }
}
