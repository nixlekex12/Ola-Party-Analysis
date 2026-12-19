package com.yy.hiyo.channel.creator.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import com.yy.base.memoryrecycle.views.YYLinearLayout;

/* JADX INFO: loaded from: classes7.dex */
public final class x implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    private x(@NonNull YYLinearLayout r1) {
        this.a = r1;
    }

    @NonNull
    public static x a(@NonNull View r1) {
        if (r1 == null) goto L6;
        return new x((YYLinearLayout) r1);
    L6:
        throw new NullPointerException("rootView");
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
