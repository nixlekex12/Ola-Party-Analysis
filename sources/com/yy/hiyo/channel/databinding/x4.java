package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;

/* JADX INFO: loaded from: classes7.dex */
public final class x4 implements androidx.viewbinding.a {

    @NonNull
    private final YYFrameLayout a;

    @NonNull
    public final RecycleImageView b;

    private x4(@NonNull YYFrameLayout r1, @NonNull RecycleImageView r2) {
        this.a = r1;
        this.b = r2;
    }

    @NonNull
    public static x4 a(@NonNull View r2) {
        RecycleImageView r1 = (RecycleImageView) androidx.viewbinding.b.a(r2, R.id.actImg);
        if (r1 == null) goto L7;
        return new x4((YYFrameLayout) r2, r1);
    L7:
        throw new NullPointerException("Missing required view with ID: ".concat(r2.getResources().getResourceName(R.id.actImg)));
    }

    @NonNull
    public static x4 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_top_dyna_act_view, r3, false);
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
