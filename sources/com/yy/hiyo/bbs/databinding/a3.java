package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes6.dex */
public final class a3 implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYLinearLayout d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYView g;

    @NonNull
    public final YYTextView h;

    private a3(@NonNull YYLinearLayout r1, @NonNull YYTextView r2, @NonNull YYImageView r3, @NonNull YYLinearLayout r4, @NonNull YYTextView r5, @NonNull YYView r6, @NonNull YYTextView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static a3 a(@NonNull View r10) {
        int r0 = R.id.contentTv;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.contentTv);
        if (r4 == null) goto L17;
        r0 = R.id.iv_type;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r10, R.id.iv_type);
        if (r5 == null) goto L17;
        r0 = R.id.ll_address;
        YYLinearLayout r6 = (YYLinearLayout) androidx.viewbinding.b.a(r10, R.id.ll_address);
        if (r6 == null) goto L17;
        r0 = R.id.timeTv;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.timeTv);
        if (r7 == null) goto L17;
        r0 = R.id.view;
        YYView r8 = (YYView) androidx.viewbinding.b.a(r10, R.id.view);
        if (r8 == null) goto L17;
        r0 = R.id.viewCountTv;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.viewCountTv);
        if (r9 == null) goto L17;
        return new a3((YYLinearLayout) r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a3 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.view_post_bottom_v1, r3, false);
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
