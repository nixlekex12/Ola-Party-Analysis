package com.yy.hiyo.bbs.bussiness.tag.tagdetail;

import biz.ESexType;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.hiyo.bbs.bussiness.tag.tagdetail.filter.PostFilterParam;
import com.yy.hiyo.bbs.g1;
import common.Page;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.bbs.srv.mgr.GetTagPageReq;
import net.ihago.bbs.srv.mgr.GetTagPageRes;
import net.ihago.bbs.srv.mgr.PostFilter;
import net.ihago.bbs.srv.mgr.PostInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class g0 {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.d<GetTagPageRes> {
        final /* synthetic */ com.yy.appbase.callback.b<GetTagPageRes> d;
        final /* synthetic */ g1 f;
        final /* synthetic */ String g;

        b(com.yy.appbase.callback.b<GetTagPageRes> r1, g1 r2, String r3) {
            this.d = r1;
            this.f = r2;
            this.g = r3;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r4, @Nullable String r5, int r6) {
            this.d.W8(r6, r5, new Object[0]);
            this.f.a(false, r6);
            com.yy.base.logger.m.l("TagDetailPageService", "retryWhenError code: " + r6 + " reason: " + r5 + " tagId: " + this.g, new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r5) {
            this.d.W8(-1, "retryWhenTimeout", new Object[0]);
            this.f.a(false, 99);
            com.yy.base.logger.m.l("TagDetailPageService", "retryWhenTimeout tagId: " + this.g, new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetTagPageRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull GetTagPageRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
            if (com.yy.hiyo.proto.r.u(r5) == false) goto L5;
            this.d.O1(r4, new Object[0]);
            this.f.a(true, r5);
            return;
        L5:
            this.d.W8((int) r5, r7, new Object[0]);
            this.f.a(false, r5);
            com.yy.base.logger.m.l("TagDetailPageService", "onResponse failed, code: " + r5 + " tagId: " + this.g, new Object[0]);
        }
    }

    static {
        a = new a(null);
    }

    public g0() {
    }

    private final void b(String r4, PostInfo r5, com.yy.hiyo.bbs.bussiness.tag.bean.v r6, boolean r7, int r8, UserInfoKS r9, PostFilterParam r10, com.yy.appbase.callback.b<GetTagPageRes> r11) {
        Page r12 = new Page.Builder().offset(Long.valueOf(r6.b())).snap(Long.valueOf(r6.c())).build();
        com.yy.location.e r0 = com.yy.location.d.f(false);
        GetTagPageReq.Builder r13 = new GetTagPageReq.Builder().tid(r4).page(r12).isNewUser(Boolean.valueOf(r7));
        float r14 = 0.0f;
        if (r0 == null) goto L5;
        float r1 = (float) r0.e();
    L6:
        GetTagPageReq.Builder r15 = r13.lat(Float.valueOf(r1));
        if (r0 == null) goto L9;
        r14 = (float) r0.f();
    L9:
        GetTagPageReq.Builder r16 = r15.lng(Float.valueOf(r14)).tab_type(Integer.valueOf(r8)).bbs_show_tag(3);
        String r17 = null;
        if (r9 == null) goto L12;
        String r18 = r9.birthday;
    L13:
        GetTagPageReq.Builder r19 = r16.my_age(Integer.valueOf(com.yy.base.utils.m.e(r18)));
        if (r9 == null) goto L16;
        int r20 = r9.sex;
    L17:
        GetTagPageReq.Builder r21 = r19.my_gender(Integer.valueOf(r20));
        if (r10 == null) goto L32;
        String r2 = "";
        if (r10.d() == false) goto L31;
        if (r0 == null) goto L26;
        String r22 = r0.a();
        if (r22 == null) goto L26;
        r2 = r22;
    L26:
        if (r9 == null) goto L28;
        r17 = r9.city;
    L28:
        if (r17 == null) goto L31;
        r2 = r17;
    L31:
        r21.filter(new PostFilter.Builder().gender(Integer.valueOf(r10.c().getSex())).age_min((Integer) r10.b().c()).age_max((Integer) r10.b().d()).city(r2).build());
    L32:
        if (r5 == null) goto L34;
        r21.selector = r5;
    L34:
        com.yy.hiyo.proto.r.o().H(r21.build(), new b(r11, com.yy.hiyo.bbs.b.a.a("TagDetailPageService", "bbs/getTagPageInfo"), r4));
        return;
    L16:
        r20 = ESexType.ESTUnknown.getValue();
        goto L17
    L12:
        r18 = null;
        goto L13
    L5:
        r1 = 0.0f;
        goto L6
    }

    public final void a(@NotNull String r2, @Nullable PostInfo r3, @NotNull com.yy.hiyo.bbs.bussiness.tag.bean.v r4, boolean r5, int r6, @Nullable UserInfoKS r7, @Nullable PostFilterParam r8, @NotNull com.yy.appbase.callback.b<GetTagPageRes> r9) {
        Intrinsics.checkNotNullParameter(r2, "tagId");
        Intrinsics.checkNotNullParameter(r4, "pagingInfo");
        Intrinsics.checkNotNullParameter(r9, "callback");
        b(r2, r3, r4, r5, r6, r7, r8, r9);
    }
}
