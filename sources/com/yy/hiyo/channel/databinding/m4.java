package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class m4 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYEditText b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    private m4(@NonNull YYConstraintLayout r1, @NonNull YYEditText r2, @NonNull YYImageView r3, @NonNull YYTextView r4, @NonNull YYTextView r5, @NonNull YYTextView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static m4 a(@NonNull View r9) {
        int r0 = R.id.et_input;
        YYEditText r4 = (YYEditText) androidx.viewbinding.b.a(r9, R.id.et_input);
        if (r4 == null) goto L15;
        r0 = R.id.img_close;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r9, R.id.img_close);
        if (r5 == null) goto L15;
        r0 = R.id.tv_add_video;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tv_add_video);
        if (r6 == null) goto L15;
        r0 = R.id.tv_input;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tv_input);
        if (r7 == null) goto L15;
        r0 = R.id.view_line;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.view_line);
        if (r8 == null) goto L15;
        return new m4((YYConstraintLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static m4 c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static m4 d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_share_link_input_dialog, r3, false);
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
