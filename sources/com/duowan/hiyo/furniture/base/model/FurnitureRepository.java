package com.duowan.hiyo.furniture.base.model;

import android.text.TextUtils;
import com.duowan.hiyo.dress.base.bean.FLevelInfo;
import com.duowan.hiyo.dress.base.bean.FurnitureInfo;
import com.duowan.hiyo.virtualmall.resource.CommodityItem;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import commodity.CommodityType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.theme3d.BuyTicketReq;
import net.ihago.money.api.theme3d.BuyTicketRes;
import net.ihago.money.api.theme3d.FurnitureData;
import net.ihago.money.api.theme3d.FurnitureDetail;
import net.ihago.money.api.theme3d.FurnitureLvDetail;
import net.ihago.money.api.theme3d.FurnitureLvMeta;
import net.ihago.money.api.theme3d.FurnitureStatus;
import net.ihago.money.api.theme3d.GetThemeSummaryReq;
import net.ihago.money.api.theme3d.GetThemeSummaryRes;
import net.ihago.money.api.theme3d.ListThemeAllFurnitureStatusReq;
import net.ihago.money.api.theme3d.SetFurnitureLvShowReq;
import net.ihago.money.api.theme3d.SetFurnitureLvShowRes;
import net.ihago.money.api.theme3d.UpgradeQuickReq;
import net.ihago.money.api.theme3d.UpgradeQuickRes;
import net.ihago.money.api.theme3d.UpgradeStartReq;
import net.ihago.money.api.theme3d.UpgradeStartRes;
import net.ihago.money.api.theme3d.Uri;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class FurnitureRepository {

    @NotNull
    public static final a d = null;

    @NotNull
    private final j a;

    @NotNull
    private final j b;

    @Nullable
    private Function1<? super com.duowan.hiyo.furniture.base.model.bean.a, Unit> c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends k<BuyTicketRes> {
        final /* synthetic */ FurnitureRepository g;
        final /* synthetic */ Function2<Long, Long, Unit> h;
        final /* synthetic */ Function2<Integer, String, Unit> i;

        /* JADX WARN: Multi-variable type inference failed */
        b(FurnitureRepository r1, Function2<? super Long, ? super Long, Unit> r2, Function2<? super Integer, ? super String, Unit> r3) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((BuyTicketRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            m.d("FurnitureRepository", "buyFurnitureTicket,onError:code=" + r5 + ",msg=" + r4, new Object[0]);
            Function2<Integer, String, Unit> r0 = this.i;
            if (r0 == null) goto L9;
            Integer r6 = Integer.valueOf(r5);
            if (r4 != null) goto L7;
            r4 = "";
        L7:
            r0.invoke(r6, r4);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((BuyTicketRes) r1, r2, r4);
        }

        public void x(@NotNull BuyTicketRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, "res");
            m.l("FurnitureRepository", "buyFurnitureTicket,onResponse,code=" + r5 + ",msg=" + r7 + ",ticketBuyLeft=" + r4.ticket_leftover + " totalTicket=" + r4.ticket_num, new Object[0]);
            if (r.u(r5) == false) goto L7;
            FurnitureModuleData r6 = FurnitureRepository.c(this.g).M();
            Long r8 = r4.ticket_leftover;
            Intrinsics.checkNotNullExpressionValue(r8, "res.ticket_leftover");
            r6.setFurnitureTicketBuyLeft(r8.longValue());
            FurnitureModuleData r9 = FurnitureRepository.c(this.g).M();
            Long r10 = r4.ticket_num;
            Intrinsics.checkNotNullExpressionValue(r10, "res.ticket_num");
            r9.setFurnitureTicketNum(r10.longValue());
            Function2<Long, Long, Unit> r11 = this.h;
            if (r11 == null) goto L14;
            Long r12 = r4.ticket_leftover;
            Intrinsics.checkNotNullExpressionValue(r12, "res.ticket_leftover");
            Long r13 = r4.ticket_num;
            Intrinsics.checkNotNullExpressionValue(r13, "res.ticket_num");
            r11.invoke(r12, r13);
            return;
        L14:
            return;
        L7:
            Function2<Integer, String, Unit> r14 = this.i;
            if (r14 == null) goto L16;
            Integer r15 = Integer.valueOf((int) r5);
            if (r7 != null) goto L12;
            r7 = "";
        L12:
            r14.invoke(r15, r7);
            return;
        }
    }

    public static final class c extends k<GetThemeSummaryRes> {
        final /* synthetic */ FurnitureRepository g;
        final /* synthetic */ Function1<FurnitureModuleData, Unit> h;
        final /* synthetic */ Function2<Integer, String, Unit> i;

        /* JADX WARN: Multi-variable type inference failed */
        c(FurnitureRepository r1, Function1<? super FurnitureModuleData, Unit> r2, Function2<? super Integer, ? super String, Unit> r3) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetThemeSummaryRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            m.d("FurnitureRepository", "requestThemeSummary,onError:code=" + r5 + ",msg=" + r4, new Object[0]);
            Function2<Integer, String, Unit> r0 = this.i;
            if (r0 == null) goto L9;
            Integer r6 = Integer.valueOf(r5);
            if (r4 != null) goto L7;
            r4 = "";
        L7:
            r0.invoke(r6, r4);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetThemeSummaryRes) r1, r2, r4);
        }

        public void x(@NotNull GetThemeSummaryRes r5, long r6, @Nullable String r8) {
            Intrinsics.checkNotNullParameter(r5, "res");
            m.l("FurnitureRepository", "requestThemeSummary,onResponse,code=" + r6 + ",msg=" + r8, new Object[0]);
            if (r.u(r6) == false) goto L7;
            FurnitureModuleData r7 = FurnitureRepository.c(this.g).M();
            Long r9 = r5.ticket_num;
            Intrinsics.checkNotNullExpressionValue(r9, "res.ticket_num");
            r7.setFurnitureTicketNum(r9.longValue());
            Long r10 = r5.ticket_leftover;
            Intrinsics.checkNotNullExpressionValue(r10, "res.ticket_leftover");
            r7.setFurnitureTicketBuyLeft(r10.longValue());
            Long r11 = r5.ticket_limit;
            Intrinsics.checkNotNullExpressionValue(r11, "res.ticket_limit");
            r7.setFurnitureTicketBuyLimit(r11.longValue());
            Long r12 = r5.ticket_crystal;
            Intrinsics.checkNotNullExpressionValue(r12, "res.ticket_crystal");
            r7.setFurnitureTicketUnitPrice(r12.longValue());
            Integer r13 = r5.decorate_cur;
            Intrinsics.checkNotNullExpressionValue(r13, "res.decorate_cur");
            r7.setUpgradedLevel(r13.intValue());
            Integer r14 = r5.decorate_target;
            Intrinsics.checkNotNullExpressionValue(r14, "res.decorate_target");
            r7.setTotalLevel(r14.intValue());
            Long r15 = r5.score_cur;
            Intrinsics.checkNotNullExpressionValue(r15, "res.score_cur");
            r7.setCurScore(r15.longValue());
            Long r16 = r5.score_target;
            Intrinsics.checkNotNullExpressionValue(r16, "res.score_target");
            r7.setTargetScore(r16.longValue());
            m.l("FurnitureRepository", "requestThemeSummary,moduleData=" + r7, new Object[0]);
            Function1<FurnitureModuleData, Unit> r17 = this.h;
            if (r17 == null) goto L14;
            r17.invoke(r7);
            return;
        L14:
            return;
        L7:
            Function2<Integer, String, Unit> r18 = this.i;
            if (r18 == null) goto L16;
            Integer r19 = Integer.valueOf((int) r6);
            if (r8 != null) goto L12;
            r8 = "";
        L12:
            r18.invoke(r19, r8);
            return;
        }
    }

    public static final class d extends k<SetFurnitureLvShowRes> {
        final /* synthetic */ FurnitureRepository g;
        final /* synthetic */ String h;
        final /* synthetic */ com.yy.appbase.common.f<FurnitureInfo> i;

        d(FurnitureRepository r1, String r2, com.yy.appbase.common.f<FurnitureInfo> r3) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((SetFurnitureLvShowRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            m.d("FurnitureRepository", "setFurnitureLvShow,onError:code=" + r5 + ",msg=" + r4, new Object[0]);
            com.yy.appbase.common.f<FurnitureInfo> r0 = this.i;
            long r1 = (long) r5;
            if (r4 != null) goto L5;
            r4 = "";
        L5:
            r0.a(r1, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((SetFurnitureLvShowRes) r1, r2, r4);
        }

        public void x(@NotNull SetFurnitureLvShowRes r5, long r6, @Nullable String r8) {
            Intrinsics.checkNotNullParameter(r5, "res");
            m.l("FurnitureRepository", "setFurnitureLvShow,onResponse,code=" + r6 + ",msg=" + r8, new Object[0]);
            if (r.u(r6) == false) goto L5;
            FurnitureRepository r7 = this.g;
            FurnitureData r9 = r5.info;
            Intrinsics.checkNotNullExpressionValue(r9, "res.info");
            FurnitureInfo r10 = FurnitureRepository.e(r7, r9, this.h);
            m.l("FurnitureRepository", "setFurnitureLvShow,onResponse,info=" + r10, new Object[0]);
            this.i.onSuccess(r10);
            return;
        L5:
            com.yy.appbase.common.f<FurnitureInfo> r11 = this.i;
            if (r8 != null) goto L8;
            r8 = "";
        L8:
            r11.a(r6, r8);
        }
    }

    @SourceDebugExtension
    public static final class e extends k<UpgradeQuickRes> {
        final /* synthetic */ com.yy.appbase.common.f<List<FurnitureInfo>> g;
        final /* synthetic */ FurnitureRepository h;
        final /* synthetic */ String i;

        e(com.yy.appbase.common.f<List<FurnitureInfo>> r1, FurnitureRepository r2, String r3) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((UpgradeQuickRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            m.d("FurnitureRepository", "speedUpUpgrade,onError:code=" + r5 + ",msg=" + r4, new Object[0]);
            com.yy.appbase.common.f<List<FurnitureInfo>> r0 = this.g;
            long r1 = (long) r5;
            if (r4 != null) goto L5;
            r4 = "";
        L5:
            r0.a(r1, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((UpgradeQuickRes) r1, r2, r4);
        }

        public void x(@NotNull UpgradeQuickRes r5, long r6, @Nullable String r8) {
            Intrinsics.checkNotNullParameter(r5, "res");
            m.l("FurnitureRepository", "speedUpUpgrade,onResponse,code=" + r6 + ",msg=" + r8, new Object[0]);
            if (r.u(r6) == false) goto L9;
            ArrayList r7 = new ArrayList();
            List<FurnitureData> r9 = r5.info;
            Intrinsics.checkNotNullExpressionValue(r9, "res.info");
            FurnitureRepository r10 = this.h;
            String r11 = this.i;
            Iterator<T> r12 = r9.iterator();
        L6:
            if (r12.hasNext() == false) goto L8;
            FurnitureData r0 = (FurnitureData) r12.next();
            Intrinsics.checkNotNullExpressionValue(r0, "it");
            r7.add(FurnitureRepository.e(r10, r0, r11));
            goto L6
        L8:
            m.l("FurnitureRepository", "speedUpUpgrade,list=" + r7, new Object[0]);
            this.g.onSuccess(r7);
            return;
        L9:
            com.yy.appbase.common.f<List<FurnitureInfo>> r13 = this.g;
            if (r8 != null) goto L12;
            r8 = "";
        L12:
            r13.a(r6, r8);
        }
    }

    public static final class f extends k<UpgradeStartRes> {
        final /* synthetic */ FurnitureRepository g;
        final /* synthetic */ String h;
        final /* synthetic */ com.yy.appbase.common.f<FurnitureInfo> i;

        f(FurnitureRepository r1, String r2, com.yy.appbase.common.f<FurnitureInfo> r3) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((UpgradeStartRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            m.d("FurnitureRepository", "upgradeFurniture,onError:code=" + r5 + ",msg=" + r4, new Object[0]);
            com.yy.appbase.common.f<FurnitureInfo> r0 = this.i;
            long r1 = (long) r5;
            if (r4 != null) goto L5;
            r4 = "";
        L5:
            r0.a(r1, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((UpgradeStartRes) r1, r2, r4);
        }

        public void x(@NotNull UpgradeStartRes r5, long r6, @Nullable String r8) {
            Intrinsics.checkNotNullParameter(r5, "res");
            m.l("FurnitureRepository", "upgradeFurniture,onResponse,code=" + r6 + ",msg=" + r8, new Object[0]);
            if (r.u(r6) == false) goto L5;
            FurnitureRepository r7 = this.g;
            FurnitureData r9 = r5.info;
            Intrinsics.checkNotNullExpressionValue(r9, "res.info");
            FurnitureInfo r10 = FurnitureRepository.e(r7, r9, this.h);
            m.l("FurnitureRepository", "upgradeFurniture,info=" + r10, new Object[0]);
            this.i.onSuccess(r10);
            return;
        L5:
            com.yy.appbase.common.f<FurnitureInfo> r11 = this.i;
            if (r8 != null) goto L8;
            r8 = "";
        L8:
            r11.a(r6, r8);
        }
    }

    static {
        d = new a(null);
    }

    public FurnitureRepository() {
        this.a = kotlin.k.b(FurnitureRepository$service$2.INSTANCE);
        this.b = kotlin.k.b(new FurnitureRepository$upgradeNotify$2(this));
    }

    private final void C(FurnitureInfo r10, FurnitureData r11) {
        if (r10.getLevelList().isEmpty() == false) goto L5;
        return;
    L5:
        Long r0 = r11.curr.res;
        Intrinsics.checkNotNullExpressionValue(r0, "data.curr.res");
        FLevelInfo r6 = null;
        if (r0.longValue() <= 0) goto L22;
        Iterator<FLevelInfo> r1 = r10.getLevelList().iterator();
    L9:
        if (r1.hasNext() == false) goto L19;
        FLevelInfo r2 = r1.next();
        int r7 = r2.getLevel();
        Integer r8 = r11.curr.lv;
        if (r8 != null) goto L14;
    L16:
        boolean r9 = false;
    L17:
        if (r9 == false) goto L9;
    L20:
        r10.setCur(r2);
        goto L22
    L14:
        if (r7 != r8.intValue()) goto L16;
        r9 = true;
        goto L17
    L19:
        r2 = null;
    L22:
        if (r10.getStatus() == FurnitureStatus.FURNITURE_STATUS_FINISH.getValue()) goto L37;
        Iterator<FLevelInfo> r3 = r10.getLevelList().iterator();
    L25:
        if (r3.hasNext() == false) goto L35;
        FLevelInfo r4 = r3.next();
        int r12 = r4.getLevel();
        Integer r13 = r11.next.lv;
        if (r13 != null) goto L30;
    L32:
        boolean r14 = false;
    L33:
        if (r14 == false) goto L25;
    L36:
        r10.setNext(r4);
        goto L37
    L30:
        if (r12 != r13.intValue()) goto L32;
        r14 = true;
        goto L33
    L35:
        r4 = null;
    L37:
        Long r5 = r11.outer_show.res;
        Intrinsics.checkNotNullExpressionValue(r5, "data.outer_show.res");
        if (r5.longValue() <= 0) goto L68;
        Iterator<FLevelInfo> r15 = r10.getLevelList().iterator();
    L41:
        if (r15.hasNext() == false) goto L51;
        FLevelInfo r16 = r15.next();
        int r17 = r16.getLevel();
        Integer r18 = r11.outer_show.lv;
        if (r18 != null) goto L46;
    L48:
        boolean r19 = false;
    L49:
        if (r19 == false) goto L41;
        r6 = r16;
        goto L51
    L46:
        if (r17 != r18.intValue()) goto L48;
        r19 = true;
    L51:
        r10.setShow(r6);
        return;
    }

    public static final /* synthetic */ void a(FurnitureRepository r0, String r1, List r2) {
        r0.i(r1, r2);
    }

    public static final /* synthetic */ void b(FurnitureRepository r0, FurnitureInfo r1, FLevelInfo r2, CommodityItem r3) {
        r0.m(r1, r2, r3);
    }

    public static final /* synthetic */ com.duowan.hiyo.furniture.base.c c(FurnitureRepository r0) {
        return r0.p();
    }

    public static final /* synthetic */ void d(FurnitureRepository r0, List r1, Function0 r2, Function2 r3) {
        r0.r(r1, r2, r3);
    }

    public static final /* synthetic */ FurnitureInfo e(FurnitureRepository r0, FurnitureData r1, String r2) {
        return r0.s(r1, r2);
    }

    public static final /* synthetic */ FurnitureInfo f(FurnitureRepository r0, FurnitureDetail r1, String r2) {
        return r0.t(r1, r2);
    }

    private final void h(FurnitureInfo r6) {
        Iterator<FLevelInfo> r0 = r6.getLevelList().iterator();
    L4:
        if (r0.hasNext() == false) goto L26;
        FLevelInfo r1 = r0.next();
        int r2 = r6.getStatus();
        FurnitureStatus r3 = FurnitureStatus.FURNITURE_STATUS_FINISH;
        if (r2 == r3.getValue()) goto L24;
        int r4 = r1.getLevel();
        FLevelInfo r5 = r6.getCur();
        Intrinsics.e(r5);
        if (r4 <= r5.getLevel()) goto L24;
        int r7 = r6.getStatus();
        r3 = FurnitureStatus.FURNITURE_STATUS_DOING;
        if (r7 != r3.getValue()) goto L16;
        int r8 = r1.getLevel();
        FLevelInfo r9 = r6.getNext();
        Intrinsics.e(r9);
        if (r8 == r9.getLevel()) goto L24;
    L16:
        if (r6.getStatus() != r3.getValue()) goto L20;
        int r10 = r1.getLevel();
        FLevelInfo r11 = r6.getNext();
        Intrinsics.e(r11);
        if (r10 <= r11.getLevel()) goto L20;
    L23:
        int r12 = FurnitureStatus.FURNITURE_STATUS_NOT_START.getValue();
    L25:
        r1.setStatus(r12);
    L20:
        if (r6.getStatus() != FurnitureStatus.FURNITURE_STATUS_NOT_START.getValue()) goto L4;
        int r13 = r1.getLevel();
        FLevelInfo r14 = r6.getNext();
        Intrinsics.e(r14);
        if (r13 < r14.getLevel()) goto L4;
    L24:
        r12 = r3.getValue();
        goto L25
    }

    private final void i(String r7, List<? extends FurnitureInfo> r8) {
        if (r8 != null) goto L5;
    L8:
        boolean r1 = true;
    L10:
        if (r1 == true) goto L21;
        ArrayList r2 = new ArrayList();
        Iterator<T> r9 = r8.iterator();
    L13:
        if (r9.hasNext() == false) goto L18;
        FurnitureInfo r3 = (FurnitureInfo) r9.next();
        if (r3.getStatus() != FurnitureStatus.FURNITURE_STATUS_DOING.getValue()) goto L13;
        r2.add(r3);
        goto L13
    L18:
        if (r2.isEmpty() == true) goto L21;
        u(Uri.URI_UPGRADE_START.getValue(), r7, r2, false);
        return;
    L21:
        p().M().setFurnitureNotify(null);
        return;
    L5:
        if (r8.isEmpty() == true) goto L8;
        r1 = false;
        goto L10
    }

    private final FLevelInfo j(long r3, FLevelInfo r5, FurnitureLvDetail r6) {
        FurnitureLvMeta r0 = r6.meta;
        Intrinsics.checkNotNullExpressionValue(r0, "detail.meta");
        FLevelInfo r4 = k(r3, r5, r0);
        Integer r7 = r6.lv_status;
        Intrinsics.checkNotNullExpressionValue(r7, "detail.lv_status");
        r4.setStatus(r7.intValue());
        return r4;
    }

    private final FLevelInfo k(long r7, FLevelInfo r9, FurnitureLvMeta r10) {
        Long r0 = r10.res;
        Intrinsics.checkNotNullExpressionValue(r0, "data.res");
        if (r0.longValue() <= 0) goto L5;
        if (r9 != null) goto L8;
        r9 = new FLevelInfo();
    L8:
        r9.setFurId(r7);
        Long r8 = r10.res;
        Intrinsics.checkNotNullExpressionValue(r8, "data.res");
        r9.setResId(r8.longValue());
        Integer r11 = r10.lv;
        Intrinsics.checkNotNullExpressionValue(r11, "data.lv");
        r9.setLevel(r11.intValue());
        Long r12 = r10.ticket;
        Intrinsics.checkNotNullExpressionValue(r12, "data.ticket");
        r9.setTicket(r12.longValue());
        Long r13 = r10.sec;
        Intrinsics.checkNotNullExpressionValue(r13, "data.sec");
        r9.setTime(r13.longValue());
        Long r14 = r10.crystal;
        Intrinsics.checkNotNullExpressionValue(r14, "data.crystal");
        r9.setCrystal(r14.longValue());
        Long r15 = r10.score;
        Intrinsics.checkNotNullExpressionValue(r15, "data.score");
        r9.setScore(r15.longValue());
        return r9;
    L5:
        return new FLevelInfo();
    }

    static /* synthetic */ FLevelInfo l(FurnitureRepository r0, long r1, FLevelInfo r3, FurnitureLvDetail r4, int r5, Object r6) {
        if ((r5 & 2) == 0) goto L6;
        r3 = null;
    L6:
        return r0.j(r1, r3, r4);
    }

    private final void m(FurnitureInfo r3, FLevelInfo r4, CommodityItem r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        if (p1.k(r3.getName(), r5.getName()) == true) goto L9;
        if (TextUtils.isEmpty(r5.getName()) == true) goto L9;
        r3.setName(r5.getName());
    L9:
        if (p1.k(r4.getResourceUrl(), r5.getResourceUrl()) == true) goto L12;
        r4.setResourceUrl(r5.getResourceUrl());
    L12:
        if (p1.k(r4.getUnityResourceUrl(), r5.getUnityResourceUrl()) == true) goto L15;
        r4.setUnityResourceUrl(r5.getUnityResourceUrl());
    L15:
        if (p1.k(r4.getIcon(), r5.getIcon()) == true) goto L19;
        r4.setIcon(r5.getIcon());
        return;
    }

    private final FurnitureInfo o(long r6, int r8, String r9) {
        FurnitureModuleData r10 = p().M();
        Iterator<T> r0 = r10.getFurnitureList().iterator();
    L4:
        if (r0.hasNext() == false) goto L11;
        Object r1 = r0.next();
        if (((FurnitureInfo) r1).getId() != r6) goto L8;
        boolean r2 = true;
    L9:
        if (r2 == false) goto L4;
    L12:
        FurnitureInfo r3 = (FurnitureInfo) r1;
        if (r3 != null) goto L21;
        FurnitureInfo r4 = new FurnitureInfo(r6, r8);
        r10.getFurnitureList().add(r4);
        return r4;
    L21:
        return r3;
    L8:
        r2 = false;
        goto L9
    L11:
        r1 = null;
        goto L12
    }

    private final com.duowan.hiyo.furniture.base.c p() {
        return (com.duowan.hiyo.furniture.base.c) this.a.getValue();
    }

    private final FurnitureRepository$upgradeNotify$2.a q() {
        return (FurnitureRepository$upgradeNotify$2.a) this.b.getValue();
    }

    private final void r(final List<? extends FurnitureInfo> r10, final Function0<Unit> r11, final Function2<? super Integer, ? super String, Unit> r12) {
        if (r10.isEmpty() == false) goto L6;
        r11.invoke();
        return;
    L6:
        ArrayList r0 = new ArrayList();
        Iterator<T> r1 = r10.iterator();
    L8:
        if (r1.hasNext() == false) goto L15;
        Iterator<FLevelInfo> r2 = ((FurnitureInfo) r1.next()).getLevelList().iterator();
    L11:
        if (r2.hasNext() == false) goto L8;
        FLevelInfo r3 = r2.next();
        if (r3.getResId() <= 0) goto L11;
        r0.add(new com.duowan.hiyo.virtualmall.resource.a(r3.getResId(), CommodityType.CommodityTypeSceneDecorate));
        goto L11
    L15:
        m.l("FurnitureRepository", "loadConfig: reqList count = " + r0.size(), new Object[0]);
        if (r0.isEmpty() == false) goto L19;
        r12.invoke(-1, "resId are invalid");
        return;
    L19:
        ((com.duowan.hiyo.virtualmall.resource.b) ServiceManagerProxy.getService(com.duowan.hiyo.virtualmall.resource.b.class)).GM(r0, true, new FurnitureRepository$loadConfig$2(r10, r11, this), new FurnitureRepository$loadConfig$3(r12));
    }

    private final FurnitureInfo s(FurnitureData r7, String r8) {
        Long r0 = r7.fur_id;
        Intrinsics.checkNotNullExpressionValue(r0, "data.fur_id");
        long r2 = r0.longValue();
        Integer r1 = r7.fur_type;
        Intrinsics.checkNotNullExpressionValue(r1, "data.fur_type");
        FurnitureInfo r9 = o(r2, r1.intValue(), r8);
        Integer r3 = r7.lv_target;
        Intrinsics.checkNotNullExpressionValue(r3, "data.lv_target");
        r9.setTotalLevel(r3.intValue());
        Integer r4 = r7.status;
        Intrinsics.checkNotNullExpressionValue(r4, "data.status");
        r9.setStatus(r4.intValue());
        String r5 = r7.theme_id;
        Intrinsics.checkNotNullExpressionValue(r5, "data.theme_id");
        r9.setThemeId(r5);
        Long r6 = r7.remain_seconds;
        Intrinsics.checkNotNullExpressionValue(r6, "data.remain_seconds");
        r9.setRemainTime(r6.longValue());
        Long r10 = r7.start_ts;
        Intrinsics.checkNotNullExpressionValue(r10, "data.start_ts");
        r9.setStartTime(r10.longValue());
        Long r11 = r7.end_ts;
        Intrinsics.checkNotNullExpressionValue(r11, "data.end_ts");
        r9.setEndTime(r11.longValue());
        C(r9, r7);
        Long r12 = r7.fur_id;
        Intrinsics.checkNotNullExpressionValue(r12, "data.fur_id");
        long r13 = r12.longValue();
        FLevelInfo r14 = r9.getCur();
        FurnitureLvMeta r15 = r7.curr;
        Intrinsics.checkNotNullExpressionValue(r15, "data.curr");
        r9.setCur(k(r13, r14, r15));
        Long r16 = r7.fur_id;
        Intrinsics.checkNotNullExpressionValue(r16, "data.fur_id");
        long r17 = r16.longValue();
        FLevelInfo r18 = r9.getNext();
        FurnitureLvMeta r19 = r7.next;
        Intrinsics.checkNotNullExpressionValue(r19, "data.next");
        r9.setNext(k(r17, r18, r19));
        Long r20 = r7.fur_id;
        Intrinsics.checkNotNullExpressionValue(r20, "data.fur_id");
        long r21 = r20.longValue();
        FLevelInfo r22 = r9.getShow();
        FurnitureLvMeta r23 = r7.outer_show;
        Intrinsics.checkNotNullExpressionValue(r23, "data.outer_show");
        r9.setShow(k(r21, r22, r23));
        h(r9);
        return r9;
    }

    private final FurnitureInfo t(FurnitureDetail r12, String r13) {
        FurnitureData r0 = r12.cur_info;
        Intrinsics.checkNotNullExpressionValue(r0, "detail.cur_info");
        FurnitureInfo r14 = s(r0, r13);
        ArrayList r1 = new ArrayList();
        List<FurnitureLvDetail> r2 = r12.detail;
        Intrinsics.checkNotNullExpressionValue(r2, "detail.detail");
        Iterator<T> r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        FurnitureLvDetail r8 = (FurnitureLvDetail) r3.next();
        Long r4 = r12.cur_info.fur_id;
        Intrinsics.checkNotNullExpressionValue(r4, "detail.cur_info.fur_id");
        long r5 = r4.longValue();
        Intrinsics.checkNotNullExpressionValue(r8, "it");
        r1.add(l(this, r5, null, r8, 2, null));
        goto L4
    L6:
        r14.getLevelList().d(r1);
        FurnitureData r15 = r12.cur_info;
        Intrinsics.checkNotNullExpressionValue(r15, "detail.cur_info");
        C(r14, r15);
        return r14;
    }

    private final void u(int r4, String r5, List<? extends FurnitureInfo> r6, boolean r7) {
        m.l("FurnitureRepository", "onFurnitureInfoNotify, uri=" + r4 + ",themeId=" + r5 + ",infoList=" + r6, new Object[0]);
        com.duowan.hiyo.furniture.base.model.bean.a r0 = new com.duowan.hiyo.furniture.base.model.bean.a(r4, r6, r5);
        p().M().setFurnitureNotify(r0);
        if (r7 == false) goto L8;
        Function1<? super com.duowan.hiyo.furniture.base.model.bean.a, Unit> r8 = this.c;
        if (r8 == null) goto L9;
        r8.invoke(r0);
        return;
    L9:
        return;
    }

    static /* synthetic */ void v(FurnitureRepository r0, int r1, String r2, List r3, boolean r4, int r5, Object r6) {
        if ((r5 & 8) == 0) goto L5;
        r4 = true;
    L5:
        r0.u(r1, r2, r3, r4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void y(FurnitureRepository r1, String r2, Function1 r3, Function2 r4, int r5, Object r6) {
        if ((r5 & 2) == 0) goto L6;
        r3 = null;
    L6:
        if ((r5 & 4) == 0) goto L8;
        r4 = null;
    L8:
        r1.x(r2, r3, r4);
    }

    public final void A(@Nullable Function1<? super com.duowan.hiyo.furniture.base.model.bean.a, Unit> r1) {
        this.c = r1;
    }

    public final void B(long r4, @NotNull String r6, boolean r7, @NotNull com.yy.appbase.common.f<List<FurnitureInfo>> r8) {
        Intrinsics.checkNotNullParameter(r6, "themeId");
        Intrinsics.checkNotNullParameter(r8, "callback");
        m.l("FurnitureRepository", "speedUpUpgrade, id=" + r4 + ",themeId=" + r6 + ",isBatch=" + r7, new Object[0]);
        r.o().M(new UpgradeQuickReq.Builder().fur_id(Long.valueOf(r4)).theme_id(r6).is_batch(Boolean.valueOf(r7)).build(), new e(r8, this, r6));
    }

    public final void D(long r4, @NotNull String r6, @NotNull com.yy.appbase.common.f<FurnitureInfo> r7) {
        Intrinsics.checkNotNullParameter(r6, "themeId");
        Intrinsics.checkNotNullParameter(r7, "callback");
        m.l("FurnitureRepository", "upgradeFurniture,id=" + r4 + ", themeId=" + r6, new Object[0]);
        r.o().M(new UpgradeStartReq.Builder().theme_id(r6).fur_id(Long.valueOf(r4)).build(), new f(this, r6, r7));
    }

    public final void g(long r4, @Nullable Function2<? super Long, ? super Long, Unit> r6, @Nullable Function2<? super Integer, ? super String, Unit> r7) {
        m.l("FurnitureRepository", "buyFurnitureTicket, num=" + r4, new Object[0]);
        r.o().M(new BuyTicketReq.Builder().ticket_num(Long.valueOf(r4)).build(), new b(this, r6, r7));
    }

    public final void n(long r4, @NotNull final String r6, @NotNull final com.yy.appbase.common.f<List<FurnitureInfo>> r7) {
        Intrinsics.checkNotNullParameter(r6, "themeId");
        Intrinsics.checkNotNullParameter(r7, "callback");
        m.l("FurnitureRepository", "fetchThemeFurniture, uid=" + r4 + ", themeId=" + r6, new Object[0]);
        r.o().M(new ListThemeAllFurnitureStatusReq.Builder().theme_id(r6).uid(Long.valueOf(r4)).build(), new FurnitureRepository$fetchThemeFurniture$1(this, r7, r6));
    }

    public final void w() {
        r.o().B(q());
    }

    public final void x(@NotNull String r4, @Nullable Function1<? super FurnitureModuleData, Unit> r5, @Nullable Function2<? super Integer, ? super String, Unit> r6) {
        Intrinsics.checkNotNullParameter(r4, "themeId");
        m.l("FurnitureRepository", "requestThemeSummary, themeId=" + r4, new Object[0]);
        r.o().M(new GetThemeSummaryReq.Builder().theme_id(r4).build(), new c(this, r5, r6));
    }

    public final void z(@NotNull String r4, long r5, int r7, @NotNull com.yy.appbase.common.f<FurnitureInfo> r8) {
        Intrinsics.checkNotNullParameter(r4, "themeId");
        Intrinsics.checkNotNullParameter(r8, "callback");
        m.l("FurnitureRepository", "setFurnitureLvShow, themeId=" + r4 + ", id=" + r5 + ", level=" + r7, new Object[0]);
        r.o().M(new SetFurnitureLvShowReq.Builder().fur_id(Long.valueOf(r5)).theme_id(r4).fur_lv(Integer.valueOf(r7)).build(), new d(this, r4, r8));
    }
}
