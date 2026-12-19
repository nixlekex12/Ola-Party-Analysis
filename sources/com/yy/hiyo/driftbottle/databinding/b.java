package com.yy.hiyo.driftbottle.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    private b(@NonNull YYConstraintLayout r1, @NonNull YYTextView r2, @NonNull YYTextView r3, @NonNull YYTextView r4, @NonNull YYTextView r5, @NonNull YYTextView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static b a(@NonNull View r9) {
        int r0 = R.id.drift_bottle_filter_all;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.drift_bottle_filter_all);
        if (r4 == null) goto L15;
        r0 = R.id.drift_bottle_filter_btn;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.drift_bottle_filter_btn);
        if (r5 == null) goto L15;
        r0 = R.id.drift_bottle_filter_man;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.drift_bottle_filter_man);
        if (r6 == null) goto L15;
        r0 = R.id.drift_bottle_filter_name;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.drift_bottle_filter_name);
        if (r7 == null) goto L15;
        r0 = R.id.drift_bottle_filter_woman;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.drift_bottle_filter_woman);
        if (r8 == null) goto L15;
        return new b((YYConstraintLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static b c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static b d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_drift_bottle_filter_dialog, r3, false);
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
