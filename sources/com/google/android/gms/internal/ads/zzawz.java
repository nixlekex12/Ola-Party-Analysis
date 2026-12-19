package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public interface zzawz {
    String zze(Context r1, @Nullable String r2, @Nullable View r3);

    String zzf(Context r1, @Nullable String r2, @Nullable View r3, @Nullable Activity r4);

    String zzg(Context r1);

    String zzh(Context r1, @Nullable View r2, @Nullable Activity r3);

    void zzk(@Nullable MotionEvent r1);

    @Deprecated
    void zzl(int r1, int r2, int r3);

    void zzn(StackTraceElement[] r1);

    void zzo(@Nullable View r1);
}
