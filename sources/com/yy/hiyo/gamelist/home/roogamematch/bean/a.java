package com.yy.hiyo.gamelist.home.roogamematch.bean;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a {

    /* JADX INFO: renamed from: com.yy.hiyo.gamelist.home.roogamematch.bean.a$a, reason: collision with other inner class name */
    public static final class C1920a extends a {

        @NotNull
        public static final C1920a a = null;

        static {
            a = new C1920a();
        }

        private C1920a() {
            super(null);
        }
    }

    public static final class b extends a {

        @NotNull
        private final List<String> a;

        public b(@NotNull List<String> r2) {
            Intrinsics.checkNotNullParameter(r2, "gameIds");
            super(null);
            this.a = r2;
        }

        @NotNull
        public final List<String> a() {
            return this.a;
        }
    }

    private a() {
    }

    public /* synthetic */ a(DefaultConstructorMarker r1) {
        this();
    }
}
