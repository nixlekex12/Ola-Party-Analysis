package com.yy.hiyo.cactivity.base.param;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    @NotNull
    public static final C1181a d = null;

    @NotNull
    private String a;
    private int b;
    private boolean c;

    /* JADX INFO: renamed from: com.yy.hiyo.cactivity.base.param.a$a, reason: collision with other inner class name */
    public static final class C1181a {
        private C1181a() {
        }

        public /* synthetic */ C1181a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new C1181a(null);
    }

    public a(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        this.a = r2;
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    public final boolean b() {
        return this.c;
    }

    public final int c() {
        return this.b;
    }

    public final void d(boolean r1) {
        this.c = r1;
    }

    public final void e(int r1) {
        this.b = r1;
    }
}
