package com.bytedance.sdk.openadsdk.component.reward;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.ny;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.model.rCZ;
import com.bytedance.sdk.openadsdk.core.model.uc;
import com.bytedance.sdk.openadsdk.utils.gA;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public class NB {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile NB pvs;
    private final List<icD> Jd;
    private com.bytedance.sdk.component.so.so NB;
    private final Context icD;
    private final ny.pvs sUS;
    private final AtomicBoolean vG;

    private static class icD extends com.bytedance.sdk.component.so.so {
        AdSlot icD;
        cR pvs;
        com.bytedance.sdk.openadsdk.core.model.pvs vG;

        icD(cR r2, AdSlot r3) {
            super("Fullscreen Task");
            this.pvs = r2;
            this.icD = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            cR r0 = this.pvs;
            if (r0 != null) goto L6;
            return;
        L6:
            if (Build.VERSION.SDK_INT >= 23) goto L8;
            Jd.pvs(mnm.pvs()).pvs(this.pvs, new AnonymousClass2(this));
            return;
        L8:
            if (r0.od() == null) goto L13;
            com.bytedance.sdk.openadsdk.core.video.pvs.icD r1 = cR.pvs(CacheDirFactory.getICacheDir(this.pvs.LHy()).pvs(), this.pvs);
            r1.pvs("material_meta", this.pvs);
            r1.pvs("ad_slot", this.icD);
            com.bytedance.sdk.openadsdk.core.video.Jd.pvs.pvs(r1, new AnonymousClass1(this));
            return;
        }
    }

    private static class pvs implements PAGInterstitialAdLoadListener {
        private final com.bytedance.sdk.openadsdk.core.model.pvs Jd;
        private final AtomicBoolean icD;
        private final com.bytedance.sdk.openadsdk.common.Jd pvs;
        private final AtomicInteger vG;

        private pvs(com.bytedance.sdk.openadsdk.common.Jd r3, com.bytedance.sdk.openadsdk.core.model.pvs r4) {
            this.icD = new AtomicBoolean(false);
            this.pvs = r3;
            this.Jd = r4;
            this.vG = new AtomicInteger(pvs());
        }

        /* synthetic */ pvs(com.bytedance.sdk.openadsdk.common.Jd r1, com.bytedance.sdk.openadsdk.core.model.pvs r2, AnonymousClass1 r3) {
            this(r1, r2);
        }

        private int pvs() {
            int r1 = 0;
            if (this.Jd.Jd() == false) goto L22;
            int r0 = 0;
        L6:
            if (r1 >= this.Jd.vG().size()) goto L16;
            cR r2 = this.Jd.vG().get(r1);
            if (r2 == null) goto L14;
            if (rCZ.qh(r2) == true) goto L14;
            if (r2.od() == null) goto L14;
            r0 = r0 + 1;
        L14:
            r1 = r1 + 1;
            goto L6
        L16:
            return r0;
        L22:
            return 0;
        }

        static /* synthetic */ com.bytedance.sdk.openadsdk.core.model.pvs pvs(pvs r0) {
            return r0.Jd;
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
        public /* synthetic */ void onAdLoaded(PAGInterstitialAd r1) {
            pvs(r1);
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.Jd
        public void onError(int r4, String r5) {
            if (this.vG.decrementAndGet() <= 0) goto L5;
            return;
        L5:
            if (this.icD.compareAndSet(false, true) == false) goto L9;
            this.pvs.onError(r4, r5);
            com.bytedance.sdk.openadsdk.Wyp.vG.pvs("choose_ad_load_error", false, new AnonymousClass1(this));
            return;
        }

        public void pvs(PAGInterstitialAd r4) {
            this.vG.decrementAndGet();
            if ((this.pvs instanceof PAGInterstitialAdLoadListener) == true) goto L5;
            return;
        L5:
            if (this.icD.compareAndSet(false, true) == false) goto L9;
            ((PAGInterstitialAdLoadListener) this.pvs).onAdLoaded(r4);
            return;
        }
    }

    private NB(Context r3) {
        this.vG = new AtomicBoolean(false);
        this.Jd = Collections.synchronizedList(new ArrayList());
        this.sUS = new AnonymousClass7(this);
        if (r3 != null) goto L5;
        Context r4 = mnm.pvs();
    L6:
        this.icD = r4;
        icD();
        return;
    L5:
        r4 = r3.getApplicationContext();
        goto L6
    }

    static /* synthetic */ com.bytedance.sdk.component.so.so icD(NB r0) {
        return r0.NB;
    }

    private void icD() {
        if (this.vG.get() == false) goto L5;
        return;
    L5:
        this.vG.set(true);
        ny.pvs(this.sUS, this.icD);
    }

    private void icD(AdSlot r13, com.bytedance.sdk.openadsdk.common.Jd r14) {
        gA r7 = gA.pvs();
        int r8 = 0;
        if (TextUtils.isEmpty(r13.getBidAdm()) == false) goto L31;
        com.bytedance.sdk.openadsdk.core.model.pvs r9 = Jd.pvs(this.icD).icD(r13.getCodeId());
        if (r9 == null) goto L31;
        if (r9.Jd() == false) goto L31;
        IP r10 = new IP(this.icD, r9);
        if (r9.sUS() == false) goto L11;
    L13:
        if (r14 == null) goto L28;
        if (r9.sUS() == false) goto L17;
    L21:
        pvs r11 = new pvs(r14, r9, null);
        int r15 = 0;
    L23:
        if (r15 >= r9.vG().size()) goto L28;
        pvs(r9.vG().get(r15), r13, r11, r7, r10, r9.sUS());
        if (r9.qh() == true) goto L28;
        r15 = r15 + 1;
        goto L23
    L17:
        if ((r14 instanceof PAGInterstitialAdLoadListener) == false) goto L21;
        if (mnm.Jd().uc() != 0) goto L21;
        ((PAGInterstitialAdLoadListener) r14).onAdLoaded(r10.pvs());
    L28:
        if (r8 >= r9.vG().size()) goto L30;
        cR r16 = r9.vG().get(r8);
        com.bytedance.sdk.openadsdk.core.video.icD.pvs.pvs().pvs(r16, new AnonymousClass1(this));
        r8 = r8 + 1;
        goto L28
    L30:
        return;
    L11:
        if (rCZ.qh(r9.NB()) == true) goto L13;
        r10.icD();
    L31:
        pvs(r13, false, r7, r14);
    }

    static /* synthetic */ Context pvs(NB r0) {
        return r0.icD;
    }

    static /* synthetic */ com.bytedance.sdk.component.so.so pvs(NB r0, com.bytedance.sdk.component.so.so r1) {
        r0.NB = r1;
        return r1;
    }

    public static NB pvs(Context r2) {
        if (pvs != null) goto L15;
        monitor-enter(NB.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (pvs != null) goto L9;
        pvs = new NB(r2);     // Catch: Throwable -> L11
    L9:
        monitor-exit(NB.class);     // Catch: Throwable -> L11
    L15:
        return pvs;
    }

    private void pvs(final AdSlot r13, final boolean r14, final gA r15, final com.bytedance.sdk.openadsdk.common.Jd r16) {
        final long r5 = System.currentTimeMillis();
        uc r8 = new uc();
        if (r14 == false) goto L5;
        int r1 = 2;
    L6:
        r8.vG = r1;
        if (mnm.Jd().kj(r13.getCodeId()) == false) goto L9;
    L12:
        r8.so = 2;
    L13:
        mnm.vG().pvs(r13, r8, 8, new AnonymousClass3(this, r14, r16, r13, r5, r15));
        return;
    L9:
        if (r13.getExpressViewAcceptedWidth() > 0.0f) goto L12;
        if (r13.isExpressAd() == false) goto L13;
    L5:
        r1 = 1;
        goto L6
    }

    private void pvs(icD r3) {
        if (r3 != null) goto L5;
        return;
    L5:
        if (this.Jd.size() <= 0) goto L7;
        this.Jd.remove(0);
    L7:
        this.Jd.add(r3);
    }

    static /* synthetic */ void pvs(NB r0, com.bytedance.sdk.openadsdk.core.model.pvs r1, cR r2, IP r3, AdSlot r4, boolean r5, gA r6, pvs r7, boolean r8) {
        r0.pvs(r1, r2, r3, r4, r5, r6, r7, r8);
    }

    private void pvs(cR r4, AdSlot r5, final pvs r6, gA r7, final IP r8, final boolean r9) {
        boolean r10 = true;
        boolean r0 = false;
        if (r6 == null) goto L8;
        if (r9 == true) goto L10;
        if (mnm.Jd().uc() != 1) goto L8;
    L10:
        if (rCZ.qh(r4) == false) goto L12;
    L16:
        r0 = r10;
    L17:
        if (r0 == false) goto L20;
        r6.onAdLoaded(r8.pvs());
        return;
    L20:
        return;
    L12:
        if (cR.NB(r4) == false) goto L16;
        if (Build.VERSION.SDK_INT < 23) goto L16;
        r4.od();
        com.bytedance.sdk.openadsdk.core.video.pvs.icD r11 = cR.pvs(CacheDirFactory.getICacheDir(r4.LHy()).pvs(), r4);
        r11.pvs("material_meta", r4);
        r11.pvs("ad_slot", r5);
        com.bytedance.sdk.openadsdk.core.video.Jd.pvs.pvs(r11, new AnonymousClass2(this, r6, r9, r8));
    L8:
        r10 = false;
        goto L10
    }

    private void pvs(final com.bytedance.sdk.openadsdk.core.model.pvs r15, cR r16, final IP r17, final AdSlot r18, final boolean r19, gA r20, final pvs r21, final boolean r22) {
        com.bytedance.sdk.openadsdk.core.video.icD.pvs.pvs().pvs(r16, new AnonymousClass4(this));
        boolean r0 = true;
        if (r19 == true) goto L5;
    L14:
        boolean r11 = false;
        if (r21 == null) goto L20;
        if (r22 == true) goto L22;
        if (mnm.Jd().uc() != 1) goto L20;
    L22:
        if (rCZ.qh(r16) == false) goto L24;
    L32:
        Jd.pvs(this.icD).pvs(r18, r15);
    L33:
        r11 = r0;
    L34:
        if (r11 == false) goto L37;
        r21.onAdLoaded(r17.pvs());
        return;
    L37:
        return;
    L24:
        if (cR.NB(r16) == true) goto L26;
        if (r19 == false) goto L33;
    L26:
        if (Build.VERSION.SDK_INT >= 23) goto L28;
        Jd.pvs(this.icD).pvs(r16, new AnonymousClass6(this, r19, r17, r21, r22, r18, r15));
        goto L34
    L28:
        if (r16.od() == null) goto L33;
        com.bytedance.sdk.openadsdk.core.video.pvs.icD r12 = cR.pvs(CacheDirFactory.getICacheDir(r16.LHy()).pvs(), r16);
        r12.pvs("material_meta", r16);
        r12.pvs("ad_slot", r18);
        com.bytedance.sdk.openadsdk.core.video.Jd.pvs.pvs(r12, new AnonymousClass5(this, r17, r19, r21, r22, r18, r15));
    L20:
        r0 = false;
        goto L22
    L5:
        if (rCZ.qh(r16) == true) goto L14;
        if (cR.NB(r16) == false) goto L14;
        if (mnm.Jd().Gp(r18.getCodeId()).Jd != 1) goto L14;
        if (com.bytedance.sdk.component.utils.mnm.Jd(this.icD) == true) goto L14;
        pvs(new icD(r16, r18));
    }

    static /* synthetic */ List vG(NB r0) {
        return r0.Jd;
    }

    private void vG() {
        if (this.vG.get() == true) goto L5;
        return;
    L5:
        this.vG.set(false);
        ny.pvs(this.sUS);     // Catch: Exception -> L8
        return;
    }

    protected void finalize() throws Throwable {
        super.finalize();
        if (this.NB != null) goto L9;
    L6:
        vG();
        return;
    L9:
        com.bytedance.sdk.component.utils.so.pvs().removeCallbacks(this.NB);     // Catch: Exception -> L8
    L5:
        this.NB = null;
        goto L6
    }

    public void icD(AdSlot r4) {
        if (r4 != null) goto L4;
    L6:
        pvs(r4, true, gA.pvs(), null);
        return;
    L4:
        if (TextUtils.isEmpty(r4.getBidAdm()) == true) goto L6;
    }

    public void pvs() {
        Jd.pvs(this.icD).pvs();     // Catch: Throwable -> L4
        return;
    }

    public void pvs(AdSlot r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (TextUtils.isEmpty(r3.getCodeId()) == false) goto L7;
        return;
    L7:
        if (Jd.pvs(this.icD).icD(r3.getCodeId()) == null) goto L9;
        return;
    L9:
        icD(r3);
    }

    public void pvs(AdSlot r1, com.bytedance.sdk.openadsdk.common.Jd r2) {
        icD(r1, r2);
    }

    public void pvs(String r2) {
        Jd.pvs(this.icD).pvs(r2);
    }
}
