package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.a;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes2.dex */
final class zaaa implements zaca {
    private final Context zaa;
    private final zabe zab;
    private final Looper zac;
    private final zabi zad;
    private final zabi zae;
    private final Map zaf;
    private final Set zag;

    @Nullable
    private final Api.Client zah;

    @Nullable
    private Bundle zai;

    @Nullable
    private ConnectionResult zaj;

    @Nullable
    private ConnectionResult zak;
    private boolean zal;
    private final Lock zam;

    @GuardedBy
    private int zan;

    private zaaa(Context r19, zabe r20, Lock r21, Looper r22, GoogleApiAvailabilityLight r23, Map r24, Map r25, ClientSettings r26, Api.AbstractClientBuilder r27, @Nullable Api.Client r28, ArrayList r29, ArrayList r30, Map r31, Map r32) {
        this.zag = Collections.newSetFromMap(new WeakHashMap());
        this.zaj = null;
        this.zak = null;
        this.zal = false;
        this.zan = 0;
        this.zaa = r19;
        this.zab = r20;
        this.zam = r21;
        this.zac = r22;
        this.zah = r28;
        this.zad = new zabi(r19, r20, r21, r22, r23, r25, null, r32, null, r30, new zax(this, null));
        this.zae = new zabi(r19, r20, r21, r22, r23, r24, r26, r31, r27, r29, new zaz(this, null));
        a r1 = new a();
        Iterator r2 = r25.keySet().iterator();
    L4:
        if (r2.hasNext() == false) goto L6;
        r1.put((Api.AnyClientKey) r2.next(), this.zad);
        goto L4
    L6:
        Iterator r3 = r24.keySet().iterator();
    L8:
        if (r3.hasNext() == false) goto L10;
        r1.put((Api.AnyClientKey) r3.next(), this.zae);
        goto L8
    L10:
        this.zaf = Collections.unmodifiableMap(r1);
    }

    @GuardedBy
    private final void zaA(ConnectionResult r3) {
        int r0 = this.zan;
        if (r0 != 1) goto L5;
    L8:
        zaB();
    L9:
        this.zan = 0;
        return;
    L5:
        if (r0 == 2) goto L7;
        Log.wtf("CompositeGAC", "Attempted to call failure callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new Exception());
        goto L9
    L7:
        this.zab.zaa(r3);
        goto L8
    }

    @GuardedBy
    private final void zaB() {
        Iterator r0 = this.zag.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((SignInConnectionListener) r0.next()).onComplete();
        goto L4
    L6:
        this.zag.clear();
    }

    @GuardedBy
    private final boolean zaC() {
        ConnectionResult r0 = this.zak;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.getErrorCode() != 4) goto L10;
        return true;
    L10:
        return false;
    }

    private final boolean zaD(BaseImplementation.ApiMethodImpl r2) {
        Api.AnyClientKey r3 = r2.getClientKey();
        zabi r4 = (zabi) this.zaf.get(r3);
        Preconditions.checkNotNull(r4, "GoogleApiClient is not configured to use the API required for this call.");
        return r4.equals(this.zae);
    }

    private static boolean zaE(@Nullable ConnectionResult r0) {
        if (r0 != null) goto L4;
        return false;
    L4:
        if (r0.isSuccess() == false) goto L9;
        return true;
    L9:
        return false;
    }

    static /* bridge */ /* synthetic */ ConnectionResult zaa(zaaa r0) {
        return r0.zak;
    }

