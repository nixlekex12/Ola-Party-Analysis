package com.google.android.gms.internal.p000authapi;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.auth.api.identity.SaveAccountLinkingTokenResult;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zbai extends zbb implements zbaj {
    public zbai() {
        super("com.google.android.gms.auth.api.identity.internal.ISaveAccountLinkingTokenCallback");
    }

    @Override // com.google.android.gms.internal.p000authapi.zbb
    protected final boolean zba(int r1, Parcel r2, Parcel r3, int r4) throws RemoteException {
        if (r1 != 1) goto L6;
        Status r5 = (Status) zbc.zba(r2, Status.CREATOR);
        SaveAccountLinkingTokenResult r6 = (SaveAccountLinkingTokenResult) zbc.zba(r2, SaveAccountLinkingTokenResult.CREATOR);
        zbc.zbb(r2);
        zbb(r5, r6);
        return true;
    L6:
        return false;
    }
}
