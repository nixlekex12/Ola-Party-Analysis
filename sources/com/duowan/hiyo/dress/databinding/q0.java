package com.duowan.hiyo.dress.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes2.dex */
public final class q0 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYRecyclerView d;

    @NonNull
    public final CommonStatusLayout f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYView h;

    private q0(@NonNull YYConstraintLayout r1, @NonNull YYImageView r2, @NonNull YYImageView r3, @NonNull YYRecyclerView r4, @NonNull CommonStatusLayout r5, @NonNull YYTextView r6, @NonNull YYView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static q0 a(@NonNull View r10) {
        int r0 = R.id.iconBack;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r10, R.id.iconBack);
        if (r4 == null) goto L17;
        r0 = R.id.iconHistory;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r10, R.id.iconHistory);
        if (r5 == null) goto L17;
        r0 = R.id.recyclerView;
        YYRecyclerView r6 = (YYRecyclerView) androidx.viewbinding.b.a(r10, R.id.recyclerView);
        if (r6 == null) goto L17;
        r0 = R.id.statusLayout;
        CommonStatusLayout r7 = (CommonStatusLayout) androidx.viewbinding.b.a(r10, R.id.statusLayout);
        if (r7 == null) goto L17;
        r0 = R.id.title;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.title);
        if (r8 == null) goto L17;
        r0 = R.id.topBar;
        YYView r9 = (YYView) androidx.viewbinding.b.a(r10, R.id.topBar);
        if (r9 == null) goto L17;
        return new q0((YYConstraintLayout) r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static q0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_dress_coupon_window, r3, false);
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
