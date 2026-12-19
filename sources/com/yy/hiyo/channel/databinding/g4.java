package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.LoadingView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class g4 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYRecyclerView c;

    @NonNull
    public final YYLinearLayout d;

    @NonNull
    public final CircleImageView f;

    @NonNull
    public final LoadingView g;

    @NonNull
    public final SimpleTitleBar h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYRecyclerView j;

    private g4(@NonNull YYConstraintLayout r1, @NonNull YYTextView r2, @NonNull YYRecyclerView r3, @NonNull YYLinearLayout r4, @NonNull CircleImageView r5, @NonNull LoadingView r6, @NonNull SimpleTitleBar r7, @NonNull YYTextView r8, @NonNull YYRecyclerView r9) {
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
    public static g4 a(@NonNull View r12) {
        int r0 = R.id.mAddTitle;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.mAddTitle);
        if (r4 == null) goto L21;
        r0 = R.id.mAddedRobotList;
        YYRecyclerView r5 = (YYRecyclerView) androidx.viewbinding.b.a(r12, R.id.mAddedRobotList);
        if (r5 == null) goto L21;
        r0 = R.id.mEmptyRobotListLayout;
        YYLinearLayout r6 = (YYLinearLayout) androidx.viewbinding.b.a(r12, R.id.mEmptyRobotListLayout);
        if (r6 == null) goto L21;
        r0 = R.id.mRobotIcon;
        CircleImageView r7 = (CircleImageView) androidx.viewbinding.b.a(r12, R.id.mRobotIcon);
        if (r7 == null) goto L21;
        r0 = R.id.mRobotListLoadingView;
        LoadingView r8 = (LoadingView) androidx.viewbinding.b.a(r12, R.id.mRobotListLoadingView);
        if (r8 == null) goto L21;
        r0 = R.id.mRobotListTitleBar;
        SimpleTitleBar r9 = (SimpleTitleBar) androidx.viewbinding.b.a(r12, R.id.mRobotListTitleBar);
        if (r9 == null) goto L21;
        r0 = R.id.mUnAddTitle;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.mUnAddTitle);
        if (r10 == null) goto L21;
        r0 = R.id.mUnAddedRobotList;
        YYRecyclerView r11 = (YYRecyclerView) androidx.viewbinding.b.a(r12, R.id.mUnAddedRobotList);
        if (r11 == null) goto L21;
        return new g4((YYConstraintLayout) r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static g4 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_robot_list_window, r3, false);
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
