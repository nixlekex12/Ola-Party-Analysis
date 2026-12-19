package com.yy.hiyo.pk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.ui.widget.StarBarView;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class f implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYLinearLayout b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final StarBarView f;

    @NonNull
    public final YYConstraintLayout g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final RecycleImageView i;

    @NonNull
    public final YYTextView j;

    private f(@NonNull View r1, @NonNull YYLinearLayout r2, @NonNull YYTextView r3, @NonNull RecycleImageView r4, @NonNull StarBarView r5, @NonNull YYConstraintLayout r6, @NonNull YYTextView r7, @NonNull RecycleImageView r8, @NonNull YYTextView r9) {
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
    public static f a(@NonNull View r12) {
        int r0 = R.id.container;
        YYLinearLayout r4 = (YYLinearLayout) androidx.viewbinding.b.a(r12, R.id.container);
        if (r4 == null) goto L21;
        r0 = R.id.contentTv;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.contentTv);
        if (r5 == null) goto L21;
        r0 = R.id.leftImg;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r12, R.id.leftImg);
        if (r6 == null) goto L21;
        r0 = R.id.starBar;
        StarBarView r7 = (StarBarView) androidx.viewbinding.b.a(r12, R.id.starBar);
        if (r7 == null) goto L21;
        r0 = R.id.starContainer;
        YYConstraintLayout r8 = (YYConstraintLayout) androidx.viewbinding.b.a(r12, R.id.starContainer);
        if (r8 == null) goto L21;
        r0 = R.id.starContentTv;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.starContentTv);
        if (r9 == null) goto L21;
        r0 = R.id.starImg;
        RecycleImageView r10 = (RecycleImageView) androidx.viewbinding.b.a(r12, R.id.starImg);
        if (r10 == null) goto L21;
        r0 = R.id.starTv;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.starTv);
        if (r11 == null) goto L21;
        return new f(r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static f b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_pk_act_view, r2);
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
