package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class f1 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYLinearLayout c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    private f1(@NonNull View r1, @NonNull YYImageView r2, @NonNull YYLinearLayout r3, @NonNull YYTextView r4, @NonNull YYTextView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static f1 a(@NonNull View r8) {
        int r0 = R.id.ivIcon;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r8, R.id.ivIcon);
        if (r4 == null) goto L13;
        r0 = R.id.llPostBtn;
        YYLinearLayout r5 = (YYLinearLayout) androidx.viewbinding.b.a(r8, R.id.llPostBtn);
        if (r5 == null) goto L13;
        r0 = R.id.tvGuide;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.tvGuide);
        if (r6 == null) goto L13;
        r0 = R.id.tvPostBtn;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.tvPostBtn);
        if (r7 == null) goto L13;
        return new f1(r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static f1 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_no_data_with_post_btn, r2);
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
