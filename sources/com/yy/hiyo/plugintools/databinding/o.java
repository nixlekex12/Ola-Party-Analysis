package com.yy.hiyo.plugintools.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes9.dex */
public final class o implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYView d;

    @NonNull
    public final YYRecyclerView f;

    @NonNull
    public final YYTextView g;

    private o(@NonNull YYConstraintLayout r1, @NonNull YYView r2, @NonNull YYTextView r3, @NonNull YYView r4, @NonNull YYRecyclerView r5, @NonNull YYTextView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static o a(@NonNull View r9) {
        int r0 = R.id.bgBottom;
        YYView r4 = (YYView) androidx.viewbinding.b.a(r9, R.id.bgBottom);
        if (r4 == null) goto L15;
        r0 = R.id.bottom_tv;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.bottom_tv);
        if (r5 == null) goto L15;
        r0 = R.id.divideLine;
        YYView r6 = (YYView) androidx.viewbinding.b.a(r9, R.id.divideLine);
        if (r6 == null) goto L15;
        r0 = R.id.recy;
        YYRecyclerView r7 = (YYRecyclerView) androidx.viewbinding.b.a(r9, R.id.recy);
        if (r7 == null) goto L15;
        r0 = R.id.titleTv;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.titleTv);
        if (r8 == null) goto L15;
        return new o((YYConstraintLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static o c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_throw_thunder_intro_panel, r3, false);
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
