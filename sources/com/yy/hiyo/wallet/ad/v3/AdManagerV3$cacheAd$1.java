package com.yy.hiyo.wallet.ad.v3;

import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.wallet.ad.AdCachePool;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.n;
import kotlin.ranges.l;
import kotlinx.coroutines.g0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@DebugMetadata(c = "com.yy.hiyo.wallet.ad.v3.AdManagerV3$cacheAd$1", f = "AdManagerV3.kt", l = {92}, m = "invokeSuspend")
@SourceDebugExtension
final class AdManagerV3$cacheAd$1 extends SuspendLambda implements Function2<g0, kotlin.coroutines.c<? super Unit>, Object> {
    final /* synthetic */ int $cacheStartIndex;
    final /* synthetic */ com.yy.socialplatformbase.callback.c $callback;
    final /* synthetic */ boolean $isCallByExpired;
    final /* synthetic */ boolean $isRetryCall;
    final /* synthetic */ int $locationId;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AdManagerV3 this$0;

    @SourceDebugExtension
    public static final class a implements com.yy.socialplatformbase.callback.a {
        private int a;

        @NotNull
        private AtomicInteger b;
        private boolean c;
        private boolean d;
        private int e;
        final /* synthetic */ AdCacheTask f;
        final /* synthetic */ AdManagerV3 g;
        final /* synthetic */ int h;
        final /* synthetic */ com.yy.hiyo.wallet.ad.v3.a i;
        final /* synthetic */ com.yy.socialplatformbase.callback.c j;
        final /* synthetic */ boolean k;

        /* JADX INFO: renamed from: com.yy.hiyo.wallet.ad.v3.AdManagerV3$cacheAd$1$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class RunnableC2449a implements Runnable {
            final /* synthetic */ a a;
            final /* synthetic */ AdCacheTask b;
            final /* synthetic */ com.yy.socialplatformbase.data.a c;
            final /* synthetic */ AdManagerV3 d;
            final /* synthetic */ int f;

