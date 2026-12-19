package com.yy.framework.core.ui.svga;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.opensource.svgaplayer.z;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
final class SvgaLoaderInner$load$4$task$1 extends Lambda implements Function1<com.yy.framework.core.ui.svga.request.d, Unit> {
    final /* synthetic */ Ref$ObjectRef<String> $cacheKey;
    final /* synthetic */ f $params;

    public static final class a implements com.yy.framework.core.ui.svga.request.d.b {
        final /* synthetic */ Ref$ObjectRef<String> a;

        a(Ref$ObjectRef<String> r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.request.d.b
        public void a(@NotNull z r1, @NotNull String r2, int r3, int r4, long r5, boolean r7) {
            Intrinsics.checkNotNullParameter(r1, "videoEntity");
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
            if (SvgaLoaderInner.f().b() == true) goto L5;
            return;
        L5:
            if (com.opensource.svgaplayer.d.n() == true) goto L9;
            SvgaLoaderInner.d(SvgaLoaderInner.a).b(this.a.element, r1);
            return;
        }

        @Override // com.yy.framework.core.ui.svga.request.d.b
        public void b(@NotNull String r1, int r2, int r3, long r4, boolean r6) {
            com.yy.framework.core.ui.svga.request.d.b.a.a(this, r1, r2, r3, r4, r6);
        }
    }

    SvgaLoaderInner$load$4$task$1(f r1, Ref$ObjectRef<String> r2) {
        this.$params = r1;
        this.$cacheKey = r2;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(com.yy.framework.core.ui.svga.request.d r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull com.yy.framework.core.ui.svga.request.d r3) {
        Intrinsics.checkNotNullParameter(r3, "it");
        r3.A(SvgaLoaderInner.f().f());
        r3.C(this.$params.m);
        r3.B(SvgaLoaderInner.a.p());
        r3.z(new a(this.$cacheKey));
    }
}
