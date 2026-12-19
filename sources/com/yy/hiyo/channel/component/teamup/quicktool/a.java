package com.yy.hiyo.channel.component.teamup.quicktool;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    @NotNull
    public static final C1363a e = null;
    private final int a;

    @NotNull
    private final String b;
    private final int c;
    private final int d;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.teamup.quicktool.a$a, reason: collision with other inner class name */
    public static final class C1363a {
        private C1363a() {
        }

        public /* synthetic */ C1363a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        e = new C1363a(null);
    }

    public a(int r2, @NotNull String r3, int r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "name");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    public final int a() {
        return this.a;
    }

    public final int b() {
        return this.c;
    }

    @NotNull
    public final String c() {
        return this.b;
    }

    public final int d() {
        return this.d;
    }
}
