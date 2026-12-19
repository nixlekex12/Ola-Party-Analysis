package com.yy.hiyo.channel.module.recommend.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.module.recommend.base.widget.MaxHeightScrollView;
import com.yy.hiyo.channel.module.recommend.v2.widget.NationFilterView;

/* JADX INFO: loaded from: classes7.dex */
public final class w implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final YYFrameLayout c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYLinearLayout f;

    @NonNull
    public final SmartRefreshLayout g;

    @NonNull
    public final CommonStatusLayout h;

    @NonNull
    public final ViewStub i;

    @NonNull
    public final YYRecyclerView j;

    @NonNull
    public final MaxHeightScrollView k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final NationFilterView m;

    private w(@NonNull YYConstraintLayout r1, @NonNull RecycleImageView r2, @NonNull YYFrameLayout r3, @NonNull YYImageView r4, @NonNull YYLinearLayout r5, @NonNull SmartRefreshLayout r6, @NonNull CommonStatusLayout r7, @NonNull ViewStub r8, @NonNull YYRecyclerView r9, @NonNull MaxHeightScrollView r10, @NonNull YYTextView r11, @NonNull NationFilterView r12) {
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
    }

    @NonNull
    public static w a(@NonNull View r15) {
        int r0 = R.id.btn_create;
        RecycleImageView r4 = (RecycleImageView) androidx.viewbinding.b.a(r15, R.id.btn_create);
        if (r4 == null) goto L27;
        r0 = R.id.flTopContainer;
        YYFrameLayout r5 = (YYFrameLayout) androidx.viewbinding.b.a(r15, R.id.flTopContainer);
        if (r5 == null) goto L27;
        r0 = R.id.iv_left_back;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r15, R.id.iv_left_back);
        if (r6 == null) goto L27;
        r0 = R.id.llTitleBar;
        YYLinearLayout r7 = (YYLinearLayout) androidx.viewbinding.b.a(r15, R.id.llTitleBar);
        if (r7 == null) goto L27;
        r0 = R.id.lyRefresh;
        SmartRefreshLayout r8 = (SmartRefreshLayout) androidx.viewbinding.b.a(r15, R.id.lyRefresh);
        if (r8 == null) goto L27;
        r0 = R.id.lyStatus;
        CommonStatusLayout r9 = (CommonStatusLayout) androidx.viewbinding.b.a(r15, R.id.lyStatus);
        if (r9 == null) goto L27;
        r0 = R.id.room_more_tag_tip_viewstub;
        ViewStub r10 = (ViewStub) androidx.viewbinding.b.a(r15, R.id.room_more_tag_tip_viewstub);
        if (r10 == null) goto L27;
        r0 = R.id.rvList;
        YYRecyclerView r11 = (YYRecyclerView) androidx.viewbinding.b.a(r15, R.id.rvList);
        if (r11 == null) goto L27;
        r0 = R.id.svNationFilterBox;
        MaxHeightScrollView r12 = (MaxHeightScrollView) androidx.viewbinding.b.a(r15, R.id.svNationFilterBox);
        if (r12 == null) goto L27;
        r0 = R.id.tv_left_title;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.tv_left_title);
        if (r13 == null) goto L27;
        r0 = R.id.viewNationFilter;
        NationFilterView r14 = (NationFilterView) androidx.viewbinding.b.a(r15, R.id.viewNationFilter);
        if (r14 == null) goto L27;
        return new w((YYConstraintLayout) r15, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14);
    L27:
        throw new NullPointerException("Missing required view with ID: ".concat(r15.getResources().getResourceName(r0)));
    }

    @NonNull
    public static w c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.channel_list_more_window, r3, false);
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
