package com.yy.hiyo.channel.plugins.pickme.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.base.alphaplayer.CommonEffectsPlayer;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class h implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final CommonEffectsPlayer b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final YYImageView g;

    @NonNull
    public final Space h;

    @NonNull
    public final CommonEffectsPlayer i;

    @NonNull
    public final YYConstraintLayout j;

    @NonNull
    public final CircleImageView k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYLinearLayout m;

    @NonNull
    public final YYTextView n;

    @NonNull
    public final CircleImageView o;

    @NonNull
    public final YYTextView p;

    @NonNull
    public final YYLinearLayout q;

    @NonNull
    public final YYTextView r;

    private h(@NonNull View r3, @NonNull CommonEffectsPlayer r4, @NonNull YYImageView r5, @NonNull YYTextView r6, @NonNull YYImageView r7, @NonNull YYImageView r8, @NonNull Space r9, @NonNull CommonEffectsPlayer r10, @NonNull YYConstraintLayout r11, @NonNull CircleImageView r12, @NonNull YYTextView r13, @NonNull YYLinearLayout r14, @NonNull YYTextView r15, @NonNull CircleImageView r16, @NonNull YYTextView r17, @NonNull YYLinearLayout r18, @NonNull YYTextView r19) {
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
    public static h a(@NonNull View r19) {
        int r0 = R.id.matchEffectBgVideoView;
        CommonEffectsPlayer r2 = (CommonEffectsPlayer) androidx.viewbinding.b.a(r19, R.id.matchEffectBgVideoView);
        if (r2 == null) goto L37;
        r0 = R.id.matchEffectCenterCalculatorIv;
        YYImageView r3 = (YYImageView) androidx.viewbinding.b.a(r19, R.id.matchEffectCenterCalculatorIv);
        if (r3 == null) goto L37;
        r0 = R.id.matchEffectCenterCalculatorTv;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r19, R.id.matchEffectCenterCalculatorTv);
        if (r4 == null) goto L37;
        r0 = R.id.matchEffectCenterHeadBgIv;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r19, R.id.matchEffectCenterHeadBgIv);
        if (r5 == null) goto L37;
        r0 = R.id.matchEffectCenterHeadIv;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r19, R.id.matchEffectCenterHeadIv);
        if (r6 == null) goto L37;
        r0 = R.id.matchEffectCenterSp;
        Space r7 = (Space) androidx.viewbinding.b.a(r19, R.id.matchEffectCenterSp);
        if (r7 == null) goto L37;
        r0 = R.id.matchEffectCenterVideoView;
        CommonEffectsPlayer r8 = (CommonEffectsPlayer) androidx.viewbinding.b.a(r19, R.id.matchEffectCenterVideoView);
        if (r8 == null) goto L37;
        r0 = R.id.matchEffectCharmInfoView;
        YYConstraintLayout r9 = (YYConstraintLayout) androidx.viewbinding.b.a(r19, R.id.matchEffectCharmInfoView);
        if (r9 == null) goto L37;
        r0 = R.id.matchEffectLeftAvatar;
        CircleImageView r10 = (CircleImageView) androidx.viewbinding.b.a(r19, R.id.matchEffectLeftAvatar);
        if (r10 == null) goto L37;
        r0 = R.id.matchEffectLeftIndexTv;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r19, R.id.matchEffectLeftIndexTv);
        if (r11 == null) goto L37;
        r0 = R.id.matchEffectLeftNickLy;
        YYLinearLayout r12 = (YYLinearLayout) androidx.viewbinding.b.a(r19, R.id.matchEffectLeftNickLy);
        if (r12 == null) goto L37;
        r0 = R.id.matchEffectLeftNickTv;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r19, R.id.matchEffectLeftNickTv);
        if (r13 == null) goto L37;
        r0 = R.id.matchEffectRightAvatar;
        CircleImageView r14 = (CircleImageView) androidx.viewbinding.b.a(r19, R.id.matchEffectRightAvatar);
        if (r14 == null) goto L37;
        r0 = R.id.matchEffectRightIndexTv;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r19, R.id.matchEffectRightIndexTv);
        if (r15 == null) goto L37;
        r0 = R.id.matchEffectRightNickLy;
        YYLinearLayout r16 = (YYLinearLayout) androidx.viewbinding.b.a(r19, R.id.matchEffectRightNickLy);
        if (r16 == null) goto L37;
        r0 = R.id.matchEffectRightNickTv;
        YYTextView r17 = (YYTextView) androidx.viewbinding.b.a(r19, R.id.matchEffectRightNickTv);
        if (r17 == null) goto L37;
        return new h(r19, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17);
    L37:
        throw new NullPointerException("Missing required view with ID: ".concat(r19.getResources().getResourceName(r0)));
    }

    @NonNull
    public static h b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.view_pick_me_match_effect_anim, r2);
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
