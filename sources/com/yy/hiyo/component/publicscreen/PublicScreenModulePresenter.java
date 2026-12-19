package com.yy.hiyo.component.publicscreen;

import android.content.Context;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.channel.service.entered.EnteredChannel;
import com.yy.hiyo.component.publicscreen.collapsed.CollapsedPbPresenter;
import com.yy.weight.YYPlaceHolderView;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class PublicScreenModulePresenter extends IPublicScreenModulePresenter<com.yy.hiyo.channel.plugins.voiceroom.b, ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b>> {
    public PublicScreenModulePresenter() {
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter
    public void jf(@NotNull Function1<? super Message, Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        ((PublicScreenPresenter) getPresenter(PublicScreenPresenter.class)).Qf(r2);
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter
    @Nullable
    public View kf() {
        return ((PublicScreenPresenter) getPresenter(PublicScreenPresenter.class)).gg();
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter
    @NotNull
    public com.yy.hiyo.channel.cbase.publicscreen.callback.a lf() {
        com.yy.hiyo.mvp.base.e r0 = getPresenter(CollapsedPbPresenter.class);
        Intrinsics.checkNotNullExpressionValue(r0, "getPresenter(CollapsedPbPresenter::class.java)");
        return (com.yy.hiyo.channel.cbase.publicscreen.callback.a) r0;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter
    @Nullable
    public View mf(@NotNull Context r2, @Nullable ViewGroup r3, @NotNull BaseImMsg r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
        return new com.yy.hiyo.component.publicscreen.msg.c(r2, r3, r4).c();
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter
    @Nullable
    public com.yy.hiyo.channel.cbase.publicscreen.callback.j pf() {
        return (com.yy.hiyo.channel.cbase.publicscreen.callback.j) getPresenter(PublicScreenPresenter.class);
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter
    public void qf() {
        ((PublicScreenPresenter) getPresenter(PublicScreenPresenter.class)).yg();
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter
    @Nullable
    public com.yy.hiyo.channel.cbase.publicscreen.callback.c rf(@NotNull com.yy.hiyo.channel.base.service.j r3, @NotNull EnterParam r4, @NotNull YYPlaceHolderView r5, @Nullable com.yy.hiyo.channel.cbase.publicscreen.callback.b r6, boolean r7) {
        Intrinsics.checkNotNullParameter(r3, "enterChannel");
        Intrinsics.checkNotNullParameter(r4, "requestParams");
        Intrinsics.checkNotNullParameter(r5, "findViewById");
        com.yy.base.logger.m.l("PublicScreenModulePresenter", "initFamilyChannel, cid = " + r3.e(), new Object[0]);
        FamilyPluginScreenPresenter.N.a(new EnteredChannel(r3));
        FamilyPluginScreenPresenter r8 = (FamilyPluginScreenPresenter) getPresenter(FamilyPluginScreenPresenter.class);
        if (r8 == null) goto L6;
        r8.oh(new com.yy.hiyo.component.publicscreen.interceptor.a(r6));
    L6:
        if (r8 == null) goto L9;
        r8.Nh(!r7);
    L9:
        if (r8 == null) goto L11;
        r8.ta(r5);
    L11:
        ((FamilyLuckBagMsgPresenter) getPresenter(FamilyLuckBagMsgPresenter.class)).pf(r8);
        return r8;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter
    public void sf() {
        ((PublicScreenPresenter) getPresenter(PublicScreenPresenter.class)).Mg();
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter
    public void ta(@Nullable View r2) {
        if (r2 == null) goto L5;
        ((PublicScreenPresenter) getPresenter(PublicScreenPresenter.class)).ta(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter
    public void tf(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "gid");
        ((PublicScreenPresenter) getPresenter(PublicScreenPresenter.class)).Ng(r2);
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter
    public void uf(@NotNull String r2, @NotNull com.yy.base.callback.a<List<String>> r3) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        Intrinsics.checkNotNullParameter(r3, "callback");
        com.yy.hiyo.channel.component.publicscreen.biz.a.a.e(r2, r3);
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter
    public void vf(long r2) {
        ((PublicScreenPresenter) getPresenter(PublicScreenPresenter.class)).Yg(r2);
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter
    public void wf() {
        ((SimpleMsgPresenter) getPresenter(SimpleMsgPresenter.class)).Bf();
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter
    public void xf() {
        ((PublicScreenPresenter) getPresenter(PublicScreenPresenter.class)).Zg();
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter
    public void yf(@NotNull String r11, @Nullable String r12, @Nullable String r13, long r14, @NotNull String r16, @Nullable BaseImMsg r17) {
        Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.Notification.CHANNEL_ID);
        Intrinsics.checkNotNullParameter(r16, "ext");
        ((PublicScreenPresenter) getPresenter(PublicScreenPresenter.class)).ch(r11, r12, r13, r14, r16, r17);
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter
    public void zf(boolean r2) {
        ((PublicScreenPresenter) getPresenter(PublicScreenPresenter.class)).gh(r2);
    }
}
