package org.cocos2dx.lib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.MotionEvent;
import java.util.Map;

/* JADX INFO: loaded from: classes11.dex */
public interface YYRtGameCallback extends IInterface {

    public static class Default implements YYRtGameCallback {
        public Default() {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // org.cocos2dx.lib.YYRtGameCallback
        public void onAddGameResourceFailure(String r1, String r2) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.YYRtGameCallback
        public void onAddGameResourceSuccess(String r1) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.YYRtGameCallback
        public void onDestroyFailure(int r1) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.YYRtGameCallback
        public void onDestroySuccess() throws RemoteException {
        }

        @Override // org.cocos2dx.lib.YYRtGameCallback
        public void onHttpConnectionAbort(int r1) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.YYRtGameCallback
        public void onHttpConnectionSend(int r1, String r2, byte[] r3, String r4, int r5, int r6, int r7, int r8) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.YYRtGameCallback
        public void onInitFailure(int r1, String r2) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.YYRtGameCallback
        public void onInitSuccess() throws RemoteException {
        }

        @Override // org.cocos2dx.lib.YYRtGameCallback
        public void onNotifyNetProxySendData(String r1, byte[] r2, byte[] r3) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.YYRtGameCallback
        public boolean onPreHandleTouchEvent(MotionEvent r1) throws RemoteException {
            return false;
        }

        @Override // org.cocos2dx.lib.YYRtGameCallback
        public void onReceiveMessage(String r1, Map r2, int r3) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.YYRtGameCallback
        public String onReceiveMessageSync(String r1, Map r2, int r3) throws RemoteException {
            return null;
        }

        @Override // org.cocos2dx.lib.YYRtGameCallback
        public void onReportException(int r1, String r2, String r3, String r4, String r5) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.YYRtGameCallback
        public void onSetCrashExtensionField(String r1) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.YYRtGameCallback
        public void onStartFailure(int r1, String r2) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.YYRtGameCallback
        public void onStartSuccess() throws RemoteException {
        }

        @Override // org.cocos2dx.lib.YYRtGameCallback
        public void onStatisticEvent(String r1, String r2) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.YYRtGameCallback
        public void onTryDownloadFile(String r1, int r2) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.YYRtGameCallback
        public void onWebSocketRequestClose(int r1) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.YYRtGameCallback
        public void onWebSocketRequestOpen(String r1, String r2, int r3) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.YYRtGameCallback
        public void onWebSocketRequestSendBinary(byte[] r1, int r2) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.YYRtGameCallback
        public void onWebSocketRequestSendString(String r1, int r2) throws RemoteException {
        }
    }

    public static abstract class Stub extends Binder implements YYRtGameCallback {

        public static class Proxy implements YYRtGameCallback {
            public static YYRtGameCallback sDefaultImpl;
            private IBinder mRemote;

            public Proxy(IBinder r1) {
                this.mRemote = r1;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return "org.cocos2dx.lib.YYRtGameCallback";
            }

