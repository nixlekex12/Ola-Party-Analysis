package com.yy.report.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.MaxHeightScrollView;

/* JADX INFO: loaded from: classes10.dex */
public final class a implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final MaxHeightScrollView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    private a(@NonNull YYConstraintLayout r1, @NonNull YYTextView r2, @NonNull MaxHeightScrollView r3, @NonNull YYTextView r4, @NonNull YYTextView r5, @NonNull YYTextView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static a a(@NonNull View r9) {
        int r0 = R.id.okBtn;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.okBtn);
        if (r4 == null) goto L15;
        r0 = R.id.ruleLayout;
        MaxHeightScrollView r5 = (MaxHeightScrollView) androidx.viewbinding.b.a(r9, R.id.ruleLayout);
        if (r5 == null) goto L15;
        r0 = R.id.rulesTv;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.rulesTv);
        if (r6 == null) goto L15;
        r0 = R.id.subTitleTv;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.subTitleTv);
        if (r7 == null) goto L15;
        r0 = R.id.titleTv;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.titleTv);
        if (r8 == null) goto L15;
        return new a((YYConstraintLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.dialog_ban_rule, r3, false);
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
