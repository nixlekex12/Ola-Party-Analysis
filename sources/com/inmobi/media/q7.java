package com.inmobi.media;

import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class q7 {

    @NotNull
    public static final a a = null;

    @NotNull
    public static final CopyOnWriteArrayList<WeakReference<rb>> b = null;

    public static final class a {
        public a() {
        }

        @JvmStatic
        public final void a(@Nullable rb r4) {
            if (r4 != null) goto L16;
            return;
        L16:
            Iterator<WeakReference<rb>> r0 = q7.b.iterator();     // Catch: Exception -> L13
        L5:
            if (r0.hasNext() == false) goto L24;
            WeakReference<rb> r1 = r0.next();     // Catch: Exception -> L13
            if (r1.get() == null) goto L11;
            if (Intrinsics.c(r1.get(), r4) == false) goto L5;
        L11:
            q7.b.remove(r1);     // Catch: Exception -> L13
            goto L5
        L24:
            return;
        L13:
            e = move-exception;
            w5.a.a(new g2(e));
        }

        @JvmStatic
        public final void b(@NotNull rb r3) {
            Intrinsics.checkNotNullParameter(r3, "logger");
            q7.b.add(new WeakReference(r3));
        }
    }

    static {
        a = new a();
        b = new CopyOnWriteArrayList();
    }
}
