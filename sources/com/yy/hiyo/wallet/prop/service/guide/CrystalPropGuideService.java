package com.yy.hiyo.wallet.prop.service.guide;

import com.squareup.wire.AndroidMessage;
import com.yy.base.logger.m;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import com.yy.hiyo.wallet.base.service.guide.PropGuideData;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.itemguide.ClickItemEntryReq;
import net.ihago.money.api.itemguide.ClickItemEntryRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class CrystalPropGuideService implements com.yy.hiyo.wallet.base.service.a {

    @Nullable
    private com.yy.hiyo.wallet.prop.service.guide.a a;

    @NotNull
    private final j b;

    public static final class a extends k<ClickItemEntryRes> {
        final /* synthetic */ Function2<Long, String, Unit> g;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function2<? super Long, ? super String, Unit> r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((ClickItemEntryRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            Function2<Long, String, Unit> r0 = this.g;
            if (r0 == null) goto L5;
            r0.invoke(Long.valueOf(r5), r4);
        L5:
            m.l("CrystalPropGuideService", "requestReportCompleteSendGiftGuide, onError: code=" + r5 + ",msg=" + r4, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((ClickItemEntryRes) r1, r2, r4);
        }

        public void x(@NotNull ClickItemEntryRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, "res");
            Function2<Long, String, Unit> r5 = this.g;
            if (r5 == null) goto L6;
            r5.invoke(Long.valueOf(r4), r6);
        L6:
            if (r4 == 0) goto L9;
            m.l("CrystalPropGuideService", "requestReportCompleteSendGiftGuide, onResponse: code=" + r4 + ",msg=" + r6, new Object[0]);
            return;
        }
    }

    public CrystalPropGuideService() {
        this.b = kotlin.k.b(CrystalPropGuideService$mPropGuideData$2.INSTANCE);
    }

    private final PropGuideData e() {
        return (PropGuideData) this.b.getValue();
    }

    @Override // com.yy.hiyo.wallet.base.service.a
    @NotNull
    public PropGuideData a() {
        return e();
    }

    @Override // com.yy.hiyo.wallet.base.service.a
    public void b(@Nullable Function2<? super Long, ? super String, Unit> r4) {
        ClickItemEntryReq r0 = new ClickItemEntryReq.Builder().build();
        r.o().M(r0, new a(r4));
    }

    @Override // com.yy.hiyo.wallet.base.service.a
    public void c() {
        com.yy.hiyo.wallet.prop.service.guide.a r0 = this.a;
        if (r0 == null) goto L5;
        r.o().S(r0);
    L5:
        this.a = null;
    }

    @Override // com.yy.hiyo.wallet.base.service.a
    public void d() {
        if (this.a == null) goto L5;
        return;
    L5:
        this.a = new com.yy.hiyo.wallet.prop.service.guide.a(e());
        r.o().B(this.a);
    }
}
