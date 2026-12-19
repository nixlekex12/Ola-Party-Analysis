package com.yy.hiyo.bbs.bussiness.tag.tagdetail;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class k0 {
    private final boolean a;
    private final boolean b;
    private final boolean c;

    public static final class a extends k0 {
        public a(boolean r3, boolean r4) {
            super(r4, false, r3, null);
        }
    }

    public static final class b extends k0 {
        private final long d;

        @NotNull
        private final String e;
        private final boolean f;

        public b(long r2, @NotNull String r4, boolean r5, boolean r6, boolean r7, boolean r8) {
            Intrinsics.checkNotNullParameter(r4, "tagName");
            super(r7, r8, r6, null);
            this.d = r2;
            this.e = r4;
            this.f = r5;
        }

        @NotNull
        public final String d() {
            return this.e;
        }

        public final long e() {
            return this.d;
        }

        public final boolean f() {
            return this.f;
        }
    }

    private k0(boolean r1, boolean r2, boolean r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    public /* synthetic */ k0(boolean r1, boolean r2, boolean r3, DefaultConstructorMarker r4) {
        this(r1, r2, r3);
    }

    public final boolean a() {
        return this.b;
    }

    public final boolean b() {
        return this.c;
    }

    public final boolean c() {
        return this.a;
    }
}
