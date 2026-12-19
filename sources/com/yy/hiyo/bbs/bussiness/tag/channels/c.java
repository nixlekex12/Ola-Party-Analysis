package com.yy.hiyo.bbs.bussiness.tag.channels;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.callback.a0;
import com.yy.appbase.service.callback.z;
import com.yy.hiyo.bbs.bussiness.tag.bean.u;
import com.yy.hiyo.bbs.bussiness.tag.bean.v;
import common.Page;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.bbs.srv.mgr.Channel;
import net.ihago.bbs.srv.mgr.GetTagChannelsReq;
import net.ihago.bbs.srv.mgr.GetTagChannelsRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class c {

    @NotNull
    public static final c a = null;

    @SourceDebugExtension
    public static final class a implements a0 {
        final /* synthetic */ GetTagChannelsRes a;
        final /* synthetic */ com.yy.appbase.common.f<u<com.yy.hiyo.bbs.bussiness.tag.bean.i>> b;
        final /* synthetic */ u<com.yy.hiyo.bbs.bussiness.tag.bean.i> c;
        final /* synthetic */ List<com.yy.hiyo.bbs.bussiness.tag.bean.i> d;

        a(GetTagChannelsRes r1, com.yy.appbase.common.f<u<com.yy.hiyo.bbs.bussiness.tag.bean.i>> r2, u<com.yy.hiyo.bbs.bussiness.tag.bean.i> r3, List<com.yy.hiyo.bbs.bussiness.tag.bean.i> r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r5, @Nullable String r6, @Nullable String r7) {
            int r8 = 0;
            com.yy.base.logger.m.d("BbsChannelsGroupService", "fetchChannelCreatorInfo error, " + r6, new Object[0]);
            List<Channel> r9 = this.a.channels;
            Intrinsics.checkNotNullExpressionValue(r9, "message.channels");
            List<com.yy.hiyo.bbs.bussiness.tag.bean.i> r10 = this.d;
            Iterator<T> r11 = r9.iterator();
        L4:
            if (r11.hasNext() == false) goto L9;
            Object r0 = r11.next();
            int r1 = r8 + 1;
            if (r8 >= 0) goto L8;
            r.v();
        L8:
            Channel r2 = (Channel) r0;
            com.yy.hiyo.bbs.bussiness.common.r r3 = com.yy.hiyo.bbs.bussiness.common.r.a;
            Intrinsics.checkNotNullExpressionValue(r2, "channel");
            com.yy.hiyo.bbs.bussiness.tag.bean.i r4 = r3.k(r2, null);
            r4.setColor(com.yy.appbase.recommend.data.a.a.d(r8));
            r10.add(r4);
            r8 = r1;
            goto L4
        L9:
            com.yy.appbase.common.f<u<com.yy.hiyo.bbs.bussiness.tag.bean.i>> r12 = this.b;
            if (r12 == null) goto L16;
            r12.onSuccess(this.c);
            return;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r7, @Nullable List<UserInfoKS> r8) {
            int r9 = 0;
            com.yy.base.logger.m.l("BbsChannelsGroupService", "fetchChannelCreatorInfo success", new Object[0]);
            if (r8 == null) goto L15;
            LinkedHashMap r1 = new LinkedHashMap(kotlin.ranges.l.c(j0.d(r.w(r8, 10)), 16));
            Iterator<T> r10 = r8.iterator();
        L6:
            if (r10.hasNext() == false) goto L8;
            UserInfoKS r0 = (UserInfoKS) r10.next();
            r1.put(Long.valueOf(r0.uid), r0);
            goto L6
        L8:
            List<Channel> r11 = this.a.channels;
            Intrinsics.checkNotNullExpressionValue(r11, "message.channels");
            List<com.yy.hiyo.bbs.bussiness.tag.bean.i> r2 = this.d;
            Iterator<T> r12 = r11.iterator();
        L10:
            if (r12.hasNext() == false) goto L15;
            Object r3 = r12.next();
            int r4 = r9 + 1;
            if (r9 >= 0) goto L14;
            r.v();
        L14:
            Channel r5 = (Channel) r3;
            com.yy.hiyo.bbs.bussiness.common.r r6 = com.yy.hiyo.bbs.bussiness.common.r.a;
            Intrinsics.checkNotNullExpressionValue(r5, "channel");
            com.yy.hiyo.bbs.bussiness.tag.bean.i r13 = r6.k(r5, (UserInfoKS) r1.get(r5.cinfo.creator));
            r13.setColor(com.yy.appbase.recommend.data.a.a.d(r9));
            r2.add(r13);
            r9 = r4;
        L15:
            com.yy.appbase.common.f<u<com.yy.hiyo.bbs.bussiness.tag.bean.i>> r14 = this.b;
            if (r14 == null) goto L23;
            r14.onSuccess(this.c);
            return;
        }

        @Override // com.yy.appbase.service.callback.a0
        public /* synthetic */ int id() {
            return z.a(this);
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.k<GetTagChannelsRes> {
        final /* synthetic */ String g;
        final /* synthetic */ v h;
        final /* synthetic */ com.yy.appbase.common.f<u<com.yy.hiyo.bbs.bussiness.tag.bean.i>> i;

        b(String r1, v r2, com.yy.appbase.common.f<u<com.yy.hiyo.bbs.bussiness.tag.bean.i>> r3) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetTagChannelsRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            super.u(r4, r5);
            com.yy.base.logger.m.d("BbsChannelsGroupService", "fetchChannelsByTagId(tagId=" + this.g + ", paging=" + this.h + ") error, code=" + r5 + ", msg=" + r4, new Object[0]);
            com.yy.appbase.common.f<u<com.yy.hiyo.bbs.bussiness.tag.bean.i>> r0 = this.i;
            if (r0 == null) goto L9;
            long r1 = r5;
            if (r4 != null) goto L7;
            r4 = "";
        L7:
            r0.a(r1, r4);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetTagChannelsRes) r1, r2, r4);
        }

        public void x(@NotNull GetTagChannelsRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
            super.w(r4, r5, r7);
            com.yy.base.logger.m.l("BbsChannelsGroupService", "fetchChannelsByTagId(tagId=" + this.g + ", paging=" + this.h + ") success", new Object[0]);
            if (q(r5) == false) goto L5;
            c.a(c.a, r4, this.i);
            return;
        L5:
            com.yy.appbase.common.f<u<com.yy.hiyo.bbs.bussiness.tag.bean.i>> r6 = this.i;
            if (r6 == null) goto L12;
            if (r7 != null) goto L9;
            r7 = "";
        L9:
            r6.a(r5, r7);
            return;
        }
    }

    static {
        a = new c();
    }

    private c() {
    }

    public static final /* synthetic */ void a(c r0, GetTagChannelsRes r1, com.yy.appbase.common.f r2) {
        r0.b(r1, r2);
    }

    private final void b(GetTagChannelsRes r10, com.yy.appbase.common.f<u<com.yy.hiyo.bbs.bussiness.tag.bean.i>> r11) {
        com.yy.base.logger.m.l("BbsChannelsGroupService", "fetchChannelCreatorInfo", new Object[0]);
        com.yy.hiyo.bbs.bussiness.common.r r0 = com.yy.hiyo.bbs.bussiness.common.r.a;
        Page r1 = r10.page;
        Intrinsics.checkNotNullExpressionValue(r1, "message.page");
        v r5 = r0.r(r1);
        ArrayList r2 = new ArrayList();
        u r3 = new u(r2, r5, null, 4, null);
        List<Channel> r4 = r10.channels;
        Intrinsics.checkNotNullExpressionValue(r4, "message.channels");
        ArrayList r6 = new ArrayList(r.w(r4, 10));
        Iterator<T> r7 = r4.iterator();
    L4:
        if (r7.hasNext() == false) goto L6;
        r6.add(((Channel) r7.next()).cinfo.creator);
        goto L4
    L6:
        ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).z(r6, new a(r10, r11, r3, r2));
    }

    public final void c(@NotNull String r4, @NotNull v r5, @Nullable com.yy.appbase.common.f<u<com.yy.hiyo.bbs.bussiness.tag.bean.i>> r6) {
        Intrinsics.checkNotNullParameter(r4, "tagId");
        Intrinsics.checkNotNullParameter(r5, "paging");
        com.yy.base.logger.m.l("BbsChannelsGroupService", "fetchChannelsByTagId(tagId=" + r4 + ", paging=" + r5 + ')', new Object[0]);
        com.yy.hiyo.proto.r.o().M(new GetTagChannelsReq.Builder().tid(r4).page(new Page.Builder().snap(Long.valueOf(r5.c())).offset(Long.valueOf(r5.b())).build()).build(), new b(r4, r5, r6));
    }
}
