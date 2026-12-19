package com.yy.im.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;

/* JADX INFO: loaded from: classes9.dex */
public final class f implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    private f(@NonNull YYConstraintLayout r1) {
        this.a = r1;
    }

    @NonNull
    public static f a(@NonNull View r1) {
        if (r1 == null) goto L6;
        return new f((YYConstraintLayout) r1);
    L6:
        throw new NullPointerException("rootView");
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
