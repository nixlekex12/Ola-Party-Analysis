package com.tp.ads;

import android.text.TextUtils;
import android.view.View;
import com.tp.adx.open.TPInnerAdListener;
import com.tp.adx.open.TPInnerMediaView;
import com.tp.adx.sdk.common.InnerImageLoader;
import com.tp.adx.sdk.common.InnerTaskManager;
import com.tp.adx.sdk.ui.InnerActivity;
import com.tp.adx.sdk.ui.views.InnerConductView;
import com.tp.adx.sdk.ui.views.InnerProgressView;
import com.tp.adx.sdk.util.InnerLog;

/* JADX INFO: loaded from: classes4.dex */
public class g implements TPInnerMediaView.OnPlayerListener {
    public final /* synthetic */ InnerActivity a;

    public class a implements Runnable {
        public final /* synthetic */ g a;

        /* JADX INFO: renamed from: com.tp.ads.g$a$a, reason: collision with other inner class name */
        public class C0634a implements InnerConductView.c {
            public final /* synthetic */ a a;

            public C0634a(a r1) {
                this.a = r1;
            }

            public void a(String r5) {
                if ("button".equals(r5) == false) goto L5;
                InnerActivity r0 = this.a.a.a;
                int r1 = InnerActivity.b0;
                r0.f(r5);
            L5:
                InnerActivity r2 = this.a.a.a;
                r2.d.sendUnClickable(r2.X, r2.Y, r2.O, r5);
            }
        }

        public a(g r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            InnerActivity r0 = this.a.a;
            if (r0.H == true) goto L5;
            return;
        L5:
            if (TextUtils.isEmpty(r0.f855J) == false) goto L7;
            return;
        L7:
            if (this.a.a.Q.getVisibility() != 8) goto L12;
            this.a.a.Q.setVisibility(0);
            InnerActivity r1 = this.a.a;
            InnerConductView r2 = r1.Q;
            String r3 = r1.f855J;
            r2.b = new C0634a(this);
            InnerImageLoader.getInstance().loadImage(r2.a, r3);
            return;
        }
    }

    public g(InnerActivity r1) {
        this.a = r1;
    }

    @Override // com.tp.adx.open.TPInnerMediaView.OnPlayerListener
    public void onVideoMute() {
    }

    @Override // com.tp.adx.open.TPInnerMediaView.OnPlayerListener
    public void onVideoNoMute() {
    }

    @Override // com.tp.adx.open.TPInnerMediaView.OnPlayerListener
    public void onVideoPlayCompletion() {
        InnerActivity r0 = this.a;
        if (r0.t == false) goto L5;
    L7:
        this.a.r();
        this.a.d.sendShowEndAd(1);
        this.a.q();
        TPInnerAdListener r1 = this.a.o;
        if (r1 == null) goto L10;
        r1.onVideoEnd();
    L10:
        InnerActivity.e(this.a, 100);
        TPInnerMediaView r2 = this.a.a;
        if (r2 == null) goto L14;
        r2.release();
        return;
    L14:
        return;
    L5:
        if (r0.s != 1) goto L7;
        InnerActivity.h(r0, true);
        goto L7
    }

    @Override // com.tp.adx.open.TPInnerMediaView.OnPlayerListener
    public void onVideoPlayProgress(int r2) {
        InnerActivity.e(this.a, r2);
    }

    @Override // com.tp.adx.open.TPInnerMediaView.OnPlayerListener
    public void onVideoPlayStart() {
        TPInnerAdListener r0 = this.a.o;
        if (r0 == null) goto L5;
        r0.onVideoStart();
    L5:
        InnerActivity.e(this.a, 0);
        InnerActivity r1 = this.a;
        int r2 = r1.T;
        if (r2 != 1) goto L9;
        r1.k.setVisibility(0);
        View r3 = r1.j;
    L8:
        r3.setVisibility(0);
        r1.i();
        return;
    L9:
        j r4 = new j(r1);
        if (r2 != 2) goto L12;
        r1.R.b(r1.U, r4);
        r3 = r1.R;
        goto L8
    L12:
        r1.S.b(r1.U, r4);
        r3 = r1.S;
        goto L8
    }

    @Override // com.tp.adx.open.TPInnerMediaView.OnPlayerListener
    public void onVideoShowFailed() {
        InnerActivity r0 = this.a;
        int r1 = InnerActivity.b0;
        r0.l("405");
        this.a.q();
    }

    @Override // com.tp.adx.open.TPInnerMediaView.OnPlayerListener
    public void onVideoUpdateProgress(int r12, int r13) {
        InnerActivity r1 = this.a;
        int r2 = InnerActivity.b0;
        double r3 = r1.a(r12, r13);
        if (r13 <= 1000) goto L5;
        InnerTaskManager.getInstance().runOnMainThread(new a(this));
    L5:
        InnerLog.d("videoPlayTime = " + r3);
        if (r3 <= 0.0d) goto L37;
        InnerActivity r4 = this.a;
        r4.getClass();
    L17:
        th = move-exception;
        th.printStackTrace();
    L19:
        InnerActivity r0 = this.a;
        if (r0.s != 1) goto L22;
        int r5 = r0.y;
    L24:
        if ((r0.a.getDuration() / 1000) <= r5) goto L44;
        InnerActivity r6 = this.a;
        if (r6.s != 1) goto L33;
        if ((r12 / 1000) <= 30) goto L33;
        if (r6.t == true) goto L33;
        InnerActivity.h(r6, true);
    L33:
        if ((((double) (r13 / 1000)) - r3) <= r5) goto L45;
        InnerActivity r14 = this.a;
        if (r14.A == true) goto L46;
        r14.l.setVisibility(0);
        return;
    L46:
        return;
    L45:
        return;
    L44:
        return;
    L22:
        r5 = r0.D;
        goto L24
    L9:
        if (r4.T != 1) goto L11;
        double r7 = r4.a(r12, r13);     // Catch: Throwable -> L17
        r4.k.setText((new Double(r7).intValue() + 1) + "s");     // Catch: Throwable -> L17
        goto L19
    L11:
        double r8 = (new Integer(r12).doubleValue() / new Integer(r13).doubleValue()) * 100.0d;     // Catch: Throwable -> L17
        int r9 = new Double(r8).intValue();     // Catch: Throwable -> L17
        InnerLog.d("progressD = " + r8 + " progress = " + r9 + " progress = " + r12 + " maxlength = " + r13);     // Catch: Throwable -> L17
        if (r4.T != 2) goto L14;
        InnerProgressView r10 = r4.R;     // Catch: Throwable -> L17
    L15:
        r10.setProgress(r9);     // Catch: Throwable -> L17
        goto L19
    L14:
        r10 = r4.S;     // Catch: Throwable -> L17
        goto L15
    L37:
        InnerActivity r15 = this.a;
        if (r15.t == false) goto L40;
        return;
    L40:
        if (r15.s != 1) goto L49;
        InnerActivity.h(r15, true);
        return;
    }
}
