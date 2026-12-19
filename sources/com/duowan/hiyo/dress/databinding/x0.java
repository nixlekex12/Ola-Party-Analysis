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

/* JADX INFO: loaded from: classes2.dex */
public final class x0 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYConstraintLayout b;

    @NonNull
    public final YYRecyclerView c;

    @NonNull
    public final YYTextView d;

    private x0(@NonNull YYConstraintLayout r1, @NonNull YYConstraintLayout r2, @NonNull YYRecyclerView r3, @NonNull YYTextView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static x0 a(@NonNull View r4) {
        int r0 = R.id.el_friends_empty;
        YYConstraintLayout r1 = (YYConstraintLayout) androidx.viewbinding.b.a(r4, R.id.el_friends_empty);
        if (r1 == null) goto L11;
        r0 = R.id.rv_friends_list;
        YYRecyclerView r2 = (YYRecyclerView) androidx.viewbinding.b.a(r4, R.id.rv_friends_list);
        if (r2 == null) goto L11;
        r0 = R.id.tv_top_title;
        YYTextView r3 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.tv_top_title);
        if (r3 == null) goto L11;
        return new x0((YYConstraintLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static x0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_dress_mall_friends_list, r3, false);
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
