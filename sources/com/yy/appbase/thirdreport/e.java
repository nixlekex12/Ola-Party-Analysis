package com.yy.appbase.thirdreport;

import android.app.Activity;
import androidx.annotation.Nullable;
import com.yy.appbase.appsflyer.AppsflyerLinkData;

/* JADX INFO: loaded from: classes5.dex */
public interface e {
    void a(@Nullable Activity r1);

    void b(String r1);

    AppsflyerLinkData c();

    void d(String r1, double r2, String r4, String r5);

    void e(ThirdTrackEvent.Platform r1, ThirdTrackEvent r2);

    void f(ThirdTrackEvent r1);
}
