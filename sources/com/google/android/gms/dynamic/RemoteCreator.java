package com.google.android.gms.dynamic;

import android.content.Context;
import android.os.IBinder;
import androidx.annotation.NonNull;
import com.google.android.gms.common.GooglePlayServicesUtilLight;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public abstract class RemoteCreator<T> {
    private final String zza;
    private Object zzb;

    @KeepForSdk
    public static class RemoteCreatorException extends Exception {
        @KeepForSdk
        public RemoteCreatorException(@NonNull String r1) {
            super(r1);
        }

        @KeepForSdk
        public RemoteCreatorException(@NonNull String r1, @NonNull Throwable r2) {
            super(r1, r2);
        }
    }

    @KeepForSdk
    protected RemoteCreator(@NonNull String r1) {
        this.zza = r1;
    }

    @NonNull
    @KeepForSdk
    protected abstract T getRemoteCreator(@NonNull IBinder r1);

    @NonNull
    @KeepForSdk
    protected final T getRemoteCreatorInstance(@NonNull Context r3) throws RemoteCreatorException {
        if (this.zzb != null) goto L21;
        Preconditions.checkNotNull(r3);
        Context r4 = GooglePlayServicesUtilLight.getRemoteContext(r3);
        if (r4 == null) goto L19;
        ClassLoader r5 = r4.getClassLoader();
        this.zzb = getRemoteCreator((IBinder) r5.loadClass(this.zza).newInstance());     // Catch: IllegalAccessException -> L9 InstantiationException -> L12 ClassNotFoundException -> L15
    L15:
        e = move-exception;
        throw new RemoteCreatorException("Could not load creator class.", e);
    L9:
        e = move-exception;
        throw new RemoteCreatorException("Could not access creator.", e);
    L12:
        e = move-exception;
        throw new RemoteCreatorException("Could not instantiate creator.", e);
    L19:
        throw new RemoteCreatorException("Could not get remote context.");
    L21:
        return (T) this.zzb;
    }
}
