package com.yy.hiyo.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes9.dex */
public final class h implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYRecyclerView c;

    @NonNull
    public final YYRecyclerView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    private h(@NonNull YYLinearLayout r1, @NonNull YYImageView r2, @NonNull YYRecyclerView r3, @NonNull YYRecyclerView r4, @NonNull YYTextView r5, @NonNull YYTextView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static h a(@NonNull View r9) {
        int r0 = R.id.imBack;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r9, R.id.imBack);
        if (r4 == null) goto L15;
        r0 = R.id.rvSelected;
        YYRecyclerView r5 = (YYRecyclerView) androidx.viewbinding.b.a(r9, R.id.rvSelected);
        if (r5 == null) goto L15;
        r0 = R.id.rvUnSelect;
        YYRecyclerView r6 = (YYRecyclerView) androidx.viewbinding.b.a(r9, R.id.rvUnSelect);
        if (r6 == null) goto L15;
        r0 = R.id.tvOk;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tvOk);
        if (r7 == null) goto L15;
        r0 = R.id.tvSelect;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tvSelect);
        if (r8 == null) goto L15;
        return new h((YYLinearLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static h c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_personal_label, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYLinearLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
