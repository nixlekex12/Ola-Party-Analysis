package com.yy.hiyo.component.publicscreen.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes5.dex */
public final class h implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final CircleImageView b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    private h(@NonNull YYLinearLayout r1, @NonNull CircleImageView r2, @NonNull RecycleImageView r3, @NonNull YYTextView r4, @NonNull YYTextView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static h a(@NonNull View r8) {
        int r0 = R.id.iv_c_head;
        CircleImageView r4 = (CircleImageView) androidx.viewbinding.b.a(r8, R.id.iv_c_head);
        if (r4 == null) goto L13;
        r0 = R.id.iv_follow;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r8, R.id.iv_follow);
        if (r5 == null) goto L13;
        r0 = R.id.tv_followed;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.tv_followed);
        if (r6 == null) goto L13;
        r0 = R.id.tv_nick;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.tv_nick);
        if (r7 == null) goto L13;
        return new h((YYLinearLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static h c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_follow_back_msg, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYLinearLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
