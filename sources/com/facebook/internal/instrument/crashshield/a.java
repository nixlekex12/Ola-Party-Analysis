package com.facebook.internal.instrument.crashshield;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.VisibleForTesting;
import com.facebook.internal.instrument.InstrumentData;
import com.facebook.internal.instrument.b;
import com.facebook.w;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class a {

    @NotNull
    public static final a a = null;
    private static final Set<Object> b = null;
    private static boolean c;

    /* JADX INFO: renamed from: com.facebook.internal.instrument.crashshield.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class RunnableC0329a implements Runnable {
        final /* synthetic */ Throwable a;

        RunnableC0329a(Throwable r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.d(this) == false) goto L10;
            return;
        L10:
        L7:
            th = move-exception;
            a.b(th, this);
            return;
        L6:
            throw new RuntimeException(this.a);     // Catch: Throwable -> L7
        }
    }

    static {
        a = new a();
        b = Collections.newSetFromMap(new WeakHashMap());
    }

    private a() {
    }

    @JvmStatic
    public static final void a() {
        c = true;
    }

    @JvmStatic
    public static final void b(@Nullable Throwable r1, @NotNull Object r2) {
        Intrinsics.checkNotNullParameter(r2, "o");
        if (c == true) goto L5;
        return;
    L5:
        b.add(r2);
        if (w.p() == false) goto L8;
        b.c(r1);
        InstrumentData.a r3 = InstrumentData.a.a;
        InstrumentData.a.b(r1, InstrumentData.Type.CrashShield).g();
    L8:
        e(r1);
    }

    @JvmStatic
    @VisibleForTesting
    public static final boolean c() {
        return false;
    }

    @JvmStatic
    public static final boolean d(@NotNull Object r1) {
        Intrinsics.checkNotNullParameter(r1, "o");
        return b.contains(r1);
    }

    @JvmStatic
    @VisibleForTesting
    public static final void e(@Nullable Throwable r2) {
        if (c() == false) goto L6;
        new Handler(Looper.getMainLooper()).post(new RunnableC0329a(r2));
        return;
    }
}
