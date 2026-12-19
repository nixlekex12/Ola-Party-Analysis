package com.yy.hiyo.home.base.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.viewbinding.b;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final YYSvgaImageView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    private a(@NonNull View r1, @NonNull RecycleImageView r2, @NonNull YYSvgaImageView r3, @NonNull YYTextView r4, @NonNull YYTextView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static a a(@NonNull View r8) {
        int r0 = R.id.mIvActivity;
        RecycleImageView r4 = (RecycleImageView) b.a(r8, R.id.mIvActivity);
        if (r4 == null) goto L13;
        r0 = R.id.mSvgaActivity;
        YYSvgaImageView r5 = (YYSvgaImageView) b.a(r8, R.id.mSvgaActivity);
        if (r5 == null) goto L13;
        r0 = R.id.mTvActivityTitle;
        YYTextView r6 = (YYTextView) b.a(r8, R.id.mTvActivityTitle);
        if (r6 == null) goto L13;
        r0 = R.id.mTvCountdownTime;
        YYTextView r7 = (YYTextView) b.a(r8, R.id.mTvCountdownTime);
        if (r7 == null) goto L13;
        return new a(r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_mine_item_activity, r2);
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
