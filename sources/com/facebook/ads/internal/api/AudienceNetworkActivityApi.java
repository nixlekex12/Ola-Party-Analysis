package com.facebook.ads.internal.api;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.MotionEvent;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import com.facebook.infer.annotation.Nullsafe;
import com.facebook.proguard.annotations.DoNotStripAny;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@DoNotStripAny
@UiThread
@Nullsafe(Nullsafe.Mode.LOCAL)
public interface AudienceNetworkActivityApi {
    public static final int EXTERNAL_FINISH_REASON = 0;

    void dump(String r1, @Nullable FileDescriptor r2, PrintWriter r3, @Nullable String[] r4);

    void finish(int r1);

    void onActivityResult(int r1, int r2, Intent r3);

    void onBackPressed();

    void onConfigurationChanged(Configuration r1);

    void onCreate(Bundle r1);

    void onDestroy();

    void onPause();

    void onResume();

    void onSaveInstanceState(Bundle r1);

    void onStart();

    void onStop();

    boolean onTouchEvent(MotionEvent r1);
}
