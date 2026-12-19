package com.duowan.hiyo.dress.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes2.dex */
public final class r implements androidx.viewbinding.a {

    @NonNull
    private final ConstraintLayout a;

    @NonNull
    public final YYView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYTextView f;

    private r(@NonNull ConstraintLayout r1, @NonNull YYView r2, @NonNull YYTextView r3, @NonNull YYImageView r4, @NonNull YYTextView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static r a(@NonNull View r8) {
        int r0 = R.id.redDot;
        YYView r4 = (YYView) androidx.viewbinding.b.a(r8, R.id.redDot);
        if (r4 == null) goto L13;
        r0 = R.id.redNum;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.redNum);
        if (r5 == null) goto L13;
        r0 = R.id.rightIcon;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r8, R.id.rightIcon);
        if (r6 == null) goto L13;
        r0 = R.id.title;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.title);
        if (r7 == null) goto L13;
        return new r((ConstraintLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static r c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.dress_menu_item_holder, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public ConstraintLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
