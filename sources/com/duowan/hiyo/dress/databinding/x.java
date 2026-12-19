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

/* JADX INFO: loaded from: classes2.dex */
public final class x implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYImageView c;

    private x(@NonNull YYConstraintLayout r1, @NonNull YYTextView r2, @NonNull YYImageView r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static x a(@NonNull View r3) {
        int r0 = R.id.confirmTv;
        YYTextView r1 = (YYTextView) androidx.viewbinding.b.a(r3, R.id.confirmTv);
        if (r1 == null) goto L9;
        r0 = R.id.iconBack;
        YYImageView r2 = (YYImageView) androidx.viewbinding.b.a(r3, R.id.iconBack);
        if (r2 == null) goto L9;
        return new x((YYConstraintLayout) r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static x c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_diy_material_page, r3, false);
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
