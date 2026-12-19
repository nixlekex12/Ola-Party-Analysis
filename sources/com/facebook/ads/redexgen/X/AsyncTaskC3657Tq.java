package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Tq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class AsyncTaskC3657Tq extends AsyncTask<String, Void, Bitmap[]> implements InterfaceC31047b {
    public static byte[] A0A;
    public static String[] A0B;
    public int A00;
    public int A01;
    public InterfaceC3492Nh A02;
    public boolean A03;
    public final int A04;
    public final int A05;
    public final WeakReference<C3490Nf> A06;
    public final WeakReference<C3780Yn> A07;
    public final WeakReference<ImageView> A08;
    public final WeakReference<ViewGroup> A09;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0A, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 48);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A0A = new byte[]{-89, -91, -82, -91, -78, -87, -93};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 15 out of bounds for length 14
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private final Bitmap[] A03(String... r13) {
        if (KL.A02(this) == false) goto L22;
        return null;
    L22:
        String r4 = r13[0];     // Catch: Throwable -> L19
        Bitmap r7 = null;
        Bitmap r5 = null;
        C3780Yn r3 = this.A07.get();     // Catch: Throwable -> L19
        if (r3 == null) goto L9;
        r7 = new C30856c(r3).A0N(r4, this.A00, this.A01);     // Catch: Throwable -> L15
        if (r7 == null) goto L18;
        if (this.A03 == true) goto L18;
        r5 = AbstractC3454Lv.A01(r3, r7, this.A04, this.A05);     // Catch: Throwable -> L15
    L18:
        return new Bitmap[]{r7, r5};
    L15:
        th = move-exception;
        r3.A07().A9a(A00(0, 7, 16), C8A.A1V, new C8B(th));     // Catch: Throwable -> L19
        goto L18
    L9:
        return new Bitmap[]{null, null};
    L19:
        th = move-exception;
        KL.A00(th, this);
        return null;
    }

    static {
        A0B = new String[]{"Y", "r8ye64eLoQHeOJVpmB1uxWw1zCCHhuzX", "pvZIfONmKv3cVbimQPa9", "RLgA2SApOIsDDawooMs2KL5D8ZiCWoW1", "kM6akDIqkvY", "0vJdyNO9qrz2JF8Kt31GcmRDql8haFQB", "b8N1ZLVb0I2QrMIKflin5UtA7D7V4D", "X"};
        A01();
    }

    public AsyncTaskC3657Tq(ViewGroup r2, int r3, int r4, C3780Yn r5) {
        this.A03 = false;
        this.A00 = -1;
        this.A01 = -1;
        this.A07 = new WeakReference(r5);
        this.A06 = null;
        this.A08 = null;
        this.A09 = new WeakReference(r2);
        this.A04 = r3;
        this.A05 = r4;
    }

    public AsyncTaskC3657Tq(ViewGroup r3, C3780Yn r4) {
        this(r3, 12, 16, r4);
    }

    public AsyncTaskC3657Tq(ImageView r4, C3780Yn r5) {
        this.A03 = false;
        this.A00 = -1;
        this.A01 = -1;
        this.A07 = new WeakReference(r5);
        this.A06 = null;
        this.A08 = new WeakReference(r4);
        this.A09 = null;
        this.A04 = 0;
        this.A05 = 1;
    }

    public AsyncTaskC3657Tq(C3490Nf r2, C3780Yn r3) {
        this.A03 = false;
        this.A00 = -1;
        this.A01 = -1;
        this.A07 = new WeakReference(r3);
        this.A06 = new WeakReference(r2);
        this.A08 = null;
        this.A09 = null;
        this.A04 = 12;
        this.A05 = 16;
    }

    private final void A02(Bitmap[] result) {
        if (KL.A02(this) == false) goto L41;
        return;
    L41:
        WeakReference<ImageView> r0 = this.A08;     // Catch: Throwable -> L38
        boolean r5 = false;
        if (r0 == null) goto L19;
        ImageView imageView = r0.get();     // Catch: Throwable -> L38
        if (result[1] != null) goto L11;
    L17:
        if (imageView == null) goto L19;
        imageView.setImageBitmap(result[0]);     // Catch: Throwable -> L38
        goto L19
    L11:
        if (this.A03 == true) goto L17;
        if (this.A04 == 0) goto L17;
        if (imageView == null) goto L17;
        imageView.setImageBitmap(result[1]);     // Catch: Throwable -> L38
        return;
    L19:
        WeakReference<C3490Nf> r1 = this.A06;     // Catch: Throwable -> L38
        if (r1 == null) goto L24;
        C3490Nf r2 = r1.get();     // Catch: Throwable -> L38
        if (r2 == null) goto L24;
        r2.setImage(result[0], result[1]);     // Catch: Throwable -> L38
    L24:
        WeakReference<ViewGroup> r3 = this.A09;     // Catch: Throwable -> L38
        if (r3 != null) goto L27;
    L31:
        InterfaceC3492Nh r4 = this.A02;     // Catch: Throwable -> L38
        if (r4 != null) goto L34;
        return;
    L34:
        if (result[0] == null) goto L36;
        r5 = true;
    L36:
        r4.ABh(r5);     // Catch: Throwable -> L38
        return;
    L27:
        if (r3.get() == null) goto L31;
        if (result[1] == null) goto L31;
        AbstractC3447Lo.A0S(this.A09.get(), new BitmapDrawable(this.A07.get().getResources(), result[1]));     // Catch: Throwable -> L38
    L38:
        th = move-exception;
        KL.A00(th, this);
    }

    public final AsyncTaskC3657Tq A04() {
        this.A00 = -1;
        this.A01 = -1;
        return this;
    }

    public final AsyncTaskC3657Tq A05(int r1, int r2) {
        this.A00 = r1;
        this.A01 = r2;
        return this;
    }

    public final AsyncTaskC3657Tq A06(InterfaceC3492Nh r1) {
        this.A02 = r1;
        return this;
    }

    public final void A07(String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L8;
        InterfaceC3492Nh r0 = this.A02;
        if (r0 == null) goto L10;
        r0.ABh(false);
        return;
    L10:
        return;
    L8:
        executeOnExecutor(ExecutorC3452Lt.A06, new String[]{r4});
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC31047b
    public final C3780Yn A5t() {
        return this.A07.get();
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ Bitmap[] doInBackground(String[] r4) {
        if (KL.A02(this) == false) goto L11;
        return null;
    L11:
        return A03(r4);
    L8:
        th = move-exception;
        KL.A00(th, this);
        return null;
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ void onPostExecute(Bitmap[] r4) {
        if (KL.A02(this) == false) goto L15;
        return;
    L15:
        A02(r4);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        KL.A00(th, this);
        String[] r2 = A0B;
        String r1 = r2[0];
        String r0 = r2[7];
        if (r1.length() != r0.length()) goto L12;
        String[] r3 = A0B;
        r3[0] = "X";
        r3[7] = "y";
        return;
    L12:
        throw new RuntimeException();
    }
}
