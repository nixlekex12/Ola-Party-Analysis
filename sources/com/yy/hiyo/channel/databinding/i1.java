package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes7.dex */
public final class i1 implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final YYRecyclerView d;

    @NonNull
    public final YYLinearLayout f;

    @NonNull
    public final YYView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final RecycleImageView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYLinearLayout k;

    @NonNull
    public final CommonStatusLayout l;

    @NonNull
    public final YYLinearLayout m;

    @NonNull
    public final YYTextView n;

    @NonNull
    public final YYTextView o;

    private i1(@NonNull YYLinearLayout r1, @NonNull YYTextView r2, @NonNull RecycleImageView r3, @NonNull YYRecyclerView r4, @NonNull YYLinearLayout r5, @NonNull YYView r6, @NonNull YYTextView r7, @NonNull RecycleImageView r8, @NonNull YYTextView r9, @NonNull YYLinearLayout r10, @NonNull CommonStatusLayout r11, @NonNull YYLinearLayout r12, @NonNull YYTextView r13, @NonNull YYTextView r14) {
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
        this.o = r14;
    }

    @NonNull
    public static i1 a(@NonNull View r18) {
        int r1 = R.id.add_tv;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.add_tv);
        if (r5 == null) goto L29;
        r1 = R.id.back_iv;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r18, R.id.back_iv);
        if (r6 == null) goto L29;
        r1 = R.id.music_list;
        YYRecyclerView r7 = (YYRecyclerView) androidx.viewbinding.b.a(r18, R.id.music_list);
        if (r7 == null) goto L29;
        YYLinearLayout r8 = (YYLinearLayout) r18;
        r1 = R.id.search_divider;
        YYView r9 = (YYView) androidx.viewbinding.b.a(r18, R.id.search_divider);
        if (r9 == null) goto L29;
        r1 = R.id.search_tv;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.search_tv);
        if (r10 == null) goto L29;
        r1 = R.id.select_all_iv;
        RecycleImageView r11 = (RecycleImageView) androidx.viewbinding.b.a(r18, R.id.select_all_iv);
        if (r11 == null) goto L29;
        r1 = R.id.select_all_tv;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.select_all_tv);
        if (r12 == null) goto L29;
        r1 = R.id.select_layout;
        YYLinearLayout r13 = (YYLinearLayout) androidx.viewbinding.b.a(r18, R.id.select_layout);
        if (r13 == null) goto L29;
        r1 = R.id.status_layout;
        CommonStatusLayout r14 = (CommonStatusLayout) androidx.viewbinding.b.a(r18, R.id.status_layout);
        if (r14 == null) goto L29;
        r1 = R.id.title_bar;
        YYLinearLayout r15 = (YYLinearLayout) androidx.viewbinding.b.a(r18, R.id.title_bar);
        if (r15 == null) goto L29;
        r1 = R.id.title_tv;
        YYTextView r16 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.title_tv);
        if (r16 == null) goto L29;
        r1 = R.id.tv_rescan;
        YYTextView r17 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.tv_rescan);
        if (r17 == null) goto L29;
        return new i1(r8, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17);
    L29:
        throw new NullPointerException("Missing required view with ID: ".concat(r18.getResources().getResourceName(r1)));
    }

    @NonNull
    public static i1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_add_music_page_channel, r3, false);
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
