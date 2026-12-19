package com.google.android.gms.dynamic;

import android.os.IBinder;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.RetainForClient;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes2.dex */
@RetainForClient
@KeepForSdk
public final class ObjectWrapper<T> extends IObjectWrapper.Stub {
    private final Object zza;

    private ObjectWrapper(Object r1) {
        this.zza = r1;
    }

    @NonNull
    @ResultIgnorabilityUnspecified
    @KeepForSdk
    public static <T> T unwrap(@NonNull IObjectWrapper r7) {
        if ((r7 instanceof ObjectWrapper) == true) goto L5;
        IBinder r8 = r7.asBinder();
        Field[] r0 = r8.getClass().getDeclaredFields();
        int r1 = r0.length;
        Field r2 = null;
        int r3 = 0;
        int r4 = 0;
    L7:
        if (r3 >= r1) goto L13;
        Field r5 = r0[r3];
        if (r5.isSynthetic() == true) goto L11;
        r4 = r4 + 1;
        r2 = r5;
    L11:
        r3 = r3 + 1;
        goto L7
    L13:
        if (r4 != 1) goto L28;
        Preconditions.checkNotNull(r2);
        if (r2.isAccessible() == true) goto L26;
        r2.setAccessible(true);
        return (T) r2.get(r8);
    L19:
        e = move-exception;
        throw new IllegalArgumentException("Could not access the field in remoteBinder.", e);
    L22:
        e = move-exception;
        throw new IllegalArgumentException("Binder object is null.", e);
    L26:
        throw new IllegalArgumentException("IObjectWrapper declared field not private!");
    L28:
        throw new IllegalArgumentException("Unexpected number of IObjectWrapper declared fields: " + r0.length);
    L5:
        return (T) ((ObjectWrapper) r7).zza;
    }

    @NonNull
    @KeepForSdk
    public static <T> IObjectWrapper wrap(@NonNull T r1) {
        return new ObjectWrapper(r1);
    }
}
