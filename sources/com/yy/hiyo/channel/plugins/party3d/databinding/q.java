package com.yy.hiyo.channel.plugins.party3d.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.bubble.BubbleLinearLayout;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class q implements androidx.viewbinding.a {

    @NonNull
    private final BubbleLinearLayout a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final RoundImageView c;

    @NonNull
    public final YYTextView d;

    private q(@NonNull BubbleLinearLayout r1, @NonNull RecycleImageView r2, @NonNull RoundImageView r3, @NonNull YYTextView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static q a(@NonNull View r4) {
        int r0 = R.id.closeImg;
        RecycleImageView r1 = (RecycleImageView) androidx.viewbinding.b.a(r4, R.id.closeImg);
        if (r1 == null) goto L11;
        r0 = R.id.iv_scene;
        RoundImageView r2 = (RoundImageView) androidx.viewbinding.b.a(r4, R.id.iv_scene);
        if (r2 == null) goto L11;
        r0 = R.id.tv_tips;
        YYTextView r3 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.tv_tips);
        if (r3 == null) goto L11;
        return new q((BubbleLinearLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static q c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static q d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_party3d_setting_menu_tips_new, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public BubbleLinearLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
