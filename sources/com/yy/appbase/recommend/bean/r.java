package com.yy.appbase.recommend.bean;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class r {

    @NotNull
    public static final a f = null;

    @NotNull
    private final String a;
    private final int b;
    private final boolean c;

    @NotNull
    private List<p> d;
    private int e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        f = new a(null);
    }

    public r(@NotNull String r2, int r3, boolean r4, @NotNull List<p> r5) {
        Intrinsics.checkNotNullParameter(r2, "name");
        Intrinsics.checkNotNullParameter(r5, "tabs");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = -1;
    }

    public final boolean a() {
        return this.c;
    }

    @NotNull
    public final String b() {
        return this.a;
    }

    @NotNull
    public final List<p> c() {
        return this.d;
    }

    public final int d() {
        return this.b;
    }

    public final void e(int r1) {
        this.e = r1;
    }

    @NotNull
    public String toString() {
        return "TopTab(name='" + this.a + "', type=" + this.b + ", default=" + this.c + ", tas=" + this.d + ')';
    }
}
