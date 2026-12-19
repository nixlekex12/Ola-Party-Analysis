package com.yy.hiyo.gamelist.growth.generated;

import android.util.Pair;
import com.yy.appbase.growth.l;
import com.yy.appbase.growth.p;
import com.yy.framework.core.a0;
import java.util.HashMap;

/* JADX INFO: loaded from: classes8.dex */
public final class GrowthExperimentHelper implements p {
    public GrowthExperimentHelper() {
    }

    @Override // com.yy.appbase.growth.p
    public void a(HashMap<String, Pair<int[], int[]>> r10) {
        r10.put("com.yy.hiyo.gamelist.growth.UnregisteredPushExperiment$UnregisteredPushExperimentCreator", new Pair(new int[]{l.a, l.c, l.b}, new int[]{a0.v, a0.w}));
        int[] r3 = {l.S, l.U, l.V, l.W};
        int r8 = a0.x;
        r10.put("com.yy.hiyo.gamelist.growth.NoActionLudoExperiment$NoActionLudoExperimentCreator", new Pair(r3, new int[]{r8}));
        r10.put("com.yy.hiyo.gamelist.growth.HomeGameDispatchExperiment$HomeGameDispatchExperimentCreator", new Pair(new int[]{l.X, l.Y, l.Z}, new int[0]));
        r10.put("com.yy.hiyo.gamelist.growth.NewUserPathExperiment$NewUserPathExperimentCreator", new Pair(new int[]{l.b0, l.c0, l.d0, l.e0, l.f0}, new int[]{r8}));
    }
}
