package org.cocos2dx.lib;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import android.view.Surface;
import java.util.Map;

/* JADX INFO: loaded from: classes11.dex */
public interface YYRtGameProxy extends IInterface {

    public static class Default implements YYRtGameProxy {
        public Default() {
        }

        @Override // org.cocos2dx.lib.YYRtGameProxy
        public void addGameResource(String r1) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // org.cocos2dx.lib.YYRtGameProxy
        public void evalString(String r1) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.YYRtGameProxy
        public void handleActionCancel(int[] r1, float[] r2, float[] r3) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.YYRtGameProxy
        public void handleActionDown(int r1, float r2, float r3) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.YYRtGameProxy
        public void handleActionMove(int[] r1, float[] r2, float[] r3) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.YYRtGameProxy
        public void handleActionUp(int r1, float r2, float r3) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.YYRtGameProxy
        public void handleKeyDown(int r1) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.YYRtGameProxy
        public void handleKeyUp(int r1) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.YYRtGameProxy
        public void init(Map r1, int r2, YYRtGameCallback r3) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.YYRtGameProxy
        public JsEditBoxEventCallback initJsEditBoxEvent(JsEditBoxEventListener r1) throws RemoteException {
            return null;
        }

        @Override // org.cocos2dx.lib.YYRtGameProxy
        public LuaEditBoxEventCallback initLuaEditBoxEvent(LuaEditBoxEventListener r1) throws RemoteException {
            return null;
        }

        @Override // org.cocos2dx.lib.YYRtGameProxy
        public void notifyDownloadFileFailure(int r1) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.YYRtGameProxy
        public void notifyDownloadFileProgress(int r1, int r2, byte[] r3, int r4) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.YYRtGameProxy
        public void notifyDownloadFileProgressLarge(int r1, int r2, ParcelFileDescriptor r3, int r4) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.YYRtGameProxy
        public void notifyDownloadFileSuccess(String r1, boolean r2, int r3) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.YYRtGameProxy
        public void notifyHttpConnectionFailure(String r1, int r2) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.YYRtGameProxy
        public void notifyHttpConnectionResponse(int r1, String r2, byte[] r3, int r4) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.YYRtGameProxy
        public void notifyHttpConnectionResponseLarge(int r1, String r2, ParcelFileDescriptor r3, int r4) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.YYRtGameProxy
        public void notifyNotDownloadFileRequest(int r1) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.YYRtGameProxy
        public void notifyReceiveDataFromNetProxy(String r1, byte[] r2, byte[] r3) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.YYRtGameProxy
        public void notifyReceiveDataFromNetProxyLarge(String r1, byte[] r2, ParcelFileDescriptor r3) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.YYRtGameProxy
        public void notifyWebSocketOnBinaryMessage(byte[] r1, int r2) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.YYRtGameProxy
        public void notifyWebSocketOnBinaryMessageLarge(ParcelFileDescriptor r1, int r2) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.YYRtGameProxy
        public void notifyWebSocketOnClose(String r1, int r2) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.YYRtGameProxy
        public void notifyWebSocketOnError(String r1, int r2) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.YYRtGameProxy
        public void notifyWebSocketOnOpen(String r1, int r2) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.YYRtGameProxy
        public void notifyWebSocketOnStringMessage(String r1, int r2) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.YYRtGameProxy
        public void onDestroy() throws RemoteException {
        }

        @Override // org.cocos2dx.lib.YYRtGameProxy
        public void onPause() throws RemoteException {
        }

        @Override // org.cocos2dx.lib.YYRtGameProxy
        public void onResume() throws RemoteException {
        }

        @Override // org.cocos2dx.lib.YYRtGameProxy
        public void onSurfaceChange(Surface r1, int r2, int r3, int r4) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.YYRtGameProxy
        public void onSurfaceCreate(Surface r1) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.YYRtGameProxy
        public void onSurfaceDestroy(Surface r1) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.YYRtGameProxy
        public void sendMessage(String r1, Map r2, int r3) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.YYRtGameProxy
        public void setJsDebugInfoListener(JsDebugInfoListener r1) throws RemoteException {
        }

        @Override // org.cocos2dx.lib.YYRtGameProxy
        public boolean startGame(Map r1) throws RemoteException {
            return false;
        }
    }

    public static abstract class Stub extends Binder implements YYRtGameProxy {

        public static class Proxy implements YYRtGameProxy {
            public static YYRtGameProxy sDefaultImpl;
            private IBinder mRemote;

            public Proxy(IBinder r1) {
                this.mRemote = r1;
            }

