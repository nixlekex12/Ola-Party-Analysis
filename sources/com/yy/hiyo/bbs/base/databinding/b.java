package com.yy.hiyo.bbs.base.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYConstraintLayout b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYLinearLayout f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYLinearLayout k;

    private b(@NonNull YYConstraintLayout r1, @NonNull YYConstraintLayout r2, @NonNull YYImageView r3, @NonNull YYImageView r4, @NonNull YYLinearLayout r5, @NonNull YYTextView r6, @NonNull YYTextView r7, @NonNull YYTextView r8, @NonNull YYTextView r9, @NonNull YYLinearLayout r10) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
        this.j = r9;
        this.k = r10;
    }

    @NonNull
    public static b a(@NonNull View r11) {
        YYConstraintLayout r2 = (YYConstraintLayout) r11;
        int r0 = R.id.imageF;
        YYImageView r3 = (YYImageView) androidx.viewbinding.b.a(r11, R.id.imageF);
        if (r3 == null) goto L21;
        r0 = R.id.imageW;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r11, R.id.imageW);
        if (r4 == null) goto L21;
        r0 = R.id.layoutFacebook;
        YYLinearLayout r5 = (YYLinearLayout) androidx.viewbinding.b.a(r11, R.id.layoutFacebook);
        if (r5 == null) goto L21;
        r0 = R.id.textF;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.textF);
        if (r6 == null) goto L21;
        r0 = R.id.textW;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.textW);
        if (r7 == null) goto L21;
        r0 = R.id.tvContent;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.tvContent);
        if (r8 == null) goto L21;
        r0 = R.id.tvSuccess;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.tvSuccess);
        if (r9 == null) goto L21;
        r0 = R.id.tvWhats;
        YYLinearLayout r10 = (YYLinearLayout) androidx.viewbinding.b.a(r11, R.id.tvWhats);
        if (r10 == null) goto L21;
        return new b(r2, r2, r3, r4, r5, r6, r7, r8, r9, r10);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static b c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_share_post_success, r3, false);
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
