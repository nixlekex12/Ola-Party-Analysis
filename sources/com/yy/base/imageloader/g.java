package com.yy.base.imageloader;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.text.TextUtils;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.DataSource;
import com.hiyo.hgimage.HgImageLoader;
import com.hiyo.hgimage.api.ImageData;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.b1;
import com.yy.base.utils.d1;
import com.yy.base.utils.filestorage.FileOperatorQ;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.w1;
import com.yy.base.utils.x1;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import kotlin.Deprecated;

/* JADX INFO: loaded from: classes5.dex */
public class g {
    public static boolean a;
    private static volatile com.yy.base.imageloader.customcache.d b;
    private static volatile com.yy.base.imageloader.customcache.c c;
    private static volatile com.yy.base.imageloader.customcache.b d;
    private static volatile com.yy.base.imageloader.customcache.a e;
    private static volatile l f;
    private static com.bumptech.glide.load.engine.executor.a g;
    private static boolean h;
    private static volatile InterfaceC0809g i;
    private static volatile WeakReference<Context> j;
    static boolean k;

    class a implements com.yy.base.imageloader.c {
        a() {
        }

        @Override // com.yy.base.imageloader.c
        public boolean a(RecycleImageView r1) {
            return g.c(r1);
        }
    }

    class b implements com.hiyo.hgimage.api.g<Bitmap> {
        final /* synthetic */ String a;

        b(String r1) {
            this.a = r1;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NonNull Exception r1) {
        }

        /* JADX INFO: renamed from: onResourceReady, reason: avoid collision after fix types in other method */
        public void onResourceReady2(@Nullable Bitmap r2, boolean r3, @Nullable DataSource r4) {
            if (r2 == null) goto L5;
            g.d(this.a, new BitmapDrawable(g.r().getResources(), r2));
            return;
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(@Nullable Bitmap r1, boolean r2, @Nullable DataSource r3) {
            onResourceReady2(r1, r2, r3);
        }
    }

    class c implements com.hiyo.hgimage.api.g<Bitmap> {
        final /* synthetic */ File a;
        final /* synthetic */ e b;

        c(File r1, e r2) {
            this.a = r1;
            this.b = r2;
        }

        public static /* synthetic */ void a(e r0) {
            e(r0);
        }

        public static /* synthetic */ void b(e r0, Exception r1) {
            d(r0, r1);
        }

        public static /* synthetic */ void c(c r0, File r1, Bitmap r2, e r3) {
            r0.f(r1, r2, r3);
        }

        private static /* synthetic */ void d(e r0, Exception r1) {
            if (r0 == null) goto L5;
            r0.onFailed(r1);
            return;
        }

        private static /* synthetic */ void e(e r0) {
            if (r0 == null) goto L5;
            r0.onSuccess();
            return;
        }

        private /* synthetic */ void f(File r3, Bitmap r4, final e r5) {
            FileOutputStream r0 = null;
            FileOutputStream r1 = new FileOutputStream(r3);     // Catch: Throwable -> L11 Exception -> L13
            r4.compress(Bitmap.CompressFormat.PNG, 100, r1);     // Catch: Throwable -> L7 Exception -> L9
            u.W(new j(r5));     // Catch: Throwable -> L7 Exception -> L9
            r1.close();     // Catch: IOException -> L18
        L29:
            return;
        L9:
            e = e;
            r0 = r1;
        L14:
            onLoadFailed(e);     // Catch: Throwable -> L11
            if (r0 == null) goto L37;
            r0.close();     // Catch: IOException -> L18
            goto L29
        L37:
            return;
        L7:
            th = th;
            r0 = r1;
        L21:
            if (r0 != null) goto L27;
        L26:
            throw th;
        L27:
            r0.close();     // Catch: IOException -> L24
        L24:
            e = move-exception;
            e.printStackTrace();
        L18:
            e = move-exception;
            e.printStackTrace();
            return;
        L13:
            e = e;
        L11:
            th = th;
            goto L21
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@Nullable final Exception r3) {
            final e r0 = this.b;
            u.W(new h(r0, r3));
        }

