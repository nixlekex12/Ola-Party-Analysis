package com.yy.appbase.deeplink;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.hiyo.grace.v1;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.http.HttpUtil;
import com.yy.appbase.http.INetRespCallback;
import com.yy.base.logger.m;
import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.d1;
import com.yy.base.utils.g1;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.t1;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.j0;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.room.srv.follow.InviteReq;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class DeepLinkReportManager implements t {

    @NotNull
    public static final DeepLinkReportManager a = null;

    @Nullable
    private static volatile SharedPreferences b;

    @NotNull
    private static final j c = null;

    @DontProguardClass
    public static final class RelationParam {
        private boolean old;
        private long uid;

        @Nullable
        private String url;

        public RelationParam() {
        }

        public final boolean getOld() {
            return this.old;
        }

        public final long getUid() {
            return this.uid;
        }

        @Nullable
        public final String getUrl() {
            return this.url;
        }

        public final void setOld(boolean r1) {
            this.old = r1;
        }

        public final void setUid(long r1) {
            this.uid = r1;
        }

        public final void setUrl(@Nullable String r1) {
            this.url = r1;
        }
    }

    @SourceDebugExtension
    public static final class a implements INetRespCallback<Object> {
        final /* synthetic */ long a;
        final /* synthetic */ String b;

        a(long r1, String r3) {
            this.a = r1;
            this.b = r3;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ long getCacheEffectiveTime() {
            return com.yy.appbase.http.f.a(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ v1 getRetryStrategy() {
            return com.yy.appbase.http.f.b(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public boolean needToken() {
            return false;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onError(@Nullable com.hiyo.grace.g<?> r1, @Nullable Exception r2, int r3) {
            m.d("DeepLinkReportManager", "checkReport onError uid: %d", new Object[]{Long.valueOf(this.a)});
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(@Nullable String r1, @Nullable BaseResponseBean<Object> r2, int r3) {
            m.l("DeepLinkReportManager", "checkReport onResponse uid: %d", new Object[]{Long.valueOf(this.a)});
            DeepLinkReportManager r4 = DeepLinkReportManager.a;
            DeepLinkReportManager.a(r4, this.a);
            SharedPreferences r5 = r4.e();
            String r6 = this.b;
            SharedPreferences.Editor r7 = r5.edit();
            Intrinsics.checkNotNullExpressionValue(r7, "editor");
            r7.putString("key_dp_report_last", r6);
            r7.apply();
        }
    }

    public static final class b implements INetRespCallback<Object> {
        b() {
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ long getCacheEffectiveTime() {
            return com.yy.appbase.http.f.a(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ v1 getRetryStrategy() {
            return com.yy.appbase.http.f.b(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ boolean needToken() {
            return com.yy.appbase.http.f.c(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onError(@NotNull com.hiyo.grace.g<?> r1, @NotNull Exception r2, int r3) {
            Intrinsics.checkNotNullParameter(r1, "call");
            Intrinsics.checkNotNullParameter(r2, "e");
            m.e("DeepLinkReportManager", r2);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(@NotNull String r1, @NotNull BaseResponseBean<Object> r2, int r3) {
            Intrinsics.checkNotNullParameter(r1, "response");
            Intrinsics.checkNotNullParameter(r2, "res");
            m.l("DeepLinkReportManager", r1, new Object[0]);
        }
    }

    public static final class c implements INetRespCallback<Object> {
        c() {
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ long getCacheEffectiveTime() {
            return com.yy.appbase.http.f.a(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ v1 getRetryStrategy() {
            return com.yy.appbase.http.f.b(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ boolean needToken() {
            return com.yy.appbase.http.f.c(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onError(@NotNull com.hiyo.grace.g<?> r2, @NotNull Exception r3, int r4) {
            Intrinsics.checkNotNullParameter(r2, "call");
            Intrinsics.checkNotNullParameter(r3, "e");
            m.c("DeepLinkReportManager", "reportWhatsAppStickerInvite ex: %s", r3, new Object[0]);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(@NotNull String r1, @NotNull BaseResponseBean<Object> r2, int r3) {
            Intrinsics.checkNotNullParameter(r1, "response");
            Intrinsics.checkNotNullParameter(r2, "res");
            m.l("DeepLinkReportManager", "reportWhatsAppStickerInvite suc: %s", new Object[]{r1});
        }
    }

    static {
        DeepLinkReportManager r0 = new DeepLinkReportManager();
        a = r0;
        c = k.b(DeepLinkReportManager$relationRpcService$2.INSTANCE);
        boolean r3 = true;
        if (com.yy.appbase.account.b.n() > 0) goto L5;
        z.i().p(com.yy.framework.core.e.q, r0);
        boolean r1 = false;
    L7:
        if (com.yy.base.g.o == true) goto L9;
        z.i().p(com.yy.framework.core.e.h, r0);
        r3 = false;
    L9:
        if (r1 == false) goto L13;
        if (r3 == false) goto L14;
        r0.b();
        return;
    L14:
        return;
    L13:
        return;
    L5:
        r1 = true;
        goto L7
    }

    private DeepLinkReportManager() {
    }

    public static final /* synthetic */ void a(DeepLinkReportManager r0, long r1) {
        r0.f(r1);
    }

    private final void b() {
        if (com.yy.appbase.account.b.n() > 0) goto L5;
        return;
    L5:
        if (com.yy.base.g.o == false) goto L16;
        long r0 = com.yy.appbase.account.b.n();
        Map<String, String> r2 = c(r0);
        if (r.g(r2) == true) goto L13;
        m.l("DeepLinkReportManager", "checkReport uid: %d, param: %s", new Object[]{Long.valueOf(r0), r2});
        if (r2 == null) goto L11;
        String r3 = r2.get("deeplink");
    L12:
        String r5 = UriProvider.P0();
        Intrinsics.e(r2);
        HttpUtil.httpReq(r5, j0.v(r2), 1, new a(r0, r3));
        return;
    L11:
        r3 = null;
        goto L12
    L13:
        m.l("DeepLinkReportManager", "checkReport param is empty", new Object[0]);
        return;
    }

    private final Map<String, String> c(long r6) {
        String r2 = "";
        String r0 = e().getString("key_dp_report_last", "");
        String r1 = e().getString("key_dp_report" + r6, "");
        if (TextUtils.isEmpty(r1) == false) goto L6;
        r6 = 0;
        r1 = e().getString("key_dp_report0", "");
    L6:
        if (TextUtils.isEmpty(r1) == false) goto L8;
        return null;
    L8:
        if (Intrinsics.c(r1, r0) == false) goto L11;
        m.l("DeepLinkReportManager", "dp == lastDp : %s", new Object[]{r0});
        return null;
    L11:
        String r3 = d1.o("key_dp_report_source" + r6);
        String r7 = d1.o("key_dp_report_campaign" + r6);
        LinkedHashMap r8 = new LinkedHashMap();
        if (r1 == null) goto L15;
        r2 = r1;
    L15:
        r8.put("deeplink", r2);
        Intrinsics.checkNotNullExpressionValue(r3, "source");
        r8.put("channel", r3);
        Intrinsics.checkNotNullExpressionValue(r7, "campaign");
        r8.put("campaign", r7);
        return r8;
    }

    private final net.ihago.room.srv.follow.a d() {
        return (net.ihago.room.srv.follow.a) c.getValue();
    }

    private final void f(long r4) {
        m.l("DeepLinkReportManager", "removeDeeplink uid: %d", new Object[]{Long.valueOf(r4)});
        SharedPreferences.Editor r0 = e().edit();
        Intrinsics.checkNotNullExpressionValue(r0, "editor");
        r0.remove("key_dp_report0");
        r0.apply();
        SharedPreferences.Editor r1 = e().edit();
        Intrinsics.checkNotNullExpressionValue(r1, "editor");
        r1.remove("key_dp_report" + r4);
        r1.apply();
        d1.t("key_dp_report_source0");
        d1.t("key_dp_report_campaign0");
        d1.t("key_dp_report_source" + r4);
        d1.t("key_dp_report_campaign" + r4);
    }

    @NotNull
    public final SharedPreferences e() {
        if (b != null) goto L14;
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L6:
        if (b != null) goto L8;
        g1 r0 = g1.a;     // Catch: Throwable -> L11
        Context r1 = com.yy.base.g.b;     // Catch: Throwable -> L11
        Intrinsics.checkNotNullExpressionValue(r1, "sApplicationContext");     // Catch: Throwable -> L11
        b = r0.e(r1, "reportdeeplink", 0);     // Catch: Throwable -> L11
    L8:
        Unit r2 = Unit.a;     // Catch: Throwable -> L11
        monitor-exit(this);
    L14:
        SharedPreferences r3 = b;
        Intrinsics.e(r3);
        return r3;
    }

    public final void g(@NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "uri");
        m.l("DeepLinkReportManager", "report uri: %s", new Object[]{r6});
        long r2 = 0;
        if (com.yy.appbase.account.b.n() <= 0) goto L5;
        r2 = com.yy.appbase.account.b.n();
    L5:
        SharedPreferences.Editor r0 = e().edit();
        Intrinsics.checkNotNullExpressionValue(r0, "editor");
        r0.putString("key_dp_report" + r2, r6);
        r0.apply();
        b();
    }

    public final void h(@Nullable String r8) {
        if (r8 != null) goto L4;
    L7:
        boolean r0 = true;
    L8:
        if (r0 == false) goto L10;
        return;
    L10:
        HttpUtil.INSTANCE.httpReqEx(UriProvider.m0 + "?inviteCode=" + r8, null, null, 2, new b());
        return;
    L4:
        if (r8.length() == 0) goto L7;
        r0 = false;
        goto L8
    }

    public final void i(@Nullable String r6, @Nullable String r7, boolean r8) {
        boolean r0 = false;
        if (r6 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == false) goto L11;
        return;
    L11:
        InviteReq.Builder r3 = new InviteReq.Builder();
        r3.uid = p1.P(r6);
        if (r7 != null) goto L14;
    L15:
        r0 = true;
    L16:
        if (r0 == true) goto L18;
        r3.url = t1.t(r7);
    L18:
        r3.old = r8;
        InviteReq r9 = r3.build();
        net.ihago.room.srv.follow.a r10 = d();
        Intrinsics.checkNotNullExpressionValue(r9, HiAnalyticsConstant.Direction.REQUEST);
        r10.c(r9).a().a(DeepLinkReportManager$reportRelationship$1.INSTANCE).a(DeepLinkReportManager$reportRelationship$2.INSTANCE);
        return;
    L14:
        if (r7.length() != 0) goto L16;
    L5:
        if (r6.length() == 0) goto L8;
        r2 = false;
        goto L9
    }

    public final void j(@Nullable String r4, @Nullable String r5, @Nullable String r6) {
        if (Intrinsics.c("whatsAppSticker", r4) == false) goto L13;
        boolean r0 = false;
        m.l("DeepLinkReportManager", "reportWhatsAppStickerInvite inviteUid: %s ", new Object[]{r5});
        if (r5 != null) goto L7;
    L8:
        r0 = true;
    L9:
        if (r0 == false) goto L11;
        return;
    L11:
        String r7 = t1.t("{\"shareUid\":" + r5 + '}');
        Intrinsics.checkNotNullExpressionValue(r7, "urlEncoderEncode(data)");
        HttpUtil.httpReq(UriProvider.B1() + "?data=" + r7, null, 1, new c());
        return;
    L7:
        if (r5.length() != 0) goto L9;
    }

    public final void k(@Nullable String r6, @Nullable String r7) {
        long r2 = 0;
        if (com.yy.appbase.account.b.n() <= 0) goto L5;
        r2 = com.yy.appbase.account.b.n();
    L5:
        String r0 = "key_dp_report_source" + r2;
        if (r6 != null) goto L8;
        r6 = "";
    L8:
        d1.y(r0, r6);
        String r8 = "key_dp_report_campaign" + r2;
        if (r7 != null) goto L11;
        String r3 = "";
    L12:
        d1.y(r8, r3);
        if (r7 != null) goto L15;
        r7 = "";
    L15:
        d1.y("key_dp_report_campaign", r7);
        return;
    L11:
        r3 = r7;
        goto L12
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r2) {
        if (r2 == null) goto L9;
        int r3 = r2.a;
        if (r3 != com.yy.framework.core.e.h) goto L7;
    L5:
        a.b();
        return;
    L7:
        if (r3 == com.yy.framework.core.e.q) goto L5;
        return;
    }
}
