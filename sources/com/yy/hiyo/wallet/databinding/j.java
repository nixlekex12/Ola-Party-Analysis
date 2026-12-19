package com.yy.hiyo.wallet.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes9.dex */
public final class j implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final CircleImageView c;

    @NonNull
    public final CircleImageView d;

    @NonNull
    public final CircleImageView f;

    @NonNull
    public final CircleImageView g;

    @NonNull
    public final YYTextView h;

    private j(@NonNull YYConstraintLayout r1, @NonNull YYImageView r2, @NonNull CircleImageView r3, @NonNull CircleImageView r4, @NonNull CircleImageView r5, @NonNull CircleImageView r6, @NonNull YYTextView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static j a(@NonNull View r10) {
        int r0 = R.id.bgImg;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r10, R.id.bgImg);
        if (r4 == null) goto L17;
        r0 = R.id.recvAvatar1;
        CircleImageView r5 = (CircleImageView) androidx.viewbinding.b.a(r10, R.id.recvAvatar1);
        if (r5 == null) goto L17;
        r0 = R.id.recvAvatar2;
        CircleImageView r6 = (CircleImageView) androidx.viewbinding.b.a(r10, R.id.recvAvatar2);
        if (r6 == null) goto L17;
        r0 = R.id.recvAvatar3;
        CircleImageView r7 = (CircleImageView) androidx.viewbinding.b.a(r10, R.id.recvAvatar3);
        if (r7 == null) goto L17;
        r0 = R.id.recvAvatar4;
        CircleImageView r8 = (CircleImageView) androidx.viewbinding.b.a(r10, R.id.recvAvatar4);
        if (r8 == null) goto L17;
        r0 = R.id.recv_tv;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.recv_tv);
        if (r9 == null) goto L17;
        return new j((YYConstraintLayout) r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static j c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_cp_rebate_list, r3, false);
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
