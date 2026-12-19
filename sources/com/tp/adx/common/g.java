package com.tp.adx.common;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes4.dex */
public interface g extends IInterface {

    public static abstract class a extends Binder implements g {
        public static final /* synthetic */ int a = 0;

        /* JADX INFO: renamed from: com.tp.adx.common.g$a$a, reason: collision with other inner class name */
        public static class C0637a implements g {
            public IBinder a;

            public C0637a(IBinder r1) {
                this.a = r1;
            }

            @Override // com.tp.adx.common.g
            public boolean a() {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");     // Catch: Throwable -> L8
                boolean r4 = false;
                this.a.transact(2, r0, r1, 0);     // Catch: Throwable -> L8
                r1.readException();     // Catch: Throwable -> L8
                if (r1.readInt() == 0) goto L6;
                r4 = true;
            L6:
                r1.recycle();
                r0.recycle();
                return r4;
            L8:
                th = move-exception;
                r1.recycle();
                r0.recycle();
                throw th;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.a;
            }

            @Override // com.tp.adx.common.g
            public String b() {
                Parcel r0 = Parcel.obtain();
                Parcel r1 = Parcel.obtain();
                r0.writeInterfaceToken("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");     // Catch: Throwable -> L6
                this.a.transact(1, r0, r1, 0);     // Catch: Throwable -> L6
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
        }
    }

    boolean a();

    String b();
}
