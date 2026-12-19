package com.yy.hiyo.emotion.base.container.page;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class c {
    private final int a;

    @NotNull
    private final String b;

    @NotNull
    private final e c;

    @NotNull
    private String d;

    @SourceDebugExtension
    public static final class a {

        @Nullable
        private Integer a;

        @NotNull
        private String b;
        private e c;

        @NotNull
        private String d;

        public a() {
            this.b = "";
            this.d = "";
        }

        @NotNull
        public final c a() {
            Integer r1 = this.a;
            if (r1 == null) goto L10;
            int r2 = r1.intValue();
            String r3 = this.b;
            e r4 = this.c;
            if (r4 != null) goto L7;
            Intrinsics.x("viewInstantiateListener");
            r4 = null;
        L7:
            c r0 = new c(r2, r3, r4);
            r0.e(this.d);
            return r0;
        L10:
            throw new IllegalStateException("tabIconDrawable is required".toString());
        }

        @NotNull
        public final a b(int r1) {
            this.a = Integer.valueOf(r1);
            return this;
        }

        @NotNull
        public final a c(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "tabIconUrl");
            this.b = r2;
            return this;
        }

        @NotNull
        public final a d(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "tabId");
            this.d = r2;
            return this;
        }

        @NotNull
        public final a e(@NotNull e r2) {
            Intrinsics.checkNotNullParameter(r2, "viewInstantiateListener");
            this.c = r2;
            return this;
        }
    }

    public c(int r2, @NotNull String r3, @NotNull e r4) {
        Intrinsics.checkNotNullParameter(r3, "tabIconUrl");
        Intrinsics.checkNotNullParameter(r4, "viewInstantiateListener");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = "";
    }

    @NotNull
    public final String a() {
        return this.d;
    }

    public final int b() {
        return this.a;
    }

    @NotNull
    public final String c() {
        return this.b;
    }

    @NotNull
    public final e d() {
        return this.c;
    }

    public final void e(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.d = r2;
    }

    @NotNull
    public String toString() {
        return "PageEntity(tabIconDrawable=" + this.a + ", tabIconUrl='" + this.b + "', viewInstantiateListener=" + this.c + ')';
    }
}
