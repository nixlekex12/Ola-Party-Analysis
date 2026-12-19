package com.bytedance.sdk.openadsdk.component.reward.pvs;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.dyT;
import com.bytedance.sdk.openadsdk.component.reward.top.TopProxyLayout;
import com.bytedance.sdk.openadsdk.component.reward.view.RewardFullBaseLayout;
import com.bytedance.sdk.openadsdk.core.model.cR;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class pvs {
    public boolean Ayu;
    public boolean BSi;
    public boolean Ca;
    public int CjQ;
    public final Mxy CvL;
    public boolean Cwg;
    public final so Gp;
    public boolean HWd;
    public final AtomicBoolean IP;
    public final boolean Jd;
    public final AtomicBoolean Ju;
    public int Mxy;
    public final String NB;
    public final AtomicBoolean OT;
    public final com.bytedance.sdk.openadsdk.core.video.vG.icD OhP;
    public float OyE;
    public final kj Pj;
    public final dyT SE;
    private long Wby;
    public final AtomicBoolean Wyp;
    public com.bytedance.sdk.openadsdk.utils.qh Ye;
    public final Jd ZhG;
    public com.bytedance.sdk.openadsdk.component.reward.icD.icD Zm;
    public boolean ZsW;
    public final sUS ae;
    public final AtomicBoolean bNS;
    public com.bytedance.sdk.openadsdk.common.so cGU;
    public final AtomicBoolean cR;

    @NonNull
    public final qh cRf;
    public int cnN;
    public final com.bytedance.sdk.openadsdk.component.reward.view.vG dX;
    public final bNS dx;
    public final yiw dyT;
    public boolean ea;

    @Nullable
    public com.bytedance.sdk.openadsdk.activity.sUS elv;
    public final vG gA;
    public final com.bytedance.sdk.openadsdk.component.reward.view.NB gSd;
    public final cR icD;
    public final Context jhZ;
    public com.bytedance.sdk.openadsdk.Mxy.so jlb;
    public int joF;
    public final AtomicBoolean kj;
    public final AtomicBoolean mnm;
    public long neB;

    @NonNull
    public final IP ny;

    @NonNull
    public final Activity od;
    public final int pvs;
    public final RewardFullBaseLayout qD;
    public boolean qd;
    public final AtomicBoolean qh;
    public final AtomicBoolean rCZ;
    public boolean rW;
    public final NB sP;
    public final int sUS;
    public int so;
    public String sq;
    private long tCd;
    public TopProxyLayout tQ;
    public int thO;
    public final AtomicBoolean uc;
    public final AtomicBoolean vA;
    public final boolean vG;
    public final boolean yWX;
    public final boolean yiw;
    public final AtomicBoolean zM;

    public pvs(@NonNull Activity r5, dyT r6, @NonNull cR r7, com.bytedance.sdk.openadsdk.core.video.vG.icD r8, int r9) {
        boolean r1 = false;
        this.Wyp = new AtomicBoolean(false);
        this.qh = new AtomicBoolean(false);
        this.kj = new AtomicBoolean(false);
        this.Ju = new AtomicBoolean(false);
        this.IP = new AtomicBoolean(false);
        this.bNS = new AtomicBoolean(false);
        this.mnm = new AtomicBoolean(false);
        this.vA = new AtomicBoolean(false);
        this.cR = new AtomicBoolean(false);
        this.zM = new AtomicBoolean(false);
        this.uc = new AtomicBoolean(false);
        this.rCZ = new AtomicBoolean(false);
        this.OT = new AtomicBoolean(false);
        this.ZsW = false;
        this.cnN = 1;
        this.neB = 0;
        this.od = r5;
        this.OhP = r8;
        Context r10 = com.bytedance.sdk.openadsdk.core.mnm.pvs();
        this.jhZ = r10;
        this.icD = r7;
        this.pvs = r9;
        if (r9 == 0) goto L7;
        if (r9 == 2) goto L7;
        boolean r3 = false;
    L8:
        this.yWX = r3;
        if (r9 == 0) goto L13;
        if (r9 == 1) goto L13;
        boolean r4 = false;
    L14:
        this.HWd = r4;
        this.SE = r6;
        if (r7.jlb().getDurationSlotType() != 7) goto L17;
        r1 = true;
    L17:
        this.Jd = r1;
        if (r1 == false) goto L20;
        String r11 = "rewarded_video";
    L21:
        this.NB = r11;
        this.Ca = r7.pvs();
        this.yiw = com.bytedance.sdk.openadsdk.core.model.mnm.Mxy(r7);
        int r12 = r7.yTz();
        this.sUS = r12;
        this.ea = com.bytedance.sdk.openadsdk.core.mnm.Jd().vA(String.valueOf(r12));
        this.vG = com.bytedance.sdk.openadsdk.core.settings.mnm.Lxj().IP(String.valueOf(r12));
        if (r9 != 2) goto L24;
        Mxy r13 = new Wyp(this);
    L25:
        this.CvL = r13;
        if (r9 != 2) goto L29;
        com.bytedance.sdk.openadsdk.component.reward.view.NB r14 = new com.bytedance.sdk.openadsdk.component.reward.view.sUS(this);
    L32:
        this.gSd = r14;
        this.qD = new RewardFullBaseLayout(this);
        this.ny = new IP(this);
        this.ZhG = new Jd(this);
        this.dyT = new yiw(this);
        this.dX = new com.bytedance.sdk.openadsdk.component.reward.view.vG(this);
        this.dx = new bNS(this);
        this.Pj = new kj(this);
        this.cRf = new qh(this);
        this.sP = new NB(this);
        this.Gp = new so(this);
        this.ae = new sUS(this);
        this.gA = new vG(this);
        this.jlb = new com.bytedance.sdk.openadsdk.Mxy.so(r10);
        this.Ye = com.bytedance.sdk.openadsdk.utils.sUS.pvs(r5, new AnonymousClass1(this));
        return;
    L29:
        if (r7.pvs() == false) goto L31;
        r14 = new com.bytedance.sdk.openadsdk.component.reward.view.NB(this);
        goto L32
    L31:
        r14 = new com.bytedance.sdk.openadsdk.component.reward.view.Jd(this);
        goto L32
    L24:
        r13 = new Mxy(this);
        goto L25
    L20:
        r11 = "fullscreen_interstitial_ad";
    L13:
        r4 = true;
    L7:
        r3 = true;
        goto L8
    }

    public void icD() {
        if (this.tCd > 0) goto L5;
        this.tCd = SystemClock.elapsedRealtime();
    L5:
        this.Wby += SystemClock.elapsedRealtime() - this.tCd;
    }

    public void pvs() {
        this.tCd = SystemClock.elapsedRealtime();
    }

    public void pvs(boolean r2) {
        this.rW = r2;
        this.cRf.Jd(r2);
    }

    public long vG() {
        return this.Wby + (SystemClock.elapsedRealtime() - this.tCd);
    }
}
