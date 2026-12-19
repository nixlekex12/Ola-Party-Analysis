package com.facebook.appevents;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.RestrictTo;
import com.facebook.AccessToken;
import java.math.BigDecimal;
import java.util.Currency;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
@RestrictTo
public final class c0 {

    @NotNull
    public static final a b = null;

    @NotNull
    private final o a;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @NotNull
        @JvmOverloads
        @RestrictTo
        public final c0 a(@Nullable Context r2, @Nullable String r3) {
            return new c0(r2, r3);
        }

        @JvmStatic
        @RestrictTo
        @NotNull
        public final c0 b(@NotNull String r2, @Nullable String r3, @Nullable AccessToken r4) {
            Intrinsics.checkNotNullParameter(r2, "activityName");
            return new c0(r2, r3, r4);
        }

        @JvmStatic
        @NotNull
        public final Executor c() {
            return o.c.h();
        }

        @JvmStatic
        @NotNull
        public final AppEventsLogger.FlushBehavior d() {
            return o.c.j();
        }

        @JvmStatic
        @Nullable
        public final String e() {
            return o.c.l();
        }

        @JvmStatic
        @RestrictTo
        public final void f(@NotNull Map<String, String> r2) {
            Intrinsics.checkNotNullParameter(r2, "ud");
            f0.g(r2);
        }
    }

    static {
        b = new a(null);
    }

    public c0(@Nullable Context r3) {
        this(new o(r3, null, null));
    }

    public c0(@Nullable Context r3, @Nullable String r4) {
        this(new o(r3, r4, null));
    }

    public c0(@NotNull o r2) {
        Intrinsics.checkNotNullParameter(r2, "loggerImpl");
        this.a = r2;
    }

    public c0(@NotNull String r2, @Nullable String r3, @Nullable AccessToken r4) {
        Intrinsics.checkNotNullParameter(r2, "activityName");
        this(new o(r2, r3, r4));
    }

    public final void a() {
        this.a.j();
    }

    public final void b(@NotNull Bundle r4) {
        Intrinsics.checkNotNullParameter(r4, "parameters");
        if ((r4.getInt("previous") & 2) == 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
    L9:
        this.a.o("fb_sdk_settings_changed", null, r4);
        return;
    L8:
        if (com.facebook.w.p() == true) goto L9;
        return;
    L5:
        r0 = false;
        goto L6
    }

    public final void c(@Nullable String r2, double r3, @Nullable Bundle r5) {
        if (com.facebook.w.p() == false) goto L6;
        this.a.k(r2, r3, r5);
        return;
    }

    public final void d(@Nullable String r2, @Nullable Bundle r3) {
        if (com.facebook.w.p() == false) goto L6;
        this.a.l(r2, r3);
        return;
    }

    public final void e(@Nullable String r2, @Nullable String r3) {
        this.a.n(r2, r3);
    }

    public final void f(@Nullable String r3) {
        if (com.facebook.w.p() == false) goto L6;
        this.a.o(r3, null, null);
        return;
    }

    public final void g(@Nullable String r3, @Nullable Bundle r4) {
        if (com.facebook.w.p() == false) goto L6;
        this.a.o(r3, null, r4);
        return;
    }

    public final void h(@Nullable String r2, @Nullable Double r3, @Nullable Bundle r4) {
        if (com.facebook.w.p() == false) goto L6;
        this.a.o(r2, r3, r4);
        return;
    }

    public final void i(@Nullable String r2, @Nullable BigDecimal r3, @Nullable Currency r4, @Nullable Bundle r5) {
        if (com.facebook.w.p() == false) goto L6;
        this.a.p(r2, r3, r4, r5);
        return;
    }

    public final void j(@Nullable BigDecimal r2, @Nullable Currency r3, @Nullable Bundle r4) {
        if (com.facebook.w.p() == false) goto L6;
        this.a.r(r2, r3, r4);
        return;
    }
}
