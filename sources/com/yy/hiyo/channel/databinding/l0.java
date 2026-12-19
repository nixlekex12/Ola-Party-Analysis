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
public final class l0 implements androidx.viewbinding.a {

    @NonNull
    private final YYFrameLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    private l0(@NonNull YYFrameLayout r1, @NonNull YYImageView r2, @NonNull YYTextView r3, @NonNull YYImageView r4, @NonNull YYView r5, @NonNull YYTextView r6, @NonNull YYTextView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static l0 a(@NonNull View r10) {
        int r0 = R.id.iv_background;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r10, R.id.iv_background);
        if (r4 == null) goto L17;
        r0 = R.id.iv_btn;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.iv_btn);
        if (r5 == null) goto L17;
        r0 = R.id.ivIcon;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r10, R.id.ivIcon);
        if (r6 == null) goto L17;
        r0 = R.id.redPointView;
        YYView r7 = (YYView) androidx.viewbinding.b.a(r10, R.id.redPointView);
        if (r7 == null) goto L17;
        r0 = R.id.tv_desc;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.tv_desc);
        if (r8 == null) goto L17;
        r0 = R.id.tv_title;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.tv_title);
        if (r9 == null) goto L17;
        return new l0((YYFrameLayout) r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static l0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_backflow_module, r3, false);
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
