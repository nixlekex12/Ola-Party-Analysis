package com.joyy.hagorpc.internal;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class d0 {

    @NotNull
    public static final a e = null;

    @NotNull
    private byte[] a;

    @Nullable
    private com.joyy.hagorpc.a0 b;

    @NotNull
    private List<? extends com.joyy.hagorpc.n> c;

    @NotNull
    private List<? extends com.joyy.hagorpc.n> d;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final d0 a() {
            return new d0(null);
        }
    }

    static {
        e = new a(null);
    }

    private d0() {
        this.a = new byte[0];
        this.c = kotlin.collections.r.m();
        this.d = kotlin.collections.r.m();
    }

    public /* synthetic */ d0(DefaultConstructorMarker r1) {
        this();
    }

    @Nullable
    public final com.joyy.hagorpc.a0 a() {
        return this.b;
    }

    @NotNull
    public final byte[] b() {
        return this.a;
    }

    @NotNull
    public final List<com.joyy.hagorpc.n> c() {
        return this.d;
    }

    @NotNull
    public final List<com.joyy.hagorpc.n> d() {
        return this.c;
    }

    public final void e() {
    }

    public final void f(@Nullable com.joyy.hagorpc.a0 r1) {
        this.b = r1;
    }

    public final void g(@NotNull byte[] r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }

    public final void h(@NotNull List<? extends com.joyy.hagorpc.n> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.d = r2;
    }

    public final void i(@NotNull List<? extends com.joyy.hagorpc.n> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }

    @NotNull
    public String toString() {
        return "NotifyAction(payloadSize=" + this.a.length + ", extra=" + this.b + ", uiObserverSize=" + this.c.size() + ", threadObserverSize=" + this.d.size() + ')';
    }
}
