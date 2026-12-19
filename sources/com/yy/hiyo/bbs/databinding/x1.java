package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.bbs.bussiness.tag.topicsquare.widget.TagLinkEntryButton;

/* JADX INFO: loaded from: classes6.dex */
public final class x1 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final TagLinkEntryButton c;

    @NonNull
    public final SmartRefreshLayout d;

    @NonNull
    public final CommonStatusLayout f;

    @NonNull
    public final YYRecyclerView g;

    @NonNull
    public final YYView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYView j;

    private x1(@NonNull YYConstraintLayout r1, @NonNull YYImageView r2, @NonNull TagLinkEntryButton r3, @NonNull SmartRefreshLayout r4, @NonNull CommonStatusLayout r5, @NonNull YYRecyclerView r6, @NonNull YYView r7, @NonNull YYTextView r8, @NonNull YYView r9) {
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
    public static x1 a(@NonNull View r12) {
        int r0 = R.id.ivLeftBack;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r12, R.id.ivLeftBack);
        if (r4 == null) goto L21;
        r0 = R.id.linkChannelBtn;
        TagLinkEntryButton r5 = (TagLinkEntryButton) androidx.viewbinding.b.a(r12, R.id.linkChannelBtn);
        if (r5 == null) goto L21;
        r0 = R.id.lyRefresh;
        SmartRefreshLayout r6 = (SmartRefreshLayout) androidx.viewbinding.b.a(r12, R.id.lyRefresh);
        if (r6 == null) goto L21;
        r0 = R.id.lyStatus;
        CommonStatusLayout r7 = (CommonStatusLayout) androidx.viewbinding.b.a(r12, R.id.lyStatus);
        if (r7 == null) goto L21;
        r0 = R.id.rvChannelList;
        YYRecyclerView r8 = (YYRecyclerView) androidx.viewbinding.b.a(r12, R.id.rvChannelList);
        if (r8 == null) goto L21;
        r0 = R.id.topDivider;
        YYView r9 = (YYView) androidx.viewbinding.b.a(r12, R.id.topDivider);
        if (r9 == null) goto L21;
        r0 = R.id.tvLeftTitle;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tvLeftTitle);
        if (r10 == null) goto L21;
        r0 = R.id.viewTitleBarBg;
        YYView r11 = (YYView) androidx.viewbinding.b.a(r12, R.id.viewTitleBarBg);
        if (r11 == null) goto L21;
        return new x1((YYConstraintLayout) r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static x1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_tag_channels_window, r3, false);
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
