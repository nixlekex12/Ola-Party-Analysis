package com.duowan.hiyo.dress.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes2.dex */
public final class i implements androidx.viewbinding.a {

    @NonNull
    private final ConstraintLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYRecyclerView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    private i(@NonNull ConstraintLayout r1, @NonNull YYTextView r2, @NonNull YYTextView r3, @NonNull YYRecyclerView r4, @NonNull YYTextView r5, @NonNull YYTextView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static i a(@NonNull View r9) {
        int r0 = R.id.cancelBtn;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.cancelBtn);
        if (r4 == null) goto L15;
        r0 = R.id.continueBtn;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.continueBtn);
        if (r5 == null) goto L15;
        r0 = R.id.recyclerView;
        YYRecyclerView r6 = (YYRecyclerView) androidx.viewbinding.b.a(r9, R.id.recyclerView);
        if (r6 == null) goto L15;
        r0 = R.id.tips;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tips);
        if (r7 == null) goto L15;
        r0 = R.id.title;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.title);
        if (r8 == null) goto L15;
        return new i((ConstraintLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static i c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.dress_buy_fail_dialog, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public ConstraintLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
