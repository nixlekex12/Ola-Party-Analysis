package com.yy.hiyo.wallet.prop.gift.ui.giftlevel;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import com.yy.base.logger.m;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.prop.gift.data.bean.g;
import com.yy.hiyo.wallet.prop.handler.i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.act.api.luckygift.GetPropLevelsReq;
import net.ihago.act.api.luckygift.GetPropLevelsRes;
import net.ihago.act.api.luckygift.PropLevel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class c implements com.yy.hiyo.wallet.prop.gift.ui.giftlevel.a {

    @NotNull
    public static final a b = null;

    @NotNull
    private HashMap<Integer, g> a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends k<GetPropLevelsRes> {
        final /* synthetic */ c g;

        b(c r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetPropLevelsRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetPropLevelsRes) r1, r2, r4);
        }

        public void x(@NotNull GetPropLevelsRes r5, long r6, @NotNull String r8) {
            Intrinsics.checkNotNullParameter(r5, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.MessageBody.MSG);
            super.w(r5, r6, r8);
            ArrayList r7 = new ArrayList();
            Iterator<PropLevel> r9 = r5.prop_levels.iterator();
        L4:
            if (r9.hasNext() == false) goto L6;
            PropLevel r10 = r9.next();
            long r0 = com.yy.appbase.account.b.n();
            Integer r2 = r10.prop_id;
            Intrinsics.checkNotNullExpressionValue(r2, "propLevel.prop_id");
            int r3 = r2.intValue();
            Integer r11 = r10.prop_level;
            Intrinsics.checkNotNullExpressionValue(r11, "propLevel.prop_level");
            r7.add(new g(r0, r3, r11.intValue()));
            goto L4
        L6:
            this.g.g(r7);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.prop.gift.ui.giftlevel.c$c, reason: collision with other inner class name */
    public static final class C2532c extends k<GetPropLevelsRes> {
        final /* synthetic */ k<GetPropLevelsRes> g;

        C2532c(k<GetPropLevelsRes> r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetPropLevelsRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "reason");
            super.u(r2, r3);
            k<GetPropLevelsRes> r0 = this.g;
            if (r0 == null) goto L6;
            r0.u(r2, r3);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetPropLevelsRes) r1, r2, r4);
        }

        public void x(@NotNull GetPropLevelsRes r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
            super.w(r2, r3, r5);
            k<GetPropLevelsRes> r0 = this.g;
            if (r0 == null) goto L6;
            r0.w(r2, r3, r5);
            return;
        }
    }

    static {
        b = new a(null);
    }

    public c(@NotNull i r2) {
        Intrinsics.checkNotNullParameter(r2, "handlerManager");
        this.a = new HashMap();
        r2.e(new com.yy.hiyo.wallet.prop.gift.ui.giftlevel.b(this));
    }

    public static /* synthetic */ void c(c r0, List r1) {
        d(r0, r1);
    }

    private static final void d(c r1, List r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 == null) goto L8;
        Iterator r3 = r2.iterator();
    L6:
        if (r3.hasNext() == false) goto L10;
        r1.e((GiftItemInfo) r3.next());
        goto L6
    L10:
        return;
    }

    private final void e(GiftItemInfo r6) {
        HashMap<Integer, g> r0 = this.a;
        Integer r1 = null;
        if (r6 == null) goto L5;
        Integer r2 = Integer.valueOf(r6.getPropsId());
    L7:
        if (r0.containsKey(r2) == false) goto L18;
        HashMap<Integer, g> r3 = this.a;
        if (r6 == null) goto L11;
        r1 = Integer.valueOf(r6.getPropsId());
    L11:
        g r4 = r3.get(r1);
        if (r6 == null) goto L19;
        int r5 = 0;
        m.l("GiftLevelPresenter", "checkGiftLevel " + r6.getPropsId(), new Object[0]);
        if (r4 == null) goto L16;
        r5 = r4.b();
    L16:
        r6.setGiftLevel(r5);
        return;
    L19:
        return;
    L18:
        return;
    L5:
        r2 = null;
        goto L7
    }

    private final void f(k<GetPropLevelsRes> r4) {
        GetPropLevelsReq r0 = new GetPropLevelsReq.Builder().build();
        r.o().M(r0, new C2532c(r4));
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.giftlevel.a
    public void a() {
        f(new b(this));
    }

    @Override // com.yy.hiyo.wallet.prop.gift.ui.giftlevel.a
    public void b(@Nullable g r4) {
        StringBuilder r0 = new StringBuilder();
        r0.append("updateGiftLevel ");
        if (r4 == null) goto L5;
        Integer r1 = Integer.valueOf(r4.b());
    L6:
        r0.append(r1);
        m.l("GiftLevelPresenter", r0.toString(), new Object[0]);
        if (r4 == null) goto L10;
        Integer r2 = Integer.valueOf(r4.a());
        this.a.put(r2, r4);
        return;
    L10:
        return;
    L5:
        r1 = null;
        goto L6
    }

    public final void g(@Nullable List<g> r2) {
        if (r2 == null) goto L7;
        Iterator<T> r3 = r2.iterator();
    L5:
        if (r3.hasNext() == false) goto L9;
        b((g) r3.next());
        goto L5
    L9:
        return;
    }
}
