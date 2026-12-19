package com.ycloud.adapteriath;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.lifecycle.u;
import com.ycloud.api.videorecord.NewVideoRecord;
import com.ycloud.gpuimagefilter.filter.l0;
import com.ycloud.gpuimagefilter.utils.m;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.live.vsprotocol.ATHFaceDetectionResult;

/* JADX INFO: loaded from: classes4.dex */
public class b implements tv.athena.live.vsprotocol.b {
    private NewVideoRecord a;
    private l0 b;
    private Handler c;
    private Runnable d;
    private d e;
    private tv.athena.live.vsprotocol.e f;
    private tv.athena.live.vsprotocol.e g;
    private String h;
    private String i;
    private int j;
    private int k;
    private Object l;
    private String m;

    class a implements tv.athena.live.vsprotocol.e {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // tv.athena.live.vsprotocol.e
        public void a(@Nullable String r4) {
            Object r0 = b.k(this.a);
            monitor-enter(r0);
        L14:
            th = move-exception;
            throw th;
        L5:
            if (b.l(this.a) != m.a) goto L7;
        L10:
            b.p(this.a, null);     // Catch: Throwable -> L14
            monitor-exit(r0);     // Catch: Throwable -> L14
            com.ycloud.toolbox.log.c.l("ATHCustomVideoEffectHandlerImp", "ARGiftPlayComplete:" + r4);
            return;
        L7:
            if (b.n(this.a) == null) goto L9;
            b.n(this.a).B(b.l(this.a));     // Catch: Throwable -> L14
        L9:
            b.m(this.a, m.a);     // Catch: Throwable -> L14
            goto L10
        }
    }

    /* JADX INFO: renamed from: com.ycloud.adapteriath.b$b, reason: collision with other inner class name */
    class RunnableC0707b implements Runnable {
        final /* synthetic */ b a;

        RunnableC0707b(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object r0 = b.k(this.a);
            monitor-enter(r0);
        L14:
            th = move-exception;
            throw th;
        L5:
            if (b.n(this.a) != null) goto L9;
            monitor-exit(r0);     // Catch: Throwable -> L14
            return;
        L9:
            if (b.l(this.a) != m.a) goto L11;
            b r1 = this.a;     // Catch: Throwable -> L14
            b.m(r1, b.n(r1).b(30, "-1"));     // Catch: Throwable -> L14
        L11:
            HashMap r2 = new HashMap();     // Catch: Throwable -> L14
            r2.put(1, b.q(this.a));     // Catch: Throwable -> L14
            r2.put(32, new e(b.r(this.a), b.o(this.a), b.s(this.a)));     // Catch: Throwable -> L14
            b.n(this.a).H(b.l(this.a), r2);     // Catch: Throwable -> L14
            monitor-exit(r0);     // Catch: Throwable -> L14
        }
    }

    public b(NewVideoRecord r2) {
        int r0 = m.a;
        this.j = r0;
        this.k = r0;
        this.l = new Object();
        this.m = null;
        this.a = r2;
        this.b = r2.k();
        this.c = new Handler(Looper.getMainLooper());
    }

    static /* synthetic */ Object k(b r0) {
        return r0.l;
    }

    static /* synthetic */ int l(b r0) {
        return r0.k;
    }

    static /* synthetic */ int m(b r0, int r1) {
        r0.k = r1;
        return r1;
    }

    static /* synthetic */ l0 n(b r0) {
        return r0.b;
    }

    static /* synthetic */ tv.athena.live.vsprotocol.e o(b r0) {
        return r0.f;
    }

    static /* synthetic */ tv.athena.live.vsprotocol.e p(b r0, tv.athena.live.vsprotocol.e r1) {
        r0.f = r1;
        return r1;
    }

    static /* synthetic */ String q(b r0) {
        return r0.m;
    }

    static /* synthetic */ Handler r(b r0) {
        return r0.c;
    }

    static /* synthetic */ tv.athena.live.vsprotocol.e s(b r0) {
        return r0.g;
    }

