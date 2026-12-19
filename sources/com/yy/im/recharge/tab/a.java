package com.yy.im.recharge.tab;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.squareup.wire.AndroidMessage;
import com.yy.base.logger.m;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.paylevel.ListRechargeTabInfoReq;
import net.ihago.money.api.paylevel.ListRechargeTabInfoRes;
import net.ihago.money.api.paylevel.RechargeBottomTabInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class a {

    /* JADX INFO: renamed from: com.yy.im.recharge.tab.a$a, reason: collision with other inner class name */
    public static final class C2635a extends k<ListRechargeTabInfoRes> {
        final /* synthetic */ com.yy.appbase.callback.b<List<com.yy.im.recharge.tab.entity.a>> g;

        C2635a(com.yy.appbase.callback.b<List<com.yy.im.recharge.tab.entity.a>> r1) {
            this.g = r1;
            super("ListRechargeTabInfoRes");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((ListRechargeTabInfoRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r5, int r6) {
            super.u(r5, r6);
            com.yy.appbase.callback.b<List<com.yy.im.recharge.tab.entity.a>> r0 = this.g;
            if (r0 == null) goto L5;
            r0.W8(r6, r5, new Object[]{null});
        L5:
            m.l("RechargeTabModel", "requestRechargeTabInfo onError=" + r5 + ", code=" + r6, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((ListRechargeTabInfoRes) r1, r2, r4);
        }

        public void x(@NotNull ListRechargeTabInfoRes r5, long r6, @Nullable String r8) {
            Intrinsics.checkNotNullParameter(r5, CrashHianalyticsData.MESSAGE);
            m.l("RechargeTabModel", "requestRechargeTabInfo onResponse code=" + r6 + ' ', new Object[0]);
            if (r.u(r6) == true) goto L5;
        L9:
            com.yy.appbase.callback.b<List<com.yy.im.recharge.tab.entity.a>> r7 = this.g;
            if (r7 == null) goto L15;
            r7.W8((int) r6, r8, new Object[]{null});
            return;
        L15:
            return;
        L5:
            if (r5.tab_list == null) goto L9;
            ArrayList r9 = new ArrayList();
            com.yy.im.recharge.tab.entity.a.C2636a r10 = com.yy.im.recharge.tab.entity.a.d;
            List<RechargeBottomTabInfo> r11 = r5.tab_list;
            Intrinsics.checkNotNullExpressionValue(r11, "message.tab_list");
            r9.addAll(r10.b(r11));
            com.yy.appbase.callback.b<List<com.yy.im.recharge.tab.entity.a>> r12 = this.g;
            if (r12 == null) goto L13;
            r12.O1(r9, new Object[0]);
            return;
        }
    }

    public a() {
    }

    public final void a(@Nullable com.yy.appbase.callback.b<List<com.yy.im.recharge.tab.entity.a>> r4) {
        ListRechargeTabInfoReq r0 = new ListRechargeTabInfoReq.Builder().build();
        r.o().M(r0, new C2635a(r4));
    }
}
