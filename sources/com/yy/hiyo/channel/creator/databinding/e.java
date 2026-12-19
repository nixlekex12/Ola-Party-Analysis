package com.yy.hiyo.channel.creator.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final RoundImageView d;

    @NonNull
    public final YYView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    private e(@NonNull YYConstraintLayout r1, @NonNull YYImageView r2, @NonNull YYImageView r3, @NonNull RoundImageView r4, @NonNull YYView r5, @NonNull YYTextView r6, @NonNull YYTextView r7, @NonNull YYTextView r8) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
    }

    @NonNull
    public static e a(@NonNull View r11) {
        int r0 = R.id.iv_select_flag;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r11, R.id.iv_select_flag);
        if (r4 == null) goto L19;
        r0 = R.id.iv_tag;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r11, R.id.iv_tag);
        if (r5 == null) goto L19;
        r0 = R.id.scene_cover;
        RoundImageView r6 = (RoundImageView) androidx.viewbinding.b.a(r11, R.id.scene_cover);
        if (r6 == null) goto L19;
        r0 = R.id.selected_border;
        YYView r7 = (YYView) androidx.viewbinding.b.a(r11, R.id.selected_border);
        if (r7 == null) goto L19;
        r0 = R.id.tv_description;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.tv_description);
        if (r8 == null) goto L19;
        r0 = R.id.tv_promoting_tips;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.tv_promoting_tips);
        if (r9 == null) goto L19;
        r0 = R.id.tv_scene;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.tv_scene);
        if (r10 == null) goto L19;
        return new e((YYConstraintLayout) r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static e c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_3d_scene_list, r3, false);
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
