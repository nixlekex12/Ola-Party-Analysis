package com.yy.hiyo.matchlist.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.YYPlaceHolderView;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYPlaceHolderView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final YYPlaceHolderView f;

    @NonNull
    public final YYView g;

    @NonNull
    public final YYPlaceHolderView h;

    private a(@NonNull YYConstraintLayout r1, @NonNull YYPlaceHolderView r2, @NonNull YYTextView r3, @NonNull RecycleImageView r4, @NonNull YYPlaceHolderView r5, @NonNull YYView r6, @NonNull YYPlaceHolderView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static a a(@NonNull View r10) {
        int r0 = R.id.allCityViewHolder;
        YYPlaceHolderView r4 = (YYPlaceHolderView) androidx.viewbinding.b.a(r10, R.id.allCityViewHolder);
        if (r4 == null) goto L17;
        r0 = R.id.areaTitle;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.areaTitle);
        if (r5 == null) goto L17;
        r0 = R.id.backIv;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r10, R.id.backIv);
        if (r6 == null) goto L17;
        r0 = R.id.curCityViewHolder;
        YYPlaceHolderView r7 = (YYPlaceHolderView) androidx.viewbinding.b.a(r10, R.id.curCityViewHolder);
        if (r7 == null) goto L17;
        r0 = R.id.divider;
        YYView r8 = (YYView) androidx.viewbinding.b.a(r10, R.id.divider);
        if (r8 == null) goto L17;
        r0 = R.id.popCityViewHolder;
        YYPlaceHolderView r9 = (YYPlaceHolderView) androidx.viewbinding.b.a(r10, R.id.popCityViewHolder);
        if (r9 == null) goto L17;
        return new a((YYConstraintLayout) r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_filter_area_window, r3, false);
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
