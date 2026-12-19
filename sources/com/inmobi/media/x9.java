package com.inmobi.media;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.inmobi.ads.rendering.InMobiAdActivity;
import com.inmobi.commons.core.configs.AdConfig;
import com.squareup.picasso.Callback;
import com.squareup.picasso.RequestCreator;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Stack;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class x9 {

    @NotNull
    public static final a c = null;

    @NotNull
    public static final Map<Class<?>, Byte> d = null;

    @Nullable
    public static volatile WeakReference<x9> e;

    @NotNull
    public static WeakReference<Context> f;
    public static int g;
    public static int h;
    public int a;

    @NotNull
    public final Map<Byte, e> b;

    public static final class a {
        public a() {
        }

        public static final void a(a r1, TextView r2) {
            r2.setTypeface(Typeface.DEFAULT, 0);
            r2.setPaintFlags(r2.getPaintFlags() & (-17));
            r2.setPaintFlags(r2.getPaintFlags() & (-9));
        }

        public static final void a(a r4, TextView r5, List r6) {
            int r7 = r5.getPaintFlags();
            Iterator r8 = r6.iterator();
            int r0 = 0;
        L4:
            if (r8.hasNext() == false) goto L30;
            String r1 = (String) r8.next();
            int r2 = r1.hashCode();
            if (r2 != (-1178781136)) goto L8;
            if (r1.equals("italic") == false) goto L4;
            r0 = r0 | 2;
            goto L4
        L8:
            if (r2 != (-1026963764)) goto L10;
            if (r1.equals("underline") == false) goto L4;
            r7 = r7 | 8;
            goto L4
        L10:
            if (r2 != (-891985998)) goto L12;
            if (r1.equals("strike") == false) goto L4;
            r7 = r7 | 16;
            goto L4
        L12:
            if (r2 != 3029637) goto L4;
            if (r1.equals("bold") == false) goto L4;
            r0 = r0 | 1;
            goto L4
        L30:
            r5.setTypeface(Typeface.DEFAULT, r0);
            r5.setPaintFlags(r7);
        }

        @JvmStatic
        public final int a(int r8) {
            if ((x9.f.get() instanceof InMobiAdActivity) == false) goto L5;
            return r8;
        L5:
            int r0 = x9.g;
            if (r0 != 0) goto L9;
            return r8;
        L9:
            return (int) (((double) r8) * ((((double) r0) * 1.0d) / ((double) x9.h)));
        }

        @NotNull
        public final ViewGroup.LayoutParams a(@NotNull o8 r5, @NotNull ViewGroup r6) {
            Intrinsics.checkNotNullParameter(r5, "asset");
            Intrinsics.checkNotNullParameter(r6, "parent");
            p8 r7 = r5.d;
            Point r0 = r7.a;
            Point r8 = r7.c;
            ViewGroup.LayoutParams r1 = new ViewGroup.LayoutParams(a(r0.x), a(r0.y));
            if ((r6 instanceof s8) == false) goto L6;
            s8.a r2 = new s8.a(a(r0.x), a(r0.y));
            int r9 = a(r8.x);
            int r10 = a(r8.y);
            r2.a = r9;
            r2.b = r10;
            return r2;
        L6:
            if ((r6 instanceof LinearLayout) == false) goto L10;
            ViewGroup.MarginLayoutParams r3 = new LinearLayout.LayoutParams(a(r0.x), a(r0.y));
        L8:
            r3.setMargins(a(r8.x), a(r8.y), 0, 0);
            return r3;
        L10:
            if ((r6 instanceof AbsListView) == false) goto L14;
            return new AbsListView.LayoutParams(a(r0.x), a(r0.y));
        L14:
            if ((r6 instanceof FrameLayout) == false) goto L16;
            r3 = new FrameLayout.LayoutParams(a(r0.x), a(r0.y));
            goto L8
        L16:
            a r11 = x9.c;
            Intrinsics.checkNotNullExpressionValue("x9", "TAG");
            return r1;
        }

        @NotNull
        public final x9 a(@NotNull Context r4) {
            Intrinsics.checkNotNullParameter(r4, "context");
            WeakReference<x9> r0 = x9.e;
            x9 r1 = null;
            if (r0 != null) goto L5;
            x9 r2 = null;
        L6:
            if (r2 == null) goto L8;
            return r2;
        L8:
            monitor-enter(x9.class);
            WeakReference<x9> r3 = x9.e;     // Catch: Throwable -> L17
            if (r3 == null) goto L13;
            r1 = r3.get();     // Catch: Throwable -> L17
        L13:
            if (r1 != null) goto L15;
            r1 = new x9(r4);     // Catch: Throwable -> L17
            x9.e = new WeakReference(r1);     // Catch: Throwable -> L17
        L15:
            monitor-exit(x9.class);
            return r1;
        L17:
            th = move-exception;
            throw th;
        L5:
            r2 = r0.get();
            goto L6
        }

        public final void a(Context r6, ImageView r7) {
            if (r7.getDrawable() != null) goto L10;
            float r0 = w3.a.d().c;
            m3 r1 = new m3(r6, (byte) 0, null);
            if (Build.VERSION.SDK_INT >= 28) goto L7;
            r1.layout(0, 0, (int) (a(40) * r0), (int) (a(40) * r0));
            r1.setDrawingCacheEnabled(true);
            r1.buildDrawingCache();
            Bitmap r8 = r1.getDrawingCache();
            String r2 = "view.drawingCache";
        L8:
            Intrinsics.checkNotNullExpressionValue(r8, r2);
            r7.setImageBitmap(r8);
            return;
        L7:
            r1.layout(0, 0, (int) (a(40) * r0), (int) (a(40) * r0));
            r8 = Bitmap.createBitmap((int) (a(40) * r0), (int) (a(40) * r0), Bitmap.Config.ARGB_8888);
            r1.draw(new Canvas(r8));
            r2 = "bitmap";
            goto L8
        }

        @TargetApi(21)
        public final void a(@NotNull View r7, @NotNull p8 r8) {
            Intrinsics.checkNotNullParameter(r7, "view");
            Intrinsics.checkNotNullParameter(r8, "assetStyle");
            int r2 = Color.parseColor("#00000000");
            r2 = Color.parseColor(r8.a());     // Catch: IllegalArgumentException -> L5
        L7:
            r7.setBackgroundColor(r2);
            if (Intrinsics.c("line", r8.e) == false) goto L25;
            GradientDrawable r3 = new GradientDrawable();
            r3.setColor(r2);
            if (Intrinsics.c("curved", r8.f) == false) goto L12;
            r3.setCornerRadius(r8.h);
        L12:
            int r4 = Color.parseColor("#ff000000");
            String r9 = r8.i;     // Catch: IllegalArgumentException -> L18
            Locale r5 = Locale.US;     // Catch: IllegalArgumentException -> L18
            Intrinsics.checkNotNullExpressionValue(r5, "US");     // Catch: IllegalArgumentException -> L18
            if (r9 == null) goto L17;
            String r10 = r9.toLowerCase(r5);     // Catch: IllegalArgumentException -> L18
            Intrinsics.checkNotNullExpressionValue(r10, "(this as java.lang.String).toLowerCase(locale)");     // Catch: IllegalArgumentException -> L18
            r4 = Color.parseColor(r10);     // Catch: IllegalArgumentException -> L18
        L20:
            r3.setStroke(1, r4);
            r7.setBackground(r3);
            return;
        L17:
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");     // Catch: IllegalArgumentException -> L18
        L18:
            e = move-exception;
            a r6 = x9.c;
            Intrinsics.checkNotNullExpressionValue("x9", "TAG");
            w5.a.a(new g2(e));
            goto L20
        L25:
            return;
        L5:
            e = move-exception;
            a r11 = x9.c;
            Intrinsics.checkNotNullExpressionValue("x9", "TAG");
            w5.a.a(new g2(e));
            goto L7
        }
    }

    public static final class b implements Runnable {

        @NotNull
        public final WeakReference<Context> a;

        @NotNull
        public final WeakReference<ImageView> b;

        public b(@NotNull Context r2, @NotNull ImageView r3) {
            Intrinsics.checkNotNullParameter(r2, "context");
            Intrinsics.checkNotNullParameter(r3, "imageView");
            this.a = new WeakReference(r2);
            this.b = new WeakReference(r3);
        }

        @Override // java.lang.Runnable
        public void run() {
            Context r0 = this.a.get();
            ImageView r1 = this.b.get();
            if (r0 == null) goto L7;
            if (r1 == null) goto L8;
            x9.c.a(r0, r1);
            return;
        L8:
            return;
        }
    }

    @SuppressLint({"AppCompatCustomView"})
    public static final class c extends TextView {
        public c(@Nullable Context r1) {
            super(r1);
        }

        @Override // android.view.View
        public void onSizeChanged(int r1, int r2, int r3, int r4) {
            super.onSizeChanged(r1, r2, r3, r4);
            if (getLineHeight() <= 0) goto L5;
            int r5 = r2 / getLineHeight();
        L6:
            if (r5 <= 0) goto L9;
            setSingleLine(false);
            setLines(r5);
        L9:
            if (r5 != 1) goto L12;
            setSingleLine();
            return;
        L12:
            return;
        L5:
            r5 = 0;
            goto L6
        }

        @Override // android.widget.TextView, android.view.View
        @SuppressLint({"ClickableViewAccessibility"})
        public boolean onTouchEvent(@Nullable MotionEvent r1) {
            return false;
        }
    }

    public static final class d implements InvocationHandler {

        @NotNull
        public final o8 a;

        @NotNull
        public final WeakReference<Context> b;

        @NotNull
        public final WeakReference<ImageView> c;

        public d(@NotNull Context r2, @NotNull ImageView r3, @NotNull o8 r4) {
            Intrinsics.checkNotNullParameter(r2, "context");
            Intrinsics.checkNotNullParameter(r3, "imageView");
            Intrinsics.checkNotNullParameter(r4, "imageAsset");
            this.a = r4;
            this.b = new WeakReference(r2);
            this.c = new WeakReference(r3);
        }

        @Override // java.lang.reflect.InvocationHandler
        @Nullable
        public Object invoke(@Nullable Object r11, @Nullable Method r12, @Nullable Object[] r13) {
            a r14 = x9.c;
            Intrinsics.checkNotNullExpressionValue("x9", "TAG");
            Intrinsics.o("Method invoked in PicassoInvocationHandler: ", r12);
            if (r12 != null) goto L5;
            String r15 = null;
        L6:
            boolean r0 = true;
            if (kotlin.text.h.z("onError", r15, true) == false) goto L41;
            a r16 = x9.c;
            Context r17 = this.b.get();
            ImageView r1 = this.c.get();
            o8 r2 = this.a;
            if (r17 == null) goto L40;
            if (r1 == null) goto L40;
            String r3 = r2.p;
            if (kotlin.text.h.z("cross_button", r2.b, true) == false) goto L40;
            if (r3 != null) goto L16;
            String r4 = null;
        L33:
            if (r4 != null) goto L35;
        L38:
            if (r0 == false) goto L40;
            r16.a(r17, r1);
            goto L40
        L35:
            if (r4.length() == 0) goto L38;
            r0 = false;
            goto L38
        L16:
            int r5 = r3.length() - 1;
            int r6 = 0;
            boolean r7 = false;
        L17:
            if (r6 > r5) goto L32;
            if (r7 == true) goto L20;
            int r8 = r6;
        L22:
            if (Intrinsics.h(r3.charAt(r8), 32) > 0) goto L24;
            boolean r9 = true;
        L25:
            if (r7 == false) goto L26;
            if (r9 == false) goto L32;
            r5 = r5 - 1;
            goto L17
        L26:
            if (r9 == false) goto L27;
            r6 = r6 + 1;
            goto L17
        L27:
            r7 = true;
            goto L17
        L24:
            r9 = false;
            goto L25
        L20:
            r8 = r5;
        L32:
            r4 = r3.subSequence(r6, r5 + 1).toString();
        L40:
            HashMap r18 = new HashMap();
            r18.put("[ERRORCODE]", "603");
            r2.a("error", r18, null, null);
        L41:
            return null;
        L5:
            r15 = r12.getName();
            goto L6
        }
    }

    public abstract class e {

        @NotNull
        public final LinkedList<View> a;
        public int b;
        public int c;
        public final /* synthetic */ x9 d;

        public e(x9 r2) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            this.d = r2;
            this.a = new LinkedList();
        }

        @Nullable
        public abstract View a(@NotNull Context r1);

        public void a(@NotNull View r2, @NotNull o8 r3, @NotNull AdConfig r4) {
            Intrinsics.checkNotNullParameter(r2, "view");
            Intrinsics.checkNotNullParameter(r3, "asset");
            Intrinsics.checkNotNullParameter(r4, "adConfig");
            r2.setVisibility(r3.v);
            r2.setOnClickListener(null);
        }

        public boolean a(@NotNull View r3) {
            Intrinsics.checkNotNullParameter(r3, "view");
            a r0 = x9.c;
            r3.setBackground(null);
            r3.setOnClickListener(null);
            this.a.addLast(r3);
            r3.setScaleX(1.0f);
            r3.setScaleY(1.0f);
            this.d.a++;
            return true;
        }

        @NotNull
        public String toString() {
            return "Size:" + this.a.size() + " Miss Count:" + this.b + " Hit Count:" + this.c;
        }
    }

    public static final class f extends e {
        public f(x9 r1) {
            super(r1);
        }

        @Override // com.inmobi.media.x9.e
        @NotNull
        public View a(@NotNull Context r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            return new s8(r2.getApplicationContext());
        }

        @Override // com.inmobi.media.x9.e
        public void a(@NotNull View r2, @NotNull o8 r3, @NotNull AdConfig r4) {
            Intrinsics.checkNotNullParameter(r2, "view");
            Intrinsics.checkNotNullParameter(r3, "asset");
            Intrinsics.checkNotNullParameter(r4, "adConfig");
            super.a(r2, r3, r4);
            x9.c.a(r2, r3.d);
        }
    }

    public static final class g extends e {
        public final /* synthetic */ x9 e;

        public g(x9 r1) {
            this.e = r1;
            super(r1);
        }

        @Override // com.inmobi.media.x9.e
        @NotNull
        public View a(@NotNull Context r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            return new Button(r2.getApplicationContext());
        }

        @Override // com.inmobi.media.x9.e
        public void a(@NotNull View r7, @NotNull o8 r8, @NotNull AdConfig r9) {
            Intrinsics.checkNotNullParameter(r7, "view");
            Intrinsics.checkNotNullParameter(r8, "asset");
            Intrinsics.checkNotNullParameter(r9, "adConfig");
            super.a(r7, r8, r9);
            if ((r7 instanceof Button) == false) goto L24;
            Button r10 = (Button) r7;
            this.e.getClass();
            t8.a r11 = (t8.a) r8.d;
            a r3 = x9.c;
            r10.setLayoutParams(new ViewGroup.LayoutParams(r3.a(r11.a.x), r3.a(r11.a.y)));
            Object r12 = r8.e;
            if ((r12 instanceof CharSequence) == false) goto L7;
            CharSequence r13 = (CharSequence) r12;
        L8:
            r10.setText(r13);
            r10.setTextSize(1, r3.a(r11.l));
            int r14 = Color.parseColor("#ff000000");
            r14 = Color.parseColor(r11.b());     // Catch: IllegalArgumentException -> L11
        L13:
            r10.setTextColor(r14);
            int r15 = Color.parseColor("#00000000");
            r15 = Color.parseColor(r11.a());     // Catch: IllegalArgumentException -> L16
        L18:
            r10.setBackgroundColor(r15);
            r10.setTextAlignment(4);
            r10.setGravity(17);
            a r16 = x9.c;
            a.a(r16, r10, r11.o);
            r16.a(r10, r11);
            return;
        L16:
            e = move-exception;
            Intrinsics.checkNotNullExpressionValue("x9", "TAG");
            w5.a.a(new g2(e));
        L11:
            e = move-exception;
            Intrinsics.checkNotNullExpressionValue("x9", "TAG");
            w5.a.a(new g2(e));
            goto L13
        L7:
            r13 = null;
            goto L8
        }

        @Override // com.inmobi.media.x9.e
        public boolean a(@NotNull View r3) {
            Intrinsics.checkNotNullParameter(r3, "view");
            if ((r3 instanceof Button) == true) goto L6;
            return false;
        L6:
            a.a(x9.c, (TextView) r3);
            super.a(r3);
            return true;
        }
    }

    public static final class h extends e {
        public final /* synthetic */ x9 e;

        public h(x9 r1) {
            this.e = r1;
            super(r1);
        }

        @Override // com.inmobi.media.x9.e
        @NotNull
        public View a(@NotNull Context r3) {
            Intrinsics.checkNotNullParameter(r3, "context");
            return new w4(r3.getApplicationContext(), null);
        }

        @Override // com.inmobi.media.x9.e
        public void a(@NotNull View r4, @NotNull o8 r5, @NotNull AdConfig r6) {
            Intrinsics.checkNotNullParameter(r4, "view");
            Intrinsics.checkNotNullParameter(r5, "asset");
            Intrinsics.checkNotNullParameter(r6, "adConfig");
            super.a(r4, r5, r6);
            if ((r4 instanceof w4) == false) goto L6;
            w4 r7 = (w4) r4;
            this.e.getClass();
            a r8 = x9.c;
            r7.setLayoutParams(new ViewGroup.LayoutParams(r8.a(r5.d.a.x), r8.a(r5.d.a.y)));
            r7.setContentMode(r5.d.g);
            r7.setGifImpl((u4) ((w8) r5).y.getValue());
            r8.a(r7, r5.d);
            return;
        }

        @Override // com.inmobi.media.x9.e
        public boolean a(@NotNull View r3) {
            Intrinsics.checkNotNullParameter(r3, "view");
            if ((r3 instanceof w4) == true) goto L6;
            return false;
        L6:
            ((w4) r3).setGifImpl(null);
            super.a(r3);
            return true;
        }
    }

    public static final class i extends e {
        public final /* synthetic */ x9 e;

        public i(x9 r1) {
            this.e = r1;
            super(r1);
        }

        @Override // com.inmobi.media.x9.e
        @NotNull
        public View a(@NotNull Context r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            return new ImageView(r2.getApplicationContext());
        }

        @Override // com.inmobi.media.x9.e
        public void a(@NotNull View r10, @NotNull o8 r11, @NotNull AdConfig r12) {
            Intrinsics.checkNotNullParameter(r10, "view");
            Intrinsics.checkNotNullParameter(r11, "asset");
            Intrinsics.checkNotNullParameter(r12, "adConfig");
            super.a(r10, r11, r12);
            if ((r10 instanceof ImageView) == false) goto L93;
            ImageView r13 = (ImageView) r10;
            this.e.getClass();
            Object r14 = r11.e;
            if ((r14 instanceof String) == false) goto L7;
            String r15 = (String) r14;
        L8:
            if (r15 == null) goto L94;
            a r0 = x9.c;
            int r1 = r0.a(r11.d.a.x);
            int r2 = r0.a(r11.d.a.y);
            String r3 = r11.d.g;
            if (Intrinsics.c(r3, "aspectFit") == false) goto L14;
            ImageView.ScaleType r4 = ImageView.ScaleType.FIT_CENTER;
        L12:
            r13.setScaleType(r4);
            Context r5 = x9.f.get();
            int r6 = 0;
            if (r5 == null) goto L57;
            if (r1 <= 0) goto L57;
            if (r2 <= 0) goto L57;
            int r7 = r15.length() - 1;
            int r8 = 0;
            boolean r9 = false;
        L22:
            if (r8 > r7) goto L38;
            if (r9 == true) goto L25;
            int r16 = r8;
        L27:
            if (Intrinsics.h(r15.charAt(r16), 32) > 0) goto L29;
            boolean r17 = true;
        L30:
            if (r9 == false) goto L31;
            if (r17 == false) goto L38;
            r7 = r7 - 1;
            goto L22
        L31:
            if (r17 == false) goto L32;
            r8 = r8 + 1;
            goto L22
        L32:
            r9 = true;
            goto L22
        L29:
            r17 = false;
            goto L30
        L25:
            r16 = r7;
        L38:
            if (r15.subSequence(r8, r7 + 1).toString().length() <= 0) goto L40;
            boolean r18 = true;
        L41:
            if (r18 == false) goto L57;
            db r19 = db.a;
            RequestCreator r110 = r19.a(r5).load(r15);
            Object r20 = r19.a(new d(r5, r13, r11));
            if (r20 == null) goto L56;
            r110.into(r13, (Callback) r20);
            if (kotlin.text.h.z("cross_button", r11.b, true) == false) goto L57;
            String r111 = r11.p;
            if (r111 != null) goto L49;
        L52:
            boolean r112 = true;
        L53:
            if (r112 == false) goto L57;
            new Handler(Looper.getMainLooper()).postDelayed(new b(r5, r13), 2000);
            goto L57
        L49:
            if (r111.length() == 0) goto L52;
            r112 = false;
            goto L53
        L56:
            throw new NullPointerException("null cannot be cast to non-null type com.squareup.picasso.Callback");
        L40:
            r18 = false;
        L57:
            o8 r113 = r11.r;
            if (r113 != null) goto L60;
        L80:
            int r114 = 0;
            int r21 = 0;
            int r22 = 0;
        L81:
            r13.setPaddingRelative(r6, r22, r21, r114);
            x9.c.a(r13, r11.d);
            return;
        L60:
            if (Intrinsics.c("line", r113.d.e) == false) goto L80;
            p8 r23 = r113.d;
            if (r23.c.x != r11.d.c.x) goto L64;
            int r24 = 1;
        L65:
            a r25 = x9.c;
            if (r25.a(r23.a.x) != (r25.a(r11.d.a.x) + r11.d.c.x)) goto L68;
            r21 = 1;
        L70:
            if (r25.a(r113.d.c.y) != r25.a(r11.d.c.y)) goto L72;
            r22 = 1;
        L74:
            if (r25.a(r113.d.a.y) != (r25.a(r11.d.a.y) + r25.a(r11.d.c.y))) goto L77;
            r6 = 1;
        L77:
            if (r25.a(r113.d.a.x) != r25.a(r11.d.a.x)) goto L79;
            r114 = r6;
            r21 = 1;
            r6 = 1;
            goto L81
        L79:
            r114 = r6;
            r6 = r24;
            goto L81
        L72:
            r22 = 0;
            goto L74
        L68:
            r21 = 0;
            goto L70
        L64:
            r24 = 0;
            goto L65
        L14:
            if (Intrinsics.c(r3, "aspectFill") == false) goto L16;
            r4 = ImageView.ScaleType.CENTER_CROP;
            goto L12
        L16:
            r4 = ImageView.ScaleType.FIT_XY;
            goto L12
        L94:
            return;
        L7:
            r15 = null;
            goto L8
        }

        @Override // com.inmobi.media.x9.e
        public boolean a(@NotNull View r3) {
            Intrinsics.checkNotNullParameter(r3, "view");
            if ((r3 instanceof ImageView) == true) goto L6;
            return false;
        L6:
            ((ImageView) r3).setImageDrawable(null);
            super.a(r3);
            return true;
        }
    }

    public static final class j extends e {
        public j(x9 r1) {
            super(r1);
        }

        @Override // com.inmobi.media.x9.e
        @NotNull
        public View a(@NotNull Context r3) {
            Intrinsics.checkNotNullParameter(r3, "context");
            Context r4 = r3.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(r4, "context.applicationContext");
            return new i9(r4);
        }

        @Override // com.inmobi.media.x9.e
        public void a(@NotNull View r2, @NotNull o8 r3, @NotNull AdConfig r4) {
            Intrinsics.checkNotNullParameter(r2, "view");
            Intrinsics.checkNotNullParameter(r3, "asset");
            Intrinsics.checkNotNullParameter(r4, "adConfig");
            super.a(r2, r3, r4);
            x9.c.a(r2, r3.d);
        }
    }

    public static final class k extends e {
        public k(x9 r1) {
            super(r1);
        }

        @Override // com.inmobi.media.x9.e
        @NotNull
        public View a(@NotNull Context r3) {
            Intrinsics.checkNotNullParameter(r3, "context");
            Context r4 = r3.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(r4, "context.applicationContext");
            return new tc(r4, (byte) 1);
        }

        @Override // com.inmobi.media.x9.e
        public void a(@NotNull View r2, @NotNull o8 r3, @NotNull AdConfig r4) {
            Intrinsics.checkNotNullParameter(r2, "view");
            Intrinsics.checkNotNullParameter(r3, "asset");
            Intrinsics.checkNotNullParameter(r4, "adConfig");
            super.a(r2, r3, r4);
            x9.c.a(r2, r3.d);
        }
    }

    public static final class l extends e {
        public final /* synthetic */ x9 e;

        public l(x9 r1) {
            this.e = r1;
            super(r1);
        }

        @Override // com.inmobi.media.x9.e
        @NotNull
        public View a(@NotNull Context r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            return new c(r2.getApplicationContext());
        }

        @Override // com.inmobi.media.x9.e
        public void a(@NotNull View r7, @NotNull o8 r8, @NotNull AdConfig r9) {
            Intrinsics.checkNotNullParameter(r7, "view");
            Intrinsics.checkNotNullParameter(r8, "asset");
            Intrinsics.checkNotNullParameter(r9, "adConfig");
            super.a(r7, r8, r9);
            if ((r7 instanceof TextView) == false) goto L33;
            TextView r10 = (TextView) r7;
            this.e.getClass();
            l9.a r11 = (l9.a) r8.d;
            a r3 = x9.c;
            r10.setLayoutParams(new ViewGroup.LayoutParams(r3.a(r11.a.x), r3.a(r11.a.y)));
            Object r12 = r8.e;
            if ((r12 instanceof CharSequence) == false) goto L7;
            CharSequence r13 = (CharSequence) r12;
        L8:
            r10.setText(r13);
            r10.setTypeface(Typeface.DEFAULT);
            byte r14 = r11.m;
            if (r14 != 0) goto L11;
        L10:
            r10.setGravity(8388627);
        L17:
            r10.setTextSize(1, r3.a(r11.l));
            int r15 = Color.parseColor("#ff000000");
            r15 = Color.parseColor(r11.b());     // Catch: IllegalArgumentException -> L20
        L22:
            r10.setTextColor(r15);
            int r16 = Color.parseColor("#00000000");
            r16 = Color.parseColor(r11.a());     // Catch: IllegalArgumentException -> L25
        L27:
            r10.setBackgroundColor(r16);
            r10.setTextAlignment(1);
            a r17 = x9.c;
            a.a(r17, r10, r11.o);
            r10.setEllipsize(TextUtils.TruncateAt.END);
            r10.setHorizontallyScrolling(true);
            r10.setFocusable(true);
            r10.setFocusableInTouchMode(true);
            r17.a(r10, r11);
            return;
        L25:
            e = move-exception;
            Intrinsics.checkNotNullExpressionValue("x9", "TAG");
            w5.a.a(new g2(e));
        L20:
            e = move-exception;
            Intrinsics.checkNotNullExpressionValue("x9", "TAG");
            w5.a.a(new g2(e));
            goto L22
        L11:
            if (r14 != 1) goto L15;
            int r18 = 8388629;
        L13:
            r10.setGravity(r18);
            goto L17
        L15:
            if (r14 != 2) goto L10;
            r18 = 17;
            goto L13
        L7:
            r13 = null;
            goto L8
        }

        @Override // com.inmobi.media.x9.e
        public boolean a(@NotNull View r3) {
            Intrinsics.checkNotNullParameter(r3, "view");
            if ((r3 instanceof TextView) == true) goto L6;
            return false;
        L6:
            a.a(x9.c, (TextView) r3);
            super.a(r3);
            return true;
        }
    }

    public static final class m extends e {
        public final /* synthetic */ x9 e;

        public m(x9 r1) {
            this.e = r1;
            super(r1);
        }

        @Override // com.inmobi.media.x9.e
        @NotNull
        public View a(@NotNull Context r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            return new o9(r2.getApplicationContext());
        }

        @Override // com.inmobi.media.x9.e
        public void a(@NotNull View r2, @NotNull o8 r3, @NotNull AdConfig r4) {
            Intrinsics.checkNotNullParameter(r2, "view");
            Intrinsics.checkNotNullParameter(r3, "asset");
            Intrinsics.checkNotNullParameter(r4, "adConfig");
            super.a(r2, r3, r4);
            if ((r2 instanceof o9) == false) goto L6;
            this.e.a((o9) r2, r3);
            return;
        }

        @Override // com.inmobi.media.x9.e
        public boolean a(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "view");
            if ((r2 instanceof o9) == false) goto L5;
            super.a(r2);
            return true;
        L5:
            return false;
        }
    }

    public static final class n extends e {
        public final /* synthetic */ x9 e;

        public n(x9 r1) {
            this.e = r1;
            super(r1);
        }

        @Override // com.inmobi.media.x9.e
        @NotNull
        public View a(@NotNull Context r3) {
            Intrinsics.checkNotNullParameter(r3, "context");
            Context r4 = r3.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(r4, "context.applicationContext");
            return new w9(r4);
        }

        @Override // com.inmobi.media.x9.e
        public void a(@NotNull View r2, @NotNull o8 r3, @NotNull AdConfig r4) {
            Intrinsics.checkNotNullParameter(r2, "view");
            Intrinsics.checkNotNullParameter(r3, "asset");
            Intrinsics.checkNotNullParameter(r4, "adConfig");
            super.a(r2, r3, r4);
            if ((r2 instanceof w9) == false) goto L9;
            w9 r5 = (w9) r2;
            this.e.getClass();
            x9.c.a(r5, r3.d);
            Object r6 = r3.u;
            if ((r6 instanceof Bitmap) == false) goto L7;
            r5.setPosterImage((Bitmap) r6);
        L7:
            r5.getProgressBar().setVisibility(0);
            return;
        }

        @Override // com.inmobi.media.x9.e
        public boolean a(@NotNull View r4) {
            Intrinsics.checkNotNullParameter(r4, "view");
            if ((r4 instanceof w9) == true) goto L6;
            return false;
        L6:
            w9 r0 = (w9) r4;
            r0.getProgressBar().setVisibility(8);
            r0.setPosterImage(null);
            r0.getVideoView().j();
            super.a(r4);
            return true;
        }
    }

    public static final class o extends e {
        public o(x9 r1) {
            super(r1);
        }

        @Override // com.inmobi.media.x9.e
        @NotNull
        public View a(@NotNull Context r3) {
            Intrinsics.checkNotNullParameter(r3, "context");
            Context r4 = r3.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(r4, "context.applicationContext");
            return new uc(r4, (byte) 0);
        }

        @Override // com.inmobi.media.x9.e
        public void a(@NotNull View r2, @NotNull o8 r3, @NotNull AdConfig r4) {
            Intrinsics.checkNotNullParameter(r2, "view");
            Intrinsics.checkNotNullParameter(r3, "asset");
            Intrinsics.checkNotNullParameter(r4, "adConfig");
            super.a(r2, r3, r4);
            x9.c.a(r2, r3.d);
        }

        @Override // com.inmobi.media.x9.e
        public boolean a(@NotNull View r3) {
            Intrinsics.checkNotNullParameter(r3, "view");
            ((uc) r3).g = null;
            super.a(r3);
            return true;
        }
    }

    public static final class p extends e {
        public final /* synthetic */ x9 e;

        public p(x9 r1) {
            this.e = r1;
            super(r1);
        }

        @Override // com.inmobi.media.x9.e
        @Nullable
        public View a(@NotNull Context r15) {
            Intrinsics.checkNotNullParameter(r15, "context");
            Context r2 = r15.getApplicationContext();     // Catch: Exception -> L5
            Intrinsics.checkNotNullExpressionValue(r2, "context.applicationContext");     // Catch: Exception -> L5
            return new ub(r2, 0, null, null, false, null, 0, null, null, null, 508);
        L5:
            e = move-exception;
            a r0 = x9.c;
            w5.a.a(new g2(e));
            return null;
        }

        @Override // com.inmobi.media.x9.e
        public void a(@NotNull View r4, @NotNull o8 r5, @NotNull AdConfig r6) {
            Intrinsics.checkNotNullParameter(r4, "view");
            Intrinsics.checkNotNullParameter(r5, "asset");
            Intrinsics.checkNotNullParameter(r6, "adConfig");
            super.a(r4, r5, r6);
            if ((r4 instanceof ub) == false) goto L41;
            ub r7 = (ub) r4;
            this.e.getClass();
            String r1 = null;
            if ((r5 instanceof y9) == false) goto L8;
            y9 r0 = (y9) r5;     // Catch: Exception -> L37
        L9:
            r7.a(ub.O0, r6);     // Catch: Exception -> L37
            r7.i();     // Catch: Exception -> L37
            Object r8 = r5.e;     // Catch: Exception -> L37
            if ((r8 instanceof String) == false) goto L12;
            String r9 = (String) r8;     // Catch: Exception -> L37
        L13:
            if (r0 == null) goto L16;
            r1 = r0.y;     // Catch: Exception -> L37
        L16:
            if (r1 == null) goto L35;
            int r10 = r1.hashCode();     // Catch: Exception -> L37
            if (r10 != (-1081286672)) goto L20;
            r1.equals("REF_IFRAME");     // Catch: Exception -> L37
            goto L35
        L20:
            if (r10 != 84303) goto L22;
            r1.equals("URL");     // Catch: Exception -> L37
            goto L35
        L22:
            if (r10 == 2228139) goto L30;
            if (r10 != 83774455) goto L35;
            if (r1.equals("REF_HTML") == false) goto L35;
        L32:
            r7.c(r9);     // Catch: Exception -> L37
            return;
        L30:
            if (r1.equals("HTML") == true) goto L32;
        L35:
            r7.e(r9);     // Catch: Exception -> L37
            return;
        L12:
            r9 = null;
            goto L13
        L8:
            r0 = null;
        L37:
            e = move-exception;
            Intrinsics.checkNotNullExpressionValue("x9", "TAG");
            w5.a.a(new g2(e));
            return;
        }

        @Override // com.inmobi.media.x9.e
        public boolean a(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "view");
            if ((r2 instanceof ub) == true) goto L5;
        L7:
            return false;
        L5:
            if (((ub) r2).b0 == true) goto L7;
            super.a(r2);
            return true;
        }
    }

    static {
        c = new a();
        d = kotlin.collections.j0.j(new Pair[]{kotlin.o.a(i9.class, (byte) 0), kotlin.o.a(uc.class, (byte) 1), kotlin.o.a(tc.class, (byte) 2), kotlin.o.a(s8.class, (byte) 3), kotlin.o.a(ImageView.class, (byte) 6), kotlin.o.a(w9.class, (byte) 7), kotlin.o.a(c.class, (byte) 4), kotlin.o.a(Button.class, (byte) 5), kotlin.o.a(o9.class, (byte) 8), kotlin.o.a(ub.class, (byte) 9), kotlin.o.a(w4.class, (byte) 10)});
        f = new WeakReference(null);
        g = 1;
        h = 1;
    }

    public x9(Context r14) {
        f = new WeakReference(r14);
        this.b = kotlin.collections.j0.j(new Pair[]{kotlin.o.a((byte) 0, new j(this)), kotlin.o.a((byte) 3, new f(this)), kotlin.o.a((byte) 1, new o(this)), kotlin.o.a((byte) 2, new k(this)), kotlin.o.a((byte) 6, new i(this)), kotlin.o.a((byte) 10, new h(this)), kotlin.o.a((byte) 7, new n(this)), kotlin.o.a((byte) 4, new l(this)), kotlin.o.a((byte) 5, new g(this)), kotlin.o.a((byte) 8, new m(this)), kotlin.o.a((byte) 9, new p(this))});
    }

    public static final void a(n9 r1, o9 r2) {
        Intrinsics.checkNotNullParameter(r1, "$timerAsset");
        Intrinsics.checkNotNullParameter(r2, "$timerView");
        if (f.get() != null) goto L5;
        return;
    L5:
        if (r1.y == false) goto L7;
        r2.setVisibility(0);
    L7:
        r2.b();
    }

    @Nullable
    public final View a(@NotNull Context r9, @NotNull o8 r10, @NotNull AdConfig r11) {
        Intrinsics.checkNotNullParameter(r9, "context");
        Intrinsics.checkNotNullParameter(r10, "asset");
        Intrinsics.checkNotNullParameter(r11, "adConfig");
        Intrinsics.checkNotNullParameter(r10, "nativeAsset");
        if ((r10 instanceof r8) == false) goto L16;
        r8 r3 = (r8) r10;
        if (r3.C == false) goto L8;
        byte r4 = 0;
    L51:
        View r6 = null;
        if ((-1) != r4) goto L55;
        Intrinsics.checkNotNullExpressionValue("x9", "TAG");
        String r12 = r10.c;
        return null;
    L55:
        e r5 = this.b.get(Byte.valueOf(r4));
        if (r5 == null) goto L66;
        Intrinsics.checkNotNullParameter(r9, "context");
        Intrinsics.checkNotNullParameter(r10, "asset");
        Intrinsics.checkNotNullParameter(r11, "adConfig");
        f = new WeakReference(r9);
        if (r5.a.isEmpty() == false) goto L61;
        r5.b++;
        View r13 = r5.a(r9);
    L62:
        r6 = r13;
        if (r6 == null) goto L66;
        r5.a(r6, r10, r11);
        goto L66
    L61:
        r5.c++;
        r13 = r5.a.removeFirst();
        r5.d.a--;
    L66:
        return r6;
    L8:
        if (r3.D == false) goto L15;
        byte r7 = r3.z;
        if (r7 == 0) goto L14;
        if (r7 != 1) goto L14;
        r4 = 2;
    L14:
        r4 = 1;
        goto L51
    L15:
        r4 = 3;
        goto L51
    L16:
        String r8 = r10.c;
        switch(r8.hashCode()) {
            case 67056: goto L47;
            case 70564: goto L43;
            case 2241657: goto L39;
            case 2571565: goto L35;
            case 69775675: goto L32;
            case 79826725: goto L28;
            case 81665115: goto L24;
            case 1942407129: goto L20;
            default: goto L50;
        };
    L50:
        r4 = -1;
        goto L51
    L20:
        if (r8.equals("WEBVIEW") == false) goto L50;
        r4 = 9;
        goto L51
    L24:
        if (r8.equals("VIDEO") == false) goto L50;
        r4 = 7;
        goto L51
    L28:
        if (r8.equals("TIMER") == false) goto L50;
        r4 = 8;
        goto L51
    L32:
        if (r8.equals("IMAGE") == false) goto L50;
    L41:
        r4 = 6;
        goto L51
    L35:
        if (r8.equals("TEXT") == false) goto L50;
        r4 = 4;
        goto L51
    L39:
        if (r8.equals("ICON") == true) goto L41;
    L43:
        if (r8.equals("GIF") == false) goto L50;
        r4 = 10;
        goto L51
    L47:
        if (r8.equals("CTA") == false) goto L50;
        r4 = 5;
        goto L51
    }

    public final void a(int r1) {
        g = r1;
    }

    public final void a(@NotNull View r5) {
        Intrinsics.checkNotNullParameter(r5, "view");
        if ((r5 instanceof i9) == false) goto L5;
    L6:
        s8 r0 = (s8) r5;
        if (r0.getChildCount() != 0) goto L9;
    L8:
        b(r5);
        return;
    L9:
        Stack r6 = new Stack();
        r6.push(r0);
    L11:
        if (r6.isEmpty() == true) goto L26;
        s8 r1 = (s8) r6.pop();
        int r2 = r1.getChildCount() - 1;
        if (r2 < 0) goto L21;
    L14:
        int r3 = r2 - 1;
        View r4 = r1.getChildAt(r2);
        r1.removeViewAt(r2);
        if ((r4 instanceof s8) == false) goto L17;
        r6.push(r4);
    L18:
        if (r3 < 0) goto L21;
        r2 = r3;
        goto L14
    L17:
        Intrinsics.checkNotNullExpressionValue(r4, "child");
        b(r4);
    L21:
        Intrinsics.checkNotNullExpressionValue(r1, "container");
        b(r1);
        goto L11
    L26:
        return;
    L5:
        if ((r5 instanceof s8) == false) goto L8;
        goto L6
    }

    public final void a(final o9 r8, o8 r9) {
        r8.setVisibility(4);
        final n9 r10 = (n9) r9;
        m9 r0 = r10.x;
        m9.a r1 = r0.a;
        m9.a r2 = r0.b;
        if (r1 != null) goto L16;
        long r4 = 0;
    L6:
        if (r2 != null) goto L8;
        long r3 = 0;
    L10:
        if (r3 < 0) goto L18;
        r8.setTimerValue(r3);     // Catch: Exception -> L13
        new Handler(Looper.getMainLooper()).postDelayed(new km(r10, r8), r4 * ((long) 1000));     // Catch: Exception -> L13
        return;
    L13:
        e = move-exception;
        Intrinsics.checkNotNullExpressionValue("x9", "TAG");
        w5.a.a(new g2(e));
        return;
    L18:
        return;
    L8:
        r3 = r2.a();     // Catch: Exception -> L13
        goto L10
    L16:
        r4 = r1.a();     // Catch: Exception -> L13
        goto L6
    }

    public final void b(View r7) {
        Byte r0 = d.get(r7.getClass());
        if (r0 != null) goto L5;
        byte r1 = -1;
    L7:
        if ((-1) != r1) goto L10;
        Intrinsics.checkNotNullExpressionValue("x9", "TAG");
        Intrinsics.o("View type unknown, ignoring recycle:", r7);
        return;
    L10:
        e r2 = this.b.get(Byte.valueOf(r1));
        if (r2 != null) goto L15;
        Intrinsics.checkNotNullExpressionValue("x9", "TAG");
        return;
    L15:
        if (this.a < 300) goto L27;
        int r3 = 0;
        e r4 = null;
        Iterator<Map.Entry<Byte, e>> r5 = this.b.entrySet().iterator();
    L18:
        if (r5.hasNext() == false) goto L22;
        e r6 = r5.next().getValue();
        if (r6.a.size() <= r3) goto L18;
        r3 = r6.a.size();
        r4 = r6;
        goto L18
    L22:
        if (r4 == null) goto L27;
        if (r4.a.size() <= 0) goto L27;
        r4.a.removeFirst();
    L27:
        r2.a(r7);
        return;
    L5:
        r1 = r0.byteValue();
        goto L7
    }
}
