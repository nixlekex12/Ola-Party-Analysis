package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.view.Surface;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public interface zztm {
    int zza();

    int zzb(MediaCodec.BufferInfo r1);

    MediaFormat zzc();

    @Nullable
    ByteBuffer zzf(int r1);

    @Nullable
    ByteBuffer zzg(int r1);

    void zzi();

    void zzj(int r1, int r2, int r3, long r4, int r6);

    void zzk(int r1, int r2, zzik r3, long r4, int r6);

    void zzl();

    @RequiresApi
    void zzm(int r1, long r2);

    void zzn(int r1, boolean r2);

    @RequiresApi
    void zzo(Surface r1);

    void zzp(Bundle r1);

    void zzq(int r1);
}