    public static zaaa zag(Context r16, zabe r17, Lock r18, Looper r19, GoogleApiAvailabilityLight r20, Map r21, ClientSettings r22, Map r23, Api.AbstractClientBuilder r24, ArrayList r25) {
        a r6 = new a();
        a r7 = new a();
        Iterator r1 = r21.entrySet().iterator();
        Api.Client r10 = null;
    L4:
        if (r1.hasNext() == false) goto L12;
        Map.Entry r2 = (Map.Entry) r1.next();
        Api.Client r4 = (Api.Client) r2.getValue();
        if (true != r4.providesSignIn()) goto L8;
        r10 = r4;
    L8:
        boolean r3 = r4.requiresSignIn();
        Api.AnyClientKey r5 = (Api.AnyClientKey) r2.getKey();
        if (r3 == true) goto L10;
        r7.put(r5, r4);
        goto L4
    L10:
        r6.put(r5, r4);
        goto L4
    L12:
        Preconditions.checkState(!r6.isEmpty(), "CompositeGoogleApiClient should not be used without any APIs that require sign-in.");
        a r13 = new a();
        a r14 = new a();
        Iterator r8 = r23.keySet().iterator();
    L14:
        if (r8.hasNext() == false) goto L23;
        Api r9 = (Api) r8.next();
        Api.AnyClientKey r11 = r9.zab();
        if (r6.containsKey(r11) == true) goto L17;
        if (r7.containsKey(r11) == false) goto L22;
        r14.put(r9, (Boolean) r23.get(r9));
        goto L14
    L22:
        throw new IllegalStateException("Each API in the isOptionalMap must have a corresponding client in the clients map.");
    L17:
        r13.put(r9, (Boolean) r23.get(r9));
        goto L14
    L23:
        ArrayList r12 = new ArrayList();
        ArrayList r15 = new ArrayList();
        int r0 = r25.size();
        int r26 = 0;
    L24:
        if (r26 >= r0) goto L35;
        zat r27 = (zat) r25.get(r26);
        if (r13.containsKey(r27.zaa) == false) goto L29;
        r12.add(r27);
    L31:
        r26 = r26 + 1;
        goto L24
    L29:
        if (r14.containsKey(r27.zaa) == false) goto L33;
        r15.add(r27);
        goto L31
    L33:
        throw new IllegalStateException("Each ClientCallbacks must have a corresponding API in the isOptionalMap");
    L35:
        return new zaaa(r16, r17, r18, r19, r20, r6, r7, r22, r24, r10, r12, r15, r13, r14);
    }

    static /* bridge */ /* synthetic */ zabi zah(zaaa r0) {
        return r0.zad;
    }

    static /* bridge */ /* synthetic */ zabi zai(zaaa r0) {
        return r0.zae;
    }

    static /* bridge */ /* synthetic */ Lock zaj(zaaa r0) {
        return r0.zam;
    }

    static /* bridge */ /* synthetic */ void zak(zaaa r0, ConnectionResult r1) {
        r0.zaj = r1;
    }

    static /* bridge */ /* synthetic */ void zal(zaaa r0, ConnectionResult r1) {
        r0.zak = r1;
    }

    static /* bridge */ /* synthetic */ void zam(zaaa r0, boolean r1) {
        r0.zal = r1;
    }

    static /* bridge */ /* synthetic */ void zan(zaaa r1, int r2, boolean r3) {
        r1.zab.zac(r2, r3);
        r1.zak = null;
        r1.zaj = null;
    }

    static /* bridge */ /* synthetic */ void zao(zaaa r1, Bundle r2) {
        Bundle r0 = r1.zai;
        if (r0 != null) goto L6;
        r1.zai = r2;
        return;
    L6:
        if (r2 == null) goto L9;
        r0.putAll(r2);
        return;
    }

