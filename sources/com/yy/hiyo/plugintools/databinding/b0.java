package com.yy.hiyo.plugintools.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes9.dex */
public final class b0 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYEditText h;

    @NonNull
    public final YYView i;

    @NonNull
    public final YYRecyclerView j;

    private b0(@NonNull YYConstraintLayout r1, @NonNull YYImageView r2, @NonNull YYView r3, @NonNull YYTextView r4, @NonNull YYImageView r5, @NonNull YYTextView r6, @NonNull YYEditText r7, @NonNull YYView r8, @NonNull YYRecyclerView r9) {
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
    public static b0 a(@NonNull View r12) {
        int r0 = R.id.searchBackIv;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r12, R.id.searchBackIv);
        if (r4 == null) goto L21;
        r0 = R.id.searchBgBottom;
        YYView r5 = (YYView) androidx.viewbinding.b.a(r12, R.id.searchBgBottom);
        if (r5 == null) goto L21;
        r0 = R.id.searchBottomTv;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.searchBottomTv);
        if (r6 == null) goto L21;
        r0 = R.id.searchClearIv;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r12, R.id.searchClearIv);
        if (r7 == null) goto L21;
        r0 = R.id.searchEmptyTv;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.searchEmptyTv);
        if (r8 == null) goto L21;
        r0 = R.id.searchInputEt;
        YYEditText r9 = (YYEditText) androidx.viewbinding.b.a(r12, R.id.searchInputEt);
        if (r9 == null) goto L21;
        r0 = R.id.searchLineV;
        YYView r10 = (YYView) androidx.viewbinding.b.a(r12, R.id.searchLineV);
        if (r10 == null) goto L21;
        r0 = R.id.searchResultLv;
        YYRecyclerView r11 = (YYRecyclerView) androidx.viewbinding.b.a(r12, R.id.searchResultLv);
        if (r11 == null) goto L21;
        return new b0((YYConstraintLayout) r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static b0 c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static b0 d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_vote_search_dialog, r3, false);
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
