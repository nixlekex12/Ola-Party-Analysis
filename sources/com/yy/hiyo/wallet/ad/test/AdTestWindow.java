package com.yy.hiyo.wallet.ad.test;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.hgrouter.annotation.RouterPage;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.coroutine.YYTaskDispatchers;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.ToastUtils;
import com.yy.framework.core.a0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.wallet.ad.AdConfigureManager;
import com.yy.hiyo.wallet.base.i;
import com.yy.socialplatformbase.data.AdvertiseType;
import com.yy.weight.extensions.k;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.n;
import kotlin.o;
import kotlin.ranges.l;
import kotlin.text.h;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.g0;
import kotlinx.coroutines.h0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SuppressLint({"ViewConstructor"})
@RouterPage
@SourceDebugExtension
public final class AdTestWindow extends DefaultWindow {

    @NotNull
    private final g0 a;

    @NotNull
    private final com.yy.hiyo.wallet.databinding.a b;

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.ad.test.AdTestWindow$1, reason: invalid class name */
    @DebugMetadata(c = "com.yy.hiyo.wallet.ad.test.AdTestWindow$1", f = "AdTestWindow.kt", l = {62}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements Function2<g0, kotlin.coroutines.c<? super Unit>, Object> {
        int label;
        final /* synthetic */ AdTestWindow this$0;

        /* JADX INFO: renamed from: com.yy.hiyo.wallet.ad.test.AdTestWindow$1$1, reason: invalid class name and collision with other inner class name */
        @DebugMetadata(c = "com.yy.hiyo.wallet.ad.test.AdTestWindow$1$1", f = "AdTestWindow.kt", l = {67}, m = "invokeSuspend")
        static final class C24481 extends SuspendLambda implements Function1<kotlin.coroutines.c<? super Unit>, Object> {
            int label;
            final /* synthetic */ AdTestWindow this$0;

            C24481(AdTestWindow r1, kotlin.coroutines.c<? super C24481> r2) {
                this.this$0 = r1;
                super(1, r2);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final kotlin.coroutines.c<Unit> create(@NotNull kotlin.coroutines.c<?> r3) {
                return new C24481(this.this$0, r3);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(kotlin.coroutines.c<? super Unit> r1) {
                return invoke2(r1);
            }

            @Nullable
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(@Nullable kotlin.coroutines.c<? super Unit> r2) {
                return ((C24481) create(r2)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object r4) {
                Object r0 = kotlin.coroutines.intrinsics.a.d();
                int r1 = this.label;
                if (r1 == 0) goto L8;
                if (r1 != 1) goto L7;
                n.b(r4);
            L12:
                return Unit.a;
            L7:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            L8:
                n.b(r4);
                AdTestWindow r5 = this.this$0;
                this.label = 1;
                if (AdTestWindow.Mc(r5, this) != r0) goto L12;
                return r0;
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.wallet.ad.test.AdTestWindow$1$2, reason: invalid class name */
        @DebugMetadata(c = "com.yy.hiyo.wallet.ad.test.AdTestWindow$1$2", f = "AdTestWindow.kt", l = {}, m = "invokeSuspend")
        static final class AnonymousClass2 extends SuspendLambda implements Function1<kotlin.coroutines.c<? super Unit>, Object> {
            int label;

            AnonymousClass2(kotlin.coroutines.c<? super AnonymousClass2> r2) {
                super(1, r2);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final kotlin.coroutines.c<Unit> create(@NotNull kotlin.coroutines.c<?> r2) {
                return new AnonymousClass2(r2);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(kotlin.coroutines.c<? super Unit> r1) {
                return invoke2(r1);
            }

            @Nullable
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(@Nullable kotlin.coroutines.c<? super Unit> r2) {
                return ((AnonymousClass2) create(r2)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object r2) {
                kotlin.coroutines.intrinsics.a.d();
                if (this.label != 0) goto L7;
                n.b(r2);
                z.i().l(y.a(a0.F0));
                return Unit.a;
            L7:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.wallet.ad.test.AdTestWindow$1$3, reason: invalid class name */
        @DebugMetadata(c = "com.yy.hiyo.wallet.ad.test.AdTestWindow$1$3", f = "AdTestWindow.kt", l = {}, m = "invokeSuspend")
        static final class AnonymousClass3 extends SuspendLambda implements Function1<kotlin.coroutines.c<? super Unit>, Object> {
            int label;
            final /* synthetic */ AdTestWindow this$0;

            AnonymousClass3(AdTestWindow r1, kotlin.coroutines.c<? super AnonymousClass3> r2) {
                this.this$0 = r1;
                super(1, r2);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final kotlin.coroutines.c<Unit> create(@NotNull kotlin.coroutines.c<?> r3) {
                return new AnonymousClass3(this.this$0, r3);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(kotlin.coroutines.c<? super Unit> r1) {
                return invoke2(r1);
            }

            @Nullable
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(@Nullable kotlin.coroutines.c<? super Unit> r2) {
                return ((AnonymousClass3) create(r2)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object r2) {
                kotlin.coroutines.intrinsics.a.d();
                if (this.label != 0) goto L11;
                n.b(r2);
                EditText r3 = AdTestWindow.Ec(this.this$0).h.getEditText();
                Intrinsics.e(r3);
                r3.clearFocus();
                Context r4 = this.this$0.getContext();
                EditText r0 = AdTestWindow.Ec(this.this$0).h.getEditText();
                Intrinsics.e(r0);
                com.yy.base.utils.a0.b(r4, r0);
                Integer r5 = AnonymousClass1.access$invokeSuspend$getInputAdId(this.this$0);
                if (r5 == null) goto L9;
                int r6 = r5.intValue();
                AdTestWindow.Nc(this.this$0, r6);
            L8:
                return Unit.a;
            L9:
                ToastUtils.r("Invalid Ad Id");
                goto L8
            L11:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.wallet.ad.test.AdTestWindow$1$4, reason: invalid class name */
        @DebugMetadata(c = "com.yy.hiyo.wallet.ad.test.AdTestWindow$1$4", f = "AdTestWindow.kt", l = {87}, m = "invokeSuspend")
        static final class AnonymousClass4 extends SuspendLambda implements Function1<kotlin.coroutines.c<? super Unit>, Object> {
            int label;
            final /* synthetic */ AdTestWindow this$0;

            AnonymousClass4(AdTestWindow r1, kotlin.coroutines.c<? super AnonymousClass4> r2) {
                this.this$0 = r1;
                super(1, r2);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final kotlin.coroutines.c<Unit> create(@NotNull kotlin.coroutines.c<?> r3) {
                return new AnonymousClass4(this.this$0, r3);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(kotlin.coroutines.c<? super Unit> r1) {
                return invoke2(r1);
            }

            @Nullable
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(@Nullable kotlin.coroutines.c<? super Unit> r2) {
                return ((AnonymousClass4) create(r2)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object r10) {
                Object r0 = kotlin.coroutines.intrinsics.a.d();
                int r1 = this.label;
                if (r1 == 0) goto L8;
                if (r1 != 1) goto L7;
                n.b(r10);
            L14:
                return Unit.a;
            L7:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            L8:
                n.b(r10);
                Context r11 = this.this$0.getContext();
                EditText r2 = AdTestWindow.Ec(this.this$0).h.getEditText();
                Intrinsics.e(r2);
                com.yy.base.utils.a0.b(r11, r2);
                Integer r12 = AnonymousClass1.access$invokeSuspend$getInputAdId(this.this$0);
                if (r12 == null) goto L15;
                int r4 = r12.intValue();
                AdTestWindow r3 = this.this$0;
                this.label = 1;
                if (f.b(r3, r4, null, this, 2, null) != r0) goto L14;
                return r0;
            L15:
                ToastUtils.r("Invalid Ad Id");
                return Unit.a;
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.wallet.ad.test.AdTestWindow$1$5, reason: invalid class name */
        @DebugMetadata(c = "com.yy.hiyo.wallet.ad.test.AdTestWindow$1$5", f = "AdTestWindow.kt", l = {93}, m = "invokeSuspend")
        static final class AnonymousClass5 extends SuspendLambda implements Function1<kotlin.coroutines.c<? super Unit>, Object> {
            int label;
            final /* synthetic */ AdTestWindow this$0;

            AnonymousClass5(AdTestWindow r1, kotlin.coroutines.c<? super AnonymousClass5> r2) {
                this.this$0 = r1;
                super(1, r2);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final kotlin.coroutines.c<Unit> create(@NotNull kotlin.coroutines.c<?> r3) {
                return new AnonymousClass5(this.this$0, r3);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(kotlin.coroutines.c<? super Unit> r1) {
                return invoke2(r1);
            }

            @Nullable
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(@Nullable kotlin.coroutines.c<? super Unit> r2) {
                return ((AnonymousClass5) create(r2)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object r5) {
                Object r0 = kotlin.coroutines.intrinsics.a.d();
                int r1 = this.label;
                if (r1 == 0) goto L8;
                if (r1 != 1) goto L7;
                n.b(r5);
            L14:
                return Unit.a;
            L7:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            L8:
                n.b(r5);
                Context r6 = this.this$0.getContext();
                EditText r2 = AdTestWindow.Ec(this.this$0).h.getEditText();
                Intrinsics.e(r2);
                com.yy.base.utils.a0.b(r6, r2);
                Integer r7 = AnonymousClass1.access$invokeSuspend$getInputAdId(this.this$0);
                if (r7 == null) goto L15;
                int r8 = r7.intValue();
                AdTestWindow r3 = this.this$0;
                AdvertiseType r4 = AdvertiseType.none;
                this.label = 1;
                if (AdTestWindow.Jc(r3, r8, r4, this) != r0) goto L14;
                return r0;
            L15:
                ToastUtils.r("Invalid Ad Id");
                return Unit.a;
            }
        }

        AnonymousClass1(AdTestWindow r1, kotlin.coroutines.c<? super AnonymousClass1> r2) {
            this.this$0 = r1;
            super(2, r2);
        }

        public static final /* synthetic */ Integer access$invokeSuspend$getInputAdId(AdTestWindow r0) {
            return invokeSuspend$getInputAdId(r0);
        }

        private static final Integer invokeSuspend$getInputAdId(AdTestWindow r0) {
            EditText r1 = AdTestWindow.Ec(r0).h.getEditText();
            Intrinsics.e(r1);
            return h.n(r1.getText().toString());
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final kotlin.coroutines.c<Unit> create(@Nullable Object r2, @NotNull kotlin.coroutines.c<?> r3) {
            return new AnonymousClass1(this.this$0, r3);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(g0 r1, kotlin.coroutines.c<? super Unit> r2) {
            return invoke2(r1, r2);
        }

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull g0 r1, @Nullable kotlin.coroutines.c<? super Unit> r2) {
            return ((AnonymousClass1) create(r1, r2)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object r5) {
            Object r0 = kotlin.coroutines.intrinsics.a.d();
            int r1 = this.label;
            if (r1 == 0) goto L8;
            if (r1 != 1) goto L7;
            n.b(r5);
        L11:
            AdTestWindow.Cc(this.this$0);
            AdTestWindow.Bc(this.this$0);
            AdTestWindow r6 = this.this$0;
            YYTextView r2 = AdTestWindow.Ec(r6).r;
            Intrinsics.checkNotNullExpressionValue(r2, "bind.setTestDevice");
            AdTestWindow.Kc(r6, r2, new C24481(this.this$0, null));
            AdTestWindow r7 = this.this$0;
            YYTextView r3 = AdTestWindow.Ec(r7).p;
            Intrinsics.checkNotNullExpressionValue(r3, "bind.openAdInspector");
            AdTestWindow.Kc(r7, r3, new AnonymousClass2(null));
            AdTestWindow r8 = this.this$0;
            YYTextView r4 = AdTestWindow.Ec(r8).n;
            Intrinsics.checkNotNullExpressionValue(r4, "bind.getAdConfigBtn");
            AdTestWindow.Kc(r8, r4, new AnonymousClass3(this.this$0, null));
            AdTestWindow r9 = this.this$0;
            YYTextView r10 = AdTestWindow.Ec(r9).j;
            Intrinsics.checkNotNullExpressionValue(r10, "bind.cacheAdBtn");
            AdTestWindow.Kc(r9, r10, new AnonymousClass4(this.this$0, null));
            AdTestWindow r11 = this.this$0;
            YYTextView r12 = AdTestWindow.Ec(r11).s;
            Intrinsics.checkNotNullExpressionValue(r12, "bind.showAdBtn");
            AdTestWindow.Kc(r11, r12, new AnonymousClass5(this.this$0, null));
            return Unit.a;
        L7:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L8:
            n.b(r5);
            com.yy.base.utils.z.b(this.this$0);
            AdTestWindow r13 = this.this$0;
            this.label = 1;
            if (AdTestWindow.Ic(r13, this) != r0) goto L11;
            return r0;
        }
    }

    public AdTestWindow() {
        this.a = h0.b();
        ViewGroup r1 = getBaseLayer();
        Context r2 = getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        boolean r3 = true;
        LayoutInflater r5 = LayoutInflater.from(r2);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r5, "from(context)");     // Catch: Exception -> L9
        if (r1 == null) goto L6;
        boolean r6 = true;
    L7:
        com.yy.hiyo.wallet.databinding.a r0 = com.yy.hiyo.wallet.databinding.a.c(r5, r1, r6);     // Catch: Exception -> L9
    L15:
        Intrinsics.checkNotNullExpressionValue(r0, "bindingInflate(baseLayer…stWindowBinding::inflate)");
        this.b = r0;
        kotlinx.coroutines.g.d(this.a, null, null, new AnonymousClass1(this, null), 3, null);
        return;
    L6:
        r6 = false;
    L9:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r2, e);
        LayoutInflater r4 = LayoutInflater.from(r2);
        Intrinsics.checkNotNullExpressionValue(r4, "from(context)");
        if (r1 != null) goto L14;
        r3 = false;
    L14:
        r0 = com.yy.hiyo.wallet.databinding.a.c(r4, r1, r3);
        goto L15
    }

    public static /* synthetic */ boolean Ac(AdvertisingIdClient.Info r0, View r1) {
        return Yc(r0, r1);
    }

    public static final /* synthetic */ void Bc(AdTestWindow r0) {
        r0.Oc();
    }

    public static final /* synthetic */ void Cc(AdTestWindow r0) {
        r0.Tc();
    }

    public static final /* synthetic */ com.yy.hiyo.wallet.databinding.a Ec(AdTestWindow r0) {
        return r0.b;
    }

    public static final /* synthetic */ g0 Fc(AdTestWindow r0) {
        return r0.a;
    }

    public static final /* synthetic */ Object Ic(AdTestWindow r0, kotlin.coroutines.c r1) {
        return r0.Vc(r1);
    }

    public static final /* synthetic */ Object Jc(AdTestWindow r0, int r1, AdvertiseType r2, kotlin.coroutines.c r3) {
        return r0.ad(r1, r2, r3);
    }

    public static final /* synthetic */ void Kc(AdTestWindow r0, View r1, Function1 r2) {
        r0.cd(r1, r2);
    }

    public static final /* synthetic */ Object Mc(AdTestWindow r0, kotlin.coroutines.c r1) {
        return r0.ed(r1);
    }

    public static final /* synthetic */ void Nc(AdTestWindow r0, int r1) {
        r0.gd(r1);
    }

    private final void Oc() {
        Ref$IntRef r0 = new Ref$IntRef();
        r0.element = 2147483547;
        List r1 = r.p(new com.yy.hiyo.wallet.ad.config.e[]{e.g(AdvertiseType.AppOpen, "ca-app-pub-3940256099942544/9257395921", Sc(r0)), e.g(AdvertiseType.smallBanner, "ca-app-pub-3940256099942544/6300978111", Sc(r0)), e.g(AdvertiseType.interstitial, "ca-app-pub-3940256099942544/1033173712", Sc(r0)), e.g(AdvertiseType.motivation, "ca-app-pub-3940256099942544/5224354917", Sc(r0)), e.g(AdvertiseType.nativeAd, "ca-app-pub-3940256099942544/2247696110", Sc(r0))});
        com.yy.hiyo.wallet.ad.config.a r2 = com.yy.hiyo.wallet.ad.config.a.s();
        LinkedHashMap r3 = new LinkedHashMap(l.c(j0.d(r.w(r1, 10)), 16));
        Iterator r4 = r1.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        Object r5 = r4.next();
        r3.put(Integer.valueOf(((com.yy.hiyo.wallet.ad.config.e) r5).j()), r5);
        goto L4
    L6:
        r2.l(r3);
        AdConfigureManager.INSTANCE.updateConfigBean();
        Iterator r6 = r1.iterator();
    L8:
        if (r6.hasNext() == false) goto L10;
        com.yy.hiyo.wallet.ad.config.e r7 = (com.yy.hiyo.wallet.ad.config.e) r6.next();
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        TextView r9 = e.b(r8);
        r9.setText(e.e(r7));
        this.b.b.addView(r9);
        cd(r9, new AdTestWindow$addAdmobTestList$2$1(this, r7, null));
        goto L8
    }

    private static final int Sc(Ref$IntRef r2) {
        int r0 = r2.element;
        r2.element = r0 + 1;
        return r0;
    }

    private final void Tc() {
        Iterator r0 = r.p(new Pair[]{o.a(AdvertiseType.AppOpen, 998), o.a(AdvertiseType.interstitial, 9998), o.a(AdvertiseType.motivation, 9999), o.a(AdvertiseType.smallBanner, 9997), o.a(AdvertiseType.nativeAd, 9992)}).iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        Pair r1 = (Pair) r0.next();
        Context r2 = getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        TextView r3 = e.b(r2);
        r3.setText(e.f(r1));
        this.b.c.addView(r3);
        cd(r3, new AdTestWindow$addAppTestList$1$1(this, r1, null));
        goto L4
    }

    private final void Uc() {
        ((i) ServiceManagerProxy.getService(i.class)).M().setWaitToShow(true);
        kotlinx.coroutines.g.d(this.a, null, null, new AdTestWindow$fixAdOpenTypeError$1(null), 3, null);
    }

    private final Object Vc(kotlin.coroutines.c<? super Unit> r8) {
        if ((r8 instanceof AdTestWindow$initDeviceInfo$1) == false) goto L7;
        AdTestWindow$initDeviceInfo$1 r0 = (AdTestWindow$initDeviceInfo$1) r8;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r9 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        Boolean r6 = null;
        if (r3 == 0) goto L14;
        if (r3 != 1) goto L13;
        AdTestWindow r4 = (AdTestWindow) r0.L$0;
        n.b(r9);
    L18:
        final AdvertisingIdClient.Info r10 = (AdvertisingIdClient.Info) r9;
        m.l("AdTestWindow", "initDeviceInfo: " + r10, new Object[0]);
        TextView r5 = r4.b.m;
        StringBuilder r7 = new StringBuilder();
        r7.append("\n            长按复制ID：\n            advertising ID ：");
        if (r10 == null) goto L21;
        String r11 = r10.getId();
    L22:
        r7.append(r11);
        r7.append("\n            isLimitAdTrackingEnabled: ");
        if (r10 == null) goto L25;
        r6 = kotlin.coroutines.jvm.internal.a.a(r10.isLimitAdTrackingEnabled());
    L25:
        r7.append(r6);
        r7.append("\n        ");
        r5.setText(h.f(r7.toString()));
        r4.b.m.setOnLongClickListener(new d(r10));
        return Unit.a;
    L21:
        r11 = null;
        goto L22
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        n.b(r9);
        m.l("AdTestWindow", "initDeviceInfo", new Object[0]);
        CoroutineDispatcher r12 = YYTaskDispatchers.INSTANCE.getIO();
        AdTestWindow$initDeviceInfo$info$1 r13 = new AdTestWindow$initDeviceInfo$info$1(this, null);
        r0.L$0 = this;
        r0.label = 1;
        r9 = kotlinx.coroutines.g.g(r12, r13, r0);
        if (r9 != r2) goto L17;
        return r2;
    L17:
        r4 = this;
    L7:
        r0 = new AdTestWindow$initDeviceInfo$1(this, r8);
        goto L8
    }

    private static final boolean Yc(AdvertisingIdClient.Info r2, View r3) {
        StringBuilder r4 = new StringBuilder();
        r4.append("");
        String r0 = null;
        if (r2 == null) goto L5;
        String r1 = r2.getId();
    L6:
        r4.append(r1);
        com.yy.base.utils.h.a(r4.toString());
        StringBuilder r5 = new StringBuilder();
        r5.append("已复制到剪切板：");
        if (r2 == null) goto L9;
        r0 = r2.getId();
    L9:
        r5.append(r0);
        ToastUtils.r(r5.toString());
        return true;
    L5:
        r1 = null;
        goto L6
    }

    private final Object ad(int r9, AdvertiseType r10, kotlin.coroutines.c<? super Unit> r11) {
        if ((r11 instanceof AdTestWindow$loadAndShowAd$1) == false) goto L7;
        AdTestWindow$loadAndShowAd$1 r0 = (AdTestWindow$loadAndShowAd$1) r11;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r12 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L16;
        if (r3 == 1) goto L15;
        if (r3 != 2) goto L14;
        r9 = r0.I$0;
        AdTestWindow r13 = (AdTestWindow) r0.L$0;
        n.b(r12);
    L23:
        f.c(r13, r9);
        SVGAImageView r14 = r13.b.o;
        Intrinsics.checkNotNullExpressionValue(r14, "bind.loading");
        k.E(r14);
        r13.b.o.I();
        return Unit.a;
    L14:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L15:
        r9 = r0.I$0;
        r13 = (AdTestWindow) r0.L$0;
        n.b(r12);
    L20:
        r13.Uc();
        FrameLayout r15 = r13.b.d;
        Intrinsics.checkNotNullExpressionValue(r15, "bind.adContent");
        r0.L$0 = r13;
        r0.I$0 = r9;
        r0.label = 2;
        if (f.e(r13, r9, r15, r0) != r2) goto L23;
        return r2;
    L16:
        n.b(r12);
        FrameLayout r16 = this.b.l;
        Intrinsics.checkNotNullExpressionValue(r16, "bind.containerOverlay");
        k.Y(r16);
        FrameLayout r17 = this.b.l;
        Intrinsics.checkNotNullExpressionValue(r17, "bind.containerOverlay");
        cd(r17, new AdTestWindow$loadAndShowAd$2(this, null));
        this.b.d.removeAllViews();
        SVGAImageView r18 = this.b.o;
        Intrinsics.checkNotNullExpressionValue(r18, "bind.loading");
        k.Y(r18);
        this.b.o.A();
        YYTextView r19 = this.b.k;
        Intrinsics.checkNotNullExpressionValue(r19, "bind.closeBtn");
        cd(r19, new AdTestWindow$loadAndShowAd$3(this, r9, null));
        final String r110 = f.d(this, r9);
        this.b.i.setText("广告配置:\n" + r110);
        this.b.i.setOnLongClickListener(new c(r110));
        r0.L$0 = this;
        r0.I$0 = r9;
        r0.label = 1;
        if (f.a(this, r9, r10, r0) != r2) goto L19;
        return r2;
    L19:
        r13 = this;
    L7:
        r0 = new AdTestWindow$loadAndShowAd$1(this, r11);
        goto L8
    }

    private static final boolean bd(String r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$json");
        com.yy.base.utils.h.a(r0);
        ToastUtils.r("已复制到剪切板");
        return true;
    }

    private final void cd(View r4, final Function1<? super kotlin.coroutines.c<? super Unit>, ? extends Object> r5) {
        k.O(r4, 0.0f, 1, null);
        r4.setOnClickListener(new a(this, r5));
    }

    private static final void dd(AdTestWindow r6, Function1 r7, View r8) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        Intrinsics.checkNotNullParameter(r7, "$listener");
        kotlinx.coroutines.g.d(r6.a, null, null, new AdTestWindow$onClick$1$1(r7, null), 3, null);
    }

    private final Object ed(kotlin.coroutines.c<? super Unit> r6) {
        if ((r6 instanceof AdTestWindow$setAsTestDevice$1) == false) goto L7;
        AdTestWindow$setAsTestDevice$1 r0 = (AdTestWindow$setAsTestDevice$1) r6;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r7 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L14;
        if (r3 != 1) goto L13;
        n.b(r7);
    L17:
        String r8 = (String) r7;
        if (r8 != null) goto L22;
        String r9 = "获取设备id失败";
    L20:
        ToastUtils.r(r9);
        return Unit.a;
    L22:
        m.l("AdTestWindow", "setAsTestDevice: " + r8, new Object[0]);
        RequestConfiguration r10 = new RequestConfiguration.Builder().setTestDeviceIds(r.e(r8)).build();
        Intrinsics.checkNotNullExpressionValue(r10, "Builder().setTestDeviceIds(testDeviceIds).build()");
        MobileAds.setRequestConfiguration(r10);
        r9 = "调用AdMob测试设备成功";
        goto L20
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        n.b(r7);
        CoroutineDispatcher r11 = YYTaskDispatchers.INSTANCE.getIO();
        AdTestWindow$setAsTestDevice$deviceId$1 r4 = new AdTestWindow$setAsTestDevice$deviceId$1(this, null);
        r0.label = 1;
        r7 = kotlinx.coroutines.g.g(r11, r4, r0);
        if (r7 != r2) goto L17;
        return r2;
    L7:
        r0 = new AdTestWindow$setAsTestDevice$1(this, r6);
        goto L8
    }

    private final void gd(int r5) {
        final String r0 = f.d(this, r5);
        this.b.g.setText("广告位 " + r5 + " 配置(长按复制):\n" + r0);
        this.b.g.setOnLongClickListener(new b(r0));
        LinearLayout r6 = this.b.f;
        Intrinsics.checkNotNullExpressionValue(r6, "bind.adDetailContainer");
        k.Y(r6);
        LinearLayout r7 = this.b.f;
        Intrinsics.checkNotNullExpressionValue(r7, "bind.adDetailContainer");
        cd(r7, new AdTestWindow$showAdDetails$2(this, null));
    }

    private static final boolean hd(String r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$json");
        com.yy.base.utils.h.a(r0);
        ToastUtils.r("已复制到剪切板");
        return true;
    }

    public static /* synthetic */ void uc(AdTestWindow r0, Function1 r1, View r2) {
        dd(r0, r1, r2);
    }

    public static /* synthetic */ boolean wc(String r0, View r1) {
        return bd(r0, r1);
    }

    public static /* synthetic */ boolean xc(String r0, View r1) {
        return hd(r0, r1);
    }
}
