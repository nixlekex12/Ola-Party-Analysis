package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.framework.core.ui.svga.YYSvgaImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class x2 implements androidx.viewbinding.a {

    @NonNull
    private final YYRelativeLayout a;

    @NonNull
    public final YYSvgaImageView b;

    private x2(@NonNull YYRelativeLayout r1, @NonNull YYSvgaImageView r2) {
        this.a = r1;
        this.b = r2;
    }

    @NonNull
    public static x2 a(@NonNull View r2) {
        YYSvgaImageView r1 = (YYSvgaImageView) androidx.viewbinding.b.a(r2, R.id.doubleClickGuideAnimIv);
        if (r1 == null) goto L7;
        return new x2((YYRelativeLayout) r2, r1);
    L7:
        throw new NullPointerException("Missing required view with ID: ".concat(r2.getResources().getResourceName(R.id.doubleClickGuideAnimIv)));
    }

    @NonNull
    public static x2 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.view_double_click_guide_anim, r3, false);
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
