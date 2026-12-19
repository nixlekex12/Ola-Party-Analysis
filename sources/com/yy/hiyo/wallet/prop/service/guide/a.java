package com.yy.hiyo.wallet.prop.service.guide;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.logger.m;
import com.yy.hiyo.proto.callback.e;
import com.yy.hiyo.proto.callback.f;
import com.yy.hiyo.wallet.base.service.guide.PropGuideData;
import com.yy.hiyo.wallet.base.service.guide.b;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.itemguide.GuideNotify;
import net.ihago.money.api.itemguide.GuideNotifyUri;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class a implements f<GuideNotify> {

    @NotNull
    private final PropGuideData a;

    public a(@NotNull PropGuideData r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        this.a = r2;
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ long Yz() {
        return com.yy.hiyo.proto.notify.a.c(this);
    }

    public void a(@NotNull GuideNotify r18) {
        Intrinsics.checkNotNullParameter(r18, "notify");
        m.l("CrystalPropGuideNotify", "onNotify:" + r18.uri + ", propId:" + r18.gift_id + " , guide_msg:" + r18.guide_msg, new Object[0]);
        Integer r1 = r18.uri;
        int r2 = GuideNotifyUri.UriGuidePropEntryTipsNotify.getValue();
        if (r1 != null) goto L6;
    L7:
        int r3 = GuideNotifyUri.UriGuideFirstReceiveNotify.getValue();
        if (r1 != null) goto L11;
    L13:
        int r4 = GuideNotifyUri.UriGuideCrystalNotify.getValue();
        if (r1 != null) goto L17;
    L18:
        int r5 = GuideNotifyUri.UriGuideCrystalShareNotify.getValue();
        if (r1 != null) goto L22;
    L25:
        int r6 = GuideNotifyUri.UriGuideReceivePropShareNotify.getValue();
        if (r1 != null) goto L29;
    L31:
        com.yy.hiyo.wallet.base.service.guide.a r7 = null;
    L32:
        PropGuideData r8 = this.a;
        Integer r0 = r18.uri;
        Intrinsics.checkNotNullExpressionValue(r0, "notify.uri");
        r8.addNotify(new b(r0.intValue(), 1, r7));
        return;
    L29:
        if (r1.intValue() != r6) goto L31;
        int r11 = (int) r18.gift_id.longValue();
        Long r9 = r18.sender_uid;
        Intrinsics.checkNotNullExpressionValue(r9, "notify.sender_uid");
        long r12 = r9.longValue();
        String r14 = r18.sender_nick;
        Intrinsics.checkNotNullExpressionValue(r14, "notify.sender_nick");
        String r15 = r18.icon_url;
        Intrinsics.checkNotNullExpressionValue(r15, "notify.icon_url");
        r7 = new com.yy.hiyo.wallet.base.service.guide.a(r11, r12, r14, r15);
    L24:
        String r10 = r18.guide_msg;
        Intrinsics.checkNotNullExpressionValue(r10, "notify.guide_msg");
        r7.h(r10);
        String r13 = r18.key;
        Intrinsics.checkNotNullExpressionValue(r13, "notify.key");
        r7.i(r13);
        String r16 = r18.val;
        Intrinsics.checkNotNullExpressionValue(r16, "notify.`val`");
        r7.k(r16);
        Boolean r17 = r18.is_new;
        Intrinsics.checkNotNullExpressionValue(r17, "notify.is_new");
        r7.j(r17.booleanValue());
        goto L32
    L22:
        if (r1.intValue() != r5) goto L25;
        int r19 = (int) r18.gift_id.longValue();
        Long r20 = r18.sender_uid;
        Intrinsics.checkNotNullExpressionValue(r20, "notify.sender_uid");
        long r110 = r20.longValue();
        String r111 = r18.sender_nick;
        Intrinsics.checkNotNullExpressionValue(r111, "notify.sender_nick");
        String r21 = r18.icon_url;
        Intrinsics.checkNotNullExpressionValue(r21, "notify.icon_url");
        r7 = new com.yy.hiyo.wallet.base.service.guide.a(r19, r110, r111, r21);
        goto L24
    L17:
        if (r1.intValue() == r4) goto L31;
    L11:
        if (r1.intValue() != r3) goto L13;
        int r22 = (int) r18.gift_id.longValue();
        Long r23 = r18.sender_uid;
        Intrinsics.checkNotNullExpressionValue(r23, "notify.sender_uid");
        long r24 = r23.longValue();
        String r112 = r18.sender_nick;
        Intrinsics.checkNotNullExpressionValue(r112, "notify.sender_nick");
        String r113 = r18.icon_url;
        Intrinsics.checkNotNullExpressionValue(r113, "notify.icon_url");
        r7 = new com.yy.hiyo.wallet.base.service.guide.a(r22, r24, r112, r113);
        goto L32
    L6:
        if (r1.intValue() == r2) goto L31;
        goto L7
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ boolean g0() {
        return e.a(this);
    }

    @Override // com.yy.hiyo.proto.notify.b
    @NotNull
    public String h1() {
        return "net.ihago.money.api.itemguide";
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ boolean od() {
        return com.yy.hiyo.proto.notify.a.a(this);
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* bridge */ /* synthetic */ void u(Object r1) {
        a((GuideNotify) r1);
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ Class zJ() {
        return com.yy.hiyo.proto.notify.a.b(this);
    }
}
