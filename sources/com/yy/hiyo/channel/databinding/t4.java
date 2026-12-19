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
public final class t4 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYEditText c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    private t4(@NonNull YYConstraintLayout r1, @NonNull YYImageView r2, @NonNull YYEditText r3, @NonNull YYTextView r4, @NonNull YYTextView r5, @NonNull YYTextView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static t4 a(@NonNull View r9) {
        int r0 = R.id.iv_close;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r9, R.id.iv_close);
        if (r4 == null) goto L15;
        r0 = R.id.tv_edit;
        YYEditText r5 = (YYEditText) androidx.viewbinding.b.a(r9, R.id.tv_edit);
        if (r5 == null) goto L15;
        r0 = R.id.tv_send;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tv_send);
        if (r6 == null) goto L15;
        r0 = R.id.tv_sub_title;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tv_sub_title);
        if (r7 == null) goto L15;
        r0 = R.id.tv_title;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tv_title);
        if (r8 == null) goto L15;
        return new t4((YYConstraintLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static t4 c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static t4 d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_teamup_code_dialog, r3, false);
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
