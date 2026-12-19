package com.yy.hiyo.channel.plugins.general.innerpresenter;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.component.base.ProxyPresenter;
import com.yy.hiyo.game.base.bean.GameInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class GeneralProxyPresenter extends ProxyPresenter {

    public static final class a implements h0 {
        final /* synthetic */ Function1<Boolean, Unit> a;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function1<? super Boolean, Unit> r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            this.a.invoke(Boolean.FALSE);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            this.a.invoke(Boolean.TRUE);
        }
    }

    public GeneralProxyPresenter() {
    }

    private final void Cf(String r3, Function1<? super Boolean, Unit> r4) {
        ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getDialogLinkManager().x(f0.b().e(r3).d(new a(r4)).c(true).g(true).a());
    }

    @Override // com.yy.hiyo.channel.component.base.ProxyPresenter
    protected void wf(@NotNull com.yy.hiyo.channel.base.bean.plugins.c r5, @NotNull Function1<? super Boolean, Unit> r6) {
        Intrinsics.checkNotNullParameter(r5, "params");
        Intrinsics.checkNotNullParameter(r6, "callback");
        if (getChannel().T2().W8() == false) goto L5;
        String r7 = x0.k(R.string.short_tips_channel_dialog_close_voice_chat);
    L15:
        Intrinsics.checkNotNullExpressionValue(r7, RemoteMessageConst.MessageBody.MSG);
        Cf(r7, r6);
        return;
    L5:
        c0 r0 = ServiceManagerProxy.d();
        String r1 = null;
        if (r0 == null) goto L10;
        com.yy.hiyo.game.service.i r2 = (com.yy.hiyo.game.service.i) r0.U(com.yy.hiyo.game.service.i.class);
        if (r2 == null) goto L10;
        GameInfo r8 = r2.getGameInfoByGid(r5.b);
    L11:
        Object[] r3 = new Object[1];
        if (r8 == null) goto L14;
        r1 = r8.getGname();
    L14:
        r3[0] = r1;
        r7 = x0.l(R.string.short_tips_channel_dialog_close_voice_chat_not_in_seat, r3);
    L10:
        r8 = null;
        goto L11
    }
}
