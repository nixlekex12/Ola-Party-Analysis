package com.google.android.gms.internal.ads;

import android.content.pm.PackageManager;
import android.content.pm.PackageManager$OnChecksumsReadyListener;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g {
    public static /* bridge */ /* synthetic */ void a(PackageManager r0, String r1, boolean r2, int r3, List r4, PackageManager$OnChecksumsReadyListener r5) {
        r0.requestChecksums(r1, r2, r3, r4, r5);
    }
}
