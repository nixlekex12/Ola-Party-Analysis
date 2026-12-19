package com.facebook.ads.redexgen.X;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ie, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ServiceConnectionC3366Ie implements ServiceConnection {
    public static byte[] A01;
    public static String[] A02;
    public final /* synthetic */ C3367If A00;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 126);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A01 = new byte[]{4, 22, 35, 39, 26, 20, 22, -47, 20, 32, 31, 31, 22, 20, 37, 22, 21, -23, -5, 8, 12, -1, -7, -5, -74, -6, -1, 9, -7, 5, 4, 4, -5, -7, 10, -5, -6};
    }

    static {
        A02 = new String[]{"gCE7yAWhZ11POJo", "8eM0H3liKB3nGBy13JLbaheObXzockOS", "SrGYKC1xYV5SoIQD7ZF53usJTscK0ftd", "oLip1OJDGHIgZvy2QUOX9qyG369fMg", "6uZfg75M38niEnOd8qY5oGvuLo0AhuLi", "uWwQwstOxxQOEnZtY9gGQbDlT6RzLRhG", "9XdBRAedcNLeI9uVxDe6AZ6PBdWknMtH", "4BOwR4x4EiTbHLOE844U0c6wT73UImO8"};
        A01();
    }

    public ServiceConnectionC3366Ie(C3367If r1) {
        this.A00 = r1;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName r6, IBinder r7) {
        C3367If.A09(this.A00, C8A.A1r, new C8B(A00(0, 17, 51)));
        C3367If.A0B(this.A00, true);
        C3367If.A03(this.A00, new Messenger(r7));
        Message r1 = Message.obtain(null, 1);
        r1.setData(C3367If.A01(this.A00));
        C3367If.A02(this.A00).send(r1);     // Catch: RemoteException -> L4
    L6:
        C3367If.A04(this.A00).unbindService(this);
        String[] r2 = A02;
        String r3 = r2[3];
        String r0 = r2[0];
        if (r3.length() == r0.length()) goto L11;
        String[] r4 = A02;
        r4[5] = "6rYpepdvoTPI6QzkC6GFRKhQTPWG03vn";
        r4[2] = "LXAj3j5RTtl8LiKDcCRVk7kWTLRj4LCr";
        return;
    L11:
        throw new RuntimeException();
    L4:
        e = move-exception;
        C3367If.A0A(this.A00, C8A.A1q, new C8B(e));
        goto L6
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName r6) {
        C3367If.A09(this.A00, C8A.A1s, new C8B(A00(17, 20, 24)));
        C3367If.A04(this.A00).unbindService(this);     // Catch: IllegalArgumentException -> L6
    L4:
        C3367If.A03(this.A00, null);
        C3367If.A0B(this.A00, false);
    }
}
