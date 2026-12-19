package com.yy.framework.core.ui;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class h0 {
    private boolean a;

    public static final class a {
        private boolean a;

        public a() {
        }

        @NotNull
        public final h0 a() {
            return new h0(this, null);
        }

        public final boolean b() {
            return this.a;
        }

        @NotNull
        public final a c(boolean r1) {
            this.a = r1;
            return this;
        }
    }

    public h0() {
    }

    private h0(a r1) {
        this.a = r1.b();
    }

    public /* synthetic */ h0(a r1, DefaultConstructorMarker r2) {
        this(r1);
    }

    public final boolean a() {
        return this.a;
    }
}
