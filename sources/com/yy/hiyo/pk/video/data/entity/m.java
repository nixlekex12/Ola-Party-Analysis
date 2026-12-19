package com.yy.hiyo.pk.video.data.entity;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class m {

    @NotNull
    public static final a e = null;

    @Nullable
    private String a;

    @Nullable
    private String b;

    @Nullable
    private Long c;

    @Nullable
    private Long d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final m a(@Nullable m r4, @NotNull String r5, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r5, "owner");
            Intrinsics.checkNotNullParameter(r6, "other");
            m r0 = new m();
            Long r1 = null;
            if (r4 == null) goto L5;
            Long r2 = r4.c();
        L6:
            r0.g(r2);
            if (r4 == null) goto L9;
            r1 = r4.a();
        L9:
            r0.e(r1);
            r0.h(r5);
            r0.f(r6);
            return r0;
        L5:
            r2 = null;
            goto L6
        }

        @NotNull
        public final m b(@Nullable m r4, long r5, long r7) {
            m r0 = new m();
            String r1 = null;
            if (r4 == null) goto L5;
            String r2 = r4.d();
        L6:
            r0.h(r2);
            if (r4 == null) goto L9;
            r1 = r4.b();
        L9:
            r0.f(r1);
            r0.g(Long.valueOf(r5));
            r0.e(Long.valueOf(r7));
            return r0;
        L5:
            r2 = null;
            goto L6
        }
    }

    static {
        e = new a(null);
    }

    public m() {
    }

    @Nullable
    public final Long a() {
        return this.d;
    }

    @Nullable
    public final String b() {
        return this.b;
    }

    @Nullable
    public final Long c() {
        return this.c;
    }

    @Nullable
    public final String d() {
        return this.a;
    }

    public final void e(@Nullable Long r1) {
        this.d = r1;
    }

    public final void f(@Nullable String r1) {
        this.b = r1;
    }

    public final void g(@Nullable Long r1) {
        this.c = r1;
    }

    public final void h(@Nullable String r1) {
        this.a = r1;
    }
}
