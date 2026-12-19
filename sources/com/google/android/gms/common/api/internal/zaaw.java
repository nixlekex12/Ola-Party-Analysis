package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.IAccountAccessor;
import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Future;
import java.util.concurrent.locks.Lock;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes2.dex */
public final class zaaw implements zabf {
    private final zabi zaa;
    private final Lock zab;
    private final Context zac;
    private final GoogleApiAvailabilityLight zad;

    @Nullable
    private ConnectionResult zae;
    private int zaf;
    private int zag;
    private int zah;
    private final Bundle zai;
    private final Set zaj;

    @Nullable
    private com.google.android.gms.signin.zae zak;
    private boolean zal;
    private boolean zam;
    private boolean zan;

    @Nullable
    private IAccountAccessor zao;
    private boolean zap;
    private boolean zaq;

    @Nullable
    private final ClientSettings zar;
    private final Map zas;

    @Nullable
    private final Api.AbstractClientBuilder zat;
    private final ArrayList zau;

    public zaaw(zabi r2, @Nullable ClientSettings r3, Map r4, GoogleApiAvailabilityLight r5, @Nullable Api.AbstractClientBuilder r6, Lock r7, Context r8) {
        this.zai = new Bundle();
        this.zaj = new HashSet();
        this.zau = new ArrayList();
        this.zaa = r2;
        this.zar = r3;
        this.zas = r4;
        this.zad = r5;
        this.zat = r6;
        this.zab = r7;
        this.zac = r8;
    }

    @GuardedBy
    private final void zaA() {
        this.zam = false;
        zabe r0 = this.zaa.zag;
        r0.zad = Collections.emptySet();
        Iterator r1 = this.zaj.iterator();
    L4:
        if (r1.hasNext() == false) goto L8;
        Api.AnyClientKey r2 = (Api.AnyClientKey) r1.next();
        if (this.zaa.zab.containsKey(r2) == true) goto L4;
        this.zaa.zab.put(r2, new ConnectionResult(17, null));
        goto L4
    }

