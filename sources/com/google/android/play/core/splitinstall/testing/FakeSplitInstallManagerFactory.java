package com.google.android.play.core.splitinstall.testing;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.play.core.common.LocalTestingException;
import com.google.android.play.core.splitcompat.SplitCompat;
import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public final class FakeSplitInstallManagerFactory {

    @Nullable
    private static FakeSplitInstallManager zza;

    static {
    }

    private FakeSplitInstallManagerFactory() {
    }

    public static FakeSplitInstallManager create(Context r4) {
        File r0 = com.google.android.play.core.splitinstall.zzu.zza(r4).zzb();     // Catch: Exception -> L12
        if (r0 == null) goto L11;
        if (r0.exists() == false) goto L9;
        return create(r4, r0);
    L9:
        throw new LocalTestingException(String.format("Local testing directory not found: %s", new Object[]{r0}));     // Catch: Exception -> L12
    L11:
        throw new LocalTestingException("Failed to retrieve local testing directory path");     // Catch: Exception -> L12
    L12:
        e = move-exception;
        throw new RuntimeException(e);
    }

    public static synchronized FakeSplitInstallManager create(Context r4, File r5) {
        monitor-enter(FakeSplitInstallManagerFactory.class);
        FakeSplitInstallManager r1 = zza;     // Catch: Throwable -> L14
        if (r1 != null) goto L8;
        zza = createNewInstance(r4, r5);     // Catch: Throwable -> L14
    L9:
        FakeSplitInstallManager r6 = zza;     // Catch: Throwable -> L14
        monitor-exit(FakeSplitInstallManagerFactory.class);
        return r6;
    L8:
        if (r1.zzc().getAbsolutePath().equals(r5.getAbsolutePath()) == true) goto L9;
        throw new RuntimeException(String.format("Different module directories used to initialize FakeSplitInstallManager: '%s' and '%s'", new Object[]{zza.zzc().getAbsolutePath(), r5.getAbsolutePath()}));     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    }

    public static FakeSplitInstallManager createNewInstance(Context r3, final File r4) {
        SplitCompat.install(r3);
        return new FakeSplitInstallManager(r3, r4, new com.google.android.play.core.splitinstall.zzs(r3, r3.getPackageName()), new zzs(r4));
    }
}
