package com.yy.hiyo.wallet.ad.v3;

import android.view.ViewGroup;
import com.yy.base.logger.m;
import com.yy.hiyo.wallet.ad.AdCachePool;
import com.yy.hiyo.wallet.ad.AdManagerAdapter;
import com.yy.socialplatformbase.data.AdShowConfigData;
import com.yy.socialplatformbase.data.AdvertiseType;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.n;
import kotlinx.coroutines.g0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@DebugMetadata(c = "com.yy.hiyo.wallet.ad.v3.AdManagerV3$loadAd$1", f = "AdManagerV3.kt", l = {377}, m = "invokeSuspend")
@SourceDebugExtension
final class AdManagerV3$loadAd$1 extends SuspendLambda implements Function2<g0, kotlin.coroutines.c<? super Unit>, Object> {
    final /* synthetic */ ViewGroup $adContainer;
    final /* synthetic */ com.yy.socialplatformbase.callback.c $callback;
    final /* synthetic */ boolean $forceUseCache;
    final /* synthetic */ AdShowConfigData $localConfigData;
    final /* synthetic */ int $locationId;
    final /* synthetic */ boolean $needCacheFirst;
    int label;
    final /* synthetic */ AdManagerV3 this$0;

    AdManagerV3$loadAd$1(AdManagerV3 r1, int r2, com.yy.socialplatformbase.callback.c r3, boolean r4, ViewGroup r5, AdShowConfigData r6, boolean r7, kotlin.coroutines.c<? super AdManagerV3$loadAd$1> r8) {
        this.this$0 = r1;
        this.$locationId = r2;
        this.$callback = r3;
        this.$needCacheFirst = r4;
        this.$adContainer = r5;
        this.$localConfigData = r6;
        this.$forceUseCache = r7;
        super(2, r8);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r10, @NotNull kotlin.coroutines.c<?> r11) {
        return new AdManagerV3$loadAd$1(this.this$0, this.$locationId, this.$callback, this.$needCacheFirst, this.$adContainer, this.$localConfigData, this.$forceUseCache, r11);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(g0 r1, kotlin.coroutines.c<? super Unit> r2) {
        return invoke2(r1, r2);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull g0 r1, @Nullable kotlin.coroutines.c<? super Unit> r2) {
        return ((AdManagerV3$loadAd$1) create(r1, r2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [com.yy.hiyo.wallet.base.bean.a] */
    /* JADX WARN: Type inference failed for: r3v3 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r12) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        boolean r2 = true;
        if (r1 == 0) goto L8;
        if (r1 != 1) goto L7;
        n.b(r12);
    L11:
        a r13 = (a) r12;
        if (r13 != null) goto L14;
    L16:
        boolean r3 = false;
    L18:
        if (r3 == false) goto L24;
        com.yy.socialplatformbase.callback.c r14 = this.$callback;
        if (r14 == null) goto L23;
        f.a(r14, 99999988, "");
    L23:
        return Unit.a;
    L24:
        if (r13 != null) goto L26;
    L28:
        boolean r4 = false;
    L29:
        if (r4 == true) goto L31;
    L96:
        com.yy.socialplatformbase.callback.c r15 = this.$callback;
        if (r15 == null) goto L100;
        f.a(r15, 10086, "");
    L100:
        return Unit.a;
    L31:
        if (r13.c().isEmpty() == true) goto L96;
        AdLimitStatus r5 = AdManagerV3.g(this.this$0).h(this.$locationId);
        if (r5 != AdLimitStatus.DAY_LIMIT) goto L41;
        com.yy.socialplatformbase.callback.c r16 = this.$callback;
        if (r16 == null) goto L39;
        f.a(r16, 99999990, "show to much time");
    L39:
        return Unit.a;
    L41:
        if (r5 != AdLimitStatus.TIME_LIMIT) goto L47;
        com.yy.socialplatformbase.callback.c r17 = this.$callback;
        if (r17 == null) goto L46;
        f.a(r17, 99999986, "show too frequently");
    L46:
        return Unit.a;
    L47:
        int r6 = r13.a();
        com.yy.socialplatformbase.data.a r7 = AdCachePool.a.j(this.$locationId);
        String r8 = AdManagerV3.m(this.this$0);
        StringBuilder r9 = new StringBuilder();
        r9.append("start loadAd ");
        r9.append(this.$locationId);
        r9.append(", has cache ");
        if (r7 != null) goto L51;
        r2 = false;
    L51:
        r9.append(r2);
        r9.append(";needCacheFirst");
        r9.append(this.$needCacheFirst);
        r9.append(";adType:");
        r9.append(r6);
        m.l(r8, r9.toString(), new Object[0]);
        Object r10 = null;
        if (r7 == null) goto L68;
        com.yy.socialplatformbase.callback.c r11 = this.$callback;
        if (r11 == null) goto L56;
        r11.b(r7);
    L56:
        Iterator r18 = r13.c().iterator();
    L58:
        if (r18.hasNext() == false) goto L62;
        Object r19 = r18.next();
        if (Intrinsics.c(((d) r19).e(), r7.g()) == false) goto L58;
        r10 = r19;
    L62:
        com.yy.hiyo.wallet.base.bean.a r20 = (d) r10;
        if (r20 != null) goto L66;
        r20 = AdManagerAdapter.a.f().getAdConfigBeanByLocalAdId(this.$locationId);
    L66:
        ?? r21 = r20;
        com.yy.hiyo.wallet.ad.config.e r22 = b.a(r13, kotlin.coroutines.jvm.internal.a.b(r7.h()));
        AdManagerV3 r23 = this.this$0;
        int r24 = this.$locationId;
        ViewGroup r110 = this.$adContainer;
        AdShowConfigData r25 = this.$localConfigData;
        com.yy.socialplatformbase.callback.c r26 = this.$callback;
        ViewGroup r27 = r110;
    L87:
        AdManagerV3.o(r23, r24, r6, r21, r27, r7, r25, r22, r26);
    L95:
        return Unit.a;
    L68:
        if (this.$forceUseCache == false) goto L73;
        com.yy.socialplatformbase.callback.c r111 = this.$callback;
        if (r111 == null) goto L95;
        f.a(r111, 99999987, "no cache");
        goto L95
    L73:
        if (this.$needCacheFirst == false) goto L78;
        this.this$0.r(this.$locationId, -1, false, false, null);
        com.yy.socialplatformbase.callback.c r112 = this.$callback;
        if (r112 == null) goto L95;
    L76:
        f.a(r112, 99999991, "");
        goto L95
    L78:
        if (r6 == AdvertiseType.nativeAd.type) goto L91;
        a r28 = AdManagerV3.i(this.this$0).m(this.$locationId);
        if (r28 == null) goto L84;
        List<d> r29 = r28.c();
        if (r29 == null) goto L84;
        r10 = (d) r.j0(r29);
    L84:
        Object r30 = r10;
        if (r30 == null) goto L88;
        r22 = b.a(r13, kotlin.coroutines.jvm.internal.a.b(AdManagerV3.p(this.this$0, this.$locationId)));
        r23 = this.this$0;
        r24 = this.$locationId;
        ViewGroup r113 = this.$adContainer;
        r21 = r30;
        r27 = r113;
        r7 = null;
        r25 = this.$localConfigData;
        r26 = this.$callback;
        goto L87
    L88:
        r112 = this.$callback;
        if (r112 == null) goto L95;
    L91:
        com.yy.socialplatformbase.callback.c r114 = this.$callback;
        if (r114 == null) goto L95;
        f.a(r114, 99999991, "native ad no cache entity");
        goto L95
    L26:
        if (r13.o() != true) goto L28;
        r4 = true;
        goto L29
    L14:
        if (r13.n() != true) goto L16;
        r3 = true;
        goto L18
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        n.b(r12);
        AdConfigProviderV3 r115 = AdManagerV3.i(this.this$0);
        int r31 = this.$locationId;
        this.label = 1;
        r12 = r115.l(r31, this);
        if (r12 != r0) goto L11;
        return r0;
    }
}
