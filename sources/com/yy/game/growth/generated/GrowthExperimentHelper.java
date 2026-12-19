package com.yy.game.growth.generated;

import android.util.Pair;
import com.yy.appbase.growth.l;
import com.yy.appbase.growth.p;
import com.yy.hiyo.game.a;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public final class GrowthExperimentHelper implements p {
    public GrowthExperimentHelper() {
    }

    @Override // com.yy.appbase.growth.p
    public void a(HashMap<String, Pair<int[], int[]>> r10) {
        int r3 = a.g;
        r10.put("com.yy.game.growth.GameGuideChannelExperiment$GameGuideChannelExperimentCreator", new Pair(new int[]{r3}, new int[0]));
        r10.put("com.yy.game.growth.GameShortcutExperiment$GameShortcutExperimentCreator", new Pair(new int[]{l.u, l.w, l.v, l.x}, new int[0]));
        r10.put("com.yy.game.growth.GamePkInviteExperiment$GamePkInviteExperimentCreator", new Pair(new int[]{l.k, l.l, l.m, l.n, l.o}, new int[0]));
        r10.put("com.yy.game.growth.GameResultAiExperiment$GameResultAiExperimentCreator", new Pair(new int[]{r3, l.j}, new int[0]));
    }
}
