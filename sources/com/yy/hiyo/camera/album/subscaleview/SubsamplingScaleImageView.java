package com.yy.hiyo.camera.album.subscaleview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.net.Uri;
import android.os.AsyncTask;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import androidx.appcompat.widget.AppCompatImageView;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public class SubsamplingScaleImageView extends AppCompatImageView {

    @NotNull
    public static final d p0 = null;
    private static final String q0 = null;
    private static final double r0 = 0.0d;

    @Nullable
    private PointF A;

    @Nullable
    private PointF B;

    @Nullable
    private Float C;

    @Nullable
    private PointF D;
    private int E;
    private boolean F;
    private boolean G;
    private boolean H;
    private int I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f920J;
    private boolean K;
    private int L;

    @Nullable
    private GestureDetector M;

    @Nullable
    private GestureDetector N;

    @Nullable
    private com.yy.hiyo.camera.album.subscaleview.d O;

    @NotNull
    private final ReentrantReadWriteLock P;

    @Nullable
    private PointF Q;

    @Nullable
    private PointF R;

    @Nullable
    private PointF S;
    private float T;
    private float U;
    private final float V;
    private float W;
    private float a;
    private boolean a0;
    private boolean b;

    @Nullable
    private PointF b0;
    private boolean c;

    @Nullable
    private PointF c0;
    private boolean d;

    @Nullable
    private PointF d0;

    @Nullable
    private a e0;
    private boolean f;
    private boolean f0;

    @Nullable
    private e g;
    private boolean g0;
    private float h;

    @Nullable
    private Paint h0;

    @NotNull
    private com.yy.hiyo.camera.album.subscaleview.b<? extends com.yy.hiyo.camera.album.subscaleview.c> i;

    @Nullable
    private Paint i0;

    @NotNull
    private com.yy.hiyo.camera.album.subscaleview.b<? extends com.yy.hiyo.camera.album.subscaleview.d> j;

    @Nullable
    private Paint j0;
    private float k;

    @Nullable
    private f k0;
    private int l;

    @Nullable
    private Matrix l0;
    private int m;

    @NotNull
    private final float[] m0;
    private int n;

    @NotNull
    private final float[] n0;

    @Nullable
    private Bitmap o;
    private final float o0;

    @Nullable
    private Uri p;
    private int q;

    @Nullable
    private Map<Integer, List<g>> r;
    private int s;
    private int t;
    private int u;
    private float v;
    private float w;
    private double x;
    private double y;

    @Nullable
    private PointF z;

    public static final class a {
        private float a;
        private float b;
        private float c;
        private float d;

        @Nullable
        private PointF e;

        @Nullable
        private PointF f;

        @Nullable
        private PointF g;

        @Nullable
        private PointF h;

        @Nullable
        private PointF i;
        private long j;
        private boolean k;
        private int l;
        private long m;

        public a() {
            this.j = 200;
            this.k = true;
            this.l = 2;
            this.m = System.currentTimeMillis();
        }

        public final long a() {
            return this.j;
        }

        public final int b() {
            return this.l;
        }

        public final boolean c() {
            return this.k;
        }

        public final float d() {
            return this.d;
        }

        public final float e() {
            return this.c;
        }

        @Nullable
        public final PointF f() {
            return this.f;
        }

        @Nullable
        public final PointF g() {
            return this.g;
        }

        @Nullable
        public final PointF h() {
            return this.e;
        }

        public final float i() {
            return this.b;
        }

        public final float j() {
            return this.a;
        }

        public final long k() {
            return this.m;
        }

        @Nullable
        public final PointF l() {
            return this.i;
        }

        @Nullable
        public final PointF m() {
            return this.h;
        }

        public final void n(long r1) {
            this.j = r1;
        }

        public final void o(int r1) {
            this.l = r1;
        }

        public final void p(boolean r1) {
            this.k = r1;
        }

        public final void q(float r1) {
            this.d = r1;
        }

        public final void r(float r1) {
            this.c = r1;
        }

        public final void s(@Nullable PointF r1) {
            this.f = r1;
        }

        public final void t(@Nullable PointF r1) {
            this.g = r1;
        }

        public final void u(@Nullable PointF r1) {
            this.e = r1;
        }

        public final void v(float r1) {
            this.b = r1;
        }

        public final void w(float r1) {
            this.a = r1;
        }

        public final void x(long r1) {
            this.m = r1;
        }

        public final void y(@Nullable PointF r1) {
            this.i = r1;
        }

        public final void z(@Nullable PointF r1) {
            this.h = r1;
        }
    }

    public final class b {
        private final float a;

        @Nullable
        private PointF b;
        private float c;
        private long d;
        private int e;
        private boolean f;
        final /* synthetic */ SubsamplingScaleImageView g;

        public b(@NotNull SubsamplingScaleImageView r3, PointF r4) {
            Intrinsics.checkNotNullParameter(r4, "sCenter");
            this.g = r3;
            this.c = SubsamplingScaleImageView.k(r3);
            this.d = 200;
            this.e = 2;
            this.a = r3.getScale();
            this.b = r4;
        }

        public b(@NotNull SubsamplingScaleImageView r3, PointF r4, double r5) {
            Intrinsics.checkNotNullParameter(r4, "sCenter");
            this.g = r3;
            this.c = SubsamplingScaleImageView.k(r3);
            this.d = 200;
            this.e = 2;
            this.a = r3.getScale();
            this.b = r4;
            this.c = (float) Math.toRadians(r5);
        }

        public b(@NotNull SubsamplingScaleImageView r3, PointF r4, float r5) {
            Intrinsics.checkNotNullParameter(r4, "sCenter");
            this.g = r3;
            this.c = SubsamplingScaleImageView.k(r3);
            this.d = 200;
            this.e = 2;
            this.a = r5;
            this.b = r4;
        }

        public b(@NotNull SubsamplingScaleImageView r3, PointF r4, float r5, double r6) {
            Intrinsics.checkNotNullParameter(r4, "sCenter");
            this.g = r3;
            this.c = SubsamplingScaleImageView.k(r3);
            this.d = 200;
            this.e = 2;
            this.a = r5;
            this.b = r4;
            this.c = (float) Math.toRadians(r6);
        }

        public static /* synthetic */ void e(b r0, boolean r1, int r2, Object r3) {
            if ((r2 & 1) == 0) goto L5;
            r1 = false;
        L5:
            r0.d(r1);
        }

        public final void a(long r1) {
            this.d = r1;
        }

        public final void b(int r1) {
            this.e = r1;
        }

        public final void c(boolean r1) {
            this.f = r1;
        }

        public final void d(boolean r7) {
            int r0 = this.g.getWidth() / 2;
            int r1 = this.g.getHeight() / 2;
            if (r7 == true) goto L5;
            SubsamplingScaleImageView r8 = this.g;
            PointF r2 = this.b;
            Intrinsics.e(r2);
            float r3 = r2.x;
            PointF r4 = this.b;
            Intrinsics.e(r4);
            this.b = SubsamplingScaleImageView.s(r8, r3, r4.y, this.a, new PointF());
        L5:
            SubsamplingScaleImageView r9 = this.g;
            a r5 = new a();
            SubsamplingScaleImageView r6 = this.g;
            r5.w(r6.getScale());
            r5.v(this.a);
            r5.r(SubsamplingScaleImageView.k(r6));
            r5.q(this.c);
            r5.x(System.currentTimeMillis());
            r5.t(this.b);
            r5.u(SubsamplingScaleImageView.h(r6));
            r5.s(this.b);
            PointF r10 = this.b;
            Intrinsics.e(r10);
            r5.z(r6.u0(r10));
            r5.y(new PointF(r0, r1));
            r5.x(System.currentTimeMillis());
            SubsamplingScaleImageView.w(r9, r5);
            a r11 = SubsamplingScaleImageView.g(this.g);
            Intrinsics.e(r11);
            r11.n(this.d);
            a r12 = SubsamplingScaleImageView.g(this.g);
            Intrinsics.e(r12);
            r12.p(this.f);
            a r13 = SubsamplingScaleImageView.g(this.g);
            Intrinsics.e(r13);
            r13.o(this.e);
            this.g.invalidate();
        }
    }

    private static final class c extends AsyncTask<Void, Void, Integer> {

        @NotNull
        private final Uri a;

        @NotNull
        private final WeakReference<SubsamplingScaleImageView> b;

        @NotNull
        private final WeakReference<Context> c;

        @NotNull
        private final WeakReference<com.yy.hiyo.camera.album.subscaleview.b<? extends com.yy.hiyo.camera.album.subscaleview.c>> d;

        @Nullable
        private Bitmap e;

        @Nullable
        private Exception f;

        public c(@NotNull SubsamplingScaleImageView r2, @NotNull Context r3, @NotNull com.yy.hiyo.camera.album.subscaleview.b<? extends com.yy.hiyo.camera.album.subscaleview.c> r4, @NotNull Uri r5) {
            Intrinsics.checkNotNullParameter(r2, "view");
            Intrinsics.checkNotNullParameter(r3, "context");
            Intrinsics.checkNotNullParameter(r4, "decoderFactory");
            Intrinsics.checkNotNullParameter(r5, "source");
            this.a = r5;
            this.b = new WeakReference(r2);
            this.c = new WeakReference(r3);
            this.d = new WeakReference(r4);
        }

        @Nullable
        protected Integer a(@NotNull Void... r4) {
            Intrinsics.checkNotNullParameter(r4, "params");
            Context r5 = this.c.get();     // Catch: OutOfMemoryError -> L9 Exception -> L11
            com.yy.hiyo.camera.album.subscaleview.b<? extends com.yy.hiyo.camera.album.subscaleview.c> r0 = this.d.get();     // Catch: OutOfMemoryError -> L9 Exception -> L11
            SubsamplingScaleImageView r1 = this.b.get();     // Catch: OutOfMemoryError -> L9 Exception -> L11
            if (r5 == null) goto L17;
            if (r0 == null) goto L18;
            if (r1 == null) goto L19;
            SubsamplingScaleImageView.e(r1, "BitmapLoadTask.doInBackground");     // Catch: OutOfMemoryError -> L9 Exception -> L11
            this.e = r0.a().a(r5, this.a);     // Catch: OutOfMemoryError -> L9 Exception -> L11
            return Integer.valueOf(r1.getOrientation());
        L19:
            return null;
        L18:
            return null;
        L17:
            return null;
        L11:
            e = move-exception;
            Log.e(SubsamplingScaleImageView.n(), "Failed to load bitmap", e);
            this.f = e;
            return null;
        L9:
            e = move-exception;
            Log.e(SubsamplingScaleImageView.n(), "Failed to load bitmap - OutOfMemoryError " + e);
            this.f = new RuntimeException(e);
            return null;
        }

        protected void b(@Nullable Integer r3) {
            SubsamplingScaleImageView r0 = this.b.get();
            Bitmap r1 = this.e;
            if (r1 == null) goto L8;
            if (r3 == null) goto L8;
            if (r0 == null) goto L14;
            SubsamplingScaleImageView.t(r0, r1, r3.intValue());
            return;
        L14:
            return;
        L8:
            if (this.f == null) goto L16;
            if (r0 == null) goto L17;
            e r4 = r0.getOnImageEventListener();
            if (r4 == null) goto L18;
            Exception r2 = this.f;
            Intrinsics.e(r2);
            r4.c(r2);
            return;
        L18:
            return;
        L17:
            return;
        }

        @Override // android.os.AsyncTask
        public /* bridge */ /* synthetic */ Integer doInBackground(Void[] r1) {
            return a(r1);
        }

        @Override // android.os.AsyncTask
        public /* bridge */ /* synthetic */ void onPostExecute(Integer r1) {
            b(r1);
        }
    }

    public static final class d {
        private d() {
        }

        public /* synthetic */ d(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface e {
        void a(int r1);

        void b();

        void c(@NotNull Exception r1);
    }

    public static final class f {
        private float a;

        @NotNull
        private PointF b;
        private float c;

        public f(float r2, @NotNull PointF r3, float r4) {
            Intrinsics.checkNotNullParameter(r3, "vTranslate");
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        public final float a() {
            return this.c;
        }

        public final float b() {
            return this.a;
        }

        @NotNull
        public final PointF c() {
            return this.b;
        }

        public final void d(float r1) {
            this.c = r1;
        }

        public final void e(float r1) {
            this.a = r1;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof f) == true) goto L8;
            return false;
        L8:
            f r6 = (f) r5;
            if (Float.compare(this.a, r6.a) == 0) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.b, r6.b) == true) goto L15;
            return false;
        L15:
            if (Float.compare(this.c, r6.c) == 0) goto L17;
            return false;
        L17:
            return true;
        }

        public int hashCode() {
            return (((Float.floatToIntBits(this.a) * 31) + this.b.hashCode()) * 31) + Float.floatToIntBits(this.c);
        }

        @NotNull
        public String toString() {
            return "ScaleTranslateRotate(scale=" + this.a + ", vTranslate=" + this.b + ", rotate=" + this.c + ')';
        }
    }

    public static final class g {

        @Nullable
        private Rect a;
        private int b;

        @Nullable
        private Bitmap c;
        private boolean d;
        private boolean e;

        @Nullable
        private Rect f;

        @Nullable
        private Rect g;

        public g() {
        }

        @Nullable
        public final Bitmap a() {
            return this.c;
        }

        @Nullable
        public final Rect b() {
            return this.g;
        }

        public final boolean c() {
            return this.d;
        }

        @Nullable
        public final Rect d() {
            return this.a;
        }

        public final int e() {
            return this.b;
        }

        @Nullable
        public final Rect f() {
            return this.f;
        }

        public final boolean g() {
            return this.e;
        }

        public final void h(@Nullable Bitmap r1) {
            this.c = r1;
        }

        public final void i(@Nullable Rect r1) {
            this.g = r1;
        }

        public final void j(boolean r1) {
            this.d = r1;
        }

        public final void k(@Nullable Rect r1) {
            this.a = r1;
        }

        public final void l(int r1) {
            this.b = r1;
        }

        public final void m(@Nullable Rect r1) {
            this.f = r1;
        }

        public final void n(boolean r1) {
            this.e = r1;
        }
    }

    private static final class h extends AsyncTask<Void, Void, Bitmap> {

        @NotNull
        private final WeakReference<SubsamplingScaleImageView> a;

        @NotNull
        private final WeakReference<com.yy.hiyo.camera.album.subscaleview.d> b;

        @NotNull
        private final WeakReference<g> c;

        @Nullable
        private Exception d;

        public h(@NotNull SubsamplingScaleImageView r2, @NotNull com.yy.hiyo.camera.album.subscaleview.d r3, @NotNull g r4) {
            Intrinsics.checkNotNullParameter(r2, "view");
            Intrinsics.checkNotNullParameter(r3, "decoder");
            Intrinsics.checkNotNullParameter(r4, "tile");
            this.a = new WeakReference(r2);
            this.b = new WeakReference(r3);
            this.c = new WeakReference(r4);
            r4.j(true);
        }

        @Nullable
        protected Bitmap a(@NotNull Void... r7) {
            Intrinsics.checkNotNullParameter(r7, "params");
            SubsamplingScaleImageView r8 = this.a.get();     // Catch: OutOfMemoryError -> L26 Exception -> L28
            com.yy.hiyo.camera.album.subscaleview.d r0 = this.b.get();     // Catch: OutOfMemoryError -> L26 Exception -> L28
            g r1 = this.c.get();     // Catch: OutOfMemoryError -> L26 Exception -> L28
            if (r0 == null) goto L22;
            if (r1 == null) goto L22;
            if (r8 == null) goto L22;
            if (r0.isReady() == false) goto L22;
            if (r1.g() == false) goto L22;
            StringBuilder r3 = new StringBuilder();     // Catch: OutOfMemoryError -> L26 Exception -> L28
            r3.append("TileLoadTask.doInBackground, tile.sRect=");     // Catch: OutOfMemoryError -> L26 Exception -> L28
            Rect r4 = r1.d();     // Catch: OutOfMemoryError -> L26 Exception -> L28
            Intrinsics.f(r4, "null cannot be cast to non-null type android.graphics.Rect");     // Catch: OutOfMemoryError -> L26 Exception -> L28
            r3.append(r4);     // Catch: OutOfMemoryError -> L26 Exception -> L28
            r3.append(", tile.sampleSize=");     // Catch: OutOfMemoryError -> L26 Exception -> L28
            r3.append(r1.e());     // Catch: OutOfMemoryError -> L26 Exception -> L28
            SubsamplingScaleImageView.e(r8, r3.toString());     // Catch: OutOfMemoryError -> L26 Exception -> L28
            SubsamplingScaleImageView.j(r8).readLock().lock();     // Catch: OutOfMemoryError -> L26 Exception -> L28
        L19:
            th = move-exception;
            SubsamplingScaleImageView.j(r8).readLock().unlock();     // Catch: OutOfMemoryError -> L26 Exception -> L28
            throw th;     // Catch: OutOfMemoryError -> L26 Exception -> L28
        L13:
            if (r0.isReady() == false) goto L17;
            SubsamplingScaleImageView.f(r8, r1.d(), r1.b());     // Catch: Throwable -> L19
            Rect r2 = r1.b();     // Catch: Throwable -> L19
            Intrinsics.e(r2);     // Catch: Throwable -> L19
            Bitmap r5 = r0.c(r2, r1.e());     // Catch: Throwable -> L19
            SubsamplingScaleImageView.j(r8).readLock().unlock();     // Catch: OutOfMemoryError -> L26 Exception -> L28
            return r5;
        L17:
            r1.j(false);     // Catch: Throwable -> L19
            SubsamplingScaleImageView.j(r8).readLock().unlock();     // Catch: OutOfMemoryError -> L26 Exception -> L28
            return null;
        L22:
            if (r1 == null) goto L35;
            r1.j(false);     // Catch: OutOfMemoryError -> L26 Exception -> L28
            return null;
        L35:
            return null;
        L28:
            e = move-exception;
            Log.e(SubsamplingScaleImageView.n(), "Failed to decode tile " + e);
            this.d = e;
            return null;
        L26:
            e = move-exception;
            Log.e(SubsamplingScaleImageView.n(), "Failed to decode tile - OutOfMemoryError " + e);
            this.d = new RuntimeException(e);
            return null;
        }

        protected void b(@Nullable Bitmap r3) {
            SubsamplingScaleImageView r0 = this.a.get();
            g r1 = this.c.get();
            if (r0 == null) goto L8;
            if (r1 == null) goto L9;
            if (r3 == null) goto L10;
            r1.h(r3);
            r1.j(false);
            SubsamplingScaleImageView.u(r0);
            return;
        L10:
            return;
        L9:
            return;
        }

        @Override // android.os.AsyncTask
        public /* bridge */ /* synthetic */ Bitmap doInBackground(Void[] r1) {
            return a(r1);
        }

        @Override // android.os.AsyncTask
        public /* bridge */ /* synthetic */ void onPostExecute(Bitmap r1) {
            b(r1);
        }
    }

    private static final class i extends AsyncTask<Void, Void, int[]> {

        @NotNull
        private final Uri a;

        @NotNull
        private final WeakReference<SubsamplingScaleImageView> b;

        @NotNull
        private final WeakReference<Context> c;

        @NotNull
        private final WeakReference<com.yy.hiyo.camera.album.subscaleview.b<? extends com.yy.hiyo.camera.album.subscaleview.d>> d;

        @Nullable
        private com.yy.hiyo.camera.album.subscaleview.d e;

        @Nullable
        private Exception f;

        public i(@NotNull SubsamplingScaleImageView r2, @NotNull Context r3, @NotNull com.yy.hiyo.camera.album.subscaleview.b<? extends com.yy.hiyo.camera.album.subscaleview.d> r4, @NotNull Uri r5) {
            Intrinsics.checkNotNullParameter(r2, "view");
            Intrinsics.checkNotNullParameter(r3, "context");
            Intrinsics.checkNotNullParameter(r4, "decoderFactory");
            Intrinsics.checkNotNullParameter(r5, "source");
            this.a = r5;
            this.b = new WeakReference(r2);
            this.c = new WeakReference(r3);
            this.d = new WeakReference(r4);
        }

        @Nullable
        protected int[] a(@NotNull Void... r5) {
            Intrinsics.checkNotNullParameter(r5, "params");
            Context r6 = this.c.get();     // Catch: Exception -> L9
            com.yy.hiyo.camera.album.subscaleview.b<? extends com.yy.hiyo.camera.album.subscaleview.d> r0 = this.d.get();     // Catch: Exception -> L9
            SubsamplingScaleImageView r1 = this.b.get();     // Catch: Exception -> L9
            if (r6 == null) goto L15;
            if (r0 == null) goto L16;
            if (r1 == null) goto L17;
            SubsamplingScaleImageView.e(r1, "TilesInitTask.doInBackground");     // Catch: Exception -> L9
            com.yy.hiyo.camera.album.subscaleview.d r2 = r0.a();     // Catch: Exception -> L9
            this.e = r2;     // Catch: Exception -> L9
            Intrinsics.e(r2);     // Catch: Exception -> L9
            Point r7 = r2.b(r6, this.a);     // Catch: Exception -> L9
            return new int[]{r7.x, r7.y, r1.getOrientation()};
        L17:
            return null;
        L16:
            return null;
        L15:
            return null;
        L9:
            e = move-exception;
            this.f = e;
            return null;
        }

        protected void b(@Nullable int[] r6) {
            SubsamplingScaleImageView r0 = this.b.get();
            if (r0 == null) goto L16;
            com.yy.hiyo.camera.album.subscaleview.d r1 = this.e;
            if (r1 == null) goto L11;
            if (r6 == null) goto L11;
            if (r6.length != 3) goto L11;
            Intrinsics.e(r1);
            SubsamplingScaleImageView.v(r0, r1, r6[0], r6[1], r6[2]);
            return;
        L11:
            if (this.f == null) goto L18;
            e r7 = r0.getOnImageEventListener();
            if (r7 == null) goto L19;
            Exception r2 = this.f;
            Intrinsics.e(r2);
            r7.c(r2);
            return;
        L19:
            return;
        L18:
            return;
        }

        @Override // android.os.AsyncTask
        public /* bridge */ /* synthetic */ int[] doInBackground(Void[] r1) {
            return a(r1);
        }

        @Override // android.os.AsyncTask
        public /* bridge */ /* synthetic */ void onPostExecute(int[] r1) {
            b(r1);
        }
    }

    public static final class j extends com.yy.hiyo.camera.album.subscaleview.e {
        final /* synthetic */ SubsamplingScaleImageView a;
        final /* synthetic */ Context b;

        j(SubsamplingScaleImageView r1, Context r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.camera.album.subscaleview.e
        protected boolean a(@Nullable MotionEvent r5, @Nullable MotionEvent r6, float r7, float r8) {
            if (SubsamplingScaleImageView.q(this.a) == false) goto L21;
            if (SubsamplingScaleImageView.p(this.a) == null) goto L21;
            if (r5 == null) goto L21;
            if (r6 == null) goto L21;
            if (Math.abs(r5.getX() - r6.getX()) > 50.0f) goto L13;
            if (Math.abs(r5.getY() - r6.getY()) <= 50.0f) goto L21;
        L13:
            if (Math.abs(r7) > 500.0f) goto L17;
            if (Math.abs(r8) <= 500.0f) goto L21;
        L17:
            if (SubsamplingScaleImageView.r(this.a) == true) goto L21;
            double r9 = r7;
            double r10 = r8;
            float r0 = (float) ((SubsamplingScaleImageView.i(this.a) * r9) - ((-SubsamplingScaleImageView.m(this.a)) * r10));
            float r11 = (float) ((r9 * (-SubsamplingScaleImageView.m(this.a))) + (r10 * SubsamplingScaleImageView.i(this.a)));
            PointF r12 = SubsamplingScaleImageView.p(this.a);
            Intrinsics.e(r12);
            float r13 = r12.x + (r0 * 0.25f);
            PointF r1 = SubsamplingScaleImageView.p(this.a);
            Intrinsics.e(r1);
            PointF r14 = new PointF(r13, r1.y + (r11 * 0.25f));
            b r15 = new b(this.a, new PointF(((this.a.getWidth() / 2) - r14.x) / this.a.getScale(), ((this.a.getHeight() / 2) - r14.y) / this.a.getScale()));
            r15.c(true);
            r15.b(1);
            r15.a(300);
            b.e(r15, false, 1, null);
            return true;
        L21:
            return super.a(r5, r6, r7, r8);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(@NotNull MotionEvent r5) {
            Intrinsics.checkNotNullParameter(r5, "event");
            if (SubsamplingScaleImageView.q(this.a) == false) goto L9;
            if (SubsamplingScaleImageView.p(this.a) == null) goto L9;
            SubsamplingScaleImageView.x(this.a, this.b);
            SubsamplingScaleImageView.F(this.a, new PointF(r5.getX(), r5.getY()));
            SubsamplingScaleImageView r0 = this.a;
            PointF r2 = SubsamplingScaleImageView.p(this.a);
            Intrinsics.e(r2);
            float r3 = r2.x;
            PointF r4 = SubsamplingScaleImageView.p(this.a);
            Intrinsics.e(r4);
            SubsamplingScaleImageView.G(r0, new PointF(r3, r4.y));
            SubsamplingScaleImageView r1 = this.a;
            SubsamplingScaleImageView.E(r1, r1.getScale());
            SubsamplingScaleImageView.D(this.a, true);
            SubsamplingScaleImageView.H(this.a, true);
            SubsamplingScaleImageView.y(this.a, -1.0f);
            SubsamplingScaleImageView r6 = this.a;
            PointF r7 = SubsamplingScaleImageView.o(r6);
            Intrinsics.e(r7);
            SubsamplingScaleImageView.A(r6, r6.D0(r7));
            SubsamplingScaleImageView.C(this.a, new PointF(r5.getX(), r5.getY()));
            SubsamplingScaleImageView r8 = this.a;
            PointF r9 = SubsamplingScaleImageView.l(this.a);
            Intrinsics.e(r9);
            float r10 = r9.x;
            PointF r11 = SubsamplingScaleImageView.l(this.a);
            Intrinsics.e(r11);
            SubsamplingScaleImageView.B(r8, new PointF(r10, r11.y));
            SubsamplingScaleImageView.z(this.a, false);
            return false;
        L9:
            return super.onDoubleTapEvent(r5);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(@NotNull MotionEvent r2) {
            Intrinsics.checkNotNullParameter(r2, "event");
            this.a.performClick();
            return true;
        }
    }

    public static final class k extends GestureDetector.SimpleOnGestureListener {
        final /* synthetic */ SubsamplingScaleImageView a;

        k(SubsamplingScaleImageView r1) {
            this.a = r1;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(@NotNull MotionEvent r2) {
            Intrinsics.checkNotNullParameter(r2, "event");
            this.a.performClick();
            return true;
        }
    }

    static {
        p0 = new d(null);
        q0 = SubsamplingScaleImageView.class.getSimpleName();
        r0 = Math.toRadians(20.0d);
    }

    @JvmOverloads
    public SubsamplingScaleImageView(@NotNull Context r5, @Nullable AttributeSet r6) {
        Intrinsics.checkNotNullParameter(r5, "context");
        super(r5, r6);
        this.a = 2.0f;
        this.c = true;
        this.h = 1.0f;
        this.i = new com.yy.hiyo.camera.album.subscaleview.a(com.yy.hiyo.camera.album.subscaleview.f.class);
        this.j = new com.yy.hiyo.camera.album.subscaleview.a(com.yy.hiyo.camera.album.subscaleview.g.class);
        this.s = -1;
        this.t = Integer.MAX_VALUE;
        this.u = Integer.MAX_VALUE;
        this.x = Math.cos(0.0d);
        this.y = Math.sin(0.0d);
        this.P = new ReentrantReadWriteLock(true);
        this.m0 = new float[8];
        this.n0 = new float[8];
        this.o0 = getResources().getDisplayMetrics().density;
        setMinimumDpi(160);
        setDoubleTapZoomDpi(160);
        setMinimumTileDpi(320);
        setGestureDetector(r5);
        this.V = TypedValue.applyDimension(1, 20.0f, r5.getResources().getDisplayMetrics());
    }

    public static final /* synthetic */ void A(SubsamplingScaleImageView r1, PointF r2) {
        r1.c0 = r2;
    }

    private final boolean A0(g r14) {
        if (this.w != 0.0f) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L18;
        float r2 = G0(0.0f);
        float r4 = G0(getWidth());
        float r3 = H0(0.0f);
        float r5 = H0(getHeight());
        Rect r6 = r14.d();
        Intrinsics.e(r6);
        if (r2 > r6.right) goto L16;
        Rect r7 = r14.d();
        Intrinsics.e(r7);
        if (r7.left > r4) goto L16;
        Rect r8 = r14.d();
        Intrinsics.e(r8);
        if (r3 > r8.bottom) goto L16;
        Rect r15 = r14.d();
        Intrinsics.e(r15);
        if (r15.top > r5) goto L16;
        return true;
    L16:
        return false;
    L18:
        Rect r9 = r14.d();
        Intrinsics.e(r9);
        float r10 = r9.left;
        Rect r11 = r14.d();
        Intrinsics.e(r11);
        Rect r12 = r14.d();
        Intrinsics.e(r12);
        float r13 = r12.right;
        Rect r16 = r14.d();
        Intrinsics.e(r16);
        Rect r17 = r14.d();
        Intrinsics.e(r17);
        float r18 = r17.right;
        Rect r19 = r14.d();
        Intrinsics.e(r19);
        Rect r20 = r14.d();
        Intrinsics.e(r20);
        float r21 = r20.left;
        Rect r110 = r14.d();
        Intrinsics.e(r110);
        PointF[] r22 = {w0(this, r10, r11.top, null, 4, null), w0(this, r13, r16.top, null, 4, null), w0(this, r18, r19.bottom, null, 4, null), w0(this, r21, r110.bottom, null, 4, null)};
        int r111 = 0;
    L19:
        if (r111 >= 4) goto L24;
        if (r22[r111] == null) goto L22;
        r111 = r111 + 1;
        goto L19
    L22:
        return false;
    L24:
        double r23 = ((double) this.w) % 6.283185307179586d;
        if (r23 >= 1.5707963267948966d) goto L37;
        PointF r112 = r22[0];
        Intrinsics.e(r112);
        if (r112.y > getHeight()) goto L35;
        PointF r113 = r22[1];
        Intrinsics.e(r113);
        if (r113.x < 0.0f) goto L35;
        PointF r114 = r22[2];
        Intrinsics.e(r114);
        if (r114.y < 0.0f) goto L35;
        PointF r115 = r22[3];
        Intrinsics.e(r115);
        if (r115.x > getWidth()) goto L35;
        return true;
    L35:
        return false;
    L37:
        if (r23 >= 3.141592653589793d) goto L48;
        PointF r116 = r22[3];
        Intrinsics.e(r116);
        if (r116.y > getHeight()) goto L35;
        PointF r117 = r22[0];
        Intrinsics.e(r117);
        if (r117.x < 0.0f) goto L35;
        PointF r118 = r22[1];
        Intrinsics.e(r118);
        if (r118.y < 0.0f) goto L35;
        PointF r119 = r22[2];
        Intrinsics.e(r119);
        if (r119.x > getWidth()) goto L35;
        return true;
    L48:
        if (r23 >= 4.71238898038469d) goto L58;
        PointF r120 = r22[2];
        Intrinsics.e(r120);
        if (r120.y > getHeight()) goto L35;
        PointF r121 = r22[3];
        Intrinsics.e(r121);
        if (r121.x < 0.0f) goto L35;
        PointF r122 = r22[0];
        Intrinsics.e(r122);
        if (r122.y < 0.0f) goto L35;
        PointF r123 = r22[1];
        Intrinsics.e(r123);
        if (r123.x > getWidth()) goto L35;
        return true;
    L58:
        PointF r124 = r22[1];
        Intrinsics.e(r124);
        if (r124.y > getHeight()) goto L35;
        PointF r125 = r22[2];
        Intrinsics.e(r125);
        if (r125.x < 0.0f) goto L35;
        PointF r126 = r22[3];
        Intrinsics.e(r126);
        if (r126.y < 0.0f) goto L35;
        PointF r127 = r22[0];
        Intrinsics.e(r127);
        if (r127.x > getWidth()) goto L35;
        return true;
    L5:
        r1 = false;
        goto L6
    }

    public static final /* synthetic */ void B(SubsamplingScaleImageView r1, PointF r2) {
        r1.b0 = r2;
    }

    private final PointF B0(float r6, float r7, float r8) {
        int r1 = getWidth() / 2;
        int r2 = getHeight() / 2;
        if (this.k0 != null) goto L5;
        this.k0 = new f(0.0f, new PointF(0.0f, 0.0f), 0.0f);
    L5:
        f r3 = this.k0;
        Intrinsics.e(r3);
        r3.e(r8);
        f r4 = this.k0;
        Intrinsics.e(r4);
        r4.c().set(r1 - (r6 * r8), r2 - (r7 * r8));
        f r9 = this.k0;
        Intrinsics.e(r9);
        W(r9);
        f r10 = this.k0;
        Intrinsics.e(r10);
        return r10.c();
    }

    public static final /* synthetic */ void C(SubsamplingScaleImageView r1, PointF r2) {
        r1.d0 = r2;
    }

    private final PointF C0(float r13, float r14, PointF r15) {
        if (this.z != null) goto L6;
        return null;
    L6:
        float r16 = G0(r13);
        float r17 = H0(r14);
        if (this.w != 0.0f) goto L9;
        boolean r1 = true;
    L10:
        if (r1 == false) goto L12;
        r15.set(r16, r17);
    L13:
        return r15;
    L12:
        float r2 = G0(getWidth() / 2);
        float r3 = H0(getHeight() / 2);
        float r18 = r16 - r2;
        double r4 = this.x;
        double r6 = r17 - r3;
        double r8 = this.y;
        r15.x = ((float) ((((double) r18) * r4) + (r6 * r8))) + r2;
        r15.y = ((float) ((((double) (-r18)) * r8) + (r6 * r4))) + r3;
        goto L13
    L9:
        r1 = false;
        goto L10
    }

    public static final /* synthetic */ void D(SubsamplingScaleImageView r1, boolean r2) {
        r1.H = r2;
    }

    public static final /* synthetic */ void E(SubsamplingScaleImageView r1, float r2) {
        r1.v = r2;
    }

    public static final /* synthetic */ void F(SubsamplingScaleImageView r1, PointF r2) {
        r1.R = r2;
    }

    static /* synthetic */ PointF F0(SubsamplingScaleImageView r1, float r2, float r3, PointF r4, int r5, Object r6) {
        if (r6 != null) goto L9;
        if ((r5 & 4) == 0) goto L7;
        r4 = new PointF();
    L7:
        return r1.C0(r2, r3, r4);
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: viewToSourceCoord");
    }

    public static final /* synthetic */ void G(SubsamplingScaleImageView r1, PointF r2) {
        r1.A = r2;
    }

    private final float G0(float r2) {
        PointF r1 = this.z;
        if (r1 != null) goto L5;
        return Float.NaN;
    L5:
        Intrinsics.e(r1);
        return (r2 - r1.x) / this.k;
    }

    public static final /* synthetic */ void H(SubsamplingScaleImageView r1, boolean r2) {
        r1.F = r2;
    }

    private final float H0(float r2) {
        PointF r1 = this.z;
        if (r1 != null) goto L5;
        return Float.NaN;
    L5:
        Intrinsics.e(r1);
        return (r2 - r1.y) / this.k;
    }

    private final void I() {
        this.G = false;
        double r7 = X(Math.toDegrees(this.w));
        float r6 = getFullScale();
        if (this.k >= r6) goto L5;
        b.e(new b(this, new PointF(this.l / 2.0f, this.m / 2.0f), r6, r7), false, 1, null);
        return;
    L5:
        if (getHeight() < (this.m * this.k)) goto L7;
    L9:
        boolean r1 = false;
    L10:
        PointF r3 = D0(new PointF(getWidth() / 2.0f, getHeight() / 2.0f));
        Intrinsics.e(r3);
        b r4 = new b(this, r3, r7);
        if (r1 == false) goto L13;
        long r5 = 10;
    L14:
        r4.a(r5);
        b.e(r4, false, 1, null);
        return;
    L13:
        r5 = 200;
        goto L14
    L7:
        if (getWidth() >= (this.l * this.k)) goto L9;
        r1 = true;
        goto L10
    }

    private final int J(float r4) {
        if (this.s <= 0) goto L5;
        DisplayMetrics r1 = getResources().getDisplayMetrics();
        r4 = r4 * (this.s / ((r1.xdpi + r1.ydpi) / 2));
    L5:
        int r2 = (int) (r0() * r4);
        int r5 = (int) (q0() * r4);
        if (r2 == 0) goto L23;
        if (r5 == 0) goto L27;
        int r3 = 1;
        if (q0() <= r5) goto L12;
    L15:
        int r6 = Math.round(q0() / r5);
        int r7 = Math.round(r0() / r2);
        if (r6 < r7) goto L19;
        r6 = r7;
    L19:
        int r8 = r3 * 2;
        if (r8 >= r6) goto L22;
        r3 = r8;
        goto L19
    L22:
        return r3;
    L12:
        if (r0() > r2) goto L15;
        r6 = 1;
        goto L19
    L27:
        return 32;
    L23:
        return 32;
    }

    private final boolean K() {
        boolean r1 = getIsBaseLayerReady();
        if (this.g0 == true) goto L6;
        if (r1 == false) goto L6;
        k0();
        this.g0 = true;
    L6:
        return r1;
    }

    private final boolean L() {
        if (getWidth() > 0) goto L5;
    L15:
        boolean r1 = false;
    L17:
        if (this.f0 == true) goto L22;
        if (r1 == false) goto L22;
        k0();
        this.f0 = true;
        g0();
        e r2 = this.g;
        if (r2 == null) goto L22;
        r2.b();
    L22:
        return r1;
    L5:
        if (getHeight() <= 0) goto L15;
        if (this.l <= 0) goto L15;
        if (this.m <= 0) goto L15;
        if (this.o == null) goto L13;
    L14:
        r1 = true;
        goto L17
    L13:
        if (getIsBaseLayerReady() == false) goto L15;
        goto L14
    }

    private final void M() {
        if (this.h0 != null) goto L6;
        Paint r1 = new Paint();
        r1.setAntiAlias(true);
        r1.setFilterBitmap(true);
        r1.setDither(true);
        this.h0 = r1;
    L6:
        if (this.i0 == null) goto L10;
        if (this.j0 == null) goto L10;
        return;
    L10:
        if (this.f == false) goto L14;
        Paint r2 = new Paint();
        r2.setTextSize(l0(12));
        r2.setColor(-65281);
        r2.setStyle(Paint.Style.FILL);
        this.i0 = r2;
        Paint r3 = new Paint();
        r3.setColor(-65281);
        r3.setStyle(Paint.Style.STROKE);
        r3.setStrokeWidth(l0(1));
        this.j0 = r3;
        return;
    }

    private final void N(String r1) {
    }

    private final float O(float r1, float r2, float r3, float r4) {
        float r5 = r1 - r2;
        float r6 = r3 - r4;
        return (float) Math.sqrt((r5 * r5) + (r6 * r6));
    }

    private final void P(PointF r9) {
        float r1 = Math.min(this.a, this.h);
        if (this.k > (((double) r1) * 0.9d)) goto L5;
    L8:
        boolean r2 = true;
    L10:
        if (this.l != this.m) goto L12;
    L32:
        if (r2 == true) goto L35;
        r1 = getFullScale();
    L35:
        Intrinsics.e(r9);
        b r3 = new b(this, r9, r1);
    L36:
        b.e(r3, false, 1, null);
    L37:
        invalidate();
        return;
    L12:
        if (this.b == false) goto L32;
        if (r2 == true) goto L17;
    L22:
        r1 = getFullScale();
    L24:
        if (this.k != 1.0f) goto L26;
        boolean r4 = true;
    L27:
        if (r4 == true) goto L31;
        if (r2 == false) goto L30;
        Intrinsics.e(r9);
        r3 = new b(this, r9, r1);
        goto L36
    L30:
        Intrinsics.e(r9);
        b.e(new b(this, r9, 1.0f), false, 1, null);
        goto L37
    L31:
        Intrinsics.e(r9);
        r3 = new b(this, r9, r1);
        goto L36
    L26:
        r4 = false;
        goto L27
    L17:
        if (this.k != 1.0f) goto L19;
        boolean r5 = true;
    L20:
        if (r5 == true) goto L22;
    L19:
        r5 = false;
        goto L20
    L5:
        if (c0() == true) goto L8;
        r2 = false;
        goto L10
    }

    private final float Q(int r8, long r9, float r11, float r12, long r13, float r15) {
        if (r9 != r13) goto L6;
        return r15;
    L6:
        if (r8 != 1) goto L9;
        return S(r9, r11, r12, r13);
    L9:
        return R(r9, r11, r12, r13);
    }

    private final float R(long r1, float r3, float r4, long r5) {
        float r2 = r1 / (r5 / 2.0f);
        if (r2 < 1.0f) goto L7;
        float r6 = r2 - 1.0f;
        return (((-r4) / 2.0f) * ((r6 * (r6 - 2)) - 1)) + r3;
    L7:
        return (((r4 / 2.0f) * r2) * r2) + r3;
    }

    private final float S(long r1, float r3, float r4, long r5) {
        float r2 = r1 / r5;
        return (((-r4) * r2) * (r2 - 2)) + r3;
    }

    private final void T(AsyncTask<Void, Void, ?> r3) {
        r3.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    private final void U(Rect r6, Rect r7) {
        int r1 = getRequiredRotation();
        if (r1 != 0) goto L5;
        if (r6 == null) goto L17;
        Intrinsics.e(r7);
        r7.set(r6);
        return;
    L17:
        return;
    L5:
        if (r1 == 90) goto L10;
        Intrinsics.e(r7);
        if (r1 == 180) goto L9;
        int r2 = this.l;
        Intrinsics.e(r6);
        r7.set(r2 - r6.bottom, r6.left, this.l - r6.top, r6.right);
        return;
    L9:
        int r3 = this.l;
        Intrinsics.e(r6);
        int r4 = r3 - r6.right;
        int r5 = this.m;
        int r8 = r5 - r6.bottom;
        int r9 = this.l - r6.left;
        int r10 = r6.top;
    L11:
        r7.set(r4, r8, r9, r5 - r10);
        return;
    L10:
        Intrinsics.e(r7);
        Intrinsics.e(r6);
        r4 = r6.top;
        r5 = this.m;
        r8 = r5 - r6.right;
        r9 = r6.bottom;
        r10 = r6.left;
        goto L11
    }

    private final void V() {
        if (this.z != null) goto L5;
        boolean r1 = true;
        this.z = new PointF(0.0f, 0.0f);
    L7:
        if (this.k0 != null) goto L9;
        this.k0 = new f(0.0f, new PointF(0.0f, 0.0f), 0.0f);
    L9:
        f r2 = this.k0;
        Intrinsics.e(r2);
        r2.e(this.k);
        f r3 = this.k0;
        Intrinsics.e(r3);
        PointF r4 = r3.c();
        PointF r5 = this.z;
        Intrinsics.e(r5);
        r4.set(r5);
        f r6 = this.k0;
        Intrinsics.e(r6);
        r6.d(this.w);
        f r7 = this.k0;
        Intrinsics.e(r7);
        W(r7);
        f r8 = this.k0;
        Intrinsics.e(r8);
        this.k = r8.b();
        PointF r9 = this.z;
        Intrinsics.e(r9);
        f r10 = this.k0;
        Intrinsics.e(r10);
        r9.set(r10.c());
        f r11 = this.k0;
        Intrinsics.e(r11);
        setRotationInternal(r11.a());
        if (r1 == false) goto L13;
        PointF r12 = this.z;
        Intrinsics.e(r12);
        r12.set(B0(r0() / 2, q0() / 2, this.k));
        return;
    L13:
        return;
    L5:
        r1 = false;
        goto L7
    }

    private final void W(f r18) {
        PointF r1 = r18.c();
        float r2 = e0(r18.b());
        float r3 = r0() * r2;
        float r4 = q0() * r2;
        double r5 = X(Math.toDegrees(this.w));
        boolean r7 = true;
        if (r5 != 90.0d) goto L5;
        boolean r9 = true;
    L7:
        if (r9 == false) goto L9;
    L15:
        r1.x = Math.max(r1.x, (getWidth() - r3) + ((getHeight() - getWidth()) / 2.0f));
        float r10 = Math.min(r1.y, (getHeight() - getWidth()) / 2.0f);
    L16:
        r1.y = r10;
        if (r5 != 90.0d) goto L19;
        boolean r11 = true;
    L20:
        if (r11 == false) goto L22;
    L28:
        r1.x = Math.min(r1.x, (-(getHeight() - getWidth())) / 2.0f);
        float r12 = Math.max(r1.y, (((getHeight() - getWidth()) / 2.0f) - r4) + getWidth());
    L29:
        r1.y = r12;
        if (r5 != 90.0d) goto L32;
        boolean r13 = true;
    L33:
        if (r13 == true) goto L40;
        if (r5 == 270.0d) goto L38;
        r7 = false;
    L38:
        if (r7 == true) goto L40;
    L46:
        r18.e(r2);
        return;
    L40:
        if (r3 >= getWidth()) goto L44;
        if (r4 < getWidth()) goto L46;
    L44:
        if (r3 >= getHeight()) goto L46;
        r1.x = (-(r3 - getWidth())) / 2.0f;
        goto L46
    L32:
        r13 = false;
        goto L33
    L22:
        if (r5 != 270.0d) goto L24;
        boolean r14 = true;
    L25:
        if (r14 == true) goto L28;
        float r15 = Math.max(0.0f, (getWidth() - r3) / 2.0f);
        float r16 = Math.max(0.0f, (getHeight() - r4) / 2.0f);
        r1.x = Math.min(r1.x, r15);
        r12 = Math.min(r1.y, r16);
        goto L29
    L24:
        r14 = false;
        goto L25
    L19:
        r11 = false;
        goto L20
    L9:
        if (r5 != 270.0d) goto L11;
        boolean r17 = true;
    L12:
        if (r17 == true) goto L15;
        r1.x = Math.max(r1.x, getWidth() - r3);
        r10 = Math.max(r1.y, getHeight() - r4);
        goto L16
    L11:
        r17 = false;
        goto L12
    L5:
        r9 = false;
        goto L7
    }

    private final double X(double r3) {
        return Math.round(r3 / ((double) 90.0f)) * 90.0d;
    }

    private final Point Z(Canvas r4) {
        return new Point(Math.min(r4.getMaximumBitmapWidth(), this.t), Math.min(r4.getMaximumBitmapHeight(), this.u));
    }

    private final synchronized void a0(Point r5) {
        monitor-enter(this);
        N("initialiseBaseLayer maxTileDimensions=" + r5.x + 'x' + r5.y);     // Catch: Throwable -> L24
        f r1 = new f(0.0f, new PointF(0.0f, 0.0f), 0.0f);     // Catch: Throwable -> L24
        this.k0 = r1;     // Catch: Throwable -> L24
        Intrinsics.e(r1);     // Catch: Throwable -> L24
        W(r1);     // Catch: Throwable -> L24
        f r2 = this.k0;     // Catch: Throwable -> L24
        Intrinsics.e(r2);     // Catch: Throwable -> L24
        int r3 = J(r2.b());     // Catch: Throwable -> L24
        this.q = r3;     // Catch: Throwable -> L24
        if (r3 <= 1) goto L7;
        this.q = r3 / 2;     // Catch: Throwable -> L24
    L7:
        if (this.p != null) goto L11;
        monitor-exit(this);
        return;
    L11:
        if (this.q == 1) goto L13;
    L17:
        b0(r5);     // Catch: Throwable -> L24
        Map<Integer, List<g>> r6 = this.r;     // Catch: Throwable -> L24
        Intrinsics.e(r6);     // Catch: Throwable -> L24
        List<g> r7 = r6.get(Integer.valueOf(this.q));     // Catch: Throwable -> L24
        Intrinsics.e(r7);     // Catch: Throwable -> L24
        Iterator<g> r8 = r7.iterator();     // Catch: Throwable -> L24
    L19:
        if (r8.hasNext() == false) goto L21;
        g r4 = r8.next();     // Catch: Throwable -> L24
        com.yy.hiyo.camera.album.subscaleview.d r9 = this.O;     // Catch: Throwable -> L24
        Intrinsics.e(r9);     // Catch: Throwable -> L24
        T(new h(this, r9, r4));     // Catch: Throwable -> L24
        goto L19
    L21:
        n0(true);     // Catch: Throwable -> L24
    L22:
        monitor-exit(this);
        return;
    L13:
        if (r0() >= r5.x) goto L17;
        if (q0() >= r5.y) goto L17;
        com.yy.hiyo.camera.album.subscaleview.d r10 = this.O;     // Catch: Throwable -> L24
        Intrinsics.e(r10);     // Catch: Throwable -> L24
        r10.a();     // Catch: Throwable -> L24
        this.O = null;     // Catch: Throwable -> L24
        Context r11 = getContext();     // Catch: Throwable -> L24
        Intrinsics.checkNotNullExpressionValue(r11, "context");     // Catch: Throwable -> L24
        com.yy.hiyo.camera.album.subscaleview.b<? extends com.yy.hiyo.camera.album.subscaleview.c> r12 = this.i;     // Catch: Throwable -> L24
        Uri r13 = this.p;     // Catch: Throwable -> L24
        Intrinsics.e(r13);     // Catch: Throwable -> L24
        T(new c(this, r11, r12, r13));     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        throw th;
    }

    private final void b0(Point r17) {
        N("initialiseTileMap maxTileDimensions=" + r17.x + 'x' + r17.y);
        this.r = new LinkedHashMap();
        int r2 = this.q;
        int r3 = 1;
        int r4 = 1;
        int r5 = 1;
    L3:
        int r6 = r0() / r4;
        int r7 = q0() / r5;
        int r8 = r6 / r2;
        int r9 = r7 / r2;
    L5:
        if (((r8 + r4) + r3) > r17.x) goto L41;
        if (r8 <= (((double) getWidth()) * 1.25d)) goto L12;
        if (r2 < this.q) goto L41;
    L12:
        if (((r9 + r5) + r3) > r17.y) goto L40;
        if (r9 <= (((double) getHeight()) * 1.25d)) goto L18;
        if (r2 < this.q) goto L40;
    L18:
        ArrayList r10 = new ArrayList(r4 * r5);
        int r11 = 0;
    L19:
        if (r11 >= r4) goto L36;
        int r12 = 0;
    L21:
        if (r12 >= r5) goto L35;
        g r13 = new g();
        r13.l(r2);
        if (r2 != this.q) goto L25;
        boolean r14 = true;
    L26:
        r13.n(r14);
        int r15 = r11 * r6;
        int r16 = r12 * r7;
        if (r11 != (r4 - 1)) goto L29;
        int r18 = r0();
    L31:
        if (r12 != (r5 - 1)) goto L33;
        int r19 = q0();
    L34:
        r13.k(new Rect(r15, r16, r18, r19));
        r13.m(new Rect(0, 0, 0, 0));
        r13.i(new Rect(r13.d()));
        r10.add(r13);
        r12 = r12 + 1;
        goto L21
    L33:
        r19 = (r12 + 1) * r7;
        goto L34
    L29:
        r18 = (r11 + 1) * r6;
        goto L31
    L25:
        r14 = false;
        goto L26
    L35:
        r11 = r11 + 1;
        goto L19
    L36:
        Integer r20 = Integer.valueOf(r2);
        Map<Integer, List<g>> r21 = this.r;
        Intrinsics.e(r21);
        r21.put(r20, r10);
        r3 = 1;
        if (r2 == 1) goto L38;
        r2 = r2 / 2;
        goto L3
    L38:
        return;
    L40:
        r5 = r5 + 1;
        r7 = q0() / r5;
        r9 = r7 / r2;
    L41:
        r4 = r4 + 1;
        r6 = r0() / r4;
        r8 = r6 / r2;
        goto L5
    }

    private final PointF d0(float r3, float r4, float r5, PointF r6) {
        PointF r7 = B0(r3, r4, r5);
        r6.set(((getWidth() / 2) - r7.x) / r5, ((getHeight() / 2) - r7.y) / r5);
        return r6;
    }

    public static final /* synthetic */ void e(SubsamplingScaleImageView r1, String r2) {
        r1.N(r2);
    }

    private final float e0(float r2) {
        float r3 = Math.max(getFullScale(), r2);
        return Math.min(this.a, r3);
    }

    public static final /* synthetic */ void f(SubsamplingScaleImageView r1, Rect r2, Rect r3) {
        r1.U(r2, r3);
    }

    private final synchronized void f0(Bitmap r3, int r4) {
        monitor-enter(this);
        N("onImageLoaded");     // Catch: Throwable -> L21
        int r1 = this.l;     // Catch: Throwable -> L21
        if (r1 > 0) goto L6;
    L12:
        Bitmap r2 = this.o;     // Catch: Throwable -> L21
        if (r2 == null) goto L15;
        r2.recycle();     // Catch: Throwable -> L21
    L15:
        this.o = r3;     // Catch: Throwable -> L21
        Intrinsics.e(r3);     // Catch: Throwable -> L21
        this.l = r3.getWidth();     // Catch: Throwable -> L21
        this.m = r3.getHeight();     // Catch: Throwable -> L21
        this.E = r4;     // Catch: Throwable -> L21
        boolean r5 = L();     // Catch: Throwable -> L21
        boolean r6 = K();     // Catch: Throwable -> L21
        if (r5 == true) goto L18;
        if (r6 == true) goto L18;
    L19:
        monitor-exit(this);
        return;
    L18:
        invalidate();     // Catch: Throwable -> L21
        requestLayout();     // Catch: Throwable -> L21
        goto L19
    L6:
        if (this.m <= 0) goto L12;
        Intrinsics.e(r3);     // Catch: Throwable -> L21
        if (r1 == r3.getWidth()) goto L10;
    L11:
        o0(false);     // Catch: Throwable -> L21
        goto L12
    L10:
        if (this.m == r3.getHeight()) goto L12;
    L21:
        th = move-exception;
        throw th;
    }

    public static final /* synthetic */ a g(SubsamplingScaleImageView r1) {
        return r1.e0;
    }

    private final PointF getCenter() {
        return F0(this, getWidth() / 2, getHeight() / 2, null, 4, null);
    }

    private final float getFullScale() {
        double r1 = X(Math.toDegrees(this.w) + ((double) this.n));
        boolean r4 = true;
        if ((r1 % ((double) 360)) != 0.0d) goto L5;
        boolean r2 = true;
    L6:
        if (r2 == false) goto L8;
    L14:
        float r3 = getWidth() / this.l;
        float r5 = getHeight();
        int r6 = this.m;
    L16:
        return Math.min(r3, r5 / r6);
    L8:
        if (r1 == 180.0d) goto L11;
        r4 = false;
    L11:
        if (r4 == true) goto L14;
        r3 = getWidth() / this.m;
        r5 = getHeight();
        r6 = this.l;
        goto L16
    L5:
        r2 = false;
        goto L6
    }

    private final boolean getIsBaseLayerReady() {
        boolean r1 = true;
        if (this.o == null) goto L5;
        return true;
    L5:
        Map<Integer, List<g>> r2 = this.r;
        if (r2 == null) goto L21;
        Intrinsics.e(r2);
        Iterator<Map.Entry<Integer, List<g>>> r3 = r2.entrySet().iterator();
    L9:
        if (r3.hasNext() == false) goto L20;
        Map.Entry<Integer, List<g>> r4 = r3.next();
        int r5 = r4.getKey().intValue();
        List<g> r6 = r4.getValue();
        if (r5 != this.q) goto L9;
        Iterator<g> r7 = r6.iterator();
    L14:
        if (r7.hasNext() == false) goto L9;
        g r8 = r7.next();
        if (r8.c() == true) goto L19;
        if (r8.a() != null) goto L14;
    L19:
        r1 = false;
        goto L14
    L20:
        return r1;
    L21:
        return false;
    }

    private final int getRequiredRotation() {
        int r1 = this.n;
        if (r1 == (-1)) goto L5;
        return r1;
    L5:
        return this.E;
    }

    private final float getRotatedFullScale() {
        double r1 = X(Math.toDegrees(this.w) + ((double) this.n));
        boolean r4 = true;
        if ((r1 % ((double) 360)) != 0.0d) goto L5;
        boolean r2 = true;
    L6:
        if (r2 == false) goto L8;
    L14:
        float r3 = getWidth() / this.m;
        float r5 = getHeight();
        int r6 = this.l;
    L16:
        return Math.min(r3, r5 / r6);
    L8:
        if (r1 == 180.0d) goto L11;
        r4 = false;
    L11:
        if (r4 == true) goto L14;
        r3 = getWidth() / this.l;
        r5 = getHeight();
        r6 = this.m;
        goto L16
    L5:
        r2 = false;
        goto L6
    }

    public static final /* synthetic */ PointF h(SubsamplingScaleImageView r1) {
        return r1.getCenter();
    }

    private final synchronized void h0() {
        monitor-enter(this);
        N("onTileLoaded");     // Catch: Throwable -> L12
        L();     // Catch: Throwable -> L12
        K();     // Catch: Throwable -> L12
        if (getIsBaseLayerReady() == false) goto L9;
        Bitmap r1 = this.o;     // Catch: Throwable -> L12
        if (r1 == null) goto L8;
        r1.recycle();     // Catch: Throwable -> L12
    L8:
        this.o = null;     // Catch: Throwable -> L12
    L9:
        invalidate();     // Catch: Throwable -> L12
        monitor-exit(this);
        return;
    L12:
        th = move-exception;
        throw th;
    }

    public static final /* synthetic */ double i(SubsamplingScaleImageView r2) {
        return r2.x;
    }

    private final synchronized void i0(com.yy.hiyo.camera.album.subscaleview.d r3, int r4, int r5, int r6) {
        monitor-enter(this);
        N("onTilesInited sWidth=" + r4 + ", sHeight=" + r5 + ", sOrientation=" + this.n);     // Catch: Throwable -> L30
        int r1 = this.l;     // Catch: Throwable -> L30
        if (r1 <= 0) goto L13;
        int r2 = this.m;     // Catch: Throwable -> L30
        if (r2 <= 0) goto L13;
        if (r1 != r4) goto L9;
        if (r2 == r5) goto L13;
    L9:
        o0(false);     // Catch: Throwable -> L30
        Bitmap r7 = this.o;     // Catch: Throwable -> L30
        if (r7 == null) goto L12;
        r7.recycle();     // Catch: Throwable -> L30
    L12:
        this.o = null;     // Catch: Throwable -> L30
    L13:
        this.O = r3;     // Catch: Throwable -> L30
        this.l = r4;     // Catch: Throwable -> L30
        this.m = r5;     // Catch: Throwable -> L30
        this.E = r6;     // Catch: Throwable -> L30
        L();     // Catch: Throwable -> L30
        if (K() == true) goto L27;
        int r8 = this.t;     // Catch: Throwable -> L30
        if (r8 <= 0) goto L27;
        if (r8 == Integer.MAX_VALUE) goto L27;
        int r9 = this.u;     // Catch: Throwable -> L30
        if (r9 <= 0) goto L27;
        if (r9 == Integer.MAX_VALUE) goto L27;
        if (getWidth() <= 0) goto L27;
        if (getHeight() <= 0) goto L27;
        a0(new Point(this.t, this.u));     // Catch: Throwable -> L30
    L27:
        invalidate();     // Catch: Throwable -> L30
        requestLayout();     // Catch: Throwable -> L30
        monitor-exit(this);
        return;
    L30:
        th = move-exception;
        throw th;
    }

    public static final /* synthetic */ ReentrantReadWriteLock j(SubsamplingScaleImageView r1) {
        return r1.P;
    }

    private final boolean j0(MotionEvent r18) {
        int r2 = r18.getPointerCount();
        int r3 = r18.getAction();
        if (r3 == 0) goto L217;
        if (r3 == 1) goto L188;
        if (r3 == 2) goto L18;
        if (r3 == 5) goto L217;
        if (r3 == 6) goto L188;
        if (r3 == 261) goto L217;
        if (r3 == 262) goto L188;
    L14:
        return false;
    L18:
        if (this.I <= 0) goto L183;
        float r4 = 0.0f;
        if (r2 < 2) goto L51;
        if (this.c == false) goto L30;
        float r5 = (float) Math.atan2(r18.getY(0) - r18.getY(1), r18.getX(0) - r18.getX(1));
        double r7 = Math.abs(((double) this.U) - ((double) r5));
        double r9 = r0;
        if (r7 <= r9) goto L30;
        float r8 = this.U;
        if ((r8 - r5) <= 0.0f) goto L28;
        float r6 = r5 + ((float) r9);
    L29:
        setRotationInternal((this.w + r6) - r8);
        this.U = r6;
        boolean r10 = true;
    L31:
        float r11 = O(r18.getX(0), r18.getX(1), r18.getY(0), r18.getY(1));
        float r12 = 2;
        float r13 = (r18.getX(0) + r18.getX(1)) / r12;
        float r14 = (r18.getY(0) + r18.getY(1)) / r12;
        PointF r1 = this.R;
        Intrinsics.e(r1);
        float r15 = r1.x;
        PointF r16 = this.R;
        Intrinsics.e(r16);
        if (O(r15, r13, r16.y, r14) <= 5.0f) goto L34;
    L37:
        this.f920J = true;
        this.F = true;
        this.G = true;
        double r17 = this.k;
        this.k = Math.min(this.a, (r11 / this.T) * this.v);
        PointF r19 = this.Q;
        Intrinsics.e(r19);
        PointF r20 = this.S;
        Intrinsics.e(r20);
        v0(r19, r20);
        PointF r21 = this.S;
        Intrinsics.e(r21);
        float r22 = r13 - r21.x;
        PointF r23 = this.S;
        Intrinsics.e(r23);
        float r24 = r14 - r23.y;
        double r110 = r22;
        double r111 = this.x;
        double r25 = r24;
        double r26 = this.y;
        float r27 = (float) ((r110 * r111) - ((-r26) * r25));
        PointF r28 = this.z;
        Intrinsics.e(r28);
        r28.x += r27;
        PointF r29 = this.z;
        Intrinsics.e(r29);
        r29.y += (float) ((r110 * (-r26)) + (r25 * r111));
        if ((((double) q0()) * r17) >= getHeight()) goto L42;
        if ((this.k * q0()) < getHeight()) goto L42;
    L45:
        PointF r30 = this.R;
        Intrinsics.e(r30);
        r30.set(r13, r14);
        PointF r31 = this.z;
        if (r31 == null) goto L48;
        PointF r32 = this.A;
        Intrinsics.e(r32);
        r32.set(r31);
    L48:
        this.v = this.k;
        this.T = r11;
    L49:
        n0(this.d);
        r10 = true;
    L184:
        if (r10 == false) goto L14;
        invalidate();
        return true;
    L42:
        if ((r17 * ((double) r0())) >= getWidth()) goto L49;
        if ((this.k * r0()) < getWidth()) goto L49;
    L34:
        if (Math.abs(r11 - this.T) > 5.0f) goto L37;
        if (this.G == false) goto L184;
    L28:
        r6 = r5 - ((float) r9);
    L30:
        r10 = false;
        goto L31
    L51:
        if (this.H == false) goto L87;
        PointF r33 = this.d0;
        Intrinsics.e(r33);
        float r34 = (Math.abs(r33.y - r18.getY()) * 2) + this.V;
        if (this.W != (-1.0f)) goto L55;
        boolean r35 = true;
    L56:
        if (r35 == false) goto L58;
        this.W = r34;
    L58:
        float r36 = r18.getY();
        PointF r37 = this.b0;
        Intrinsics.e(r37);
        if (r36 <= r37.y) goto L61;
        boolean r38 = true;
    L62:
        PointF r39 = this.b0;
        Intrinsics.e(r39);
        r39.set(0.0f, r18.getY());
        float r40 = 1;
        float r41 = Math.abs(r40 - (r34 / this.W)) * 0.5f;
        if (r41 <= 0.03f) goto L65;
    L66:
        this.a0 = true;
        float r42 = 1.0f;
        if (this.W <= 0.0f) goto L72;
        if (r38 == false) goto L70;
        float r43 = r40 + r41;
    L71:
        r42 = r43;
        goto L72
    L70:
        r43 = r40 - r41;
    L72:
        float r44 = this.k;
        double r45 = r44;
        this.k = Math.min(this.a, r44 * r42);
        PointF r46 = this.R;
        Intrinsics.e(r46);
        float r47 = r46.x;
        PointF r48 = this.A;
        Intrinsics.e(r48);
        float r49 = r47 - r48.x;
        PointF r50 = this.R;
        Intrinsics.e(r50);
        float r51 = r50.y;
        PointF r52 = this.A;
        Intrinsics.e(r52);
        float r53 = r51 - r52.y;
        float r54 = this.k;
        float r55 = this.v;
        float r56 = r49 * (r54 / r55);
        float r57 = r53 * (r54 / r55);
        PointF r58 = this.z;
        Intrinsics.e(r58);
        PointF r59 = this.R;
        Intrinsics.e(r59);
        r58.x = r59.x - r56;
        PointF r60 = this.z;
        Intrinsics.e(r60);
        PointF r61 = this.R;
        Intrinsics.e(r61);
        r60.y = r61.y - r57;
        if ((((double) q0()) * r45) >= getHeight()) goto L77;
        if ((this.k * q0()) < getHeight()) goto L77;
    L80:
        PointF r62 = this.c0;
        Intrinsics.e(r62);
        PointF r63 = u0(r62);
        if (r63 == null) goto L83;
        PointF r64 = this.R;
        Intrinsics.e(r64);
        r64.set(r63);
    L83:
        PointF r65 = this.A;
        Intrinsics.e(r65);
        PointF r66 = this.z;
        Intrinsics.e(r66);
        r65.set(r66);
        this.v = this.k;
    L85:
        this.W = r4;
    L77:
        if ((r45 * ((double) r0())) < getWidth()) goto L79;
    L84:
        r4 = r34;
        goto L85
    L79:
        if ((this.k * r0()) < getWidth()) goto L84;
    L65:
        if (this.a0 == false) goto L84;
    L61:
        r38 = false;
        goto L62
    L55:
        r35 = false;
        goto L56
    L87:
        if (this.F == true) goto L183;
        float r67 = r18.getX();
        PointF r68 = this.R;
        Intrinsics.e(r68);
        float r69 = r67 - r68.x;
        float r70 = r18.getY();
        PointF r71 = this.R;
        Intrinsics.e(r71);
        float r72 = r70 - r71.y;
        float r73 = Math.abs(r69);
        float r74 = Math.abs(r72);
        float r75 = this.o0 * 5;
        if (r73 <= r75) goto L91;
    L94:
        double r76 = r69;
        double r77 = this.x;
        double r78 = r72;
        double r112 = this.y;
        PointF r79 = this.z;
        Intrinsics.e(r79);
        PointF r80 = this.A;
        Intrinsics.e(r80);
        r79.x = r80.x + ((float) ((r76 * r77) - ((-r112) * r78)));
        PointF r81 = this.z;
        Intrinsics.e(r81);
        PointF r82 = this.A;
        Intrinsics.e(r82);
        r81.y = r82.y + ((float) ((r76 * (-r112)) + (r78 * r77)));
        PointF r83 = this.z;
        Intrinsics.e(r83);
        float r84 = r83.x;
        PointF r85 = this.z;
        Intrinsics.e(r85);
        float r86 = r85.y;
        if (this.f920J == false) goto L97;
    L99:
        double r87 = X(Math.toDegrees(this.w));
        if (r87 != 90.0d) goto L102;
        boolean r88 = true;
    L104:
        if (r88 == false) goto L106;
    L117:
        PointF r89 = this.z;
        Intrinsics.e(r89);
        if (r86 != r89.y) goto L120;
        boolean r90 = true;
    L121:
        if (r90 == true) goto L123;
    L122:
        boolean r91 = true;
    L124:
        if (r87 != 90.0d) goto L126;
        boolean r92 = true;
    L127:
        if (r92 == false) goto L129;
    L140:
        PointF r93 = this.z;
        Intrinsics.e(r93);
        if (r84 != r93.x) goto L143;
        boolean r94 = true;
    L144:
        if (r94 == true) goto L146;
    L145:
        boolean r95 = true;
    L147:
        if (r91 == true) goto L149;
    L153:
        boolean r96 = false;
    L154:
        if (r95 == true) goto L156;
    L160:
        boolean r97 = false;
    L161:
        if (r96 == true) goto L168;
        if (r97 == true) goto L168;
        if (r91 == false) goto L167;
        if (r95 == false) goto L167;
        if (this.G == false) goto L168;
    L167:
        this.G = true;
    L168:
        if (r73 <= r75) goto L175;
        if (r91 == false) goto L175;
        if (r73 <= r74) goto L175;
    L180:
        this.I = 0;
        ViewParent r98 = getParent();
        if (r98 == null) goto L49;
        r98.requestDisallowInterceptTouchEvent(false);
    L175:
        if (r74 <= r75) goto L49;
        if (r95 == false) goto L49;
        if (r74 <= r73) goto L49;
    L156:
        if (r74 <= r73) goto L160;
        if (this.G == true) goto L160;
        r97 = true;
        goto L161
    L149:
        if (r73 <= r74) goto L153;
        if (this.G == true) goto L153;
        r96 = true;
    L146:
        r95 = false;
        goto L147
    L143:
        r94 = false;
        goto L144
    L129:
        if (r87 != 270.0d) goto L131;
        boolean r99 = true;
    L132:
        if (r99 == true) goto L140;
        PointF r100 = this.z;
        Intrinsics.e(r100);
        if (r86 != r100.y) goto L137;
        boolean r101 = true;
    L138:
        if (r101 == true) goto L146;
    L137:
        r101 = false;
        goto L138
    L131:
        r99 = false;
        goto L132
    L126:
        r92 = false;
    L123:
        r91 = false;
        goto L124
    L120:
        r90 = false;
        goto L121
    L106:
        if (r87 != 270.0d) goto L108;
        boolean r102 = true;
    L109:
        if (r102 == true) goto L117;
        PointF r103 = this.z;
        Intrinsics.e(r103);
        if (r84 != r103.x) goto L114;
        boolean r104 = true;
    L115:
        if (r104 == true) goto L123;
    L114:
        r104 = false;
        goto L115
    L108:
        r102 = false;
        goto L109
    L102:
        r88 = false;
        goto L104
    L97:
        if (this.k < getFullScale()) goto L99;
        V();
        goto L99
    L91:
        if (r74 > r75) goto L94;
        if (this.G == true) goto L94;
    L183:
        r10 = false;
    L188:
        if (this.H == false) goto L194;
        this.H = false;
        if (this.a0 == false) goto L192;
        I();
        goto L194
    L192:
        P(this.c0);
    L194:
        if (r2 == 1) goto L196;
    L198:
        this.f920J = false;
        if (this.I <= 0) goto L214;
        if (this.F == false) goto L203;
    L204:
        if (r2 != 2) goto L207;
        I();
    L207:
        if (r2 != 1) goto L209;
        this.F = false;
    L209:
        if (r2 >= 2) goto L211;
        this.I = 0;
    L211:
        this.G = false;
        n0(true);
        return true;
    L203:
        if (this.G == true) goto L204;
    L214:
        if (r2 != 1) goto L216;
        this.F = false;
        this.G = false;
        this.I = 0;
    L216:
        return true;
    L196:
        if (this.f920J == false) goto L198;
        I();
    L217:
        this.e0 = null;
        ViewParent r105 = getParent();
        if (r105 == null) goto L220;
        r105.requestDisallowInterceptTouchEvent(true);
    L220:
        this.I = Math.max(this.I, r2);
        if (r2 < 2) goto L226;
        this.v = this.k;
        this.T = O(r18.getX(0), r18.getX(1), r18.getY(0), r18.getY(1));
        PointF r106 = this.A;
        Intrinsics.e(r106);
        PointF r107 = this.z;
        Intrinsics.e(r107);
        float r108 = r107.x;
        PointF r109 = this.z;
        Intrinsics.e(r109);
        r106.set(r108, r109.y);
        PointF r113 = this.R;
        Intrinsics.e(r113);
        float r114 = 2;
        r113.set((r18.getX(0) + r18.getX(1)) / r114, (r18.getY(0) + r18.getY(1)) / r114);
        PointF r115 = this.R;
        Intrinsics.e(r115);
        PointF r116 = this.Q;
        Intrinsics.e(r116);
        E0(r115, r116);
        if (this.c == false) goto L231;
        this.U = (float) Math.atan2(r18.getY(0) - r18.getY(1), r18.getX(0) - r18.getX(1));
        return true;
    L231:
        return true;
    L226:
        if (this.H == true) goto L233;
        PointF r117 = this.A;
        Intrinsics.e(r117);
        PointF r118 = this.z;
        Intrinsics.e(r118);
        float r119 = r118.x;
        PointF r120 = this.z;
        Intrinsics.e(r120);
        r117.set(r119, r120.y);
        PointF r121 = this.R;
        Intrinsics.e(r121);
        r121.set(r18.getX(), r18.getY());
        return true;
    L233:
        return true;
    }

    public static final /* synthetic */ float k(SubsamplingScaleImageView r1) {
        return r1.w;
    }

    private final void k0() {
        if (getWidth() != 0) goto L5;
        return;
    L5:
        if (getHeight() != 0) goto L7;
        return;
    L7:
        if (this.l > 0) goto L9;
        return;
    L9:
        if (this.m > 0) goto L12;
        return;
    L12:
        if (this.D == null) goto L19;
        Float r1 = this.C;
        if (r1 == null) goto L19;
        Intrinsics.e(r1);
        this.k = r1.floatValue();
        if (this.z != null) goto L18;
        this.z = new PointF();
    L18:
        PointF r2 = this.z;
        Intrinsics.e(r2);
        float r3 = getWidth() / 2;
        float r4 = this.k;
        PointF r5 = this.D;
        Intrinsics.e(r5);
        r2.x = r3 - (r4 * r5.x);
        PointF r6 = this.z;
        Intrinsics.e(r6);
        float r7 = getHeight() / 2;
        float r8 = this.k;
        PointF r9 = this.D;
        Intrinsics.e(r9);
        r6.y = r7 - (r8 * r9.y);
        this.D = null;
        this.C = null;
        n0(true);
    L19:
        V();
    }

    public static final /* synthetic */ PointF l(SubsamplingScaleImageView r1) {
        return r1.c0;
    }

    private final int l0(int r2) {
        return (int) (this.o0 * r2);
    }

    public static final /* synthetic */ double m(SubsamplingScaleImageView r2) {
        return r2.y;
    }

    public static final /* synthetic */ String n() {
        return q0;
    }

    private final void n0(boolean r9) {
        if (this.O != null) goto L5;
        return;
    L5:
        if (this.r == null) goto L63;
        int r1 = Math.min(this.q, J(this.k));
        Map<Integer, List<g>> r2 = this.r;
        Intrinsics.e(r2);
        Iterator<T> r3 = r2.values().iterator();
    L9:
        if (r3.hasNext() == false) goto L64;
        Iterator r4 = ((List) r3.next()).iterator();
    L12:
        if (r4.hasNext() == false) goto L9;
        g r5 = (g) r4.next();
        if (r5.e() >= r1) goto L16;
    L19:
        r5.n(false);
        Bitmap r6 = r5.a();
        if (r6 == null) goto L22;
        r6.recycle();
    L22:
        r5.h(null);
    L24:
        if (r5.e() == r1) goto L26;
        if (r5.e() != this.q) goto L12;
        r5.n(true);
        goto L12
    L26:
        if (A0(r5) == true) goto L27;
        if (r5.e() == this.q) goto L12;
        r5.n(false);
        Bitmap r7 = r5.a();
        if (r7 == null) goto L38;
        r7.recycle();
    L38:
        r5.h(null);
        goto L12
    L27:
        r5.n(true);
        if (r5.c() == true) goto L12;
        if (r5.a() != null) goto L12;
        if (r9 == false) goto L12;
        com.yy.hiyo.camera.album.subscaleview.d r8 = this.O;
        Intrinsics.e(r8);
        T(new h(this, r8, r5));
        goto L12
    L16:
        if (r5.e() <= r1) goto L24;
        if (r5.e() == this.q) goto L24;
    L64:
        return;
    }

    public static final /* synthetic */ PointF o(SubsamplingScaleImageView r1) {
        return r1.R;
    }

    private final void o0(boolean r8) {
        this.k = 0.0f;
        this.v = 0.0f;
        this.w = 0.0f;
        this.z = null;
        this.A = null;
        this.B = null;
        this.C = null;
        this.D = null;
        this.F = false;
        this.G = false;
        this.H = false;
        this.I = 0;
        this.q = 0;
        this.Q = null;
        this.R = null;
        this.S = null;
        this.T = 0.0f;
        this.U = 0.0f;
        this.W = 0.0f;
        this.a0 = false;
        this.c0 = null;
        this.b0 = null;
        this.d0 = null;
        this.e0 = null;
        this.k0 = null;
        this.l0 = null;
        if (r8 == false) goto L16;
        this.p = null;
        this.P.writeLock().lock();
        com.yy.hiyo.camera.album.subscaleview.d r9 = this.O;     // Catch: Throwable -> L13
        if (r9 == null) goto L8;
        r9.a();     // Catch: Throwable -> L13
    L8:
        this.O = null;     // Catch: Throwable -> L13
        this.P.writeLock().unlock();
        Bitmap r10 = this.o;
        if (r10 == null) goto L12;
        r10.recycle();
    L12:
        this.L = 0;
        this.l = 0;
        this.m = 0;
        this.E = 0;
        this.f0 = false;
        this.g0 = false;
        this.o = null;
        this.x = Math.cos(0.0d);
        this.y = Math.sin(0.0d);
    L13:
        th = move-exception;
        this.P.writeLock().unlock();
        throw th;
    L16:
        Map<Integer, List<g>> r11 = this.r;
        if (r11 == null) goto L30;
        Collection<List<g>> r12 = r11.values();
        if (r12 == null) goto L30;
        Iterator<T> r13 = r12.iterator();
    L22:
        if (r13.hasNext() == false) goto L30;
        Iterator r1 = ((List) r13.next()).iterator();
    L25:
        if (r1.hasNext() == false) goto L22;
        g r3 = (g) r1.next();
        r3.n(false);
        Bitmap r4 = r3.a();
        if (r4 == null) goto L29;
        r4.recycle();
    L29:
        r3.h(null);
    L30:
        this.r = null;
        Context r14 = getContext();
        Intrinsics.checkNotNullExpressionValue(r14, "context");
        setGestureDetector(r14);
    }

    public static final /* synthetic */ PointF p(SubsamplingScaleImageView r1) {
        return r1.z;
    }

    public static final /* synthetic */ boolean q(SubsamplingScaleImageView r1) {
        return r1.f0;
    }

    private final int q0() {
        int r1 = getRequiredRotation();
        if (r1 == 90) goto L8;
        if (r1 == 270) goto L8;
        return this.m;
    L8:
        return this.l;
    }

    public static final /* synthetic */ boolean r(SubsamplingScaleImageView r1) {
        return r1.F;
    }

    private final int r0() {
        int r1 = getRequiredRotation();
        if (r1 == 90) goto L8;
        if (r1 == 270) goto L8;
        return this.l;
    L8:
        return this.m;
    }

    public static final /* synthetic */ PointF s(SubsamplingScaleImageView r1, float r2, float r3, float r4, PointF r5) {
        return r1.d0(r2, r3, r4, r5);
    }

    private final void s0(float[] r2, float r3, float r4, float r5, float r6, float r7, float r8, float r9, float r10) {
        r2[0] = r3;
        r2[1] = r4;
        r2[2] = r5;
        r2[3] = r6;
        r2[4] = r7;
        r2[5] = r8;
        r2[6] = r9;
        r2[7] = r10;
    }

    private final void setGestureDetector(Context r3) {
        this.M = new GestureDetector(r3, new j(this, r3));
        this.N = new GestureDetector(r3, new k(this));
    }

    private final void setRotationInternal(float r5) {
        float r1 = r5 % 6.2831855f;
        this.w = r1;
        if (r1 >= 0.0f) goto L5;
        this.w = r1 + 6.2831855f;
    L5:
        double r2 = r5;
        this.x = Math.cos(r2);
        this.y = Math.sin(r2);
    }

    public static final /* synthetic */ void t(SubsamplingScaleImageView r1, Bitmap r2, int r3) {
        r1.f0(r2, r3);
    }

    private final PointF t0(float r13, float r14, PointF r15) {
        if (this.z != null) goto L6;
        return null;
    L6:
        float r16 = y0(r13);
        float r17 = z0(r14);
        if (this.w != 0.0f) goto L9;
        boolean r1 = true;
    L10:
        if (r1 == false) goto L12;
        r15.set(r16, r17);
    L13:
        return r15;
    L12:
        float r2 = getWidth() / 2;
        float r3 = getHeight() / 2;
        double r4 = r16 - r2;
        double r5 = this.x;
        double r18 = r17 - r3;
        double r8 = this.y;
        r15.x = ((float) ((r4 * r5) - (r18 * r8))) + r2;
        r15.y = ((float) ((r4 * r8) + (r18 * r5))) + r3;
        goto L13
    L9:
        r1 = false;
        goto L10
    }

    public static final /* synthetic */ void u(SubsamplingScaleImageView r1) {
        r1.h0();
    }

    public static final /* synthetic */ void v(SubsamplingScaleImageView r1, com.yy.hiyo.camera.album.subscaleview.d r2, int r3, int r4, int r5) {
        r1.i0(r2, r3, r4, r5);
    }

    public static final /* synthetic */ void w(SubsamplingScaleImageView r1, a r2) {
        r1.e0 = r2;
    }

    static /* synthetic */ PointF w0(SubsamplingScaleImageView r1, float r2, float r3, PointF r4, int r5, Object r6) {
        if (r6 != null) goto L9;
        if ((r5 & 4) == 0) goto L7;
        r4 = new PointF();
    L7:
        return r1.t0(r2, r3, r4);
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sourceToViewCoord");
    }

    public static final /* synthetic */ void x(SubsamplingScaleImageView r1, Context r2) {
        r1.setGestureDetector(r2);
    }

    private final void x0(Rect r4, Rect r5) {
        r5.set((int) y0(r4.left), (int) z0(r4.top), (int) y0(r4.right), (int) z0(r4.bottom));
    }

    public static final /* synthetic */ void y(SubsamplingScaleImageView r1, float r2) {
        r1.W = r2;
    }

    private final float y0(float r3) {
        PointF r1 = this.z;
        if (r1 != null) goto L5;
        return Float.NaN;
    L5:
        float r4 = r3 * this.k;
        Intrinsics.e(r1);
        return r4 + r1.x;
    }

    public static final /* synthetic */ void z(SubsamplingScaleImageView r1, boolean r2) {
        r1.a0 = r2;
    }

    private final float z0(float r3) {
        PointF r1 = this.z;
        if (r1 != null) goto L5;
        return Float.NaN;
    L5:
        float r4 = r3 * this.k;
        Intrinsics.e(r1);
        return r4 + r1.y;
    }

    @Nullable
    public final PointF D0(@NotNull PointF r3) {
        Intrinsics.checkNotNullParameter(r3, "vxy");
        return C0(r3.x, r3.y, new PointF());
    }

    @Nullable
    public final PointF E0(@NotNull PointF r2, @NotNull PointF r3) {
        Intrinsics.checkNotNullParameter(r2, "vxy");
        Intrinsics.checkNotNullParameter(r3, "sTarget");
        return C0(r2.x, r2.y, r3);
    }

    public final boolean c0() {
        if (this.k != getFullScale()) goto L5;
        return true;
    L5:
        return false;
    }

    protected final void g0() {
    }

    @NotNull
    public final com.yy.hiyo.camera.album.subscaleview.b<? extends com.yy.hiyo.camera.album.subscaleview.c> getBitmapDecoderFactory() {
        return this.i;
    }

    public final boolean getDebug() {
        return this.f;
    }

    public final float getDoubleTapZoomScale() {
        return this.h;
    }

    public final boolean getEagerLoadingEnabled() {
        return this.d;
    }

    public final float getMaxScale() {
        return this.a;
    }

    @Nullable
    public final e getOnImageEventListener() {
        return this.g;
    }

    public final int getOrientation() {
        return this.n;
    }

    @NotNull
    public final com.yy.hiyo.camera.album.subscaleview.b<? extends com.yy.hiyo.camera.album.subscaleview.d> getRegionDecoderFactory() {
        return this.j;
    }

    public final boolean getRotationEnabled() {
        return this.c;
    }

    public final int getSHeight() {
        return this.m;
    }

    public final int getSWidth() {
        return this.l;
    }

    public final float getScale() {
        return this.k;
    }

    public final void m0() {
        o0(true);
        this.h0 = null;
        this.i0 = null;
        this.j0 = null;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(@NotNull Canvas r31) {
        Intrinsics.checkNotNullParameter(r31, "canvas");
        super.onDraw(r31);
        M();
        if (this.l != 0) goto L5;
        return;
    L5:
        if (this.m != 0) goto L7;
        return;
    L7:
        if (getWidth() != 0) goto L9;
        return;
    L9:
        if (getHeight() != 0) goto L12;
        return;
    L12:
        if (this.r != null) goto L17;
        if (this.O == null) goto L17;
        a0(Z(r31));
    L17:
        if (L() == true) goto L19;
        return;
    L19:
        a r1 = this.e0;
        if (r1 == null) goto L49;
        Intrinsics.e(r1);
        if (r1.m() == null) goto L49;
        if (this.B != null) goto L26;
        this.B = new PointF(0.0f, 0.0f);
    L26:
        PointF r2 = this.z;
        if (r2 == null) goto L29;
        PointF r3 = this.B;
        Intrinsics.e(r3);
        r3.set(r2);
        Unit r4 = Unit.a;
    L29:
        long r5 = System.currentTimeMillis();
        a r6 = this.e0;
        Intrinsics.e(r6);
        long r7 = r5 - r6.k();
        a r8 = this.e0;
        Intrinsics.e(r8);
        if (r7 <= r8.a()) goto L32;
        boolean r9 = true;
    L33:
        a r10 = this.e0;
        Intrinsics.e(r10);
        long r16 = Math.min(r7, r10.a());
        a r11 = this.e0;
        Intrinsics.e(r11);
        int r12 = r11.b();
        a r13 = this.e0;
        Intrinsics.e(r13);
        float r14 = r13.j();
        a r15 = this.e0;
        Intrinsics.e(r15);
        float r17 = r15.i();
        a r18 = this.e0;
        Intrinsics.e(r18);
        float r19 = r17 - r18.j();
        a r20 = this.e0;
        Intrinsics.e(r20);
        long r21 = r20.a();
        a r22 = this.e0;
        Intrinsics.e(r22);
        boolean r110 = r9;
        this.k = Q(r12, r16, r14, r19, r21, r22.i());
        a r23 = this.e0;
        Intrinsics.e(r23);
        int r24 = r23.b();
        a r25 = this.e0;
        Intrinsics.e(r25);
        PointF r26 = r25.m();
        Intrinsics.e(r26);
        float r27 = r26.x;
        a r28 = this.e0;
        Intrinsics.e(r28);
        PointF r29 = r28.l();
        Intrinsics.e(r29);
        float r30 = r29.x;
        a r32 = this.e0;
        Intrinsics.e(r32);
        PointF r33 = r32.m();
        Intrinsics.e(r33);
        float r34 = r30 - r33.x;
        a r35 = this.e0;
        Intrinsics.e(r35);
        long r36 = r35.a();
        a r37 = this.e0;
        Intrinsics.e(r37);
        PointF r38 = r37.l();
        Intrinsics.e(r38);
        float r111 = Q(r24, r16, r27, r34, r36, r38.x);
        a r39 = this.e0;
        Intrinsics.e(r39);
        int r40 = r39.b();
        a r41 = this.e0;
        Intrinsics.e(r41);
        PointF r42 = r41.m();
        Intrinsics.e(r42);
        float r43 = r42.y;
        a r44 = this.e0;
        Intrinsics.e(r44);
        PointF r45 = r44.l();
        Intrinsics.e(r45);
        float r46 = r45.y;
        a r47 = this.e0;
        Intrinsics.e(r47);
        PointF r48 = r47.m();
        Intrinsics.e(r48);
        float r49 = r46 - r48.y;
        a r50 = this.e0;
        Intrinsics.e(r50);
        long r51 = r50.a();
        a r52 = this.e0;
        Intrinsics.e(r52);
        PointF r53 = r52.l();
        Intrinsics.e(r53);
        float r112 = Q(r40, r16, r43, r49, r51, r53.y);
        a r54 = this.e0;
        Intrinsics.e(r54);
        int r55 = r54.b();
        a r56 = this.e0;
        Intrinsics.e(r56);
        float r57 = r56.e();
        a r58 = this.e0;
        Intrinsics.e(r58);
        float r59 = r58.d();
        a r60 = this.e0;
        Intrinsics.e(r60);
        float r61 = r59 - r60.e();
        a r62 = this.e0;
        Intrinsics.e(r62);
        long r63 = r62.a();
        a r64 = this.e0;
        Intrinsics.e(r64);
        setRotationInternal(Q(r55, r16, r57, r61, r63, r64.d()));
        a r65 = this.e0;
        Intrinsics.e(r65);
        PointF r66 = r65.f();
        Intrinsics.e(r66);
        PointF r67 = u0(r66);
        Intrinsics.e(r67);
        float r68 = r67.x - r111;
        float r69 = r67.y - r112;
        PointF r70 = this.z;
        Intrinsics.e(r70);
        double r71 = r69;
        r70.x -= (float) ((((double) r68) * this.x) + (this.y * r71));
        PointF r72 = this.z;
        Intrinsics.e(r72);
        r72.y -= (float) ((((double) (-r68)) * this.y) + (r71 * this.x));
        n0(r110);
        if (r110 == false) goto L47;
        this.e0 = null;
        int r73 = (int) Math.round(Math.toDegrees(this.w));
        int r74 = this.L;
        if (r73 == r74) goto L47;
        int r75 = r73 - r74;
        if (r75 == (-270)) goto L42;
        if (r75 != 270) goto L43;
        r75 = -90;
    L43:
        e r76 = this.g;
        if (r76 == null) goto L46;
        r76.a(r75);
        Unit r77 = Unit.a;
    L46:
        this.L = r73;
        goto L47
    L42:
        r75 = 90;
    L47:
        invalidate();
        goto L49
    L32:
        r9 = false;
    L49:
        if (this.r != null) goto L51;
    L109:
        int r113 = 5;
        Bitmap r78 = this.o;
        if (r78 != null) goto L112;
    L114:
        boolean r79 = false;
    L115:
        if (r79 == false) goto L129;
        float r80 = this.k;
        if (this.l0 != null) goto L119;
        this.l0 = new Matrix();
    L119:
        Matrix r81 = this.l0;
        Intrinsics.e(r81);
        r81.reset();
        r81.postScale(r80, r80);
        r81.postRotate(getRequiredRotation());
        PointF r82 = this.z;
        Intrinsics.e(r82);
        float r83 = r82.x;
        PointF r84 = this.z;
        Intrinsics.e(r84);
        r81.postTranslate(r83, r84.y);
        int r85 = getRequiredRotation();
        if (r85 == 90) goto L126;
        if (r85 == 180) goto L125;
        if (r85 != 270) goto L127;
        r81.postTranslate(0.0f, this.k * this.l);
    L127:
        r81.postRotate((float) Math.toDegrees(this.w), getWidth() / 2, getHeight() / 2);
        Bitmap r86 = this.o;
        Intrinsics.e(r86);
        Matrix r87 = this.l0;
        Intrinsics.e(r87);
        r31.drawBitmap(r86, r87, this.h0);
        goto L129
    L125:
        float r88 = this.k;
        r81.postTranslate(this.l * r88, r88 * this.m);
        goto L127
    L126:
        r81.postTranslate(this.k * this.m, 0.0f);
    L129:
        if (this.f == false) goto L170;
        StringBuilder r89 = new StringBuilder();
        r89.append("Scale: ");
        d0 r90 = d0.a;
        Locale r91 = Locale.ENGLISH;
        String r92 = String.format(r91, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(this.k)}, 1));
        Intrinsics.checkNotNullExpressionValue(r92, "format(locale, format, *args)");
        r89.append(r92);
        r89.append(" (");
        String r93 = String.format(r91, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(getFullScale())}, 1));
        Intrinsics.checkNotNullExpressionValue(r93, "format(locale, format, *args)");
        r89.append(r93);
        r89.append(" - ");
        String r94 = String.format(r91, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(this.a)}, 1));
        Intrinsics.checkNotNullExpressionValue(r94, "format(locale, format, *args)");
        r89.append(r94);
        r89.append(')');
        String r95 = r89.toString();
        float r96 = l0(r113);
        float r97 = l0(15);
        Paint r98 = this.i0;
        Intrinsics.e(r98);
        r31.drawText(r95, r96, r97, r98);
        StringBuilder r99 = new StringBuilder();
        r99.append("Translate: ");
        PointF r100 = this.z;
        Intrinsics.e(r100);
        String r101 = String.format(r91, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(r100.x)}, 1));
        Intrinsics.checkNotNullExpressionValue(r101, "format(locale, format, *args)");
        r99.append(r101);
        r99.append(':');
        PointF r102 = this.z;
        Intrinsics.e(r102);
        String r103 = String.format(r91, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(r102.y)}, 1));
        Intrinsics.checkNotNullExpressionValue(r103, "format(locale, format, *args)");
        r99.append(r103);
        String r104 = r99.toString();
        float r105 = l0(r113);
        float r106 = l0(30);
        Paint r107 = this.i0;
        Intrinsics.e(r107);
        r31.drawText(r104, r105, r106, r107);
        PointF r108 = getCenter();
        StringBuilder r109 = new StringBuilder();
        r109.append("Source center: ");
        Intrinsics.e(r108);
        String r114 = String.format(r91, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(r108.x)}, 1));
        Intrinsics.checkNotNullExpressionValue(r114, "format(locale, format, *args)");
        r109.append(r114);
        r109.append(':');
        String r115 = String.format(r91, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(r108.y)}, 1));
        Intrinsics.checkNotNullExpressionValue(r115, "format(locale, format, *args)");
        r109.append(r115);
        String r116 = r109.toString();
        float r117 = l0(r113);
        float r118 = l0(45);
        Paint r119 = this.i0;
        Intrinsics.e(r119);
        r31.drawText(r116, r117, r118, r119);
        a r120 = this.e0;
        if (r120 == null) goto L134;
        Intrinsics.e(r120);
        PointF r121 = r120.h();
        Intrinsics.e(r121);
        PointF r122 = u0(r121);
        a r123 = this.e0;
        Intrinsics.e(r123);
        PointF r124 = r123.g();
        Intrinsics.e(r124);
        PointF r125 = u0(r124);
        a r126 = this.e0;
        Intrinsics.e(r126);
        PointF r127 = r126.f();
        Intrinsics.e(r127);
        PointF r128 = u0(r127);
        Intrinsics.e(r122);
        float r129 = r122.x;
        float r130 = r122.y;
        float r131 = l0(10);
        Paint r132 = this.j0;
        Intrinsics.e(r132);
        r31.drawCircle(r129, r130, r131, r132);
        Paint r133 = this.j0;
        Intrinsics.e(r133);
        r133.setColor(-65536);
        Intrinsics.e(r125);
        float r134 = r125.x;
        float r135 = r125.y;
        float r136 = l0(20);
        Paint r137 = this.j0;
        Intrinsics.e(r137);
        r31.drawCircle(r134, r135, r136, r137);
        Paint r138 = this.j0;
        Intrinsics.e(r138);
        r138.setColor(-16776961);
        Intrinsics.e(r128);
        float r139 = r128.x;
        float r140 = r128.y;
        float r141 = l0(25);
        Paint r142 = this.j0;
        Intrinsics.e(r142);
        r31.drawCircle(r139, r140, r141, r142);
        Paint r143 = this.j0;
        Intrinsics.e(r143);
        r143.setColor(-16711681);
        float r144 = getWidth() / 2;
        float r145 = getHeight() / 2;
        float r146 = l0(30);
        Paint r147 = this.j0;
        Intrinsics.e(r147);
        r31.drawCircle(r144, r145, r146, r147);
    L134:
        if (this.R == null) goto L137;
        Paint r148 = this.j0;
        Intrinsics.e(r148);
        r148.setColor(-65536);
        PointF r149 = this.R;
        Intrinsics.e(r149);
        float r150 = r149.x;
        PointF r151 = this.R;
        Intrinsics.e(r151);
        float r152 = r151.y;
        float r153 = l0(20);
        Paint r154 = this.j0;
        Intrinsics.e(r154);
        r31.drawCircle(r150, r152, r153, r154);
    L137:
        if (this.c0 == null) goto L140;
        Paint r155 = this.j0;
        Intrinsics.e(r155);
        r155.setColor(-16776961);
        PointF r156 = this.c0;
        Intrinsics.e(r156);
        float r157 = y0(r156.x);
        PointF r158 = this.c0;
        Intrinsics.e(r158);
        float r159 = z0(r158.y);
        float r160 = l0(35);
        Paint r161 = this.j0;
        Intrinsics.e(r161);
        r31.drawCircle(r157, r159, r160, r161);
    L140:
        if (this.d0 != null) goto L142;
    L144:
        Paint r162 = this.j0;
        Intrinsics.e(r162);
        r162.setColor(-65281);
        return;
    L142:
        if (this.H == false) goto L144;
        Paint r163 = this.j0;
        Intrinsics.e(r163);
        r163.setColor(-16711681);
        PointF r164 = this.d0;
        Intrinsics.e(r164);
        float r165 = r164.x;
        PointF r166 = this.d0;
        Intrinsics.e(r166);
        float r167 = r166.y;
        float r168 = l0(30);
        Paint r169 = this.j0;
        Intrinsics.e(r169);
        r31.drawCircle(r165, r167, r168, r169);
        goto L144
    L170:
        return;
    L112:
        if (r78.isRecycled() == true) goto L114;
        r79 = true;
        goto L115
    L51:
        if (getIsBaseLayerReady() == false) goto L109;
        int r170 = Math.min(this.q, J(this.k));
        Map<Integer, List<g>> r171 = this.r;
        Intrinsics.e(r171);
        Iterator<Map.Entry<Integer, List<g>>> r172 = r171.entrySet().iterator();
        boolean r173 = false;
    L54:
        if (r172.hasNext() == false) goto L67;
        Map.Entry<Integer, List<g>> r174 = r172.next();
        int r175 = r174.getKey().intValue();
        List<g> r176 = r174.getValue();
        if (r175 != r170) goto L54;
        Iterator<g> r177 = r176.iterator();
    L59:
        if (r177.hasNext() == false) goto L54;
        g r178 = r177.next();
        if (r178.g() == false) goto L59;
        if (r178.c() == true) goto L66;
        if (r178.a() != null) goto L59;
    L66:
        r173 = true;
        goto L59
    L67:
        Map<Integer, List<g>> r179 = this.r;
        Intrinsics.e(r179);
        Iterator<Map.Entry<Integer, List<g>>> r180 = r179.entrySet().iterator();
    L69:
        if (r180.hasNext() == false) goto L108;
        Map.Entry<Integer, List<g>> r181 = r180.next();
        int r182 = r181.getKey().intValue();
        List<g> r183 = r181.getValue();
        if (r182 == r170) goto L73;
        if (r173 == false) goto L69;
    L73:
        Iterator<g> r210 = r183.iterator();
    L75:
        if (r210.hasNext() == false) goto L69;
        g r211 = r210.next();
        Rect r184 = r211.d();
        Intrinsics.e(r184);
        Rect r185 = r211.f();
        Intrinsics.e(r185);
        x0(r184, r185);
        if (r211.c() == false) goto L79;
    L97:
        int r212 = r170;
        int r186 = 5;
        if (r211.c() == true) goto L100;
    L103:
        if (r211.g() == false) goto L107;
        if (this.f == false) goto L107;
        StringBuilder r187 = new StringBuilder();
        r187.append("ISS ");
        r187.append(r211.e());
        r187.append(" RECT ");
        Rect r188 = r211.d();
        Intrinsics.e(r188);
        r187.append(r188.top);
        r187.append(", ");
        Rect r189 = r211.d();
        Intrinsics.e(r189);
        r187.append(r189.left);
        r187.append(", ");
        Rect r190 = r211.d();
        Intrinsics.e(r190);
        r187.append(r190.bottom);
        r187.append(", ");
        Rect r191 = r211.d();
        Intrinsics.e(r191);
        r187.append(r191.right);
        String r192 = r187.toString();
        Rect r193 = r211.f();
        Intrinsics.e(r193);
        float r194 = r193.left + l0(r186);
        Rect r195 = r211.f();
        Intrinsics.e(r195);
        float r196 = r195.top + l0(15);
        Paint r197 = this.i0;
        Intrinsics.e(r197);
        r31.drawText(r192, r194, r196, r197);
    L107:
        r170 = r212;
        goto L75
    L100:
        if (this.f == false) goto L103;
        Rect r198 = r211.f();
        Intrinsics.e(r198);
        float r199 = r198.left + l0(5);
        Rect r200 = r211.f();
        Intrinsics.e(r200);
        float r201 = r200.top + l0(35);
        Paint r202 = this.i0;
        Intrinsics.e(r202);
        r31.drawText("LOADING", r199, r201, r202);
        goto L103
    L79:
        if (r211.a() == null) goto L97;
        if (this.l0 != null) goto L83;
        this.l0 = new Matrix();
    L83:
        Matrix r203 = this.l0;
        Intrinsics.e(r203);
        r203.reset();
        float[] r204 = this.m0;
        Bitmap r205 = r211.a();
        Intrinsics.e(r205);
        float r206 = r205.getWidth();
        Bitmap r207 = r211.a();
        Intrinsics.e(r207);
        float r208 = r207.getWidth();
        Bitmap r209 = r211.a();
        Intrinsics.e(r209);
        float r213 = r209.getHeight();
        Bitmap r214 = r211.a();
        Intrinsics.e(r214);
        r186 = 5;
        r212 = r170;
        s0(r204, 0.0f, 0.0f, r206, 0.0f, r208, r213, 0.0f, r214.getHeight());
        int r215 = getRequiredRotation();
        if (r215 != 0) goto L86;
        float[] r216 = this.n0;
        Rect r217 = r211.f();
        Intrinsics.e(r217);
        float r218 = r217.left;
        Rect r219 = r211.f();
        Intrinsics.e(r219);
        float r220 = r219.top;
        Rect r221 = r211.f();
        Intrinsics.e(r221);
        float r222 = r221.right;
        Rect r223 = r211.f();
        Intrinsics.e(r223);
        float r224 = r223.top;
        Rect r225 = r211.f();
        Intrinsics.e(r225);
        float r226 = r225.right;
        Rect r227 = r211.f();
        Intrinsics.e(r227);
        float r228 = r227.bottom;
        Rect r229 = r211.f();
        Intrinsics.e(r229);
        float r230 = r229.left;
        Rect r231 = r211.f();
        Intrinsics.e(r231);
        s0(r216, r218, r220, r222, r224, r226, r228, r230, r231.bottom);
    L94:
        Matrix r232 = this.l0;
        Intrinsics.e(r232);
        r232.setPolyToPoly(this.m0, 0, this.n0, 0, 4);
        Matrix r233 = this.l0;
        Intrinsics.e(r233);
        r233.postRotate((float) Math.toDegrees(this.w), getWidth() / 2.0f, getHeight() / 2.0f);
        Bitmap r234 = r211.a();
        Intrinsics.e(r234);
        Matrix r235 = this.l0;
        Intrinsics.e(r235);
        r31.drawBitmap(r234, r235, this.h0);
        if (this.f == false) goto L103;
        Rect r236 = r211.f();
        Intrinsics.e(r236);
        Paint r237 = this.j0;
        Intrinsics.e(r237);
        r31.drawRect(r236, r237);
        goto L103
    L86:
        if (r215 == 90) goto L92;
        if (r215 == 180) goto L91;
        if (r215 != 270) goto L94;
        float[] r238 = this.n0;
        Rect r239 = r211.f();
        Intrinsics.e(r239);
        float r240 = r239.left;
        Rect r241 = r211.f();
        Intrinsics.e(r241);
        float r242 = r241.bottom;
        Rect r243 = r211.f();
        Intrinsics.e(r243);
        float r244 = r243.left;
        Rect r245 = r211.f();
        Intrinsics.e(r245);
        float r246 = r245.top;
        Rect r247 = r211.f();
        Intrinsics.e(r247);
        float r248 = r247.right;
        Rect r249 = r211.f();
        Intrinsics.e(r249);
        float r250 = r249.top;
        Rect r251 = r211.f();
        Intrinsics.e(r251);
        float r252 = r251.right;
        Rect r253 = r211.f();
        Intrinsics.e(r253);
        s0(r238, r240, r242, r244, r246, r248, r250, r252, r253.bottom);
        goto L94
    L91:
        float[] r254 = this.n0;
        Rect r255 = r211.f();
        Intrinsics.e(r255);
        float r256 = r255.right;
        Rect r257 = r211.f();
        Intrinsics.e(r257);
        float r258 = r257.bottom;
        Rect r259 = r211.f();
        Intrinsics.e(r259);
        float r260 = r259.left;
        Rect r261 = r211.f();
        Intrinsics.e(r261);
        float r262 = r261.bottom;
        Rect r263 = r211.f();
        Intrinsics.e(r263);
        float r264 = r263.left;
        Rect r265 = r211.f();
        Intrinsics.e(r265);
        float r266 = r265.top;
        Rect r267 = r211.f();
        Intrinsics.e(r267);
        float r268 = r267.right;
        Rect r269 = r211.f();
        Intrinsics.e(r269);
        s0(r254, r256, r258, r260, r262, r264, r266, r268, r269.top);
        goto L94
    L92:
        float[] r270 = this.n0;
        Rect r271 = r211.f();
        Intrinsics.e(r271);
        float r272 = r271.right;
        Rect r273 = r211.f();
        Intrinsics.e(r273);
        float r274 = r273.top;
        Rect r275 = r211.f();
        Intrinsics.e(r275);
        float r276 = r275.right;
        Rect r277 = r211.f();
        Intrinsics.e(r277);
        float r278 = r277.bottom;
        Rect r279 = r211.f();
        Intrinsics.e(r279);
        float r280 = r279.left;
        Rect r281 = r211.f();
        Intrinsics.e(r281);
        float r282 = r281.bottom;
        Rect r283 = r211.f();
        Intrinsics.e(r283);
        float r284 = r283.left;
        Rect r285 = r211.f();
        Intrinsics.e(r285);
        s0(r270, r272, r274, r276, r278, r280, r282, r284, r285.top);
        goto L94
    L108:
        r113 = 5;
        goto L129
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int r6, int r7) {
        int r1 = View.MeasureSpec.getMode(r6);
        int r2 = View.MeasureSpec.getMode(r7);
        int r8 = View.MeasureSpec.getSize(r6);
        int r9 = View.MeasureSpec.getSize(r7);
        boolean r3 = true;
        if (r1 == 1073741824) goto L5;
        boolean r4 = true;
    L6:
        if (r2 != 1073741824) goto L10;
        r3 = false;
    L10:
        if (this.l > 0) goto L12;
    L20:
        setMeasuredDimension(Math.max(r8, getSuggestedMinimumWidth()), Math.max(r9, getSuggestedMinimumHeight()));
        return;
    L12:
        if (this.m <= 0) goto L20;
        if (r4 == false) goto L16;
        if (r3 == false) goto L16;
        r8 = r0();
        r9 = q0();
    L16:
        if (r3 == false) goto L18;
        r9 = (int) ((((double) q0()) / ((double) r0())) * ((double) r8));
        goto L20
    L18:
        if (r4 == false) goto L20;
        r8 = (int) ((((double) r0()) / ((double) q0())) * ((double) r9));
        goto L20
    L5:
        r4 = false;
        goto L6
    }

    @Override // android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        PointF r5 = getCenter();
        if (this.f0 == false) goto L7;
        if (r5 == null) goto L8;
        this.e0 = null;
        this.C = Float.valueOf(this.k);
        this.D = r5;
        return;
    L8:
        return;
    }

    @Override // android.view.View
    public boolean onTouchEvent(@NotNull MotionEvent r5) {
        Intrinsics.checkNotNullParameter(r5, "event");
        a r1 = this.e0;
        if (r1 != null) goto L5;
    L7:
        boolean r2 = false;
    L9:
        if (r2 == true) goto L49;
        if (this.K == true) goto L49;
        this.e0 = null;
        if (r5.getAction() != 1) goto L16;
    L17:
        this.K = false;
    L19:
        if (this.z != null) goto L24;
        GestureDetector r3 = this.N;
        if (r3 == null) goto L23;
        r3.onTouchEvent(r5);
    L23:
        return true;
    L24:
        GestureDetector r4 = this.M;
        if (r4 == null) goto L28;
        r4.onTouchEvent(r5);
    L28:
        if (this.A != null) goto L31;
        this.A = new PointF(0.0f, 0.0f);
    L31:
        if (this.B != null) goto L34;
        this.B = new PointF(0.0f, 0.0f);
    L34:
        if (this.Q != null) goto L37;
        this.Q = new PointF(0.0f, 0.0f);
    L37:
        if (this.R != null) goto L40;
        this.R = new PointF(0.0f, 0.0f);
    L40:
        if (this.S != null) goto L42;
        this.S = new PointF(0.0f, 0.0f);
    L42:
        PointF r6 = this.B;
        Intrinsics.e(r6);
        PointF r7 = this.z;
        Intrinsics.e(r7);
        r6.set(r7);
        if (j0(r5) == false) goto L45;
    L46:
        return true;
    L45:
        if (super.onTouchEvent(r5) == true) goto L46;
        return false;
    L16:
        if (r5.getAction() != 3) goto L19;
    L49:
        if (r5.getActionMasked() != 1) goto L51;
        this.F = false;
    L51:
        this.K = true;
        ViewParent r8 = getParent();
        if (r8 == null) goto L55;
        r8.requestDisallowInterceptTouchEvent(true);
    L55:
        if (r5.getAction() != 1) goto L57;
    L58:
        this.K = false;
    L59:
        return true;
    L57:
        if (r5.getAction() != 3) goto L59;
    L5:
        if (r1.c() == true) goto L7;
        r2 = true;
        goto L9
    }

    public final void p0(int r8) {
        if (this.e0 == null) goto L5;
        return;
    L5:
        int r1 = (int) (X(Math.toDegrees(this.w)) + ((double) r8));
        PointF r3 = new PointF(r0() / 2.0f, q0() / 2.0f);
        if (r8 != (-90)) goto L8;
    L12:
        float r9 = getRotatedFullScale();
    L13:
        new b(this, r3, r9, r1).d(true);
        return;
    L8:
        if (r8 == 90) goto L12;
        if (r8 == 270) goto L12;
        r9 = this.k;
        goto L13
    }

    public final void setBitmapDecoderFactory(@NotNull com.yy.hiyo.camera.album.subscaleview.b<? extends com.yy.hiyo.camera.album.subscaleview.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.i = r2;
    }

    public final void setDebug(boolean r1) {
        this.f = r1;
    }

    public final void setDoubleTapZoomDpi(int r3) {
        DisplayMetrics r1 = getResources().getDisplayMetrics();
        this.h = ((r1.xdpi + r1.ydpi) / 2) / r3;
    }

    public final void setDoubleTapZoomScale(float r1) {
        this.h = r1;
    }

    public final void setEagerLoadingEnabled(boolean r1) {
        this.d = r1;
    }

    public final void setImage(@NotNull String r8) {
        Intrinsics.checkNotNullParameter(r8, "path");
        o0(true);
        if (kotlin.text.h.U(r8, "://", false, 2, null) == false) goto L5;
        String r1 = r8;
    L11:
        if (kotlin.text.h.P(r1, "file://", false, 2, null) == false) goto L17;
        String r6 = r1.substring(7);
        Intrinsics.checkNotNullExpressionValue(r6, "this as java.lang.String).substring(startIndex)");
        if (new File(r6).exists() == true) goto L17;
        String r2 = URLDecoder.decode(r1, "UTF-8");     // Catch: UnsupportedEncodingException -> L16
        Intrinsics.checkNotNullExpressionValue(r2, "decode(newPath, \"UTF-8\")");     // Catch: UnsupportedEncodingException -> L16
        r1 = r2;
    L17:
        String r3 = getContext().getPackageName();
        Intrinsics.checkNotNullExpressionValue(r3, "context.packageName");
        if (kotlin.text.h.P(r3, "com.davemorrissey", false, 2, null) == true) goto L22;
        String r4 = getContext().getPackageName();
        Intrinsics.checkNotNullExpressionValue(r4, "context.packageName");
        if (kotlin.text.h.P(r4, "com.simplemobiletools", false, 2, null) == true) goto L22;
    L23:
        this.p = Uri.parse(r8);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        com.yy.hiyo.camera.album.subscaleview.b<? extends com.yy.hiyo.camera.album.subscaleview.d> r7 = this.j;
        Uri r9 = this.p;
        Intrinsics.e(r9);
        T(new i(this, r5, r7, r9));
        return;
    L22:
        r8 = r1;
        goto L23
    L5:
        if (kotlin.text.h.P(r8, "/", false, 2, null) == false) goto L7;
        String r10 = r8.substring(1);
        Intrinsics.checkNotNullExpressionValue(r10, "this as java.lang.String).substring(startIndex)");
    L8:
        r1 = "file:///" + r10;
        goto L11
    L7:
        r10 = r8;
        goto L8
    }

    public final void setMaxScale(float r1) {
        this.a = r1;
    }

    public final void setMaxTileSize(int r1) {
        this.t = r1;
        this.u = r1;
    }

    public final void setMinimumDpi(int r3) {
        DisplayMetrics r1 = getResources().getDisplayMetrics();
        this.a = ((r1.xdpi + r1.ydpi) / 2) / r3;
    }

    public final void setMinimumTileDpi(int r3) {
        DisplayMetrics r1 = getResources().getDisplayMetrics();
        this.s = (int) Math.min((r1.xdpi + r1.ydpi) / 2, r3);
        if (this.f0 == false) goto L6;
        o0(false);
        invalidate();
        return;
    }

    public final void setOnImageEventListener(@Nullable e r1) {
        this.g = r1;
    }

    public final void setOneToOneZoomEnabled(boolean r1) {
        this.b = r1;
    }

    public final void setOrientation(int r1) {
        this.n = r1;
    }

    public final void setRegionDecoderFactory(@NotNull com.yy.hiyo.camera.album.subscaleview.b<? extends com.yy.hiyo.camera.album.subscaleview.d> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.j = r2;
    }

    public final void setRotationEnabled(boolean r1) {
        this.c = r1;
    }

    public final void setSHeight(int r1) {
        this.m = r1;
    }

    public final void setSWidth(int r1) {
        this.l = r1;
    }

    public final void setScale(float r1) {
        this.k = r1;
    }

    @Nullable
    public final PointF u0(@NotNull PointF r3) {
        Intrinsics.checkNotNullParameter(r3, "sxy");
        return t0(r3.x, r3.y, new PointF());
    }

    @Nullable
    public final PointF v0(@NotNull PointF r2, @NotNull PointF r3) {
        Intrinsics.checkNotNullParameter(r2, "sxy");
        Intrinsics.checkNotNullParameter(r3, "vTarget");
        return t0(r2.x, r2.y, r3);
    }
}
