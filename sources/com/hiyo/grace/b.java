package com.hiyo.grace;

import android.content.Context;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class b {

    @NotNull
    public static final b a = null;

    @Nullable
    private static WeakReference<Context> b;

    static {
        a = new b();
    }

    private b() {
    }

    @Nullable
    public final Context a() {
        WeakReference<Context> r0 = b;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.get();
    }

    public final void b(@Nullable Context r2) {
        if (r2 == null) goto L10;
        WeakReference<Context> r0 = b;
        if (r0 == null) goto L6;
        Context r1 = r0.get();
    L7:
        if (r1 != null) goto L11;
        b = new WeakReference(r2.getApplicationContext());
        return;
    L11:
        return;
    L6:
        r1 = null;
        goto L7
    }
}
