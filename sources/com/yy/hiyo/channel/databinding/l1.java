package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class l1 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    private l1(@NonNull YYConstraintLayout r1, @NonNull YYImageView r2, @NonNull YYImageView r3, @NonNull YYTextView r4, @NonNull YYTextView r5, @NonNull YYTextView r6, @NonNull YYTextView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static l1 a(@NonNull View r10) {
        int r0 = R.id.bg_icon1;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r10, R.id.bg_icon1);
        if (r4 == null) goto L17;
        r0 = R.id.bg_icon2;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r10, R.id.bg_icon2);
        if (r5 == null) goto L17;
        r0 = R.id.content_tv;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.content_tv);
        if (r6 == null) goto L17;
        r0 = R.id.content_two_tv;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.content_two_tv);
        if (r7 == null) goto L17;
        r0 = R.id.got_it_btn;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.got_it_btn);
        if (r8 == null) goto L17;
        r0 = R.id.tittle_tv;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.tittle_tv);
        if (r9 == null) goto L17;
        return new l1((YYConstraintLayout) r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static l1 c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static l1 d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_challenge_dialog, r3, false);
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
