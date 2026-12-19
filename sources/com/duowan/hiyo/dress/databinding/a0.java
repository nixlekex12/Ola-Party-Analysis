package com.duowan.hiyo.dress.databinding;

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

/* JADX INFO: loaded from: classes2.dex */
public final class a0 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYRecyclerView d;

    @NonNull
    public final YYTextView f;

    private a0(@NonNull YYConstraintLayout r1, @NonNull YYView r2, @NonNull YYTextView r3, @NonNull YYRecyclerView r4, @NonNull YYTextView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static a0 a(@NonNull View r8) {
        int r0 = R.id.bottomDivider;
        YYView r4 = (YYView) androidx.viewbinding.b.a(r8, R.id.bottomDivider);
        if (r4 == null) goto L13;
        r0 = R.id.nextBtn;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.nextBtn);
        if (r5 == null) goto L13;
        r0 = R.id.selectRecy;
        YYRecyclerView r6 = (YYRecyclerView) androidx.viewbinding.b.a(r8, R.id.selectRecy);
        if (r6 == null) goto L13;
        r0 = R.id.titleTv;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.titleTv);
        if (r7 == null) goto L13;
        return new a0((YYConstraintLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_diy_select_panel, r3, false);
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
