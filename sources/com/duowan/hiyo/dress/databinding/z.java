package com.duowan.hiyo.dress.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;

/* JADX INFO: loaded from: classes2.dex */
public final class z implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYImageView c;

    private z(@NonNull View r1, @NonNull YYImageView r2, @NonNull YYImageView r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static z a(@NonNull View r3) {
        int r0 = R.id.btnBack;
        YYImageView r1 = (YYImageView) androidx.viewbinding.b.a(r3, R.id.btnBack);
        if (r1 == null) goto L9;
        r0 = R.id.btnRecover;
        YYImageView r2 = (YYImageView) androidx.viewbinding.b.a(r3, R.id.btnRecover);
        if (r2 == null) goto L9;
        return new z(r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static z b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_diy_operate_history, r2);
        return a(r2);
    L6:
        throw new NullPointerException("parent");
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public View getRoot() {
        return this.a;
    }
}
