package com.yy.im.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes9.dex */
public final class c implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYView b;

    @NonNull
    public final HeadFrameImageView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final HeadFrameImageView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    private c(@NonNull YYConstraintLayout r1, @NonNull YYView r2, @NonNull HeadFrameImageView r3, @NonNull YYTextView r4, @NonNull YYTextView r5, @NonNull HeadFrameImageView r6, @NonNull YYTextView r7, @NonNull YYTextView r8, @NonNull YYTextView r9) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
        this.j = r9;
    }

    @NonNull
    public static c a(@NonNull View r12) {
        int r0 = R.id.divider;
        YYView r4 = (YYView) androidx.viewbinding.b.a(r12, R.id.divider);
        if (r4 == null) goto L21;
        r0 = R.id.mFriendPortrait;
        HeadFrameImageView r5 = (HeadFrameImageView) androidx.viewbinding.b.a(r12, R.id.mFriendPortrait);
        if (r5 == null) goto L21;
        r0 = R.id.mFriendScore;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.mFriendScore);
        if (r6 == null) goto L21;
        r0 = R.id.mLaunchGame;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.mLaunchGame);
        if (r7 == null) goto L21;
        r0 = R.id.mMyPortrait;
        HeadFrameImageView r8 = (HeadFrameImageView) androidx.viewbinding.b.a(r12, R.id.mMyPortrait);
        if (r8 == null) goto L21;
        r0 = R.id.mMyScore;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.mMyScore);
        if (r9 == null) goto L21;
        r0 = R.id.mScoreDot;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.mScoreDot);
        if (r10 == null) goto L21;
        r0 = R.id.mScoreTip;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.mScoreTip);
        if (r11 == null) goto L21;
        return new c((YYConstraintLayout) r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static c c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.im_game_re_launch_game_pk, r3, false);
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
