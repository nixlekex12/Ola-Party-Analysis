package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.module.endpage.view.AnchorLevelItemView;

/* JADX INFO: loaded from: classes7.dex */
public final class x implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final AnchorLevelItemView b;

    @NonNull
    public final AnchorLevelItemView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final RecycleImageView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final AnchorLevelItemView i;

    private x(@NonNull YYLinearLayout r1, @NonNull AnchorLevelItemView r2, @NonNull AnchorLevelItemView r3, @NonNull YYImageView r4, @NonNull RecycleImageView r5, @NonNull YYTextView r6, @NonNull YYTextView r7, @NonNull AnchorLevelItemView r8) {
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
    public static x a(@NonNull View r11) {
        int r0 = R.id.beanLevelView;
        AnchorLevelItemView r4 = (AnchorLevelItemView) androidx.viewbinding.b.a(r11, R.id.beanLevelView);
        if (r4 == null) goto L19;
        r0 = R.id.fanLevelView;
        AnchorLevelItemView r5 = (AnchorLevelItemView) androidx.viewbinding.b.a(r11, R.id.fanLevelView);
        if (r5 == null) goto L19;
        r0 = R.id.ivRightArrow;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r11, R.id.ivRightArrow);
        if (r6 == null) goto L19;
        r0 = R.id.levelIcon;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r11, R.id.levelIcon);
        if (r7 == null) goto L19;
        r0 = R.id.levelNameTv;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.levelNameTv);
        if (r8 == null) goto L19;
        r0 = R.id.ruleTv;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.ruleTv);
        if (r9 == null) goto L19;
        r0 = R.id.timeLevelView;
        AnchorLevelItemView r10 = (AnchorLevelItemView) androidx.viewbinding.b.a(r11, R.id.timeLevelView);
        if (r10 == null) goto L19;
        return new x((YYLinearLayout) r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static x c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.end_page_anchor_level_layout, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYLinearLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
