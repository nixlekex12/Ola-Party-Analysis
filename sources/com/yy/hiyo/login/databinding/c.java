package com.yy.hiyo.login.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final YYLinearLayout b;

    @NonNull
    public final YYLinearLayout c;

    private c(@NonNull YYLinearLayout r1, @NonNull YYLinearLayout r2, @NonNull YYLinearLayout r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static c a(@NonNull View r3) {
        int r0 = R.id.ll_login_other_way_container;
        YYLinearLayout r1 = (YYLinearLayout) androidx.viewbinding.b.a(r3, R.id.ll_login_other_way_container);
        if (r1 == null) goto L9;
        r0 = R.id.ll_login_other_way_tips;
        YYLinearLayout r2 = (YYLinearLayout) androidx.viewbinding.b.a(r3, R.id.ll_login_other_way_tips);
        if (r2 == null) goto L9;
        return new c((YYLinearLayout) r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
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
