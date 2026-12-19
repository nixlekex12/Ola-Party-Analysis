package com.yy.hiyo.channel.component.bigface;

import com.yy.appbase.data.FaceDbBean;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.cbase.publicscreen.msg.BigFaceMsg;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class FaceMsgViewModel extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {
    public FaceMsgViewModel() {
    }

    public static final /* synthetic */ void jf(FaceMsgViewModel r0, BigFaceMsg r1) {
        r0.kf(r1);
    }

    private final void kf(BigFaceMsg r4) {
        BottomPresenter r0 = (BottomPresenter) getPresenter(BottomPresenter.class);
        FaceDbBean r5 = r4.getFaceDbBean();
        if (r5 == null) goto L5;
        long r1 = r5.getTabId();
    L6:
        r0.Y8(r1);
        return;
    L5:
        r1 = -1;
        goto L6
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        ((IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class)).jf(new AnonymousClass1(this));
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }
}
