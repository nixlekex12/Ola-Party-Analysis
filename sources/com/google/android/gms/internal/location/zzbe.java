package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BaseImplementation;
import com.google.android.gms.common.api.internal.ConnectionCallbacks;
import com.google.android.gms.common.api.internal.IStatusCallback;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.common.api.internal.ListenerHolders;
import com.google.android.gms.common.api.internal.OnConnectionFailedListener;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.GmsClient;
import com.google.android.gms.common.internal.ICancelToken;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.location.CurrentLocationRequest;
import com.google.android.gms.location.GeofencingRequest;
import com.google.android.gms.location.LastLocationRequest;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.OnTokenCanceledListener;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbe extends GmsClient {
    public static final /* synthetic */ int zze = 0;
    private final Map zzf;
    private final Map zzg;
    private final Map zzh;
    private final String zzi;
    private boolean zzj;

    public zzbe(Context r8, Looper r9, ClientSettings r10, ConnectionCallbacks r11, OnConnectionFailedListener r12, String r13) {
        super(r8, r9, 23, r10, r11, r12);
        this.zzf = new HashMap();
        this.zzg = new HashMap();
        this.zzh = new HashMap();
        this.zzi = r13;
    }

    private final boolean zzG(Feature r8) {
        Feature[] r0 = getAvailableFeatures();
        if (r0 != null) goto L5;
        return false;
    L5:
        int r2 = r0.length;
        int r3 = 0;
    L6:
        if (r3 >= r2) goto L11;
        Feature r4 = r0[r3];
        if (r8.getName().equals(r4.getName()) == true) goto L12;
        r3 = r3 + 1;
    L12:
        if (r4 != null) goto L15;
        return false;
    L15:
        if (r4.getVersion() < r8.getVersion()) goto L18;
        return true;
    L18:
        return false;
    L11:
        r4 = null;
        goto L12
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    protected final /* synthetic */ IInterface createServiceInterface(IBinder r3) {
        if (r3 != null) goto L4;
        return null;
    L4:
        IInterface r0 = r3.queryLocalInterface("com.google.android.gms.location.internal.IGoogleLocationManagerService");
        if ((r0 instanceof zzam) == false) goto L8;
        return (zzam) r0;
    L8:
        return new zzal(r3);
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient, com.google.android.gms.common.api.Api.Client
    public final void disconnect() {
        monitor-enter(this);
    L47:
        th = move-exception;
        throw th;
    L4:
        if (isConnected() == true) goto L55;
    L44:
        super.disconnect();     // Catch: Throwable -> L47
        monitor-exit(this);     // Catch: Throwable -> L47
        return;
    L55:
        Map r0 = this.zzf;     // Catch: Exception -> L42 Throwable -> L47
        monitor-enter(r0);     // Catch: Exception -> L42 Throwable -> L47
        Iterator r1 = this.zzf.values().iterator();     // Catch: Throwable -> L39
    L9:
        if (r1.hasNext() == false) goto L11;
        zzbc r2 = (zzbc) r1.next();     // Catch: Throwable -> L39
        ((zzam) getService()).zzz(zzbh.zzb(r2, null));     // Catch: Throwable -> L39
        goto L9
    L11:
        this.zzf.clear();     // Catch: Throwable -> L39
        monitor-exit(r0);     // Catch: Throwable -> L39
        Map r3 = this.zzg;     // Catch: Exception -> L42 Throwable -> L47
        monitor-enter(r3);     // Catch: Exception -> L42 Throwable -> L47
        Iterator r4 = this.zzg.values().iterator();     // Catch: Throwable -> L36
    L17:
        if (r4.hasNext() == false) goto L19;
        zzay r5 = (zzay) r4.next();     // Catch: Throwable -> L36
        ((zzam) getService()).zzz(zzbh.zza(r5, null));     // Catch: Throwable -> L36
        goto L17
    L19:
        this.zzg.clear();     // Catch: Throwable -> L36
        monitor-exit(r3);     // Catch: Throwable -> L36
        Map r6 = this.zzh;     // Catch: Exception -> L42 Throwable -> L47
        monitor-enter(r6);     // Catch: Exception -> L42 Throwable -> L47
        Iterator r7 = this.zzh.values().iterator();     // Catch: Throwable -> L33
    L25:
        if (r7.hasNext() == false) goto L27;
        zzaz r8 = (zzaz) r7.next();     // Catch: Throwable -> L33
        ((zzam) getService()).zzy(new zzj(2, null, r8, null));     // Catch: Throwable -> L33
        goto L25
    L27:
        this.zzh.clear();     // Catch: Throwable -> L33
        monitor-exit(r6);     // Catch: Throwable -> L33
        if (this.zzj == false) goto L44;
        zzF(false, new zzat(this));     // Catch: Exception -> L42 Throwable -> L47
    L33:
        th = move-exception;
        throw th;     // Catch: Exception -> L42 Throwable -> L47
    L36:
        th = move-exception;
        throw th;     // Catch: Exception -> L42 Throwable -> L47
    L39:
        th = move-exception;
        throw th;     // Catch: Exception -> L42 Throwable -> L47
    L42:
        e = move-exception;
        Log.e("LocationClientImpl", "Client disconnected before listeners could be cleaned up", e);     // Catch: Throwable -> L47
        goto L44
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    public final Feature[] getApiFeatures() {
        return com.google.android.gms.location.zzy.zzj;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    protected final Bundle getGetServiceRequestExtraArgs() {
        Bundle r0 = new Bundle();
        r0.putString("client_name", this.zzi);
        return r0;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient, com.google.android.gms.common.api.Api.Client
    public final int getMinApkVersion() {
        return 11717000;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    protected final String getServiceDescriptor() {
        return "com.google.android.gms.location.internal.IGoogleLocationManagerService";
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    protected final String getStartServiceAction() {
        return "com.google.android.location.internal.GoogleLocationManagerService.START";
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    public final boolean usesClientTelemetry() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzA(PendingIntent r11, zzai r12) throws RemoteException {
        ((zzam) getService()).zzz(new zzbh(2, null, null, null, r11, r12, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzB(zzbf r11, ListenerHolder r12, zzai r13) throws RemoteException {
        ListenerHolder.ListenerKey r0 = r12.getListenerKey();
        if (r0 != null) goto L6;
        Log.e("LocationClientImpl", "requested location updates on dead listener", new RuntimeException());
        return;
    L6:
        getContext();
        monitor-enter(this);
        Map r1 = this.zzg;     // Catch: Throwable -> L21
        monitor-enter(r1);     // Catch: Throwable -> L21
        zzay r2 = (zzay) this.zzg.get(r0);     // Catch: Throwable -> L18
        if (r2 != null) goto L13;
        r2 = new zzay(r12);     // Catch: Throwable -> L18
        this.zzg.put(r0, r2);     // Catch: Throwable -> L18
    L13:
        zzay r6 = r2;
        monitor-exit(r1);     // Catch: Throwable -> L18
        ((zzam) getService()).zzz(new zzbh(1, r11, null, r6, null, r13, r0.toIdString()));     // Catch: Throwable -> L21
        monitor-exit(this);     // Catch: Throwable -> L21
        return;
    L18:
        th = move-exception;
        throw th;     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        throw th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzC(zzbf r11, ListenerHolder r12, zzai r13) throws RemoteException {
        ListenerHolder.ListenerKey r0 = r12.getListenerKey();
        if (r0 != null) goto L6;
        Log.e("LocationClientImpl", "requested location updates on dead listener", new RuntimeException());
        return;
    L6:
        getContext();
        monitor-enter(this);
        Map r1 = this.zzf;     // Catch: Throwable -> L21
        monitor-enter(r1);     // Catch: Throwable -> L21
        zzbc r2 = (zzbc) this.zzf.get(r0);     // Catch: Throwable -> L18
        if (r2 != null) goto L13;
        r2 = new zzbc(r12);     // Catch: Throwable -> L18
        this.zzf.put(r0, r2);     // Catch: Throwable -> L18
    L13:
        zzbc r5 = r2;
        monitor-exit(r1);     // Catch: Throwable -> L18
        ((zzam) getService()).zzz(new zzbh(1, r11, r5, null, null, r13, r0.toIdString()));     // Catch: Throwable -> L21
        monitor-exit(this);     // Catch: Throwable -> L21
        return;
    L18:
        th = move-exception;
        throw th;     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        throw th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzD(zzbf r11, PendingIntent r12, zzai r13) throws RemoteException {
        getContext();
        zzam r0 = (zzam) getService();
        int r1 = r12.hashCode();
        StringBuilder r2 = new StringBuilder(25);
        r2.append("PendingIntent@");
        r2.append(r1);
        r0.zzz(new zzbh(1, r11, null, null, r12, r13, r2.toString()));
    }

    public final void zzE(Location r2, IStatusCallback r3) throws RemoteException {
        if (zzG(com.google.android.gms.location.zzy.zzh) == false) goto L6;
        ((zzam) getService()).zzv(r2, r3);
        return;
    L6:
        ((zzam) getService()).zzu(r2);
        r3.onResult(Status.RESULT_SUCCESS);
    }

    public final void zzF(boolean r2, IStatusCallback r3) throws RemoteException {
        if (zzG(com.google.android.gms.location.zzy.zzg) == false) goto L5;
        ((zzam) getService()).zzx(r2, r3);
    L6:
        this.zzj = r2;
        return;
    L5:
        ((zzam) getService()).zzw(r2);
        r3.onResult(Status.RESULT_SUCCESS);
        goto L6
    }

    public final LocationAvailability zzp() throws RemoteException {
        return ((zzam) getService()).zzf(getContext().getPackageName());
    }

    public final void zzq(GeofencingRequest r2, PendingIntent r3, BaseImplementation.ResultHolder r4) throws RemoteException {
        Preconditions.checkNotNull(r2, "geofencingRequest can't be null.");
        Preconditions.checkNotNull(r3, "PendingIntent must be specified.");
        Preconditions.checkNotNull(r4, "ResultHolder not provided.");
        zzba r0 = new zzba(r4);
        ((zzam) getService()).zzg(r2, r3, r0);
    }

    public final void zzr(LocationSettingsRequest r4, BaseImplementation.ResultHolder r5, String r6) throws RemoteException {
        boolean r7 = true;
        if (r4 == null) goto L5;
        boolean r1 = true;
    L6:
        Preconditions.checkArgument(r1, "locationSettingsRequest can't be null nor empty.");
        if (r5 != null) goto L10;
        r7 = false;
    L10:
        Preconditions.checkArgument(r7, "listener can't be null.");
        zzbd r8 = new zzbd(r5);
        ((zzam) getService()).zzh(r4, r8, null);
        return;
    L5:
        r1 = false;
        goto L6
    }

    public final void zzs(zzai r2) throws RemoteException {
        ((zzam) getService()).zzi(r2);
    }

    public final void zzt(CurrentLocationRequest r6, CancellationToken r7, zzao r8) throws RemoteException {
        if (zzG(com.google.android.gms.location.zzy.zze) == false) goto L8;
        final ICancelToken r9 = ((zzam) getService()).zze(r6, r8);
        if (r7 == null) goto L13;
        r7.onCanceledRequested(new zzar(r9));
        return;
    L13:
        return;
    L8:
        final AtomicReference r0 = new AtomicReference();
        OnTokenCanceledListener r1 = new zzas(this, r0);
        ListenerHolder r2 = ListenerHolders.createListenerHolder(new zzau(this, r8, r1), zzbn.zza(Looper.getMainLooper()), LocationCallback.class.getSimpleName());
        r0.set(r2);
        if (r7 == null) goto L11;
        r7.onCanceledRequested(r1);
    L11:
        LocationRequest r10 = LocationRequest.create();
        r10.setPriority(r6.getPriority());
        r10.setInterval(0);
        r10.setFastestInterval(0);
        r10.setExpirationDuration(r6.getDurationMillis());
        zzbf r11 = zzbf.zzc(null, r10);
        r11.zzj = true;
        r11.zze(r6.getMaxUpdateAgeMillis());
        zzB(r11, r2, new zzav(this, r8));
    }

    public final void zzu(LastLocationRequest r2, zzao r3) throws RemoteException {
        if (zzG(com.google.android.gms.location.zzy.zzf) == false) goto L6;
        ((zzam) getService()).zzj(r2, r3);
        return;
    L6:
        r3.zzb(Status.RESULT_SUCCESS, ((zzam) getService()).zzd());
    }

    public final void zzv(PendingIntent r2) throws RemoteException {
        Preconditions.checkNotNull(r2);
        ((zzam) getService()).zzl(r2);
    }

    public final void zzw(PendingIntent r3, BaseImplementation.ResultHolder r4) throws RemoteException {
        Preconditions.checkNotNull(r3, "PendingIntent must be specified.");
        Preconditions.checkNotNull(r4, "ResultHolder not provided.");
        zzba r0 = new zzba(r4);
        ((zzam) getService()).zzn(r3, r0, getContext().getPackageName());
    }

    public final void zzx(List r4, BaseImplementation.ResultHolder r5) throws RemoteException {
        if (r4 != null) goto L5;
    L7:
        boolean r1 = false;
    L8:
        Preconditions.checkArgument(r1, "geofenceRequestIds can't be null nor empty.");
        Preconditions.checkNotNull(r5, "ResultHolder not provided.");
        String[] r6 = (String[]) r4.toArray(new String[0]);
        zzba r0 = new zzba(r5);
        ((zzam) getService()).zzo(r6, r0, getContext().getPackageName());
        return;
    L5:
        if (r4.size() <= 0) goto L7;
        r1 = true;
        goto L8
    }

    public final void zzy(ListenerHolder.ListenerKey r3, zzai r4) throws RemoteException {
        Preconditions.checkNotNull(r3, "Invalid null listener key");
        Map r0 = this.zzg;
        monitor-enter(r0);
        zzay r5 = (zzay) this.zzg.remove(r3);     // Catch: Throwable -> L9
        if (r5 == null) goto L7;
        r5.zzc();     // Catch: Throwable -> L9
        ((zzam) getService()).zzz(zzbh.zza(r5, r4));     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public final void zzz(ListenerHolder.ListenerKey r3, zzai r4) throws RemoteException {
        Preconditions.checkNotNull(r3, "Invalid null listener key");
        Map r0 = this.zzf;
        monitor-enter(r0);
        zzbc r5 = (zzbc) this.zzf.remove(r3);     // Catch: Throwable -> L9
        if (r5 == null) goto L7;
        r5.zzc();     // Catch: Throwable -> L9
        ((zzam) getService()).zzz(zzbh.zzb(r5, r4));     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }
}
