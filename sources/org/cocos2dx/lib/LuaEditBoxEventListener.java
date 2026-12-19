package org.cocos2dx.lib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes11.dex */
public interface LuaEditBoxEventListener extends IInterface {

    public static class Default implements LuaEditBoxEventListener {
        public Default() {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // org.cocos2dx.lib.LuaEditBoxEventListener
        public void closeIMEKeyboard() throws RemoteException {
        }

        @Override // org.cocos2dx.lib.LuaEditBoxEventListener
        public void closeKeyboard(boolean r1) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.LuaEditBoxEventListener
        public void closeKeyboardWithAction(boolean r1, int r2) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.LuaEditBoxEventListener
        public void openIMEKeyboard() throws RemoteException {
        }

        @Override // org.cocos2dx.lib.LuaEditBoxEventListener
        public void openKeyBoard(int r1, int r2, int r3, int r4, int r5, float r6, int r7, int r8, int r9, int r10, String r11, int r12) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.LuaEditBoxEventListener
        public void setEditBoxViewRect(int r1, int r2, int r3, int r4) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.LuaEditBoxEventListener
        public void setFont(int r1, String r2, float r3) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.LuaEditBoxEventListener
        public void setFontColor(int r1, int r2, int r3, int r4, int r5) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.LuaEditBoxEventListener
        public void setInputFlag(int r1) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.LuaEditBoxEventListener
        public void setInputMode(int r1, int r2) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.LuaEditBoxEventListener
        public void setMaxLength(int r1) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.LuaEditBoxEventListener
        public void setMaxLines(int r1) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.LuaEditBoxEventListener
        public void setPlaceHolderText(int r1, String r2) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.LuaEditBoxEventListener
        public void setPlaceHolderTextColor(int r1, int r2, int r3, int r4, int r5) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.LuaEditBoxEventListener
        public void setReturnType(int r1, int r2) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.LuaEditBoxEventListener
        public void setText(String r1) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.LuaEditBoxEventListener
        public void setTextHorizontalAlignment(int r1, int r2) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.LuaEditBoxEventListener
        public void setVisible(boolean r1) throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements LuaEditBoxEventListener {

        public static class Proxy implements LuaEditBoxEventListener {
            public static LuaEditBoxEventListener sDefaultImpl;
            private IBinder mRemote;

            public Proxy(IBinder r1) {
                this.mRemote = r1;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // org.cocos2dx.lib.LuaEditBoxEventListener
            public void closeIMEKeyboard() throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.LuaEditBoxEventListener");     // Catch: Throwable -> L12
                if (this.mRemote.transact(18, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().closeIMEKeyboard();     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.LuaEditBoxEventListener
            public void closeKeyboard(boolean r6) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.LuaEditBoxEventListener");     // Catch: Throwable -> L12
                r0.writeInt(r6 ? 1 : 0);     // Catch: Throwable -> L12
                if (this.mRemote.transact(3, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().closeKeyboard(r6);     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.LuaEditBoxEventListener
            public void closeKeyboardWithAction(boolean r6, int r7) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.LuaEditBoxEventListener");     // Catch: Throwable -> L12
                r0.writeInt(r6 ? 1 : 0);     // Catch: Throwable -> L12
                r0.writeInt(r7);     // Catch: Throwable -> L12
                if (this.mRemote.transact(2, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().closeKeyboardWithAction(r6, r7);     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            public String getInterfaceDescriptor() {
                return "org.cocos2dx.lib.LuaEditBoxEventListener";
            }

            @Override // org.cocos2dx.lib.LuaEditBoxEventListener
            public void openIMEKeyboard() throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.LuaEditBoxEventListener");     // Catch: Throwable -> L12
                if (this.mRemote.transact(17, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().openIMEKeyboard();     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.LuaEditBoxEventListener
            public void openKeyBoard(int r17, int r18, int r19, int r20, int r21, float r22, int r23, int r24, int r25, int r26, String r27, int r28) throws RemoteException {
                Parcel r1 = Parcel.obtain();
                Parcel r2 = Parcel.obtain();
                r1.writeInterfaceToken("org.cocos2dx.lib.LuaEditBoxEventListener");     // Catch: Throwable -> L12
                r1.writeInt(r17);     // Catch: Throwable -> L12
                r1.writeInt(r18);     // Catch: Throwable -> L12
                r1.writeInt(r19);     // Catch: Throwable -> L12
                r1.writeInt(r20);     // Catch: Throwable -> L12
                r1.writeInt(r21);     // Catch: Throwable -> L12
                r1.writeFloat(r22);     // Catch: Throwable -> L12
                r1.writeInt(r23);     // Catch: Throwable -> L12
                r1.writeInt(r24);     // Catch: Throwable -> L12
                r1.writeInt(r25);     // Catch: Throwable -> L12
                r1.writeInt(r26);     // Catch: Throwable -> L12
                r1.writeString(r27);     // Catch: Throwable -> L12
                r1.writeInt(r28);     // Catch: Throwable -> L12
                if (this.mRemote.transact(1, r1, r2, 0) == false) goto L6;
            L10:
                r2.readException();     // Catch: Throwable -> L12
            L8:
                r2.recycle();
                r1.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().openKeyBoard(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28);     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r2.recycle();
                r1.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.LuaEditBoxEventListener
            public void setEditBoxViewRect(int r6, int r7, int r8, int r9) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.LuaEditBoxEventListener");     // Catch: Throwable -> L12
                r0.writeInt(r6);     // Catch: Throwable -> L12
                r0.writeInt(r7);     // Catch: Throwable -> L12
                r0.writeInt(r8);     // Catch: Throwable -> L12
                r0.writeInt(r9);     // Catch: Throwable -> L12
                if (this.mRemote.transact(16, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().setEditBoxViewRect(r6, r7, r8, r9);     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.LuaEditBoxEventListener
            public void setFont(int r6, String r7, float r8) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.LuaEditBoxEventListener");     // Catch: Throwable -> L12
                r0.writeInt(r6);     // Catch: Throwable -> L12
                r0.writeString(r7);     // Catch: Throwable -> L12
                r0.writeFloat(r8);     // Catch: Throwable -> L12
                if (this.mRemote.transact(4, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().setFont(r6, r7, r8);     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.LuaEditBoxEventListener
            public void setFontColor(int r10, int r11, int r12, int r13, int r14) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.LuaEditBoxEventListener");     // Catch: Throwable -> L12
                r0.writeInt(r10);     // Catch: Throwable -> L12
                r0.writeInt(r11);     // Catch: Throwable -> L12
                r0.writeInt(r12);     // Catch: Throwable -> L12
                r0.writeInt(r13);     // Catch: Throwable -> L12
                r0.writeInt(r14);     // Catch: Throwable -> L12
                if (this.mRemote.transact(5, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().setFontColor(r10, r11, r12, r13, r14);     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.LuaEditBoxEventListener
            public void setInputFlag(int r6) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.LuaEditBoxEventListener");     // Catch: Throwable -> L12
                r0.writeInt(r6);     // Catch: Throwable -> L12
                if (this.mRemote.transact(15, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().setInputFlag(r6);     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.LuaEditBoxEventListener
            public void setInputMode(int r6, int r7) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.LuaEditBoxEventListener");     // Catch: Throwable -> L12
                r0.writeInt(r6);     // Catch: Throwable -> L12
                r0.writeInt(r7);     // Catch: Throwable -> L12
                if (this.mRemote.transact(14, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().setInputMode(r6, r7);     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.LuaEditBoxEventListener
            public void setMaxLength(int r6) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.LuaEditBoxEventListener");     // Catch: Throwable -> L12
                r0.writeInt(r6);     // Catch: Throwable -> L12
                if (this.mRemote.transact(8, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().setMaxLength(r6);     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.LuaEditBoxEventListener
            public void setMaxLines(int r6) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.LuaEditBoxEventListener");     // Catch: Throwable -> L12
                r0.writeInt(r6);     // Catch: Throwable -> L12
                if (this.mRemote.transact(9, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().setMaxLines(r6);     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.LuaEditBoxEventListener
            public void setPlaceHolderText(int r6, String r7) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.LuaEditBoxEventListener");     // Catch: Throwable -> L12
                r0.writeInt(r6);     // Catch: Throwable -> L12
                r0.writeString(r7);     // Catch: Throwable -> L12
                if (this.mRemote.transact(6, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().setPlaceHolderText(r6, r7);     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.LuaEditBoxEventListener
            public void setPlaceHolderTextColor(int r10, int r11, int r12, int r13, int r14) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.LuaEditBoxEventListener");     // Catch: Throwable -> L12
                r0.writeInt(r10);     // Catch: Throwable -> L12
                r0.writeInt(r11);     // Catch: Throwable -> L12
                r0.writeInt(r12);     // Catch: Throwable -> L12
                r0.writeInt(r13);     // Catch: Throwable -> L12
                r0.writeInt(r14);     // Catch: Throwable -> L12
                if (this.mRemote.transact(7, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().setPlaceHolderTextColor(r10, r11, r12, r13, r14);     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.LuaEditBoxEventListener
            public void setReturnType(int r6, int r7) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.LuaEditBoxEventListener");     // Catch: Throwable -> L12
                r0.writeInt(r6);     // Catch: Throwable -> L12
                r0.writeInt(r7);     // Catch: Throwable -> L12
                if (this.mRemote.transact(12, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().setReturnType(r6, r7);     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.LuaEditBoxEventListener
            public void setText(String r6) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.LuaEditBoxEventListener");     // Catch: Throwable -> L12
                r0.writeString(r6);     // Catch: Throwable -> L12
                if (this.mRemote.transact(11, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().setText(r6);     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.LuaEditBoxEventListener
            public void setTextHorizontalAlignment(int r6, int r7) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.LuaEditBoxEventListener");     // Catch: Throwable -> L12
                r0.writeInt(r6);     // Catch: Throwable -> L12
                r0.writeInt(r7);     // Catch: Throwable -> L12
                if (this.mRemote.transact(13, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().setTextHorizontalAlignment(r6, r7);     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.LuaEditBoxEventListener
            public void setVisible(boolean r6) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.LuaEditBoxEventListener");     // Catch: Throwable -> L12
                r0.writeInt(r6 ? 1 : 0);     // Catch: Throwable -> L12
                if (this.mRemote.transact(10, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().setVisible(r6);     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }
        }

        public Stub() {
            attachInterface(this, "org.cocos2dx.lib.LuaEditBoxEventListener");
        }

        public static LuaEditBoxEventListener asInterface(IBinder r2) {
            if (r2 != null) goto L5;
            return null;
        L5:
            IInterface r0 = r2.queryLocalInterface("org.cocos2dx.lib.LuaEditBoxEventListener");
            if (r0 == null) goto L12;
            if ((r0 instanceof LuaEditBoxEventListener) == false) goto L12;
            return (LuaEditBoxEventListener) r0;
        L12:
            return new Proxy(r2);
        }

        public static LuaEditBoxEventListener getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(LuaEditBoxEventListener r1) {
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
        public boolean onTransact(int r17, Parcel r18, Parcel r19, int r20) throws RemoteException {
            if (r17 == 1598968902) goto L53;
            boolean r3 = false;
            switch(r17) {
                case 1: goto L51;
                case 2: goto L46;
                case 3: goto L41;
                case 4: goto L39;
                case 5: goto L37;
                case 6: goto L35;
                case 7: goto L33;
                case 8: goto L31;
                case 9: goto L29;
                case 10: goto L24;
                case 11: goto L22;
                case 12: goto L20;
                case 13: goto L18;
                case 14: goto L16;
                case 15: goto L14;
                case 16: goto L12;
                case 17: goto L10;
                case 18: goto L8;
                default: goto L7;
            };
        L8:
            r18.enforceInterface("org.cocos2dx.lib.LuaEditBoxEventListener");
            closeIMEKeyboard();
            r19.writeNoException();
            return true;
        L10:
            r18.enforceInterface("org.cocos2dx.lib.LuaEditBoxEventListener");
            openIMEKeyboard();
            r19.writeNoException();
            return true;
        L12:
            r18.enforceInterface("org.cocos2dx.lib.LuaEditBoxEventListener");
            setEditBoxViewRect(r18.readInt(), r18.readInt(), r18.readInt(), r18.readInt());
            r19.writeNoException();
            return true;
        L14:
            r18.enforceInterface("org.cocos2dx.lib.LuaEditBoxEventListener");
            setInputFlag(r18.readInt());
            r19.writeNoException();
            return true;
        L16:
            r18.enforceInterface("org.cocos2dx.lib.LuaEditBoxEventListener");
            setInputMode(r18.readInt(), r18.readInt());
            r19.writeNoException();
            return true;
        L18:
            r18.enforceInterface("org.cocos2dx.lib.LuaEditBoxEventListener");
            setTextHorizontalAlignment(r18.readInt(), r18.readInt());
            r19.writeNoException();
            return true;
        L20:
            r18.enforceInterface("org.cocos2dx.lib.LuaEditBoxEventListener");
            setReturnType(r18.readInt(), r18.readInt());
            r19.writeNoException();
            return true;
        L22:
            r18.enforceInterface("org.cocos2dx.lib.LuaEditBoxEventListener");
            setText(r18.readString());
            r19.writeNoException();
            return true;
        L24:
            r18.enforceInterface("org.cocos2dx.lib.LuaEditBoxEventListener");
            if (r18.readInt() == 0) goto L27;
            r3 = true;
        L27:
            setVisible(r3);
            r19.writeNoException();
            return true;
        L29:
            r18.enforceInterface("org.cocos2dx.lib.LuaEditBoxEventListener");
            setMaxLines(r18.readInt());
            r19.writeNoException();
            return true;
        L31:
            r18.enforceInterface("org.cocos2dx.lib.LuaEditBoxEventListener");
            setMaxLength(r18.readInt());
            r19.writeNoException();
            return true;
        L33:
            r18.enforceInterface("org.cocos2dx.lib.LuaEditBoxEventListener");
            setPlaceHolderTextColor(r18.readInt(), r18.readInt(), r18.readInt(), r18.readInt(), r18.readInt());
            r19.writeNoException();
            return true;
        L35:
            r18.enforceInterface("org.cocos2dx.lib.LuaEditBoxEventListener");
            setPlaceHolderText(r18.readInt(), r18.readString());
            r19.writeNoException();
            return true;
        L37:
            r18.enforceInterface("org.cocos2dx.lib.LuaEditBoxEventListener");
            setFontColor(r18.readInt(), r18.readInt(), r18.readInt(), r18.readInt(), r18.readInt());
            r19.writeNoException();
            return true;
        L39:
            r18.enforceInterface("org.cocos2dx.lib.LuaEditBoxEventListener");
            setFont(r18.readInt(), r18.readString(), r18.readFloat());
            r19.writeNoException();
            return true;
        L41:
            r18.enforceInterface("org.cocos2dx.lib.LuaEditBoxEventListener");
            if (r18.readInt() == 0) goto L44;
            r3 = true;
        L44:
            closeKeyboard(r3);
            r19.writeNoException();
            return true;
        L46:
            r18.enforceInterface("org.cocos2dx.lib.LuaEditBoxEventListener");
            if (r18.readInt() == 0) goto L49;
            r3 = true;
        L49:
            closeKeyboardWithAction(r3, r18.readInt());
            r19.writeNoException();
            return true;
        L51:
            r18.enforceInterface("org.cocos2dx.lib.LuaEditBoxEventListener");
            openKeyBoard(r18.readInt(), r18.readInt(), r18.readInt(), r18.readInt(), r18.readInt(), r18.readFloat(), r18.readInt(), r18.readInt(), r18.readInt(), r18.readInt(), r18.readString(), r18.readInt());
            r19.writeNoException();
            return true;
        L7:
            return super.onTransact(r17, r18, r19, r20);
        L53:
            r19.writeString("org.cocos2dx.lib.LuaEditBoxEventListener");
            return true;
        }
    }

    void closeIMEKeyboard() throws RemoteException;

    void closeKeyboard(boolean r1) throws RemoteException;

    void closeKeyboardWithAction(boolean r1, int r2) throws RemoteException;

    void openIMEKeyboard() throws RemoteException;

    void openKeyBoard(int r1, int r2, int r3, int r4, int r5, float r6, int r7, int r8, int r9, int r10, String r11, int r12) throws RemoteException;

    void setEditBoxViewRect(int r1, int r2, int r3, int r4) throws RemoteException;

    void setFont(int r1, String r2, float r3) throws RemoteException;

    void setFontColor(int r1, int r2, int r3, int r4, int r5) throws RemoteException;

    void setInputFlag(int r1) throws RemoteException;

    void setInputMode(int r1, int r2) throws RemoteException;

    void setMaxLength(int r1) throws RemoteException;

    void setMaxLines(int r1) throws RemoteException;

    void setPlaceHolderText(int r1, String r2) throws RemoteException;

    void setPlaceHolderTextColor(int r1, int r2, int r3, int r4, int r5) throws RemoteException;

    void setReturnType(int r1, int r2) throws RemoteException;

    void setText(String r1) throws RemoteException;

    void setTextHorizontalAlignment(int r1, int r2) throws RemoteException;

    void setVisible(boolean r1) throws RemoteException;
}