    @GuardedBy
    private final void zaB(boolean r3) {
        com.google.android.gms.signin.zae r0 = this.zak;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isConnected() == false) goto L8;
        if (r3 == false) goto L8;
        r0.zaa();
    L8:
        r0.disconnect();
        ClientSettings r4 = (ClientSettings) Preconditions.checkNotNull(this.zar);
        this.zao = null;
    }

    @GuardedBy
    private final void zaC() {
        this.zaa.zai();
        zabj.zaa().execute(new zaak(this));
        com.google.android.gms.signin.zae r0 = this.zak;
        if (r0 != null) goto L5;
    L8:
        Iterator r1 = this.zaa.zab.keySet().iterator();
    L10:
        if (r1.hasNext() == false) goto L13;
        Api.AnyClientKey r2 = (Api.AnyClientKey) r1.next();
        ((Api.Client) Preconditions.checkNotNull((Api.Client) this.zaa.zaa.get(r2))).disconnect();
        goto L10
    L13:
        if (this.zai.isEmpty() == false) goto L15;
        Bundle r3 = null;
    L16:
        this.zaa.zah.zab(r3);
        return;
    L15:
        r3 = this.zai;
        goto L16
    L5:
        if (this.zap == false) goto L7;
        r0.zac((IAccountAccessor) Preconditions.checkNotNull(this.zao), this.zaq);
    L7:
        zaB(false);
        goto L8
    }

    @GuardedBy
    private final void zaD(ConnectionResult r2) {
        zaz();
        zaB(!r2.hasResolution());
        this.zaa.zak(r2);
        this.zaa.zah.zaa(r2);
    }

    @GuardedBy
    private final void zaE(ConnectionResult r3, Api r4, boolean r5) {
        int r0 = r4.zac().getPriority();
        if (r5 == false) goto L10;
        if (r3.hasResolution() == true) goto L10;
        if (this.zad.getErrorResolutionIntent(r3.getErrorCode()) != null) goto L10;
    L14:
        this.zaa.zab.put(r4.zab(), r3);
        return;
    L10:
        if (this.zae != null) goto L12;
    L13:
        this.zae = r3;
        this.zaf = r0;
        goto L14
    L12:
        if (r0 >= this.zaf) goto L14;
        goto L13
    }

    @GuardedBy
    private final void zaF() {
        if (this.zah == 0) goto L6;
        return;
    L6:
        if (this.zam == true) goto L8;
    L9:
        ArrayList r0 = new ArrayList();
        this.zag = 1;
        this.zah = this.zaa.zaa.size();
        Iterator r1 = this.zaa.zaa.keySet().iterator();
    L11:
        if (r1.hasNext() == false) goto L19;
        Api.AnyClientKey r2 = (Api.AnyClientKey) r1.next();
        if (this.zaa.zab.containsKey(r2) == true) goto L15;
        r0.add((Api.Client) this.zaa.zaa.get(r2));
        goto L11
    L15:
        if (zaH() == false) goto L11;
        zaC();
        goto L11
    L19:
        if (r0.isEmpty() == true) goto L31;
        this.zau.add(zabj.zaa().submit(new zaap(this, r0)));
        return;
    L31:
        return;
    L8:
        if (this.zan == true) goto L9;
    }

    @GuardedBy
    private final boolean zaG(int r5) {
        if (this.zag == r5) goto L6;
        Log.w("GACConnecting", this.zaa.zag.zaf());
        Log.w("GACConnecting", "Unexpected callback in ".concat(toString()));
        Log.w("GACConnecting", "mRemainingConnections=" + this.zah);
        Log.e("GACConnecting", "GoogleApiClient connecting is in step " + zaJ(this.zag) + " but received callback for step " + zaJ(r5), new Exception());
        zaD(new ConnectionResult(8, null));
        return false;
    L6:
        return true;
    }

    @GuardedBy
    private final boolean zaH() {
        int r0 = this.zah - 1;
        this.zah = r0;
        if (r0 <= 0) goto L5;
        return false;
    L5:
        if (r0 >= 0) goto L9;
        Log.w("GACConnecting", this.zaa.zag.zaf());
        Log.wtf("GACConnecting", "GoogleApiClient received too many callbacks for the given step. Clients may be in an unexpected state; GoogleApiClient will now disconnect.", new Exception());
        ConnectionResult r1 = new ConnectionResult(8, null);
    L7:
        zaD(r1);
        return false;
    L9:
        r1 = this.zae;
        if (r1 == null) goto L12;
        this.zaa.zaf = this.zaf;
        goto L7
    L12:
        return true;
    }

    @GuardedBy
    private final boolean zaI(ConnectionResult r2) {
        if (this.zal == true) goto L5;
        return false;
    L5:
        if (r2.hasResolution() == true) goto L10;
        return true;
    L10:
        return false;
    }

    private static final String zaJ(int r0) {
        if (r0 == 0) goto L5;
        return "STEP_GETTING_REMOTE_SERVICE";
    L5:
        return "STEP_SERVICE_BINDINGS_AND_SIGN_IN";
    }

    static /* bridge */ /* synthetic */ Context zac(zaaw r0) {
        return r0.zac;
    }

    static /* bridge */ /* synthetic */ GoogleApiAvailabilityLight zaf(zaaw r0) {
        return r0.zad;
    }

    static /* bridge */ /* synthetic */ zabi zak(zaaw r0) {
        return r0.zaa;
    }

    static /* bridge */ /* synthetic */ ClientSettings zal(zaaw r0) {
        return r0.zar;
    }

    static /* bridge */ /* synthetic */ IAccountAccessor zam(zaaw r0) {
        return r0.zao;
    }

    static /* bridge */ /* synthetic */ com.google.android.gms.signin.zae zan(zaaw r0) {
        return r0.zak;
    }

    static /* bridge */ /* synthetic */ Set zao(zaaw r6) {
        ClientSettings r0 = r6.zar;
        if (r0 == null) goto L18;
        HashSet r1 = new HashSet(r0.getRequiredScopes());
        Map r2 = r6.zar.zad();
        Iterator r3 = r2.keySet().iterator();
    L7:
        if (r3.hasNext() == false) goto L12;
        Api r4 = (Api) r3.next();
        if (r6.zaa.zab.containsKey(r4.zab()) == true) goto L7;
        r1.addAll(((com.google.android.gms.common.internal.zab) r2.get(r4)).zaa);
        goto L7
    L12:
        return r1;
    L18:
        return Collections.emptySet();
    }

    static /* bridge */ /* synthetic */ Lock zap(zaaw r0) {
        return r0.zab;
    }

    static /* bridge */ /* synthetic */ void zaq(zaaw r0) {
        r0.zaA();
    }

    static /* bridge */ /* synthetic */ void zar(zaaw r3, com.google.android.gms.signin.internal.zak r4) {
        if (r3.zaG(0) == true) goto L5;
        return;
    L5:
        ConnectionResult r0 = r4.zaa();
        if (r0.isSuccess() == false) goto L14;
        com.google.android.gms.common.internal.zav r5 = (com.google.android.gms.common.internal.zav) Preconditions.checkNotNull(r4.zab());
        ConnectionResult r1 = r5.zaa();
        if (r1.isSuccess() == true) goto L11;
        String r6 = String.valueOf(r1);
        Exception r2 = new Exception();
        Log.wtf("GACConnecting", "Sign-in succeeded with resolve account failure: ".concat(r6), r2);
        r3.zaD(r1);
        return;
    L11:
        r3.zan = true;
        r3.zao = (IAccountAccessor) Preconditions.checkNotNull(r5.zab());
        r3.zap = r5.zac();
        r3.zaq = r5.zad();
        r3.zaF();
        return;
    L14:
        if (r3.zaI(r0) == false) goto L17;
        r3.zaA();
        r3.zaF();
        return;
    L17:
        r3.zaD(r0);
    }

    static /* bridge */ /* synthetic */ void zas(zaaw r0, ConnectionResult r1) {
        r0.zaD(r1);
    }

    static /* bridge */ /* synthetic */ void zat(zaaw r0, ConnectionResult r1, Api r2, boolean r3) {
        r0.zaE(r1, r2, r3);
    }

    static /* bridge */ /* synthetic */ void zau(zaaw r0) {
        r0.zaF();
    }

    static /* bridge */ /* synthetic */ boolean zav(zaaw r0) {
        return r0.zam;
    }

    static /* bridge */ /* synthetic */ boolean zaw(zaaw r0, int r1) {
        return r0.zaG(0);
    }

    static /* bridge */ /* synthetic */ boolean zax(zaaw r0) {
        return r0.zaH();
    }

    static /* bridge */ /* synthetic */ boolean zay(zaaw r0, ConnectionResult r1) {
        return r0.zaI(r1);
    }

    private final void zaz() {
        ArrayList r0 = this.zau;
        int r1 = r0.size();
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L5;
        ((Future) r0.get(r2)).cancel(true);
        r2 = r2 + 1;
        goto L3
    L5:
        this.zau.clear();
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    public final BaseImplementation.ApiMethodImpl zaa(BaseImplementation.ApiMethodImpl r2) {
        this.zaa.zag.zaa.add(r2);
        return r2;
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    public final BaseImplementation.ApiMethodImpl zab(BaseImplementation.ApiMethodImpl r2) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [com.google.android.gms.common.api.Api$Client, com.google.android.gms.signin.zae] */
    @Override // com.google.android.gms.common.api.internal.zabf
    @GuardedBy
    public final void zad() {
        this.zaa.zab.clear();
        this.zam = false;
        zaas r1 = null;
        this.zae = null;
        this.zag = 0;
        this.zal = true;
        this.zan = false;
        this.zap = false;
        HashMap r3 = new HashMap();
        Iterator r4 = this.zas.keySet().iterator();
        boolean r5 = false;
    L4:
        if (r4.hasNext() == false) goto L16;
        Api r6 = (Api) r4.next();
        Api.Client r7 = (Api.Client) Preconditions.checkNotNull((Api.Client) this.zaa.zaa.get(r6.zab()));
        if (r6.zac().getPriority() != 1) goto L8;
        boolean r8 = true;
    L9:
        r5 = r5 | r8;
        boolean r9 = ((Boolean) this.zas.get(r6)).booleanValue();
        if (r7.requiresSignIn() == false) goto L15;
        this.zam = true;
        if (r9 == false) goto L14;
        this.zaj.add(r6.zab());
        goto L15
    L14:
        this.zal = false;
    L15:
        r3.put(r7, new zaal(this, r6, r9));
        goto L4
    L8:
        r8 = false;
        goto L9
    L16:
        if (r5 == false) goto L19;
        this.zam = false;
    L19:
        if (this.zam == false) goto L21;
        Preconditions.checkNotNull(this.zar);
        Preconditions.checkNotNull(this.zat);
        this.zar.zae(Integer.valueOf(System.identityHashCode(this.zaa.zag)));
        zaat r10 = new zaat(this, r1);
        Api.AbstractClientBuilder r11 = this.zat;
        Context r12 = this.zac;
        Looper r13 = this.zaa.zag.getLooper();
        ClientSettings r14 = this.zar;
        this.zak = r11.buildClient(r12, r13, r14, r14.zaa(), r10, r10);
    L21:
        this.zah = this.zaa.zaa.size();
        this.zau.add(zabj.zaa().submit(new zaao(this, r3)));
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    public final void zae() {
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    @GuardedBy
    public final void zag(@Nullable Bundle r2) {
        if (zaG(1) == true) goto L5;
        return;
    L5:
        if (r2 == null) goto L8;
        this.zai.putAll(r2);
    L8:
        if (zaH() == false) goto L11;
        zaC();
        return;
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    @GuardedBy
    public final void zah(ConnectionResult r2, Api r3, boolean r4) {
        if (zaG(1) == true) goto L5;
        return;
    L5:
        zaE(r2, r3, r4);
        if (zaH() == false) goto L9;
        zaC();
        return;
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    @GuardedBy
    public final void zai(int r3) {
        zaD(new ConnectionResult(8, null));
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    @GuardedBy
    public final boolean zaj() {
        zaz();
        zaB(true);
        this.zaa.zak(null);
        return true;
    }
}