        /* JADX INFO: renamed from: onResourceReady, reason: avoid collision after fix types in other method */
        public void onResourceReady2(final Bitmap r2, boolean r3, @Nullable DataSource r4) {
            if (r2 != null) goto L5;
            onLoadFailed(new Exception("bitmap is null"));
            return;
        L5:
            final File r5 = this.a;
            final e r6 = this.b;
            u.q(new i(this, r5, r2, r6));
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, @Nullable DataSource r3) {
            onResourceReady2(r1, r2, r3);
        }
    }

    public interface d extends com.hiyo.hgimage.api.g<Bitmap> {
        void onResourceReady(Bitmap r1);

        void onResourceReady(Bitmap r1, boolean r2, @Nullable DataSource r3);
    }

    public interface e {
        void onFailed(Exception r1);

        void onSuccess();
    }

    public interface f extends com.hiyo.hgimage.api.g<Drawable> {
    }

    /* JADX INFO: renamed from: com.yy.base.imageloader.g$g, reason: collision with other inner class name */
    public interface InterfaceC0809g {
        void a();
    }

    static {
        f = new l();
        h = false;
        k = false;
        j = new WeakReference(com.yy.base.g.b);
    }

    private static /* synthetic */ void A(e r2) {
        if (r2 == null) goto L5;
        r2.onFailed(new Exception("savePhotoSync fail, url or saveTo is null"));
        return;
    }

    private static /* synthetic */ void B(String r0, File r1, e r2) {
        y(r0, r1, r2);
    }

    public static void C(ImageView r1, String r2, int r3, int r4) {
        int r0 = Integer.MIN_VALUE;
        if (r3 != Integer.MIN_VALUE) goto L5;
        int r5 = Integer.MIN_VALUE;
    L6:
        if (r4 == Integer.MIN_VALUE) goto L9;
        r0 = w0.d(r4);
    L9:
        HgImageLoader.s(r(), r2).D(r5, r0).n(r1);
        return;
    L5:
        r5 = w0.d(r3);
        goto L6
    }

    public static void D(ImageView r1, String r2, int r3, int r4, int r5) {
        int r0 = Integer.MIN_VALUE;
        if (r3 != Integer.MIN_VALUE) goto L5;
        int r6 = Integer.MIN_VALUE;
    L6:
        if (r4 == Integer.MIN_VALUE) goto L9;
        r0 = w0.d(r4);
    L9:
        HgImageLoader.s(r(), r2).D(r6, r0).p(r5).n(r1);
        return;
    L5:
        r6 = w0.d(r3);
        goto L6
    }

    public static void E(ImageView r1, String r2, int r3, int r4, int r5, f r6) {
        HgImageLoader.s(r(), r2).D(r3, r4).p(r5).v(r6).n(r1);
    }

    public static void F(ImageView r1, String r2, int r3, int r4, Drawable r5) {
        HgImageLoader.s(r(), r2).D(r3, r4).q(r5).n(r1);
    }

    public static void G(ImageView r1, String r2, int r3, int r4, Drawable r5, Drawable r6, f r7) {
        int r0 = Integer.MIN_VALUE;
        if (r3 != Integer.MIN_VALUE) goto L5;
        int r8 = Integer.MIN_VALUE;
    L6:
        if (r4 == Integer.MIN_VALUE) goto L9;
        r0 = w0.d(r4);
    L9:
        HgImageLoader.s(r(), r2).D(r8, r0).q(r5).i(r6).v(r7).n(r1);
        return;
    L5:
        r8 = w0.d(r3);
        goto L6
    }

    public static void H(Context r0, String r1, com.hiyo.hgimage.api.g<Bitmap> r2) {
        t0(r0, r1, r2).y(t(), s()).m();
    }

    public static void I(Context r0, String r1, com.hiyo.hgimage.api.g<Bitmap> r2, int r3, int r4) {
        t0(r0, r1, r2).y(r3, r4).m();
    }

    public static void J(Context r0, String r1, com.hiyo.hgimage.api.g<Bitmap> r2, int r3, int r4, boolean r5) {
        t0(r0, r1, r2).y(r3, r4).F(r5).E(r5).m();
    }

