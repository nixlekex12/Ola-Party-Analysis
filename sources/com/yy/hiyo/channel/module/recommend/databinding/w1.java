package com.yy.hiyo.channel.module.recommend.databinding;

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

/* JADX INFO: loaded from: classes7.dex */
public final class w1 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYConstraintLayout b;

    @NonNull
    public final CircleImageView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    private w1(@NonNull YYConstraintLayout r1, @NonNull YYConstraintLayout r2, @NonNull CircleImageView r3, @NonNull YYImageView r4, @NonNull YYTextView r5, @NonNull YYTextView r6, @NonNull YYTextView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static w1 a(@NonNull View r8) {
        YYConstraintLayout r2 = (YYConstraintLayout) r8;
        int r0 = R.id.img_head;
        CircleImageView r3 = (CircleImageView) androidx.viewbinding.b.a(r8, R.id.img_head);
        if (r3 == null) goto L15;
        r0 = R.id.img_master_type;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r8, R.id.img_master_type);
        if (r4 == null) goto L15;
        r0 = R.id.tv_master_age;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.tv_master_age);
        if (r5 == null) goto L15;
        r0 = R.id.tv_master_type;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.tv_master_type);
        if (r6 == null) goto L15;
        r0 = R.id.tv_name;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.tv_name);
        if (r7 == null) goto L15;
        return new w1(r2, r2, r3, r4, r5, r6, r7);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static w1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_party_master_card, r3, false);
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
