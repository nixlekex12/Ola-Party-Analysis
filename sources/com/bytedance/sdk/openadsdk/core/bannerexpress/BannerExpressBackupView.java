package com.bytedance.sdk.openadsdk.core.bannerexpress;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.uc;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.model.IP;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.nativeexpress.BackupView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.Ju;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressVideoView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.sUS;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.RatioFrameLayout;
import com.bytedance.sdk.openadsdk.core.widget.RatioImageView;
import com.bytedance.sdk.openadsdk.core.widget.TTRatingBar2;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.so;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public class BannerExpressBackupView extends BackupView {
    private static final AtomicInteger Ju = null;
    public static Ju[] pvs;
    private pvs IP;
    private NativeExpressView bNS;
    private String mnm;
    private PAGBannerAdWrapperListener vA;

    private static class pvs {
        ImageView Jd;
        TextView Mxy;
        TextView NB;
        ImageView Wyp;
        public TextView icD;
        public RatioImageView pvs;
        private RatioFrameLayout qh;
        TextView sUS;
        View so;
        public TextView vG;
        TTRatingBar2 yiw;

        pvs(ImageView r10, TextView r11, View r12, TextView r13, ImageView r14, TextView r15, TextView r16, RatioImageView r17) {
            this(r10, r11, null, null, r12, r13, r14);
            this.vG = r15;
            this.icD = r16;
            this.pvs = r17;
        }

        pvs(ImageView r1, TextView r2, TextView r3, TTRatingBar2 r4, View r5, TextView r6, ImageView r7) {
            this.Jd = r1;
            this.NB = r2;
            this.sUS = r3;
            this.yiw = r4;
            this.so = r5;
            this.Mxy = r6;
            this.Wyp = r7;
        }

        pvs(TextView r9, View r10, TextView r11, ImageView r12, TextView r13, RatioFrameLayout r14) {
            this(null, r9, null, null, r10, r11, r12);
            this.icD = r13;
            this.qh = r14;
        }

        static /* synthetic */ RatioFrameLayout pvs(pvs r0) {
            return r0.qh;
        }
    }

    static {
        pvs = new Ju[]{new Ju(1, 6.4f, 320, 50), new Ju(4, 1.2f, 300, 250)};
        Ju = new AtomicInteger(1);
    }

    public BannerExpressBackupView(@NonNull Context r1) {
        super(r1);
        this.icD = r1;
    }

    static /* synthetic */ Context Jd(BannerExpressBackupView r0) {
        return r0.icD;
    }

    private void Jd() {
        cR r1 = this.vG;
        if (r1 == null) goto L68;
        int r2 = r1.Ye();
        float r3 = (this.so * 1.0f) / Pj.icD(this.icD, 250.0f);
        if (this.vG.od() != null) goto L38;
        pvs r4 = sUS();
        this.IP = r4;
        ImageView r10 = r4.Wyp;
        RatioImageView r11 = r4.pvs;
        ImageView r15 = r4.Jd;
        TextView r14 = r4.NB;
        TextView r13 = r4.icD;
        TextView r12 = r4.vG;
        TextView r5 = r4.Mxy;
        ViewGroup.LayoutParams r6 = r15.getLayoutParams();
        if (r6 == null) goto L9;
        r6.width = (int) (Pj.icD(this.icD, 45.0f) * r3);
        r6.height = (int) (Pj.icD(this.icD, 45.0f) * r3);
    L9:
        r14.setTextSize(2, Pj.pvs(this.icD, r14.getTextSize()) * r3);
        r13.setTextSize(2, Pj.pvs(this.icD, r13.getTextSize()) * r3);
        r12.setTextSize(2, Pj.pvs(this.icD, r12.getTextSize()) * r3);
        r5.setTextSize(2, Pj.pvs(this.icD, r5.getTextSize()) * r3);
        RelativeLayout.LayoutParams r7 = (RelativeLayout.LayoutParams) r14.getLayoutParams();     // Catch: Throwable -> L15
        float r8 = r3 - 1.0f;     // Catch: Throwable -> L15
        if (r8 <= 0.0f) goto L13;
        r7.topMargin = Pj.icD(this.icD, r8 * 8.0f);     // Catch: Throwable -> L15
    L13:
        ((LinearLayout.LayoutParams) r5.getLayoutParams()).setMargins(0, (int) (Pj.icD(this.icD, 16.0f) * r3), 0, 0);     // Catch: Throwable -> L15
    L16:
        View r9 = this.IP.so;
        if (r9 == null) goto L20;
        r9.setOnClickListener(new AnonymousClass3(this));
    L20:
        if (r2 != 33) goto L23;
        r11.setRatio(1.0f);
    L26:
        r10.setOnClickListener(new AnonymousClass4(this));
        int r16 = Pj.icD(this.icD, 15.0f);
        Pj.pvs(r10, r16, r16, r16, r16);
        pvs(r11);
        if (this.vG.ea() == null) goto L32;
        if (TextUtils.isEmpty(this.vG.ea().pvs()) == true) goto L32;
        com.bytedance.sdk.openadsdk.qh.vG.pvs().pvs(this.vG.ea().pvs(), this.vG.ea().icD(), this.vG.ea().vG(), r15, this.vG);
    L32:
        r12.setText(getNameOrSource());
        r14.setText(getNameOrSource());
        r13.setText(getDescription());
        if (TextUtils.isEmpty(this.vG.Cwg()) == true) goto L35;
        r5.setText(this.vG.Cwg());
    L36:
        pvs(r11, true);
        r11.setTag(520093762, Boolean.TRUE);
        pvs(this, true);
        pvs(r5, true);
        return;
    L35:
        r5.setVisibility(8);
        goto L36
    L23:
        if ((r11.getParent() instanceof FrameLayout) == false) goto L25;
        ((LinearLayout.LayoutParams) ((FrameLayout) r11.getParent()).getLayoutParams()).weight = 2.5f;
    L25:
        r11.setRatio(1.91f);
        goto L26
    L38:
        pvs r17 = yiw();
        this.IP = r17;
        ImageView r18 = r17.Wyp;
        TextView r19 = r17.NB;
        TextView r20 = r17.icD;
        TextView r110 = r17.Mxy;
        RatioFrameLayout r21 = pvs.pvs(r17);
        r19.setTextSize(2, Pj.pvs(this.icD, r19.getTextSize()) * r3);
        r20.setTextSize(2, Pj.pvs(this.icD, r20.getTextSize()) * r3);
        r110.setTextSize(2, Pj.pvs(this.icD, r110.getTextSize()) * r3);
        View r22 = this.IP.so;
        if (r22 == null) goto L42;
        r22.setOnClickListener(new AnonymousClass5(this));
    L42:
        if (r2 != 15) goto L46;
        float r23 = 0.5625f;
    L44:
        r21.setRatio(r23);
    L49:
        r21.removeAllViews();
        FrameLayout.LayoutParams r24 = new FrameLayout.LayoutParams(-1, -1);
        NativeVideoTsView r25 = getVideoView();
        if (r25 == null) goto L57;
        NativeExpressView r26 = this.bNS;
        if ((r26 instanceof NativeExpressVideoView) == false) goto L54;
        r25.setVideoAdInteractionListener((NativeExpressVideoView) r26);
    L54:
        r21.addView(r25, r24);
        r25.setAdCreativeClickListener(new AnonymousClass6(this));
        sUS r27 = this.bNS.getClickCreativeListener();
        if (r27 == null) goto L57;
        r27.pvs(r25.getNativeVideoController());
    L57:
        r19.setText(getNameOrSource());
        r20.setText(getDescription());
        if (TextUtils.isEmpty(this.vG.Cwg()) == true) goto L60;
        r110.setText(this.vG.Cwg());
    L61:
        r18.setOnClickListener(new AnonymousClass7(this));
        int r28 = Pj.icD(this.icD, 15.0f);
        Pj.pvs(r18, r28, r28, r28, r28);
        pvs(r25, true);
        if (r25 == null) goto L64;
        r25.setTag(520093762, Boolean.TRUE);
    L64:
        pvs(this, true);
        pvs(r110, true);
        pvs(r21);
        return;
    L60:
        r110.setVisibility(8);
        goto L61
    L46:
        if (r2 != 5) goto L48;
        r23 = 1.7777778f;
        goto L44
    L48:
        r21.setRatio(1.0f);
        goto L49
    }

    static /* synthetic */ String Mxy(BannerExpressBackupView r0) {
        return r0.sUS;
    }

    private pvs NB() {
        int r1 = Pj.icD(this.icD, 45.0f);
        int r2 = Pj.icD(this.icD, 25.0f);
        int r3 = (int) (((double) r2) / 5.0d);
        int r4 = Pj.icD(this.icD, 10.0f);
        int r6 = Pj.icD(this.icD, 2.0f);
        int r7 = Pj.icD(this.icD, 3.0f);
        Pj.icD(this.icD, 11.0f);
        RelativeLayout r8 = new RelativeLayout(this.icD);
        addView(r8, -1, -1);
        ImageView r15 = new ImageView(this.icD);
        r15.setId(520093738);
        TextView r14 = new TextView(this.icD);
        r14.setId(520093730);
        TextView r13 = new TextView(this.icD);
        r13.setId(520093731);
        TTRatingBar2 r12 = new TTRatingBar2(this.icD, null);
        r12.setId(520093735);
        View r11 = new PAGLogoView(this.icD);
        r11.setId(520093739);
        TextView r10 = new TextView(this.icD);
        r10.setId(520093703);
        ImageView r5 = new ImageView(this.icD);
        r5.setId(520093697);
        pvs r9 = new pvs(r15, r14, r13, r12, r11, r10, r5);
        RelativeLayout.LayoutParams r16 = new RelativeLayout.LayoutParams(r1, r1);
        r16.addRule(15);
        r16.addRule(9);
        r16.addRule(20);
        r15.setLayoutParams(r16);
        r15.setBackgroundColor(uc.so(this.icD, "tt_white"));
        r15.setScaleType(ImageView.ScaleType.FIT_XY);
        r8.addView(r15);
        RelativeLayout.LayoutParams r17 = new RelativeLayout.LayoutParams(-1, r2);
        r17.setMarginStart(r4);
        r17.addRule(16, r10.getId());
        r17.addRule(17, r15.getId());
        r14.setTextDirection(5);
        r17.leftMargin = r4;
        r17.addRule(0, r10.getId());
        r17.addRule(1, r15.getId());
        r14.setEllipsize(TextUtils.TruncateAt.END);
        r14.setGravity(80);
        r14.setMaxLines(1);
        r14.setTextColor(Color.parseColor("#FF333333"));
        r14.setTextSize(12.0f);
        r14.setLayoutParams(r17);
        r8.addView(r14);
        RelativeLayout.LayoutParams r18 = new RelativeLayout.LayoutParams(-2, r2);
        r18.addRule(3, r14.getId());
        r18.setMarginStart(r4);
        r18.addRule(17, r15.getId());
        r18.leftMargin = r4;
        r18.topMargin = r6;
        r18.addRule(1, r15.getId());
        r13.setEllipsize(TextUtils.TruncateAt.END);
        r13.setMaxLines(1);
        r13.setTextColor(Color.parseColor("#FF333333"));
        r13.setTextSize(12.0f);
        r13.setTypeface(Typeface.defaultFromStyle(1));
        r13.setLayoutParams(r18);
        r8.addView(r13);
        RelativeLayout.LayoutParams r19 = new RelativeLayout.LayoutParams(-2, -2);
        r19.topMargin = r6;
        r19.addRule(3, r14.getId());
        r19.addRule(6, r13.getId());
        r19.setMarginStart(r6);
        r19.addRule(17, r13.getId());
        r19.addRule(16, r10.getId());
        r19.leftMargin = r6;
        r19.addRule(1, r13.getId());
        r19.addRule(0, r10.getId());
        r12.setLayoutParams(r19);
        r8.addView(r12);
        RelativeLayout.LayoutParams r20 = new RelativeLayout.LayoutParams(-2, -2);
        r20.addRule(21);
        r20.setMarginEnd(r7);
        r20.addRule(11);
        r20.addRule(12);
        r20.topMargin = r7;
        r20.rightMargin = r7;
        r11.setLayoutParams(r20);
        r8.addView(r11);
        RelativeLayout.LayoutParams r21 = new RelativeLayout.LayoutParams(-2, -2);
        r21.addRule(11);
        r21.addRule(15);
        r21.setMarginEnd(r2);
        r21.addRule(21);
        r21.rightMargin = r2;
        r10.setBackground(so.pvs(this.icD, "tt_backup_btn_1"));
        r10.setEllipsize(TextUtils.TruncateAt.END);
        r10.setGravity(17);
        r10.setMaxLines(1);
        r10.setPadding(r4, r3, r4, r3);
        r10.setText(uc.pvs(this.icD, "tt_video_download_apk"));
        r10.setTextColor(Color.parseColor("#f0f0f0"));
        r10.setTextSize(10.0f);
        r10.setLayoutParams(r21);
        r8.addView(r10);
        int r22 = r7 * 5;
        RelativeLayout.LayoutParams r23 = new RelativeLayout.LayoutParams(r22, r22);
        r23.addRule(21);
        r23.setMarginEnd(r7);
        r23.addRule(11);
        r23.topMargin = r7;
        r23.rightMargin = r7;
        r5.setScaleType(ImageView.ScaleType.FIT_XY);
        r5.setImageResource(uc.Jd(this.icD, "tt_dislike_icon"));
        r5.setLayoutParams(r23);
        r8.addView(r5);
        return r9;
    }

    static /* synthetic */ cR NB(BannerExpressBackupView r0) {
        return r0.vG;
    }

    static /* synthetic */ PAGBannerAdWrapperListener Wyp(BannerExpressBackupView r0) {
        return r0.vA;
    }

    static /* synthetic */ cR icD(BannerExpressBackupView r0) {
        return r0.vG;
    }

    private void icD() {
        Ju r0 = pvs(this.bNS.getExpectExpressWidth(), this.bNS.getExpectExpressHeight());
        if (this.bNS.getExpectExpressWidth() > 0) goto L5;
    L7:
        int r1 = Pj.vG(this.icD);
        this.yiw = r1;
        int r2 = Float.valueOf(r1 / r0.icD).intValue();
    L8:
        this.so = r2;
        int r3 = this.yiw;
        if (r3 > 0) goto L11;
    L13:
        ViewGroup.LayoutParams r4 = getLayoutParams();
        if (r4 != null) goto L16;
        r4 = new ViewGroup.LayoutParams(this.yiw, this.so);
    L16:
        r4.width = this.yiw;
        r4.height = this.so;
        if ((r4 instanceof FrameLayout.LayoutParams) == false) goto L19;
        ((FrameLayout.LayoutParams) r4).gravity = 17;
    L19:
        setLayoutParams(r4);
        if (r0.pvs != 1) goto L23;
        vG();
        return;
    L23:
        Jd();
        return;
    L11:
        if (r3 <= Pj.vG(this.icD)) goto L13;
        float r5 = Pj.vG(this.icD) / this.yiw;
        this.yiw = Pj.vG(this.icD);
        this.so = Float.valueOf(this.so * r5).intValue();
        goto L13
    L5:
        if (this.bNS.getExpectExpressHeight() <= 0) goto L7;
        this.yiw = Pj.icD(this.icD, this.bNS.getExpectExpressWidth());
        r2 = Pj.icD(this.icD, this.bNS.getExpectExpressHeight());
        goto L8
    }

    static /* synthetic */ Context pvs(BannerExpressBackupView r0) {
        return r0.icD;
    }

    public static Ju pvs(int r6, int r7) {
        Ju r1 = pvs[0];     // Catch: Throwable -> L7
        if (r7 < Math.floor((((double) r6) * 450.0d) / 600.0d)) goto L11;
        return pvs[1];
    L11:
        return r1;
    L8:
        return pvs[0];
    }

    private void pvs(ImageView r4) {
        com.bytedance.sdk.openadsdk.qh.vG.pvs().pvs(this.vG.BSi().get(0), r4, this.vG);
    }

    private pvs sUS() {
        float r1 = Pj.icD(this.icD, 5.0f);
        float r2 = Pj.icD(this.icD, 7.0f);
        float r3 = Pj.icD(this.icD, 8.0f);
        float r4 = Pj.icD(this.icD, 18.0f);
        float r5 = Pj.icD(this.icD, 15.0f);
        float r6 = Pj.icD(this.icD, 45.0f);
        RelativeLayout r7 = new RelativeLayout(this.icD);
        ViewGroup.LayoutParams r8 = new ViewGroup.LayoutParams(-1, -1);
        int r10 = (int) r3;
        r7.setPadding(r10, r10, r10, r10);
        r7.setLayoutParams(r8);
        addView(r7);
        TextView r13 = new TextView(this.icD);
        r13.setId(520093730);
        RelativeLayout.LayoutParams r11 = new RelativeLayout.LayoutParams(-2, -2);
        r11.width = -1;
        r11.setMarginEnd((int) r4);
        r13.setTextDirection(5);
        int r9 = (int) r4;
        r11.rightMargin = r9;
        r13.setEllipsize(TextUtils.TruncateAt.END);
        r13.setGravity(8388611);
        r13.setMaxLines(1);
        r13.setTextColor(Color.parseColor("#FF3E3E3E"));
        r13.setTextSize(14.0f);
        r13.setLayoutParams(r11);
        r7.addView(r13);
        TextView r12 = new TextView(this.icD);
        r12.setId(520093733);
        RelativeLayout.LayoutParams r14 = new RelativeLayout.LayoutParams(-2, -2);
        r14.width = -1;
        r14.addRule(3, r13.getId());
        r14.topMargin = (int) (r3 / 2.0f);
        r14.setMarginEnd(r9);
        r12.setTextDirection(5);
        r14.rightMargin = r9;
        r12.setEllipsize(TextUtils.TruncateAt.END);
        r12.setGravity(8388611);
        r12.setMaxLines(2);
        r12.setTextColor(Color.parseColor("#FFAEAEAE"));
        r12.setTextSize(12.0f);
        r12.setLayoutParams(r14);
        r7.addView(r12);
        ImageView r15 = new ImageView(this.icD);
        r15.setId(520093697);
        RelativeLayout.LayoutParams r16 = new RelativeLayout.LayoutParams(-2, -2);
        int r17 = (int) r5;
        r16.width = r17;
        r16.height = r17;
        r16.addRule(21);
        r16.addRule(11);
        r15.setScaleType(ImageView.ScaleType.FIT_XY);
        r15.setImageResource(uc.Jd(this.icD, "tt_titlebar_close_press_for_dark"));
        r15.setLayoutParams(r16);
        r7.addView(r15);
        LinearLayout r18 = new LinearLayout(this.icD);
        r18.setLayoutDirection(3);
        RelativeLayout.LayoutParams r19 = new RelativeLayout.LayoutParams(-1, -1);
        r19.addRule(3, r12.getId());
        r18.setLayoutParams(r19);
        r18.setOrientation(0);
        r7.addView(r18);
        FrameLayout r110 = new FrameLayout(this.icD);
        LinearLayout.LayoutParams r111 = new LinearLayout.LayoutParams(0, -1);
        r111.weight = 1.0f;
        r110.setLayoutParams(r111);
        r18.addView(r110);
        RatioImageView r112 = new RatioImageView(this.icD);
        r112.setId(520093736);
        r112.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        r110.addView(r112, new FrameLayout.LayoutParams(-1, -1));
        LinearLayout r20 = new LinearLayout(this.icD);
        r20.setId(520093737);
        LinearLayout.LayoutParams r113 = new LinearLayout.LayoutParams(0, -1);
        r113.weight = 1.0f;
        r20.setGravity(17);
        r20.setOrientation(1);
        r20.setLayoutParams(r113);
        r18.addView(r20);
        ImageView r114 = new ImageView(this.icD);
        r114.setId(520093738);
        LinearLayout.LayoutParams r21 = new LinearLayout.LayoutParams(-2, -2);
        int r22 = (int) r6;
        r21.width = r22;
        r21.height = r22;
        r114.setScaleType(ImageView.ScaleType.FIT_XY);
        r114.setLayoutParams(r21);
        r20.addView(r114);
        TextView r23 = new TextView(this.icD);
        r23.setId(520093730);
        LinearLayout.LayoutParams r24 = new LinearLayout.LayoutParams(-2, -2);
        r24.topMargin = (int) r2;
        r23.setEllipsize(TextUtils.TruncateAt.END);
        r23.setGravity(17);
        r23.setMaxLines(1);
        r23.setTextColor(Color.parseColor("#FF3E3E3E"));
        r23.setTextSize(12.0f);
        r23.setLayoutParams(r24);
        r20.addView(r23);
        TextView r25 = new TextView(this.icD);
        r25.setId(520093703);
        LinearLayout.LayoutParams r26 = new LinearLayout.LayoutParams(-2, -2);
        r26.topMargin = (int) (r3 * 2.0f);
        r25.setBackground(so.pvs(this.icD, "tt_backup_btn_1"));
        r25.setEllipsize(TextUtils.TruncateAt.END);
        r25.setMaxLines(1);
        int r27 = (int) (r1 * 2.0f);
        int r28 = (int) r1;
        r25.setPadding(r27, r28, r27, r28);
        r25.setText(uc.pvs(this.icD, "tt_video_download_apk"));
        r25.setTextColor(uc.so(this.icD, "tt_white"));
        r25.setTextSize(10.0f);
        r25.setLayoutParams(r26);
        r20.addView(r25);
        View r115 = new PAGLogoView(this.icD);
        r115.setId(520093739);
        RelativeLayout.LayoutParams r29 = new RelativeLayout.LayoutParams(-2, -2);
        r29.addRule(12);
        r115.setLayoutParams(r29);
        r7.addView(r115);
        return new pvs(r114, r13, r115, r25, r15, r23, r12, r112);
    }

    static /* synthetic */ String sUS(BannerExpressBackupView r0) {
        return r0.sUS;
    }

    static /* synthetic */ cR so(BannerExpressBackupView r0) {
        return r0.vG;
    }

    static /* synthetic */ String vG(BannerExpressBackupView r0) {
        return r0.sUS;
    }

    private void vG() {
        float r0 = (this.so * 1.0f) / Pj.icD(this.icD, 50.0f);
        float r2 = this.so * 1.0f;
        int r3 = this.yiw;
        if ((r2 / r3) <= 0.21875f) goto L5;
        r0 = (r3 * 1.0f) / Pj.icD(this.icD, 320.0f);
    L5:
        pvs r1 = NB();
        this.IP = r1;
        ImageView r4 = r1.Wyp;
        ImageView r9 = r1.Jd;
        TextView r10 = r1.NB;
        TextView r11 = r1.sUS;
        TTRatingBar2 r12 = r1.yiw;
        TextView r5 = r1.Mxy;
        r10.setTextSize(2, Pj.pvs(this.icD, r10.getTextSize()) * r0);
        r11.setTextSize(2, Pj.pvs(this.icD, r11.getTextSize()) * r0);
        r5.setTextSize(2, Pj.pvs(this.icD, r5.getTextSize()) * r0);
        View r6 = this.IP.so;
        if (r6 == null) goto L8;
        r6.setOnClickListener(new AnonymousClass1(this));
    L8:
        r4.setOnClickListener(new AnonymousClass2(this));
        ViewGroup.LayoutParams r7 = r9.getLayoutParams();
        if (r7 == null) goto L12;
        r7.width = (int) (Pj.icD(this.icD, 45.0f) * r0);
        r7.height = (int) (Pj.icD(this.icD, 45.0f) * r0);
    L12:
        if (this.vG.ea() != null) goto L14;
    L16:
        r10.setText(getTitle());
        if (TextUtils.isEmpty(this.vG.Cwg()) == true) goto L19;
        r5.setText(this.vG.Cwg());
    L20:
        Pj.pvs(r11, r12, this.vG);
        pvs(r9, true);
        r9.setTag(520093762, Boolean.TRUE);
        pvs(this, true);
        pvs(r5, true);
        return;
    L19:
        r5.setVisibility(8);
        goto L20
    L14:
        if (TextUtils.isEmpty(this.vG.ea().pvs()) == true) goto L16;
        com.bytedance.sdk.openadsdk.qh.vG.pvs().pvs(this.vG.ea().pvs(), this.vG.ea().icD(), this.vG.ea().vG(), r9, this.vG);
        goto L16
    }

    static /* synthetic */ Context yiw(BannerExpressBackupView r0) {
        return r0.icD;
    }

    private pvs yiw() {
        float r1 = Pj.icD(this.icD, 4.0f);
        float r2 = Pj.icD(this.icD, 5.0f);
        float r3 = Pj.icD(this.icD, 8.0f);
        float r4 = Pj.icD(this.icD, 15.0f);
        float r5 = Pj.icD(this.icD, 18.0f);
        RelativeLayout r6 = new RelativeLayout(this.icD);
        ViewGroup.LayoutParams r7 = new ViewGroup.LayoutParams(-1, -1);
        int r8 = (int) r3;
        r6.setPadding(r8, r8, r8, r8);
        r6.setLayoutParams(r7);
        addView(r6);
        TextView r10 = new TextView(this.icD);
        r10.setId(520093730);
        RelativeLayout.LayoutParams r9 = new RelativeLayout.LayoutParams(-1, -2);
        r9.width = -1;
        r9.setMarginEnd((int) r5);
        r10.setTextDirection(5);
        r9.rightMargin = (int) r5;
        r10.setEllipsize(TextUtils.TruncateAt.END);
        r10.setGravity(8388611);
        r10.setMaxLines(1);
        r10.setTextColor(Color.parseColor("#FF3E3E3E"));
        r10.setTextSize(14.0f);
        r10.setLayoutParams(r9);
        r6.addView(r10);
        ImageView r13 = new ImageView(this.icD);
        r13.setId(520093697);
        RelativeLayout.LayoutParams r11 = new RelativeLayout.LayoutParams(-2, -2);
        int r12 = (int) r4;
        r11.width = r12;
        r11.height = r12;
        r11.addRule(21);
        r11.addRule(11);
        r13.setScaleType(ImageView.ScaleType.FIT_XY);
        r13.setImageResource(uc.Jd(this.icD, "tt_titlebar_close_press_for_dark"));
        r13.setLayoutParams(r11);
        r6.addView(r13);
        TextView r14 = new TextView(this.icD);
        RelativeLayout.LayoutParams r15 = new RelativeLayout.LayoutParams(-2, -2);
        r14.setId(520093703);
        r15.addRule(11);
        r15.addRule(21);
        r15.addRule(12);
        r15.topMargin = r8;
        r14.setBackground(so.pvs(this.icD, "tt_backup_btn_1"));
        r14.setEllipsize(TextUtils.TruncateAt.END);
        r14.setGravity(17);
        r14.setMaxLines(1);
        int r16 = (int) (2.0f * r2);
        int r17 = (int) r2;
        r14.setPadding(r16, r17, r16, r17);
        r14.setText(uc.pvs(this.icD, "tt_video_download_apk"));
        r14.setTextColor(uc.so(this.icD, "tt_white"));
        r14.setTextSize(10.0f);
        r14.setLayoutParams(r15);
        r6.addView(r14);
        TextView r18 = new TextView(this.icD);
        r18.setId(520093733);
        RelativeLayout.LayoutParams r19 = new RelativeLayout.LayoutParams(-1, -2);
        r19.addRule(4, r14.getId());
        r19.addRule(20);
        r19.addRule(16, r14.getId());
        r18.setTextDirection(5);
        r19.addRule(12);
        r19.rightMargin = (int) r1;
        r19.addRule(0, r14.getId());
        r18.setEllipsize(TextUtils.TruncateAt.END);
        r18.setGravity(8388611);
        r18.setMaxLines(1);
        r18.setTextColor(Color.parseColor("#FFAEAEAE"));
        r18.setTextSize(12.0f);
        r18.setLayoutParams(r19);
        r6.addView(r18);
        FrameLayout r20 = new FrameLayout(this.icD);
        RelativeLayout.LayoutParams r21 = new RelativeLayout.LayoutParams(-1, -1);
        r21.addRule(2, r14.getId());
        r21.addRule(3, r10.getId());
        r21.topMargin = r8;
        r20.setLayoutParams(r21);
        r6.addView(r20);
        RatioFrameLayout r110 = new RatioFrameLayout(this.icD);
        r110.setId(520093736);
        FrameLayout.LayoutParams r22 = new FrameLayout.LayoutParams(-2, -1);
        r22.gravity = 17;
        r110.setLayoutParams(r22);
        r20.addView(r110);
        View r23 = new PAGLogoView(this.icD);
        r23.setId(520093739);
        RelativeLayout.LayoutParams r24 = new RelativeLayout.LayoutParams(-2, -2);
        r24.addRule(2, r14.getId());
        r23.setLayoutParams(r24);
        r6.addView(r23);
        return new pvs(r10, r23, r14, r13, r18, r110);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.BackupView
    public void pvs() {
        TTDislikeDialogAbstract r0 = this.NB;
        if (r0 == null) goto L6;
        r0.show();
        return;
    L6:
        com.bytedance.sdk.openadsdk.dislike.icD r1 = this.Jd;
        if (r1 == null) goto L10;
        r1.pvs();
        return;
    L10:
        TTDelegateActivity.pvs(this.vG, this.mnm);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.BackupView
    protected void pvs(View r4, int r5, IP r6) {
        NativeExpressView r0 = this.bNS;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r5 != 1) goto L7;
    L8:
        pvs r2 = this.IP;
        if (r2 == null) goto L15;
        ImageView r3 = r2.Wyp;
        if (r5 != 1) goto L13;
        com.bytedance.sdk.openadsdk.core.icD.icD r1 = r0.getClickListener();
    L14:
        r1.icD(r3);
        goto L15
    L13:
        r1 = r0.getClickCreativeListener();
    L15:
        this.bNS.pvs(r4, r5, r6);
        return;
    L7:
        if (r5 != 2) goto L15;
        goto L8
    }

    void pvs(cR r1, NativeExpressView r2, com.com.bytedance.overseas.sdk.pvs.vG r3) {
        setBackgroundColor(-1);
        this.vG = r1;
        this.bNS = r2;
        this.sUS = "banner_ad";
        r2.addView(this, new ViewGroup.LayoutParams(-2, -2));
        icD();
    }

    public void setAdInteractionListener(PAGBannerAdWrapperListener r1) {
        this.vA = r1;
    }

    public void setClosedListenerKey(String r1) {
        this.mnm = r1;
    }
}
