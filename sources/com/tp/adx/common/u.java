package com.tp.adx.common;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes4.dex */
public interface u extends IInterface {

    public static abstract class a extends Binder implements u {
        public static final /* synthetic */ int a = 0;

        /* JADX INFO: renamed from: com.tp.adx.common.u$a$a, reason: collision with other inner class name */
        public static class C0638a implements u {
            public IBinder a;

            public C0638a(IBinder r1) {
                this.a = r1;
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.a;
            }
        }
    }
}
