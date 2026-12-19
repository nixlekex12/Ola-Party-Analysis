package androidx.core.content.pm;

import android.content.pm.PackageManager;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b {
    public static /* bridge */ /* synthetic */ boolean a(PackageManager r0, String r1, byte[] r2, int r3) {
        return r0.hasSigningCertificate(r1, r2, r3);
    }
}
