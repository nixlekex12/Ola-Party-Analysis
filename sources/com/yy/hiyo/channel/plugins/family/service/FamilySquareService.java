package com.yy.hiyo.channel.plugins.family.service;

import biz.CInfo;
import biz.UserInfo;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.appbase.callback.b;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.plugins.family.base.c;
import com.yy.hiyo.channel.plugins.family.base.k;
import com.yy.hiyo.channel.plugins.family.base.n;
import com.yy.hiyo.channel.plugins.family.base.q;
import com.yy.hiyo.channel.plugins.family.square.FamilySquareTab;
import com.yy.hiyo.proto.l;
import com.yy.hiyo.proto.p0;
import common.Page;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.recommend.api.family.Family;
import net.ihago.recommend.api.family.GetAllFamilyTabsReq;
import net.ihago.recommend.api.family.GetTabFamilyReq;
import net.ihago.recommend.api.family.Label;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class FamilySquareService {

    @NotNull
    public static final FamilySquareService a = null;

    @NotNull
    private static final String b = null;

    @NotNull
    private static final net.ihago.recommend.api.family.a c = null;

    static {
        a = new FamilySquareService();
        b = "FamilySquareService";
        p0.a r0 = p0.a;
        Object r1 = net.ihago.recommend.api.family.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r1, "T::class.java.newInstance()");
        c = (net.ihago.recommend.api.family.a) ((l) r1);
    }

    private FamilySquareService() {
    }

    public static final /* synthetic */ c a(FamilySquareService r0, Family r1) {
        return r0.d(r1);
    }

    private final c d(Family r13) {
        CInfo r1 = r13.cinfo;
        Intrinsics.checkNotNullExpressionValue(r1, "family.cinfo");
        c r0 = new c(r1);
        r0.B(r13.member_count.intValue());
        Long r2 = r13.cinfo.role_limit.member;
        Intrinsics.checkNotNullExpressionValue(r2, "family.cinfo.role_limit.member");
        r0.w(r2.longValue());
        Long r3 = r13.hot_score;
        Intrinsics.checkNotNullExpressionValue(r3, "family.hot_score");
        r0.G(r3.longValue());
        r0.u(r13.level.intValue());
        List<Label> r4 = r13.labels;
        Intrinsics.checkNotNullExpressionValue(r4, "family.labels");
        ArrayList r5 = new ArrayList(r.w(r4, 10));
        Iterator<T> r6 = r4.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        r5.add(((Label) r6.next()).label_name);
        goto L4
    L6:
        r0.t(r5);
        List<UserInfo> r7 = r13.family_members;
        Intrinsics.checkNotNullExpressionValue(r7, "family.family_members");
        ArrayList r8 = new ArrayList(r.w(r7, 10));
        Iterator<T> r9 = r7.iterator();
    L8:
        if (r9.hasNext() == false) goto L10;
        UserInfo r10 = (UserInfo) r9.next();
        Long r11 = r10.uid;
        Intrinsics.checkNotNullExpressionValue(r11, "userInfo.uid");
        long r12 = r11.longValue();
        Long r14 = r10.sex;
        Intrinsics.checkNotNullExpressionValue(r14, "userInfo.sex");
        long r15 = r14.longValue();
        String r16 = r10.nick;
        Intrinsics.checkNotNullExpressionValue(r16, "userInfo.nick");
        String r17 = r10.avatar;
        Intrinsics.checkNotNullExpressionValue(r17, "userInfo.avatar");
        r8.add(new k(r12, r15, r16, r17));
        goto L8
    L10:
        r0.s(r8);
        String r18 = r13.cinfo.cid;
        q r19 = ((n) ServiceManagerProxy.getService(n.class)).p8();
        if (r19 == null) goto L17;
        c r20 = r19.a();
        if (r20 == null) goto L17;
        CInfo r21 = r20.a();
        if (r21 == null) goto L17;
        String r22 = r21.cid;
    L18:
        r0.x(Intrinsics.c(r18, r22));
        String r23 = r13.LittleMedal;
        Intrinsics.checkNotNullExpressionValue(r23, "family.LittleMedal");
        r0.A(r23);
        String r110 = r13.JumpURL;
        Intrinsics.checkNotNullExpressionValue(r110, "family.JumpURL");
        r0.z(r110);
        return r0;
    L17:
        r22 = null;
        goto L18
    }

    public final void b(final int r4, @NotNull Page r5, @NotNull final b<List<c>> r6) {
        Intrinsics.checkNotNullParameter(r5, "page");
        Intrinsics.checkNotNullParameter(r6, "callback");
        m.l(b, "requestFamilyList tabId:" + r4, new Object[0]);
        GetTabFamilyReq r7 = new GetTabFamilyReq.Builder().page(r5).tid(Integer.valueOf(r4)).build();
        net.ihago.recommend.api.family.a r0 = c;
        Intrinsics.checkNotNullExpressionValue(r7, HiAnalyticsConstant.Direction.REQUEST);
        r0.b(r7).a().a(new FamilySquareService$requestFamilyList$1(r4, r6)).a(new FamilySquareService$requestFamilyList$2(r6));
    }

    public final void c(@NotNull final b<List<FamilySquareTab>> r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        GetAllFamilyTabsReq r0 = new GetAllFamilyTabsReq.Builder().build();
        net.ihago.recommend.api.family.a r1 = c;
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        r1.a(r0).a().a(new FamilySquareService$requestFamilyTabs$1(r4)).a(new FamilySquareService$requestFamilyTabs$2(r4));
    }
}
