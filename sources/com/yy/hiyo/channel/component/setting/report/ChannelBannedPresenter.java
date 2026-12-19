package com.yy.hiyo.channel.component.setting.report;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.d1;
import com.yy.hiyo.channel.base.bean.NotifyDataDefine;
import com.yy.hiyo.channel.base.bean.q;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.inform.srv.mgr.PunishType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ChannelBannedPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {

    @NotNull
    public static final a i = null;

    @NotNull
    private final com.yy.hiyo.mvp.base.j.a<q> h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        i = new a(null);
    }

    public ChannelBannedPresenter() {
        this.h = new com.yy.hiyo.channel.component.setting.report.a(this);
    }

    public static /* synthetic */ void jf(ChannelBannedPresenter r0, q r1) {
        kf(r0, r1);
    }

    private static final void kf(ChannelBannedPresenter r10, q r11) {
        Intrinsics.checkNotNullParameter(r10, "this$0");
        if (r11.b != q.b.q0) goto L16;
        com.yy.base.logger.m.l("ChannelBannedPresenter", "UriFreeSitDownApply", new Object[0]);
        long r0 = d1.n("key_sit_down_last_show_time", 0);
        NotifyDataDefine.FreeSitDownApply r2 = r11.c.i0;
        if (r2 != null) goto L7;
        return;
    L7:
        if (r2.uid != com.yy.appbase.account.b.n()) goto L9;
        return;
    L9:
        if ((System.currentTimeMillis() - r0) <= 900000) goto L19;
        com.yy.hiyo.report.base.a r1 = (com.yy.hiyo.report.base.a) ServiceManagerProxy.getService(com.yy.hiyo.report.base.a.class);
        NotifyDataDefine.FreeSitDownApply r3 = r11.c.i0;
        long r4 = r3.uid;
        int r5 = r3.seat;
        String r6 = r3.cid;
        Intrinsics.checkNotNullExpressionValue(r6, "it.notify.mFreeSitDownApply.cid");
        String r7 = r11.c.i0.nick;
        Intrinsics.checkNotNullExpressionValue(r7, "it.notify.mFreeSitDownApply.nick");
        String r8 = r11.c.i0.avatar;
        Intrinsics.checkNotNullExpressionValue(r8, "it.notify.mFreeSitDownApply.avatar");
        String r9 = r10.cf();
        com.yy.hiyo.channel.base.service.d1 r12 = r10.getChannel().t3();
        if (r12 == null) goto L13;
        Object r13 = Integer.valueOf(r12.d4());
    L14:
        r1.Vy(r4, r5, r6, r7, r8, r9, String.valueOf(r13));
        return;
    L13:
        r13 = "";
        goto L14
    L19:
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "page");
        super.Fc(r3, r4);
        if (r4 == true) goto L6;
        L2().a(this.h);
        ((com.yy.hiyo.report.base.a) ServiceManagerProxy.getService(com.yy.hiyo.report.base.a.class)).om(new PunishType[]{PunishType.PT_ENTER_ANY_ROOM, PunishType.PT_DEV_ENTER_ANY_ROOM});
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        L2().b(this.h);
    }
}
