package com.yy.hiyo.channel.module.recommend.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class a2 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYSvgaImageView c;

    @NonNull
    public final YYTextView d;

    private a2(@NonNull View r1, @NonNull YYImageView r2, @NonNull YYSvgaImageView r3, @NonNull YYTextView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static a2 a(@NonNull View r4) {
        int r0 = R.id.img_link;
        YYImageView r1 = (YYImageView) androidx.viewbinding.b.a(r4, R.id.img_link);
        if (r1 == null) goto L11;
        r0 = R.id.svga_head_list;
        YYSvgaImageView r2 = (YYSvgaImageView) androidx.viewbinding.b.a(r4, R.id.svga_head_list);
        if (r2 == null) goto L11;
        r0 = R.id.tv_match;
        YYTextView r3 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.tv_match);
        if (r3 == null) goto L11;
        return new a2(r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a2 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_multi_video_quick_join_panel, r2);
        return a(r2);
    L6:
        throw new NullPointerException("parent");
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public View getRoot() {
        return this.a;
    }
}
