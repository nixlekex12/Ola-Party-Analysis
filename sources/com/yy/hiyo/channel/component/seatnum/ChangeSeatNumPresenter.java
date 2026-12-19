package com.yy.hiyo.channel.component.seatnum;

import androidx.fragment.app.FragmentActivity;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.dialog.m0;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.LocalSeatPatternBean;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.x;
import com.yy.hiyo.channel.base.service.plugin.b;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.creator.service.d;
import com.yy.yylite.commonbase.hiido.i;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ChangeSeatNumPresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> implements d {

    @NotNull
    private final a h;

    public static final class a implements com.yy.hiyo.channel.base.service.plugin.a.b {
        final /* synthetic */ ChangeSeatNumPresenter a;

        a(ChangeSeatNumPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void JI(boolean r1, ChannelDetailInfo r2, x r3) {
            b.a(this, r1, r2, r3);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void fh(String r1, ChannelPluginData r2) {
            b.b(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void n9(String r1, boolean r2) {
            b.d(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public void q5(@Nullable String r1, @Nullable ChannelPluginData r2, @Nullable ChannelPluginData r3) {
            ChangeSeatNumPresenter.kf(this.a);
        }
    }

    public ChangeSeatNumPresenter() {
        this.h = new a(this);
    }

    public static /* synthetic */ void jf(ChangeSeatNumPresenter r0, Boolean r1) {
        pf(r0, r1);
    }

    public static final /* synthetic */ void kf(ChangeSeatNumPresenter r0) {
        r0.lf();
    }

    private final void lf() {
        ((com.yy.hiyo.channel.creator.service.a) ServiceManagerProxy.getService(com.yy.hiyo.channel.creator.service.a.class)).j();
        getChannel().R2().k1(this.h);
    }

    private final com.yy.yylite.commonbase.hiido.a mf() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823");
        Intrinsics.checkNotNullExpressionValue(r0, "obtain().eventId(\"20028823\")");
        return r0;
    }

    private final boolean nf(int r2) {
        if (r2 != 4) goto L5;
    L7:
        return true;
    L5:
        if (r2 == 5) goto L7;
        return false;
    }

    private static final void pf(ChangeSeatNumPresenter r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        ((com.yy.hiyo.channel.cbase.context.c) r1.getMvpContext()).getDialogLinkManager().a();
        ((com.yy.hiyo.channel.creator.service.a) ServiceManagerProxy.getService(com.yy.hiyo.channel.creator.service.a.class)).j();
        if (r2.booleanValue() == true) goto L6;
        ToastUtils.l(((com.yy.hiyo.channel.cbase.context.c) r1.getMvpContext()).getContext(), R.string.mic_num_change_fail_toast);
        return;
    }

    private final int qf(int r2) {
        switch(r2) {
            case 1: goto L9;
            case 2: goto L7;
            case 3: goto L6;
            case 4: goto L7;
            case 5: goto L6;
            case 6: goto L5;
            case 7: goto L7;
            default: goto L9;
        };
    L5:
        return 9;
    L6:
        return 12;
    L7:
        return 10;
    L9:
        return 8;
    }

    private final void rf(int r4) {
        com.yy.yylite.commonbase.hiido.a r0 = mf().p("function_id", "room_seat_window_sure_click").p("uid", String.valueOf(com.yy.appbase.account.b.n())).p("gid", cf()).p("seat_num", String.valueOf(qf(r4)));
        if (nf(r4) == false) goto L5;
        String r5 = "1";
    L6:
        i.O(r0.p("host_statu", r5));
        return;
    L5:
        r5 = "2";
        goto L6
    }

    private final void sf(int r4) {
        com.yy.yylite.commonbase.hiido.a r0 = mf().p("function_id", "room_seat_window_show").p("uid", String.valueOf(com.yy.appbase.account.b.n())).p("room_id", getChannel().e());
        if (nf(r4) == false) goto L5;
        String r5 = "1";
    L6:
        i.O(r0.p("host_statu", r5));
        return;
    L5:
        r5 = "2";
        goto L6
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        getChannel().R2().k1(this.h);
        ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getDialogLinkManager().a();
        ((com.yy.hiyo.channel.creator.service.a) ServiceManagerProxy.getService(com.yy.hiyo.channel.creator.service.a.class)).j();
    }

    public final void tf() {
        getChannel().R2().Y2(this.h);
        int r1 = getChannel().T2().qf();
        if (Intrinsics.c(cf(), "chat") == false) goto L12;
        ArrayList r2 = new ArrayList();
        Iterator<T> r5 = getChannel().T2().Z0().iterator();
    L6:
        if (r5.hasNext() == false) goto L10;
        LocalSeatPatternBean r6 = (LocalSeatPatternBean) r5.next();
        if (Intrinsics.c(r6.getPluginId(), "chat") == false) goto L6;
        r2.addAll(r6.getPatterns());
        goto L6
    L10:
        com.yy.hiyo.channel.creator.service.a r0 = (com.yy.hiyo.channel.creator.service.a) ServiceManagerProxy.getService(com.yy.hiyo.channel.creator.service.a.class);
        FragmentActivity r3 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "mvpContext.context");
        r0.pE(r3, r2, r1, this);
        sf(r1);
        return;
    L12:
        if (Intrinsics.c(cf(), "celebrate") == false) goto L21;
        com.yy.hiyo.channel.creator.service.a r4 = (com.yy.hiyo.channel.creator.service.a) ServiceManagerProxy.getService(com.yy.hiyo.channel.creator.service.a.class);
        FragmentActivity r7 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "mvpContext.context");
        r4.Rk(r7, r1, this);
        return;
    }

    @Override // com.yy.hiyo.channel.creator.service.d
    public void vd(int r3) {
        m0 r0 = new m0();
        ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getDialogLinkManager().x(r0);
        getChannel().T2().N2(r3, new com.yy.hiyo.channel.component.seatnum.a(this));
        if (B() == 22) goto L6;
        rf(r3);
        return;
    }
}
