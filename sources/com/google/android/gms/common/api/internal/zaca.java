package com.google.android.gms.common.api.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public interface zaca {
    ConnectionResult zab();

    ConnectionResult zac(long r1, TimeUnit r3);

    @Nullable
    ConnectionResult zad(@NonNull Api r1);

    BaseImplementation.ApiMethodImpl zae(@NonNull BaseImplementation.ApiMethodImpl r1);

    BaseImplementation.ApiMethodImpl zaf(@NonNull BaseImplementation.ApiMethodImpl r1);

    void zaq();

    void zar();

    void zas(String r1, @Nullable FileDescriptor r2, PrintWriter r3, @Nullable String[] r4);

    void zat();

    void zau();

    boolean zaw();

    boolean zax();

    boolean zay(SignInConnectionListener r1);
}
