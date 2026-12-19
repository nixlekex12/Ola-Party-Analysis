package com.yy.im.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.im.module.room.SimpleMessageFollowView;

/* JADX INFO: loaded from: classes9.dex */
public final class h0 implements androidx.viewbinding.a {

    @NonNull
    private final YYFrameLayout a;

    @NonNull
    public final SimpleMessageFollowView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYImageView d;

    private h0(@NonNull YYFrameLayout r1, @NonNull SimpleMessageFollowView r2, @NonNull YYTextView r3, @NonNull YYImageView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static h0 a(@NonNull View r4) {
        int r0 = R.id.follow_view;
        SimpleMessageFollowView r1 = (SimpleMessageFollowView) androidx.viewbinding.b.a(r4, R.id.follow_view);
        if (r1 == null) goto L11;
        r0 = R.id.mSubscribeDesc;
        YYTextView r2 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.mSubscribeDesc);
        if (r2 == null) goto L11;
        r0 = R.id.mSuscribeClose;
        YYImageView r3 = (YYImageView) androidx.viewbinding.b.a(r4, R.id.mSuscribeClose);
        if (r3 == null) goto L11;
        return new h0((YYFrameLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static h0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_subscribe_view, r3, false);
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
