package com.yy.hiyo.component.publicscreen;

import androidx.annotation.UiThread;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.cbase.AbsPlugin;
import com.yy.hiyo.channel.cbase.module.ChannelModuleEntry;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.component.publicscreen.publicscreen.PublicScreenTranslatePresenter;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@ChannelModuleEntry
public final class PublicScreenModule implements com.yy.hiyo.channel.cbase.module.a, com.yy.hiyo.channel.cbase.module.e {
    public PublicScreenModule() {
    }

    @Override // com.yy.hiyo.channel.cbase.module.a
    @UiThread
    public void a(@NotNull String r1) {
        com.yy.hiyo.channel.cbase.module.a.C1230a.c(this, r1);
    }

    @Override // com.yy.hiyo.channel.cbase.module.e
    public <PAGE extends com.yy.hiyo.channel.cbase.c, CONTEXT extends com.yy.hiyo.channel.cbase.context.c<PAGE>> void b(@NotNull AbsPlugin<?, ?> r2, @NotNull PAGE r3, @NotNull CONTEXT r4) {
        Intrinsics.checkNotNullParameter(r2, "plugin");
        Intrinsics.checkNotNullParameter(r3, "page");
        Intrinsics.checkNotNullParameter(r4, "mvpContext");
        com.yy.hiyo.channel.cbase.module.e.a.c(this, r2, r3, r4);
        if (r2.getChannel().R2().yf().mode == 1) goto L6;
        r4.getPresenter(PublicScreenTranslatePresenter.class);
        r4.getPresenter(PublicScreenPresenter.class);
        r4.getPresenter(FamilyLuckBagMsgPresenter.class);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.module.e
    public void c(@NotNull AbsPlugin<?, ?> r1) {
        com.yy.hiyo.channel.cbase.module.e.a.d(this, r1);
    }

    @Override // com.yy.hiyo.channel.cbase.module.a
    @UiThread
    public void d(boolean r1, @NotNull ChannelDetailInfo r2, @NotNull com.yy.hiyo.channel.base.bean.x r3, @NotNull EnterParam r4) {
        com.yy.hiyo.channel.cbase.module.a.C1230a.b(this, r1, r2, r3, r4);
    }

    @Override // com.yy.hiyo.channel.cbase.module.e
    public void e(@NotNull AbsPlugin<?, ?> r1) {
        com.yy.hiyo.channel.cbase.module.e.a.b(this, r1);
    }

    @Override // com.yy.hiyo.channel.cbase.module.a
    public boolean f(@NotNull com.yy.hiyo.channel.base.service.j r1) {
        return com.yy.hiyo.channel.cbase.module.a.C1230a.a(this, r1);
    }

    @Override // com.yy.hiyo.channel.cbase.module.a
    public void g(@NotNull AbsPlugin<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> r2, @NotNull ChannelPluginData r3, @NotNull ChannelPluginData r4) {
        Intrinsics.checkNotNullParameter(r2, "plugin");
        Intrinsics.checkNotNullParameter(r3, "pluginData");
        Intrinsics.checkNotNullParameter(r4, "beforePlugin");
        com.yy.hiyo.channel.cbase.module.a.C1230a.f(this, r2, r3, r4);
        r2.g(this);
    }

    @Override // com.yy.hiyo.channel.cbase.module.a
    public void h(@NotNull com.yy.hiyo.channel.cbase.module.b r2, @NotNull com.yy.hiyo.channel.base.service.j r3) {
        Intrinsics.checkNotNullParameter(r2, "loader");
        Intrinsics.checkNotNullParameter(r3, "channel");
        com.yy.hiyo.channel.cbase.module.a.C1230a.e(this, r2, r3);
    }

    @Override // com.yy.hiyo.channel.cbase.module.e
    @NotNull
    public Map<Class<? extends androidx.lifecycle.d0>, Class<? extends androidx.lifecycle.d0>> i(@NotNull AbsPlugin<?, ?> r5) {
        Intrinsics.checkNotNullParameter(r5, "plugin");
        LinkedHashMap r1 = new LinkedHashMap();
        r1.putAll(kotlin.collections.j0.e(kotlin.o.a(IPublicScreenModulePresenter.class, PublicScreenModulePresenter.class)));
        int r6 = r5.getChannel().R2().yf().mode;
        if (r6 != 1) goto L5;
        Object r7 = GeneralPublicScreenViewModel.class;
    L12:
        r1.putAll(kotlin.collections.j0.e(kotlin.o.a(PublicScreenPresenter.class, r7)));
    L13:
        return r1;
    L5:
        if (r6 != 15) goto L7;
        r7 = MultiVideoPublicScreenPresenter.class;
        goto L12
    L7:
        if (r6 == 19) goto L9;
        r7 = VoicePublicScreenPresenter.class;
        goto L12
    L9:
        r1.put(PublicScreenPresenter.class, Party3dPublicScreenPresenter.class);
        goto L13
    }

    @Override // com.yy.hiyo.channel.cbase.module.a
    public void j(@NotNull EnterParam r1) {
        com.yy.hiyo.channel.cbase.module.a.C1230a.d(this, r1);
    }
}
