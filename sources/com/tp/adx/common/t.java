package com.tp.adx.common;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.Signature;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.SystemClock;
import android.text.TextUtils;
import com.inmobi.commons.core.configs.AdConfig;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes4.dex */
public final class t {
    public Context a;
    public u b;
    public ServiceConnection c;

    public class a implements ServiceConnection {
        public final /* synthetic */ t a;

        public a(t r1) {
            this.a = r1;
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName r4, IBinder r5) {
            t r6 = this.a;
            int r0 = u.a.a;
            u r1 = null;
            if (r5 != null) goto L16;
        L14:
            r6.b = r1;
            return;
        L16:
            IInterface r2 = r5.queryLocalInterface("com.heytap.openid.IOpenID");     // Catch: Throwable -> L12
            if (r2 != null) goto L8;
        L10:
            u r3 = new u.a.C0638a(r5);     // Catch: Throwable -> L12
        L11:
            r1 = r3;
            goto L14
        L8:
            if ((r2 instanceof u) == false) goto L10;
            r3 = (u) r2;     // Catch: Throwable -> L12
        L12:
            th = move-exception;
            th.printStackTrace();
            goto L14
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName r2) {
            this.a.b = null;
        }
    }

    public t(Context r2) {
        this.c = new a(this);
        this.a = r2;
    }

    public final String a(q r6) {
        String r2 = "";
        if (Looper.myLooper() != Looper.getMainLooper()) goto L5;
        return "";
    L5:
        Intent r0 = new Intent();
        r0.setComponent(new ComponentName("com.heytap.openid", "com.heytap.openid.IdentifyService"));
        r0.setAction("action.com.heytap.openid.OPEN_ID_SERVICE");
        if (this.a.bindService(r0, this.c, 1) == false) goto L16;
        SystemClock.sleep(3000);     // Catch: Throwable -> L10
    L13:
        if (this.b == null) goto L16;
        r2 = b("OUID");
        ((r.a) r6).a(r2, false);
    L10:
        th = move-exception;
        th.printStackTrace();
    L16:
        if (TextUtils.isEmpty(r2) == false) goto L18;
        ((r.a) r6).a.a.a("no oaid");
    L18:
        return r2;
    }

    public final String b(String r11) {
        String r0 = this.a.getPackageName();
        String r1 = null;
        Signature[] r2 = this.a.getPackageManager().getPackageInfo(r0, 64).signatures;     // Catch: Exception -> L5
    L8:
        if (r2 != null) goto L10;
    L21:
        String r3 = null;
    L22:
        u.a.C0638a r5 = (u.a.C0638a) this.b;
        r5.getClass();
        Parcel r6 = Parcel.obtain();
        Parcel r7 = Parcel.obtain();
        r6.writeInterfaceToken("com.heytap.openid.IOpenID");     // Catch: Throwable -> L25 Exception -> L27
        r6.writeString(r0);     // Catch: Throwable -> L25 Exception -> L27
        r6.writeString(r3);     // Catch: Throwable -> L25 Exception -> L27
        r6.writeString(r11);     // Catch: Throwable -> L25 Exception -> L27
        r5.a.transact(1, r6, r7, 0);     // Catch: Throwable -> L25 Exception -> L27
        r7.readException();     // Catch: Throwable -> L25 Exception -> L27
        r1 = r7.readString();     // Catch: Throwable -> L25 Exception -> L27
    L29:
        r6.recycle();
        r7.recycle();
        return r1;
    L25:
        th = move-exception;
        r6.recycle();
        r7.recycle();
        throw th;
    L27:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L25
        goto L29
    L10:
        if (r2.length <= 0) goto L21;
        byte[] r4 = r2[0].toByteArray();
        MessageDigest r8 = MessageDigest.getInstance("SHA1");     // Catch: Exception -> L19
        if (r8 == null) goto L21;
        byte[] r9 = r8.digest(r4);     // Catch: Exception -> L19
        StringBuilder r10 = new StringBuilder();     // Catch: Exception -> L19
        int r12 = r9.length;     // Catch: Exception -> L19
        int r13 = 0;
    L15:
        if (r13 >= r12) goto L17;
        r10.append(Integer.toHexString((r9[r13] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | 256).substring(1, 3));     // Catch: Exception -> L19
        r13 = r13 + 1;     // Catch: Exception -> L19
        goto L15
    L17:
        r3 = r10.toString();     // Catch: Exception -> L19
    L19:
        e = move-exception;
        e.printStackTrace();
    L5:
        e = move-exception;
        e.printStackTrace();
        r2 = null;
        goto L8
    }
}
