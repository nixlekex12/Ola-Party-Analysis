package com.yy.hiyo.newchannellist.internal;

import android.net.Uri;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.base.service.c0;
import com.yy.hiyo.newchannellist.ListTab;
import com.yy.hiyo.newchannellist.m;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class InnerDeepLinkService implements com.yy.hiyo.newchannellist.internal.a {

    @NotNull
    private final Set<String> a;

    @Nullable
    private d b;

    /* JADX INFO: renamed from: com.yy.hiyo.newchannellist.internal.InnerDeepLinkService$1, reason: invalid class name */
    static final class AnonymousClass1 extends Lambda implements Function1<c0, Unit> {
        final /* synthetic */ InnerDeepLinkService this$0;

        AnonymousClass1(InnerDeepLinkService r1) {
            this.this$0 = r1;
            super(1);
        }

        public static /* synthetic */ void a(InnerDeepLinkService r0, String r1) {
            invoke$lambda$0(r0, r1);
        }

        private static final void invoke$lambda$0(InnerDeepLinkService r1, String r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullExpressionValue(r2, "uri");
            InnerDeepLinkService.b(r1, r2);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(c0 r1) {
            invoke2(r1);
            return Unit.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull c0 r3) {
            Intrinsics.checkNotNullParameter(r3, "$this$serviceOf");
            final InnerDeepLinkService r0 = this.this$0;
            r3.UG(new b(r0));
        }
    }

    @SourceDebugExtension
    public static final class a<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        /* JADX INFO: renamed from: com.yy.hiyo.newchannellist.internal.InnerDeepLinkService$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C2182a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public C2182a(Function1 r1) {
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

        public final void a(com.yy.appbase.service.c0 r4) {
            r4.d(c0.class, new C2182a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((com.yy.appbase.service.c0) r1);
        }
    }

    public InnerDeepLinkService() {
        this.a = new LinkedHashSet();
        ServiceManagerProxy.b(new a(new AnonymousClass1(this)));
    }

    public static final /* synthetic */ void b(InnerDeepLinkService r0, String r1) {
        r0.f(r1);
    }

    public static final /* synthetic */ d c(InnerDeepLinkService r0) {
        return r0.b;
    }

    public static final /* synthetic */ void d(InnerDeepLinkService r0, String r1, ListTab r2, m r3) {
        r0.h(r1, r2, r3);
    }

    public static final /* synthetic */ void e(InnerDeepLinkService r0, d r1) {
        r0.b = r1;
    }

    private final void f(final String r5) {
    L11:
        e = move-exception;
        com.yy.base.logger.m.e("InnerDeepLinkService", e);
        return;
    L3:
        if (h.P(r5, com.yy.base.env.a.a() + "channel/radioList", false, 2, null) == true) goto L5;
        return;
    L5:
        if (Intrinsics.c(Uri.parse(r5).getQueryParameter("type"), "room") == false) goto L17;
        d r0 = this.b;     // Catch: Exception -> L11
        if (r0 == null) goto L9;
        r0.b();     // Catch: Exception -> L11
    L9:
        this.b = new d(new InnerDeepLinkService$checkJumpLive$1(this, r5));     // Catch: Exception -> L11
        return;
    }

    private final void h(String r12, ListTab r13, m r14) {
        boolean r1 = false;
        com.yy.base.logger.m.l("InnerDeepLinkService", "openLiveRoom " + r14 + ", " + r12, new Object[0]);
        if (r12.length() <= 0) goto L5;
        r1 = true;
    L5:
        if (r1 == true) goto L7;
        return;
    L7:
        if (this.a.contains(r12) == true) goto L11;
        this.a.add(r12);
        com.yy.hiyo.newchannellist.h.a.a((com.yy.hiyo.newchannellist.h) ServiceManagerProxy.getService(com.yy.hiyo.newchannellist.h.class), r14, 0, r13.getTabId(), r13.getCatId(), r12, null, 32, null);
        return;
    }
}
