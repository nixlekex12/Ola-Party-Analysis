package com.yy.hiyo.newchannellist.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.weight.RoundFrameLayout;

/* JADX INFO: loaded from: classes8.dex */
public final class z implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final RoundFrameLayout b;

    @NonNull
    public final RoundFrameLayout c;

    @NonNull
    public final YYSvgaImageView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    private z(@NonNull YYConstraintLayout r1, @NonNull RoundFrameLayout r2, @NonNull RoundFrameLayout r3, @NonNull YYSvgaImageView r4, @NonNull YYTextView r5, @NonNull YYTextView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static z a(@NonNull View r9) {
        int r0 = R.id.rfl_avatars;
        RoundFrameLayout r4 = (RoundFrameLayout) androidx.viewbinding.b.a(r9, R.id.rfl_avatars);
        if (r4 == null) goto L15;
        r0 = R.id.rfl_sweeping;
        RoundFrameLayout r5 = (RoundFrameLayout) androidx.viewbinding.b.a(r9, R.id.rfl_sweeping);
        if (r5 == null) goto L15;
        r0 = R.id.svga_live;
        YYSvgaImageView r6 = (YYSvgaImageView) androidx.viewbinding.b.a(r9, R.id.svga_live);
        if (r6 == null) goto L15;
        r0 = R.id.tv_follow_desc;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tv_follow_desc);
        if (r7 == null) goto L15;
        r0 = R.id.tv_followers;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tv_followers);
        if (r8 == null) goto L15;
        return new z((YYConstraintLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static z c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.view_follow_in_room_float, r3, false);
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
