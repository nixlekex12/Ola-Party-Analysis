package com.yy.hiyo.ktvtool.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Switch;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.videoeffect.widget.InheritedSeekBar;

/* JADX INFO: loaded from: classes8.dex */
public final class i implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYRecyclerView d;

    @NonNull
    public final InheritedSeekBar f;

    @NonNull
    public final RecycleImageView g;

    @NonNull
    public final YYView h;

    @NonNull
    public final YYImageView i;

    @NonNull
    public final InheritedSeekBar j;

    @NonNull
    public final YYImageView k;

    @NonNull
    public final InheritedSeekBar l;

    @NonNull
    public final YYConstraintLayout m;

    @NonNull
    public final Switch n;

    private i(@NonNull View r1, @NonNull YYView r2, @NonNull YYImageView r3, @NonNull YYRecyclerView r4, @NonNull InheritedSeekBar r5, @NonNull RecycleImageView r6, @NonNull YYView r7, @NonNull YYImageView r8, @NonNull InheritedSeekBar r9, @NonNull YYImageView r10, @NonNull InheritedSeekBar r11, @NonNull YYConstraintLayout r12, @NonNull Switch r13) {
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
    public static i a(@NonNull View r15) {
        int r0 = R.id.divide_line;
        YYView r2 = (YYView) androidx.viewbinding.b.a(r15, R.id.divide_line);
        if (r2 == null) goto L29;
        r0 = R.id.filterIv;
        YYImageView r3 = (YYImageView) androidx.viewbinding.b.a(r15, R.id.filterIv);
        if (r3 == null) goto L29;
        r0 = R.id.filterRv;
        YYRecyclerView r4 = (YYRecyclerView) androidx.viewbinding.b.a(r15, R.id.filterRv);
        if (r4 == null) goto L29;
        r0 = R.id.filterSb;
        InheritedSeekBar r5 = (InheritedSeekBar) androidx.viewbinding.b.a(r15, R.id.filterSb);
        if (r5 == null) goto L29;
        r0 = R.id.filterUnableIcon;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r15, R.id.filterUnableIcon);
        if (r6 == null) goto L29;
        r0 = R.id.filterUnableSeek;
        YYView r7 = (YYView) androidx.viewbinding.b.a(r15, R.id.filterUnableSeek);
        if (r7 == null) goto L29;
        r0 = R.id.skinIv;
        YYImageView r8 = (YYImageView) androidx.viewbinding.b.a(r15, R.id.skinIv);
        if (r8 == null) goto L29;
        r0 = R.id.skinSb;
        InheritedSeekBar r9 = (InheritedSeekBar) androidx.viewbinding.b.a(r15, R.id.skinSb);
        if (r9 == null) goto L29;
        r0 = R.id.thinIv;
        YYImageView r10 = (YYImageView) androidx.viewbinding.b.a(r15, R.id.thinIv);
        if (r10 == null) goto L29;
        r0 = R.id.thinSb;
        InheritedSeekBar r11 = (InheritedSeekBar) androidx.viewbinding.b.a(r15, R.id.thinSb);
        if (r11 == null) goto L29;
        r0 = R.id.title_layout;
        YYConstraintLayout r12 = (YYConstraintLayout) androidx.viewbinding.b.a(r15, R.id.title_layout);
        if (r12 == null) goto L29;
        r0 = R.id.toggle;
        Switch r13 = (Switch) androidx.viewbinding.b.a(r15, R.id.toggle);
        if (r13 == null) goto L29;
        return new i(r15, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    L29:
        throw new NullPointerException("Missing required view with ID: ".concat(r15.getResources().getResourceName(r0)));
    }

    @NonNull
    public static i b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_ktv_beauty_panel, r2);
        return a(r2);
    L6:
        throw new NullPointerException("parent");
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public View getRoot() {
        return this.a;
    }
}
