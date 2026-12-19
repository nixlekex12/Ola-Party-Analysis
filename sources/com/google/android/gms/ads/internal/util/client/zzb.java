package com.google.android.gms.ads.internal.util.client;

import com.yy.base.taskexecutor.hook.a;
import com.yy.base.taskexecutor.hook.g;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class zzb {
    public static final ThreadPoolExecutor zza = null;
    public static final ExecutorService zzb = null;

    static {
        zza = new g(2, Integer.MAX_VALUE, 10, TimeUnit.SECONDS, new SynchronousQueue(), new zza("ClientDefault"), "\u200bcom.google.android.gms.ads.internal.util.client.zzb", "com.google.android.gms.ads.internal.util.client.zzb#<clinit>");
        zzb = a.i(new zza("ClientSingle"), "\u200bcom.google.android.gms.ads.internal.util.client.zzb", "com.google.android.gms.ads.internal.util.client.zzb#<clinit>");
    }
}
