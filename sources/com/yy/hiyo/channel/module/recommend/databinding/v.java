package com.yy.hiyo.channel.module.recommend.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.weight.image.RoundConerImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class v implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final RoundConerImageView b;

    @NonNull
    public final YYSvgaImageView c;

    @NonNull
    public final YYTextView d;

    private v(@NonNull YYConstraintLayout r1, @NonNull RoundConerImageView r2, @NonNull YYSvgaImageView r3, @NonNull YYTextView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static v a(@NonNull View r4) {
        int r0 = R.id.ivBackground;
        RoundConerImageView r1 = (RoundConerImageView) androidx.viewbinding.b.a(r4, R.id.ivBackground);
        if (r1 == null) goto L11;
        r0 = R.id.svga_head_list;
        YYSvgaImageView r2 = (YYSvgaImageView) androidx.viewbinding.b.a(r4, R.id.svga_head_list);
        if (r2 == null) goto L11;
        r0 = R.id.tv_title;
        YYTextView r3 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.tv_title);
        if (r3 == null) goto L11;
        return new v((YYConstraintLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static v c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.channel_list_listen_together_master, r3, false);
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
