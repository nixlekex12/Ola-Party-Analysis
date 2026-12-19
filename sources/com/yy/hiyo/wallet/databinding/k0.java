package com.yy.hiyo.wallet.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes9.dex */
public final class k0 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYImageView f;

    private k0(@NonNull View r1, @NonNull YYTextView r2, @NonNull YYTextView r3, @NonNull YYImageView r4, @NonNull YYImageView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static k0 a(@NonNull View r8) {
        int r0 = R.id.bean_balance_tv;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.bean_balance_tv);
        if (r4 == null) goto L13;
        r0 = R.id.bean_tv;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.bean_tv);
        if (r5 == null) goto L13;
        r0 = R.id.icon_bean;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r8, R.id.icon_bean);
        if (r6 == null) goto L13;
        r0 = R.id.jump_bean_img;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r8, R.id.jump_bean_img);
        if (r7 == null) goto L13;
        return new k0(r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static k0 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_gold_beans, r2);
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
