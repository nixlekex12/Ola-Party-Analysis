package com.applovin.impl.sdk.network;

import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.applovin.impl.bc;
import com.applovin.impl.kn;
import com.applovin.impl.oj;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.t;
import com.applovin.impl.sm;
import com.applovin.impl.zp;
import com.applovin.sdk.AppLovinPostbackListener;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b implements AppLovinBroadcastManager.Receiver {
    private final k a;
    private final t b;
    private final int c;
    private final c d;
    private final Object f;
    private final List g;
    private final Set h;
    private final List i;

    class a implements AppLovinPostbackListener {
        final /* synthetic */ d a;
        final /* synthetic */ AppLovinPostbackListener b;
        final /* synthetic */ b c;

        a(b r1, d r2, AppLovinPostbackListener r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.applovin.sdk.AppLovinPostbackListener
        public void onPostbackFailure(String r4, int r5) {
            b.a(this.c);
            if (t.a() == false) goto L5;
            b.a(this.c).d("PersistentPostbackManager", "Failed to submit postback: " + this.a + " with error code: " + r5 + "; will retry later...");
        L5:
            b.b(this.c, this.a);
            bc.a(this.b, r4, r5);
            if (this.a.c() != 1) goto L9;
            b.c(this.c).B().a("dispatchPostback", r4, r5);
            return;
        }

        @Override // com.applovin.sdk.AppLovinPostbackListener
        public void onPostbackSuccess(String r4) {
            b.a(this.c, this.a);
            b.a(this.c);
            if (t.a() == false) goto L5;
            b.a(this.c).a("PersistentPostbackManager", "Successfully submit postback: " + this.a);
        L5:
            b.b(this.c);
            bc.a(this.b, r4);
        }
    }

    public b(k r5) {
        this.f = new Object();
        ArrayList r0 = new ArrayList();
        this.g = r0;
        this.h = new HashSet();
        this.i = new ArrayList();
        if (r5 == null) goto L16;
        this.a = r5;
        this.b = r5.L();
        int r1 = ((Integer) r5.a(oj.W2)).intValue();
        this.c = r1;
        if (((Boolean) r5.a(oj.Z2)).booleanValue() == false) goto L13;
        c r2 = new c(this, r5);
        this.d = r2;
        if (zp.a(oj.n1, r5) == true) goto L9;
    L11:
        r0.addAll(r2.a(r1));
    L12:
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.application_paused"));
        return;
    L9:
        if (zp.h() == false) goto L11;
        a(new f(this), true, true);
        goto L12
    L13:
        this.d = null;
        return;
    L16:
        throw new IllegalArgumentException("No sdk specified");
    }

    static /* synthetic */ t a(b r0) {
        return r0.b;
    }

    static /* synthetic */ void a(b r0, d r1) {
        r0.a(r1);
    }

    private void a(d r4) {
        Object r0 = this.f;
        monitor-enter(r0);
        this.h.remove(r4);     // Catch: Throwable -> L10
        this.g.remove(r4);     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        if (t.a() == false) goto L15;
        this.b.a("PersistentPostbackManager", "Dequeued postback: " + r4);
        return;
    L15:
        return;
    L10:
        th = move-exception;
        throw th;
    }

    private void a(d r5, AppLovinPostbackListener r6) {
        if (t.a() == false) goto L6;
        this.b.a("PersistentPostbackManager", "Preparing to submit postback: " + r5);
    L6:
        if (this.a.A0() == false) goto L14;
        if (r5.m() == true) goto L14;
        if (t.a() == false) goto L59;
        this.b.a("PersistentPostbackManager", "Skipping postback dispatch because SDK is still initializing - postback will be dispatched afterwards");
        return;
    L59:
        return;
    L14:
        if (TextUtils.isEmpty(r5.k()) == true) goto L16;
        Object r0 = this.f;
        monitor-enter(r0);
    L53:
        th = move-exception;
        throw th;
    L22:
        if (this.h.contains(r5) == true) goto L24;
        r5.l();     // Catch: Throwable -> L53
        monitor-exit(r0);     // Catch: Throwable -> L53
        Integer r1 = (Integer) this.a.a(oj.V2);
        if (r5.c() > r1.intValue()) goto L33;
        Object r2 = this.f;
        monitor-enter(r2);
        this.h.add(r5);     // Catch: Throwable -> L50
        monitor-exit(r2);     // Catch: Throwable -> L50
        if (r5.j() == null) goto L44;
        JSONObject r3 = new JSONObject(r5.j());
    L45:
        e r4 = e.b(this.a).f(r5.k()).d(r5.d()).d(r5.i()).g(r5.h()).c(r5.g()).b(r3).i(r5.o()).g(r5.n()).b(r5.f()).h(r5.p()).e(r5.e()).b();
        if (t.a() == false) goto L48;
        this.b.a("PersistentPostbackManager", "Submitting postback: " + r5);
    L48:
        this.a.a0().dispatchPostbackRequest(r4, new a(this, r5, r6));
        return;
    L44:
        r3 = null;
    L50:
        th = move-exception;
        throw th;
    L33:
        if (t.a() == false) goto L35;
        this.b.k("PersistentPostbackManager", "Exceeded maximum persisted attempt count of " + r1 + ". Dequeuing postback: " + r5);
    L35:
        a(r5);
        return;
    L24:
        if (t.a() == false) goto L26;
        this.b.a("PersistentPostbackManager", "Skipping in progress postback: " + r5.k());     // Catch: Throwable -> L53
    L26:
        monitor-exit(r0);     // Catch: Throwable -> L53
        return;
    L16:
        if (t.a() == false) goto L60;
        this.b.b("PersistentPostbackManager", "Skipping empty postback dispatch...");
        return;
    }

    private void a(Runnable r3, boolean r4, boolean r5) {
        if (r4 == false) goto L4;
        kn r6 = new kn(this.a, r5, "runPostbackTask", r3);
        this.a.l0().a(r6, sm.b.f);
        return;
    L4:
        r3.run();
    }

    static /* synthetic */ void b(b r0) {
        r0.c();
    }

    static /* synthetic */ void b(b r0, d r1) {
        r0.d(r1);
    }

    private void b(d r2) {
        a(r2, null);
    }

    private /* synthetic */ void b(d r2, AppLovinPostbackListener r3) {
        Object r0 = this.f;
        monitor-enter(r0);
        c(r2);     // Catch: Throwable -> L7
        a(r2, r3);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    static /* synthetic */ k c(b r0) {
        return r0.a;
    }

    private void c() {
        Object r0 = this.f;
        monitor-enter(r0);
        Iterator r1 = this.i.iterator();     // Catch: Throwable -> L11
    L6:
        if (r1.hasNext() == false) goto L8;
        b((d) r1.next());     // Catch: Throwable -> L11
        goto L6
    L8:
        this.i.clear();     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        throw th;
    }

    private void c(d r4) {
        Object r0 = this.f;
        monitor-enter(r0);
    L16:
    L13:
        th = move-exception;
        throw th;
    L5:
        if (this.g.size() <= this.c) goto L7;
        this.g.remove(0);     // Catch: Throwable -> L13
        goto L16
    L7:
        this.g.add(r4);     // Catch: Throwable -> L13
        monitor-exit(r0);     // Catch: Throwable -> L13
        if (t.a() == false) goto L19;
        this.b.a("PersistentPostbackManager", "Enqueued postback: " + r4);
        return;
    }

    public static /* synthetic */ void d(b r0) {
        r0.f();
    }

    private void d(d r3) {
        Object r0 = this.f;
        monitor-enter(r0);
        this.h.remove(r3);     // Catch: Throwable -> L7
        this.i.add(r3);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    private /* synthetic */ void e() {
        Object r0 = this.f;
        monitor-enter(r0);
        Iterator r1 = new ArrayList(this.g).iterator();     // Catch: Throwable -> L10
    L6:
        if (r1.hasNext() == false) goto L8;
        b((d) r1.next());     // Catch: Throwable -> L10
        goto L6
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public static /* synthetic */ void e(b r0, d r1, AppLovinPostbackListener r2) {
        r0.b(r1, r2);
    }

    private /* synthetic */ void f() {
        Object r0 = this.f;
        monitor-enter(r0);
        this.g.addAll(0, this.d.a(this.c));     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public static /* synthetic */ void f(b r0) {
        r0.e();
    }

    public void a() {
        Object r0 = this.f;
        monitor-enter(r0);
        this.g.clear();     // Catch: Throwable -> L8
        this.i.clear();     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        this.a.l0().a(this.d, sm.b.f);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public void a(d r2, boolean r3) {
        a(r2, r3, null);
    }

    public void a(final d r2, boolean r3, final AppLovinPostbackListener r4) {
        if (TextUtils.isEmpty(r2.k()) == true) goto L5;
        if (r3 == false) goto L10;
        r2.a();
    L10:
        a(new g(this, r2, r4), zp.h(), r2.m());
        return;
    L5:
        if (t.a() == false) goto L12;
        this.b.b("PersistentPostbackManager", "Requested a postback dispatch for empty URL; nothing to do...");
        return;
    }

    public void b() {
        a(new h(this), true, false);
    }

    protected List d() {
        ArrayList r0 = new ArrayList();
        Object r1 = this.f;
        monitor-enter(r1);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (((Boolean) this.a.a(oj.Y2)).booleanValue() == false) goto L8;
        r0.ensureCapacity(this.i.size());     // Catch: Throwable -> L11
        List r2 = this.i;     // Catch: Throwable -> L11
    L7:
        r0.addAll(r2);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
        return r0;
    L8:
        r0.ensureCapacity(this.g.size());     // Catch: Throwable -> L11
        r2 = this.g;     // Catch: Throwable -> L11
        goto L7
    }

    public void e(d r2) {
        a(r2, true);
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent r2, Map r3) {
        this.a.l0().a(this.d, sm.b.f);
    }
}
