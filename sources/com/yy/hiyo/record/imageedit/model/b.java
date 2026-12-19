package com.yy.hiyo.record.imageedit.model;

import android.graphics.Matrix;
import com.yy.base.utils.w0;
import com.yy.hiyo.record.data.h;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class b {

    @NotNull
    public static final a i = null;
    private static int j;

    @Nullable
    private com.yy.base.image.compress.a a;

    @Nullable
    private String b;

    @Nullable
    private C2270b c;

    @Nullable
    private C2270b d;

    @Nullable
    private h e;

    @Nullable
    private C2270b f;
    private int g;
    private int h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final int a() {
            return b.a();
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.record.imageedit.model.b$b, reason: collision with other inner class name */
    public static final class C2270b extends com.yy.base.image.compress.a {
        private int k;
        private boolean l;

        @Nullable
        private Matrix m;

        public C2270b() {
            this.k = 1;
        }

        public final int a() {
            return this.k;
        }

        public final boolean b() {
            return this.l;
        }

        @Nullable
        public final Matrix c() {
            return this.m;
        }

        public final void d(int r1) {
            this.k = r1;
        }

        public final void e(boolean r1) {
            this.l = r1;
        }

        public final void f(@Nullable Matrix r1) {
            this.m = r1;
        }

        @Override // com.yy.base.image.compress.a
        @NotNull
        public String toString() {
            return super.toString() + "radio=" + this.k;
        }
    }

    static {
        i = new a(null);
        j = w0.i();
    }

    public b() {
        this.e = new com.yy.hiyo.record.data.b();
        this.g = 100;
        this.h = -1;
    }

    public static final /* synthetic */ int a() {
        return j;
    }

    @Nullable
    public final C2270b b() {
        return this.d;
    }

    public final int c() {
        return this.h;
    }

    @Nullable
    public final C2270b d() {
        return this.f;
    }

    @Nullable
    public final h e() {
        return this.e;
    }

    @Nullable
    public final com.yy.base.image.compress.a f() {
        return this.a;
    }

    @Nullable
    public final C2270b g() {
        return this.c;
    }

    public final int h() {
        return this.g;
    }

    @Nullable
    public final String i() {
        return this.b;
    }

    public final void j(@Nullable C2270b r1) {
        this.d = r1;
    }

    public final void k(int r1) {
        this.h = r1;
    }

    public final void l(@Nullable C2270b r1) {
        this.f = r1;
    }

    public final void m(@Nullable h r1) {
        this.e = r1;
    }

    public final void n(@Nullable com.yy.base.image.compress.a r1) {
        this.a = r1;
    }

    public final void o(@Nullable C2270b r1) {
        this.c = r1;
    }

    public final void p(int r1) {
        this.g = r1;
    }

    public final void q(@Nullable String r1) {
        this.b = r1;
    }

    @NotNull
    public String toString() {
        return "EditImageInfo(originImgInfo=" + this.a + ')';
    }
}
