package com.yy.hiyo.wallet.prop.handler;

import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.wallet.prop.common.pannel.z;

/* JADX INFO: loaded from: classes9.dex */
public class l {
    private com.yy.framework.core.ui.dialog.frame.h a;
    private z b;
    private int c;
    private int[] d;
    private int e;

    public l(int r2) {
        this.d = new int[]{R.string.short_tips_no_buy_two, R.string.short_tips_send_gift, R.string.short_tips_no_buy_one};
        this.e = r2;
    }

    public static /* synthetic */ void a(com.yy.hiyo.user.base.freeze.a r0) {
        c(r0);
    }

    private static /* synthetic */ void c(com.yy.hiyo.user.base.freeze.a r1) {
        r1.LA(4);
    }

    private void d(String r8, int r9, String r10, String r11, int r12, int r13, boolean r14) {
        h(r10, r8, r11, r9, r13, r14);
        ((com.yy.hiyo.channel.anchorfansclub.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.anchorfansclub.b.class)).I5(r8, r12, true);
    }

    private void h(String r3, String r4, String r5, int r6, int r7, boolean r8) {
        z r9 = this.b;
        if (r9 == null) goto L5;
        r9.j();
    L5:
        Message r10 = Message.obtain();
        Bundle r11 = new Bundle();
        r11.putString("gid", r3);
        r11.putString("gameId", r3);
        r11.putString("roomId", r4);
        if (TextUtils.isEmpty(r4) == true) goto L11;
        if (r6 == 3000) goto L11;
        com.yy.hiyo.channel.base.service.j r12 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.d().U(com.yy.hiyo.channel.base.l.class)).tm(r4);
        if (r12 == null) goto L11;
        r11.putInt("plugin_type", r12.R2().yf().mode);
        r11.putBoolean("is_on_seat", r12.T2().W8());
    L11:
        boolean r13 = true;
        if (r8 == false) goto L15;
        int r14 = 1008;
    L14:
        r11.putInt("fromType", r14);
        r11.putInt("recharge_dialog_act_type", 1);
        if (this.e == 1826) goto L30;
        r13 = false;
    L30:
        r11.putBoolean("crystal_tab", r13);
        r10.setData(r11);
        r10.arg1 = this.c;
        r10.what = com.yy.appbase.a.a;
        v.r().v(r10);
        return;
    L15:
        if (r6 != 1) goto L18;
        r14 = 1010;
        goto L14
    L18:
        if (r6 != 102) goto L21;
        r14 = 1009;
        goto L14
    L21:
        if (r6 != 32) goto L23;
        r14 = 1018;
        goto L14
    L23:
        if (r6 != 3000) goto L25;
        r14 = 3005;
        goto L14
    L25:
        r14 = 4;
        goto L14
    }

    public void b() {
        m.l("SendPropFailHandle", "destroy", new Object[0]);
        com.yy.framework.core.ui.dialog.frame.h r0 = this.a;
        if (r0 == null) goto L5;
        r0.a();
        this.a = null;
    L5:
        this.b = null;
    }

    public void e(int r5) {
        ToastUtils.q(com.yy.base.g.b, String.format(x0.k(R.string.tips_vip_not_reached), new Object[]{String.valueOf(r5)}), 1);
    }

    public void f(String r9, int r10, int r11, String r12, String r13, int r14, String r15, int r16, boolean r17) {
        int r3 = 0;
        m.d("SendPropFailHandle", "sendGift onFailed code: %d, msg: %s", new Object[]{Integer.valueOf(r11), r12});
        if (r11 != 20997) goto L7;
        d(r9, r10, r13, r15, r16, r14, r17);
        return;
    L7:
        if (r11 != 20994) goto L10;
        r3 = R.string.tips_enough_gift;
    L46:
        if (r3 == 0) goto L49;
        ToastUtils.m(com.yy.base.g.b, r3, 1);
        return;
    L49:
        return;
    L10:
        if (r11 != 20992) goto L13;
        r3 = R.string.tips_gift_reach_limit;
        goto L46
    L13:
        if (r11 != 20989) goto L16;
        r3 = R.string.tips_gift_restricted;
        goto L46
    L16:
        if (r11 != 20988) goto L19;
        r3 = R.string.tips_can_not_use_gift;
        goto L46
    L19:
        if (r11 != 20499) goto L22;
        r3 = R.string.tips_gift_temp_restricted;
        goto L46
    L22:
        if (r11 != 20987) goto L25;
        r3 = R.string.tips_can_not_send_gift;
        goto L46
    L25:
        if (r11 != 20984) goto L28;
        r3 = R.string.tips_can_not_send_free_gift;
        goto L46
    L28:
        if (r11 != 20495) goto L31;
        r3 = R.string.tips_gift_intercurrent_control;
        goto L46
    L31:
        if (r11 != 20492) goto L34;
        r3 = R.string.tips_gift_service_busy;
        goto L46
    L34:
        if (r11 != 20599) goto L37;
        r3 = R.string.tips_gift_auth_fail;
        goto L46
    L37:
        if (r11 != 20995) goto L40;
        ServiceManagerProxy.c().d(com.yy.hiyo.user.base.freeze.a.class, new k());
        goto L46
    L40:
        if (r11 != 20500) goto L43;
    L45:
        r3 = R.string.tips_gift_service_error;
        goto L46
    L43:
        if (r11 != 20978) goto L45;
        r3 = R.string.tips_room_name_containt_sensitive_word;
        goto L46
    }

    public void g(z r1) {
        this.b = r1;
    }
}
