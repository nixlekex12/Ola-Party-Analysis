package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.Preconditions;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import javax.annotation.concurrent.GuardedBy;
import org.checkerframework.checker.initialization.qual.NotOnlyInitialized;

/* JADX INFO: loaded from: classes2.dex */
public final class zabi implements zaca, zau {
    final Map zaa;
    final Map zab;

    @Nullable
    final ClientSettings zac;
    final Map zad;

    @Nullable
    final Api.AbstractClientBuilder zae;
    int zaf;
    final zabe zag;
    final zabz zah;
    private final Lock zai;
    private final Condition zaj;
    private final Context zak;
    private final GoogleApiAvailabilityLight zal;
    private final zabh zam;

    @NotOnlyInitialized
    private volatile zabf zan;

    @Nullable
    private ConnectionResult zao;

    public zabi(Context r2, zabe r3, Lock r4, Looper r5, GoogleApiAvailabilityLight r6, Map r7, @Nullable ClientSettings r8, Map r9, @Nullable Api.AbstractClientBuilder r10, ArrayList r11, zabz r12) {
        this.zab = new HashMap();
        this.zao = null;
        this.zak = r2;
        this.zai = r4;
        this.zal = r6;
        this.zaa = r7;
        this.zac = r8;
        this.zad = r9;
        this.zae = r10;
        this.zag = r3;
        this.zah = r12;
        int r13 = r11.size();
        int r14 = 0;
    L3:
        if (r14 >= r13) goto L5;
        ((zat) r11.get(r14)).zaa(this);
        r14 = r14 + 1;
        goto L3
    L5:
        this.zam = new zabh(this, r5);
        this.zaj = r4.newCondition();
        this.zan = new zaax(this);
    }

    static /* bridge */ /* synthetic */ zabf zag(zabi r0) {
        return r0.zan;
    }

    static /* bridge */ /* synthetic */ Lock zah(zabi r0) {
        return r0.zai;
    }

    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    public final void onConnected(@Nullable Bundle r2) {
        this.zai.lock();
        this.zan.zag(r2);     // Catch: Throwable -> L6
        this.zai.unlock();
        return;
    L6:
        th = move-exception;
        this.zai.unlock();
        throw th;
    }

    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    public final void onConnectionSuspended(int r2) {
        this.zai.lock();
        this.zan.zai(r2);     // Catch: Throwable -> L6
        this.zai.unlock();
        return;
    L6:
        th = move-exception;
        this.zai.unlock();
        throw th;
    }

