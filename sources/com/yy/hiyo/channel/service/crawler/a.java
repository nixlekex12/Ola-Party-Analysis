package com.yy.hiyo.channel.service.crawler;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.bean.v;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.base.service.k0;
import com.yy.hiyo.proto.callback.d;
import com.yy.hiyo.proto.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.official.srv.group.GetGroupInfoByGidReq;
import net.ihago.official.srv.group.GetGroupInfoByGidRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends com.yy.hiyo.channel.service.a implements k0 {

    @NotNull
    public static final C1680a f = null;

    @Nullable
    private v d;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.service.crawler.a$a, reason: collision with other inner class name */
    public static final class C1680a {
        private C1680a() {
        }

        public /* synthetic */ C1680a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends d<GetGroupInfoByGidRes> {
        final /* synthetic */ String d;
        final /* synthetic */ a f;
        final /* synthetic */ com.yy.base.callback.a<v> g;

        b(String r1, a r2, com.yy.base.callback.a<v> r3) {
            this.d = r1;
            this.f = r2;
            this.g = r3;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, @Nullable String r3, int r4) {
            m.d("CrawlerService", "getCrawlerGroup error, code: " + r4, new Object[0]);
            com.yy.base.callback.a<v> r5 = this.g;
            if (r5 == null) goto L5;
            r5.onResponse(null);
        L5:
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            m.d("CrawlerService", "getCrawlerGroup time out", new Object[0]);
            com.yy.base.callback.a<v> r0 = this.g;
            if (r0 == null) goto L5;
            r0.onResponse(null);
        L5:
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetGroupInfoByGidRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull GetGroupInfoByGidRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            super.l(r3, r4, r6);
            if (r.u(r4) == false) goto L7;
            v r5 = new v();
            String r7 = this.d;
            Intrinsics.e(r7);
            r5.f(r7);
            r5.h(r3.theme_id);
            r5.i(r3.theme_name);
            r5.g(r3.avatar);
            r5.j(r3.top_bg);
            r5.e(r3.bottom_bg);
            r5.d(r3.bg_url);
            a.Th(this.f, r5);
            m.l("CrawlerService", "getCrawlerGroup " + a.Nh(this.f), new Object[0]);
            com.yy.base.callback.a<v> r8 = this.g;
            if (r8 == null) goto L12;
            v r9 = a.Nh(this.f);
        L10:
            r8.onResponse(r9);
            return;
        L12:
            return;
        L7:
            m.l("CrawlerService", "getCrawlerGroup code: " + r4, new Object[0]);
            r8 = this.g;
            if (r8 == null) goto L13;
            r9 = null;
            goto L10
        }
    }

    static {
        f = new C1680a(null);
    }

    public a(@NotNull j r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        super(r2);
    }

    public static final /* synthetic */ v Nh(a r0) {
        return r0.d;
    }

    public static final /* synthetic */ void Th(a r0, v r1) {
        r0.d = r1;
    }

    private final void Wh(String r4, com.yy.base.callback.a<v> r5) {
        GetGroupInfoByGidReq r0 = new GetGroupInfoByGidReq.Builder().group_id(r4).build();
        r.o().M(r0, new b(r4, this, r5));
    }

    @Override // com.yy.hiyo.channel.base.service.k0
    public void R0(@Nullable String r4, @Nullable com.yy.base.callback.a<v> r5, boolean r6) {
        m.l("CrawlerService", "getCrawlerGroup cid: " + r4, new Object[0]);
        if (com.yy.base.utils.r.e(r4) == false) goto L7;
        if (r5 == null) goto L15;
        r5.onResponse(null);
        return;
    L15:
        return;
    L7:
        if (r6 == true) goto L13;
        v r7 = this.d;
        if (r7 == null) goto L13;
        if (r5 == null) goto L16;
        r5.onResponse(r7);
        return;
    L16:
        return;
    L13:
        Wh(r4, r5);
    }
}
