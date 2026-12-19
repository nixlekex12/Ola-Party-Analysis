package com.duowan.hiyo.dress.innner.business.paint.service;

import com.duowan.hiyo.dress.innner.service.MakeupModuleData;
import com.duowan.hiyo.dress.innner.service.MallItem;
import com.duowan.hiyo.dress.innner.service.PaletteInfo;
import com.duowan.hiyo.dress.innner.service.p;
import com.squareup.wire.AndroidMessage;
import com.yy.hiyo.proto.callback.e;
import com.yy.hiyo.proto.callback.f;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.dressup.GetPaletteInfoReq;
import net.ihago.money.api.dressup.GetPaletteInfoRes;
import net.ihago.money.api.dressup.PaletteExpiredNotify;
import net.ihago.money.api.dressup.PriceItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class MakeupService implements p {

    @NotNull
    private final String a;

    @NotNull
    private final j b;

    @NotNull
    private final a c;

    public static final class a implements f<PaletteExpiredNotify> {
        final /* synthetic */ MakeupService a;

        a(MakeupService r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull PaletteExpiredNotify r2) {
            Intrinsics.checkNotNullParameter(r2, "notify");
            this.a.LL();
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.money.api.dressup";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((PaletteExpiredNotify) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    public static final class b extends k<GetPaletteInfoRes> {
        final /* synthetic */ MakeupService g;

        b(MakeupService r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public long j() {
            return Long.MIN_VALUE;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetPaletteInfoRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetPaletteInfoRes) r1, r2, r4);
        }

        public void x(@NotNull GetPaletteInfoRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, "res");
            super.w(r4, r5, r7);
            if (r.u(r5) == false) goto L6;
            PaletteInfo r6 = MakeupService.b(this.g).getPaletteInfo();
            Boolean r8 = r4.unlock;
            Intrinsics.checkNotNullExpressionValue(r8, "res.unlock");
            r6.setUnlock(r8.booleanValue());
            PaletteInfo r9 = MakeupService.b(this.g).getPaletteInfo();
            Long r10 = r4.bag_info.expire_at;
            Intrinsics.checkNotNullExpressionValue(r10, "res.bag_info.expire_at");
            r9.setExpireTime(r10.longValue());
            PaletteInfo r11 = MakeupService.b(this.g).getPaletteInfo();
            List<PriceItem> r12 = r4.mall_info.price_items;
            Intrinsics.checkNotNullExpressionValue(r12, "res.mall_info.price_items");
            r11.setPriceList(r12);
            PaletteInfo r13 = MakeupService.b(this.g).getPaletteInfo();
            MallItem.a r14 = MallItem.Companion;
            net.ihago.money.api.dressup.MallItem r15 = r4.mall_info;
            Intrinsics.checkNotNullExpressionValue(r15, "res.mall_info");
            Integer r1 = r4.category;
            Intrinsics.checkNotNullExpressionValue(r1, "res.category");
            r13.setMallItem(r14.b(r15, null, r1.intValue()));
            PaletteInfo r16 = MakeupService.b(this.g).getPaletteInfo();
            Integer r17 = r4.category;
            Intrinsics.checkNotNullExpressionValue(r17, "res.category");
            r16.setCategory(r17.intValue());
            return;
        }
    }

    public MakeupService() {
        this.a = "FTPalette_MakeupService";
        this.b = kotlin.k.b(MakeupService$makeupModuleData$2.INSTANCE);
        d();
        this.c = new a(this);
    }

    public static final /* synthetic */ MakeupModuleData b(MakeupService r0) {
        return r0.c();
    }

    private final MakeupModuleData c() {
        return (MakeupModuleData) this.b.getValue();
    }

    private final void d() {
        r.o().B(this.c);
    }

    @Override // com.duowan.hiyo.dress.innner.service.p
    @NotNull
    public PaletteInfo LL() {
        GetPaletteInfoReq r0 = new GetPaletteInfoReq.Builder().build();
        r.o().H(r0, new b(this));
        return c().getPaletteInfo();
    }

    @Override // com.duowan.hiyo.dress.innner.service.p
    @NotNull
    public MakeupModuleData a() {
        return c();
    }
}
