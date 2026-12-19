package com.facebook.ads.redexgen.X;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.location.LocationRequest;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.NoRouteToHostException;
import java.net.ProtocolException;
import java.net.URL;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Bm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3212Bm implements InterfaceC3709Vr {
    public static byte[] A0G;
    public static String[] A0H;
    public static final AtomicReference<byte[]> A0I = null;
    public static final Pattern A0J = null;
    public long A00;
    public long A01;
    public long A02;
    public long A03;
    public C3335Gy A04;
    public InputStream A05;
    public HttpURLConnection A06;
    public boolean A07;
    public final int A08;
    public final int A09;
    public final H5 A0A;
    public final H5 A0B;
    public final HG<? super C3212Bm> A0C;
    public final I1<String> A0D;
    public final String A0E;
    public final boolean A0F;

    public static String A03(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0G, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 57);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private HttpURLConnection A04(C3335Gy r15) throws IOException {
        URL r6 = new URL(r15.A04.toString());
        byte[] r7 = r15.A06;
        long r8 = r15.A03;
        long r10 = r15.A02;
        boolean r12 = r15.A02(1);
        if (this.A0F == false) goto L5;
        int r1 = 0;
    L7:
        int r3 = r1 + 1;
        if (r1 > 20) goto L29;
        HttpURLConnection r4 = A05(r6, r7, r8, r10, r12, false);
        int r5 = r4.getResponseCode();
        if (A0H[5].length() != 26) goto L12;
        A0H[3] = "FxIBfHo5MrM4KwNe65t8Xtniv5kx6";
        if (r5 == 300) goto L26;
        if (r5 == 301) goto L26;
        if (r5 == 302) goto L26;
        if (r5 == 303) goto L26;
        if (r7 != null) goto L27;
        if (r5 == 307) goto L26;
        if (r5 == 308) goto L26;
    L27:
        return r4;
    L26:
        r7 = null;
        String r0 = r4.getHeaderField(A03(86, 8, 11));
        r4.disconnect();
        r6 = A06(r6, r0);
        r1 = r3;
        goto L7
    L12:
        throw new RuntimeException();
    L29:
        throw new NoRouteToHostException(A03(125, 20, 38) + r3);
    L5:
        return A05(r6, r7, r8, r10, r12, true);
    }

    public static void A09() {
        A0G = new byte[]{3, 18, 48, 48, 54, 35, 39, 126, 22, 61, 48, 60, 55, 58, 61, 52, 49, 29, 28, 6, 23, 28, 6, 95, 62, 23, 28, 21, 6, 26, 58, 22, 23, 13, 28, 23, 13, 84, 43, 24, 23, 30, 28, 62, 31, 28, 27, 15, 22, 14, 50, 14, 14, 10, 62, 27, 14, 27, 41, 21, 15, 8, 25, 31, 117, 82, 95, 83, 82, 79, 85, 79, 72, 89, 82, 72, 28, 84, 89, 93, 88, 89, 78, 79, 28, 103, 126, 93, 81, 83, 70, 91, 93, 92, 73, 114, 107, 107, 39, 107, 104, 100, 102, 115, 110, 104, 105, 39, 117, 98, 99, 110, 117, 98, 100, 115, 26, 5, 25, 30, 110, 93, 82, 91, 89, 75, 112, 112, Utf8.REPLACEMENT_BYTE, 114, 126, 113, 102, Utf8.REPLACEMENT_BYTE, 109, 122, 123, 118, 109, 122, 124, 107, 108, 37, Utf8.REPLACEMENT_BYTE, 40, 19, 28, 31, 17, 24, 93, 9, 18, 93, 30, 18, 19, 19, 24, 30, 9, 93, 9, 18, 93, 82, 105, 98, 127, 119, 98, 100, 115, 98, 99, 39, 68, 104, 105, 115, 98, 105, 115, 42, 75, 98, 105, 96, 115, 111, 39, 92, 106, 81, 90, 71, 79, 90, 92, 75, 90, 91, 31, 124, 80, 81, 75, 90, 81, 75, 18, 109, 94, 81, 88, 90, 31, 100, 71, 124, 119, 106, 98, 119, 113, 102, 119, 118, 50, 119, 96, 96, 125, 96, 50, 101, 122, 123, 126, 119, 50, 118, 123, 97, 113, 125, 124, 124, 119, 113, 102, 123, 124, 117, 96, 91, 70, 64, 69, 69, 90, 71, 65, 80, 81, 21, 69, 71, 90, 65, 90, 86, 90, 89, 21, 71, 80, 81, 92, 71, 80, 86, 65, 15, 21, 74, 108, 122, 109, 50, 94, 120, 122, 113, 107, 86, 104, 21, 110, 118, 74, 81, 92, 77, 91, 8, 0, 116, 76, 3, 1, 5, 0, 116, 76, 3, 1, 7, 0, 116, 76, 3, 1, 12, 115, 104, 101, 116, 98, 44, 28, 16, 18, 81, 30, 17, 27, 13, 16, 22, 27, 81, 16, 20, 23, 11, 11, 15, 81, 22, 17, 11, 26, 13, 17, 30, 19, 81, 23, 11, 11, 15, 81, 55, 11, 11, 15, 43, 13, 30, 17, 12, 15, 16, 13, 11, 91, 60, 23, 10, 17, 20, 26, 27, 54, 17, 15, 10, 11, 44, 11, 13, 26, 30, 18, 77, 65, 67, 0, 79, 64, 74, 92, 65, 71, 74, 0, 65, 69, 70, 90, 90, 94, 0, 71, 64, 90, 75, 92, 64, 79, 66, 0, 70, 90, 90, 94, 0, 102, 90, 90, 94, 122, 92, 79, 64, 93, 94, 65, 92, 90, 10, 104, 71, 86, 75, 74, 98, 75, 64, 73, 90, 70, 103, 64, 94, 91, 90, 125, 90, 92, 75, 79, 67, 57, 37, 37, 33, 65, 93, 93, 89, 90, 98, 111, 110, 101, 127, 98, 127, 114, 124, 103, 108, 113, 121, 108, 106, 125, 108, 109, 76, 103, 109, 70, 111, 64, 103, 121, 124, 125};
    }

    static {
        A0H = new String[]{"75NS6XWtOFaqvUAv70pmXpUOnNLqFC62", "xNyAW7YuQe6", "JhVZQGcu6MYhTGFRaY9NVeSWQV9pZEhG", "Kya4laZJ5Yz4z7ubQErhqHVe", "a5xQ9UmIIc2iWER6a0yqQZDBwnw5LxXI", "JNGHth9iM2AZaEQIUYfWNR2mTS", "R", "WvGanvqVoE"};
        A09();
        A0J = Pattern.compile(A03(300, 25, 17));
        A0I = new AtomicReference();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.HG != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.TransferListener<? super com.facebook.ads.internal.exoplayer2.thirdparty.upstream.DefaultHttpDataSource> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.I1 != com.facebook.ads.internal.exoplayer2.thirdparty.util.Predicate<java.lang.String> */
    public C3212Bm(String r2, I1<String> r3, HG<? super C3212Bm> r4, int r5, int r6, boolean r7, H5 r8) {
        this.A0E = AbstractC3336Ha.A02(r2);
        this.A0D = r3;
        this.A0C = r4;
        this.A0B = new H5();
        this.A08 = r5;
        this.A09 = r6;
        this.A0F = r7;
        this.A0A = r8;
    }

    private int A00(byte[] r9, int r10, int r11) throws IOException {
        if (r11 != 0) goto L5;
        return 0;
    L5:
        long r0 = this.A02;
        if (r0 == (-1)) goto L11;
        long bytesRemaining = r0 - this.A00;
        if (bytesRemaining != 0) goto L10;
        return -1;
    L10:
        r11 = (int) Math.min(r11, bytesRemaining);
    L11:
        int r4 = this.A05.read(r9, r10, r11);
        if (r4 == (-1)) goto L14;
        this.A00 += (long) r4;
        HG<? super C3212Bm> r1 = this.A0C;
        if (r1 == null) goto L21;
        r1.AB1(this, r4);
    L21:
        return r4;
    L14:
        if (this.A02 != (-1)) goto L17;
        return -1;
    L17:
        throw new EOFException();
    }

    private final long A01() {
        long r3 = this.A02;
        if (r3 != (-1)) goto L6;
        return r3;
    L6:
        return r3 - this.A00;
    }

    public static long A02(HttpURLConnection r12) {
        long r1 = -1;
        String r11 = r12.getHeaderField(A03(16, 14, 75));
        boolean r5 = TextUtils.isEmpty(r11);
        String r7 = A03(296, 1, 50);
        String r6 = A03(43, 21, 67);
        if (r5 == false) goto L19;
    L6:
        String r8 = r12.getHeaderField(A03(30, 13, 64));
        if (TextUtils.isEmpty(r8) == true) goto L23;
        Matcher r9 = A0J.matcher(r8);
        if (r9.find() == true) goto L21;
        return r1;
    L21:
        long r3 = (Long.parseLong(r9.group(2)) - Long.parseLong(r9.group(1))) + 1;     // Catch: NumberFormatException -> L17
        if (r1 >= 0) goto L15;
        return r3;
    L15:
        if (r1 == r3) goto L26;
        Log.w(r6, A03(64, 22, 5) + r11 + A03(297, 3, 12) + r8 + r7);     // Catch: NumberFormatException -> L17
        r1 = Math.max(r1, r3);     // Catch: NumberFormatException -> L17
        return r1;
    L26:
        return r1;
    L17:
        Log.e(r6, A03(193, 26, 6) + r8 + r7);
        return r1;
    L23:
        return r1;
    L19:
        r1 = Long.parseLong(r11);     // Catch: NumberFormatException -> L5
    L5:
        Log.e(r6, A03(166, 27, 62) + r11 + r7);
        goto L6
    }

    private HttpURLConnection A05(URL r8, byte[] r9, long r10, long r12, boolean r14, boolean r15) throws IOException {
        HttpURLConnection r3 = (HttpURLConnection) r8.openConnection();
        r3.setConnectTimeout(this.A08);
        r3.setReadTimeout(this.A09);
        H5 r0 = this.A0A;
        if (r0 == null) goto L12;
        Iterator<Map.Entry<String, String>> r5 = r0.A00().entrySet().iterator();
    L6:
        if (r5.hasNext() == false) goto L12;
        Map.Entry<String, String> r4 = r5.next();
        if (A0H[5].length() != 26) goto L10;
        A0H[2] = "kwRG9UknWr0Wgg7Rclu7tRHvEyTV8TJk";
        r3.setRequestProperty(r4.getKey(), r4.getValue());
        goto L6
    L10:
        throw new RuntimeException();
    L12:
        Iterator<Map.Entry<String, String>> r2 = this.A0B.A00().entrySet().iterator();
    L14:
        if (r2.hasNext() == false) goto L17;
        Map.Entry<String, String> r1 = r2.next();
        r3.setRequestProperty(r1.getKey(), r1.getValue());
        goto L14
    L17:
        if (r10 == 0) goto L19;
    L20:
        String r6 = A03(325, 6, 40) + r10 + A03(0, 1, 23);
        if (r12 == (-1)) goto L23;
        r6 = r6 + ((r10 + r12) - 1);
    L23:
        r3.setRequestProperty(A03(120, 5, 5), r6);
    L24:
        r3.setRequestProperty(A03(286, 10, 38), this.A0E);
        if (r14 == true) goto L27;
        r3.setRequestProperty(A03(1, 15, 106), A03(474, 8, 50));
    L27:
        r3.setInstanceFollowRedirects(r15);
        if (r9 == null) goto L38;
        boolean r7 = true;
    L30:
        r3.setDoOutput(r7);
        if (r9 == null) goto L37;
        r3.setRequestMethod(A03(116, 4, 115));
        if (r9.length != 0) goto L36;
        r3.connect();
    L35:
        return r3;
    L36:
        r3.setFixedLengthStreamingMode(r9.length);
        r3.connect();
        OutputStream r11 = r3.getOutputStream();
        r11.write(r9);
        r11.close();
        goto L35
    L37:
        r3.connect();
        goto L35
    L38:
        r7 = false;
        goto L30
    L19:
        if (r12 == (-1)) goto L24;
        goto L20
    }

    public static URL A06(URL r4, String r5) throws IOException {
        if (r5 == null) goto L15;
        URL r3 = new URL(r4, r5);
        String r6 = r3.getProtocol();
        if (A03(469, 5, 16).equals(r6) == false) goto L6;
    L11:
        return r3;
    L6:
        if (A0H[5].length() != 26) goto L8;
        String[] r2 = A0H;
        r2[0] = "w50J2iwlOiToEn9H8bpLD3B1mxiX4OkW";
        r2[4] = "U5WpLDBGoG2FZlKlieC8pMIdD1ZiOapt";
        if (A03(465, 4, LocationRequest.PRIORITY_LOW_POWER).equals(r6) == true) goto L11;
        String protocol = A03(255, 31, 12) + r6;
        throw new ProtocolException(protocol);
    L8:
        throw new RuntimeException();
    L15:
        throw new ProtocolException(A03(94, 22, 62));
    }

    private void A07() {
        HttpURLConnection r0 = this.A06;
        if (r0 == null) goto L11;
        r0.disconnect();     // Catch: Exception -> L5
    L7:
        this.A06 = null;
        return;
    L5:
        e = move-exception;
        Log.e(A03(43, 21, 67), A03(219, 36, 43), e);
        goto L7
    }

    private void A08() throws IOException {
        if (this.A01 != this.A03) goto L5;
        return;
    L5:
        byte[] r5 = A0I.getAndSet(null);
        if (r5 != null) goto L8;
        r5 = new byte[4096];
    L8:
        long r6 = this.A01;
        long r2 = this.A03;
        if (r6 == r2) goto L21;
        int readLength = (int) Math.min(r2 - r6, r5.length);
        int r4 = this.A05.read(r5, 0, readLength);
        if (Thread.currentThread().isInterrupted() == true) goto L20;
        if (r4 == (-1)) goto L18;
        this.A01 += (long) r4;
        HG<? super C3212Bm> r0 = this.A0C;
        if (r0 == null) goto L8;
        r0.AB1(this, r4);
        goto L8
    L18:
        throw new EOFException();
    L20:
        throw new InterruptedIOException();
    L21:
        A0I.set(r5);
    }

    public static void A0A(HttpURLConnection r5, long r6) {
        if (IF.A02 == 19) goto L26;
        int r4 = IF.A02;
        String[] r2 = A0H;
        String r1 = r2[6];
        String r0 = r2[1];
        if (r1.length() == r0.length()) goto L10;
        A0H[5] = "h9vUSf3vBaluOAcyH2LsyeRcof";
        if (r4 == 20) goto L26;
        return;
    L10:
        throw new RuntimeException();
    L26:
        InputStream r7 = r5.getInputStream();     // Catch: Exception -> L25
        if (r6 != (-1)) goto L17;
        if (r7.read() != (-1)) goto L19;
        return;
    L19:
        String r3 = r7.getClass().getName();     // Catch: Exception -> L25
        if (A03(331, 65, 70).equals(r3) == false) goto L22;
    L23:
        Method r8 = r7.getClass().getSuperclass().getDeclaredMethod(A03(482, 20, 48), new Class[0]);     // Catch: Exception -> L25
        r8.setAccessible(true);     // Catch: Exception -> L25
        r8.invoke(r7, new Object[0]);     // Catch: Exception -> L25
        return;
    L22:
        if (A03(396, 69, 23).equals(r3) == true) goto L23;
        return;
    L17:
        if (r6 > 2048) goto L19;
        return;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3331Gu
    public final Uri A8E() {
        HttpURLConnection r0 = this.A06;
        if (r0 != null) goto L7;
        return null;
    L7:
        return Uri.parse(r0.getURL().toString());
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3331Gu
    public final long ADl(C3335Gy r9) throws H4 {
        String r1 = A03(145, 21, 68);
        this.A04 = r9;
        long r3 = 0;
        this.A00 = 0;
        this.A01 = 0;
        HttpURLConnection r0 = A04(r9);     // Catch: IOException -> L48
        this.A06 = r0;     // Catch: IOException -> L48
        int r6 = r0.getResponseCode();     // Catch: IOException -> L45
        if (r6 >= 200) goto L7;
    L8:
        Map<String, List<String>> r2 = this.A06.getHeaderFields();
        A07();
        C3710Vs exception = new C3710Vs(r6, r2, r9);
        if (r6 != 416) goto L57;
        exception.initCause(new C3332Gv(0));
        throw exception;
    L57:
        throw exception;
    L7:
        if (r6 > 299) goto L8;
        String r4 = this.A06.getContentType();
        I1<String> r5 = this.A0D;
        if (r5 != null) goto L15;
    L16:
        if (r6 == 200) goto L18;
    L20:
        this.A03 = r3;
        if (r9.A02(1) == true) goto L29;
        long r7 = -1;
        if (r9.A02 == (-1)) goto L25;
        this.A02 = r9.A02;
    L51:
        this.A05 = this.A06.getInputStream();     // Catch: IOException -> L38
        this.A07 = true;
        HG<? super C3212Bm> r8 = this.A0C;
        if (r8 == null) goto L37;
        r8.ADP(this, r9);
    L37:
        return this.A02;
    L38:
        e = move-exception;
        A07();
        throw new H4(e, r9, 1);
    L25:
        long r10 = A02(this.A06);
        if (r10 == (-1)) goto L28;
        r7 = r10 - this.A03;
    L28:
        this.A02 = r7;
        goto L51
    L29:
        long r11 = r9.A02;
        String[] r12 = A0H;
        String r13 = r12[6];
        String r14 = r12[1];
        int r15 = r13.length();
        int responseCode = r14.length();
        if (r15 == responseCode) goto L42;
        String[] r16 = A0H;
        r16[0] = "g5QduXiMfcr3WVIXoNOmeCAyNU6k9qpH";
        r16[4] = "C5YWXMFtOzaHxpxnw5jthW3Xp7pagYAJ";
        this.A02 = r11;
        goto L51
    L42:
        throw new RuntimeException();
    L18:
        if (r9.A03 == 0) goto L20;
        r3 = r9.A03;
        goto L20
    L15:
        if (r5.A5b(r4) == true) goto L16;
        A07();
        throw new C3711Vt(r4, r9);
    L45:
        e = move-exception;
        A07();
        throw new H4(r1 + r9.A04.toString(), e, r9, 1);
    L48:
        e = move-exception;
        throw new H4(r1 + r9.A04.toString(), e, r9, 1);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3331Gu
    public final void close() throws H4 {
    L16:
        th = move-exception;
        this.A05 = null;
        A07();
        if (this.A07 == false) goto L22;
        this.A07 = false;
        HG<? super C3212Bm> r0 = this.A0C;
        if (r0 == null) goto L22;
        r0.ADO(this);
    L22:
        throw th;
    L4:
        if (this.A05 == null) goto L10;
        A0A(this.A06, A01());     // Catch: Throwable -> L16
        this.A05.close();     // Catch: IOException -> L7 Throwable -> L16
    L7:
        e = move-exception;
        throw new H4(e, this.A04, 3);     // Catch: Throwable -> L16
    L10:
        this.A05 = null;
        A07();
        if (this.A07 == false) goto L26;
        this.A07 = false;
        HG<? super C3212Bm> r1 = this.A0C;
        if (r1 == null) goto L27;
        r1.ADO(this);
        return;
    L27:
        return;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3331Gu
    public final int read(byte[] r5, int r6, int r7) throws H4 {
        A08();     // Catch: IOException -> L4
        return A00(r5, r6, r7);
    L4:
        e = move-exception;
        throw new H4(e, this.A04, 2);
    }
}