            @Override // org.cocos2dx.lib.YYRtGameCallback
            public void onAddGameResourceFailure(String r6, String r7) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.YYRtGameCallback");     // Catch: Throwable -> L12
                r0.writeString(r6);     // Catch: Throwable -> L12
                r0.writeString(r7);     // Catch: Throwable -> L12
                if (this.mRemote.transact(22, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().onAddGameResourceFailure(r6, r7);     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.YYRtGameCallback
            public void onAddGameResourceSuccess(String r6) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.YYRtGameCallback");     // Catch: Throwable -> L12
                r0.writeString(r6);     // Catch: Throwable -> L12
                if (this.mRemote.transact(21, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().onAddGameResourceSuccess(r6);     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.YYRtGameCallback
            public void onDestroyFailure(int r6) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.YYRtGameCallback");     // Catch: Throwable -> L12
                r0.writeInt(r6);     // Catch: Throwable -> L12
                if (this.mRemote.transact(6, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().onDestroyFailure(r6);     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.YYRtGameCallback
            public void onDestroySuccess() throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.YYRtGameCallback");     // Catch: Throwable -> L12
                if (this.mRemote.transact(5, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().onDestroySuccess();     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.YYRtGameCallback
            public void onHttpConnectionAbort(int r6) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.YYRtGameCallback");     // Catch: Throwable -> L12
                r0.writeInt(r6);     // Catch: Throwable -> L12
                if (this.mRemote.transact(18, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().onHttpConnectionAbort(r6);     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.YYRtGameCallback
            public void onHttpConnectionSend(int r15, String r16, byte[] r17, String r18, int r19, int r20, int r21, int r22) throws RemoteException {
                Parcel r1 = Parcel.obtain();
                Parcel r2 = Parcel.obtain();
                r1.writeInterfaceToken("org.cocos2dx.lib.YYRtGameCallback");     // Catch: Throwable -> L16
                r1.writeInt(r15);     // Catch: Throwable -> L16
                r1.writeString(r16);     // Catch: Throwable -> L16
                r1.writeByteArray(r17);     // Catch: Throwable -> L16
                r1.writeString(r18);     // Catch: Throwable -> L16
                r1.writeInt(r19);     // Catch: Throwable -> L16
                r1.writeInt(r20);     // Catch: Throwable -> L16
                r1.writeInt(r21);     // Catch: Throwable -> L16
                r1.writeInt(r22);     // Catch: Throwable -> L16
            L14:
                th = th;
            L18:
                r2.recycle();
                r1.recycle();
                throw th;
            L6:
                if (this.mRemote.transact(17, r1, r2, 0) == false) goto L8;
            L12:
                r2.readException();     // Catch: Throwable -> L14
            L10:
                r2.recycle();
                r1.recycle();
                return;
            L8:
                if (Stub.getDefaultImpl() == null) goto L12;
                Stub.getDefaultImpl().onHttpConnectionSend(r15, r16, r17, r18, r19, r20, r21, r22);     // Catch: Throwable -> L14
            L16:
                th = th;
                goto L18
            }

            @Override // org.cocos2dx.lib.YYRtGameCallback
            public void onInitFailure(int r6, String r7) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.YYRtGameCallback");     // Catch: Throwable -> L12
                r0.writeInt(r6);     // Catch: Throwable -> L12
                r0.writeString(r7);     // Catch: Throwable -> L12
                if (this.mRemote.transact(2, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().onInitFailure(r6, r7);     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.YYRtGameCallback
            public void onInitSuccess() throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.YYRtGameCallback");     // Catch: Throwable -> L12
                if (this.mRemote.transact(1, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().onInitSuccess();     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.YYRtGameCallback
            public void onNotifyNetProxySendData(String r6, byte[] r7, byte[] r8) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.YYRtGameCallback");     // Catch: Throwable -> L12
                r0.writeString(r6);     // Catch: Throwable -> L12
                r0.writeByteArray(r7);     // Catch: Throwable -> L12
                r0.writeByteArray(r8);     // Catch: Throwable -> L12
                if (this.mRemote.transact(16, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().onNotifyNetProxySendData(r6, r7, r8);     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.YYRtGameCallback
            public boolean onPreHandleTouchEvent(MotionEvent r7) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.YYRtGameCallback");     // Catch: Throwable -> L20
                boolean r2 = true;
                if (r7 == null) goto L6;
                r0.writeInt(1);     // Catch: Throwable -> L20
                r7.writeToParcel(r0, 0);     // Catch: Throwable -> L20
            L8:
                if (this.mRemote.transact(20, r0, r1, 0) == false) goto L10;
            L14:
                r1.readException();     // Catch: Throwable -> L20
                if (r1.readInt() != 0) goto L18;
                r2 = false;
            L18:
                r1.recycle();
                r0.recycle();
                return r2;
            L10:
                if (Stub.getDefaultImpl() == null) goto L14;
                boolean r8 = Stub.getDefaultImpl().onPreHandleTouchEvent(r7);     // Catch: Throwable -> L20
                r1.recycle();
                r0.recycle();
                return r8;
            L6:
                r0.writeInt(0);     // Catch: Throwable -> L20
            L20:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.YYRtGameCallback
            public void onReceiveMessage(String r6, Map r7, int r8) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.YYRtGameCallback");     // Catch: Throwable -> L12
                r0.writeString(r6);     // Catch: Throwable -> L12
                r0.writeMap(r7);     // Catch: Throwable -> L12
                r0.writeInt(r8);     // Catch: Throwable -> L12
                if (this.mRemote.transact(11, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().onReceiveMessage(r6, r7, r8);     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.YYRtGameCallback
            public String onReceiveMessageSync(String r6, Map r7, int r8) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.YYRtGameCallback");     // Catch: Throwable -> L12
                r0.writeString(r6);     // Catch: Throwable -> L12
                r0.writeMap(r7);     // Catch: Throwable -> L12
                r0.writeInt(r8);     // Catch: Throwable -> L12
                if (this.mRemote.transact(12, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
                String r9 = r1.readString();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return r9;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                r9 = Stub.getDefaultImpl().onReceiveMessageSync(r6, r7, r8);     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.YYRtGameCallback
            public void onReportException(int r10, String r11, String r12, String r13, String r14) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.YYRtGameCallback");     // Catch: Throwable -> L12
                r0.writeInt(r10);     // Catch: Throwable -> L12
                r0.writeString(r11);     // Catch: Throwable -> L12
                r0.writeString(r12);     // Catch: Throwable -> L12
                r0.writeString(r13);     // Catch: Throwable -> L12
                r0.writeString(r14);     // Catch: Throwable -> L12
                if (this.mRemote.transact(13, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().onReportException(r10, r11, r12, r13, r14);     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.YYRtGameCallback
            public void onSetCrashExtensionField(String r6) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.YYRtGameCallback");     // Catch: Throwable -> L12
                r0.writeString(r6);     // Catch: Throwable -> L12
                if (this.mRemote.transact(14, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().onSetCrashExtensionField(r6);     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.YYRtGameCallback
            public void onStartFailure(int r6, String r7) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.YYRtGameCallback");     // Catch: Throwable -> L12
                r0.writeInt(r6);     // Catch: Throwable -> L12
                r0.writeString(r7);     // Catch: Throwable -> L12
                if (this.mRemote.transact(4, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().onStartFailure(r6, r7);     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.YYRtGameCallback
            public void onStartSuccess() throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.YYRtGameCallback");     // Catch: Throwable -> L12
                if (this.mRemote.transact(3, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().onStartSuccess();     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.YYRtGameCallback
            public void onStatisticEvent(String r6, String r7) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.YYRtGameCallback");     // Catch: Throwable -> L12
                r0.writeString(r6);     // Catch: Throwable -> L12
                r0.writeString(r7);     // Catch: Throwable -> L12
                if (this.mRemote.transact(15, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().onStatisticEvent(r6, r7);     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.YYRtGameCallback
            public void onTryDownloadFile(String r6, int r7) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.YYRtGameCallback");     // Catch: Throwable -> L12
                r0.writeString(r6);     // Catch: Throwable -> L12
                r0.writeInt(r7);     // Catch: Throwable -> L12
                if (this.mRemote.transact(19, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().onTryDownloadFile(r6, r7);     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.YYRtGameCallback
            public void onWebSocketRequestClose(int r6) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.YYRtGameCallback");     // Catch: Throwable -> L12
                r0.writeInt(r6);     // Catch: Throwable -> L12
                if (this.mRemote.transact(10, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().onWebSocketRequestClose(r6);     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.YYRtGameCallback
            public void onWebSocketRequestOpen(String r6, String r7, int r8) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.YYRtGameCallback");     // Catch: Throwable -> L12
                r0.writeString(r6);     // Catch: Throwable -> L12
                r0.writeString(r7);     // Catch: Throwable -> L12
                r0.writeInt(r8);     // Catch: Throwable -> L12
                if (this.mRemote.transact(7, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().onWebSocketRequestOpen(r6, r7, r8);     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.YYRtGameCallback
            public void onWebSocketRequestSendBinary(byte[] r6, int r7) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.YYRtGameCallback");     // Catch: Throwable -> L12
                r0.writeByteArray(r6);     // Catch: Throwable -> L12
                r0.writeInt(r7);     // Catch: Throwable -> L12
                if (this.mRemote.transact(9, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().onWebSocketRequestSendBinary(r6, r7);     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.YYRtGameCallback
            public void onWebSocketRequestSendString(String r6, int r7) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.YYRtGameCallback");     // Catch: Throwable -> L12
                r0.writeString(r6);     // Catch: Throwable -> L12
                r0.writeInt(r7);     // Catch: Throwable -> L12
                if (this.mRemote.transact(8, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().onWebSocketRequestSendString(r6, r7);     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }
        }

        public Stub() {
            attachInterface(this, "org.cocos2dx.lib.YYRtGameCallback");
        }

        public static YYRtGameCallback asInterface(IBinder r2) {
            if (r2 != null) goto L5;
            return null;
        L5:
            IInterface r0 = r2.queryLocalInterface("org.cocos2dx.lib.YYRtGameCallback");
            if (r0 == null) goto L12;
            if ((r0 instanceof YYRtGameCallback) == false) goto L12;
            return (YYRtGameCallback) r0;
        L12:
            return new Proxy(r2);
        }

        public static YYRtGameCallback getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(YYRtGameCallback r1) {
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
        public boolean onTransact(int r11, Parcel r12, Parcel r13, int r14) throws RemoteException {
            if (r11 == 1598968902) goto L55;
            switch(r11) {
                case 1: goto L53;
                case 2: goto L51;
                case 3: goto L49;
                case 4: goto L47;
                case 5: goto L45;
                case 6: goto L43;
                case 7: goto L41;
                case 8: goto L39;
                case 9: goto L37;
                case 10: goto L35;
                case 11: goto L33;
                case 12: goto L31;
                case 13: goto L29;
                case 14: goto L27;
                case 15: goto L25;
                case 16: goto L23;
                case 17: goto L21;
                case 18: goto L19;
                case 19: goto L17;
                case 20: goto L11;
                case 21: goto L9;
                case 22: goto L7;
                default: goto L6;
            };
        L7:
            r12.enforceInterface("org.cocos2dx.lib.YYRtGameCallback");
            onAddGameResourceFailure(r12.readString(), r12.readString());
            r13.writeNoException();
            return true;
        L9:
            r12.enforceInterface("org.cocos2dx.lib.YYRtGameCallback");
            onAddGameResourceSuccess(r12.readString());
            r13.writeNoException();
            return true;
        L11:
            r12.enforceInterface("org.cocos2dx.lib.YYRtGameCallback");
            if (r12.readInt() == 0) goto L14;
            MotionEvent r15 = (MotionEvent) MotionEvent.CREATOR.createFromParcel(r12);
        L15:
            boolean r16 = onPreHandleTouchEvent(r15);
            r13.writeNoException();
            r13.writeInt(r16 ? 1 : 0);
            return true;
        L14:
            r15 = null;
            goto L15
        L17:
            r12.enforceInterface("org.cocos2dx.lib.YYRtGameCallback");
            onTryDownloadFile(r12.readString(), r12.readInt());
            r13.writeNoException();
            return true;
        L19:
            r12.enforceInterface("org.cocos2dx.lib.YYRtGameCallback");
            onHttpConnectionAbort(r12.readInt());
            r13.writeNoException();
            return true;
        L21:
            r12.enforceInterface("org.cocos2dx.lib.YYRtGameCallback");
            onHttpConnectionSend(r12.readInt(), r12.readString(), r12.createByteArray(), r12.readString(), r12.readInt(), r12.readInt(), r12.readInt(), r12.readInt());
            r13.writeNoException();
            return true;
        L23:
            r12.enforceInterface("org.cocos2dx.lib.YYRtGameCallback");
            onNotifyNetProxySendData(r12.readString(), r12.createByteArray(), r12.createByteArray());
            r13.writeNoException();
            return true;
        L25:
            r12.enforceInterface("org.cocos2dx.lib.YYRtGameCallback");
            onStatisticEvent(r12.readString(), r12.readString());
            r13.writeNoException();
            return true;
        L27:
            r12.enforceInterface("org.cocos2dx.lib.YYRtGameCallback");
            onSetCrashExtensionField(r12.readString());
            r13.writeNoException();
            return true;
        L29:
            r12.enforceInterface("org.cocos2dx.lib.YYRtGameCallback");
            onReportException(r12.readInt(), r12.readString(), r12.readString(), r12.readString(), r12.readString());
            r13.writeNoException();
            return true;
        L31:
            r12.enforceInterface("org.cocos2dx.lib.YYRtGameCallback");
            String r17 = onReceiveMessageSync(r12.readString(), r12.readHashMap(getClass().getClassLoader()), r12.readInt());
            r13.writeNoException();
            r13.writeString(r17);
            return true;
        L33:
            r12.enforceInterface("org.cocos2dx.lib.YYRtGameCallback");
            onReceiveMessage(r12.readString(), r12.readHashMap(getClass().getClassLoader()), r12.readInt());
            r13.writeNoException();
            return true;
        L35:
            r12.enforceInterface("org.cocos2dx.lib.YYRtGameCallback");
            onWebSocketRequestClose(r12.readInt());
            r13.writeNoException();
            return true;
        L37:
            r12.enforceInterface("org.cocos2dx.lib.YYRtGameCallback");
            onWebSocketRequestSendBinary(r12.createByteArray(), r12.readInt());
            r13.writeNoException();
            return true;
        L39:
            r12.enforceInterface("org.cocos2dx.lib.YYRtGameCallback");
            onWebSocketRequestSendString(r12.readString(), r12.readInt());
            r13.writeNoException();
            return true;
        L41:
            r12.enforceInterface("org.cocos2dx.lib.YYRtGameCallback");
            onWebSocketRequestOpen(r12.readString(), r12.readString(), r12.readInt());
            r13.writeNoException();
            return true;
        L43:
            r12.enforceInterface("org.cocos2dx.lib.YYRtGameCallback");
            onDestroyFailure(r12.readInt());
            r13.writeNoException();
            return true;
        L45:
            r12.enforceInterface("org.cocos2dx.lib.YYRtGameCallback");
            onDestroySuccess();
            r13.writeNoException();
            return true;
        L47:
            r12.enforceInterface("org.cocos2dx.lib.YYRtGameCallback");
            onStartFailure(r12.readInt(), r12.readString());
            r13.writeNoException();
            return true;
        L49:
            r12.enforceInterface("org.cocos2dx.lib.YYRtGameCallback");
            onStartSuccess();
            r13.writeNoException();
            return true;
        L51:
            r12.enforceInterface("org.cocos2dx.lib.YYRtGameCallback");
            onInitFailure(r12.readInt(), r12.readString());
            r13.writeNoException();
            return true;
        L53:
            r12.enforceInterface("org.cocos2dx.lib.YYRtGameCallback");
            onInitSuccess();
            r13.writeNoException();
            return true;
        L6:
            return super.onTransact(r11, r12, r13, r14);
        L55:
            r13.writeString("org.cocos2dx.lib.YYRtGameCallback");
            return true;
        }
    }

    void onAddGameResourceFailure(String r1, String r2) throws RemoteException;

    void onAddGameResourceSuccess(String r1) throws RemoteException;

    void onDestroyFailure(int r1) throws RemoteException;

    void onDestroySuccess() throws RemoteException;

    void onHttpConnectionAbort(int r1) throws RemoteException;

    void onHttpConnectionSend(int r1, String r2, byte[] r3, String r4, int r5, int r6, int r7, int r8) throws RemoteException;

    void onInitFailure(int r1, String r2) throws RemoteException;

    void onInitSuccess() throws RemoteException;

    void onNotifyNetProxySendData(String r1, byte[] r2, byte[] r3) throws RemoteException;

    boolean onPreHandleTouchEvent(MotionEvent r1) throws RemoteException;

    void onReceiveMessage(String r1, Map r2, int r3) throws RemoteException;

    String onReceiveMessageSync(String r1, Map r2, int r3) throws RemoteException;

    void onReportException(int r1, String r2, String r3, String r4, String r5) throws RemoteException;

    void onSetCrashExtensionField(String r1) throws RemoteException;

    void onStartFailure(int r1, String r2) throws RemoteException;

    void onStartSuccess() throws RemoteException;

    void onStatisticEvent(String r1, String r2) throws RemoteException;

    void onTryDownloadFile(String r1, int r2) throws RemoteException;

    void onWebSocketRequestClose(int r1) throws RemoteException;

    void onWebSocketRequestOpen(String r1, String r2, int r3) throws RemoteException;

    void onWebSocketRequestSendBinary(byte[] r1, int r2) throws RemoteException;

    void onWebSocketRequestSendString(String r1, int r2) throws RemoteException;
}
