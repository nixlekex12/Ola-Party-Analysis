package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYToolBar;
import com.yy.hiyo.bbs.bussiness.mixmodule.LikePostPage;

/* JADX INFO: loaded from: classes6.dex */
public final class p3 implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final LikePostPage b;

    @NonNull
    public final YYToolBar c;

    private p3(@NonNull YYLinearLayout r1, @NonNull LikePostPage r2, @NonNull YYToolBar r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static p3 a(@NonNull View r3) {
        int r0 = R.id.likePage;
        LikePostPage r1 = (LikePostPage) androidx.viewbinding.b.a(r3, R.id.likePage);
        if (r1 == null) goto L9;
        r0 = R.id.titleBar;
        YYToolBar r2 = (YYToolBar) androidx.viewbinding.b.a(r3, R.id.titleBar);
        if (r2 == null) goto L9;
        return new p3((YYLinearLayout) r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static p3 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.window_my_liked_post, r3, false);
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
