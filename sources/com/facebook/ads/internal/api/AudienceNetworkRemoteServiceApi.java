package com.facebook.ads.internal.api;

import android.content.Intent;
import android.os.IBinder;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import com.facebook.proguard.annotations.DoNotStripAny;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@DoNotStripAny
@UiThread
public interface AudienceNetworkRemoteServiceApi {
    @Nullable
    IBinder onBind(Intent r1);

    void onCreate();

    void onDestroy();
}
