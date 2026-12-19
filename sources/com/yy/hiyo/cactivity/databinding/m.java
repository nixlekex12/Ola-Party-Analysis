package com.yy.hiyo.cactivity.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class m implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYLinearLayout b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYLinearLayout d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    private m(@NonNull YYConstraintLayout r1, @NonNull YYLinearLayout r2, @NonNull YYImageView r3, @NonNull YYLinearLayout r4, @NonNull YYTextView r5, @NonNull YYTextView r6, @NonNull YYTextView r7, @NonNull YYTextView r8) {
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
    public static m a(@NonNull View r11) {
        int r0 = R.id.createBtn;
        YYLinearLayout r4 = (YYLinearLayout) androidx.viewbinding.b.a(r11, R.id.createBtn);
        if (r4 == null) goto L19;
        r0 = R.id.ivEmpty;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r11, R.id.ivEmpty);
        if (r5 == null) goto L19;
        r0 = R.id.toHallLayout;
        YYLinearLayout r6 = (YYLinearLayout) androidx.viewbinding.b.a(r11, R.id.toHallLayout);
        if (r6 == null) goto L19;
        r0 = R.id.tvCreate;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.tvCreate);
        if (r7 == null) goto L19;
        r0 = R.id.tvDesc;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.tvDesc);
        if (r8 == null) goto L19;
        r0 = R.id.tvTitle;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.tvTitle);
        if (r9 == null) goto L19;
        r0 = R.id.tvToHall;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.tvToHall);
        if (r10 == null) goto L19;
        return new m((YYConstraintLayout) r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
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
