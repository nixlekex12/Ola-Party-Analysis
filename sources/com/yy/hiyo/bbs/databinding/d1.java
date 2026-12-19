package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.bbs.widget.ticker.RollingTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class d1 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final RollingTextView b;

    @NonNull
    public final YYFrameLayout c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYRecyclerView f;

    @NonNull
    public final YYTextView g;

    private d1(@NonNull YYConstraintLayout r1, @NonNull RollingTextView r2, @NonNull YYFrameLayout r3, @NonNull YYTextView r4, @NonNull YYRecyclerView r5, @NonNull YYTextView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static d1 a(@NonNull View r9) {
        int r0 = R.id.mNumber;
        RollingTextView r4 = (RollingTextView) androidx.viewbinding.b.a(r9, R.id.mNumber);
        if (r4 == null) goto L15;
        r0 = R.id.mNumberLayout;
        YYFrameLayout r5 = (YYFrameLayout) androidx.viewbinding.b.a(r9, R.id.mNumberLayout);
        if (r5 == null) goto L15;
        r0 = R.id.mSeeMore;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.mSeeMore);
        if (r6 == null) goto L15;
        r0 = R.id.rvUserList;
        YYRecyclerView r7 = (YYRecyclerView) androidx.viewbinding.b.a(r9, R.id.rvUserList);
        if (r7 == null) goto L15;
        r0 = R.id.tvLocationTips;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tvLocationTips);
        if (r8 == null) goto L15;
        return new d1((YYConstraintLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static d1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_location_post_user, r3, false);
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
