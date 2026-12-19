package com.yy.hiyo.channel.plugins.family.base;

import kotlin.jvm.internal.DefaultConstructorMarker;
import net.ihago.money.api.family.ChannelRoleType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class q {

    @NotNull
    public static final a g = null;
    private long a;
    private boolean b;
    private boolean c;

    @Nullable
    private c d;
    private int e;
    private long f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        g = new a(null);
    }

    public q() {
        this.c = true;
    }

    @Nullable
    public final c a() {
        return this.d;
    }

    public final boolean b() {
        return this.b;
    }

    public final boolean c() {
        return this.c;
    }

    public final long d() {
        return this.a;
    }

    public final long e() {
        return this.f;
    }

    public final boolean f() {
        if (this.b == true) goto L5;
    L7:
        return false;
    L5:
        if (this.e != ChannelRoleType.CRT_OWNER.getValue()) goto L7;
        return true;
    }

    public final void g(@Nullable c r1) {
        this.d = r1;
    }

    public final void h(boolean r1) {
        this.b = r1;
    }

    public final void i(boolean r1) {
        this.c = r1;
    }

    public final void j(int r1) {
        this.e = r1;
    }

    public final void k(long r1) {
        this.a = r1;
    }

    public final void l(long r1) {
        this.f = r1;
    }
}
