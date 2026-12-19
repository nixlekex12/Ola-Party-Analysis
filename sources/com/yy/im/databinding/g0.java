package com.yy.im.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes9.dex */
public final class g0 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYConstraintLayout c;

    @NonNull
    public final YYRecyclerView d;

    @NonNull
    public final YYTextView f;

    private g0(@NonNull YYConstraintLayout r1, @NonNull YYTextView r2, @NonNull YYConstraintLayout r3, @NonNull YYRecyclerView r4, @NonNull YYTextView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static g0 a(@NonNull View r8) {
        int r0 = R.id.freshBtn;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.freshBtn);
        if (r4 == null) goto L13;
        r0 = R.id.inputInnerPanel;
        YYConstraintLayout r5 = (YYConstraintLayout) androidx.viewbinding.b.a(r8, R.id.inputInnerPanel);
        if (r5 == null) goto L13;
        r0 = R.id.itemList;
        YYRecyclerView r6 = (YYRecyclerView) androidx.viewbinding.b.a(r8, R.id.itemList);
        if (r6 == null) goto L13;
        r0 = R.id.title;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.title);
        if (r7 == null) goto L13;
        return new g0((YYConstraintLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static g0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_match_mask_input_panel, r3, false);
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
