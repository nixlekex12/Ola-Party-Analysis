package com.facebook.ads.redexgen.X;

import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.Proxy;
import java.net.URL;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Jr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC3401Jr implements RZ {
    public static byte[] A01;
    public static String[] A02;
    public final InterfaceC3589Ra A00;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 14);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A01 = new byte[]{89, 123, 123, 125, -120, -116, 69, 91, -128, 121, -118, -117, 125, -116, -98, -67, -49, -59, -65, -82, -63, -51, -47, -63, -49, -48, -92, -67, -54, -64, -56, -63, -50, -118, -53, -54, -95, -50, -50, -53, -50, -102, -58, -59, -53, -68, -59, -53, -124, -85, -48, -57, -68, -71, -72, -86, -111, -100};
    }

    static {
        A02 = new String[]{"rzjVC70O4bd9DzHjbWZgWXgUSmVLYSU4", "d5zo8W4K", "Hv98ROwnq0amXTKQof8zpMynpU6nXYzw", "m02wtPmJvn7xvEVIhgILVdsvYaekd1y1", "NwXA6aDXoJPzKJxJycW", "lujFiBBwg3lGF", "5iNla1hEs57TMoL8Mlh58N0Q757SBHKY", "iek06qmxI9TIJY"};
        A01();
    }

    public AbstractC3401Jr(InterfaceC3589Ra r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.RZ
    public final boolean ABU(RX r6) {
        RJ r4 = r6.A00();
        if (this.A00.A98() == false) goto L5;
        Log.e(AbstractC3401Jr.class.getSimpleName(), A00(14, 27, 78), r6);
    L5:
        if (r4 != null) goto L7;
        return false;
    L7:
        if (r4.A83() <= 0) goto L12;
        return true;
    L12:
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.RZ
    public final HttpURLConnection ADo(String r2, Proxy r3) throws IOException {
        URL url = new URL(r2);
        if (r3 != null) goto L7;
        return (HttpURLConnection) url.openConnection();
    L7:
        return (HttpURLConnection) url.openConnection(r3);
    }

    @Override // com.facebook.ads.redexgen.X.RZ
    public final InputStream ADp(HttpURLConnection r2) throws IOException {
        return r2.getInputStream();
    }

    @Override // com.facebook.ads.redexgen.X.RZ
    public final OutputStream ADq(HttpURLConnection r2) throws IOException {
        return r2.getOutputStream();
    }

    @Override // com.facebook.ads.redexgen.X.RZ
    public final void AE6(HttpURLConnection r5, RV r6, String r7) throws IOException {
        r5.setRequestMethod(r6.A02());
        r5.setDoOutput(r6.A04());
        r5.setDoInput(r6.A03());
        if (r7 == null) goto L5;
        r5.setRequestProperty(A00(41, 12, 73), r7);
    L5:
        r5.setRequestProperty(A00(0, 14, 10), A00(53, 5, 86));
    }

    @Override // com.facebook.ads.redexgen.X.RZ
    public final byte[] AEO(InputStream r8) throws IOException {
        byte[] r6 = new byte[16384];
        ByteArrayOutputStream r5 = new ByteArrayOutputStream();
    L3:
        int r4 = r8.read(r6);
        if (r4 == (-1)) goto L10;
        if (A02[4].length() != 19) goto L8;
        String[] r2 = A02;
        r2[2] = "eO7qbggyddGiOQuVn8N8jDULGwym82oB";
        r2[6] = "iN6CFd4LV6hdOWp44ZZbGtT2nODAuDvC";
        r5.write(r6, 0, r4);
        goto L3
    L8:
        throw new RuntimeException();
    L10:
        r5.flush();
        byte[] data = r5.toByteArray();
        return data;
    }

    @Override // com.facebook.ads.redexgen.X.RZ
    public final void AHG(OutputStream r1, byte[] r2) throws IOException {
        r1.write(r2);
    }
}