            @Override // org.cocos2dx.lib.YYRtGameProxy
            public void addGameResource(String r6) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.YYRtGameProxy");     // Catch: Throwable -> L12
                r0.writeString(r6);     // Catch: Throwable -> L12
                if (this.mRemote.transact(33, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().addGameResource(r6);     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // org.cocos2dx.lib.YYRtGameProxy
            public void evalString(String r6) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.YYRtGameProxy");     // Catch: Throwable -> L12
                r0.writeString(r6);     // Catch: Throwable -> L12
                if (this.mRemote.transact(32, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().evalString(r6);     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            public String getInterfaceDescriptor() {
                return "org.cocos2dx.lib.YYRtGameProxy";
            }

            @Override // org.cocos2dx.lib.YYRtGameProxy
            public void handleActionCancel(int[] r6, float[] r7, float[] r8) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.YYRtGameProxy");     // Catch: Throwable -> L12
                r0.writeIntArray(r6);     // Catch: Throwable -> L12
                r0.writeFloatArray(r7);     // Catch: Throwable -> L12
                r0.writeFloatArray(r8);     // Catch: Throwable -> L12
                if (this.mRemote.transact(12, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().handleActionCancel(r6, r7, r8);     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.YYRtGameProxy
            public void handleActionDown(int r6, float r7, float r8) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.YYRtGameProxy");     // Catch: Throwable -> L12
                r0.writeInt(r6);     // Catch: Throwable -> L12
                r0.writeFloat(r7);     // Catch: Throwable -> L12
                r0.writeFloat(r8);     // Catch: Throwable -> L12
                if (this.mRemote.transact(9, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().handleActionDown(r6, r7, r8);     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.YYRtGameProxy
            public void handleActionMove(int[] r6, float[] r7, float[] r8) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.YYRtGameProxy");     // Catch: Throwable -> L12
                r0.writeIntArray(r6);     // Catch: Throwable -> L12
                r0.writeFloatArray(r7);     // Catch: Throwable -> L12
                r0.writeFloatArray(r8);     // Catch: Throwable -> L12
                if (this.mRemote.transact(10, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().handleActionMove(r6, r7, r8);     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.YYRtGameProxy
            public void handleActionUp(int r6, float r7, float r8) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.YYRtGameProxy");     // Catch: Throwable -> L12
                r0.writeInt(r6);     // Catch: Throwable -> L12
                r0.writeFloat(r7);     // Catch: Throwable -> L12
                r0.writeFloat(r8);     // Catch: Throwable -> L12
                if (this.mRemote.transact(11, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().handleActionUp(r6, r7, r8);     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.YYRtGameProxy
            public void handleKeyDown(int r6) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.YYRtGameProxy");     // Catch: Throwable -> L12
                r0.writeInt(r6);     // Catch: Throwable -> L12
                if (this.mRemote.transact(13, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().handleKeyDown(r6);     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.YYRtGameProxy
            public void handleKeyUp(int r6) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.YYRtGameProxy");     // Catch: Throwable -> L12
                r0.writeInt(r6);     // Catch: Throwable -> L12
                if (this.mRemote.transact(14, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().handleKeyUp(r6);     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.YYRtGameProxy
            public void init(Map r6, int r7, YYRtGameCallback r8) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.YYRtGameProxy");     // Catch: Throwable -> L16
                r0.writeMap(r6);     // Catch: Throwable -> L16
                r0.writeInt(r7);     // Catch: Throwable -> L16
                if (r8 == null) goto L6;
                IBinder r2 = r8.asBinder();     // Catch: Throwable -> L16
            L7:
                r0.writeStrongBinder(r2);     // Catch: Throwable -> L16
                if (this.mRemote.transact(1, r0, r1, 0) == false) goto L10;
            L14:
                r1.readException();     // Catch: Throwable -> L16
            L12:
                r1.recycle();
                r0.recycle();
                return;
            L10:
                if (Stub.getDefaultImpl() == null) goto L14;
                Stub.getDefaultImpl().init(r6, r7, r8);     // Catch: Throwable -> L16
                goto L12
            L6:
                r2 = null;
            L16:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.YYRtGameProxy
            public JsEditBoxEventCallback initJsEditBoxEvent(JsEditBoxEventListener r6) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.YYRtGameProxy");     // Catch: Throwable -> L16
                if (r6 == null) goto L6;
                IBinder r2 = r6.asBinder();     // Catch: Throwable -> L16
            L7:
                r0.writeStrongBinder(r2);     // Catch: Throwable -> L16
                if (this.mRemote.transact(35, r0, r1, 0) == false) goto L10;
            L14:
                r1.readException();     // Catch: Throwable -> L16
                JsEditBoxEventCallback r7 = JsEditBoxEventCallback.Stub.asInterface(r1.readStrongBinder());     // Catch: Throwable -> L16
            L12:
                r1.recycle();
                r0.recycle();
                return r7;
            L10:
                if (Stub.getDefaultImpl() == null) goto L14;
                r7 = Stub.getDefaultImpl().initJsEditBoxEvent(r6);     // Catch: Throwable -> L16
                goto L12
            L6:
                r2 = null;
            L16:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.YYRtGameProxy
            public LuaEditBoxEventCallback initLuaEditBoxEvent(LuaEditBoxEventListener r6) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.YYRtGameProxy");     // Catch: Throwable -> L16
                if (r6 == null) goto L6;
                IBinder r2 = r6.asBinder();     // Catch: Throwable -> L16
            L7:
                r0.writeStrongBinder(r2);     // Catch: Throwable -> L16
                if (this.mRemote.transact(34, r0, r1, 0) == false) goto L10;
            L14:
                r1.readException();     // Catch: Throwable -> L16
                LuaEditBoxEventCallback r7 = LuaEditBoxEventCallback.Stub.asInterface(r1.readStrongBinder());     // Catch: Throwable -> L16
            L12:
                r1.recycle();
                r0.recycle();
                return r7;
            L10:
                if (Stub.getDefaultImpl() == null) goto L14;
                r7 = Stub.getDefaultImpl().initLuaEditBoxEvent(r6);     // Catch: Throwable -> L16
                goto L12
            L6:
                r2 = null;
            L16:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.YYRtGameProxy
            public void notifyDownloadFileFailure(int r6) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.YYRtGameProxy");     // Catch: Throwable -> L12
                r0.writeInt(r6);     // Catch: Throwable -> L12
                if (this.mRemote.transact(28, r0, null, 1) == false) goto L6;
            L10:
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().notifyDownloadFileFailure(r6);     // Catch: Throwable -> L12
                r0.recycle();
                return;
            L12:
                th = move-exception;
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.YYRtGameProxy
            public void notifyDownloadFileProgress(int r6, int r7, byte[] r8, int r9) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.YYRtGameProxy");     // Catch: Throwable -> L12
                r0.writeInt(r6);     // Catch: Throwable -> L12
                r0.writeInt(r7);     // Catch: Throwable -> L12
                r0.writeByteArray(r8);     // Catch: Throwable -> L12
                r0.writeInt(r9);     // Catch: Throwable -> L12
                if (this.mRemote.transact(29, r0, null, 1) == false) goto L6;
            L10:
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().notifyDownloadFileProgress(r6, r7, r8, r9);     // Catch: Throwable -> L12
                r0.recycle();
                return;
            L12:
                th = move-exception;
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.YYRtGameProxy
            public void notifyDownloadFileProgressLarge(int r6, int r7, ParcelFileDescriptor r8, int r9) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.YYRtGameProxy");     // Catch: Throwable -> L16
                r0.writeInt(r6);     // Catch: Throwable -> L16
                r0.writeInt(r7);     // Catch: Throwable -> L16
                if (r8 == null) goto L6;
                r0.writeInt(1);     // Catch: Throwable -> L16
                r8.writeToParcel(r0, 0);     // Catch: Throwable -> L16
            L7:
                r0.writeInt(r9);     // Catch: Throwable -> L16
                if (this.mRemote.transact(30, r0, r1, 0) == false) goto L10;
            L14:
                r1.readException();     // Catch: Throwable -> L16
            L12:
                r1.recycle();
                r0.recycle();
                return;
            L10:
                if (Stub.getDefaultImpl() == null) goto L14;
                Stub.getDefaultImpl().notifyDownloadFileProgressLarge(r6, r7, r8, r9);     // Catch: Throwable -> L16
                goto L12
            L6:
                r0.writeInt(0);     // Catch: Throwable -> L16
            L16:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.YYRtGameProxy
            public void notifyDownloadFileSuccess(String r6, boolean r7, int r8) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.YYRtGameProxy");     // Catch: Throwable -> L12
                r0.writeString(r6);     // Catch: Throwable -> L12
                r0.writeInt(r7 ? 1 : 0);     // Catch: Throwable -> L12
                r0.writeInt(r8);     // Catch: Throwable -> L12
                if (this.mRemote.transact(27, r0, null, 1) == false) goto L6;
            L10:
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().notifyDownloadFileSuccess(r6, r7, r8);     // Catch: Throwable -> L12
                r0.recycle();
                return;
            L12:
                th = move-exception;
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.YYRtGameProxy
            public void notifyHttpConnectionFailure(String r6, int r7) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.YYRtGameProxy");     // Catch: Throwable -> L12
                r0.writeString(r6);     // Catch: Throwable -> L12
                r0.writeInt(r7);     // Catch: Throwable -> L12
                if (this.mRemote.transact(26, r0, null, 1) == false) goto L6;
            L10:
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().notifyHttpConnectionFailure(r6, r7);     // Catch: Throwable -> L12
                r0.recycle();
                return;
            L12:
                th = move-exception;
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.YYRtGameProxy
            public void notifyHttpConnectionResponse(int r6, String r7, byte[] r8, int r9) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.YYRtGameProxy");     // Catch: Throwable -> L12
                r0.writeInt(r6);     // Catch: Throwable -> L12
                r0.writeString(r7);     // Catch: Throwable -> L12
                r0.writeByteArray(r8);     // Catch: Throwable -> L12
                r0.writeInt(r9);     // Catch: Throwable -> L12
                if (this.mRemote.transact(24, r0, null, 1) == false) goto L6;
            L10:
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().notifyHttpConnectionResponse(r6, r7, r8, r9);     // Catch: Throwable -> L12
                r0.recycle();
                return;
            L12:
                th = move-exception;
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.YYRtGameProxy
            public void notifyHttpConnectionResponseLarge(int r6, String r7, ParcelFileDescriptor r8, int r9) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.YYRtGameProxy");     // Catch: Throwable -> L16
                r0.writeInt(r6);     // Catch: Throwable -> L16
                r0.writeString(r7);     // Catch: Throwable -> L16
                if (r8 == null) goto L6;
                r0.writeInt(1);     // Catch: Throwable -> L16
                r8.writeToParcel(r0, 0);     // Catch: Throwable -> L16
            L7:
                r0.writeInt(r9);     // Catch: Throwable -> L16
                if (this.mRemote.transact(25, r0, null, 1) == false) goto L10;
            L14:
                r0.recycle();
                return;
            L10:
                if (Stub.getDefaultImpl() == null) goto L14;
                Stub.getDefaultImpl().notifyHttpConnectionResponseLarge(r6, r7, r8, r9);     // Catch: Throwable -> L16
                r0.recycle();
                return;
            L6:
                r0.writeInt(0);     // Catch: Throwable -> L16
            L16:
                th = move-exception;
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.YYRtGameProxy
            public void notifyNotDownloadFileRequest(int r6) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.YYRtGameProxy");     // Catch: Throwable -> L12
                r0.writeInt(r6);     // Catch: Throwable -> L12
                if (this.mRemote.transact(31, r0, null, 1) == false) goto L6;
            L10:
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().notifyNotDownloadFileRequest(r6);     // Catch: Throwable -> L12
                r0.recycle();
                return;
            L12:
                th = move-exception;
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.YYRtGameProxy
            public void notifyReceiveDataFromNetProxy(String r6, byte[] r7, byte[] r8) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.YYRtGameProxy");     // Catch: Throwable -> L12
                r0.writeString(r6);     // Catch: Throwable -> L12
                r0.writeByteArray(r7);     // Catch: Throwable -> L12
                r0.writeByteArray(r8);     // Catch: Throwable -> L12
                if (this.mRemote.transact(16, r0, null, 1) == false) goto L6;
            L10:
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().notifyReceiveDataFromNetProxy(r6, r7, r8);     // Catch: Throwable -> L12
                r0.recycle();
                return;
            L12:
                th = move-exception;
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.YYRtGameProxy
            public void notifyReceiveDataFromNetProxyLarge(String r6, byte[] r7, ParcelFileDescriptor r8) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.YYRtGameProxy");     // Catch: Throwable -> L16
                r0.writeString(r6);     // Catch: Throwable -> L16
                r0.writeByteArray(r7);     // Catch: Throwable -> L16
                if (r8 == null) goto L6;
                r0.writeInt(1);     // Catch: Throwable -> L16
                r8.writeToParcel(r0, 0);     // Catch: Throwable -> L16
            L8:
                if (this.mRemote.transact(17, r0, r1, 0) == false) goto L10;
            L14:
                r1.readException();     // Catch: Throwable -> L16
            L12:
                r1.recycle();
                r0.recycle();
                return;
            L10:
                if (Stub.getDefaultImpl() == null) goto L14;
                Stub.getDefaultImpl().notifyReceiveDataFromNetProxyLarge(r6, r7, r8);     // Catch: Throwable -> L16
                goto L12
            L6:
                r0.writeInt(0);     // Catch: Throwable -> L16
            L16:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.YYRtGameProxy
            public void notifyWebSocketOnBinaryMessage(byte[] r6, int r7) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.YYRtGameProxy");     // Catch: Throwable -> L12
                r0.writeByteArray(r6);     // Catch: Throwable -> L12
                r0.writeInt(r7);     // Catch: Throwable -> L12
                if (this.mRemote.transact(20, r0, null, 1) == false) goto L6;
            L10:
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().notifyWebSocketOnBinaryMessage(r6, r7);     // Catch: Throwable -> L12
                r0.recycle();
                return;
            L12:
                th = move-exception;
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.YYRtGameProxy
            public void notifyWebSocketOnBinaryMessageLarge(ParcelFileDescriptor r6, int r7) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.YYRtGameProxy");     // Catch: Throwable -> L16
                if (r6 == null) goto L6;
                r0.writeInt(1);     // Catch: Throwable -> L16
                r6.writeToParcel(r0, 0);     // Catch: Throwable -> L16
            L7:
                r0.writeInt(r7);     // Catch: Throwable -> L16
                if (this.mRemote.transact(21, r0, r1, 0) == false) goto L10;
            L14:
                r1.readException();     // Catch: Throwable -> L16
            L12:
                r1.recycle();
                r0.recycle();
                return;
            L10:
                if (Stub.getDefaultImpl() == null) goto L14;
                Stub.getDefaultImpl().notifyWebSocketOnBinaryMessageLarge(r6, r7);     // Catch: Throwable -> L16
                goto L12
            L6:
                r0.writeInt(0);     // Catch: Throwable -> L16
            L16:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.YYRtGameProxy
            public void notifyWebSocketOnClose(String r6, int r7) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.YYRtGameProxy");     // Catch: Throwable -> L12
                r0.writeString(r6);     // Catch: Throwable -> L12
                r0.writeInt(r7);     // Catch: Throwable -> L12
                if (this.mRemote.transact(23, r0, null, 1) == false) goto L6;
            L10:
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().notifyWebSocketOnClose(r6, r7);     // Catch: Throwable -> L12
                r0.recycle();
                return;
            L12:
                th = move-exception;
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.YYRtGameProxy
            public void notifyWebSocketOnError(String r6, int r7) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.YYRtGameProxy");     // Catch: Throwable -> L12
                r0.writeString(r6);     // Catch: Throwable -> L12
                r0.writeInt(r7);     // Catch: Throwable -> L12
                if (this.mRemote.transact(22, r0, null, 1) == false) goto L6;
            L10:
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().notifyWebSocketOnError(r6, r7);     // Catch: Throwable -> L12
                r0.recycle();
                return;
            L12:
                th = move-exception;
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.YYRtGameProxy
            public void notifyWebSocketOnOpen(String r6, int r7) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.YYRtGameProxy");     // Catch: Throwable -> L12
                r0.writeString(r6);     // Catch: Throwable -> L12
                r0.writeInt(r7);     // Catch: Throwable -> L12
                if (this.mRemote.transact(18, r0, null, 1) == false) goto L6;
            L10:
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().notifyWebSocketOnOpen(r6, r7);     // Catch: Throwable -> L12
                r0.recycle();
                return;
            L12:
                th = move-exception;
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.YYRtGameProxy
            public void notifyWebSocketOnStringMessage(String r6, int r7) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.YYRtGameProxy");     // Catch: Throwable -> L12
                r0.writeString(r6);     // Catch: Throwable -> L12
                r0.writeInt(r7);     // Catch: Throwable -> L12
                if (this.mRemote.transact(19, r0, null, 1) == false) goto L6;
            L10:
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().notifyWebSocketOnStringMessage(r6, r7);     // Catch: Throwable -> L12
                r0.recycle();
                return;
            L12:
                th = move-exception;
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.YYRtGameProxy
            public void onDestroy() throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.YYRtGameProxy");     // Catch: Throwable -> L12
                if (this.mRemote.transact(5, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().onDestroy();     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.YYRtGameProxy
            public void onPause() throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.YYRtGameProxy");     // Catch: Throwable -> L12
                if (this.mRemote.transact(4, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().onPause();     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.YYRtGameProxy
            public void onResume() throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.YYRtGameProxy");     // Catch: Throwable -> L12
                if (this.mRemote.transact(3, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().onResume();     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.YYRtGameProxy
            public void onSurfaceChange(Surface r6, int r7, int r8, int r9) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.YYRtGameProxy");     // Catch: Throwable -> L16
                if (r6 == null) goto L6;
                r0.writeInt(1);     // Catch: Throwable -> L16
                r6.writeToParcel(r0, 0);     // Catch: Throwable -> L16
            L7:
                r0.writeInt(r7);     // Catch: Throwable -> L16
                r0.writeInt(r8);     // Catch: Throwable -> L16
                r0.writeInt(r9);     // Catch: Throwable -> L16
                if (this.mRemote.transact(7, r0, r1, 0) == false) goto L10;
            L14:
                r1.readException();     // Catch: Throwable -> L16
            L12:
                r1.recycle();
                r0.recycle();
                return;
            L10:
                if (Stub.getDefaultImpl() == null) goto L14;
                Stub.getDefaultImpl().onSurfaceChange(r6, r7, r8, r9);     // Catch: Throwable -> L16
                goto L12
            L6:
                r0.writeInt(0);     // Catch: Throwable -> L16
            L16:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.YYRtGameProxy
            public void onSurfaceCreate(Surface r6) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.YYRtGameProxy");     // Catch: Throwable -> L16
                if (r6 == null) goto L6;
                r0.writeInt(1);     // Catch: Throwable -> L16
                r6.writeToParcel(r0, 0);     // Catch: Throwable -> L16
            L8:
                if (this.mRemote.transact(6, r0, r1, 0) == false) goto L10;
            L14:
                r1.readException();     // Catch: Throwable -> L16
            L12:
                r1.recycle();
                r0.recycle();
                return;
            L10:
                if (Stub.getDefaultImpl() == null) goto L14;
                Stub.getDefaultImpl().onSurfaceCreate(r6);     // Catch: Throwable -> L16
                goto L12
            L6:
                r0.writeInt(0);     // Catch: Throwable -> L16
            L16:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.YYRtGameProxy
            public void onSurfaceDestroy(Surface r6) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.YYRtGameProxy");     // Catch: Throwable -> L16
                if (r6 == null) goto L6;
                r0.writeInt(1);     // Catch: Throwable -> L16
                r6.writeToParcel(r0, 0);     // Catch: Throwable -> L16
            L8:
                if (this.mRemote.transact(8, r0, r1, 0) == false) goto L10;
            L14:
                r1.readException();     // Catch: Throwable -> L16
            L12:
                r1.recycle();
                r0.recycle();
                return;
            L10:
                if (Stub.getDefaultImpl() == null) goto L14;
                Stub.getDefaultImpl().onSurfaceDestroy(r6);     // Catch: Throwable -> L16
                goto L12
            L6:
                r0.writeInt(0);     // Catch: Throwable -> L16
            L16:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.YYRtGameProxy
            public void sendMessage(String r6, Map r7, int r8) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.YYRtGameProxy");     // Catch: Throwable -> L12
                r0.writeString(r6);     // Catch: Throwable -> L12
                r0.writeMap(r7);     // Catch: Throwable -> L12
                r0.writeInt(r8);     // Catch: Throwable -> L12
                if (this.mRemote.transact(15, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L12
            L8:
                r1.recycle();
                r0.recycle();
                return;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                Stub.getDefaultImpl().sendMessage(r6, r7, r8);     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.YYRtGameProxy
            public void setJsDebugInfoListener(JsDebugInfoListener r6) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.YYRtGameProxy");     // Catch: Throwable -> L16
                if (r6 == null) goto L6;
                IBinder r2 = r6.asBinder();     // Catch: Throwable -> L16
            L7:
                r0.writeStrongBinder(r2);     // Catch: Throwable -> L16
                if (this.mRemote.transact(36, r0, r1, 0) == false) goto L10;
            L14:
                r1.readException();     // Catch: Throwable -> L16
            L12:
                r1.recycle();
                r0.recycle();
                return;
            L10:
                if (Stub.getDefaultImpl() == null) goto L14;
                Stub.getDefaultImpl().setJsDebugInfoListener(r6);     // Catch: Throwable -> L16
                goto L12
            L6:
                r2 = null;
            L16:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // org.cocos2dx.lib.YYRtGameProxy
            public boolean startGame(Map r6) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("org.cocos2dx.lib.YYRtGameProxy");     // Catch: Throwable -> L15
                r0.writeMap(r6);     // Catch: Throwable -> L15
                boolean r4 = false;
                if (this.mRemote.transact(2, r0, r1, 0) == false) goto L6;
            L10:
                r1.readException();     // Catch: Throwable -> L15
                if (r1.readInt() == 0) goto L13;
                r4 = true;
            L13:
                r1.recycle();
                r0.recycle();
                return r4;
            L6:
                if (Stub.getDefaultImpl() == null) goto L10;
                boolean r7 = Stub.getDefaultImpl().startGame(r6);     // Catch: Throwable -> L15
                r1.recycle();
                r0.recycle();
                return r7;
            L15:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }
        }

        public Stub() {
            attachInterface(this, "org.cocos2dx.lib.YYRtGameProxy");
        }

        public static YYRtGameProxy asInterface(IBinder r2) {
            if (r2 != null) goto L5;
            return null;
        L5:
            IInterface r0 = r2.queryLocalInterface("org.cocos2dx.lib.YYRtGameProxy");
            if (r0 == null) goto L12;
            if ((r0 instanceof YYRtGameProxy) == false) goto L12;
            return (YYRtGameProxy) r0;
        L12:
            return new Proxy(r2);
        }

        public static YYRtGameProxy getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static boolean setDefaultImpl(YYRtGameProxy r1) {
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
            if (r4 == 1598968902) goto L111;
            Surface r2 = null;
            IBinder r3 = null;
            IBinder r8 = null;
            ParcelFileDescriptor r9 = null;
            ParcelFileDescriptor r10 = null;
            ParcelFileDescriptor r11 = null;
            ParcelFileDescriptor r12 = null;
            Surface r13 = null;
            Surface r14 = null;
            switch(r4) {
                case 1: goto L109;
                case 2: goto L107;
                case 3: goto L105;
                case 4: goto L103;
                case 5: goto L101;
                case 6: goto L96;
                case 7: goto L91;
                case 8: goto L86;
                case 9: goto L84;
                case 10: goto L82;
                case 11: goto L80;
                case 12: goto L78;
                case 13: goto L76;
                case 14: goto L74;
                case 15: goto L72;
                case 16: goto L70;
                case 17: goto L65;
                case 18: goto L63;
                case 19: goto L61;
                case 20: goto L59;
                case 21: goto L54;
                case 22: goto L52;
                case 23: goto L50;
                case 24: goto L48;
                case 25: goto L43;
                case 26: goto L41;
                case 27: goto L35;
                case 28: goto L33;
                case 29: goto L31;
                case 30: goto L26;
                case 31: goto L24;
                case 32: goto L22;
                case 33: goto L20;
                case 34: goto L15;
                case 35: goto L10;
                case 36: goto L8;
                default: goto L7;
            };
        L8:
            r5.enforceInterface("org.cocos2dx.lib.YYRtGameProxy");
            setJsDebugInfoListener(JsDebugInfoListener.Stub.asInterface(r5.readStrongBinder()));
            r6.writeNoException();
            return true;
        L10:
            r5.enforceInterface("org.cocos2dx.lib.YYRtGameProxy");
            JsEditBoxEventCallback r15 = initJsEditBoxEvent(JsEditBoxEventListener.Stub.asInterface(r5.readStrongBinder()));
            r6.writeNoException();
            if (r15 == null) goto L13;
            r3 = r15.asBinder();
        L13:
            r6.writeStrongBinder(r3);
            return true;
        L15:
            r5.enforceInterface("org.cocos2dx.lib.YYRtGameProxy");
            LuaEditBoxEventCallback r16 = initLuaEditBoxEvent(LuaEditBoxEventListener.Stub.asInterface(r5.readStrongBinder()));
            r6.writeNoException();
            if (r16 == null) goto L18;
            r8 = r16.asBinder();
        L18:
            r6.writeStrongBinder(r8);
            return true;
        L20:
            r5.enforceInterface("org.cocos2dx.lib.YYRtGameProxy");
            addGameResource(r5.readString());
            r6.writeNoException();
            return true;
        L22:
            r5.enforceInterface("org.cocos2dx.lib.YYRtGameProxy");
            evalString(r5.readString());
            r6.writeNoException();
            return true;
        L24:
            r5.enforceInterface("org.cocos2dx.lib.YYRtGameProxy");
            notifyNotDownloadFileRequest(r5.readInt());
            return true;
        L26:
            r5.enforceInterface("org.cocos2dx.lib.YYRtGameProxy");
            int r17 = r5.readInt();
            int r18 = r5.readInt();
            if (r5.readInt() == 0) goto L29;
            r9 = (ParcelFileDescriptor) ParcelFileDescriptor.CREATOR.createFromParcel(r5);
        L29:
            notifyDownloadFileProgressLarge(r17, r18, r9, r5.readInt());
            r6.writeNoException();
            return true;
        L31:
            r5.enforceInterface("org.cocos2dx.lib.YYRtGameProxy");
            notifyDownloadFileProgress(r5.readInt(), r5.readInt(), r5.createByteArray(), r5.readInt());
            return true;
        L33:
            r5.enforceInterface("org.cocos2dx.lib.YYRtGameProxy");
            notifyDownloadFileFailure(r5.readInt());
            return true;
        L35:
            r5.enforceInterface("org.cocos2dx.lib.YYRtGameProxy");
            String r19 = r5.readString();
            if (r5.readInt() == 0) goto L38;
            boolean r20 = true;
        L39:
            notifyDownloadFileSuccess(r19, r20, r5.readInt());
            return true;
        L38:
            r20 = false;
            goto L39
        L41:
            r5.enforceInterface("org.cocos2dx.lib.YYRtGameProxy");
            notifyHttpConnectionFailure(r5.readString(), r5.readInt());
            return true;
        L43:
            r5.enforceInterface("org.cocos2dx.lib.YYRtGameProxy");
            int r21 = r5.readInt();
            String r22 = r5.readString();
            if (r5.readInt() == 0) goto L46;
            r10 = (ParcelFileDescriptor) ParcelFileDescriptor.CREATOR.createFromParcel(r5);
        L46:
            notifyHttpConnectionResponseLarge(r21, r22, r10, r5.readInt());
            return true;
        L48:
            r5.enforceInterface("org.cocos2dx.lib.YYRtGameProxy");
            notifyHttpConnectionResponse(r5.readInt(), r5.readString(), r5.createByteArray(), r5.readInt());
            return true;
        L50:
            r5.enforceInterface("org.cocos2dx.lib.YYRtGameProxy");
            notifyWebSocketOnClose(r5.readString(), r5.readInt());
            return true;
        L52:
            r5.enforceInterface("org.cocos2dx.lib.YYRtGameProxy");
            notifyWebSocketOnError(r5.readString(), r5.readInt());
            return true;
        L54:
            r5.enforceInterface("org.cocos2dx.lib.YYRtGameProxy");
            if (r5.readInt() == 0) goto L57;
            r11 = (ParcelFileDescriptor) ParcelFileDescriptor.CREATOR.createFromParcel(r5);
        L57:
            notifyWebSocketOnBinaryMessageLarge(r11, r5.readInt());
            r6.writeNoException();
            return true;
        L59:
            r5.enforceInterface("org.cocos2dx.lib.YYRtGameProxy");
            notifyWebSocketOnBinaryMessage(r5.createByteArray(), r5.readInt());
            return true;
        L61:
            r5.enforceInterface("org.cocos2dx.lib.YYRtGameProxy");
            notifyWebSocketOnStringMessage(r5.readString(), r5.readInt());
            return true;
        L63:
            r5.enforceInterface("org.cocos2dx.lib.YYRtGameProxy");
            notifyWebSocketOnOpen(r5.readString(), r5.readInt());
            return true;
        L65:
            r5.enforceInterface("org.cocos2dx.lib.YYRtGameProxy");
            String r23 = r5.readString();
            byte[] r24 = r5.createByteArray();
            if (r5.readInt() == 0) goto L68;
            r12 = (ParcelFileDescriptor) ParcelFileDescriptor.CREATOR.createFromParcel(r5);
        L68:
            notifyReceiveDataFromNetProxyLarge(r23, r24, r12);
            r6.writeNoException();
            return true;
        L70:
            r5.enforceInterface("org.cocos2dx.lib.YYRtGameProxy");
            notifyReceiveDataFromNetProxy(r5.readString(), r5.createByteArray(), r5.createByteArray());
            return true;
        L72:
            r5.enforceInterface("org.cocos2dx.lib.YYRtGameProxy");
            sendMessage(r5.readString(), r5.readHashMap(getClass().getClassLoader()), r5.readInt());
            r6.writeNoException();
            return true;
        L74:
            r5.enforceInterface("org.cocos2dx.lib.YYRtGameProxy");
            handleKeyUp(r5.readInt());
            r6.writeNoException();
            return true;
        L76:
            r5.enforceInterface("org.cocos2dx.lib.YYRtGameProxy");
            handleKeyDown(r5.readInt());
            r6.writeNoException();
            return true;
        L78:
            r5.enforceInterface("org.cocos2dx.lib.YYRtGameProxy");
            handleActionCancel(r5.createIntArray(), r5.createFloatArray(), r5.createFloatArray());
            r6.writeNoException();
            return true;
        L80:
            r5.enforceInterface("org.cocos2dx.lib.YYRtGameProxy");
            handleActionUp(r5.readInt(), r5.readFloat(), r5.readFloat());
            r6.writeNoException();
            return true;
        L82:
            r5.enforceInterface("org.cocos2dx.lib.YYRtGameProxy");
            handleActionMove(r5.createIntArray(), r5.createFloatArray(), r5.createFloatArray());
            r6.writeNoException();
            return true;
        L84:
            r5.enforceInterface("org.cocos2dx.lib.YYRtGameProxy");
            handleActionDown(r5.readInt(), r5.readFloat(), r5.readFloat());
            r6.writeNoException();
            return true;
        L86:
            r5.enforceInterface("org.cocos2dx.lib.YYRtGameProxy");
            if (r5.readInt() == 0) goto L89;
            r13 = (Surface) Surface.CREATOR.createFromParcel(r5);
        L89:
            onSurfaceDestroy(r13);
            r6.writeNoException();
            return true;
        L91:
            r5.enforceInterface("org.cocos2dx.lib.YYRtGameProxy");
            if (r5.readInt() == 0) goto L94;
            r14 = (Surface) Surface.CREATOR.createFromParcel(r5);
        L94:
            onSurfaceChange(r14, r5.readInt(), r5.readInt(), r5.readInt());
            r6.writeNoException();
            return true;
        L96:
            r5.enforceInterface("org.cocos2dx.lib.YYRtGameProxy");
            if (r5.readInt() == 0) goto L99;
            r2 = (Surface) Surface.CREATOR.createFromParcel(r5);
        L99:
            onSurfaceCreate(r2);
            r6.writeNoException();
            return true;
        L101:
            r5.enforceInterface("org.cocos2dx.lib.YYRtGameProxy");
            onDestroy();
            r6.writeNoException();
            return true;
        L103:
            r5.enforceInterface("org.cocos2dx.lib.YYRtGameProxy");
            onPause();
            r6.writeNoException();
            return true;
        L105:
            r5.enforceInterface("org.cocos2dx.lib.YYRtGameProxy");
            onResume();
            r6.writeNoException();
            return true;
        L107:
            r5.enforceInterface("org.cocos2dx.lib.YYRtGameProxy");
            boolean r25 = startGame(r5.readHashMap(getClass().getClassLoader()));
            r6.writeNoException();
            r6.writeInt(r25 ? 1 : 0);
            return true;
        L109:
            r5.enforceInterface("org.cocos2dx.lib.YYRtGameProxy");
            init(r5.readHashMap(getClass().getClassLoader()), r5.readInt(), YYRtGameCallback.Stub.asInterface(r5.readStrongBinder()));
            r6.writeNoException();
            return true;
        L7:
            return super.onTransact(r4, r5, r6, r7);
        L111:
            r6.writeString("org.cocos2dx.lib.YYRtGameProxy");
            return true;
        }
    }

    void addGameResource(String r1) throws RemoteException;

    void evalString(String r1) throws RemoteException;

    void handleActionCancel(int[] r1, float[] r2, float[] r3) throws RemoteException;

    void handleActionDown(int r1, float r2, float r3) throws RemoteException;

    void handleActionMove(int[] r1, float[] r2, float[] r3) throws RemoteException;

    void handleActionUp(int r1, float r2, float r3) throws RemoteException;

    void handleKeyDown(int r1) throws RemoteException;

    void handleKeyUp(int r1) throws RemoteException;

    void init(Map r1, int r2, YYRtGameCallback r3) throws RemoteException;

    JsEditBoxEventCallback initJsEditBoxEvent(JsEditBoxEventListener r1) throws RemoteException;

    LuaEditBoxEventCallback initLuaEditBoxEvent(LuaEditBoxEventListener r1) throws RemoteException;

    void notifyDownloadFileFailure(int r1) throws RemoteException;

    void notifyDownloadFileProgress(int r1, int r2, byte[] r3, int r4) throws RemoteException;

    void notifyDownloadFileProgressLarge(int r1, int r2, ParcelFileDescriptor r3, int r4) throws RemoteException;

    void notifyDownloadFileSuccess(String r1, boolean r2, int r3) throws RemoteException;

    void notifyHttpConnectionFailure(String r1, int r2) throws RemoteException;

    void notifyHttpConnectionResponse(int r1, String r2, byte[] r3, int r4) throws RemoteException;

    void notifyHttpConnectionResponseLarge(int r1, String r2, ParcelFileDescriptor r3, int r4) throws RemoteException;

    void notifyNotDownloadFileRequest(int r1) throws RemoteException;

    void notifyReceiveDataFromNetProxy(String r1, byte[] r2, byte[] r3) throws RemoteException;

    void notifyReceiveDataFromNetProxyLarge(String r1, byte[] r2, ParcelFileDescriptor r3) throws RemoteException;

    void notifyWebSocketOnBinaryMessage(byte[] r1, int r2) throws RemoteException;

    void notifyWebSocketOnBinaryMessageLarge(ParcelFileDescriptor r1, int r2) throws RemoteException;

    void notifyWebSocketOnClose(String r1, int r2) throws RemoteException;

    void notifyWebSocketOnError(String r1, int r2) throws RemoteException;

    void notifyWebSocketOnOpen(String r1, int r2) throws RemoteException;

    void notifyWebSocketOnStringMessage(String r1, int r2) throws RemoteException;

    void onDestroy() throws RemoteException;

    void onPause() throws RemoteException;

    void onResume() throws RemoteException;

    void onSurfaceChange(Surface r1, int r2, int r3, int r4) throws RemoteException;

    void onSurfaceCreate(Surface r1) throws RemoteException;

    void onSurfaceDestroy(Surface r1) throws RemoteException;

    void sendMessage(String r1, Map r2, int r3) throws RemoteException;

    void setJsDebugInfoListener(JsDebugInfoListener r1) throws RemoteException;

    boolean startGame(Map r1) throws RemoteException;
}
