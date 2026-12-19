package com.duowan.hiyo.dress.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes2.dex */
public final class c1 implements androidx.viewbinding.a {

    @NonNull
    private final YYRelativeLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYView c;

    @NonNull
    public final YYView d;

    private c1(@NonNull YYRelativeLayout r1, @NonNull YYTextView r2, @NonNull YYView r3, @NonNull YYView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static c1 a(@NonNull View r4) {
        int r0 = R.id.tvTabName;
        YYTextView r1 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.tvTabName);
        if (r1 == null) goto L11;
        r0 = R.id.vRedPoint;
        YYView r2 = (YYView) androidx.viewbinding.b.a(r4, R.id.vRedPoint);
        if (r2 == null) goto L11;
        r0 = R.id.vTabUnderLine;
        YYView r3 = (YYView) androidx.viewbinding.b.a(r4, R.id.vTabUnderLine);
        if (r3 == null) goto L11;
        return new c1((YYRelativeLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static c1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_dress_mall_second_tab_item_view, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYRelativeLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
