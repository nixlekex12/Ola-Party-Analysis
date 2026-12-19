package org.chromium.base.compat;

import android.content.Context;
import android.provider.MediaStore;
import java.util.Set;

/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class m {
    public static /* bridge */ /* synthetic */ Set a(Context r0) {
        return MediaStore.getExternalVolumeNames(r0);
    }
}
