package com.bytedance.sdk.openadsdk.core.video.nativevideo;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.os.Message;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.Ju;
import com.bytedance.sdk.component.utils.dyT;
import com.bytedance.sdk.component.utils.uc;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.kj;
import com.bytedance.sdk.openadsdk.utils.so;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class Jd extends NB {
    private final int Ayu;
    private ImageView BSi;
    private ColorStateList Ca;
    private TextView CjQ;
    private int Cwg;
    private final Rect EFw;
    private float FFl;
    private final Rect HWd;
    private ColorStateList MY;
    private ImageView OhP;
    private boolean OyE;
    private TextView Pj;
    private ImageView SE;
    private final Rect UYh;
    private float Wby;
    private int Ye;
    private float Zm;
    private TextView ZsW;
    private final Rect cGU;
    private ImageView cRf;
    private final dyT cnN;
    private SeekBar ea;
    private final com.bytedance.sdk.openadsdk.core.widget.Jd elv;
    private TextView gSd;
    private View jhZ;
    private boolean joF;
    private int neB;
    private TextView od;
    private final Rect pR;
    private TextView qD;
    private int qd;
    private int rW;
    private float rcB;
    private View sP;
    private View sq;
    private final View.OnTouchListener tCd;
    private final int tQ;
    private int thO;
    private float wjr;
    private TextView yWX;
    private ColorStateList yhq;

    public Jd(Context r3, ViewGroup r4, boolean r5, int r6, cR r7, com.bykv.vk.openvk.component.video.api.Jd.vG r8, boolean r9) {
        super(r3, r4, r5, r6, r7, r8, r9);
        this.cnN = new dyT(this);
        this.OyE = false;
        this.joF = false;
        this.thO = 0;
        this.qd = 0;
        this.rW = 0;
        this.Cwg = 0;
        this.neB = 0;
        this.cGU = new Rect();
        this.HWd = new Rect();
        this.Ye = 0;
        this.tCd = new AnonymousClass7(this);
        this.UYh = new Rect();
        this.pR = new Rect();
        this.EFw = new Rect();
        this.ZhG = mnm.pvs().getApplicationContext();
        Jd(r9);
        this.pvs = r4;
        this.zM = r5;
        com.bytedance.sdk.openadsdk.core.widget.Jd r10 = new com.bytedance.sdk.openadsdk.core.widget.Jd(this);
        this.elv = r10;
        r10.pvs(this.zM);
        DisplayMetrics r11 = this.ZhG.getResources().getDisplayMetrics();
        this.Ayu = r11.widthPixels;
        this.tQ = r11.heightPixels;
        this.OT = r6;
        this.ae = r8;
        this.ny = r7;
        Jd(8);
        pvs(r3, this.pvs);
        Jd();
        kj();
    }

    private void NB(boolean r1) {
        if (r1 == false) goto L5;
        dyT();
        return;
    L5:
        dX();
    }

    private void dX() {
        TextView r0 = this.CjQ;
        if (r0 == null) goto L8;
        r0.setTextSize(0, this.Wby);
        ColorStateList r1 = this.MY;
        if (r1 == null) goto L7;
        this.CjQ.setTextColor(r1);
    L7:
        this.CjQ.setAlpha(this.rcB);
        this.CjQ.setShadowLayer(Pj.icD(this.ZhG, 1.0f), 0.0f, 0.0f, uc.so(this.ZhG, "tt_video_shadow_color"));
        TextView r2 = this.CjQ;
        Rect r5 = this.UYh;
        Pj.icD(r2, r5.left, r5.top, r5.right, r5.bottom);
    L8:
        TextView r3 = this.ZsW;
        if (r3 == null) goto L14;
        r3.setTextSize(0, this.FFl);
        ColorStateList r4 = this.yhq;
        if (r4 == null) goto L13;
        this.ZsW.setTextColor(r4);
    L13:
        this.ZsW.setAlpha(this.wjr);
        this.ZsW.setShadowLayer(Pj.icD(this.ZhG, 1.0f), 0.0f, 0.0f, uc.so(this.ZhG, "tt_video_shadow_color"));
        TextView r6 = this.ZsW;
        Rect r7 = this.pR;
        Pj.icD(r6, r7.left, r7.top, r7.right, r7.bottom);
    L14:
        ImageView r8 = this.BSi;
        if (r8 == null) goto L17;
        Rect r9 = this.EFw;
        Pj.icD(r8, r9.left, r9.top, r9.right, r9.bottom);
    L17:
        ImageView r10 = this.BSi;
        if (r10 == null) goto L20;
        r10.setImageDrawable(uc.vG(this.ZhG, "tt_enlarge_video"));
    L20:
        TextView r11 = this.qD;
        if (r11 == null) goto L26;
        ColorStateList r12 = this.Ca;
        if (r12 == null) goto L25;
        r11.setTextColor(r12);
    L25:
        this.qD.setAlpha(this.Zm);
        TextView r13 = this.qD;
        Rect r14 = this.pR;
        Pj.icD(r13, r14.left, r14.top, r14.right, r14.bottom);
    L26:
        View r15 = this.sP;
        if (r15 == null) goto L29;
        ViewGroup.LayoutParams r16 = r15.getLayoutParams();
        r16.height = this.Ye;
        this.sP.setLayoutParams(r16);
        this.sP.setBackground(so.pvs(this.ZhG, "tt_video_black_desc_gradient"));
    L29:
        icD(false, true);
    }

    private void dyT() {
        DisplayMetrics r0 = this.ZhG.getResources().getDisplayMetrics();
        TextView r1 = this.CjQ;
        if (r1 == null) goto L10;
        this.Wby = r1.getTextSize();
        this.CjQ.setTextSize(2, 14.0f);
        ColorStateList r2 = this.CjQ.getTextColors();
        this.MY = r2;
        if (r2 == null) goto L7;
        this.CjQ.setTextColor(uc.so(this.ZhG, "tt_ssxinzi15"));
    L7:
        this.rcB = this.CjQ.getAlpha();
        this.CjQ.setAlpha(0.85f);
        this.CjQ.setShadowLayer(0.0f, Pj.icD(this.ZhG, 0.5f), Pj.icD(this.ZhG, 0.5f), uc.so(this.ZhG, "tt_video_shaoow_color_fullscreen"));
        ViewGroup.LayoutParams r3 = this.CjQ.getLayoutParams();
        if ((r3 instanceof ViewGroup.MarginLayoutParams) == false) goto L10;
        ViewGroup.MarginLayoutParams r4 = (ViewGroup.MarginLayoutParams) r3;
        this.UYh.set(r4.leftMargin, r4.topMargin, r4.rightMargin, r4.bottomMargin);
        Pj.icD(this.CjQ, (int) TypedValue.applyDimension(1, 16.0f, r0), this.UYh.top, (int) TypedValue.applyDimension(1, 14.0f, r0), this.UYh.bottom);
    L10:
        TextView r5 = this.ZsW;
        if (r5 == null) goto L18;
        this.FFl = r5.getTextSize();
        this.ZsW.setTextSize(2, 14.0f);
        ColorStateList r6 = this.ZsW.getTextColors();
        this.yhq = r6;
        if (r6 == null) goto L15;
        this.ZsW.setTextColor(uc.so(this.ZhG, "tt_ssxinzi15"));
    L15:
        this.wjr = this.ZsW.getAlpha();
        this.ZsW.setAlpha(0.85f);
        this.ZsW.setShadowLayer(0.0f, Pj.icD(this.ZhG, 0.5f), Pj.icD(this.ZhG, 0.5f), uc.so(this.ZhG, "tt_video_shaoow_color_fullscreen"));
        ViewGroup.LayoutParams r7 = this.ZsW.getLayoutParams();
        if ((r7 instanceof ViewGroup.MarginLayoutParams) == false) goto L18;
        ViewGroup.MarginLayoutParams r8 = (ViewGroup.MarginLayoutParams) r7;
        this.pR.set(r8.leftMargin, r8.topMargin, r8.rightMargin, r8.bottomMargin);
        TextView r9 = this.ZsW;
        int r10 = (int) TypedValue.applyDimension(1, 14.0f, r0);
        Rect r11 = this.pR;
        Pj.icD(r9, r10, r11.top, r11.right, r11.bottom);
    L18:
        ImageView r12 = this.BSi;
        if (r12 == null) goto L23;
        ViewGroup.LayoutParams r13 = r12.getLayoutParams();
        if ((r13 instanceof ViewGroup.MarginLayoutParams) == false) goto L23;
        ViewGroup.MarginLayoutParams r14 = (ViewGroup.MarginLayoutParams) r13;
        this.EFw.set(r14.leftMargin, r14.topMargin, r14.rightMargin, r14.bottomMargin);
        ImageView r15 = this.BSi;
        Rect r16 = this.EFw;
        Pj.icD(r15, r16.left, r16.top, (int) TypedValue.applyDimension(1, 16.0f, r0), this.EFw.bottom);
    L23:
        ImageView r17 = this.BSi;
        if (r17 == null) goto L26;
        r17.setImageDrawable(uc.vG(this.ZhG, "tt_shrink_fullscreen"));
    L26:
        TextView r18 = this.qD;
        if (r18 == null) goto L34;
        ColorStateList r19 = r18.getTextColors();
        this.Ca = r19;
        if (r19 == null) goto L31;
        this.qD.setTextColor(uc.so(this.ZhG, "tt_ssxinzi15"));
    L31:
        this.Zm = this.qD.getAlpha();
        this.qD.setAlpha(0.85f);
        ViewGroup.LayoutParams r20 = this.qD.getLayoutParams();
        if ((r20 instanceof ViewGroup.MarginLayoutParams) == false) goto L34;
        ViewGroup.MarginLayoutParams r21 = (ViewGroup.MarginLayoutParams) r20;
        this.HWd.set(r21.leftMargin, r21.topMargin, r21.rightMargin, r21.bottomMargin);
        TextView r22 = this.qD;
        int r23 = (int) TypedValue.applyDimension(1, 1.0f, r0);
        Rect r24 = this.pR;
        Pj.icD(r22, r23, r24.top, r24.right, r24.bottom);
    L34:
        View r25 = this.sP;
        if (r25 == null) goto L37;
        ViewGroup.LayoutParams r26 = r25.getLayoutParams();
        this.Ye = r26.height;
        r26.height = (int) TypedValue.applyDimension(1, 49.0f, r0);
        this.sP.setLayoutParams(r26);
        this.sP.setBackgroundResource(uc.Jd(this.ZhG, "tt_shadow_fullscreen_top"));
    L37:
        icD(false, true);
    }

    static /* synthetic */ boolean pvs(Jd r0) {
        return r0.OyE;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NB
    @SuppressLint({"ClickableViewAccessibility"})
    protected void Jd() {
        super.Jd();
        this.elv.pvs(this.pvs);
        ImageView r0 = this.cRf;
        int r2 = 8;
        if (this.zM == false) goto L5;
    L8:
        int r1 = 8;
    L9:
        Pj.pvs(r0, r1);
        this.cRf.setOnClickListener(new AnonymousClass1(this));
        TextView r3 = this.Pj;
        if (this.zM == true) goto L12;
    L14:
        r2 = 0;
    L15:
        Pj.pvs(r3, r2);
        this.Pj.setOnClickListener(new AnonymousClass2(this));
        this.OhP.setOnClickListener(new AnonymousClass3(this));
        this.SE.setOnClickListener(new AnonymousClass4(this));
        this.BSi.setOnClickListener(new AnonymousClass5(this));
        this.ea.setThumbOffset(0);
        this.ea.setOnSeekBarChangeListener(new AnonymousClass6(this));
        this.ea.setOnTouchListener(this.tCd);
        return;
    L12:
        if ((this.OT & 2) == 2) goto L14;
    L5:
        if ((this.OT & 1) == 1) goto L8;
        r1 = 0;
        goto L9
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NB
    public void Mxy() {
        this.ea.setProgress(0);
        this.ea.setSecondaryProgress(0);
        this.ZsW.setText(uc.icD(this.ZhG, "tt_00_00"));
        this.CjQ.setText(uc.icD(this.ZhG, "tt_00_00"));
        Jd(8);
        if (ZhG() == false) goto L5;
        this.icD.setVisibility(8);
    L5:
        ImageView r1 = this.sUS;
        if (r1 == null) goto L8;
        r1.setImageDrawable(null);
    L8:
        Jd(8);
        Pj.pvs(this.sq, 8);
        Pj.pvs(this.so, 8);
        Pj.pvs(this.Mxy, 8);
        Pj.pvs(this.Wyp, 8);
        Pj.pvs(this.qh, 8);
        Pj.pvs(this.kj, 8);
        Pj.pvs(this.Ju, 8);
        com.bytedance.sdk.openadsdk.core.widget.NB r0 = this.dyT;
        if (r0 == null) goto L12;
        r0.pvs(true);
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NB
    public void NB() {
        this.cnN.removeMessages(1);
        Message r0 = this.cnN.obtainMessage(1);
        this.cnN.sendMessageDelayed(r0, 2000);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NB, com.bytedance.sdk.openadsdk.core.widget.NB.icD
    public boolean Wyp() {
        return this.OyE;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NB
    public void icD(@Nullable ViewGroup r6) {
        Ju.pvs("FullScreen", "Detail exitFullScreen.....");
        if (r6 != null) goto L5;
        return;
    L5:
        ViewGroup r0 = this.pvs;
        if (r0 != null) goto L8;
        return;
    L8:
        if ((r0.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) == false) goto L22;
        this.OyE = false;
        ViewGroup.MarginLayoutParams r1 = (ViewGroup.MarginLayoutParams) this.pvs.getLayoutParams();
        r1.width = this.rW;
        r1.height = this.Cwg;
        r1.leftMargin = this.qd;
        r1.topMargin = this.thO;
        this.pvs.setLayoutParams(r1);
        ViewGroup.LayoutParams r2 = r6.getLayoutParams();
        if ((r2 instanceof RelativeLayout.LayoutParams) == false) goto L14;
        RelativeLayout.LayoutParams r3 = (RelativeLayout.LayoutParams) r2;
        r3.addRule(3, this.neB);
        r6.setLayoutParams(r3);
    L14:
        if ((r2 instanceof ViewGroup.MarginLayoutParams) == false) goto L16;
        Rect r4 = this.cGU;
        Pj.icD(r6, r4.left, r4.top, r4.right, r4.bottom);
    L16:
        icD(true);
        this.BSi.setImageDrawable(uc.vG(this.ZhG, "tt_enlarge_video"));
        this.ea.setThumb(so.pvs(this.ZhG, "tt_seek_thumb_normal"));
        this.ea.setThumbOffset(0);
        com.bykv.vk.openvk.component.video.pvs.NB.pvs.pvs(this.pvs, true);
        NB(this.OyE);
        Pj.pvs(this.sP, 8);
        if ((this.OT & 2) != 2) goto L21;
        Pj.pvs(this.Pj, 0);
        return;
    L21:
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NB
    public void icD(boolean r8) {
        if (Wyp() == false) goto L5;
        int r0 = this.tQ;
    L7:
        if (Wyp() == false) goto L9;
        int r1 = this.Ayu;
    L11:
        if (this.cR > 0) goto L13;
        return;
    L13:
        if (this.vA <= 0) goto L36;
        if (r0 > 0) goto L18;
        return;
    L18:
        if (rCZ() == false) goto L20;
    L25:
        int r4 = this.vA;
        int r5 = this.cR;
        int r2 = (int) (r5 * ((r0 * 1.0f) / r4));
        if (r2 <= r1) goto L28;
        r0 = (int) (r4 * ((r1 * 1.0f) / r5));
    L29:
        if (r8 == false) goto L31;
    L33:
        this.icD.pvs(r0, r1);
        return;
    L31:
        if (Wyp() == true) goto L33;
        r0 = this.bNS;
        r1 = this.mnm;
        goto L33
    L28:
        r1 = r2;
        goto L29
    L20:
        if (Wyp() == true) goto L25;
        if ((this.OT & 8) == 8) goto L25;
        r1 = this.ZhG.getResources().getDimensionPixelSize(uc.yiw(this.ZhG, "tt_video_container_maxheight"));
        goto L25
    L36:
        return;
    L9:
        r1 = this.mnm;
        goto L11
    L5:
        r0 = this.bNS;
        goto L7
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NB
    public boolean icD(int r2) {
        SeekBar r0 = this.ea;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r2 <= r0.getSecondaryProgress()) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NB, com.bykv.vk.openvk.component.video.api.Jd.icD
    public void pvs() {
        pvs(false, this.zM);
        zM();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NB
    public void pvs(int r2) {
        View r0 = this.sq;
        if (r0 != null) goto L5;
    L6:
        this.ea.setProgress(r2);
        return;
    L5:
        if (r0.getVisibility() != 0) goto L6;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NB
    public void pvs(long r2) {
        this.CjQ.setText(com.bykv.vk.openvk.component.video.pvs.NB.pvs.pvs(r2));
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NB
    public void pvs(long r3, long r5) {
        this.ZsW.setText(com.bykv.vk.openvk.component.video.pvs.NB.pvs.pvs(r5));
        this.CjQ.setText(com.bykv.vk.openvk.component.video.pvs.NB.pvs.pvs(r3));
        int r4 = com.bykv.vk.openvk.component.video.pvs.NB.pvs.pvs(r3, r5);
        this.ea.setProgress(r4);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NB
    protected void pvs(Context r3, View r4) {
        super.pvs(r3, r4);
        this.Pj = (TextView) r4.findViewById(kj.CSZ);
        this.cRf = (ImageView) r4.findViewById(kj.xa);
        this.sP = r4.findViewById(kj.wr);
        this.OhP = (ImageView) r4.findViewById(kj.MA);
        this.gSd = (TextView) r4.findViewById(kj.LHy);
        this.qD = (TextView) r4.findViewById(kj.mo);
        this.od = (TextView) r4.findViewById(kj.eOd);
        this.jhZ = r4.findViewById(kj.Irm);
        this.SE = (ImageView) r4.findViewById(kj.qVe);
        TextView r0 = (TextView) r4.findViewById(kj.LEC);
        this.yWX = r0;
        r0.setText(uc.pvs(r3, "tt_video_retry_des_txt"));
        this.ea = (SeekBar) r4.findViewById(kj.VLm);
        this.ZsW = (TextView) r4.findViewById(kj.LDD);
        this.CjQ = (TextView) r4.findViewById(kj.Je);
        this.sq = r4.findViewById(kj.SLG);
        this.BSi = (ImageView) r4.findViewById(kj.cUm);
        this.yiw = r4.findViewById(kj.Oa);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NB, com.bytedance.sdk.component.utils.dyT.pvs
    public void pvs(Message r2) {
        if (r2.what != 1) goto L7;
        qh();
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NB, com.bytedance.sdk.openadsdk.core.widget.Jd.pvs
    public void pvs(View r4, boolean r5) {
        if (Wyp() == false) goto L9;
        String r6 = new SimpleDateFormat("HH:mm", Locale.getDefault()).format(new Date());
        cR r0 = this.ny;
        if (r0 != null) goto L7;
    L10:
        this.od.setText(r6);
        if (this.CvL == true) goto L25;
        boolean r1 = false;
        if (this.zM == true) goto L15;
    L17:
        boolean r7 = false;
    L18:
        vG(r7);
        if (mnm() == false) goto L26;
        pvs r8 = this.dX;
        if (this.Jd.getVisibility() == 0) goto L23;
        r1 = true;
    L23:
        r8.pvs(this, r4, true, r1);
        return;
    L26:
        return;
    L15:
        if (this.OyE == true) goto L17;
        r7 = true;
        goto L18
    L25:
        return;
    L7:
        if (TextUtils.isEmpty(r0.qd()) == true) goto L10;
        pvs(this.ny.qd());
        goto L10
    L9:
        r6 = "";
        pvs("");
        goto L10
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NB
    public void pvs(@Nullable ViewGroup r8) {
        if (r8 != null) goto L5;
        return;
    L5:
        if ((this.pvs.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) == true) goto L7;
        return;
    L7:
        this.OyE = true;
        ViewGroup.MarginLayoutParams r1 = (ViewGroup.MarginLayoutParams) this.pvs.getLayoutParams();
        this.qd = r1.leftMargin;
        this.thO = r1.topMargin;
        this.rW = r1.width;
        this.Cwg = r1.height;
        r1.width = -1;
        r1.height = -1;
        r1.topMargin = 0;
        r1.leftMargin = 0;
        this.pvs.setLayoutParams(r1);
        ViewGroup.LayoutParams r2 = r8.getLayoutParams();
        if ((r2 instanceof RelativeLayout.LayoutParams) == false) goto L15;
        RelativeLayout.LayoutParams r3 = (RelativeLayout.LayoutParams) r2;
        int[] r4 = r3.getRules();
        if (r4.length <= 0) goto L12;
        int r5 = r4[3];
    L13:
        this.neB = r5;
        r3.addRule(3, 0);
        r8.setLayoutParams(r3);
        goto L15
    L12:
        r5 = 0;
    L15:
        if ((r2 instanceof ViewGroup.MarginLayoutParams) == false) goto L17;
        ViewGroup.MarginLayoutParams r6 = (ViewGroup.MarginLayoutParams) r2;
        this.cGU.set(r6.leftMargin, r6.topMargin, r6.rightMargin, r6.bottomMargin);
        Pj.icD(r8, 0, 0, 0, 0);
    L17:
        icD(true);
        this.BSi.setImageDrawable(uc.vG(this.ZhG, "tt_shrink_video"));
        this.ea.setThumb(so.pvs(this.ZhG, "tt_seek_thumb_fullscreen_selector"));
        this.ea.setThumbOffset(0);
        com.bykv.vk.openvk.component.video.pvs.NB.pvs.pvs(this.pvs, false);
        NB(this.OyE);
        Pj.pvs(this.sP, 8);
        if (this.zM == true) goto L22;
        Pj.pvs(this.cRf, 8);
        Pj.pvs(this.Pj, 8);
        return;
    L22:
        if ((this.OT & 1) != 1) goto L25;
        Pj.pvs(this.cRf, 8);
        return;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NB
    @SuppressLint({"ClickableViewAccessibility"})
    public void pvs(cR r7, WeakReference<Context> r8, boolean r9) {
        if (r7 != null) goto L4;
        return;
    L4:
        pvs(this.pvs, mnm.pvs());
        pvs(false, this.zM);
        Pj.pvs(this.so, 0);
        Pj.pvs(this.Mxy, 0);
        Pj.pvs(this.Wyp, 0);
        if (this.Mxy == null) goto L14;
        cR r10 = this.ny;
        if (r10 == null) goto L14;
        if (r10.od() == null) goto L14;
        if (this.ny.od().Wyp() == null) goto L14;
        com.bytedance.sdk.openadsdk.qh.vG.pvs().pvs(this.ny.od().Wyp(), this.ny.od().vG(), this.ny.od().icD(), this.Mxy, this.ny);
    L14:
        if (TextUtils.isEmpty(r7.OhP()) == true) goto L17;
        String r11 = r7.OhP();
    L23:
        cR r0 = this.ny;
        if (r0 == null) goto L33;
        if (r0.ea() == null) goto L33;
        if (this.ny.ea().pvs() == null) goto L33;
        Pj.pvs(this.qh, 0);
        Pj.pvs(this.kj, 4);
        if (this.qh == null) goto L39;
        com.bytedance.sdk.openadsdk.qh.vG.pvs().pvs(this.ny.ea(), this.qh, r7);
        this.qh.setOnClickListener(this.gA);
        View r1 = this.qh;
    L37:
        r1.setOnTouchListener(this.gA);
    L39:
        if (this.Ju != null) goto L41;
    L43:
        Pj.pvs(this.Ju, 0);
        Pj.pvs(this.IP, 0);
        int r12 = r7.jhZ();
        if (r12 != 4) goto L46;
        Context r13 = this.ZhG;
        String r14 = "tt_video_download_apk";
    L50:
        String r15 = uc.pvs(r13, r14);
        TextView r16 = this.IP;
        if (r16 == null) goto L54;
        r16.setText(r15);
        this.IP.setOnClickListener(this.gA);
        this.IP.setOnTouchListener(this.gA);
        return;
    L54:
        return;
    L46:
        if (r12 == 5) goto L48;
        r13 = this.ZhG;
        r14 = "tt_video_mobile_go_detail";
        goto L50
    L48:
        r13 = this.ZhG;
        r14 = "tt_video_dial_phone";
        goto L50
    L41:
        if (TextUtils.isEmpty(r11) == true) goto L43;
        this.Ju.setText(r11);
    L33:
        if (TextUtils.isEmpty(r11) == true) goto L39;
        Pj.pvs(this.qh, 4);
        Pj.pvs(this.kj, 0);
        TextView r2 = this.kj;
        if (r2 == null) goto L39;
        r2.setText(r11.substring(0, 1));
        this.kj.setOnClickListener(this.gA);
        r1 = this.kj;
        goto L37
    L17:
        if (TextUtils.isEmpty(r7.qd()) == true) goto L20;
        r11 = r7.qd();
        goto L23
    L20:
        if (TextUtils.isEmpty(r7.rW()) == true) goto L22;
        r11 = r7.rW();
        goto L23
    L22:
        r11 = "";
        goto L23
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NB, com.bykv.vk.openvk.component.video.api.Jd.icD
    @SuppressLint({"ClickableViewAccessibility"})
    public /* bridge */ /* synthetic */ void pvs(cR r1, WeakReference r2, boolean r3) {
        pvs(r1, r2, r3);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NB
    public void pvs(String r2) {
        TextView r0 = this.gSd;
        if (r0 == null) goto L5;
        r0.setText(r2);
    L5:
        TextView r1 = this.qD;
        if (r1 == null) goto L9;
        r1.setText(r2);
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NB
    public void pvs(boolean r3, boolean r4) {
        Pj.pvs(this.sq, 8);
        Pj.pvs(this.sP, 8);
        Pj.pvs(this.vG, 8);
        if (this.zM == true) goto L10;
        if (this.OyE == true) goto L10;
        Pj.pvs(this.cRf, 8);
        if ((this.OT & 2) == 2) goto L13;
        View r5 = this.Pj;
    L12:
        Pj.pvs(r5, 8);
    L13:
        if (r4 == false) goto L15;
        Pj.pvs(this.cRf, 8);
        Pj.pvs(this.Pj, 8);
    L15:
        vG(false);
        return;
    L10:
        if ((this.OT & 1) != 1) goto L13;
        r5 = this.cRf;
        goto L12
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NB
    public void pvs(boolean r3, boolean r4, boolean r5) {
        Pj.pvs(this.sq, 0);
        int r1 = 8;
        if (this.OyE == false) goto L5;
        Pj.pvs(this.sP, 0);
        Pj.pvs(this.qD, 0);
    L7:
        ImageView r6 = this.vG;
        if (r3 == true) goto L10;
    L12:
        int r7 = 8;
    L13:
        Pj.pvs(r6, r7);
        if (this.zM == false) goto L16;
    L26:
        Pj.pvs(this.ZsW, 0);
        Pj.pvs(this.CjQ, 0);
        Pj.pvs(this.ea, 0);
        return;
    L16:
        if (this.OyE == true) goto L26;
        if ((this.OT & 1) == 1) goto L21;
        if (r5 == true) goto L21;
        Pj.pvs(this.cRf, 0);
    L21:
        TextView r8 = this.Pj;
        if (r5 == true) goto L25;
        r1 = 0;
    L25:
        Pj.pvs(r8, r1);
        goto L26
    L10:
        if (this.Jd.getVisibility() == 0) goto L12;
        r7 = 0;
        goto L13
    L5:
        if (r5 == false) goto L7;
        Pj.pvs(this.sP, 8);
        goto L7
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NB, com.bytedance.sdk.openadsdk.core.widget.NB.icD
    public void qh() {
        pvs(true, false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NB
    public void sUS() {
        this.cnN.removeMessages(1);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NB
    public void so() {
        Pj.NB(this.Jd);
        Pj.NB(this.jhZ);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NB
    public void vG(boolean r3) {
        TextView r0 = this.gSd;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.zM == true) goto L9;
        if (r3 == false) goto L9;
        int r4 = 0;
    L10:
        Pj.pvs(r0, r4);
        return;
    L9:
        r4 = 8;
        goto L10
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NB
    public void yiw() {
        Pj.sUS(this.Jd);
        Pj.sUS(this.NB);
        Pj.NB(this.jhZ);
        if (this.sUS == null) goto L12;
        cR r0 = this.ny;
        if (r0 == null) goto L12;
        if (r0.od() == null) goto L12;
        if (this.ny.od().Wyp() == null) goto L12;
        Pj.sUS(this.sUS);
        com.bytedance.sdk.openadsdk.qh.vG.pvs().pvs(this.ny.od().Wyp(), this.ny.od().vG(), this.ny.od().icD(), this.sUS, this.ny);
    L12:
        if (this.vG.getVisibility() != 0) goto L15;
        Pj.pvs(this.vG, 8);
        return;
    }
}
