package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class y2 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYConstraintLayout b;

    @NonNull
    public final YYConstraintLayout c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final RecycleImageView f;

    @NonNull
    public final YYTextView g;

    private y2(@NonNull YYConstraintLayout r1, @NonNull YYConstraintLayout r2, @NonNull YYConstraintLayout r3, @NonNull YYImageView r4, @NonNull RecycleImageView r5, @NonNull YYTextView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static y2 a(@NonNull View r7) {
        YYConstraintLayout r2 = (YYConstraintLayout) r7;
        int r0 = R.id.llDialog;
        YYConstraintLayout r3 = (YYConstraintLayout) androidx.viewbinding.b.a(r7, R.id.llDialog);
        if (r3 == null) goto L13;
        r0 = R.id.mIvBtnClose;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r7, R.id.mIvBtnClose);
        if (r4 == null) goto L13;
        r0 = R.id.mIvResultIcon;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r7, R.id.mIvResultIcon);
        if (r5 == null) goto L13;
        r0 = R.id.mTvResult;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r7, R.id.mTvResult);
        if (r6 == null) goto L13;
        return new y2(r2, r2, r3, r4, r5, r6);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r7.getResources().getResourceName(r0)));
    }

    @NonNull
    public static y2 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_family_get_lucky_bag_result_layout, r3, false);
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
