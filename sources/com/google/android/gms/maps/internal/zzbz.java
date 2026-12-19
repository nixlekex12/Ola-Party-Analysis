package com.google.android.gms.maps.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.maps.model.RuntimeRemoteException;

/* JADX INFO: loaded from: classes3.dex */
public class zzbz {
    private static final String TAG = "zzbz";

    @Nullable
    @SuppressLint({"StaticFieldLeak"})
    private static Context zzck;
    private static zze zzcl;

    static {
    }

    public zzbz() {
    }

    public static zze zza(Context r3) throws GooglePlayServicesNotAvailableException {
        Preconditions.checkNotNull(r3);
        zze r0 = zzcl;
        if (r0 == null) goto L5;
        return r0;
    L5:
        int r1 = GooglePlayServicesUtil.isGooglePlayServicesAvailable(r3, 13400000);
        if (r1 != 0) goto L22;
        Log.i(TAG, "Making Creator dynamically");
        IBinder r2 = (IBinder) zza(zzb(r3).getClassLoader(), "com.google.android.gms.maps.internal.CreatorImpl");
        if (r2 != null) goto L10;
        zze r4 = null;
    L14:
        zzcl = r4;
        r4.zza(ObjectWrapper.wrap(zzb(r3).getResources()), GooglePlayServicesUtil.GOOGLE_PLAY_SERVICES_VERSION_CODE);     // Catch: RemoteException -> L18
        return zzcl;
    L18:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    L10:
        IInterface r5 = r2.queryLocalInterface("com.google.android.gms.maps.internal.ICreator");
        if ((r5 instanceof zze) == false) goto L13;
        r4 = (zze) r5;
        goto L14
    L13:
        r4 = new zzf(r2);
        goto L14
    L22:
        throw new GooglePlayServicesNotAvailableException(r1);
    }

    private static <T> T zza(Class<?> r3) {
        return (T) r3.newInstance();
    L4:
        String r4 = r3.getName();
        if (r4.length() == 0) goto L7;
        String r5 = "Unable to call the default constructor of ".concat(r4);
    L9:
        throw new IllegalStateException(r5);
    L7:
        r5 = new String("Unable to call the default constructor of ");
    L10:
        String r6 = r3.getName();
        if (r6.length() == 0) goto L13;
        String r7 = "Unable to instantiate the dynamic class ".concat(r6);
    L15:
        throw new IllegalStateException(r7);
    L13:
        r7 = new String("Unable to instantiate the dynamic class ");
        goto L15
    }

    private static <T> T zza(ClassLoader r2, String r3) {
        return (T) zza(((ClassLoader) Preconditions.checkNotNull(r2)).loadClass(r3));
    L4:
        String r4 = String.valueOf(r3);
        if (r4.length() == 0) goto L7;
        String r5 = "Unable to find dynamic class ".concat(r4);
    L9:
        throw new IllegalStateException(r5);
    L7:
        r5 = new String("Unable to find dynamic class ");
        goto L9
    }

    @Nullable
    private static Context zzb(Context r1) {
        Context r0 = zzck;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Context r2 = zzc(r1);
        zzck = r2;
        return r2;
    }

    @Nullable
    private static Context zzc(Context r3) {
        return DynamiteModule.load(r3, DynamiteModule.PREFER_REMOTE, "com.google.android.gms.maps_dynamite").getModuleContext();
    L4:
        e = move-exception;
        Log.e(TAG, "Failed to load maps module, use legacy", e);
        return GooglePlayServicesUtil.getRemoteContext(r3);
    }
}
