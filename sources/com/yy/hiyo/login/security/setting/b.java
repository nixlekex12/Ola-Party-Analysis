package com.yy.hiyo.login.security.setting;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b {

    @NotNull
    private final String a;

    public static final class a extends b {

        @NotNull
        public static final a b = null;

        static {
            b = new a();
        }

        private a() {
            super("0", null);
        }
    }

    private b(String r1) {
        this.a = r1;
    }

    public /* synthetic */ b(String r1, DefaultConstructorMarker r2) {
        this(r1);
    }
}
