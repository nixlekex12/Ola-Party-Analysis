package com.yy.hiyo.channel.base.service;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class v {

    @NotNull
    public static final a b = null;
    private final int a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new a(null);
    }

    public v() {
        this(0, 1, null);
    }

    public v(int r1) {
        this.a = r1;
    }

    public /* synthetic */ v(int r1, int r2, DefaultConstructorMarker r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = 0;
    L5:
        this(r1);
    }

    public int a() {
        return this.a;
    }

    public abstract void b(@NotNull Function0<Unit> r1);
}
