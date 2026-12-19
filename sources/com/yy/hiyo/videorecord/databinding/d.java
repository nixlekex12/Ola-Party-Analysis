package com.yy.hiyo.videorecord.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYProgressBar;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes9.dex */
public final class d implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final YYConstraintLayout d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYProgressBar g;

    @NonNull
    public final YYImageView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYConstraintLayout j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYFrameLayout m;

    @NonNull
    public final YYFrameLayout n;

    @NonNull
    public final YYTextView o;

    private d(@NonNull YYConstraintLayout r1, @NonNull YYImageView r2, @NonNull RecycleImageView r3, @NonNull YYConstraintLayout r4, @NonNull YYTextView r5, @NonNull YYProgressBar r6, @NonNull YYImageView r7, @NonNull YYTextView r8, @NonNull YYConstraintLayout r9, @NonNull YYTextView r10, @NonNull YYTextView r11, @NonNull YYFrameLayout r12, @NonNull YYFrameLayout r13, @NonNull YYTextView r14) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
        this.j = r9;
        this.k = r10;
        this.l = r11;
        this.m = r12;
        this.n = r13;
        this.o = r14;
    }

    @NonNull
    public static d a(@NonNull View r18) {
        int r1 = R.id.bg_music_btn;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r18, R.id.bg_music_btn);
        if (r5 == null) goto L29;
        r1 = R.id.img_pre;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r18, R.id.img_pre);
        if (r6 == null) goto L29;
        r1 = R.id.limitLayout;
        YYConstraintLayout r7 = (YYConstraintLayout) androidx.viewbinding.b.a(r18, R.id.limitLayout);
        if (r7 == null) goto L29;
        r1 = R.id.mEditExportBtn;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.mEditExportBtn);
        if (r8 == null) goto L29;
        r1 = R.id.mPlayerProgress;
        YYProgressBar r9 = (YYProgressBar) androidx.viewbinding.b.a(r18, R.id.mPlayerProgress);
        if (r9 == null) goto L29;
        r1 = R.id.mRecordCloseBtn;
        YYImageView r10 = (YYImageView) androidx.viewbinding.b.a(r18, R.id.mRecordCloseBtn);
        if (r10 == null) goto L29;
        r1 = R.id.mRecordFilterBtn;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.mRecordFilterBtn);
        if (r11 == null) goto L29;
        YYConstraintLayout r12 = (YYConstraintLayout) r18;
        r1 = R.id.mRecordMusicclip;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.mRecordMusicclip);
        if (r13 == null) goto L29;
        r1 = R.id.mRecordVolume;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.mRecordVolume);
        if (r14 == null) goto L29;
        r1 = R.id.mVideoContianer;
        YYFrameLayout r15 = (YYFrameLayout) androidx.viewbinding.b.a(r18, R.id.mVideoContianer);
        if (r15 == null) goto L29;
        r1 = R.id.music_entrylayout;
        YYFrameLayout r16 = (YYFrameLayout) androidx.viewbinding.b.a(r18, R.id.music_entrylayout);
        if (r16 == null) goto L29;
        r1 = R.id.music_title;
        YYTextView r17 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.music_title);
        if (r17 == null) goto L29;
        return new d(r12, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17);
    L29:
        throw new NullPointerException("Missing required view with ID: ".concat(r18.getResources().getResourceName(r1)));
    }

    @NonNull
    public static d c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_bbs_video_edit, r3, false);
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