    @Override // com.google.android.gms.common.api.internal.zau
    public final void zaa(@NonNull ConnectionResult r2, @NonNull Api r3, boolean r4) {
        this.zai.lock();
        this.zan.zah(r2, r3, r4);     // Catch: Throwable -> L6
        this.zai.unlock();
        return;
    L6:
        th = move-exception;
        this.zai.unlock();
        throw th;
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    @GuardedBy
    public final ConnectionResult zab() {
        zaq();
    L4:
        if ((this.zan instanceof zaaw) == false) goto L10;
        this.zaj.await();     // Catch: InterruptedException -> L7
    L7:
        Thread.currentThread().interrupt();
        return new ConnectionResult(15, null);
    L10:
        if ((this.zan instanceof zaaj) == true) goto L12;
        ConnectionResult r0 = this.zao;
        if (r0 == null) goto L17;
        return r0;
    L17:
        return new ConnectionResult(13, null);
    L12:
        return ConnectionResult.RESULT_SUCCESS;
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    @GuardedBy
    public final ConnectionResult zac(long r4, TimeUnit r6) {
        zaq();
        long r5 = r6.toNanos(r4);
    L4:
        if ((this.zan instanceof zaaw) == false) goto L14;
        if (r5 <= 0) goto L7;
        r5 = this.zaj.awaitNanos(r5);     // Catch: InterruptedException -> L11
    L11:
        Thread.currentThread().interrupt();
        return new ConnectionResult(15, null);
    L7:
        zar();     // Catch: InterruptedException -> L11
        return new ConnectionResult(14, null);
    L14:
        if ((this.zan instanceof zaaj) == true) goto L16;
        ConnectionResult r7 = this.zao;
        if (r7 == null) goto L21;
        return r7;
    L21:
        return new ConnectionResult(13, null);
    L16:
        return ConnectionResult.RESULT_SUCCESS;
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    @Nullable
    @GuardedBy
    public final ConnectionResult zad(@NonNull Api r2) {
        Api.AnyClientKey r3 = r2.zab();
        if (this.zaa.containsKey(r3) == true) goto L5;
        return null;
    L5:
        if (((Api.Client) this.zaa.get(r3)).isConnected() == false) goto L9;
        return ConnectionResult.RESULT_SUCCESS;
    L9:
        if (this.zab.containsKey(r3) == true) goto L11;
        return null;
    L11:
        return (ConnectionResult) this.zab.get(r3);
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    @GuardedBy
    public final BaseImplementation.ApiMethodImpl zae(@NonNull BaseImplementation.ApiMethodImpl r2) {
        r2.zak();
        this.zan.zaa(r2);
        return r2;
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    @GuardedBy
    public final BaseImplementation.ApiMethodImpl zaf(@NonNull BaseImplementation.ApiMethodImpl r2) {
        r2.zak();
        return this.zan.zab(r2);
    }

    final void zai() {
        this.zai.lock();
        this.zag.zak();     // Catch: Throwable -> L6
        this.zan = new zaaj(this);     // Catch: Throwable -> L6
        this.zan.zad();     // Catch: Throwable -> L6
        this.zaj.signalAll();     // Catch: Throwable -> L6
        this.zai.unlock();
        return;
    L6:
        th = move-exception;
        this.zai.unlock();
        throw th;
    }

    final void zaj() {
        this.zai.lock();
        this.zan = new zaaw(this, this.zac, this.zad, this.zal, this.zae, this.zai, this.zak);     // Catch: Throwable -> L6
        this.zan.zad();     // Catch: Throwable -> L6
        this.zaj.signalAll();     // Catch: Throwable -> L6
        this.zai.unlock();
        return;
    L6:
        th = move-exception;
        this.zai.unlock();
        throw th;
    }

    final void zak(@Nullable ConnectionResult r2) {
        this.zai.lock();
        this.zao = r2;     // Catch: Throwable -> L6
        this.zan = new zaax(this);     // Catch: Throwable -> L6
        this.zan.zad();     // Catch: Throwable -> L6
        this.zaj.signalAll();     // Catch: Throwable -> L6
        this.zai.unlock();
        return;
    L6:
        th = move-exception;
        this.zai.unlock();
        throw th;
    }

    final void zal(zabg r3) {
        Message r4 = this.zam.obtainMessage(1, r3);
        this.zam.sendMessage(r4);
    }

    final void zam(RuntimeException r3) {
        Message r4 = this.zam.obtainMessage(2, r3);
        this.zam.sendMessage(r4);
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    @GuardedBy
    public final void zaq() {
        this.zan.zae();
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    @GuardedBy
    public final void zar() {
        if (this.zan.zaj() == false) goto L6;
        this.zab.clear();
        return;
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    public final void zas(String r6, @Nullable FileDescriptor r7, PrintWriter r8, @Nullable String[] r9) {
        r8.append(r6).append("mState=").println(this.zan);
        Iterator r0 = this.zad.keySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        String r1 = String.valueOf(r6);
        Api r2 = (Api) r0.next();
        r8.append(r6).append(r2.zad()).println(":");
        ((Api.Client) Preconditions.checkNotNull((Api.Client) this.zaa.get(r2.zab()))).dump(r1.concat("  "), r7, r8, r9);
        goto L4
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    @GuardedBy
    public final void zat() {
        if ((this.zan instanceof zaaj) == false) goto L6;
        ((zaaj) this.zan).zaf();
        return;
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    public final void zau() {
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    public final boolean zaw() {
        return this.zan instanceof zaaj;
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    public final boolean zax() {
        return this.zan instanceof zaaw;
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    public final boolean zay(SignInConnectionListener r1) {
        return false;
    }
}
