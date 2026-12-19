package com.yy.hiyo.videorecord.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.RoundedImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYProgressBar;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.record.view.CaptureButton;
import com.yy.hiyo.record.view.MusicDownloadCircleProgress;

/* JADX INFO: loaded from: classes9.dex */
public final class c implements androidx.viewbinding.a {

    @NonNull
    public final YYTextView A;

    @NonNull
    public final YYImageView B;

    @NonNull
    public final YYTextView C;

    @NonNull
    public final YYConstraintLayout D;

    @NonNull
    public final ViewStub E;

    @NonNull
    public final ViewStub F;

    @NonNull
    public final YYFrameLayout G;

    @NonNull
    public final YYTextView H;

    @NonNull
    public final YYLinearLayout I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    @NonNull
    public final YYLinearLayout f1000J;

    @NonNull
    public final YYSvgaImageView K;

    @NonNull
    public final YYTextView L;

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final CaptureButton c;

    @NonNull
    public final MusicDownloadCircleProgress d;

    @NonNull
    public final YYLinearLayout f;

    @NonNull
    public final YYLinearLayout g;

    @NonNull
    public final YYLinearLayout h;

    @NonNull
    public final YYLinearLayout i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYImageView k;

    @NonNull
    public final YYFrameLayout l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final RoundedImageView n;

    @NonNull
    public final YYImageView o;

    @NonNull
    public final YYTextView p;

    @NonNull
    public final YYConstraintLayout q;

    @NonNull
    public final YYTextView r;

    @NonNull
    public final YYImageView s;

    @NonNull
    public final YYView t;

    @NonNull
    public final YYImageView u;

    @NonNull
    public final YYImageView v;

    @NonNull
    public final YYProgressBar w;

    @NonNull
    public final YYTextView x;

    @NonNull
    public final YYView y;

    @NonNull
    public final YYImageView z;

    private c(@NonNull YYConstraintLayout r3, @NonNull YYImageView r4, @NonNull CaptureButton r5, @NonNull MusicDownloadCircleProgress r6, @NonNull YYLinearLayout r7, @NonNull YYLinearLayout r8, @NonNull YYLinearLayout r9, @NonNull YYLinearLayout r10, @NonNull YYTextView r11, @NonNull YYImageView r12, @NonNull YYFrameLayout r13, @NonNull YYTextView r14, @NonNull RoundedImageView r15, @NonNull YYImageView r16, @NonNull YYTextView r17, @NonNull YYConstraintLayout r18, @NonNull YYTextView r19, @NonNull YYImageView r20, @NonNull YYView r21, @NonNull YYImageView r22, @NonNull YYImageView r23, @NonNull YYProgressBar r24, @NonNull YYTextView r25, @NonNull YYView r26, @NonNull YYImageView r27, @NonNull YYTextView r28, @NonNull YYImageView r29, @NonNull YYTextView r30, @NonNull YYConstraintLayout r31, @NonNull ViewStub r32, @NonNull ViewStub r33, @NonNull YYFrameLayout r34, @NonNull YYTextView r35, @NonNull YYLinearLayout r36, @NonNull YYLinearLayout r37, @NonNull YYSvgaImageView r38, @NonNull YYTextView r39) {
        this.a = r3;
        this.b = r4;
        this.c = r5;
        this.d = r6;
        this.f = r7;
        this.g = r8;
        this.h = r9;
        this.i = r10;
        this.j = r11;
        this.k = r12;
        this.l = r13;
        this.m = r14;
        this.n = r15;
        this.o = r16;
        this.p = r17;
        this.q = r18;
        this.r = r19;
        this.s = r20;
        this.t = r21;
        this.u = r22;
        this.v = r23;
        this.w = r24;
        this.x = r25;
        this.y = r26;
        this.z = r27;
        this.A = r28;
        this.B = r29;
        this.C = r30;
        this.D = r31;
        this.E = r32;
        this.F = r33;
        this.G = r34;
        this.H = r35;
        this.I = r36;
        this.f1000J = r37;
        this.K = r38;
        this.L = r39;
    }

