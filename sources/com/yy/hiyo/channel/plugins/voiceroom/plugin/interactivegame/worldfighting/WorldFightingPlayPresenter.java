package com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.b;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.InteractiveGameContext;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.gitft.WorldFightingGiftPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.match.WorldFightingMatchPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.reportgamestate.WorldFightingReportGameStatePresenter;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.seat.WorldFightingSeatPresenter;
import com.yy.hiyo.mvp.base.h;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class WorldFightingPlayPresenter extends BaseChannelPresenter<b, InteractiveGameContext> {
    public WorldFightingPlayPresenter() {
    }

    private final void jf() {
        getPresenter(WorldFightingGiftPresenter.class);
        getPresenter(WorldFightingMatchPresenter.class);
        getPresenter(WorldFightingSeatPresenter.class);
        getPresenter(WorldFightingReportGameStatePresenter.class);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public /* bridge */ /* synthetic */ void Fc(c r1, boolean r2) {
        lf((b) r1, r2);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public /* bridge */ /* synthetic */ void mo751if(com.yy.hiyo.channel.cbase.context.c r1) {
        kf((InteractiveGameContext) r1);
    }

    public void kf(@NotNull InteractiveGameContext r7) {
        Intrinsics.checkNotNullParameter(r7, "mvpContext");
        super.mo751if(r7);
        com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.b r0 = (com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.b.class);
        r0.M().setGid(cf());
        com.yy.hiyo.channel.plugins.voiceroom.plugin.interactivegame.worldfighting.service.b.a.b(r0, e(), cf(), null, 4, null);
    }

    public void lf(@NotNull b r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == true) goto L6;
        jf();
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        kf((InteractiveGameContext) r1);
    }
}
