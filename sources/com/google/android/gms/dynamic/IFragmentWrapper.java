package com.google.android.gms.dynamic;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.common.zzc;

/* JADX INFO: loaded from: classes2.dex */
public interface IFragmentWrapper extends IInterface {

    public static abstract class Stub extends com.google.android.gms.internal.common.zzb implements IFragmentWrapper {
        public Stub() {
            super("com.google.android.gms.dynamic.IFragmentWrapper");
        }

        @NonNull
        public static IFragmentWrapper asInterface(@NonNull IBinder r2) {
            if (r2 != null) goto L5;
            return null;
        L5:
            IInterface r0 = r2.queryLocalInterface("com.google.android.gms.dynamic.IFragmentWrapper");
            if ((r0 instanceof IFragmentWrapper) == false) goto L10;
            return (IFragmentWrapper) r0;
        L10:
            return new zza(r2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.gms.internal.common.zzb
        protected final boolean zza(int r1, @NonNull Parcel r2, @NonNull Parcel r3, int r4) throws RemoteException {
            switch(r1) {
                case 2: goto L34;
                case 3: goto L33;
                case 4: goto L30;
                case 5: goto L29;
                case 6: goto L28;
                case 7: goto L26;
                case 8: goto L25;
                case 9: goto L24;
                case 10: goto L23;
                case 11: goto L22;
                case 12: goto L21;
                case 13: goto L20;
                case 14: goto L19;
                case 15: goto L18;
                case 16: goto L17;
                case 17: goto L16;
                case 18: goto L15;
                case 19: goto L14;
                case 20: goto L12;
                case 21: goto L11;
                case 22: goto L10;
                case 23: goto L9;
                case 24: goto L8;
                case 25: goto L7;
                case 26: goto L6;
                case 27: goto L5;
                default: goto L3;
            };
        L3:
            return false;
        L5:
            IObjectWrapper r5 = IObjectWrapper.Stub.asInterface(r2.readStrongBinder());
            zzc.zzb(r2);
            zzr(r5);
        L13:
            r3.writeNoException();
            return true;
        L6:
            Intent r6 = (Intent) zzc.zza(r2, Intent.CREATOR);
            int r7 = r2.readInt();
            zzc.zzb(r2);
            zzq(r6, r7);
            goto L13
        L7:
            Intent r8 = (Intent) zzc.zza(r2, Intent.CREATOR);
            zzc.zzb(r2);
            zzp(r8);
            goto L13
        L8:
            boolean r9 = zzc.zzf(r2);
            zzc.zzb(r2);
            zzo(r9);
            goto L13
        L9:
            boolean r10 = zzc.zzf(r2);
            zzc.zzb(r2);
            zzn(r10);
            goto L13
        L10:
            boolean r11 = zzc.zzf(r2);
            zzc.zzb(r2);
            zzm(r11);
            goto L13
        L11:
            boolean r12 = zzc.zzf(r2);
            zzc.zzb(r2);
            zzl(r12);
            goto L13
        L12:
            IObjectWrapper r13 = IObjectWrapper.Stub.asInterface(r2.readStrongBinder());
            zzc.zzb(r2);
            zzk(r13);
            goto L13
        L14:
            boolean r14 = zzA();
        L27:
            r3.writeNoException();
            int r15 = zzc.zza;
            int r16 = r14;
        L32:
            r3.writeInt(r16);
            return true;
        L15:
            r14 = zzz();
            goto L27
        L16:
            r14 = zzy();
            goto L27
        L17:
            r14 = zzx();
            goto L27
        L18:
            r14 = zzw();
            goto L27
        L19:
            r14 = zzv();
            goto L27
        L20:
            r14 = zzu();
            goto L27
        L21:
            IInterface r17 = zzi();
        L35:
            r3.writeNoException();
            zzc.zze(r3, r17);
            return true;
        L22:
            r14 = zzt();
            goto L27
        L23:
            int r18 = zzc();
        L31:
            r3.writeNoException();
            r16 = r18;
            goto L32
        L24:
            r17 = zzf();
            goto L35
        L25:
            String r19 = zzj();
            r3.writeNoException();
            r3.writeString(r19);
            return true;
        L26:
            r14 = zzs();
            goto L27
        L28:
            r17 = zzh();
            goto L35
        L29:
            r17 = zze();
            goto L35
        L30:
            r18 = zzb();
            goto L31
        L33:
            Bundle r20 = zzd();
            r3.writeNoException();
            zzc.zzd(r3, r20);
            return true;
        L34:
            r17 = zzg();
            goto L35
        }
    }

    boolean zzA() throws RemoteException;

    int zzb() throws RemoteException;

    int zzc() throws RemoteException;

    @Nullable
    Bundle zzd() throws RemoteException;

    @Nullable
    IFragmentWrapper zze() throws RemoteException;

    @Nullable
    IFragmentWrapper zzf() throws RemoteException;

    @NonNull
    IObjectWrapper zzg() throws RemoteException;

    @NonNull
    IObjectWrapper zzh() throws RemoteException;

    @NonNull
    IObjectWrapper zzi() throws RemoteException;

    @Nullable
    String zzj() throws RemoteException;

    void zzk(@NonNull IObjectWrapper r1) throws RemoteException;

    void zzl(boolean r1) throws RemoteException;

    void zzm(boolean r1) throws RemoteException;

    void zzn(boolean r1) throws RemoteException;

    void zzo(boolean r1) throws RemoteException;

    void zzp(@NonNull Intent r1) throws RemoteException;

    void zzq(@NonNull Intent r1, int r2) throws RemoteException;

    void zzr(@NonNull IObjectWrapper r1) throws RemoteException;

    boolean zzs() throws RemoteException;

    boolean zzt() throws RemoteException;

    boolean zzu() throws RemoteException;

    boolean zzv() throws RemoteException;

    boolean zzw() throws RemoteException;

    boolean zzx() throws RemoteException;

    boolean zzy() throws RemoteException;

    boolean zzz() throws RemoteException;
}
