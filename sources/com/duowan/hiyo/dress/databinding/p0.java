package com.duowan.hiyo.dress.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;

/* JADX INFO: loaded from: classes2.dex */
public final class p0 implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final YYImageView b;

    private p0(@NonNull YYLinearLayout r1, @NonNull YYImageView r2) {
        this.a = r1;
        this.b = r2;
    }

    @NonNull
    public static p0 a(@NonNull View r2) {
        YYImageView r1 = (YYImageView) androidx.viewbinding.b.a(r2, R.id.selectIcon);
        if (r1 == null) goto L7;
        return new p0((YYLinearLayout) r2, r1);
    L7:
        throw new NullPointerException("Missing required view with ID: ".concat(r2.getResources().getResourceName(R.id.selectIcon)));
    }

    @NonNull
    public static p0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_dress_coupon_select_no_holder, r3, false);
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
