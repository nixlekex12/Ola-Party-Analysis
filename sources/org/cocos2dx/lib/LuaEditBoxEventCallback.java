package org.cocos2dx.lib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes11.dex */
public interface LuaEditBoxEventCallback extends IInterface {

    public static class Default implements LuaEditBoxEventCallback {
        public Default() {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // org.cocos2dx.lib.LuaEditBoxEventCallback
        public void editBoxEditingChanged(int r1, String r2, int r3) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.LuaEditBoxEventCallback
        public void editBoxEditingDidBegin(int r1) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.LuaEditBoxEventCallback
        public void editBoxEditingDidEnd(int r1, String r2, int r3) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.LuaEditBoxEventCallback
        public void keyboardAdjustPan(int r1) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.LuaEditBoxEventCallback
        public void keyboardHeightChanged(int r1, int r2) throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements LuaEditBoxEventCallback {

        public static class Proxy implements LuaEditBoxEventCallback {
            public static LuaEditBoxEventCallback sDefaultImpl;
            private IBinder mRemote;

            public Proxy(IBinder r1) {
                this.mRemote = r1;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // org.cocos2dx.lib.LuaEditBoxEventCallback
            public void editBoxEditingChanged(int r6, String r7, int r8) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.LuaEditBoxEventCallback");     // Catch: Throwable -> L12
                r0.writeInt(r6);     // Catch: Throwable -> L12
                r0.writeString(r7);     // Catch: Throwable -> L12
                r0.writeInt(r8);     // Catch: Throwable -> L12
                if (this.mRemote.transact(2, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().editBoxEditingChanged(r6, r7, r8);     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.LuaEditBoxEventCallback
            public void editBoxEditingDidBegin(int r6) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.LuaEditBoxEventCallback");     // Catch: Throwable -> L12
                r0.writeInt(r6);     // Catch: Throwable -> L12
                if (this.mRemote.transact(1, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().editBoxEditingDidBegin(r6);     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.LuaEditBoxEventCallback
            public void editBoxEditingDidEnd(int r6, String r7, int r8) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.LuaEditBoxEventCallback");     // Catch: Throwable -> L12
                r0.writeInt(r6);     // Catch: Throwable -> L12
                r0.writeString(r7);     // Catch: Throwable -> L12
                r0.writeInt(r8);     // Catch: Throwable -> L12
                if (this.mRemote.transact(3, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().editBoxEditingDidEnd(r6, r7, r8);     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            public String getInterfaceDescriptor() {
                return "org.cocos2dx.lib.LuaEditBoxEventCallback";
            }

            @Override // org.cocos2dx.lib.LuaEditBoxEventCallback
            public void keyboardAdjustPan(int r6) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.LuaEditBoxEventCallback");     // Catch: Throwable -> L12
                r0.writeInt(r6);     // Catch: Throwable -> L12
                if (this.mRemote.transact(5, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().keyboardAdjustPan(r6);     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.LuaEditBoxEventCallback
            public void keyboardHeightChanged(int r6, int r7) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.LuaEditBoxEventCallback");     // Catch: Throwable -> L12
                r0.writeInt(r6);     // Catch: Throwable -> L12
                r0.writeInt(r7);     // Catch: Throwable -> L12
                if (this.mRemote.transact(4, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().keyboardHeightChanged(r6, r7);     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }
        }

        public Stub() {
            attachInterface(this, "org.cocos2dx.lib.LuaEditBoxEventCallback");
        }

        public static LuaEditBoxEventCallback asInterface(IBinder r2) {
            if (r2 != null) goto L5;
            return null;
        L5:
            IInterface r0 = r2.queryLocalInterface("org.cocos2dx.lib.LuaEditBoxEventCallback");
            if (r0 == null) goto L12;
            if ((r0 instanceof LuaEditBoxEventCallback) == false) goto L12;
            return (LuaEditBoxEventCallback) r0;
        L12:
            return new Proxy(r2);
        }

        public static LuaEditBoxEventCallback getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(LuaEditBoxEventCallback r1) {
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
            if (r4 == 1598968902) goto L22;
            if (r4 != 1) goto L6;
            r5.enforceInterface("org.cocos2dx.lib.LuaEditBoxEventCallback");
            editBoxEditingDidBegin(r5.readInt());
        L16:
            r6.writeNoException();
            return true;
        L6:
            if (r4 != 2) goto L8;
            r5.enforceInterface("org.cocos2dx.lib.LuaEditBoxEventCallback");
            editBoxEditingChanged(r5.readInt(), r5.readString(), r5.readInt());
            goto L16
        L8:
            if (r4 != 3) goto L10;
            r5.enforceInterface("org.cocos2dx.lib.LuaEditBoxEventCallback");
            editBoxEditingDidEnd(r5.readInt(), r5.readString(), r5.readInt());
            goto L16
        L10:
            if (r4 != 4) goto L12;
            r5.enforceInterface("org.cocos2dx.lib.LuaEditBoxEventCallback");
            keyboardHeightChanged(r5.readInt(), r5.readInt());
            goto L16
        L12:
            if (r4 != 5) goto L14;
            r5.enforceInterface("org.cocos2dx.lib.LuaEditBoxEventCallback");
            keyboardAdjustPan(r5.readInt());
            goto L16
        L14:
            return super.onTransact(r4, r5, r6, r7);
        L22:
            r6.writeString("org.cocos2dx.lib.LuaEditBoxEventCallback");
            return true;
        }
    }

    void editBoxEditingChanged(int r1, String r2, int r3) throws RemoteException;

    void editBoxEditingDidBegin(int r1) throws RemoteException;

    void editBoxEditingDidEnd(int r1, String r2, int r3) throws RemoteException;

    void keyboardAdjustPan(int r1) throws RemoteException;

    void keyboardHeightChanged(int r1, int r2) throws RemoteException;
}
