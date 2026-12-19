package com.facebook.ads.redexgen.X;

import android.util.SparseArray;
import com.google.android.gms.location.LocationRequest;
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.CipherOutputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class HS {
    public static byte[] A08;
    public static String[] A09;
    public I6 A00;
    public boolean A01;
    public final SparseArray<String> A02;
    public final C3338Hc A03;
    public final HashMap<String, HR> A04;
    public final Cipher A05;
    public final SecretKeySpec A06;
    public final boolean A07;

    public static String A02(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A08, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 50);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A05() {
        A08 = new byte[]{-90, -86, -72, -36, -32, -18, -54, -34, -35, -34, -54, -21, -26, -34, -18, -48, -21, -36, -33, -33, -28, -23, -30, -45, -44, -78, -80, -78, -73, -76, -77, -82, -78, -66, -67, -61, -76, -67, -61, -82, -72, -67, -77, -76, -57, 125, -76, -57, -72};
    }

    static {
        A09 = new String[]{"tUmPyJA995IehdlgYh1M2HtFJdqk2qFq", "MsgCzq1VVfM7rzT56hJDHksvV5yXe4gF", "4HQ7m4N6DkH9M0uOuKNVPqKigOQvjf6k", "N6cNHUUPL7Fh24xE6qmpU0ogNc5efwpW", "s0cCARPqV4C670oPtvU1gEMcVzhG", "NrezJK25om3nHdODHZffKD7POu79MIOp", "J5KrgCJUtsnBlTAtkJ9UTDt78OFQHXma", "N8WE0W2EMF4cGNiI42Wit4NkXIy23rap"};
        A05();
    }

    public HS(File r4, byte[] r5, boolean r6) {
        this.A07 = r6;
        if (r5 != null) goto L5;
        AbstractC3336Ha.A04(!r6);
        this.A05 = null;
        this.A06 = null;
    L16:
        this.A04 = new HashMap();
        this.A02 = new SparseArray();
        this.A03 = new C3338Hc(new File(r4, A02(25, 24, 29)));
        return;
    L5:
        if (r5.length != 16) goto L8;
        boolean r0 = true;
    L7:
        AbstractC3336Ha.A03(r0);
        this.A05 = A03();     // Catch: Throwable -> L10 NoSuchAlgorithmException -> L12
        this.A06 = new SecretKeySpec(r5, A02(0, 3, 51));     // Catch: Throwable -> L10 NoSuchAlgorithmException -> L12
    L10:
        e = move-exception;
        throw new IllegalStateException(e);
    L8:
        r0 = false;
        goto L7
    }

    public static int A00(SparseArray<String> idToKey) {
        int r2 = idToKey.size();
        if (r2 != 0) goto L12;
        int id = 0;
    L5:
        if (id >= 0) goto L10;
        id = 0;
    L7:
        if (id >= r2) goto L10;
        int size = idToKey.keyAt(id);
        if (id != size) goto L10;
        id = id + 1;
    L10:
        return id;
    L12:
        int size2 = r2 - 1;
        id = idToKey.keyAt(size2) + 1;
        goto L5
    }

    private HR A01(String r3) {
        int id = A00(this.A02);
        HR cachedContent = new HR(id, r3);
        A06(cachedContent);
        this.A01 = true;
        return cachedContent;
    }

    public static Cipher A03() throws NoSuchPaddingException, NoSuchAlgorithmException {
        int r5 = IF.A02;
        String r3 = A02(3, 20, LocationRequest.PRIORITY_NO_POWER);
        if (r5 != 18) goto L7;
        return Cipher.getInstance(r3, A02(23, 2, 95));
    L7:
        return Cipher.getInstance(r3);
    }

    private void A04() throws HI {
        OutputStream outputStream = this.A03.A03();     // Catch: IOException -> L29 Throwable -> L32
        I6 r0 = this.A00;     // Catch: IOException -> L29 Throwable -> L32
        if (r0 != null) goto L9;
        this.A00 = new I6(outputStream);     // Catch: IOException -> L29 Throwable -> L32
    L6:
        DataOutputStream output = new DataOutputStream(this.A00);     // Catch: IOException -> L29 Throwable -> L32
        DataOutputStream r3 = output;
        r3.writeInt(2);     // Catch: IOException -> L29 Throwable -> L32
        if (this.A07 == true) goto L10;
        int r1 = 0;
    L12:
        r3.writeInt(r1);     // Catch: IOException -> L29 Throwable -> L32
        if (this.A07 == false) goto L22;
        byte[] r2 = new byte[16];     // Catch: IOException -> L29 Throwable -> L32
        new Random().nextBytes(r2);     // Catch: IOException -> L29 Throwable -> L32
        r3.write(r2);     // Catch: IOException -> L29 Throwable -> L32
        IvParameterSpec r4 = new IvParameterSpec(r2);     // Catch: IOException -> L29 Throwable -> L32
        this.A05.init(1, this.A06, r4);     // Catch: Throwable -> L17 InvalidKeyException -> L19 IOException -> L29 Throwable -> L32
        r3.flush();     // Catch: IOException -> L29 Throwable -> L32
        DataOutputStream output2 = new DataOutputStream(new CipherOutputStream(this.A00, this.A05));     // Catch: IOException -> L29 Throwable -> L32
        r3 = output2;
    L17:
        e = move-exception;
        throw new IllegalStateException(e);     // Catch: IOException -> L29 Throwable -> L32
    L22:
        r3.writeInt(this.A04.size());     // Catch: IOException -> L29 Throwable -> L32
        int r5 = 0;
        Iterator<HR> r6 = this.A04.values().iterator();     // Catch: IOException -> L29 Throwable -> L32
    L24:
        if (r6.hasNext() == false) goto L26;
        HR r7 = r6.next();     // Catch: IOException -> L29 Throwable -> L32
        r7.A0A(r3);     // Catch: IOException -> L29 Throwable -> L32
        r5 = r5 + r7.A03(2);     // Catch: IOException -> L29 Throwable -> L32
        goto L24
    L26:
        r3.writeInt(r5);     // Catch: IOException -> L29 Throwable -> L32
        this.A03.A06(r3);     // Catch: IOException -> L29 Throwable -> L32
        IF.A0X(null);
        return;
    L10:
        r1 = 1;
        goto L12
    L9:
        r0.A00(outputStream);     // Catch: IOException -> L29 Throwable -> L32
    L32:
        th = move-exception;
        IF.A0X(null);
        throw th;
    L29:
        e = move-exception;
        throw new HI(e);     // Catch: Throwable -> L32
    }

    private void A06(HR r4) {
        this.A04.put(r4.A03, r4);
        this.A02.put(r4.A02, r4.A03);
    }

    private boolean A07() {
        BufferedInputStream r0 = new BufferedInputStream(this.A03.A04());     // Catch: Throwable -> L51 IOException -> L55
        DataInputStream r3 = new DataInputStream(r0);     // Catch: Throwable -> L51 IOException -> L55
        int hashCode = r3.readInt();     // Catch: Throwable -> L51 IOException -> L55
        if (hashCode >= 0) goto L6;
    L7:
        IF.A0X(r3);
        if (A09[5].charAt(29) == 'y') goto L46;
        A09[2] = "8D0UmEy2ZnW8UG7osX1W3JX0L9oaaEfw";
        return false;
    L46:
        throw new RuntimeException();
    L6:
        if (hashCode > 2) goto L7;
        if ((r3.readInt() & 1) == 0) goto L27;
        if (this.A05 != null) goto L18;
        IF.A0X(r3);
        return false;
    L18:
        byte[] r1 = new byte[16];     // Catch: Throwable -> L51 IOException -> L55
        r3.readFully(r1);     // Catch: Throwable -> L51 IOException -> L55
        IvParameterSpec r5 = new IvParameterSpec(r1);     // Catch: Throwable -> L51 IOException -> L55
        this.A05.init(2, this.A06, r5);     // Catch: InvalidAlgorithmParameterException -> L21 Throwable -> L23 Throwable -> L51 IOException -> L55
        DataInputStream input = new DataInputStream(new CipherInputStream(r0, this.A05));     // Catch: Throwable -> L51 IOException -> L55
        r3 = input;
    L29:
        int i = r3.readInt();     // Catch: Throwable -> L51 IOException -> L55
        int flags = 0;
        int r7 = 0;
    L30:
        if (r7 >= i) goto L36;
        HR r2 = HR.A00(hashCode, r3);     // Catch: Throwable -> L51 IOException -> L55
        A06(r2);     // Catch: Throwable -> L51 IOException -> L55
        flags = flags + r2.A03(hashCode);
        if (A09[7].charAt(6) != '2') goto L46;
        String[] r4 = A09;
        r4[1] = "ZJbY63HcUYk99Ksy3hc0bS2ufxQ5OOHz";
        r4[0] = "iZFtciO5IqW0OGKPKhOgdI0MA24Af7Lq";
        r7 = r7 + 1;
        goto L30
    L36:
        int r6 = r3.readInt();     // Catch: Throwable -> L51 IOException -> L55
        if (r3.read() == (-1)) goto L40;
        boolean r8 = false;
    L41:
        if (r6 != flags) goto L43;
        if (r8 == false) goto L43;
        IF.A0X(r3);
        return true;
    L43:
        IF.A0X(r3);
        if (A09[2].charAt(4) != 'm') goto L46;
        A09[4] = "rTGlFpYWexwUg47qt5zizIuZpLnI";
        return false;
    L40:
        r8 = true;
    L23:
        e = move-exception;
        throw new IllegalStateException(e);     // Catch: Throwable -> L51 IOException -> L55
    L27:
        if (this.A07 == false) goto L29;
        this.A01 = true;     // Catch: Throwable -> L51 IOException -> L55
    L55:
        if (0 == 0) goto L57;
        IF.A0X(null);
    L57:
        return false;
    L51:
        th = move-exception;
        if (0 == 0) goto L54;
        IF.A0X(null);
    L54:
        throw th;
    }

    public final int A08(String r2) {
        return A0A(r2).A02;
    }

    public final HR A09(String r2) {
        return this.A04.get(r2);
    }

    public final HR A0A(String r2) {
        HR cachedContent = this.A04.get(r2);
        if (cachedContent == null) goto L5;
        return cachedContent;
    L5:
        return A01(r2);
    }

    public final HU A0B(String r2) {
        HR cachedContent = A09(r2);
        if (cachedContent == null) goto L7;
        return cachedContent.A05();
    L7:
        return C3699Vh.A04;
    }

    public final String A0C(int r2) {
        return this.A02.get(r2);
    }

    public final Collection<HR> A0D() {
        return this.A04.values();
    }

    public final void A0E() {
        AbstractC3336Ha.A04(!this.A01);
        if (A07() == true) goto L6;
        this.A03.A05();
        this.A04.clear();
        this.A02.clear();
        return;
    }

    public final void A0F() {
        String[] r3 = new String[this.A04.size()];
        this.A04.keySet().toArray(r3);
        int r2 = r3.length;
        int r1 = 0;
    L3:
        if (r1 >= r2) goto L5;
        A0H(r3[r1]);
        r1 = r1 + 1;
        goto L3
    }

    public final void A0G() throws HI {
        if (this.A01 == true) goto L5;
        return;
    L5:
        A04();
        this.A01 = false;
    }

    public final void A0H(String r5) {
        HR r2 = this.A04.get(r5);
        if (r2 != null) goto L5;
        return;
    L5:
        if (r2.A0C() == true) goto L7;
        return;
    L7:
        if (r2.A0D() == true) goto L16;
        this.A04.remove(r5);
        this.A02.remove(r2.A02);
        if (A09[7].charAt(6) != '2') goto L11;
        A09[7] = "jdWRL72EOrbCMRK3hJiACfcup0he26HP";
        this.A01 = true;
        return;
    L11:
        throw new RuntimeException();
    }

    public final void A0I(String r2, HW r3) {
        HR cachedContent = A0A(r2);
        if (cachedContent.A0F(r3) == false) goto L6;
        this.A01 = true;
        return;
    }
}
