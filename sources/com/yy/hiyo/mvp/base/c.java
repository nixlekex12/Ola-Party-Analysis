package com.yy.hiyo.mvp.base;

import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements androidx.lifecycle.n {

    @NotNull
    public static final a b = null;

    @NotNull
    private static final c c = null;

    @NotNull
    private final x a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @NotNull
        public final androidx.lifecycle.n a() {
            return c.a();
        }
    }

    static {
        b = new a(null);
        c = new c(new x(null, 1, null));
    }

    public c(@NotNull x r2) {
        Intrinsics.checkNotNullParameter(r2, "owner");
        this.a = r2;
        r2.E0(Lifecycle.Event.ON_START);
        r2.E0(Lifecycle.Event.ON_RESUME);
    }

    public static final /* synthetic */ c a() {
        return c;
    }

    @JvmStatic
    @NotNull
    public static final androidx.lifecycle.n b() {
        return b.a();
    }

    @Override // androidx.lifecycle.n
    @NonNull
    @NotNull
    public Lifecycle getLifecycle() {
        return this.a.getLifecycle();
    }
}
