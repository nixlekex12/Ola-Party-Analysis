package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadListener;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.model.uc;
import com.bytedance.sdk.openadsdk.utils.ae;
import com.bytedance.sdk.openadsdk.utils.gA;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class NB {
    private static final Set<NB> Wyp = null;
    private final gA IP;
    private PAGBannerAdLoadListener Jd;
    private ScheduledFuture<?> Ju;
    private int Mxy;
    private final AtomicBoolean NB;
    private final com.bytedance.sdk.openadsdk.core.vA icD;
    private ScheduledFuture<?> kj;
    private AdSlot pvs;
    private final ScheduledFuture<?> qh;
    private List<cR> sUS;
    private pvs so;
    private final Context vG;
    private List<cR> yiw;

    public interface pvs {
        void pvs();

        void pvs(List<cR> r1);
    }

    static {
        Wyp = Collections.synchronizedSet(new HashSet());
    }

    private NB(Context r3) {
        this.NB = new AtomicBoolean(false);
        this.Mxy = 5;
        this.qh = null;
        this.kj = null;
        this.Ju = null;
        this.IP = gA.icD();
        this.icD = com.bytedance.sdk.openadsdk.core.mnm.vG();
        if (r3 == null) goto L5;
        Context r4 = r3.getApplicationContext();
    L6:
        this.vG = r4;
        Wyp.add(this);
        return;
    L5:
        r4 = com.bytedance.sdk.openadsdk.core.mnm.pvs();
        goto L6
    }

    static /* synthetic */ void Jd(NB r0) {
        r0.pvs();
    }

    static /* synthetic */ List icD(NB r0) {
        return r0.yiw;
    }

    static /* synthetic */ List icD(NB r0, List r1) {
        r0.yiw = r1;
        return r1;
    }

    private void icD() {
        Wyp.remove(this);
    }

    static /* synthetic */ void icD(NB r0, gA r1) {
        r0.icD(r1);
    }

    private void icD(gA r5) {
        if (this.Jd == null) goto L20;
        PAGBannerAd r6 = null;
        Iterator<cR> r0 = this.yiw.iterator();
    L6:
        if (r0.hasNext() == false) goto L9;
        r6 = pvs(r0.next());
        if (r6 == null) goto L6;
    L9:
        if (r6 != null) goto L11;
        this.Jd.onError(103, com.bytedance.sdk.openadsdk.core.yiw.pvs(103));
        pvs(103);
        return;
    L11:
        if (TextUtils.isEmpty(this.pvs.getBidAdm()) == true) goto L13;
        long r1 = this.IP.vG();
        com.bytedance.sdk.openadsdk.Wyp.vG.pvs(this.yiw.get(0), r1);
    L13:
        this.Jd.onAdLoaded(r6);
        return;
    }

    private void icD(boolean r2) {
        ScheduledFuture<?> r0 = this.Ju;     // Catch: Throwable -> L8
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isCancelled() == true) goto L12;
        this.Ju.cancel(r2);     // Catch: Throwable -> L8
        return;
    L12:
        return;
    }

    private PAGBannerAd pvs(cR r4) {
        if (this.Mxy == 1) goto L5;
        return null;
    L5:
        if (r4.od() == null) goto L9;
        return new com.bytedance.sdk.openadsdk.core.bannerexpress.vG(this.vG, r4, this.pvs);
    L9:
        return new com.bytedance.sdk.openadsdk.core.bannerexpress.pvs(this.vG, r4, this.pvs);
    }

    public static NB pvs(Context r1) {
        return new NB(r1);
    }

    static /* synthetic */ gA pvs(NB r0) {
        return r0.IP;
    }

    static /* synthetic */ List pvs(NB r0, List r1) {
        r0.sUS = r1;
        return r1;
    }

    private void pvs() {
        List<cR> r0 = this.sUS;
        if (r0 == null) goto L5;
        r0.clear();
    L5:
        List<cR> r1 = this.yiw;
        if (r1 == null) goto L8;
        r1.clear();
    L8:
        pvs(true);
        icD(true);
        vG(true);
        icD();
    }

    private void pvs(int r4) {
        List<cR> r0 = this.sUS;
        if (r0 != null) goto L5;
    L7:
        String r1 = "";
    L8:
        com.bytedance.sdk.openadsdk.Wyp.pvs.Jd r5 = com.bytedance.sdk.openadsdk.Wyp.pvs.Jd.icD().pvs(this.Mxy).vG(this.pvs.getCodeId()).NB(r1).icD(r4).sUS(com.bytedance.sdk.openadsdk.core.yiw.pvs(r4));
        com.bytedance.sdk.openadsdk.Wyp.vG.pvs().pvs(r5);
        return;
    L5:
        if (r0.size() <= 0) goto L7;
        r1 = this.sUS.get(0).Yjw();
        goto L8
    }

    private void pvs(int r3, String r4) {
        if (this.NB.getAndSet(false) == false) goto L12;
        PAGBannerAdLoadListener r0 = this.Jd;
        if (r0 == null) goto L7;
        r0.onError(r3, r4);
    L7:
        pvs r5 = this.so;
        if (r5 == null) goto L10;
        r5.pvs();
    L10:
        pvs();
        return;
    }

    private void pvs(AdSlot r5) {
        List<cR> r0 = this.sUS;
        if (r0 != null) goto L5;
        return;
    L5:
        Iterator<cR> r1 = r0.iterator();
    L7:
        if (r1.hasNext() == false) goto L19;
        cR r2 = r1.next();
        if (cR.NB(r2) == false) goto L7;
        if (r2.od() == null) goto L7;
        if (r2.od().qh() == null) goto L7;
        int r3 = r2.yTz();
        if (com.bytedance.sdk.openadsdk.core.mnm.Jd().NB(String.valueOf(r3)) == false) goto L7;
        if (com.bytedance.sdk.openadsdk.core.mnm.Jd().joF() == false) goto L7;
        com.bytedance.sdk.openadsdk.core.video.pvs.icD r4 = cR.pvs(CacheDirFactory.getICacheDir(r2.LHy()).vG(), r2);
        r4.pvs("material_meta", r2);
        r4.pvs("ad_slot", r5);
        com.bytedance.sdk.openadsdk.core.video.Jd.pvs.pvs(r4, null);
        goto L7
    }

    private void pvs(final AdSlot r4, com.bytedance.sdk.openadsdk.common.Jd r5) {
        if (r4 != null) goto L4;
        return;
    L4:
        uc r6 = new uc();
        r6.so = 2;
        this.icD.pvs(r4, r6, this.Mxy, new AnonymousClass1(this, r4));
    }

    static /* synthetic */ void pvs(NB r0, int r1, String r2) {
        r0.pvs(r1, r2);
    }

    static /* synthetic */ void pvs(NB r0, AdSlot r1) {
        r0.pvs(r1);
    }

    static /* synthetic */ void pvs(NB r0, gA r1) {
        r0.pvs(r1);
    }

    private void pvs(final gA r3) {
        if (this.NB.getAndSet(false) == false) goto L6;
        ae.pvs(new AnonymousClass2(this, r3));
        return;
    }

    private void pvs(boolean r3) {
        ScheduledFuture<?> r0 = this.kj;     // Catch: Throwable -> L8
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isCancelled() == true) goto L12;
        com.bytedance.sdk.component.utils.Ju.pvs("ExpressAdLoadManager", "CheckValidFutureTask-->cancel......success=".concat(String.valueOf(this.kj.cancel(r3))));     // Catch: Throwable -> L8
        return;
    L12:
        return;
    }

    static /* synthetic */ pvs vG(NB r0) {
        return r0.so;
    }

    private void vG(boolean r3) {
        ScheduledFuture<?> r0 = this.qh;     // Catch: Throwable -> L8
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isCancelled() == true) goto L12;
        com.bytedance.sdk.component.utils.Ju.pvs("ExpressAdLoadManager", "TimeOutFutureTask-->cancel......success=".concat(String.valueOf(this.qh.cancel(r3))));     // Catch: Throwable -> L8
        return;
    L12:
        return;
    }

    public void pvs(AdSlot r7, int r8, @NonNull com.bytedance.sdk.openadsdk.common.Jd r9, int r10) {
        pvs(r7, r8, r9, null, r10);
    }

    public void pvs(AdSlot r1, int r2, @Nullable com.bytedance.sdk.openadsdk.common.Jd r3, @Nullable pvs r4, int r5) {
        this.IP.Jd();
        if (this.NB.get() == false) goto L6;
        com.bytedance.sdk.component.utils.Ju.pvs("ExpressAdLoadManager", "express ad is loading...");
        return;
    L6:
        this.Mxy = r2;
        this.NB.set(true);
        this.pvs = r1;
        if ((r3 instanceof PAGBannerAdLoadListener) == false) goto L9;
        this.Jd = (PAGBannerAdLoadListener) r3;
    L9:
        this.so = r4;
        pvs(r1, r3);
    }
}
