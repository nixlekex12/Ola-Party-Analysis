package com.yy.hiyo.wallet.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.legacy.widget.Space;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes9.dex */
public final class w implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYView b;

    @NonNull
    public final Space c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYImageView g;

    @NonNull
    public final YYImageView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final Space j;

    @NonNull
    public final YYTextView k;

    private w(@NonNull YYConstraintLayout r1, @NonNull YYView r2, @NonNull Space r3, @NonNull YYImageView r4, @NonNull YYTextView r5, @NonNull YYImageView r6, @NonNull YYImageView r7, @NonNull YYTextView r8, @NonNull Space r9, @NonNull YYTextView r10) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
        this.j = r9;
        this.k = r10;
    }

    @NonNull
    public static w a(@NonNull View r13) {
        int r0 = R.id.bgView;
        YYView r4 = (YYView) androidx.viewbinding.b.a(r13, R.id.bgView);
        if (r4 == null) goto L23;
        r0 = R.id.bottomBarrier;
        Space r5 = (Space) androidx.viewbinding.b.a(r13, R.id.bottomBarrier);
        if (r5 == null) goto L23;
        r0 = R.id.closeImg;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r13, R.id.closeImg);
        if (r6 == null) goto L23;
        r0 = R.id.contentTv;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.contentTv);
        if (r7 == null) goto L23;
        r0 = R.id.giftBg;
        YYImageView r8 = (YYImageView) androidx.viewbinding.b.a(r13, R.id.giftBg);
        if (r8 == null) goto L23;
        r0 = R.id.giftImg;
        YYImageView r9 = (YYImageView) androidx.viewbinding.b.a(r13, R.id.giftImg);
        if (r9 == null) goto L23;
        r0 = R.id.titleTv;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.titleTv);
        if (r10 == null) goto L23;
        r0 = R.id.topBarrier;
        Space r11 = (Space) androidx.viewbinding.b.a(r13, R.id.topBarrier);
        if (r11 == null) goto L23;
        r0 = R.id.watchTv;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.watchTv);
        if (r12 == null) goto L23;
        return new w((YYConstraintLayout) r13, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    L23:
        throw new NullPointerException("Missing required view with ID: ".concat(r13.getResources().getResourceName(r0)));
    }

    @NonNull
    public static w c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_gift_ad_dialog, r3, false);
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
