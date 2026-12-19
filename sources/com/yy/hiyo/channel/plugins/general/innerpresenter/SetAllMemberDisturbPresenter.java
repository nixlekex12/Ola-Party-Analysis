package com.yy.hiyo.channel.plugins.general.innerpresenter;

import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.dialog.k0;
import com.yy.appbase.ui.dialog.l0;
import com.yy.base.logger.m;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.NotifyDataDefine;
import com.yy.hiyo.channel.base.bean.q;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class SetAllMemberDisturbPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {

    @NotNull
    private final com.yy.hiyo.channel.base.callback.h h;

    public static final class a implements l0 {
        final /* synthetic */ SetAllMemberDisturbPresenter a;
        final /* synthetic */ boolean b;

        a(SetAllMemberDisturbPresenter r1, boolean r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.ui.dialog.l0
        public void onOk() {
            com.yy.appbase.service.k r0 = (com.yy.appbase.service.k) ServiceManagerProxy.getService(com.yy.appbase.service.k.class);
            if (r0 == null) goto L6;
            r0.Bw(this.a.e(), this.b);
            return;
        }
    }

    public SetAllMemberDisturbPresenter() {
        this.h = new i(this);
    }

    public static /* synthetic */ void jf(SetAllMemberDisturbPresenter r0, Integer r1) {
        nf(r0, r1);
    }

    public static /* synthetic */ void kf(SetAllMemberDisturbPresenter r0, String r1, q r2) {
        mf(r0, r1, r2);
    }

    private final void lf(boolean r8) {
        k0 r6 = new k0(x0.k(R.string.tips_set_all_member_disturb_new), x0.k(R.string.enable_channel_msg_notice), 0, true, new a(this, r8));
        r6.f(false);
        new com.yy.framework.core.ui.dialog.frame.h(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext()).x(r6);
    }

    private static final void mf(SetAllMemberDisturbPresenter r3, String r4, q r5) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r5.b != q.b.a0) goto L13;
        q.a r0 = r5.c;
        if (r0 == null) goto L14;
        NotifyDataDefine.SetAllMemeberDistrub r1 = r0.Y;
        if (r1 != null) goto L9;
        return;
    L9:
        if (Intrinsics.c(r4, r1.cid) == false) goto L11;
        m.l("SetAllMemberDisturbPresenter", "showDialog", new Object[0]);
        r3.lf(false);
        return;
    L11:
        m.l("SetAllMemberDisturbPresenter", "channelId not right, service:%s, self:%s", new Object[]{r5.c.Y.cid, r4});
        return;
    L14:
        return;
    }

    private static final void nf(SetAllMemberDisturbPresenter r1, Integer r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 != null) goto L6;
        return;
    L6:
        if (r2.intValue() != 1) goto L9;
        r1.lf(true);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r3) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super.mo751if(r3);
        ((l) ServiceManagerProxy.getService(l.class)).Cb(this.h);
        com.yy.appbase.service.k r4 = (com.yy.appbase.service.k) ServiceManagerProxy.getService(com.yy.appbase.service.k.class);
        if (r4 == null) goto L6;
        r4.gv(e(), new h(this));
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        ((l) ServiceManagerProxy.getService(l.class)).Fl(this.h);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }
}