    public static void K(ImageView r1, String r2, int r3) {
        if (r1 != null) goto L4;
        return;
    L4:
        f.o();
        L(r1, r2, r3, Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public static void L(ImageView r1, String r2, int r3, int r4, int r5) {
        if (r1 != null) goto L4;
        return;
    L4:
        f.o();
        HgImageLoader.r(r()).l(r2).y(r4, r5).a().p(r3).F(true).n(r1);
    }

    public static boolean M(ImageView r1, String r2, int r3) {
        return N(r1, r2, 25, r3);
    }

    public static boolean N(ImageView r2, String r3, int r4, int r5) {
        HgImageLoader.s(r(), r3).C(new com.bumptech.glide.load.resource.bitmap.e[]{new com.hiyo.hgimage.glide.transform.a(r4)}).p(r5).n(r2);
        return false;
    }

    public static void O(ImageView r3, String r4, byte[] r5) {
        HgImageLoader.r(r()).l(r4).A(new com.bumptech.glide.load.resource.bitmap.e[]{new com.hiyo.hgimage.glide.transform.a(25)}).H(r5).n(r3);
    }

    public static void P(ImageView r1, int r2) {
        HgImageLoader.r(r()).p(r2).n(r1);
    }

    @Deprecated
    @Deprecated
    public static void Q(ImageView r1, String r2) {
        HgImageLoader.s(r(), r2).n(r1);
    }

    @Deprecated
    @Deprecated
    public static void R(ImageView r1, String r2, int r3) {
        HgImageLoader.s(r(), r2).p(r3).n(r1);
    }

    @Deprecated
    @Deprecated
    public static void S(ImageView r1, String r2, int r3, int r4) {
        HgImageLoader.s(r(), r2).p(r3).h(r4).n(r1);
    }

    @Deprecated
    @Deprecated
    public static void T(ImageView r1, String r2, int r3, int r4, f r5) {
        HgImageLoader.s(r(), r2).p(r3).h(r4).v(r5).n(r1);
    }

    @Deprecated
    @Deprecated
    public static void U(ImageView r1, String r2, Drawable r3) {
        HgImageLoader.s(r(), r2).q(r3).n(r1);
    }

    @Deprecated
    @Deprecated
    public static void V(ImageView r1, String r2, Drawable r3, Drawable r4, f r5) {
        HgImageLoader.s(r(), r2).q(r3).i(r4).v(r5).n(r1);
    }

    public static void W(@Nullable ImageView r2, @Nullable String r3, @Nullable String r4, int r5, int r6) {
        ImageData.Builder<Drawable> r7 = HgImageLoader.r(r()).l(r3).y(r5, r6);
        if (x1.y(r3) == false) goto L5;
        r7.H(r4).A(new com.bumptech.glide.load.resource.bitmap.e[]{new com.hiyo.hgimage.glide.transform.a(25)});
    L5:
        r7.n(r2);
    }

    public static void X(@Nullable ImageView r1, @Nullable String r2, @Nullable String r3, int r4, int r5, @Nullable com.hiyo.hgimage.api.g<Drawable> r6) {
        ImageData.Builder<Drawable> r7 = HgImageLoader.r(r()).l(r2).y(r4, r5).v(r6);
        if (x1.y(r2) == false) goto L5;
        r7.H(r3).A(new com.bumptech.glide.load.resource.bitmap.e[]{new com.hiyo.hgimage.glide.transform.a(25)});
    L5:
        r7.n(r1);
    }

    public static void Y(@Nullable ImageView r2, @Nullable String r3, byte[] r4, int r5, int r6) {
        ImageData.Builder<Drawable> r7 = HgImageLoader.r(r()).l(r3).y(r5, r6);
        if (x1.y(r3) == false) goto L5;
        r7.H(r4).A(new com.bumptech.glide.load.resource.bitmap.e[]{new com.hiyo.hgimage.glide.transform.a(25)});
    L5:
        r7.n(r2);
    }

    public static void Z(int r0, ImageView r1, com.yy.base.imageloader.d r2) {
        BitmapDrawable r3 = j(r0, r2);
        if (r1 == null) goto L6;
        r1.setImageDrawable(r3);
        return;
    }

    public static /* synthetic */ void a(e r0) {
        A(r0);
    }

    public static void a0(Context r1, String r2, com.hiyo.hgimage.api.g<Drawable> r3) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return;
    L5:
        HgImageLoader.s(r1, r2).e().v(r3).m();
    }

    public static /* synthetic */ void b(String r0, File r1, e r2) {
        B(r0, r1, r2);
    }

    public static void b0(ImageView r5, Drawable r6) {
        if (r5 != null) goto L5;
        return;
    L5:
        if (h == false) goto L9;
        if (r6 != null) goto L9;
        return;
    L9:
        if (f.o() == false) goto L14;
        if (a == false) goto L14;
        com.yy.base.logger.m.l("ImageLoader", "ImageView onImageDrawableUpdated:%s", new Object[]{r5});
    L14:
        if (f.p() == false) goto L22;
        if (r6 != null) goto L21;
        h0(r5, false);
        r5.setTag(R.id.yy_recycled, Boolean.FALSE);
        if (f.o() == true) goto L19;
        return;
    L19:
        if (a == false) goto L25;
        com.yy.base.logger.m.l("ImageLoader", "ImageView onImageDrawableUpdated drawable == null:%s", new Object[]{r5});
        return;
    L25:
        return;
    L21:
        h0(r5, true);
        return;
    L22:
        r5.setTag(R.id.yy_recycled, Boolean.FALSE);
    }

    static /* bridge */ /* synthetic */ boolean c(ImageView r0) {
        return i0(r0);
    }

    @Deprecated
    public static void c0(Context r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (d1.g("disable_imgloader_resume_func", true) == true) goto L9;
        HgImageLoader.m(r2, true);
        return;
    }

    public static boolean d(String r1, BitmapDrawable r2) {
        if (TextUtils.isEmpty(r1) == false) goto L6;
        return false;
    L6:
        x().b(o(r1), r2);
        return true;
    }

    public static void d0(String r1) {
        e0(r1, -1, -1);
    }

    public static void e(ImageView r1) {
        HgImageLoader.f(r(), r1);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.yy.base.logger.m.e("ImageLoader", th);
    }

    public static void e0(String r2, int r3, int r4) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return;
    L5:
        if (r3 <= 0) goto L8;
        if (r4 <= 0) goto L8;
        String r0 = p(r2, r3, r4);
    L10:
        if (k(r0) == null) goto L12;
        return;
    L12:
        HgImageLoader.s(r(), r2).a().v(new b(r0)).y(r3, r4).F(true).E(true).m();
        return;
    L8:
        r0 = o(r2);
        r3 = t();
        r4 = s();
        goto L10
    }

