package com.yy.hiyo.channel.plugins.general.innerpresenter;

import android.view.View;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.component.announcement.NoticePresenter;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.mvp.base.callback.n;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class GeneralNoticePresenter extends NoticePresenter {
    public GeneralNoticePresenter() {
    }

    public static /* synthetic */ void Ff(String r0, GeneralNoticePresenter r1) {
        Hf(r0, r1);
    }

    private final void Gf(final String r3) {
        u.X(n.f(this, new a(r3, this)), 200);
    }

    private static final void Hf(String r7, GeneralNoticePresenter r8) {
        Intrinsics.checkNotNullParameter(r7, "$notice");
        Intrinsics.checkNotNullParameter(r8, "this$0");
        BaseImMsg r9 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8().T("", r7, 15, r8.getChannel().x().U5(null).baseInfo.ownerUid);
        com.yy.hiyo.channel.cbase.publicscreen.callback.j r10 = ((IPublicScreenModulePresenter) r8.getPresenter(IPublicScreenModulePresenter.class)).pf();
        if (r10 == null) goto L6;
        r10.b8(r9);
        return;
    }

    @Override // com.yy.hiyo.channel.component.announcement.NoticePresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r6) {
        Intrinsics.checkNotNullParameter(r6, "mvpContext");
        super.mo751if(r6);
        d1 r7 = getChannel().t3();
        if (r7 != null) goto L5;
    L7:
        boolean r8 = false;
    L8:
        if (r8 == false) goto L17;
        com.yy.hiyo.channel.cbase.e r9 = com.yy.hiyo.channel.cbase.e.b;
        if (r9.getBoolean("BILL_BOARD_SHOWN_" + e(), false) == true) goto L18;
        r9.putBoolean("BILL_BOARD_SHOWN_" + e(), true);
        if (CommonExtensionsKt.k(sf()) == false) goto L14;
        String r10 = sf();
    L15:
        Intrinsics.checkNotNullExpressionValue(r10, "if (notice.isNotNullOrEm…ome\n                    )");
        Gf(r10);
        return;
    L14:
        r10 = x0.k(R.string.tips_channel_msg_welcome);
        goto L15
    L18:
        return;
    L17:
        return;
    L5:
        if (r7.S1() == true) goto L7;
        r8 = true;
        goto L8
    }

    @Override // com.yy.hiyo.channel.component.announcement.NoticePresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @Override // com.yy.hiyo.channel.component.announcement.NoticePresenter, com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "container");
        super.ta(r2);
        com.yy.weight.extensions.k.Y(r2);
        uf().z();
    }
}
