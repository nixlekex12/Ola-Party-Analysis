package com.yy.framework.core.ui.svga;

import android.text.TextUtils;
import com.opensource.svgaplayer.z;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class SvgaLruCacheV2 implements com.yy.framework.core.ui.svga.b {

    @NotNull
    private final kotlin.j a;

    @NotNull
    private final androidx.collection.f<String, a> b;

    private static final class a {

        @NotNull
        private final z a;
        private final int b;

        public a(@NotNull z r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "svgaEntity");
            this.a = r2;
            this.b = r3;
        }

        public final int a() {
            return this.b;
        }

        @NotNull
        public final z b() {
            return this.a;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof a) == true) goto L8;
            return false;
        L8:
            a r6 = (a) r5;
            if (Intrinsics.c(this.a, r6.a) == true) goto L12;
            return false;
        L12:
            if (this.b == r6.b) goto L14;
            return false;
        L14:
            return true;
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + this.b;
        }

        @NotNull
        public String toString() {
            return "SvgaCacheItem(svgaEntity=" + this.a + ", size=" + this.b + ')';
        }
    }

    public static final class b extends androidx.collection.f<String, a> {
        b(int r1) {
            super(r1);
        }

        protected int a(@NotNull String r2, @NotNull a r3) {
            Intrinsics.checkNotNullParameter(r2, "key");
            Intrinsics.checkNotNullParameter(r3, "value");
            return r3.a();
        }

        @Override // androidx.collection.f
        public /* bridge */ /* synthetic */ int sizeOf(String r1, a r2) {
            return a(r1, r2);
        }
    }

    public SvgaLruCacheV2() {
        this.a = kotlin.k.b(SvgaLruCacheV2$mSvgaCacheSize$2.INSTANCE);
        this.b = new b(c());
    }

    private final int c() {
        return ((Number) this.a.getValue()).intValue();
    }

    private final boolean d(z r5) {
        if (r5.C() == false) goto L5;
    L7:
        return false;
    L5:
        if (r5.r() <= 0) goto L7;
        return true;
    }

    @Override // com.yy.framework.core.ui.svga.b
    public void a() {
        Result.a r0 = Result.Companion;     // Catch: Throwable -> L4
        this.b.trimToSize(0);     // Catch: Throwable -> L4
        Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        Result.a r1 = Result.Companion;
        Result.m826constructorimpl(n.a(th));
    }

    @Override // com.yy.framework.core.ui.svga.b
    public void b(@Nullable String r4, @Nullable z r5) {
        if (TextUtils.isEmpty(r4) == true) goto L10;
        if (r5 != null) goto L6;
        return;
    L6:
        if (d(r5) == false) goto L12;
        androidx.collection.f<String, a> r0 = this.b;
        Intrinsics.e(r4);
        r0.put(r4, new a(r5, r5.r()));
        return;
    L12:
        return;
    }

    @Override // com.yy.framework.core.ui.svga.b
    @Nullable
    public z get(@Nullable String r3) {
        if (TextUtils.isEmpty(r3) == true) goto L10;
        androidx.collection.f<String, a> r0 = this.b;
        Intrinsics.e(r3);
        a r4 = r0.get(r3);
        if (r4 != null) goto L8;
        return null;
    L8:
        return r4.b();
    L10:
        return null;
    }
}
