package com.google.android.gms.internal.ads;

import android.os.ParcelFileDescriptor;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfip {
    public static ParcelFileDescriptor zza(final InputStream r4) throws IOException {
        ParcelFileDescriptor[] r0 = ParcelFileDescriptor.createPipe();
        ParcelFileDescriptor r1 = r0[0];
        final ParcelFileDescriptor r2 = r0[1];
        zzcci.zza.execute(new zzfio(r4, r2));
        return r1;
    }
}
