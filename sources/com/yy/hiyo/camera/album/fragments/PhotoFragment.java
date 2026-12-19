package com.yy.hiyo.camera.album.fragments;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.PictureDrawable;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.WindowManager;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.resource.bitmap.v;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.camera.album.PhotoActivity;
import com.yy.hiyo.camera.album.extensions.ContextKt;
import com.yy.hiyo.camera.album.extensions.Context_storageKt;
import com.yy.hiyo.camera.album.extensions.c0;
import com.yy.hiyo.camera.album.extensions.e0;
import com.yy.hiyo.camera.album.subscaleview.SubsamplingScaleImageView;
import com.yy.hiyo.camera.album.views.InstantItemSwitch;
import com.yy.hiyo.camera.album.views.MediaSideScroll;
import com.yy.hiyo.camera.base.ablum.models.Medium;
import com.yy.hiyo.camera.databinding.s;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class PhotoFragment extends n {
    private int A;
    private int B;
    private float C;
    private boolean D;
    private boolean E;
    private boolean F;
    private boolean G;
    private int H;
    private ViewGroup I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private Medium f918J;

    @Nullable
    private s n;
    private final float o;
    private final long p;
    private final double q;

    @NotNull
    private final ArrayList<String> r;
    private int s;
    private boolean t;
    private boolean u;
    private boolean v;
    private boolean w;
    private boolean x;
    private int y;

    @NotNull
    private Handler z;

    public static final class a implements SubsamplingScaleImageView.e {
        final /* synthetic */ SubsamplingScaleImageView a;
        final /* synthetic */ com.yy.hiyo.camera.album.helpers.d b;
        final /* synthetic */ PhotoFragment c;
        final /* synthetic */ int d;

        a(SubsamplingScaleImageView r1, com.yy.hiyo.camera.album.helpers.d r2, PhotoFragment r3, int r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.hiyo.camera.album.subscaleview.SubsamplingScaleImageView.e
        public void a(int r5) {
            int r0 = (this.d + r5) % 360;
            if (r0 == 90) goto L6;
            if (r0 == 270) goto L6;
            int r3 = this.a.getSWidth();
        L7:
            if (r0 == 90) goto L10;
            if (r0 == 270) goto L10;
            int r1 = this.a.getSHeight();
        L11:
            this.a.setDoubleTapZoomScale(PhotoFragment.q(this.c, r3, r1));
            PhotoFragment r2 = this.c;
            r2.o0((r2.P() + r5) % 360);
            PhotoFragment.A(this.c, false);
            FragmentActivity r6 = this.c.getActivity();
            if (r6 == null) goto L15;
            r6.invalidateOptionsMenu();
            return;
        L15:
            return;
        L10:
            r1 = this.a.getSWidth();
        L6:
            r3 = this.a.getSHeight();
            goto L7
        }

        @Override // com.yy.hiyo.camera.album.subscaleview.SubsamplingScaleImageView.e
        public void b() {
            SubsamplingScaleImageView r0 = this.a;
            if (this.b.R() == false) goto L5;
            int r2 = -16777216;
        L6:
            r0.setBackground(new ColorDrawable(r2));
            if (PhotoFragment.s(this.c) != 6) goto L9;
        L12:
            int r1 = this.a.getSHeight();
        L14:
            if (PhotoFragment.s(this.c) != 6) goto L16;
        L19:
            int r3 = this.a.getSWidth();
        L20:
            this.a.setDoubleTapZoomScale(PhotoFragment.q(this.c, r1, r3));
            return;
        L16:
            if (PhotoFragment.s(this.c) == 8) goto L19;
            r3 = this.a.getSHeight();
            goto L20
        L9:
            if (PhotoFragment.s(this.c) == 8) goto L12;
            r1 = this.a.getSWidth();
            goto L14
        L5:
            r2 = this.b.b();
            goto L6
        }

        @Override // com.yy.hiyo.camera.album.subscaleview.SubsamplingScaleImageView.e
        public void c(@NotNull Exception r3) {
            Intrinsics.checkNotNullParameter(r3, "e");
            PhotoFragment.p(this.c).b.getController().F().o(true);
            this.a.setBackground(new ColorDrawable(0));
            PhotoFragment.F(this.c, false);
            SubsamplingScaleImageView r4 = this.a;
            Intrinsics.checkNotNullExpressionValue(r4, "onImageLoadError");
            e0.a(r4);
        }
    }

    public static final class b implements com.yy.hiyo.camera.album.subscaleview.b<com.yy.hiyo.camera.album.subscaleview.c> {
        final /* synthetic */ int a;

        b(int r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.camera.album.subscaleview.b
        public /* bridge */ /* synthetic */ com.yy.hiyo.camera.album.subscaleview.c a() {
            return b();
        }

        @NotNull
        public com.yy.hiyo.camera.album.helpers.j b() {
            return new com.yy.hiyo.camera.album.helpers.j(this.a);
        }
    }

    public static final class c implements com.yy.hiyo.camera.album.subscaleview.b<com.yy.hiyo.camera.album.subscaleview.d> {
        final /* synthetic */ boolean a;
        final /* synthetic */ PhotoFragment b;
        final /* synthetic */ int c;

        c(boolean r1, PhotoFragment r2, int r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.hiyo.camera.album.subscaleview.b
        public /* bridge */ /* synthetic */ com.yy.hiyo.camera.album.subscaleview.d a() {
            return b();
        }

        @NotNull
        public com.yy.hiyo.camera.album.helpers.l b() {
            return new com.yy.hiyo.camera.album.helpers.l(this.a, PhotoFragment.x(this.b), PhotoFragment.w(this.b), this.c);
        }
    }

    public static final class d implements com.bumptech.glide.request.h<Drawable> {
        final /* synthetic */ PhotoFragment a;
        final /* synthetic */ boolean b;

        d(PhotoFragment r1, boolean r2) {
            this.a = r1;
            this.b = r2;
        }

        public boolean a(@Nullable Drawable r1, @Nullable Object r2, @Nullable com.bumptech.glide.request.target.k<Drawable> r3, @Nullable DataSource r4, boolean r5, @Nullable com.bumptech.glide.load.engine.s r6) {
            if (PhotoFragment.z(this.a) != null) goto L5;
            return false;
        L5:
            com.yy.hiyo.camera.album.gestures.i r7 = PhotoFragment.p(this.a).b.getController().F();
            Medium r8 = PhotoFragment.v(this.a);
            if (r8 != null) goto L8;
            Intrinsics.x("mMedium");
            r8 = null;
        L8:
            boolean r9 = true;
            if (r8.isRaw() == false) goto L11;
        L23:
            r7.o(r9);
            if (PhotoFragment.t(this.a) == true) goto L26;
        L28:
            return false;
        L26:
            if (this.b == false) goto L28;
            PhotoFragment.D(this.a);
            goto L28
        L11:
            if (this.a.P() != 0) goto L23;
            Context r10 = this.a.getContext();
            if (r10 == null) goto L19;
            com.yy.hiyo.camera.album.helpers.d r11 = ContextKt.m(r10);
            if (r11 == null) goto L19;
            if (r11.Q() == true) goto L19;
            boolean r12 = true;
        L20:
            if (r12 == true) goto L23;
            r9 = false;
        L19:
            r12 = false;
            goto L20
        }

        @Override // com.bumptech.glide.request.h
        public /* bridge */ /* synthetic */ boolean c(Drawable r1, Object r2, com.bumptech.glide.request.target.k<Drawable> r3, DataSource r4, boolean r5, com.bumptech.glide.load.engine.s r6) {
            return a(r1, r2, r3, r4, r5, r6);
        }

        @Override // com.bumptech.glide.request.h
        public boolean f(@Nullable GlideException r1, @Nullable Object r2, @Nullable com.bumptech.glide.request.target.k<Drawable> r3, boolean r4) {
            if (this.a.getActivity() == null) goto L11;
            FragmentActivity r5 = this.a.getActivity();
            Intrinsics.e(r5);
            if (r5.isDestroyed() == true) goto L12;
            FragmentActivity r6 = this.a.getActivity();
            Intrinsics.e(r6);
            if (r6.isFinishing() == true) goto L13;
            PhotoFragment.G(this.a, this.b);
            return false;
        L13:
            return false;
        L12:
            return false;
        L11:
            return false;
        }

        @Override // com.bumptech.glide.request.h
        public /* synthetic */ boolean j(Drawable r1, Object r2, com.bumptech.glide.request.target.k<Drawable> r3, DataSource r4, boolean r5) {
            return com.bumptech.glide.request.g.a(this, r1, r2, r3, r4, r5);
        }
    }

    public static final class e implements com.yy.hiyo.camera.album.gestures.c.e {
        final /* synthetic */ PhotoFragment a;

        e(PhotoFragment r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.camera.album.gestures.c.e
        public void a(@NotNull com.yy.hiyo.camera.album.gestures.j r2) {
            Intrinsics.checkNotNullParameter(r2, "state");
            PhotoFragment.E(this.a, r2.f());
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.camera.album.fragments.PhotoFragment$onConfigurationChanged$1, reason: invalid class name */
    static final class AnonymousClass1 extends Lambda implements Function0<Unit> {
        final /* synthetic */ PhotoFragment this$0;

        AnonymousClass1(PhotoFragment r1) {
            this.this$0 = r1;
            super(0);
        }

        public static /* synthetic */ void a(PhotoFragment r0) {
            invoke$lambda$0(r0);
        }

        private static final void invoke$lambda$0(PhotoFragment r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            PhotoFragment.B(r1);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (this.this$0.getActivity() == null) goto L6;
            PhotoFragment.C(this.this$0);
            Handler r0 = new Handler();
            final PhotoFragment r1 = this.this$0;
            r0.postDelayed(new i(r1), 50);
            return;
        }
    }

    public PhotoFragment() {
        this.o = 2.0f;
        this.p = 150;
        this.q = 0.01d;
        this.r = r.g(new String[]{"motorola xt1685", "google nexus 5x"});
        this.y = -1;
        this.z = new Handler();
        this.C = 1.0f;
    }

    public static final /* synthetic */ void A(PhotoFragment r0, boolean r1) {
        r0.T(r1);
    }

    public static final /* synthetic */ void B(PhotoFragment r0) {
        r0.V();
    }

    public static final /* synthetic */ void C(PhotoFragment r0) {
        r0.Y();
    }

    public static final /* synthetic */ void D(PhotoFragment r0) {
        r0.l0();
    }

    public static final /* synthetic */ void E(PhotoFragment r0, float r1) {
        r0.C = r1;
    }

    public static final /* synthetic */ void F(PhotoFragment r0, boolean r1) {
        r0.x = r1;
    }

    public static final /* synthetic */ void G(PhotoFragment r0, boolean r1) {
        r0.q0(r1);
    }

    private final void H() {
        int r0 = K(this.y);
        this.x = true;
        Context r1 = getContext();
        Intrinsics.e(r1);
        com.yy.hiyo.camera.album.helpers.d r2 = ContextKt.m(r1);
        boolean r3 = r2.p0();
        if (r3 == false) goto L5;
        int r4 = -1;
    L6:
        b r5 = new b(r0);
        c r6 = new c(r3, this, r4);
        int r7 = (this.s + r0) % 360;
        if (r7 >= 0) goto L9;
        r7 = r7 + 360;
    L9:
        SubsamplingScaleImageView r8 = L().j;
        if (r3 == false) goto L12;
        int r9 = Integer.MAX_VALUE;
    L13:
        r8.setMaxTileSize(r9);
        r8.setMinimumTileDpi(r4);
        r8.setBackground(new ColorDrawable(0));
        r8.setBitmapDecoderFactory(r5);
        r8.setRegionDecoderFactory(r6);
        r8.setMaxScale(10.0f);
        Intrinsics.checkNotNullExpressionValue(r8, "addZoomableView$lambda$11");
        e0.c(r8);
        r8.setRotationEnabled(r2.P());
        r8.setOneToOneZoomEnabled(r2.N());
        r8.setOrientation(r7);
        Medium r10 = this.f918J;
        if (r10 != null) goto L16;
        Intrinsics.x("mMedium");
        r10 = null;
    L16:
        r8.setImage(r10.getPath());
        r8.setOnImageEventListener(new a(r8, r2, this, r0));
        return;
    L12:
        r9 = 4096;
        goto L13
    L5:
        r4 = Q();
        goto L6
    }

    private final void I() {
        this.w = false;
        YYImageView r0 = L().f;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.panoramaOutline");
        e0.d(r0, this.w);
        if (this.u == false) goto L6;
        L().f.setAlpha(0.0f);
        return;
    }

    private final void J() {
        if (this.A != 0) goto L5;
    L6:
        Y();
        return;
    L5:
        if (this.B == 0) goto L6;
    }

    private final int K(int r2) {
        if (r2 != 3) goto L5;
        return 180;
    L5:
        if (r2 != 6) goto L7;
        return 90;
    L7:
        if (r2 == 8) goto L9;
        return 0;
    L9:
        return 270;
    }

    private final s L() {
        s r0 = this.n;
        Intrinsics.e(r0);
        return r0;
    }

    private final float M(int r8, int r9) {
        float r10 = r9;
        float r11 = r8;
        float r0 = r10 / r11;
        float r1 = this.B / this.A;
        if (getContext() == null) goto L28;
        if (Math.abs(r0 - r1) < this.q) goto L28;
        Context r2 = getContext();
        Intrinsics.e(r2);
        if (ContextKt.I(r2) == true) goto L10;
    L12:
        Context r3 = getContext();
        Intrinsics.e(r3);
        if (ContextKt.I(r3) == true) goto L15;
    L17:
        Context r4 = getContext();
        Intrinsics.e(r4);
        if (ContextKt.I(r4) == false) goto L20;
    L22:
        Context r12 = getContext();
        Intrinsics.e(r12);
        if (ContextKt.I(r12) == true) goto L28;
        if (r0 >= r1) goto L28;
    L29:
        return this.B / r10;
    L20:
        if (r0 < r1) goto L22;
    L30:
        return this.A / r11;
    L15:
        if (r0 <= r1) goto L17;
    L10:
        if (r0 > r1) goto L12;
    L28:
        return this.o;
    }

    private final float N(int r4) {
        float r0 = getResources().getDimension(R.dimen.small_margin);
        if (this.u == false) goto L5;
        int r1 = 0;
    L6:
        float r2 = r0 + r1;
        Context r3 = getContext();
        Intrinsics.e(r3);
        if (ContextKt.m(r3).S() == true) goto L9;
    L11:
        float r5 = 0.0f;
    L12:
        Context r6 = getContext();
        Intrinsics.e(r6);
        return ((ContextKt.K(r6).y - r4) - r5) - r2;
    L9:
        if (this.u == true) goto L11;
        r5 = getResources().getDimension(R.dimen.bottom_actions_height);
        goto L12
    L5:
        Context r7 = getContext();
        Intrinsics.e(r7);
        r1 = ContextKt.A(r7);
        goto L6
    }

    private final int O() {
        int r1 = -1;
        Medium r2 = this.f918J;     // Catch: Throwable -> L31
        if (r2 != null) goto L7;
        Intrinsics.x("mMedium");     // Catch: Throwable -> L31 Throwable -> L31
        r2 = null;
    L7:
        String r3 = r2.getPath();     // Catch: Throwable -> L31 Throwable -> L31
        if (kotlin.text.h.P(r3, "content:/", false, 2, null) == false) goto L13;
        Context r7 = getContext();     // Catch: Throwable -> L31 Throwable -> L31
        Intrinsics.e(r7);     // Catch: Throwable -> L31 Throwable -> L31
        InputStream r8 = r7.getContentResolver().openInputStream(Uri.parse(r3));     // Catch: Throwable -> L31 Throwable -> L31
        it.sephiroth.android.library.exif2.c r9 = new it.sephiroth.android.library.exif2.c();     // Catch: Throwable -> L31 Throwable -> L31
        r9.m(r8, 63);     // Catch: Throwable -> L31 Throwable -> L31
        it.sephiroth.android.library.exif2.f r10 = r9.e(it.sephiroth.android.library.exif2.c.m);     // Catch: Throwable -> L31 Throwable -> L31
        if (r10 == null) goto L12;
        int r11 = r10.q(-1);     // Catch: Throwable -> L31 Throwable -> L31
    L14:
        if (r11 == (-1)) goto L23;
        Context r12 = getContext();     // Catch: Throwable -> L21
        Intrinsics.e(r12);     // Catch: Throwable -> L21
        Medium r13 = this.f918J;     // Catch: Throwable -> L21
        if (r13 != null) goto L19;
        Intrinsics.x("mMedium");     // Catch: Throwable -> L21
        r13 = null;
    L19:
        if (Context_storageKt.q(r12, r13.getPath()) == true) goto L23;
        return r11;
    L21:
        r1 = r11;
    L23:
        if (kotlin.text.h.P(r3, "content:/", false, 2, null) == false) goto L25;
        Uri r0 = Uri.parse(r3);     // Catch: Throwable -> L21
    L26:
        Context r4 = getContext();     // Catch: Throwable -> L21
        Intrinsics.e(r4);     // Catch: Throwable -> L21
        InputStream r5 = r4.getContentResolver().openInputStream(r0);     // Catch: Throwable -> L21
        it.sephiroth.android.library.exif2.c r6 = new it.sephiroth.android.library.exif2.c();     // Catch: Throwable -> L21
        r6.m(r5, 63);     // Catch: Throwable -> L21
        it.sephiroth.android.library.exif2.f r14 = r6.e(it.sephiroth.android.library.exif2.c.m);     // Catch: Throwable -> L21
        if (r14 == null) goto L30;
        r1 = r14.q(-1);     // Catch: Throwable -> L21
        goto L30
    L25:
        r0 = Uri.fromFile(new File(r3));     // Catch: Throwable -> L21
        goto L26
    L12:
        r11 = -1;
        goto L14
    L13:
        r11 = new ExifInterface(r3).getAttributeInt("Orientation", -1);     // Catch: Throwable -> L31 Throwable -> L31
    L30:
        return r1;
    }

    private final int Q() {
        DisplayMetrics r0 = getResources().getDisplayMetrics();
        float r1 = (r0.xdpi + r0.ydpi) / 2;
        String r2 = (Build.BRAND + ' ' + Build.MODEL).toLowerCase();
        Intrinsics.checkNotNullExpressionValue(r2, "this as java.lang.String).toLowerCase()");
        if (this.r.contains(r2) == false) goto L6;
        return 240;
    L6:
        if (r1 <= 400.0f) goto L9;
        return 280;
    L9:
        if (r1 <= 300.0f) goto L11;
        return 220;
    L11:
        return 160;
    }

    private final void R() {
        Context r0 = getContext();
        boolean r1 = true;
        if (r0 == null) goto L9;
        com.yy.hiyo.camera.album.helpers.d r2 = ContextKt.m(r0);
        if (r2 == null) goto L9;
        if (r2.Q() != true) goto L9;
    L10:
        if (r1 == false) goto L13;
        this.x = false;
        L().j.m0();
        SubsamplingScaleImageView r3 = L().j;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.subsamplingView");
        e0.a(r3);
        this.z.removeCallbacksAndMessages(null);
        return;
    L13:
        return;
    L9:
        r1 = false;
        goto L10
    }

    private final void S() {
        Context r0 = getContext();
        Intrinsics.e(r0);
        if (ContextKt.m(r0).n0() == false) goto L8;
        final YYTextView r1 = L().h;
        Intrinsics.checkNotNullExpressionValue(r1, "initExtendedDetails$lambda$12");
        e0.b(r1);
        Medium r2 = this.f918J;
        if (r2 != null) goto L7;
        Intrinsics.x("mMedium");
        r2 = null;
    L7:
        r1.setText(e(r2));
        e0.g(r1, new PhotoFragment$initExtendedDetails$1$1(this, r1));
        return;
    L8:
        YYTextView r3 = L().h;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.photoDetails");
        e0.a(r3);
    }

    private final void T(boolean r6) {
        if (this.t == false) goto L5;
        Priority r0 = Priority.IMMEDIATE;
    L6:
        com.bumptech.glide.request.i r1 = new com.bumptech.glide.request.i();
        Medium r2 = this.f918J;
        Medium r3 = null;
        if (r2 != null) goto L9;
        Intrinsics.x("mMedium");
        r2 = null;
    L9:
        com.bumptech.glide.request.i r4 = r1.i0(c0.l(r2.getPath())).m(DecodeFormat.PREFER_ARGB_8888).c0(r0).h(com.bumptech.glide.load.engine.h.d).l();
        Intrinsics.checkNotNullExpressionValue(r4, "RequestOptions()\n       …\n            .fitCenter()");
        com.bumptech.glide.request.i r5 = r4;
        if (this.s == 0) goto L12;
        r5.l0(new v(this.s));
        r5.h(com.bumptech.glide.load.engine.h.b);
    L12:
        Context r7 = getContext();
        Intrinsics.e(r7);
        com.bumptech.glide.i r8 = com.bumptech.glide.c.x(r7);
        Medium r9 = this.f918J;
        if (r9 != null) goto L15;
        Intrinsics.x("mMedium");
    L16:
        r8.w(r3.getPath()).s0(r5).F0(new d(this, r6)).D0(L().b);
        return;
    L15:
        r3 = r9;
        goto L16
    L5:
        r0 = Priority.NORMAL;
        goto L6
    }

    static /* synthetic */ void U(PhotoFragment r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = true;
    L5:
        r0.T(r1);
    }

    private final void V() {
        Context r0 = getContext();
        Intrinsics.e(r0);
        com.bumptech.glide.h<com.bumptech.glide.load.resource.gif.c> r1 = com.bumptech.glide.c.x(r0).m();
        Medium r2 = this.f918J;
        if (r2 != null) goto L5;
        Intrinsics.x("mMedium");
        r2 = null;
    L5:
        r1.J0(r2.getPath()).D0(L().b);
    }

    private final void W() {
        J();
        this.y = O();
        Medium r0 = this.f918J;
        if (r0 != null) goto L6;
        Intrinsics.x("mMedium");
        r0 = null;
    L6:
        if (r0.isGIF() == false) goto L8;
        V();
        return;
    L8:
        Medium r1 = this.f918J;
        if (r1 != null) goto L12;
        Intrinsics.x("mMedium");
        r1 = null;
    L12:
        if (r1.isSVG() == false) goto L14;
        X();
        return;
    L14:
        U(this, false, 1, null);
    }

    private final void X() {
        Context r0 = getContext();
        Intrinsics.e(r0);
        com.bumptech.glide.h r1 = com.bumptech.glide.c.x(r0).c(PictureDrawable.class).F0(new com.yy.hiyo.camera.album.svg.a());
        Medium r2 = this.f918J;
        if (r2 != null) goto L5;
        Intrinsics.x("mMedium");
        r2 = null;
    L5:
        r1.J0(r2.getPath()).D0(L().b);
    }

    private final void Y() {
        DisplayMetrics r0 = new DisplayMetrics();
        FragmentActivity r1 = getActivity();
        if (r1 == null) goto L9;
        WindowManager r2 = r1.getWindowManager();
        if (r2 == null) goto L9;
        Display r3 = r2.getDefaultDisplay();
        if (r3 == null) goto L9;
        r3.getRealMetrics(r0);
    L9:
        this.A = r0.widthPixels;
        this.B = r0.heightPixels;
    }

    private static final void Z(PhotoFragment r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.h0();
    }

    private static final void a0(PhotoFragment r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.h0();
    }

    private static final void b0(PhotoFragment r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        n.a r2 = r0.d();
        if (r2 == null) goto L6;
        r2.d();
        return;
    }

    private static final void c0(PhotoFragment r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        n.a r2 = r0.d();
        if (r2 == null) goto L6;
        r2.f();
        return;
    }

    private static final void d0(PhotoFragment r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.g0();
    }

    private static final boolean e0(PhotoFragment r2, View r3, MotionEvent r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r2.C != 1.0f) goto L5;
        boolean r5 = true;
    L6:
        if (r5 == false) goto L8;
        Intrinsics.checkNotNullExpressionValue(r4, "event");
        r2.f(r4);
    L8:
        return false;
    L5:
        r5 = false;
        goto L6
    }

    private static final boolean f0(PhotoFragment r0, View r1, MotionEvent r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        if (r0.L().j.c0() == false) goto L7;
        Intrinsics.checkNotNullExpressionValue(r2, "event");
        r0.f(r2);
        return false;
    L7:
        return false;
    }

    private final void g0() {
    }

    public static /* synthetic */ void h(PhotoFragment r0, View r1) {
        a0(r0, r1);
    }

    private final void h0() {
        n.a r0 = d();
        if (r0 == null) goto L6;
        r0.e();
        return;
    }

    public static /* synthetic */ boolean i(PhotoFragment r0, View r1, MotionEvent r2) {
        return e0(r0, r1, r2);
    }

    private final void i0(boolean r1) {
        if (r1 == false) goto L4;
        l0();
        return;
    L4:
        R();
    }

    public static /* synthetic */ void j(PhotoFragment r0, View r1) {
        d0(r0, r1);
    }

    public static /* synthetic */ void k(PhotoFragment r0, View r1) {
        Z(r0, r1);
    }

    private final Bitmap k0(Bitmap r9, int r10) {
        float r11 = K(r10);
        if (r11 != 0.0f) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == true) goto L10;
        Matrix r6 = new Matrix();
        r6.setRotate(r11);
        Bitmap r12 = com.yy.base.memoryrecycle.b.d(r9, 0, 0, r9.getWidth(), r9.getHeight(), r6, true);
        Intrinsics.checkNotNullExpressionValue(r12, "{\n            val matrix…, matrix, true)\n        }");
        return r12;
    L10:
        return r9;
    L5:
        r0 = false;
        goto L6
    }

    public static /* synthetic */ void l(PhotoFragment r0, View r1) {
        b0(r0, r1);
    }

    private final void l0() {
        this.z.removeCallbacksAndMessages(null);
        this.z.postDelayed(new com.yy.hiyo.camera.album.fragments.a(this), this.p);
    }

    public static /* synthetic */ void m(PhotoFragment r0) {
        m0(r0);
    }

    private static final void m0(PhotoFragment r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r3.t == false) goto L22;
        Context r0 = r3.getContext();
        boolean r1 = true;
        if (r0 == null) goto L11;
        com.yy.hiyo.camera.album.helpers.d r2 = ContextKt.m(r0);
        if (r2 == null) goto L11;
        if (r2.Q() != true) goto L11;
    L12:
        if (r1 == false) goto L23;
        Medium r4 = r3.f918J;
        if (r4 != null) goto L17;
        Intrinsics.x("mMedium");
        r4 = null;
    L17:
        if (r4.isImage() == true) goto L19;
        return;
    L19:
        if (r3.x == true) goto L25;
        r3.H();
        return;
    L25:
        return;
    L23:
        return;
    L11:
        r1 = false;
        goto L12
    }

    public static /* synthetic */ boolean n(PhotoFragment r0, View r1, MotionEvent r2) {
        return f0(r0, r1, r2);
    }

    public static /* synthetic */ void o(PhotoFragment r0, View r1) {
        c0(r0, r1);
    }

    public static final /* synthetic */ s p(PhotoFragment r0) {
        return r0.L();
    }

    private final void p0() {
        Context r0 = getContext();
        Intrinsics.e(r0);
        com.yy.hiyo.camera.album.helpers.d r1 = ContextKt.m(r0);
        this.D = r1.n0();
        this.E = r1.e0();
        this.F = r1.Q();
        this.G = r1.p0();
        this.H = r1.Y();
    }

    public static final /* synthetic */ float q(PhotoFragment r0, int r1, int r2) {
        return r0.M(r1, r2);
    }

    private final void q0(boolean r1) {
    }

    public static final /* synthetic */ float r(PhotoFragment r0, int r1) {
        return r0.N(r1);
    }

    private final void r0() {
        float r0 = getResources().getDimension(R.dimen.instant_change_bar_width);
        FragmentActivity r1 = getActivity();
        int r2 = 0;
        if (r1 != null) goto L5;
    L7:
        boolean r3 = false;
    L8:
        if (r3 == false) goto L10;
        FragmentActivity r4 = getActivity();
        Intrinsics.e(r4);
        r2 = ContextKt.D(r4);
    L10:
        int r5 = (int) (r0 + r2);
        L().d.getLayoutParams().width = r5;
        L().c.getLayoutParams().width = r5;
        return;
    L5:
        if (ContextKt.I(r1) == true) goto L7;
        r3 = true;
        goto L8
    }

    public static final /* synthetic */ int s(PhotoFragment r0) {
        return r0.y;
    }

    public static final /* synthetic */ boolean t(PhotoFragment r0) {
        return r0.t;
    }

    public static final /* synthetic */ boolean u(PhotoFragment r0) {
        return r0.u;
    }

    public static final /* synthetic */ Medium v(PhotoFragment r0) {
        return r0.f918J;
    }

    public static final /* synthetic */ int w(PhotoFragment r0) {
        return r0.B;
    }

    public static final /* synthetic */ int x(PhotoFragment r0) {
        return r0.A;
    }

    public static final /* synthetic */ ViewGroup y(PhotoFragment r0) {
        return r0.I;
    }

    public static final /* synthetic */ s z(PhotoFragment r0) {
        return r0.n;
    }

    public final int P() {
        return this.s;
    }

    @Override // com.yy.hiyo.camera.album.fragments.n
    public void a(boolean r6) {
        this.u = r6;
        if (this.I != null) goto L5;
        Intrinsics.x("mView");
    L5:
        YYTextView r0 = L().h;
        float r2 = 0.0f;
        if (this.D == false) goto L17;
        Intrinsics.checkNotNullExpressionValue(r0, "fullscreenToggled$lambda$14$lambda$13");
        if (e0.f(r0) == false) goto L17;
        r0.animate().y(N(r0.getHeight()));
        if (this.E == false) goto L17;
        ViewPropertyAnimator r1 = r0.animate();
        if (r6 == false) goto L14;
        float r3 = 0.0f;
    L15:
        r1.alpha(r3).start();
        goto L17
    L14:
        r3 = 1.0f;
    L17:
        if (this.w == false) goto L24;
        ViewPropertyAnimator r4 = L().f.animate();
        if (r6 == true) goto L22;
        r2 = 1.0f;
    L22:
        r4.alpha(r2).start();
        L().f.setClickable(!r6);
        return;
    }

    public final void j0(int r3) {
        if (this.x == false) goto L5;
        L().j.p0(r3);
        return;
    L5:
        this.s = (this.s + r3) % 360;
        this.z.removeCallbacksAndMessages(null);
        this.x = false;
        U(this, false, 1, null);
    }

    public final void o0(int r1) {
        this.s = r1;
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NotNull Configuration r2) {
        Intrinsics.checkNotNullParameter(r2, "newConfig");
        super.onConfigurationChanged(r2);
        if (this.v == true) goto L5;
        return;
    L5:
        Medium r3 = this.f918J;
        ViewGroup r0 = null;
        if (r3 != null) goto L9;
        Intrinsics.x("mMedium");
        r3 = null;
    L9:
        if (r3.isGIF() == false) goto L15;
        ViewGroup r4 = this.I;
        if (r4 != null) goto L13;
        Intrinsics.x("mView");
    L14:
        e0.g(r0, new AnonymousClass1(this));
    L16:
        Y();
        S();
        r0();
        return;
    L13:
        r0 = r4;
        goto L14
    L15:
        R();
        W();
        goto L16
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.FileOutputStream] */
    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater r11, @Nullable ViewGroup r12, @Nullable Bundle r13) {
        Intrinsics.checkNotNullParameter(r11, "inflater");
        Context r14 = requireContext();
        Intrinsics.checkNotNullExpressionValue(r14, "requireContext()");
        boolean r0 = false;
        LayoutInflater r1 = LayoutInflater.from(r14);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        s r15 = s.c(r1, r12, false);     // Catch: Exception -> L5
    L7:
        this.n = r15;
        YYRelativeLayout r16 = L().b();
        Intrinsics.checkNotNullExpressionValue(r16, "binding.root");
        this.I = r16;
        Bundle r17 = getArguments();
        Intrinsics.e(r17);
        ?? r2 = 0;
        ViewGroup r3 = null;
        if (r17.getBoolean("should_init_fragment", true) == true) goto L14;
        ViewGroup r18 = this.I;
        if (r18 != null) goto L13;
        Intrinsics.x("mView");
        return null;
    L13:
        return r18;
    L14:
        Bundle r19 = getArguments();
        Intrinsics.e(r19);
        Serializable r110 = r19.getSerializable("medium");
        Intrinsics.f(r110, "null cannot be cast to non-null type com.yy.hiyo.camera.base.ablum.models.Medium");
        this.f918J = (Medium) r110;
        ViewGroup r111 = this.I;
        if (r111 != null) goto L17;
        Intrinsics.x("mView");
        r111 = null;
    L17:
        L().j.setOnClickListener(new com.yy.hiyo.camera.album.fragments.b(this));
        L().b.setOnClickListener(new com.yy.hiyo.camera.album.fragments.c(this));
        L().d.setOnClickListener(new com.yy.hiyo.camera.album.fragments.d(this));
        L().c.setOnClickListener(new com.yy.hiyo.camera.album.fragments.e(this));
        L().f.setOnClickListener(new f(this));
        L().d.setParentView(r12);
        L().c.setParentView(r12);
        MediaSideScroll r4 = L().g;
        FragmentActivity r5 = getActivity();
        Intrinsics.e(r5);
        YYTextView r6 = L().i;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.slideInfo");
        r4.X(r5, r6, true, r12, new PhotoFragment$onCreateView$2$6(this));
        Context r112 = r111.getContext();
        Intrinsics.checkNotNullExpressionValue(r112, "context");
        if (ContextKt.m(r112).L() == false) goto L20;
        L().b.getController().B(new e(this));
        L().b.setOnTouchListener(new g(this));
        L().j.setOnTouchListener(new h(this));
    L20:
        J();
        p0();
        if (this.t == false) goto L23;
    L25:
        Medium r113 = this.f918J;
        if (r113 != null) goto L29;
        Intrinsics.x("mMedium");
        r113 = null;
    L29:
        if (kotlin.text.h.P(r113.getPath(), "content://", false, 2, null) == false) goto L80;
        Medium r114 = this.f918J;
        if (r114 != null) goto L34;
        Intrinsics.x("mMedium");
        r114 = null;
    L34:
        if (kotlin.text.h.P(r114.getPath(), "content://mms/", false, 2, null) == true) goto L80;
        Medium r115 = this.f918J;
        if (r115 != null) goto L38;
        Intrinsics.x("mMedium");
        r115 = null;
    L38:
        String r116 = r115.getPath();
        Medium r7 = this.f918J;
        if (r7 != null) goto L41;
        Intrinsics.x("mMedium");
        r7 = null;
    L41:
        Context r8 = getContext();
        Intrinsics.e(r8);
        Uri r9 = Uri.parse(r116);
        Intrinsics.checkNotNullExpressionValue(r9, "parse(originalPath)");
        String r10 = ContextKt.J(r8, r9);
        if (r10 != null) goto L47;
        Medium r20 = this.f918J;
        if (r20 != null) goto L46;
        Intrinsics.x("mMedium");
        r20 = null;
    L46:
        r10 = r20.getPath();
    L47:
        r7.setPath(r10);
        Medium r21 = this.f918J;
        if (r21 != null) goto L51;
        Intrinsics.x("mMedium");
        r21 = null;
    L51:
        if (r21.getPath().length() != 0) goto L53;
        boolean r22 = true;
    L89:
        if (r22 == false) goto L80;
        Context r23 = getContext();     // Catch: Throwable -> L64 Exception -> L66
        Intrinsics.e(r23);     // Catch: Throwable -> L64 Exception -> L66
        InputStream r24 = r23.getContentResolver().openInputStream(Uri.parse(r116));     // Catch: Throwable -> L64 Exception -> L66
        it.sephiroth.android.library.exif2.c r25 = new it.sephiroth.android.library.exif2.c();     // Catch: Throwable -> L64 Exception -> L66
        r25.m(r24, 63);     // Catch: Throwable -> L64 Exception -> L66
        int r26 = it.sephiroth.android.library.exif2.c.m;     // Catch: Throwable -> L64 Exception -> L66
        it.sephiroth.android.library.exif2.f r27 = r25.e(r26);     // Catch: Throwable -> L64 Exception -> L66
        int r28 = -1;
        if (r27 == null) goto L58;
        r28 = r27.q(-1);     // Catch: Throwable -> L64 Exception -> L66
    L58:
        Context r29 = getContext();     // Catch: Throwable -> L64 Exception -> L66
        Intrinsics.e(r29);     // Catch: Throwable -> L64 Exception -> L66
        Bitmap r30 = com.yy.base.memoryrecycle.b.n(r29.getContentResolver().openInputStream(Uri.parse(r116)));     // Catch: Throwable -> L64 Exception -> L66
        Intrinsics.checkNotNullExpressionValue(r30, "original");     // Catch: Throwable -> L64 Exception -> L66
        Bitmap r31 = k0(r30, r28);     // Catch: Throwable -> L64 Exception -> L66
        r25.p(r26, 1);     // Catch: Throwable -> L64 Exception -> L66
        r25.n();     // Catch: Throwable -> L64 Exception -> L66
        Context r32 = getContext();     // Catch: Throwable -> L64 Exception -> L66
        Intrinsics.e(r32);     // Catch: Throwable -> L64 Exception -> L66
        File r33 = new File(r32.getExternalCacheDir(), Uri.parse(r116).getLastPathSegment());     // Catch: Throwable -> L64 Exception -> L66
        FileOutputStream r117 = new FileOutputStream(r33);     // Catch: Throwable -> L64 Exception -> L66
        r31.compress(Bitmap.CompressFormat.JPEG, 100, r117);     // Catch: Exception -> L88 Throwable -> L75
        Medium r34 = this.f918J;     // Catch: Exception -> L88 Throwable -> L75
        if (r34 != null) goto L62;
        Intrinsics.x("mMedium");     // Catch: Exception -> L88 Throwable -> L75
        r34 = null;
    L62:
        String r118 = r33.getAbsolutePath();     // Catch: Exception -> L88 Throwable -> L75
        Intrinsics.checkNotNullExpressionValue(r118, "file.absolutePath");     // Catch: Exception -> L88 Throwable -> L75
        r34.setPath(r118);     // Catch: Exception -> L88 Throwable -> L75
        r117.close();
    L67:
        FragmentActivity r119 = getActivity();     // Catch: Throwable -> L75
        Intrinsics.e(r119);     // Catch: Throwable -> L75
        ContextKt.i0(r119, R.string.unknown_error_occurred, 0, 2, null);     // Catch: Throwable -> L75
        ViewGroup r120 = this.I;     // Catch: Throwable -> L75
        if (r120 != null) goto L71;
        Intrinsics.x("mView");     // Catch: Throwable -> L75
    L72:
        if (r117 == null) goto L74;
        r117.close();
    L74:
        return r3;
    L71:
        r3 = r120;
        goto L72
    L66:
        r117 = null;
    L64:
        Throwable th = th;
    L77:
        if (r2 == 0) goto L79;
        r2.close();
    L79:
        throw th;
    L75:
        th = move-exception;
        r2 = r116;
        th = th;
        goto L77
    L53:
        r22 = false;
    L80:
        FragmentActivity r121 = getActivity();
        Intrinsics.e(r121);
        if ((r121.getWindow().getDecorView().getSystemUiVisibility() & 4) != 4) goto L83;
        r0 = true;
    L83:
        this.u = r0;
        W();
        S();
        this.v = true;
        I();
        r0();
        ViewGroup r122 = this.I;
        if (r122 != null) goto L87;
        Intrinsics.x("mView");
        return null;
    L87:
        return r122;
    L23:
        if ((getActivity() instanceof PhotoActivity) == false) goto L25;
        this.t = true;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r14, e);
        LayoutInflater r123 = LayoutInflater.from(r14);
        Intrinsics.checkNotNullExpressionValue(r123, "from(context)");
        r15 = s.c(r123, r12, false);
        goto L7
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        FragmentActivity r0 = getActivity();
        boolean r1 = false;
        if (r0 != null) goto L5;
    L7:
        if (r1 == false) goto L14;
        L().j.m0();
        if (getContext() == null) goto L14;
        Context r2 = getContext();     // Catch: Exception -> L13
        Intrinsics.e(r2);     // Catch: Exception -> L13
        com.bumptech.glide.c.x(r2).n(L().b);     // Catch: Exception -> L13
    L14:
        this.z.removeCallbacksAndMessages(null);
        if (this.s == 0) goto L17;
        com.yy.hiyo.camera.base.ablum.helpers.b.b(new C40201(this));
    L17:
        this.n = null;
        return;
    L5:
        if (r0.isDestroyed() == true) goto L7;
        r1 = true;
        goto L7
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        p0();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Context r0 = getContext();
        Intrinsics.e(r0);
        com.yy.hiyo.camera.album.helpers.d r1 = ContextKt.m(r0);
        if (this.v == false) goto L10;
        if (r1.n0() == this.D) goto L7;
    L8:
        S();
        goto L10
    L7:
        if (r1.Y() != this.H) goto L8;
    L10:
        if (this.v == true) goto L12;
    L23:
        boolean r2 = r1.O();
        boolean r3 = r1.M();
        if (this.I != null) goto L26;
        Intrinsics.x("mView");
    L26:
        MediaSideScroll r4 = L().g;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.photoBrightnessController");
        e0.d(r4, r2);
        InstantItemSwitch r5 = L().d;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.instantPrevItem");
        e0.d(r5, r3);
        InstantItemSwitch r6 = L().c;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.instantNextItem");
        e0.d(r6, r3);
        p0();
        return;
    L12:
        if (r1.Q() == this.F) goto L14;
    L22:
        this.x = false;
        SubsamplingScaleImageView r7 = L().j;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.subsamplingView");
        e0.a(r7);
        W();
        goto L23
    L14:
        if (r1.p0() != this.G) goto L22;
        Medium r8 = this.f918J;
        if (r8 != null) goto L20;
        Intrinsics.x("mMedium");
        r8 = null;
    L20:
        if (r8.isGIF() == false) goto L23;
        V();
        goto L23
    }

    @Override // androidx.fragment.app.Fragment
    public void setMenuVisibility(boolean r2) {
        super.setMenuVisibility(r2);
        this.t = r2;
        if (this.v == false) goto L11;
        Medium r0 = this.f918J;
        if (r0 != null) goto L8;
        Intrinsics.x("mMedium");
        r0 = null;
    L8:
        if (r0.isGIF() == true) goto L12;
        i0(r2);
        return;
    L12:
        return;
    }
}
