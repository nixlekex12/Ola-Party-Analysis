package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;

/* JADX INFO: loaded from: classes7.dex */
public final class k4 implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final YYFrameLayout c;

    @NonNull
    public final YYEditText d;

    @NonNull
    public final RecycleImageView f;

    @NonNull
    public final YYRecyclerView g;

    @NonNull
    public final CommonStatusLayout h;

    @NonNull
    public final YYRelativeLayout i;

    private k4(@NonNull YYLinearLayout r1, @NonNull RecycleImageView r2, @NonNull YYFrameLayout r3, @NonNull YYEditText r4, @NonNull RecycleImageView r5, @NonNull YYRecyclerView r6, @NonNull CommonStatusLayout r7, @NonNull YYRelativeLayout r8) {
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
    public static k4 a(@NonNull View r11) {
        int r0 = R.id.back_iv;
        RecycleImageView r4 = (RecycleImageView) androidx.viewbinding.b.a(r11, R.id.back_iv);
        if (r4 == null) goto L19;
        r0 = R.id.clear_layout;
        YYFrameLayout r5 = (YYFrameLayout) androidx.viewbinding.b.a(r11, R.id.clear_layout);
        if (r5 == null) goto L19;
        r0 = R.id.et_input;
        YYEditText r6 = (YYEditText) androidx.viewbinding.b.a(r11, R.id.et_input);
        if (r6 == null) goto L19;
        r0 = R.id.iv_clear;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r11, R.id.iv_clear);
        if (r7 == null) goto L19;
        r0 = R.id.rv_list;
        YYRecyclerView r8 = (YYRecyclerView) androidx.viewbinding.b.a(r11, R.id.rv_list);
        if (r8 == null) goto L19;
        r0 = R.id.status_layout;
        CommonStatusLayout r9 = (CommonStatusLayout) androidx.viewbinding.b.a(r11, R.id.status_layout);
        if (r9 == null) goto L19;
        r0 = R.id.top_bar;
        YYRelativeLayout r10 = (YYRelativeLayout) androidx.viewbinding.b.a(r11, R.id.top_bar);
        if (r10 == null) goto L19;
        return new k4((YYLinearLayout) r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static k4 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_search_music_page_channel, r3, false);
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
