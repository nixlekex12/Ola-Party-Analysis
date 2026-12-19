package com.ycloud.gpuimagefilter.param;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class x {
    private static x e;
    private static final byte[] f = null;
    private float a;
    private long b;
    private List<b> c;
    private AtomicBoolean d;

    static /* synthetic */ class a {
    }

    private class b {
        private float a;
        private float b;
        final /* synthetic */ x c;

        private b(x r1, float r2, float r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        /* synthetic */ b(x r1, float r2, float r3, a r4) {
            this(r1, r2, r3);
        }

        static /* synthetic */ float a(b r0) {
            return r0.a;
        }

        static /* synthetic */ float b(b r0) {
            return r0.b;
        }
    }

    static {
        f = new byte[1];
    }

    public x() {
        this.c = new ArrayList();
        this.d = new AtomicBoolean(false);
    }

    public static x d() {
        if (e != null) goto L15;
        byte[] r0 = f;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (e != null) goto L9;
        e = new x();     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return e;
    }

    private void f(String r8) {
        monitor-enter(this);
        this.d.set(false);     // Catch: Throwable -> L12
        JSONObject r0 = new JSONObject(r8);     // Catch: Exception -> L6 JSONException -> L8 Throwable -> L12
        long r1 = Long.parseLong(r0.getString("beginTime").trim());     // Catch: Exception -> L6 JSONException -> L8 Throwable -> L12
        long r3 = Long.parseLong(r0.getString("duration").trim());     // Catch: Exception -> L6 JSONException -> L8 Throwable -> L12
        this.a = Float.parseFloat(r0.getString("multiplier").trim());     // Catch: Exception -> L6 JSONException -> L8 Throwable -> L12
        this.b = Long.parseLong(r0.getString("videoDuration").trim());     // Catch: Exception -> L6 JSONException -> L8 Throwable -> L12
        this.d.set(true);     // Catch: Exception -> L6 JSONException -> L8 Throwable -> L12
        this.c.add(new b(this, r1, r3, null));     // Catch: Exception -> L6 JSONException -> L8 Throwable -> L12
    L10:
        monitor-exit(this);     // Catch: Throwable -> L12
        return;
    L8:
        e = move-exception;
        com.ycloud.toolbox.log.c.l("TimeEffectParameter", "Exception: " + e.getMessage());     // Catch: Throwable -> L12
    L6:
        e = move-exception;
        com.ycloud.toolbox.log.c.e("TimeEffectParameter", "Exception: " + e.getMessage());     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    }

    public float a(long r5) {
        float r6 = r5;
        Iterator<b> r7 = this.c.iterator();
        float r0 = r6;
    L4:
        if (r7.hasNext() == false) goto L28;
        b r1 = r7.next();
        if (r6 <= b.a(r1)) goto L4;
        if (r6 >= (b.a(r1) + b.b(r1))) goto L4;
        r0 = b.a(r1);
        if (r6 <= b.a(r1)) goto L15;
        if (r6 >= b.b(r1)) goto L15;
        return r0 + ((r6 - b.a(r1)) / this.a);
    L15:
        if (r6 <= (b.a(r1) + b.b(r1))) goto L4;
        r0 = r0 + (b.b(r1) / this.a);
        goto L4
    L28:
        return r0;
    }

    public void b() {
        this.d.set(false);
        com.ycloud.toolbox.log.c.l("TimeEffectParameter", "clear success. ");
    }

    public float c(long r5) {
        b r0 = this.c.get(0);
        float r6 = r5;
        if (r6 > b.a(r0)) goto L5;
    L9:
        float r7 = b.b(r0);
        long r2 = this.b;
        if (r7 < r2) goto L12;
        return 1.0f;
    L12:
        float r8 = (((r2 * 1.0f) - (b.b(r0) * this.a)) * 1.0f) / (this.b - b.b(r0));
    L8:
        return 1.0f / r8;
    L5:
        if (r6 >= (b.a(r0) + b.b(r0))) goto L9;
        r8 = this.a;
        goto L8
    }

    public boolean e() {
        if (this.d.get() == true) goto L5;
    L7:
        return false;
    L5:
        if (this.c.size() <= 0) goto L7;
        return true;
    }

    public void g() {
        this.c.clear();
        this.d.set(false);
    }

    public void h(String r3) {
        com.ycloud.toolbox.log.c.l("TimeEffectParameter", "setConfig " + r3);
        f(r3);
    }
}
