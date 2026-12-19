package com.appsflyer.internal;

import android.content.pm.PackageManager;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public interface AFe1tSDK {
    @NotNull
    String AFKeystoreWrapper();

    @Nullable
    String valueOf() throws CertificateException, NoSuchAlgorithmException, PackageManager.NameNotFoundException;

    long values();
}
