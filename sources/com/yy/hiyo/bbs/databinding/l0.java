package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.Group;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.game.base.widget.GameDownloadingView;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundConerImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class l0 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final CircleImageView b;

    @NonNull
    public final CircleImageView c;

    @NonNull
    public final YYConstraintLayout d;

    @NonNull
    public final GameDownloadingView f;

    @NonNull
    public final Group g;

    @NonNull
    public final Group h;

    @NonNull
    public final RoundConerImageView i;

    @NonNull
    public final RoundConerImageView j;

    @NonNull
    public final RecycleImageView k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final YYTextView n;

    private l0(@NonNull View r1, @NonNull CircleImageView r2, @NonNull CircleImageView r3, @NonNull YYConstraintLayout r4, @NonNull GameDownloadingView r5, @NonNull Group r6, @NonNull Group r7, @NonNull RoundConerImageView r8, @NonNull RoundConerImageView r9, @NonNull RecycleImageView r10, @NonNull YYTextView r11, @NonNull YYTextView r12, @NonNull YYTextView r13) {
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
    }

    @NonNull
    public static l0 a(@NonNull View r15) {
        int r0 = R.id.civGameIcon;
        CircleImageView r2 = (CircleImageView) androidx.viewbinding.b.a(r15, R.id.civGameIcon);
        if (r2 == null) goto L29;
        r0 = R.id.civOtherAvatar;
        CircleImageView r3 = (CircleImageView) androidx.viewbinding.b.a(r15, R.id.civOtherAvatar);
        if (r3 == null) goto L29;
        r0 = R.id.clContainer;
        YYConstraintLayout r4 = (YYConstraintLayout) androidx.viewbinding.b.a(r15, R.id.clContainer);
        if (r4 == null) goto L29;
        r0 = R.id.gdvGameDownload;
        GameDownloadingView r5 = (GameDownloadingView) androidx.viewbinding.b.a(r15, R.id.gdvGameDownload);
        if (r5 == null) goto L29;
        r0 = R.id.groupCircle;
        Group r6 = (Group) androidx.viewbinding.b.a(r15, R.id.groupCircle);
        if (r6 == null) goto L29;
        r0 = R.id.groupSquare;
        Group r7 = (Group) androidx.viewbinding.b.a(r15, R.id.groupSquare);
        if (r7 == null) goto L29;
        r0 = R.id.rcivGameIcon;
        RoundConerImageView r8 = (RoundConerImageView) androidx.viewbinding.b.a(r15, R.id.rcivGameIcon);
        if (r8 == null) goto L29;
        r0 = R.id.rcivStarAvatar;
        RoundConerImageView r9 = (RoundConerImageView) androidx.viewbinding.b.a(r15, R.id.rcivStarAvatar);
        if (r9 == null) goto L29;
        r0 = R.id.rivSquareGame;
        RecycleImageView r10 = (RecycleImageView) androidx.viewbinding.b.a(r15, R.id.rivSquareGame);
        if (r10 == null) goto L29;
        r0 = R.id.tvBtn;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tvBtn);
        if (r11 == null) goto L29;
        r0 = R.id.tvDesc;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tvDesc);
        if (r12 == null) goto L29;
        r0 = R.id.tvTitle;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tvTitle);
        if (r13 == null) goto L29;
        return new l0(r15, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    L29:
        throw new NullPointerException("Missing required view with ID: ".concat(r15.getResources().getResourceName(r0)));
    }

    @NonNull
    public static l0 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_bbs_post_banner, r2);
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
