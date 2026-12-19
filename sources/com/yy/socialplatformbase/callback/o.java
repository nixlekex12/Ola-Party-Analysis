package com.yy.socialplatformbase.callback;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;

/* JADX INFO: loaded from: classes10.dex */
public interface o {
    r getThirdTrackHandler();

    void init(Activity r1, p r2);

    void initAudienceNetwork();

    void isInAdsProcess(Application r1);

    void onActivityCreate();

    void onActivityResult(int r1, int r2, Intent r3);

    void onAppDestroy();

    void preInitSdk();
}
