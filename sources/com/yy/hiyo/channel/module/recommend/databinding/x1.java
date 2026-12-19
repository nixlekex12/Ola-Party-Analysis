package com.yy.hiyo.channel.module.recommend.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.channel.module.recommend.v6.widget.PartialCircleImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class x1 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYView b;

    @NonNull
    public final PartialCircleImageView c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYView h;

    private x1(@NonNull YYConstraintLayout r1, @NonNull YYView r2, @NonNull PartialCircleImageView r3, @NonNull RecycleImageView r4, @NonNull YYTextView r5, @NonNull YYTextView r6, @NonNull YYView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static x1 a(@NonNull View r10) {
        int r0 = R.id.gradientView;
        YYView r4 = (YYView) androidx.viewbinding.b.a(r10, R.id.gradientView);
        if (r4 == null) goto L17;
        r0 = R.id.ivAvatar;
        PartialCircleImageView r5 = (PartialCircleImageView) androidx.viewbinding.b.a(r10, R.id.ivAvatar);
        if (r5 == null) goto L17;
        r0 = R.id.ivGender;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r10, R.id.ivGender);
        if (r6 == null) goto L17;
        r0 = R.id.tvDesc;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.tvDesc);
        if (r7 == null) goto L17;
        r0 = R.id.tvName;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.tvName);
        if (r8 == null) goto L17;
        r0 = R.id.tvOnline;
        YYView r9 = (YYView) androidx.viewbinding.b.a(r10, R.id.tvOnline);
        if (r9 == null) goto L17;
        return new x1((YYConstraintLayout) r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static x1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_special_cp, r3, false);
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
