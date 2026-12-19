package com.hiyo.hgimage.grace;

import com.bumptech.glide.load.data.j;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.model.g;
import com.bumptech.glide.load.model.n;
import com.bumptech.glide.load.model.o;
import com.bumptech.glide.load.model.r;
import java.io.InputStream;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements o<g, InputStream>, n<g, InputStream> {

    @NotNull
    public static final a a = null;

    @Nullable
    private static c b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final void a(@Nullable c r1) {
            b.e(r1);
        }
    }

    static {
        a = new a(null);
    }

    public b() {
    }

    public static final /* synthetic */ void e(c r0) {
        b = r0;
    }

    @Override // com.bumptech.glide.load.model.n
    public /* bridge */ /* synthetic */ n.a<InputStream> a(g r1, int r2, int r3, f r4) {
        return f(r1, r2, r3, r4);
    }

    @Override // com.bumptech.glide.load.model.n
    public /* bridge */ /* synthetic */ boolean b(g r1) {
        return g(r1);
    }

    @Override // com.bumptech.glide.load.model.o
    public void c() {
    }

    @Override // com.bumptech.glide.load.model.o
    @NotNull
    public n<g, InputStream> d(@NotNull r r2) {
        Intrinsics.checkNotNullParameter(r2, "multiFactory");
        return this;
    }

    @NotNull
    public n.a<InputStream> f(@NotNull g r1, int r2, int r3, @NotNull f r4) {
        Intrinsics.checkNotNullParameter(r1, "glideUrl");
        Intrinsics.checkNotNullParameter(r4, "options");
        c r5 = b;
        if (r5 != null) goto L8;
        Integer r6 = com.bumptech.glide.load.model.stream.a.b.c();
        if (r6 != null) goto L7;
        r6 = 2500;
    L7:
        com.bumptech.glide.load.data.d r7 = new j(r1, r6.intValue());
    L10:
        return new n.a(r1, r7);
    L8:
        r7 = new d(r1, r5);
        goto L10
    }

    public boolean g(@NotNull g r2) {
        Intrinsics.checkNotNullParameter(r2, "glideUrl");
        return true;
    }
}
