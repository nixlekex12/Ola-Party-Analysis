package com.google.android.gms.common.internal;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.view.View;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamic.RemoteCreator;

/* JADX INFO: loaded from: classes2.dex */
public final class zaz extends RemoteCreator {
    private static final zaz zaa = null;

    static {
        zaa = new zaz();
    }

    private zaz() {
        super("com.google.android.gms.common.ui.SignInButtonCreatorImpl");
    }

    public static View zaa(Context r4, int r5, int r6) throws RemoteCreator.RemoteCreatorException {
        zaz r0 = zaa;
        zax r1 = new zax(1, r5, r6, null);     // Catch: Exception -> L5
        return (View) ObjectWrapper.unwrap(((zam) r0.getRemoteCreatorInstance(r4)).zae(ObjectWrapper.wrap(r4), r1));
    L5:
        e = move-exception;
        throw new RemoteCreator.RemoteCreatorException("Could not get button with size " + r5 + " and color " + r6, e);
    }

    @Override // com.google.android.gms.dynamic.RemoteCreator
    public final /* synthetic */ Object getRemoteCreator(IBinder r3) {
        if (r3 != null) goto L4;
        return null;
    L4:
        IInterface r0 = r3.queryLocalInterface("com.google.android.gms.common.internal.ISignInButtonCreator");
        if ((r0 instanceof zam) == false) goto L8;
        return (zam) r0;
    L8:
        return new zam(r3);
    }
}
