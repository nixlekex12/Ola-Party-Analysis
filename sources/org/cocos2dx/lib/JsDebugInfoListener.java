package org.cocos2dx.lib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes11.dex */
public interface JsDebugInfoListener extends IInterface {

    public static class Default implements JsDebugInfoListener {
        public Default() {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // org.cocos2dx.lib.JsDebugInfoListener
        public void onDisableBatchGLCommandsToNative() throws RemoteException {
        }

        @Override // org.cocos2dx.lib.JsDebugInfoListener
        public void onFPSUpdated(float r1) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.JsDebugInfoListener
        public void onGameInfoUpdated(int r1, String r2) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.JsDebugInfoListener
        public void onJSBInvocationCountUpdated(int r1) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.JsDebugInfoListener
        public void onOpenDebugView() throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements JsDebugInfoListener {

        public static class Proxy implements JsDebugInfoListener {
            public static JsDebugInfoListener sDefaultImpl;
            private IBinder mRemote;

            public Proxy(IBinder r1) {
                this.mRemote = r1;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return "org.cocos2dx.lib.JsDebugInfoListener";
            }

            @Override // org.cocos2dx.lib.JsDebugInfoListener
            public void onDisableBatchGLCommandsToNative() throws RemoteException {
                Parcel r0 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.JsDebugInfoListener");     // Catch: Throwable -> L12
                if (this.mRemote.transact(4, r0, null, 1) == false) goto L6;
            L10:
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().onDisableBatchGLCommandsToNative();     // Catch: Throwable -> L12
                r0.recycle();
                return;
            L12:
                th = move-exception;
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.JsDebugInfoListener
            public void onFPSUpdated(float r5) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.JsDebugInfoListener");     // Catch: Throwable -> L12
                r0.writeFloat(r5);     // Catch: Throwable -> L12
                if (this.mRemote.transact(1, r0, null, 1) == false) goto L6;
            L10:
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().onFPSUpdated(r5);     // Catch: Throwable -> L12
                r0.recycle();
                return;
            L12:
                th = move-exception;
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.JsDebugInfoListener
            public void onGameInfoUpdated(int r6, String r7) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.JsDebugInfoListener");     // Catch: Throwable -> L12
                r0.writeInt(r6);     // Catch: Throwable -> L12
                r0.writeString(r7);     // Catch: Throwable -> L12
                if (this.mRemote.transact(5, r0, null, 1) == false) goto L6;
            L10:
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().onGameInfoUpdated(r6, r7);     // Catch: Throwable -> L12
                r0.recycle();
                return;
            L12:
                th = move-exception;
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.JsDebugInfoListener
            public void onJSBInvocationCountUpdated(int r6) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.JsDebugInfoListener");     // Catch: Throwable -> L12
                r0.writeInt(r6);     // Catch: Throwable -> L12
                if (this.mRemote.transact(2, r0, null, 1) == false) goto L6;
            L10:
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().onJSBInvocationCountUpdated(r6);     // Catch: Throwable -> L12
                r0.recycle();
                return;
            L12:
                th = move-exception;
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.JsDebugInfoListener
            public void onOpenDebugView() throws RemoteException {
                Parcel r0 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.JsDebugInfoListener");     // Catch: Throwable -> L12
                if (this.mRemote.transact(3, r0, null, 1) == false) goto L6;
            L10:
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().onOpenDebugView();     // Catch: Throwable -> L12
                r0.recycle();
                return;
            L12:
                th = move-exception;
                r0.recycle();
                throw th;
            }
        }

        public Stub() {
            attachInterface(this, "org.cocos2dx.lib.JsDebugInfoListener");
        }

        public static JsDebugInfoListener asInterface(IBinder r2) {
            if (r2 != null) goto L5;
            return null;
        L5:
            IInterface r0 = r2.queryLocalInterface("org.cocos2dx.lib.JsDebugInfoListener");
            if (r0 == null) goto L12;
            if ((r0 instanceof JsDebugInfoListener) == false) goto L12;
            return (JsDebugInfoListener) r0;
        L12:
            return new Proxy(r2);
        }

        public static JsDebugInfoListener getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(JsDebugInfoListener r1) {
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
            if (r4 == 1598968902) goto L25;
            if (r4 != 1) goto L6;
            r5.enforceInterface("org.cocos2dx.lib.JsDebugInfoListener");
            onFPSUpdated(r5.readFloat());
            return true;
        L6:
            if (r4 != 2) goto L8;
            r5.enforceInterface("org.cocos2dx.lib.JsDebugInfoListener");
            onJSBInvocationCountUpdated(r5.readInt());
            return true;
        L8:
            if (r4 != 3) goto L10;
            r5.enforceInterface("org.cocos2dx.lib.JsDebugInfoListener");
            onOpenDebugView();
            return true;
        L10:
            if (r4 != 4) goto L12;
            r5.enforceInterface("org.cocos2dx.lib.JsDebugInfoListener");
            onDisableBatchGLCommandsToNative();
            return true;
        L12:
            if (r4 != 5) goto L14;
            r5.enforceInterface("org.cocos2dx.lib.JsDebugInfoListener");
            onGameInfoUpdated(r5.readInt(), r5.readString());
            return true;
        L14:
            return super.onTransact(r4, r5, r6, r7);
        L25:
            r6.writeString("org.cocos2dx.lib.JsDebugInfoListener");
            return true;
        }
    }

    void onDisableBatchGLCommandsToNative() throws RemoteException;

    void onFPSUpdated(float r1) throws RemoteException;

    void onGameInfoUpdated(int r1, String r2) throws RemoteException;

    void onJSBInvocationCountUpdated(int r1) throws RemoteException;

    void onOpenDebugView() throws RemoteException;
}
