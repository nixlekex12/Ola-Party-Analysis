package com.yy.base.bridge;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class a {
    private final boolean a;
    private final boolean b;

    @Nullable
    private final d c;

    /* JADX INFO: renamed from: com.yy.base.bridge.a$a, reason: collision with other inner class name */
    public static final class C0799a {
        private boolean a;
        private boolean b;

        @Nullable
        private d c;

        public C0799a() {
        }

        @NotNull
        public final a a() {
            return new a(this.a, this.b, this.c);
        }

        @NotNull
        public final C0799a b(boolean r1) {
            this.a = r1;
            return this;
        }

        @NotNull
        public final C0799a c(@NotNull d r2) {
            Intrinsics.checkNotNullParameter(r2, "externalConfig");
            this.c = r2;
            return this;
        }

        @NotNull
        public final C0799a d(boolean r1) {
            this.b = r1;
            return this;
        }
    }

    public a(boolean r1, boolean r2, @Nullable d r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    public final boolean a() {
        return this.a;
    }

    @Nullable
    public final d b() {
        return this.c;
    }

    public final boolean c() {
        return this.b;
    }
}
