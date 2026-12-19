package com.duowan.hiyo.dress.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;

/* JADX INFO: loaded from: classes2.dex */
public final class j1 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYImageView d;

    private j1(@NonNull View r1, @NonNull YYImageView r2, @NonNull YYImageView r3, @NonNull YYImageView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static j1 a(@NonNull View r4) {
        int r0 = R.id.btnBack;
        YYImageView r1 = (YYImageView) androidx.viewbinding.b.a(r4, R.id.btnBack);
        if (r1 == null) goto L11;
        r0 = R.id.btnRecover;
        YYImageView r2 = (YYImageView) androidx.viewbinding.b.a(r4, R.id.btnRecover);
        if (r2 == null) goto L11;
        r0 = R.id.btnReset;
        YYImageView r3 = (YYImageView) androidx.viewbinding.b.a(r4, R.id.btnReset);
        if (r3 == null) goto L11;
        return new j1(r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static j1 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_dress_operate_history, r2);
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
