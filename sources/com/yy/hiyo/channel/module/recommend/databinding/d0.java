package com.yy.hiyo.channel.module.recommend.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.common.widget.LifecycleFrameLayout;
import com.yy.framework.core.ui.svga.YYSvgaImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class d0 implements androidx.viewbinding.a {

    @NonNull
    private final LifecycleFrameLayout a;

    @NonNull
    public final YYSvgaImageView b;

    private d0(@NonNull LifecycleFrameLayout r1, @NonNull YYSvgaImageView r2) {
        this.a = r1;
        this.b = r2;
    }

    @NonNull
    public static d0 a(@NonNull View r2) {
        YYSvgaImageView r1 = (YYSvgaImageView) androidx.viewbinding.b.a(r2, R.id.svga);
        if (r1 == null) goto L7;
        return new d0((LifecycleFrameLayout) r2, r1);
    L7:
        throw new NullPointerException("Missing required view with ID: ".concat(r2.getResources().getResourceName(R.id.svga)));
    }

    @NonNull
    public static d0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.channel_list_ranking, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public LifecycleFrameLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
