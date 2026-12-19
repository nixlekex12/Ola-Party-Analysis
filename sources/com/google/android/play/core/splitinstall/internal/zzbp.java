package com.google.android.play.core.splitinstall.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbp extends zzl implements zzbq {
    public zzbp() {
        super("com.google.android.play.core.splitinstall.protocol.ISplitInstallServiceCallback");
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzl
    protected final boolean zza(int r1, Parcel r2, Parcel r3, int r4) throws RemoteException {
        switch(r1) {
            case 2: goto L16;
            case 3: goto L15;
            case 4: goto L14;
            case 5: goto L13;
            case 6: goto L12;
            case 7: goto L11;
            case 8: goto L10;
            case 9: goto L9;
            case 10: goto L8;
            case 11: goto L7;
            case 12: goto L6;
            case 13: goto L5;
            default: goto L3;
        };
    L3:
        return false;
    L5:
        Bundle r5 = (Bundle) zzm.zza(r2, Bundle.CREATOR);
        zzm.zzb(r2);
        zze(r5);
        return true;
    L6:
        Bundle r6 = (Bundle) zzm.zza(r2, Bundle.CREATOR);
        zzm.zzb(r2);
        zzd(r6);
        return true;
    L7:
        Bundle r7 = (Bundle) zzm.zza(r2, Bundle.CREATOR);
        zzm.zzb(r2);
        zzk(r7);
        return true;
    L8:
        Bundle r8 = (Bundle) zzm.zza(r2, Bundle.CREATOR);
        zzm.zzb(r2);
        zzm(r8);
        return true;
    L9:
        Bundle r9 = (Bundle) zzm.zza(r2, Bundle.CREATOR);
        zzm.zzb(r2);
        zzc(r9);
        return true;
    L10:
        Bundle r10 = (Bundle) zzm.zza(r2, Bundle.CREATOR);
        zzm.zzb(r2);
        zzf(r10);
        return true;
    L11:
        ArrayList r11 = r2.createTypedArrayList(Bundle.CREATOR);
        zzm.zzb(r2);
        zzh(r11);
        return true;
    L12:
        Bundle r12 = (Bundle) zzm.zza(r2, Bundle.CREATOR);
        zzm.zzb(r2);
        zzl(r12);
        return true;
    L13:
        int r13 = r2.readInt();
        Bundle r14 = (Bundle) zzm.zza(r2, Bundle.CREATOR);
        zzm.zzb(r2);
        zzg(r13, r14);
        return true;
    L14:
        int r15 = r2.readInt();
        Bundle r16 = (Bundle) zzm.zza(r2, Bundle.CREATOR);
        zzm.zzb(r2);
        zzb(r15, r16);
        return true;
    L15:
        int r17 = r2.readInt();
        Bundle r18 = (Bundle) zzm.zza(r2, Bundle.CREATOR);
        zzm.zzb(r2);
        zzj(r17, r18);
        return true;
    L16:
        int r19 = r2.readInt();
        Bundle r20 = (Bundle) zzm.zza(r2, Bundle.CREATOR);
        zzm.zzb(r2);
        zzi(r19, r20);
        return true;
    }
}
