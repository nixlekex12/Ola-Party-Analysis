package com.yy.hiyo.channel.module.recommend.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class l implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final YYLinearLayout c;

    @NonNull
    public final YYSvgaImageView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    private l(@NonNull YYConstraintLayout r1, @NonNull RecycleImageView r2, @NonNull YYLinearLayout r3, @NonNull YYSvgaImageView r4, @NonNull YYTextView r5, @NonNull YYTextView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static l a(@NonNull View r9) {
        int r0 = R.id.ivBackground;
        RecycleImageView r4 = (RecycleImageView) androidx.viewbinding.b.a(r9, R.id.ivBackground);
        if (r4 == null) goto L15;
        r0 = R.id.rl_go_see;
        YYLinearLayout r5 = (YYLinearLayout) androidx.viewbinding.b.a(r9, R.id.rl_go_see);
        if (r5 == null) goto L15;
        r0 = R.id.svga_head_list;
        YYSvgaImageView r6 = (YYSvgaImageView) androidx.viewbinding.b.a(r9, R.id.svga_head_list);
        if (r6 == null) goto L15;
        r0 = R.id.tv_go_button;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tv_go_button);
        if (r7 == null) goto L15;
        r0 = R.id.tv_title;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tv_title);
        if (r8 == null) goto L15;
        return new l((YYConstraintLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static l c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.channel_list_group_party_master, r3, false);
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