    @NonNull
    public static c a(@NonNull View r41) {
        int r1 = R.id.bg_music_btn;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r41, R.id.bg_music_btn);
        if (r5 == null) goto L75;
        r1 = R.id.button_capture_video;
        CaptureButton r6 = (CaptureButton) androidx.viewbinding.b.a(r41, R.id.button_capture_video);
        if (r6 == null) goto L75;
        r1 = R.id.cyDownloadProgress;
        MusicDownloadCircleProgress r7 = (MusicDownloadCircleProgress) androidx.viewbinding.b.a(r41, R.id.cyDownloadProgress);
        if (r7 == null) goto L75;
        r1 = R.id.layout_filter;
        YYLinearLayout r8 = (YYLinearLayout) androidx.viewbinding.b.a(r41, R.id.layout_filter);
        if (r8 == null) goto L75;
        r1 = R.id.layout_mask;
        YYLinearLayout r9 = (YYLinearLayout) androidx.viewbinding.b.a(r41, R.id.layout_mask);
        if (r9 == null) goto L75;
        r1 = R.id.layout_mtvLyricMode;
        YYLinearLayout r10 = (YYLinearLayout) androidx.viewbinding.b.a(r41, R.id.layout_mtvLyricMode);
        if (r10 == null) goto L75;
        r1 = R.id.layout_mtvRetry;
        YYLinearLayout r11 = (YYLinearLayout) androidx.viewbinding.b.a(r41, R.id.layout_mtvRetry);
        if (r11 == null) goto L75;
        r1 = R.id.mDownloadProTxt;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r41, R.id.mDownloadProTxt);
        if (r12 == null) goto L75;
        r1 = R.id.mRecordCloseBtn;
        YYImageView r13 = (YYImageView) androidx.viewbinding.b.a(r41, R.id.mRecordCloseBtn);
        if (r13 == null) goto L75;
        r1 = R.id.mRecordContianer;
        YYFrameLayout r14 = (YYFrameLayout) androidx.viewbinding.b.a(r41, R.id.mRecordContianer);
        if (r14 == null) goto L75;
        r1 = R.id.mRecordExpressTxt;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r41, R.id.mRecordExpressTxt);
        if (r15 == null) goto L75;
        r1 = R.id.mRecordExpression;
        RoundedImageView r16 = (RoundedImageView) androidx.viewbinding.b.a(r41, R.id.mRecordExpression);
        if (r16 == null) goto L75;
        r1 = R.id.mRecordFilterBtn;
        YYImageView r17 = (YYImageView) androidx.viewbinding.b.a(r41, R.id.mRecordFilterBtn);
        if (r17 == null) goto L75;
        r1 = R.id.mRecordFilterBtnTxt;
        YYTextView r18 = (YYTextView) androidx.viewbinding.b.a(r41, R.id.mRecordFilterBtnTxt);
        if (r18 == null) goto L75;
        YYConstraintLayout r19 = (YYConstraintLayout) r41;
        r1 = R.id.mRecordMusicclip;
        YYTextView r20 = (YYTextView) androidx.viewbinding.b.a(r41, R.id.mRecordMusicclip);
        if (r20 == null) goto L75;
        r1 = R.id.mRecordPhotoBut;
        YYImageView r21 = (YYImageView) androidx.viewbinding.b.a(r41, R.id.mRecordPhotoBut);
        if (r21 == null) goto L75;
        r1 = R.id.mRecordRedDot;
        YYView r22 = (YYView) androidx.viewbinding.b.a(r41, R.id.mRecordRedDot);
        if (r22 == null) goto L75;
        r1 = R.id.mRecordSwitchCamera;
        YYImageView r23 = (YYImageView) androidx.viewbinding.b.a(r41, R.id.mRecordSwitchCamera);
        if (r23 == null) goto L75;
        r1 = R.id.mRecordVideoBut;
        YYImageView r24 = (YYImageView) androidx.viewbinding.b.a(r41, R.id.mRecordVideoBut);
        if (r24 == null) goto L75;
        r1 = R.id.mRecordVideoProgress;
        YYProgressBar r25 = (YYProgressBar) androidx.viewbinding.b.a(r41, R.id.mRecordVideoProgress);
        if (r25 == null) goto L75;
        r1 = R.id.mRecordVideoTime;
        YYTextView r26 = (YYTextView) androidx.viewbinding.b.a(r41, R.id.mRecordVideoTime);
        if (r26 == null) goto L75;
        r1 = R.id.mSuceView_bg;
        YYView r27 = (YYView) androidx.viewbinding.b.a(r41, R.id.mSuceView_bg);
        if (r27 == null) goto L75;
        r1 = R.id.mTvLyricModeBtn;
        YYImageView r28 = (YYImageView) androidx.viewbinding.b.a(r41, R.id.mTvLyricModeBtn);
        if (r28 == null) goto L75;
        r1 = R.id.mTvLyricModeBtnTxt;
        YYTextView r29 = (YYTextView) androidx.viewbinding.b.a(r41, R.id.mTvLyricModeBtnTxt);
        if (r29 == null) goto L75;
        r1 = R.id.mTvRetryBtn;
        YYImageView r30 = (YYImageView) androidx.viewbinding.b.a(r41, R.id.mTvRetryBtn);
        if (r30 == null) goto L75;
        r1 = R.id.mTvRetryTxt;
        YYTextView r31 = (YYTextView) androidx.viewbinding.b.a(r41, R.id.mTvRetryTxt);
        if (r31 == null) goto L75;
        r1 = R.id.mUILayoutContianer;
        YYConstraintLayout r32 = (YYConstraintLayout) androidx.viewbinding.b.a(r41, R.id.mUILayoutContianer);
        if (r32 == null) goto L75;
        r1 = R.id.mtv_lyric_viewstub;
        ViewStub r33 = (ViewStub) androidx.viewbinding.b.a(r41, R.id.mtv_lyric_viewstub);
        if (r33 == null) goto L75;
        r1 = R.id.mtv_song_viewstub;
        ViewStub r34 = (ViewStub) androidx.viewbinding.b.a(r41, R.id.mtv_song_viewstub);
        if (r34 == null) goto L75;
        r1 = R.id.music_entrylayout;
        YYFrameLayout r35 = (YYFrameLayout) androidx.viewbinding.b.a(r41, R.id.music_entrylayout);
        if (r35 == null) goto L75;
        r1 = R.id.music_title;
        YYTextView r36 = (YYTextView) androidx.viewbinding.b.a(r41, R.id.music_title);
        if (r36 == null) goto L75;
        r1 = R.id.record_face_area;
        YYLinearLayout r37 = (YYLinearLayout) androidx.viewbinding.b.a(r41, R.id.record_face_area);
        if (r37 == null) goto L75;
        r1 = R.id.record_setting_area;
        YYLinearLayout r38 = (YYLinearLayout) androidx.viewbinding.b.a(r41, R.id.record_setting_area);
        if (r38 == null) goto L75;
        r1 = R.id.svga_countdown;
        YYSvgaImageView r39 = (YYSvgaImageView) androidx.viewbinding.b.a(r41, R.id.svga_countdown);
        if (r39 == null) goto L75;
        r1 = R.id.switch_txt;
        YYTextView r40 = (YYTextView) androidx.viewbinding.b.a(r41, R.id.switch_txt);
        if (r40 == null) goto L75;
        return new c(r19, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40);
    L75:
        throw new NullPointerException("Missing required view with ID: ".concat(r41.getResources().getResourceName(r1)));
    }

    @NonNull
    public static c c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_bbs_newrecord, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYConstraintLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
