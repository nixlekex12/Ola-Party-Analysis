package com.yy.hiyo.app.deeplink;

import android.net.Uri;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.GrowthConfig;
import com.yy.appbase.unifyconfig.config.a3;
import com.yy.appbase.unifyconfig.config.q8;
import com.yy.base.utils.p1;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class CampaignDpHandler implements t {

    @NotNull
    private final String a;

    @NotNull
    private final CopyOnWriteArrayList<Runnable> b;

    public static final class a implements com.yy.appbase.unifyconfig.e<GrowthConfig> {
        final /* synthetic */ CampaignDpHandler a;
        final /* synthetic */ m b;

        a(CampaignDpHandler r1, m r2) {
            this.a = r1;
            this.b = r2;
        }

        public void a(@Nullable GrowthConfig r3) {
            if (r3 == null) goto L5;
            UnifyConfig.INSTANCE.unregisterListener(BssCode.GROWTH, this);
            boolean r4 = r3.getBoolValue("google_s2s_use_proto", true);
            this.b.a(r4);
            return;
        }

        @Override // com.yy.appbase.unifyconfig.e
        public /* bridge */ /* synthetic */ void le(com.yy.appbase.unifyconfig.config.a r1) {
            a((GrowthConfig) r1);
        }
    }

    public static final class b implements com.yy.appbase.unifyconfig.e<q8> {
        final /* synthetic */ String a;
        final /* synthetic */ CampaignDpHandler b;
        final /* synthetic */ g c;

        b(String r1, CampaignDpHandler r2, g r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public void a(@Nullable q8 r8) {
            if (r8 == null) goto L5;
            UnifyConfig.INSTANCE.unregisterListener(BssCode.PACKAGE_CHANNEL_DEEP_LINK, this);
            String r2 = r8.getStringValue(this.a);
            CampaignDpHandler.q(this.b, r2, this.c, null, 4, null);
            return;
        }

        @Override // com.yy.appbase.unifyconfig.e
        public /* bridge */ /* synthetic */ void le(com.yy.appbase.unifyconfig.config.a r1) {
            a((q8) r1);
        }
    }

    public static final class c implements com.yy.appbase.unifyconfig.e<a3> {
        final /* synthetic */ String a;
        final /* synthetic */ CampaignDpHandler b;
        final /* synthetic */ g c;

        c(String r1, CampaignDpHandler r2, g r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public void a(@Nullable a3 r4) {
            if (r4 == null) goto L14;
            UnifyConfig.INSTANCE.unregisterListener(BssCode.CAMPAIGN_DP, this);
            a3.b r5 = r4.a(this.a);
            CampaignDpHandler r0 = this.b;
            if (r5 == null) goto L6;
            String r1 = r5.b();
        L7:
            g r2 = this.c;
            if (r5 == null) goto L11;
            String r6 = r5.c();
            if (r6 == null) goto L11;
        L12:
            CampaignDpHandler.d(r0, r1, r2, r6);
            return;
        L11:
            r6 = "";
            goto L12
        L6:
            r1 = null;
            goto L7
        }

        @Override // com.yy.appbase.unifyconfig.e
        public /* bridge */ /* synthetic */ void le(com.yy.appbase.unifyconfig.config.a r1) {
            a((a3) r1);
        }
    }

    public CampaignDpHandler() {
        this.a = "CampaignDpHandler";
        this.b = new CopyOnWriteArrayList();
        if (n() == true) goto L6;
        z.i().p(com.yy.framework.core.e.g, this);
        return;
    }

    public static /* synthetic */ void a(CampaignDpHandler r0, m r1) {
        f(r0, r1);
    }

    public static /* synthetic */ void b(CampaignDpHandler r0, String r1, g r2) {
        k(r0, r1, r2);
    }

    public static /* synthetic */ void c(CampaignDpHandler r0, String r1, g r2) {
        i(r0, r1, r2);
    }

    public static final /* synthetic */ void d(CampaignDpHandler r0, String r1, g r2, String r3) {
        r0.p(r1, r2, r3);
    }

    private static final void f(CampaignDpHandler r1, m r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$callback");
        r1.g(r2);
    }

    private final void g(m r4) {
        UnifyConfig.INSTANCE.registerListener(BssCode.GROWTH, new a(this, r4));
    }

    private static final void i(CampaignDpHandler r1, String r2, g r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$channelId");
        r1.l(r2, r3);
    }

    private static final void k(CampaignDpHandler r1, String r2, g r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$dpId");
        r1.m(r2, r3);
    }

    private final void l(String r8, g r9) {
        com.yy.base.logger.m.l(this.a, "findDpForChannelIdInner channelId: %s", new Object[]{r8});
        if (p1.E(r8) == false) goto L6;
        s(this, null, r9, null, 4, null);
        return;
    L6:
        UnifyConfig.INSTANCE.registerListener(BssCode.PACKAGE_CHANNEL_DEEP_LINK, new b(r8, this, r9));
    }

    private final void m(String r4, g r5) {
        com.yy.base.logger.m.l(this.a, "findDpForDpIdInner dpId: %s", new Object[]{r4});
        if (p1.E(r4) == false) goto L7;
        if (r5 == null) goto L9;
        r5.a(null, "");
        return;
    L9:
        return;
    L7:
        UnifyConfig.INSTANCE.registerListener(BssCode.CAMPAIGN_DP, new c(r4, this, r5));
    }

    private final boolean n() {
        return ServiceManagerProxy.e();
    }

    private final void o() {
        com.yy.base.logger.m.l(this.a, "handlePendingTask size: %d", new Object[]{Integer.valueOf(this.b.size())});
        if ((!this.b.isEmpty()) == false) goto L8;
        Iterator<T> r0 = this.b.iterator();
    L6:
        if (r0.hasNext() == false) goto L10;
        ((Runnable) r0.next()).run();
        goto L6
    L10:
        return;
    }

    private final void p(String r9, g r10, String r11) {
        boolean r1 = true;
        com.yy.base.logger.m.l(this.a, "parseUri uriStr: %s", new Object[]{r9});
        if (r9 != null) goto L5;
    L8:
        if (r1 == false) goto L10;
        s(this, null, r10, null, 4, null);
        return;
    L10:
        r(Uri.parse(r9), r10, r11);
        return;
    L5:
        if (r9.length() == 0) goto L8;
        r1 = false;
        goto L8
    }

    static /* synthetic */ void q(CampaignDpHandler r0, String r1, g r2, String r3, int r4, Object r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = "";
    L5:
        r0.p(r1, r2, r3);
    }

    private final void r(final Uri r2, final g r3, final String r4) {
        com.yy.weight.extensions.k.w(this, new CampaignDpHandler$responseResult$1(r3, r2, r4));
    }

    static /* synthetic */ void s(CampaignDpHandler r0, Uri r1, g r2, String r3, int r4, Object r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = "";
    L5:
        r0.r(r1, r2, r3);
    }

    public final void e(@NotNull final m r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        if (n() == false) goto L5;
        g(r4);
        return;
    L5:
        com.yy.base.logger.m.l(this.a, "checkUseGoogleS2sOpt", new Object[0]);
        this.b.add(new com.yy.hiyo.app.deeplink.c(this, r4));
    }

    public final void h(@NotNull final String r4, @Nullable final g r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CHANNEL_ID);
        if (n() == false) goto L5;
        l(r4, r5);
        return;
    L5:
        com.yy.base.logger.m.l(this.a, "findDeeplinkForChannel not init channelId: %s", new Object[]{r4});
        this.b.add(new com.yy.hiyo.app.deeplink.b(this, r4, r5));
    }

    public final void j(@NotNull final String r4, @Nullable final g r5) {
        Intrinsics.checkNotNullParameter(r4, "dpId");
        if (n() == false) goto L5;
        m(r4, r5);
        return;
    L5:
        com.yy.base.logger.m.l(this.a, "findDeeplinkForDpId not init dpId: %s", new Object[]{r4});
        this.b.add(new com.yy.hiyo.app.deeplink.a(this, r4, r5));
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.a != com.yy.framework.core.e.g) goto L8;
        com.yy.base.logger.m.l(this.a, "N_SERVICE_INIT_FINISHED", new Object[0]);
        o();
        return;
    }
}
