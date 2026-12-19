package com.yy.hiyo.bbs.bussiness.notice.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.appbase.data.relation.Relation;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.hiyo.relation.base.follow.view.FollowView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class NoticeLikeFollowView extends FollowView {

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[Relation.values().length];
            r0[Relation.FOLLOW.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L9:
            r0[Relation.FRIEND.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L5:
            a = r0;
        }
    }

    public NoticeLikeFollowView(@NotNull Context r2, @NotNull AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attributeSet");
        super(r2, r3);
    }

    @Override // com.yy.hiyo.relation.base.follow.view.FollowView
    public void Ec(@NotNull Relation r5) {
        Intrinsics.checkNotNullParameter(r5, "followStatus");
        Ic(r5);
        int r6 = a.a[r5.ordinal()];
        if (r6 != 1) goto L5;
        Drawable r7 = getFollowingBg();
        Drawable r0 = getFollowingImgDrawable();
        int r3 = R.drawable.icon_followed_base;
    L9:
        Bc(r7, r0, R.drawable.select_99d3d3d3_bg, r3);
        YYTextView r8 = getFollowTv();
        String r1 = x0.k(R.string.btn_profile_card_following);
    L10:
        r8.setText(r1);
        return;
    L5:
        if (r6 == 2) goto L7;
        Bc(getFollowBg(), null, R.drawable.select_99d3d3d3_bg, 0);
        r8 = getFollowTv();
        r1 = x0.k(R.string.btn_profile_card_follow);
        goto L10
    L7:
        r7 = getFollowEachBg();
        r0 = getFollowEachImgDrawable();
        r3 = R.drawable.icon_follow_each;
        goto L9
    }

    @Override // com.yy.hiyo.relation.base.follow.view.FollowView
    public void Fc(@NotNull Relation r5) {
        Intrinsics.checkNotNullParameter(r5, "followStatus");
        if (getMIsWidthMathParent() == false) goto L5;
        ViewGroup.LayoutParams r0 = getLayoutParams();
        int r1 = -1;
    L6:
        r0.width = r1;
        if (getTextStatus() != 1) goto L9;
        getFollowTv().setVisibility(8);
        getFollowContainer().setBackgroundResource(0);
        return;
    L9:
        getFollowTv().setVisibility(0);
        getFollowTv().setAllCaps(false);
        if (r5 != Relation.NONE) goto L12;
    L35:
        getFollowTv().setTextColor(com.yy.base.utils.i.e("#FFC102"));
        getFollowContainer().setBackgroundResource(R.drawable.bbs_like_follow_status_bg);
        getFollowImg().setVisibility(8);
        if (qc() == false) goto L41;
        View r2 = findViewById(R.id.unfollowLoading);
        if (r2 == null) goto L41;
        com.yy.weight.extensions.k.E(r2);
    L41:
        if (r5 == Relation.FAN) goto L43;
    L45:
        YYTextView r6 = getFollowTv();
        String r3 = x0.k(R.string.string_follow);
    L46:
        r6.setText(r3);
        return;
    L43:
        if (TextUtils.isEmpty(getMFollowBackString()) == true) goto L45;
        r6 = getFollowTv();
        r3 = getMFollowBackString();
        goto L46
    L12:
        if (r5 == Relation.FAN) goto L35;
        getFollowTv().setTextColor(com.yy.base.utils.i.e("#0B0505"));
        getFollowContainer().setBackground(getFollowEachBg());
        com.yy.weight.extensions.k.E(getFollowImg());
        if (r5 != Relation.FRIEND) goto L17;
        YYTextView r7 = getFollowTv();
        int r4 = R.string.string_friends;
    L18:
        r7.setText(x0.k(r4));
        if (com.yy.base.utils.r.e(getFollowText()) == true) goto L21;
        getFollowTv().setText(getFollowText());
    L21:
        Integer r8 = getFollowTextColor();
        if (r8 == null) goto L25;
        int r9 = r8.intValue();
        getFollowTv().setTextColor(r9);
    L25:
        if (qc() == false) goto L29;
        com.yy.weight.extensions.k.E(getFollowTv());
        View r10 = findViewById(R.id.unfollowLoading);
        if (r10 == null) goto L49;
        com.yy.weight.extensions.k.Y(r10);
        return;
    L49:
        return;
    L29:
        com.yy.weight.extensions.k.Y(getFollowTv());
        View r11 = findViewById(R.id.followLoading);
        if (r11 == null) goto L32;
        com.yy.weight.extensions.k.E(r11);
    L32:
        View r12 = findViewById(R.id.unfollowLoading);
        if (r12 == null) goto L51;
        com.yy.weight.extensions.k.E(r12);
        return;
    L51:
        return;
    L17:
        r7 = getFollowTv();
        r4 = R.string.string_following;
        goto L18
    L5:
        r0 = getLayoutParams();
        r1 = -2;
        goto L6
    }

    @Override // com.yy.hiyo.relation.base.follow.view.FollowView, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
