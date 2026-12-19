package android.support.v4.os;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
@RestrictTo
public class ResultReceiver implements Parcelable {
    public static final Parcelable.Creator<ResultReceiver> CREATOR = null;
    final Handler mHandler;
    final boolean mLocal;
    android.support.v4.os.a mReceiver;

    class a implements Parcelable.Creator<ResultReceiver> {
        a() {
        }

        public ResultReceiver a(Parcel r2) {
            return new ResultReceiver(r2);
        }

        public ResultReceiver[] b(int r1) {
            return new ResultReceiver[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ ResultReceiver createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ ResultReceiver[] newArray(int r1) {
            return b(r1);
        }
    }

    class b extends android.support.v4.os.a.AbstractBinderC0017a {
        final /* synthetic */ ResultReceiver a;

        b(ResultReceiver r1) {
            this.a = r1;
        }

        @Override // android.support.v4.os.a
        public void n(int r4, Bundle r5) {
            ResultReceiver r0 = this.a;
            Handler r1 = r0.mHandler;
            if (r1 == null) goto L5;
            r1.post(new c(r0, r4, r5));
            return;
        L5:
            r0.onReceiveResult(r4, r5);
        }
    }

    class c implements Runnable {
        final int a;
        final Bundle b;
        final /* synthetic */ ResultReceiver c;

        c(ResultReceiver r1, int r2, Bundle r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.c.onReceiveResult(this.a, this.b);
        }
    }

    static {
        CREATOR = new a();
    }

    public ResultReceiver(Handler r2) {
        this.mLocal = true;
        this.mHandler = r2;
    }

    ResultReceiver(Parcel r1) {
        this.mReceiver = android.support.v4.os.a.AbstractBinderC0017a.Z(r1.readStrongBinder());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    protected void onReceiveResult(int r1, Bundle r2) {
    }

    public void send(int r3, Bundle r4) {
        if (this.mLocal == false) goto L9;
        Handler r0 = this.mHandler;
        if (r0 == null) goto L7;
        r0.post(new c(this, r3, r4));
        return;
    L7:
        onReceiveResult(r3, r4);
        return;
    L9:
        android.support.v4.os.a r1 = this.mReceiver;
        if (r1 == null) goto L17;
        r1.n(r3, r4);     // Catch: RemoteException -> L13
        return;
    L18:
        return;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel r1, int r2) {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.mReceiver != null) goto L6;
        this.mReceiver = new b(this);     // Catch: Throwable -> L9
    L6:
        r1.writeStrongBinder(this.mReceiver.asBinder());     // Catch: Throwable -> L9
        monitor-exit(this);     // Catch: Throwable -> L9
    }
}
