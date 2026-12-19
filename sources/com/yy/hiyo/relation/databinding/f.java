package com.yy.hiyo.relation.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.hiyo.channel.module.recommend.v3.widget.HomeNestedScrollView;
import com.yy.hiyo.relation.addfriend.widget.AddFriendEntranceView;
import com.yy.weight.RoundFrameLayout;
import com.yy.weight.YYPlaceHolderView;

/* JADX INFO: loaded from: classes9.dex */
public final class f implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final AddFriendEntranceView b;

    @NonNull
    public final RoundFrameLayout c;

    @NonNull
    public final Space d;

    @NonNull
    public final YYPlaceHolderView f;

    @NonNull
    public final SmartRefreshLayout g;

    @NonNull
    public final HomeNestedScrollView h;

    @NonNull
    public final SimpleTitleBar i;

    private f(@NonNull YYConstraintLayout r1, @NonNull AddFriendEntranceView r2, @NonNull RoundFrameLayout r3, @NonNull Space r4, @NonNull YYPlaceHolderView r5, @NonNull SmartRefreshLayout r6, @NonNull HomeNestedScrollView r7, @NonNull SimpleTitleBar r8) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
    }

    @NonNull
    public static f a(@NonNull View r11) {
        int r0 = R.id.addFriendEntranceView;
        AddFriendEntranceView r4 = (AddFriendEntranceView) androidx.viewbinding.b.a(r11, R.id.addFriendEntranceView);
        if (r4 == null) goto L19;
        r0 = R.id.addFriendSearch;
        RoundFrameLayout r5 = (RoundFrameLayout) androidx.viewbinding.b.a(r11, R.id.addFriendSearch);
        if (r5 == null) goto L19;
        r0 = R.id.empty;
        Space r6 = (Space) androidx.viewbinding.b.a(r11, R.id.empty);
        if (r6 == null) goto L19;
        r0 = R.id.friendHolderView;
        YYPlaceHolderView r7 = (YYPlaceHolderView) androidx.viewbinding.b.a(r11, R.id.friendHolderView);
        if (r7 == null) goto L19;
        r0 = R.id.lyRefresh;
        SmartRefreshLayout r8 = (SmartRefreshLayout) androidx.viewbinding.b.a(r11, R.id.lyRefresh);
        if (r8 == null) goto L19;
        r0 = R.id.nestedScrollView;
        HomeNestedScrollView r9 = (HomeNestedScrollView) androidx.viewbinding.b.a(r11, R.id.nestedScrollView);
        if (r9 == null) goto L19;
        r0 = R.id.titleBar;
        SimpleTitleBar r10 = (SimpleTitleBar) androidx.viewbinding.b.a(r11, R.id.titleBar);
        if (r10 == null) goto L19;
        return new f((YYConstraintLayout) r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static f c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.im_layout_new_add_friend_page, r3, false);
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
