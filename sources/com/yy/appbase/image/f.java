package com.yy.appbase.image;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.hiyo.grace.Grace;
import com.hiyo.grace.v1;
import com.hiyo.hgimage.HgImageLoader;
import com.hiyo.hgimage.q;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.imageloader.o;
import com.yy.base.utils.c1;
import com.yy.base.utils.d1;
import com.yy.base.utils.h0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class f {

    public static final class a implements com.hiyo.hgimage.c {
        a() {
        }

        @Override // com.hiyo.hgimage.c
        public void a(@NotNull String r3, @NotNull Bitmap r4) {
            Intrinsics.checkNotNullParameter(r3, "key");
            Intrinsics.checkNotNullParameter(r4, "bitmap");
            com.yy.base.imageloader.g.d(r3, new BitmapDrawable(com.yy.base.g.b.getResources(), r4));
        }

        @Override // com.hiyo.hgimage.c
        public void b(@NotNull String r2, @NotNull Drawable r3) {
            Intrinsics.checkNotNullParameter(r2, "key");
            Intrinsics.checkNotNullParameter(r3, "bitmap");
            if ((r3 instanceof BitmapDrawable) == false) goto L6;
            com.yy.base.imageloader.g.d(r2, (BitmapDrawable) r3);
            return;
        }

        @Override // com.hiyo.hgimage.c
        @Nullable
        public Drawable c(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "key");
            return com.yy.base.imageloader.g.k(r2);
        }

        @Override // com.hiyo.hgimage.c
        @Nullable
        public Bitmap d(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "key");
            BitmapDrawable r3 = com.yy.base.imageloader.g.k(r2);
            if (r3 != null) goto L5;
            return null;
        L5:
            return r3.getBitmap();
        }
    }

    public static final class b extends com.hiyo.hgimage.a {

        @NotNull
        private final e b;

        @NotNull
        private final g c;

        @NotNull
        private final d d;

        @NotNull
        private final ImageTransCodingServiceImpl e;

        @NotNull
        private final j f;
        final /* synthetic */ com.hiyo.hgimage.glide.monitor.a g;

        b(com.hiyo.hgimage.glide.monitor.a r1) {
            this.g = r1;
            this.b = new e();
            this.c = new g();
            this.d = new d();
            this.e = new ImageTransCodingServiceImpl();
            this.f = new j();
        }

        @Override // com.hiyo.hgimage.a, com.hiyo.hgimage.glide.k
        public boolean a() {
            return com.yy.base.g.f;
        }

        @Override // com.hiyo.hgimage.glide.k
        @Nullable
        public com.hiyo.hgimage.glide.l b() {
            return this.f;
        }

        @Override // com.hiyo.hgimage.glide.k
        public boolean c() {
            if (com.yy.base.g.e == 1) goto L7;
            return false;
        L7:
            return true;
        }

        @Override // com.hiyo.hgimage.glide.k
        @NotNull
        public com.hiyo.hgimage.glide.i d() {
            return this.d;
        }

        @Override // com.hiyo.hgimage.glide.k
        @Nullable
        public com.hiyo.hgimage.glide.m f() {
            return this.b;
        }

        @Override // com.hiyo.hgimage.glide.k
        @NotNull
        public Context getContext() {
            Context r0 = com.yy.base.g.b;
            Intrinsics.checkNotNullExpressionValue(r0, "sApplicationContext");
            return r0;
        }

        @Override // com.hiyo.hgimage.a
        @Nullable
        public com.hiyo.hgimage.glide.monitor.a h() {
            return this.g;
        }

        @Override // com.hiyo.hgimage.a
        public int k() {
            return d1.l("image_loader_retry_times", 1);
        }

        @Override // com.hiyo.hgimage.a
        @Nullable
        public q l() {
            return this.e;
        }

        @Override // com.hiyo.hgimage.a, com.hiyo.hgimage.glide.k
        @NotNull
        public com.hiyo.hgimage.glide.j logger() {
            return this.c;
        }

        @Override // com.hiyo.hgimage.a
        public boolean m(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
            return o.r(r2);
        }
    }

    public static final class c implements com.hiyo.hgimage.grace.c {
        c() {
        }

        @Override // com.hiyo.hgimage.grace.c
        @Nullable
        public com.hiyo.hgimage.grace.c.a a() {
            return new i();
        }

        @Override // com.hiyo.hgimage.grace.c
        @NotNull
        public Grace b() {
            Grace r0 = com.yy.base.okhttp.g.r();
            Intrinsics.checkNotNullExpressionValue(r0, "getGrace()");
            return r0;
        }

        @Override // com.hiyo.hgimage.grace.c
        @Nullable
        public v1 c() {
            return new ImageRetryStrategy();
        }
    }

    static {
    }

    private static final void a(com.hiyo.hgimage.glide.monitor.a r1) {
        b r0 = new b(r1);
        r0.n(new a());
        HgImageLoader.j(r0);
    }

    private static final void b() {
        com.hiyo.hgimage.grace.b.a.a(new c());
    }

    public static final void c() {
        a(d());
        b();
    }

    private static final com.hiyo.hgimage.glide.monitor.a d() {
        if (c1.b() == false) goto L5;
        return null;
    L5:
        boolean r3 = false;
        if (kotlin.ranges.l.l(new IntRange(0, 100), Random.Default) <= d1.l("image_stat_sampling", 90)) goto L8;
        r3 = true;
    L8:
        if (r3 == false) goto L10;
        r3 = h0.a.c();
    L10:
        if (r3 == true) goto L13;
        return null;
    L13:
        return new h();
    }
}
