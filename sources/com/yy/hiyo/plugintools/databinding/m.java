package com.yy.hiyo.plugintools.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes9.dex */
public final class m implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYView c;

    private m(@NonNull YYConstraintLayout r1, @NonNull YYImageView r2, @NonNull YYView r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static m a(@NonNull View r3) {
        int r0 = R.id.bgImg;
        YYImageView r1 = (YYImageView) androidx.viewbinding.b.a(r3, R.id.bgImg);
        if (r1 == null) goto L9;
        r0 = R.id.header;
        YYView r2 = (YYView) androidx.viewbinding.b.a(r3, R.id.header);
        if (r2 == null) goto L9;
        return new m((YYConstraintLayout) r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static m c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_punishment_view, r3, false);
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
