package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5n, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class AsyncTaskC30705n extends AsyncTask<C30725p, Void, Drawable> {
    public static byte[] A03;
    public static String[] A04;
    public final InterfaceC30715o A00;
    public final C3780Yn A01;
    public final boolean A02;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private final Drawable A00(C30725p... r10) {
        if (KL.A02(this) == false) goto L6;
        return null;
    L6:
        if (r10 != null) goto L24;
    L21:
        return null;
    L24:
    L18:
        th = move-exception;
        KL.A00(th, this);
        return null;
    L8:
        if (r10.length < 1) goto L21;
        String r2 = r10[0].A01;     // Catch: Throwable -> L18
        String r7 = r10[0].A00;     // Catch: Throwable -> L18
        Bitmap r5 = null;
        r5 = new C30856c(this.A01).A0N(r2, -1, -1);     // Catch: Throwable -> L12
    L14:
        if (r5 == null) goto L17;
        return V2.A05(this.A01, r5, this.A02, r7);
    L17:
        return null;
    L12:
        th = move-exception;
        this.A01.A07().A9a(A01(0, 7, 42), C8A.A1V, new C8B(th));     // Catch: Throwable -> L18
        goto L14
    }

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A03, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 118);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A03 = new byte[]{59, 57, 50, 57, 46, 53, Utf8.REPLACEMENT_BYTE};
    }

    static {
        A04 = new String[]{"1BJo9noXfKND6AuvSNdcB1V3GCwIAiOG", "Zj7TA2K", "dGMOiNue98uIHvh7voSV0LAZFWXYzfEv", "CcnxrNYo5kyWzKS3XGCDqe4PQiCtH", "knheqnusZFI0swerek9wKwEDBcdWqhKt", "XjDOSOe9Ixcmw73z7hfuGI1aFjWKj", "M2ugdIZCKbhB2vBaVocVLhBvD0BsDTY5", "metH7Y2aXkNKgtpuuGKiPWqQd6SU"};
        A02();
    }

    public AsyncTaskC30705n(C3780Yn r1, InterfaceC30715o r2, boolean r3) {
        this.A01 = r1;
        this.A00 = r2;
        this.A02 = r3;
    }

    public /* synthetic */ AsyncTaskC30705n(C3780Yn r1, InterfaceC30715o r2, boolean r3, Z9 r4) {
        this(r1, r2, r3);
    }

    private final void A03(Drawable drawable) {
        if (KL.A02(this) == false) goto L11;
        return;
    L11:
        this.A00.ABi(drawable);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        KL.A00(th, this);
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ Drawable doInBackground(C30725p[] r4) {
        if (KL.A02(this) == false) goto L11;
        return null;
    L11:
        return A00(r4);
    L8:
        th = move-exception;
        KL.A00(th, this);
        return null;
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ void onPostExecute(Drawable r4) {
        if (KL.A02(this) == false) goto L15;
        return;
    L15:
        A03(r4);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        KL.A00(th, this);
        String[] r2 = A04;
        String r1 = r2[0];
        String r3 = r2[4];
        if (r1.charAt(5) != r3.charAt(5)) goto L12;
        String[] r5 = A04;
        r5[1] = "H4qVqfS";
        r5[7] = "3NPSPTmKkS9byZNXvPXu57LevjUG";
        return;
    L12:
        throw new RuntimeException();
    }
}
