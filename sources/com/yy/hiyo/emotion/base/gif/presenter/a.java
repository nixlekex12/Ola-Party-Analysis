package com.yy.hiyo.emotion.base.gif.presenter;

import com.yy.hiyo.emotion.base.gif.bean.GifSet;
import com.yy.hiyo.emotion.base.gif.c;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public class a<T extends com.yy.hiyo.emotion.base.gif.c<?>> implements com.yy.hiyo.emotion.base.gif.b {

    @NotNull
    public static final C1812a g = null;

    @NotNull
    private final com.yy.hiyo.emotion.base.gif.provider.a a;

    @NotNull
    private final T b;
    private int c;

    @NotNull
    private String d;
    private boolean e;

    @NotNull
    private List<GifSet> f;

    /* JADX INFO: renamed from: com.yy.hiyo.emotion.base.gif.presenter.a$a, reason: collision with other inner class name */
    public static final class C1812a {
        private C1812a() {
        }

        public /* synthetic */ C1812a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        g = new C1812a(null);
    }

    public a(@NotNull com.yy.hiyo.emotion.base.gif.provider.a r2, @NotNull T r3) {
        Intrinsics.checkNotNullParameter(r2, "provider");
        Intrinsics.checkNotNullParameter(r3, "gifView");
        this.a = r2;
        this.b = r3;
        this.c = 45;
        this.d = "0";
        this.e = true;
        this.f = new ArrayList();
    }

    @NotNull
    public final List<GifSet> a() {
        return this.f;
    }

    public final boolean b() {
        return this.e;
    }

    @NotNull
    public final T c() {
        return this.b;
    }

    public final int d() {
        return this.c;
    }

    @NotNull
    public final String e() {
        return this.d;
    }

    @NotNull
    public final com.yy.hiyo.emotion.base.gif.provider.a f() {
        return this.a;
    }

    public final void g() {
        this.d = "0";
        this.f = new ArrayList();
    }

    public final void h(@NotNull List<GifSet> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.f = r2;
    }

    public final void i(boolean r1) {
        this.e = r1;
    }

    public final void j(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.d = r2;
    }

    public void k() {
        g();
    }
}
