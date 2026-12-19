package com.yy.hiyo.relation.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes9.dex */
public final class e implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYRecyclerView c;

    @NonNull
    public final CommonStatusLayout d;

    @NonNull
    public final SimpleTitleBar f;

    private e(@NonNull YYConstraintLayout r1, @NonNull YYTextView r2, @NonNull YYRecyclerView r3, @NonNull CommonStatusLayout r4, @NonNull SimpleTitleBar r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static e a(@NonNull View r8) {
        int r0 = R.id.mCountTv;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.mCountTv);
        if (r4 == null) goto L13;
        r0 = R.id.mRecyclerView;
        YYRecyclerView r5 = (YYRecyclerView) androidx.viewbinding.b.a(r8, R.id.mRecyclerView);
        if (r5 == null) goto L13;
        r0 = R.id.statusLayout;
        CommonStatusLayout r6 = (CommonStatusLayout) androidx.viewbinding.b.a(r8, R.id.statusLayout);
        if (r6 == null) goto L13;
        r0 = R.id.titleBar;
        SimpleTitleBar r7 = (SimpleTitleBar) androidx.viewbinding.b.a(r8, R.id.titleBar);
        if (r7 == null) goto L13;
        return new e((YYConstraintLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static e c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.im_layout_new_add_friend_detail_page, r3, false);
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
