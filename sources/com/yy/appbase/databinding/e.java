package com.yy.appbase.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Guideline;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes5.dex */
public final class e implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYConstraintLayout c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final Guideline f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final RecycleImageView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    private e(@NonNull YYConstraintLayout r1, @NonNull YYTextView r2, @NonNull YYConstraintLayout r3, @NonNull RecycleImageView r4, @NonNull Guideline r5, @NonNull YYTextView r6, @NonNull RecycleImageView r7, @NonNull YYTextView r8, @NonNull YYTextView r9) {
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
    public static e a(@NonNull View r12) {
        int r0 = R.id.cancelBtn;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.cancelBtn);
        if (r4 == null) goto L21;
        r0 = R.id.content;
        YYConstraintLayout r5 = (YYConstraintLayout) androidx.viewbinding.b.a(r12, R.id.content);
        if (r5 == null) goto L21;
        r0 = R.id.contentIcon;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r12, R.id.contentIcon);
        if (r6 == null) goto L21;
        r0 = R.id.midline;
        Guideline r7 = (Guideline) androidx.viewbinding.b.a(r12, R.id.midline);
        if (r7 == null) goto L21;
        r0 = R.id.okBtn;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.okBtn);
        if (r8 == null) goto L21;
        r0 = R.id.topRightCloseBtn;
        RecycleImageView r9 = (RecycleImageView) androidx.viewbinding.b.a(r12, R.id.topRightCloseBtn);
        if (r9 == null) goto L21;
        r0 = R.id.tv_content;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tv_content);
        if (r10 == null) goto L21;
        r0 = R.id.tv_title;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tv_title);
        if (r11 == null) goto L21;
        return new e((YYConstraintLayout) r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static e c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static e d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_new_ok_cancell_dialog, r3, false);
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
