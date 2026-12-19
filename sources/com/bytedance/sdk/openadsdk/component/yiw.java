package com.bytedance.sdk.openadsdk.component;

import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.dyT;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdLoadListener;
import com.bytedance.sdk.openadsdk.core.Ju;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.model.ny;
import com.bytedance.sdk.openadsdk.core.model.uc;
import com.bytedance.sdk.openadsdk.core.vA;
import com.bytedance.sdk.openadsdk.utils.ae;
import com.bytedance.sdk.openadsdk.utils.gA;
import com.google.android.gms.location.LocationRequest;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class yiw implements dyT.pvs {
    private final AtomicBoolean Jd;
    private volatile int Mxy;
    private int NB;
    private final ny Wyp;
    private final vA<com.bytedance.sdk.openadsdk.icD.pvs> icD;
    private final Context pvs;
    private boolean qh;
    private AdSlot sUS;
    private int so;
    private final sUS vG;
    private PAGAppOpenAdLoadListener yiw;

    public yiw(Context r3) {
        this.Jd = new AtomicBoolean(false);
        this.NB = 0;
        this.Mxy = 0;
        this.Wyp = new ny();
        if (r3 == null) goto L5;
        Context r4 = r3.getApplicationContext();
    L6:
        this.pvs = r4;
        this.icD = mnm.vG();
        this.vG = sUS.pvs(this.pvs);
        return;
    L5:
        r4 = mnm.pvs();
        goto L6
    }

    static /* synthetic */ AdSlot Jd(yiw r0) {
        return r0.sUS;
    }

    static /* synthetic */ int icD(yiw r0) {
        return r0.NB;
    }

    private void icD(@NonNull final AdSlot r5) {
        final gA r0 = gA.pvs();
        this.Mxy = 1;
        uc r2 = new uc();
        r2.Wyp = this.Wyp;
        r2.Jd = 1;
        r2.so = 2;
        this.icD.pvs(r5, r2, 3, new AnonymousClass1(this, r5, r0));
    }

    static /* synthetic */ int pvs(yiw r0, int r1) {
        r0.Mxy = r1;
        return r1;
    }

    public static yiw pvs(Context r1) {
        return new yiw(r1);
    }

    static /* synthetic */ ny pvs(yiw r0) {
        return r0.Wyp;
    }

    private void pvs() {
        final String r1 = "tryGetAppOpenAdFromCache";
        ae.icD(new AnonymousClass2(this, r1));
    }

    private void pvs(com.bytedance.sdk.openadsdk.component.NB.icD r11) {
        int r0 = r11.icD();
        int r1 = r11.vG();
        if (this.Jd.get() == false) goto L12;
        if (r0 != 1) goto L43;
        if (r1 == 100) goto L7;
        return;
    L7:
        if (r11.pvs() == false) goto L45;
        com.bytedance.sdk.openadsdk.component.NB.pvs r2 = new com.bytedance.sdk.openadsdk.component.NB.pvs(this.NB, r11.Jd());
        sUS.pvs(mnm.pvs()).pvs(r2);
        if (this.qh == true) goto L46;
        com.bytedance.sdk.openadsdk.component.Jd.pvs.pvs(r11.Jd(), 1, this.Wyp);
        return;
    L46:
        return;
    L45:
        return;
    L43:
        return;
    L12:
        if (r0 != 1) goto L34;
        if (this.yiw == null) goto L20;
        Context r6 = this.pvs;
        cR r7 = r11.Jd();
        if (r1 != 101) goto L18;
        boolean r8 = true;
    L19:
        Jd r3 = new Jd(r6, r7, r8, this.sUS);
        this.yiw.onAdLoaded(r3);
        goto L20
    L18:
        r8 = false;
    L20:
        this.Jd.set(true);
        if (r1 != 101) goto L24;
        com.bytedance.sdk.openadsdk.component.Jd.pvs.pvs(r11.Jd(), this.Wyp.pvs().vG());
        return;
    L24:
        if (r1 != 100) goto L47;
        com.bytedance.sdk.openadsdk.component.Jd.pvs.pvs(r11.Jd(), 0, this.Wyp);
        this.qh = true;
        if (this.Wyp.pvs == false) goto L28;
        return;
    L28:
        if (com.bytedance.sdk.openadsdk.core.settings.mnm.Lxj().dX(this.sUS.getCodeId()) != 0) goto L31;
        this.vG.pvs(this.sUS);
        return;
    L31:
        com.bytedance.sdk.openadsdk.component.NB.pvs r4 = new com.bytedance.sdk.openadsdk.component.NB.pvs(this.NB, r11.Jd());
        this.vG.pvs(r4);
        return;
    L47:
        return;
    L34:
        if (r0 == 2) goto L36;
        if (r0 == 3) goto L36;
        return;
    L36:
        PAGAppOpenAdLoadListener r5 = this.yiw;
        if (r5 == null) goto L39;
        r5.onError(r11.NB(), r11.sUS());
    L39:
        this.Jd.set(true);
        if (r0 != 3) goto L50;
        com.bytedance.sdk.openadsdk.component.Jd.pvs.pvs(this.Mxy, this.so);
        return;
    }

    static /* synthetic */ void pvs(yiw r0, com.bytedance.sdk.openadsdk.component.NB.icD r1) {
        r0.pvs(r1);
    }

    static /* synthetic */ void pvs(yiw r0, cR r1, AdSlot r2, boolean r3) {
        r0.pvs(r1, r2, r3);
    }

    static /* synthetic */ void pvs(yiw r0, cR r1, boolean r2) {
        r0.pvs(r1, r2);
    }

    static /* synthetic */ void pvs(yiw r0, boolean r1) {
        r0.pvs(r1);
    }

    private void pvs(@NonNull final cR r4, AdSlot r5, final boolean r6) {
        this.vG.pvs(r4, r5, this.Wyp, new AnonymousClass3(this, r6, r4));
    }

    private void pvs(@NonNull final cR r4, final boolean r5) {
        this.vG.pvs(r4, this.Wyp, new AnonymousClass4(this, r5, r4));
    }

    private void pvs(boolean r2) {
        if (r2 == false) goto L5;
        this.vG.yiw(this.NB);
    L5:
        if (com.bytedance.sdk.openadsdk.core.settings.mnm.Lxj().dX(this.sUS.getCodeId()) != 1) goto L8;
        icD(this.sUS);
        return;
    }

    static /* synthetic */ sUS vG(yiw r0) {
        return r0.vG;
    }

    public int pvs(@NonNull AdSlot r1) {
        return Integer.parseInt(r1.getCodeId());
    L4:
        return 0;
    }

    @Override // com.bytedance.sdk.component.utils.dyT.pvs
    public void pvs(Message r5) {
        if (r5.what == 1) goto L5;
        return;
    L5:
        if (this.Jd.get() == false) goto L7;
        return;
    L7:
        pvs(new com.bytedance.sdk.openadsdk.component.NB.icD(3, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, 10002, com.bytedance.sdk.openadsdk.core.yiw.pvs(10002)));
    }

    public void pvs(@NonNull AdSlot r3, com.bytedance.sdk.openadsdk.common.Jd r4, int r5) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r5 > 0) goto L6;
        r5 = 3500;
    L6:
        this.sUS = r3;
        this.Wyp.pvs = !TextUtils.isEmpty(r3.getBidAdm());
        if ((r4 instanceof PAGAppOpenAdLoadListener) == false) goto L9;
        this.yiw = (PAGAppOpenAdLoadListener) r4;
    L9:
        this.NB = pvs(this.sUS);
        this.so = r5;
        this.Wyp.pvs(gA.pvs());
        if (this.Wyp.pvs == false) goto L12;
    L13:
        icD(this.sUS);
    L15:
        if (this.Wyp.pvs == true) goto L18;
        new dyT(Ju.icD().getLooper(), this).sendEmptyMessageDelayed(1, r5);
        pvs();
        return;
    L18:
        return;
    L12:
        if (com.bytedance.sdk.openadsdk.core.settings.mnm.Lxj().dX(this.sUS.getCodeId()) != 0) goto L15;
        goto L13
    }
}
