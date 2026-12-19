package com.yy.hiyo.user.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes9.dex */
public final class o implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYLinearLayout b;

    @NonNull
    public final YYLinearLayout c;

    @NonNull
    public final YYLinearLayout d;

    @NonNull
    public final YYLinearLayout f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final YYTextView n;

    private o(@NonNull YYConstraintLayout r1, @NonNull YYLinearLayout r2, @NonNull YYLinearLayout r3, @NonNull YYLinearLayout r4, @NonNull YYLinearLayout r5, @NonNull YYTextView r6, @NonNull YYTextView r7, @NonNull YYTextView r8, @NonNull YYTextView r9, @NonNull YYTextView r10, @NonNull YYTextView r11, @NonNull YYTextView r12, @NonNull YYTextView r13) {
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
    public static o a(@NonNull View r17) {
        int r1 = R.id.cpLayout;
        YYLinearLayout r5 = (YYLinearLayout) androidx.viewbinding.b.a(r17, R.id.cpLayout);
        if (r5 == null) goto L29;
        r1 = R.id.followerLayout;
        YYLinearLayout r6 = (YYLinearLayout) androidx.viewbinding.b.a(r17, R.id.followerLayout);
        if (r6 == null) goto L29;
        r1 = R.id.followingLayout;
        YYLinearLayout r7 = (YYLinearLayout) androidx.viewbinding.b.a(r17, R.id.followingLayout);
        if (r7 == null) goto L29;
        r1 = R.id.friendLayout;
        YYLinearLayout r8 = (YYLinearLayout) androidx.viewbinding.b.a(r17, R.id.friendLayout);
        if (r8 == null) goto L29;
        r1 = R.id.tvCp;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.tvCp);
        if (r9 == null) goto L29;
        r1 = R.id.tvCpCount;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.tvCpCount);
        if (r10 == null) goto L29;
        r1 = R.id.tvFollower;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.tvFollower);
        if (r11 == null) goto L29;
        r1 = R.id.tvFollowerCount;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.tvFollowerCount);
        if (r12 == null) goto L29;
        r1 = R.id.tvFollowing;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.tvFollowing);
        if (r13 == null) goto L29;
        r1 = R.id.tvFollowingCount;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.tvFollowingCount);
        if (r14 == null) goto L29;
        r1 = R.id.tvFriend;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.tvFriend);
        if (r15 == null) goto L29;
        r1 = R.id.tvFriendCount;
        YYTextView r16 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.tvFriendCount);
        if (r16 == null) goto L29;
        return new o((YYConstraintLayout) r17, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16);
    L29:
        throw new NullPointerException("Missing required view with ID: ".concat(r17.getResources().getResourceName(r1)));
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
