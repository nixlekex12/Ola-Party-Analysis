package com.inmobi.media;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import androidx.annotation.UiThread;
import com.google.android.gms.location.LocationRequest;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.ads.rendering.InMobiAdActivity;
import com.inmobi.commons.core.configs.AdConfig;
import java.lang.ref.WeakReference;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class i8 implements com.inmobi.media.i, Application.ActivityLifecycleCallbacks {
    public int A;

    @Nullable
    public i8 B;
    public boolean C;

    @Nullable
    public o8 D;

    @Nullable
    public String E;

    @Nullable
    public Intent F;

    @Nullable
    public ub G;

    @Nullable
    public ub H;

    @Nullable
    public i8 I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public byte f847J;

    @Nullable
    public wb K;

    @NotNull
    public final m L;

    @NotNull
    public final g M;

    @NotNull
    public final z1 N;

    @NotNull
    public final h O;

    @NotNull
    public final c P;

    @Nullable
    public Map<String, p0> Q;

    @Nullable
    public String R;

    @NotNull
    public final df S;
    public final byte a;

    @NotNull
    public u8 b;

    @NotNull
    public final String c;

    @Nullable
    public Set<yd> d;
    public final long e;
    public final boolean f;

    @NotNull
    public final String g;

    @Nullable
    public final c3 h;

    @Nullable
    public final c7 i;

    @Nullable
    public final l5 j;

    @NotNull
    public final qb k;
    public final String l;

    @NotNull
    public final HashSet<Integer> m;

    @NotNull
    public final List<o8> n;

    @Nullable
    public ye o;

    @Nullable
    public a9 p;
    public boolean q;

    @NotNull
    public final AdConfig r;
    public boolean s;
    public boolean t;

    @NotNull
    public i8 u;

    @Nullable
    public b v;

    @NotNull
    public WeakReference<Context> w;
    public int x;

    @Nullable
    public WeakReference<Activity> y;
    public boolean z;

    public final class a extends Thread {

        @NotNull
        public final WeakReference<i8> a;
        public final /* synthetic */ i8 b;

        public a(i8 r2, @NotNull i8 r3) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            Intrinsics.checkNotNullParameter(r3, "originalContainer");
            this.b = r2;
            super("\u200bcom.inmobi.media.i8$a");
            this.a = new WeakReference(r3);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Activity r3 = this.b.g();
            if (r3 != null) goto L6;
            Intrinsics.checkNotNullExpressionValue(this.b.l, "TAG");
            return;
        L6:
            i8 r0 = this.a.get();
            if (r0 != null) goto L9;
            return;
        L9:
            if (r0.s == true) goto L69;
            u8 r7 = r0.b;     // Catch: Exception -> L52
            if ((r7 instanceof u8) == true) goto L14;
        L48:
            Intrinsics.checkNotNullExpressionValue(this.b.l, "TAG");     // Catch: Exception -> L50
            return;
        L14:
            if (r2.b(r7.g) == true) goto L48;
            Intrinsics.checkNotNullExpressionValue(this.b.l, "TAG");     // Catch: Exception -> L52
            JSONObject r6 = r7.b(0);     // Catch: Exception -> L52
            if (r6 != null) goto L20;
            return;
        L20:
            if (this.b.a != 0) goto L22;
            boolean r8 = true;
        L23:
            i8 r2 = this.b;     // Catch: Exception -> L52
            u8 r12 = new u8(r2.a, r6, r7, r8, r2.r, null, r2.j);     // Catch: Exception -> L52
            if (r12.d() == false) goto L44;
            String r9 = this.b.getImpressionId();     // Catch: Exception -> L52
            i8 r4 = this.b;     // Catch: Exception -> L52
            AdConfig r10 = r4.r;     // Catch: Exception -> L52
            long r11 = r4.e;     // Catch: Exception -> L52
            boolean r13 = r4.f;     // Catch: Exception -> L52
            String r14 = r4.getCreativeId();     // Catch: Exception -> L52
            i8 r5 = this.b;     // Catch: Exception -> L52
            c7 r15 = r5.i;     // Catch: Exception -> L52
            l5 r16 = r5.j;     // Catch: Exception -> L52
            Intrinsics.checkNotNullParameter(r3, "context");     // Catch: Exception -> L52
            Intrinsics.checkNotNullParameter(r12, "dataModel");     // Catch: Exception -> L52
            Intrinsics.checkNotNullParameter(r9, "adImpressionId");     // Catch: Exception -> L52
            Intrinsics.checkNotNullParameter(r10, "adConfig");     // Catch: Exception -> L52
            Intrinsics.checkNotNullParameter(r14, "creativeId");     // Catch: Exception -> L52
            Map<String, ArrayList<o8>> r17 = r12.j;     // Catch: Exception -> L52
            if (r17 != null) goto L28;
            Set<String> r18 = null;
        L63:
            if (new ArrayList(r18).contains("VIDEO") == false) goto L34;
            i8 r19 = new s9(r3, (byte) 0, r12, r9, null, r10, r11, r13, r14, null, r15, r16);     // Catch: Exception -> L42
        L35:
            i8 r20 = r19;
            r20.G = r0.G;     // Catch: Exception -> L42
            r20.u = r0;     // Catch: Exception -> L42
            i8 r21 = this.b;     // Catch: Exception -> L42
            l5 r22 = r21.j;     // Catch: Exception -> L42
            if (r22 == null) goto L41;
            String r23 = r21.l;     // Catch: Exception -> L42
            Intrinsics.checkNotNullExpressionValue(r23, "TAG");     // Catch: Exception -> L50
            r22.c(r23, "End-card container built successfully ...");     // Catch: Exception -> L50
        L41:
            r0.I = r20;     // Catch: Exception -> L50
            return;
        L34:
            r19 = new i8(r3, (byte) 0, r12, r9, null, r10, r11, r13, r14, null, r15, r16);     // Catch: Exception -> L42
        L42:
            e = e;
        L54:
            i8 r24 = this.b;
            l5 r25 = r24.j;
            if (r25 == null) goto L58;
            String r26 = r24.l;
            Intrinsics.checkNotNullExpressionValue(r26, "TAG");
            r25.a(r26, "Encountered unexpected error in EndCardBuilder: ", e);
        L58:
            w5.a.a(new g2(e));
            return;
        L28:
            r18 = r17.keySet();     // Catch: Exception -> L52
            goto L63
        L44:
            i8 r1 = this.b;     // Catch: Exception -> L50
            l5 r27 = r1.j;     // Catch: Exception -> L50
            if (r27 == null) goto L67;
            String r28 = r1.l;     // Catch: Exception -> L50
            Intrinsics.checkNotNullExpressionValue(r28, "TAG");     // Catch: Exception -> L50
            r27.b(r28, "Invalid data model for end-card container! End card will not be shown ...");     // Catch: Exception -> L50
            return;
        L67:
            return;
        L22:
            r8 = false;
        L50:
            e = e;
        L52:
            e = e;
            goto L54
        }
    }

    public interface b {
        void a();

        void a(@NotNull od r1);

        void a(@NotNull String r1);

        void a(@NotNull Map<String, String> r1);

        void a(boolean r1);

        void b();

        void c();

        void d();

        void e();

        void f();

        void g();

        void h();

        void i();
    }

    public static final class c implements f2 {
        public final /* synthetic */ i8 a;

        public c(i8 r1) {
            this.a = r1;
        }

        @Override // com.inmobi.media.f2
        public void a() {
            b r0 = this.a.v;
            if (r0 == null) goto L6;
            r0.c();
        L6:
            l5 r1 = this.a.j;
            if (r1 == null) goto L11;
            r1.a();
            return;
        }

        @Override // com.inmobi.media.f2
        public void a(@NotNull String r6, @NotNull String r7) {
            Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.Notification.URL);
            Intrinsics.checkNotNullParameter(r7, "api");
            Context r8 = this.a.w.get();
            if (r8 != null) goto L6;
            return;
        L6:
            if (p2.a.a(r6) == false) goto L28;
            String r0 = null;
            InMobiAdActivity.l = null;
            i8 r1 = this.a;
            wb r2 = r1.K;
            if (r2 != null) goto L10;
            r2 = new j8(r1);
            r1.K = r2;
        L10:
            InMobiAdActivity.m = r2;
            Intent r3 = new Intent(r8, InMobiAdActivity.class);
            i8 r4 = this.a;
            r3.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_ACTIVITY_TYPE", 100);
            r3.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.IN_APP_BROWSER_URL", r6);
            r3.putExtra("placementId", r4.e);
            r3.putExtra("creativeId", r4.getCreativeId());
            r3.putExtra("impressionId", r4.getImpressionId());
            r3.putExtra("allowAutoRedirection", r4.f);
            c7 r9 = r4.i;
            if (r9 != null) goto L13;
            String r10 = null;
        L14:
            r3.putExtra("placementType", r10);
            r3.putExtra("adType", r4.R);
            r3.putExtra("markupType", "inmobiJson");
            c7 r11 = r4.i;
            if (r11 != null) goto L17;
            String r12 = null;
        L18:
            r3.putExtra("creativeType", r12);
            c7 r13 = r4.i;
            if (r13 == null) goto L22;
            r0 = r13.f;
        L22:
            r3.putExtra("metaDataBlob", r0);
            c7 r14 = r4.i;
            if (r14 != null) goto L25;
            boolean r15 = false;
        L26:
            r3.putExtra("isRewarded", r15);
            vc.a.a(r8, r3);
            return;
        L25:
            r15 = r14.g;
            goto L26
        L17:
            r12 = r11.e;
            goto L18
        L13:
            r10 = r9.b;
            goto L14
        }

        @Override // com.inmobi.media.f2
        public void b() {
            b r0 = this.a.v;
            if (r0 == null) goto L7;
            r0.h();
            return;
        }
    }

    public static final class d extends z1 {
        public final /* synthetic */ i8 a;

        public d(i8 r1) {
            this.a = r1;
        }

        @Override // com.inmobi.media.z1
        public void a(@NotNull k2 r2) {
            Intrinsics.checkNotNullParameter(r2, "click");
            od r3 = this.a.m();
            r3.b("nativeBeacon");
            b r0 = this.a.v;
            if (r0 == null) goto L7;
            r0.a(r3);
            return;
        }

        @Override // com.inmobi.media.z1
        public void a(@NotNull k2 r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, "click");
            Intrinsics.checkNotNullParameter(r3, "error");
            od r4 = this.a.m();
            r4.b("nativeBeacon");
            r4.a(r3);
        }
    }

    public static final class e extends m1<i8> {
        public final /* synthetic */ i8 d;
        public final /* synthetic */ i8 e;

        public e(i8 r1, i8 r2) {
            this.d = r1;
            this.e = r2;
            super(r1, (byte) 10);
        }

        @Override // com.inmobi.media.m1
        public void a() {
            i8 r0 = this.d;
            if (r0.B != null) goto L5;
            r0.s();
        L5:
            i8 r1 = this.d.B;
            if (r1 != null) goto L8;
            Integer r2 = null;
        L9:
            if (r2 != null) goto L11;
            return;
        L11:
            int r3 = r2.intValue();
            Intent r4 = new Intent(this.d.w.get(), InMobiAdActivity.class);
            r4.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_CONTAINER_INDEX", r3);
            r4.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_ACTIVITY_TYPE", LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY);
            r4.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_ACTIVITY_IS_FULL_SCREEN", true);
            r4.putExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_CONTAINER_TYPE", 201);
            Context r5 = this.d.w.get();
            i8 r6 = this.d;
            if (r6.C == false) goto L14;
            r6.F = r4;
            return;
        L14:
            if (r5 == null) goto L18;
            vc.a.a(r5, r4);
            return;
        L18:
            return;
        L8:
            r2 = Integer.valueOf(InMobiAdActivity.j.a(r1));
            goto L9
        }

        @Override // com.inmobi.media.m1
        public void c() {
            super.c();
            b r0 = this.e.v;
            if (r0 == null) goto L7;
            r0.d();
            return;
        }
    }

    public static final class f implements df {
        public final /* synthetic */ i8 a;

        public f(i8 r1) {
            this.a = r1;
        }

        @Override // com.inmobi.media.df
        public void a(@NotNull View r2, boolean r3) {
            Intrinsics.checkNotNullParameter(r2, "view");
            i8 r4 = this.a;
            if (r3 == false) goto L5;
            r4.x();
            return;
        L5:
            r4.r();
        }
    }

    public static final class g implements com.inmobi.media.i.a {
        public final /* synthetic */ i8 a;

        public g(i8 r1) {
            this.a = r1;
        }

        @Override // com.inmobi.media.i.a
        public void a() {
            Intrinsics.checkNotNullExpressionValue(this.a.l, "TAG");
            b r0 = this.a.v;
            if (r0 == null) goto L7;
            r0.d();
            return;
        }

        @Override // com.inmobi.media.i.a
        public void a(@Nullable Object r1) {
            if (this.a.g() != null) goto L5;
            return;
        L5:
            b r2 = this.a.v;
            if (r2 == null) goto L10;
            r2.h();
            return;
        }

        @Override // com.inmobi.media.i.a
        public void b(@Nullable Object r1) {
            b r2 = this.a.v;
            if (r2 == null) goto L6;
            r2.c();
        L6:
            l5 r3 = this.a.j;
            if (r3 == null) goto L11;
            r3.a();
            return;
        }
    }

    public static final class h extends m1<i8> {
        public final /* synthetic */ i8 d;

        public h(i8 r2) {
            this.d = r2;
            super(r2, (byte) 11);
        }

        @Override // com.inmobi.media.m1
        public void a() {
            i8 r0 = this.d;
            if (r0.a == 0) goto L5;
            return;
        L5:
            if (r0.b.d == true) goto L7;
            return;
        L7:
            if (r0.s == true) goto L12;
            Intrinsics.checkNotNullExpressionValue(r0.l, "TAG");
            this.d.s();
            return;
        }
    }

    public static final class i implements qb {
        public final /* synthetic */ i8 a;

        public i(i8 r1) {
            this.a = r1;
        }

        @Override // com.inmobi.media.qb
        public void a(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "triggerApi");
            HashMap r0 = new HashMap();
            r0.put("creativeId", this.a.getCreativeId());
            r0.put("trigger", r4);
            r0.put("impressionId", this.a.getImpressionId());
            r0.put("adType", "native");
            fd.a("BlockAutoRedirection", r0, null, 4);
        }

        @Override // com.inmobi.media.qb
        public boolean d() {
            return true;
        }

        @Override // com.inmobi.media.qb
        public long getViewTouchTimestamp() {
            return -1;
        }
    }

    public i8(@NotNull Context r2, byte r3, @NotNull u8 r4, @NotNull String r5, @Nullable Set<yd> r6, @NotNull AdConfig r7, long r8, boolean r10, @NotNull String r11, @Nullable c3 r12, @Nullable c7 r13, @Nullable l5 r14) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r4, "mNativeDataModel");
        Intrinsics.checkNotNullParameter(r5, "impressionId");
        Intrinsics.checkNotNullParameter(r7, "adConfig");
        Intrinsics.checkNotNullParameter(r11, "creativeId");
        this.a = r3;
        this.b = r4;
        this.c = r5;
        this.d = r6;
        this.e = r8;
        this.f = r10;
        this.g = r11;
        this.h = r12;
        this.i = r13;
        this.j = r14;
        this.k = new i(this);
        this.l = i8.class.getSimpleName();
        this.m = new HashSet();
        this.n = new ArrayList();
        this.r = r7;
        this.u = this;
        this.w = new WeakReference(null);
        this.x = -1;
        this.M = new g(this);
        this.N = new d(this);
        this.O = new h(this);
        this.P = new c(this);
        a(r2);
        r8 r9 = this.b.c();
        if (r9 == null) goto L6;
        r9.a(System.currentTimeMillis());
    L6:
        this.f847J = -1;
        this.L = m.a;
        new Handler(Looper.getMainLooper()).post(new yg(this));
        this.R = "native";
        this.S = new f(this);
    }

    public static final void a(i8 r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.L.a(r2.hashCode(), r2.O);
    }

    public static final void a(Map r2, String r3) {
        Intrinsics.checkNotNullParameter(r2, "$keyValueMap");
        Intrinsics.checkNotNullParameter(r3, "$eventType");
        r2.put("networkType", u3.q());
        fd.a(r3, r2, null, 4);
    }

    public static final void b(i8 r2) {
        Intrinsics.checkNotNullParameter(r2, "$it");
        r2.L.a(r2.hashCode(), r2.O);
    }

    public static final void d(i8 r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        i8 r0 = r3.B;
        if (r0 == null) goto L10;
        ye r1 = r0.getViewableAd();
        if (r1 == null) goto L11;
        r1.a(null, new RelativeLayout(r3.k()), false);
        return;
    L11:
        return;
    }

    public static final void e(i8 r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.z = true;
        r1.b(null);
    }

    public final byte a(String r8) {
        Locale r0 = Locale.US;
        Intrinsics.checkNotNullExpressionValue(r0, "US");
        if (r8 == null) goto L49;
        String r9 = r8.toLowerCase(r0);
        Intrinsics.checkNotNullExpressionValue(r9, "(this as java.lang.String).toLowerCase(locale)");
        int r1 = r9.length() - 1;
        int r3 = 0;
        boolean r4 = false;
    L5:
        if (r3 > r1) goto L20;
        if (r4 == true) goto L8;
        int r5 = r3;
    L10:
        if (Intrinsics.h(r9.charAt(r5), 32) > 0) goto L12;
        boolean r6 = true;
    L13:
        if (r4 == false) goto L14;
        if (r6 == false) goto L20;
        r1 = r1 - 1;
        goto L5
    L14:
        if (r6 == false) goto L15;
        r3 = r3 + 1;
        goto L5
    L15:
        r4 = true;
        goto L5
    L12:
        r6 = false;
        goto L13
    L8:
        r5 = r1;
    L20:
        String r10 = r9.subSequence(r3, r1 + 1).toString();
        switch(r10.hashCode()) {
            case -934641255: goto L43;
            case -934524953: goto L40;
            case 0: goto L38;
            case 3127582: goto L36;
            case 3443508: goto L32;
            case 3532159: goto L28;
            case 110066619: goto L24;
            default: goto L46;
        };
    L38:
        r10.equals("");
    L46:
        return 0;
    L24:
        if (r10.equals("fullscreen") == false) goto L46;
        return 4;
    L28:
        if (r10.equals("skip") == false) goto L46;
        return 2;
    L32:
        if (r10.equals("play") == false) goto L46;
        return 5;
    L36:
        if (r10.equals("exit") == false) goto L46;
        return 1;
    L40:
        if (r10.equals("replay") == false) goto L46;
    L45:
        return 3;
    L43:
        if (r10.equals("reload") == true) goto L45;
    L49:
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    public final o8 a(o8 r5, u8 r6, String r7) {
        if (p2.a.a(this.w.get(), r7) == false) goto L5;
    L30:
        return r5;
    L5:
        if (r7 != null) goto L7;
    L10:
        boolean r2 = true;
    L11:
        if (r2 == true) goto L30;
        Object[] r8 = new Regex("\\|").split(r7, 0).toArray(new String[0]);
        if (r8 == null) goto L29;
        String[] r9 = (String[]) r8;
        o8 r1 = r6.m(r9[0]);
        if (r1 != null) goto L20;
        return b(r6.h, r5);
    L20:
        if (Intrinsics.c(r1, r5) == false) goto L24;
        return null;
    L24:
        if (r9.length > 2) goto L26;
        r1.l = 1;
    L27:
        return r1;
    L26:
        r1.l = u8.v.a(r9[2]);
        goto L27
    L29:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    L7:
        if (r7.length() == 0) goto L10;
        r2 = false;
        goto L11
    }

    @Nullable
    public final o8 a(@Nullable u8 r7, @NotNull o8 r8) {
        Intrinsics.checkNotNullParameter(r8, "asset");
        if (r7 != null) goto L5;
        return null;
    L5:
        String r1 = r8.i;
        if (r1.length() != 0) goto L8;
        boolean r2 = true;
    L9:
        if (r2 == false) goto L12;
        r8.k = 0;
        return r8;
    L12:
        Object[] r3 = new Regex("\\|").split(r1, 0).toArray(new String[0]);
        if (r3 == null) goto L31;
        String[] r4 = (String[]) r3;
        if (r4.length != 1) goto L18;
        r8.k = a(r4[0]);
        return r8;
    L18:
        o8 r5 = r7.m(r4[0]);
        if (r5 != null) goto L23;
        return a(r7.h, r8);
    L23:
        if (Intrinsics.c(r5, r8) == false) goto L25;
        return null;
    L25:
        r5.k = a(r4[1]);
        l5 r9 = this.j;
        if (r9 == null) goto L29;
        String r10 = this.l;
        Intrinsics.checkNotNullExpressionValue(r10, "TAG");
        r9.c(r10, "Referenced asset (" + r5.b + ')');
    L29:
        return r5;
    L31:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    L8:
        r2 = false;
        goto L9
    }

    public final o9 a(View r3) {
        if (r3 != null) goto L5;
        View r4 = null;
    L7:
        if ((r4 instanceof o9) == true) goto L9;
        return null;
    L9:
        return (o9) r4;
    L5:
        r4 = r3.findViewWithTag("timerView");
        goto L7
    }

    @NotNull
    public final Map<String, String> a(@NotNull o8 r10) {
        Intrinsics.checkNotNullParameter(r10, "asset");
        HashMap r0 = new HashMap(4);
        if (this.s == false) goto L5;
        return r0;
    L5:
        this.b.getClass();
        Intrinsics.checkNotNullParameter(r10, "child");
        r8 r2 = null;
        if ((r10 instanceof r8) == false) goto L10;
        r8 r1 = (r8) r10;
        if (kotlin.text.h.z("card_scrollable", r1.b, true) == false) goto L10;
        r2 = r1;
        r0 = r0;
        i8 r3 = this;
    L23:
        long r4 = System.currentTimeMillis();
        long r5 = 0;
        if (r2 == null) goto L28;
        long r7 = r2.y;
        if (r7 == 0) goto L28;
        r4 = r7;
    L28:
        r8 r11 = r3.b.f;
        if (r11 == null) goto L32;
        r5 = r11.y;
    L32:
        r0.put("$LTS", String.valueOf(r5));
        r0.put("$STS", String.valueOf(r4));
        r0.put("$TS", String.valueOf(System.currentTimeMillis()));
        Object r12 = r3.b.u;
        if (r12 != null) goto L35;
        r12 = new HashMap();
    L35:
        r0.putAll(r12);
        return r0;
    L10:
        o8 r13 = r10.r;
        if ((r13 instanceof r8) == false) goto L37;
        r8 r14 = (r8) r13;
        r3 = this;
    L15:
        if (r14 == null) goto L23;
        if (kotlin.text.h.z("card_scrollable", r14.b, true) == true) goto L18;
        o8 r15 = r14.r;
        if ((r15 instanceof r8) == true) goto L21;
        r0 = r0;
        r3 = r3;
        r14 = null;
        goto L15
    L21:
        r14 = (r8) r15;
        goto L15
    L18:
        r2 = r14;
        goto L23
    L37:
        r3 = this;
        r14 = null;
        goto L15
    }

    @Override // com.inmobi.media.i
    public void a() {
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        String r2 = this.l;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.a(r2, "dismissCurrentViewContainer");
    L7:
        if (this.s == false) goto L49;
        return;
    L49:
        i8 r1 = c(this);     // Catch: Exception -> L42
        if (r1 != null) goto L12;
        return;
    L12:
        r1.y();     // Catch: Exception -> L42
        InMobiAdActivity.j.a(r1);     // Catch: Exception -> L42
        if ((r1 instanceof s9) == false) goto L25;
        View r3 = r1.getVideoContainerView();     // Catch: Exception -> L42
        if ((r3 instanceof w9) == false) goto L17;
        w9 r4 = (w9) r3;     // Catch: Exception -> L42
    L18:
        if (r4 == null) goto L25;
        v9 r5 = r4.getVideoView();     // Catch: Exception -> L42
        Object r6 = r5.getTag();     // Catch: Exception -> L42
        if ((r6 instanceof t9) == false) goto L25;
        HashMap<String, Object> r7 = ((t9) r6).t;     // Catch: Exception -> L42
        r7.put("seekPosition", Integer.valueOf(r5.getCurrentPosition()));     // Catch: Exception -> L42
        r7.put("lastMediaVolume", Integer.valueOf(r5.getVolume()));     // Catch: Exception -> L42
        o8 r8 = ((t9) r6).w;     // Catch: Exception -> L42
        if ((r8 instanceof t9) == false) goto L24;
        ((t9) r8).a((t9) r6);     // Catch: Exception -> L42
    L24:
        a((t9) r6);     // Catch: Exception -> L42
        goto L25
    L17:
        r4 = null;
    L25:
        WeakReference<Activity> r9 = r1.y;     // Catch: Exception -> L42
        if (r9 != null) goto L28;
        Activity r10 = null;
    L30:
        if ((r10 instanceof InMobiAdActivity) == false) goto L34;
        ((InMobiAdActivity) r10).e = true;     // Catch: Exception -> L42
        ((InMobiAdActivity) r10).finish();     // Catch: Exception -> L42
        int r11 = this.x;     // Catch: Exception -> L42
        if (r11 == (-1)) goto L34;
        ((InMobiAdActivity) r10).overridePendingTransition(0, r11);     // Catch: Exception -> L42
    L34:
        final i8 r12 = this.u;     // Catch: Exception -> L42
        if ((r12 instanceof i8) == true) goto L38;
        r12 = null;
    L38:
        if (r12 == null) goto L51;
        r12.B = null;     // Catch: Exception -> L42
        new Handler(Looper.getMainLooper()).post(new wg(r12));     // Catch: Exception -> L42
        return;
    L51:
        return;
    L28:
        r10 = r9.get();     // Catch: Exception -> L42
    L42:
        e = move-exception;
        l5 r13 = this.j;
        if (r13 == null) goto L47;
        String r14 = this.l;
        Intrinsics.checkNotNullExpressionValue(r14, "TAG");
        r13.b(r14, Intrinsics.o("Encountered unexpected error in handling exit action on video: ", e.getMessage()));
    L47:
        p7.a((byte) 2, "InMobi", "SDK encountered unexpected error in exiting video");
        w5.a.a(new g2(e));
    }

    @Override // com.inmobi.media.i
    public void a(byte r5, @Nullable Map<String, String> r6) {
        if (this.s == false) goto L6;
        return;
    L6:
        if (r5 != 0) goto L9;
    L10:
        boolean r1 = true;
    L12:
        if (r1 == false) goto L15;
        return;
    L15:
        if (r5 != 1) goto L26;
        r8 r7 = this.b.f;
        if (r7 == null) goto L38;
        l5 r0 = this.j;
        if (r0 == null) goto L23;
        String r3 = this.l;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r0.c(r3, "reportAdLoad");
    L23:
        l5 r2 = this.j;
        String r4 = "load";
    L24:
        r7.a(r4, r6, null, r2);
        return;
    L38:
        return;
    L26:
        if (r5 != 2) goto L36;
        r7 = this.b.f;
        if (r7 == null) goto L39;
        l5 r8 = this.j;
        if (r8 == null) goto L34;
        String r9 = this.l;
        Intrinsics.checkNotNullExpressionValue(r9, "TAG");
        r8.c(r9, "reportAdServed");
    L34:
        r2 = this.j;
        r4 = "client_fill";
        goto L24
    L39:
        return;
    L36:
        return;
    L9:
        if (r5 == 3) goto L10;
        r1 = false;
        goto L12
    }

    public final void a(int r3, r8 r4) {
        if (this.s == false) goto L5;
        return;
    L5:
        this.m.add(Integer.valueOf(r3));
        r4.y = System.currentTimeMillis();
        if (this.q == false) goto L8;
        c(r4, a(r4));
        return;
    L8:
        this.n.add(r4);
    }

    public final void a(@Nullable Context r2) {
        this.w = new WeakReference(r2);
        vc.a(r2, this);
    }

    public final void a(@Nullable View r11, @NotNull o8 r12) {
        Intrinsics.checkNotNullParameter(r12, "asset");
        if (this.s == false) goto L5;
        return;
    L5:
        t();
        o8 r0 = b(this.b, r12);
        if (r0 == null) goto L10;
        Map<String, String> r2 = a(r0);
        b(r0, r2);
        if (Intrinsics.c(r0, r12) == true) goto L15;
        b(r12, r2);
    L15:
        i8 r1 = c(this);
        if (r1 != null) goto L18;
        return;
    L18:
        String r3 = r12.p;
        if (r3 != null) goto L21;
        String r4 = null;
    L39:
        if (r2.a(r4) == false) goto L44;
        b r5 = r1.v;
        if (r5 == null) goto L44;
        r5.e();
    L44:
        o8 r6 = a(this.b, r12);
        if (r6 == null) goto L53;
        if (r11 != null) goto L48;
    L52:
        c(r6);
        return;
    L48:
        if (Intrinsics.c("VIDEO", r6.c) == false) goto L52;
        if (5 != r6.k) goto L52;
        r11.setVisibility(4);
        r12.v = 4;
        goto L52
    L53:
        l5 r13 = this.j;
        if (r13 == null) goto L69;
        String r14 = this.l;
        Intrinsics.checkNotNullExpressionValue(r14, "TAG");
        r13.b(r14, "Couldn't find an asset reference for this asset action! Ignoring the asset action ...");
        return;
    L69:
        return;
    L21:
        int r7 = r3.length() - 1;
        int r8 = 0;
        boolean r9 = false;
    L22:
        if (r8 > r7) goto L37;
        if (r9 == true) goto L25;
        int r10 = r8;
    L27:
        if (Intrinsics.h(r3.charAt(r10), 32) > 0) goto L29;
        boolean r15 = true;
    L30:
        if (r9 == false) goto L31;
        if (r15 == false) goto L37;
        r7 = r7 - 1;
        goto L22
    L31:
        if (r15 == false) goto L32;
        r8 = r8 + 1;
        goto L22
    L32:
        r9 = true;
        goto L22
    L29:
        r15 = false;
        goto L30
    L25:
        r10 = r7;
    L37:
        r4 = r3.subSequence(r8, r7 + 1).toString();
        goto L39
    L10:
        l5 r16 = this.j;
        if (r16 == null) goto L14;
        String r17 = this.l;
        Intrinsics.checkNotNullExpressionValue(r17, "TAG");
        r16.b(r17, "Couldn't find an asset reference for this asset click URL");
    L14:
        b(r12, a(r12));
        goto L15
    }

    public final void a(o8 r13, byte r14, String r15) {
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        String r2 = this.l;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.a(r2, "opennUrl");
    L7:
        if (1 == r14) goto L9;
        String r16 = r13.q;
        Intrinsics.checkNotNullParameter(r15, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r13, "asset");
        l5 r6 = this.j;
        if (r6 == null) goto L16;
        String r7 = this.l;
        Intrinsics.checkNotNullExpressionValue(r7, "TAG");
        r6.a(r7, "openUrlUsingExternalBrowser");
    L16:
        if (this.w.get() == null) goto L37;
        String r1 = p2.a.a(this.w.get(), r15, r16, this.k, "NATIVE");
        if (r1 == null) goto L31;
        i8 r8 = c(this);
        if (r8 == null) goto L38;
        b r9 = r8.v;
        if (this.C == true) goto L28;
        if (r9 == null) goto L28;
        r9.a();
    L28:
        a("landingsCompleteSuccess", kotlin.collections.j0.m(new Pair[]{kotlin.o.a("trigger", x6.h.a(r15, null))}));
        if (Intrinsics.c(r1, r16) == false) goto L35;
        r13.a("TRACKER_EVENT_TYPE_FALLBACK_URL", a(r13), null, this.j);
        return;
    L35:
        return;
    L38:
        return;
    L31:
        a("landingsCompleteFailed", kotlin.collections.j0.m(new Pair[]{kotlin.o.a("trigger", x6.h.a(r15, null)), kotlin.o.a("errorCode", 6)}));
        return;
    L37:
        return;
    L9:
        if (b(r15) == false) goto L33;
        a("landingsCompleteSuccess", kotlin.collections.j0.m(new Pair[]{kotlin.o.a("trigger", x6.h.a(r13.p, null))}));
        return;
    }

    public final void a(o8 r4, Map<String, String> r5) {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r1 = this.l;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, "reportAdClick");
    L6:
        r4.a("click", r5, null, this.j);
    }

    public final void a(@NotNull o8 r18, boolean r19) {
        Intrinsics.checkNotNullParameter(r18, "asset");
        u8 r2 = this.b;
        if (r2.r == true) goto L5;
        return;
    L5:
        if (this.s == false) goto L7;
        return;
    L7:
        o8 r3 = b(r2, r18);
        if (r3 == null) goto L90;
        Map<String, String> r4 = a(r3);
        r3.h = r18.h;
        String r6 = null;
        String r1 = x6.h.a(r3.p, null);
        a("clickStartCalled", kotlin.collections.j0.m(new Pair[]{kotlin.o.a("trigger", r1)}));
        if (Intrinsics.c("VIDEO", r3.c) == false) goto L12;
    L14:
        l5 r7 = this.j;
        if (r7 == null) goto L18;
        String r9 = this.l;
        Intrinsics.checkNotNullExpressionValue(r9, "TAG");
        r7.c(r9, "Asset interaction requested");
    L18:
        byte r8 = r3.h;
        ye r10 = this.o;
        if (r10 == null) goto L23;
        r10.a((byte) 4);
    L23:
        if (r8 != 0) goto L26;
        Map<String, Object> r5 = kotlin.collections.j0.m(new Pair[]{kotlin.o.a("trigger", r1), kotlin.o.a("errorCode", 10)});
    L25:
        a("landingsStartFailed", r5);
        return;
    L26:
        String r13 = r3.p;
        if (2 != r3.l) goto L58;
        ve r14 = ((t9) r3).b();
        if (r14 != null) goto L31;
        oe r15 = null;
    L32:
        if (r15 != null) goto L34;
        String r16 = null;
    L35:
        if (r16 == null) goto L56;
        int r11 = r16.length() - 1;
        int r17 = 0;
        boolean r110 = false;
    L38:
        if (r17 > r11) goto L54;
        if (r110 == true) goto L41;
        int r12 = r17;
    L43:
        if (Intrinsics.h(r16.charAt(r12), 32) > 0) goto L45;
        boolean r111 = true;
    L46:
        if (r110 == true) goto L50;
        if (r111 == false) goto L48;
        r17 = r17 + 1;
        goto L38
    L48:
        r110 = true;
        goto L38
    L50:
        if (r111 == false) goto L54;
        r11 = r11 - 1;
        goto L38
    L45:
        r111 = false;
        goto L46
    L41:
        r12 = r11;
    L54:
        r6 = r16.subSequence(r17, r11 + 1).toString();
    L56:
        if (r2.a(r6) == false) goto L58;
        r13 = r16;
        goto L58
    L34:
        r16 = r15.c;
        goto L35
    L31:
        r15 = r14.f();
    L58:
        p2 r20 = p2.a;
        if (r20.a(f(), r13) == true) goto L71;
        l5 r112 = this.j;
        if (r112 == null) goto L64;
        String r113 = this.l;
        Intrinsics.checkNotNullExpressionValue(r113, "TAG");
        r112.b(r113, "Invalid url:" + r13 + " will use fallback");
    L64:
        r13 = r3.q;
        if (r20.a(f(), r13) == true) goto L71;
        l5 r21 = this.j;
        if (r21 == null) goto L70;
        String r22 = this.l;
        Intrinsics.checkNotNullExpressionValue(r22, "TAG");
        r21.b(r22, Intrinsics.o("Invalid fallback url:", r13));
    L70:
        r5 = kotlin.collections.j0.m(new Pair[]{kotlin.o.a("trigger", r1), kotlin.o.a("errorCode", 3)});
    L71:
        ha r23 = ha.a;
        Intrinsics.e(r13);
        String r24 = r23.a(r13, r4);
        c3 r25 = this.h;
        if (r25 == null) goto L76;
        r25.c();
    L76:
        if (this.C == false) goto L89;
        if (r19 == true) goto L89;
        i8 r26 = c(this);
        if (r26 == null) goto L108;
        b r27 = r26.v;
        if (r27 == null) goto L88;
        if (1 == r8) goto L85;
    L87:
        r27.a();
        goto L88
    L85:
        if (r20.a(r24) == false) goto L87;
        r27.f();
    L88:
        this.D = r3;
        this.E = r24;
        return;
    L108:
        return;
    L89:
        a("landingsStartSuccess", kotlin.collections.j0.m(new Pair[]{kotlin.o.a("trigger", r1)}));
        a(r3, r8, r24);
        return;
    L12:
        if (r3.g == true) goto L14;
        return;
    L90:
        l5 r28 = this.j;
        if (r28 == null) goto L109;
        String r29 = this.l;
        Intrinsics.checkNotNullExpressionValue(r29, "TAG");
        r28.b(r29, "Couldn't find an asset reference for this asset click URL");
        return;
    }

    public final void a(t9 r8) {
        ve r0 = r8.b();
        if (r0 != null) goto L5;
        oe r1 = null;
    L6:
        boolean r3 = true;
        if (r1 != null) goto L10;
    L12:
        r3 = false;
    L13:
        if (r3 == false) goto L25;
        l5 r4 = this.j;
        if (r4 == null) goto L18;
        String r5 = this.l;
        Intrinsics.checkNotNullExpressionValue(r5, "TAG");
        r4.c(r5, "Invoking close end card trackers.");
    L18:
        Iterator r6 = ((ArrayList) r1.a("closeEndCard")).iterator();
    L20:
        if (r6.hasNext() == false) goto L22;
        r8.a((p9) r6.next(), a(r8), null, this.j);
        goto L20
    L22:
        r1.g = false;
        return;
    L25:
        return;
    L10:
        if (r1.g != true) goto L12;
    L5:
        r1 = r0.f();
        goto L6
    }

    public final void a(final String r5, final Map<String, Object> r6) {
        if (Intrinsics.c(r5, "clickStartCalled") == false) goto L8;
        c7 r0 = this.i;
        if (r0 == null) goto L8;
        r0.h = System.currentTimeMillis();
    L8:
        c7 r1 = this.i;
        if (r1 == null) goto L11;
        r6.put("plType", r1.b);
        r6.put("plId", Long.valueOf(this.i.a));
        r6.put("adType", this.i.c);
        r6.put("markupType", this.i.d);
        r6.put("creativeType", this.i.e);
        r6.put("metadataBlob", this.i.f);
        r6.put("isRewarded", Boolean.valueOf(this.i.g));
        r6.put("latency", Long.valueOf(System.currentTimeMillis() - this.i.h));
    L11:
        vc.a(new xg(r6, r5));
    }

    public final o8 b(u8 r4, o8 r5) {
        if (r4 != null) goto L5;
        return null;
    L5:
        String r0 = r5.p;
        String r1 = r5.q;
        o8 r2 = a(r5, r4, r0);
        if (r2 != null) goto L8;
        r2 = a(r5, r4, r1);
    L8:
        if (r2 == null) goto L13;
        l5 r6 = this.j;
        if (r6 == null) goto L13;
        String r7 = this.l;
        Intrinsics.checkNotNullExpressionValue(r7, "TAG");
        r6.c(r7, "Referenced asset (" + r2.b + ')');
    L13:
        return r2;
    }

    @Override // com.inmobi.media.i
    public void b() {
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        String r1 = this.l;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.a(r1, "destroyContainer");
    L7:
        if (this.s == false) goto L9;
        return;
    L9:
        this.s = true;
        c3 r2 = this.h;
        if (r2 == null) goto L13;
        r2.b();
    L13:
        this.x = -1;
        i8 r3 = this.B;
        if (r3 == null) goto L17;
        r3.a();
    L17:
        this.v = null;
        a9 r4 = i();
        if (r4 == null) goto L25;
        t0 r5 = r4.l;
        Iterator<t0.a> r6 = r5.b.iterator();
    L22:
        if (r6.hasNext() == false) goto L24;
        r6.next().a.cancel();
        goto L22
    L24:
        r5.b.clear();
        r4.b();
    L25:
        this.p = null;
        this.n.clear();
        ye r7 = this.o;
        if (r7 == null) goto L29;
        r7.e();
    L29:
        ye r8 = this.o;
        if (r8 == null) goto L33;
        r8.a();
    L33:
        Context r9 = this.w.get();
        if ((r9 instanceof Activity) == false) goto L36;
        ((Activity) r9).getApplication().unregisterActivityLifecycleCallbacks(this);
    L36:
        this.w.clear();
        WeakReference<Activity> r10 = this.y;
        if (r10 == null) goto L40;
        r10.clear();
    L40:
        this.G = null;
        i8 r11 = this.I;
        if (r11 == null) goto L44;
        r11.b();
    L44:
        this.I = null;
        this.L.a(hashCode());
    }

    public final void b(@Nullable View r4) {
        o9 r5 = a(r4);
        if (r5 == null) goto L16;
        ValueAnimator r0 = r5.n;
        boolean r1 = true;
        if (r0 != null) goto L9;
    L11:
        r1 = false;
    L12:
        if (r1 == false) goto L15;
        r5.m = r0.getCurrentPlayTime();
        r0.cancel();
        return;
    L15:
        return;
    L9:
        if (r0.isRunning() != true) goto L11;
    }

    @UiThread
    public final void b(@Nullable o8 r7) {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r2 = this.l;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.a(r2, "showEndCard");
    L6:
        i8 r1 = this.I;
        if (r1 != null) goto L9;
    L47:
        l5 r8 = this.j;
        if (r8 == null) goto L51;
        String r3 = this.l;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r8.b(r3, "End card container is null; end card will not be shown");
    L51:
        p7.a((byte) 2, "InMobi", "Failed to show end card");
        a();
        return;
    L9:
        if (h() == null) goto L47;
        View r4 = h();     // Catch: Exception -> L40
        oe r5 = null;
        if ((r4 instanceof ViewGroup) == false) goto L13;
        ViewGroup r6 = (ViewGroup) r4;     // Catch: Exception -> L40
    L14:
        if (r6 == null) goto L19;
        ye r9 = r1.getViewableAd();     // Catch: Exception -> L40
        if (r9 == null) goto L19;
        View r10 = r9.a(null, r6, false);     // Catch: Exception -> L40
    L20:
        if (r10 == null) goto L34;
        if (r6 == null) goto L24;
        r6.addView(r10);     // Catch: Exception -> L40
    L24:
        r10.setClickable(true);     // Catch: Exception -> L40
        r1.x();     // Catch: Exception -> L40
        if ((r7 instanceof t9) == false) goto L54;
        ve r11 = ((t9) r7).b();
        if (r11 == null) goto L31;
        r5 = r11.f();
    L31:
        if (r5 == null) goto L56;
        r5.g = true;
        return;
    L56:
        return;
    L54:
        return;
    L34:
        l5 r12 = this.j;     // Catch: Exception -> L40
        if (r12 == null) goto L38;
        String r13 = this.l;     // Catch: Exception -> L40
        Intrinsics.checkNotNullExpressionValue(r13, "TAG");     // Catch: Exception -> L40
        r12.b(r13, "Could not inflate the end card. Closing the ad");     // Catch: Exception -> L40
    L38:
        a();     // Catch: Exception -> L40
        return;
    L19:
        r10 = null;
        goto L20
    L13:
        r6 = null;
    L40:
        e = move-exception;
        l5 r14 = this.j;
        if (r14 == null) goto L45;
        String r15 = this.l;
        Intrinsics.checkNotNullExpressionValue(r15, "TAG");
        r14.a(r15, "Failed to show end card Exception", e);
    L45:
        a();
        w5.a.a(new g2(e));
    }

    public final void b(o8 r5, Map<String, String> r6) {
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        String r1 = this.l;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, "Click impression record requested");
    L7:
        if (2 == r5.l) goto L9;
    L30:
        a(r5, r6);
        return;
    L9:
        if ((r5 instanceof t9) == false) goto L11;
        t9 r2 = (t9) r5;
    L12:
        if (r2 != null) goto L14;
        ve r3 = null;
    L15:
        if (r3 != null) goto L17;
        oe r4 = null;
    L18:
        if (r4 != null) goto L20;
        String r7 = null;
    L21:
        if (r7 == null) goto L30;
        if (r5.p == null) goto L30;
        if ((!r4.f.isEmpty()) == false) goto L33;
        Iterator r8 = ((ArrayList) r4.a("click")).iterator();
    L28:
        if (r8.hasNext() == false) goto L34;
        r5.a((p9) r8.next(), r6, null, this.j);
        goto L28
    L34:
        return;
    L33:
        return;
    L20:
        r7 = r4.c;
        goto L21
    L17:
        r4 = r3.f();
        goto L18
    L14:
        r3 = r2.b();
        goto L15
    L11:
        r2 = null;
        goto L12
    }

    public final boolean b(String r12) {
        l5 r1 = this.j;
        if (r1 == null) goto L6;
        String r3 = this.l;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r1.a(r3, "openUrlInCCT");
    L6:
        Context r2 = this.w.get();
        if (r2 != null) goto L9;
        return false;
    L9:
        boolean r9 = true;
        if (g() != null) goto L15;
        b r4 = this.v;
        if (r4 == null) goto L15;
        r4.f();
    L15:
        String r5 = l3.a(r2);
        boolean r6 = this.r.isCCTEnabled();     // Catch: Exception -> L29
        if (r5 == null) goto L21;
        if (r6 == false) goto L21;
        new j2(r12, r2, this.P, this.k, "NATIVE").c();     // Catch: Exception -> L29
        return true;
    L21:
        l5 r7 = this.j;     // Catch: Exception -> L29
        if (r7 == null) goto L46;
        String r8 = this.l;     // Catch: Exception -> L29
        Intrinsics.checkNotNullExpressionValue(r8, "TAG");     // Catch: Exception -> L29
        r7.c(r8, "ChromeCustomTab fallback to Embedded");     // Catch: Exception -> L29
    L46:
        this.P.a(r12, "NATIVE");     // Catch: Exception -> L27
        return false;
    L27:
        e = move-exception;
        e = e;
        r9 = false;
    L43:
        p2.a.a(r2, r12, this.k, "NATIVE");     // Catch: URISyntaxException -> L32
    L37:
        l5 r13 = this.j;
        if (r13 == null) goto L42;
        String r0 = this.l;
        Intrinsics.checkNotNullExpressionValue(r0, "TAG");
        r13.a(r0, "Fallback to External while opening cct", e);
    L42:
        return r9;
    L32:
        e = move-exception;
        l5 r10 = this.j;
        if (r10 == null) goto L37;
        String r11 = this.l;
        Intrinsics.checkNotNullExpressionValue(r11, "TAG");
        r10.a(r11, "Exception occurred while opening External ", e);
    L29:
        e = e;
        goto L43
    }

    public final i8 c(i8 r3) {
        i8 r0 = null;
        if (r3 != null) goto L6;
        return null;
    L6:
        if (r3.g() == null) goto L8;
        return r3;
    L8:
        if (Intrinsics.c(r3, r3.u) == true) goto L16;
        i8 r4 = r3.u;
        if ((r4 instanceof i8) == false) goto L14;
        r0 = r4;
    L14:
        return c(r0);
    L16:
        return r3;
    }

    public void c(@Nullable View r5) {
        if (this.q == false) goto L5;
        return;
    L5:
        if (this.s == true) goto L37;
        this.q = true;
        c3 r6 = this.h;
        if (r6 == null) goto L11;
        r6.a();
    L11:
        l5 r7 = this.j;
        if (r7 == null) goto L15;
        String r0 = this.l;
        Intrinsics.checkNotNullExpressionValue(r0, "TAG");
        r7.c(r0, "A viewable impression is reported on ad view.");
    L15:
        r8 r8 = this.b.f;
        if (r8 == null) goto L19;
        r8.a("Impression", a(r8), this.N, this.j);
    L19:
        t();
        Iterator<T> r9 = this.n.iterator();
    L21:
        if (r9.hasNext() == false) goto L23;
        o8 r1 = (o8) r9.next();
        c(r1, a(r1));
        goto L21
    L23:
        this.n.clear();
        ye r10 = this.o;
        if (r10 == null) goto L27;
        r10.a((byte) 0);
    L27:
        i8 r11 = c(this);
        if (r11 == null) goto L38;
        b r12 = r11.v;
        if (r12 == null) goto L39;
        r12.i();
        return;
    L39:
        return;
    L38:
        return;
    }

    public void c(@NotNull o8 r14) {
        Intrinsics.checkNotNullParameter(r14, "asset");
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r2 = this.l;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r0.a(r2, "triggerAssetAction");
    L6:
        byte r1 = r14.k;
        boolean r3 = false;
        if (r1 != 0) goto L10;
    L11:
        boolean r4 = true;
    L13:
        if (r4 == false) goto L16;
        return;
    L16:
        if (r1 != 2) goto L25;
        this.z = true;
        if (this.G == null) goto L20;
        w();
    L20:
        b(h());
        b(r14);
        c3 r15 = this.h;
        if (r15 == null) goto L139;
        r15.e();
        return;
    L139:
        return;
    L25:
        if (r1 == 3) goto L127;
        if (r1 != 1) goto L111;
        ub r16 = this.G;     // Catch: Exception -> L104
        if (r16 == null) goto L102;
        l5 r5 = r16.j;     // Catch: Exception -> L104
        if (r5 == null) goto L101;
        String r6 = ub.P0;     // Catch: Exception -> L104
        Intrinsics.checkNotNullExpressionValue(r6, "TAG");     // Catch: Exception -> L104
        r5.c(r6, "closeToInterActive");     // Catch: Exception -> L104
    L101:
        r16.b("window.imraid.broadcastEvent('close');");     // Catch: Exception -> L104
    L102:
        a();     // Catch: Exception -> L104
        return;
    L104:
        e = move-exception;
        l5 r7 = this.j;
        if (r7 == null) goto L109;
        String r8 = this.l;
        Intrinsics.checkNotNullExpressionValue(r8, "TAG");
        r7.b(r8, Intrinsics.o("Encountered unexpected error in handling exit action on video: ", e.getMessage()));
    L109:
        p7.a((byte) 2, "InMobi", "SDK encountered unexpected error in exiting video");
        w5 r9 = w5.a;
        g2 r10 = new g2(e);
    L92:
        r9.a(r10);
        return;
    L111:
        if (r1 == 4) goto L128;
        this.z = true;
        if (this.G == null) goto L125;
        w();
    L125:
        b(h());
        b(r14);
        return;
    L128:
    L116:
        e = move-exception;
        l5 r11 = this.j;
        if (r11 == null) goto L121;
        String r12 = this.l;
        Intrinsics.checkNotNullExpressionValue(r12, "TAG");
        r11.b(r12, Intrinsics.o("Encountered unexpected error in handling fullscreen action ", e.getMessage()));
    L121:
        p7.a((byte) 2, "InMobi", "SDK encountered unexpected error in launching fullscreen ad");
        r9 = w5.a;
        r10 = new g2(e);
        goto L92
    L113:
        if (this.a != 0) goto L137;
        o();     // Catch: Exception -> L116
        return;
    L137:
        return;
    L127:
        ub r13 = this.G;     // Catch: Exception -> L86
        if (r13 == null) goto L30;
        r13.s();     // Catch: Exception -> L86
    L30:
        View r17 = h();     // Catch: Exception -> L86
        t9 r18 = null;
        if (r17 == null) goto L39;
        ViewParent r19 = r17.getParent();     // Catch: Exception -> L86
        if ((r19 instanceof ViewGroup) == false) goto L35;
        ViewGroup r20 = (ViewGroup) r19;     // Catch: Exception -> L86
    L36:
        if (r20 == null) goto L39;
        r20.removeView(r17);     // Catch: Exception -> L86
        goto L39
    L35:
        r20 = null;
    L39:
        i8 r21 = this.u;     // Catch: Exception -> L86
        if ((r21 instanceof i8) == false) goto L42;
        i8 r22 = r21;
    L43:
        if (r22 == null) goto L57;
        o9 r23 = a(r22.h());     // Catch: Exception -> L86
        if (r23 == null) goto L57;
        ValueAnimator r24 = r23.n;     // Catch: Exception -> L86
        if (r24 != null) goto L52;
    L54:
        if (r3 == false) goto L57;
        r24.setCurrentPlayTime(r23.f * ((long) 1000));     // Catch: Exception -> L86
        r23.l = 360 * 1.0f;     // Catch: Exception -> L86
        r23.invalidate();     // Catch: Exception -> L86
        goto L57
    L52:
        if (r24.isRunning() != true) goto L54;
        r3 = true;
    L57:
        if (Intrinsics.c("VIDEO", r14.c) == true) goto L64;
        l5 r25 = this.j;     // Catch: Exception -> L86
        if (r25 == null) goto L132;
        String r26 = this.l;     // Catch: Exception -> L86
        Intrinsics.checkNotNullExpressionValue(r26, "TAG");     // Catch: Exception -> L86
        r25.b(r26, Intrinsics.o("Action 3 not valid for asset of type: ", r14.c));     // Catch: Exception -> L86
        return;
    L132:
        return;
    L64:
        if ((r21 instanceof s9) == false) goto L134;
        View r110 = ((s9) r21).getVideoContainerView();     // Catch: Exception -> L86
        if ((r110 instanceof w9) == false) goto L68;
        w9 r111 = (w9) r110;     // Catch: Exception -> L86
    L69:
        if (r111 == null) goto L135;
        v9 r112 = r111.getVideoView();     // Catch: Exception -> L86
        Object r27 = r112.getTag();     // Catch: Exception -> L86
        if ((r27 instanceof t9) == false) goto L73;
        r18 = (t9) r27;     // Catch: Exception -> L86
    L73:
        if (r18 == null) goto L79;
        if (r18.a() == false) goto L77;
    L76:
        r112.n();     // Catch: Exception -> L86
    L81:
        if (r18 == null) goto L84;
        a(r18);     // Catch: Exception -> L86
    L84:
        r112.start();     // Catch: Exception -> L86
        return;
    L77:
        r112.g();     // Catch: Exception -> L86
        goto L81
    L79:
        if (1 != this.a) goto L77;
    L135:
        return;
    L68:
        r111 = null;
        goto L69
    L134:
        return;
    L42:
        r22 = null;
    L86:
        e = move-exception;
        l5 r28 = this.j;
        if (r28 == null) goto L91;
        String r29 = this.l;
        Intrinsics.checkNotNullExpressionValue(r29, "TAG");
        r28.b(r29, Intrinsics.o("Encountered unexpected error in handling replay action on video: ", e.getMessage()));
    L91:
        p7.a((byte) 2, "InMobi", "SDK encountered unexpected error in replaying video");
        r9 = w5.a;
        r10 = new g2(e);
        goto L92
    L10:
        if (r1 == 5) goto L11;
        r4 = false;
        goto L13
    }

    public final void c(o8 r4, Map<String, String> r5) {
        if (r4 != null) goto L9;
        l5 r6 = this.j;
        if (r6 == null) goto L15;
        String r7 = this.l;
        Intrinsics.checkNotNullExpressionValue(r7, "TAG");
        r6.b(r7, "Cannot report page view impression on null page container! Ignoring ...");
        return;
    L15:
        return;
    L9:
        l5 r1 = this.j;
        if (r1 == null) goto L13;
        String r2 = this.l;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r1.c(r2, "Page-view impression record request");
    L13:
        r4.a("page_view", r5, null, this.j);
    }

    @Override // com.inmobi.media.i
    public boolean c() {
        return this.s;
    }

    public final void d() {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r1 = this.l;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.a(r1, "fireLoadedAndServedBeacons");
    L6:
        r8 r2 = this.b.f;
        if (r2 == null) goto L11;
        Map<String, String> r3 = a(r2);
        a((byte) 1, r3);
        a((byte) 2, r3);
        return;
    }

    public final void d(@Nullable View r4) {
        o9 r5 = a(r4);
        if (r5 == null) goto L16;
        ValueAnimator r0 = r5.n;
        if (r0 != null) goto L9;
    L11:
        boolean r1 = false;
    L12:
        if (r1 == false) goto L15;
        r0.setCurrentPlayTime(r5.m);
        r0.start();
        return;
    L15:
        return;
    L9:
        if (r0.isRunning() == true) goto L11;
        r1 = true;
        goto L12
    }

    @Override // com.inmobi.media.i
    public void e() {
    }

    @Nullable
    public final Context f() {
        Activity r0 = g();
        if (r0 == null) goto L5;
        return r0;
    L5:
        return this.w.get();
    }

    @Nullable
    public final Activity g() {
        WeakReference<Activity> r0 = this.y;
        if (r0 != null) goto L6;
        return null;
    L6:
        return r0.get();
    }

    @Override // com.inmobi.media.i
    @NotNull
    public AdConfig getAdConfig() {
        return this.r;
    }

    @Override // com.inmobi.media.i
    @Nullable
    public String getAdType() {
        return this.R;
    }

    @Override // com.inmobi.media.i
    @NotNull
    public String getCreativeId() {
        return this.g;
    }

    @Override // com.inmobi.media.i
    @NotNull
    public Object getDataModel() {
        return this.b;
    }

    @Override // com.inmobi.media.i
    @Nullable
    public com.inmobi.media.i.a getFullScreenEventsListener() {
        return this.M;
    }

    @Override // com.inmobi.media.i
    @NotNull
    public String getImpressionId() {
        return this.c;
    }

    @Override // com.inmobi.media.i
    @NotNull
    public String getMarkupType() {
        return "inmobiJson";
    }

    @Override // com.inmobi.media.i
    public byte getPlacementType() {
        return this.a;
    }

    @Override // com.inmobi.media.i
    @Nullable
    public View getVideoContainerView() {
        return null;
    }

    @Override // com.inmobi.media.i
    @Nullable
    public ye getViewableAd() {
        Context r1 = k();
        if (this.o != null) goto L42;
        if (r1 == null) goto L42;
        d();
        this.o = new s5(r1, this, new af(this, this.G, this.j), this.j);
        Set<yd> r2 = this.d;
        if (r2 == null) goto L42;
        Iterator<T> r3 = r2.iterator();
    L10:
        if (r3.hasNext() == false) goto L42;
        yd r4 = (yd) r3.next();
        if (r4.a != 3) goto L10;
        l5 r5 = this.j;     // Catch: Exception -> L35
        if (r5 == null) goto L18;
        String r6 = this.l;     // Catch: Exception -> L35
        Intrinsics.checkNotNullExpressionValue(r6, "TAG");     // Catch: Exception -> L35
        r5.c(r6, "OMID tracker");     // Catch: Exception -> L35
    L18:
        Object r7 = r4.b.get("omidAdSession");     // Catch: Exception -> L35
        if ((r7 instanceof k0) == false) goto L21;
        k0 r8 = (k0) r7;     // Catch: Exception -> L35
    L22:
        ye r9 = this.o;     // Catch: Exception -> L35
        if (r8 == null) goto L30;
        if (r9 == null) goto L30;
        if (this.f847J != 0) goto L28;
        ye r10 = new qa(this, r9, r8, this.j);     // Catch: Exception -> L35
    L29:
        this.o = r10;     // Catch: Exception -> L35
        goto L10
    L28:
        r10 = new ra(this, r9, r8, this.j);     // Catch: Exception -> L35
    L30:
        l5 r11 = this.j;     // Catch: Exception -> L35
        if (r11 == null) goto L10;
        String r12 = this.l;     // Catch: Exception -> L35
        Intrinsics.checkNotNullExpressionValue(r12, "TAG");     // Catch: Exception -> L35
        r11.b(r12, "Did not find a OMID ad session; the OMID decorator will not be applied.");     // Catch: Exception -> L35
        goto L10
    L21:
        r8 = null;
    L35:
        e = move-exception;
        l5 r13 = this.j;
        if (r13 == null) goto L40;
        String r14 = this.l;
        Intrinsics.checkNotNullExpressionValue(r14, "TAG");
        r13.b(r14, Intrinsics.o("Exception occurred while creating the Display viewable ad : ", e.getMessage()));
    L40:
        w5.a.a(new g2(e));
    L42:
        return this.o;
    }

    @Nullable
    public final View h() {
        ye r0 = this.o;
        if (r0 != null) goto L6;
        return null;
    L6:
        return r0.b();
    }

    public final a9 i() {
        ye r0 = this.o;
        z8 r1 = null;
        if (r0 != null) goto L5;
        ye.a r2 = null;
    L7:
        if ((r2 instanceof z8) == false) goto L9;
        r1 = (z8) r2;
    L9:
        if (r1 == null) goto L12;
        this.p = r1.e;
    L12:
        return this.p;
    L5:
        r2 = r0.c();
        goto L7
    }

    @NotNull
    public df j() {
        return this.S;
    }

    @Nullable
    public final Context k() {
        if (1 == this.a) goto L9;
        if (n() == true) goto L9;
        return this.w.get();
    L9:
        return g();
    }

    public final int l() {
        return this.A;
    }

    @NotNull
    public od m() {
        Map<String, p0> r1 = this.Q;
        if (r1 != null) goto L5;
        p0 r2 = null;
    L7:
        return new od(r2, getCreativeId(), "inmobiJson");
    L5:
        r2 = r1.get("AdImpressionSuccessful");
        goto L7
    }

    public boolean n() {
        if (this.a == 0) goto L5;
    L7:
        return false;
    L5:
        if (g() == null) goto L7;
        return true;
    }

    public final void o() {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r1 = this.l;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.a(r1, "launchFullscreen");
    L6:
        i8 r2 = c(this);
        if (r2 != null) goto L9;
        return;
    L9:
        b r3 = r2.v;
        if (r3 == null) goto L13;
        r3.f();
    L13:
        this.L.a(hashCode(), new e(this, r2));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@NotNull Activity r1, @Nullable Bundle r2) {
        Intrinsics.checkNotNullParameter(r1, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(@NotNull Activity r4) {
        Intrinsics.checkNotNullParameter(r4, "activity");
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r1 = this.l;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.a(r1, "onActivityDestroyed");
    L6:
        ye r2 = this.o;
        if (r2 == null) goto L10;
        r2.a(r4, (byte) 2);
    L10:
        c3 r5 = this.h;
        if (r5 == null) goto L14;
        r5.b();
    L14:
        Context r6 = this.w.get();
        if ((r6 instanceof Activity) == false) goto L18;
        ((Activity) r6).getApplication().unregisterActivityLifecycleCallbacks(this);
        return;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(@NotNull Activity r2) {
        Intrinsics.checkNotNullParameter(r2, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(@NotNull Activity r2) {
        Intrinsics.checkNotNullParameter(r2, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(@NotNull Activity r2, @NotNull Bundle r3) {
        Intrinsics.checkNotNullParameter(r2, "activity");
        Intrinsics.checkNotNullParameter(r3, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(@NotNull Activity r2) {
        Intrinsics.checkNotNullParameter(r2, "activity");
        if (Intrinsics.c(f(), r2) == false) goto L6;
        q();
        return;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(@NotNull Activity r2) {
        Intrinsics.checkNotNullParameter(r2, "activity");
        if (Intrinsics.c(f(), r2) == false) goto L6;
        p();
        return;
    }

    public void p() {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r1 = this.l;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.a(r1, "onPause");
    L6:
        this.t = true;
        b(h());
        r();
        Context r2 = f();
        if (r2 == null) goto L14;
        ye r3 = this.o;
        if (r3 == null) goto L15;
        r3.a(r2, (byte) 1);
        return;
    L15:
        return;
    }

    public final void q() {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r1 = this.l;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.a(r1, "onResume");
    L6:
        this.t = false;
        d(h());
        x();
        Context r2 = f();
        if (r2 == null) goto L14;
        ye r3 = this.o;
        if (r3 == null) goto L15;
        r3.a(r2, (byte) 0);
        return;
    L15:
        return;
    }

    public final void r() {
        a9 r0 = i();
        if (r0 == null) goto L24;
        t0 r1 = r0.l;
        if (r1 != null) goto L9;
        return;
    L9:
        if (r1.c == false) goto L20;
        r1.c = false;
        Iterator<t0.a> r2 = r1.b.iterator();
    L12:
        if (r2.hasNext() == false) goto L26;
        t0.a r3 = r2.next();
        ValueAnimator r4 = (ValueAnimator) r3.a;
        r3.b = r4.getCurrentPlayTime();
        if (r4.getAnimatedFraction() != 1.0d) goto L16;
        boolean r5 = true;
    L17:
        if (r5 == false) goto L19;
        r3.c = true;
    L19:
        r4.cancel();
        goto L12
    L16:
        r5 = false;
        goto L17
    L26:
        return;
    L20:
        return;
    }

    public final void s() {
        l5 r1 = this.j;
        if (r1 == null) goto L6;
        String r2 = this.l;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r1.a(r2, "prepareFullscreenContainer");
    L6:
        u8 r3 = this.b;
        if ((r3 instanceof u8) == true) goto L9;
        return;
    L9:
        if (r2.b(r3.g) == true) goto L41;
        JSONObject r6 = r3.b(0);
        if (r6 != null) goto L15;
        return;
    L15:
        if (this.a != 0) goto L17;
        boolean r8 = true;
    L18:
        u8 r12 = new u8(this.a, r6, r3, r8, this.r, null, this.j);
        r12.d = r3.d;
        r12.r = r3.r;
        Context r10 = this.w.get();
        if (r12.d() == false) goto L38;
        if (r10 == null) goto L39;
        String r13 = getImpressionId();
        Set<yd> r14 = this.d;
        AdConfig r15 = this.r;
        long r4 = this.e;
        boolean r5 = this.f;
        String r7 = getCreativeId();
        c7 r9 = this.i;
        l5 r11 = this.j;
        Intrinsics.checkNotNullParameter(r10, "context");
        Intrinsics.checkNotNullParameter(r12, "dataModel");
        Intrinsics.checkNotNullParameter(r13, "adImpressionId");
        Intrinsics.checkNotNullParameter(r15, "adConfig");
        Intrinsics.checkNotNullParameter(r7, "creativeId");
        Map<String, ArrayList<o8>> r16 = r12.j;
        if (r16 != null) goto L24;
        Set<String> r17 = null;
    L26:
        if (new ArrayList(r17).contains("VIDEO") == false) goto L28;
        i8 r18 = new s9(r10, (byte) 0, r12, r13, r14, r15, r4, r5, r7, null, r9, r11);
    L29:
        this.B = r18;
        r18.u = this;
        b r19 = this.v;
        if (r19 == null) goto L34;
        r18.v = r19;
    L34:
        if (r3.d == false) goto L40;
        new Handler(Looper.getMainLooper()).post(new vg(this));
        return;
    L40:
        return;
    L28:
        r18 = new i8(r10, (byte) 0, r12, r13, r14, r15, r4, r5, r7, null, r9, r11);
        goto L29
    L24:
        r17 = r16.keySet();
        goto L26
    L39:
        return;
    L38:
        return;
    L17:
        r8 = false;
        goto L18
    }

    @Override // com.inmobi.media.i
    public void setFullScreenActivityContext(@Nullable Activity r2) {
        this.y = new WeakReference(r2);
    }

    public final void t() {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        String r1 = this.l;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, "reportFirstPageRendered");
    L6:
        r8 r2 = this.b.c(0);
        if (this.m.contains(0) == true) goto L11;
        if (r2 == null) goto L12;
        a(0, r2);
        return;
    L12:
        return;
    }

    public boolean u() {
        return false;
    }

    public final void v() {
        new Handler(Looper.getMainLooper()).post(new zg(this));
    }

    public final void w() {
        ub r0 = this.G;
        if (r0 == null) goto L11;
        l5 r1 = r0.j;
        if (r1 == null) goto L9;
        String r2 = ub.P0;
        Intrinsics.checkNotNullExpressionValue(r2, "TAG");
        r1.c(r2, "skipToInterActive");
    L9:
        r0.b("window.imraid.broadcastEvent('skip');");
        return;
    }

    public final void x() {
        a9 r0 = i();
        if (r0 == null) goto L13;
        t0 r1 = r0.l;
        if (r1 != null) goto L9;
        return;
    L9:
        if (r1.c == true) goto L12;
        r1.c = true;
        r1.a(r1.b);
        return;
    L12:
        return;
    }

    public final void y() {
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        String r1 = this.l;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.a(r1, "unlockRewards");
    L7:
        if (u() == false) goto L22;
        this.z = true;
        u8 r2 = this.b;
        if ((r2 instanceof u8) == true) goto L12;
        r2 = null;
    L12:
        if (r2 == null) goto L23;
        Map<String, String> r3 = r2.i;
        if (r3 == null) goto L24;
        b r4 = this.v;
        if (r4 == null) goto L25;
        r4.a(r3);
        return;
    L25:
        return;
    L24:
        return;
    L23:
        return;
    }
}
