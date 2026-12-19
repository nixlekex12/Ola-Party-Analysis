package com.applovin.array.apphub.aidl;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public interface IAppHubService extends IInterface {

    public static class Default implements IAppHubService {
        public Default() {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.applovin.array.apphub.aidl.IAppHubService
        public void directInstall(String r1, Bundle r2, IAppHubDirectDownloadServiceCallback r3) throws RemoteException {
        }

        @Override // com.applovin.array.apphub.aidl.IAppHubService
        public void dismissDirectDownloadAppDetails(String r1) throws RemoteException {
        }

        @Override // com.applovin.array.apphub.aidl.IAppHubService
        public long getAppHubVersionCode() throws RemoteException {
            return 0;
        }

        @Override // com.applovin.array.apphub.aidl.IAppHubService
        public Bundle getEnabledFeatures() throws RemoteException {
            return null;
        }

        @Override // com.applovin.array.apphub.aidl.IAppHubService
        public String getRandomUserToken() throws RemoteException {
            return null;
        }

        @Override // com.applovin.array.apphub.aidl.IAppHubService
        public void showDirectDownloadAppDetails(String r1, IAppHubDirectDownloadServiceCallback r2) throws RemoteException {
        }

        @Override // com.applovin.array.apphub.aidl.IAppHubService
        public void showDirectDownloadAppDetailsWithExtra(String r1, Bundle r2, IAppHubDirectDownloadServiceCallback r3) throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements IAppHubService {

        private static class Proxy implements IAppHubService {
            private IBinder mRemote;

            Proxy(IBinder r1) {
                this.mRemote = r1;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.applovin.array.apphub.aidl.IAppHubService
            public void directInstall(String r3, Bundle r4, IAppHubDirectDownloadServiceCallback r5) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                r0.writeInterfaceToken("com.applovin.array.apphub.aidl.IAppHubService");     // Catch: Throwable -> L6
                r0.writeString(r3);     // Catch: Throwable -> L6
                _Parcel.access$000(r0, r4, 0);     // Catch: Throwable -> L6
                r0.writeStrongInterface(r5);     // Catch: Throwable -> L6
                this.mRemote.transact(7, r0, null, 1);     // Catch: Throwable -> L6
                r0.recycle();
                return;
            L6:
                th = move-exception;
                r0.recycle();
                throw th;
            }

            @Override // com.applovin.array.apphub.aidl.IAppHubService
            public void dismissDirectDownloadAppDetails(String r5) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("com.applovin.array.apphub.aidl.IAppHubService");     // Catch: Throwable -> L6
                r0.writeString(r5);     // Catch: Throwable -> L6
                this.mRemote.transact(5, r0, r1, 0);     // Catch: Throwable -> L6
                r1.readException();     // Catch: Throwable -> L6
                r1.recycle();
                r0.recycle();
                return;
            L6:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // com.applovin.array.apphub.aidl.IAppHubService
            public long getAppHubVersionCode() throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("com.applovin.array.apphub.aidl.IAppHubService");     // Catch: Throwable -> L6
                this.mRemote.transact(2, r0, r1, 0);     // Catch: Throwable -> L6
                r1.readException();     // Catch: Throwable -> L6
                long r2 = r1.readLong();     // Catch: Throwable -> L6
                r1.recycle();
                r0.recycle();
                return r2;
            L6:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // com.applovin.array.apphub.aidl.IAppHubService
            public Bundle getEnabledFeatures() throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("com.applovin.array.apphub.aidl.IAppHubService");     // Catch: Throwable -> L6
                this.mRemote.transact(3, r0, r1, 0);     // Catch: Throwable -> L6
                r1.readException();     // Catch: Throwable -> L6
                Bundle r2 = (Bundle) _Parcel.access$100(r1, Bundle.CREATOR);     // Catch: Throwable -> L6
                r1.recycle();
                r0.recycle();
                return r2;
            L6:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            public String getInterfaceDescriptor() {
                return "com.applovin.array.apphub.aidl.IAppHubService";
            }

            @Override // com.applovin.array.apphub.aidl.IAppHubService
            public String getRandomUserToken() throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("com.applovin.array.apphub.aidl.IAppHubService");     // Catch: Throwable -> L6
                this.mRemote.transact(1, r0, r1, 0);     // Catch: Throwable -> L6
                r1.readException();     // Catch: Throwable -> L6
                String r2 = r1.readString();     // Catch: Throwable -> L6
                r1.recycle();
                r0.recycle();
                return r2;
            L6:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // com.applovin.array.apphub.aidl.IAppHubService
            public void showDirectDownloadAppDetails(String r4, IAppHubDirectDownloadServiceCallback r5) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                r0.writeInterfaceToken("com.applovin.array.apphub.aidl.IAppHubService");     // Catch: Throwable -> L6
                r0.writeString(r4);     // Catch: Throwable -> L6
                r0.writeStrongInterface(r5);     // Catch: Throwable -> L6
                this.mRemote.transact(4, r0, null, 1);     // Catch: Throwable -> L6
                r0.recycle();
                return;
            L6:
                th = move-exception;
                r0.recycle();
                throw th;
            }

            @Override // com.applovin.array.apphub.aidl.IAppHubService
            public void showDirectDownloadAppDetailsWithExtra(String r3, Bundle r4, IAppHubDirectDownloadServiceCallback r5) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                r0.writeInterfaceToken("com.applovin.array.apphub.aidl.IAppHubService");     // Catch: Throwable -> L6
                r0.writeString(r3);     // Catch: Throwable -> L6
                _Parcel.access$000(r0, r4, 0);     // Catch: Throwable -> L6
                r0.writeStrongInterface(r5);     // Catch: Throwable -> L6
                this.mRemote.transact(6, r0, null, 1);     // Catch: Throwable -> L6
                r0.recycle();
                return;
            L6:
                th = move-exception;
                r0.recycle();
                throw th;
            }
        }

        public Stub() {
            attachInterface(this, "com.applovin.array.apphub.aidl.IAppHubService");
        }

        public static IAppHubService asInterface(IBinder r2) {
            if (r2 != null) goto L5;
            return null;
        L5:
            IInterface r0 = r2.queryLocalInterface("com.applovin.array.apphub.aidl.IAppHubService");
            if (r0 == null) goto L12;
            if ((r0 instanceof IAppHubService) == false) goto L12;
            return (IAppHubService) r0;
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
            r5.enforceInterface("com.applovin.array.apphub.aidl.IAppHubService");
        L8:
            if (r4 == 1598968902) goto L20;
            switch(r4) {
                case 1: goto L18;
                case 2: goto L17;
                case 3: goto L16;
                case 4: goto L15;
                case 5: goto L14;
                case 6: goto L13;
                case 7: goto L12;
                default: goto L11;
            };
        L12:
            directInstall(r5.readString(), (Bundle) _Parcel.access$100(r5, Bundle.CREATOR), IAppHubDirectDownloadServiceCallback.Stub.asInterface(r5.readStrongBinder()));
        L19:
            return true;
        L13:
            showDirectDownloadAppDetailsWithExtra(r5.readString(), (Bundle) _Parcel.access$100(r5, Bundle.CREATOR), IAppHubDirectDownloadServiceCallback.Stub.asInterface(r5.readStrongBinder()));
            goto L19
        L14:
            dismissDirectDownloadAppDetails(r5.readString());
            r6.writeNoException();
            goto L19
        L15:
            showDirectDownloadAppDetails(r5.readString(), IAppHubDirectDownloadServiceCallback.Stub.asInterface(r5.readStrongBinder()));
            goto L19
        L16:
            Bundle r8 = getEnabledFeatures();
            r6.writeNoException();
            _Parcel.access$000(r6, r8, 1);
            goto L19
        L17:
            long r9 = getAppHubVersionCode();
            r6.writeNoException();
            r6.writeLong(r9);
            goto L19
        L18:
            String r10 = getRandomUserToken();
            r6.writeNoException();
            r6.writeString(r10);
            goto L19
        L11:
            return super.onTransact(r4, r5, r6, r7);
        L20:
            r6.writeString("com.applovin.array.apphub.aidl.IAppHubService");
            return true;
        }
    }

    public static class _Parcel {
        public _Parcel() {
        }

        static /* synthetic */ void access$000(Parcel r0, Parcelable r1, int r2) {
            writeTypedObject(r0, r1, r2);
        }

        static /* synthetic */ Object access$100(Parcel r0, Parcelable.Creator r1) {
            return readTypedObject(r0, r1);
        }

        private static <T> T readTypedObject(Parcel r1, Parcelable.Creator<T> r2) {
            if (r1.readInt() != 0) goto L5;
            return null;
        L5:
            return r2.createFromParcel(r1);
        }

        private static <T extends Parcelable> void writeTypedObject(Parcel r1, T r2, int r3) {
            if (r2 == null) goto L4;
            r1.writeInt(1);
            r2.writeToParcel(r1, r3);
            return;
        L4:
            r1.writeInt(0);
        }
    }

    void directInstall(String r1, Bundle r2, IAppHubDirectDownloadServiceCallback r3) throws RemoteException;

    void dismissDirectDownloadAppDetails(String r1) throws RemoteException;

    long getAppHubVersionCode() throws RemoteException;

    Bundle getEnabledFeatures() throws RemoteException;

    String getRandomUserToken() throws RemoteException;

    void showDirectDownloadAppDetails(String r1, IAppHubDirectDownloadServiceCallback r2) throws RemoteException;

    void showDirectDownloadAppDetailsWithExtra(String r1, Bundle r2, IAppHubDirectDownloadServiceCallback r3) throws RemoteException;
}