            public RunnableC2449a(a r1, AdCacheTask r2, com.yy.socialplatformbase.data.a r3, AdManagerV3 r4, int r5) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
                this.f = r5;
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.s() == true) goto L5;
                this.b.c(this.c);
            L5:
                this.a.w(true);
                if (this.a.o().incrementAndGet() != this.a.q()) goto L9;
                AdManagerV3.j(this.d).remove(Integer.valueOf(this.f));
                return;
            }
        }

        @SourceDebugExtension
        public static final class b implements Runnable {
            final /* synthetic */ a a;
            final /* synthetic */ com.yy.hiyo.wallet.ad.v3.a b;
            final /* synthetic */ AdManagerV3 c;
            final /* synthetic */ int d;
            final /* synthetic */ com.yy.socialplatformbase.callback.c f;
            final /* synthetic */ boolean g;
            final /* synthetic */ AdCacheTask h;
            final /* synthetic */ int i;
            final /* synthetic */ String j;

            public b(a r1, com.yy.hiyo.wallet.ad.v3.a r2, AdManagerV3 r3, int r4, com.yy.socialplatformbase.callback.c r5, boolean r6, AdCacheTask r7, int r8, String r9) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
                this.f = r5;
                this.g = r6;
                this.h = r7;
                this.i = r8;
                this.j = r9;
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.o().incrementAndGet() == this.a.q()) goto L5;
                return;
            L5:
                if (this.a.s() == false) goto L7;
            L15:
                AdManagerV3.j(this.c).remove(Integer.valueOf(this.d));
                this.h.d(this.i, this.j);
                return;
            L7:
                if (this.a.p() == true) goto L9;
            L11:
                boolean r0 = false;
            L12:
                m.d(AdManagerV3.m(this.c), "retry cache " + r0 + " ;startIndex " + this.a.r(), new Object[0]);
                if (r0 == false) goto L15;
                AdManagerV3.c(this.c, this.d, this.f, this.g, true, this.a.r());
                return;
            L9:
                if (this.a.r() >= this.b.c().size()) goto L11;
                r0 = true;
                goto L12
            }
        }

        a(AdCacheTask r1, AdManagerV3 r2, int r3, com.yy.hiyo.wallet.ad.v3.a r4, com.yy.socialplatformbase.callback.c r5, boolean r6) {
            this.f = r1;
            this.g = r2;
            this.h = r3;
            this.i = r4;
            this.j = r5;
            this.k = r6;
            this.b = new AtomicInteger(0);
            this.d = true;
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void n(@Nullable com.yy.socialplatformbase.data.a r8) {
            AdCacheTask r2 = this.f;
            AdManagerV3 r4 = this.g;
            int r5 = this.h;
            if (u.O() == true) goto L5;
            u.W(new RunnableC2449a(this, r2, r8, r4, r5));
            return;
        L5:
            if (s() == true) goto L7;
            r2.c(r8);
        L7:
            w(true);
            if (o().incrementAndGet() != q()) goto L12;
            AdManagerV3.j(r4).remove(Integer.valueOf(r5));
            return;
        }

        @NotNull
        public final AtomicInteger o() {
            return this.b;
        }

        @Override // com.yy.socialplatformbase.callback.e
        public void onError(int r12, @Nullable String r13) {
            com.yy.hiyo.wallet.ad.v3.a r2 = this.i;
            AdManagerV3 r3 = this.g;
            int r4 = this.h;
            com.yy.socialplatformbase.callback.c r5 = this.j;
            boolean r6 = this.k;
            AdCacheTask r7 = this.f;
            if (u.O() == true) goto L5;
            u.W(new b(this, r2, r3, r4, r5, r6, r7, r12, r13));
            return;
        L5:
            if (o().incrementAndGet() == q()) goto L7;
            return;
        L7:
            if (s() == false) goto L9;
        L17:
            AdManagerV3.j(r3).remove(Integer.valueOf(r4));
            r7.d(r12, r13);
            return;
        L9:
            if (p() == true) goto L11;
        L13:
            boolean r0 = false;
        L14:
            m.d(AdManagerV3.m(r3), "retry cache " + r0 + " ;startIndex " + r(), new Object[0]);
            if (r0 == false) goto L17;
            AdManagerV3.c(r3, r4, r5, r6, true, r());
            return;
        L11:
            if (r() >= r2.c().size()) goto L13;
            r0 = true;
            goto L14
        }

        public final boolean p() {
            return this.d;
        }

        public final int q() {
            return this.a;
        }

        public final int r() {
            return this.e;
        }

        public final boolean s() {
            return this.c;
        }

        public final void t(boolean r1) {
            this.d = r1;
        }

        public final void u(int r1) {
            this.a = r1;
        }

        public final void v(int r1) {
            this.e = r1;
        }

        public final void w(boolean r1) {
            this.c = r1;
        }
    }

    AdManagerV3$cacheAd$1(AdManagerV3 r1, int r2, com.yy.socialplatformbase.callback.c r3, boolean r4, boolean r5, int r6, kotlin.coroutines.c<? super AdManagerV3$cacheAd$1> r7) {
        this.this$0 = r1;
        this.$locationId = r2;
        this.$callback = r3;
        this.$isRetryCall = r4;
        this.$isCallByExpired = r5;
        this.$cacheStartIndex = r6;
        super(2, r7);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r10, @NotNull kotlin.coroutines.c<?> r11) {
        AdManagerV3$cacheAd$1 r8 = new AdManagerV3$cacheAd$1(this.this$0, this.$locationId, this.$callback, this.$isRetryCall, this.$isCallByExpired, this.$cacheStartIndex, r11);
        r8.L$0 = r10;
        return r8;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(g0 r1, kotlin.coroutines.c<? super Unit> r2) {
        return invoke2(r1, r2);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull g0 r1, @Nullable kotlin.coroutines.c<? super Unit> r2) {
        return ((AdManagerV3$cacheAd$1) create(r1, r2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r20) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r2 = this.label;
        if (r2 == 0) goto L8;
        if (r2 != 1) goto L7;
        g0 r1 = (g0) this.L$0;
        n.b(r20);
        Object r3 = r20;
    L11:
        com.yy.hiyo.wallet.ad.v3.a r4 = (com.yy.hiyo.wallet.ad.v3.a) r3;
        if (r4 != null) goto L14;
    L16:
        boolean r5 = false;
    L17:
        if (r5 == false) goto L23;
        com.yy.socialplatformbase.callback.c r6 = this.$callback;
        if (r6 == null) goto L22;
        f.a(r6, 99999988, "");
    L22:
        return Unit.a;
    L23:
        if (r4 != null) goto L25;
    L27:
        boolean r7 = false;
    L28:
        if (r7 == true) goto L30;
    L145:
        com.yy.socialplatformbase.callback.c r8 = this.$callback;
        if (r8 == null) goto L149;
        f.a(r8, 10086, "");
    L149:
        return Unit.a;
    L30:
        if (r4.c().isEmpty() == true) goto L145;
        if (AdManagerV3.e(this.this$0, r4) == true) goto L40;
        com.yy.socialplatformbase.callback.c r9 = this.$callback;
        if (r9 == null) goto L38;
        f.a(r9, 99999995, "error_type_banner_no_need_cache");
    L38:
        return Unit.a;
    L40:
        if (r4.d() != 0) goto L46;
        com.yy.socialplatformbase.callback.c r10 = this.$callback;
        if (r10 == null) goto L45;
        r10.onError(99999989, "config = 0");
    L45:
        return Unit.a;
    L46:
        AdLimitStatus r11 = AdManagerV3.g(this.this$0).g(this.$locationId);
        if (r11 != AdLimitStatus.TIME_LIMIT) goto L54;
        com.yy.socialplatformbase.callback.c r12 = this.$callback;
        if (r12 == null) goto L52;
        f.a(r12, 99999990, "ad show too frequently");
    L52:
        return Unit.a;
    L54:
        if (r11 != AdLimitStatus.DAY_LIMIT) goto L60;
        com.yy.socialplatformbase.callback.c r13 = this.$callback;
        if (r13 == null) goto L59;
        f.a(r13, 99999986, "ad can't show today");
    L59:
        return Unit.a;
    L60:
        AdManagerV3 r14 = this.this$0;
        int r15 = this.$locationId;
        monitor-enter(r14);
        AdCacheTask r16 = (AdCacheTask) AdManagerV3.j(r14).get(kotlin.coroutines.jvm.internal.a.b(r15));     // Catch: Throwable -> L142
        if (r16 != null) goto L65;
        r16 = new AdCacheTask();     // Catch: Throwable -> L142
        AdManagerV3.j(r14).put(kotlin.coroutines.jvm.internal.a.b(r15), r16);     // Catch: Throwable -> L142
    L65:
        monitor-exit(r14);
        Intrinsics.checkNotNullExpressionValue(r16, "synchronized(this@AdMana…          }\n            }");
        if (this.$isRetryCall == false) goto L69;
    L72:
        a r17 = new a(r16, this.this$0, this.$locationId, r4, this.$callback, this.$isCallByExpired);
        if (((AtomicInteger) AdManagerV3.h(this.this$0).get(kotlin.coroutines.jvm.internal.a.b(this.$locationId))) != null) goto L75;
        boolean r18 = true;
    L76:
        int r19 = AdManagerV3.p(this.this$0, this.$locationId);
        com.yy.hiyo.wallet.ad.config.e r21 = b.a(r4, kotlin.coroutines.jvm.internal.a.b(r19));
        if (this.$isCallByExpired == true) goto L79;
        AdManagerV3.f(this.this$0).put(kotlin.coroutines.jvm.internal.a.b(this.$locationId), kotlin.coroutines.jvm.internal.a.b(r19));
    L79:
        int r22 = l.f(r4.d(), r4.c().size());
        r17.v(this.$cacheStartIndex + r22);
        if (r18 == false) goto L92;
        r17.u(r22);
        int r23 = 0;
    L82:
        if (r23 >= r22) goto L141;
        AdManagerV3 r24 = this.this$0;
        int r25 = this.$locationId;
        Result.a r26 = Result.Companion;     // Catch: Throwable -> L86
        AdManagerV3.d(r24, r25, r17, r4.c().get(r23), r21);     // Catch: Throwable -> L86
        Object r27 = Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L86
    L88:
        AdManagerV3 r28 = this.this$0;
        Throwable r29 = Result.m829exceptionOrNullimpl(r27);
        if (r29 == null) goto L91;
        r17.u(r17.q() - 1);
        m.c(AdManagerV3.m(r28), "cache ad error", r29, new Object[0]);
    L91:
        r23 = r23 + 1;
    L86:
        th = move-exception;
        Result.a r30 = Result.Companion;
        r27 = Result.m826constructorimpl(n.a(th));
    L141:
        return Unit.a;
    L92:
        List<com.yy.socialplatformbase.data.a> r31 = AdCachePool.a.e(this.$locationId);
        ArrayList r32 = new ArrayList();
        Ref$ObjectRef r33 = new Ref$ObjectRef();
        int r34 = this.$cacheStartIndex;
        AdManagerV3 r35 = this.this$0;
        int r110 = r4.c().size();
        int r111 = r34;
        int r36 = 0;
    L93:
        if (r111 >= r110) goto L125;
        int r112 = r36 + 1;
        if (r36 > r22) goto L125;
        Result.a r37 = Result.Companion;     // Catch: Throwable -> L117
        d r38 = r4.c().get(r111);     // Catch: Throwable -> L117
        if (r31 == null) goto L108;
        Iterator<T> r113 = r31.iterator();     // Catch: Throwable -> L117
    L101:
        if (r113.hasNext() == false) goto L106;
        Object r114 = r113.next();     // Catch: Throwable -> L117
        if (Intrinsics.c(((com.yy.socialplatformbase.data.a) r114).g(), r38.e()) == false) goto L101;
        Object r115 = r114;
    L107:
        T r116 = (com.yy.socialplatformbase.data.a) r115;     // Catch: Throwable -> L117
    L109:
        r33.element = r116;     // Catch: Throwable -> L117
        if (r116 != 0) goto L112;
        boolean r39 = true;
    L113:
        if (r39 == false) goto L115;
        Object r40 = Result.m826constructorimpl(kotlin.coroutines.jvm.internal.a.a(r32.add(r38)));     // Catch: Throwable -> L117
    L119:
        Throwable r41 = Result.m829exceptionOrNullimpl(r40);
        if (r41 == null) goto L123;
        m.c(AdManagerV3.m(r35), "cache ad error", r41, new Object[0]);
    L123:
        r111 = r111 + 1;
        r4 = r4;
        r36 = r112;
        goto L93
    L115:
        r17.v(r111);     // Catch: Throwable -> L117
        goto L125
    L112:
        r39 = false;
        goto L113
    L106:
        r115 = null;
        goto L107
    L108:
        r116 = 0;
    L117:
        th = move-exception;
        Result.a r42 = Result.Companion;
        r40 = Result.m826constructorimpl(n.a(th));
    L125:
        if (r32.isEmpty() == false) goto L136;
        r17.u(1);
        if (r31 != null) goto L129;
    L132:
        boolean r43 = true;
    L133:
        if (r43 == false) goto L135;
        r17.t(false);
        r17.onError(99999991, "no ad cache");
        goto L141
    L135:
        r17.n((com.yy.socialplatformbase.data.a) r33.element);
        goto L141
    L129:
        if (r31.isEmpty() == true) goto L132;
        r43 = false;
        goto L133
    L136:
        r17.u(r32.size());
        AdManagerV3 r44 = this.this$0;
        int r45 = this.$locationId;
        Iterator r46 = r32.iterator();
    L138:
        if (r46.hasNext() == false) goto L141;
        AdManagerV3.d(r44, r45, r17, (d) r46.next(), r21);
        goto L138
    L75:
        r18 = false;
        goto L76
    L69:
        if (r16.b(this.$callback) == false) goto L72;
        return Unit.a;
    L142:
        th = move-exception;
        throw th;
    L25:
        if (r4.o() != true) goto L27;
        r7 = true;
        goto L28
    L14:
        if (r4.n() != true) goto L16;
        r5 = true;
        goto L17
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        n.b(r20);
        g0 r47 = (g0) this.L$0;
        AdConfigProviderV3 r48 = AdManagerV3.i(this.this$0);
        int r49 = this.$locationId;
        this.L$0 = r47;
        this.label = 1;
        r3 = r48.l(r49, this);
        if (r3 != r0) goto L11;
        return r0;
    }
}