    public static void f() {
        HgImageLoader.d(r(), null);
    }

    public static void f0(Context r1, String r2) {
        g0(r1, r2, 0, 0);
    }

    public static void g() {
        com.yy.base.logger.m.l("ImageLoader", "clearMemory!", new Object[0]);
        HgImageLoader.e(r());
        if (e == null) goto L6;
        e.d();
        return;
    }

    public static void g0(Context r1, String r2, int r3, int r4) {
        if (r1 != null) goto L4;
        return;
    L4:
        if (TextUtils.isEmpty(r2) == true) goto L9;
        HgImageLoader.s(r1, r2).y(r3, r4).r();
        return;
    }

    public static boolean h(com.bumptech.glide.d r1) {
        if (r1 == null) goto L7;
        com.bumptech.glide.load.engine.executor.a r0 = g;
        if (r0 == null) goto L9;
        r1.h(r0);
        return true;
    L9:
        return false;
    L7:
        return false;
    }

    private static void h0(ImageView r1, boolean r2) {
        r1.setTag(R.id.yy_image_is_recycle_id, Boolean.valueOf(r2));
    }

    public static com.yy.base.imageloader.customcache.b i() {
        if (d != null) goto L6;
        d = new com.yy.base.imageloader.customcache.b(f.i());
    L6:
        return d;
    }

