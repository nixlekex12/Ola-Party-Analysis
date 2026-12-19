package com.yy.mobile.framework.revenuesdk.gift;

import android.content.Context;
import android.os.SystemClock;
import androidx.annotation.AnyThread;
import androidx.annotation.MainThread;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.mobile.framework.revenuesdk.gift.cache.GiftListDiskCacheV2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@VisibleForTesting
public final class GiftListControlV2 implements n {

    @NotNull
    public static final GiftListControlV2 a = null;
    private static final List<com.yy.mobile.framework.revenuesdk.gift.cache.a> b = null;

    @NotNull
    private static final com.yy.mobile.framework.revenuesdk.gift.cache.a c = null;
    private static com.yy.mobile.framework.revenuesdk.baseapi.data.c d;

    @NotNull
    private static final Map<String, o<com.yy.mobile.framework.revenuesdk.baseapi.protocolbase.c>> e = null;
    private static long f;

    @NotNull
    private static final Map<com.yy.mobile.framework.revenuesdk.gift.requestparam.g, LoadGiftListTask> g = null;

    @NotNull
    private static final Map<com.yy.mobile.framework.revenuesdk.gift.requestparam.g, Long> h = null;
    private static int i;

    @Metadata
    @VisibleForTesting
    public static final class LoadGiftListTask implements Runnable, o<com.yy.mobile.framework.revenuesdk.baseapi.protocolbase.c> {

        @NotNull
        private static final a n = null;

        @NotNull
        private final String a;

        @NotNull
        private final com.yy.mobile.framework.revenuesdk.gift.requestparam.g b;
        private final boolean c;
        private final long d;

        @NotNull
        private final Set<o<com.yy.mobile.framework.revenuesdk.gift.callbackresult.d>> f;

        @NotNull
        private final Set<o<String>> g;
        private final String h;
        private volatile int i;

        @NotNull
        private volatile String j;

        @NotNull
        private final Map<String, Object> k;

        @NotNull
        private final kotlin.j l;

        @Nullable
        private com.yy.mobile.framework.revenuesdk.gift.protocol.b m;

