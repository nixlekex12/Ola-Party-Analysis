package com.yy.hiyo.relation.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes9.dex */
public final class g implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final YYConstraintLayout c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    private g(@NonNull YYConstraintLayout r1, @NonNull RecycleImageView r2, @NonNull YYConstraintLayout r3, @NonNull RecycleImageView r4, @NonNull YYTextView r5, @NonNull YYTextView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static g a(@NonNull View r9) {
        int r0 = R.id.arrowIv;
        RecycleImageView r4 = (RecycleImageView) androidx.viewbinding.b.a(r9, R.id.arrowIv);
        if (r4 == null) goto L13;
        YYConstraintLayout r5 = (YYConstraintLayout) r9;
        r0 = R.id.iconIv;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r9, R.id.iconIv);
        if (r6 == null) goto L13;
        r0 = R.id.redDotText;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.redDotText);
        if (r7 == null) goto L13;
        r0 = R.id.titleTv;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.titleTv);
        if (r8 == null) goto L13;
        return new g(r5, r4, r5, r6, r7, r8);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static g c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.im_new_add_friend_type_item, r3, false);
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
