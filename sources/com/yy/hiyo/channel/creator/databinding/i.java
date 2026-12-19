package com.yy.hiyo.channel.creator.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class i implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final RecycleImageView f;

    @NonNull
    public final RecycleImageView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    private i(@NonNull YYConstraintLayout r1, @NonNull YYTextView r2, @NonNull RecycleImageView r3, @NonNull RecycleImageView r4, @NonNull RecycleImageView r5, @NonNull RecycleImageView r6, @NonNull YYTextView r7, @NonNull YYTextView r8, @NonNull YYTextView r9) {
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
    public static i a(@NonNull View r12) {
        int r0 = R.id.confirmBtn;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.confirmBtn);
        if (r4 == null) goto L21;
        r0 = R.id.itemBgOne;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r12, R.id.itemBgOne);
        if (r5 == null) goto L21;
        r0 = R.id.itemBgTwo;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r12, R.id.itemBgTwo);
        if (r6 == null) goto L21;
        r0 = R.id.itemIvOne;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r12, R.id.itemIvOne);
        if (r7 == null) goto L21;
        r0 = R.id.itemIvTwo;
        RecycleImageView r8 = (RecycleImageView) androidx.viewbinding.b.a(r12, R.id.itemIvTwo);
        if (r8 == null) goto L21;
        r0 = R.id.tenTv;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tenTv);
        if (r9 == null) goto L21;
        r0 = R.id.title;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.title);
        if (r10 == null) goto L21;
        r0 = R.id.twelveTv;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.twelveTv);
        if (r11 == null) goto L21;
        return new i((YYConstraintLayout) r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static i c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_celebrate_select_seat_panel, r3, false);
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