        @Metadata
        private static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker r1) {
                this();
            }
        }

        static {
            n = new a(null);
        }

        public LoadGiftListTask(@NotNull String r2, @NotNull com.yy.mobile.framework.revenuesdk.gift.requestparam.g r3, boolean r4) {
            Intrinsics.checkNotNullParameter(r2, "seq");
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = SystemClock.elapsedRealtime();
            this.f = new LinkedHashSet();
            this.g = new LinkedHashSet();
            this.h = com.yy.mobile.framework.revenuesdk.baseapi.utils.g.a();
            this.j = "";
            this.k = new ConcurrentHashMap();
            this.l = kotlin.k.b(new GiftListControlV2$LoadGiftListTask$cacheResult$2(this));
        }

        private final void A(com.yy.mobile.framework.revenuesdk.gift.protocol.b r1) {
            monitor-enter(this);
            this.m = r1;     // Catch: Throwable -> L6
            Unit r2 = Unit.a;     // Catch: Throwable -> L6
            monitor-exit(this);
            return;
        L6:
            th = move-exception;
            throw th;
        }

        @WorkerThread
        private final void B(final b r3, final List<? extends GiftListFrom> r4) {
            com.yy.mobile.framework.revenuesdk.baseapi.utils.f.b().a().execute(new i(r4, this, r3));
        }

        private static final void C(List r11, LoadGiftListTask r12, b r13) {
            Intrinsics.checkNotNullParameter(r11, "$updateCache");
            Intrinsics.checkNotNullParameter(r12, "this$0");
            Intrinsics.checkNotNullParameter(r13, "$result");
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.LoadGiftListTask", "updateCache");
            Iterator r0 = GiftListControlV2.j().iterator();
        L4:
            if (r0.hasNext() == false) goto L9;
            com.yy.mobile.framework.revenuesdk.gift.cache.a r2 = (com.yy.mobile.framework.revenuesdk.gift.cache.a) r0.next();
            if (r11.contains(r2.i()) == false) goto L4;
            com.yy.mobile.framework.revenuesdk.gift.requestparam.g r1 = r12.b;
            int r3 = r1.b;
            int r4 = r1.j;
            int r5 = r1.c;
            String r6 = r1.p;
            Intrinsics.checkNotNullExpressionValue(r6, "param.language");
            String r7 = r13.b();
            String r8 = r13.d();
            r2.g(r3, r4, r5, r6, new com.yy.mobile.framework.revenuesdk.gift.cache.a.b(r13.c(), r7, "", r8));
            goto L4
        }

        public static /* synthetic */ void a(LoadGiftListTask r0, Object r1, List r2) {
            n(r0, r1, r2);
        }

        public static /* synthetic */ void b(LoadGiftListTask r0, int r1, String r2) {
            k(r0, r1, r2);
        }

        public static /* synthetic */ void c(List r0, LoadGiftListTask r1, b r2) {
            C(r0, r1, r2);
        }

        public static /* synthetic */ void d(LoadGiftListTask r0, Function0 r1) {
            q(r0, r1);
        }

        public static final /* synthetic */ void e(LoadGiftListTask r0, int r1, String r2) {
            r0.j(r1, r2);
        }

        public static final /* synthetic */ com.yy.mobile.framework.revenuesdk.gift.requestparam.g f(LoadGiftListTask r0) {
            return r0.b;
        }

        public static final /* synthetic */ void g(LoadGiftListTask r0, List r1) {
            r0.x(r1);
        }

        private final void j(final int r9, final String r10) {
            com.yy.mobile.framework.revenuesdk.gift.trace.a r0 = com.yy.mobile.framework.revenuesdk.gift.trace.a.a;
            String r1 = this.h;
            Intrinsics.checkNotNullExpressionValue(r1, "traceId");
            com.yy.mobile.framework.revenuesdk.gift.trace.a.d(r0, r1, this.i, this.j, GiftListFrom.NONE.name(), null, 16, null);
            com.yy.mobile.framework.revenuesdk.baseapi.utils.f.b().c().execute(new f(this, r9, r10));
        }

        private static final void k(LoadGiftListTask r5, int r6, String r7) {
            Intrinsics.checkNotNullParameter(r5, "this$0");
            GiftListControlV2.h(GiftListControlV2.a, r5);
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.LoadGiftListTask", "callback callOnFail: cost = " + (SystemClock.elapsedRealtime() - r5.d) + "ms");
            List r0 = r.U0(r5.f);
            r5.f.clear();
            Iterator r1 = r0.iterator();
        L3:
            String r2 = "";
            if (r1.hasNext() == false) goto L10;
            o r3 = (o) r1.next();
            if (r7 == null) goto L9;
            r2 = r7;
        L9:
            r3.onFail(r6, r2);
            goto L3
        L10:
            List r4 = r.U0(r5.g);
            r5.g.clear();
            Iterator r8 = r4.iterator();
        L12:
            if (r8.hasNext() == false) goto L18;
            o r9 = (o) r8.next();
            if (r7 != null) goto L16;
            String r10 = "";
        L17:
            r9.onFail(r6, r10);
            goto L12
        L16:
            r10 = r7;
            goto L17
        }

        private final void l(final Object r7, final List<? extends GiftListFrom> r8) {
            com.yy.mobile.framework.revenuesdk.gift.trace.a r0 = com.yy.mobile.framework.revenuesdk.gift.trace.a.a;
            String r1 = this.h;
            Intrinsics.checkNotNullExpressionValue(r1, "traceId");
            int r2 = this.i;
            String r3 = this.j;
            if ((r7 instanceof b) == false) goto L5;
            GiftListFrom r4 = ((b) r7).a();
        L6:
            r0.c(r1, r2, r3, r4.name(), this.k);
            com.yy.mobile.framework.revenuesdk.baseapi.utils.f.b().c().execute(new g(this, r7, r8));
            return;
        L5:
            r4 = GiftListFrom.REMOTE;
            goto L6
        }

        /* JADX WARN: Multi-variable type inference failed */
        static /* synthetic */ void m(LoadGiftListTask r0, Object r1, List r2, int r3, Object r4) {
            if ((r3 & 2) == 0) goto L5;
            r2 = r.p(new GiftListFrom[]{GiftListFrom.MEMORY, GiftListFrom.FILE});
        L5:
            r0.l(r1, r2);
        }

        private static final void n(LoadGiftListTask r5, Object r6, List r7) {
            Intrinsics.checkNotNullParameter(r5, "this$0");
            Intrinsics.checkNotNullParameter(r6, "$result");
            Intrinsics.checkNotNullParameter(r7, "$updateCache");
            GiftListControlV2.h(GiftListControlV2.a, r5);
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.LoadGiftListTask", "callback onSuccess: cost = " + (SystemClock.elapsedRealtime() - r5.d) + "ms");
            if ((r6 instanceof b) == false) goto L16;
            List r0 = r.U0(r5.f);
            r5.f.clear();
            Iterator r1 = r0.iterator();
        L6:
            if (r1.hasNext() == false) goto L8;
            ((o) r1.next()).onSuccess(((b) r6).e());
            goto L6
        L8:
            b r8 = (b) r6;
            if ((!r8.c().isEmpty()) == false) goto L15;
            StringBuilder r2 = new StringBuilder();
            r2.append("callOnSuccess first prop name is ");
            com.yy.mobile.framework.revenuesdk.gift.bean.f r3 = (com.yy.mobile.framework.revenuesdk.gift.bean.f) r.j0(r8.c());
            if (r3 == null) goto L13;
            String r4 = r3.f();
        L14:
            r2.append(r4);
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.LoadGiftListTask", r2.toString());
            goto L15
        L13:
            r4 = null;
        L15:
            r5.B(r8, r7);
            return;
        L16:
            List r9 = r.U0(r5.g);
            r5.g.clear();
            Iterator r10 = r9.iterator();
        L18:
            if (r10.hasNext() == false) goto L23;
            ((o) r10.next()).onSuccess(r6.toString());
            goto L18
        }

        private final boolean o() {
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.LoadGiftListTask", "checkBackupCache");
            com.yy.mobile.framework.revenuesdk.gift.cache.a r1 = GiftListControlV2.i();
            com.yy.mobile.framework.revenuesdk.gift.requestparam.g r2 = this.b;
            int r3 = r2.b;
            int r4 = r2.j;
            int r5 = r2.c;
            String r6 = r2.p;
            Intrinsics.checkNotNullExpressionValue(r6, "param.language");
            com.yy.mobile.framework.revenuesdk.gift.cache.a.c r7 = r1.b(r3, r4, r5, r6);
            if ((!r7.c().isEmpty()) == false) goto L6;
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.LoadGiftListTask", "loadGiftList success: from = " + r7.a() + "(backup), md5Version = " + r7.b() + ", length = " + r7.c().size());
            com.yy.mobile.framework.revenuesdk.gift.protocol.g r0 = new com.yy.mobile.framework.revenuesdk.gift.protocol.g(r7.d(), false, 2, null);
            r0.s("");
            this.k.put("useBackupCache", Boolean.TRUE);
            l(new b(new com.yy.mobile.framework.revenuesdk.gift.callbackresult.d(r0, r7.c(), r7.a()), ""), r.e(GiftListFrom.MEMORY));
            return true;
        L6:
            return false;
        }

        private final void p(final Function0<Unit> r3) {
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.LoadGiftListTask", "checkCache");
            com.yy.mobile.framework.revenuesdk.baseapi.utils.f.b().a().execute(new h(this, r3));
        }

        private static final void q(LoadGiftListTask r1, Function0 r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r2, "$onFail");
            if (r1.r() == false) goto L6;
            return;
        L6:
            if (r1.o() == false) goto L8;
            return;
        L8:
            r2.invoke();
        }

        private final boolean r() {
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.LoadGiftListTask", "checkNewCache");
            com.yy.mobile.framework.revenuesdk.gift.cache.a.c r1 = s();
            if (r1 != null) goto L40;
        L39:
            return false;
        L40:
            com.yy.mobile.framework.revenuesdk.gift.protocol.b r3 = t();     // Catch: JSONException -> L34
            if (r3 == null) goto L7;
        L13:
            if (r3 == null) goto L39;
            LinkedHashMap r7 = new LinkedHashMap();     // Catch: JSONException -> L34
            Iterator<T> r8 = r1.c().iterator();     // Catch: JSONException -> L34
        L16:
            if (r8.hasNext() == false) goto L18;
            com.yy.mobile.framework.revenuesdk.gift.bean.f r9 = (com.yy.mobile.framework.revenuesdk.gift.bean.f) r8.next();     // Catch: JSONException -> L34
            r7.put(Integer.valueOf(r9.h()), r9);     // Catch: JSONException -> L34
            goto L16
        L18:
            List<com.yy.mobile.framework.revenuesdk.gift.bean.e> r10 = r3.d();     // Catch: JSONException -> L34
            ArrayList r11 = new ArrayList(r.w(r10, 10));     // Catch: JSONException -> L34
            Iterator<T> r12 = r10.iterator();     // Catch: JSONException -> L34
        L20:
            if (r12.hasNext() == false) goto L29;
            com.yy.mobile.framework.revenuesdk.gift.bean.e r13 = (com.yy.mobile.framework.revenuesdk.gift.bean.e) r12.next();     // Catch: JSONException -> L34
            com.yy.mobile.framework.revenuesdk.gift.bean.f r14 = (com.yy.mobile.framework.revenuesdk.gift.bean.f) r7.get(Integer.valueOf(r13.a()));     // Catch: JSONException -> L34
            if (r14 == null) goto L25;
            r14.n(r13.d());     // Catch: JSONException -> L34
        L25:
            if (r14 == null) goto L28;
            r14.m(r13.b());     // Catch: JSONException -> L34
        L28:
            r11.add(r14);     // Catch: JSONException -> L34
            goto L20
        L29:
            List r15 = r.e0(r11);     // Catch: JSONException -> L34
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.LoadGiftListTask", "loadGiftList success: from = " + r1.a() + ", md5Version = " + r1.b() + ", length = " + r1.c().size());     // Catch: JSONException -> L34
            com.yy.mobile.framework.revenuesdk.gift.callbackresult.d r16 = new com.yy.mobile.framework.revenuesdk.gift.callbackresult.d(r3.i(), r15, r1.a());     // Catch: JSONException -> L34
            String r2 = r3.b();     // Catch: JSONException -> L34
            if (r2 != null) goto L32;
            r2 = "";
        L32:
            m(this, new b(r16, r2), null, 2, null);     // Catch: JSONException -> L34
            return true;
        L7:
            if (r1.d().length() <= 0) goto L9;
            boolean r4 = true;
        L10:
            if (r4 == false) goto L12;
            r3 = new com.yy.mobile.framework.revenuesdk.gift.protocol.b(r1.d(), false, 2, null);     // Catch: JSONException -> L34
            goto L13
        L12:
            r3 = null;
            goto L13
        L9:
            r4 = false;
        L34:
            e = move-exception;
            if (com.yy.mobile.framework.revenuesdk.baseapi.d.a() == false) goto L38;
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("Revenue.LoadGiftListTask", "onFail read cache exception", e);
            goto L39
        L38:
            throw e;
        }

        private final com.yy.mobile.framework.revenuesdk.gift.cache.a.c s() {
            return (com.yy.mobile.framework.revenuesdk.gift.cache.a.c) this.l.getValue();
        }

        private final com.yy.mobile.framework.revenuesdk.gift.protocol.b t() {
            monitor-enter(this);
            com.yy.mobile.framework.revenuesdk.gift.protocol.b r0 = this.m;     // Catch: Throwable -> L6
            monitor-exit(this);
            return r0;
        L6:
            th = move-exception;
            throw th;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r10v21, types: [T, com.yy.mobile.framework.revenuesdk.gift.protocol.b] */
        /* JADX WARN: Type inference failed for: r1v0, types: [T, com.yy.mobile.framework.revenuesdk.gift.protocol.b] */
        private final void u(com.yy.mobile.framework.revenuesdk.baseapi.protocolbase.c r10, com.yy.mobile.framework.revenuesdk.gift.cache.a.c r11) {
            final Ref$ObjectRef r0 = new Ref$ObjectRef();
            ?? r1 = new com.yy.mobile.framework.revenuesdk.gift.protocol.b(r10.g, false, 2, null);
            r0.element = r1;
            this.i = r1.e();
            this.j = ((com.yy.mobile.framework.revenuesdk.gift.protocol.b) r0.element).c();
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.LoadGiftListTask", "parse GetChannelPropsListResponse: result = " + ((com.yy.mobile.framework.revenuesdk.gift.protocol.b) r0.element).e() + ", message = " + ((com.yy.mobile.framework.revenuesdk.gift.protocol.b) r0.element).c());
            if (((com.yy.mobile.framework.revenuesdk.gift.protocol.b) r0.element).e() != 1) goto L8;
            if ((!((com.yy.mobile.framework.revenuesdk.gift.protocol.b) r0.element).a().isEmpty()) == false) goto L8;
            com.yy.mobile.framework.revenuesdk.baseapi.utils.f.b().a().execute(new a(this.b, ((com.yy.mobile.framework.revenuesdk.gift.protocol.b) r0.element).a()));
        L8:
            if (((com.yy.mobile.framework.revenuesdk.gift.protocol.b) r0.element).e() == 1) goto L10;
        L11:
            if (r11 != null) goto L13;
        L51:
            onFail(((com.yy.mobile.framework.revenuesdk.gift.protocol.b) r0.element).e(), ((com.yy.mobile.framework.revenuesdk.gift.protocol.b) r0.element).c());
            return;
        L13:
            if (r11.d().length() != 0) goto L15;
            boolean r12 = true;
        L16:
            if (r12 == true) goto L51;
            r0.element = new com.yy.mobile.framework.revenuesdk.gift.protocol.b(r11.d(), false, 2, null);
        L19:
            A((com.yy.mobile.framework.revenuesdk.gift.protocol.b) r0.element);
            LinkedHashMap r13 = new LinkedHashMap();
            if (this.c == true) goto L29;
            if (r11 == null) goto L28;
            List<com.yy.mobile.framework.revenuesdk.gift.bean.f> r14 = r11.c();
            if (r14 == null) goto L28;
            Iterator<T> r15 = r14.iterator();
        L26:
            if (r15.hasNext() == false) goto L29;
            com.yy.mobile.framework.revenuesdk.gift.bean.f r3 = (com.yy.mobile.framework.revenuesdk.gift.bean.f) r15.next();
            r13.put(Integer.valueOf(r3.h()), r3);
        L28:
            j0.h();
        L29:
            List<com.yy.mobile.framework.revenuesdk.gift.bean.e> r16 = ((com.yy.mobile.framework.revenuesdk.gift.protocol.b) r0.element).d();
            ArrayList r4 = new ArrayList();
            Iterator<T> r17 = r16.iterator();
        L31:
            if (r17.hasNext() == false) goto L41;
            Object r5 = r17.next();
            com.yy.mobile.framework.revenuesdk.gift.bean.e r6 = (com.yy.mobile.framework.revenuesdk.gift.bean.e) r5;
            com.yy.mobile.framework.revenuesdk.gift.bean.f r7 = (com.yy.mobile.framework.revenuesdk.gift.bean.f) r13.get(Integer.valueOf(r6.a()));
            if (r7 != null) goto L36;
        L34:
            boolean r8 = true;
        L39:
            if (r8 == false) goto L31;
            r4.add(r5);
            goto L31
        L36:
            if (r6.c() != r7.k()) goto L34;
            r8 = false;
            goto L39
        L41:
            ArrayList r18 = new ArrayList(r.w(r4, 10));
            Iterator r19 = r4.iterator();
        L43:
            if (r19.hasNext() == false) goto L45;
            r18.add(Integer.valueOf(((com.yy.mobile.framework.revenuesdk.gift.bean.e) r19.next()).a()));
            goto L43
        L45:
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.LoadGiftListTask", "need update propsIds = " + r18);
            if (r18.isEmpty() == false) goto L49;
            p(new GiftListControlV2$LoadGiftListTask$handleChannelPropsListResponse$2(this, r0));
            return;
        L49:
            this.k.put("allGiftCount", Integer.valueOf(((com.yy.mobile.framework.revenuesdk.gift.protocol.b) r0.element).d().size()));
            this.k.put("updateGiftCount", Integer.valueOf(r18.size()));
            x(r18);
            return;
        L15:
            r12 = false;
            goto L16
        L10:
            if (((com.yy.mobile.framework.revenuesdk.gift.protocol.b) r0.element).d().isEmpty() == false) goto L19;
            goto L11
        }

        private final void v(com.yy.mobile.framework.revenuesdk.baseapi.protocolbase.c r9, com.yy.mobile.framework.revenuesdk.gift.cache.a.c r10) {
            com.yy.mobile.framework.revenuesdk.gift.protocol.i r0 = new com.yy.mobile.framework.revenuesdk.gift.protocol.i(r9.g, false, 2, null);
            this.i = r0.c();
            this.j = r0.a();
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.LoadGiftListTask", "parse GetPropsDetailResponse: result = " + r0.c() + ", message = " + r0.a());
            if (r0.c() == 1) goto L6;
            onFail(r0.c(), r0.a());
            return;
        L6:
            if (r10 == null) goto L9;
            List<com.yy.mobile.framework.revenuesdk.gift.bean.f> r11 = r10.c();
            if (r11 == null) goto L9;
        L10:
            LinkedHashMap r12 = new LinkedHashMap();
            Iterator<T> r13 = r11.iterator();
        L12:
            if (r13.hasNext() == false) goto L14;
            com.yy.mobile.framework.revenuesdk.gift.bean.f r4 = (com.yy.mobile.framework.revenuesdk.gift.bean.f) r13.next();
            r12.put(Integer.valueOf(r4.h()), r4);
            goto L12
        L14:
            Iterator<T> r14 = r0.b().iterator();
        L16:
            if (r14.hasNext() == false) goto L18;
            com.yy.mobile.framework.revenuesdk.gift.bean.f r5 = (com.yy.mobile.framework.revenuesdk.gift.bean.f) r14.next();
            r12.put(Integer.valueOf(r5.h()), r5);
            goto L16
        L18:
            com.yy.mobile.framework.revenuesdk.gift.protocol.b r15 = t();
            if (r15 != null) goto L22;
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.h("Revenue.LoadGiftListTask", "The channelPropsListResponse here should not be null, it needs to be checked");
            onFail(r0.c(), r0.a());
            return;
        L22:
            List<com.yy.mobile.framework.revenuesdk.gift.bean.e> r1 = r15.d();
            ArrayList r6 = new ArrayList(r.w(r1, 10));
            Iterator<T> r2 = r1.iterator();
        L24:
            if (r2.hasNext() == false) goto L33;
            com.yy.mobile.framework.revenuesdk.gift.bean.e r7 = (com.yy.mobile.framework.revenuesdk.gift.bean.e) r2.next();
            com.yy.mobile.framework.revenuesdk.gift.bean.f r8 = (com.yy.mobile.framework.revenuesdk.gift.bean.f) r12.get(Integer.valueOf(r7.a()));
            if (r8 == null) goto L29;
            r8.n(r7.d());
        L29:
            if (r8 == null) goto L32;
            r8.m(r7.b());
        L32:
            r6.add(r8);
            goto L24
        L33:
            List r16 = r.e0(r6);
            if (r16.isEmpty() == false) goto L37;
            onFail(r0.c(), r0.a());
            return;
        L37:
            GiftListControlV2.a.p().put(this.b, Long.valueOf(SystemClock.elapsedRealtime()));
            com.yy.mobile.framework.revenuesdk.gift.callbackresult.d r3 = new com.yy.mobile.framework.revenuesdk.gift.callbackresult.d(r15.i(), r16, GiftListFrom.REMOTE);
            String r17 = r15.b();
            if (r17 != null) goto L40;
            r17 = "";
        L40:
            m(this, new b(r3, r17), null, 2, null);
            return;
        L9:
            r11 = r.m();
            goto L10
        }

        private final void x(List<Integer> r19) {
            String r2 = com.yy.mobile.framework.revenuesdk.baseapi.utils.d.a();
            Intrinsics.checkNotNullExpressionValue(r2, "newSeqNumber()");
            com.yy.mobile.framework.revenuesdk.gift.requestparam.g r1 = this.b;
            String r3 = r1.m;
            if (r3 != null) goto L5;
            r3 = "";
        L5:
            long r5 = r1.d;
            int r7 = r1.a;
            int r8 = r1.b;
            String r9 = r1.k;
            if (r9 != null) goto L8;
            r9 = "";
        L8:
            int r10 = r1.n;
            String r12 = r1.i;
            if (r12 != null) goto L11;
            r12 = "";
        L11:
            String r11 = r9;
            String r13 = r12;
            com.yy.mobile.framework.revenuesdk.gift.protocol.h r17 = new com.yy.mobile.framework.revenuesdk.gift.protocol.h(r2, r3, r5, r7, r8, r11, r10, 0, r13, r1.j, r1.c, r19, TJ.FLAG_FORCESSE3, null);
            GiftListControlV2.m().put(r17.c(), this);
            com.yy.mobile.framework.revenuesdk.gift.c.c().h(r17.c(), this);
            com.yy.mobile.framework.revenuesdk.baseapi.data.c r4 = GiftListControlV2.l();
            if (r4 != null) goto L14;
            Intrinsics.x("dataSender");
            r4 = null;
        L14:
            r4.e(this.b.a, r17.c(), this.b.l, j0.e(kotlin.o.a("pageid", com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.b.b.d())), r17.b());
        }

        private final void y(String r33) {
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.LoadGiftListTask", "sendRemoteRequest start: lastMd5Hash = " + r33);
            if ((!this.g.isEmpty()) == false) goto L23;
            String r4 = this.a;
            com.yy.mobile.framework.revenuesdk.gift.requestparam.g r1 = this.b;
            String r5 = r1.m;
            if (r5 != null) goto L7;
            r5 = "";
        L7:
            long r6 = r1.d;
            int r8 = r1.a;
            int r9 = r1.b;
            String r10 = r1.k;
            if (r10 != null) goto L10;
            r10 = "";
        L10:
            long r13 = r1.f;
            long r11 = r1.e;
            long r14 = r1.g;
            int r2 = r1.n;
            String r3 = r1.h;
            if (r3 != null) goto L13;
            String r20 = "";
        L14:
            String r7 = r1.i;
            if (r7 != null) goto L17;
            String r22 = "";
        L18:
            int r12 = r1.j;
            String r15 = r1.o;
            if (r15 != null) goto L21;
            String r24 = "";
        L22:
            com.yy.mobile.framework.revenuesdk.baseapi.protocolbase.a r29 = new com.yy.mobile.framework.revenuesdk.gift.protocol.f(r4, r5, r6, r8, r9, r10, r11, r13, r14, r2, 0, r33, r20, 0, r22, r12, r24, r1.c, r1.q ? 1 : 0, 9216, null);
        L44:
            com.yy.mobile.framework.revenuesdk.gift.c.c().h(this.a, this);
            com.yy.mobile.framework.revenuesdk.baseapi.data.c r0 = GiftListControlV2.l();
            if (r0 != null) goto L47;
            Intrinsics.x("dataSender");
            r0 = null;
        L47:
            com.yy.mobile.framework.revenuesdk.baseapi.data.c r16 = r0;
            com.yy.mobile.framework.revenuesdk.gift.requestparam.g r17 = this.b;
            r16.e(r17.a, this.a, r17.l, j0.e(kotlin.o.a("pageid", com.yy.mobile.framework.revenuesdk.baseapi.reporter.trace.b.b.d())), r29.b());
            return;
        L21:
            r24 = r15;
            goto L22
        L17:
            r22 = r7;
            goto L18
        L13:
            r20 = r3;
            goto L14
        L23:
            String r18 = this.a;
            com.yy.mobile.framework.revenuesdk.gift.requestparam.g r19 = this.b;
            String r21 = r19.m;
            if (r21 != null) goto L26;
            String r23 = "";
        L27:
            long r25 = r19.d;
            int r26 = r19.a;
            int r27 = r19.b;
            String r28 = r19.k;
            if (r28 != null) goto L30;
            String r110 = "";
        L31:
            long r111 = r19.f;
            long r112 = r19.e;
            long r30 = r19.g;
            int r113 = r19.n;
            String r31 = r19.h;
            if (r31 != null) goto L34;
            String r210 = "";
        L35:
            String r32 = r19.i;
            if (r32 != null) goto L38;
            String r211 = "";
        L39:
            int r34 = r19.j;
            String r35 = r19.o;
            if (r35 != null) goto L42;
            String r212 = "";
        L43:
            r29 = new com.yy.mobile.framework.revenuesdk.gift.protocol.a(r18, r23, r25, r26, r27, r110, r112, r111, r30, r113, 0, r33, r210, 0, r211, r34, r212, r19.c, r19.q ? 1 : 0, r19.r ? 1 : 0, 9216, null);
            goto L44
        L42:
            r212 = r35;
            goto L43
        L38:
            r211 = r32;
            goto L39
        L34:
            r210 = r31;
            goto L35
        L30:
            r110 = r28;
            goto L31
        L26:
            r23 = r21;
            goto L27
        }

        static /* synthetic */ void z(LoadGiftListTask r0, String r1, int r2, Object r3) {
            if ((r2 & 1) == 0) goto L5;
            r1 = "";
        L5:
            r0.y(r1);
        }

        public final boolean h(@Nullable o<com.yy.mobile.framework.revenuesdk.gift.callbackresult.d> r4) {
            if ((!this.g.isEmpty()) == false) goto L5;
            return false;
        L5:
            if (r4 != null) goto L7;
        L10:
            return false;
        L7:
            if (this.f.size() >= 1) goto L10;
            this.f.add(r4);
            return true;
        }

        public final boolean i(@Nullable o<String> r4) {
            if ((!this.f.isEmpty()) == false) goto L5;
            return false;
        L5:
            if (r4 != null) goto L7;
        L10:
            return false;
        L7:
            if (this.g.size() >= 1) goto L10;
            this.g.add(r4);
            return true;
        }

        @Override // com.yy.mobile.framework.revenuesdk.gift.o
        public void onFail(final int r3, @Nullable final String r4) {
            this.i = r3;
            if (r4 != null) goto L5;
            String r0 = "";
        L6:
            this.j = r0;
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.LoadGiftListTask", "sendRemoteRequest onFail: code = " + r3 + ", failReason = " + r4 + ", thread = " + Thread.currentThread().getName());
            if ((!this.g.isEmpty()) == false) goto L10;
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.LoadGiftListTask", "has stringCallback");
            j(r3, r4);
            return;
        L10:
            p(new GiftListControlV2$LoadGiftListTask$onFail$1(this, r3, r4));
            return;
        L5:
            r0 = r4;
            goto L6
        }

        @Override // com.yy.mobile.framework.revenuesdk.gift.o
        public /* bridge */ /* synthetic */ void onSuccess(com.yy.mobile.framework.revenuesdk.baseapi.protocolbase.c r1) {
            w(r1);
        }

        @Override // java.lang.Runnable
        public void run() {
            GiftListControlV2.a.q().put(this.b, this);
            String r1 = "";
            if (this.c == false) goto L5;
        L21:
            com.yy.mobile.framework.revenuesdk.gift.trace.a r6 = com.yy.mobile.framework.revenuesdk.gift.trace.a.a;
            com.yy.mobile.framework.revenuesdk.gift.requestparam.g r7 = this.b;
            String r8 = this.h;
            Intrinsics.checkNotNullExpressionValue(r8, "traceId");
            r6.b(r7, r8, this.c, r1, this.g.isEmpty(), true);
            Long r0 = GiftListControlV2.a.p().get(this.b);
            if (r0 == null) goto L24;
            long r3 = r0.longValue();
        L26:
            if ((SystemClock.elapsedRealtime() - r3) > GiftListControlV2.k()) goto L29;
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.LoadGiftListTask", "cache still valid， only use cache");
            p(new GiftListControlV2$LoadGiftListTask$run$1(this));
            return;
        L29:
            y(r1);
            return;
        L24:
            r3 = 0;
            goto L26
        L5:
            if ((!this.g.isEmpty()) == true) goto L7;
        L12:
            Iterator r2 = GiftListControlV2.j().iterator();
        L14:
            if (r2.hasNext() == false) goto L21;
            com.yy.mobile.framework.revenuesdk.gift.cache.a r4 = (com.yy.mobile.framework.revenuesdk.gift.cache.a) r2.next();
            com.yy.mobile.framework.revenuesdk.gift.requestparam.g r5 = this.b;
            int r9 = r5.j;
            int r10 = r5.b;
            int r11 = r5.c;
            String r12 = r5.p;
            Intrinsics.checkNotNullExpressionValue(r12, "language");
            String r13 = r4.e(r10, r9, r11, r12);
            if (r13.length() <= 0) goto L18;
            boolean r14 = true;
        L19:
            if (r14 == false) goto L14;
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.LoadGiftListTask", "lastMd5Hash success: cache = " + r4.i() + ", result = " + r13);
            r1 = r13;
            goto L21
        L18:
            r14 = false;
            goto L19
        L7:
            if ((this.b instanceof com.yy.mobile.framework.revenuesdk.gift.requestparam.f) == false) goto L12;
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.LoadGiftListTask", "use LoadAllGiftJsonParam.lastMd5Hash");
            String r15 = ((com.yy.mobile.framework.revenuesdk.gift.requestparam.f) this.b).s;
            if (r15 == null) goto L21;
            r1 = r15;
            goto L21
        }

        @WorkerThread
        public void w(@NotNull com.yy.mobile.framework.revenuesdk.baseapi.protocolbase.c r5) {
            Intrinsics.checkNotNullParameter(r5, "responseData");
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.LoadGiftListTask", "sendRemoteRequest onSuccess: result = " + r5.c + ", appId = " + r5.e + ", version = " + r5.f + ", thread = " + Thread.currentThread().getName() + ", cmd = " + r5.d);
            if ((!this.g.isEmpty()) == false) goto L9;
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.LoadGiftListTask", "has stringCallback");
            com.yy.mobile.framework.revenuesdk.gift.protocol.l r0 = new com.yy.mobile.framework.revenuesdk.gift.protocol.l(r5.g);
            this.i = r0.b();
            String r1 = r0.a();
            Intrinsics.checkNotNullExpressionValue(r1, "response.message");
            this.j = r1;
            if (r0.b() != 1) goto L7;
            String r6 = r5.g;
            Intrinsics.checkNotNullExpressionValue(r6, "responseData.jsonMsg");
            m(this, r6, null, 2, null);
            return;
        L7:
            onFail(r0.b(), r0.a());
            return;
        L9:
            int r2 = r5.d;
            if (r2 != 2081) goto L12;
            u(r5, s());
            return;
        L12:
            if (r2 != 2082) goto L19;
            v(r5, s());
            return;
        }
    }

    @Metadata
    private static final class a implements Runnable {

        @NotNull
        private final com.yy.mobile.framework.revenuesdk.gift.requestparam.g a;

        @NotNull
        private final List<com.yy.mobile.framework.revenuesdk.gift.bean.e> b;
        private final long c;

        public a(@NotNull com.yy.mobile.framework.revenuesdk.gift.requestparam.g r2, @NotNull List<com.yy.mobile.framework.revenuesdk.gift.bean.e> r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
            Intrinsics.checkNotNullParameter(r3, "hidePropsList");
            this.a = r2;
            this.b = r3;
            this.c = SystemClock.elapsedRealtime();
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.GiftListControlV2", "clean expired cache start");
            LinkedHashMap r1 = new LinkedHashMap();
            Iterator<T> r2 = this.b.iterator();
        L4:
            if (r2.hasNext() == false) goto L6;
            com.yy.mobile.framework.revenuesdk.gift.bean.e r3 = (com.yy.mobile.framework.revenuesdk.gift.bean.e) r2.next();
            r1.put(Integer.valueOf(r3.a()), Integer.valueOf(r3.c()));
            goto L4
        L6:
            Iterator r8 = GiftListControlV2.j().iterator();
        L8:
            if (r8.hasNext() == false) goto L10;
            com.yy.mobile.framework.revenuesdk.gift.cache.a r4 = (com.yy.mobile.framework.revenuesdk.gift.cache.a) r8.next();
            com.yy.mobile.framework.revenuesdk.gift.requestparam.g r5 = this.a;
            int r6 = r5.b;
            int r7 = r5.j;
            int r9 = r5.c;
            String r10 = r5.p;
            Intrinsics.checkNotNullExpressionValue(r10, "param.language");
            r4.f(r6, r7, r9, r10, r1);
            goto L8
        L10:
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.GiftListControlV2", "clean expired cache end cost = " + (SystemClock.elapsedRealtime() - this.c) + "ms");
        }
    }

    @Metadata
    private static final class b {

        @NotNull
        private final com.yy.mobile.framework.revenuesdk.gift.callbackresult.d a;

        @NotNull
        private final String b;

        @NotNull
        private final List<com.yy.mobile.framework.revenuesdk.gift.bean.f> c;

        @NotNull
        private final String d;

        @NotNull
        private final GiftListFrom e;

        public b(@NotNull com.yy.mobile.framework.revenuesdk.gift.callbackresult.d r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, "result");
            Intrinsics.checkNotNullParameter(r3, "reduceJsonMsg");
            this.a = r2;
            this.b = r3;
            this.c = r2.j();
            this.d = r2.i();
            this.e = r2.f();
        }

        @NotNull
        public final GiftListFrom a() {
            return this.e;
        }

        @NotNull
        public final String b() {
            return this.d;
        }

        @NotNull
        public final List<com.yy.mobile.framework.revenuesdk.gift.bean.f> c() {
            return this.c;
        }

        @NotNull
        public final String d() {
            return this.b;
        }

        @NotNull
        public final com.yy.mobile.framework.revenuesdk.gift.callbackresult.d e() {
            return this.a;
        }
    }

    @Metadata
    public static final class c implements o<com.yy.mobile.framework.revenuesdk.baseapi.protocolbase.c> {
        final /* synthetic */ long a;
        final /* synthetic */ List<GiftListFrom> b;
        final /* synthetic */ com.yy.mobile.framework.revenuesdk.gift.requestparam.i c;
        final /* synthetic */ Map<Integer, com.yy.mobile.framework.revenuesdk.gift.bean.f> d;
        final /* synthetic */ Ref$ObjectRef<String> f;
        final /* synthetic */ o<com.yy.mobile.framework.revenuesdk.gift.callbackresult.f> g;
        final /* synthetic */ Ref$IntRef h;
        final /* synthetic */ List<Integer> i;

        c(long r1, List<GiftListFrom> r3, com.yy.mobile.framework.revenuesdk.gift.requestparam.i r4, Map<Integer, com.yy.mobile.framework.revenuesdk.gift.bean.f> r5, Ref$ObjectRef<String> r6, o<com.yy.mobile.framework.revenuesdk.gift.callbackresult.f> r7, Ref$IntRef r8, List<Integer> r9) {
            this.a = r1;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.f = r6;
            this.g = r7;
            this.h = r8;
            this.i = r9;
        }

        @WorkerThread
        public void a(@NotNull com.yy.mobile.framework.revenuesdk.baseapi.protocolbase.c r10) {
            Intrinsics.checkNotNullParameter(r10, "result");
            com.yy.mobile.framework.revenuesdk.gift.protocol.i r0 = new com.yy.mobile.framework.revenuesdk.gift.protocol.i(r10.g, false, 2, null);
            if ((!r0.b().isEmpty()) == false) goto L9;
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.GiftListControlV2", "loadGiftFromIdList: request success cost = " + (SystemClock.elapsedRealtime() - this.a) + "ms}");
            List<com.yy.mobile.framework.revenuesdk.gift.bean.f> r11 = r0.b();
            Map<Integer, com.yy.mobile.framework.revenuesdk.gift.bean.f> r1 = this.d;
            Iterator<T> r12 = r11.iterator();
        L6:
            if (r12.hasNext() == false) goto L8;
            com.yy.mobile.framework.revenuesdk.gift.bean.f r5 = (com.yy.mobile.framework.revenuesdk.gift.bean.f) r12.next();
            r1.put(Integer.valueOf(r5.h()), r5);
            goto L6
        L8:
            this.b.add(GiftListFrom.REMOTE);
        L10:
            List<Integer> r13 = this.c.e();
            Map<Integer, com.yy.mobile.framework.revenuesdk.gift.bean.f> r2 = this.d;
            ArrayList r6 = new ArrayList();
            Iterator<T> r14 = r13.iterator();
        L12:
            if (r14.hasNext() == false) goto L17;
            Object r7 = r14.next();
            if ((!r2.containsKey(Integer.valueOf(((Number) r7).intValue()))) == false) goto L12;
            r6.add(r7);
            goto L12
        L17:
            if ((!r6.isEmpty()) == false) goto L19;
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.h("Revenue.GiftListControlV2", "loadGiftFromIdList: notFoundPropsIdList = " + r6);
        L19:
            GiftListControlV2.n(this.g, this.h, this.c, new com.yy.mobile.framework.revenuesdk.gift.callbackresult.f(new com.yy.mobile.framework.revenuesdk.gift.protocol.g(this.f.element, false, 2, null), r.U0(this.d.values()), this.b, r6));
            return;
        L9:
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.h("Revenue.GiftListControlV2", "loadGiftFromIdList: request fail result = " + r0.c() + ", message = " + r0.a() + " cost = " + (SystemClock.elapsedRealtime() - this.a) + 'm');
            goto L10
        }

        @Override // com.yy.mobile.framework.revenuesdk.gift.o
        public void onFail(int r8, @Nullable String r9) {
            com.yy.mobile.framework.revenuesdk.baseapi.log.b.h("Revenue.GiftListControlV2", "loadGiftFromIdList: onFail code = " + r8 + ", failReason = " + r9 + " cost = " + (SystemClock.elapsedRealtime() - this.a) + 'm');
            GiftListControlV2.n(this.g, this.h, this.c, new com.yy.mobile.framework.revenuesdk.gift.callbackresult.f(new com.yy.mobile.framework.revenuesdk.gift.protocol.g(this.f.element, false, 2, null), r.U0(this.d.values()), this.b, this.i));
        }

        @Override // com.yy.mobile.framework.revenuesdk.gift.o
        public /* bridge */ /* synthetic */ void onSuccess(com.yy.mobile.framework.revenuesdk.baseapi.protocolbase.c r1) {
            a(r1);
        }
    }

    static {
        a = new GiftListControlV2();
        b = Collections.synchronizedList(new ArrayList());
        c = new com.yy.mobile.framework.revenuesdk.gift.cache.c();
        e = new ConcurrentHashMap();
        g = new ConcurrentHashMap();
        h = new ConcurrentHashMap();
    }

    private GiftListControlV2() {
    }

    public static /* synthetic */ void f(com.yy.mobile.framework.revenuesdk.gift.requestparam.i r0, o r1) {
        r(r0, r1);
    }

    public static /* synthetic */ void g(com.yy.mobile.framework.revenuesdk.baseapi.protocolbase.c r0) {
        t(r0);
    }

    public static final /* synthetic */ void h(GiftListControlV2 r0, LoadGiftListTask r1) {
        r0.o(r1);
    }

    public static final /* synthetic */ com.yy.mobile.framework.revenuesdk.gift.cache.a i() {
        return c;
    }

    public static final /* synthetic */ List j() {
        return b;
    }

    public static final /* synthetic */ long k() {
        return f;
    }

    public static final /* synthetic */ com.yy.mobile.framework.revenuesdk.baseapi.data.c l() {
        return d;
    }

    public static final /* synthetic */ Map m() {
        return e;
    }

    public static final /* synthetic */ void n(o r0, Ref$IntRef r1, com.yy.mobile.framework.revenuesdk.gift.requestparam.i r2, com.yy.mobile.framework.revenuesdk.gift.callbackresult.f r3) {
        s(r0, r1, r2, r3);
    }

    private final void o(LoadGiftListTask r3) {
        Iterator<Map.Entry<com.yy.mobile.framework.revenuesdk.gift.requestparam.g, LoadGiftListTask>> r0 = g.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        if (Intrinsics.c(r0.next().getValue(), r3) == false) goto L4;
        r0.remove();
        goto L4
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v20, types: [T, java.lang.String] */
    private static final void r(com.yy.mobile.framework.revenuesdk.gift.requestparam.i r38, o r39) {
        Intrinsics.checkNotNullParameter(r38, "$param");
        Intrinsics.checkNotNullParameter(r39, "$callback");
        long r1 = SystemClock.elapsedRealtime();
        Ref$IntRef r8 = new Ref$IntRef();
        r8.element = Integer.MAX_VALUE;
        com.yy.mobile.framework.revenuesdk.baseapi.utils.g.a();
        LinkedHashMap r5 = new LinkedHashMap();
        Ref$ObjectRef r6 = new Ref$ObjectRef();
        r6.element = "";
        ArrayList r3 = new ArrayList();
        Iterator<com.yy.mobile.framework.revenuesdk.gift.cache.a> r4 = b.iterator();
    L3:
        String r13 = "Revenue.GiftListControlV2";
        if (r4.hasNext() == false) goto L34;
        com.yy.mobile.framework.revenuesdk.gift.cache.a r9 = r4.next();
        if (r38.c().contains(r9.i()) == false) goto L3;
        com.yy.mobile.framework.revenuesdk.gift.cache.a.c r0 = r9.a(r38.a(), 0, r38.b(), r38.d(), r38.e());
        if (r0.d().length() <= 0) goto L11;
        boolean r11 = true;
    L12:
        if (r11 == false) goto L15;
        r6.element = r0.d();
    L15:
        if ((!r0.c().isEmpty()) == false) goto L3;
        List<com.yy.mobile.framework.revenuesdk.gift.bean.f> r12 = r0.c();
        ArrayList r14 = new ArrayList();
        Iterator r15 = r12.iterator();
    L18:
        if (r15.hasNext() == false) goto L23;
        Iterator<com.yy.mobile.framework.revenuesdk.gift.cache.a> r18 = r4;
        Object r7 = r15.next();
        Iterator r20 = r15;
        String r21 = r13;
        if (r38.e().contains(Integer.valueOf(((com.yy.mobile.framework.revenuesdk.gift.bean.f) r7).h())) == false) goto L22;
        r14.add(r7);
    L22:
        r4 = r18;
        r15 = r20;
        r13 = r21;
        goto L18
    L23:
        Iterator<com.yy.mobile.framework.revenuesdk.gift.cache.a> r19 = r4;
        String r22 = r13;
        if ((!r14.isEmpty()) == false) goto L33;
        r3.add(r0.a());
        Iterator r2 = r14.iterator();
    L27:
        if (r2.hasNext() == false) goto L29;
        com.yy.mobile.framework.revenuesdk.gift.bean.f r10 = (com.yy.mobile.framework.revenuesdk.gift.bean.f) r2.next();
        r5.put(Integer.valueOf(r10.h()), r10);
        goto L27
    L29:
        r8.element = b.indexOf(r9);
        if (r5.size() < r38.e().size()) goto L33;
        s(r39, r8, r38, new com.yy.mobile.framework.revenuesdk.gift.callbackresult.f(new com.yy.mobile.framework.revenuesdk.gift.protocol.g((String) r6.element, false, 2, null), r.U0(r5.values()), r3, null, 8, null));
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f(r22, "loadGiftFromIdList: hit cache param = " + r38 + ", giftListFrom = " + r3 + ", cost = " + (SystemClock.elapsedRealtime() - r1) + "ms");
        return;
    L33:
        r4 = r19;
        goto L3
    L11:
        r11 = false;
        goto L12
    L34:
        List<Integer> r16 = r38.e();
        ArrayList r17 = new ArrayList();
        Iterator<T> r110 = r16.iterator();
    L36:
        if (r110.hasNext() == false) goto L40;
        Object r111 = r110.next();
        if ((!r5.containsKey(Integer.valueOf(((Number) r111).intValue()))) == false) goto L36;
        r17.add(r111);
        goto L36
    L40:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.GiftListControlV2", "loadGiftFromIdList: cache miss param = " + r38 + ", needFetchRemoteIdList = " + r17 + ", cost = " + (SystemClock.elapsedRealtime() - r1) + "ms");
        r8.element = Integer.MAX_VALUE;
        String r112 = com.yy.mobile.framework.revenuesdk.baseapi.utils.d.a();
        c r113 = new c(r1, r3, r38, r5, r6, r39, r8, r17);
        com.yy.mobile.framework.revenuesdk.gift.c.c().h(r112, r113);
        int r27 = i;
        int r28 = r38.a();
        int r34 = r38.b();
        long r25 = r38.f();
        Intrinsics.checkNotNullExpressionValue(r112, "seqId");
        com.yy.mobile.framework.revenuesdk.gift.protocol.h r23 = new com.yy.mobile.framework.revenuesdk.gift.protocol.h(r112, null, r25, r27, r28, null, 0, 0, null, 0, r34, r17, 994, null);
        e.put(r112, r113);
        com.yy.mobile.framework.revenuesdk.baseapi.data.c r24 = d;
        if (r24 != null) goto L43;
        Intrinsics.x("dataSender");
        com.yy.mobile.framework.revenuesdk.baseapi.data.c r114 = null;
    L44:
        r114.e(i, r112, null, j0.h(), r23.b());
        return;
    L43:
        r114 = r24;
        goto L44
    }

    private static final void s(o<com.yy.mobile.framework.revenuesdk.gift.callbackresult.f> r9, Ref$IntRef r10, com.yy.mobile.framework.revenuesdk.gift.requestparam.i r11, com.yy.mobile.framework.revenuesdk.gift.callbackresult.f r12) {
        r9.onSuccess(r12);
        List<com.yy.mobile.framework.revenuesdk.gift.cache.a> r13 = b;
        Intrinsics.checkNotNullExpressionValue(r13, "cacheRegistry");
        Iterator<T> r14 = r13.iterator();
        int r0 = 0;
    L4:
        if (r14.hasNext() == false) goto L12;
        Object r1 = r14.next();
        int r2 = r0 + 1;
        if (r0 >= 0) goto L8;
        r.v();
    L8:
        com.yy.mobile.framework.revenuesdk.gift.cache.a r3 = (com.yy.mobile.framework.revenuesdk.gift.cache.a) r1;
        if (r10.element <= r0) goto L11;
        r3.h(r11.a(), 0, r11.b(), r11.d(), r12.i());
    L11:
        r0 = r2;
        goto L4
    }

    private static final void t(com.yy.mobile.framework.revenuesdk.baseapi.protocolbase.c r3) {
        Intrinsics.checkNotNullParameter(r3, "$responseData");
        o<com.yy.mobile.framework.revenuesdk.baseapi.protocolbase.c> r1 = e.remove(r3.h);     // Catch: JSONException -> L10
        if (r1 == null) goto L6;
        r1.onSuccess(r3);     // Catch: JSONException -> L10
        Unit r4 = Unit.a;     // Catch: JSONException -> L10
    L7:
        if (r4 != null) goto L18;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.h("Revenue.GiftListControlV2", "onResponseData not find task");     // Catch: JSONException -> L10
        return;
    L18:
        return;
    L6:
        r4 = null;
    L10:
        e = move-exception;
        if (com.yy.mobile.framework.revenuesdk.baseapi.d.a() == false) goto L15;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.d("Revenue.GiftListControlV2", "onResponseData exception", e);
        return;
    L15:
        throw e;
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.n
    @MainThread
    public void a(@NotNull com.yy.mobile.framework.revenuesdk.gift.requestparam.g r4, @Nullable o<com.yy.mobile.framework.revenuesdk.gift.callbackresult.d> r5, @Nullable o<String> r6, boolean r7) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.PARAM);
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.GiftListControlV2", "loadGiftList start: appId = " + r4.a + ", usedChannel = " + r4.b + ", uid = " + r4.d + ", liveCategoryId = " + r4.j + ", forceUpdate = " + r7 + ", language = " + r4.p);
        LoadGiftListTask r0 = g.get(r4);
        if (r0 == null) goto L10;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.GiftListControlV2", "has exists task");
        if (r0.h(r5) == false) goto L7;
    L8:
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.GiftListControlV2", "reused exists task");
        return;
    L7:
        if (r0.i(r6) == true) goto L8;
    L10:
        String r1 = com.yy.mobile.framework.revenuesdk.baseapi.utils.d.a();
        Intrinsics.checkNotNullExpressionValue(r1, "seq");
        LoadGiftListTask r2 = new LoadGiftListTask(r1, r4, r7);
        r2.h(r5);
        r2.i(r6);
        e.put(r1, r2);
        com.yy.mobile.framework.revenuesdk.baseapi.utils.f.b().a().execute(r2);
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.n
    public void b(int r3, @NotNull final com.yy.mobile.framework.revenuesdk.baseapi.protocolbase.c r4) {
        Intrinsics.checkNotNullParameter(r4, "responseData");
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.GiftListControlV2", "onResponseData: appId = " + r3 + ", cmd = " + r4.d);
        com.yy.mobile.framework.revenuesdk.baseapi.utils.f.b().a().execute(new e(r4));
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.n
    @WorkerThread
    @Nullable
    public com.yy.mobile.framework.revenuesdk.gift.callbackresult.e c(int r14, int r15, int r16, int r17, @NotNull String r18, @NotNull List<? extends GiftListFrom> r19) {
        Intrinsics.checkNotNullParameter(r18, "language");
        Intrinsics.checkNotNullParameter(r19, "giftListFromList");
        Iterator<com.yy.mobile.framework.revenuesdk.gift.cache.a> r1 = b.iterator();
    L4:
        if (r1.hasNext() == false) goto L12;
        com.yy.mobile.framework.revenuesdk.gift.cache.a r12 = r1.next();
        if (r19.contains(r12.i()) == false) goto L4;
        com.yy.mobile.framework.revenuesdk.gift.cache.a.C2663a r2 = r12.c(r14, r16, r15, r17, r18);
        if (r2 == null) goto L4;
        com.yy.mobile.framework.revenuesdk.gift.bean.f r0 = r2.a();
        GiftListFrom r3 = r12.i();
        return new com.yy.mobile.framework.revenuesdk.gift.callbackresult.e(new com.yy.mobile.framework.revenuesdk.gift.protocol.g(r2.b(), false, 2, null), r0, r3);
    L12:
        com.yy.mobile.framework.revenuesdk.gift.cache.a r4 = c;
        if (r19.contains(r4.i()) == false) goto L18;
        com.yy.mobile.framework.revenuesdk.gift.cache.a.C2663a r5 = r4.c(r14, r16, r15, r17, r18);
        if (r5 == null) goto L18;
        com.yy.mobile.framework.revenuesdk.gift.bean.f r6 = r5.a();
        GiftListFrom r7 = r4.i();
        return new com.yy.mobile.framework.revenuesdk.gift.callbackresult.e(new com.yy.mobile.framework.revenuesdk.gift.protocol.g(r5.b(), false, 2, null), r6, r7);
    L18:
        return null;
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.n
    @WorkerThread
    @NotNull
    public com.yy.mobile.framework.revenuesdk.gift.callbackresult.d d(int r9, int r10, int r11, @NotNull String r12, @NotNull List<? extends GiftListFrom> r13) {
        Intrinsics.checkNotNullParameter(r12, "language");
        Intrinsics.checkNotNullParameter(r13, "giftListFromList");
        com.yy.mobile.framework.revenuesdk.gift.cache.a.c r0 = new com.yy.mobile.framework.revenuesdk.gift.cache.a.c(r.m(), "", "", GiftListFrom.NONE);
        Iterator<com.yy.mobile.framework.revenuesdk.gift.cache.a> r1 = b.iterator();
    L4:
        if (r1.hasNext() == false) goto L17;
        com.yy.mobile.framework.revenuesdk.gift.cache.a r2 = r1.next();
        if (r13.contains(r2.i()) == false) goto L4;
        com.yy.mobile.framework.revenuesdk.gift.cache.a.c r3 = r2.b(r9, r10, r11, r12);
        if ((!r3.c().isEmpty()) == false) goto L4;
        if (r3.d().length() <= 0) goto L13;
        boolean r5 = true;
    L14:
        if (r5 == false) goto L4;
        r0 = r3;
        goto L17
    L13:
        r5 = false;
    L17:
        if ((!r0.c().isEmpty()) == false) goto L20;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.GiftListControlV2", "getAllGift from " + r0.a() + ": md5Version = " + r0.b() + ", length = " + r0.c().size());
    L20:
        if (r0.c().isEmpty() == false) goto L27;
        com.yy.mobile.framework.revenuesdk.gift.cache.a r4 = c;
        if (r13.contains(r4.i()) == false) goto L27;
        com.yy.mobile.framework.revenuesdk.gift.cache.a.c r14 = r4.b(r9, r10, r11, r12);
        if ((!r14.c().isEmpty()) == false) goto L27;
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.GiftListControlV2", "getAllGift from " + r14.a() + "(backup): md5Version = " + r14.b() + ", length = " + r14.c().size());
        r0 = r14;
    L27:
        if ((!r0.c().isEmpty()) == false) goto L34;
        StringBuilder r15 = new StringBuilder();
        r15.append("getAllGift first prop name is ");
        com.yy.mobile.framework.revenuesdk.gift.bean.f r16 = (com.yy.mobile.framework.revenuesdk.gift.bean.f) r.j0(r0.c());
        if (r16 == null) goto L31;
        String r17 = r16.f();
    L32:
        r15.append(r17);
        r15.append(", reduceJsonMsg's length = ");
        r15.append(r0.d().length());
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.b("Revenue.GiftListControlV2", r15.toString());
        goto L34
    L31:
        r17 = null;
    L34:
        return new com.yy.mobile.framework.revenuesdk.gift.callbackresult.d(new com.yy.mobile.framework.revenuesdk.gift.protocol.g(r0.d(), false, 2, null), r0.c(), r0.a());
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.n
    public void e(@NotNull Context r5, @NotNull com.yy.mobile.framework.revenuesdk.baseapi.data.c r6, @Nullable com.yy.mobile.framework.revenuesdk.baseapi.config.a r7, int r8) {
        Intrinsics.checkNotNullParameter(r5, "context");
        Intrinsics.checkNotNullParameter(r6, "dataSender");
        com.yy.mobile.framework.revenuesdk.baseapi.log.b.f("Revenue.GiftListControlV2", "init " + r7);
        d = r6;
        if (r7 == null) goto L9;
        f = r7.b() * ((long) 1000);
        List<com.yy.mobile.framework.revenuesdk.gift.cache.a> r9 = b;
        r9.clear();
        r9.add(new com.yy.mobile.framework.revenuesdk.gift.cache.d());
        r9.add(new GiftListDiskCacheV2());
        Iterator<com.yy.mobile.framework.revenuesdk.gift.cache.a> r10 = r9.iterator();
    L6:
        if (r10.hasNext() == false) goto L8;
        r10.next().d(r5, r7);
        goto L6
    L8:
        c.d(r5, r7);
    L9:
        i = r8;
    }

    @Override // com.yy.mobile.framework.revenuesdk.gift.n
    @AnyThread
    public void loadGiftFromIdList(@NotNull final com.yy.mobile.framework.revenuesdk.gift.requestparam.i r3, @NotNull final o<com.yy.mobile.framework.revenuesdk.gift.callbackresult.f> r4) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r4, "callback");
        com.yy.mobile.framework.revenuesdk.baseapi.utils.f.b().a().execute(new d(r3, r4));
    }

    @NotNull
    public final Map<com.yy.mobile.framework.revenuesdk.gift.requestparam.g, Long> p() {
        return h;
    }

    @NotNull
    public final Map<com.yy.mobile.framework.revenuesdk.gift.requestparam.g, LoadGiftListTask> q() {
        return g;
    }
}
