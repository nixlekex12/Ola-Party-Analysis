package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.uc;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.layout.TTVideoTrafficTipsLayout;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.kj;

/* JADX INFO: loaded from: classes2.dex */
public class NB {
    private com.bytedance.sdk.openadsdk.core.video.nativevideo.pvs Jd;
    private icD NB;
    private TextView icD;
    private View pvs;
    private boolean sUS;
    private ViewGroup so;
    private Context vG;
    private com.bykv.vk.openvk.component.video.api.vG.icD yiw;

    public interface icD {
        boolean Wyp();

        void qh();
    }

    public static final enum pvs extends Enum<pvs> {
        private static final /* synthetic */ pvs[] Jd = null;
        public static final pvs icD = null;
        public static final pvs pvs = null;
        public static final pvs vG = null;

        static {
            pvs r0 = new pvs("PAUSE_VIDEO", 0);
            pvs = r0;
            pvs r1 = new pvs("RELEASE_VIDEO", 1);
            icD = r1;
            pvs r3 = new pvs("START_VIDEO", 2);
            vG = r3;
            Jd = new pvs[]{r0, r1, r3};
        }

        private pvs(String r1, int r2) {
            super(r1, r2);
        }

        public static pvs valueOf(String r1) {
            return (pvs) Enum.valueOf(pvs.class, r1);
        }

        public static pvs[] values() {
            return (pvs[]) Jd.clone();
        }
    }

    public NB() {
    }

    private void Jd() {
        View r0 = this.pvs;
        if (r0 == null) goto L6;
        r0.setVisibility(8);
        return;
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.core.video.nativevideo.pvs icD(NB r0) {
        return r0.Jd;
    }

    private void icD() {
        this.yiw = null;
    }

    private ViewGroup.LayoutParams pvs(ViewGroup r3) {
        if ((r3 instanceof RelativeLayout) == false) goto L6;
        return new RelativeLayout.LayoutParams(-1, -1);
    L6:
        if ((r3 instanceof LinearLayout) == false) goto L9;
        return new LinearLayout.LayoutParams(-1, -1);
    L9:
        if ((r3 instanceof FrameLayout) == true) goto L15;
        return null;
    L15:
        return new FrameLayout.LayoutParams(-1, -1);
    }

    private void pvs(Context r2, View r3, boolean r4) {
        if (r2 == null) goto L16;
        if (r3 != null) goto L5;
        return;
    L5:
        if (this.pvs != null) goto L18;
        ViewGroup.LayoutParams r5 = pvs(this.so);
        if (r5 != null) goto L10;
        return;
    L10:
        TTVideoTrafficTipsLayout r0 = new TTVideoTrafficTipsLayout(r2);
        this.pvs = r0;
        r0.setLayoutParams(r5);
        this.so.addView(this.pvs);
        this.icD = (TextView) this.pvs.findViewById(kj.RgU);
        View r6 = this.pvs.findViewById(kj.VXe);
        if (r4 == false) goto L14;
        r6.setClickable(true);
        r6.setOnClickListener(new AnonymousClass1(this));
        return;
    L14:
        r6.setOnClickListener(null);
        r6.setClickable(false);
        return;
    L18:
        return;
    }

    private void pvs(com.bykv.vk.openvk.component.video.api.vG.icD r5, boolean r6) {
        if (r5 == null) goto L24;
        View r0 = this.pvs;
        if (r0 != null) goto L6;
        return;
    L6:
        if (this.vG != null) goto L9;
        return;
    L9:
        if (r0.getVisibility() != 0) goto L11;
        return;
    L11:
        icD r1 = this.NB;
        if (r1 == null) goto L14;
        r1.qh();
    L14:
        double r2 = Math.ceil((r5.NB() * 1.0d) / 1048576.0d);
        if (r6 == false) goto L17;
        String r7 = String.format(uc.pvs(this.vG, "tt_video_without_wifi_tips"), new Object[]{Float.valueOf(Double.valueOf(r2).floatValue())});
    L18:
        Pj.pvs(this.pvs, 0);
        Pj.pvs(this.icD, r7);
        Log.i("VideoTrafficTipLayout", "showTrafficTipCover: ");
        if (Pj.Jd(this.pvs) == false) goto L26;
        View r8 = this.pvs;
        if (r8 == null) goto L27;
        r8.bringToFront();
        Log.i("VideoTrafficTipLayout", "showTrafficTipCover: bringToFront");
        return;
    L27:
        return;
    L26:
        return;
    L17:
        r7 = uc.pvs(this.vG, "tt_video_without_wifi_tips") + uc.pvs(this.vG, "tt_video_bytesize");
        goto L18
    }

    static /* synthetic */ void pvs(NB r0) {
        r0.vG();
    }

    private boolean pvs(int r4) {
        if (pvs() == false) goto L6;
        return true;
    L6:
        if (this.sUS == false) goto L8;
        return true;
    L8:
        if (this.Jd == null) goto L15;
        icD r5 = this.NB;
        if (r5 == null) goto L15;
        if (r5.Wyp() == false) goto L14;
        this.Jd.NB(null, null);
    L14:
        this.Jd.pvs(pvs.pvs, null);
    L15:
        pvs(this.yiw, true);
        return false;
    }

    private void vG() {
        if (this.vG != null) goto L5;
        return;
    L5:
        Jd();
    }

    public void pvs(Context r1, ViewGroup r2) {
        if (r1 != null) goto L4;
        return;
    L4:
        if ((r2 instanceof ViewGroup) == false) goto L8;
        this.so = r2;
        this.vG = mnm.pvs().getApplicationContext();
        return;
    }

    public void pvs(com.bytedance.sdk.openadsdk.core.video.nativevideo.pvs r1, icD r2) {
        this.NB = r2;
        this.Jd = r1;
    }

    public void pvs(boolean r1) {
        if (r1 == false) goto L4;
        icD();
    L4:
        Jd();
    }

    public boolean pvs() {
        View r0 = this.pvs;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.getVisibility() != 0) goto L10;
        return true;
    L10:
        return false;
    }

    public boolean pvs(int r4, com.bykv.vk.openvk.component.video.api.vG.icD r5, boolean r6) {
        Context r0 = this.vG;
        if (r0 == null) goto L13;
        if (r5 == null) goto L13;
        pvs(r0, this.so, r6);
        this.yiw = r5;
        if (r4 == 1) goto L12;
        if (r4 == 2) goto L12;
        return true;
    L12:
        return pvs(r4);
    L13:
        return true;
    }
}
