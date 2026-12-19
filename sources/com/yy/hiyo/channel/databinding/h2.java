package com.yy.hiyo.channel.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;

/* JADX INFO: loaded from: classes7.dex */
public final class h2 implements androidx.viewbinding.a {

    @NonNull
    private final YYRelativeLayout a;

    @NonNull
    public final YYEditText b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYRelativeLayout d;

    private h2(@NonNull YYRelativeLayout r1, @NonNull YYEditText r2, @NonNull YYImageView r3, @NonNull YYRelativeLayout r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static h2 a(@NonNull View r3) {
        int r0 = R.id.ed_search;
        YYEditText r1 = (YYEditText) androidx.viewbinding.b.a(r3, R.id.ed_search);
        if (r1 == null) goto L9;
        r0 = R.id.iv_del;
        YYImageView r2 = (YYImageView) androidx.viewbinding.b.a(r3, R.id.iv_del);
        if (r2 == null) goto L9;
        YYRelativeLayout r4 = (YYRelativeLayout) r3;
        return new h2(r4, r1, r2, r4);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public YYRelativeLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
