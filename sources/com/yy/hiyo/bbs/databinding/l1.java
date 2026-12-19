package com.yy.hiyo.bbs.databinding;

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
public final class l1 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYLinearLayout d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    private l1(@NonNull YYConstraintLayout r1, @NonNull YYImageView r2, @NonNull YYImageView r3, @NonNull YYLinearLayout r4, @NonNull YYTextView r5, @NonNull YYTextView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static l1 a(@NonNull View r9) {
        int r0 = R.id.ivClose;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r9, R.id.ivClose);
        if (r4 == null) goto L15;
        r0 = R.id.ivIcon;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r9, R.id.ivIcon);
        if (r5 == null) goto L15;
        r0 = R.id.llPost;
        YYLinearLayout r6 = (YYLinearLayout) androidx.viewbinding.b.a(r9, R.id.llPost);
        if (r6 == null) goto L15;
        r0 = R.id.tvDesc;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tvDesc);
        if (r7 == null) goto L15;
        r0 = R.id.tvName;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tvName);
        if (r8 == null) goto L15;
        return new l1((YYConstraintLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static l1 c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static l1 d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_post_publish_guide, r3, false);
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
