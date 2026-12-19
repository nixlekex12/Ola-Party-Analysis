package com.yy.hiyo.channel.component.publicscreen.biz;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.squareup.wire.AndroidMessage;
import com.yy.base.logger.m;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.mgr.GetMemberWelcomeTextReq;
import net.ihago.channel.srv.mgr.GetMemberWelcomeTextRes;
import net.ihago.channel.srv.mgr.GetNewMemberImagesReq;
import net.ihago.channel.srv.mgr.GetNewMemberImagesRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    @NotNull
    public static final a a = null;

    @NotNull
    private static final List<String> b = null;

    @NotNull
    private static final List<String> c = null;
    private static int d;

    @NotNull
    private static String e;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.publicscreen.biz.a$a, reason: collision with other inner class name */
    public static final class C1336a extends k<GetNewMemberImagesRes> {
        final /* synthetic */ com.yy.base.callback.a<List<String>> g;

        C1336a(com.yy.base.callback.a<List<String>> r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetNewMemberImagesRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            m.l("ChannelGreetHelper", "onError,[reason" + r3 + ", code:" + r4 + "] ", new Object[0]);
            this.g.onResponse(a.a());
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetNewMemberImagesRes) r1, r2, r4);
        }

        public void x(@NotNull GetNewMemberImagesRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            super.w(r2, r3, r5);
            m.l("ChannelGreetHelper", "onResponse,count:" + r2.urls.size() + " url:" + r2.urls, new Object[0]);
            a.a().clear();
            List r4 = a.a();
            List<String> r6 = r2.urls;
            Intrinsics.checkNotNullExpressionValue(r6, "message.urls");
            r4.addAll(r6);
            this.g.onResponse(a.a());
        }
    }

    public static final class b extends k<GetMemberWelcomeTextRes> {
        final /* synthetic */ com.yy.base.callback.a<List<String>> g;

        b(com.yy.base.callback.a<List<String>> r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetMemberWelcomeTextRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            m.l("ChannelGreetHelper", "onError,[reason" + r3 + ", code:" + r4 + "] ", new Object[0]);
            this.g.onResponse(a.b());
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetMemberWelcomeTextRes) r1, r2, r4);
        }

        public void x(@NotNull GetMemberWelcomeTextRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            super.w(r2, r3, r5);
            m.l("ChannelGreetHelper", "onResponse,count:" + r2.texts.size() + " url:" + r2.texts, new Object[0]);
            a.b().clear();
            List r4 = a.b();
            List<String> r6 = r2.texts;
            Intrinsics.checkNotNullExpressionValue(r6, "message.texts");
            r4.addAll(r6);
            this.g.onResponse(a.b());
        }
    }

    static {
        a = new a();
        b = new ArrayList();
        c = new ArrayList();
        e = "";
    }

    private a() {
    }

    public static final /* synthetic */ List a() {
        return c;
    }

    public static final /* synthetic */ List b() {
        return b;
    }

    @NotNull
    public final String c() {
        List<String> r0 = b;
        if (r0.isEmpty() == false) goto L6;
        return "";
    L6:
        int r1 = r0.size();
        int r2 = d;
        d = r2 + 1;
        int r3 = r2 % r1;
        if (r3 >= r1) goto L9;
        if (r3 < 0) goto L9;
    L10:
        e = r0.get(r3);
        return ' ' + e;
    L9:
        r3 = 0;
        goto L10
    }

    public final void d(@NotNull String r3, @NotNull com.yy.base.callback.a<List<String>> r4) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        Intrinsics.checkNotNullParameter(r4, "callback");
        List<String> r0 = c;
        if ((!r0.isEmpty()) == false) goto L5;
        r4.onResponse(r0);
        return;
    L5:
        r.o().M(new GetNewMemberImagesReq.Builder().cid(r3).build(), new C1336a(r4));
    }

    public final void e(@NotNull String r3, @NotNull com.yy.base.callback.a<List<String>> r4) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        Intrinsics.checkNotNullParameter(r4, "callback");
        List<String> r0 = b;
        if ((!r0.isEmpty()) == false) goto L5;
        r4.onResponse(r0);
        return;
    L5:
        r.o().M(new GetMemberWelcomeTextReq.Builder().cid(r3).build(), new b(r4));
    }
}
