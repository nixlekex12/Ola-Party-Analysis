package com.yy.im.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes9.dex */
public final class j implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYView d;

    @NonNull
    public final YYView f;

    @NonNull
    public final YYTextView g;

    private j(@NonNull YYConstraintLayout r1, @NonNull YYTextView r2, @NonNull YYTextView r3, @NonNull YYView r4, @NonNull YYView r5, @NonNull YYTextView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static j a(@NonNull View r9) {
        int r0 = R.id.acContent;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.acContent);
        if (r4 == null) goto L15;
        r0 = R.id.acTitle;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.acTitle);
        if (r5 == null) goto L15;
        r0 = R.id.bgDivideLine;
        YYView r6 = (YYView) androidx.viewbinding.b.a(r9, R.id.bgDivideLine);
        if (r6 == null) goto L15;
        r0 = R.id.bgView;
        YYView r7 = (YYView) androidx.viewbinding.b.a(r9, R.id.bgView);
        if (r7 == null) goto L15;
        r0 = R.id.moreTv;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.moreTv);
        if (r8 == null) goto L15;
        return new j((YYConstraintLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static j c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.im_mt_mask_ac_item, r3, false);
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