    private ArrayList<File> u(Object r4) {
        if (r4 != null) goto L6;
        return null;
    L6:
        if ((r4 instanceof File) == false) goto L25;
        File r5 = (File) r4;
    L10:
        ArrayList<File> r1 = new ArrayList();
        if (r5.isFile() == false) goto L15;
        r1.add(r5);
        return r1;
    L15:
        if (r5.isDirectory() == false) goto L23;
        File[] r6 = r5.listFiles();
        if (r6 != null) goto L19;
        return null;
    L19:
        int r0 = 0;
    L21:
        if (r0 >= r6.length) goto L23;
        r1.addAll(u(r6[r0]));
        r0 = r0 + 1;
    L23:
        return r1;
    L25:
        r5 = new File(r4.toString());     // Catch: NullPointerException -> L24
    L24:
        return null;
    }

    private boolean v() {
        if (Looper.getMainLooper().getThread().getId() != Thread.currentThread().getId()) goto L5;
        return true;
    L5:
        return false;
    }

    private String w(String r4) {
        ArrayList<File> r0 = u(r4);
        if (r0 != null) goto L6;
        com.ycloud.toolbox.log.c.d("ATHCustomVideoEffectHandlerImp", "searchOfEffectFile: getListFiles error. " + r4);
        return null;
    L6:
        Iterator<File> r5 = r0.iterator();
    L8:
        if (r5.hasNext() == false) goto L12;
        String r1 = r5.next().getAbsolutePath();
        if (r1.contains(".ofeffect") == false) goto L8;
        return r1;
    L12:
        return null;
    }

    @Override // tv.athena.live.vsprotocol.b
    public int a(@NotNull String r4) {
        if (this.b == null) goto L5;
        int r0 = m.a;
        if (TextUtils.isEmpty(r4) == false) goto L9;
        return r0;
    L9:
        String r5 = w(r4);
        if (TextUtils.isEmpty(r5) == false) goto L12;
        return r0;
    L12:
        int r1 = this.b.b(8, "-1");
        HashMap r2 = new HashMap();
        r2.put(1, r5);
        this.b.H(r1, r2);
        return r1;
    L5:
        return m.a;
    }

    @Override // tv.athena.live.vsprotocol.b
    public void b(@NotNull String r3) {
        com.ycloud.toolbox.log.c.a("ATHCustomVideoEffectHandlerImp", "setLookupTablePath:" + r3);
        if (this.b != null) goto L6;
        return;
    L6:
        if (TextUtils.isEmpty(r3) == false) goto L12;
        if (this.b.p() == false) goto L12;
        this.h = null;
        this.b.C();
        return;
    L12:
        if (r3.equals(this.h) == false) goto L15;
        return;
    L15:
        if (this.b.p() == true) goto L17;
        this.b.c();
    L17:
        this.b.i(r3);
    }

    @Override // tv.athena.live.vsprotocol.b
    public void c(@Nullable HashMap<Integer, Float> r3) {
        l0 r0 = this.b;
        if (r0 != null) goto L6;
        return;
    L6:
        if (r0.s() == true) goto L8;
        this.b.f();
    L8:
        com.ycloud.toolbox.log.c.a("ATHCustomVideoEffectHandlerImp", "setFaceLiftValueOpt:" + r3.toString());
        this.b.m(r3);
    }

    @Override // tv.athena.live.vsprotocol.b
    public void d(@NotNull String r4) {
        com.ycloud.toolbox.log.c.a("ATHCustomVideoEffectHandlerImp", "setStickerDirPath:" + r4);
        if (this.b != null) goto L6;
        return;
    L6:
        if (TextUtils.isEmpty(r4) == false) goto L13;
        int r5 = this.j;
        if (r5 == m.a) goto L10;
        this.b.B(r5);
        this.j = m.a;
    L10:
        this.i = null;
        return;
    L13:
        if (r4.equals(this.i) == false) goto L15;
        return;
    L15:
        this.i = r4;
        String r6 = w(r4);
        if (TextUtils.isEmpty(r6) == false) goto L19;
        return;
    L19:
        if (this.j != m.a) goto L21;
        this.j = this.b.b(8, "-1");
    L21:
        HashMap r0 = new HashMap();
        r0.put(1, r6);
        r0.put(32, 0);
        this.b.H(this.j, r0);
    }

    @Override // tv.athena.live.vsprotocol.b
    public void e(float r3) {
        com.ycloud.toolbox.log.c.a("ATHCustomVideoEffectHandlerImp", "setThinFaceParam:" + r3);
        l0 r0 = this.b;
        if (r0 != null) goto L6;
        return;
    L6:
        if (r3 > 0.0f) goto L9;
        r0.D();
        return;
    L9:
        if (r0.q() == true) goto L11;
        this.b.d();
    L11:
        this.b.k(r3);
    }

