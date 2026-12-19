package com.inmobi.media;

import android.app.usage.StorageStatsManager;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class rk {
    public static /* bridge */ /* synthetic */ long a(StorageStatsManager r0, UUID r1) {
        return r0.getTotalBytes(r1);
    }
}
