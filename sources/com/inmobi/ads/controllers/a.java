package com.inmobi.ads.controllers;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.UiThread;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.ads.AdSDKNotificationListener;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.iab.omid.library.inmobi.Omid;
import com.iab.omid.library.inmobi.adsession.AdSessionContext;
import com.iab.omid.library.inmobi.adsession.ImpressionType;
import com.iab.omid.library.inmobi.adsession.VerificationScriptResource;
import com.inmobi.adquality.models.AdQualityControl;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.WatermarkData;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.TelemetryConfig;
import com.inmobi.media.a8;
import com.inmobi.media.ab;
import com.inmobi.media.b8;
import com.inmobi.media.be;
import com.inmobi.media.c1;
import com.inmobi.media.c2;
import com.inmobi.media.c3;
import com.inmobi.media.c7;
import com.inmobi.media.ce;
import com.inmobi.media.d2;
import com.inmobi.media.e7;
import com.inmobi.media.fd;
import com.inmobi.media.g2;
import com.inmobi.media.g4;
import com.inmobi.media.h1;
import com.inmobi.media.h6;
import com.inmobi.media.ha;
import com.inmobi.media.i8;
import com.inmobi.media.ja;
import com.inmobi.media.ka;
import com.inmobi.media.l5;
import com.inmobi.media.m1;
import com.inmobi.media.m2;
import com.inmobi.media.ma;
import com.inmobi.media.me;
import com.inmobi.media.na;
import com.inmobi.media.nb;
import com.inmobi.media.nc;
import com.inmobi.media.nd;
import com.inmobi.media.o8;
import com.inmobi.media.oa;
import com.inmobi.media.od;
import com.inmobi.media.oe;
import com.inmobi.media.p4;
import com.inmobi.media.p7;
import com.inmobi.media.p9;
import com.inmobi.media.pb;
import com.inmobi.media.qa;
import com.inmobi.media.qd;
import com.inmobi.media.r2;
import com.inmobi.media.r9;
import com.inmobi.media.s4;
import com.inmobi.media.s9;
import com.inmobi.media.t4;
import com.inmobi.media.t7;
import com.inmobi.media.t9;
import com.inmobi.media.ta;
import com.inmobi.media.td;
import com.inmobi.media.te;
import com.inmobi.media.u2;
import com.inmobi.media.u3;
import com.inmobi.media.u8;
import com.inmobi.media.ua;
import com.inmobi.media.ub;
import com.inmobi.media.ud;
import com.inmobi.media.ue;
import com.inmobi.media.vc;
import com.inmobi.media.vd;
import com.inmobi.media.w3;
import com.inmobi.media.w5;
import com.inmobi.media.wb;
import com.inmobi.media.wc;
import com.inmobi.media.xb;
import com.inmobi.media.y9;
import com.inmobi.media.yd;
import com.inmobi.media.za;
import com.inmobi.media.zb;
import com.inmobi.unification.sdk.model.Initialization.TimeoutConfigurations;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.UUID;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a extends wb implements com.inmobi.media.n0.a, c2, td, te, nd, com.inmobi.media.y {

    @NotNull
    public static final b L = null;
    public boolean A;

    @Nullable
    public String B;

    @NotNull
    public final com.inmobi.media.m C;

    @NotNull
    public com.inmobi.media.r D;

    @Nullable
    public h6 E;

    @Nullable
    public b8 F;

    @NotNull
    public final Handler G;

    @NotNull
    public final Map<String, com.inmobi.media.p0> H;

    @NotNull
    public final com.inmobi.media.p0 I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    @Nullable
    public WatermarkData f846J;

    @NotNull
    public final wb K;
    public byte a;

    @Nullable
    public AdConfig b;

    @Nullable
    public WeakReference<Context> c;

    @Nullable
    public TimeoutConfigurations d;

    @Nullable
    public com.inmobi.media.n0 e;

    @NotNull
    public WeakReference<AbstractC0556a> f;

    @NotNull
    public ArrayList<ub> g;

    @Nullable
    public i8 h;

    @Nullable
    public HashMap<Integer, Set<yd>> i;

    @Nullable
    public l5 j;
    public byte k;

    @Nullable
    public Handler l;
    public boolean m;

    @Nullable
    public ub n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;

    @Nullable
    public ma s;

    @NotNull
    public com.inmobi.media.x t;

    @Nullable
    public com.inmobi.media.m0 u;

    @Nullable
    public vd v;
    public int w;
    public int x;
    public long y;

    @NotNull
    public TreeSet<Integer> z;

    /* JADX INFO: renamed from: com.inmobi.ads.controllers.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0556a {
        public AbstractC0556a() {
        }

        @UiThread
        public void a(int r1, int r2, @Nullable ub r3) {
        }

        public void a(@NotNull AdMetaInfo r2) {
            Intrinsics.checkNotNullParameter(r2, "info");
        }

        public void a(@NotNull InMobiAdRequestStatus r2) {
            Intrinsics.checkNotNullParameter(r2, "status");
        }

        public void a(@NotNull com.inmobi.ads.banner.a r2) {
            Intrinsics.checkNotNullParameter(r2, "audioStatusInternal");
        }

        public void a(@Nullable a r1, @NotNull InMobiAdRequestStatus r2) {
            Intrinsics.checkNotNullParameter(r2, "status");
        }

        public void a(@Nullable od r1) {
        }

        public void a(@NotNull com.inmobi.media.x r2, @NotNull com.inmobi.media.m0 r3) {
            Intrinsics.checkNotNullParameter(r2, "placement");
            Intrinsics.checkNotNullParameter(r3, "adSet");
        }

        public void a(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "log");
        }

        public void a(@NotNull Map<Object, ? extends Object> r2) {
            Intrinsics.checkNotNullParameter(r2, "params");
        }

        public void a(boolean r1) {
        }

        public void a(@NotNull byte[] r2) {
            Intrinsics.checkNotNullParameter(r2, "request");
        }

        public boolean a() {
            return true;
        }

        public void b() {
        }

        public void b(@NotNull AdMetaInfo r2) {
            Intrinsics.checkNotNullParameter(r2, "info");
        }

        public void b(@NotNull InMobiAdRequestStatus r2) {
            Intrinsics.checkNotNullParameter(r2, "reason");
        }

        public void b(@NotNull Map<Object, ? extends Object> r2) {
            Intrinsics.checkNotNullParameter(r2, "rewards");
        }

        public void c() {
        }

        public void c(@NotNull AdMetaInfo r2) {
            Intrinsics.checkNotNullParameter(r2, "info");
        }

        public void d() {
        }

        public void e() {
        }

        public void f() {
        }

        public void g() {
        }

        public void h() {
        }

        public void i() {
        }
    }

    public static final class b {
        public b() {
        }

        public static final String a(b r6, String r7, Map r8) {
            if (r8 == null) goto L20;
            if (r7 == null) goto L21;
            Iterator r9 = r8.keySet().iterator();
            String r0 = r7;
        L7:
            if (r9.hasNext() == false) goto L13;
            Object r10 = r9.next();
            if (r0 == null) goto L10;
            r0 = kotlin.text.h.J(r0, String.valueOf(r10), String.valueOf(r8.get(r10)), false, 4, null);
            goto L7
        L10:
            r0 = null;
            goto L7
        L13:
            return r0;
        L21:
            return r7;
        L20:
            return r7;
        }
    }

    public static final class c {

        @NotNull
        public static final c a = null;

        static {
            a = new c();
        }

        public c() {
        }

        @NotNull
        public final Map<String, Object> a(@NotNull String r7, @NotNull String r8, boolean r9, @Nullable JSONObject r10, byte r11) {
            Intrinsics.checkNotNullParameter(r7, "creativeTypeString");
            Intrinsics.checkNotNullParameter(r8, "customRefData");
            HashMap r0 = new HashMap();
            int r1 = r7.hashCode();
            String r2 = "nonvideo";
            if (r1 == 93166550) goto L17;
            if (r1 == 112202875) goto L13;
            if (r1 == 1425678798) goto L10;
        L18:
            r2 = "unknown";
        L20:
            r0.put("creativeType", r2);
            r0.put("customReferenceData", r8);
            r0.put("impressionType", Byte.valueOf(r11));
            HashMap r12 = new HashMap();
            if (r10 == null) goto L26;
            Iterator<String> r13 = r10.keys();
        L24:
            if (r13.hasNext() == false) goto L26;
            String r14 = r13.next();
            String r3 = r10.optString(r14);
            Intrinsics.checkNotNullExpressionValue(r14, "key");
            Intrinsics.checkNotNullExpressionValue(r3, "value");
            r12.put(r14, r3);
        L26:
            r0.put("macros", r12);
            r0.put("isolateVerificationScripts", Boolean.valueOf(r9));
            return r0;
        L10:
            if (r7.equals("nonvideo") == true) goto L20;
        L13:
            if (r7.equals("video") == false) goto L18;
            r2 = "video";
            goto L20
        L17:
            if (r7.equals("audio") == false) goto L18;
            r2 = "audio";
            goto L20
        }
    }

    public static final class d extends m1<a> {
        public final /* synthetic */ String d;
        public final /* synthetic */ d2 e;
        public final /* synthetic */ String f;
        public final /* synthetic */ String g;
        public final /* synthetic */ a h;

        public d(String r1, d2 r2, String r3, String r4, a r5) {
            this.d = r1;
            this.e = r2;
            this.f = r3;
            this.g = r4;
            this.h = r5;
            super(r5, (byte) 8);
        }

        @Override // com.inmobi.media.m1
        public void a() {
            a r1 = (a) this.b.get();
            if (r1 == null) goto L26;
            com.inmobi.media.e r2 = r1.t();     // Catch: Exception -> L18
            if (r2 != null) goto L7;
        L12:
            l5 r3 = this.h.j;     // Catch: Exception -> L18
            if (r3 == null) goto L16;
            String r4 = a.k();     // Catch: Exception -> L18
            Intrinsics.checkNotNullExpressionValue(r4, "TAG");     // Catch: Exception -> L18
            r3.a(r4, "Returning blob as empty string");     // Catch: Exception -> L18
        L16:
            this.e.a(this.f, this.g, "");     // Catch: Exception -> L18
            return;
        L7:
            if (Intrinsics.c(r2.s(), this.d) == false) goto L12;
            String r5 = r2.F();     // Catch: Exception -> L18
            this.e.a(this.f, this.g, r5);     // Catch: Exception -> L18
            l5 r6 = this.h.j;     // Catch: Exception -> L18
            if (r6 == null) goto L27;
            String r7 = a.k();     // Catch: Exception -> L18
            Intrinsics.checkNotNullExpressionValue(r7, "TAG");     // Catch: Exception -> L18
            r6.a(r7, Intrinsics.o("Returning blob ", r5));     // Catch: Exception -> L18
            return;
        L27:
            return;
        L18:
            e = move-exception;
            l5 r8 = this.h.j;
            if (r8 == null) goto L23;
            String r9 = a.k();
            Intrinsics.checkNotNullExpressionValue(r9, "TAG");
            r8.a(r9, "Exception while getBlob", e);
        L23:
            w5.a.a(new g2(e));
            return;
        }
    }

    public static final class e extends m1<a> {
        public final /* synthetic */ a d;

        public e(a r2) {
            this.d = r2;
            super(r2, (byte) 9);
        }

        public static final void a(u8 r19, a r20) {
            Intrinsics.checkNotNullParameter(r19, "$dataModel");
            Intrinsics.checkNotNullParameter(r20, "this$0");
            y9 r0 = r19.s;     // Catch: Exception -> L62
            com.inmobi.media.e r3 = r20.t();     // Catch: Exception -> L62
            if (r0 != null) goto L6;
            return;
        L6:
            if (r20.A() == null) goto L71;
            if (r3 == null) goto L72;
            Context r6 = r20.A();     // Catch: Exception -> L62
            Intrinsics.e(r6);     // Catch: Exception -> L62
            a.a(r20, new ub(r6, r20.R(), a.b(r20, 0), r20.u(), false, null, 0, null, null, null, 496));     // Catch: Exception -> L62
            ub r4 = r20.F();     // Catch: Exception -> L62
            if (r4 == null) goto L12;
            r4.setAdType(r20.Q().b());     // Catch: Exception -> L62
        L12:
            ub r5 = r20.F();     // Catch: Exception -> L62
            if (r5 == null) goto L16;
            wb r7 = a.a(r20);     // Catch: Exception -> L62
            AdConfig r8 = r20.q();     // Catch: Exception -> L62
            Intrinsics.e(r8);     // Catch: Exception -> L62
            r5.a(r7, r8);     // Catch: Exception -> L62
        L16:
            ub r9 = r20.F();     // Catch: Exception -> L62
            if (r9 == null) goto L20;
            r9.i();     // Catch: Exception -> L62
        L20:
            ub r10 = r20.F();     // Catch: Exception -> L62
            if (r10 == null) goto L24;
            r10.setBlobProvider(r20);     // Catch: Exception -> L62
        L24:
            ub r11 = r20.F();     // Catch: Exception -> L62
            if (r11 == null) goto L28;
            r11.setPreloadView(true);     // Catch: Exception -> L62
        L28:
            ub r12 = r20.F();     // Catch: Exception -> L62
            if (r12 == null) goto L32;
            r12.setPlacementId(r20.Q().l());     // Catch: Exception -> L62
        L32:
            ub r13 = r20.F();     // Catch: Exception -> L62
            if (r13 == null) goto L36;
            r13.setCreativeId(r3.o());     // Catch: Exception -> L62
        L36:
            ub r14 = r20.F();     // Catch: Exception -> L62
            if (r14 == null) goto L40;
            r14.setAllowAutoRedirection(a.a(r20, 0));     // Catch: Exception -> L62
        L40:
            a.a(r20, r3, r20.F());     // Catch: Exception -> L62
            if (r20.Y() != 0) goto L45;
            r20.a(true, r20.F());     // Catch: Exception -> L62
        L45:
            if (Intrinsics.c("URL", r0.y) == false) goto L54;
            ub r15 = r20.F();     // Catch: Exception -> L62
            if (r15 == null) goto L73;
            Object r1 = r0.e;     // Catch: Exception -> L62
            if (r1 == null) goto L53;
            r15.e((String) r1);     // Catch: Exception -> L62
            return;
        L53:
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");     // Catch: Exception -> L62
        L73:
            return;
        L54:
            ub r16 = r20.F();     // Catch: Exception -> L62
            if (r16 == null) goto L75;
            Object r2 = r0.e;     // Catch: Exception -> L62
            if (r2 == null) goto L61;
            r16.c((String) r2);     // Catch: Exception -> L62
            return;
        L61:
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");     // Catch: Exception -> L62
        L75:
            return;
        L72:
            return;
        L71:
            return;
        L62:
            e = move-exception;
            l5 r17 = r20.j;
            if (r17 == null) goto L67;
            String r18 = a.k();
            Intrinsics.checkNotNullExpressionValue(r18, "TAG");
            r17.a(r18, "Exception for handleInterActive ", e);
        L67:
            r20.b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, 76);
            w5.a.a(new g2(e));
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // com.inmobi.media.m1
        public void a() {
            a r0 = (a) this.b.get();
            if (r0 == null) goto L26;
            byte r2 = r0.R();     // Catch: Exception -> L17
            JSONObject r3 = new JSONObject(r0.S());     // Catch: Exception -> L17
            AdConfig r4 = r0.q();     // Catch: Exception -> L17
            Intrinsics.e(r4);     // Catch: Exception -> L17
            JSONObject r5 = null;
            HashMap<String, String> r6 = null;
            if (r0.G() == null) goto L12;
            ha r1 = ha.a;     // Catch: Exception -> L17
            com.inmobi.media.m0 r7 = r0.G();     // Catch: Exception -> L17
            if (r7 == null) goto L11;
            r5 = r7.h();     // Catch: Exception -> L17
        L11:
            r6 = r1.a(r5);     // Catch: Exception -> L17
        L12:
            final u8 r8 = new u8(r2, r3, r4, r6, null, this.d.j);     // Catch: Exception -> L17
            Handler r9 = this.d.L();     // Catch: Exception -> L17
            if (r9 == null) goto L27;
            final a r10 = this.d;     // Catch: Exception -> L17
            r9.post(new n(r8, r10));     // Catch: Exception -> L17
            return;
        L27:
            return;
        L17:
            e = move-exception;
            l5 r11 = this.d.j;
            if (r11 == null) goto L22;
            String r12 = a.k();
            Intrinsics.checkNotNullExpressionValue(r12, "TAG");
            r11.a(r12, "Exception for handleInterActive ", e);
        L22:
            r0.b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, 76);
            w5.a.a(new g2(e));
            return;
        }

        @Override // com.inmobi.media.m1
        public void c() {
            super.c();
            a r0 = (a) this.b.get();
            if (r0 == null) goto L7;
            r0.b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOW_MEMORY), true, 40);
            return;
        }
    }

    public static final class f extends wb {
        public final /* synthetic */ a a;

        public f(a r1) {
            this.a = r1;
        }

        public static final void a(a r3) {
            Intrinsics.checkNotNullParameter(r3, "this$0");
            r3.b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, 43);
        }

        public static final void b(a r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            a.a(r1, true);
            r1.l();
        }

        @Override // com.inmobi.media.wb
        public void a(@NotNull od r2) {
            Intrinsics.checkNotNullParameter(r2, "telemetryOnAdImpression");
            this.a.a(r2);
        }

        @Override // com.inmobi.media.wb
        public void a(@NotNull ub r3, short r4) {
            Intrinsics.checkNotNullParameter(r3, "renderView");
            if (2 != this.a.V()) goto L6;
            this.a.b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, r4);
            return;
        }

        @Override // com.inmobi.media.wb
        public void g(@NotNull ub r2) {
            Intrinsics.checkNotNullParameter(r2, "renderView");
            if (2 != this.a.V()) goto L6;
            this.a.u0();
            return;
        }

        @Override // com.inmobi.media.wb
        public void h(@NotNull ub r3) {
            Intrinsics.checkNotNullParameter(r3, "renderView");
            Handler r4 = new Handler(Looper.getMainLooper());
            final a r0 = this.a;
            r4.post(new o(r0));
        }

        @Override // com.inmobi.media.wb
        public void i(@NotNull ub r3) {
            Intrinsics.checkNotNullParameter(r3, "renderView");
            if (2 != this.a.V()) goto L6;
            Handler r4 = new Handler(Looper.getMainLooper());
            final a r0 = this.a;
            r4.post(new p(r0));
            return;
        }

        @Override // com.inmobi.media.wb
        @NotNull
        public TimeoutConfigurations j() {
            TimeoutConfigurations r0 = a.b(this.a);
            Intrinsics.e(r0);
            return r0;
        }
    }

    public static final class g extends Lambda implements Function0<Unit> {
        public final /* synthetic */ a a;

        public g(a r1) {
            this.a = r1;
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public Unit invoke() {
            a.c(this.a);
            return Unit.a;
        }
    }

    public static final class h extends Lambda implements Function1<g4, Unit> {
        public final /* synthetic */ a a;

        public h(a r1) {
            this.a = r1;
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public Unit invoke(g4 r4) {
            g4 r5 = r4;
            Intrinsics.checkNotNullParameter(r5, "it");
            a r0 = this.a;
            InMobiAdRequestStatus r1 = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.NETWORK_UNREACHABLE);
            Intrinsics.checkNotNullParameter(r5, "errorCode");
            int r6 = r5.ordinal();
            if (r6 == 0) goto L11;
            switch(r6) {
                case 12: goto L10;
                case 13: goto L9;
                case 14: goto L8;
                case 15: goto L7;
                case 16: goto L6;
                default: goto L11;
            };
        L6:
            short r7 = 2105;
        L12:
            r0.a(r1, true, r7);
            return Unit.a;
        L7:
            r7 = 2104;
            goto L12
        L8:
            r7 = 2103;
            goto L12
        L9:
            r7 = 2102;
            goto L12
        L10:
            r7 = 2101;
        L11:
            r7 = 2100;
            goto L12
        }
    }

    public static final class i extends Lambda implements Function1<g4, Unit> {
        public final /* synthetic */ a a;

        public i(a r1) {
            this.a = r1;
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public Unit invoke(g4 r4) {
            g4 r5 = r4;
            Intrinsics.checkNotNullParameter(r5, "it");
            l5 r0 = this.a.j;
            if (r0 == null) goto L6;
            String r1 = a.k();
            Intrinsics.checkNotNullExpressionValue(r1, "TAG");
            r0.b(r1, "load with retry failed - max retry reached - No network");
        L6:
            this.a.a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.NETWORK_UNREACHABLE), true, qd.a(r5));
            return Unit.a;
        }
    }

    public static final class j extends Lambda implements Function0<Unit> {
        public final /* synthetic */ a a;
        public final /* synthetic */ byte[] b;

        public j(a r1, byte[] r2) {
            this.a = r1;
            this.b = r2;
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public Unit invoke() {
            this.a.d((byte) 1);
            l5 r0 = this.a.j;
            if (r0 == null) goto L6;
            String r2 = a.k();
            Intrinsics.checkNotNullExpressionValue(r2, "TAG");
            r0.e(r2, "AdUnit " + this.a + " state - LOADING");
        L6:
            l5 r1 = this.a.j;
            if (r1 == null) goto L10;
            String r3 = a.k();
            Intrinsics.checkNotNullExpressionValue(r3, "TAG");
            r1.a(r3, "starting load with response worker");
        L10:
            com.inmobi.media.m r4 = this.a.D();
            int r5 = this.a.hashCode();
            a r6 = this.a;
            ma r7 = r6.P();
            Intrinsics.e(r7);
            r4.a(r5, new e7(r6, r7, this.b, this.a.Q().l(), this.a.j));
            return Unit.a;
        }
    }

    public static final class k implements i8.b {
        public final /* synthetic */ a a;
        public final /* synthetic */ WeakReference<AbstractC0556a> b;

        public k(a r1, WeakReference<AbstractC0556a> r2) {
            this.a = r1;
            this.b = r2;
        }

        public static final void a(a r1, WeakReference r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r2, "$listenerWeakReference");
            r1.a((AbstractC0556a) r2.get());
        }

        public static final void b(a r3, WeakReference r4) {
            Intrinsics.checkNotNullParameter(r3, "this$0");
            Intrinsics.checkNotNullParameter(r4, "$listenerWeakReference");
            l5 r0 = r3.j;
            if (r0 == null) goto L6;
            String r1 = a.k();
            Intrinsics.checkNotNullExpressionValue(r1, "TAG");
            r0.c(r1, "callback- onAdDisplayed");
        L6:
            r3.b((AbstractC0556a) r4.get());
        }

        @Override // com.inmobi.media.i8.b
        public void a() {
            l5 r0 = this.a.j;
            if (r0 == null) goto L7;
            String r1 = a.k();
            Intrinsics.checkNotNullExpressionValue(r1, "TAG");
            r0.c(r1, "onUserLeftApplication");
        L7:
            if (this.a.e0() == false) goto L9;
            return;
        L9:
            AbstractC0556a r2 = this.b.get();
            if (r2 == null) goto L12;
            r2.h();
            return;
        L12:
            l5 r3 = this.a.j;
            if (r3 == null) goto L18;
            r3.b("InMobi", "Listener was garbage collected.Unable to give callback");
            return;
        }

        @Override // com.inmobi.media.i8.b
        public void a(@NotNull od r2) {
            Intrinsics.checkNotNullParameter(r2, "telemetryOnAdImpression");
            r2.b("nativeBeacon");
            if (this.a.e0() == false) goto L6;
            r2.b();
            return;
        L6:
            this.a.D.a(r2);
        }

        @Override // com.inmobi.media.i8.b
        public void a(@NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, "log");
            l5 r0 = this.a.j;
            if (r0 == null) goto L7;
            String r2 = a.k();
            Intrinsics.checkNotNullExpressionValue(r2, "TAG");
            r0.c(r2, "onImraidLog");
        L7:
            if (this.a.e0() == false) goto L9;
            return;
        L9:
            AbstractC0556a r1 = this.b.get();
            if (r1 != null) goto L15;
            l5 r6 = this.a.j;
            if (r6 == null) goto L18;
            String r3 = a.k();
            Intrinsics.checkNotNullExpressionValue(r3, "TAG");
            r6.b(r3, "listener is null");
            return;
        L18:
            return;
        L15:
            r1.a(r5);
        }

        @Override // com.inmobi.media.i8.b
        public void a(@NotNull Map<String, String> r4) {
            Intrinsics.checkNotNullParameter(r4, "rewards");
            l5 r0 = this.a.j;
            if (r0 == null) goto L7;
            String r1 = a.k();
            Intrinsics.checkNotNullExpressionValue(r1, "TAG");
            r0.c(r1, "onAdRewardsUnlocked");
        L7:
            if (this.a.e0() == false) goto L9;
            return;
        L9:
            AbstractC0556a r2 = this.b.get();
            if (r2 == null) goto L12;
            r2.b(new HashMap(r4));
            return;
        L12:
            l5 r5 = this.a.j;
            if (r5 == null) goto L18;
            r5.b("InMobi", "Listener was garbage collected.Unable to give callback");
            return;
        }

        @Override // com.inmobi.media.i8.b
        public void a(boolean r4) {
            l5 r0 = this.a.j;
            if (r0 == null) goto L7;
            String r1 = a.k();
            Intrinsics.checkNotNullExpressionValue(r1, "TAG");
            r0.c(r1, "onAudioStateChanged");
        L7:
            if (this.a.e0() == false) goto L9;
            return;
        L9:
            AbstractC0556a r2 = this.b.get();
            if (r2 == null) goto L12;
            r2.a(r4);
            return;
        L12:
            l5 r5 = this.a.j;
            if (r5 == null) goto L18;
            r5.b("InMobi", "Listener was garbage collected.Unable to give callback");
            return;
        }

        @Override // com.inmobi.media.i8.b
        public void b() {
            l5 r0 = this.a.j;
            if (r0 == null) goto L7;
            String r1 = a.k();
            Intrinsics.checkNotNullExpressionValue(r1, "TAG");
            r0.c(r1, "onUserSkippedMedia");
        L7:
            if (this.a.e0() == false) goto L9;
            return;
        L9:
            AbstractC0556a r2 = this.b.get();
            if (r2 == null) goto L12;
            r2.i();
            return;
        L12:
            l5 r3 = this.a.j;
            if (r3 == null) goto L18;
            r3.b("InMobi", "Listener was garbage collected.Unable to give callback");
            return;
        }

        @Override // com.inmobi.media.i8.b
        public void c() {
            l5 r0 = this.a.j;
            if (r0 == null) goto L7;
            String r1 = a.k();
            Intrinsics.checkNotNullExpressionValue(r1, "TAG");
            r0.c(r1, "onAdDismissed");
        L7:
            if (this.a.e0() == false) goto L9;
            return;
        L9:
            a r2 = this.a;
            l5 r3 = r2.j;
            if (r3 == null) goto L13;
            r3.c("InMobi", Intrinsics.o("Ad dismissed for placement id: ", r2.Q()));
        L13:
            Handler r4 = this.a.L();
            if (r4 == null) goto L18;
            final a r5 = this.a;
            final WeakReference<AbstractC0556a> r6 = this.b;
            r4.post(new q(r5, r6));
            return;
        }

        @Override // com.inmobi.media.i8.b
        public void d() {
            l5 r0 = this.a.j;
            if (r0 == null) goto L7;
            String r2 = a.k();
            Intrinsics.checkNotNullExpressionValue(r2, "TAG");
            r0.c(r2, "onAdDisplayFailed native interaction callback");
        L7:
            if (this.a.e0() == false) goto L13;
            l5 r1 = this.a.j;
            if (r1 == null) goto L25;
            String r3 = a.k();
            Intrinsics.checkNotNullExpressionValue(r3, "TAG");
            r1.b(r3, "callback onAdDisplayFailed failed. already destroyed.");
            return;
        L25:
            return;
        L13:
            AbstractC0556a r4 = this.b.get();
            if (r4 == null) goto L20;
            l5 r5 = this.a.j;
            if (r5 == null) goto L19;
            String r6 = a.k();
            Intrinsics.checkNotNullExpressionValue(r6, "TAG");
            r5.c(r6, "callback - onAdShowFailed");
        L19:
            this.a.a(r4, 91);
            return;
        L20:
            l5 r7 = this.a.j;
            if (r7 == null) goto L27;
            String r8 = a.k();
            Intrinsics.checkNotNullExpressionValue(r8, "TAG");
            r7.b(r8, "Listener was garbage collected.Unable to give callback");
            return;
        }

        @Override // com.inmobi.media.i8.b
        public void e() {
            l5 r0 = this.a.j;
            if (r0 == null) goto L7;
            String r2 = a.k();
            Intrinsics.checkNotNullExpressionValue(r2, "TAG");
            r0.c(r2, Intrinsics.o("Ad interaction for placement id: ", this.a.Q()));
        L7:
            if (this.a.e0() == false) goto L13;
            l5 r1 = this.a.j;
            if (r1 == null) goto L25;
            String r3 = a.k();
            Intrinsics.checkNotNullExpressionValue(r3, "TAG");
            r1.b(r3, "ad unit is destroyed");
            return;
        L25:
            return;
        L13:
            AbstractC0556a r4 = this.b.get();
            if (r4 == null) goto L20;
            l5 r5 = this.a.j;
            if (r5 == null) goto L19;
            String r6 = a.k();
            Intrinsics.checkNotNullExpressionValue(r6, "TAG");
            r5.c(r6, "callback - onAdInteraction");
        L19:
            r4.a(new HashMap());
            return;
        L20:
            l5 r7 = this.a.j;
            if (r7 == null) goto L27;
            String r8 = a.k();
            Intrinsics.checkNotNullExpressionValue(r8, "TAG");
            r7.b(r8, "Listener was garbage collected.Unable to give callback");
            return;
        }

        @Override // com.inmobi.media.i8.b
        public void f() {
            l5 r0 = this.a.j;
            if (r0 == null) goto L7;
            String r2 = a.k();
            Intrinsics.checkNotNullExpressionValue(r2, "TAG");
            r0.a(r2, "onAdFullScreenWillDisplay");
        L7:
            if (this.a.e0() == false) goto L13;
            l5 r1 = this.a.j;
            if (r1 == null) goto L25;
            String r3 = a.k();
            Intrinsics.checkNotNullExpressionValue(r3, "TAG");
            r1.c(r3, "onAdFullScreenWillDisplay callback failed. adunit destroyed");
            return;
        L25:
            return;
        L13:
            AbstractC0556a r4 = this.b.get();
            if (r4 == null) goto L20;
            l5 r5 = this.a.j;
            if (r5 == null) goto L19;
            String r6 = a.k();
            Intrinsics.checkNotNullExpressionValue(r6, "TAG");
            r5.c(r6, "callback - onAdScreenWillDisplay");
        L19:
            r4.e();
            return;
        L20:
            l5 r7 = this.a.j;
            if (r7 == null) goto L27;
            String r8 = a.k();
            Intrinsics.checkNotNullExpressionValue(r8, "TAG");
            r7.b(r8, "Listener was garbage collected.Unable to give callback");
            return;
        }

        @Override // com.inmobi.media.i8.b
        public void g() {
            l5 r0 = this.a.j;
            if (r0 == null) goto L7;
            String r1 = a.k();
            Intrinsics.checkNotNullExpressionValue(r1, "TAG");
            r0.c(r1, "onMediaPlaybackComplete");
        L7:
            if (this.a.e0() == false) goto L9;
            return;
        L9:
            AbstractC0556a r2 = this.b.get();
            if (r2 == null) goto L12;
            r2.f();
            return;
        L12:
            l5 r3 = this.a.j;
            if (r3 == null) goto L18;
            r3.b("InMobi", "Listener was garbage collected.Unable to give callback");
            return;
        }

        @Override // com.inmobi.media.i8.b
        @UiThread
        public void h() {
            l5 r0 = this.a.j;
            if (r0 == null) goto L6;
            String r2 = a.k();
            Intrinsics.checkNotNullExpressionValue(r2, "TAG");
            r0.a(r2, "onAdDisplay ");
        L6:
            this.a.c((byte) 4);
            if (this.a.e0() == false) goto L13;
            l5 r1 = this.a.j;
            if (r1 == null) goto L18;
            String r3 = a.k();
            Intrinsics.checkNotNullExpressionValue(r3, "TAG");
            r1.b(r3, "onAdDisplay callback failed. adunit destroyed.");
            return;
        L18:
            return;
        L13:
            Handler r4 = this.a.L();
            if (r4 == null) goto L19;
            final a r5 = this.a;
            final WeakReference<AbstractC0556a> r6 = this.b;
            r4.post(new r(r5, r6));
            return;
        }

        @Override // com.inmobi.media.i8.b
        public void i() {
            l5 r0 = this.a.j;
            if (r0 == null) goto L7;
            String r2 = a.k();
            Intrinsics.checkNotNullExpressionValue(r2, "TAG");
            r0.c(r2, Intrinsics.o("Successfully impressed ad for placement id: ", this.a.Q()));
        L7:
            if (this.a.e0() == false) goto L13;
            l5 r1 = this.a.j;
            if (r1 == null) goto L25;
            String r3 = a.k();
            Intrinsics.checkNotNullExpressionValue(r3, "TAG");
            r1.b(r3, "ad unit is destroyed");
            return;
        L25:
            return;
        L13:
            AbstractC0556a r4 = this.b.get();
            if (r4 == null) goto L20;
            l5 r5 = this.a.j;
            if (r5 == null) goto L19;
            String r6 = a.k();
            Intrinsics.checkNotNullExpressionValue(r6, "TAG");
            r5.c(r6, "callback - onAdImpressed");
        L19:
            r4.c();
            return;
        L20:
            l5 r7 = this.a.j;
            if (r7 == null) goto L27;
            String r8 = a.k();
            Intrinsics.checkNotNullExpressionValue(r8, "TAG");
            r7.b(r8, "Listener was garbage collected.Unable to give callback");
            return;
        }
    }

    public static final class l extends m1<a> {
        public final /* synthetic */ String d;
        public final /* synthetic */ String e;
        public final /* synthetic */ a f;

        public l(String r1, String r2, a r3) {
            this.d = r1;
            this.e = r2;
            this.f = r3;
            super(r3, (byte) 7);
        }

        @Override // com.inmobi.media.m1
        public void a() {
            a r0 = (a) this.b.get();
            if (r0 == null) goto L17;
            com.inmobi.media.e r1 = r0.t();
            if (r1 != null) goto L7;
        L12:
            l5 r2 = this.f.j;
            if (r2 == null) goto L20;
            String r3 = a.k();
            Intrinsics.checkNotNullExpressionValue(r3, "TAG");
            r2.b(r3, "Impression ID is null for saveBlob");
            return;
        L20:
            return;
        L7:
            if (Intrinsics.c(r1.s(), this.d) == false) goto L12;
            a.a(r0, r1, this.e);
            l5 r4 = this.f.j;
            if (r4 == null) goto L19;
            String r5 = a.k();
            Intrinsics.checkNotNullExpressionValue(r5, "TAG");
            r4.a(r5, Intrinsics.o("Updated blob ", this.e));
            return;
        L19:
            return;
        }
    }

    static {
        L = new b();
    }

    public a(@NotNull Context r3, @NotNull com.inmobi.media.x r4, @Nullable AbstractC0556a r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "adPlacement");
        this.g = new ArrayList();
        this.y = -1;
        this.z = new TreeSet();
        this.C = com.inmobi.media.m.a;
        this.G = new Handler(Looper.getMainLooper());
        this.H = new LinkedHashMap();
        this.I = new com.inmobi.media.p0(this);
        this.K = new f(this);
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        Intrinsics.o("constructor 1 ", this);
        this.c = new WeakReference(r3);
        this.t = r4;
        WeakReference<AbstractC0556a> r6 = new WeakReference(r5);
        this.f = r6;
        String r7 = x();
        com.inmobi.media.m0 r0 = this.u;
        if (r0 == null) goto L7;
        Boolean r1 = r0.o();
        if (r1 == null) goto L7;
        boolean r2 = r1.booleanValue();
    L9:
        this.D = new com.inmobi.media.r(r6, r7, r2);
        r0();
        return;
    L7:
        r2 = false;
        goto L9
    }

    public static /* synthetic */ void W() {
    }

    public static /* synthetic */ void Z() {
    }

    public static final /* synthetic */ wb a(a r0) {
        return r0.K;
    }

    public static final void a(Context r2, a r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        ua r0 = ta.c;
        AdConfig r4 = r3.q();
        r0.getClass();
    L8:
        e = move-exception;
        w5.a.a(new g2(e));
        return;
    L4:
        if (Omid.isActive() == true) goto L6;
        Omid.activate(r2);     // Catch: Exception -> L8
    L11:
        return;
    L6:
        r0.a(r4);     // Catch: Exception -> L8
        goto L11
    }

    public static /* synthetic */ void a(a r0, int r1, boolean r2, int r3, Object r4) {
        if (r4 != null) goto L9;
        if ((r3 & 2) == 0) goto L6;
        r2 = true;
    L6:
        r0.a(r1, r2);
        return;
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: destroyContainer");
    }

    public static final /* synthetic */ void a(a r0, com.inmobi.media.e r1, ub r2) {
        r0.a(r1, r2);
    }

    public static final void a(a r4, com.inmobi.media.e r5, String r6) {
        l5 r0 = r4.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("updateAdForBlob ", r4));
    L6:
        r5.e(r6);
        l5 r7 = r4.j;
        if (r7 == null) goto L10;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r7.a("a", Intrinsics.o("updateAd ", r4));
    L10:
        com.inmobi.media.m0 r8 = r4.u;
        if (r8 == null) goto L15;
        r8.a(r5);
        return;
    }

    public static final void a(a r1, od r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$telemetryOnAdImpression");
        r1.D.a(r2);
    }

    public static final /* synthetic */ void a(a r0, ub r1) {
        r0.n = r1;
    }

    public static final void a(a r1, ub r2, short r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$renderView");
        r1.b(r2, r3);
    }

    public static final void a(a r4, Function0 r5, Function1 r6) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Intrinsics.checkNotNullParameter(r5, "$onSuccess");
        Intrinsics.checkNotNullParameter(r6, "$onMaxRetryReached");
        l5 r0 = r4.j;
        if (r0 == null) goto L10;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        h6 r2 = r4.E;
        if (r2 != null) goto L8;
        Integer r3 = null;
    L9:
        r0.a("a", Intrinsics.o("Loading from retry Handler ", r3));
        goto L10
    L8:
        r3 = Integer.valueOf(r2.b);
    L10:
        r4.a(r5, r6);
    }

    public static final void a(a r4, JSONObject r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Intrinsics.checkNotNullParameter(r5, "$responseJson");
        r4.D().a(r4.hashCode(), new h1(r4, r5, r4.j));
    }

    public static final /* synthetic */ void a(a r0, boolean r1) {
        r0.q = r1;
    }

    public static final /* synthetic */ boolean a(a r0, int r1) {
        return r0.b(r1);
    }

    public static final /* synthetic */ TimeoutConfigurations b(a r0) {
        return r0.d;
    }

    public static final /* synthetic */ Set b(a r0, int r1) {
        return r0.d(r1);
    }

    public static final void b(a r1, ub r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$renderView");
        r1.b(r2, 2137);
    }

    public static final void c(a r9) {
        l5 r0 = r9.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.c("a", Intrinsics.o("startAdFetchWorker ", r9));
    L6:
        com.inmobi.media.p0 r1 = r9.I;
        r1.getClass();
        r1.d = SystemClock.elapsedRealtime();
        l5 r2 = r9.j;
        if (r2 == null) goto L10;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r2.c("a", Intrinsics.o("doAdLoadWork ", r9));
    L10:
        int r3 = 0;
        r9.d((byte) 1);     // Catch: Exception -> L23
        l5 r5 = r9.j;     // Catch: Exception -> L23
        if (r5 == null) goto L15;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");     // Catch: Exception -> L23
        r5.e("a", "AdUnit " + r9 + " state - LOADING");     // Catch: Exception -> L23
    L15:
        l5 r6 = r9.j;     // Catch: Exception -> L23
        if (r6 == null) goto L19;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");     // Catch: Exception -> L23
        r6.a("a", Intrinsics.o("printPublisherTestId ", r9));     // Catch: Exception -> L23
    L19:
        be.a.d();     // Catch: Exception -> L23
        if (r9.e((byte) 0) == false) goto L29;
        r9.C.a(r9.hashCode(), new com.inmobi.media.p(r9, r9.j));     // Catch: Exception -> L23
    L30:
        if (r3 != (-2)) goto L32;
        String r4 = "Loading an ad resulted in an unexpected error";
    L43:
        l5 r10 = r9.j;
        if (r10 == null) goto L50;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r10.a("a", r4);
        return;
    L50:
        return;
    L32:
        if (r3 == (-1)) goto L41;
        if (r3 == 0) goto L40;
        if (r3 != 1) goto L36;
        r4 = "Returning pre-cached ad";
        goto L43
    L36:
        if (r3 == 2) goto L38;
        r4 = "Unknown return value (" + r3 + ") from #doAdLoadWork()";
        goto L43
    L38:
        r4 = "Already Loading";
        goto L43
    L40:
        r4 = "Fresh ad requested";
        goto L43
    L41:
        r4 = "Ad request skipped as monetization is disabled";
    L29:
        r3 = -2;
    L23:
        e = move-exception;
        l5 r7 = r9.j;
        if (r7 == null) goto L28;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r7.b("a", Intrinsics.o("Load failed with unexpected error: ", e.getMessage()));
    L28:
        w5.a.a(new g2(e));
        r9.a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, 2000);
        goto L29
    }

    public static final void c(a r1, ub r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$renderView");
        r1.l(r2);
    }

    public static final void d(a r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (6 != r2.V()) goto L6;
        r2.a(true, 2158);
        return;
    }

    public static final /* synthetic */ String k() {
        return "a";
    }

    private final c7 p0() {
        long r1 = this.t.l();
        String r3 = String.valueOf(this.t.m());
        String r4 = x();
        String r5 = M();
        com.inmobi.media.e r0 = B();
        if (r0 == null) goto L7;
        String r2 = r0.p();
        if (r2 == null) goto L7;
        String r7 = r2;
    L9:
        com.inmobi.media.e r6 = B();
        if (r6 == null) goto L14;
        String r8 = r6.w();
        if (r8 == null) goto L14;
        String r9 = r8;
    L16:
        com.inmobi.media.m0 r10 = this.u;
        if (r10 == null) goto L21;
        Boolean r11 = r10.o();
        if (r11 == null) goto L21;
        boolean r12 = r11.booleanValue();
    L23:
        String r13 = r7;
        String r14 = r9;
        boolean r15 = r12;
        return new c7(r1, r3, r4, r5, r13, r14, r15, System.currentTimeMillis());
    L21:
        r12 = false;
    L14:
        r9 = "";
    L7:
        r7 = "";
        goto L9
    }

    @Nullable
    public final Context A() {
        WeakReference<Context> r0 = this.c;
        if (r0 != null) goto L6;
        return null;
    L6:
        return r0.get();
    }

    public final void A0() {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("submitAdShowCalled ", this));
    L6:
        com.inmobi.media.p0 r1 = this.I;
        r1.getClass();
        r1.e = SystemClock.elapsedRealtime();
        HashMap r2 = new HashMap();
        r2.put("markupType", M());
        long r3 = this.I.c;
        ScheduledExecutorService r4 = me.a;
        r2.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - r3));
        com.inmobi.media.e r5 = C();
        if (r5 == null) goto L13;
        String r6 = r5.p();
        if (r6 == null) goto L13;
        r2.put("creativeType", '\"' + r6 + '\"');
    L13:
        com.inmobi.media.m0 r7 = this.u;
        if (r7 == null) goto L21;
        Boolean r8 = r7.o();
        if (r8 == null) goto L21;
        r2.put("isRewarded", Boolean.valueOf(r8.booleanValue()));
    L21:
        if (X().length() <= 0) goto L23;
        boolean r9 = true;
    L24:
        if (r9 == false) goto L26;
        r2.put("metadataBlob", X());
    L26:
        a(r2);
        c("AdShowCalled", r2);
        return;
    L23:
        r9 = false;
        goto L24
    }

    public final com.inmobi.media.e B() {
        if (this.A == false) goto L6;
        return a(this.w);
    L6:
        return t();
    }

    public final void B0() {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("submitAdShowSuccess ", this));
    L6:
        HashMap r1 = new HashMap();
        long r2 = this.I.e;
        ScheduledExecutorService r3 = me.a;
        r1.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - r2));
        r1.put("markupType", M());
        com.inmobi.media.e r4 = C();
        if (r4 == null) goto L13;
        String r5 = r4.p();
        if (r5 == null) goto L13;
        r1.put("creativeType", '\"' + r5 + '\"');
    L13:
        com.inmobi.media.m0 r6 = this.u;
        if (r6 == null) goto L21;
        Boolean r7 = r6.o();
        if (r7 == null) goto L21;
        r1.put("isRewarded", Boolean.valueOf(r7.booleanValue()));
    L21:
        if (X().length() <= 0) goto L23;
        boolean r8 = true;
    L24:
        if (r8 == false) goto L26;
        r1.put("metadataBlob", X());
    L26:
        a(r1);
        c("AdShowSuccessful", r1);
        return;
    L23:
        r8 = false;
        goto L24
    }

    public final com.inmobi.media.e C() {
        if (this.A == false) goto L6;
        return a(this.x);
    L6:
        return t();
    }

    public final void C0() {
        HashMap r0 = new HashMap();
        a(r0);
        c("AdGetSignalsCalled", r0);
    }

    @NotNull
    public final com.inmobi.media.m D() {
        return this.C;
    }

    public final void D0() {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", "submitRenderSuccessEvent ADunit markuptype : " + M() + ' ' + this);
    L6:
        HashMap r1 = new HashMap();
        long r2 = this.I.g;
        ScheduledExecutorService r3 = me.a;
        r1.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - r2));
        r1.put("markupType", M());
        com.inmobi.media.e r4 = C();
        if (r4 == null) goto L13;
        String r5 = r4.p();
        if (r5 == null) goto L13;
        r1.put("creativeType", '\"' + r5 + '\"');
    L13:
        h6 r6 = this.E;
        if (r6 == null) goto L17;
        r1.put("retryCount", Integer.valueOf(r6.b));
    L17:
        r1.put("plType", Byte.valueOf(R()));
        com.inmobi.media.m0 r7 = this.u;
        if (r7 == null) goto L25;
        Boolean r8 = r7.o();
        if (r8 == null) goto L25;
        r1.put("isRewarded", Boolean.valueOf(r8.booleanValue()));
    L25:
        if (X().length() <= 0) goto L27;
        boolean r9 = true;
    L28:
        if (r9 == false) goto L30;
        r1.put("metadataBlob", X());
    L30:
        a(r1);
        d(r1);
        c("RenderSuccess", r1);
        return;
    L27:
        r9 = false;
        goto L28
    }

    @Nullable
    public ub E() {
        if (this.g.size() > 0) goto L5;
    L7:
        return null;
    L5:
        if (this.x >= this.g.size()) goto L7;
        return this.g.get(this.x);
    }

    public final ue E0() {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("trySetTheLocalVideoDescriptor ", this));
    L6:
        com.inmobi.media.e r1 = t();
        if (r1 == null) goto L22;
        if ((r1 instanceof r9) == false) goto L20;
        r9 r2 = (r9) r1;
        com.inmobi.media.f r3 = nc.a.a().b(r2.a);
        if (r3 != null) goto L13;
    L15:
        boolean r4 = false;
    L16:
        if (r4 == false) goto L19;
        String r5 = r3.c;
        String r6 = r2.b;
        String r7 = r2.c;
        List<p9> r8 = r2.d;
        List<oe> r9 = r2.e;
        AdConfig r10 = this.b;
        Intrinsics.e(r10);
        return new ue(r5, r6, r7, r8, r9, r10.getVastVideo());
    L19:
        throw new IllegalStateException("Asset not available in cache".toString());
    L13:
        if (r3.b() == false) goto L15;
        r4 = true;
        goto L16
    L20:
        return null;
    L22:
        throw new IllegalStateException("No ad");
    }

    @Nullable
    public final ub F() {
        return this.n;
    }

    @Nullable
    public final com.inmobi.media.m0 G() {
        return this.u;
    }

    public final int H() {
        return this.w;
    }

    public final int I() {
        return this.x;
    }

    @NotNull
    public final TreeSet<Integer> J() {
        return this.z;
    }

    public final long K() {
        return this.y;
    }

    @Nullable
    public final Handler L() {
        return this.l;
    }

    @NotNull
    public final String M() {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("markupType getter ", this));
    L6:
        com.inmobi.media.e r1 = t();
        if (r1 == null) goto L11;
        String r2 = r1.u();
        if (r2 == null) goto L11;
        return r2;
    L11:
        return "unknown";
    }

    @Nullable
    public Integer N() {
        return null;
    }

    @Nullable
    public final i8 O() {
        return this.h;
    }

    @Nullable
    public final ma P() {
        return this.s;
    }

    @NotNull
    public final com.inmobi.media.x Q() {
        return this.t;
    }

    public abstract byte R();

    @Nullable
    public final String S() {
        return c(0);
    }

    @Nullable
    public final Map<String, String> T() {
        return this.t.f();
    }

    @NotNull
    public final Unit U() {
        AbstractC0556a r0 = y();
        long r1 = System.currentTimeMillis();
        if (a(r0, r1) == true) goto L5;
        this.r = true;
        if (this.s != null) goto L9;
        this.s = new ma(this);
    L9:
        this.C.a(hashCode(), new t4(this, r1, this.j));
        return Unit.a;
    L5:
        return Unit.a;
    }

    @UiThread
    public final byte V() {
        return this.a;
    }

    public final String X() {
        com.inmobi.media.m0 r0 = this.u;
        if (r0 == null) goto L13;
        LinkedList<com.inmobi.media.e> r1 = r0.f();
        if (r1 == null) goto L13;
        com.inmobi.media.e r2 = (com.inmobi.media.e) kotlin.collections.r.j0(r1);
        if (r2 == null) goto L13;
        String r3 = r2.w();
        if (r3 == null) goto L13;
        return r3;
    L13:
        return "";
    }

    public final byte Y() {
        return this.k;
    }

    @Override // com.inmobi.media.y
    @WorkerThread
    public int a(@NotNull ub r4) {
        Intrinsics.checkNotNullParameter(r4, "renderView");
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("getCurrentRenderingPodAdIndex ", this));
    L7:
        if (this.A == true) goto L11;
        return -1;
    L11:
        return this.g.indexOf(r4);
    }

    @Nullable
    public final com.inmobi.media.e a(int r5) {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", "getAdObject " + r5 + ' ' + this);
    L6:
        com.inmobi.media.m0 r1 = this.u;
        if (r1 == null) goto L11;
        LinkedList<com.inmobi.media.e> r2 = r1.f();
        if (r2 == null) goto L11;
        Iterable r3 = kotlin.collections.r.n(r2);
    L13:
        if (r3 != null) goto L16;
        r3 = kotlin.collections.r.m();
    L16:
        if (kotlin.collections.r.Y(r3, Integer.valueOf(r5)) == false) goto L24;
        com.inmobi.media.m0 r4 = this.u;
        if (r4 == null) goto L30;
        LinkedList<com.inmobi.media.e> r6 = r4.f();
        if (r6 != null) goto L29;
        return null;
    L29:
        return r6.get(r5);
    L30:
        return null;
    L24:
        com.inmobi.media.m0 r7 = this.u;
        if (r7 != null) goto L28;
        return null;
    L28:
        return r7.p();
    L11:
        r3 = null;
        goto L13
    }

    public final o8 a(u8 r6) {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("isSkippableVideo ", this));
    L6:
        Map<String, ArrayList<o8>> r1 = r6.j;
        if (r1 != null) goto L9;
        Set<String> r2 = null;
    L10:
        Iterator r3 = new ArrayList(r2).iterator();
    L12:
        if (r3.hasNext() == false) goto L16;
        o8 r4 = r6.n((String) r3.next()).get(0);
        if (2 != r4.k) goto L12;
        return r4;
    L16:
        return null;
    L9:
        r2 = r1.keySet();
        goto L10
    }

    public final xb a(int r12, com.inmobi.media.e r13) {
        zb r10 = new zb(((TelemetryConfig) u2.a.a("telemetry", vc.b(), null)).getMaxTemplateEvents());
        com.inmobi.media.x r2 = this.t;
        String r3 = M();
        if (r13 == null) goto L7;
        String r14 = r13.w();
        if (r14 == null) goto L7;
        String r4 = r14;
    L9:
        h6 r15 = this.E;
        if (r15 != null) goto L12;
        int r16 = 0;
    L13:
        com.inmobi.media.e r6 = B();
        if (r6 == null) goto L18;
        String r7 = r6.p();
        if (r7 == null) goto L18;
    L19:
        com.inmobi.media.m0 r1 = this.u;
        if (r1 == null) goto L24;
        Boolean r5 = r1.o();
        if (r5 == null) goto L24;
        boolean r8 = r5.booleanValue();
    L26:
        int r9 = r16;
        return new xb(r2, r3, r4, r9, r7, r8, r12, this.I.i, r10);
    L24:
        r8 = false;
    L18:
        r7 = "";
        goto L19
    L12:
        r16 = r15.b;
    L7:
        r4 = "";
        goto L9
    }

    public final Map<String, Object> a(JSONArray r15) {
        l5 r6 = this.j;
        if (r6 == null) goto L50;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r6.c("a", Intrinsics.o("parseInMobiViewabilityParams ", this));
    L50:
        int r9 = r15.length();     // Catch: JSONException -> L43
        boolean r10 = false;
        if (r9 <= 0) goto L16;
        int r11 = 0;
    L10:
        int r12 = r11 + 1;     // Catch: JSONException -> L43
        JSONObject r13 = r15.getJSONObject(r11);     // Catch: JSONException -> L43
        if (r13.has("inmobi") == true) goto L12;
        if (r12 >= r9) goto L16;
        r11 = r12;
        goto L10
    L12:
        JSONObject r16 = r13.getJSONObject("inmobi");     // Catch: JSONException -> L43
    L17:
        if (r16 == null) goto L54;
        HashMap r4 = new HashMap();     // Catch: JSONException -> L43
        String r14 = r16.optString(CrashHianalyticsData.TIME);     // Catch: JSONException -> L43
        Intrinsics.checkNotNullExpressionValue(r14, "inmobiObject.optString(K…_INMOBI_VIEWABILITY_TIME)");     // Catch: JSONException -> L43
        int r17 = c(r14);     // Catch: JSONException -> L43
        if (r17 == (-1)) goto L21;
        r4.put(CrashHianalyticsData.TIME, Integer.valueOf(r17));     // Catch: JSONException -> L43
    L21:
        String r3 = r16.optString("view");     // Catch: JSONException -> L43
        Intrinsics.checkNotNullExpressionValue(r3, "inmobiObject.optString(K…_INMOBI_VIEWABILITY_VIEW)");     // Catch: JSONException -> L43
        int r5 = c(r3);     // Catch: JSONException -> L43
        if (r5 == (-1)) goto L24;
        r4.put("view", Integer.valueOf(r5));     // Catch: JSONException -> L43
    L24:
        String r2 = r16.optString("pixel");     // Catch: JSONException -> L43
        Intrinsics.checkNotNullExpressionValue(r2, "inmobiObject.optString(K…INMOBI_VIEWABILITY_PIXEL)");     // Catch: JSONException -> L43
        int r7 = c(r2);     // Catch: JSONException -> L43
        if (r7 == (-1)) goto L27;
        r4.put("pixel", Integer.valueOf(r7));     // Catch: JSONException -> L43
    L27:
        int r1 = r16.optInt("type");     // Catch: JSONException -> L43
        if (r1 == (-1)) goto L55;
        r4.put("type", Integer.valueOf(r1));     // Catch: JSONException -> L43
        if (r1 != 2) goto L55;
        JSONArray r0 = r16.optJSONArray("frame");     // Catch: JSONException -> L43
        if (r0 != null) goto L35;
    L37:
        if (r10 == false) goto L40;
        JSONArray r18 = r16.optJSONArray("frame");     // Catch: JSONException -> L43
        Intrinsics.checkNotNullExpressionValue(r18, "inmobiObject.optJSONArra…INMOBI_VIEWABILITY_FRAME)");     // Catch: JSONException -> L43
    L39:
        r4.put("frame", r18);     // Catch: JSONException -> L43
        goto L55
    L40:
        r18 = new JSONArray("[0,0,0,0]");     // Catch: JSONException -> L43
        goto L39
    L35:
        if (r0.length() != 4) goto L37;
        r10 = true;
    L55:
        return r4;
    L54:
        return null;
    L16:
        r16 = null;
    L43:
        e = move-exception;
        l5 r8 = this.j;
        if (r8 == null) goto L48;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r8.b("a", Intrinsics.o("Exception while parsing MoatParams from response : ", e.getMessage()));
    L48:
        w5.a.a(new g2(e));
        return null;
    }

    @VisibleForTesting
    @NotNull
    public final Pair<String, Short> a(boolean r13, boolean r14, boolean r15) {
        StringBuilder r0 = new StringBuilder("Immersive not supported on");
        BitSet r1 = new BitSet(3);
        ArrayList r3 = new ArrayList();
        if (r13 == true) goto L6;
        r3.add(" config");
        r1.set(0);
    L6:
        if (r14 == true) goto L9;
        r3.add(" device");
        r1.set(1);
    L9:
        if (r15 == true) goto L11;
        r3.add(" ad");
        r1.set(2);
    L11:
        r0.append(kotlin.collections.r.r0(r3, ",", null, null, 0, null, null, 62, null));
        Intrinsics.checkNotNullParameter(r1, "bitSet");
        if (r1.get(0) == false) goto L19;
        if (r1.get(1) == false) goto L19;
        if (r1.get(2) == false) goto L19;
        short r16 = 2202;
    L23:
        Short r17 = Short.valueOf(r16);
    L45:
        if (r17 != null) goto L47;
        short r18 = -1;
    L48:
        if (r18 != (-1)) goto L51;
        return new Pair("Invalid Reason", (short) -1);
    L51:
        return new Pair(r0.toString(), Short.valueOf(r18));
    L47:
        r18 = r17.shortValue();
    L19:
        if (r1.get(0) == false) goto L25;
        if (r1.get(1) == false) goto L25;
        r16 = 2200;
    L25:
        if (r1.get(0) == false) goto L30;
        if (r1.get(2) == false) goto L30;
        r16 = 2199;
    L30:
        if (r1.get(1) == false) goto L35;
        if (r1.get(2) == false) goto L35;
        r16 = 2201;
    L35:
        if (r1.get(0) == false) goto L38;
        r16 = 2196;
        goto L23
    L38:
        if (r1.get(1) == false) goto L41;
        r16 = 2197;
        goto L23
    L41:
        if (r1.get(2) == false) goto L43;
        r16 = 2198;
        goto L23
    L43:
        r17 = null;
        goto L45
    }

    @Override // com.inmobi.media.wb, com.inmobi.media.ke
    public void a() {
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("onUserLeaveApplication ", this));
    L7:
        if (this.o == false) goto L9;
        return;
    L9:
        if (A() == null) goto L21;
        l5 r1 = this.j;
        if (r1 == null) goto L15;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r1.c("a", "User left application");
    L15:
        AbstractC0556a r2 = y();
        if (r2 == null) goto L22;
        r2.h();
        return;
    L22:
        return;
    }

    @Override // com.inmobi.media.td
    @UiThread
    public void a(byte r8) {
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.c("a", Intrinsics.o("onTimeOut ", this));
    L7:
        if (r8 != 0) goto L16;
        l5 r9 = this.j;
        if (r9 == null) goto L13;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r9.c("a", Intrinsics.o("AdRequestTimeOut by timer, Adstate=", Byte.valueOf(this.a)));
    L13:
        if (this.a == 3) goto L69;
        a(this.t, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REQUEST_TIMED_OUT), 2109);
        return;
    L69:
        return;
    L16:
        if (r8 == 2) goto L19;
        if (r8 == 1) goto L19;
        boolean r5 = false;
    L21:
        if (r5 == false) goto L49;
        l5 r10 = this.j;
        if (r10 == null) goto L27;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r10.c("a", Intrinsics.o("Internal LoadTimeOut by timer, Adstate=", Byte.valueOf(this.a)));
    L27:
        if (this.a == 3) goto L71;
        this.G.removeCallbacksAndMessages(null);
        l5 r11 = this.j;
        if (r11 == null) goto L32;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r11.c("a", "adUnitEventListener=" + y() + ", Adstate=" + this.a);
    L32:
        byte r12 = this.a;
        if (2 != r12) goto L42;
        q0();
        if (ha.a.a() != null) goto L37;
        short r13 = 2139;
    L38:
        b(r13);
        AbstractC0556a r14 = y();
        if (r14 == null) goto L75;
        InMobiAdRequestStatus r1 = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR);
    L47:
        r14.a(this, r1);
        return;
    L75:
        return;
    L37:
        r13 = 2203;
        goto L38
    L42:
        if (1 != r12) goto L72;
        q0();
        b(2138);
        r14 = y();
        if (r14 == null) goto L76;
        r1 = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REQUEST_TIMED_OUT);
        goto L47
    L76:
        return;
    L72:
        return;
    L71:
        return;
    L49:
        if (r8 != 4) goto L58;
        l5 r15 = this.j;
        if (r15 == null) goto L54;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r15.c("a", "Show RequestTimeOut by show timer");
    L54:
        AbstractC0556a r16 = y();
        if (r16 == null) goto L77;
        r16.g();
        return;
    L77:
        return;
    L58:
        if (r8 != 3) goto L63;
        l5 r17 = this.j;
        if (r17 == null) goto L78;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        String r2 = "Bitmap TimeOut not handled here";
    L67:
        r17.c("a", r2);
        return;
    L78:
        return;
    L63:
        r17 = this.j;
        if (r17 == null) goto L79;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r2 = "Unknown TimeOut ignored";
        goto L67
    L79:
        return;
    L19:
        r5 = true;
        goto L21
    }

    public final void a(int r4, long r5) {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("submitAdGetSignalsFailed ", this));
    L6:
        this.r = false;
        HashMap r1 = new HashMap();
        r1.put("adType", x());
        r1.put("latency", Long.valueOf(System.currentTimeMillis() - r5));
        r1.put("networkType", u3.q());
        r1.put("errorCode", Integer.valueOf(r4));
        c("AdGetSignalsFailed", r1);
    }

    @Override // com.inmobi.media.y
    @WorkerThread
    public abstract /* synthetic */ void a(int r1, @NotNull ub r2);

    @Override // com.inmobi.media.y
    @WorkerThread
    public void a(int r4, @NotNull ub r5, @Nullable Context r6) {
        Intrinsics.checkNotNullParameter(r5, "renderView");
        l5 r7 = this.j;
        if (r7 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r7.a("a", "Show pod ad with index : " + r4 + " from creative: " + this.g.indexOf(r5) + ' ' + this);
    L6:
        if (r4 >= 0) goto L9;
        r4 = this.x + 1;
    L9:
        this.x = r4;
    }

    @UiThread
    public final void a(int r5, boolean r6) {
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.c("a", "Destroying container for index " + r5 + ' ' + this);
    L7:
        if (p4.a(r5, this.g) == false) goto L14;
        ub r1 = this.g.get(r5);
        if (r1 == null) goto L12;
        r1.w0.set(r6);
        r1.stopLoading();
        r1.b();
    L12:
        this.g.set(r5, null);
        return;
    }

    public final void a(long r1) {
        this.y = r1;
    }

    public void a(@NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("setContext ", this));
    L6:
        this.c = new WeakReference(r4);
    }

    public final void a(@NotNull Context r17, @NotNull com.inmobi.media.x r18, @Nullable AbstractC0556a r19) {
        Intrinsics.checkNotNullParameter(r17, "context");
        Intrinsics.checkNotNullParameter(r18, "adPlacement");
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        Intrinsics.o("initAdUnit ", this);
        a(r17);
        WeakReference<AbstractC0556a> r5 = new WeakReference(r19);
        this.f = r5;
        String r7 = x();
        com.inmobi.media.m0 r8 = this.u;
        if (r8 == null) goto L7;
        Boolean r9 = r8.o();
        if (r9 == null) goto L7;
        boolean r10 = r9.booleanValue();
    L9:
        this.D = new com.inmobi.media.r(r5, r7, r10);
        this.t = r18;
        l5 r2 = this.j;
        if (r2 == null) goto L13;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r2.c("a", Intrinsics.o("initTelemetry ", this));
    L13:
        this.H.put("AdImpressionSuccessful", this.I);
        l5 r3 = this.j;
        if (r3 == null) goto L18;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r3.a("a", "initInternetAvailabilityAdRetry");
    L18:
        if (this.b != null) goto L24;
        l5 r4 = this.j;
        if (r4 == null) goto L24;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r4.a("a", "adConfig is null");
    L24:
        if (this.t.m() != null) goto L30;
        l5 r6 = this.j;
        if (r6 == null) goto L30;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r6.a("a", "placement.placementType is null");
    L30:
        if (this.t.b() != null) goto L35;
        l5 r11 = this.j;
        if (r11 == null) goto L35;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r11.a("a", "placement.adType is null");
    L35:
        AdConfig r12 = this.b;
        if (r12 == null) goto L115;
        String r13 = Q().m();
        if (r13 == null) goto L115;
        String r14 = Q().b();
        if (r14 == null) goto L115;
        a8 r15 = a8.a;
        TimeoutConfigurations.MediationConfig r16 = r12.getTimeouts().X();
        String r20 = wc.d();
        Intrinsics.checkNotNullParameter(r16, "mediationConfig");
        Intrinsics.checkNotNullParameter(r13, "placementType");
        Intrinsics.checkNotNullParameter(r14, "adTypes");
        if (r13.equals("AB") == false) goto L69;
        TimeoutConfigurations.ABConfig r21 = r16.getABConfig();
        int r22 = r14.hashCode();
        if (r22 == (-1396342996)) goto L65;
        if (r22 == (-1052618729)) goto L62;
        if (r22 == 104431) goto L58;
        if (r22 == 93166550) goto L54;
    L66:
        TimeoutConfigurations.AdABConfig r23 = r21.getBanner();
    L67:
        b8 r24 = new b8(r15.a(r23.getRetryInterval(), r20), r15.a(r23.getMaxRetries(), r20), r15.a(r23.getLoadTimeout(), r20), null, null, 24);
    L114:
        this.E = new h6(r24);
        this.F = r24;
        goto L115
    L54:
        if (r14.equals("audio") == false) goto L66;
        r23 = r21.getAudio();
        goto L67
    L58:
        if (r14.equals("int") == false) goto L66;
        r23 = r21.getInterstitial();
        goto L67
    L62:
        if (r14.equals("native") == false) goto L66;
        r23 = r21.getNative();
        goto L67
    L65:
        r14.equals("banner");
        goto L66
    L69:
        if (r13.equals("Preload") == false) goto L92;
        TimeoutConfigurations.PreloadConfig r25 = r16.getPreloadConfig();
        int r26 = r14.hashCode();
        if (r26 == (-1396342996)) goto L89;
        if (r26 == (-1052618729)) goto L86;
        if (r26 == 104431) goto L82;
        if (r26 == 93166550) goto L78;
    L90:
        TimeoutConfigurations.AdPreloadConfig r27 = r25.getBanner();
    L91:
        r24 = new b8(r15.a(r27.getRetryInterval(), r20), r15.a(r27.getMaxRetries(), r20), r15.a(r27.getLoadTimeout(), r20), Integer.valueOf(r15.a(r27.getMuttTimeout(), r20)), Integer.valueOf(r15.a(r27.getPreloadTimeout(), r20)));
        goto L114
    L78:
        if (r14.equals("audio") == false) goto L90;
        r27 = r25.getAudio();
        goto L91
    L82:
        if (r14.equals("int") == false) goto L90;
        r27 = r25.getInterstitial();
        goto L91
    L86:
        if (r14.equals("native") == false) goto L90;
        r27 = r25.getNative();
        goto L91
    L89:
        r14.equals("banner");
        goto L90
    L92:
        TimeoutConfigurations.NonABConfig r28 = r16.getNonABConfig();
        int r29 = r14.hashCode();
        if (r29 == (-1396342996)) goto L111;
        if (r29 == (-1052618729)) goto L108;
        if (r29 == 104431) goto L104;
        if (r29 == 93166550) goto L100;
    L112:
        TimeoutConfigurations.AdNonABConfig r30 = r28.getBanner();
    L113:
        r24 = new b8(r15.a(r30.getRetryInterval(), r20), r15.a(r30.getMaxRetries(), r20), r15.a(r30.getLoadTimeout(), r20), Integer.valueOf(r15.a(r30.getMuttTimeout(), r20)), null, 16);
        goto L114
    L100:
        if (r14.equals("audio") == false) goto L112;
        r30 = r28.getAudio();
        goto L113
    L104:
        if (r14.equals("int") == false) goto L112;
        r30 = r28.getInterstitial();
        goto L113
    L108:
        if (r14.equals("native") == false) goto L112;
        r30 = r28.getNative();
        goto L113
    L111:
        r14.equals("banner");
    L115:
        w3 r31 = w3.a;
        if (r17 != null) goto L118;
    L121:
        Intrinsics.checkNotNullExpressionValue("w3", "TAG");
        r0();
        return;
    L118:
        if (w3.i != null) goto L121;
        w3.i = Float.valueOf(new TextView(r17).getTextSize());
    L7:
        r10 = false;
        goto L9
    }

    public final void a(@Nullable Handler r1) {
        this.l = r1;
    }

    @UiThread
    public final void a(@NotNull InMobiAdRequestStatus r5, short r6) {
        Intrinsics.checkNotNullParameter(r5, "requestStatus");
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.b("a", "loadResponseFailed " + this + " errorCode - " + r6);
    L6:
        b(r5, true, r6);
    }

    @UiThread
    public final void a(@NotNull InMobiAdRequestStatus r6, boolean r7, short r8) {
        Intrinsics.checkNotNullParameter(r6, "requestStatus");
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.b("a", "handleAdFetchFailure " + this + " errorCode - " + r8);
    L7:
        if (this.a != 1) goto L14;
        if (r7 == false) goto L14;
        l5 r9 = this.j;
        if (r9 == null) goto L13;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r9.e("a", "AdUnit " + this + " state - FAILED");
    L13:
        d((byte) 3);
        c((byte) 1);
    L14:
        AbstractC0556a r10 = y();
        if (r10 == null) goto L18;
        r10.a(this, r6);
    L18:
        if (r8 == 0) goto L21;
        a(r8);
        return;
    }

    public final void a(@NotNull WatermarkData r2) {
        Intrinsics.checkNotNullParameter(r2, "watermarkData");
        this.f846J = r2;
        ub r0 = E();
        if (r0 == null) goto L7;
        r0.setWatermark(r2);
        return;
    }

    @UiThread
    public void a(@Nullable AbstractC0556a r3) {
        l5 r4 = this.j;
        if (r4 == null) goto L7;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r4.a("a", Intrinsics.o("handleAdScreenDismissed ", this));
        return;
    }

    public final void a(@NotNull AbstractC0556a r4, short r5) {
        Intrinsics.checkNotNullParameter(r4, "listener");
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.c("a", Intrinsics.o("onAdShowFailed ", this));
    L6:
        c(r5);
        r4.d();
    }

    public final void a(@Nullable AdConfig r1) {
        this.b = r1;
    }

    public final void a(@NotNull com.inmobi.media.e r34) {
        r34 = r34;
        Intrinsics.checkNotNullParameter(r34, "ad");
        l5 r0 = this.j;
        String r3 = "TAG";
        String r4 = "a";
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("initOmidForAd ", this));
    L6:
        Context r5 = A();
        AdConfig r1 = this.b;
        if (r1 == null) goto L11;
        AdConfig.ViewabilityConfig r2 = r1.getViewability();
        if (r2 == null) goto L11;
        AdConfig.OmidConfig r6 = r2.getOmidConfig();
    L14:
        if (r6 != null) goto L17;
    L19:
        boolean r7 = false;
    L20:
        if (r7 == true) goto L157;
        ta.c.getClass();
        if (Omid.isActive() == false) goto L201;
        boolean r8 = r34 instanceof r9;
        Set<yd> r9 = d(0);
        if (r9 == null) goto L202;
        Iterator r10 = r9.iterator();
    L29:
        if (r10.hasNext() == false) goto L203;
        yd r11 = (yd) r10.next();
        if (3 != r11.a) goto L29;
        String r15 = "macros";
        String r12 = "OMID_VIEWABILITY";
        r10 = r10;
        if ("video" != r11.b.get("creativeType")) goto L104;
        if (r8 == false) goto L104;
        r9 r13 = (r9) r34;
        l5 r14 = this.j;
        if (r14 == null) goto L170;
        Intrinsics.checkNotNullExpressionValue(r4, r3);
        r14.b(r4, Intrinsics.o("initOmidForNativeVideoAd ", this));
    L170:
        l5 r16 = this.j;     // Catch: Exception -> L96
        if (r16 == null) goto L43;
        Intrinsics.checkNotNullExpressionValue(r4, r3);     // Catch: Exception -> L96
        r16.c(r4, "Processing OMID meta data to bootstrap impression tracking for this ad response");     // Catch: Exception -> L96
    L43:
        String r17 = r13.a;     // Catch: Exception -> L96
        boolean r25 = r8;
        String r18 = r13.b;     // Catch: Exception -> L94
        String r26 = r3;
        String r19 = r13.c;     // Catch: Exception -> L92
        String r27 = r4;
        List<p9> r20 = r13.d;     // Catch: Exception -> L90
        List<oe> r110 = r13.e;     // Catch: Exception -> L90
        AdConfig r111 = this.b;     // Catch: Exception -> L90
        Intrinsics.e(r111);     // Catch: Exception -> L90
        ue r21 = new ue(r17, r18, r19, r20, r110, r111.getVastVideo());     // Catch: Exception -> L90
        byte r112 = R();     // Catch: Exception -> L90
        String r22 = S();     // Catch: Exception -> L90
        Intrinsics.e(r22);     // Catch: Exception -> L90
        JSONObject r23 = new JSONObject(r22);     // Catch: Exception -> L90
        AdConfig r24 = this.b;     // Catch: Exception -> L90
        Intrinsics.e(r24);     // Catch: Exception -> L90
        com.inmobi.media.m0 r113 = this.u;     // Catch: Exception -> L90
        if (r113 != null) goto L52;
        HashMap<String, String> r28 = null;
    L53:
        u8 r29 = new u8(r112, r23, r24, r28, r21, this.j);     // Catch: Exception -> L90
        t9 r30 = (t9) r29.n("VIDEO").get(0);     // Catch: Exception -> L90
        if (r5 == null) goto L89;
        ArrayList r31 = new ArrayList();     // Catch: Exception -> L90
        Iterator r32 = r30.s.iterator();     // Catch: Exception -> L90
    L57:
        if (r32.hasNext() == false) goto L71;
        p9 r114 = (p9) r32.next();     // Catch: Exception -> L90
        if (Intrinsics.c("OMID_VIEWABILITY", r114.c) == false) goto L57;
        if ((r114 instanceof oa) == false) goto L57;
        Map r115 = (Map) r11.a(r15, Map.class);     // Catch: Exception -> L90
        b r116 = L;     // Catch: Exception -> L90
        Iterator r117 = r32;
        String r33 = b.a(r116, ((oa) r114).h, r115);     // Catch: Exception -> L90
        String r118 = r15;
        String r119 = ((oa) r114).i;     // Catch: Exception -> L90
        String r120 = b.a(r116, r114.e, r115);     // Catch: Exception -> L90
        if (r2.a(r33) == true) goto L65;
    L68:
        VerificationScriptResource r35 = VerificationScriptResource.createVerificationScriptResourceWithoutParameters(new URL(r120));     // Catch: Exception -> L90
    L67:
        Intrinsics.checkNotNullExpressionValue(r35, "{\n                      …                        }");     // Catch: Exception -> L90
        r31.add(r35);     // Catch: Exception -> L90
        r32 = r117;
        r15 = r118;
        goto L57
    L65:
        if (r2.a(r119) == false) goto L68;
        r35 = VerificationScriptResource.createVerificationScriptResourceWithParameters(r119, new URL(r120), r33);     // Catch: Exception -> L90
        goto L67
    L71:
        if (r31.size() == 0) goto L89;
        o8 r36 = a(r29);     // Catch: Exception -> L90
        if (r36 == null) goto L77;
        r11.b.put("videoSkippable", Boolean.TRUE);     // Catch: Exception -> L90
        r11.b.put("videoSkipOffset", Integer.valueOf(r36.n));     // Catch: Exception -> L90
    L78:
        Map<String, Object> r37 = r11.b;     // Catch: Exception -> L90
        Object r38 = r30.t.get("shouldAutoPlay");     // Catch: Exception -> L90
        if (r38 == null) goto L85;
        r37.put("videoAutoPlay", r38);     // Catch: Exception -> L90
        Map<String, Object> r39 = r11.b;     // Catch: Exception -> L90
        String r40 = this.t.e();     // Catch: Exception -> L90
        String r41 = (String) r11.b.get("creativeType");     // Catch: Exception -> L90
        Intrinsics.checkNotNullParameter(r31, "verificationScriptResources");     // Catch: Exception -> L90
        AdSessionContext r42 = ta.c.a(r31, r40, r41);     // Catch: Exception -> L90
        r39.put("omidAdSession", new na("native_video_ad", ImpressionType.VIEWABLE, r42, false));     // Catch: Exception -> L90
        r11.b.put("deferred", Boolean.TRUE);     // Catch: Exception -> L90
        l5 r43 = this.j;     // Catch: Exception -> L90
        if (r43 == null) goto L89;
        String r44 = r26;
        r4 = r27;
        Intrinsics.checkNotNullExpressionValue(r4, r44);     // Catch: Exception -> L87
        r43.c(r4, "OMID video ad session created and JavaScript resources injected");     // Catch: Exception -> L87
    L103:
        r3 = r44;
    L155:
        r8 = r25;
    L87:
        e = e;
    L98:
        l5 r45 = this.j;
        if (r45 == null) goto L102;
        Intrinsics.checkNotNullExpressionValue(r4, r44);
        r45.b(r4, Intrinsics.o("Setting up impression tracking for OMID Native Video encountered an unexpected error: ", e.getMessage()));
    L102:
        w5.a.a(new g2(e));
        goto L103
    L85:
        r44 = r26;
        r4 = r27;
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Any");     // Catch: Exception -> L87
    L77:
        r11.b.put("videoSkippable", Boolean.FALSE);     // Catch: Exception -> L90
        r11.b.put("videoSkipOffset", 0);     // Catch: Exception -> L90
    L89:
        r10 = r10;
        r8 = r25;
        r3 = r26;
        r4 = r27;
        goto L29
    L52:
        r28 = ha.a.a(r113.h());     // Catch: Exception -> L90
    L90:
        e = e;
        r44 = r26;
        r4 = r27;
    L92:
        e = e;
        r44 = r26;
    L94:
        e = e;
        r44 = r3;
    L96:
        e = e;
        r44 = r3;
        r25 = r8;
    L104:
        r44 = r3;
        r25 = r8;
        String r121 = "macros";
        l5 r122 = this.j;
        if (r122 == null) goto L168;
        Intrinsics.checkNotNullExpressionValue(r4, r44);
        r122.a(r4, Intrinsics.o("initOmidForNativeDisplayAd ", this));
    L168:
        byte r210 = R();     // Catch: Exception -> L146
        String r123 = S();     // Catch: Exception -> L146
        Intrinsics.e(r123);     // Catch: Exception -> L146
        JSONObject r124 = new JSONObject(r123);     // Catch: Exception -> L146
        AdConfig r125 = this.b;     // Catch: Exception -> L146
        Intrinsics.e(r125);     // Catch: Exception -> L146
        com.inmobi.media.m0 r126 = this.u;     // Catch: Exception -> L146
        if (r126 != null) goto L111;
        HashMap<String, String> r310 = null;
    L112:
        o8 r46 = new u8(r210, r124, r125, r310, null, this.j).n("CONTAINER").get(0);     // Catch: Exception -> L146
        if (r5 == null) goto L103;
        ArrayList r127 = new ArrayList();     // Catch: Exception -> L146
        Iterator r47 = r46.s.iterator();     // Catch: Exception -> L146
    L116:
        if (r47.hasNext() == false) goto L132;
        p9 r128 = (p9) r47.next();     // Catch: Exception -> L146
        if (Intrinsics.c(r12, r128.c) == false) goto L116;
        if ((r128 instanceof oa) == false) goto L116;
        String r129 = r121;
        Map r130 = (Map) r11.a(r129, Map.class);     // Catch: Exception -> L146
        Context r131 = r5;
        b r48 = L;     // Catch: Exception -> L144
        String r132 = r12;
        String r49 = b.a(r48, ((oa) r128).h, r130);     // Catch: Exception -> L144
        Iterator r211 = r47;
        String r50 = ((oa) r128).i;     // Catch: Exception -> L144
        String r51 = b.a(r48, r128.e, r130);     // Catch: Exception -> L144
        if (r2.a(r49) == true) goto L126;
    L129:
        VerificationScriptResource r52 = VerificationScriptResource.createVerificationScriptResourceWithoutParameters(new URL(r51));     // Catch: Exception -> L144
    L128:
        Intrinsics.checkNotNullExpressionValue(r52, "{\n                      …                        }");     // Catch: Exception -> L144
        r127.add(r52);     // Catch: Exception -> L144
        r5 = r131;
        r12 = r132;
        r47 = r211;
        r121 = r129;
        goto L116
    L126:
        if (r2.a(r50) == false) goto L129;
        r52 = VerificationScriptResource.createVerificationScriptResourceWithParameters(r50, new URL(r51), r49);     // Catch: Exception -> L144
    L144:
        e = e;
    L149:
        l5 r53 = this.j;
        if (r53 == null) goto L153;
        Intrinsics.checkNotNullExpressionValue(r4, r44);
        r53.b(r4, Intrinsics.o("Setting up impression tracking for OMID Native Display encountered an unexpected error: ", e.getMessage()));
    L153:
        w5.a.a(new g2(e));
    L154:
        r3 = r44;
        r5 = r131;
        goto L155
    L132:
        r131 = r5;
        if (r127.size() == 0) goto L154;
        Map<String, Object> r54 = r11.b;     // Catch: Exception -> L144
        String r55 = this.t.e();     // Catch: Exception -> L144
        String r56 = (String) r11.b.get("creativeType");     // Catch: Exception -> L144
        Intrinsics.checkNotNullParameter(r127, "verificationScriptResources");     // Catch: Exception -> L144
        AdSessionContext r57 = ta.c.a(r127, r55, r56);     // Catch: Exception -> L144
        r54.put("omidAdSession", new na("native_display_ad", ImpressionType.VIEWABLE, r57, false));     // Catch: Exception -> L142
        r11.b.put("deferred", Boolean.TRUE);     // Catch: Exception -> L142
        l5 r58 = this.j;     // Catch: Exception -> L142
        if (r58 == null) goto L154;
        Intrinsics.checkNotNullExpressionValue(r4, r44);     // Catch: Exception -> L142
        r58.c(r4, "OMID video ad session created and JavaScript resources injected");     // Catch: Exception -> L142
    L142:
        e = e;
        goto L149
    L111:
        r310 = ha.a.a(r126.h());     // Catch: Exception -> L146
    L146:
        e = e;
        r131 = r5;
        goto L149
    L203:
        return;
    L202:
        return;
    L201:
        return;
    L157:
        return;
    L17:
        if (r6.isOmidEnabled() == true) goto L19;
        r7 = true;
    L11:
        r6 = null;
        goto L14
    }

    public final void a(com.inmobi.media.e r5, ub r6) {
        if (r5 == null) goto L61;
        AdQualityControl r7 = r5.e();
        if (r7 == null) goto L62;
        if (r6 == null) goto L63;
        com.inmobi.media.f0 r8 = r6.getAdQualityManager();
        if (r8 == null) goto L64;
        Intrinsics.checkNotNullParameter(r7, "adQualityControl");
        l5 r0 = r8.b;
        if (r0 == null) goto L17;
        r0.c("AdQualityManager", "adQuality session setup");
    L17:
        if (r8.a.getEnabled() == true) goto L24;
        l5 r9 = r8.b;
        if (r9 == null) goto L65;
        String r10 = "config kill switch - false. ad quality will skip";
    L22:
        r9.c("AdQualityManager", r10);
        return;
    L65:
        return;
    L24:
        if (r8.c.get() == false) goto L29;
        r9 = r8.b;
        if (r9 == null) goto L66;
        r10 = "session already started. skip";
        goto L22
    L66:
        return;
    L29:
        l5 r1 = r8.b;
        if (r1 == null) goto L33;
        r1.c("AdQualityManager", "verifying control flags");
    L33:
        String r2 = r7.getBeacon();
        boolean r3 = false;
        if (r2 != null) goto L37;
    L42:
        boolean r4 = false;
    L43:
        if (r4 == false) goto L52;
        l5 r11 = r8.b;
        if (r11 == null) goto L48;
        r11.c("AdQualityManager", "no beacon received. aborting...");
    L48:
        com.inmobi.media.c0 r12 = com.inmobi.media.c0.a;
        ScheduledExecutorService r13 = com.inmobi.media.c0.b;
        if (r13 == null) goto L51;
        r12.a(r13);
    L51:
        r8.a();
    L53:
        if (r3 == false) goto L55;
        r8.g = r7;
        return;
    L55:
        r9 = r8.b;
        if (r9 == null) goto L67;
        r10 = "ad quality session is already in progress. skipping...";
        goto L22
    L67:
        return;
    L52:
        r3 = true;
        goto L53
    L37:
        if (r2.length() != 0) goto L39;
        boolean r14 = true;
    L40:
        if (r14 != true) goto L42;
        r4 = true;
        goto L43
    L39:
        r14 = false;
        goto L40
    L64:
        return;
    L63:
        return;
    L62:
        return;
    }

    @Override // com.inmobi.media.te
    @UiThread
    public void a(@NotNull com.inmobi.media.e r7, boolean r8, short r9) {
        Intrinsics.checkNotNullParameter(r7, "ad");
        l5 r10 = this.j;
        if (r10 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r10.a("a", Intrinsics.o("onVastProcessCompleted ", this));
    L6:
        com.inmobi.media.e r11 = t();
        if (r11 != null) goto L10;
    L11:
        r11 = null;
    L12:
        if (r11 != null) goto L14;
        return;
    L14:
        l5 r1 = this.j;
        if (r1 == null) goto L18;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r1.a("a", Intrinsics.o("Vast processing completed for ad with impressionId : ", r11.s()));
    L18:
        String r2 = r11.u();
        int r3 = r2.hashCode();
        if (r3 == (-1084172778)) goto L32;
        if (r3 == 3213227) goto L29;
        if (r3 == 1236050372) goto L26;
    L33:
        l5 r12 = this.j;
        if (r12 == null) goto L38;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r12.b("a", Intrinsics.o("Can not handle fallback for", r11.u()));
    L38:
        throw new IllegalStateException(Intrinsics.o("Can not handle fallback for markup type: ", r11.u()));
    L26:
        if (r2.equals("htmlUrl") == false) goto L33;
        return;
    L29:
        if (r2.equals("html") == false) goto L33;
        return;
    L32:
        if (r2.equals("inmobiJson") == false) goto L33;
        if (this.a != 2) goto L50;
        com.inmobi.media.m0 r13 = this.u;
        if (r13 == null) goto L50;
        r13.a(r7);
        com.inmobi.media.n0 r14 = w();
        String r4 = r13.k();
        r14.getClass();
        Intrinsics.checkNotNullParameter(r7, "primaryAd");
        Intrinsics.checkNotNullParameter(r4, "clientReqId");
        Set<pb> r5 = r7.y();
        if (r5.isEmpty() == false) goto L46;
        r14.a.a(r14.c, true, 0);
        return;
    L46:
        String r6 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(r6, "randomUUID().toString()");
        com.inmobi.media.g r15 = new com.inmobi.media.g(r6, r4, r5, r14.g, null);
        String r16 = r7.f();
        if (r16 == null) goto L59;
        c1.a.a(r15, r16);
        return;
    L59:
        return;
    L50:
        l5 r17 = this.j;
        if (r17 == null) goto L60;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r17.b("a", "Found inconsistent state after vast processing");
        return;
    L60:
        return;
    L10:
        if (b0() == false) goto L12;
        goto L11
    }

    public final void a(@NotNull l5 r3) {
        Intrinsics.checkNotNullParameter(r3, "logger");
        this.j = r3;
        com.inmobi.media.n0 r1 = w();
        r1.getClass();
        Intrinsics.checkNotNullParameter(r3, "logger");
        r1.f = r3;
        com.inmobi.media.r r2 = this.D;
        r2.getClass();
        Intrinsics.checkNotNullParameter(r3, "logger");
        r2.f = r3;
    }

    @UiThread
    public void a(@NotNull com.inmobi.media.m0 r13) {
        Intrinsics.checkNotNullParameter(r13, "adSet");
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("handleAdFetchSuccessful ", this));
    L7:
        if (this.a != 1) goto L41;
        this.u = r13;
        int r1 = 0;
        if (r13 != null) goto L11;
        boolean r4 = false;
    L12:
        this.A = r4;
        com.inmobi.media.m0 r5 = this.u;
        if (r5 == null) goto L19;
        LinkedList<com.inmobi.media.e> r6 = r5.f();
        if (r6 == null) goto L19;
        r1 = r6.size();
    L19:
        this.g = new ArrayList(r1);
        com.inmobi.media.m0 r2 = this.u;
        if (r2 == null) goto L29;
        LinkedList<com.inmobi.media.e> r3 = r2.f();
        if (r3 == null) goto L29;
        Iterator<T> r7 = r3.iterator();
    L27:
        if (r7.hasNext() == false) goto L29;
        com.inmobi.media.e r8 = (com.inmobi.media.e) r7.next();
        this.g.add(null);
    L29:
        com.inmobi.media.e r9 = r13.p();
        if (r9 != null) goto L36;
        l5 r14 = this.j;
        if (r14 == null) goto L35;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r14.b("a", "top ad is null. failed.");
    L35:
        InMobiAdRequestStatus r15 = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR);
        short r10 = 2119;
    L46:
        b(r15, true, r10);
        return;
    L36:
        l5 r11 = this.j;
        if (r11 == null) goto L40;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r11.c("a", "starting executor. parsing ad response");
    L40:
        this.C.a(hashCode(), new ab(this, r9, r13, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), this.j));
        return;
    L11:
        r4 = r13.n();
        goto L12
    L41:
        l5 r16 = this.j;
        if (r16 == null) goto L45;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r16.b("a", Intrinsics.o("incorrect state - ", Byte.valueOf(this.a)));
    L45:
        r15 = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR);
        r10 = 2118;
        goto L46
    }

    public final void a(@Nullable ma r1) {
        this.s = r1;
    }

    @Override // com.inmobi.media.wb
    public void a(@NotNull final od r5) {
        Intrinsics.checkNotNullParameter(r5, "telemetryOnAdImpression");
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("onImpressionFiredFromTemplate ", this));
    L6:
        r5.b("imraid_impressionFired");
        if (this.o == false) goto L9;
    L20:
        r5.b();
        return;
    L9:
        if (A() == null) goto L20;
        l5 r1 = this.j;
        if (r1 == null) goto L15;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r1.c("a", "onImpressionFiredFromTemplate");
    L15:
        Handler r2 = this.l;
        if (r2 == null) goto L22;
        r2.post(new com.inmobi.ads.controllers.g(this, r5));
        return;
    }

    @Override // com.inmobi.media.y
    public void a(@NotNull ub r2, @Nullable Context r3) {
        Intrinsics.checkNotNullParameter(r2, "renderView");
        l5 r4 = this.j;
        if (r4 == null) goto L7;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r4.a("a", Intrinsics.o("closeCurrentPodAd ", this));
        return;
    }

    @Override // com.inmobi.media.wb
    public void a(@NotNull final ub r5, final short r6) {
        Intrinsics.checkNotNullParameter(r5, "renderView");
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("onRenderViewError ", this));
    L7:
        if (this.o == false) goto L9;
        return;
    L9:
        if (A() == null) goto L26;
        Handler r1 = this.l;     // Catch: Exception -> L16
        if (r1 == null) goto L25;
        r1.post(new com.inmobi.ads.controllers.j(this, r5, r6));     // Catch: Exception -> L16
        return;
    L25:
        return;
    L16:
        e = move-exception;
        l5 r7 = this.j;
        if (r7 == null) goto L28;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r7.b("a", Intrinsics.o("Loading ad markup into container encountered an unexpected error: ", e.getMessage()));
        return;
    L28:
        return;
    }

    @UiThread
    public final void a(@NotNull com.inmobi.media.x r8, @NotNull InMobiAdRequestStatus r9, short r10) {
        Intrinsics.checkNotNullParameter(r8, "placement");
        Intrinsics.checkNotNullParameter(r9, "requestStatus");
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.c("a", Intrinsics.o("onAdFetchFailed ", this));
    L7:
        if (this.o == false) goto L9;
    L51:
        l5 r11 = this.j;
        if (r11 == null) goto L62;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r11.b("a", "callback ignored - isDestroyed - " + this.o + " context - " + A() + " state- " + this.a);
        return;
    L62:
        return;
    L9:
        if (A() == null) goto L51;
        if (this.a == 3) goto L51;
        l5 r1 = this.j;
        if (r1 == null) goto L56;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r1.a("a", Intrinsics.o("handleMarkupFetchFailure ", this));
    L56:
    L44:
        e = move-exception;
        l5 r12 = this.j;
        if (r12 == null) goto L49;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r12.a("a", "onAdFetchFailed with error: ", e);
    L49:
        w5.a.a(new g2(e));
        return;
    L18:
        if (Intrinsics.c(this.t, r8) == true) goto L20;
        return;
    L20:
        if (this.a != 1) goto L58;
        l5 r2 = this.j;     // Catch: Exception -> L44
        if (r2 == null) goto L25;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");     // Catch: Exception -> L44
        r2.b("a", "Failed to fetch ad for placement id: " + r8 + ", reason - " + r9.getMessage());     // Catch: Exception -> L44
    L25:
        String r13 = Intrinsics.o("MarkupFetch failed reason is: ", r9.getMessage());     // Catch: Exception -> L44
        l5 r3 = this.j;     // Catch: Exception -> L44
        if (r3 == null) goto L29;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");     // Catch: Exception -> L44
        r3.b("a", r13);     // Catch: Exception -> L44
    L29:
        l5 r14 = this.j;     // Catch: Exception -> L44
        if (r14 == null) goto L33;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");     // Catch: Exception -> L44
        r14.e("a", "AdUnit " + this + " state - FAILED");     // Catch: Exception -> L44
    L33:
        d((byte) 3);     // Catch: Exception -> L44
        c((byte) 1);     // Catch: Exception -> L44
        if (r10 == 0) goto L36;
        a(r10);     // Catch: Exception -> L44
    L36:
        AbstractC0556a r15 = y();     // Catch: Exception -> L44
        if (r15 != null) goto L42;
        l5 r16 = this.j;     // Catch: Exception -> L44
        if (r16 == null) goto L59;
        r16.a();     // Catch: Exception -> L44
        return;
    L59:
        return;
    L42:
        r15.a(r9);     // Catch: Exception -> L44
        return;
    }

    @UiThread
    public void a(@NotNull com.inmobi.media.x r5, boolean r6) {
        Intrinsics.checkNotNullParameter(r5, "placement");
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("handleAssetAvailabilityChanged ", this));
    L6:
        l5 r1 = this.j;
        if (r1 == null) goto L11;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r1.c("a", "Asset availability changed (" + r6 + ") for placement ID (" + r5 + ')');
        return;
    }

    @Override // com.inmobi.media.n0.a
    @UiThread
    public void a(@NotNull com.inmobi.media.x r4, boolean r5, short r6) {
        Intrinsics.checkNotNullParameter(r4, "placement");
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.c("a", Intrinsics.o("onAssetAvailabilityChanged ", this));
    L7:
        if (this.o == false) goto L9;
        return;
    L9:
        if (A() == null) goto L16;
        if (r6 == 0) goto L13;
        b(r6);
    L13:
        a(r4, r5);
        return;
    }

    @Override // com.inmobi.media.y
    @WorkerThread
    public void a(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "podAdContext");
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("setPodAdContext ", this));
    L7:
        if (this.A == false) goto L10;
        this.B = r4;
        return;
    }

    @Override // com.inmobi.media.c2
    public void a(@NotNull String r4, @Nullable String r5) {
        Intrinsics.checkNotNullParameter(r4, "blob");
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("saveBlob ", this));
    L6:
        this.C.a(hashCode(), new l(r5, r4, this));
    }

    @Override // com.inmobi.media.c2
    public void a(@NotNull String r10, @NotNull String r11, @NotNull d2 r12, @Nullable String r13) {
        Intrinsics.checkNotNullParameter(r10, "jsCallbackNamespace");
        Intrinsics.checkNotNullParameter(r11, "callback");
        Intrinsics.checkNotNullParameter(r12, "receiver");
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("getBlob ", this));
    L6:
        this.C.a(hashCode(), new d(r13, r12, r10, r11, this));
    }

    @Override // com.inmobi.media.nd
    public void a(@NotNull String r6, @NotNull Map<String, Object> r7) {
        Intrinsics.checkNotNullParameter(r6, "eventType");
        Intrinsics.checkNotNullParameter(r7, "kv");
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", "onTelemetryEvent " + this + " adState=" + this.a);
    L7:
        if (this.a == 3) goto L51;
        l5 r1 = this.j;
        if (r1 == null) goto L13;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r1.a("a", Intrinsics.o("addRetryCountToTelemetryEvent event - ", r6));
    L13:
        switch(r6.hashCode()) {
            case -1959333523: goto L31;
            case 167123846: goto L28;
            case 885222501: goto L25;
            case 925075267: goto L22;
            case 1881615718: goto L19;
            case 1925668903: goto L16;
            default: goto L38;
        };
    L16:
        if (r6.equals("ServerNoFill") == false) goto L38;
    L33:
        h6 r2 = this.E;
        if (r2 == null) goto L38;
        r7.put("retryCount", Integer.valueOf(r2.b));
        goto L38
    L19:
        if (r6.equals("AdLoadFailed") == true) goto L33;
    L22:
        if (r6.equals("AdLoadSuccessful") == true) goto L33;
    L25:
        if (r6.equals("ServerError") == true) goto L33;
    L28:
        if (r6.equals("ServerFill") == true) goto L33;
    L31:
        if (r6.equals("RenderSuccess") == true) goto L33;
    L38:
        if (Intrinsics.c(r6, "ServerFill") == false) goto L40;
        boolean r3 = true;
    L41:
        if (r3 == false) goto L49;
        com.inmobi.media.e r4 = B();
        if (r4 == null) goto L49;
        String r5 = r4.p();
        if (r5 == null) goto L49;
        r7.put("creativeType", r5);
    L49:
        c(r6, r7);
        return;
    L40:
        r3 = Intrinsics.c(r6, "ServerError");
        goto L41
    }

    public final void a(@NotNull WeakReference<AbstractC0556a> r6, short r7, @NotNull InMobiAdRequestStatus r8) {
        Intrinsics.checkNotNullParameter(r6, "listenerWeakReference");
        Intrinsics.checkNotNullParameter(r8, "status");
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.c("a", Intrinsics.o("onLoadAdMarkupFailed ", this));
    L6:
        d((byte) 3);
        l5 r1 = this.j;
        if (r1 == null) goto L10;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r1.e("a", "AdUnit " + this + " state - FAILED");
    L10:
        c((byte) 1);
        if (this.o == false) goto L17;
        l5 r9 = this.j;
        if (r9 == null) goto L28;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r9.b("a", "AdUnit destroyed while onLoadAdMarkupFailed");
        return;
    L28:
        return;
    L17:
        AbstractC0556a r10 = r6.get();
        if (r10 != null) goto L20;
        l5 r11 = this.j;
        if (r11 == null) goto L31;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r11.b("a", "Listener was garbage collected.Unable to give callback");
        return;
    L31:
        return;
    L20:
        if (Intrinsics.c("int", x()) == false) goto L22;
        a(r10, r7);
        return;
    L22:
        b(r7);
        r10.a(this, r8);
    }

    @Override // com.inmobi.media.wb
    public void a(@NotNull HashMap<Object, Object> r5) {
        Intrinsics.checkNotNullParameter(r5, "params");
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("onAdInteraction ", this));
    L7:
        if (this.o == false) goto L9;
        return;
    L9:
        if (A() == null) goto L21;
        l5 r1 = this.j;
        if (r1 == null) goto L15;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r1.c("a", Intrinsics.o("Ad interaction. Params: ", r5));
    L15:
        AbstractC0556a r2 = y();
        if (r2 == null) goto L22;
        r2.a(r5);
        return;
    L22:
        return;
    }

    public final void a(Map<String, Object> r4) {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("constructTelemetryPayload ", this));
    L6:
        r4.put("adType", x());
        r4.put("networkType", u3.q());
        r4.put("plId", Long.valueOf(this.t.l()));
        String r1 = this.t.m();
        if (r1 == null) goto L11;
        r4.put("plType", r1);
        return;
    }

    public final void a(@NotNull TreeSet<Integer> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.z = r2;
    }

    public final void a(@NotNull final Function0<Unit> r7, @NotNull final Function1<? super g4, Unit> r8) {
        Intrinsics.checkNotNullParameter(r7, "onSuccess");
        Intrinsics.checkNotNullParameter(r8, "onMaxRetryReached");
        l5 r0 = this.j;
        com.inmobi.media.d r1 = null;
        if (r0 == null) goto L10;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        h6 r4 = this.E;
        if (r4 != null) goto L8;
        Integer r5 = null;
    L9:
        r0.a("a", Intrinsics.o("loadWithRetry ", r5));
        goto L10
    L8:
        r5 = Integer.valueOf(r4.b);
    L10:
        h6 r2 = this.E;
        if (r2 == null) goto L21;
        g4 r3 = ha.a.a();
        if (r3 != null) goto L16;
        r1 = za.a;
        goto L21
    L16:
        int r6 = r2.b + 1;
        r2.b = r6;
        if (r6 < r2.a.b) goto L19;
        r1 = new t7(r3);
        goto L21
    L19:
        r1 = nb.a;
    L21:
        if ((r1 instanceof t7) == false) goto L24;
        r8.invoke(((t7) r1).a);
        return;
    L24:
        if ((r1 instanceof za) == false) goto L32;
        l5 r9 = this.j;
        if (r9 == null) goto L30;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        String r10 = "load with retry success";
    L29:
        r9.a("a", r10);
    L30:
        r7.invoke();
        return;
    L32:
        if ((r1 instanceof nb) == false) goto L42;
        l5 r11 = this.j;
        if (r11 == null) goto L37;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r11.a("a", "load failed, retrying");
    L37:
        Handler r12 = this.G;
        Runnable r13 = new com.inmobi.ads.controllers.i(this, r7, r8);
        b8 r14 = this.F;
        if (r14 != null) goto L40;
        long r15 = 1000;
    L41:
        r12.postDelayed(r13, r15);
        return;
    L40:
        r15 = r14.a;
        goto L41
    L42:
        if (r1 != null) goto L50;
        r9 = this.j;
        if (r9 == null) goto L30;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r10 = "shouldProceedToLoad result null. starting as if we have internet.";
        goto L29
    }

    public final void a(@NotNull final JSONObject r4) {
        Intrinsics.checkNotNullParameter(r4, "responseJson");
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("onAuctionClosed ", this));
    L6:
        new Handler(Looper.getMainLooper()).post(new com.inmobi.ads.controllers.l(this, r4));
    }

    public final void a(short r4) {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("submitAdLoadDroppedAtSDK ", this));
    L6:
        HashMap r1 = new HashMap();
        r1.put("errorCode", Short.valueOf(r4));
        a(r1);
        c("AdLoadDroppedAtSDK", r1);
    }

    @UiThread
    public void a(boolean r5, @NotNull InMobiAdRequestStatus r6) {
        Intrinsics.checkNotNullParameter(r6, "status");
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("onDidParseAfterFetch ", this));
    L6:
        if (r5 == false) goto L16;
        l5 r7 = this.j;
        if (r7 == null) goto L11;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r7.c("a", "Ad fetch successful");
    L11:
        l5 r8 = this.j;
        if (r8 == null) goto L15;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r8.e("a", "AdUnit " + this + " state - AVAILABLE");
    L15:
        d((byte) 2);
        return;
    L16:
        l5 r9 = this.j;
        if (r9 == null) goto L20;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r9.b("a", "onComplete parse success");
    L20:
        b(r6, true, 0);
    }

    public final void a(boolean r17, @Nullable ub r18) {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.c("a", Intrinsics.o("omidSessionForHtmlMarkup ", this));
    L6:
        AdConfig r1 = this.b;
        if (r1 == null) goto L11;
        AdConfig.ViewabilityConfig r2 = r1.getViewability();
        if (r2 == null) goto L11;
        AdConfig.OmidConfig r3 = r2.getOmidConfig();
    L13:
        if (r3 != null) goto L16;
    L18:
        boolean r4 = false;
    L19:
        if (r4 == true) goto L54;
        ta.c.getClass();
        if (Omid.isActive() == false) goto L71;
        Set<yd> r5 = d(this.g.indexOf(r18));
        if (r5 == null) goto L72;
        Iterator<T> r14 = r5.iterator();
    L28:
        if (r14.hasNext() == false) goto L73;
        yd r6 = (yd) r14.next();
        if (3 != r6.a) goto L28;
        String r7 = (String) r6.a("creativeType", String.class);     // Catch: Exception -> L48
        String r12 = (String) r6.a("customReferenceData", String.class);     // Catch: Exception -> L48
        Boolean r8 = (Boolean) r6.a("isolateVerificationScripts", Boolean.class);     // Catch: Exception -> L48
        Byte r9 = (Byte) r6.a("impressionType", Byte.class);     // Catch: Exception -> L48
        if (r7 == null) goto L36;
        if (r8 == null) goto L36;
        if (r9 == null) goto L36;
        com.inmobi.media.k0 r10 = qa.h.a(r7, r18, r8.booleanValue(), Q().e(), r9.byteValue(), r12);     // Catch: Exception -> L48
    L37:
        if (r10 != null) goto L38;
        l5 r11 = this.j;     // Catch: Exception -> L48
        if (r11 == null) goto L28;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");     // Catch: Exception -> L48
        String r13 = "Ignoring IAB meta data for this ad markup";
    L42:
        r11.c("a", r13);     // Catch: Exception -> L48
        goto L28
    L38:
        r6.b.put("omidAdSession", r10);     // Catch: Exception -> L48
        r6.b.put("deferred", Boolean.valueOf(r17));     // Catch: Exception -> L48
        r11 = this.j;     // Catch: Exception -> L48
        if (r11 == null) goto L28;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");     // Catch: Exception -> L48
        r13 = "OMID ad session created and WebView container registered with OMID";
    L36:
        r10 = null;
    L48:
        e = move-exception;
        l5 r15 = this.j;
        if (r15 == null) goto L53;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r15.b("a", Intrinsics.o("Setting up impression tracking for IAB encountered an unexpected error: ", e.getMessage()));
    L53:
        w5.a.a(new g2(e));
        goto L28
    L73:
        return;
    L72:
        return;
    L71:
        return;
    L54:
        return;
    L16:
        if (r3.isOmidEnabled() == true) goto L18;
        r4 = true;
    L11:
        r3 = null;
        goto L13
    }

    @UiThread
    public final void a(boolean r6, short r7) {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.b("a", "handleAdShowFailure " + this + " errorCode - " + r7);
    L6:
        if (r6 == false) goto L12;
        l5 r8 = this.j;
        if (r8 == null) goto L11;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r8.e("a", "AdUnit " + this + " state - FAILED");
    L11:
        d((byte) 3);
        c((byte) 4);
    L12:
        AbstractC0556a r9 = y();
        if (r9 == null) goto L16;
        r9.d();
    L16:
        if (r7 == 0) goto L19;
        c(r7);
        return;
    }

    @UiThread
    public void a(@Nullable byte[] r6) {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("load response ", this));
    L6:
        com.inmobi.media.p0 r1 = this.I;
        r1.getClass();
        r1.c = SystemClock.elapsedRealtime();
        com.inmobi.media.p0 r2 = this.I;
        r2.getClass();
        r2.h = SystemClock.elapsedRealtime();
        if (d0() == false) goto L14;
        l5 r7 = this.j;
        if (r7 == null) goto L42;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r7.c("a", "isBlockingStateForLoadWithResponse - blocking");
        return;
    L42:
        return;
    L14:
        if (r6 != null) goto L16;
    L37:
        b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INVALID_RESPONSE_IN_LOAD), true, 2143);
        l5 r8 = this.j;
        if (r8 == null) goto L44;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r8.c("a", "null response. failing");
        return;
    L44:
        return;
    L16:
        if (r6.length != 0) goto L18;
        boolean r3 = true;
    L19:
        if (r3 == true) goto L37;
        if (this.s != null) goto L24;
        this.s = new ma(this);
    L24:
        j r4 = new j(this, r6);
        if (t0() == false) goto L31;
        l5 r9 = this.j;
        if (r9 == null) goto L30;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r9.c("a", "skipping internet check on load(byte[])");
    L30:
        r4.invoke();
        return;
    L31:
        l5 r10 = this.j;
        if (r10 == null) goto L35;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r10.c("a", "starting load with retry");
    L35:
        a(r4, new i(this));
        return;
    L18:
        r3 = false;
        goto L19
    }

    @SuppressLint({"SwitchIntDef"})
    @VisibleForTesting
    public final boolean a(@Nullable AbstractC0556a r5, long r6) {
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("isBlockingStateForGetSignals ", this));
    L7:
        if (this.r == false) goto L14;
        p7.a((byte) 2, "InMobi", "getSignals() call is already in progress. Please wait for its execution to get complete");
        l5 r7 = this.j;
        if (r7 == null) goto L12;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r7.b("a", "getSignals() call is already in progress. Please wait for its execution to get complete");
    L12:
        return true;
    L14:
        if (l0() == false) goto L20;
        if (r5 == null) goto L18;
        r5.b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.MISSING_REQUIRED_DEPENDENCIES));
    L18:
        a(2007, r6);
        return true;
    L20:
        return false;
    }

    public boolean a(@NonNull @NotNull com.inmobi.media.e r24, int r25, boolean r26) {
        Intrinsics.checkNotNullParameter(r24, "ad");
        l5 r9 = this.j;
        if (r9 == null) goto L180;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r9.a("a", "didParseAdResponseAndExtractData " + this + " - index - " + r25);
    L180:
        JSONObject r15 = r24.c();     // Catch: IllegalArgumentException -> L148 JSONException -> L159
        if (Intrinsics.c("unknown", r24.u()) == false) goto L16;
        l5 r0 = this.j;     // Catch: IllegalArgumentException -> L148 JSONException -> L159
        if (r0 == null) goto L13;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");     // Catch: IllegalArgumentException -> L148 JSONException -> L159
        r0.b("a", "unknown markup type. fail");     // Catch: IllegalArgumentException -> L148 JSONException -> L159
    L13:
        if (r26 == false) goto L15;
        HashMap r1 = new HashMap();     // Catch: IllegalArgumentException -> L148 JSONException -> L159
        r1.put("errorCode", (short) 2163);     // Catch: IllegalArgumentException -> L148 JSONException -> L159
        c(r1);     // Catch: IllegalArgumentException -> L148 JSONException -> L159
    L15:
        return false;
    L16:
        String r16 = r24.x();     // Catch: IllegalArgumentException -> L148 JSONException -> L159
        if (r16.length() <= 0) goto L19;
        boolean r12 = true;
    L20:
        if (r12 == false) goto L140;
        long r14 = this.I.f;     // Catch: IllegalArgumentException -> L148 JSONException -> L159
        ScheduledExecutorService r13 = me.a;     // Catch: IllegalArgumentException -> L148 JSONException -> L159
        r24.f(kotlin.text.h.J(r16, "@__imm_aft@", String.valueOf(SystemClock.elapsedRealtime() - r14), false, 4, null));     // Catch: IllegalArgumentException -> L148 JSONException -> L159
        l5 r2 = this.j;     // Catch: IllegalArgumentException -> L148 JSONException -> L159
        if (r2 == null) goto L25;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");     // Catch: IllegalArgumentException -> L148 JSONException -> L159
        r2.c("a", "parsing of pub content success");     // Catch: IllegalArgumentException -> L148 JSONException -> L159
    L25:
        final Context r3 = vc.d();     // Catch: IllegalArgumentException -> L148 JSONException -> L159
        HashMap<Integer, Set<yd>> r17 = this.i;     // Catch: IllegalArgumentException -> L148 JSONException -> L159
        Intrinsics.e(r17);     // Catch: IllegalArgumentException -> L148 JSONException -> L159
        if (r17.get(Integer.valueOf(r25)) != null) goto L28;
        HashMap<Integer, Set<yd>> r18 = this.i;     // Catch: IllegalArgumentException -> L148 JSONException -> L159
        Intrinsics.e(r18);     // Catch: IllegalArgumentException -> L148 JSONException -> L159
        r18.put(Integer.valueOf(r25), new HashSet());     // Catch: IllegalArgumentException -> L148 JSONException -> L159
    L28:
        HashMap<Integer, Set<yd>> r19 = this.i;     // Catch: IllegalArgumentException -> L148 JSONException -> L159
        Intrinsics.e(r19);     // Catch: IllegalArgumentException -> L148 JSONException -> L159
        Set<yd> r110 = r19.get(Integer.valueOf(r25));     // Catch: IllegalArgumentException -> L148 JSONException -> L159
        if (r110 == null) goto L139;
        if (r110.isEmpty() == false) goto L139;
        l5 r111 = this.j;     // Catch: IllegalArgumentException -> L148 JSONException -> L159
        if (r111 == null) goto L36;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");     // Catch: IllegalArgumentException -> L148 JSONException -> L159
        r111.a("a", "empty trackers");     // Catch: IllegalArgumentException -> L148 JSONException -> L159
    L36:
        AdConfig r112 = this.b;     // Catch: IllegalArgumentException -> L148 JSONException -> L159
        if (r112 == null) goto L44;
        AdConfig.ViewabilityConfig r113 = r112.getViewability();     // Catch: IllegalArgumentException -> L148 JSONException -> L159
        if (r113 == null) goto L44;
        AdConfig.OmidConfig r114 = r113.getOmidConfig();     // Catch: IllegalArgumentException -> L148 JSONException -> L159
        if (r114 == null) goto L44;
        Boolean r115 = Boolean.valueOf(r114.isOmidEnabled());     // Catch: IllegalArgumentException -> L148 JSONException -> L159
    L46:
        l5 r116 = this.j;     // Catch: IllegalArgumentException -> L148 JSONException -> L159
        if (r116 == null) goto L51;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");     // Catch: IllegalArgumentException -> L148 JSONException -> L159
        r116.a("a", Intrinsics.o("OMID enable - ", r115));     // Catch: IllegalArgumentException -> L148 JSONException -> L159
    L51:
        if (Intrinsics.c(r115, Boolean.TRUE) == true) goto L53;
        JSONObject r117 = r15;
    L91:
        if (r117 != null) goto L94;
    L96:
        boolean r4 = false;
    L97:
        if (r4 == false) goto L122;
        l5 r5 = this.j;     // Catch: IllegalArgumentException -> L148 JSONException -> L159
        if (r5 == null) goto L102;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");     // Catch: IllegalArgumentException -> L148 JSONException -> L159
        r5.a("a", "checking viewability info");     // Catch: IllegalArgumentException -> L148 JSONException -> L159
    L102:
        JSONArray r6 = r117.getJSONArray("viewability");     // Catch: IllegalArgumentException -> L148 JSONException -> L159
        Intrinsics.checkNotNullExpressionValue(r6, "jsonObject.getJSONArray(KEY_VIEWABILITY)");     // Catch: IllegalArgumentException -> L148 JSONException -> L159
        Map<String, Object> r7 = a(r6);     // Catch: IllegalArgumentException -> L148 JSONException -> L159
        if (r7 != null) goto L105;
    L108:
        boolean r8 = true;
    L109:
        if (r8 == true) goto L122;
        l5 r10 = this.j;     // Catch: IllegalArgumentException -> L148 JSONException -> L159
        if (r10 == null) goto L114;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");     // Catch: IllegalArgumentException -> L148 JSONException -> L159
        r10.a("a", "checking for inmobi trackers");     // Catch: IllegalArgumentException -> L148 JSONException -> L159
    L114:
        yd r11 = new yd((byte) 2);     // Catch: IllegalArgumentException -> L148 JSONException -> L159
        if ((r7 instanceof HashMap) == false) goto L117;
        HashMap r20 = (HashMap) r7;     // Catch: IllegalArgumentException -> L148 JSONException -> L159
    L118:
        if (r20 != null) goto L120;
        r20 = new HashMap();     // Catch: IllegalArgumentException -> L148 JSONException -> L159
    L120:
        r11.b = r20;     // Catch: IllegalArgumentException -> L148 JSONException -> L159
        r110.add(r11);     // Catch: IllegalArgumentException -> L148 JSONException -> L159
        goto L122
    L117:
        r20 = null;
        goto L118
    L105:
        if (r7.isEmpty() == true) goto L108;
        r8 = false;
    L122:
        if (r117 != null) goto L125;
    L127:
        boolean r21 = false;
    L128:
        if (r21 == false) goto L139;
        if (Intrinsics.c("web", r117.getString("tracking")) == false) goto L139;
        this.k = 0;     // Catch: IllegalArgumentException -> L134 JSONException -> L136
    L134:
        e = e;
    L150:
        l5 r22 = this.j;
        if (r22 == null) goto L154;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r22.a("a", "Invalid Base64 encoding in received ad.", e);
    L154:
        w5.a.a(new g2(e));
        if (r26 == false) goto L172;
        HashMap r23 = new HashMap();
        r23.put("errorCode", (short) 2121);
        String r27 = e.getMessage();
        if (r27 == null) goto L171;
    L170:
        r23.put("reason", r27);
    L171:
        c(r23);
    L172:
        boolean r118 = false;
    L173:
        l5 r28 = this.j;
        if (r28 == null) goto L177;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r28.c("a", Intrinsics.o("Parsing result - ", Boolean.valueOf(r118)));
    L177:
        return r118;
    L136:
        e = e;
    L161:
        l5 r29 = this.j;
        if (r29 == null) goto L165;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r29.a("a", "Exception while parsing received ad.", e);
    L165:
        w5.a.a(new g2(e));
        if (r26 == false) goto L172;
        r23 = new HashMap();
        r23.put("errorCode", (short) 2120);
        r27 = e.getMessage();
        if (r27 != null) goto L170;
    L125:
        if (r117.has("tracking") != true) goto L127;
        r21 = true;
        goto L128
    L94:
        if (r117.has("viewability") != true) goto L96;
        r4 = true;
        goto L97
    L53:
        if (r15 != null) goto L55;
        String r119 = "unknown";
        r117 = r15;
    L59:
        boolean r30 = false;
    L60:
        if (r30 == false) goto L91;
        l5 r31 = this.j;     // Catch: IllegalArgumentException -> L148 JSONException -> L159
        if (r31 == null) goto L65;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");     // Catch: IllegalArgumentException -> L148 JSONException -> L159
        r31.a("a", "checking meta info");     // Catch: IllegalArgumentException -> L148 JSONException -> L159
    L65:
        JSONObject r32 = r117.getJSONObject("metaInfo");     // Catch: IllegalArgumentException -> L148 JSONException -> L159
        if (r32.has("omsdkInfo") == false) goto L91;
        l5 r120 = this.j;     // Catch: IllegalArgumentException -> L148 JSONException -> L159
        if (r120 == null) goto L71;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");     // Catch: IllegalArgumentException -> L148 JSONException -> L159
        r120.a("a", "checking OMSDK meta info");     // Catch: IllegalArgumentException -> L148 JSONException -> L159
    L71:
        JSONObject r33 = r32.getJSONObject("omsdkInfo");     // Catch: IllegalArgumentException -> L148 JSONException -> L159
        if (r33.has("omidEnabled") == false) goto L91;
        if (r33.getBoolean("omidEnabled") == false) goto L91;
        if (r32.has("creativeType") == false) goto L78;
        String r121 = r32.getString("creativeType");     // Catch: IllegalArgumentException -> L148 JSONException -> L159
    L79:
        Handler r34 = this.l;     // Catch: IllegalArgumentException -> L148 JSONException -> L159
        if (r34 == null) goto L83;
        r34.post(new com.inmobi.ads.controllers.k(r3, this));     // Catch: IllegalArgumentException -> L148 JSONException -> L159
    L83:
        yd r35 = new yd((byte) 3);     // Catch: IllegalArgumentException -> L148 JSONException -> L159
        boolean r122 = r33.optBoolean("isolateVerificationScripts");     // Catch: IllegalArgumentException -> L148 JSONException -> L159
        String r36 = r33.optString("customReferenceData");     // Catch: IllegalArgumentException -> L148 JSONException -> L159
        JSONObject r210 = r33.optJSONObject("macros");     // Catch: IllegalArgumentException -> L148 JSONException -> L159
        byte r37 = (byte) r33.optInt("impressionType");     // Catch: IllegalArgumentException -> L148 JSONException -> L159
        c r123 = c.a;     // Catch: IllegalArgumentException -> L148 JSONException -> L159
        Intrinsics.e(r121);     // Catch: IllegalArgumentException -> L148 JSONException -> L159
        Intrinsics.checkNotNullExpressionValue(r36, "customReferenceData");     // Catch: IllegalArgumentException -> L148 JSONException -> L159
        r35.b = (HashMap) r123.a(r121, r36, r122, r210, r37);     // Catch: IllegalArgumentException -> L148 JSONException -> L159
        l5 r38 = this.j;     // Catch: IllegalArgumentException -> L148 JSONException -> L159
        if (r38 == null) goto L87;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");     // Catch: IllegalArgumentException -> L148 JSONException -> L159
        r38.a("a", Intrinsics.o("Read out OMID params: ", r35.b));     // Catch: IllegalArgumentException -> L148 JSONException -> L159
    L87:
        r110.add(r35);     // Catch: IllegalArgumentException -> L148 JSONException -> L159
        goto L91
    L78:
        r121 = r119;
        goto L79
    L55:
        r117 = r15;
        r119 = "unknown";
        if (r117.has("metaInfo") != true) goto L59;
        r30 = true;
    L44:
        r115 = null;
    L139:
        r118 = true;
        goto L173
    L140:
        l5 r39 = this.j;     // Catch: IllegalArgumentException -> L148 JSONException -> L159
        if (r39 == null) goto L144;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");     // Catch: IllegalArgumentException -> L148 JSONException -> L159
        r39.c("a", "empty punContent - fail");     // Catch: IllegalArgumentException -> L148 JSONException -> L159
    L144:
        if (r26 == false) goto L181;
        HashMap r40 = new HashMap();     // Catch: IllegalArgumentException -> L148 JSONException -> L159
        r40.put("errorCode", (short) 2162);     // Catch: IllegalArgumentException -> L148 JSONException -> L159
        c(r40);     // Catch: IllegalArgumentException -> L148 JSONException -> L159
        return false;
    L181:
        return false;
    L19:
        r12 = false;
    L148:
        e = e;
    L159:
        e = e;
        goto L161
    }

    public final void a0() {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("handleInterActive ", this));
    L6:
        this.C.a(hashCode(), new e(this));
    }

    @Override // com.inmobi.media.y
    @WorkerThread
    public long b() {
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("getShowTimeStamp ", this));
    L7:
        if (this.A == true) goto L11;
        return -1;
    L11:
        return this.y;
    }

    @Override // com.inmobi.media.td
    public void b(byte r6) {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.b("a", Intrinsics.o("onOOM ", this));
    L6:
        if (r6 != 0) goto L9;
        a(this.t, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOW_MEMORY), 2110);
        return;
    L9:
        if (r6 == 2) goto L12;
        if (r6 == 1) goto L12;
        boolean r4 = false;
    L14:
        if (r4 == false) goto L28;
        byte r7 = this.a;
        if (r7 == 0) goto L19;
        if (1 == r7) goto L19;
        if (2 == r7) goto L19;
        return;
    L19:
        l5 r8 = this.j;
        if (r8 == null) goto L23;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r8.c("a", "onOOM INTERNAL_LOAD_TIME_OUT or PRE_LOAD_TIME_OUT");
    L23:
        this.G.removeCallbacksAndMessages(null);
        q0();
        b(2112);
        AbstractC0556a r9 = y();
        if (r9 == null) goto L47;
        r9.a(this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOW_MEMORY));
        return;
    L47:
        return;
    L28:
        if (r6 != 4) goto L34;
        AbstractC0556a r10 = y();
        if (r10 == null) goto L48;
        r10.g();
        return;
    L48:
        return;
    L34:
        if (r6 != 3) goto L38;
        l5 r1 = this.j;
        if (r1 == null) goto L49;
    L41:
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r1.c("a", Intrinsics.o("OOM Timeout scenario ignored for : ", Byte.valueOf(r6)));
        return;
    L49:
        return;
    L38:
        r1 = this.j;
        if (r1 != null) goto L41;
        return;
    L12:
        r4 = true;
        goto L14
    }

    public final void b(int r4, boolean r5) {
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.c("a", Intrinsics.o("fireAdPodShowResult ", this));
    L7:
        if (p4.a(r4, this.g) == false) goto L13;
        ub r6 = this.g.get(r4);
        if (r6 == null) goto L14;
        r6.b(r5);
        return;
    L14:
        return;
    }

    public final void b(long r4) {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("submitAdGetSignalsSucceeded ", this));
    L6:
        this.r = false;
        HashMap r1 = new HashMap();
        r1.put("adType", x());
        r1.put("latency", Long.valueOf(System.currentTimeMillis() - r4));
        r1.put("networkType", u3.q());
        c("AdGetSignalsSucceeded", r1);
    }

    @UiThread
    public final void b(@NotNull InMobiAdRequestStatus r6, boolean r7, short r8) {
        Intrinsics.checkNotNullParameter(r6, "requestStatus");
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.b("a", "handleAdLoadFailure " + this + " errorCode - " + r8);
    L7:
        if (this.a != 1) goto L18;
        if (r7 == false) goto L18;
        l5 r9 = this.j;
        if (r9 == null) goto L13;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r9.b("a", Intrinsics.o("load failed - ", Short.valueOf(r8)));
    L13:
        l5 r10 = this.j;
        if (r10 == null) goto L17;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r10.e("a", "AdUnit " + this + " state - FAILED");
    L17:
        d((byte) 3);
        c((byte) 1);
    L18:
        AbstractC0556a r11 = y();
        if (r11 != null) goto L24;
        l5 r12 = this.j;
        if (r12 == null) goto L25;
        r12.a();
    L25:
        if (r8 == 0) goto L28;
        b(r8);
        return;
    L28:
        return;
    L24:
        r11.a(this, r6);
        goto L25
    }

    @UiThread
    public void b(@Nullable AbstractC0556a r3) {
        l5 r4 = this.j;
        if (r4 == null) goto L7;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r4.a("a", Intrinsics.o("handleAdScreenDisplayed ", this));
        return;
    }

    @UiThread
    public final void b(@NotNull com.inmobi.media.m0 r4) {
        Intrinsics.checkNotNullParameter(r4, "adSet");
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("loadResponse ", this));
    L6:
        c(r4);
    }

    @UiThread
    public void b(@Nullable ub r6, short r7) {
        l5 r8 = this.j;
        if (r8 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r8.b("a", "Render view signaled ad failed, for index " + this.g.indexOf(r6) + ' ' + this);
    L6:
        if (r6 != null) goto L8;
        return;
    L8:
        if (Intrinsics.c(r6.getMarkupType(), "htmlUrl") == false) goto L24;
        int r9 = this.g.indexOf(r6);
        l5 r10 = this.j;
        if (r10 == null) goto L13;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r10.b("a", "fireLoadAdTokenUrlFailed : " + r9 + ' ' + this);
    L13:
        com.inmobi.media.e r11 = a(r9);
        if (r11 == null) goto L25;
        List<String> r12 = r11.c("load_ad_token_url_failure");
        if (r12 == null) goto L26;
        Iterator<String> r13 = r12.iterator();
    L20:
        if (r13.hasNext() == false) goto L27;
        m2.a.a(r13.next(), true, this.j);
        goto L20
    L27:
        return;
    L26:
        return;
    L25:
        return;
    }

    @Override // com.inmobi.media.wb
    public void b(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "log");
        AbstractC0556a r0 = y();
        if (r0 == null) goto L7;
        r0.a(r2);
        return;
    }

    @Override // com.inmobi.media.wb
    public void b(@NotNull String r4, @NotNull Map<String, Object> r5) {
        Intrinsics.checkNotNullParameter(r4, "eventType");
        Intrinsics.checkNotNullParameter(r5, "kv");
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("onRenderViewRequestedAction ", this));
    L6:
        c(r4, r5);
    }

    @Override // com.inmobi.media.wb
    public void b(@NotNull HashMap<Object, Object> r5) {
        Intrinsics.checkNotNullParameter(r5, "rewards");
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("onAdRewardActionCompleted ", this));
    L7:
        if (this.o == false) goto L9;
        return;
    L9:
        if (A() == null) goto L21;
        l5 r1 = this.j;
        if (r1 == null) goto L15;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r1.c("a", Intrinsics.o("Ad reward action completed. Params:", r5));
    L15:
        AbstractC0556a r2 = y();
        if (r2 == null) goto L22;
        r2.b(r5);
        return;
    L22:
        return;
    }

    public final void b(@Nullable Map<String, String> r5) {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", "setPublisherSuppliedExtras " + this + " - " + r5);
    L6:
        this.t.a(r5);
    }

    public final void b(short r9) {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("submitAdLoadFailedEvent ", this));
    L6:
        HashMap r1 = new HashMap();
        boolean r2 = false;
        if (r9 != 2138) goto L10;
    L11:
        boolean r3 = true;
    L13:
        if (r3 == false) goto L17;
        long r4 = this.I.d;
    L15:
        ScheduledExecutorService r5 = me.a;
        r1.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - r4));
        r1.put("errorCode", Short.valueOf(r9));
        r1.put("markupType", M());
        com.inmobi.media.e r10 = B();
        if (r10 == null) goto L27;
        String r11 = r10.p();
        if (r11 == null) goto L27;
        r1.put("creativeType", '\"' + r11 + '\"');
    L27:
        h6 r12 = this.E;
        if (r12 == null) goto L31;
        r1.put("retryCount", Integer.valueOf(r12.b));
    L31:
        com.inmobi.media.m0 r13 = this.u;
        if (r13 == null) goto L39;
        Boolean r14 = r13.o();
        if (r14 == null) goto L39;
        r1.put("isRewarded", Boolean.valueOf(r14.booleanValue()));
    L39:
        if (X().length() <= 0) goto L41;
        r2 = true;
    L41:
        if (r2 == false) goto L43;
        r1.put("metadataBlob", X());
    L43:
        a(r1);
        d(r1);
        c("AdLoadFailed", r1);
        return;
    L17:
        if (r9 != 2139) goto L19;
        r4 = this.I.g;
        goto L15
    L19:
        r4 = this.I.c;
        goto L15
    L10:
        if (r9 == 2109) goto L11;
        r3 = false;
        goto L13
    }

    public final void b(boolean r1) {
        this.m = r1;
    }

    @VisibleForTesting
    public final void b(boolean r2, boolean r3, boolean r4) {
        Pair<String, Short> r5 = a(r2, r3, r4);
        String r6 = r5.component1();
        short r7 = r5.component2().shortValue();
        HashMap r8 = new HashMap();
        r8.put("reason", r6);
        r8.put("errorCode", Short.valueOf(r7));
        c("ImmersiveNotSupported", r8);
    }

    public final boolean b(int r5) {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", "getAllowAutoRedirectionForIndex " + this + " index - " + r5);
    L6:
        com.inmobi.media.e r6 = a(r5);
        if (r6 != null) goto L9;
    L11:
        return false;
    L9:
        if (r6.i() == false) goto L11;
        return true;
    }

    @VisibleForTesting
    public final boolean b(@Nullable com.inmobi.media.e r8) {
        AdConfig r0 = this.b;
        boolean r1 = false;
        if (r0 == null) goto L7;
        AdConfig.RenderingConfig r2 = r0.getRendering();
        if (r2 == null) goto L7;
        boolean r3 = r2.getEnableImmersive();
    L9:
        boolean r4 = w3.j;
        if (r8 == null) goto L14;
        com.inmobi.media.j0 r9 = r8.q();
        if (r9 == null) goto L14;
        boolean r10 = r9.a.a(0, false);
    L16:
        if (r3 == false) goto L20;
        if (r4 == false) goto L20;
        if (r10 == false) goto L20;
        r1 = true;
    L20:
        if (r1 == true) goto L22;
        b(r3, r4, r10);
    L22:
        l5 r5 = this.j;
        if (r5 == null) goto L26;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r5.c("a", "Immersive support - config, device, adResponse - (" + r3 + ' ' + r4 + ' ' + r10 + ')');
    L26:
        return r1;
    L14:
        r10 = false;
    L7:
        r3 = false;
        goto L9
    }

    @Override // com.inmobi.media.y
    @WorkerThread
    public boolean b(@NotNull ub r3) {
        Intrinsics.checkNotNullParameter(r3, "renderView");
        l5 r4 = this.j;
        if (r4 == null) goto L8;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r4.a("a", Intrinsics.o("hasNextAdInAdPod ", this));
        return false;
    L8:
        return false;
    }

    public final boolean b0() {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("hasAdExpired ", this));
    L6:
        com.inmobi.media.e r1 = t();
        if (r1 != null) goto L9;
        return false;
    L9:
        AdConfig r2 = this.b;
        Intrinsics.e(r2);
        return r1.a(r2.getCacheConfig(x()).getTimeToLive());
    }

    public final int c(String r5) {
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.c("a", Intrinsics.o("parseViewabilityResponseValue ", this));
    L7:
        if (kotlin.text.h.P(r5, "track_", false, 2, null) == true) goto L9;
    L17:
        return Integer.parseInt(r5);
    L15:
        return -1;
    L9:
        if (r5 == null) goto L12;
        r5 = r5.substring(6);
        Intrinsics.checkNotNullExpressionValue(r5, "(this as java.lang.String).substring(startIndex)");
        goto L17
    L12:
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    @Nullable
    public final String c(int r4) {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("getPubContent ", this));
    L6:
        if (r4 > 0) goto L8;
    L11:
        com.inmobi.media.e r5 = a(r4);
        if (r5 != null) goto L15;
        return null;
    L15:
        return r5.x();
    L8:
        if (this.A == true) goto L11;
        return "";
    }

    @Override // com.inmobi.media.y
    @WorkerThread
    @NotNull
    public JSONArray c() {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("getRenderableAdIndexes ", this));
    L6:
        JSONArray r1 = new JSONArray();
        Iterator<Integer> r2 = this.z.iterator();
    L8:
        if (r2.hasNext() == false) goto L10;
        Integer r3 = r2.next();
        Intrinsics.checkNotNullExpressionValue(r3, "index");
        r1.put(r3.intValue());
        goto L8
    L10:
        return r1;
    }

    public final short c(@NotNull AbstractC0556a r23) {
        Intrinsics.checkNotNullParameter(r23, "adUnitEventListener");
        l5 r2 = this.j;
        String r3 = "TAG";
        String r4 = "a";
        if (r2 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r2.a("a", Intrinsics.o("loadMarkupInContainerNative ", this));
    L6:
        WeakReference r5 = new WeakReference(r23);
        byte r6 = R();     // Catch: Exception -> L37 IllegalStateException -> L44 JSONException -> L50
        JSONObject r7 = new JSONObject(S());     // Catch: Exception -> L37 IllegalStateException -> L44 JSONException -> L50
        AdConfig r8 = this.b;     // Catch: Exception -> L37 IllegalStateException -> L44 JSONException -> L50
        Intrinsics.e(r8);     // Catch: Exception -> L37 IllegalStateException -> L44 JSONException -> L50
        com.inmobi.media.m0 r9 = this.u;     // Catch: Exception -> L37 IllegalStateException -> L44 JSONException -> L50
        if (r9 != null) goto L10;
        HashMap<String, String> r10 = null;
    L11:
        u8 r12 = new u8(r6, r7, r8, r10, E0(), this.j);     // Catch: Exception -> L37 IllegalStateException -> L44 JSONException -> L50
        com.inmobi.media.e r11 = t();     // Catch: Exception -> L37 IllegalStateException -> L44 JSONException -> L50
        if (r12.d() == true) goto L14;
    L36:
        return 20;
    L14:
        if (A() == null) goto L36;
        if (r11 == null) goto L36;
        l5 r13 = this.j;     // Catch: Exception -> L37 IllegalStateException -> L44 JSONException -> L50
        if (r13 == null) goto L20;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");     // Catch: Exception -> L37 IllegalStateException -> L44 JSONException -> L50
        r13.c("a", "creating native ad container");     // Catch: Exception -> L37 IllegalStateException -> L44 JSONException -> L50
    L20:
        Context r14 = A();     // Catch: Exception -> L37 IllegalStateException -> L44 JSONException -> L50
        Intrinsics.e(r14);     // Catch: Exception -> L37 IllegalStateException -> L44 JSONException -> L50
        byte r15 = R();     // Catch: Exception -> L37 IllegalStateException -> L44 JSONException -> L50
        String r16 = r11.s();     // Catch: Exception -> L37 IllegalStateException -> L44 JSONException -> L50
        Set<yd> r17 = d(0);     // Catch: Exception -> L37 IllegalStateException -> L44 JSONException -> L50
        AdConfig r18 = this.b;     // Catch: Exception -> L37 IllegalStateException -> L44 JSONException -> L50
        Intrinsics.e(r18);     // Catch: Exception -> L37 IllegalStateException -> L44 JSONException -> L50
        long r19 = this.t.l();     // Catch: Exception -> L37 IllegalStateException -> L44 JSONException -> L50
        boolean r110 = b(0);     // Catch: Exception -> L37 IllegalStateException -> L44 JSONException -> L50
        String r20 = r11.o();     // Catch: Exception -> L37 IllegalStateException -> L44 JSONException -> L50
        String r111 = "TAG";
        String r21 = "a";
        c3 r0 = new c3(r11, this.t.l());     // Catch: Exception -> L32 IllegalStateException -> L34 JSONException -> L50
        c7 r22 = p0();     // Catch: Exception -> L32 IllegalStateException -> L34 JSONException -> L50
        l5 r24 = this.j;     // Catch: Exception -> L32 IllegalStateException -> L34 JSONException -> L50
        Intrinsics.checkNotNullParameter(r14, "context");     // Catch: Exception -> L32 IllegalStateException -> L34 JSONException -> L50
        Intrinsics.checkNotNullParameter(r12, "dataModel");     // Catch: Exception -> L32 IllegalStateException -> L34 JSONException -> L50
        Intrinsics.checkNotNullParameter(r16, "adImpressionId");     // Catch: Exception -> L32 IllegalStateException -> L34 JSONException -> L50
        Intrinsics.checkNotNullParameter(r18, "adConfig");     // Catch: Exception -> L32 IllegalStateException -> L34 JSONException -> L50
        Intrinsics.checkNotNullParameter(r20, "creativeId");     // Catch: Exception -> L32 IllegalStateException -> L34 JSONException -> L50
        Map<String, ArrayList<o8>> r112 = r12.j;     // Catch: Exception -> L32 IllegalStateException -> L34 JSONException -> L50
        if (r112 != null) goto L25;
        Set<String> r113 = null;
    L27:
        if (new ArrayList(r113).contains("VIDEO") == false) goto L29;
        i8 r25 = new s9(r14, r15, r12, r16, r17, r18, r19, r110, r20, r0, r22, r24);     // Catch: Exception -> L32 IllegalStateException -> L34 JSONException -> L50
    L30:
        i8 r1 = r25;
        r1.v = new k(this, r5);     // Catch: Exception -> L32 IllegalStateException -> L34 JSONException -> L50
        this.h = r1;     // Catch: Exception -> L32 IllegalStateException -> L34 JSONException -> L50
        r1.Q = this.H;     // Catch: Exception -> L32 IllegalStateException -> L34 JSONException -> L50
        return 0;
    L29:
        r25 = new i8(r14, r15, r12, r16, r17, r18, r19, r110, r20, r0, r22, r24);     // Catch: Exception -> L32 IllegalStateException -> L34 JSONException -> L50
        goto L30
    L25:
        r113 = r112.keySet();     // Catch: Exception -> L32 IllegalStateException -> L34 JSONException -> L50
    L34:
        e = e;
        r3 = r111;
        r4 = r21;
    L45:
        l5 r26 = this.j;
        if (r26 == null) goto L49;
        Intrinsics.checkNotNullExpressionValue(r4, r3);
        r26.a(r4, "Error while setting video descriptor", e);
    L49:
        return 83;
    L32:
        e = e;
    L39:
        l5 r27 = this.j;
        if (r27 == null) goto L43;
        String r28 = r21;
        Intrinsics.checkNotNullExpressionValue(r28, r111);
        r27.b(r28, Intrinsics.o("Encountered unexpected error in loading ad markup into container: ", e.getMessage()));
    L43:
        w5.a.a(new g2(e));
        return 88;
    L10:
        r10 = ha.a.a(r9.h());     // Catch: Exception -> L37 IllegalStateException -> L44 JSONException -> L50
    L50:
        e = move-exception;
        w5.a.a(new g2(e));
        return 13;
    L44:
        e = e;
    L37:
        e = e;
        r111 = "TAG";
        r21 = "a";
        goto L39
    }

    @UiThread
    public final void c(byte r4) {
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.c("a", Intrinsics.o("cancelTimer ", this));
    L7:
        if (r4 != 1) goto L12;
        vd r1 = this.v;
        if (r1 == null) goto L12;
        r1.a((byte) 2);
    L12:
        vd r2 = this.v;
        if (r2 == null) goto L17;
        r2.a(r4);
        return;
    }

    @UiThread
    public final void c(@NotNull com.inmobi.media.m0 r5) {
        Intrinsics.checkNotNullParameter(r5, "adSet");
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("onAdFetchSuccessful ", this));
    L7:
        if (this.a != 1) goto L10;
        this.u = r5;
    L10:
        if (this.o == false) goto L12;
    L16:
        b(2185);
        l5 r6 = this.j;
        if (r6 == null) goto L21;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r6.b("a", "adUnit is destroyed");
        return;
    L21:
        return;
    L12:
        if (A() == null) goto L16;
        a(r5);
    }

    @Override // com.inmobi.media.wb
    public void c(@NotNull ub r5) {
        Intrinsics.checkNotNullParameter(r5, "renderView");
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.c("a", Intrinsics.o("fireClickTracker ", this));
    L6:
        super.c(r5);
        com.inmobi.media.e r6 = a(this.g.indexOf(r5));
        if (r6 != null) goto L9;
        String r1 = null;
    L10:
        if (r1 != null) goto L12;
    L14:
        if (r6 == null) goto L22;
        List<String> r7 = r6.c("click");
        if (r7 != null) goto L18;
        return;
    L18:
        Iterator<String> r8 = r7.iterator();
    L20:
        if (r8.hasNext() == false) goto L24;
        String r2 = r8.next();
        m2.a.a(r2, true, this.j);
        goto L20
    L24:
        return;
    L22:
        return;
    L12:
        if (Intrinsics.c(r6.p(), "video") == false) goto L14;
        return;
    L9:
        r1 = r6.p();
        goto L10
    }

    @VisibleForTesting
    public final void c(@NotNull String r4, @NotNull Map<String, Object> r5) {
        Intrinsics.checkNotNullParameter(r4, "eventType");
        Intrinsics.checkNotNullParameter(r5, "kv");
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("submitTelemetryEvent ", this));
    L6:
        fd.a(r4, r5, null, 4);
    }

    public final void c(@NotNull Map<String, Object> r4) {
        Intrinsics.checkNotNullParameter(r4, "payload");
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("submitServerError ", this));
    L7:
        if (this.e != null) goto L10;
        return;
    L10:
        if (r4.get("reason") != null) goto L12;
        r4.put("reason", "");
    L12:
        com.inmobi.media.e r1 = B();
        if (r1 == null) goto L19;
        String r2 = r1.p();
        if (r2 == null) goto L19;
        r4.put("creativeType", '\"' + r2 + '\"');
    L19:
        h6 r3 = this.E;
        if (r3 == null) goto L23;
        r4.put("retryCount", Integer.valueOf(r3.b));
    L23:
        com.inmobi.media.m0 r5 = this.u;
        if (r5 == null) goto L30;
        Boolean r6 = r5.o();
        if (r6 == null) goto L30;
        r4.put("isRewarded", Boolean.valueOf(r6.booleanValue()));
    L30:
        d(r4);
        com.inmobi.media.n0 r7 = this.e;
        Intrinsics.e(r7);
        r7.a(r4);
    }

    public final void c(short r6) {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("submitAdShowFailed ", this));
    L6:
        HashMap r1 = new HashMap();
        long r2 = this.I.e;
        ScheduledExecutorService r3 = me.a;
        r1.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - r2));
        r1.put("errorCode", Short.valueOf(r6));
        r1.put("markupType", M());
        com.inmobi.media.e r7 = C();
        if (r7 == null) goto L13;
        String r8 = r7.p();
        if (r8 == null) goto L13;
        r1.put("creativeType", '\"' + r8 + '\"');
    L13:
        com.inmobi.media.m0 r9 = this.u;
        if (r9 == null) goto L21;
        Boolean r10 = r9.o();
        if (r10 == null) goto L21;
        r1.put("isRewarded", Boolean.valueOf(r10.booleanValue()));
    L21:
        if (X().length() <= 0) goto L23;
        boolean r11 = true;
    L24:
        if (r11 == false) goto L26;
        r1.put("metadataBlob", X());
    L26:
        a(r1);
        d(r1);
        c("AdShowFailed", r1);
        return;
    L23:
        r11 = false;
        goto L24
    }

    public final void c(boolean r4) {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("setIsAssetReady ", this));
    L6:
        this.p = r4;
    }

    @VisibleForTesting
    public final boolean c0() {
        AdConfig r0 = this.b;
        if (r0 == null) goto L11;
        AdConfig.RenderingConfig r1 = r0.getRendering();
        if (r1 == null) goto L11;
        if (r1.getEnablePubMuteControl() != true) goto L11;
        boolean r2 = true;
    L12:
        if (r2 == true) goto L14;
        return false;
    L14:
        if (vc.o() == false) goto L18;
        return true;
    L18:
        return false;
    L11:
        r2 = false;
        goto L12
    }

    public final Set<yd> d(int r4) {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("getViewabilityTrackers ", this));
    L6:
        HashMap<Integer, Set<yd>> r1 = this.i;
        if (r1 != null) goto L10;
        return null;
    L10:
        return r1.get(Integer.valueOf(r4));
    }

    @Override // com.inmobi.media.n0.a
    public void d() {
        com.inmobi.media.p0 r0 = this.I;
        r0.getClass();
        r0.h = SystemClock.elapsedRealtime();
    }

    public final void d(byte r5) {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.e("a", "from " + this.a + " to " + r5 + ' ' + this);
    L6:
        this.a = r5;
    }

    public final void d(@NotNull AbstractC0556a r5) {
        Intrinsics.checkNotNullParameter(r5, "listener");
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("onAdDisplayed ", this));
    L6:
        AdMetaInfo r1 = s();
        if (r1 != null) goto L13;
        l5 r2 = this.j;
        if (r2 == null) goto L12;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r2.b("a", "callback onAdDisplayed failed. ad meta info is null");
    L12:
        a(r5, 85);
        return;
    L13:
        l5 r3 = this.j;
        if (r3 == null) goto L17;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r3.c("a", "callback - onAdDisplayed");
    L17:
        r5.a(r1);
    }

    @UiThread
    public final void d(@NotNull com.inmobi.media.m0 r5) {
        Intrinsics.checkNotNullParameter(r5, "adSet");
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("onAuctionNotClosed ", this));
    L7:
        if (this.o == false) goto L9;
        return;
    L9:
        if (A() == null) goto L28;
        l5 r1 = this.j;
        if (r1 == null) goto L16;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r1.a("a", Intrinsics.o("handleAuctionNotClosed ", this));
    L16:
        if (this.a != 1) goto L27;
        this.u = r5;
        if (r5 != null) goto L20;
        boolean r2 = false;
    L21:
        this.A = r2;
        AbstractC0556a r3 = y();
        if (r3 == null) goto L29;
        r3.a(this.t, r5);
        return;
    L29:
        return;
    L20:
        r2 = r5.n();
        goto L21
    L27:
        return;
    }

    @Override // com.inmobi.media.wb
    public void d(@NotNull ub r7) {
        Intrinsics.checkNotNullParameter(r7, "renderView");
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.c("a", Intrinsics.o("fireImpressionTracker ", this));
    L6:
        super.d(r7);
        com.inmobi.media.e r1 = a(this.g.indexOf(r7));
        if (r1 != null) goto L9;
        String r2 = null;
    L10:
        if (r2 != null) goto L12;
    L14:
        if (r1 == null) goto L22;
        List<String> r3 = r1.c(AdSDKNotificationListener.IMPRESSION_EVENT);
        if (r3 != null) goto L18;
        return;
    L18:
        Iterator<String> r4 = r3.iterator();
    L20:
        if (r4.hasNext() == false) goto L24;
        String r5 = r4.next();
        od r6 = r7.getTelemetryOnAdImpression();
        r6.b("adResponseTracker");
        m2.a.b(r5, true, new com.inmobi.media.q(this.D, r6), this.j);
        goto L20
    L24:
        return;
    L22:
        return;
    L12:
        if (Intrinsics.c(r1.p(), "video") == false) goto L14;
        return;
    L9:
        r2 = r1.p();
        goto L10
    }

    public void d(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "monetizationContext");
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("setMonetizationContext ", this));
    L6:
        this.t.b(r4);
    }

    public final void d(Map<String, Object> r5) {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("updateIdsInTelemetryPayload ", this));
    L6:
        com.inmobi.media.e r1 = t();
        if (r1 == null) goto L10;
        r5.put("creativeId", '\"' + r1.o() + '\"');
        r5.put("impressionId", '\"' + r1.s() + '\"');
        return;
    }

    @SuppressLint({"SwitchIntDef"})
    public final boolean d0() {
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", "isBlockingStateForLoadWithResponse getter " + this + " state=" + this.a);
    L7:
        if (s4.a.a() == true) goto L12;
        m();
        InMobiAdRequestStatus r1 = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.GDPR_COMPLIANCE_ENFORCED);
        short r2 = 2141;
    L9:
        b(r1, true, r2);
        return true;
    L12:
        if (l0() == false) goto L18;
        l5 r3 = this.j;
        if (r3 == null) goto L17;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r3.b("a", "Some of the dependency libraries for " + x() + " not found");
    L17:
        r1 = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.MISSING_REQUIRED_DEPENDENCIES);
        r2 = 2007;
        goto L9
    L18:
        byte r4 = this.a;
        if (r4 != 1) goto L27;
        l5 r5 = this.j;
        if (r5 == null) goto L24;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r5.b("a", "load with reasponse called while loading");
    L24:
        InMobiAdRequestStatus r6 = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOAD_WITH_RESPONSE_CALLED_WHILE_LOADING);
        short r7 = 2001;
    L25:
        b(r6, false, r7);
        return true;
    L27:
        if (r4 != 7) goto L33;
        l5 r8 = this.j;
        if (r8 == null) goto L32;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r8.b("a", "ad active before load");
    L32:
        r6 = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_ACTIVE);
        r7 = 2003;
        goto L25
    L33:
        return false;
    }

    @Override // com.inmobi.media.y
    @WorkerThread
    @Nullable
    public String e() {
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("getPodAdContext ", this));
    L7:
        if (this.A == true) goto L11;
        return null;
    L11:
        return this.B;
    }

    @UiThread
    public final void e(int r21) {
        l5 r2 = this.j;
        if (r2 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r2.c("a", Intrinsics.o("initializeHtmlAdContainer ", this));
    L6:
        Context r7 = A();
        if (r7 != null) goto L74;
        return;
    L74:
    L67:
        e = move-exception;
        b(this.g.get(this.w), 2136);
        l5 r3 = this.j;
        if (r3 == null) goto L72;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r3.a("a", "Exception while initializing WebView", e);
    L72:
        w5.a.a(new g2(e));
        return;
    L10:
        if (this.g.get(r21) == null) goto L19;
        ub r4 = this.g.get(r21);     // Catch: Exception -> L67
        boolean r5 = true;
        if (r4 != null) goto L15;
    L17:
        r5 = false;
    L18:
        if (r5 == true) goto L19;
        return;
    L15:
        if (r4.I.get() != true) goto L17;
    L19:
        com.inmobi.media.e r6 = a(r21);     // Catch: Exception -> L67
        xb r15 = a(r21, r6);     // Catch: Exception -> L67
        byte r8 = R();     // Catch: Exception -> L67
        HashMap<Integer, Set<yd>> r9 = this.i;     // Catch: Exception -> L67
        String r19 = null;
        if (r9 != null) goto L22;
        Set<yd> r10 = null;
    L23:
        com.inmobi.media.e r11 = a(r21);     // Catch: Exception -> L67
        if (r11 != null) goto L26;
        String r12 = null;
    L27:
        boolean r13 = false;
        if (r6 == null) goto L32;
        String r14 = r6.t();     // Catch: Exception -> L67
        if (r14 == null) goto L32;
    L33:
        ub r16 = new ub(r7, r8, r10, r12, r13, r14, 0, r15, null, this.j, 336);     // Catch: Exception -> L67
        if (r6 != null) goto L36;
    L35:
        String r17 = r19;
        l5 r18 = r16.j;     // Catch: Exception -> L67
        if (r18 == null) goto L41;
        String r20 = ub.P0;     // Catch: Exception -> L67
        Intrinsics.checkNotNullExpressionValue(r20, "TAG");     // Catch: Exception -> L67
        r18.a(r20, "creativeType " + r16 + ' ' + r17);     // Catch: Exception -> L67
    L41:
        r16.t0 = r17;     // Catch: Exception -> L67
        if (r6 == null) goto L46;
        String r22 = r6.u();     // Catch: Exception -> L67
        if (r22 == null) goto L46;
    L47:
        r16.setMarkupTypeAdUnit(r22);     // Catch: Exception -> L67
        this.g.set(r21, r16);     // Catch: Exception -> L67
        if (Intrinsics.c(this.t.b(), "banner") == false) goto L50;
    L51:
        r16.setAdSize(this.t.a());     // Catch: Exception -> L67
    L52:
        r16.setAdType(this.t.b());     // Catch: Exception -> L67
        r16.setImmersiveMode(b(r6));     // Catch: Exception -> L67
        AdConfig r23 = this.b;     // Catch: Exception -> L67
        Intrinsics.e(r23);     // Catch: Exception -> L67
        r16.a(this, r23);     // Catch: Exception -> L67
        r16.setAdPodHandler(this);     // Catch: Exception -> L67
        r16.setPlacementId(this.t.l());     // Catch: Exception -> L67
        r16.setAllowAutoRedirection(b(r21));     // Catch: Exception -> L67
        r16.setContentURL(this.t.e());     // Catch: Exception -> L67
        AdMetaInfo r0 = s();     // Catch: Exception -> L67
        if (r0 == null) goto L56;
        r16.setCreativeId(r0.getCreativeID());     // Catch: Exception -> L67
    L56:
        if (this.t.p() == false) goto L58;
        r16.e();     // Catch: Exception -> L67
    L58:
        r16.setTelemetryManagerMap(this.H);     // Catch: Exception -> L67
        l5 r1 = r16.j;     // Catch: Exception -> L67
        if (r1 == null) goto L62;
        String r24 = ub.P0;     // Catch: Exception -> L67
        Intrinsics.checkNotNullExpressionValue(r24, "TAG");     // Catch: Exception -> L67
        r1.a(r24, Intrinsics.o("initContextualData ", r16));     // Catch: Exception -> L67
    L62:
        r16.I0 = new c3(r6, r16.Q);     // Catch: Exception -> L67
        a(r6, r16);     // Catch: Exception -> L67
        WatermarkData r25 = this.f846J;     // Catch: Exception -> L67
        if (r25 == null) goto L77;
        r16.setWatermark(r25);     // Catch: Exception -> L67
        return;
    L77:
        return;
    L50:
        if (Intrinsics.c(this.t.b(), "audio") == false) goto L52;
    L46:
        r22 = "html";
        goto L47
    L36:
        r19 = r6.p();     // Catch: Exception -> L67
    L32:
        r14 = "DEFAULT";
        goto L33
    L26:
        r12 = r11.s();     // Catch: Exception -> L67
        goto L27
    L22:
        r10 = r9.get(Integer.valueOf(r21));     // Catch: Exception -> L67
        goto L23
    }

    public final void e(@NotNull AbstractC0556a r5) {
        Intrinsics.checkNotNullParameter(r5, "listener");
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("onFetchSuccess ", this));
    L6:
        z0();
        AdMetaInfo r1 = s();
        if (r1 != null) goto L13;
        l5 r6 = this.j;
        if (r6 == null) goto L12;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r6.b("a", "ad meta info null. fail");
    L12:
        b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, 2106);
        return;
    L13:
        l5 r3 = this.j;
        if (r3 == null) goto L17;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r3.c("a", "callback - onAdFetchSuccess");
    L17:
        r5.b(r1);
    }

    public final void e(@Nullable com.inmobi.media.m0 r1) {
        this.u = r1;
    }

    @SuppressLint({"SwitchIntDef"})
    @UiThread
    public final boolean e(byte r11) {
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.c("a", Intrinsics.o("startTimer ", this));
    L7:
        if (r11 != 0) goto L15;
        b8 r1 = this.F;
        if (r1 == null) goto L28;
        Integer r2 = r1.d;
        if (r2 == null) goto L28;
    L14:
        int r3 = r2.intValue();
    L20:
        long r4 = r3;
    L32:
        vd r5 = this.v;
        if (r5 == null) goto L55;
        Intrinsics.checkNotNullExpressionValue("vd", "TAG");
        if (r5.b.containsKey(Byte.valueOf(r11)) == false) goto L52;
        r5.a(r11);
    L52:
        com.yy.base.taskexecutor.hook.h r7 = new com.yy.base.taskexecutor.hook.h("vd", "\u200bcom.inmobi.ads.controllers.a", "com.inmobi.ads.controllers.a#e");     // Catch: InternalError -> L40 OutOfMemoryError -> L42
        r5.b.put(Byte.valueOf(r11), r7);     // Catch: InternalError -> L40 OutOfMemoryError -> L42
        r7.schedule(new ud(r5, r11), r4);     // Catch: InternalError -> L40 OutOfMemoryError -> L42
        boolean r12 = true;
    L44:
        if (r12 != true) goto L54;
        return true;
    L54:
        return false;
    L40:
        e = move-exception;
        Intrinsics.checkNotNullExpressionValue("vd", "TAG");
        Intrinsics.o("Error occurred initialising Timer - ", e);
    L43:
        r12 = false;
    L42:
        Intrinsics.checkNotNullExpressionValue("vd", "TAG");
        p7.a((byte) 1, "vd", "Could not execute timer due to OutOfMemory.");
        r5.a.b(r11);
        goto L43
    L55:
        return false;
    L28:
        r4 = 15000;
        goto L32
    L15:
        if (r11 != 1) goto L22;
        b8 r6 = this.F;
        if (r6 == null) goto L28;
        r3 = r6.c;
        goto L20
    L22:
        if (r11 != 2) goto L30;
        b8 r8 = this.F;
        if (r8 == null) goto L28;
        r2 = r8.e;
        if (r2 != null) goto L14;
    L30:
        if (r11 != 4) goto L47;
        TimeoutConfigurations r9 = this.d;
        Intrinsics.e(r9);
        r3 = r9.Y();
        goto L20
    L47:
        l5 r13 = this.j;
        if (r13 == null) goto L51;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r13.b("a", "Invalid value for timeOutScenario passed!. Please pass a valid value");
    L51:
        return false;
    }

    public final boolean e0() {
        return this.o;
    }

    @Override // com.inmobi.media.y
    @WorkerThread
    public abstract /* synthetic */ void f();

    public final void f(int r4) {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("resetCurrentRenderingIndex ", this));
    L6:
        this.x = r4;
    }

    public final void f(@NotNull AbstractC0556a r5) {
        Intrinsics.checkNotNullParameter(r5, "listener");
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.c("a", Intrinsics.o("onLoadSuccess ", this));
    L6:
        AdMetaInfo r1 = s();
        if (r1 != null) goto L13;
        l5 r6 = this.j;
        if (r6 == null) goto L12;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r6.b("a", "load success - ad unit null");
    L12:
        b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, 2107);
        return;
    L13:
        c((byte) 1);
        l5 r3 = this.j;
        if (r3 == null) goto L17;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r3.c("a", "callback - onAdLoadSucceeded");
    L17:
        r5.c(r1);
    }

    public final boolean f0() {
        return this.m;
    }

    @Override // com.inmobi.media.y
    @WorkerThread
    public long g() {
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("timeSincePodShow ", this));
    L7:
        if (this.A == true) goto L11;
        return -1;
    L11:
        return System.currentTimeMillis() - this.y;
    }

    public final void g(int r1) {
        this.w = r1;
    }

    public final void g(@Nullable AbstractC0556a r4) {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("adUnitEventListener setter ", this));
    L6:
        WeakReference<AbstractC0556a> r1 = new WeakReference(r4);
        this.f = r1;
        String r2 = x();
        com.inmobi.media.m0 r3 = this.u;
        if (r3 == null) goto L11;
        Boolean r5 = r3.o();
        if (r5 == null) goto L11;
        boolean r6 = r5.booleanValue();
    L13:
        com.inmobi.media.r r7 = new com.inmobi.media.r(r1, r2, r6);
        this.D = r7;
        l5 r8 = this.j;
        if (r8 == null) goto L18;
        Intrinsics.checkNotNullParameter(r8, "logger");
        r7.f = r8;
        return;
    L18:
        return;
    L11:
        r6 = false;
        goto L13
    }

    @Override // com.inmobi.media.wb
    public void g(@NotNull ub r5) {
        Intrinsics.checkNotNullParameter(r5, "renderView");
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.c("a", "RenderView completed loading ad content, for index " + this.g.indexOf(r5) + ' ' + this);
        return;
    }

    public final boolean g0() {
        return this.A;
    }

    @Override // com.inmobi.media.wb
    public void h() {
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("onAdScreenDisplayFailed ", this));
    L7:
        if (this.o == false) goto L9;
        return;
    L9:
        if (A() == null) goto L21;
        l5 r1 = this.j;
        if (r1 == null) goto L15;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r1.b("a", "Ad failed to display");
    L15:
        Handler r2 = this.l;
        if (r2 == null) goto L22;
        r2.post(new m(this));
        return;
    L22:
        return;
    }

    public final void h(int r1) {
        this.x = r1;
    }

    @Override // com.inmobi.media.wb
    public void h(@NotNull final ub r4) {
        Intrinsics.checkNotNullParameter(r4, "renderView");
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.c("a", Intrinsics.o("onRenderViewSignaledAdFailed ", this));
    L7:
        if (this.o == false) goto L9;
        return;
    L9:
        if (A() == null) goto L17;
        Handler r1 = this.l;
        if (r1 == null) goto L18;
        r1.post(new com.inmobi.ads.controllers.h(this, r4));
        return;
    L18:
        return;
    }

    public final boolean h0() {
        AdConfig r0 = this.b;
        if (r0 != null) goto L6;
        return false;
    L6:
        return r0.getApplyGzipReq();
    }

    @Override // com.inmobi.media.wb
    public void i(@NotNull final ub r4) {
        Intrinsics.checkNotNullParameter(r4, "renderView");
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.c("a", Intrinsics.o("onRenderViewSignaledAdReady ", this));
    L7:
        if (this.o == false) goto L9;
    L18:
        b(2186);
        return;
    L9:
        if (A() == null) goto L18;
        Handler r1 = this.l;
        if (r1 != null) goto L14;
        Boolean r5 = null;
    L15:
        if (r5 != null) goto L20;
        b(2187);
        return;
    L20:
        return;
    L14:
        r5 = Boolean.valueOf(r1.post(new com.inmobi.ads.controllers.f(this, r4)));
        goto L15
    }

    @UiThread
    public void i0() {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("load  ", this));
    L6:
        com.inmobi.media.p0 r1 = this.I;
        r1.getClass();
        r1.c = SystemClock.elapsedRealtime();
        a(new g(this), new h(this));
    }

    @Override // com.inmobi.media.wb
    @NotNull
    public TimeoutConfigurations j() {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("provideTimeoutConfigurations ", this));
    L6:
        TimeoutConfigurations r1 = this.d;
        Intrinsics.e(r1);
        return r1;
    }

    @Override // com.inmobi.media.wb
    public void j(@NotNull ub r5) {
        Intrinsics.checkNotNullParameter(r5, "renderView");
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.c("a", "RenderView visible, for index " + this.g.indexOf(r5) + ' ' + this);
        return;
    }

    public final void j0() throws IllegalStateException {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("loadAd_ ", this));
    L6:
        com.inmobi.media.e r1 = t();
        if (r1 != null) goto L10;
    L11:
        r1 = null;
    L12:
        if (r1 == null) goto L72;
        String r4 = r1.u();
        int r5 = r4.hashCode();
        if (r5 == (-1084172778)) goto L27;
        if (r5 == 3213227) goto L24;
        if (r5 == 1236050372) goto L21;
    L28:
        l5 r3 = this.j;
        if (r3 == null) goto L33;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r3.b("a", Intrinsics.o("Can not handle fallback for", r1.u()));
    L33:
        throw new IllegalStateException(Intrinsics.o("Can not handle fallback for markup type: ", r1.u()));
    L21:
        if (r4.equals("htmlUrl") == false) goto L28;
    L42:
        List<String> r2 = r1.c("win_beacon");
        if (this.A == false) goto L64;
        com.inmobi.media.m0 r6 = this.u;
        Intrinsics.e(r6);
        int r7 = r6.f().size();
        if (1 >= r7) goto L64;
        int r8 = 1;
    L47:
        int r9 = r8 + 1;
        com.inmobi.media.m0 r10 = this.u;
        if (r10 == null) goto L55;
        LinkedList<com.inmobi.media.e> r11 = r10.f();
        if (r11 == null) goto L55;
        com.inmobi.media.e r12 = r11.get(r8);
        if (r12 == null) goto L55;
        List<String> r13 = r12.c("win_beacon");
    L57:
        if (r13 != null) goto L59;
    L61:
        if (r9 >= r7) goto L64;
        r8 = r9;
        goto L47
    L59:
        if ((r2 instanceof LinkedList) == false) goto L61;
        ((LinkedList) r2).addAll(r13);
    L55:
        r13 = null;
    L64:
        if (r2 != null) goto L66;
        return;
    L66:
        Iterator<String> r14 = r2.iterator();
    L68:
        if (r14.hasNext() == false) goto L70;
        m2.a.a(r14.next(), true, this.j);
        goto L68
    L70:
        return;
    L24:
        if (r4.equals("html") == true) goto L42;
    L27:
        if (r4.equals("inmobiJson") == false) goto L28;
        l5 r15 = this.j;
        if (r15 == null) goto L38;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r15.c("a", Intrinsics.o("Loading ad with impressionId : ", r1.s()));
    L38:
        com.inmobi.media.m0 r16 = this.u;
        if (r16 == null) goto L42;
        AdConfig r17 = this.b;
        Intrinsics.e(r17);
        r16.a(r17, this, this.j);
        goto L42
    L72:
        throw new IllegalStateException("Unable to get topAd");
    L10:
        if (b0() == false) goto L12;
        goto L11
    }

    public final void k(ub r5) {
        int r6 = this.g.indexOf(r5);
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.c("a", "fireLoadAdTokenUrlSuccessful : " + r6 + ' ' + this);
    L6:
        com.inmobi.media.e r7 = a(r6);
        if (r7 == null) goto L15;
        List<String> r8 = r7.c("load_ad_token_url");
        if (r8 != null) goto L11;
        return;
    L11:
        Iterator<String> r9 = r8.iterator();
    L13:
        if (r9.hasNext() == false) goto L17;
        m2.a.a(r9.next(), true, this.j);
        goto L13
    L17:
        return;
    }

    public final void k0() {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.c("a", Intrinsics.o("makeUnitActive ", this));
    L6:
        this.o = false;
    }

    public final void l() {
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("checkInteractiveAndSignal ", this));
    L7:
        if (this.m == true) goto L9;
        return;
    L9:
        if (this.p == true) goto L11;
        return;
    L11:
        if (this.q == false) goto L16;
        v0();
        return;
    }

    @UiThread
    public void l(@Nullable ub r6) {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.c("a", "Render view signaled ad ready, for index " + this.g.indexOf(r6) + ' ' + this);
    L6:
        l5 r7 = this.j;
        if (r7 == null) goto L10;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r7.c("a", "==== CHECKPOINT REACHED - LOAD SUCCESS ====");
    L10:
        l5 r8 = this.j;
        if (r8 == null) goto L15;
        r8.b();
        return;
    }

    public boolean l0() {
        l5 r0 = this.j;
        if (r0 == null) goto L11;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("missingPrerequisitesForAd ", this));
    L11:
        kotlin.jvm.internal.z.b(RecyclerView.class).f();     // Catch: NoClassDefFoundError -> L9
        kotlin.jvm.internal.z.b(androidx.browser.customtabs.d.class).f();     // Catch: NoClassDefFoundError -> L9
        return false;
    L9:
        return true;
    }

    @UiThread
    public void m() {
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.c("a", Intrinsics.o("clear ", this));
    L7:
        if (this.o == false) goto L9;
        return;
    L9:
        this.o = true;
        Handler r1 = this.l;
        if (r1 == null) goto L13;
        r1.removeCallbacksAndMessages(null);
    L13:
        n();
        h6 r2 = this.E;
        if (r2 == null) goto L17;
        r2.b = 0;
    L17:
        HashMap<Integer, Set<yd>> r3 = this.i;
        if (r3 == null) goto L21;
        r3.clear();
    L21:
        o0();
        d((byte) 0);
        l5 r4 = this.j;
        if (r4 == null) goto L25;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r4.e("a", "AdUnit " + this + " state - CREATED");
    L25:
        this.C.a(hashCode());
        this.q = false;
        this.n = null;
        this.m = false;
        this.p = false;
        this.r = false;
        this.u = null;
        this.A = false;
    }

    @WorkerThread
    @NotNull
    public final com.inmobi.media.v m0() {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.c("a", Intrinsics.o("prepareAdRequest ", this));
    L6:
        Context r1 = A();
        ja r2 = null;
        if (r1 != null) goto L9;
        ka r3 = null;
    L10:
        AdConfig r4 = this.b;
        if (r4 != null) goto L13;
        String r5 = null;
    L14:
        AdConfig r6 = this.b;
        Intrinsics.e(r6);
        ce r7 = new ce(r6.getIncludeIdParams());
        ArrayList r8 = (ArrayList) nc.a.a().b();
        if (r8.isEmpty() == false) goto L17;
        String r9 = null;
    L26:
        com.inmobi.media.x r10 = this.t;
        if (r3 == null) goto L30;
        r2 = r3.a();
    L30:
        com.inmobi.media.v r11 = new com.inmobi.media.v(r5, r7, r9, r10, r2, this.j, h0());
        r11.C = this.t.i();
        r11.B = x();
        Intrinsics.checkNotNullParameter("unifiedSdkJson", "<set-?>");
        r11.A = "unifiedSdkJson";
        r11.D = v();
        b8 r12 = this.F;
        int r13 = 15000;
        if (r12 == null) goto L35;
        Integer r14 = r12.d;
        if (r14 == null) goto L35;
        int r15 = r14.intValue();
    L37:
        r11.p = r15;
        b8 r16 = this.F;
        if (r16 == null) goto L44;
        Integer r17 = r16.d;
        if (r17 == null) goto L44;
        r13 = r17.intValue();
    L44:
        r11.q = r13;
        r11.o = c0();
        return r11;
    L35:
        r15 = 15000;
        goto L37
    L17:
        JSONArray r18 = new JSONArray();
        Iterator r19 = r8.iterator();
    L19:
        if (r19.hasNext() == false) goto L25;
        r18.put(URLEncoder.encode(((com.inmobi.media.f) r19.next()).b, "UTF-8"));     // Catch: UnsupportedEncodingException -> L23
    L23:
        e = move-exception;
        Intrinsics.o(e.getClass().getSimpleName(), " in getAllCachedAssetsAsString");
        goto L19
    L25:
        r9 = r18.toString();
        goto L26
    L13:
        r5 = r4.getUrl();
        goto L14
    L9:
        r3 = new ka(r1, this.j);
        goto L10
    }

    public final void n() {
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.c("a", Intrinsics.o("clearAdPods ", this));
    L7:
        if (this.A == false) goto L10;
        o();
        this.g.clear();
        this.w = 0;
        this.x = 0;
        this.z.clear();
        return;
    }

    @UiThread
    public abstract void n0();

    @UiThread
    public final void o() {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("destroyAllContainer ", this));
    L6:
        int r1 = this.g.size() - 1;
        if (r1 < 0) goto L13;
        int r2 = 0;
    L9:
        int r3 = r2 + 1;
        a(this, r2, false, 2, null);
        if (r3 > r1) goto L15;
        r2 = r3;
        goto L9
    L15:
        return;
    }

    @CallSuper
    @UiThread
    public void o0() {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.c("a", Intrinsics.o("resetContainersForNextAd ", this));
    L6:
        i8 r1 = this.h;
        if (r1 == null) goto L10;
        r1.b();
    L10:
        this.h = null;
        int r2 = this.g.size();
        int r3 = this.x;
        if (r2 > r3) goto L13;
        return;
    L13:
        if (this.g.get(r3) == null) goto L17;
        a(this.x, false);
        return;
    }

    public final void p() {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.c("a", Intrinsics.o("fireAdServedBeacon ", this));
    L6:
        com.inmobi.media.i r1 = r();
        if (r1 != null) goto L9;
        return;
    L9:
        r1.a((byte) 2, null);
    }

    @Nullable
    public final AdConfig q() {
        return this.b;
    }

    public final void q0() {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.e("a", "AdUnit " + this + " state - FAILED");
    L6:
        d((byte) 3);
        c((byte) 1);
    }

    @Nullable
    public final com.inmobi.media.i r() {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("adMarkupContainer getter ", this));
    L6:
        byte r1 = this.a;
        String r2 = M();
        int r3 = r2.hashCode();
        if (r3 == (-1084172778)) goto L29;
        if (r3 == 3213227) goto L21;
        if (r3 == 1236050372) goto L14;
    L38:
        return null;
    L14:
        if (r2.equals("htmlUrl") == false) goto L38;
        if (r1 == 0) goto L38;
        if (1 == r1) goto L38;
        if (3 == r1) goto L38;
    L40:
        return E();
    L21:
        if (r2.equals("html") == false) goto L38;
        if (r1 == 0) goto L38;
        if (1 == r1) goto L38;
        if (3 != r1) goto L40;
    L29:
        if (r2.equals("inmobiJson") == false) goto L38;
        if (r1 == 0) goto L38;
        if (1 == r1) goto L38;
        if (3 == r1) goto L38;
        if (2 == r1) goto L38;
        return this.h;
    }

    public final void r0() {
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        Intrinsics.o("setup ", this);
        String r2 = vc.b();
        AdConfig r5 = null;
        Config r3 = u2.a.a("ads", r2, null);
        if ((r3 instanceof AdConfig) == false) goto L5;
        r5 = (AdConfig) r3;
    L5:
        this.b = r5;
        l5 r4 = this.j;
        if (r4 == null) goto L9;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r4.a("a", Intrinsics.o("timeOutConfiguration getter ", this));
    L9:
        AdConfig r0 = this.b;
        Intrinsics.e(r0);
        this.d = r0.getTimeouts();
        d((byte) 0);
        this.e = new com.inmobi.media.n0(this, this, this.t);
        this.i = new HashMap();
        this.k = -1;
        this.l = new Handler(Looper.getMainLooper());
        this.m = false;
        this.v = new vd(this);
    }

    @Nullable
    public final AdMetaInfo s() {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("adMetaInfo getter ", this));
    L6:
        com.inmobi.media.e r1 = t();
        if (r1 != null) goto L10;
        return null;
    L10:
        return r1.d();
    }

    public final boolean s0() {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("shouldBlockLoadAd ", this));
    L6:
        com.inmobi.media.e r1 = t();
        if (r1 != null) goto L9;
    L23:
        if (r1 != null) goto L30;
        b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_NO_LONGER_AVAILABLE), true, 2131);
        l5 r2 = this.j;
        if (r2 == null) goto L28;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r2.b("a", "ad no longer available");
    L28:
        return true;
    L30:
        if (2 == this.a) goto L37;
        b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_NO_LONGER_AVAILABLE), true, 2132);
        l5 r3 = this.j;
        if (r3 == null) goto L35;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r3.b("a", Intrinsics.o("ad no longer available. state - ", Byte.valueOf(this.a)));
    L35:
        return true;
    L37:
        if (b0() == false) goto L43;
        b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_NO_LONGER_AVAILABLE), true, 2133);
        l5 r4 = this.j;
        if (r4 == null) goto L42;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r4.b("a", "ad is expired");
    L42:
        return true;
    L43:
        return false;
    L9:
        if (4 != this.a) goto L23;
        if (b0() == true) goto L23;
        AbstractC0556a r5 = y();
        if (r5 != null) goto L15;
        Unit r6 = null;
    L20:
        if (r6 != null) goto L22;
        b(2188);
    L22:
        return true;
    L15:
        l5 r7 = this.j;
        if (r7 == null) goto L19;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r7.c("a", "ad is ready - load success");
    L19:
        f(r5);
        r6 = Unit.a;
        goto L20
    }

    @Nullable
    public final com.inmobi.media.e t() {
        return a(0);
    }

    public final boolean t0() {
        if (Intrinsics.c(this.t.m(), "AB") == false) goto L14;
        AdConfig r0 = this.b;
        if (r0 != null) goto L8;
    L10:
        boolean r1 = false;
    L11:
        if (r1 == false) goto L15;
        return true;
    L15:
        return false;
    L8:
        if (r0.getSkipNetCheckHB() != true) goto L10;
        r1 = true;
        goto L11
    L14:
        return false;
    }

    @Nullable
    public final String u() {
        com.inmobi.media.m0 r0 = this.u;
        if (r0 != null) goto L6;
        return null;
    L6:
        return r0.c();
    }

    public void u0() {
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("signalAvailabilityChange ", this));
        return;
    }

    @NotNull
    public HashMap<String, String> v() {
        return new HashMap();
    }

    public void v0() {
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("signalSuccess ", this));
        return;
    }

    @NotNull
    public final com.inmobi.media.n0 w() {
        l5 r0 = this.j;
        if (r0 == null) goto L7;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("adStore getter ", this));
    L7:
        if (this.e != null) goto L9;
        this.e = new com.inmobi.media.n0(this, this, this.t);
    L9:
        com.inmobi.media.n0 r1 = this.e;
        Intrinsics.e(r1);
        return r1;
    }

    @UiThread
    public final void w0() {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("startLoadingHTMLAd ", this));
    L6:
        ub r1 = null;
        e(this.w);     // Catch: Exception -> L46
        l5 r3 = this.j;     // Catch: Exception -> L46
        if (r3 == null) goto L21;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");     // Catch: Exception -> L46
        com.inmobi.media.m0 r5 = this.u;     // Catch: Exception -> L46
        if (r5 == null) goto L18;
        LinkedList<com.inmobi.media.e> r6 = r5.f();     // Catch: Exception -> L46
        if (r6 == null) goto L18;
        com.inmobi.media.e r7 = r6.get(this.w);     // Catch: Exception -> L46
        if (r7 == null) goto L18;
        String r8 = r7.s();     // Catch: Exception -> L46
    L20:
        r3.c("a", Intrinsics.o("Loading ad with impressionId : ", r8));     // Catch: Exception -> L46
    L18:
        r8 = null;
    L21:
        ub r4 = this.g.get(this.w);     // Catch: Exception -> L46
        String r9 = M();     // Catch: Exception -> L46
        if (Intrinsics.c(r9, "html") == false) goto L32;
        l5 r10 = this.j;     // Catch: Exception -> L46
        if (r10 == null) goto L28;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");     // Catch: Exception -> L46
        r10.c("a", Intrinsics.o("loading into weview for ", M()));     // Catch: Exception -> L46
    L28:
        if (r4 == null) goto L40;
        r4.c(c(this.w));     // Catch: Exception -> L46
    L40:
        a(true, r4);     // Catch: Exception -> L46
        if (r4 != null) goto L43;
        return;
    L43:
        if (Intrinsics.c(M(), "htmlUrl") == false) goto L61;
        k(r4);     // Catch: Exception -> L46
        return;
    L61:
        return;
    L32:
        if (Intrinsics.c(r9, "htmlUrl") == false) goto L40;
        l5 r11 = this.j;     // Catch: Exception -> L46
        if (r11 == null) goto L37;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");     // Catch: Exception -> L46
        r11.c("a", Intrinsics.o("loading into weview for ", M()));     // Catch: Exception -> L46
    L37:
        if (r4 == null) goto L40;
        r4.e(c(this.w));     // Catch: Exception -> L46
    L46:
        e = move-exception;
        l5 r12 = this.j;
        if (r12 == null) goto L51;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r12.c("a", Intrinsics.o("Loading ad markup into container encountered an unexpected error: ", e.getMessage()));
    L51:
        w5.a.a(new g2(e));
        int r2 = this.w;
        if (r2 >= 0) goto L54;
    L56:
        b(r1, 2135);
        return;
    L54:
        if (r2 >= this.g.size()) goto L56;
        r1 = this.g.get(this.w);
        goto L56
    }

    @NotNull
    public abstract String x();

    public final void x0() {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("submitAdLoadCalled ", this));
    L6:
        HashMap r1 = new HashMap();
        a(r1);
        c("AdLoadCalled", r1);
    }

    @Nullable
    public final AbstractC0556a y() {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", Intrinsics.o("adUnitEventListener getter ", this));
    L6:
        AbstractC0556a r1 = this.f.get();
        if (r1 != null) goto L12;
        l5 r2 = this.j;
        if (r2 == null) goto L12;
        r2.b("InMobi", "Listener was garbage collected. Unable to give callback");
    L12:
        return r1;
    }

    public final void y0() {
        l5 r0 = this.j;
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue("a", "TAG");
        r0.a("a", "submitAdLoadSuccessfulEvent ADunit markuptype : " + M() + ' ' + this);
    L6:
        HashMap r1 = new HashMap();
        long r2 = this.I.c;
        ScheduledExecutorService r3 = me.a;
        r1.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - r2));
        r1.put("markupType", M());
        com.inmobi.media.e r4 = B();
        if (r4 == null) goto L13;
        String r5 = r4.p();
        if (r5 == null) goto L13;
        r1.put("creativeType", '\"' + r5 + '\"');
    L13:
        h6 r6 = this.E;
        if (r6 == null) goto L17;
        r1.put("retryCount", Integer.valueOf(r6.b));
    L17:
        com.inmobi.media.m0 r7 = this.u;
        if (r7 == null) goto L25;
        Boolean r8 = r7.o();
        if (r8 == null) goto L25;
        r1.put("isRewarded", Boolean.valueOf(r8.booleanValue()));
    L25:
        if (X().length() <= 0) goto L27;
        boolean r9 = true;
    L28:
        if (r9 == false) goto L30;
        r1.put("metadataBlob", X());
    L30:
        a(r1);
        c("AdLoadSuccessful", r1);
        return;
    L27:
        r9 = false;
        goto L28
    }

    @NotNull
    public final com.inmobi.media.p0 z() {
        return this.I;
    }

    public final void z0() {
        HashMap r0 = new HashMap();
        a(r0);
        r0.put("markupType", M());
        long r1 = this.I.h;
        ScheduledExecutorService r3 = me.a;
        r0.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - r1));
        r0.put("metadataBlob", X());
        h6 r2 = this.E;
        if (r2 == null) goto L6;
        r0.put("retryCount", Integer.valueOf(r2.b));
    L6:
        com.inmobi.media.m0 r4 = this.u;
        if (r4 == null) goto L13;
        Boolean r5 = r4.o();
        if (r5 == null) goto L13;
        r0.put("isRewarded", Boolean.valueOf(r5.booleanValue()));
    L13:
        com.inmobi.media.e r6 = B();
        if (r6 == null) goto L20;
        String r7 = r6.p();
        if (r7 == null) goto L20;
        r0.put("creativeType", '\"' + r7 + '\"');
    L20:
        c("ParseSuccess", r0);
    }
}
