package com.bytedance.sdk.openadsdk.component.reward;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.ny;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.model.rCZ;
import com.bytedance.sdk.openadsdk.core.model.uc;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public class kj {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile kj pvs;
    private final List<icD> Jd;
    private com.bytedance.sdk.component.so.so NB;
    private final Context icD;
    private final ny.pvs sUS;
    private final AtomicBoolean vG;

    public static class icD extends com.bytedance.sdk.component.so.so {
        AdSlot icD;
        cR pvs;
        com.bytedance.sdk.openadsdk.core.model.pvs vG;

        icD(cR r2, AdSlot r3, com.bytedance.sdk.openadsdk.core.model.pvs r4) {
            super("Reward Task");
            this.pvs = r2;
            this.icD = r3;
            this.vG = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            cR r0 = this.pvs;
            if (r0 != null) goto L6;
            return;
        L6:
            if (Build.VERSION.SDK_INT >= 23) goto L8;
            qh.pvs(mnm.pvs()).pvs(this.pvs, new AnonymousClass2(this));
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

    private static class pvs implements PAGRewardedAdLoadListener {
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
        public /* synthetic */ void onAdLoaded(PAGRewardedAd r1) {
            pvs(r1);
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.Jd
        public void onError(int r4, String r5) {
            if (this.vG.decrementAndGet() <= 0) goto L5;
            return;
        L5:
            if ((this.pvs instanceof PAGRewardedAdLoadListener) == true) goto L7;
            return;
        L7:
            if (this.icD.compareAndSet(false, true) == false) goto L12;
            this.pvs.onError(r4, r5);
            com.bytedance.sdk.openadsdk.Wyp.vG.pvs("choose_ad_load_error", false, new AnonymousClass1(this));
            return;
        }

        public void pvs(PAGRewardedAd r4) {
            this.vG.decrementAndGet();
            if ((this.pvs instanceof PAGRewardedAdLoadListener) == true) goto L5;
            return;
        L5:
            if (this.icD.compareAndSet(false, true) == false) goto L9;
            ((PAGRewardedAdLoadListener) this.pvs).onAdLoaded(r4);
            return;
        }
    }

    private kj(Context r3) {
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

    static /* synthetic */ com.bytedance.sdk.component.so.so icD(kj r0) {
        return r0.NB;
    }

    private void icD() {
        if (this.vG.get() == false) goto L5;
        return;
    L5:
        this.vG.set(true);
        ny.pvs(this.sUS, this.icD);
    }

    private void icD(AdSlot r11, com.bytedance.sdk.openadsdk.common.Jd r12) {
        int r1 = 0;
        if (TextUtils.isEmpty(r11.getBidAdm()) == false) goto L31;
        com.bytedance.sdk.openadsdk.core.model.pvs r0 = qh.pvs(this.icD).icD(r11.getCodeId());
        if (r0 == null) goto L31;
        if (r0.Jd() == false) goto L31;
        bNS r2 = new bNS(this.icD, r0, r11);
        if (r0.sUS() == false) goto L11;
    L13:
        if (r12 == null) goto L28;
        if (r0.sUS() == false) goto L17;
    L21:
        pvs r9 = new pvs(r12, r0, null);
        int r13 = 0;
    L23:
        if (r13 >= r0.vG().size()) goto L28;
        pvs(r0.vG().get(r13), r11, r9, r2, r0.sUS());
        if (r0.qh() == true) goto L28;
        r13 = r13 + 1;
        goto L23
    L17:
        if ((r12 instanceof PAGRewardedAdLoadListener) == false) goto L21;
        if (mnm.Jd().uc() != 0) goto L21;
        ((PAGRewardedAdLoadListener) r12).onAdLoaded(r2.pvs());
    L28:
        if (r1 >= r0.vG().size()) goto L30;
        cR r14 = r0.vG().get(r1);
        com.bytedance.sdk.openadsdk.core.video.icD.pvs.pvs().pvs(r14, new AnonymousClass1(this));
        r1 = r1 + 1;
        goto L28
    L30:
        return;
    L11:
        if (rCZ.qh(r0.NB()) == true) goto L13;
        r2.icD();
    L31:
        pvs(r11, false, r12);
    }

    static /* synthetic */ Context pvs(kj r0) {
        return r0.icD;
    }

    static /* synthetic */ com.bytedance.sdk.component.so.so pvs(kj r0, com.bytedance.sdk.component.so.so r1) {
        r0.NB = r1;
        return r1;
    }

    public static kj pvs(Context r2) {
        if (pvs != null) goto L15;
        monitor-enter(kj.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (pvs != null) goto L9;
        pvs = new kj(r2);     // Catch: Throwable -> L11
    L9:
        monitor-exit(kj.class);     // Catch: Throwable -> L11
    L15:
        return pvs;
    }

    private void pvs(final AdSlot r12, final boolean r13, final com.bytedance.sdk.openadsdk.common.Jd r14) {
        if (com.bytedance.sdk.component.utils.Ju.Jd() == false) goto L5;
        com.bykv.vk.openvk.component.video.api.sUS.icD.pvs(r12.getBidAdm());
    L5:
        final long r6 = System.currentTimeMillis();
        uc r0 = new uc();
        if (r13 == false) goto L8;
        int r2 = 2;
    L9:
        r0.icD = r2;
        if (mnm.Jd().kj(r12.getCodeId()) == false) goto L12;
    L15:
        r0.so = 2;
    L16:
        mnm.vG().pvs(r12, r0, 7, new AnonymousClass3(this, r13, r14, r12, r6));
        return;
    L12:
        if (r12.getExpressViewAcceptedWidth() > 0.0f) goto L15;
        if (r12.isExpressAd() == false) goto L16;
    L8:
        r2 = 1;
        goto L9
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

    static /* synthetic */ void pvs(kj r0, com.bytedance.sdk.openadsdk.core.model.pvs r1, cR r2, bNS r3, AdSlot r4, boolean r5, pvs r6, boolean r7) {
        r0.pvs(r1, r2, r3, r4, r5, r6, r7);
    }

    private void pvs(cR r5, AdSlot r6, final pvs r7, final bNS r8, final boolean r9) {
        boolean r0 = true;
        boolean r1 = false;
        if (r7 == null) goto L8;
        if (r9 == true) goto L10;
        if (mnm.Jd().uc() != 1) goto L8;
    L10:
        if (rCZ.qh(r5) == false) goto L12;
    L14:
        r1 = r0;
    L15:
        if (r1 == false) goto L18;
        r7.onAdLoaded(r8.pvs());
        return;
    L18:
        return;
    L12:
        if (Build.VERSION.SDK_INT < 23) goto L14;
        com.bytedance.sdk.openadsdk.core.video.pvs.icD r2 = cR.pvs(CacheDirFactory.getICacheDir(r5.LHy()).pvs(), r5);
        r2.pvs("material_meta", r5);
        r2.pvs("ad_slot", r6);
        com.bytedance.sdk.openadsdk.core.video.Jd.pvs.pvs(r2, new AnonymousClass2(this, r7, r9, r8));
    L8:
        r0 = false;
        goto L10
    }

    private void pvs(final com.bytedance.sdk.openadsdk.core.model.pvs r15, cR r16, final bNS r17, final AdSlot r18, final boolean r19, final pvs r20, final boolean r21) {
        com.bytedance.sdk.openadsdk.core.video.icD.pvs.pvs().pvs(r16, new AnonymousClass4(this));
        boolean r0 = true;
        if (r19 == true) goto L5;
    L12:
        boolean r11 = false;
        if (r20 == null) goto L18;
        if (r21 == true) goto L20;
        if (mnm.Jd().uc() != 1) goto L18;
    L20:
        if (rCZ.qh(r16) == false) goto L22;
        qh.pvs(this.icD).pvs(r18, r15);
    L28:
        r11 = r0;
    L29:
        if (r11 == false) goto L32;
        r20.onAdLoaded(r17.pvs());
        return;
    L32:
        return;
    L22:
        if (Build.VERSION.SDK_INT >= 23) goto L24;
        qh.pvs(this.icD).pvs(r16, new AnonymousClass6(this, r19, r17, r20, r21, r18, r15));
        goto L29
    L24:
        if (r16.od() == null) goto L28;
        com.bytedance.sdk.openadsdk.core.video.pvs.icD r12 = cR.pvs(CacheDirFactory.getICacheDir(r16.LHy()).pvs(), r16);
        r12.pvs("material_meta", r16);
        r12.pvs("ad_slot", r18);
        com.bytedance.sdk.openadsdk.core.video.Jd.pvs.pvs(r12, new AnonymousClass5(this, r17, r19, r20, r21, r18, r15));
    L18:
        r0 = false;
        goto L20
    L5:
        if (rCZ.qh(r16) == true) goto L12;
        if (mnm.Jd().Gp(r18.getCodeId()).Jd != 1) goto L12;
        if (com.bytedance.sdk.component.utils.mnm.Jd(this.icD) == true) goto L12;
        pvs(new icD(r16, r18, r15));
    }

    static /* synthetic */ List vG(kj r0) {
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

    public void icD(AdSlot r3) {
        if (r3 != null) goto L4;
    L6:
        pvs(r3, true, null);
        return;
    L4:
        if (TextUtils.isEmpty(r3.getBidAdm()) == true) goto L6;
    }

    public void pvs() {
        qh.pvs(this.icD).pvs();     // Catch: Throwable -> L4
        return;
    }

    public void pvs(AdSlot r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (TextUtils.isEmpty(r3.getCodeId()) == false) goto L7;
        return;
    L7:
        if (qh.pvs(this.icD).icD(r3.getCodeId()) == null) goto L9;
        return;
    L9:
        icD(r3);
    }

    public void pvs(AdSlot r1, com.bytedance.sdk.openadsdk.common.Jd r2) {
        icD(r1, r2);
    }

    public void pvs(String r2) {
        qh.pvs(this.icD).pvs(r2);
    }
}
