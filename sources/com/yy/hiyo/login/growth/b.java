package com.yy.hiyo.login.growth;

import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    @Nullable
    private WeakReference<ViewGroup> a;

    @Nullable
    public final ViewGroup a() {
        WeakReference<ViewGroup> r0 = this.a;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.get();
    }
}
