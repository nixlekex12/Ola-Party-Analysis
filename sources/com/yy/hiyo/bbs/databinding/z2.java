package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class z2 implements androidx.viewbinding.a {

    @NonNull
    private final YYRelativeLayout a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final YYView c;

    @NonNull
    public final YYSvgaImageView d;

    private z2(@NonNull YYRelativeLayout r1, @NonNull RecycleImageView r2, @NonNull YYView r3, @NonNull YYSvgaImageView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static z2 a(@NonNull View r4) {
        int r0 = R.id.tagBtn;
        RecycleImageView r1 = (RecycleImageView) androidx.viewbinding.b.a(r4, R.id.tagBtn);
        if (r1 == null) goto L11;
        r0 = R.id.tagRedDot;
        YYView r2 = (YYView) androidx.viewbinding.b.a(r4, R.id.tagRedDot);
        if (r2 == null) goto L11;
        r0 = R.id.tagSvga;
        YYSvgaImageView r3 = (YYSvgaImageView) androidx.viewbinding.b.a(r4, R.id.tagSvga);
        if (r3 == null) goto L11;
        return new z2((YYRelativeLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static z2 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.view_me_tag_entrance, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYRelativeLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