    private static boolean i0(ImageView r5) {
        if (r5 != null) goto L6;
        return false;
    L6:
        if (f.p() == true) goto L9;
        com.yy.base.logger.m.w("ImageLoader", "recovery fail, recycler switch is off:%s", new Object[]{r5});
        return false;
    L9:
        f.o();
        Object r3 = r5.getTag(R.id.yy_recycled);
        if ((r3 instanceof Boolean) == true) goto L12;
    L21:
        f.o();
    L22:
        return false;
    L12:
        if (((Boolean) r3).booleanValue() == false) goto L21;
        ImageData<?> r4 = com.hiyo.hgimage.f.a(r5);
        if (r4 != null) goto L18;
        f.o();
        return false;
    L18:
        if (r4.s() == null) goto L22;
        f.o();
        HgImageLoader.k(r4);
        r5.setTag(R.id.yy_recycled, Boolean.FALSE);
        f.o();
        return true;
    }

    public static BitmapDrawable j(int r3, com.yy.base.imageloader.d r4) {
        if (r3 <= 0) goto L11;
        if (r4 == null) goto L15;
        String r0 = p(String.valueOf(r3), r4.c().b(), r4.c().a());
        BitmapDrawable r1 = k(r0);
        if (r1 != null) goto L13;
        Bitmap r5 = o.e(r(), r3, r4);
        if (r5 == null) goto L14;
        BitmapDrawable r2 = new BitmapDrawable(r().getResources(), r5);
        d(r0, r2);
        return r2;
    L14:
        return r1;
    L13:
        return r1;
    L15:
        return null;
    L11:
        return null;
    }

    public static void j0(ImageView r1) {
        f.o();
        i0(r1);
    }

    @Nullable
    public static BitmapDrawable k(String r1) {
        return l(r1, null);
    }

    private static boolean k0(RecycleImageView r9) {
        if (r9 != null) goto L5;
        return false;
    L5:
        String r2 = "";
        if (f.o() == true) goto L8;
    L10:
        String r1 = "";
    L12:
        if (f.p() == true) goto L15;
        com.yy.base.logger.m.w("ImageLoader", "recycle fail, recycle switch is off", new Object[0]);
        return false;
    L15:
        f.o();
        Object r5 = r9.getTag(R.id.yy_recycled);
        if ((r5 instanceof Boolean) == true) goto L18;
    L27:
        ImageData<?> r6 = com.hiyo.hgimage.f.a(r9);
        if (r6 == null) goto L52;
        Object r7 = r6.s();
        if ((r7 instanceof String) == false) goto L32;
        r2 = (String) r7;
    L32:
        boolean r8 = q(r9);
        if (p1.E(r2) == true) goto L46;
        if (r8 == false) goto L46;
        if (f.o() == false) goto L41;
        if (a == false) goto L41;
        com.yy.base.logger.m.l("ImageLoader" + r1, "ImageView recycle url:%s %s", new Object[]{r9, r2});
    L41:
        if (i == null) goto L43;
        i.a();
    L43:
        h = true;
        e(r9);
        r9.setImageDrawable(null);
        r9.setTag(R.id.yy_recycled, Boolean.TRUE);
        h = false;
        return true;
    L46:
        if (f.o() == true) goto L48;
    L50:
        return false;
    L48:
        if (a == false) goto L50;
        com.yy.base.logger.m.l("ImageLoader" + r1, "ImageView canRecycle:%b %s url:%s", new Object[]{Boolean.valueOf(r8), r9, r2});
        goto L50
    L52:
        if (f.o() == true) goto L54;
    L56:
        return false;
    L54:
        if (a == false) goto L56;
        com.yy.base.logger.m.l("ImageLoader" + r1, "ImageView can not recycle:%s, %s", new Object[]{"", r9});
        goto L56
    L18:
        if (((Boolean) r5).booleanValue() == false) goto L27;
        if (r9.getImageDrawableInner() != null) goto L27;
        if (f.o() == true) goto L24;
    L26:
        return false;
    L24:
        if (a == false) goto L26;
        com.yy.base.logger.m.l("ImageLoader" + r1, "ImageView has recycled:%s", new Object[]{r9});
        goto L26
    L8:
        if (a == false) goto L10;
        r1 = r9.getFrom();
        goto L12
    }

