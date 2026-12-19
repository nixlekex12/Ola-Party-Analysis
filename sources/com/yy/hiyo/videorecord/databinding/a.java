package com.yy.hiyo.videorecord.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Group;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYProgressBar;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes9.dex */
public final class a implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYFrameLayout b;

    @NonNull
    public final YYConstraintLayout c;

    @NonNull
    public final Group d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYImageView h;

    @NonNull
    public final YYImageView i;

    @NonNull
    public final Group j;

    @NonNull
    public final YYImageView k;

    @NonNull
    public final YYProgressBar l;

    @NonNull
    public final YYImageView m;

    @NonNull
    public final Group n;

    @NonNull
    public final YYImageView o;

    @NonNull
    public final YYTextView p;

    @NonNull
    public final YYView q;

    @NonNull
    public final YYTextView r;

    @NonNull
    public final YYView s;

    private a(@NonNull YYConstraintLayout r3, @NonNull YYFrameLayout r4, @NonNull YYConstraintLayout r5, @NonNull Group r6, @NonNull YYImageView r7, @NonNull YYTextView r8, @NonNull YYImageView r9, @NonNull YYImageView r10, @NonNull Group r11, @NonNull YYImageView r12, @NonNull YYProgressBar r13, @NonNull YYImageView r14, @NonNull Group r15, @NonNull YYImageView r16, @NonNull YYTextView r17, @NonNull YYView r18, @NonNull YYTextView r19, @NonNull YYView r20) {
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
    }

    @NonNull
    public static a a(@NonNull View r22) {
        int r1 = R.id.mRecordContianer;
        YYFrameLayout r5 = (YYFrameLayout) androidx.viewbinding.b.a(r22, R.id.mRecordContianer);
        if (r5 == null) goto L37;
        YYConstraintLayout r6 = (YYConstraintLayout) r22;
        r1 = R.id.mRecordPreview;
        Group r7 = (Group) androidx.viewbinding.b.a(r22, R.id.mRecordPreview);
        if (r7 == null) goto L37;
        r1 = R.id.mRecordSwitchCamera;
        YYImageView r8 = (YYImageView) androidx.viewbinding.b.a(r22, R.id.mRecordSwitchCamera);
        if (r8 == null) goto L37;
        r1 = R.id.mRecordVideo;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r22, R.id.mRecordVideo);
        if (r9 == null) goto L37;
        r1 = R.id.mRecordVideoBut;
        YYImageView r10 = (YYImageView) androidx.viewbinding.b.a(r22, R.id.mRecordVideoBut);
        if (r10 == null) goto L37;
        r1 = R.id.mRecordVideoConfirm;
        YYImageView r11 = (YYImageView) androidx.viewbinding.b.a(r22, R.id.mRecordVideoConfirm);
        if (r11 == null) goto L37;
        r1 = R.id.mRecordVideoEndLayout;
        Group r12 = (Group) androidx.viewbinding.b.a(r22, R.id.mRecordVideoEndLayout);
        if (r12 == null) goto L37;
        r1 = R.id.mRecordVideoPauseBut;
        YYImageView r13 = (YYImageView) androidx.viewbinding.b.a(r22, R.id.mRecordVideoPauseBut);
        if (r13 == null) goto L37;
        r1 = R.id.mRecordVideoProgress;
        YYProgressBar r14 = (YYProgressBar) androidx.viewbinding.b.a(r22, R.id.mRecordVideoProgress);
        if (r14 == null) goto L37;
        r1 = R.id.mRecordVideoQuit;
        YYImageView r15 = (YYImageView) androidx.viewbinding.b.a(r22, R.id.mRecordVideoQuit);
        if (r15 == null) goto L37;
        r1 = R.id.mRecordVideoRecordingLayout;
        Group r16 = (Group) androidx.viewbinding.b.a(r22, R.id.mRecordVideoRecordingLayout);
        if (r16 == null) goto L37;
        r1 = R.id.mRecordVideoReset;
        YYImageView r17 = (YYImageView) androidx.viewbinding.b.a(r22, R.id.mRecordVideoReset);
        if (r17 == null) goto L37;
        r1 = R.id.mRecordVideoTime;
        YYTextView r18 = (YYTextView) androidx.viewbinding.b.a(r22, R.id.mRecordVideoTime);
        if (r18 == null) goto L37;
        r1 = R.id.mShadowView;
        YYView r19 = (YYView) androidx.viewbinding.b.a(r22, R.id.mShadowView);
        if (r19 == null) goto L37;
        r1 = R.id.mTakePhoto;
        YYTextView r20 = (YYTextView) androidx.viewbinding.b.a(r22, R.id.mTakePhoto);
        if (r20 == null) goto L37;
        r1 = R.id.mTouchView;
        YYView r21 = (YYView) androidx.viewbinding.b.a(r22, R.id.mTouchView);
        if (r21 == null) goto L37;
        return new a(r6, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21);
    L37:
        throw new NullPointerException("Missing required view with ID: ".concat(r22.getResources().getResourceName(r1)));
    }

    @NonNull
    public static a c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_basic_video_record, r3, false);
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
