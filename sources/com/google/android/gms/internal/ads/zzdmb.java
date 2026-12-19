package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public interface zzdmb {
    boolean zzA();

    boolean zzB();

    boolean zzC(Bundle r1);

    int zza();

    JSONObject zze(View r1, Map r2, Map r3, @Nullable ImageView.ScaleType r4);

    JSONObject zzf(View r1, Map r2, Map r3, @Nullable ImageView.ScaleType r4);

    void zzg();

    void zzh();

    void zzi();

    void zzj(@Nullable com.google.android.gms.ads.internal.client.zzcw r1);

    void zzk(View r1, View r2, Map r3, Map r4, boolean r5, @Nullable ImageView.ScaleType r6);

    void zzl(String r1);

    void zzm(Bundle r1);

    void zzo(@Nullable View r1, View r2, Map r3, Map r4, boolean r5, @Nullable ImageView.ScaleType r6, int r7);

    void zzp();

    void zzq(View r1, Map r2, Map r3, @Nullable ImageView.ScaleType r4);

    void zzr();

    void zzs(@Nullable View r1, MotionEvent r2, View r3);

    void zzt(Bundle r1);

    void zzu(View r1);

    void zzv();

    void zzw(com.google.android.gms.ads.internal.client.zzcs r1);

    void zzx(zzbjp r1);

    void zzy(View r1, Map r2, Map r3, View.OnTouchListener r4, View.OnClickListener r5);

    void zzz(View r1, Map r2);
}