    public static BitmapDrawable l(String r2, com.yy.base.imageloader.d r3) {
        if (TextUtils.isEmpty(r2) == false) goto L6;
        return null;
    L6:
        if (r3 != null) goto L10;
        return x().e(o(r2));
    L10:
        return x().e(p(r2, r3.c().b(), r3.c().a()));
    }

    public static boolean l0(RecycleImageView r1) {
        f.o();
        return k0(r1);
    }

    public static Bitmap m(Drawable r5) {
        if (r5 != null) goto L25;
        return null;
    L25:
    L21:
        e = move-exception;
        com.yy.base.logger.m.c("ImageLoader", "getBitmapFromCustomDrawable error", e, new Object[0]);
        return null;
    L5:
        if ((r5 instanceof com.bumptech.glide.load.resource.gif.c) == false) goto L9;
        return ((com.bumptech.glide.load.resource.gif.c) r5).e();
    L9:
        if ((r5 instanceof BitmapDrawable) == false) goto L13;
        return ((BitmapDrawable) r5).getBitmap();
    L13:
        if ((r5 instanceof TransitionDrawable) == false) goto L29;
        TransitionDrawable r6 = (TransitionDrawable) r5;     // Catch: Exception -> L21
        int r1 = r6.getNumberOfLayers();     // Catch: Exception -> L21
        int r2 = 0;
    L15:
        if (r2 >= r1) goto L30;
        Drawable r3 = r6.getDrawable(r2);     // Catch: Exception -> L21
        if ((r3 instanceof BitmapDrawable) == true) goto L19;
        r2 = r2 + 1;
        goto L15
    L19:
        return ((BitmapDrawable) r3).getBitmap();
    L30:
        return null;
    L29:
        return null;
    }

    @Deprecated
    public static void m0(Context r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (d1.g("disable_imgloader_resume_func", true) == true) goto L9;
        HgImageLoader.o(r2, true);
        return;
    }

    public static com.bumptech.glide.load.engine.bitmap_recycle.d n() {
        if (c != null) goto L6;
        c = new com.yy.base.imageloader.customcache.c(f.k());
    L6:
        return c;
    }

    public static void n0(String r2, File r3) throws Exception {
        if (f.o() == false) goto L10;
        if (u.O() == false) goto L10;
        throw new RuntimeException("please don not call savePhotoSync in Main Thread!");
    L10:
        if (TextUtils.isEmpty(r2) == true) goto L19;
        if (r3 == null) goto L19;
        File r0 = HgImageLoader.s(com.yy.base.g.b, r2).c().o();
        if (r0 == null) goto L17;
        w1.s(r0, r3);
        H(r(), r0.getAbsolutePath(), null);
        return;
    L17:
        throw new RuntimeException("savePhotoSync : load url error" + r2);
    L19:
        throw new RuntimeException("savePhotoSync : url or saveto is null");
    }

    private static String o(String r0) {
        return r0;
    }

    public static void o0(final String r1, final File r2, final e r3) {
        if (TextUtils.isEmpty(r1) == true) goto L11;
        if (r2 == null) goto L11;
        if (u.O() == false) goto L9;
        u.q(new com.yy.base.imageloader.f(r1, r2, r3));
        return;
    L9:
        y(r1, r2, r3);
        return;
    L11:
        u.W(new com.yy.base.imageloader.e(r3));
    }

    private static String p(String r2, int r3, int r4) {
        if (TextUtils.isEmpty(r2) == false) goto L6;
        return r2;
    L6:
        return "#W" + r3 + "#H" + r4 + r2;
    }

    public static void p0(String r2, File r3, String r4) throws Exception {
        if (f.o() == false) goto L10;
        if (u.O() == false) goto L10;
        throw new RuntimeException("please don not call savePhotoSyncToMedia in Main Thread!");
    L10:
        if (TextUtils.isEmpty(r2) == true) goto L22;
        File r0 = HgImageLoader.s(r(), r2).c().o();
        if (r0 == null) goto L20;
        if (b1.c() == false) goto L16;
        FileOperatorQ.a.b(r0.getAbsolutePath(), false, r4);
    L17:
        H(r(), r0.getAbsolutePath(), null);
        return;
    L16:
        w1.s(r0, r3);
        goto L17
    L20:
        throw new RuntimeException("savePhotoSyncToMedia : load url error" + r2);
    L22:
        throw new RuntimeException("savePhotoSyncToMedia : url or saveto is null");
    }

