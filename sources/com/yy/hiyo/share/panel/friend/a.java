package com.yy.hiyo.share.panel.friend;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class a {
    private final long a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;

    @NotNull
    private final String d;

    @NotNull
    private final AbstractC2338a e;
    private boolean f;

    /* JADX INFO: renamed from: com.yy.hiyo.share.panel.friend.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC2338a {

        /* JADX INFO: renamed from: com.yy.hiyo.share.panel.friend.a$a$a, reason: collision with other inner class name */
        public static final class C2339a extends AbstractC2338a {

            @NotNull
            public static final C2339a a = null;

            static {
                a = new C2339a();
            }

            private C2339a() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.share.panel.friend.a$a$b */
        public static final class b extends AbstractC2338a {

            @NotNull
            public static final b a = null;

            static {
                a = new b();
            }

            private b() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.share.panel.friend.a$a$c */
        public static final class c extends AbstractC2338a {

            @NotNull
            public static final c a = null;

            static {
                a = new c();
            }

            private c() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.share.panel.friend.a$a$d */
        public static final class d extends AbstractC2338a {

            @NotNull
            public static final d a = null;

            static {
                a = new d();
            }

            private d() {
                super(null);
            }
        }

        private AbstractC2338a() {
        }

        public /* synthetic */ AbstractC2338a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public a(long r2, @NotNull String r4, @NotNull String r5, @NotNull String r6, @NotNull AbstractC2338a r7) {
        Intrinsics.checkNotNullParameter(r4, "avatar");
        Intrinsics.checkNotNullParameter(r5, "name");
        Intrinsics.checkNotNullParameter(r6, "description");
        Intrinsics.checkNotNullParameter(r7, "onlineStatus");
        this.a = r2;
        this.b = r4;
        this.c = r5;
        this.d = r6;
        this.e = r7;
    }

    @NotNull
    public final String a() {
        return this.b;
    }

    @NotNull
    public final String b() {
        return this.d;
    }

    @NotNull
    public final String c() {
        return this.c;
    }

    @NotNull
    public final AbstractC2338a d() {
        return this.e;
    }

    public final long e() {
        return this.a;
    }

    public final boolean f() {
        return this.f;
    }

    public final void g(boolean r1) {
        this.f = r1;
    }
}
