package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes7.dex */
public final class m0 implements androidx.viewbinding.a {

    @NonNull
    private final YYFrameLayout a;

    @NonNull
    public final YYView b;

    @NonNull
    public final YYView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final YYTextView g;

    private m0(@NonNull YYFrameLayout r1, @NonNull YYView r2, @NonNull YYView r3, @NonNull YYTextView r4, @NonNull YYImageView r5, @NonNull YYTextView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static m0 a(@NonNull View r9) {
        int r0 = R.id.firstLine;
        YYView r4 = (YYView) androidx.viewbinding.b.a(r9, R.id.firstLine);
        if (r4 == null) goto L15;
        r0 = R.id.otherLine;
        YYView r5 = (YYView) androidx.viewbinding.b.a(r9, R.id.otherLine);
        if (r5 == null) goto L15;
        r0 = R.id.tvBind;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tvBind);
        if (r6 == null) goto L15;
        r0 = R.id.tvIcon;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r9, R.id.tvIcon);
        if (r7 == null) goto L15;
        r0 = R.id.tvTitle;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tvTitle);
        if (r8 == null) goto L15;
        return new m0((YYFrameLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static m0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_bind_friends, r3, false);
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
