package com.yy.hiyo.ktvtool.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.Guideline;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.ktvtool.videoktv.base.widget.DotLoadingView;
import com.yy.hiyo.ktvtool.widget.lyric.KTVLyricView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class p implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final YYView g;

    @NonNull
    public final YYImageView h;

    @NonNull
    public final YYLinearLayout i;

    @NonNull
    public final YYImageView j;

    @NonNull
    public final Guideline k;

    @NonNull
    public final RoundImageView l;

    @NonNull
    public final YYImageView m;

    @NonNull
    public final YYImageView n;

    @NonNull
    public final YYImageView o;

    @NonNull
    public final YYLinearLayout p;

    @NonNull
    public final DotLoadingView q;

    @NonNull
    public final KTVLyricView r;

    @NonNull
    public final YYTextView s;

    @NonNull
    public final YYTextView t;

    @NonNull
    public final YYTextView u;

    @NonNull
    public final YYTextView v;

    @NonNull
    public final YYTextView w;

    private p(@NonNull View r3, @NonNull YYImageView r4, @NonNull YYImageView r5, @NonNull YYImageView r6, @NonNull YYImageView r7, @NonNull YYView r8, @NonNull YYImageView r9, @NonNull YYLinearLayout r10, @NonNull YYImageView r11, @NonNull Guideline r12, @NonNull RoundImageView r13, @NonNull YYImageView r14, @NonNull YYImageView r15, @NonNull YYImageView r16, @NonNull YYLinearLayout r17, @NonNull DotLoadingView r18, @NonNull KTVLyricView r19, @NonNull YYTextView r20, @NonNull YYTextView r21, @NonNull YYTextView r22, @NonNull YYTextView r23, @NonNull YYTextView r24) {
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
    }

    @NonNull
    public static p a(@NonNull View r24) {
        int r0 = R.id.btnCancel;
        YYImageView r2 = (YYImageView) androidx.viewbinding.b.a(r24, R.id.btnCancel);
        if (r2 == null) goto L47;
        r0 = R.id.btnMini;
        YYImageView r3 = (YYImageView) androidx.viewbinding.b.a(r24, R.id.btnMini);
        if (r3 == null) goto L47;
        r0 = R.id.btnMuteMic;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r24, R.id.btnMuteMic);
        if (r4 == null) goto L47;
        r0 = R.id.btnNext;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r24, R.id.btnNext);
        if (r5 == null) goto L47;
        r0 = R.id.btnPlay;
        YYView r6 = (YYView) androidx.viewbinding.b.a(r24, R.id.btnPlay);
        if (r6 == null) goto L47;
        r0 = R.id.btnSetting;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r24, R.id.btnSetting);
        if (r7 == null) goto L47;
        r0 = R.id.btnSing;
        YYLinearLayout r8 = (YYLinearLayout) androidx.viewbinding.b.a(r24, R.id.btnSing);
        if (r8 == null) goto L47;
        r0 = R.id.btnSongList;
        YYImageView r9 = (YYImageView) androidx.viewbinding.b.a(r24, R.id.btnSongList);
        if (r9 == null) goto L47;
        r0 = R.id.guideline;
        Guideline r10 = (Guideline) androidx.viewbinding.b.a(r24, R.id.guideline);
        if (r10 == null) goto L47;
        r0 = R.id.ivAvatar;
        RoundImageView r11 = (RoundImageView) androidx.viewbinding.b.a(r24, R.id.ivAvatar);
        if (r11 == null) goto L47;
        r0 = R.id.ivMusic;
        YYImageView r12 = (YYImageView) androidx.viewbinding.b.a(r24, R.id.ivMusic);
        if (r12 == null) goto L47;
        r0 = R.id.ivPlayStatus;
        YYImageView r13 = (YYImageView) androidx.viewbinding.b.a(r24, R.id.ivPlayStatus);
        if (r13 == null) goto L47;
        r0 = R.id.ivSingIcon;
        YYImageView r14 = (YYImageView) androidx.viewbinding.b.a(r24, R.id.ivSingIcon);
        if (r14 == null) goto L47;
        r0 = R.id.llSongInfoBox;
        YYLinearLayout r15 = (YYLinearLayout) androidx.viewbinding.b.a(r24, R.id.llSongInfoBox);
        if (r15 == null) goto L47;
        r0 = R.id.loadingView;
        DotLoadingView r16 = (DotLoadingView) androidx.viewbinding.b.a(r24, R.id.loadingView);
        if (r16 == null) goto L47;
        r0 = R.id.lyricView;
        KTVLyricView r17 = (KTVLyricView) androidx.viewbinding.b.a(r24, R.id.lyricView);
        if (r17 == null) goto L47;
        r0 = R.id.tvAudienceTime;
        YYTextView r18 = (YYTextView) androidx.viewbinding.b.a(r24, R.id.tvAudienceTime);
        if (r18 == null) goto L47;
        r0 = R.id.tvNick;
        YYTextView r19 = (YYTextView) androidx.viewbinding.b.a(r24, R.id.tvNick);
        if (r19 == null) goto L47;
        r0 = R.id.tvPlayTime;
        YYTextView r20 = (YYTextView) androidx.viewbinding.b.a(r24, R.id.tvPlayTime);
        if (r20 == null) goto L47;
        r0 = R.id.tvSingTips;
        YYTextView r21 = (YYTextView) androidx.viewbinding.b.a(r24, R.id.tvSingTips);
        if (r21 == null) goto L47;
        r0 = R.id.tvSongInfo;
        YYTextView r22 = (YYTextView) androidx.viewbinding.b.a(r24, R.id.tvSongInfo);
        if (r22 == null) goto L47;
        return new p(r24, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22);
    L47:
        throw new NullPointerException("Missing required view with ID: ".concat(r24.getResources().getResourceName(r0)));
    }

    @NonNull
    public static p b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.radio_ktv_pannel_view, r2);
        return a(r2);
    L6:
        throw new NullPointerException("parent");
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public View getRoot() {
        return this.a;
    }
}
