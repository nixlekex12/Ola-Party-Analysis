package com.yy.hiyo.module.splash;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.wallet.base.AdModuleData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class OnAdLoadListener {

    @NotNull
    private final com.yy.base.event.kvo.helper.a a;

    @Nullable
    private Function0<Unit> b;

    @SourceDebugExtension
    public static final class a<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        /* JADX INFO: renamed from: com.yy.hiyo.module.splash.OnAdLoadListener$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C2156a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public C2156a(Function1 r1) {
                this.a = r1;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            public final void a(com.hgrouter.service.b r3) {
                Function1 r0 = this.a;
                Intrinsics.checkNotNullExpressionValue(r3, "it");
                r0.invoke(r3);
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(Object r1) {
                a((com.hgrouter.service.b) r1);
            }
        }

        public a(Function1 r1) {
            this.a = r1;
        }

        public final void a(c0 r4) {
            r4.d(com.yy.hiyo.wallet.base.h.class, new C2156a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ OnAdLoadListener a;

        public b(OnAdLoadListener r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            OnAdLoadListener.b(this.a, null);
            OnAdLoadListener.a(this.a).a();
        }
    }

    public OnAdLoadListener() {
        this.a = new com.yy.base.event.kvo.helper.a(this);
    }

    public static final /* synthetic */ com.yy.base.event.kvo.helper.a a(OnAdLoadListener r0) {
        return r0.a;
    }

    public static final /* synthetic */ void b(OnAdLoadListener r0, Function0 r1) {
        r0.b = r1;
    }

    @KvoMethodAnnotation(name = "adLoaded", sourceClass = AdModuleData.class)
    private final void onAdLoaded(com.yy.base.event.kvo.b r3) {
        if (((com.yy.hiyo.wallet.base.h) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.h.class)).getData().getAdLoaded() == false) goto L9;
        com.yy.base.logger.m.l("OnAdLoadListener", "onAdLoaded", new Object[0]);
        Function0<Unit> r4 = this.b;
        if (r4 == null) goto L7;
        r4.invoke();
    L7:
        u.X(new b(this), 0);
        return;
    }

    public final void c(@NotNull Function0<Unit> r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        com.yy.base.logger.m.l("OnAdLoadListener", "afterLoaded", new Object[0]);
        this.b = r4;
        ServiceManagerProxy.b(new a(new OnAdLoadListener$afterLoaded$1(this)));
    }
}
