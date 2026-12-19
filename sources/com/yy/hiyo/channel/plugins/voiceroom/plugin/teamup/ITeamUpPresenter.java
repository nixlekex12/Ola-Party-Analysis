package com.yy.hiyo.channel.plugins.voiceroom.plugin.teamup;

import com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class ITeamUpPresenter extends AbsPluginPresenter {
    public ITeamUpPresenter() {
    }

    public static /* synthetic */ void uf(ITeamUpPresenter r0, String r1, boolean r2, int r3, Object r4) {
        if (r4 != null) goto L9;
        if ((r3 & 2) == 0) goto L6;
        r2 = false;
    L6:
        r0.tf(r1, r2);
        return;
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showFillInGamePanel");
    }

    public abstract void tf(@NotNull String r1, boolean r2);

    public abstract void vf();
}
