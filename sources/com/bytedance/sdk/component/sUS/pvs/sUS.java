package com.bytedance.sdk.component.sUS.pvs;

import android.content.ContentValues;
import android.net.Uri;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface sUS extends IInterface {

    public static abstract class pvs extends Binder implements sUS {

        /* JADX INFO: renamed from: com.bytedance.sdk.component.sUS.pvs.sUS$pvs$pvs, reason: collision with other inner class name */
        private static class C0218pvs implements sUS {
            public static sUS pvs;
            private IBinder icD;

            C0218pvs(IBinder r1) {
                this.icD = r1;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.icD;
            }

            @Override // com.bytedance.sdk.component.sUS.pvs.sUS
            public int pvs(Uri r6, ContentValues r7, String r8, String[] r9) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("com.bytedance.sdk.component.log.impl.IListenerEventManager");     // Catch: Throwable -> L20
                if (r6 == null) goto L6;
                r0.writeInt(1);     // Catch: Throwable -> L20
                r6.writeToParcel(r0, 0);     // Catch: Throwable -> L20
            L7:
                if (r7 == null) goto L9;
                r0.writeInt(1);     // Catch: Throwable -> L20
                r7.writeToParcel(r0, 0);     // Catch: Throwable -> L20
            L10:
                r0.writeString(r8);     // Catch: Throwable -> L20
                r0.writeStringArray(r9);     // Catch: Throwable -> L20
                if (this.icD.transact(5, r0, r1, 0) == false) goto L13;
            L17:
                r1.readException();     // Catch: Throwable -> L20
                int r10 = r1.readInt();     // Catch: Throwable -> L20
                r1.recycle();
                r0.recycle();
                return r10;
            L13:
                if (pvs.pvs() == null) goto L17;
                int r11 = pvs.pvs().pvs(r6, r7, r8, r9);     // Catch: Throwable -> L20
                r1.recycle();
                r0.recycle();
                return r11;
            L9:
                r0.writeInt(0);     // Catch: Throwable -> L20
                goto L10
            L6:
                r0.writeInt(0);     // Catch: Throwable -> L20
            L20:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // com.bytedance.sdk.component.sUS.pvs.sUS
            public int pvs(Uri r6, String r7, String[] r8) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("com.bytedance.sdk.component.log.impl.IListenerEventManager");     // Catch: Throwable -> L17
                if (r6 == null) goto L6;
                r0.writeInt(1);     // Catch: Throwable -> L17
                r6.writeToParcel(r0, 0);     // Catch: Throwable -> L17
            L7:
                r0.writeString(r7);     // Catch: Throwable -> L17
                r0.writeStringArray(r8);     // Catch: Throwable -> L17
                if (this.icD.transact(4, r0, r1, 0) == false) goto L10;
            L14:
                r1.readException();     // Catch: Throwable -> L17
                int r9 = r1.readInt();     // Catch: Throwable -> L17
                r1.recycle();
                r0.recycle();
                return r9;
            L10:
                if (pvs.pvs() == null) goto L14;
                int r10 = pvs.pvs().pvs(r6, r7, r8);     // Catch: Throwable -> L17
                r1.recycle();
                r0.recycle();
                return r10;
            L6:
                r0.writeInt(0);     // Catch: Throwable -> L17
            L17:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // com.bytedance.sdk.component.sUS.pvs.sUS
            public String pvs(Uri r6) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("com.bytedance.sdk.component.log.impl.IListenerEventManager");     // Catch: Throwable -> L17
                if (r6 == null) goto L6;
                r0.writeInt(1);     // Catch: Throwable -> L17
                r6.writeToParcel(r0, 0);     // Catch: Throwable -> L17
            L8:
                if (this.icD.transact(2, r0, r1, 0) == false) goto L10;
            L14:
                r1.readException();     // Catch: Throwable -> L17
                String r7 = r1.readString();     // Catch: Throwable -> L17
                r1.recycle();
                r0.recycle();
                return r7;
            L10:
                if (pvs.pvs() == null) goto L14;
                String r8 = pvs.pvs().pvs(r6);     // Catch: Throwable -> L17
                r1.recycle();
                r0.recycle();
                return r8;
            L6:
                r0.writeInt(0);     // Catch: Throwable -> L17
            L17:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // com.bytedance.sdk.component.sUS.pvs.sUS
            public String pvs(Uri r6, ContentValues r7) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("com.bytedance.sdk.component.log.impl.IListenerEventManager");     // Catch: Throwable -> L20
                if (r6 == null) goto L6;
                r0.writeInt(1);     // Catch: Throwable -> L20
                r6.writeToParcel(r0, 0);     // Catch: Throwable -> L20
            L7:
                if (r7 == null) goto L9;
                r0.writeInt(1);     // Catch: Throwable -> L20
                r7.writeToParcel(r0, 0);     // Catch: Throwable -> L20
            L11:
                if (this.icD.transact(3, r0, r1, 0) == false) goto L13;
            L17:
                r1.readException();     // Catch: Throwable -> L20
                String r8 = r1.readString();     // Catch: Throwable -> L20
                r1.recycle();
                r0.recycle();
                return r8;
            L13:
                if (pvs.pvs() == null) goto L17;
                String r9 = pvs.pvs().pvs(r6, r7);     // Catch: Throwable -> L20
                r1.recycle();
                r0.recycle();
                return r9;
            L9:
                r0.writeInt(0);     // Catch: Throwable -> L20
                goto L11
            L6:
                r0.writeInt(0);     // Catch: Throwable -> L20
            L20:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // com.bytedance.sdk.component.sUS.pvs.sUS
            public Map pvs(Uri r10, String[] r11, String r12, String[] r13, String r14) throws RemoteException {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("com.bytedance.sdk.component.log.impl.IListenerEventManager");     // Catch: Throwable -> L17
                if (r10 == null) goto L6;
                r0.writeInt(1);     // Catch: Throwable -> L17
                r10.writeToParcel(r0, 0);     // Catch: Throwable -> L17
            L7:
                r0.writeStringArray(r11);     // Catch: Throwable -> L17
                r0.writeString(r12);     // Catch: Throwable -> L17
                r0.writeStringArray(r13);     // Catch: Throwable -> L17
                r0.writeString(r14);     // Catch: Throwable -> L17
                if (this.icD.transact(1, r0, r1, 0) == false) goto L10;
            L14:
                r1.readException();     // Catch: Throwable -> L17
                HashMap r15 = r1.readHashMap(getClass().getClassLoader());     // Catch: Throwable -> L17
                r1.recycle();
                r0.recycle();
                return r15;
            L10:
                if (pvs.pvs() == null) goto L14;
                Map r16 = pvs.pvs().pvs(r10, r11, r12, r13, r14);     // Catch: Throwable -> L17
                r1.recycle();
                r0.recycle();
                return r16;
            L6:
                r0.writeInt(0);     // Catch: Throwable -> L17
            L17:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }
        }

        public pvs() {
            attachInterface(this, "com.bytedance.sdk.component.log.impl.IListenerEventManager");
        }

        public static sUS pvs() {
            return C0218pvs.pvs;
        }

        public static sUS pvs(IBinder r2) {
            if (r2 != null) goto L5;
            return null;
        L5:
            IInterface r0 = r2.queryLocalInterface("com.bytedance.sdk.component.log.impl.IListenerEventManager");
            if (r0 == null) goto L12;
            if ((r0 instanceof sUS) == false) goto L12;
            return (sUS) r0;
        L12:
            return new C0218pvs(r2);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int r9, Parcel r10, Parcel r11, int r12) throws RemoteException {
            Uri r0 = null;
            ContentValues r1 = null;
            Uri r2 = null;
            ContentValues r3 = null;
            Uri r4 = null;
            if (r9 != 1) goto L5;
            r10.enforceInterface("com.bytedance.sdk.component.log.impl.IListenerEventManager");
            if (r10.readInt() == 0) goto L49;
            r0 = (Uri) Uri.CREATOR.createFromParcel(r10);
        L49:
            Map r13 = pvs(r0, r10.createStringArray(), r10.readString(), r10.createStringArray(), r10.readString());
            r11.writeNoException();
            r11.writeMap(r13);
            return true;
        L5:
            if (r9 != 2) goto L7;
            r10.enforceInterface("com.bytedance.sdk.component.log.impl.IListenerEventManager");
            if (r10.readInt() == 0) goto L44;
            r4 = (Uri) Uri.CREATOR.createFromParcel(r10);
        L44:
            String r14 = pvs(r4);
            r11.writeNoException();
            r11.writeString(r14);
            return true;
        L7:
            if (r9 != 3) goto L9;
            r10.enforceInterface("com.bytedance.sdk.component.log.impl.IListenerEventManager");
            if (r10.readInt() == 0) goto L35;
            Uri r15 = (Uri) Uri.CREATOR.createFromParcel(r10);
        L37:
            if (r10.readInt() == 0) goto L39;
            r3 = (ContentValues) ContentValues.CREATOR.createFromParcel(r10);
        L39:
            String r16 = pvs(r15, r3);
            r11.writeNoException();
            r11.writeString(r16);
            return true;
        L35:
            r15 = null;
            goto L37
        L9:
            if (r9 != 4) goto L11;
            r10.enforceInterface("com.bytedance.sdk.component.log.impl.IListenerEventManager");
            if (r10.readInt() == 0) goto L30;
            r2 = (Uri) Uri.CREATOR.createFromParcel(r10);
        L30:
            int r17 = pvs(r2, r10.readString(), r10.createStringArray());
            r11.writeNoException();
            r11.writeInt(r17);
            return true;
        L11:
            if (r9 != 5) goto L13;
            r10.enforceInterface("com.bytedance.sdk.component.log.impl.IListenerEventManager");
            if (r10.readInt() == 0) goto L21;
            Uri r18 = (Uri) Uri.CREATOR.createFromParcel(r10);
        L23:
            if (r10.readInt() == 0) goto L25;
            r1 = (ContentValues) ContentValues.CREATOR.createFromParcel(r10);
        L25:
            int r19 = pvs(r18, r1, r10.readString(), r10.createStringArray());
            r11.writeNoException();
            r11.writeInt(r19);
            return true;
        L21:
            r18 = null;
            goto L23
        L13:
            if (r9 != 1598968902) goto L15;
            r11.writeString("com.bytedance.sdk.component.log.impl.IListenerEventManager");
            return true;
        L15:
            return super.onTransact(r9, r10, r11, r12);
        }
    }

    int pvs(Uri r1, ContentValues r2, String r3, String[] r4) throws RemoteException;

    int pvs(Uri r1, String r2, String[] r3) throws RemoteException;

    String pvs(Uri r1) throws RemoteException;

    String pvs(Uri r1, ContentValues r2) throws RemoteException;

    Map pvs(Uri r1, String[] r2, String r3, String[] r4, String r5) throws RemoteException;
}
