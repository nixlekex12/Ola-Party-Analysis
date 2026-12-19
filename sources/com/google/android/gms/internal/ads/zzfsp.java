package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.internal.BaseGmsClient;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfsp extends com.google.android.gms.ads.internal.zzc {
    private final int zze;

    public zzfsp(Context r8, Looper r9, BaseGmsClient.BaseConnectionCallbacks r10, BaseGmsClient.BaseOnConnectionFailedListener r11, int r12) {
        super(r8, r9, 116, r10, r11, null);
        this.zze = r12;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    protected final /* synthetic */ IInterface createServiceInterface(IBinder r3) {
        if (r3 != null) goto L4;
        return null;
    L4:
        IInterface r0 = r3.queryLocalInterface("com.google.android.gms.gass.internal.IGassService");
        if ((r0 instanceof zzfsu) == false) goto L8;
        return (zzfsu) r0;
    L8:
        return new zzfsu(r3);
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient, com.google.android.gms.common.api.Api.Client
    public final int getMinApkVersion() {
        return this.zze;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    protected final String getServiceDescriptor() {
        return "com.google.android.gms.gass.internal.IGassService";
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    protected final String getStartServiceAction() {
        return "com.google.android.gms.gass.START";
    }

    public final zzfsu zzp() throws DeadObjectException {
        return (zzfsu) super.getService();
    }
}
