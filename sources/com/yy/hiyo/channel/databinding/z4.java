package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes7.dex */
public final class z4 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYRecyclerView b;

    @NonNull
    public final YYView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final YYView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    private z4(@NonNull YYConstraintLayout r1, @NonNull YYRecyclerView r2, @NonNull YYView r3, @NonNull YYImageView r4, @NonNull YYImageView r5, @NonNull YYView r6, @NonNull YYTextView r7, @NonNull YYTextView r8) {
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
    public static z4 a(@NonNull View r11) {
        int r0 = R.id.actionListView;
        YYRecyclerView r4 = (YYRecyclerView) androidx.viewbinding.b.a(r11, R.id.actionListView);
        if (r4 == null) goto L19;
        r0 = R.id.adBtnShadow;
        YYView r5 = (YYView) androidx.viewbinding.b.a(r11, R.id.adBtnShadow);
        if (r5 == null) goto L19;
        r0 = R.id.adImage;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r11, R.id.adImage);
        if (r6 == null) goto L19;
        r0 = R.id.adLabelImg;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r11, R.id.adLabelImg);
        if (r7 == null) goto L19;
        r0 = R.id.bgBtn;
        YYView r8 = (YYView) androidx.viewbinding.b.a(r11, R.id.bgBtn);
        if (r8 == null) goto L19;
        r0 = R.id.okBtn;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.okBtn);
        if (r9 == null) goto L19;
        r0 = R.id.title;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.title);
        if (r10 == null) goto L19;
        return new z4((YYConstraintLayout) r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static z4 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_virtual_action_panel, r3, false);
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
