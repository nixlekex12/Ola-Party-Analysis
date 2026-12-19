package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.WorkerThread;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.RootConfig;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class u2 {

    @NotNull
    public static final b a = null;

    @NotNull
    public static final Map<Config, ArrayList<WeakReference<e>>> b = null;

    @NotNull
    public static final kotlin.j<b.a> c = null;

    @JvmField
    @NotNull
    public static final AtomicBoolean d = null;

    @JvmField
    @NotNull
    public static final AtomicBoolean e = null;

    @JvmField
    @NotNull
    public static ConcurrentMap<String, Config> f;

    @NotNull
    public static final kotlin.j<v2> g = null;

    public static final class a extends Lambda implements Function1<e2, Unit> {
        public static final a a = null;

        static {
            a = new a();
        }

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public Unit invoke(e2 r2) {
            Intrinsics.checkNotNullParameter(r2, "it");
            Intrinsics.checkNotNullExpressionValue(u2.f(), "TAG");
            u2.e.set(false);
            return Unit.a;
        }
    }

    public static final class b {

        public static final class a extends Handler implements com.inmobi.commons.core.configs.a.InterfaceC0561a {

            @NotNull
            public final List<Config> a;

            @NotNull
            public final Map<C0565b, Map<String, Config>> b;

            @Nullable
            public Map<String, Config> c;

            @Nullable
            public ThreadPoolExecutor d;

            public a(@NotNull Looper r2) {
                Intrinsics.checkNotNullParameter(r2, "looper");
                super(r2);
                this.a = new ArrayList();
                this.b = new LinkedHashMap();
                this.c = new LinkedHashMap();
            }

            public final ThreadPoolExecutor a() {
                ThreadPoolExecutor r0 = this.d;
                boolean r1 = true;
                if (r0 != null) goto L6;
            L8:
                r1 = false;
            L10:
                if (r1 == false) goto L13;
                this.d = null;
                return null;
            L13:
                return this.d;
            L6:
                if (r0.isShutdown() != true) goto L8;
                goto L8
            }

            @Override // com.inmobi.commons.core.configs.a.InterfaceC0561a
            @WorkerThread
            public void a(@NotNull z2.b r3) {
                Intrinsics.checkNotNullParameter(r3, "response");
                Message r0 = Message.obtain();
                r0.what = 6;
                r0.obj = r3;
                sendMessage(r0);
            }

            @Override // com.inmobi.commons.core.configs.a.InterfaceC0561a
            public void a(@NotNull String r3) {
                Intrinsics.checkNotNullParameter(r3, "accountId");
                Message r0 = Message.obtain();
                r0.what = 4;
                r0.obj = r3;
                sendMessage(r0);
            }

            public final boolean a(String r4, String r5) {
                Intrinsics.checkNotNullExpressionValue(u2.f(), "TAG");
                C0565b r1 = new C0565b(((RootConfig) u2.a.a(r5, "root")).getUrlForType(r4), r5);
                Map<String, Config> r6 = this.b.get(r1);
                boolean r0 = false;
                if (r6 != null) goto L6;
            L8:
                boolean r7 = false;
            L9:
                Map<String, Config> r2 = this.c;
                if (r2 != null) goto L13;
            L15:
                if (r0 == false) goto L18;
                return true;
            L18:
                return r7;
            L13:
                if (r2.containsKey(r4) != true) goto L15;
                r0 = true;
                goto L15
            L6:
                if (r6.containsKey(r4) != true) goto L8;
                r7 = true;
                goto L9
            }

            @Override // android.os.Handler
            public void handleMessage(@NotNull Message r24) {
                Intrinsics.checkNotNullParameter(r24, CrashHianalyticsData.MESSAGE);
                if (u2.e.get() == true) goto L5;
                return;
            L5:
                boolean r4 = false;
                Unit r6 = null;
                y2 r7 = null;
                Unit r8 = null;
                switch(r24.what) {
                    case 0: goto L93;
                    case 1: goto L76;
                    case 2: goto L71;
                    case 3: goto L58;
                    case 4: goto L39;
                    case 5: goto L32;
                    case 6: goto L8;
                    default: goto L7;
                };
            L7:
                Intrinsics.checkNotNullExpressionValue(u2.f(), "TAG");
                return;
            L8:
                Object r1 = r24.obj;
                if (r1 == null) goto L31;
                z2.b r2 = (z2.b) r1;
                if (r2.c == null) goto L13;
                r4 = true;
            L13:
                if (r4 == false) goto L15;
                Intrinsics.checkNotNullExpressionValue(u2.f(), "TAG");
                r2.a.getType();
                return;
            L15:
                if (r2.b != 304) goto L23;
                Intrinsics.checkNotNullExpressionValue(u2.f(), "TAG");
                Intrinsics.o("Config not modified status from server:", r2.a.getType());
                Config r3 = r2.a;
                if (r3.getAccountId$media_release() == null) goto L146;
                v2 r5 = u2.a.a();
                String r9 = r3.getType();
                String r10 = r3.getAccountId$media_release();
                Intrinsics.e(r10);
                long r11 = System.currentTimeMillis();
                r5.getClass();
                Intrinsics.checkNotNullParameter(r9, "type");
                Intrinsics.checkNotNullParameter(r10, "accountId");
                Intrinsics.checkNotNullExpressionValue("v2", "TAG");
                Intrinsics.checkNotNullParameter(r9, "type");
                Config r12 = r5.b("account_id=? AND config_type=?", r5.b(r9, r10));
                if (r12 == null) goto L147;
                r12.setLastUpdateTimeStamp(r11);
                r5.a(r12, "account_id=? AND config_type=?", r5.b(r9, r10));
                return;
            L147:
                return;
            L146:
                return;
            L23:
                v2 r13 = u2.a.a();
                Config r14 = r2.a;
                r13.getClass();
                Intrinsics.checkNotNullParameter(r14, "config");
                if (r14.getAccountId$media_release() == null) goto L28;
                Intrinsics.checkNotNullExpressionValue("v2", "TAG");     // Catch: Exception -> L136
                r14.getType();     // Catch: Exception -> L136
                r14.getAccountId$media_release();     // Catch: Exception -> L136
                r13.a(r14, "account_id=? AND config_type=?", r13.b(r14.getType(), r14.getAccountId$media_release()));     // Catch: Exception -> L136
            L28:
                Intrinsics.checkNotNullExpressionValue(u2.f(), "TAG");
                Intrinsics.o("Config cached successfully:", r2.a.getType());
                Intrinsics.checkNotNullExpressionValue(u2.f(), "TAG");
                Intrinsics.o("Config cached successfully:", r2.a.toJson());
                Intrinsics.checkNotNullExpressionValue(u2.f(), "TAG");
                Intrinsics.o("Config cached successfully:", r2.a.getAccountId$media_release());
                Config r15 = r2.a;
                ConcurrentMap<String, Config> r16 = u2.f;
                b r17 = u2.a;
                ((ConcurrentHashMap) r16).put(r17.c(r15), r15);
                r17.b(r2.a);
                return;
            L31:
                throw new NullPointerException("null cannot be cast to non-null type com.inmobi.commons.core.configs.ConfigNetworkResponse.ConfigResponse");
            L32:
                ThreadPoolExecutor r18 = a();
                if (r18 != null) goto L36;
                return;
            L36:
                if (r18.isShutdown() == true) goto L150;
                this.c = null;
                this.b.clear();
                removeMessages(3);
                r18.shutdownNow();
                return;
            L150:
                return;
            L58:
                Iterator<T> r19 = this.a.iterator();
            L60:
                if (r19.hasNext() == false) goto L68;
                Config r20 = (Config) r19.next();
                String r21 = r20.getAccountId$media_release();
                if (r21 == null) goto L60;
                C0565b r22 = new C0565b(((RootConfig) u2.a.a(r21, "root")).getUrlForType(r20.getType()), r21);
                Map<String, Config> r23 = this.b.get(r22);
                if (r23 != null) goto L67;
                r23 = new HashMap();
                this.b.put(r22, r23);
            L67:
                r23.put(r20.getType(), r20);
                goto L60
            L68:
                this.a.clear();
                if (a() != null) goto L155;
                n4 r25 = n4.a;
                TimeUnit r110 = TimeUnit.SECONDS;
                LinkedBlockingDeque r111 = new LinkedBlockingDeque();
                String r26 = u2.f();
                Intrinsics.checkNotNullExpressionValue(r26, "TAG");
                com.yy.base.taskexecutor.hook.g r27 = new com.yy.base.taskexecutor.hook.g(1, 1, 5, r110, r111, new q5(r26), "\u200bcom.inmobi.media.u2$b$a", "com.inmobi.media.u2$b$a#handleMessage");
                r27.allowCoreThreadTimeOut(true);
                Unit r28 = Unit.a;
                this.d = r27;
                sendEmptyMessage(4);
                return;
            L155:
                return;
            L71:
                b r29 = u2.a;
                Object r30 = r24.obj;
                if (r30 == null) goto L75;
                sendEmptyMessageDelayed(3, ((RootConfig) r29.a((String) r30, "root")).getWaitTime() * 1000);
                return;
            L75:
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            L76:
                Intrinsics.checkNotNullExpressionValue(u2.f(), "TAG");
                Object r31 = r24.obj;
                if (r31 == null) goto L92;
                Config r32 = (Config) r31;
                String r33 = r32.getAccountId$media_release();
                if (r33 == null) goto L88;
                boolean r34 = a(r32.getType(), r33);
                Intrinsics.checkNotNullExpressionValue(u2.f(), "TAG");
                r32.getType();
                if (r34 == true) goto L86;
                this.a.add(r32);
                if (hasMessages(2) == true) goto L87;
                Message r35 = Message.obtain();
                r35.what = 2;
                r35.obj = r33;
                sendMessage(r35);
            L87:
                r8 = Unit.a;
                goto L88
            L86:
                Intrinsics.checkNotNullExpressionValue(u2.f(), "TAG");
                Intrinsics.o("Config fetching already in progress:", r32.getType());
            L88:
                if (r8 != null) goto L158;
                Intrinsics.checkNotNullExpressionValue(u2.f(), "TAG");
                Intrinsics.o("Fetch requested for config with null accountId:", r32.getType());
                return;
            L158:
                return;
            L92:
                throw new NullPointerException("null cannot be cast to non-null type com.inmobi.commons.core.configs.Config");
            L93:
                Intrinsics.checkNotNullExpressionValue(u2.f(), "TAG");
                Object r36 = r24.obj;
                if (r36 == null) goto L134;
                x2 r37 = (x2) r36;
                Config r38 = r37.a;
                b r39 = u2.a;
                e r40 = r37.b;
                if (r40 == null) goto L103;
                Intrinsics.checkNotNullExpressionValue(u2.f(), "TAG");
                Intrinsics.o("registerUpdateListener listener ", r40);
                ArrayList r41 = (ArrayList) u2.e().get(r38);
                if (r41 != null) goto L101;
                r41 = new ArrayList();
            L101:
                r41.add(new WeakReference(r40));
                u2.e().put(r38, r41);
            L103:
                if (u2.d.get() == true) goto L106;
                Intrinsics.checkNotNullExpressionValue(u2.f(), "TAG");
                Intrinsics.o("Config component not yet started, config can't be fetched. Requested type:", r38.getType());
                return;
            L106:
                String r42 = r38.getAccountId$media_release();
                if (r42 == null) goto L130;
                String r43 = r38.getType();
                Intrinsics.checkNotNullExpressionValue(u2.f(), "TAG");
                r3 r44 = r3.a;
                Config r45 = r44.a(r42, r43);
                if (r39.a().c("root", r42) == false) goto L112;
                Intrinsics.checkNotNullExpressionValue(u2.f(), "TAG");
                Intrinsics.o("RootConfig not available. Fetching root and returning defaults for config type:", r43);
                r39.a(r44.a(r42, "root"));
            L129:
                r6 = Unit.a;
                goto L130
            L112:
                RootConfig r112 = (RootConfig) r39.a(r42, "root");
                if (r39.a(r112.getLastUpdateTimeStamp(), r112.getExpiryForType(r112.getType())) == false) goto L116;
                Intrinsics.checkNotNullExpressionValue(u2.f(), "TAG");
                Intrinsics.o("RootConfig expired. Fetching root and returning defaults for config type:", r43);
                r39.a(r44.a(r42, "root"));
            L116:
                if (Intrinsics.c("root", r43) == true) goto L129;
                if (r39.a().c(r43, r42) == false) goto L122;
                Intrinsics.checkNotNullExpressionValue(u2.f(), "TAG");
                String r46 = "Requested config not present. Returning default and fetching. Config type:";
            L121:
                Intrinsics.o(r46, r43);
                r39.a(r45);
                goto L129
            L122:
                Config r47 = r39.b(r42, r43);
                if (r47 != null) goto L125;
                long r113 = 0;
            L127:
                if (r39.a(r113, r112.getExpiryForType(r43)) == false) goto L129;
                Intrinsics.checkNotNullExpressionValue(u2.f(), "TAG");
                r46 = "Requested config expired. Returning currently cached and fetching. Config type:";
                goto L121
            L125:
                r113 = r47.getLastUpdateTimeStamp();
            L130:
                if (r6 != null) goto L159;
                Intrinsics.checkNotNullExpressionValue(u2.f(), "TAG");
                Intrinsics.o("Fetch requested for config with null accountId:", r38.getType());
                return;
            L159:
                return;
            L134:
                throw new NullPointerException("null cannot be cast to non-null type com.inmobi.commons.core.configs.ConfigFetchInputs");
            L39:
                if ((!this.b.isEmpty()) == false) goto L57;
                Map.Entry<C0565b, Map<String, Config>> r48 = this.b.entrySet().iterator().next();
                this.c = r48.getValue();
                this.b.remove(r48.getKey());
                C0565b r49 = r48.getKey();
                Map<String, Config> r50 = this.c;
                Intrinsics.e(r50);
                String r51 = r48.getKey().b;
                Intrinsics.checkNotNullExpressionValue(u2.f(), "TAG");
                Objects.toString(r49);
                RootConfig r114 = (RootConfig) u2.a.a(r51, "root");
                int r210 = r114.getRetryInterval();
                int r211 = r114.getMaxRetries();
                ce r115 = new ce(r114.getIncludeIdParams());
                boolean r52 = s4.a(s4.a, false, 1, null);
                if (r52 == false) goto L43;
            L45:
                Map r116 = r50;
            L46:
                y2 r117 = new y2(r116, r115, r49.a, r211, r210, false, r52, r51);
                if (r50.containsKey("root") == false) goto L49;
                String r118 = r114.getFallbackUrlForRootType();
                HashMap r119 = new HashMap(1);
                Config r53 = r50.get("root");
                Intrinsics.e(r53);
                r119.put("root", r53);
                r7 = new y2(r119, r115, r118, r211, r210, true, r52, r51);
            L49:
                com.inmobi.commons.core.configs.a r54 = new com.inmobi.commons.core.configs.a(this, r117, r7);
                ThreadPoolExecutor r55 = a();     // Catch: OutOfMemoryError -> L55
                if (r55 == null) goto L152;
                r55.execute(r54);     // Catch: OutOfMemoryError -> L55
                return;
            L152:
                return;
            L55:
                u2.f();
                if (this.b.isEmpty() == true) goto L57;
                return;
            L43:
                if (r50.containsKey("root") == false) goto L45;
                HashMap r56 = new HashMap(1);
                Config r120 = r50.get("root");
                Intrinsics.e(r120);
                r56.put("root", r120);
                r116 = r56;
                r52 = true;
            L57:
                Intrinsics.checkNotNullExpressionValue(u2.f(), "TAG");
                sendEmptyMessage(5);
            }
        }

        /* JADX INFO: renamed from: com.inmobi.media.u2$b$b, reason: collision with other inner class name */
        public static final class C0565b {

            @NotNull
            public String a;

            @NotNull
            public String b;

            public C0565b(@NotNull String r2, @NotNull String r3) {
                Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
                Intrinsics.checkNotNullParameter(r3, "accountId");
                this.a = r2;
                this.b = r3;
            }

            public boolean equals(@Nullable Object r5) {
                if (this != r5) goto L6;
                return true;
            L6:
                if ((r5 instanceof C0565b) == true) goto L8;
                return false;
            L8:
                C0565b r6 = (C0565b) r5;
                if (Intrinsics.c(this.a, r6.a) == true) goto L12;
                return false;
            L12:
                if (Intrinsics.c(this.b, r6.b) == true) goto L14;
                return false;
            L14:
                return true;
            }

            public int hashCode() {
                return (this.a.hashCode() * 31) + this.b.hashCode();
            }

            @NotNull
            public String toString() {
                return "ConfigIdentifier(url=" + this.a + ", accountId=" + this.b + ')';
            }
        }

        public b() {
        }

        public static final void a(List r3) {
            Intrinsics.checkNotNullParameter(r3, "$changedConfigKeys");
            Intrinsics.checkNotNullExpressionValue(u2.f(), "TAG");     // Catch: Exception -> L11
            Iterator r4 = r3.iterator();     // Catch: Exception -> L11
        L5:
            if (r4.hasNext() == false) goto L21;
            String r1 = (String) r4.next();     // Catch: Exception -> L11
            Config r2 = (Config) ((ConcurrentHashMap) u2.f).get(r1);     // Catch: Exception -> L11
            if (r2 == null) goto L5;
            u2.a.b(r2);     // Catch: Exception -> L11
            goto L5
        L21:
            return;
        L11:
            Intrinsics.checkNotNullExpressionValue(u2.f(), "TAG");
        }

        @WorkerThread
        @NotNull
        public final Config a(@NotNull String r3, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r3, "accountId");
            Intrinsics.checkNotNullParameter(r4, "type");
            Intrinsics.checkNotNullExpressionValue(u2.f(), "TAG");
            Config r0 = b(r3, r4);
            if (r0 == null) goto L5;
            return r0;
        L5:
            return r3.a.a(r3, r4);
        }

        @JvmStatic
        @NotNull
        public final Config a(@NotNull String r3, @Nullable String r4, @Nullable e r5) {
            Intrinsics.checkNotNullParameter(r3, "type");
            Intrinsics.checkNotNullExpressionValue(u2.f(), "TAG");
            Objects.toString(r5);
            Config r0 = r3.a.a(r4, r3);
            if (r4 != null) goto L6;
            Intrinsics.checkNotNullExpressionValue(u2.f(), "TAG");
            Intrinsics.o("Can't fetch config for null accountId, returning default for type : ", r3);
            return r0;
        L6:
            Message r6 = b().obtainMessage();
            Intrinsics.checkNotNullExpressionValue(r6, "mConfigHandler.obtainMessage()");
            r6.what = 0;
            r6.obj = new x2(r0, r5);
            b().sendMessage(r6);
            Intrinsics.checkNotNullExpressionValue(u2.f(), "TAG");
            Intrinsics.o("getConfigFromInMemoryCache ", r0);
            String r7 = r0.getAccountId$media_release();
            if (r7 != null) goto L9;
            Config r8 = null;
        L10:
            if (r8 != null) goto L13;
            return r0;
        L13:
            return r8;
        L9:
            r8 = u2.a.c(r7, r0.getType());
            goto L10
        }

        @WorkerThread
        public final v2 a() {
            return (v2) u2.c().getValue();
        }

        public final void a(Config r3) {
            Intrinsics.checkNotNullExpressionValue(u2.f(), "TAG");
            Message r0 = b().obtainMessage();
            Intrinsics.checkNotNullExpressionValue(r0, "mConfigHandler.obtainMessage()");
            r0.what = 1;
            r0.obj = r3;
            b().sendMessage(r0);
        }

        public final boolean a(long r5, long r7) {
            Intrinsics.checkNotNullExpressionValue(u2.f(), "TAG");
            if ((System.currentTimeMillis() - r5) <= (r7 * ((long) 1000))) goto L5;
            boolean r6 = true;
        L6:
            Intrinsics.checkNotNullExpressionValue(u2.f(), "TAG");
            return r6;
        L5:
            r6 = false;
            goto L6
        }

        @WorkerThread
        @Nullable
        public final Config b(@NotNull String r4, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r4, "accountId");
            Intrinsics.checkNotNullParameter(r5, "type");
            Config r1 = c(r4, r5);
            if (r1 != null) goto L20;
            v2 r2 = a();
            r2.getClass();
            Intrinsics.checkNotNullParameter(r5, "type");
            Config r6 = r2.b("account_id=? AND config_type=?", r2.b(r5, r4));
            if (r6 != null) goto L8;
            r6 = null;
        L7:
            r1 = r6;
            Intrinsics.checkNotNullExpressionValue(u2.f(), "TAG");
            if (r1 == null) goto L20;
            r1.getLastUpdateTimeStamp();
            goto L20
        L8:
            Intrinsics.checkNotNullExpressionValue(u2.f(), "TAG");
            r6.toString();
            if (r2.a(r6.getAccountId$media_release()) == false) goto L7;
            if (r6.getType().length() <= 0) goto L13;
            boolean r0 = true;
        L14:
            if (r0 == false) goto L7;
            ConcurrentMap<String, Config> r3 = u2.f;
            b r7 = u2.a;
            ConcurrentHashMap r8 = (ConcurrentHashMap) r3;
            r8.put(r7.c(r6), r6);
            r7.b(r6);
            goto L7
        L13:
            r0 = false;
        L20:
            return r1;
        }

        public final a b() {
            return (a) u2.d().getValue();
        }

        @WorkerThread
        public final void b(Config r6) {
            Intrinsics.checkNotNullExpressionValue(u2.f(), "TAG");
            ArrayList r0 = (ArrayList) u2.e().get(r6);
            if (r0 == null) goto L11;
            Iterator r1 = r0.iterator();
            Intrinsics.checkNotNullExpressionValue(r1, "it.iterator()");
        L7:
            if (r1.hasNext() == false) goto L11;
            Object r2 = r1.next();
            Intrinsics.checkNotNullExpressionValue(r2, "iterator.next()");
            if (((WeakReference) r2).get() != null) goto L7;
            r1.remove();
        L11:
            ArrayList r3 = (ArrayList) u2.e().get(r6);
            if (r3 == null) goto L21;
            Iterator r4 = r3.iterator();
        L16:
            if (r4.hasNext() == false) goto L32;
            e r5 = (e) ((WeakReference) r4.next()).get();
            if (r5 == null) goto L16;
            Intrinsics.checkNotNullExpressionValue(u2.f(), "TAG");
            Intrinsics.o("fireRegisteredListeners(Config): ", r5.getClass());
            r5.a(r6);
            goto L16
        L32:
            return;
        }

        public final Config c(String r4, String r5) {
            Intrinsics.checkNotNullExpressionValue(u2.f(), "TAG");
            ConcurrentMap<String, Config> r0 = u2.f;
            Intrinsics.checkNotNullParameter(r5, "<this>");
            ConcurrentHashMap r1 = (ConcurrentHashMap) r0;
            Config r6 = (Config) r1.get(r3.a.b(r4, r5));
            if (r6 != null) goto L5;
            return null;
        L5:
            Intrinsics.checkNotNullExpressionValue(u2.f(), "TAG");
            r6.getLastUpdateTimeStamp();
            return r6;
        }

        @NotNull
        public final String c(@NotNull Config r3) {
            Intrinsics.checkNotNullParameter(r3, "<this>");
            return r3.a.b(r3.getAccountId$media_release(), r3.getType());
        }

        @JvmStatic
        @WorkerThread
        public final void c() {
            if (u2.d.getAndSet(true) == true) goto L6;
            Intrinsics.checkNotNullExpressionValue(u2.f(), "TAG");
            e();
            a("root", vc.b(), null);
            return;
        }

        @JvmStatic
        @WorkerThread
        public final void d() {
            if (u2.d.getAndSet(false) == false) goto L6;
            Intrinsics.checkNotNullExpressionValue(u2.f(), "TAG");
            b().sendEmptyMessage(5);
            return;
        }

        @WorkerThread
        public final void e() {
            final ArrayList r0 = new ArrayList();
            v2 r1 = a();
            r1.getClass();
            Iterator r2 = kotlin.collections.r.e0(u1.a(r1, null, null, null, null, null, null, 63, null)).iterator();
        L4:
            if (r2.hasNext() == false) goto L10;
            Config r3 = (Config) r2.next();
            ConcurrentMap<String, Config> r4 = u2.f;
            b r5 = u2.a;
            ConcurrentHashMap r6 = (ConcurrentHashMap) r4;
            Config r7 = (Config) r6.put(r5.c(r3), r3);
            if (r7 == null) goto L9;
            if (r7.getLastUpdateTimeStamp() == r3.getLastUpdateTimeStamp()) goto L4;
        L9:
            r0.add(r5.c(r3));
            goto L4
        L10:
            b().post(new nk(r0));
        }
    }

    public static final class c extends Lambda implements Function0<v2> {
        public static final c a = null;

        static {
            a = new c();
        }

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public v2 invoke() {
            return new v2();
        }
    }

    public static final class d extends Lambda implements Function0<b.a> {
        public static final d a = null;

        static {
            a = new d();
        }

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public b.a invoke() {
            b r0 = u2.a;
            com.yy.base.taskexecutor.hook.b r1 = new com.yy.base.taskexecutor.hook.b(u2.b(), "\u200bcom.inmobi.media.u2$d", "com.inmobi.media.u2$d#invoke");
            p4.a(r1, u2.b());
            Looper r2 = r1.getLooper();
            Intrinsics.checkNotNullExpressionValue(r2, "handlerThread.looper");
            return new b.a(r2);
        }
    }

    public interface e {
        void a(@NotNull Config r1);
    }

    static {
        a = new b();
        b = new LinkedHashMap();
        c = kotlin.k.b(d.a);
        d = new AtomicBoolean(false);
        e = new AtomicBoolean(true);
        f = new ConcurrentHashMap();
        g = kotlin.k.b(c.a);
        vc.f().a(new int[]{2, 1}, a.a);
        vc.a(new mk());
    }

    public u2() {
    }

    @JvmStatic
    @NotNull
    public static final Config a(@NotNull String r1, @Nullable String r2, @Nullable e r3) {
        return a.a(r1, r2, r3);
    }

    public static final void a() {
        a.c();
    }

    public static final /* synthetic */ String b() {
        return "ConfigBootstrapHandler";
    }

    public static final /* synthetic */ kotlin.j c() {
        return g;
    }

    public static final /* synthetic */ kotlin.j d() {
        return c;
    }

    public static final /* synthetic */ Map e() {
        return b;
    }

    public static final /* synthetic */ String f() {
        return "u2";
    }

    @JvmStatic
    @WorkerThread
    public static final void g() {
        a.c();
    }

    @JvmStatic
    @WorkerThread
    public static final void h() {
        a.d();
    }
}
