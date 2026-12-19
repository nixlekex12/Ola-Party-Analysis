package org.chromium.base.compat;

import android.net.Uri;
import android.os.storage.StorageManager;
import android.os.storage.StorageVolume;

/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class p {
    public static /* bridge */ /* synthetic */ StorageVolume a(StorageManager r0, Uri r1) {
        return r0.getStorageVolume(r1);
    }
}