    private static boolean q(RecycleImageView r1) {
        Object r2 = r1.getTag(R.id.yy_image_is_recycle_id);
        if ((r2 instanceof Boolean) == true) goto L5;
        return true;
    L5:
        return ((Boolean) r2).booleanValue();
    }

    public static l.a q0() {
        return new l.a();
    }

    static Context r() {
        if (j == null) goto L5;
        Context r0 = j.get();
    L6:
        if (r0 != null) goto L8;
        r0 = com.yy.base.g.b;
    L8:
        if (r0 == null) goto L11;
        return r0;
    L11:
        throw new RuntimeException("ImageLoader getContext null");
    L5:
        r0 = null;
        goto L6
    }

    public static void r0(int r4) {
        com.yy.base.logger.m.l("ImageLoader", "trimMemory:  " + r4, new Object[0]);
        if (r4 < 80) goto L5;
        com.yy.base.logger.m.l("ImageLoader", "trimMemory:  clearMemory!", new Object[0]);
        g();
        return;
    L5:
        HgImageLoader.q(r(), r4);
        if (e != null) goto L8;
        return;
    L8:
        if (r4 < 40) goto L10;
        e.d();
        return;
    L10:
        e.c();
    }

    private static int s() {
        int r0 = (int) (com.yy.base.imageloader.d.b().c().a() * 0.85f);
        if (r0 > 0) goto L6;
        return Integer.MIN_VALUE;
    L6:
        return r0;
    }

    public static ImageData.c s0(ImageView r1, String r2) {
        return (ImageData.c) HgImageLoader.s(r(), r2).z(r1);
    }

    private static int t() {
        int r0 = (int) (com.yy.base.imageloader.d.b().c().b() * 0.85f);
        if (r0 > 0) goto L6;
        return Integer.MIN_VALUE;
    L6:
        return r0;
    }

    public static ImageData.a t0(Context r0, String r1, com.hiyo.hgimage.api.g<Bitmap> r2) {
        return (ImageData.a) HgImageLoader.s(r0, r1).a().v(r2);
    }

    public static File u(Context r0) {
        return HgImageLoader.h(r0);
    }

    public static com.bumptech.glide.load.engine.cache.j v() {
        return f.l();
    }

    public static com.yy.base.imageloader.customcache.d w() {
        if (b != null) goto L6;
        b = new com.yy.base.imageloader.customcache.d(f.m());
    L6:
        return b;
    }

    private static com.yy.base.imageloader.customcache.a x() {
        if (e != null) goto L6;
        e = new com.yy.base.imageloader.customcache.a(r());
    L6:
        return e;
    }

    private static void y(@NonNull String r1, @NonNull File r2, e r3) {
        HgImageLoader.s(com.yy.base.g.b, r1).a().v(new c(r2, r3)).m();
    }

    public static synchronized void z(Context r4, l r5, InterfaceC0809g r6) {
        monitor-enter(g.class);
    L17:
        th = move-exception;
        throw th;
    L5:
        if (k == false) goto L9;
        monitor-exit(g.class);
        return;
    L9:
        k = true;     // Catch: Throwable -> L17
        com.yy.base.logger.m.l("ImageLoader", "init", new Object[0]);     // Catch: Throwable -> L17
        i = r6;     // Catch: Throwable -> L17
        if (r5 == null) goto L13;
        f = r5;     // Catch: Throwable -> L17
        com.yy.base.imageloader.a.e(r5.n(), r5.j());     // Catch: Throwable -> L17
    L13:
        if ((r4 instanceof Application) == false) goto L15;
        Application r7 = (Application) r4;     // Catch: Throwable -> L17
        com.yy.base.imageloader.a.a(r7, new a());     // Catch: Throwable -> L17
    L15:
        monitor-exit(g.class);
    }
}
