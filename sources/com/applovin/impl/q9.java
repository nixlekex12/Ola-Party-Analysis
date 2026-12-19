package com.applovin.impl;

import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.iab.omid.library.applovin.adsession.FriendlyObstructionPurpose;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class q9 extends s9 {
    private final bq l0;
    private final Set m0;

    class a implements t4.b {
        final /* synthetic */ q9 a;

        a(q9 r1) {
            this.a = r1;
        }

        @Override // com.applovin.impl.t4.b
        public void a() {
            long r0 = this.a.N.getDuration() - this.a.N.getCurrentPosition();
            long r1 = TimeUnit.MILLISECONDS.toSeconds(this.a.c0 - r0);
            int r2 = this.a.E();
            HashSet r3 = new HashSet();
            Iterator r4 = new HashSet(q9.a(this.a)).iterator();
        L4:
            if (r4.hasNext() == false) goto L8;
            lq r5 = (lq) r4.next();
            if (r5.a(r1, r2) == false) goto L4;
            r3.add(r5);
            q9.a(this.a).remove(r5);
            goto L4
        L8:
            q9.a(this.a, r3);
            if (r2 < 25) goto L13;
            if (r2 >= 50) goto L13;
            q9.b(this.a).getAdEventTracker().x();
            return;
        L13:
            if (r2 < 50) goto L16;
            if (r2 >= 75) goto L16;
            q9.b(this.a).getAdEventTracker().y();
            return;
        L16:
            if (r2 < 75) goto L26;
            q9.b(this.a).getAdEventTracker().C();
            return;
        }

        @Override // com.applovin.impl.t4.b
        public boolean b() {
            return !this.a.e0;
        }
    }

    public q9(com.applovin.impl.sdk.ad.b r1, Activity r2, Map r3, com.applovin.impl.sdk.k r4, AppLovinAdClickListener r5, AppLovinAdDisplayListener r6, AppLovinAdVideoPlaybackListener r7) {
        super(r1, r2, r3, r4, r5, r6, r7);
        HashSet r8 = new HashSet();
        this.m0 = r8;
        bq r9 = (bq) r1;
        this.l0 = r9;
        bq.d r10 = bq.d.d;
        r8.addAll(r9.a(r10, mq.a));
        a(bq.d.a);
        a(r10, "creativeView");
        r9.getAdEventTracker().g();
    }

    static /* synthetic */ Set a(q9 r0) {
        return r0.m0;
    }

    private void a(bq.d r2) {
        a(r2, gq.b);
    }

    private void a(bq.d r2, gq r3) {
        a(r2, "", r3);
    }

    private void a(bq.d r2, String r3) {
        a(r2, r3, gq.b);
    }

    private void a(bq.d r2, String r3, gq r4) {
        a(this.l0.a(r2, r3), r4);
    }

    static /* synthetic */ void a(q9 r0, Set r1) {
        r0.a(r1);
    }

    private void a(Set r2) {
        a(r2, gq.b);
    }

    private void a(Set r10, gq r11) {
        if (r10 != null) goto L4;
        return;
    L4:
        if (r10.isEmpty() == true) goto L15;
        long r4 = TimeUnit.MILLISECONDS.toSeconds(this.N.getCurrentPosition());
        pq r0 = this.l0.p1();
        if (r0 == null) goto L8;
        Uri r1 = r0.c();
    L9:
        Uri r6 = r1;
        if (com.applovin.impl.sdk.t.a() == false) goto L12;
        this.c.a("AppLovinFullscreenActivity", "Firing " + r10.size() + " tracker(s): " + r10);
    L12:
        nq.a(r10, r4, r6, r11, this.b);
        return;
    L8:
        r1 = null;
        goto L9
    }

    static /* synthetic */ bq b(q9 r0) {
        return r0.l0;
    }

    private void b0() {
        if (I() == true) goto L5;
        return;
    L5:
        if (this.m0.isEmpty() == false) goto L7;
        return;
    L7:
        if (com.applovin.impl.sdk.t.a() == false) goto L9;
        this.c.k("AppLovinFullscreenActivity", "Firing " + this.m0.size() + " un-fired video progress trackers when video was completed.");
    L9:
        a(this.m0);
    }

    @Override // com.applovin.impl.s9, com.applovin.impl.n9
    public void A() {
        a(null);
    }

    @Override // com.applovin.impl.s9
    public void F() {
        a(bq.d.d, "skip");
        this.l0.getAdEventTracker().B();
        super.F();
    }

    @Override // com.applovin.impl.s9
    protected void G() {
        super.G();
        bq r0 = this.l0;
        if (r0 == null) goto L6;
        r0.getAdEventTracker().i();
        return;
    }

    @Override // com.applovin.impl.s9
    protected void Q() {
        long r2 = 0;
        if (this.l0.U() < 0) goto L5;
    L6:
        long r0 = this.l0.U();
        bq r1 = this.l0;
        if (r0 < 0) goto L9;
        long r3 = r1.U();
    L23:
        b(r3);
        return;
    L9:
        oq r4 = r1.o1();
        if (r4 != null) goto L12;
    L14:
        long r5 = this.c0;
        if (r5 <= 0) goto L18;
        r2 = r5;
    L18:
        if (r1.T0() == false) goto L22;
        int r6 = (int) r1.p();
        if (r6 <= 0) goto L22;
        r2 = r2 + TimeUnit.SECONDS.toMillis(r6);
    L22:
        r3 = (long) (r2 * (((double) this.l0.V()) / 100.0d));
        goto L23
    L12:
        if (r4.c() <= 0) goto L14;
        r2 = TimeUnit.SECONDS.toMillis(r4.c());
        goto L18
    L5:
        if (this.l0.V() >= 0) goto L6;
    }

    @Override // com.applovin.impl.s9
    protected void W() {
        super.W();
        bq r0 = this.l0;
        if (r0 == null) goto L6;
        r0.getAdEventTracker().j();
        return;
    }

    @Override // com.applovin.impl.s9
    public void X() {
        b0();
        if (nq.a(this.l0) == false) goto L8;
        if (this.e0 == true) goto L12;
        a(bq.d.f, "creativeView");
        this.l0.getAdEventTracker().w();
        super.X();
        return;
    L12:
        return;
    L8:
        if (com.applovin.impl.sdk.t.a() == false) goto L10;
        this.c.a("AppLovinFullscreenActivity", "VAST ad does not have valid companion ad - dismissing...");
    L10:
        f();
    }

    @Override // com.applovin.impl.s9
    public void a(MotionEvent r2, Bundle r3) {
        a(bq.d.b);
        this.l0.getAdEventTracker().v();
        super.a(r2, r3);
    }

    @Override // com.applovin.impl.s9, com.applovin.impl.n9
    public void a(ViewGroup r5) {
        super.a(r5);
        this.Y.a("PROGRESS_TRACKING", TimeUnit.SECONDS.toMillis(1), new a(this));
        ArrayList r6 = new ArrayList();
        o r0 = this.O;
        if (r0 == null) goto L5;
        r6.add(new kg(r0, FriendlyObstructionPurpose.OTHER, "video stream buffering indicator"));
    L5:
        com.applovin.impl.adview.g r1 = this.P;
        if (r1 == null) goto L8;
        r6.add(new kg(r1, FriendlyObstructionPurpose.CLOSE_AD, "skip button"));
    L8:
        f3 r2 = this.Q;
        if (r2 == null) goto L11;
        r6.add(new kg(r2, FriendlyObstructionPurpose.OTHER, "countdown clock"));
    L11:
        ProgressBar r3 = this.T;
        if (r3 == null) goto L14;
        r6.add(new kg(r3, FriendlyObstructionPurpose.OTHER, "progress bar"));
    L14:
        ProgressBar r4 = this.U;
        if (r4 == null) goto L17;
        r6.add(new kg(r4, FriendlyObstructionPurpose.OTHER, "postitial progress bar"));
    L17:
        ImageView r7 = this.R;
        if (r7 == null) goto L20;
        r6.add(new kg(r7, FriendlyObstructionPurpose.VIDEO_CONTROLS, "mute button"));
    L20:
        com.applovin.impl.adview.l r8 = this.S;
        if (r8 == null) goto L23;
        r6.add(new kg(r8, FriendlyObstructionPurpose.VIDEO_CONTROLS, "generic webview overlay containing HTML controls"));
    L23:
        com.applovin.impl.adview.k r9 = this.j;
        if (r9 != null) goto L26;
    L28:
        this.l0.getAdEventTracker().b(this.M, r6);
        return;
    L26:
        if (r9.a() == false) goto L28;
        com.applovin.impl.adview.k r10 = this.j;
        r6.add(new kg(r10, FriendlyObstructionPurpose.NOT_VISIBLE, r10.getIdentifier()));
        goto L28
    }

    @Override // com.applovin.impl.s9
    public void a0() {
        super.a0();
        bq.d r0 = bq.d.d;
        if (this.b0 == false) goto L5;
        String r1 = "mute";
    L6:
        a(r0, r1);
        this.l0.getAdEventTracker().b(this.b0);
        return;
    L5:
        r1 = "unmute";
        goto L6
    }

    @Override // com.applovin.impl.s9
    protected void c(long r3) {
        super.c(r3);
        this.l0.getAdEventTracker().b(TimeUnit.MILLISECONDS.toSeconds(r3), zp.e(this.b));
    }

    @Override // com.applovin.impl.s9
    public void d(String r3) {
        a(bq.d.i, gq.o);
        this.l0.getAdEventTracker().b(r3);
        super.d(r3);
    }

    @Override // com.applovin.impl.s9, com.applovin.impl.n9
    public void f() {
        if (this.l0 == null) goto L5;
        a(bq.d.d, "close");
        a(bq.d.f, "close");
    L5:
        super.f();
    }

    @Override // com.applovin.impl.n9
    public void w() {
        super.w();
        if (this.e0 == false) goto L5;
        bq.d r0 = bq.d.f;
    L6:
        a(r0, "pause");
        this.l0.getAdEventTracker().z();
        return;
    L5:
        r0 = bq.d.d;
        goto L6
    }

    @Override // com.applovin.impl.n9
    public void x() {
        super.x();
        if (this.e0 == false) goto L5;
        bq.d r0 = bq.d.f;
    L6:
        a(r0, "resume");
        this.l0.getAdEventTracker().A();
        return;
    L5:
        r0 = bq.d.d;
        goto L6
    }

    @Override // com.applovin.impl.s9, com.applovin.impl.n9
    public void z() {
        this.Y.c();
        super.z();
    }
}
