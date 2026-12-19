package com.yy.hiyo.channel.service.recommend;

import android.net.Uri;
import com.yy.appbase.deeplink.data.DeepLinkBundle;
import com.yy.appbase.deeplink.f;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.i0;
import com.yy.base.logger.m;
import com.yy.hiyo.newhome.v5.d;
import com.yy.hiyo.proto.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.api.relationchainrrec.GetRoomByDeeplinkReq;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class StrategyChannel {

    @SourceDebugExtension
    public static final class a<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.recommend.StrategyChannel$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1718a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public C1718a(Function1 r1) {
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
            r4.d(d.class, new C1718a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    @SourceDebugExtension
    public static final class b<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        @SourceDebugExtension
        public static final class a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public a(Function1 r1) {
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

        public b(Function1 r1) {
            this.a = r1;
        }

        public final void a(c0 r4) {
            r4.d(i0.class, new a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    public StrategyChannel() {
    }

    public static final /* synthetic */ void a(StrategyChannel r0, Uri r1, String r2, Object r3) {
        r0.c(r1, r2, r3);
    }

    public static final /* synthetic */ void b(StrategyChannel r0, Uri r1) {
        r0.d(r1);
    }

    private final void c(Uri r3, String r4, Object r5) {
        DeepLinkBundle r0 = null;
    L8:
        e = move-exception;
        m.c("StrategyChannel", "reportConsumeDeeplinkRoom failed", e, new Object[0]);
        return;
    L4:
        if ((r5 instanceof DeepLinkBundle) == false) goto L6;
        r0 = (DeepLinkBundle) r5;     // Catch: Exception -> L8
    L6:
        f.e(r3, r4, r0);     // Catch: Exception -> L8
    }

    private final void d(Uri r7) {
        final String r0 = "";
        boolean r1 = false;
        String r8 = r7.getQueryParameter("fallbackDeepLink");     // Catch: Exception -> L7
        if (r8 == null) goto L10;
        r0 = r8;
    L10:
        if (r0.length() != 0) goto L12;
        r1 = true;
    L12:
        if (r1 == false) goto L14;
        com.yy.base.callback.a r2 = new a(StrategyChannel$toFallbackUri$1.INSTANCE);
    L15:
        ServiceManagerProxy.b(r2);
        return;
    L14:
        r2 = new b(new StrategyChannel$toFallbackUri$2(r0));
    L7:
        e = move-exception;
        m.c("StrategyChannel", "uri %s", e, new Object[]{r7});
        goto L10
    }

    public final void e(@NotNull final Uri r5, @Nullable final Object r6) {
        Intrinsics.checkNotNullParameter(r5, "uri");
        final String r0 = r5.toString();
        Intrinsics.checkNotNullExpressionValue(r0, "uri.toString()");
        m.l("StrategyChannel", "toStrategyChannel " + r0 + ", extendParam: " + r6, new Object[0]);
        GetRoomByDeeplinkReq.Builder r1 = new GetRoomByDeeplinkReq.Builder().deeplink_url(r0);
        if ((r6 instanceof DeepLinkBundle) == false) goto L5;
        DeepLinkBundle r2 = (DeepLinkBundle) r6;
    L6:
        if (r2 == null) goto L8;
        r1.campaign(r2.getCampaign());
        r1.media_source(r2.getMediaSource());
        r1.group(r2.getAdgroup());
    L8:
        r.o().H(r1.build(), new StrategyChannel$toStrategyChannel$2(r0, r5, this, r6));
        return;
    L5:
        r2 = null;
        goto L6
    }
}
