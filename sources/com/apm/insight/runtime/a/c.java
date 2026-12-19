package com.apm.insight.runtime.a;

import android.content.Context;
import android.os.Process;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.apm.insight.AttachUserData;
import com.apm.insight.CrashType;
import com.apm.insight.ICommonParams;
import com.apm.insight.l.v;
import com.apm.insight.l.w;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    protected CrashType a;
    protected Context b;
    protected ICommonParams c;
    protected b d;
    protected d e;

    public interface a {
        com.apm.insight.entity.a a(int r1, com.apm.insight.entity.a r2);

        com.apm.insight.entity.a a(int r1, com.apm.insight.entity.a r2, boolean r3);

        void a(Throwable r1);
    }

    c(CrashType r1, Context r2, b r3, d r4) {
        this.a = r1;
        this.b = r2;
        this.d = r3;
        this.e = r4;
        this.c = com.apm.insight.i.a().c();
    }

    private void i(com.apm.insight.entity.a r13) {
        List<AttachUserData> r0 = com.apm.insight.i.b().a(this.a);
        HashMap r1 = new HashMap();
        JSONObject r2 = r13.h().optJSONObject("custom");
        if (r2 != null) goto L5;
        r2 = new JSONObject();
        r13.a("custom", r2);
    L5:
        int r5 = 0;
        if (r0 == null) goto L40;
        int r6 = 0;
    L9:
        if (r6 >= r0.size()) goto L40;
        AttachUserData r7 = r0.get(r6);     // Catch: Throwable -> L12
        long r8 = SystemClock.uptimeMillis();     // Catch: Throwable -> L12
        com.apm.insight.entity.a.a(r2, r7.getUserData(this.a));     // Catch: Throwable -> L12
        r1.put("custom_cost_" + r7.getClass().getName() + "_" + r1.size(), Long.valueOf(SystemClock.uptimeMillis() - r8));     // Catch: Throwable -> L12
    L14:
        r6 = r6 + 1;
    L12:
        th = move-exception;
        com.apm.insight.entity.a.a(r2, th);
    L40:
        r2.put("fd_count", com.apm.insight.l.h.a());     // Catch: Throwable -> L17
    L18:
        List<AttachUserData> r3 = com.apm.insight.i.b().b(this.a);
        if (r3 == null) goto L30;
        JSONObject r9 = r13.h().optJSONObject("custom_long");
        if (r9 != null) goto L24;
        r9 = new JSONObject();
        r13.a("custom_long", r9);
    L24:
        if (r5 >= r3.size()) goto L30;
        AttachUserData r14 = r3.get(r5);     // Catch: Throwable -> L27
        long r10 = SystemClock.uptimeMillis();     // Catch: Throwable -> L27
        com.apm.insight.entity.a.a(r9, r14.getUserData(this.a));     // Catch: Throwable -> L27
        r1.put("custom_cost_" + r14.getClass().getName() + "_" + r1.size(), Long.valueOf(SystemClock.uptimeMillis() - r10));     // Catch: Throwable -> L27
    L29:
        r5 = r5 + 1;
    L27:
        th = move-exception;
        com.apm.insight.entity.a.a(r9, th);
    L30:
        Iterator r15 = r1.entrySet().iterator();
    L32:
        if (r15.hasNext() == false) goto L37;
        Map.Entry r4 = (Map.Entry) r15.next();
        r2.put((String) r4.getKey(), r4.getValue());     // Catch: Throwable -> L36
        goto L32
    }

    public com.apm.insight.entity.a a(int r2, com.apm.insight.entity.a r3) {
        if (r3 != null) goto L4;
        r3 = new com.apm.insight.entity.a();
    L4:
        if (r2 != 0) goto L6;
        b(r3);
    L19:
        return r3;
    L6:
        if (r2 != 1) goto L8;
        c(r3);
        i(r3);
        goto L19
    L8:
        if (r2 != 2) goto L10;
        e(r3);
        goto L19
    L10:
        if (r2 != 4) goto L12;
        f(r3);
        goto L19
    L12:
        if (r2 != 5) goto L19;
        d(r3);
        goto L19
    }

    public com.apm.insight.entity.a a(com.apm.insight.entity.a r1) {
        return r1;
    }

    public com.apm.insight.entity.a a(@Nullable com.apm.insight.entity.a r9, @Nullable a r10, boolean r11) {
        if (r9 != null) goto L4;
        r9 = new com.apm.insight.entity.a();
    L4:
        com.apm.insight.entity.a r1 = r9;
        int r2 = 0;
    L6:
        if (r2 >= b()) goto L34;
        long r3 = SystemClock.uptimeMillis();
        if (r10 != null) goto L39;
    L35:
        r1 = a(r2, r1);     // Catch: Throwable -> L15
    L18:
        if (r10 == null) goto L32;
        boolean r6 = true;
        if (r2 == (b() - 1)) goto L23;
        r6 = false;
    L23:
        r1 = r10.a(r2, r1, r6);     // Catch: Throwable -> L25
    L27:
        if (r11 == false) goto L32;
        if (r2 == 0) goto L30;
        r9.c(r1.h());
    L31:
        r1 = new com.apm.insight.entity.a();
        goto L32
    L30:
        r9 = r1;
    L25:
        th = move-exception;
        r10.a(th);
    L32:
        r9.b("step_cost_" + r2, String.valueOf(SystemClock.uptimeMillis() - r3));
        r2 = r2 + 1;
    L15:
        th = move-exception;
        if (r10 == null) goto L18;
        r10.a(th);
        goto L18
    L39:
        r1 = r10.a(r2, r1);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        r10.a(th);
        goto L35
    L34:
        return a(r9);
    }

    protected boolean a() {
        return false;
    }

    public int b() {
        return 6;
    }

    public com.apm.insight.entity.a b(com.apm.insight.entity.a r5) {
        r5.a(com.apm.insight.i.p(), com.apm.insight.i.q());
        if (com.apm.insight.i.m() == false) goto L12;
        r5.a("is_mp", 1);
    L12:
        r5.a(this.c.getPluginInfo());     // Catch: Throwable -> L7
    L9:
        r5.b(com.apm.insight.i.o());
        r5.a("process_name", com.apm.insight.l.a.c(com.apm.insight.i.g()));
        return r5;
    L7:
        th = move-exception;
        HashMap r1 = new HashMap();     // Catch: Throwable -> L11
        r1.put("Data fetch failed since source misstake:\n" + v.a(th), 0);     // Catch: Throwable -> L11
        r5.a(r1);     // Catch: Throwable -> L11
        goto L9
    }

    public com.apm.insight.entity.a c(com.apm.insight.entity.a r7) {
        if (com.apm.insight.l.a.b(com.apm.insight.i.g()) == true) goto L5;
        r7.a("remote_process", 1);
    L5:
        r7.a("pid", Integer.valueOf(Process.myPid()));
        r7.a(com.apm.insight.i.j());
        if (c() == false) goto L23;
        b r0 = this.d;
        if (r0 == null) goto L23;
        r7.a(r0);
    L23:
        r7.a(this.c.getPatchInfo());     // Catch: Throwable -> L12
    L16:
        String r1 = com.apm.insight.i.k();
        if (r1 == null) goto L19;
        r7.a("business", r1);
    L19:
        r7.a("is_background", Boolean.valueOf(!com.apm.insight.l.a.a(this.b)));
        return r7;
    L12:
        th = move-exception;
        r7.a(Arrays.asList(new String[]{"Data fetch failed since source misstake:\n" + v.a(th)}));     // Catch: Throwable -> L15
        goto L16
    }

    protected boolean c() {
        return true;
    }

    public com.apm.insight.entity.a d(com.apm.insight.entity.a r2) {
        if (d() == false) goto L5;
        r2.b(w.a(this.b));
    L5:
        return r2;
    }

    protected boolean d() {
        return true;
    }

    public com.apm.insight.entity.a e(com.apm.insight.entity.a r3) {
        d r0 = this.e;
        if (r0 != null) goto L5;
        int r1 = 0;
    L6:
        r3.a("battery", Integer.valueOf(r1));
        r3.c(com.apm.insight.i.b().a());
        return r3;
    L5:
        r1 = r0.a();
        goto L6
    }

    public com.apm.insight.entity.a f(com.apm.insight.entity.a r2) {
        if (a() == false) goto L5;
        h(r2);
    L5:
        return r2;
    }

    void g(com.apm.insight.entity.a r1) {
    }

    protected void h(com.apm.insight.entity.a r1) {
    }
}
