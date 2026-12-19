package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYToolBar;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes7.dex */
public final class i2 implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final YYToolBar b;

    @NonNull
    public final YYRecyclerView c;

    @NonNull
    public final CommonStatusLayout d;

    @NonNull
    public final YYView f;

    @NonNull
    public final YYEditText g;

    @NonNull
    public final YYImageView h;

    @NonNull
    public final YYRelativeLayout i;

    private i2(@NonNull YYLinearLayout r1, @NonNull YYToolBar r2, @NonNull YYRecyclerView r3, @NonNull CommonStatusLayout r4, @NonNull YYView r5, @NonNull YYEditText r6, @NonNull YYImageView r7, @NonNull YYRelativeLayout r8) {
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
    public static i2 a(@NonNull View r11) {
        int r0 = R.id.channel_search_toolBar;
        YYToolBar r4 = (YYToolBar) androidx.viewbinding.b.a(r11, R.id.channel_search_toolBar);
        if (r4 == null) goto L19;
        r0 = R.id.channel_select_data;
        YYRecyclerView r5 = (YYRecyclerView) androidx.viewbinding.b.a(r11, R.id.channel_select_data);
        if (r5 == null) goto L19;
        r0 = R.id.channel_select_statusLayout;
        CommonStatusLayout r6 = (CommonStatusLayout) androidx.viewbinding.b.a(r11, R.id.channel_select_statusLayout);
        if (r6 == null) goto L19;
        r0 = R.id.divider;
        YYView r7 = (YYView) androidx.viewbinding.b.a(r11, R.id.divider);
        if (r7 == null) goto L19;
        r0 = R.id.et_input;
        YYEditText r8 = (YYEditText) androidx.viewbinding.b.a(r11, R.id.et_input);
        if (r8 == null) goto L19;
        r0 = R.id.iv_clear;
        YYImageView r9 = (YYImageView) androidx.viewbinding.b.a(r11, R.id.iv_clear);
        if (r9 == null) goto L19;
        r0 = R.id.rl_search;
        YYRelativeLayout r10 = (YYRelativeLayout) androidx.viewbinding.b.a(r11, R.id.rl_search);
        if (r10 == null) goto L19;
        return new i2((YYLinearLayout) r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static i2 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_channel_search, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYLinearLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
