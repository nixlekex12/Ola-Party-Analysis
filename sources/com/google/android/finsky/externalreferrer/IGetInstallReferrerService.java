package com.google.android.finsky.externalreferrer;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.a.a;
import com.google.android.a.b;
import com.google.android.a.c;

/* JADX INFO: loaded from: classes2.dex */
public interface IGetInstallReferrerService extends IInterface {

    public static abstract class Stub extends b implements IGetInstallReferrerService {

        public static class Proxy extends a implements IGetInstallReferrerService {
            Proxy(IBinder r2) {
                super(r2, "com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
            }

            @Override // com.google.android.finsky.externalreferrer.IGetInstallReferrerService
            public final Bundle a(Bundle r2) throws RemoteException {
                Parcel r0 = a();
                c.a(r0, r2);
                Parcel r3 = a(r0);
                Bundle r1 = (Bundle) c.a(r3, Bundle.CREATOR);
                r3.recycle();
                return r1;
            }
        }

        public Stub() {
            super("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
        }

        public static IGetInstallReferrerService a(IBinder r2) {
            if (r2 != null) goto L5;
            return null;
        L5:
            IInterface r0 = r2.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
            if ((r0 instanceof IGetInstallReferrerService) == false) goto L10;
            return (IGetInstallReferrerService) r0;
        L10:
            return new Proxy(r2);
        }
    }

    Bundle a(Bundle r1) throws RemoteException;
}
