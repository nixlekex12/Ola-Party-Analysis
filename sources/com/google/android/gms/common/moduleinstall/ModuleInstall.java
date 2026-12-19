package com.google.android.gms.common.moduleinstall;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.common.moduleinstall.internal.zay;

/* JADX INFO: loaded from: classes2.dex */
public final class ModuleInstall {
    private ModuleInstall() {
    }

    @NonNull
    public static ModuleInstallClient getClient(@NonNull Activity r1) {
        return new zay(r1);
    }

    @NonNull
    public static ModuleInstallClient getClient(@NonNull Context r1) {
        return new zay(r1);
    }
}
