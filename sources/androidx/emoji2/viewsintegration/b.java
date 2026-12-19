package androidx.emoji2.viewsintegration;

import android.annotation.SuppressLint;
import android.text.Editable;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.emoji2.text.k;

/* JADX INFO: loaded from: classes.dex */
final class b extends Editable.Factory {
    private static final Object a = null;

    @GuardedBy
    private static volatile Editable.Factory b;

    @Nullable
    private static Class<?> c;

    static {
        a = new Object();
    }

    @SuppressLint({"PrivateApi"})
    private b() {
        c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, b.class.getClassLoader());     // Catch: Throwable -> L5
        return;
    }

    public static Editable.Factory getInstance() {
        if (b != null) goto L15;
        Object r0 = a;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (b != null) goto L9;
        b = new b();     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return b;
    }

    @Override // android.text.Editable.Factory
    public Editable newEditable(@NonNull CharSequence r2) {
        Class<?> r0 = c;
        if (r0 == null) goto L7;
        return k.c(r0, r2);
    L7:
        return super.newEditable(r2);
    }
}
