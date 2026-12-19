package com.yy.game.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.game.gamemodule.pkgame.gameresult.ui.withgallery.GameResultAvatarWithStateLayout;
import com.yy.game.gamemodule.pkgame.gameresult.ui.withgallery.GameResultGalleryLayout;
import com.yy.game.gamemodule.pkgame.gameresult.ui.withgallery.GameResultScoreLayout;
import com.yy.game.gamemodule.pkgame.gameresult.ui.withgallery.OthersGameInviteLayout;
import com.yy.hiyo.relation.base.follow.view.FollowView;
import com.yy.weight.YYPlaceHolderView;

/* JADX INFO: loaded from: classes5.dex */
public final class k implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYLinearLayout b;

    @NonNull
    public final FollowView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final GameResultGalleryLayout g;

    @NonNull
    public final YYImageView h;

    @NonNull
    public final GameResultAvatarWithStateLayout i;

    @NonNull
    public final GameResultScoreLayout j;

    @NonNull
    public final GameResultAvatarWithStateLayout k;

    @NonNull
    public final OthersGameInviteLayout l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final YYTextView n;

    @NonNull
    public final YYTextView o;

    @NonNull
    public final YYTextView p;

    @NonNull
    public final YYTextView q;

    @NonNull
    public final YYPlaceHolderView r;

    private k(@NonNull YYConstraintLayout r3, @NonNull YYLinearLayout r4, @NonNull FollowView r5, @NonNull YYImageView r6, @NonNull YYImageView r7, @NonNull GameResultGalleryLayout r8, @NonNull YYImageView r9, @NonNull GameResultAvatarWithStateLayout r10, @NonNull GameResultScoreLayout r11, @NonNull GameResultAvatarWithStateLayout r12, @NonNull OthersGameInviteLayout r13, @NonNull YYTextView r14, @NonNull YYTextView r15, @NonNull YYTextView r16, @NonNull YYTextView r17, @NonNull YYTextView r18, @NonNull YYPlaceHolderView r19) {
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
    }

    @NonNull
    public static k a(@NonNull View r21) {
        int r1 = R.id.expressContainer;
        YYLinearLayout r5 = (YYLinearLayout) androidx.viewbinding.b.a(r21, R.id.expressContainer);
        if (r5 == null) goto L37;
        r1 = R.id.follow_view;
        FollowView r6 = (FollowView) androidx.viewbinding.b.a(r21, R.id.follow_view);
        if (r6 == null) goto L37;
        r1 = R.id.mGameResultBanner;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r21, R.id.mGameResultBanner);
        if (r7 == null) goto L37;
        r1 = R.id.mIvPkIcon;
        YYImageView r8 = (YYImageView) androidx.viewbinding.b.a(r21, R.id.mIvPkIcon);
        if (r8 == null) goto L37;
        r1 = R.id.mLayoutGallery;
        GameResultGalleryLayout r9 = (GameResultGalleryLayout) androidx.viewbinding.b.a(r21, R.id.mLayoutGallery);
        if (r9 == null) goto L37;
        r1 = R.id.mLayoutGalleryBottomDownArrow;
        YYImageView r10 = (YYImageView) androidx.viewbinding.b.a(r21, R.id.mLayoutGalleryBottomDownArrow);
        if (r10 == null) goto L37;
        r1 = R.id.mLayoutOthersUserInfo;
        GameResultAvatarWithStateLayout r11 = (GameResultAvatarWithStateLayout) androidx.viewbinding.b.a(r21, R.id.mLayoutOthersUserInfo);
        if (r11 == null) goto L37;
        r1 = R.id.mLayoutResultScore;
        GameResultScoreLayout r12 = (GameResultScoreLayout) androidx.viewbinding.b.a(r21, R.id.mLayoutResultScore);
        if (r12 == null) goto L37;
        r1 = R.id.mLayoutSelfUserInfo;
        GameResultAvatarWithStateLayout r13 = (GameResultAvatarWithStateLayout) androidx.viewbinding.b.a(r21, R.id.mLayoutSelfUserInfo);
        if (r13 == null) goto L37;
        r1 = R.id.mOthersGameInviteLayout;
        OthersGameInviteLayout r14 = (OthersGameInviteLayout) androidx.viewbinding.b.a(r21, R.id.mOthersGameInviteLayout);
        if (r14 == null) goto L37;
        r1 = R.id.mTvBottomBtn;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r21, R.id.mTvBottomBtn);
        if (r15 == null) goto L37;
        r1 = R.id.mTvOthersNickname;
        YYTextView r16 = (YYTextView) androidx.viewbinding.b.a(r21, R.id.mTvOthersNickname);
        if (r16 == null) goto L37;
        r1 = R.id.mTvOthersScoreCard;
        YYTextView r17 = (YYTextView) androidx.viewbinding.b.a(r21, R.id.mTvOthersScoreCard);
        if (r17 == null) goto L37;
        r1 = R.id.mTvSelfNickname;
        YYTextView r18 = (YYTextView) androidx.viewbinding.b.a(r21, R.id.mTvSelfNickname);
        if (r18 == null) goto L37;
        r1 = R.id.mTvSelfScoreCard;
        YYTextView r19 = (YYTextView) androidx.viewbinding.b.a(r21, R.id.mTvSelfScoreCard);
        if (r19 == null) goto L37;
        r1 = R.id.pk_tools_holder;
        YYPlaceHolderView r20 = (YYPlaceHolderView) androidx.viewbinding.b.a(r21, R.id.pk_tools_holder);
        if (r20 == null) goto L37;
        return new k((YYConstraintLayout) r21, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20);
    L37:
        throw new NullPointerException("Missing required view with ID: ".concat(r21.getResources().getResourceName(r1)));
    }

    @NonNull
    public static k c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.game_result_with_gallery_layout, r3, false);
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
