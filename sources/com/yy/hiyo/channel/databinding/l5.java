package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class l5 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYConstraintLayout b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYTextView d;

    private l5(@NonNull View r1, @NonNull YYConstraintLayout r2, @NonNull YYImageView r3, @NonNull YYTextView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static l5 a(@NonNull View r4) {
        int r0 = R.id.createBg;
        YYConstraintLayout r1 = (YYConstraintLayout) androidx.viewbinding.b.a(r4, R.id.createBg);
        if (r1 == null) goto L11;
        r0 = R.id.iv_create;
        YYImageView r2 = (YYImageView) androidx.viewbinding.b.a(r4, R.id.iv_create);
        if (r2 == null) goto L11;
        r0 = R.id.tv_create;
        YYTextView r3 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.tv_create);
        if (r3 == null) goto L11;
        return new l5(r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static l5 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.tab_to_create_channel, r2);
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
