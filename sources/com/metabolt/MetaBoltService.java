package com.metabolt;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public interface MetaBoltService {
    int addMetaBoltObserver(MTBServiceEventHandler r1);

    MTBAvatarRole createAvatarRole(String r1, String r2);

    MTBAvatarView createAvatarView(Context r1);

    int destroyAvatarRole(MTBAvatarRole r1);

    int destroyAvatarView(MTBAvatarView r1);

    int getMetaBoltServiceState();

    String getMetaBoltVersion();

    MTBTrackEngine getTrackEngine();

    int initWithConfig(MTBServiceConfig r1);

    int removeMetaBoltObserver(MTBServiceEventHandler r1);

    int setQualityLevel(int r1);

    int unInit();
}
