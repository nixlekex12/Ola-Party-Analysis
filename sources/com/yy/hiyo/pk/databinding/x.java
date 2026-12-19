package com.yy.hiyo.pk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYButton;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes8.dex */
public final class x implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYButton b;

    @NonNull
    public final YYEditText c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final YYView g;

    @NonNull
    public final YYTextView h;

    private x(@NonNull YYConstraintLayout r1, @NonNull YYButton r2, @NonNull YYEditText r3, @NonNull YYImageView r4, @NonNull YYImageView r5, @NonNull YYView r6, @NonNull YYTextView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static x a(@NonNull View r10) {
        int r0 = R.id.btn_save;
        YYButton r4 = (YYButton) androidx.viewbinding.b.a(r10, R.id.btn_save);
        if (r4 == null) goto L17;
        r0 = R.id.et_input;
        YYEditText r5 = (YYEditText) androidx.viewbinding.b.a(r10, R.id.et_input);
        if (r5 == null) goto L17;
        r0 = R.id.iv_close;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r10, R.id.iv_close);
        if (r6 == null) goto L17;
        r0 = R.id.iv_random;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r10, R.id.iv_random);
        if (r7 == null) goto L17;
        r0 = R.id.ll_edit_bg;
        YYView r8 = (YYView) androidx.viewbinding.b.a(r10, R.id.ll_edit_bg);
        if (r8 == null) goto L17;
        r0 = R.id.tv_title;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.tv_title);
        if (r9 == null) goto L17;
        return new x((YYConstraintLayout) r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static x c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static x d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_punish_edit_dialog, r3, false);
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
