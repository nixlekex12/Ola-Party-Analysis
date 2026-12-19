package com.yy.appbase.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes5.dex */
public final class d implements androidx.viewbinding.a {

    @NonNull
    private final YYRelativeLayout a;

    @NonNull
    public final YYRelativeLayout b;

    @NonNull
    public final YYTextView c;

    private d(@NonNull YYRelativeLayout r1, @NonNull YYRelativeLayout r2, @NonNull YYTextView r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static d a(@NonNull View r3) {
        YYRelativeLayout r0 = (YYRelativeLayout) r3;
        YYTextView r2 = (YYTextView) androidx.viewbinding.b.a(r3, R.id.tv_error);
        if (r2 == null) goto L7;
        return new d(r0, r0, r2);
    L7:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(R.id.tv_error)));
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
