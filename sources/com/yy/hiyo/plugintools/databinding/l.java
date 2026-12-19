package com.yy.hiyo.plugintools.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes9.dex */
public final class l implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYImageView h;

    @NonNull
    public final YYImageView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final YYTextView l;

    private l(@NonNull YYConstraintLayout r1, @NonNull YYImageView r2, @NonNull YYImageView r3, @NonNull YYTextView r4, @NonNull YYImageView r5, @NonNull YYTextView r6, @NonNull YYImageView r7, @NonNull YYImageView r8, @NonNull YYTextView r9, @NonNull YYTextView r10, @NonNull YYTextView r11) {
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
    }

    @NonNull
    public static l a(@NonNull View r14) {
        int r0 = R.id.audioPKFlag;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r14, R.id.audioPKFlag);
        if (r4 == null) goto L25;
        r0 = R.id.audioPkBg;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r14, R.id.audioPkBg);
        if (r5 == null) goto L25;
        r0 = R.id.audioPkDecsTv;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.audioPkDecsTv);
        if (r6 == null) goto L25;
        r0 = R.id.audioPkSelected;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r14, R.id.audioPkSelected);
        if (r7 == null) goto L25;
        r0 = R.id.audioPkTittleTv;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.audioPkTittleTv);
        if (r8 == null) goto L25;
        r0 = R.id.innerPKFlag;
        YYImageView r9 = (YYImageView) androidx.viewbinding.b.a(r14, R.id.innerPKFlag);
        if (r9 == null) goto L25;
        r0 = R.id.innerPkBg;
        YYImageView r10 = (YYImageView) androidx.viewbinding.b.a(r14, R.id.innerPkBg);
        if (r10 == null) goto L25;
        r0 = R.id.innerPkDecsTv;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.innerPkDecsTv);
        if (r11 == null) goto L25;
        r0 = R.id.innerPkTittleTv;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.innerPkTittleTv);
        if (r12 == null) goto L25;
        r0 = R.id.tvTittle;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.tvTittle);
        if (r13 == null) goto L25;
        return new l((YYConstraintLayout) r14, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    L25:
        throw new NullPointerException("Missing required view with ID: ".concat(r14.getResources().getResourceName(r0)));
    }

    @NonNull
    public static l c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_pk_type_select_view, r3, false);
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