    @Override // tv.athena.live.vsprotocol.b
    public void f(float r3) {
        com.ycloud.toolbox.log.c.a("ATHCustomVideoEffectHandlerImp", "setLookupTableParam:" + r3);
        l0 r0 = this.b;
        if (r0 != null) goto L6;
        return;
    L6:
        if (r0.p() == false) goto L9;
        this.b.j(r3);
        return;
    }

    @Override // tv.athena.live.vsprotocol.b
    public void g(@Nullable HashMap<Integer, Float> r3) {
        l0 r0 = this.b;
        if (r0 != null) goto L6;
        return;
    L6:
        if (r0.r() == true) goto L8;
        this.b.e();
    L8:
        com.ycloud.toolbox.log.c.a("ATHCustomVideoEffectHandlerImp", "setFaceLiftValue:" + r3.toString());
        this.b.l(r3);
    }

    @Override // tv.athena.live.vsprotocol.b
    public void h(int r3, @NotNull Map<String, ?> r4) {
        if (this.b != null) goto L5;
        return;
    L5:
        HashMap r0 = new HashMap();
        r0.put(2, r4);
        this.b.H(r3, r0);
    }

    @Override // tv.athena.live.vsprotocol.b
    public void i(float r3) {
        com.ycloud.toolbox.log.c.a("ATHCustomVideoEffectHandlerImp", "setFilterBeautyParam:" + r3);
        l0 r0 = this.b;
        if (r0 != null) goto L6;
        return;
    L6:
        if (r3 > 0.0f) goto L9;
        r0.A();
        return;
    L9:
        if (r0.o() == true) goto L11;
        this.b.a();
    L11:
        this.b.h(r3);
    }

    @Override // tv.athena.live.vsprotocol.b
    public void j(@NotNull String r3, @Nullable tv.athena.live.vsprotocol.e r4) {
        com.ycloud.toolbox.log.c.a("ATHCustomVideoEffectHandlerImp", "playARGiftEffect:" + r3 + ", IATHPlayARGiftEffectListener:" + r4);
        if (this.b != null) goto L5;
        return;
    L5:
        String r5 = w(r3);
        this.m = r5;
        if (r5 != null) goto L8;
        return;
    L8:
        this.f = r4;
        if (this.g != null) goto L12;
        this.g = new a(this);
    L12:
        if (this.d != null) goto L15;
        this.d = new RunnableC0707b(this);
    L15:
        if (v() == true) goto L17;
        com.ycloud.toolbox.log.c.d("ATHCustomVideoEffectHandlerImp", "playARGiftEffect must be call on main thread.");
        this.c.removeCallbacks(this.d);
        this.c.post(this.d);
        return;
    L17:
        this.d.run();
    }

    @Override // tv.athena.live.vsprotocol.b
    public void o0(int r2) {
        l0 r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.B(r2);
    }

    @Override // tv.athena.live.vsprotocol.b
    public void observeFaceFrameData(@NotNull u<ATHFaceDetectionResult> r3) {
        if (this.e != null) goto L5;
        d r0 = new d(this.c);
        this.e = r0;
        this.a.C(r0);
    L5:
        this.e.b(r3);
    }

    @Override // tv.athena.live.vsprotocol.b
    public void removeObserveFaceFrameData(@NotNull u<ATHFaceDetectionResult> r2) {
        this.e.f(r2);
        if (this.e.e() == false) goto L6;
        this.e = null;
        this.a.C(null);
        return;
    }

    public void t() {
        Object r0 = this.l;
        monitor-enter(r0);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (this.e == null) goto L7;
        this.a.C(null);     // Catch: Throwable -> L13
        this.e.d();     // Catch: Throwable -> L13
        this.e = null;     // Catch: Throwable -> L13
    L7:
        Runnable r1 = this.d;     // Catch: Throwable -> L13
        if (r1 == null) goto L10;
        this.c.removeCallbacks(r1);     // Catch: Throwable -> L13
    L10:
        this.f = null;     // Catch: Throwable -> L13
        this.b = null;     // Catch: Throwable -> L13
        monitor-exit(r0);     // Catch: Throwable -> L13
    }
}
