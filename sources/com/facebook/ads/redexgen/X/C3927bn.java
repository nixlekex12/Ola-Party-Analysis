package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Semaphore;
import okio.Segment;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3927bn implements AnonymousClass00 {
    public static byte[] A09;
    public static String[] A0A;
    public static final String A0B = null;
    public final int A00;
    public final int A01;
    public final AnonymousClass08 A02;
    public final C0A A03;
    public final C0L A04;
    public final C31087f A05;
    public final Map<String, File> A06;
    public final Map<String, Semaphore> A07;
    public final boolean A08;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 22 out of bounds for length 22
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.restartVar(DebugInfoParser.java:193)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:141)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x0106: INVOKE 
  (r9v1 ?? I:com.facebook.ads.redexgen.X.0L)
  (r10 I:java.lang.String)
  (r11 I:int)
  (r12 I:java.lang.String)
  (r13 I:java.lang.Long)
  (r14 I:java.lang.Long)
  (r15 I:com.facebook.ads.redexgen.X.06)
 INTERFACE call: com.facebook.ads.redexgen.X.0L.AEP(java.lang.String, int, java.lang.String, java.lang.Long, java.lang.Long, com.facebook.ads.redexgen.X.06):void A[MD:(java.lang.String, int, java.lang.String, java.lang.Long, java.lang.Long, com.facebook.ads.redexgen.X.06):void (m)], block:B:40:0x00fb */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x0120: INVOKE 
  (r9v0 ?? I:com.facebook.ads.redexgen.X.0L)
  (r10 I:java.lang.String)
  (r11 I:int)
  (r12 I:java.lang.String)
  (r13 I:java.lang.Long)
  (r14 I:java.lang.Long)
  (r15 I:com.facebook.ads.redexgen.X.06)
 INTERFACE call: com.facebook.ads.redexgen.X.0L.AEP(java.lang.String, int, java.lang.String, java.lang.Long, java.lang.Long, com.facebook.ads.redexgen.X.06):void A[MD:(java.lang.String, int, java.lang.String, java.lang.Long, java.lang.Long, com.facebook.ads.redexgen.X.06):void (m)], block:B:46:0x0115 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0105: MOVE (r15 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]), block:B:40:0x00fb */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x011f: MOVE (r15 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]), block:B:46:0x0115 */
    private File A02(AnonymousClass06 r17, String r18, String r19, int r20, AnonymousClass09 r21) {
        String r4 = A03(222, 22, 68);
        String r10 = r18;
        long r13 = System.currentTimeMillis();     // Catch: C3921bh -> L39 C3924bk -> L45
        File r3 = new File(A01(this.A05), r19);     // Catch: C3921bh -> L39 C3924bk -> L45
        C3923bj r9 = new C3923bj(r3, new GG(C3369Ih.A0N(this.A05)));     // Catch: C3921bh -> L39 C3924bk -> L45
        if (r9.A09() == false) goto L11;
        if (this.A08 == false) goto L8;
        String r0 = A03(49, 22, 106) + r9.A00.getName();     // Catch: C3921bh -> L39 C3924bk -> L45
    L8:
        this.A06.put(r10, r3);     // Catch: C3921bh -> L39 C3924bk -> L45
        r9.A06();     // Catch: C3921bh -> L39 C3924bk -> L45
        this.A04.AEQ(r10, true, r17);     // Catch: C3921bh -> L39 C3924bk -> L45
        return r3;
    L11:
        if (this.A08 == false) goto L14;
        String r1 = A03(71, 26, 117) + r9.A00.getName();     // Catch: C3921bh -> L39 C3924bk -> L45
    L14:
        if (r21.A04() == true) goto L16;
        return null;
    L16:
        this.A04.AEQ(r10, false, r17);     // Catch: C3921bh -> L39 C3924bk -> L45
        int r12 = 0;
    L18:
        if (r12 >= this.A00) goto L36;
        r10 = r10;
        C3923bj r6 = r9;
        A05(this.A05, r9, r10, r20, r12, r13);     // Catch: C0H -> L21 C3921bh -> L39 C3924bk -> L45
    L37:
        int r8 = r6.A03();     // Catch: C3921bh -> L39 C3924bk -> L45
        r6.A06();     // Catch: C3921bh -> L39 C3924bk -> L45
        long r7 = System.currentTimeMillis() - r13;     // Catch: C3921bh -> L39 C3924bk -> L45
        r21.A00().A4U(r3, this.A04);     // Catch: C3921bh -> L39 C3924bk -> L45
        this.A06.put(r10, r3);     // Catch: C3921bh -> L39 C3924bk -> L45
        this.A04.AEP(r10, 2112, null, Long.valueOf(r8), Long.valueOf(r7), r17);     // Catch: C3921bh -> L39 C3924bk -> L45
        return r3;
    L21:
        e = e;
    L26:
        if (r12 != (this.A00 - 1)) goto L31;
        A06(r6);     // Catch: C3921bh -> L39 C3924bk -> L45
        if ((e instanceof C3924bk) == true) goto L35;
        if ((e instanceof C3921bh) == false) goto L31;
        throw ((C3921bh) e);     // Catch: C3921bh -> L39 C3924bk -> L45
    L35:
        throw ((C3924bk) e);     // Catch: C3921bh -> L39 C3924bk -> L45
    L31:
        r12 = r12 + 1;     // Catch: C3921bh -> L39 C3924bk -> L45
        r9 = r6;
    L23:
        e = e;
        r6 = r9;
        goto L26
    L36:
        r6 = r9;
    L39:
        e = move-exception;
        this.A04.AEP(r10, 2113, e.toString(), null, null, r5);
        if (this.A08 == false) goto L62;
        Log.e(A0B, r4, e);
        return null;
    L62:
        return null;
    L45:
        e = move-exception;
        this.A04.AEP(r10, 2119, e.toString(), null, null, r5);
        if (this.A08 == false) goto L63;
        Log.e(A0B, r4, e);
        return null;
    L63:
        return null;
    }

    public static String A03(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A09, r4, r4 + r5);
        int r7 = 0;
    L4:
        if (r7 >= r3.length) goto L11;
        int r8 = r3[r7] - r6;
        String[] r2 = A0A;
        if (r2[5].length() == r2[7].length()) goto L9;
        String[] r9 = A0A;
        r9[5] = "m9U6X0moZlc";
        r9[7] = "IfCNkNm6kG";
        r3[r7] = (byte) (r8 - 76);
        r7 = r7 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        return new String(r3);
    }

    public static void A04() {
        A09 = new byte[]{-105, -33, -40, -22, -105, -39, -36, -36, -27, -105, -32, -27, -21, -36, -23, -23, -20, -25, -21, -36, -37, -91, -63, -75, -5, -2, 1, -6, -75, -8, 1, -6, -10, 3, -6, -7, -49, -75, -125, 117, -106, -55, -55, -70, -62, -59, -55, -113, 117, -7, 23, 25, 30, 31, 36, 29, -42, 28, 31, 34, 27, -42, 25, 37, 35, 38, 34, 27, 42, 27, -42, 4, 34, 36, 41, 42, 47, 40, -31, 39, 42, 45, 38, -31, 47, 48, 53, -31, 36, 48, 46, 49, 45, 38, 53, 38, -31, -91, -61, -59, -54, -53, -48, -55, -126, -47, -56, -126, -32, -2, 11, -60, 17, -67, 0, 9, 12, 16, 2, -67, 0, -2, 0, 5, 2, -67, 3, 6, 9, 2, -53, -80, -50, -37, -108, -31, -115, -33, -46, -50, -47, -115, -50, -32, -32, -46, -31, -32, -101, -69, -39, -26, -97, -20, -104, -22, -35, -39, -36, -104, -28, -35, -26, -33, -20, -32, -104, -25, -34, -104, -72, -39, -32, -39, -24, -35, -30, -37, -108, -41, -43, -41, -36, -39, -108, -38, -35, -32, -39, -108, -43, -38, -24, -39, -26, -108, -39, -20, -41, -39, -39, -40, -35, -30, -37, -108, -26, -39, -24, -26, -19, -108, -43, -24, -24, -39, -31, -28, -24, -25, -82, -108, -43, 2, 2, -1, 2, -80, -13, -15, -13, -8, -7, -2, -9, -80, 4, -8, -11, -80, -10, -7, -4, -11, -54, -9, -9, -12, -9, -91, -24, -15, -22, -26, -13, -18, -13, -20, -91, -21, -18, -15, -22, -72, -27, -27, -30, -27, -109, -42, -33, -30, -26, -36, -31, -38, -109, -26, -30, -24, -27, -42, -40, -72, -35, -46, -34, -36, -33, -37, -44, -29, -44, -113, -31, -44, -30, -33, -34, -35, -30, -44, -99, -65, -35, -28, -44, -39, -46, -117, -33, -38, -117, -35, -48, -52, -49, -117, -73, -70, -60, -51, -125, -68, -65, -62, -69, -125, -71, -73, -71, -66, -69, -18, 0, 0, -14, 1, -57, -68, -68, -68, 5, 8, 11, 4, -39, -50, -50, -50, 0, 13, 3, 17, 14, 8, 3, -2, 0, 18, 18, 4, 19, -50};
        String[] r2 = A0A;
        String r1 = r2[1];
        String r3 = r2[3];
        if (r1.charAt(5) == r3.charAt(5)) goto L7;
        A0A[6] = "1YrvosXM8zHw8wsMUb3ulJ8Xgx5scBHO";
        return;
    L7:
        throw new RuntimeException();
    }

    static {
        A0A = new String[]{"2hmAfzTadn", "1uDqsMr9wv4o5ZghfCOZg4FuDp7sllqp", "nT1KYDstdBBAZ5nN", "UVqk4rMzzgqbiyaJgpoGMOUy0jQCoEBq", "ewXxsmpHr", "rT44HeCpkJQ", "C3kiv90mrVS0BL1BSM5Dfu9lHf0n3Csl", "grgxNBq6hb"};
        A04();
        A0B = C3927bn.class.getSimpleName();
    }

    public C3927bn(C31087f r2, AnonymousClass08 r3, C0L r4) {
        this.A06 = Collections.synchronizedMap(new HashMap());
        this.A07 = new HashMap();
        this.A05 = r2;
        this.A08 = r3.A02();
        this.A00 = r3.A00();
        this.A04 = r4;
        this.A03 = new C0A();
        this.A01 = r3.A01();
        this.A02 = r3;
    }

    public static C3925bl A00(Context r4, String r5) throws C0H {
        InputStream r6 = r4.getAssets().open(r5);     // Catch: IOException -> L8
        ByteArrayOutputStream r7 = new ByteArrayOutputStream();     // Catch: IOException -> L8
        byte[] r3 = new byte[Segment.SHARE_MINIMUM];     // Catch: IOException -> L8
    L3:
        int r1 = r6.read(r3, 0, r3.length);     // Catch: IOException -> L8
        if (r1 == (-1)) goto L6;
        r7.write(r3, 0, r1);     // Catch: IOException -> L8
        goto L3
    L6:
        return new C3925bl(r7.toByteArray());
    L8:
        e = move-exception;
        throw new C0H(A03(131, 18, 33), e);
    }

    public static File A01(Context r3) {
        return new File(r3.getCacheDir(), A03(318, 15, 10));
    }

    private void A05(Context r24, C3923bj r25, String r26, int r27, int r28, long r29) throws C0H {
        String r2 = A03(263, 20, 39);
        String r3 = A03(342, 22, 83);
        if (r26.startsWith(r3) == false) goto L5;
        String localUrl = r26.substring(r3.length());
        C0K r0 = A00(r24, localUrl);
    L121:
    L65:
        e = e;
    L71:
        int r21 = 0;
        String[] r5 = A0A;
        if (r5[5].length() == r5[7].length()) goto L110;
        A0A[6] = "T9HhHUPHmRtDRYih6csTBmWckuigXZik";
    L110:
    L92:
        th = th;
        if (A0A[2].length() != 16) goto L96;
        String[] r6 = A0A;
        r6[1] = "6fSXCo91bn6LAd9tVoL5ppajSHGCeKrb";
        r6[3] = "7b6W6Np6OlCq8n45whdvZaRJ0dkqNrQI";
    L117:
        r0.close();     // Catch: Throwable -> L99 C0H -> L101
    L105:
        throw th;
    L99:
        e = move-exception;
        if (this.A08 == false) goto L105;
        Log.e(A0B, r2, e);
        goto L105
    L96:
        throw new RuntimeException();
    L75:
        if ((r0 instanceof C3922bi) == true) goto L112;
    L83:
        AnonymousClass89 r12 = this.A05.A07();     // Catch: Throwable -> L92
        long r15 = System.currentTimeMillis() - r29;
        String[] r7 = A0A;
        if (r7[0].length() == r7[4].length()) goto L87;
        String[] r8 = A0A;
        r8[0] = "1ebbv6sZsY";
        r8[4] = "jsueFKzO4";
    L108:
        r12.A9t(r29, r15, 0, 0, r21, null);     // Catch: Throwable -> L90
        throw e;     // Catch: Throwable -> L90
    L90:
        th = th;
        goto L117
    L87:
        A0A[6] = "KSAyepUp6Lv8t3ZYZ0KE3Pcqgz9Tryir";
        goto L108
    L112:
        r21 = ((C3922bi) r0).A06();     // Catch: Throwable -> L77
    L77:
        th = th;
        String[] r9 = A0A;
        if (r9[0].length() == r9[4].length()) goto L82;
        A0A[6] = "ImVXE49sB20dM2EoLXCVvjDoDOKBzvDP";
        goto L117
    L82:
        throw new RuntimeException();
    L63:
        th = th;
        goto L117
    L10:
        if (this.A08 == true) goto L119;
    L17:
        int r10 = r25.A03();     // Catch: Throwable -> L63 C0H -> L65
        int r11 = r0.length();     // Catch: Throwable -> L63 C0H -> L65
        if (A0A[2].length() != 16) goto L21;
        String[] r13 = A0A;
        r13[1] = "eTbeym3Ey2TfwhNFyBG6ZkfAKtzQxWab";
        r13[3] = "sd4JUTjhNLXLgefrlj4RQDt9w4Pjz5Uj";
        if (r11 >= 0) goto L27;
        boolean r14 = true;
    L25:
        if (r14 == true) goto L28;
    L31:
        if (r14 == true) goto L33;
        if (r10 < r11) goto L33;
    L114:
        if (r14 == false) goto L40;
        r25.A07();     // Catch: Throwable -> L45 C0H -> L67
    L42:
        int r22 = 0;
        if ((r0 instanceof C3922bi) == false) goto L47;
        r22 = ((C3922bi) r0).A06();     // Catch: Throwable -> L45 C0H -> L67
    L67:
        e = e;
    L68:
        String[] r16 = A0A;
        if (r16[1].charAt(5) == r16[3].charAt(5)) goto L106;
        A0A[2] = "FEvgLDxHgmJHNXql";
        goto L71
    L106:
        Exception e = new RuntimeException();
        throw e;
    L45:
        th = th;
    L47:
        this.A05.A07().A9t(r29, System.currentTimeMillis() - r29, r25.A03(), 0, r22, null);     // Catch: Throwable -> L59 C0H -> L61
        r0.close();     // Catch: Throwable -> L50 C0H -> L52
        return;
    L50:
        e = move-exception;
        if (this.A08 == false) goto L126;
        Log.e(A0B, r2, e);
        return;
    L126:
        return;
    L40:
        if (r25.A03() != r11) goto L58;
        r25.A07();     // Catch: Throwable -> L63 C0H -> L65
        goto L42
    L58:
        throw new C3924bk(A03(283, 20, 35));     // Catch: Throwable -> L59 C0H -> L61
    L61:
        e = e;
    L59:
        th = th;
    L33:
        r0.ADm(r10);     // Catch: Throwable -> L63 C0H -> L65
        byte[] buffer = new byte[Segment.SIZE];     // Catch: Throwable -> L63 C0H -> L65
    L34:
        int r4 = r0.read(buffer);     // Catch: Throwable -> L63 C0H -> L65
        if (r4 == (-1)) goto L114;
        r25.A08(buffer, r4);     // Catch: Throwable -> L45 C0H -> L67
        goto L34
    L28:
        boolean r17 = A07(r25);     // Catch: Throwable -> L45 C0H -> L67
        if (this.A08 == false) goto L31;
        String r1 = A03(149, 21, 44) + r26 + A03(22, 16, 73) + r17;     // Catch: Throwable -> L45 C0H -> L67
        goto L31
    L27:
        r14 = false;
        goto L25
    L21:
        throw new RuntimeException();
    L119:
        String r18 = A03(303, 15, 31) + r26 + A03(38, 11, 9) + r28;     // Catch: Throwable -> L45 C0H -> L67
        goto L17
    L15:
        e = e;
    L13:
        th = th;
        goto L117
    L5:
        String r19 = A03(333, 9, 65);
        if (r26.startsWith(r19) == false) goto L8;
        String localUrl2 = r26.substring(r19.length());
        r0 = A00(r24, localUrl2);
        goto L121
    L8:
        r0 = new C3922bi(r26, r27);
        goto L121
    }

    private void A06(C3923bj r7) {
        File r1 = r7.A04();     // Catch: Exception -> L7
        if (r1.exists() == false) goto L14;
        r7.A06();     // Catch: Exception -> L7
        boolean r5 = r1.delete();     // Catch: Exception -> L7
        if (this.A08 == false) goto L15;
        Log.i(A0B, A03(170, 52, 40) + r5);     // Catch: Exception -> L7
        return;
    L15:
        return;
    L14:
        return;
    L7:
        e = move-exception;
        if (this.A08 == false) goto L17;
        Log.e(A0B, A03(108, 23, 81), e);
        return;
    }

    private boolean A07(C3923bj r6) {
        r6.A05();     // Catch: C3921bh -> L3
        return true;
    L3:
        e = move-exception;
        boolean r3 = this.A08;
        if (A0A[6].charAt(7) == 'U') goto L12;
        A0A[6] = "AEs2mSbxTVyMZvMH4XlDgcN9VznTkYzp";
        if (r3 == false) goto L17;
        Log.e(A0B, A03(244, 19, 57), e);
        return false;
    L17:
        return false;
    L12:
        throw new RuntimeException();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.09 != com.facebook.ads.cache.config.CacheRequestConfig<T> */
    public final <T> AnonymousClass02<T> A08(AnonymousClass06 r14, AnonymousClass09<T> r15) {
        if (r15.A03() == false) goto L10;
        File r2 = this.A06.get(r14.A09);
        if (r2 == null) goto L8;
        this.A04.AEQ(r14.A09, true, r14);
        return r15.A00().A3M(r2, this.A04);
    L8:
        this.A04.AEQ(r14.A09, false, r14);
        return new AnonymousClass02(false, null);
    L10:
        String r9 = r14.A09;
        String r3 = r14.A04;
        StringBuilder r1 = new StringBuilder();
        String baseUrl = this.A03.A03(r9);
        String extension = r1.append(baseUrl).append(r3).toString();
        Map<String, Semaphore> r4 = this.A07;
        monitor-enter(r4);
        Semaphore r5 = this.A07.get(extension);     // Catch: Throwable -> L57
        if (r5 != null) goto L67;
        r5 = new Semaphore(1);     // Catch: Throwable -> L57
        this.A07.put(extension, r5);     // Catch: Throwable -> L57
    L67:
        monitor-exit(r4);     // Catch: Throwable -> L57
        r5.acquire();     // Catch: InterruptedException -> L36 Throwable -> L48
        File r6 = A02(r14, r9, extension, this.A01, r15);     // Catch: InterruptedException -> L36 Throwable -> L48
        if (r6 == null) goto L27;
        AnonymousClass02<T> r7 = r15.A00().A3M(r6, this.A04);     // Catch: InterruptedException -> L36 Throwable -> L48
        r5.release();
        Map<String, Semaphore> r8 = this.A07;
        monitor-enter(r8);
        this.A07.remove(extension);     // Catch: Throwable -> L24
        monitor-exit(r8);     // Catch: Throwable -> L24
        return r7;
    L24:
        th = move-exception;
        throw th;
    L27:
        AnonymousClass02<T> r10 = new AnonymousClass02(false, null);     // Catch: InterruptedException -> L36 Throwable -> L48
        r5.release();
        Map<String, Semaphore> r11 = this.A07;
        monitor-enter(r11);
        this.A07.remove(extension);     // Catch: Throwable -> L33
        monitor-exit(r11);     // Catch: Throwable -> L33
        return r10;
    L33:
        th = move-exception;
        throw th;
    L37:
        if (this.A08 == false) goto L39;
        StringBuilder r12 = new StringBuilder();     // Catch: Throwable -> L48
        String baseUrl2 = A03(97, 11, 22);     // Catch: Throwable -> L48
        StringBuilder r13 = r12.append(baseUrl2).append(r9);     // Catch: Throwable -> L48
        String baseUrl3 = A03(0, 22, 43);     // Catch: Throwable -> L48
        r13.append(baseUrl3).toString();     // Catch: Throwable -> L48
    L39:
        AnonymousClass02<T> r16 = new AnonymousClass02(false, null);     // Catch: Throwable -> L48
        r5.release();
        monitor-enter(this.A07);
        this.A07.remove(extension);     // Catch: Throwable -> L45
        return r16;
    L45:
        th = move-exception;
        throw th;
    L48:
        th = move-exception;
        r5.release();
        monitor-enter(this.A07);
        this.A07.remove(extension);     // Catch: Throwable -> L54
        throw th;
    L54:
        th = move-exception;
        throw th;
    L57:
        th = move-exception;
        throw th;
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass00
    public final AnonymousClass02<Bitmap> AFH(AnonymousClass06 r8, boolean r9) {
        return A08(r8, new AnonymousClass09(new C3930bq(r8.A01, r8.A00, this.A02.A04(), this.A02.A03(), r9)));
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.09 != com.facebook.ads.cache.config.CacheRequestConfig<java.io.File> */
    @Override // com.facebook.ads.redexgen.X.AnonymousClass00
    public final File AFI(AnonymousClass06 r3) {
        AnonymousClass09 r1 = new AnonymousClass09(new C3929bp());
        r1.A01(true);
        r1.A02(false);
        return (File) A08(r3, r1).A00();
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass00
    public final String AFJ(AnonymousClass06 r3) {
        return (String) A08(r3, new AnonymousClass09(new C3928bo())).A00();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.09 != com.facebook.ads.cache.config.CacheRequestConfig<java.lang.String> */
    @Override // com.facebook.ads.redexgen.X.AnonymousClass00
    public final String AFK(AnonymousClass06 r3) {
        AnonymousClass09 r1 = new AnonymousClass09(new C3928bo());
        r1.A01(true);
        r1.A02(false);
        return (String) A08(r3, r1).A00();
    }
}
