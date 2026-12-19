package com.google.android.gms.signin.internal;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.internal.Storage;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.GmsClient;
import com.google.android.gms.common.internal.IAccountAccessor;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.zat;
import com.huawei.hms.api.HuaweiApiClientImpl;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
public class SignInClientImpl extends GmsClient<zaf> implements com.google.android.gms.signin.zae {
    public static final /* synthetic */ int zaa = 0;
    private final boolean zab;
    private final ClientSettings zac;
    private final Bundle zad;

    @Nullable
    private final Integer zae;

    public SignInClientImpl(@NonNull Context r8, @NonNull Looper r9, boolean r10, @NonNull ClientSettings r11, @NonNull Bundle r12, @NonNull GoogleApiClient.ConnectionCallbacks r13, @NonNull GoogleApiClient.OnConnectionFailedListener r14) {
        super(r8, r9, 44, r11, r13, r14);
        this.zab = true;
        this.zac = r11;
        this.zad = r12;
        this.zae = r11.zab();
    }

    @NonNull
    @KeepForSdk
    public static Bundle createBundleFromClientSettings(@NonNull ClientSettings r4) {
        r4.zaa();
        Integer r0 = r4.zab();
        Bundle r1 = new Bundle();
        r1.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", r4.getAccount());
        if (r0 == null) goto L5;
        r1.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", r0.intValue());
    L5:
        r1.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
        r1.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
        r1.putString("com.google.android.gms.signin.internal.serverClientId", null);
        r1.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
        r1.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
        r1.putString("com.google.android.gms.signin.internal.hostedDomain", null);
        r1.putString("com.google.android.gms.signin.internal.logSessionId", null);
        r1.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
        return r1;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    @NonNull
    protected final /* synthetic */ IInterface createServiceInterface(@NonNull IBinder r3) {
        if (r3 != null) goto L4;
        return null;
    L4:
        IInterface r0 = r3.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        if ((r0 instanceof zaf) == false) goto L8;
        return (zaf) r0;
    L8:
        return new zaf(r3);
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    @NonNull
    protected final Bundle getGetServiceRequestExtraArgs() {
        String r0 = this.zac.getRealClientPackageName();
        if (getContext().getPackageName().equals(r0) == true) goto L6;
        this.zad.putString("com.google.android.gms.signin.internal.realClientPackageName", this.zac.getRealClientPackageName());
    L6:
        return this.zad;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient, com.google.android.gms.common.api.Api.Client
    public final int getMinApkVersion() {
        return 12451000;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    @NonNull
    protected final String getServiceDescriptor() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    @NonNull
    protected final String getStartServiceAction() {
        return "com.google.android.gms.signin.service.START";
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient, com.google.android.gms.common.api.Api.Client
    public final boolean requiresSignIn() {
        return this.zab;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.signin.zae
    public final void zaa() {
        ((zaf) getService()).zae(((Integer) Preconditions.checkNotNull(this.zae)).intValue());     // Catch: RemoteException -> L4
        return;
    L4:
        Log.w("SignInClientImpl", "Remote service probably died when clearAccountFromSessionStore is called");
    }

    @Override // com.google.android.gms.signin.zae
    public final void zab() {
        connect(new BaseGmsClient.LegacyClientCallbackAdapter(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.signin.zae
    public final void zac(@NonNull IAccountAccessor r3, boolean r4) {
        ((zaf) getService()).zaf(r3, ((Integer) Preconditions.checkNotNull(this.zae)).intValue(), r4);     // Catch: RemoteException -> L4
        return;
    L4:
        Log.w("SignInClientImpl", "Remote service probably died when saveDefaultAccount is called");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.signin.zae
    public final void zad(zae r8) {
        Preconditions.checkNotNull(r8, "Expecting a valid ISignInCallbacks");
        Account r2 = this.zac.getAccountOrDefault();     // Catch: RemoteException -> L9
        if (HuaweiApiClientImpl.DEFAULT_ACCOUNT.equals(r2.name) == false) goto L6;
        GoogleSignInAccount r3 = Storage.getInstance(getContext()).getSavedDefaultGoogleSignInAccount();     // Catch: RemoteException -> L9
    L7:
        ((zaf) getService()).zag(new zai(1, new zat(r2, ((Integer) Preconditions.checkNotNull(this.zae)).intValue(), r3)), r8);     // Catch: RemoteException -> L9
        return;
    L6:
        r3 = null;
    L9:
        e = move-exception;
        Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
        r8.zab(new zak(1, new ConnectionResult(8, null), null));     // Catch: RemoteException -> L13
        return;
    L13:
        Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e);
    }
}
