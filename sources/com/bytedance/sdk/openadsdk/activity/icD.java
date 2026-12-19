package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.uc;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.Mxy.so;
import com.bytedance.sdk.openadsdk.component.reward.top.TopProxyLayout;
import com.bytedance.sdk.openadsdk.core.Ju;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.model.rCZ;
import com.bytedance.sdk.openadsdk.core.model.zM;
import com.bytedance.sdk.openadsdk.layout.TTProgressIndicator;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.qh;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class icD {
    private static com.bytedance.sdk.openadsdk.apiImpl.Jd.pvs icD;
    private static com.bytedance.sdk.openadsdk.apiImpl.icD.icD vG;
    private com.bytedance.sdk.openadsdk.activity.vG IP;
    private final List<sUS> Jd;
    private PAGFrameLayout Ju;
    private boolean Mxy;
    private final cR NB;
    private boolean OT;
    private Activity Wyp;
    private int ZhG;
    private PAGFrameLayout bNS;
    private Bundle cR;
    private final so dX;
    private Runnable dyT;
    private int kj;
    private PAGTextView mnm;
    private boolean ny;
    public qh pvs;
    private sUS qh;
    private AbstractC0227icD rCZ;
    private final Bundle sUS;
    private com.bytedance.sdk.openadsdk.apiImpl.icD.icD so;
    private TopProxyLayout uc;
    private int vA;
    private com.bytedance.sdk.openadsdk.apiImpl.Jd.pvs yiw;
    private TTProgressIndicator zM;

    public static class Jd {
        public boolean Jd;
        public final int icD;
        public final Bundle pvs;
        public boolean vG;

        public Jd(int r2) {
            this.pvs = new Bundle();
            this.icD = r2;
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.activity.icD$icD, reason: collision with other inner class name */
    static abstract class AbstractC0227icD implements Handler.Callback {
        protected int Jd;
        private boolean Mxy;
        protected int NB;
        private boolean Wyp;
        protected final cR icD;
        protected final icD pvs;
        private final Handler sUS;
        private final Context so;
        protected float vG;
        private final TopProxyLayout yiw;

        public AbstractC0227icD(icD r3, cR r4, TopProxyLayout r5) {
            this.sUS = new Handler(Looper.getMainLooper(), this);
            this.pvs = r3;
            this.icD = r4;
            this.yiw = r5;
            this.so = r5.getContext();
            this.Jd = pvs(r4);
        }

        private void Jd() {
            if (icD.Jd(this.pvs) == false) goto L6;
            this.yiw.NB();
            this.Mxy = true;
            return;
        L6:
            this.Wyp = true;
            this.yiw.sUS();
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(@NonNull Message r11) {
            int r0 = r11.what;
            if (r0 != 1) goto L11;
            if (this.Jd <= 0) goto L9;
            TopProxyLayout r1 = this.yiw;
            Context r4 = this.so;
            int r5 = uc.icD(r4, "tt_reward_full_skip");
            int r8 = this.Jd;
            this.Jd = r8 - 1;
            r1.setSkipText(r4.getString(r5, new Object[]{Integer.valueOf(r8)}));
            if (this.Jd < 0) goto L17;
        L8:
            this.sUS.removeMessages(r11.what);
            this.sUS.sendEmptyMessageDelayed(r11.what, 1000);
        L17:
            return true;
        L9:
            Jd();
            goto L17
        L11:
            if (r0 != 2) goto L17;
            if (this.Jd <= 0) goto L9;
            TopProxyLayout r2 = this.yiw;
            StringBuilder r6 = new StringBuilder();
            int r7 = this.Jd;
            this.Jd = r7 - 1;
            r6.append(r7);
            r6.append("s");
            r2.setSkipText(r6.toString());
            if (this.Jd < 0) goto L17;
            goto L17
        }

        public void icD() {
            if (this.Jd >= 0) goto L5;
            return;
        L5:
            if (this.Mxy == false) goto L7;
            return;
        L7:
            if (this.Wyp == true) goto L12;
            this.sUS.removeMessages(this.NB);
            this.sUS.sendEmptyMessage(this.NB);
            return;
        }

        protected abstract int pvs(cR r1);

        public void pvs() {
            this.sUS.removeMessages(this.NB);
        }

        public void pvs(int r2) {
            if (this.Mxy == false) goto L5;
            return;
        L5:
            if (this.Wyp == true) goto L16;
            float r3 = r2;
            this.vG = r3;
            if (r3 > this.Jd) goto L10;
            this.NB = 2;
            this.Jd = (int) r3;
        L13:
            this.sUS.removeCallbacksAndMessages(null);
            this.sUS.sendEmptyMessage(this.NB);
            return;
        L10:
            if (this.NB != 0) goto L13;
            this.NB = 1;
            goto L13
        }

        public void vG() {
            this.sUS.removeMessages(this.NB);
        }
    }

    static class pvs extends AbstractC0227icD {
        public pvs(icD r1, cR r2, TopProxyLayout r3) {
            super(r1, r2, r3);
        }

        @Override // com.bytedance.sdk.openadsdk.activity.icD.AbstractC0227icD
        protected int pvs(cR r2) {
            return mnm.Jd().zM(String.valueOf(r2.yTz()));
        }
    }

    static class vG extends AbstractC0227icD {
        private final int sUS;
        private boolean so;
        private int yiw;

        public vG(icD r1, cR r2, TopProxyLayout r3) {
            super(r1, r2, r3);
            this.sUS = mnm.Jd().Gp(String.valueOf(r2.yTz())).sUS;
        }

        @Override // com.bytedance.sdk.openadsdk.activity.icD.AbstractC0227icD, android.os.Handler.Callback
        public boolean handleMessage(@NonNull Message r4) {
            if (this.so == false) goto L5;
        L9:
            super.handleMessage(r4);
            return true;
        L5:
            if (this.Jd > this.yiw) goto L9;
            this.so = true;
            sUS r0 = icD.NB(this.pvs);
            if ((r0 instanceof NB) == false) goto L9;
            ((NB) r0).OT();
            goto L9
        }

        @Override // com.bytedance.sdk.openadsdk.activity.icD.AbstractC0227icD
        protected int pvs(cR r2) {
            return mnm.Jd().qh(String.valueOf(r2.yTz()));
        }

        @Override // com.bytedance.sdk.openadsdk.activity.icD.AbstractC0227icD
        public void pvs(int r5) {
            if (this.NB != 0) goto L5;
            boolean r0 = true;
        L6:
            int r2 = this.Jd;
            super.pvs(r5);
            if (r0 == false) goto L15;
            if (this.NB != 1) goto L13;
            int r6 = 3;
        L11:
            this.yiw = r6;
            return;
        L13:
            r6 = (int) ((1.0f - (this.sUS / 100.0f)) * this.vG);
            goto L11
        L15:
            if (this.vG >= r2) goto L18;
            this.yiw = (int) ((1.0f - (this.sUS / 100.0f)) * this.Jd);
            return;
        L18:
            return;
        L5:
            r0 = false;
            goto L6
        }
    }

    public icD(Activity r6, cR r7) {
        this.Jd = new ArrayList();
        this.sUS = new Bundle();
        this.NB = r7;
        this.Wyp = r6;
        this.dX = new so(r6.getApplicationContext());
        int r1 = 0;
        if ((r7 instanceof zM) == false) goto L20;
        com.bytedance.sdk.openadsdk.core.model.pvs r0 = ((zM) r7).wgm();
        if (r0 == null) goto L20;
        boolean r2 = r0.qh();
        this.Mxy = r2;
        if (r2 == false) goto L20;
        if (com.bytedance.sdk.openadsdk.core.settings.mnm.Lxj().Mnp() == true) goto L12;
        this.Mxy = false;
    L12:
        if (this.Mxy == false) goto L20;
        List<cR> r3 = r0.vG();
        if (r3 == null) goto L20;
        Iterator<cR> r4 = r3.iterator();
    L17:
        if (r4.hasNext() == false) goto L20;
        this.Jd.add(pvs(this, r4.next(), r1));
        this.ZhG++;
        r1 = r1 + 1;
    L20:
        if (this.Jd.isEmpty() == false) goto L25;
        if (rCZ.qh(r7) == true) goto L25;
        this.Jd.add(pvs(this, r7, r1));
        r1 = r1 + 1;
    L25:
        if (com.bytedance.sdk.openadsdk.core.settings.mnm.Lxj().IP(String.valueOf(r7.yTz())) == false) goto L27;
    L33:
        this.Jd.add(new com.bytedance.sdk.openadsdk.activity.vG(this, r7, r1));
        return;
    L27:
        if (rCZ.qh(r7) == true) goto L33;
        if (pvs() == false) goto L36;
        this.pvs = com.bytedance.sdk.openadsdk.utils.sUS.pvs(r6, new AnonymousClass1(this));
        return;
    }

    static /* synthetic */ boolean Jd(icD r0) {
        return r0.zM();
    }

    static /* synthetic */ sUS NB(icD r0) {
        return r0.cR();
    }

    private sUS cR() {
        return this.qh;
    }

    static /* synthetic */ cR icD(icD r0) {
        return r0.NB;
    }

    private void icD(sUS r5, Jd r6) {
        if (this.Wyp != null) goto L5;
        return;
    L5:
        icD();
        if (r5 != null) goto L17;
        sUS r2 = this.qh;
        if (r2 == null) goto L10;
        int r3 = r2.Mxy + 1;
    L12:
        if (r3 >= this.Jd.size()) goto L14;
        r5 = this.Jd.get(r3);
    L14:
        if (r5 != null) goto L17;
        pvs(this.qh);
        return;
    L10:
        r3 = 0;
    L17:
        sUS r4 = this.qh;
        if (r4 == null) goto L25;
        if (r4 != r5) goto L21;
        return;
    L21:
        r4.NB(this.Wyp);
        this.qh.vG(this.Wyp);
        View r7 = this.qh.pvs();
        if (r7 == null) goto L24;
        this.bNS.removeView(r7);
    L24:
        this.qh.bNS();
        this.qh.Wyp = false;
    L25:
        r5.Wyp = true;
        r5.pvs(this.Wyp, r6);
        View r0 = r5.pvs();
        if (r0 == null) goto L41;
        ViewParent r8 = r0.getParent();
        if (r8 == null) goto L36;
        if (r8 != this.bNS) goto L33;
        r0.setVisibility(0);
        goto L36
    L33:
        if ((r8 instanceof ViewGroup) == false) goto L36;
        ((ViewGroup) r8).removeView(r0);
    L36:
        if (r0.getParent() != null) goto L39;
        this.bNS.addView(r0, new ViewGroup.LayoutParams(-1, -1));
    L39:
        if (this.Wyp.getWindow().getContainer() != null) goto L41;
        this.Wyp.setContentView(this.Ju);
    L41:
        sUS r1 = this.qh;
        this.qh = r5;
        pvs(r1, r5, r6);
    }

    private static sUS pvs(icD r2, cR r3, int r4) {
        boolean r0 = r3.FJ();
        AdSlot r1 = r3.jlb();
        if (r1 != null) goto L5;
    L8:
        if (r0 == false) goto L12;
        return new NB(r2, r3, r4);
    L12:
        return new com.bytedance.sdk.openadsdk.activity.Jd(r2, r3, r4);
    L5:
        if (r1.getDurationSlotType() != 7) goto L7;
        r0 = true;
        goto L8
    L7:
        r0 = false;
        goto L8
    }

    static /* synthetic */ TopProxyLayout pvs(icD r0) {
        return r0.uc;
    }

    private void pvs(sUS r10, sUS r11, Jd r12) {
        int r2 = 0;
        if (this.Mxy == false) goto L47;
        boolean r0 = r11 instanceof com.bytedance.sdk.openadsdk.activity.pvs;
        if (r0 == false) goto L28;
        this.kj++;
        pvs(0.0f);
        if (this.rCZ == null) goto L9;
    L13:
        int r4 = r11.Mxy;
        int r5 = 0;
    L15:
        if (r4 >= this.Jd.size()) goto L23;
        sUS r6 = this.Jd.get(r4);
        if ((r6 instanceof com.bytedance.sdk.openadsdk.activity.vG) == true) goto L23;
        com.bykv.vk.openvk.component.video.api.vG.icD r7 = r6.so.od();
        if (r7 == null) goto L21;
        r5 = (int) (((double) r5) + r7.sUS());
    L22:
        r4 = r4 + 1;
        goto L15
    L21:
        r5 = (int) (((long) r5) + 10);
    L23:
        this.rCZ.pvs(r5);
        qh r8 = this.pvs;
        if (r8 == null) goto L44;
        if (r10 != null) goto L44;
        r8.pvs(r5 * 1000);
    L44:
        if (r0 == false) goto L46;
        this.mnm.setText(this.Wyp.getString(uc.icD(mnm.pvs(), "tt_multiple_ad_indicator"), new Object[]{Integer.valueOf(r11.Mxy + 1), Integer.valueOf(this.ZhG)}));
        goto L47
    L46:
        this.mnm.setVisibility(8);
        goto L47
    L9:
        if ((r11 instanceof com.bytedance.sdk.openadsdk.activity.Jd) == false) goto L11;
        AbstractC0227icD r9 = new pvs(this, this.NB, this.uc);
    L12:
        this.rCZ = r9;
        goto L13
    L11:
        r9 = new vG(this, this.NB, this.uc);
        goto L12
    L28:
        if ((r11 instanceof com.bytedance.sdk.openadsdk.activity.vG) == false) goto L44;
        TTProgressIndicator r13 = this.zM;
        if (r13 == null) goto L32;
        Pj.yiw(r13);
        this.zM = null;
    L32:
        TopProxyLayout r14 = this.uc;
        if (r14 == null) goto L35;
        Pj.yiw(r14);
        Pj.yiw(this.uc.getITopLayout());
        this.uc = null;
    L35:
        AbstractC0227icD r15 = this.rCZ;
        if (r15 == null) goto L39;
        r15.vG();
    L39:
        if ((r10 instanceof NB) == false) goto L41;
        ((NB) r10).OT();
    L41:
        qh r16 = this.pvs;
        if (r16 == null) goto L44;
        r16.vG();
    L47:
        if (r10 == null) goto L50;
        r2 = r10.Mxy;
    L50:
        if (r2 >= this.Jd.size()) goto L52;
        this.Jd.get(r2).pvs(r10, r11, r12);
        r2 = r2 + 1;
        goto L50
    L52:
        r11.pvs(this.Wyp, this.cR);
        int r17 = this.vA;
        if (r17 != 2) goto L55;
        r11.Jd(this.Wyp);
        return;
    L55:
        if (r17 != 3) goto L57;
        r11.Jd(this.Wyp);
        r11.icD(this.Wyp);
        return;
    L57:
        if (r17 != 4) goto L59;
        r11.NB(this.Wyp);
        return;
    L59:
        if (r17 != 5) goto L75;
        r11.vG(this.Wyp);
        return;
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.apiImpl.Jd.pvs vG(icD r0) {
        return r0.yiw;
    }

    private boolean zM() {
        if (this.Jd.isEmpty() == false) goto L6;
        return false;
    L6:
        List<sUS> r0 = this.Jd;
        return r0.get(r0.size() - 1) instanceof com.bytedance.sdk.openadsdk.activity.vG;
    }

    public void IP() {
        this.ny = true;
    }

    public void Jd() {
        sUS r0 = this.qh;
        if (r0 == null) goto L6;
        r0.vA();
        return;
    }

    public void Jd(AdActivity r2) {
        this.vA = 5;
        sUS r0 = this.qh;
        if (r0 == null) goto L6;
        r0.vG(r2);
        return;
    }

    public boolean Ju() {
        return this.ny;
    }

    public Bundle Mxy() {
        return this.sUS;
    }

    public com.bytedance.sdk.openadsdk.activity.vG NB() {
        com.bytedance.sdk.openadsdk.activity.vG r0 = this.IP;
        if (r0 == null) goto L5;
        return r0;
    L5:
        sUS r1 = this.qh;
        if (r1 == null) goto L8;
        int r2 = r1.Mxy;
    L9:
        int r3 = this.Jd.size() - 1;
    L10:
        if (r3 <= r2) goto L16;
        sUS r4 = this.Jd.get(r3);
        if ((r4 instanceof com.bytedance.sdk.openadsdk.activity.vG) == true) goto L13;
        r3 = r3 - 1;
        goto L10
    L13:
        this.IP = (com.bytedance.sdk.openadsdk.activity.vG) r4;
    L16:
        return this.IP;
    L8:
        r2 = -1;
        goto L9
    }

    public void NB(AdActivity r4) {
        this.vA = 6;
        int r5 = icD();
        Iterator<sUS> r0 = this.Jd.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        sUS r1 = r0.next();
        if (r1.Mxy < r5) goto L4;
        r1.bNS();
        goto L4
    L8:
        sUS r6 = this.qh;
        if (r6 == null) goto L11;
        r6.dX();
    L11:
        sUS r7 = this.qh;
        if (r7 != null) goto L14;
    L16:
        AbstractC0227icD r8 = this.rCZ;
        if (r8 == null) goto L19;
        r8.vG();
    L19:
        qh r9 = this.pvs;
        if (r9 == null) goto L22;
        r9.vG();
    L22:
        this.qh = null;
        this.Wyp = null;
        return;
    L14:
        if (r7.zM() == true) goto L16;
        Ju.icD().post(new AnonymousClass2(this));
        goto L16
    }

    public void Wyp() {
        com.bytedance.sdk.openadsdk.apiImpl.Jd.pvs r0 = this.yiw;
        if (r0 == null) goto L6;
        r0.onAdClicked();
        return;
    L6:
        com.bytedance.sdk.openadsdk.apiImpl.icD.icD r1 = this.so;
        if (r1 == null) goto L10;
        r1.onAdClicked();
        return;
    }

    public boolean bNS() {
        return this.OT;
    }

    public int icD() {
        sUS r0 = this.qh;
        if (r0 != null) goto L5;
        return -1;
    L5:
        return r0.Mxy;
    }

    public void icD(AdActivity r2) {
        this.vA = 3;
        sUS r0 = this.qh;
        if (r0 == null) goto L5;
        r0.icD(r2);
    L5:
        AbstractC0227icD r3 = this.rCZ;
        if (r3 == null) goto L8;
        r3.icD();
    L8:
        qh r4 = this.pvs;
        if (r4 == null) goto L12;
        r4.pvs();
        return;
    }

    public void kj() {
        if (bNS() == false) goto L5;
        return;
    L5:
        mnm();
        com.bytedance.sdk.openadsdk.apiImpl.Jd.pvs r0 = this.yiw;
        if (r0 == null) goto L8;
        r0.pvs();
    L11:
        Runnable r1 = this.dyT;
        if (r1 == null) goto L15;
        r1.run();
        this.dyT = null;
        return;
    L15:
        return;
    L8:
        com.bytedance.sdk.openadsdk.apiImpl.icD.icD r2 = this.so;
        if (r2 == null) goto L11;
        r2.pvs();
        goto L11
    }

    public void mnm() {
        this.OT = true;
    }

    public void pvs(float r2) {
        TTProgressIndicator r0 = this.zM;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setProgress(r2);
        if (r2 == 0.0f) goto L8;
    L11:
        if (r2 > 0.0f) goto L13;
        return;
    L13:
        if (this.zM.getVisibility() == 0) goto L17;
        this.zM.setVisibility(0);
        return;
    L17:
        return;
    L8:
        if (this.zM.getVisibility() != 0) goto L11;
        this.zM.setVisibility(4);
    }

    public void pvs(int r3) {
        AbstractC0227icD r0 = this.rCZ;
        if (r0 != null) goto L6;
        return;
    L6:
        if (r3 != 2) goto L12;
        r0.pvs();
        qh r4 = this.pvs;
        if (r4 == null) goto L17;
        r4.icD();
        return;
    L17:
        return;
    L12:
        if (r3 != 1) goto L18;
        r0.icD();
        qh r5 = this.pvs;
        if (r5 == null) goto L19;
        r5.pvs();
        return;
    L19:
        return;
    }

    public void pvs(Activity r2) {
        sUS r0 = this.qh;
        if (r0 == null) goto L6;
        r0.pvs(r2);
        return;
    }

    public void pvs(View r3) {
        if (r3.getParent() == null) goto L5;
        return;
    L5:
        r3.setVisibility(4);
        this.bNS.addView(r3, 0);
    }

    public void pvs(AdActivity r2) {
        this.vA = 2;
        sUS r0 = this.qh;
        if (r0 == null) goto L6;
        r0.Jd(r2);
        return;
    }

    public void pvs(AdActivity r1, Bundle r2) {
        com.bytedance.sdk.openadsdk.apiImpl.Jd.pvs r3 = this.yiw;
        if (r3 == null) goto L6;
        icD = r3;
        return;
    L6:
        com.bytedance.sdk.openadsdk.apiImpl.icD.icD r4 = this.so;
        if (r4 == null) goto L10;
        vG = r4;
        return;
    }

    public void pvs(AdActivity r7, Bundle r8, com.bytedance.sdk.openadsdk.apiImpl.Jd.pvs r9, com.bytedance.sdk.openadsdk.apiImpl.icD.icD r10) {
        this.cR = r8;
        this.vA = 1;
        this.Ju = new PAGFrameLayout(r7);
        PAGFrameLayout r1 = new PAGFrameLayout(r7);
        this.bNS = r1;
        this.Ju.addView(r1, new FrameLayout.LayoutParams(-1, -1));
        if (this.Mxy == false) goto L5;
        this.zM = new TTProgressIndicator(r7);
        FrameLayout.LayoutParams r2 = new FrameLayout.LayoutParams(-1, Pj.icD(r7, 2.0f));
        r2.gravity = 80;
        this.Ju.addView(this.zM, r2);
        PAGTextView r3 = new PAGTextView(r7);
        this.mnm = r3;
        r3.setTextColor(-1);
        this.mnm.setTextSize(15.0f);
        this.mnm.setShadowLayer(1.0f, 0.0f, 1.0f, -16777216);
        FrameLayout.LayoutParams r4 = new FrameLayout.LayoutParams(-2, -2);
        r4.topMargin = Pj.icD(r7, 60.0f);
        r4.rightMargin = Pj.icD(r7, 16.0f);
        r4.gravity = 8388661;
        this.Ju.addView(this.mnm, r4);
        TopProxyLayout r5 = new TopProxyLayout(r7);
        this.uc = r5;
        this.Ju.addView(r5, new FrameLayout.LayoutParams(-1, -2));
        this.uc.pvs(this.NB);
        this.uc.setShowDislike(true);
    L5:
        this.yiw = r9;
        this.so = r10;
        if (r9 != null) goto L9;
        if (r8 == null) goto L9;
        this.yiw = icD;
        icD = null;
    L9:
        if (r10 != null) goto L12;
        if (r8 == null) goto L12;
        this.so = vG;
        vG = null;
    L12:
        icD(null, new Jd(1));
    }

    public void pvs(sUS r2) {
        if ((r2 instanceof NB) == false) goto L5;
        ((NB) r2).OT();
    L5:
        Activity r3 = this.Wyp;
        if (r3 == null) goto L9;
        r3.finish();
        return;
    }

    public void pvs(sUS r2, Jd r3) {
        sUS r0 = this.qh;
        if (r0 == null) goto L6;
        if (r0 == r2) goto L6;
        return;
    L6:
        icD(null, r3);
    }

    public void pvs(final sUS r10, final boolean r11, final int r12, final String r13, final int r14, final String r15) {
        if (this.OT == true) goto L7;
        this.dyT = new AnonymousClass3(this, r10, r11, r12, r13, r14, r15);
        return;
    L7:
        if (Ju() == false) goto L9;
        return;
    L9:
        IP();
        if (this.yiw == null) goto L21;
        Activity r0 = this.Wyp;
        if (r0 == null) goto L22;
        r0.runOnUiThread(new AnonymousClass4(this, r11, r12, r13, r14, r15));
        if (pvs() == false) goto L23;
        long r16 = System.currentTimeMillis();
        cR r17 = r10.so;
        String r18 = r10.b_();
        if (r11 == false) goto L18;
        String r19 = "reward_success";
    L19:
        com.bytedance.sdk.openadsdk.icD.vG.pvs(r16, r17, r18, r19);
        return;
    L18:
        r19 = "reward_fail";
        goto L19
    L23:
        return;
    L22:
        return;
    }

    public void pvs(sUS r3, boolean r4, boolean r5, boolean r6, int r7) {
        sUS r0 = this.qh;
        if (r0 == null) goto L6;
        if (r0 == r3) goto L6;
        return;
    L6:
        com.bytedance.sdk.openadsdk.activity.vG r8 = NB();
        if (r8 == null) goto L10;
        Jd r1 = new Jd(r7);
        r1.pvs.putBoolean("isSkip", r4);
        r1.pvs.putBoolean("force", r5);
        r1.pvs.putBoolean("isFromLandingPage", r6);
        icD(r8, r1);
        return;
    }

    public boolean pvs() {
        return this.Mxy;
    }

    public void qh() {
        com.bytedance.sdk.openadsdk.apiImpl.Jd.pvs r0 = this.yiw;
        if (r0 == null) goto L6;
        r0.icD();
        return;
    L6:
        com.bytedance.sdk.openadsdk.apiImpl.icD.icD r1 = this.so;
        if (r1 == null) goto L10;
        r1.icD();
        return;
    }

    public int sUS() {
        return this.kj;
    }

    @Nullable
    public sUS so() {
        sUS r0 = this.qh;
        if (r0 != null) goto L5;
        return null;
    L5:
        int r1 = r0.Mxy + 1;
        if (r1 >= 0) goto L8;
    L11:
        return null;
    L8:
        if (r1 >= this.Jd.size()) goto L11;
        return this.Jd.get(r1);
    }

    public so vA() {
        return this.dX;
    }

    public Activity vG() {
        return this.Wyp;
    }

    public void vG(AdActivity r2) {
        this.vA = 4;
        sUS r0 = this.qh;
        if (r0 == null) goto L5;
        r0.NB(r2);
    L5:
        AbstractC0227icD r3 = this.rCZ;
        if (r3 == null) goto L8;
        r3.pvs();
    L8:
        qh r4 = this.pvs;
        if (r4 == null) goto L12;
        r4.icD();
        return;
    }

    public TopProxyLayout yiw() {
        return this.uc;
    }
}
