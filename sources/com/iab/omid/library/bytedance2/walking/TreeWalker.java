package com.iab.omid.library.bytedance2.walking;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.annotation.VisibleForTesting;
import com.iab.omid.library.bytedance2.utils.f;
import com.iab.omid.library.bytedance2.utils.h;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class TreeWalker implements com.iab.omid.library.bytedance2.processor.a.InterfaceC0540a {
    private static TreeWalker i;
    private static Handler j;
    private static Handler k;
    private static final Runnable l = null;
    private static final Runnable m = null;
    private List<TreeWalkerTimeLogger> a;
    private int b;
    private boolean c;
    private final List<com.iab.omid.library.bytedance2.weakreference.a> d;
    private com.iab.omid.library.bytedance2.processor.b e;
    private com.iab.omid.library.bytedance2.walking.a f;
    private com.iab.omid.library.bytedance2.walking.b g;
    private long h;

    public interface TreeWalkerNanoTimeLogger extends TreeWalkerTimeLogger {
        void onTreeProcessedNano(int r1, long r2);
    }

    public interface TreeWalkerTimeLogger {
        void onTreeProcessed(int r1, long r2);
    }

    class a implements Runnable {
        final /* synthetic */ TreeWalker a;

        a(TreeWalker r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            TreeWalker.a(this.a).b();
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TreeWalker.b(TreeWalker.getInstance());
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (TreeWalker.a() == null) goto L6;
            TreeWalker.a().post(TreeWalker.b());
            TreeWalker.a().postDelayed(TreeWalker.c(), 200);
            return;
        }
    }

    static {
        i = new TreeWalker();
        j = new Handler(Looper.getMainLooper());
        k = null;
        l = new b();
        m = new c();
    }

    TreeWalker() {
        this.a = new ArrayList();
        this.c = false;
        this.d = new ArrayList();
        this.f = new com.iab.omid.library.bytedance2.walking.a();
        this.e = new com.iab.omid.library.bytedance2.processor.b();
        this.g = new com.iab.omid.library.bytedance2.walking.b(new com.iab.omid.library.bytedance2.walking.async.c());
    }

    static /* synthetic */ Handler a() {
        return k;
    }

    static /* synthetic */ com.iab.omid.library.bytedance2.walking.b a(TreeWalker r0) {
        return r0.g;
    }

    private void a(long r6) {
        if (this.a.size() <= 0) goto L10;
        Iterator<TreeWalkerTimeLogger> r0 = this.a.iterator();
    L6:
        if (r0.hasNext() == false) goto L16;
        TreeWalkerTimeLogger r1 = r0.next();
        r1.onTreeProcessed(this.b, TimeUnit.NANOSECONDS.toMillis(r6));
        if ((r1 instanceof TreeWalkerNanoTimeLogger) == false) goto L6;
        ((TreeWalkerNanoTimeLogger) r1).onTreeProcessedNano(this.b, r6);
        goto L6
    L16:
        return;
    }

    private void a(View r7, com.iab.omid.library.bytedance2.processor.a r8, JSONObject r9, com.iab.omid.library.bytedance2.walking.c r10, boolean r11) {
        if (r10 != com.iab.omid.library.bytedance2.walking.c.a) goto L5;
        boolean r4 = true;
    L6:
        r8.a(r7, r9, this, r4, r11);
        return;
    L5:
        r4 = false;
        goto L6
    }

    private void a(String r3, View r4, JSONObject r5) {
        com.iab.omid.library.bytedance2.processor.a r0 = this.e.b();
        String r1 = this.f.b(r3);
        if (r1 == null) goto L6;
        JSONObject r6 = r0.a(r4);
        com.iab.omid.library.bytedance2.utils.c.a(r6, r3);
        com.iab.omid.library.bytedance2.utils.c.b(r6, r1);
        com.iab.omid.library.bytedance2.utils.c.a(r5, r6);
        return;
    }

    private boolean a(View r2, JSONObject r3) {
        com.iab.omid.library.bytedance2.walking.a.C0541a r4 = this.f.c(r2);
        if (r4 == null) goto L6;
        com.iab.omid.library.bytedance2.utils.c.a(r3, r4);
        return true;
    L6:
        return false;
    }

    static /* synthetic */ Runnable b() {
        return l;
    }

    static /* synthetic */ void b(TreeWalker r0) {
        r0.l();
    }

    private boolean b(View r2, JSONObject r3) {
        String r0 = this.f.d(r2);
        if (r0 == null) goto L6;
        com.iab.omid.library.bytedance2.utils.c.a(r3, r0);
        com.iab.omid.library.bytedance2.utils.c.a(r3, Boolean.valueOf(this.f.f(r2)));
        this.f.d();
        return true;
    L6:
        return false;
    }

    static /* synthetic */ Runnable c() {
        return m;
    }

    private void d() {
        a(f.b() - this.h);
    }

    private void e() {
        this.b = 0;
        this.d.clear();
        this.c = false;
        Iterator<com.iab.omid.library.bytedance2.adsession.a> r0 = com.iab.omid.library.bytedance2.internal.c.c().a().iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        if (r0.next().e() == false) goto L4;
        this.c = true;
    L8:
        this.h = f.b();
    }

    public static TreeWalker getInstance() {
        return i;
    }

    private void i() {
        if (k != null) goto L6;
        Handler r0 = new Handler(Looper.getMainLooper());
        k = r0;
        r0.post(l);
        k.postDelayed(m, 200);
        return;
    }

    private void k() {
        Handler r0 = k;
        if (r0 == null) goto L6;
        r0.removeCallbacks(m);
        k = null;
        return;
    }

    private void l() {
        e();
        f();
        d();
    }

    @Override // com.iab.omid.library.bytedance2.processor.a.InterfaceC0540a
    public void a(View r8, com.iab.omid.library.bytedance2.processor.a r9, JSONObject r10, boolean r11) {
        if (h.d(r8) == true) goto L5;
        return;
    L5:
        com.iab.omid.library.bytedance2.walking.c r5 = this.f.e(r8);
        if (r5 != com.iab.omid.library.bytedance2.walking.c.c) goto L8;
        return;
    L8:
        JSONObject r4 = r9.a(r8);
        com.iab.omid.library.bytedance2.utils.c.a(r10, r4);
        if (b(r8, r4) == true) goto L22;
        boolean r12 = a(r8, r4);
        if (r11 == true) goto L14;
        if (r12 == true) goto L14;
        boolean r6 = false;
    L16:
        if (this.c == true) goto L18;
    L21:
        a(r8, r9, r4, r5, r6);
        goto L22
    L18:
        if (r5 != com.iab.omid.library.bytedance2.walking.c.b) goto L21;
        if (r6 == true) goto L21;
        this.d.add(new com.iab.omid.library.bytedance2.weakreference.a(r8));
    L14:
        r6 = true;
    L22:
        this.b++;
    }

    public void addTimeLogger(TreeWalkerTimeLogger r2) {
        if (this.a.contains(r2) == true) goto L6;
        this.a.add(r2);
        return;
    }

    @VisibleForTesting
    void f() {
        this.f.e();
        long r0 = f.b();
        com.iab.omid.library.bytedance2.processor.a r5 = this.e.a();
        if (this.f.b().size() <= 0) goto L9;
        Iterator<String> r2 = this.f.b().iterator();
    L6:
        if (r2.hasNext() == false) goto L9;
        String r4 = r2.next();
        JSONObject r6 = r5.a(null);
        a(r4, this.f.a(r4), r6);
        com.iab.omid.library.bytedance2.utils.c.b(r6);
        HashSet<String> r7 = new HashSet();
        r7.add(r4);
        this.g.a(r6, r7, r0);
    L9:
        if (this.f.c().size() <= 0) goto L16;
        JSONObject r3 = r5.a(null);
        a(null, r5, r3, com.iab.omid.library.bytedance2.walking.c.a, false);
        com.iab.omid.library.bytedance2.utils.c.b(r3);
        this.g.b(r3, this.f.c(), r0);
        if (this.c == false) goto L17;
        Iterator<com.iab.omid.library.bytedance2.adsession.a> r1 = com.iab.omid.library.bytedance2.internal.c.c().a().iterator();
    L14:
        if (r1.hasNext() == false) goto L17;
        r1.next().a(this.d);
    L17:
        this.f.a();
        return;
    L16:
        this.g.b();
        goto L17
    }

    public void g() {
        k();
    }

    public void h() {
        i();
    }

    public void j() {
        g();
        this.a.clear();
        j.post(new a(this));
    }

    public void removeTimeLogger(TreeWalkerTimeLogger r2) {
        if (this.a.contains(r2) == false) goto L6;
        this.a.remove(r2);
        return;
    }
}
