package com.yy.report.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes10.dex */
public final class j implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    private j(@NonNull YYLinearLayout r1, @NonNull YYImageView r2, @NonNull YYTextView r3, @NonNull YYTextView r4, @NonNull YYTextView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static j a(@NonNull View r8) {
        int r0 = R.id.punish_img;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r8, R.id.punish_img);
        if (r4 == null) goto L13;
        r0 = R.id.tv_banned_content;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.tv_banned_content);
        if (r5 == null) goto L13;
        r0 = R.id.tv_banned_tittle;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.tv_banned_tittle);
        if (r6 == null) goto L13;
        r0 = R.id.tvOk;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.tvOk);
        if (r7 == null) goto L13;
        return new j((YYLinearLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static j c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_vip_unbanned_success_dialog, r3, false);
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
