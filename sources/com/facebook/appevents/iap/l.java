package com.facebook.appevents.iap;

import androidx.annotation.RestrictTo;
import java.lang.reflect.Method;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
@RestrictTo
public final class l {

    @NotNull
    public static final a g = null;

    @Nullable
    private static l h;

    @NotNull
    private static final AtomicBoolean i = null;

    @NotNull
    private final Class<?> a;

    @NotNull
    private final Class<?> b;

    @NotNull
    private final Method c;

    @NotNull
    private final Method d;

    @NotNull
    private final Method e;

    @NotNull
    private final Method f;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        private final void a() {
            Class<?> r2 = m.a("com.android.billingclient.api.SkuDetailsParams");
            Class<?> r3 = m.a("com.android.billingclient.api.SkuDetailsParams$Builder");
            if (r2 == null) goto L14;
            if (r3 == null) goto L18;
            Method r4 = m.d(r2, "newBuilder", new Class[0]);
            Method r5 = m.d(r3, "setType", new Class[]{String.class});
            Method r6 = m.d(r3, "setSkusList", new Class[]{List.class});
            Method r7 = m.d(r3, "build", new Class[0]);
            if (r4 == null) goto L15;
            if (r5 == null) goto L16;
            if (r6 == null) goto L17;
            if (r7 == null) goto L19;
            l.c(new l(r2, r3, r4, r5, r6, r7));
            return;
        L19:
            return;
        L17:
            return;
        L16:
            return;
        L15:
            return;
        L18:
            return;
        }

        @JvmStatic
        @Nullable
        public final l b() {
            if (l.a().get() == true) goto L5;
            a();
            l.a().set(true);
            return l.b();
        L5:
            return l.b();
        }
    }

    static {
        g = new a(null);
        i = new AtomicBoolean(false);
    }

    public l(@NotNull Class<?> r2, @NotNull Class<?> r3, @NotNull Method r4, @NotNull Method r5, @NotNull Method r6, @NotNull Method r7) {
        Intrinsics.checkNotNullParameter(r2, "skuDetailsParamsClazz");
        Intrinsics.checkNotNullParameter(r3, "builderClazz");
        Intrinsics.checkNotNullParameter(r4, "newBuilderMethod");
        Intrinsics.checkNotNullParameter(r5, "setTypeMethod");
        Intrinsics.checkNotNullParameter(r6, "setSkusListMethod");
        Intrinsics.checkNotNullParameter(r7, "buildMethod");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r7;
    }

    public static final /* synthetic */ AtomicBoolean a() {
        if (com.facebook.internal.instrument.crashshield.a.d(l.class) == false) goto L10;
        return null;
    L10:
        return i;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, l.class);
        return null;
    }

    public static final /* synthetic */ l b() {
        if (com.facebook.internal.instrument.crashshield.a.d(l.class) == false) goto L10;
        return null;
    L10:
        return h;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, l.class);
        return null;
    }

    public static final /* synthetic */ void c(l r2) {
        if (com.facebook.internal.instrument.crashshield.a.d(l.class) == false) goto L10;
        return;
    L10:
        h = r2;     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, l.class);
    }

    @Nullable
    public final Object d(@Nullable String r8, @Nullable List<String> r9) {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L19;
        return null;
    L19:
        m r0 = m.a;     // Catch: Throwable -> L16
        Object r1 = m.e(this.a, this.c, null, new Object[0]);     // Catch: Throwable -> L16
        if (r1 != null) goto L8;
        return null;
    L8:
        Object r10 = m.e(this.b, this.d, r1, new Object[]{r8});     // Catch: Throwable -> L16
        if (r10 != null) goto L11;
        return null;
    L11:
        Object r11 = m.e(this.b, this.e, r10, new Object[]{r9});     // Catch: Throwable -> L16
        if (r11 == null) goto L21;
        return m.e(this.b, this.f, r11, new Object[0]);
    L21:
        return null;
    L16:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    }

    @NotNull
    public final Class<?> e() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L10;
        return null;
    L10:
        return this.a;
    L7:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    }
}
