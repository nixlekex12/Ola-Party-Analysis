package com.yy.hiyo.login.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class s implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYImageView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    private s(@NonNull YYConstraintLayout r1, @NonNull YYTextView r2, @NonNull YYImageView r3, @NonNull YYImageView r4, @NonNull YYTextView r5, @NonNull YYImageView r6, @NonNull YYTextView r7, @NonNull YYTextView r8, @NonNull YYTextView r9) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
        this.j = r9;
    }

    @NonNull
    public static s a(@NonNull View r12) {
        int r0 = R.id.btn_back;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.btn_back);
        if (r4 == null) goto L21;
        r0 = R.id.close;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r12, R.id.close);
        if (r5 == null) goto L21;
        r0 = R.id.copy_code;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r12, R.id.copy_code);
        if (r6 == null) goto L21;
        r0 = R.id.desc_service_code;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.desc_service_code);
        if (r7 == null) goto L21;
        r0 = R.id.image_submit_success;
        YYImageView r8 = (YYImageView) androidx.viewbinding.b.a(r12, R.id.image_submit_success);
        if (r8 == null) goto L21;
        r0 = R.id.query_method;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.query_method);
        if (r9 == null) goto L21;
        r0 = R.id.title;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.title);
        if (r10 == null) goto L21;
        r0 = R.id.title_service_code;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.title_service_code);
        if (r11 == null) goto L21;
        return new s((YYConstraintLayout) r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static s c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.login_change_bind_success, r3, false);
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