    static /* bridge */ /* synthetic */ void zap(zaaa r4) {
        if (zaE(r4.zaj) == false) goto L27;
        if (zaE(r4.zak) == false) goto L7;
    L17:
        int r0 = r4.zan;
        if (r0 != 1) goto L20;
    L23:
        r4.zaB();
    L24:
        r4.zan = 0;
        return;
    L20:
        if (r0 == 2) goto L22;
        Log.wtf("CompositeGAC", "Attempted to call success callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new AssertionError());
        goto L24
    L22:
        ((zabe) Preconditions.checkNotNull(r4.zab)).zab(r4.zai);
        goto L23
    L7:
        if (r4.zaC() == true) goto L17;
        ConnectionResult r1 = r4.zak;
        if (r1 != null) goto L12;
        return;
    L12:
        if (r4.zan != 1) goto L15;
        r4.zaB();
        return;
    L15:
        r4.zaA(r1);
        r4.zad.zar();
        return;
    L27:
        if (r4.zaj != null) goto L29;
    L33:
        ConnectionResult r2 = r4.zaj;
        if (r2 == null) goto L43;
        ConnectionResult r3 = r4.zak;
        if (r3 != null) goto L38;
        return;
    L38:
        if (r4.zae.zaf >= r4.zad.zaf) goto L40;
        r2 = r3;
    L40:
        r4.zaA(r2);
        return;
    L43:
        return;
    L29:
        if (zaE(r4.zak) == false) goto L33;
        r4.zae.zar();
        r4.zaA((ConnectionResult) Preconditions.checkNotNull(r4.zaj));
    }

    static /* bridge */ /* synthetic */ boolean zav(zaaa r0) {
        return r0.zal;
    }

    @Nullable
    private final PendingIntent zaz() {
        if (this.zah != null) goto L7;
        return null;
    L7:
        return PendingIntent.getActivity(this.zaa, System.identityHashCode(this.zab), this.zah.getSignInIntent(), com.google.android.gms.internal.base.zap.zaa | 134217728);
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    @GuardedBy
    public final ConnectionResult zab() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    @GuardedBy
    public final ConnectionResult zac(long r1, @NonNull TimeUnit r3) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    @Nullable
    @GuardedBy
    public final ConnectionResult zad(@NonNull Api r3) {
        if (Objects.equal(this.zaf.get(r3.zab()), this.zae) == false) goto L11;
        if (zaC() == false) goto L9;
        return new ConnectionResult(4, zaz());
    L9:
        return this.zae.zad(r3);
    L11:
        return this.zad.zad(r3);
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    @GuardedBy
    public final BaseImplementation.ApiMethodImpl zae(@NonNull BaseImplementation.ApiMethodImpl r5) {
        if (zaD(r5) == true) goto L5;
        this.zad.zae(r5);
        return r5;
    L5:
        if (zaC() == false) goto L8;
        r5.setFailedResult(new Status(4, null, zaz()));
        return r5;
    L8:
        this.zae.zae(r5);
        return r5;
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    @GuardedBy
    public final BaseImplementation.ApiMethodImpl zaf(@NonNull BaseImplementation.ApiMethodImpl r5) {
        if (zaD(r5) == false) goto L11;
        if (zaC() == false) goto L9;
        r5.setFailedResult(new Status(4, null, zaz()));
        return r5;
    L9:
        return this.zae.zaf(r5);
    L11:
        return this.zad.zaf(r5);
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    @GuardedBy
    public final void zaq() {
        this.zan = 2;
        this.zal = false;
        this.zak = null;
        this.zaj = null;
        this.zad.zaq();
        this.zae.zaq();
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    @GuardedBy
    public final void zar() {
        this.zak = null;
        this.zaj = null;
        this.zan = 0;
        this.zad.zar();
        this.zae.zar();
        zaB();
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    public final void zas(String r5, @Nullable FileDescriptor r6, PrintWriter r7, @Nullable String[] r8) {
        r7.append(r5).append("authClient").println(":");
        String r0 = String.valueOf(r5);
        this.zae.zas(r0.concat("  "), r6, r7, r8);
        r7.append(r5).append("anonClient").println(":");
        String r9 = String.valueOf(r5);
        this.zad.zas(r9.concat("  "), r6, r7, r8);
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    @GuardedBy
    public final void zat() {
        this.zad.zat();
        this.zae.zat();
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    public final void zau() {
        this.zam.lock();
        boolean r0 = zax();     // Catch: Throwable -> L9
        this.zae.zar();     // Catch: Throwable -> L9
        this.zak = new ConnectionResult(4);     // Catch: Throwable -> L9
        if (r0 == false) goto L6;
        new com.google.android.gms.internal.base.zau(this.zac).post(new zav(this));     // Catch: Throwable -> L9
    L7:
        this.zam.unlock();
        return;
    L6:
        zaB();     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        this.zam.unlock();
        throw th;
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    public final boolean zaw() {
        this.zam.lock();
        boolean r1 = false;
        if (this.zad.zaw() == true) goto L6;
    L12:
        this.zam.unlock();
        return r1;
    L6:
        if (this.zae.zaw() == false) goto L8;
    L11:
        r1 = true;
        goto L12
    L8:
        if (zaC() == true) goto L11;
        if (this.zan != 1) goto L12;
    L14:
        th = move-exception;
        this.zam.unlock();
        throw th;
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    public final boolean zax() {
        this.zam.lock();
        if (this.zan != 2) goto L7;
        boolean r0 = true;
    L8:
        this.zam.unlock();
        return r0;
    L7:
        r0 = false;
    L10:
        th = move-exception;
        this.zam.unlock();
        throw th;
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    public final boolean zay(SignInConnectionListener r2) {
        this.zam.lock();
    L17:
        th = move-exception;
        this.zam.unlock();
        throw th;
    L4:
        if (zax() == true) goto L8;
        if (zaw() == true) goto L8;
    L15:
        this.zam.unlock();
        return false;
    L8:
        if (this.zae.zaw() == true) goto L15;
        this.zag.add(r2);     // Catch: Throwable -> L17
        if (this.zan != 0) goto L12;
        this.zan = 1;     // Catch: Throwable -> L17
    L12:
        this.zak = null;     // Catch: Throwable -> L17
        this.zae.zaq();     // Catch: Throwable -> L17
        this.zam.unlock();
        return true;
    }
}
