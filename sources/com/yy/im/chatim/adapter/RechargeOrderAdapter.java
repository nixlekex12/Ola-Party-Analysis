package com.yy.im.chatim.adapter;

import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.data.j;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.notify.NotifyPushToastInfo;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.o;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.hiyo.im.v;
import com.yy.weight.extensions.k;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class RechargeOrderAdapter extends AbsMsgAdapter {

    @NotNull
    private List<ImMessageDBBean> d;

    public RechargeOrderAdapter(@NotNull com.yy.im.chatim.e r2, @NotNull List<com.yy.hiyo.im.base.e> r3) {
        Intrinsics.checkNotNullParameter(r2, "msgModel");
        Intrinsics.checkNotNullParameter(r3, "listeners");
        super(r2, r3);
        this.d = new ArrayList();
    }

    public static /* synthetic */ void j(String r0, String r1, ImMessageDBBean r2, Ref$BooleanRef r3, int r4, RechargeOrderAdapter r5, ArrayList r6) {
        l(r0, r1, r2, r3, r4, r5, r6);
    }

    private final void k(final String r9, final int r10, final ImMessageDBBean r11, long r12) {
        final Ref$BooleanRef r4 = new Ref$BooleanRef();
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L7;
        o r1 = (o) r0.U(o.class);
        if (r1 == null) goto L7;
        j r2 = r1.Pk(ImMessageDBBean.class);
    L8:
        j r7 = r2;
        if (r7 != null) goto L11;
        return;
    L11:
        m.l("AbsSendMsgAdapter", "checkRechargeResultOfficeMsg payload %s,state %d, purchasePropId =%s,orderId %s,gpOrderId %s", new Object[]{r9, Integer.valueOf(r10), r11.getPostId(), r11.getOrderId(), r11.getGpOrderId()});
        final String r3 = v.e(com.yy.appbase.account.b.n(), r12);
        r7.F(new e(r9, r3, r11, r4, r10, this));
        return;
    L7:
        r2 = null;
        goto L8
    }

    private static final void l(String r17, String r18, ImMessageDBBean r19, Ref$BooleanRef r20, int r21, RechargeOrderAdapter r22, ArrayList r23) {
        Intrinsics.checkNotNullParameter(r19, "$imMessage");
        Intrinsics.checkNotNullParameter(r20, "$hadDb");
        Intrinsics.checkNotNullParameter(r22, "this$0");
        m.l("AbsSendMsgAdapter", "checkRechargeResultOfficeMsg onLoaded dbList.size: %d", new Object[]{Integer.valueOf(r.t(r23))});
        if (r.f(r23) == true) goto L48;
        Intrinsics.checkNotNullExpressionValue(r23, "dbList");
        int r5 = kotlin.collections.r.o(r23);
    L6:
        if ((-1) >= r5) goto L48;
        ImMessageDBBean r9 = (ImMessageDBBean) r23.get(r5);
        if (r9 == null) goto L47;
        if (r17 == null) goto L47;
        if (p1.k(r9.getSessionId(), r18) == false) goto L47;
        if (r9.getMsgType() != 26) goto L47;
        if (Intrinsics.c(r17, r9.getOrderId()) == true) goto L20;
        if (CommonExtensionsKt.k(r19.getGpOrderId()) == false) goto L47;
        if (Intrinsics.c(r19.getGpOrderId(), r9.getGpOrderId()) == false) goto L47;
    L20:
        r20.element = true;
        if (r19.getDiamondNum() > 0) goto L26;
        if (r9.getDiamondNum() < 0) goto L26;
        r19.setDiamondNum(r9.getDiamondNum());
    L26:
        if (r21 == r9.getOrderState()) goto L29;
        String r6 = r19.getOrderId();
        Intrinsics.checkNotNullExpressionValue(r6, "imMessage.orderId");
        r22.n(r6, r22.m(r19), r19.getOrderState(), r9.getPostType());
    L29:
        if (r21 == 2) goto L31;
    L33:
        r22.o(r19, r9);
        r9.setOrderState(r21);
        if (TextUtils.isEmpty(r19.getGpOrderId()) == true) goto L37;
        r9.setGpOrderId(r19.getGpOrderId());
    L37:
        if (CommonExtensionsKt.k(r19.getReserve2()) == false) goto L40;
        r9.setReserve2(r19.getReserve2());
    L40:
        if (CommonExtensionsKt.k(r19.getReserve3()) == false) goto L43;
        r9.setReserve3(r19.getReserve3());
    L43:
        if (CommonExtensionsKt.k(r19.getReserve4()) == false) goto L45;
        r9.setReserve4(r19.getReserve4());
    L45:
        r22.i(r9, 0);
    L32:
        boolean r4 = true;
    L49:
        if (r4 == true) goto L54;
        super.b(r19);
        m.l("AbsSendMsgAdapter", "dbListHasResult false, payload = %s, state = %d", new Object[]{r17, Integer.valueOf(r21)});
        if (r21 == 10) goto L54;
        r22.g(r19);
    L54:
        if (r20.element == true) goto L56;
        String r3 = r19.getOrderId();
        Intrinsics.checkNotNullExpressionValue(r3, "imMessage.orderId");
        r22.n(r3, r22.m(r19), r19.getOrderState(), r19.getPostType());
    L56:
        r22.d.remove(r19);
        ImMessageDBBean r0 = (ImMessageDBBean) kotlin.collections.r.j0(r22.d);
        if (r0 == null) goto L68;
        r22.k(r0.getOrderId(), r0.getOrderState(), r0, r0.getUid());
        return;
    L68:
        return;
    L31:
        if (r9.getOrderState() != 2) goto L33;
    L47:
        r5 = r5 - 1;
    L48:
        r4 = false;
        goto L49
    }

    private final long m(ImMessageDBBean r3) {
        if (TextUtils.isEmpty(r3.getReserve4()) == false) goto L6;
        return r3.getDiamondNum();
    L6:
        return p1.P(r3.getReserve4());
    }

    private final void n(String r7, long r8, int r10, int r11) {
        if (2 == r10) goto L7;
        if (11 == r10) goto L7;
        return;
    L7:
        if (2 == r10) goto L9;
        d0 r9 = d0.a;
        String r12 = x0.k(R.string.short_tip_push_recharge_success);
        Intrinsics.checkNotNullExpressionValue(r12, "getString(R.string.short…ip_push_recharge_success)");
        String r13 = String.format(r12, Arrays.copyOf(new Object[]{r7}, 1));
        Intrinsics.checkNotNullExpressionValue(r13, "format(format, *args)");
        String r14 = "11";
    L18:
        Message r15 = Message.obtain();
        r15.what = com.yy.framework.core.d.MSG_SHOW_NOTIFY_TOAST;
        NotifyPushToastInfo r16 = new NotifyPushToastInfo();
        r16.setPushType(1);
        r16.setPushContent(r13);
        r16.setJumpType(0);
        r16.setExtraString1(r14);
        r16.setExtraString2(r7);
        r16.setImgResId(R.drawable.icon_recharge_account_avatar);
        Bundle r17 = new Bundle();
        r17.putSerializable("base_toast_info_type", r16);
        r17.putString("push_source", r14);
        r15.setData(r17);
        com.yy.framework.core.v.r().v(r15);
        return;
    L9:
        if (r8 > 0) goto L13;
        m.l("AbsSendMsgAdapter", "notifyRechargeResult return", new Object[0]);
        return;
    L13:
        if (r11 != 1826) goto L15;
        d0 r18 = d0.a;
        String r19 = x0.k(R.string.short_tip_push_crystal);
        Intrinsics.checkNotNullExpressionValue(r19, "getString(R.string.short_tip_push_crystal)");
        r13 = String.format(r19, Arrays.copyOf(new Object[]{String.valueOf(r8)}, 1));
    L16:
        Intrinsics.checkNotNullExpressionValue(r13, "format(format, *args)");
        r14 = "12";
        goto L18
    L15:
        d0 r110 = d0.a;
        String r111 = x0.k(R.string.short_tip_push_diamond);
        Intrinsics.checkNotNullExpressionValue(r111, "getString(R.string.short_tip_push_diamond)");
        r13 = String.format(r111, Arrays.copyOf(new Object[]{String.valueOf(r8)}, 1));
        goto L16
    }

    private final void o(ImMessageDBBean r4, ImMessageDBBean r5) {
        m.l("AbsSendMsgAdapter", "updateGiftBagName " + r4.getPostId() + " name " + r4.getToUserName(), new Object[0]);
        if (CommonExtensionsKt.k(r4.getPostId()) == false) goto L6;
        r5.setPostId(r4.getPostId());
    L6:
        if (CommonExtensionsKt.k(r4.getToUserName()) == false) goto L9;
        r5.setToUserName(r4.getToUserName());
        return;
    }

    @Override // com.yy.im.chatim.adapter.AbsMsgAdapter, com.yy.im.chatim.inter.a
    public void b(@Nullable ImMessageDBBean r8) {
        if (r8 != null) goto L5;
        return;
    L5:
        if (1 == r8.getOrderState()) goto L15;
        if (10 == r8.getOrderState()) goto L15;
        if (11 == r8.getOrderState()) goto L15;
        if (12 == r8.getOrderState()) goto L15;
        if (2 == r8.getOrderState()) goto L15;
        return;
    L15:
        if (this.d.isEmpty() == false) goto L17;
        k(r8.getOrderId(), r8.getOrderState(), r8, r8.getUid());
    L17:
        this.d.add(r8);
    }

    @Override // com.yy.im.chatim.adapter.AbsMsgAdapter
    public void i(@Nullable final ImMessageDBBean r2, int r3) {
        if (r2 != null) goto L4;
        return;
    L4:
        r2.setStatus(r3);
        if (r3 != 2) goto L7;
    L11:
        r2.setReserve2("");
    L12:
        super.b(r2);
        k.w(this, new RechargeOrderAdapter$updateMessage$1(r2));
        return;
    L7:
        if (r3 == 10) goto L11;
        if (r3 == 12) goto L11;
        goto L11
    }
}
