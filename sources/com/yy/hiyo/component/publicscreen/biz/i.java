package com.yy.hiyo.component.publicscreen.biz;

import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.cbase.publicscreen.msg.PureTextMsg;
import com.yy.hiyo.component.publicscreen.transform.k0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class i {

    @NotNull
    private final e a;

    public static final class a implements t {
        final /* synthetic */ PureTextMsg a;
        final /* synthetic */ long b;
        final /* synthetic */ i c;
        final /* synthetic */ j d;

        a(PureTextMsg r1, long r2, i r4, j r5) {
            this.a = r1;
            this.b = r2;
            this.c = r4;
            this.d = r5;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r1, long r2) {
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<? extends UserInfoKS> r10) {
            Intrinsics.checkNotNullParameter(r10, "userInfo");
            PureTextMsg r0 = this.a;
            long r1 = this.b;
            i r3 = this.c;
            j r4 = this.d;
            List<MsgSection> r5 = r0.getSections();
            com.yy.hiyo.component.publicscreen.msg.d.a r6 = com.yy.hiyo.component.publicscreen.msg.d.a;
            String r11 = r10.get(0).nick;
            if (r11 != null) goto L5;
            r11 = "";
        L5:
            Intrinsics.checkNotNullExpressionValue(r11, "userInfo.get(0).nick ?: \"\"");
            r5.add(0, r6.b(r11, r1));
            k0.i(r0);
            r0.setMsgState(1);
            e r12 = i.b(r3);
            Intrinsics.checkNotNullExpressionValue(r0, "localPureTextMsg");
            r12.a(r0);
            r4.v().isInvited = false;
        }
    }

    public i(@NotNull e r2) {
        Intrinsics.checkNotNullParameter(r2, "msgHandler");
        this.a = r2;
    }

    public static /* synthetic */ void a(PureTextMsg r0, UserInfoKS r1, long r2, i r4, j r5) {
        d(r0, r1, r2, r4, r5);
    }

    public static final /* synthetic */ e b(i r0) {
        return r0.a;
    }

    private static final void d(PureTextMsg r2, UserInfoKS r3, long r4, i r6, j r7) {
        Intrinsics.checkNotNullParameter(r3, "$info");
        Intrinsics.checkNotNullParameter(r6, "this$0");
        Intrinsics.checkNotNullParameter(r7, "$it");
        List<MsgSection> r0 = r2.getSections();
        com.yy.hiyo.component.publicscreen.msg.d.a r1 = com.yy.hiyo.component.publicscreen.msg.d.a;
        String r5 = r3.nick;
        if (r5 != null) goto L5;
        r5 = "";
    L5:
        r0.add(0, r1.b(r5, r4));
        k0.i(r2);
        r2.setMsgState(1);
        e r8 = r6.a;
        Intrinsics.checkNotNullExpressionValue(r2, "localPureTextMsg");
        r8.a(r2);
        r7.v().isInvited = false;
    }

    public final void c() {
        final j r0 = this.a.getChannel();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.v().isInvited == false) goto L15;
        final PureTextMsg r2 = com.yy.hiyo.component.publicscreen.j.F(r0.e(), x0.k(R.string.tips_be_invited_public_screen_msg), r0.t3().H1(r0.v().showTipsUid), r0.v().showTipsUid);
        final long r7 = com.yy.appbase.account.b.n();
        com.hgrouter.service.b r1 = ServiceManagerProxy.getService(g0.class);
        Intrinsics.checkNotNullExpressionValue(r1, "getService(IUserInfoService::class.java)");
        g0 r9 = (g0) r1;
        if (r7 <= 0) goto L16;
        if (r9 == null) goto L17;
        final UserInfoKS r5 = r9.u3(r7);
        Intrinsics.checkNotNullExpressionValue(r5, "userInfoService.getUserInfo(uid)");
        if (r5.ver <= 0) goto L12;
        u.W(new h(r2, r5, r7, this, r0));
        return;
    L12:
        r9.EB(r7, new a(r2, r7, this, r0));
        return;
    L17:
        return;
    L16:
        return;
    }
}
