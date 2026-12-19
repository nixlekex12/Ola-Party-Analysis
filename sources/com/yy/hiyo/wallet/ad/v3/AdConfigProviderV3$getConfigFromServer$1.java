package com.yy.hiyo.wallet.ad.v3;

import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.base.logger.m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.n;
import kotlin.ranges.l;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.g0;
import net.matrix.advert.api.mgr.LocationConfVer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@DebugMetadata(c = "com.yy.hiyo.wallet.ad.v3.AdConfigProviderV3$getConfigFromServer$1", f = "AdConfigProviderV3.kt", l = {127, 129, 133}, m = "invokeSuspend")
@SourceDebugExtension
final class AdConfigProviderV3$getConfigFromServer$1 extends SuspendLambda implements Function2<g0, kotlin.coroutines.c<? super Unit>, Object> {
    final /* synthetic */ int $curReqTime;
    int label;
    final /* synthetic */ AdConfigProviderV3 this$0;

    AdConfigProviderV3$getConfigFromServer$1(AdConfigProviderV3 r1, int r2, kotlin.coroutines.c<? super AdConfigProviderV3$getConfigFromServer$1> r3) {
        this.this$0 = r1;
        this.$curReqTime = r2;
        super(2, r3);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r3, @NotNull kotlin.coroutines.c<?> r4) {
        return new AdConfigProviderV3$getConfigFromServer$1(this.this$0, this.$curReqTime, r4);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(g0 r1, kotlin.coroutines.c<? super Unit> r2) {
        return invoke2(r1, r2);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull g0 r1, @Nullable kotlin.coroutines.c<? super Unit> r2) {
        return ((AdConfigProviderV3$getConfigFromServer$1) create(r1, r2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r11) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        if (r1 == 0) goto L12;
        if (r1 == 1) goto L11;
        if (r1 == 2) goto L10;
        if (r1 != 3) goto L9;
        n.b(r11);
    L29:
        return Unit.a;
    L9:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L10:
        n.b(r11);
    L20:
        AdConfigProviderV3.b(this.this$0, this.$curReqTime + 1);
        m.l(AdConfigProviderV3.e(this.this$0), "get ids == null , retry get config " + this.$curReqTime, new Object[0]);
        goto L29
    L11:
        n.b(r11);
    L15:
        List r12 = (List) r11;
        if (r12 != null) goto L21;
        int r13 = this.$curReqTime;
        long r6 = l.g((((long) r13) * 1000) * ((long) r13), CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL);
        this.label = 2;
        if (DelayKt.b(r6, this) != r0) goto L20;
        return r0;
    L21:
        AdConfigProviderV3 r2 = this.this$0;
        ArrayList r4 = new ArrayList(r.w(r12, 10));
        Iterator r14 = r12.iterator();
    L23:
        if (r14.hasNext() == false) goto L25;
        r4.add(new LocationConfVer(kotlin.coroutines.jvm.internal.a.c(((Number) r14.next()).longValue()), ""));
        goto L23
    L25:
        final AdConfigProviderV3 r5 = this.this$0;
        Function0<Unit> r15 = new AnonymousClass2(r5);
        this.label = 3;
        if (AdConfigProviderV3.h(r2, r4, 0, r15, this) != r0) goto L29;
        return r0;
    L12:
        n.b(r11);
        AdConfigProviderV3 r16 = this.this$0;
        this.label = 1;
        r11 = AdConfigProviderV3.f(r16, this);
        if (r11 != r0) goto L15;
        return r0;
    }
}
