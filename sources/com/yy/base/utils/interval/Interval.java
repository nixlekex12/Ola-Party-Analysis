package com.yy.base.utils.interval;

import android.os.SystemClock;
import androidx.lifecycle.Lifecycle;
import com.yy.base.annotation.KeepSerialize;
import java.io.Closeable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.n;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.flow.d;
import kotlinx.coroutines.flow.e;
import kotlinx.coroutines.flow.f;
import kotlinx.coroutines.g;
import kotlinx.coroutines.g0;
import kotlinx.coroutines.h0;
import kotlinx.coroutines.s0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@KeepSerialize
@SourceDebugExtension
public class Interval implements Serializable, Closeable {
    private long count;
    private long countTime;
    private long delay;
    private long end;

    @NotNull
    private final List<Function2<Interval, Long, Unit>> finishList;
    private final long initialDelay;
    private final long period;

    @Nullable
    private g0 scope;
    private final long start;

    @NotNull
    private IntervalStatus state;

    @NotNull
    private final List<Function2<Interval, Long, Unit>> subscribeList;
    private ReceiveChannel<Unit> ticker;

    @NotNull
    private final TimeUnit unit;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[IntervalStatus.values().length];
            r0[IntervalStatus.STATE_ACTIVE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r0[IntervalStatus.STATE_IDLE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r0[IntervalStatus.STATE_PAUSE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            a = r0;
        }
    }

    /* JADX INFO: renamed from: com.yy.base.utils.interval.Interval$launch$1, reason: invalid class name */
    @DebugMetadata(c = "com.yy.base.utils.interval.Interval$launch$1", f = "Interval.kt", l = {267}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements Function2<g0, c<? super Unit>, Object> {
        final /* synthetic */ long $delay;
        int label;
        final /* synthetic */ Interval this$0;

        /* JADX INFO: renamed from: com.yy.base.utils.interval.Interval$launch$1$a */
        @SourceDebugExtension
        static final class a<T> implements e {
            final /* synthetic */ Interval a;

            a(Interval r1) {
                this.a = r1;
            }

            @Nullable
            public final Object a(@NotNull Unit r6, @NotNull c<? super Unit> r7) {
                List r8 = Interval.access$getSubscribeList$p(this.a);
                Interval r9 = this.a;
                Iterator<T> r10 = r8.iterator();
            L4:
                if (r10.hasNext() == false) goto L7;
                ((Function2) r10.next()).invoke(r9, kotlin.coroutines.jvm.internal.a.c(r9.getCount()));
                goto L4
            L7:
                if (this.a.getEnd() == (-1)) goto L18;
                if (this.a.getCount() != this.a.getEnd()) goto L18;
                g0 r11 = Interval.access$getScope$p(this.a);
                if (r11 == null) goto L13;
                h0.f(r11, null, 1, null);
            L13:
                Interval.access$setState$p(this.a, IntervalStatus.STATE_IDLE);
                List r12 = Interval.access$getFinishList$p(this.a);
                Interval r13 = this.a;
                Iterator<T> r14 = r12.iterator();
            L15:
                if (r14.hasNext() == false) goto L18;
                ((Function2) r14.next()).invoke(r13, kotlin.coroutines.jvm.internal.a.c(r13.getCount()));
            L18:
                if (this.a.getEnd() != (-1)) goto L20;
            L22:
                Interval r15 = this.a;
                r15.setCount(r15.getCount() + 1);
            L23:
                Interval.access$setCountTime$p(this.a, SystemClock.elapsedRealtime());
                return Unit.a;
            L20:
                if (Interval.access$getStart$p(this.a) <= this.a.getEnd()) goto L22;
                Interval r16 = this.a;
                r16.setCount(r16.getCount() - 1);
                goto L23
            }

            @Override // kotlinx.coroutines.flow.e
            public /* bridge */ /* synthetic */ Object emit(Object r1, c r2) {
                return a((Unit) r1, r2);
            }
        }

        AnonymousClass1(long r1, Interval r3, c<? super AnonymousClass1> r4) {
            this.$delay = r1;
            this.this$0 = r3;
            super(2, r4);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final c<Unit> create(@Nullable Object r4, @NotNull c<?> r5) {
            return new AnonymousClass1(this.$delay, this.this$0, r5);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(g0 r1, c<? super Unit> r2) {
            return invoke2(r1, r2);
        }

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull g0 r1, @Nullable c<? super Unit> r2) {
            return ((AnonymousClass1) create(r1, r2)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object r7) {
            Object r0 = kotlin.coroutines.intrinsics.a.d();
            int r1 = this.label;
            if (r1 == 0) goto L8;
            if (r1 != 1) goto L7;
            n.b(r7);
        L12:
            return Unit.a;
        L7:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L8:
            n.b(r7);
            d r8 = f.r(new Interval$launch$1$tickerFlow$1(this.$delay, this.this$0, null));
            a r2 = new a(this.this$0);
            this.label = 1;
            if (r8.a(r2, this) != r0) goto L12;
            return r0;
        }
    }

    @JvmOverloads
    public Interval(long r8) {
        this(r8, 0, 2, null);
    }

    @JvmOverloads
    public Interval(long r11, long r13) {
        this(0, 1, TimeUnit.SECONDS, r11, r13);
    }

    public /* synthetic */ Interval(long r1, long r3, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 2) == 0) goto L5;
        r3 = 0;
    L5:
        this(r1, r3);
    }

    @JvmOverloads
    public Interval(long r14, long r16, @NotNull TimeUnit r18) {
        Intrinsics.checkNotNullParameter(r18, "unit");
        this(r14, r16, r18, 0, 0, 24, null);
    }

    @JvmOverloads
    public Interval(long r14, long r16, @NotNull TimeUnit r18, long r19) {
        Intrinsics.checkNotNullParameter(r18, "unit");
        this(r14, r16, r18, r19, 0, 16, null);
    }

    @JvmOverloads
    public Interval(long r2, long r4, @NotNull TimeUnit r6, long r7, long r9) {
        Intrinsics.checkNotNullParameter(r6, "unit");
        this.end = r2;
        this.period = r4;
        this.unit = r6;
        this.start = r7;
        this.initialDelay = r9;
        this.subscribeList = new ArrayList();
        this.finishList = new ArrayList();
        this.count = r7;
        this.state = IntervalStatus.STATE_IDLE;
    }

    public /* synthetic */ Interval(long r14, long r16, TimeUnit r18, long r19, long r21, int r23, DefaultConstructorMarker r24) {
        if ((r23 & 8) == 0) goto L5;
        long r9 = 0;
    L7:
        if ((r23 & 16) == 0) goto L9;
        long r11 = 0;
    L10:
        this(r14, r16, r18, r9, r11);
        return;
    L9:
        r11 = r21;
        goto L10
    L5:
        r9 = r19;
        goto L7
    }

    @JvmOverloads
    public Interval(long r10, @NotNull TimeUnit r12) {
        Intrinsics.checkNotNullParameter(r12, "unit");
        this(r10, r12, 0, 4, null);
    }

    @JvmOverloads
    public Interval(long r12, @NotNull TimeUnit r14, long r15) {
        Intrinsics.checkNotNullParameter(r14, "unit");
        this(-1, r12, r14, 0, r15);
    }

    public /* synthetic */ Interval(long r7, TimeUnit r9, long r10, int r12, DefaultConstructorMarker r13) {
        if ((r12 & 4) == 0) goto L5;
        r10 = 0;
    L5:
        this(r7, r9, r10);
    }

    public static /* synthetic */ void a(Function0 r0) {
        runMain$lambda$6(r0);
    }

    public static final /* synthetic */ List access$getFinishList$p(Interval r0) {
        return r0.finishList;
    }

    public static final /* synthetic */ long access$getPeriod$p(Interval r2) {
        return r2.period;
    }

    public static final /* synthetic */ g0 access$getScope$p(Interval r0) {
        return r0.scope;
    }

    public static final /* synthetic */ long access$getStart$p(Interval r2) {
        return r2.start;
    }

    public static final /* synthetic */ List access$getSubscribeList$p(Interval r0) {
        return r0.subscribeList;
    }

    public static final /* synthetic */ TimeUnit access$getUnit$p(Interval r0) {
        return r0.unit;
    }

    public static final /* synthetic */ void access$setCountTime$p(Interval r0, long r1) {
        r0.countTime = r1;
    }

    public static final /* synthetic */ void access$setState$p(Interval r0, IntervalStatus r1) {
        r0.state = r1;
    }

    private final void launch(long r8) {
        g0 r1 = h0.a(s0.c());
        this.scope = r1;
        if (r1 == null) goto L6;
        g.d(r1, null, null, new AnonymousClass1(r8, this, null), 3, null);
        return;
    }

    static /* synthetic */ void launch$default(Interval r0, long r1, int r3, Object r4) {
        if (r4 != null) goto L9;
        if ((r3 & 1) == 0) goto L6;
        r1 = r0.unit.toMillis(r0.initialDelay);
    L6:
        r0.launch(r1);
        return;
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: launch");
    }

    public static /* synthetic */ Interval life$default(Interval r0, androidx.lifecycle.n r1, Lifecycle.Event r2, int r3, Object r4) {
        if (r4 != null) goto L9;
        if ((r3 & 2) == 0) goto L7;
        r2 = Lifecycle.Event.ON_DESTROY;
    L7:
        return r0.life(r1, r2);
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: life");
    }

    private final void runMain(final Function0<Unit> r2) {
        com.yy.base.f.i(new com.yy.base.utils.interval.a(r2));
    }

    private static final void runMain$lambda$6(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$block");
        r1.invoke();
    }

    public final void cancel() {
        IntervalStatus r0 = this.state;
        IntervalStatus r1 = IntervalStatus.STATE_IDLE;
        if (r0 != r1) goto L5;
        return;
    L5:
        g0 r2 = this.scope;
        if (r2 == null) goto L8;
        h0.f(r2, null, 1, null);
    L8:
        this.state = r1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        cancel();
    }

    @NotNull
    public final Interval finish(@NotNull Function2<? super Interval, ? super Long, Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "block");
        this.finishList.add(r2);
        return this;
    }

    public final long getCount() {
        return this.count;
    }

    public final long getEnd() {
        return this.end;
    }

    @NotNull
    public final IntervalStatus getState() {
        return this.state;
    }

    @JvmOverloads
    @NotNull
    public final Interval life(@NotNull androidx.lifecycle.n r3) {
        Intrinsics.checkNotNullParameter(r3, "lifecycleOwner");
        return life$default(this, r3, null, 2, null);
    }

    @JvmOverloads
    @NotNull
    public final Interval life(@NotNull final androidx.lifecycle.n r2, @NotNull final Lifecycle.Event r3) {
        Intrinsics.checkNotNullParameter(r2, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(r3, "lifeEvent");
        runMain(new Interval$life$1$1(r2, r3, this));
        return this;
    }

    @NotNull
    public final Interval onlyResumed(@NotNull final androidx.lifecycle.n r2) {
        Intrinsics.checkNotNullParameter(r2, "lifecycleOwner");
        runMain(new Interval$onlyResumed$1$1(r2, this));
        return this;
    }

    public final void pause() {
        if (this.state == IntervalStatus.STATE_ACTIVE) goto L5;
        return;
    L5:
        g0 r0 = this.scope;
        if (r0 == null) goto L8;
        h0.f(r0, null, 1, null);
    L8:
        this.state = IntervalStatus.STATE_PAUSE;
        this.delay = Math.max(this.unit.toMillis(this.period) - (SystemClock.elapsedRealtime() - this.countTime), 0);
    }

    public final void reset() {
        this.count = this.start;
        this.delay = this.unit.toMillis(this.initialDelay);
        g0 r0 = this.scope;
        if (r0 == null) goto L6;
        h0.f(r0, null, 1, null);
    L6:
        if (this.state != IntervalStatus.STATE_ACTIVE) goto L9;
        launch$default(this, 0, 1, null);
        return;
    }

    public final void resume() {
        if (this.state == IntervalStatus.STATE_PAUSE) goto L5;
        return;
    L5:
        this.state = IntervalStatus.STATE_ACTIVE;
        launch(this.delay);
    }

    public final void setCount(long r1) {
        this.count = r1;
    }

    public final void setEnd(long r1) {
        this.end = r1;
    }

    @NotNull
    public final Interval start() {
        IntervalStatus r0 = this.state;
        IntervalStatus r1 = IntervalStatus.STATE_ACTIVE;
        if (r0 != r1) goto L5;
        return this;
    L5:
        this.state = r1;
        this.count = this.start;
        launch$default(this, 0, 1, null);
        return this;
    }

    public final void stop() {
        IntervalStatus r0 = this.state;
        IntervalStatus r1 = IntervalStatus.STATE_IDLE;
        if (r0 != r1) goto L5;
        return;
    L5:
        g0 r2 = this.scope;
        if (r2 == null) goto L8;
        h0.f(r2, null, 1, null);
    L8:
        this.state = r1;
        Iterator<T> r3 = this.finishList.iterator();
    L10:
        if (r3.hasNext() == false) goto L12;
        ((Function2) r3.next()).invoke(this, Long.valueOf(this.count));
        goto L10
    }

    @NotNull
    public final Interval subscribe(@NotNull Function2<? super Interval, ? super Long, Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "block");
        this.subscribeList.add(r2);
        return this;
    }

    /* JADX INFO: renamed from: switch, reason: not valid java name */
    public final void m708switch() {
        IntervalStatus r0 = this.state;
        int r1 = a.a[r0.ordinal()];
        if (r1 != 1) goto L5;
        stop();
        return;
    L5:
        if (r1 != 2) goto L7;
        start();
        return;
    L7:
        if (r1 != 3) goto L15;
        resume();
        return;
    }
}
