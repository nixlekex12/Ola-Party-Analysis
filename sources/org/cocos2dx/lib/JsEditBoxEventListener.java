package org.cocos2dx.lib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes11.dex */
public interface JsEditBoxEventListener extends IInterface {

    public static class Default implements JsEditBoxEventListener {
        public Default() {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // org.cocos2dx.lib.JsEditBoxEventListener
        public void hideEditBox(int r1) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.JsEditBoxEventListener
        public void showEditBox(int r1, String r2, int r3, boolean r4, boolean r5, String r6, String r7) throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements JsEditBoxEventListener {

        public static class Proxy implements JsEditBoxEventListener {
            public static JsEditBoxEventListener sDefaultImpl;
            private IBinder mRemote;

            public Proxy(IBinder r1) {
                this.mRemote = r1;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return "org.cocos2dx.lib.JsEditBoxEventListener";
            }

            @Override // org.cocos2dx.lib.JsEditBoxEventListener
            public void hideEditBox(int r6) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.JsEditBoxEventListener");     // Catch: Throwable -> L12
                r0.writeInt(r6);     // Catch: Throwable -> L12
                if (this.mRemote.transact(2, r0, null, 1) == false) goto L6;
            L10:
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().hideEditBox(r6);     // Catch: Throwable -> L12
                r0.recycle();
                return;
            L12:
                th = move-exception;
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.JsEditBoxEventListener
            public void showEditBox(int r13, String r14, int r15, boolean r16, boolean r17, String r18, String r19) throws RemoteException {
                Parcel r1 = Parcel.obtain();
                r1.writeInterfaceToken("org.cocos2dx.lib.JsEditBoxEventListener");     // Catch: Throwable -> L16
                r1.writeInt(r13);     // Catch: Throwable -> L16
                r1.writeString(r14);     // Catch: Throwable -> L16
                r1.writeInt(r15);     // Catch: Throwable -> L16
                r1.writeInt(r16 ? 1 : 0);     // Catch: Throwable -> L16
                r1.writeInt(r17 ? 1 : 0);     // Catch: Throwable -> L16
                r1.writeString(r18);     // Catch: Throwable -> L16
                r1.writeString(r19);     // Catch: Throwable -> L16
            L14:
                th = th;
            L18:
                r1.recycle();
                throw th;
            L6:
                if (this.mRemote.transact(1, r1, null, 1) == false) goto L8;
            L12:
                r1.recycle();
                return;
            L8:
                if (Stub.getDefaultImpl() == null) goto L12;
                Stub.getDefaultImpl().showEditBox(r13, r14, r15, r16, r17, r18, r19);     // Catch: Throwable -> L14
                r1.recycle();
                return;
            L16:
                th = th;
                goto L18
            }
        }

        public Stub() {
            attachInterface(this, "org.cocos2dx.lib.JsEditBoxEventListener");
        }

        public static JsEditBoxEventListener asInterface(IBinder r2) {
            if (r2 != null) goto L5;
            return null;
        L5:
            IInterface r0 = r2.queryLocalInterface("org.cocos2dx.lib.JsEditBoxEventListener");
            if (r0 == null) goto L12;
            if ((r0 instanceof JsEditBoxEventListener) == false) goto L12;
            return (JsEditBoxEventListener) r0;
        L12:
            return new Proxy(r2);
        }

        public static JsEditBoxEventListener getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(JsEditBoxEventListener r1) {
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
        public boolean onTransact(int r10, Parcel r11, Parcel r12, int r13) throws RemoteException {
            if (r10 != 1) goto L5;
            r11.enforceInterface("org.cocos2dx.lib.JsEditBoxEventListener");
            int r2 = r11.readInt();
            String r3 = r11.readString();
            int r4 = r11.readInt();
            if (r11.readInt() == 0) goto L17;
            boolean r5 = true;
        L19:
            if (r11.readInt() == 0) goto L21;
            boolean r6 = true;
        L22:
            showEditBox(r2, r3, r4, r5, r6, r11.readString(), r11.readString());
            return true;
        L21:
            r6 = false;
            goto L22
        L17:
            r5 = false;
            goto L19
        L5:
            if (r10 != 2) goto L7;
            r11.enforceInterface("org.cocos2dx.lib.JsEditBoxEventListener");
            hideEditBox(r11.readInt());
            return true;
        L7:
            if (r10 != 1598968902) goto L9;
            r12.writeString("org.cocos2dx.lib.JsEditBoxEventListener");
            return true;
        L9:
            return super.onTransact(r10, r11, r12, r13);
        }
    }

    void hideEditBox(int r1) throws RemoteException;

    void showEditBox(int r1, String r2, int r3, boolean r4, boolean r5, String r6, String r7) throws RemoteException;
}
