package com.yy.hiyo.channel.plugins.party3d.switchscene;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.x;
import com.yy.hiyo.channel.base.service.plugin.b;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.mvp.base.h;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class Party3dSceneSwitchPresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> {

    @Nullable
    private Party3dSceneSwitchPanel h;

    @NotNull
    private final a i;

    public static final class a implements com.yy.hiyo.channel.base.service.plugin.a.b {
        final /* synthetic */ Party3dSceneSwitchPresenter a;

        a(Party3dSceneSwitchPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void JI(boolean r1, ChannelDetailInfo r2, x r3) {
            b.a(this, r1, r2, r3);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public void fh(@NotNull String r2, @NotNull ChannelPluginData r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CHANNEL_ID);
            Intrinsics.checkNotNullParameter(r3, "pluginData");
            Party3dSceneSwitchPanel r4 = Party3dSceneSwitchPresenter.jf(this.a);
            if (r4 == null) goto L6;
            r4.b0();
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public /* synthetic */ void n9(String r1, boolean r2) {
            b.d(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.plugin.a.b
        public void q5(@NotNull String r2, @NotNull ChannelPluginData r3, @NotNull ChannelPluginData r4) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CHANNEL_ID);
            Intrinsics.checkNotNullParameter(r3, "pluginData");
            Intrinsics.checkNotNullParameter(r4, "beforePlugin");
            Party3dSceneSwitchPanel r5 = Party3dSceneSwitchPresenter.jf(this.a);
            if (r5 == null) goto L6;
            r5.b0();
            return;
        }
    }

    public Party3dSceneSwitchPresenter() {
        this.i = new a(this);
    }

    public static final /* synthetic */ Party3dSceneSwitchPanel jf(Party3dSceneSwitchPresenter r0) {
        return r0.h;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<c> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        getChannel().R2().Y2(this.i);
    }

    public final void kf(@NotNull ScenePanelType r4) {
        Intrinsics.checkNotNullParameter(r4, "type");
        if (this.h != null) goto L5;
        this.h = new Party3dSceneSwitchPanel(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), e());
    L5:
        Party3dSceneSwitchPanel r0 = this.h;
        if (r0 == null) goto L9;
        r0.f0(ef(), (com.yy.hiyo.channel.cbase.context.c) getMvpContext(), r4);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        this.h = null;
        getChannel().R2().k1(this.i);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }
}
