package com.yy.hiyo.channel.component.updatetip;

import android.os.Message;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class UpdateTipPresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> {

    @NotNull
    private final Runnable h;

    public UpdateTipPresenter() {
        this.h = new b();
    }

    public static /* synthetic */ void jf() {
        lf();
    }

    private static final void lf() {
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
    }

    public final void kf(boolean r3) {
        Message r0 = new Message();
        r0.what = com.yy.hiyo.mixmodule.base.b.h;
        r0.arg1 = 12;
        v.r().v(r0);
        if (r3 == false) goto L6;
        a.a.b(getChannel().e(), getChannel().R2().yf().getPluginId());
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        u.Z(this.h);
        ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getDialogLinkManager().a();
    }
}
