package com.yy.hiyo.channel.growth.generated;

import android.util.Pair;
import com.yy.appbase.growth.l;
import com.yy.appbase.growth.p;
import com.yy.framework.core.e;
import com.yy.hiyo.channel.module.recommend.base.b;
import java.util.HashMap;

/* JADX INFO: loaded from: classes7.dex */
public final class GrowthExperimentHelper implements p {
    public GrowthExperimentHelper() {
    }

    @Override // com.yy.appbase.growth.p
    public void a(HashMap<String, Pair<int[], int[]>> r8) {
        r8.put("com.yy.hiyo.channel.growth.PushTrackExperiment$PushTrackExperimentCreator", new Pair(new int[]{l.I, l.f877J}, new int[0]));
        r8.put("com.yy.hiyo.channel.growth.FollowerChannelOnlineExperiment$FollowerChannelOnlineExperimentCreator", new Pair(new int[]{b.f, b.e, b.g, b.h}, new int[]{e.p, e.r}));
    }
}
