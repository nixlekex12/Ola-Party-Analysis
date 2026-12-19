package com.yy.hiyo.channel.module.main.exit;

import android.os.Message;
import androidx.annotation.Nullable;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.env.l;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelLeaveResp;
import com.yy.hiyo.channel.base.bean.MyChannelControlConfig;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.j;

/* JADX INFO: loaded from: classes7.dex */
public class b {
    private static ChannelLeaveResp c;
    private final String a;
    private final String b;

    class a implements Runnable {
        final /* synthetic */ Message a;

        a(Message r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            v.r().v(this.a);
        }
    }

    public b(String r1, String r2) {
        this.a = r1;
        this.b = r2;
    }

    public static /* synthetic */ void a(j r0, ChannelDetailInfo r1, ChannelLeaveResp r2, MyChannelControlConfig r3) {
        d(r0, r1, r2, r3);
    }

    public static void b(final j r3, final ChannelLeaveResp r4, ChannelPluginData r5) {
        d1 r0 = r3.t3();
        ChannelLeaveResp r1 = c;
        if (r1 != null) goto L5;
    L7:
        c = r4;
        if (l.x0 == false) goto L10;
        return;
    L10:
        final ChannelDetailInfo r2 = r3.x().a1();
        if (r2 == null) goto L31;
        if (r0 != null) goto L14;
        return;
    L14:
        if (r2.baseInfo.isLoopMicRoom() == true) goto L20;
        if (r2.baseInfo.isGroupParty() == true) goto L20;
        if (r0.S1() == false) goto L20;
    L29:
        r3.T2().w6();
        ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.d().U(com.yy.hiyo.channel.base.l.class)).SJ(new com.yy.hiyo.channel.module.main.exit.a(r3, r2, r4));
        g(c(r3, r4, r5), r3.e(), r3.x3(), r5);
        return;
    L20:
        if (r2.baseInfo.isLoopMicRoom() == true) goto L26;
        if (r2.baseInfo.isGroupParty() == false) goto L26;
        if (r0.N() == true) goto L29;
    L26:
        if (r2.baseInfo.isLoopMicRoom() == true) goto L28;
        return;
    L28:
        if (r3.T2().eg() == true) goto L29;
        return;
    L31:
        return;
    L5:
        if (r1.isNetErrorLocalCloseData() == false) goto L7;
    }

    private static com.yy.hiyo.channel.module.endpage.data.d c(j r9, ChannelLeaveResp r10, ChannelPluginData r11) {
        com.yy.hiyo.channel.module.endpage.data.d r0 = null;
        if (r11 != null) goto L5;
    L19:
        if (r0 == null) goto L21;
        r0.g(r10);
    L21:
        return r0;
    L5:
        if (r11.mode != 14) goto L19;
        Object r1 = r9.x().Df();
        if ((r1 instanceof com.yy.hiyo.channel.module.endpage.data.d) == false) goto L17;
        com.yy.hiyo.channel.module.endpage.data.d r2 = (com.yy.hiyo.channel.module.endpage.data.d) r1;
        long r3 = com.yy.hiyo.channel.cbase.utils.a.b();
        if (r3 > r2.a()) goto L11;
    L18:
        r9.x().M0(null);
        r0 = r2;
        goto L19
    L11:
        if (r2.a() <= 0) goto L18;
        long r4 = (r3 - r2.a()) / 1000;
        if (r11.isVideoMode() == false) goto L15;
        r2.j(r2.e() + ((int) r4));
    L16:
        r2.f(0);
        r2.i(r2.c() + r2.e());
        goto L18
    L15:
        r2.h(r2.c() + ((int) r4));
        goto L16
    L17:
        r2 = null;
        goto L18
    }

    private static /* synthetic */ void d(j r1, ChannelDetailInfo r2, ChannelLeaveResp r3, MyChannelControlConfig r4) {
        new b(r1.e(), p1.I(r2.baseInfo.tag.getFirstTag().getName())).e(r4.resultConditionMin, true, r3);
    }

    public static void f() {
        c = null;
    }

    static void g(@Nullable com.yy.hiyo.channel.module.endpage.data.d r1, String r2, String r3, ChannelPluginData r4) {
        if (r4 == null) goto L5;
        com.yy.hiyo.channel.module.endpage.data.a r0 = new com.yy.hiyo.channel.module.endpage.data.a(r4, r2, r3, r1);
        Message r5 = new Message();
        r5.what = com.yy.appbase.a.r;
        r5.arg1 = 2;
        r5.arg2 = -1;
        r5.obj = r0;
        u.X(new a(r5), 200);
        return;
    }

    public void e(int r1, boolean r2, ChannelLeaveResp r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.isSuccess() == false) goto L9;
        if (r2 == false) goto L10;
        int r4 = r3.getShowTime() / 60;
        return;
    L10:
        return;
    }
}
