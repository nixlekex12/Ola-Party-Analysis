package com.applovin.array.apphub.aidl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public interface IAppHubDirectDownloadServiceCallback extends IInterface {

    public static class Default implements IAppHubDirectDownloadServiceCallback {
        public Default() {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.applovin.array.apphub.aidl.IAppHubDirectDownloadServiceCallback
        public void onAppDetailsDismissed(String r1) throws RemoteException {
        }

        @Override // com.applovin.array.apphub.aidl.IAppHubDirectDownloadServiceCallback
        public void onAppDetailsShown(String r1) throws RemoteException {
        }

        @Override // com.applovin.array.apphub.aidl.IAppHubDirectDownloadServiceCallback
        public void onDownloadStarted(String r1) throws RemoteException {
        }

        @Override // com.applovin.array.apphub.aidl.IAppHubDirectDownloadServiceCallback
        public void onError(String r1, String r2) throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements IAppHubDirectDownloadServiceCallback {

        private static class Proxy implements IAppHubDirectDownloadServiceCallback {
            private IBinder mRemote;

            Proxy(IBinder r1) {
                this.mRemote = r1;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return "com.applovin.array.apphub.aidl.IAppHubDirectDownloadServiceCallback";
            }

            @Override // com.applovin.array.apphub.aidl.IAppHubDirectDownloadServiceCallback
            public void onAppDetailsDismissed(String r5) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                r0.writeInterfaceToken("com.applovin.array.apphub.aidl.IAppHubDirectDownloadServiceCallback");     // Catch: Throwable -> L6
                r0.writeString(r5);     // Catch: Throwable -> L6
                this.mRemote.transact(2, r0, null, 1);     // Catch: Throwable -> L6
                r0.recycle();
                return;
            L6:
                th = move-exception;
                r0.recycle();
                throw th;
            }

            @Override // com.applovin.array.apphub.aidl.IAppHubDirectDownloadServiceCallback
            public void onAppDetailsShown(String r4) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                r0.writeInterfaceToken("com.applovin.array.apphub.aidl.IAppHubDirectDownloadServiceCallback");     // Catch: Throwable -> L6
                r0.writeString(r4);     // Catch: Throwable -> L6
                this.mRemote.transact(1, r0, null, 1);     // Catch: Throwable -> L6
                r0.recycle();
                return;
            L6:
                th = move-exception;
                r0.recycle();
                throw th;
            }

            @Override // com.applovin.array.apphub.aidl.IAppHubDirectDownloadServiceCallback
            public void onDownloadStarted(String r5) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                r0.writeInterfaceToken("com.applovin.array.apphub.aidl.IAppHubDirectDownloadServiceCallback");     // Catch: Throwable -> L6
                r0.writeString(r5);     // Catch: Throwable -> L6
                this.mRemote.transact(3, r0, null, 1);     // Catch: Throwable -> L6
                r0.recycle();
                return;
            L6:
                th = move-exception;
                r0.recycle();
                throw th;
            }

            @Override // com.applovin.array.apphub.aidl.IAppHubDirectDownloadServiceCallback
            public void onError(String r4, String r5) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                r0.writeInterfaceToken("com.applovin.array.apphub.aidl.IAppHubDirectDownloadServiceCallback");     // Catch: Throwable -> L6
                r0.writeString(r4);     // Catch: Throwable -> L6
                r0.writeString(r5);     // Catch: Throwable -> L6
                this.mRemote.transact(4, r0, null, 1);     // Catch: Throwable -> L6
                r0.recycle();
                return;
            L6:
                th = move-exception;
                r0.recycle();
                throw th;
            }
        }

        public Stub() {
            attachInterface(this, "com.applovin.array.apphub.aidl.IAppHubDirectDownloadServiceCallback");
        }

        public static IAppHubDirectDownloadServiceCallback asInterface(IBinder r2) {
            if (r2 != null) goto L5;
            return null;
        L5:
            IInterface r0 = r2.queryLocalInterface("com.applovin.array.apphub.aidl.IAppHubDirectDownloadServiceCallback");
            if (r0 == null) goto L12;
            if ((r0 instanceof IAppHubDirectDownloadServiceCallback) == false) goto L12;
            return (IAppHubDirectDownloadServiceCallback) r0;
        L12:
            return new Proxy(r2);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int r4, Parcel r5, Parcel r6, int r7) throws RemoteException {
            if (r4 < 1) goto L8;
            if (r4 > 16777215) goto L8;
            r5.enforceInterface("com.applovin.array.apphub.aidl.IAppHubDirectDownloadServiceCallback");
        L8:
            if (r4 == 1598968902) goto L23;
            if (r4 != 1) goto L11;
            onAppDetailsShown(r5.readString());
        L22:
            return true;
        L11:
            if (r4 != 2) goto L13;
            onAppDetailsDismissed(r5.readString());
            goto L22
        L13:
            if (r4 != 3) goto L15;
            onDownloadStarted(r5.readString());
            goto L22
        L15:
            if (r4 != 4) goto L17;
            onError(r5.readString(), r5.readString());
            goto L22
        L17:
            return super.onTransact(r4, r5, r6, r7);
        L23:
            r6.writeString("com.applovin.array.apphub.aidl.IAppHubDirectDownloadServiceCallback");
            return true;
        }
    }

    void onAppDetailsDismissed(String r1) throws RemoteException;

    void onAppDetailsShown(String r1) throws RemoteException;

    void onDownloadStarted(String r1) throws RemoteException;

    void onError(String r1, String r2) throws RemoteException;
}
