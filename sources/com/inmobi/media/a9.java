package com.inmobi.media;

import android.content.Context;
import android.graphics.Point;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.inmobi.ads.viewsv2.NativeRecyclerViewAdapter;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class a9 implements j9.a {

    @NotNull
    public final AdConfig a;

    @NotNull
    public final i8 b;

    @NotNull
    public final u8 c;

    @NotNull
    public final c d;

    @NotNull
    public final a e;

    @Nullable
    public final l5 f;
    public final String g;

    @NotNull
    public final Handler h;

    @NotNull
    public final WeakReference<Context> i;

    @Nullable
    public k9 j;
    public int k;

    @NotNull
    public final t0 l;

    @NotNull
    public final x9 m;
    public boolean n;

    @Nullable
    public ub o;

    @Nullable
    public b p;

    public interface a {
        void a(@NotNull View r1, @NotNull o8 r2);
    }

    public interface b {
        void a(@NotNull n9 r1);
    }

    public interface c {
        void a(int r1, @NotNull o8 r2);
    }

    public static final class d implements View.OnAttachStateChangeListener {
        public final /* synthetic */ a9 a;
        public final /* synthetic */ List<t0.a> b;
        public final /* synthetic */ o8 c;

        public d(a9 r1, List<t0.a> r2, o8 r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(@NotNull View r5) {
            Intrinsics.checkNotNullParameter(r5, "v");
            this.a.l.a(this.b);
            i8 r6 = this.a.b;
            u8 r0 = r6.b;
            if ((r0 instanceof u8) == true) goto L6;
            r0 = null;
        L6:
            o8 r7 = r6.a(r0, this.c);
            o8 r1 = this.c;
            i8 r2 = this.a.b;
            if (r7 != null) goto L9;
            r7 = r1;
        L9:
            r1.a("creativeView", r2.a(r7), null, this.a.f);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(@NotNull View r4) {
            Intrinsics.checkNotNullParameter(r4, "v");
            r4.removeOnAttachStateChangeListener(this);
            t0 r5 = this.a.l;
            List<t0.a> r0 = this.b;
            r5.getClass();
            if (r0 == null) goto L12;
            Iterator<t0.a> r1 = r0.iterator();
        L7:
            if (r1.hasNext() == false) goto L9;
            r1.next().a.cancel();
            goto L7
        L9:
            r5.b.removeAll(r0);
            return;
        }
    }

    public a9(@NotNull Context r2, @NotNull AdConfig r3, @NotNull i8 r4, @NotNull u8 r5, @NotNull c r6, @NotNull a r7, @NotNull b r8, @Nullable l5 r9) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "adConfig");
        Intrinsics.checkNotNullParameter(r4, "nativeAdContainer");
        Intrinsics.checkNotNullParameter(r5, "dataModel");
        Intrinsics.checkNotNullParameter(r6, "viewEventListener");
        Intrinsics.checkNotNullParameter(r7, "clickEventListener");
        Intrinsics.checkNotNullParameter(r8, "timerFinishListener");
        this.a = r3;
        this.b = r4;
        this.c = r5;
        this.d = r6;
        this.e = r7;
        this.f = r9;
        this.g = a9.class.getSimpleName();
        this.h = new Handler(Looper.getMainLooper());
        this.i = new WeakReference(r2);
        this.l = new t0();
        this.m = x9.c.a(r2);
        this.p = r8;
    }

    public static final void a(a9 r1, i9 r2, ViewGroup r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$parent");
        if (r1.n == true) goto L9;
        r8 r0 = r1.c.f;
        if (r2 == null) goto L10;
        if (r0 == null) goto L11;
        r1.a(r2, r3, r0);
        return;
    L11:
        return;
    L10:
        return;
    }

    public static final void a(a9 r1, o8 r2, View r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$asset");
        a r4 = r1.e;
        Intrinsics.checkNotNullExpressionValue(r3, "it");
        r4.a(r3, r2);
    }

    public static final void a(WeakReference r1) {
        Intrinsics.checkNotNullParameter(r1, "$childViewRef");
        View r2 = (View) r1.get();
        if (r2 == null) goto L6;
        r2.setVisibility(4);
        return;
    }

    public static final void b(WeakReference r1) {
        Intrinsics.checkNotNullParameter(r1, "$childViewRef");
        View r2 = (View) r1.get();
        if (r2 == null) goto L6;
        r2.setVisibility(0);
        return;
    }

    public final int a() {
        int r0 = this.k;
        if (r0 != 0) goto L6;
        return 8388611;
    L6:
        if (r0 != (this.c.b() - 1)) goto L10;
        return 8388613;
    L10:
        return 1;
    }

    @NotNull
    public final ViewGroup a(@NotNull ViewGroup r2, @NotNull ViewGroup r3, @NotNull r8 r4) {
        Intrinsics.checkNotNullParameter(r2, "container");
        Intrinsics.checkNotNullParameter(r3, "parent");
        Intrinsics.checkNotNullParameter(r4, "root");
        return b(r2, r4);
    }

    @Nullable
    public final ViewGroup a(@NotNull ViewGroup r4, @NotNull r8 r5) {
        Intrinsics.checkNotNullParameter(r4, "parent");
        Intrinsics.checkNotNullParameter(r5, "root");
        Context r0 = c();
        if (r0 == null) goto L8;
        View r1 = this.m.a(r0, r5, this.a);
        if ((r1 instanceof ViewGroup) == false) goto L8;
        ViewGroup r2 = (ViewGroup) r1;
    L9:
        if (r2 == null) goto L12;
        r2.setLayoutParams(x9.c.a(r5, r4));
    L12:
        return r2;
    L8:
        r2 = null;
        goto L9
    }

    public final i9 a(i9 r6, ViewGroup r7) {
        r8 r0 = this.c.f;
        if (r6 != null) goto L11;
        Context r1 = c();
        if (r1 == null) goto L10;
        if (r0 == null) goto L10;
        View r2 = this.m.a(r1, r0, this.a);
        if ((r2 instanceof i9) == false) goto L10;
        i9 r3 = (i9) r2;
    L12:
        if (r3 == null) goto L25;
        if (r6 == null) goto L25;
        ViewParent r8 = r3.getParent();
        if ((r8 instanceof ViewGroup) == false) goto L17;
        ((ViewGroup) r8).removeView(r3);
    L17:
        x9 r9 = this.m;
        r9.getClass();
        Intrinsics.checkNotNullParameter(r3, "viewGroup");
        int r4 = r3.getChildCount() - 1;
        if (r4 < 0) goto L23;
    L19:
        int r5 = r4 - 1;
        View r10 = r3.getChildAt(r4);
        r3.removeViewAt(r4);
        Intrinsics.checkNotNullExpressionValue(r10, "child");
        r9.a(r10);
        if (r5 < 0) goto L23;
        r4 = r5;
    L23:
        if (r0 == null) goto L25;
        x9.c.a(r3, r0.d);
    L25:
        if (r0 == null) goto L28;
        x9 r11 = this.m;
        int r12 = r0.d.a.x;
        r11.getClass();
        x9.h = r12;
    L28:
        if (r3 == null) goto L31;
        if (r0 == null) goto L31;
        r3.setLayoutParams(x9.c.a(r0, r7));
    L31:
        return r3;
    L10:
        r3 = null;
        goto L12
    L11:
        r3 = r6;
        goto L12
    }

    @Nullable
    public final i9 a(@Nullable i9 r2, @NotNull final ViewGroup r3, @Nullable ub r4) {
        Intrinsics.checkNotNullParameter(r3, "parent");
        this.o = r4;
        final i9 r5 = a(r2, r3);
        this.h.post(new rf(this, r5, r3));
        return r5;
    }

    public final void a(View r9, o8 r10) {
        t0 r0 = this.l;
        r0.getClass();
        Intrinsics.checkNotNullParameter(r9, "view");
        Intrinsics.checkNotNullParameter(r10, "nativeAsset");
        ArrayList r1 = new ArrayList();
        boolean r2 = true;
        x9.a r4 = x9.c;     // Catch: Exception -> L28
        float r5 = r4.a(r10.d.c.x);     // Catch: Exception -> L28
        float r6 = r4.a(r10.d.d.x);     // Catch: Exception -> L28
        if (r5 != r6) goto L6;
        boolean r7 = true;
    L7:
        if (r7 == true) goto L9;
        r1.add(r0.a(r0.a(r9, r5, r6), r10));     // Catch: Exception -> L28
    L9:
        float r8 = r4.a(r10.d.c.y);     // Catch: Exception -> L28
        float r11 = r4.a(r10.d.d.y);     // Catch: Exception -> L28
        if (r8 != r11) goto L12;
        boolean r12 = true;
    L13:
        if (r12 == true) goto L15;
        r1.add(r0.a(r0.b(r9, r8, r11), r10));     // Catch: Exception -> L28
    L15:
        float r13 = r4.a(r10.d.a.x);     // Catch: Exception -> L28
        float r14 = r4.a(r10.d.b.x);     // Catch: Exception -> L28
        if (r13 != r14) goto L18;
        boolean r15 = true;
    L19:
        if (r15 == true) goto L21;
        r1.add(r0.a(r0.a(r9, "scaleX", r13, r14), r10));     // Catch: Exception -> L28
    L21:
        float r16 = r4.a(r10.d.a.y);     // Catch: Exception -> L28
        float r17 = r4.a(r10.d.b.y);     // Catch: Exception -> L28
        if (r16 != r17) goto L24;
        boolean r18 = true;
    L25:
        if (r18 == true) goto L30;
        r1.add(r0.a(r0.a(r9, "scaleY", r16, r17), r10));     // Catch: Exception -> L28
    L30:
        if (r1.isEmpty() == false) goto L32;
        r1 = null;
    L32:
        Intrinsics.checkNotNullParameter("creativeView", "eventType");
        Iterator<T> r19 = r10.s.iterator();
    L34:
        if (r19.hasNext() == false) goto L38;
        if (Intrinsics.c("creativeView", ((p9) r19.next()).c) == false) goto L34;
    L39:
        if (r1 != null) goto L41;
        if (r2 == true) goto L41;
        return;
    L41:
        r9.addOnAttachStateChangeListener(new d(this, r1, r10));
        return;
    L38:
        r2 = false;
        goto L39
    L24:
        r18 = false;
        goto L25
    L18:
        r15 = false;
        goto L19
    L12:
        r12 = false;
        goto L13
    L6:
        r7 = false;
    L28:
        Intrinsics.checkNotNullExpressionValue(r0.a, "TAG");
        goto L30
    }

    public final void a(final o8 r2, View r3) {
        if (r2.g == false) goto L6;
        r3.setOnClickListener(new qf(this, r2));
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v11 */
    public final ViewGroup b(ViewGroup r24, r8 r25) {
        a9 r7 = this;
        r8 r9 = r25;
        r7.a(r9, r24);
        Intrinsics.checkNotNullParameter(r9, "this$0");
        ?? r10 = 0;
        int r0 = 0;
    L4:
        if (r0 >= r9.B) goto L6;
        boolean r1 = true;
    L7:
        if (r1 == false) goto L219;
        int r11 = r0 + 1;     // Catch: IndexOutOfBoundsException -> L215
        o8 r12 = r9.A.get(r0);     // Catch: IndexOutOfBoundsException -> L215
        Intrinsics.checkNotNullExpressionValue(r12, "try {\n            mChild…tion(e.message)\n        }");
        View r2 = null;
        if (Intrinsics.c("CONTAINER", r12.c) == false) goto L41;
        if (kotlin.text.h.z(r12.b, "card_scrollable", true) == false) goto L33;
        Context r3 = c();
        if (r3 != null) goto L16;
        View r13 = null;
    L18:
        if ((r13 instanceof j9) == false) goto L213;
        j9 r14 = (j9) r13;
        byte r4 = r14.getType();
        u8 r5 = r7.c;
        Intrinsics.checkNotNullParameter(r5, "dataModel");
        Intrinsics.checkNotNullParameter(r7, "inflater");
        if (r4 != 0) goto L23;
        k9 r6 = new v8(r5, r7);
    L22:
        k9 r8 = r6;
    L29:
        r7.j = r8;
        if (r8 == null) goto L213;
        r14.a((r8) r12, r8, r7.k, a(), this);
        r14.setLayoutParams(x9.c.a(r12, r24));
        r7.a(r13, r12);
        r24.addView(r13);
        goto L213
    L23:
        if (r4 == 1) goto L228;
    L28:
        r8 = null;
        goto L29
    L228:
        r6 = new NativeRecyclerViewAdapter(r5, r7);     // Catch: NoClassDefFoundError -> L26
    L26:
        e = move-exception;
        p7.a((byte) 1, "InMobi", "Error rendering ad! RecyclerView not found. Please check if the recyclerview support library was included");
        w5.a.a(new g2(e));
    L213:
        a9 r15 = r7;
        int r16 = r11;
    L214:
        r9 = r25;
        r7 = r15;
        r0 = r16;
        r10 = 0;
        goto L4
    L16:
        r13 = r7.m.a(r3, r12, r7.a);
        goto L18
    L33:
        Context r17 = c();
        if (r17 == null) goto L38;
        r2 = r7.m.a(r17, r12, r7.a);
    L38:
        if ((r2 instanceof ViewGroup) == false) goto L213;
        ViewGroup r18 = r7.b((ViewGroup) r2, (r8) r12);
        r18.setLayoutParams(x9.c.a(r12, r24));
        r7.a(r18, r12);
        r24.addView(r18);
        goto L213
    L41:
        if (Intrinsics.c("WEBVIEW", r12.c) == false) goto L58;
        y9 r19 = (y9) r12;
        if (r19.z == false) goto L55;
        View r20 = r7.o;
        if (r20 == null) goto L55;
        ViewParent r21 = r20.getParent();
        if ((r21 instanceof ViewGroup) == false) goto L49;
        ViewGroup r22 = (ViewGroup) r21;
    L50:
        if (r22 == null) goto L53;
        r22.removeView(r20);
    L53:
        r7.o = null;
    L63:
        if (r20 != null) goto L68;
        Context r23 = c();
        if (r23 != null) goto L67;
        r20 = null;
        goto L68
    L67:
        r20 = r7.m.a(r23, r12, r7.a);
    L68:
        if (r20 == null) goto L213;
        final WeakReference r26 = new WeakReference(r20);
        if (r12.n == (-1)) goto L74;
        r20.setVisibility(4);
        Handler r27 = r7.h;
        Runnable r110 = new of(r26);
        int r28 = r12.n;
    L72:
        r27.postDelayed(r110, r28 * 1000);
    L76:
        r20.setLayoutParams(x9.c.a(r12, r24));
        r7.a(r20, r12);
        r24.addView(r20);
        if (Intrinsics.c("VIDEO", r12.c) == false) goto L137;
        t9 r29 = (t9) r12;
        v9 r111 = ((w9) r20).getVideoView();
        o8 r112 = r29.r;
        if ((r112 instanceof r8) == false) goto L81;
        r8 r113 = (r8) r112;
    L82:
        long r114 = System.currentTimeMillis();
        if (r113 == null) goto L90;
        long r30 = r113.y;
        if (0 != r30) goto L89;
        r30 = r114;
    L89:
        r113.y = r30;
    L90:
        r111.setClickable(r10);
        r111.setId(Integer.MAX_VALUE);
        Intrinsics.checkNotNullParameter(r29, "videoAsset");
        r111.f = r10;
        r111.g = r10;
        Object r31 = r29.e;
        if ((r31 instanceof ve) == false) goto L93;
        ve r32 = (ve) r31;
    L94:
        if (r32 == null) goto L98;
        String r33 = r32.a();
        if (r33 == null) goto L98;
    L99:
        Uri r34 = Uri.parse(r33);
        r111.a = r34;
        Object r35 = r29.t.get("placementType");
        if (r35 == null) goto L136;
        if (1 != ((Byte) r35).byteValue()) goto L104;
        g9 r36 = new g9();
    L105:
        r111.d = r36;
        int r115 = r111.e;
        if (r115 == 0) goto L108;
        r36.setAudioSessionId(r115);
    L224:
        g9 r37 = r111.d;     // Catch: IOException -> L114
        if (r37 == null) goto L113;
        r37.setDataSource(r111.getContext().getApplicationContext(), r34, r111.b);     // Catch: IOException -> L114
    L113:
        r111.setTag(r29);
        r111.n = new v9.d(r111);
        r111.setSurfaceTextureListener(r111.C);
        r111.setFocusable(true);
        r111.setFocusableInTouchMode(true);
        r111.requestFocus();
    L121:
        o8 r38 = r29.w;
        if ((r38 instanceof t9) == false) goto L124;
        r29.a((t9) r38);
    L124:
        r15 = this;
        r111.setQuartileCompletedListener(new b9(r15, r29));
        r111.setPlaybackEventListener(new c9(r15, r29));
        r111.setMediaErrorListener(new d9(r15, r29));
        i8 r39 = r15.b;
        if (r39.s == false) goto L127;
    L138:
        r15.a(r12, r20);
        if (Intrinsics.c("TIMER", r12.c) == false) goto L146;
        r20.setTag("timerView");
        if ((r12 instanceof n9) == false) goto L146;
        if ((r20 instanceof o9) == false) goto L146;
        ((o9) r20).setTimerEventsListener(new e9(r15, (n9) r12));
    L146:
        if (Intrinsics.c("VIDEO", r12.c) == true) goto L148;
    L187:
        r16 = r11;
    L189:
        if (Intrinsics.c("WEBVIEW", r12.c) == false) goto L214;
        if ((r20 instanceof ub) == false) goto L214;
        ub r40 = (ub) r20;
        boolean r41 = r12 instanceof y9;
        if (r41 == false) goto L195;
        r40.setScrollable(((y9) r12).x);
    L195:
        r40.setReferenceContainer(r15.b.u);
        i8 r42 = r15.b;
        wb r43 = r42.K;
        if (r43 != null) goto L198;
        r43 = new j8(r42);
        r42.K = r43;
    L198:
        r40.setRenderViewEventListener(r43);
        r40.setPlacementId(r15.b.e);
        r40.setAllowAutoRedirection(r15.b.f);
        r40.setCreativeId(r15.b.getCreativeId());
        r40.setImpressionId(r15.b.getImpressionId());
        if (r41 == false) goto L214;
        if (((y9) r12).z == false) goto L214;
        i8 r44 = r15.b;
        l5 r45 = r44.j;
        if (r45 == null) goto L207;
        String r46 = r44.l;
        Intrinsics.checkNotNullExpressionValue(r46, "TAG");
        r45.a(r46, "setHTMLTrackedView");
    L207:
        if (r44.f847J != 0) goto L214;
        if (r44.H != null) goto L214;
        if (r44.G != null) goto L214;
        r44.H = r40;
        goto L214
    L148:
        if ((r20 instanceof w9) == false) goto L150;
        w9 r47 = (w9) r20;
    L151:
        if (r47 == null) goto L187;
        Object r48 = r47.getVideoView().getTag();
        if ((r48 instanceof t9) == false) goto L156;
        t9 r49 = (t9) r48;
    L157:
        if (r49 == null) goto L187;
        ve r50 = r49.b();     // Catch: Exception -> L182
        if (r50 != null) goto L161;
        String r51 = null;
    L162:
        MediaMetadataRetriever r52 = new MediaMetadataRetriever();     // Catch: Exception -> L182
        r52.setDataSource(r51);     // Catch: Exception -> L182
        String r53 = r52.extractMetadata(18);     // Catch: Exception -> L182
        String r116 = r52.extractMetadata(19);     // Catch: Exception -> L182
        if (r53 != null) goto L165;
        int r54 = 0;
    L166:
        if (r116 != null) goto L168;
        int r117 = 0;
    L169:
        r52.release();     // Catch: Exception -> L182
        Point r55 = r49.d.a;     // Catch: Exception -> L182
        x9.a r56 = x9.c;     // Catch: Exception -> L182
        r16 = r11;
        w9 r118 = r47;
        double r57 = r54;
        double r119 = r117;
        if ((r56.a(r55.x) / ((double) r56.a(r55.y))) > (r57 / r119)) goto L232;
        double r120 = r56.a(r55.x);     // Catch: Exception -> L178
        double r121 = r119 * ((((double) r56.a(r55.x)) * 1.0d) / r57);     // Catch: Exception -> L178
        double r58 = r120;
    L176:
        RelativeLayout.LayoutParams r59 = new RelativeLayout.LayoutParams((int) r58, (int) r121);     // Catch: Exception -> L178
        w9 r60 = r118;
    L186:
        r59.addRule(13);
        r60.getVideoView().setLayoutParams(r59);
        goto L189
    L232:
        r58 = r57 * ((((double) r56.a(r55.y)) * 1.0d) / r119);     // Catch: Exception -> L178
        r121 = r56.a(r55.y);     // Catch: Exception -> L178
    L178:
        e = e;
        r60 = r118;
    L185:
        Intrinsics.checkNotNullExpressionValue(r60.a, "TAG");
        RelativeLayout.LayoutParams r61 = new RelativeLayout.LayoutParams(-1, -1);
        w5.a.a(new g2(e));
        r59 = r61;
    L180:
        e = e;
    L184:
        r60 = r47;
        goto L185
    L168:
        r117 = Integer.parseInt(r116);     // Catch: Exception -> L182
        goto L169
    L165:
        r54 = Integer.parseInt(r53);     // Catch: Exception -> L182
        goto L166
    L161:
        r51 = r50.a();     // Catch: Exception -> L182
    L182:
        e = e;
        r16 = r11;
        goto L184
    L156:
        r49 = null;
        goto L157
    L150:
        r47 = null;
        goto L151
    L127:
        if ((r39 instanceof s9) == false) goto L138;
        ((s9) r39).b(r29, r111);     // Catch: Exception -> L130
    L130:
        e = move-exception;
        l5 r62 = r15.f;
        if (r62 == null) goto L138;
        String r63 = r15.g;
        Intrinsics.checkNotNullExpressionValue(r63, "TAG");
        r62.b(r63, Intrinsics.o("SDK encountered unexpected error in handling the onVideoViewCreated event; ", e.getMessage()));
    L114:
        g9 r64 = r111.d;
        if (r64 == null) goto L118;
        r64.a = -1;
    L118:
        if (r64 == null) goto L121;
        r64.b = -1;
        goto L121
    L108:
        r111.e = r36.getAudioSessionId();
        goto L224
    L104:
        r36 = g9.d.a();
        goto L105
    L136:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Byte");
    L98:
        r33 = "";
        goto L99
    L93:
        r32 = null;
        goto L94
    L81:
        r113 = null;
        goto L82
    L137:
        r15 = r7;
        goto L138
    L74:
        if (r12.o == (-1)) goto L76;
        r27 = r7.h;
        r110 = new pf(r26);
        r28 = r12.o;
        goto L72
    L49:
        r22 = null;
    L55:
        if (Intrinsics.c(GrsBaseInfo.CountryCodeSource.UNKNOWN, r19.y) == true) goto L213;
    L62:
        r20 = null;
        goto L63
    L58:
        if (Intrinsics.c("IMAGE", r12.c) == false) goto L62;
        if (r12.e != null) goto L62;
    L215:
        e = move-exception;
        throw new NoSuchElementException(e.getMessage());
    L219:
        return r24;
    L6:
        r1 = false;
        goto L7
    }

    public final void b() {
        this.n = true;
        this.i.clear();
        this.p = null;
        k9 r1 = this.j;
        if (r1 == null) goto L6;
        r1.destroy();
    L6:
        this.j = null;
    }

    @Nullable
    public final Context c() {
        return this.i.get();
    }

    @NotNull
    public final x9 d() {
        return this.m;
    }

    @Override // com.inmobi.media.j9.a
    public int onPageSelected(int r3) {
        this.k = r3;
        r8 r0 = this.c.c(r3);
        if (r0 == null) goto L7;
        this.d.a(r3, r0);
    L7:
        return a();
    }
}
