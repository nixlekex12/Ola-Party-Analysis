package com.yy.hiyo.channel.module.recommend.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class p1 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYView b;

    @NonNull
    public final RoundImageView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYLinearLayout f;

    @NonNull
    public final YYTextView g;

    private p1(@NonNull YYConstraintLayout r1, @NonNull YYView r2, @NonNull RoundImageView r3, @NonNull YYTextView r4, @NonNull YYLinearLayout r5, @NonNull YYTextView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static p1 a(@NonNull View r9) {
        int r0 = R.id.avatarBg;
        YYView r4 = (YYView) androidx.viewbinding.b.a(r9, R.id.avatarBg);
        if (r4 == null) goto L15;
        r0 = R.id.avatarIv;
        RoundImageView r5 = (RoundImageView) androidx.viewbinding.b.a(r9, R.id.avatarIv);
        if (r5 == null) goto L15;
        r0 = R.id.nameTv;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.nameTv);
        if (r6 == null) goto L15;
        r0 = R.id.onlineContainer;
        YYLinearLayout r7 = (YYLinearLayout) androidx.viewbinding.b.a(r9, R.id.onlineContainer);
        if (r7 == null) goto L15;
        r0 = R.id.onlineTv;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.onlineTv);
        if (r8 == null) goto L15;
        return new p1((YYConstraintLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static p1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_group_style_4, r3, false);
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
