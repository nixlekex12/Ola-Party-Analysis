package com.google.android.gms.auth.api.signin.internal;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import androidx.annotation.Nullable;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.GmsClient;
import com.google.android.gms.internal.p000authapi.zbbj;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class zbe extends GmsClient {
    private final GoogleSignInOptions zba;

    public zbe(Context r8, Looper r9, ClientSettings r10, @Nullable GoogleSignInOptions r11, GoogleApiClient.ConnectionCallbacks r12, GoogleApiClient.OnConnectionFailedListener r13) {
        super(r8, r9, 91, r10, r12, r13);
        if (r11 == null) goto L5;
        GoogleSignInOptions.Builder r14 = new GoogleSignInOptions.Builder(r11);
    L6:
        r14.setLogSessionId(zbbj.zba());
        if (r10.getAllRequestedScopes().isEmpty() == true) goto L12;
        Iterator<Scope> r15 = r10.getAllRequestedScopes().iterator();
    L10:
        if (r15.hasNext() == false) goto L12;
        r14.requestScopes(r15.next(), new Scope[0]);
    L12:
        this.zba = r14.build();
        return;
    L5:
        r14 = new GoogleSignInOptions.Builder();
        goto L6
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    protected final /* synthetic */ IInterface createServiceInterface(IBinder r3) {
        if (r3 != null) goto L4;
        return null;
    L4:
        IInterface r0 = r3.queryLocalInterface("com.google.android.gms.auth.api.signin.internal.ISignInService");
        if ((r0 instanceof zbs) == false) goto L8;
        return (zbs) r0;
    L8:
        return new zbs(r3);
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient, com.google.android.gms.common.api.Api.Client
    public final int getMinApkVersion() {
        return 12451000;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    protected final String getServiceDescriptor() {
        return "com.google.android.gms.auth.api.signin.internal.ISignInService";
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient, com.google.android.gms.common.api.Api.Client
    public final Intent getSignInIntent() {
        return zbm.zbc(getContext(), this.zba);
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    protected final String getStartServiceAction() {
        return "com.google.android.gms.auth.api.signin.service.START";
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient, com.google.android.gms.common.api.Api.Client
    public final boolean providesSignIn() {
        return true;
    }

    public final GoogleSignInOptions zba() {
        return this.zba;
    }
}
