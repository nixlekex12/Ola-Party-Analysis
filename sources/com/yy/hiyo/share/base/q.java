package com.yy.hiyo.share.base;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public abstract class q {

    public static final class a extends q {

        @NotNull
        private final String a;

        public a(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "gid");
            super(null);
            this.a = r2;
        }

        @NotNull
        public final String a() {
            return this.a;
        }
    }

    private q() {
    }

    public /* synthetic */ q(DefaultConstructorMarker r1) {
        this();
    }
}
