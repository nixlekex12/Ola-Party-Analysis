package com.apm.insight.k;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.NonNull;
import com.apm.insight.CrashType;
import com.apm.insight.Npth;
import com.apm.insight.l.o;
import com.apm.insight.l.q;
import com.apm.insight.l.r;
import com.apm.insight.runtime.p;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class d {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile d a;
    private volatile Context b;

    private d(@NonNull Context r1) {
        this.b = r1;
    }

    public static d a() {
        if (a != null) goto L6;
        a = new d(com.apm.insight.i.g());
    L6:
        return a;
    }

    public void a(JSONObject r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        if (r5.length() <= 0) goto L17;
        String r0 = e.f();     // Catch: Throwable -> L10
        File r1 = new File(o.a(this.b), o.c());     // Catch: Throwable -> L10
        com.apm.insight.l.i.a(r1, r1.getName(), r0, r5, e.b());     // Catch: Throwable -> L10
        if (e.a(r0, r5.toString()).a() == false) goto L16;
        com.apm.insight.l.i.a(r1);     // Catch: Throwable -> L10
        return;
    L16:
        return;
    L10:
        th = move-exception;
        q.b(th);
        return;
    }

    public void a(JSONObject r9, long r10, boolean r12) {
        if (r9 != null) goto L4;
        return;
    L4:
        if (r9.length() <= 0) goto L41;
        String r0 = e.c();     // Catch: Throwable -> L27
        int r4 = 0;
        File r1 = new File(o.a(this.b), com.apm.insight.i.a(r10, CrashType.ANR, false, false));     // Catch: Throwable -> L27
        com.apm.insight.l.i.a(r1, r1.getName(), r0, r9, e.b());     // Catch: Throwable -> L27
        if (r12 == true) goto L9;
        return;
    L9:
        if (Npth.isStopUpload() == true) goto L38;
        r9.put("upload_scene", "direct");     // Catch: Throwable -> L27
        r9.put("crash_uuid", r1.getName());     // Catch: Throwable -> L27
        r.a(r9);     // Catch: Throwable -> L27
        if (com.apm.insight.runtime.a.j() == false) goto L20;
        HashMap<String, com.apm.insight.runtime.r.a> r13 = com.apm.insight.runtime.r.a(r10, "anr_trace");     // Catch: Throwable -> L27
        File[] r3 = new File[r13.size() + 2];     // Catch: Throwable -> L27
        Iterator<Map.Entry<String, com.apm.insight.runtime.r.a>> r14 = r13.entrySet().iterator();     // Catch: Throwable -> L27
    L15:
        if (r14.hasNext() == false) goto L21;
        Map.Entry<String, com.apm.insight.runtime.r.a> r5 = r14.next();     // Catch: Throwable -> L27
        if (r5.getKey().equals(com.apm.insight.l.a.c(this.b)) == true) goto L15;
        r3[r4] = o.a(this.b, r5.getValue().b);     // Catch: Throwable -> L27
        r4 = r4 + 1;     // Catch: Throwable -> L27
    L21:
        r3[r3.length - 1] = o.a(this.b, com.apm.insight.i.f());     // Catch: Throwable -> L27
        r3[r3.length - 2] = com.apm.insight.runtime.r.a(r10);     // Catch: Throwable -> L27
        if (e.a(r0, r9.toString(), r3).a() == false) goto L39;
        com.apm.insight.l.i.a(r1);     // Catch: Throwable -> L27
        if (Npth.hasCrash() == true) goto L40;
        com.apm.insight.l.i.a(o.e(com.apm.insight.i.g()));     // Catch: Throwable -> L27
        return;
    L40:
        return;
    L39:
        return;
    L20:
        r3 = new File[2];     // Catch: Throwable -> L27
        goto L21
    L38:
        return;
    L42:
        return;
    }

    public boolean a(long r4, JSONObject r6) {
        if (r6 != null) goto L5;
    L14:
        return false;
    L5:
        if (r6.length() <= 0) goto L14;
        String r5 = e.c();     // Catch: Throwable -> L12
        File r0 = new File(o.a(this.b), o.a(com.apm.insight.i.e()));     // Catch: Throwable -> L12
        com.apm.insight.l.i.a(r0, r0.getName(), r5, r6, e.a());     // Catch: Throwable -> L12
        r6.put("upload_scene", "direct");     // Catch: Throwable -> L12
        r.a(r6);     // Catch: Throwable -> L12
        if (e.b(r5, r6.toString()).a() == false) goto L17;
        com.apm.insight.l.i.a(r0);     // Catch: Throwable -> L12
        return true;
    L17:
        return false;
    L12:
        th = move-exception;
        q.b(th);
        goto L14
    }

    public boolean a(JSONObject r6, File r7, File r8) {
        String r1 = e.g();     // Catch: Throwable -> L5
        r.a(r6);     // Catch: Throwable -> L5
        return e.a(r1, r6.toString(), new File[]{r7, r8, com.apm.insight.runtime.r.a(System.currentTimeMillis()), new File(com.apm.insight.h.b.a())}).a();
    L5:
        th = move-exception;
        q.b(th);
        return false;
    }

    public void b(final JSONObject r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.length() == 0) goto L9;
        p.b().a(new AnonymousClass1(this, r3));
        return;
    }
}
