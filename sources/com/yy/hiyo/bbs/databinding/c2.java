package com.yy.hiyo.bbs.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class c2 implements androidx.viewbinding.a {

    @NonNull
    private final YYFrameLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYTextView c;

    private c2(@NonNull YYFrameLayout r1, @NonNull YYTextView r2, @NonNull YYTextView r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static c2 a(@NonNull View r3) {
        int r0 = R.id.tvContent;
        YYTextView r1 = (YYTextView) androidx.viewbinding.b.a(r3, R.id.tvContent);
        if (r1 == null) goto L9;
        r0 = R.id.tvPost;
        YYTextView r2 = (YYTextView) androidx.viewbinding.b.a(r3, R.id.tvPost);
        if (r2 == null) goto L9;
        return new c2((YYFrameLayout) r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public YYFrameLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
