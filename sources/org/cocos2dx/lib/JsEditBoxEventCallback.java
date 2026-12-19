package org.cocos2dx.lib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes11.dex */
public interface JsEditBoxEventCallback extends IInterface {

    public static class Default implements JsEditBoxEventCallback {
        public Default() {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // org.cocos2dx.lib.JsEditBoxEventCallback
        public void onKeyboardComplete(int r1, String r2) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.JsEditBoxEventCallback
        public void onKeyboardConfirm(int r1, String r2) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.JsEditBoxEventCallback
        public void onKeyboardInput(int r1, String r2) throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements JsEditBoxEventCallback {

        public static class Proxy implements JsEditBoxEventCallback {
            public static JsEditBoxEventCallback sDefaultImpl;
            private IBinder mRemote;

            public Proxy(IBinder r1) {
                this.mRemote = r1;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return "org.cocos2dx.lib.JsEditBoxEventCallback";
            }

            @Override // org.cocos2dx.lib.JsEditBoxEventCallback
            public void onKeyboardComplete(int r6, String r7) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.JsEditBoxEventCallback");     // Catch: Throwable -> L12
                r0.writeInt(r6);     // Catch: Throwable -> L12
                r0.writeString(r7);     // Catch: Throwable -> L12
                if (this.mRemote.transact(2, r0, null, 1) == false) goto L6;
            L10:
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().onKeyboardComplete(r6, r7);     // Catch: Throwable -> L12
                r0.recycle();
                return;
            L12:
                th = move-exception;
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.JsEditBoxEventCallback
            public void onKeyboardConfirm(int r6, String r7) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.JsEditBoxEventCallback");     // Catch: Throwable -> L12
                r0.writeInt(r6);     // Catch: Throwable -> L12
                r0.writeString(r7);     // Catch: Throwable -> L12
                if (this.mRemote.transact(3, r0, null, 1) == false) goto L6;
            L10:
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().onKeyboardConfirm(r6, r7);     // Catch: Throwable -> L12
                r0.recycle();
                return;
            L12:
                th = move-exception;
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.JsEditBoxEventCallback
            public void onKeyboardInput(int r5, String r6) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.JsEditBoxEventCallback");     // Catch: Throwable -> L12
                r0.writeInt(r5);     // Catch: Throwable -> L12
                r0.writeString(r6);     // Catch: Throwable -> L12
                if (this.mRemote.transact(1, r0, null, 1) == false) goto L6;
            L10:
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().onKeyboardInput(r5, r6);     // Catch: Throwable -> L12
                r0.recycle();
                return;
            L12:
                th = move-exception;
                r0.recycle();
                throw th;
            }
        }

        public Stub() {
            attachInterface(this, "org.cocos2dx.lib.JsEditBoxEventCallback");
        }

        public static JsEditBoxEventCallback asInterface(IBinder r2) {
            if (r2 != null) goto L5;
            return null;
        L5:
            IInterface r0 = r2.queryLocalInterface("org.cocos2dx.lib.JsEditBoxEventCallback");
            if (r0 == null) goto L12;
            if ((r0 instanceof JsEditBoxEventCallback) == false) goto L12;
            return (JsEditBoxEventCallback) r0;
        L12:
            return new Proxy(r2);
        }

        public static JsEditBoxEventCallback getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(JsEditBoxEventCallback r1) {
            if (Proxy.sDefaultImpl != null) goto L10;
            if (r1 == null) goto L7;
            Proxy.sDefaultImpl = r1;
            return true;
        L7:
            return false;
        L10:
            throw new IllegalStateException("setDefaultImpl() called twice");
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int r4, Parcel r5, Parcel r6, int r7) throws RemoteException {
            if (r4 != 1) goto L5;
            r5.enforceInterface("org.cocos2dx.lib.JsEditBoxEventCallback");
            onKeyboardInput(r5.readInt(), r5.readString());
            return true;
        L5:
            if (r4 != 2) goto L7;
            r5.enforceInterface("org.cocos2dx.lib.JsEditBoxEventCallback");
            onKeyboardComplete(r5.readInt(), r5.readString());
            return true;
        L7:
            if (r4 != 3) goto L9;
            r5.enforceInterface("org.cocos2dx.lib.JsEditBoxEventCallback");
            onKeyboardConfirm(r5.readInt(), r5.readString());
            return true;
        L9:
            if (r4 != 1598968902) goto L11;
            r6.writeString("org.cocos2dx.lib.JsEditBoxEventCallback");
            return true;
        L11:
            return super.onTransact(r4, r5, r6, r7);
        }
    }

    void onKeyboardComplete(int r1, String r2) throws RemoteException;

    void onKeyboardConfirm(int r1, String r2) throws RemoteException;

    void onKeyboardInput(int r1, String r2) throws RemoteException;
}
