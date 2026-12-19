package com.google.android.gms.internal.ads;

import java.io.Closeable;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public interface zzhkb extends Closeable {
    int zza(ByteBuffer r1) throws IOException;

    long zzb() throws IOException;

    long zzc() throws IOException;

    ByteBuffer zzd(long r1, long r3) throws IOException;

    void zze(long r1) throws IOException;
}
