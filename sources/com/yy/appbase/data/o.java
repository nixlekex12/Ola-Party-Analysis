package com.yy.appbase.data;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public class o {

    @NotNull
    private final String a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;

    @NotNull
    private final com.yy.appbase.callback.e d;

    @SourceDebugExtension
    public static final class a {

        @NotNull
        private String a;

        @NotNull
        private String b;

        @NotNull
        private String c;
        private com.yy.appbase.callback.e d;

        public a() {
            this.a = "";
            this.b = "0";
            this.c = "";
        }

        @NotNull
        public final o a() {
            String r1 = this.a;
            String r2 = this.b;
            String r3 = this.c;
            com.yy.appbase.callback.e r4 = this.d;
            if (r4 != null) goto L6;
            Intrinsics.x("viewInstantiateListener");
            r4 = null;
        L6:
            return new o(r1, r2, r3, r4);
        }

        @NotNull
        public final a b(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "type");
            this.b = r2;
            return this;
        }

        @NotNull
        public final a c(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "tittle");
            this.a = r2;
            return this;
        }

        @NotNull
        public final a d(@NotNull com.yy.appbase.callback.e r2) {
            Intrinsics.checkNotNullParameter(r2, "viewInstantiateListener");
            this.d = r2;
            return this;
        }
    }

    public o(@NotNull String r2, @NotNull String r3, @NotNull String r4, @NotNull com.yy.appbase.callback.e r5) {
        Intrinsics.checkNotNullParameter(r2, "tittle");
        Intrinsics.checkNotNullParameter(r3, "tabType");
        Intrinsics.checkNotNullParameter(r4, "jumpUrl");
        Intrinsics.checkNotNullParameter(r5, "viewInstantiateListener");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    @NotNull
    public final String a() {
        return this.b;
    }

    @NotNull
    public final String b() {
        return this.a;
    }

    @NotNull
    public final com.yy.appbase.callback.e c() {
        return this.d;
    }
}
