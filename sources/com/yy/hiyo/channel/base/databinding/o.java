package com.yy.hiyo.channel.base.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class o implements androidx.viewbinding.a {

    @NonNull
    private final YYFrameLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYTextView d;

    private o(@NonNull YYFrameLayout r1, @NonNull YYImageView r2, @NonNull YYTextView r3, @NonNull YYTextView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static o a(@NonNull View r4) {
        int r0 = R.id.icon;
        YYImageView r1 = (YYImageView) androidx.viewbinding.b.a(r4, R.id.icon);
        if (r1 == null) goto L11;
        r0 = R.id.tv_custom;
        YYTextView r2 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.tv_custom);
        if (r2 == null) goto L11;
        r0 = R.id.tv_num;
        YYTextView r3 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.tv_num);
        if (r3 == null) goto L11;
        return new o((YYFrameLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static o c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_item_paid_live_number_with_icon, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYFrameLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
