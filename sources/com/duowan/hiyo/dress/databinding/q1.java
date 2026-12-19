package com.duowan.hiyo.dress.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes2.dex */
public final class q1 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYTextView d;

    private q1(@NonNull YYConstraintLayout r1, @NonNull YYView r2, @NonNull YYImageView r3, @NonNull YYTextView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static q1 a(@NonNull View r4) {
        int r0 = R.id.bgImg;
        YYView r1 = (YYView) androidx.viewbinding.b.a(r4, R.id.bgImg);
        if (r1 == null) goto L11;
        r0 = R.id.uploadImg;
        YYImageView r2 = (YYImageView) androidx.viewbinding.b.a(r4, R.id.uploadImg);
        if (r2 == null) goto L11;
        r0 = R.id.uploadTv;
        YYTextView r3 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.uploadTv);
        if (r3 == null) goto L11;
        return new q1((YYConstraintLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static q1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_material_upload_item_vh, r3, false);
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
