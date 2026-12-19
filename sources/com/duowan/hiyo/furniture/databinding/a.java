package com.duowan.hiyo.furniture.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYEditText b;

    @NonNull
    public final YYLinearLayout c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYView i;

    @NonNull
    public final YYView j;

    @NonNull
    public final View k;

    private a(@NonNull YYConstraintLayout r1, @NonNull YYEditText r2, @NonNull YYLinearLayout r3, @NonNull YYTextView r4, @NonNull YYTextView r5, @NonNull YYTextView r6, @NonNull YYTextView r7, @NonNull YYView r8, @NonNull YYView r9, @NonNull View r10) {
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
    }

    @NonNull
    public static a a(@NonNull View r13) {
        int r0 = R.id.et_buy_num;
        YYEditText r4 = (YYEditText) androidx.viewbinding.b.a(r13, R.id.et_buy_num);
        if (r4 == null) goto L23;
        r0 = R.id.ll_crystal;
        YYLinearLayout r5 = (YYLinearLayout) androidx.viewbinding.b.a(r13, R.id.ll_crystal);
        if (r5 == null) goto L23;
        r0 = R.id.tv_button;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.tv_button);
        if (r6 == null) goto L23;
        r0 = R.id.tv_crystal;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.tv_crystal);
        if (r7 == null) goto L23;
        r0 = R.id.tv_tips;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.tv_tips);
        if (r8 == null) goto L23;
        r0 = R.id.tv_title;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.tv_title);
        if (r9 == null) goto L23;
        r0 = R.id.view_add;
        YYView r10 = (YYView) androidx.viewbinding.b.a(r13, R.id.view_add);
        if (r10 == null) goto L23;
        r0 = R.id.view_reduce;
        YYView r11 = (YYView) androidx.viewbinding.b.a(r13, R.id.view_reduce);
        if (r11 == null) goto L23;
        r0 = R.id.view_ticket_bg;
        View r12 = androidx.viewbinding.b.a(r13, R.id.view_ticket_bg);
        if (r12 == null) goto L23;
        return new a((YYConstraintLayout) r13, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    L23:
        throw new NullPointerException("Missing required view with ID: ".concat(r13.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static a d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.dialog_buy_furniture_ticket, r3, false);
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
