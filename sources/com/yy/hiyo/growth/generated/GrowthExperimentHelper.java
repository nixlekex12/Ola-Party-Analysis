package com.yy.hiyo.growth.generated;

import android.util.Pair;
import com.yy.appbase.growth.l;
import com.yy.appbase.growth.p;
import com.yy.appbase.notify.a;
import com.yy.framework.core.a0;
import com.yy.framework.core.e;
import com.yy.hiyo.gamelist.base.constants.b;
import com.yy.hiyo.im.m;
import com.yy.hiyo.im.q;
import java.util.HashMap;

/* JADX INFO: loaded from: classes8.dex */
public final class GrowthExperimentHelper implements p {
    public GrowthExperimentHelper() {
    }

    @Override // com.yy.appbase.growth.p
    public void a(HashMap<String, Pair<int[], int[]>> r11) {
        r11.put("com.yy.hiyo.growth.NoActionUserExperiment$NoActionUserExperimentCreator", new Pair(new int[]{l.a0}, new int[]{a0.x}));
        int r5 = l.C;
        r11.put("com.yy.hiyo.growth.LaunchChannelTabExperiment$LaunchChannelTabExperimentCreator", new Pair(new int[]{r5, l.D, l.E, l.G}, new int[0]));
        r11.put("com.yy.hiyo.growth.notify.NotificationTestExperiment$NotificationTestExperimentCreator", new Pair(new int[]{m.z, m.A, r5}, new int[]{e.r, q.o, a.u}));
        r11.put("com.yy.hiyo.growth.notify.NotificationShowDialogExperiment$NotificationShowDialogExperimentCreator", new Pair(new int[]{b.e}, new int[0]));
        r11.put("com.yy.hiyo.growth.ChannelTabNotifyExperiment$ChannelTabNotifyExperimentCreator", new Pair(new int[]{r5, l.k0, l.H, com.yy.hiyo.channel.module.recommend.base.b.e, com.yy.hiyo.channel.module.recommend.base.b.i}, new int[0]));
    }
}
