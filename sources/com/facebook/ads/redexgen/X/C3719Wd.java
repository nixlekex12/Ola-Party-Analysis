package com.facebook.ads.redexgen.X;

import android.util.Log;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.Metadata;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.ApicFrame;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.BinaryFrame;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.ChapterFrame;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.ChapterTocFrame;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.CommentFrame;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.GeobFrame;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.Id3Frame;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.PrivFrame;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.TextInformationFrame;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.UrlLinkFrame;
import com.google.android.gms.location.LocationRequest;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3719Wd implements DW {
    public static byte[] A01;
    public static String[] A02;
    public static final int A03 = 0;
    public static final InterfaceC3251Di A04 = null;
    public final InterfaceC3251Di A00;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static ChapterFrame A06(C3361Hz r14, int r15, int r16, boolean r17, int r18, InterfaceC3251Di r19) throws UnsupportedEncodingException {
        int r2 = r14.A06();
        int r6 = A02(r14.A00, r2);
        String r7 = new String(r14.A00, r2, r6 - r2, A0I(169, 10, 32));
        r14.A0Y(r6 + 1);
        int r8 = r14.A08();
        int r9 = r14.A08();
        long r10 = r14.A0M();
        if (r10 != 4294967295L) goto L5;
        r10 = -1;
    L5:
        long r12 = r14.A0M();
        if (r12 != 4294967295L) goto L8;
        r12 = -1;
    L8:
        ArrayList r1 = new ArrayList();
        int r3 = r2 + r15;
    L10:
        if (r14.A06() >= r3) goto L14;
        Id3Frame r0 = A0B(r16, r14, r17, r18, r19);
        if (r0 == null) goto L10;
        r1.add(r0);
        goto L10
    L14:
        Id3Frame[] r110 = new Id3Frame[r1.size()];
        r1.toArray(r110);
        return new ChapterFrame(r7, r8, r9, r10, r12, r110);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static GeobFrame A09(C3361Hz r9, int r10) throws UnsupportedEncodingException {
        int r6 = r9.A0E();
        String r7 = A0H(r6);
        byte[] r5 = new byte[r10 - 1];
        r9.A0c(r5, 0, r10 - 1);
        int r3 = A02(r5, 0);
        String r4 = new String(r5, 0, r3, A0I(169, 10, 32));
        int r1 = r3 + 1;
        int r0 = A03(r5, r1, r6);
        String r8 = A0K(r5, r1, r0, r7);
        int r2 = A00(r6) + r0;
        int r11 = A03(r5, r2, r6);
        return new GeobFrame(r4, r8, A0K(r5, r2, r11, r7), A0N(r5, A00(r6) + r11, r5.length));
    }

    public static String A0I(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 2);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A0L() {
        A01 = new byte[]{78, 8, 78, 8, 78, 8, 44, 106, 44, 106, 44, 106, 44, 106, 89, 85, 19, 7, 20, 24, 16, 38, 28, 15, 16, 72, 91, 126, 107, 126, Utf8.REPLACEMENT_BYTE, 107, 112, 112, Utf8.REPLACEMENT_BYTE, 108, 119, 112, 109, 107, Utf8.REPLACEMENT_BYTE, 107, 112, Utf8.REPLACEMENT_BYTE, 125, 122, Utf8.REPLACEMENT_BYTE, 126, 113, Utf8.REPLACEMENT_BYTE, 86, 91, 44, Utf8.REPLACEMENT_BYTE, 107, 126, 120, 22, 49, 57, 60, 53, 52, 112, 36, Utf8.REPLACEMENT_BYTE, 112, 52, 53, 51, Utf8.REPLACEMENT_BYTE, 52, 53, 112, 54, 34, 49, 61, 53, 106, 112, 57, 52, 109, 119, 80, 88, 93, 84, 85, 17, 69, 94, 17, 71, 80, 93, 88, 85, 80, 69, 84, 17, 120, 117, 2, 17, 69, 80, 86, 17, 70, 88, 69, 89, 17, 92, 80, 91, 94, 67, 103, 84, 67, 66, 88, 94, 95, 12, 4, 48, 35, 47, 39, 98, 49, 43, 56, 39, 98, 39, 58, 33, 39, 39, 38, 49, 98, 48, 39, 47, 35, 43, 44, 43, 44, 37, 98, 54, 35, 37, 98, 38, 35, 54, 35, 71, 74, 61, 107, 113, 109, 15, 26, 26, 23, 27, 15, 19, 88, 117, 34, 85, 116, 114, 126, 117, 116, 99, 97, 89, 91, 66, 66, 87, 86, 18, 123, 118, 1, 18, 70, 83, 85, 18, 69, 91, 70, 90, 18, 95, 83, 88, 93, 64, 100, 87, 64, 65, 91, 93, 92, 15, 0, 18, 83, 92, 86, 18, 71, 92, 86, 87, 84, 91, 92, 87, 86, 18, 81, 93, 95, 66, 64, 87, 65, 65, 91, 93, 92, 18, 65, 81, 90, 87, 95, 87, 116, 76, 78, 87, 87, 66, 67, 7, 110, 99, 20, 7, 83, 70, 64, 7, 80, 78, 83, 79, 7, 82, 73, 84, 82, 87, 87, 72, 85, 83, 66, 67, 7, 74, 70, 77, 72, 85, 113, 66, 85, 84, 78, 72, 73, 26, 28, 36, 38, Utf8.REPLACEMENT_BYTE, Utf8.REPLACEMENT_BYTE, 38, 33, 40, 111, 58, 33, 60, 58, Utf8.REPLACEMENT_BYTE, Utf8.REPLACEMENT_BYTE, 32, 61, 59, 42, 43, 111, 44, 32, 34, Utf8.REPLACEMENT_BYTE, 61, 42, 60, 60, 42, 43, 111, 32, 61, 111, 42, 33, 44, 61, 54, Utf8.REPLACEMENT_BYTE, 59, 42, 43, 111, 41, 61, 46, 34, 42, 62, 50, 50, 50, 31, 30, 12, 103, 123, 124, 62, Utf8.REPLACEMENT_BYTE, 45, 70, 90, 93, 41, 46, 54, 55, 37, 78, 91, 68, 127, 116, 105, 97, 116, 114, 101, 116, 117, 49, 119, 120, 99, 98, 101, 49, 101, 121, 99, 116, 116, 49, 115, 104, 101, 116, 98, 49, 126, 119, 49, 88, 85, 34, 49, 101, 112, 118, 49, 121, 116, 112, 117, 116, 99, 43, 49, 19, 40, 53, 51, 54, 54, 41, 52, 50, 35, 34, 102, 37, 46, 39, 52, 39, 37, 50, 35, 52, 102, 35, 40, 37, 41, 34, 47, 40, 33, 97, 110, 110, 110, 70, 66, 78, 72, 74, 0, 21, 17, 29, 27, 25, 83, 22, 12, 25, 27, 81, 85, 89, 95, 93, 23, 82, 72, 95};
    }

    static {
        A02 = new String[]{"mDpfQ0Mg1qMGU0sRUyB4w0yHI9AflFxL", "HrWFAZbBmLlJHBGWXoy88PVYdiXTIEfW", "ZQEIpFlmPj9dChjEJf3cuXBCToBvQGIn", "RQPpjxLwn1F2LqLyPS6YhTLdMSPVP9VK", "XPMzSAYF2Koz19PEH34p5", "swwfqTWHhic8XQtgs9vSQ", "6JbQXNgGm6Rlu9UTMBxnLLi5Rd7F6qFb", "jePmV9Iz"};
        A0L();
        A04 = new C3720We();
        A03 = IF.A08(A0I(166, 3, 12));
    }

    public C3719Wd() {
        this(null);
    }

    public C3719Wd(InterfaceC3251Di r1) {
        this.A00 = r1;
    }

    public static int A00(int r1) {
        if (r1 != 0) goto L4;
    L5:
        return 1;
    L4:
        if (r1 == 3) goto L5;
        return 2;
    }

    public static int A01(C3361Hz r7, int r8) {
        byte[] r5 = r7.A00;
        int r9 = r7.A06();
    L4:
        if ((r9 + 1) >= r8) goto L15;
        int i = r5[r9];
        if ((i & 255) != 255) goto L12;
        if (r5[r9 + 1] != 0) goto L12;
        int r6 = r9 + 2;
        int r4 = r9 + 1;
        int r3 = (r8 - r9) - 2;
        String[] r2 = A02;
        String r1 = r2[0];
        String r10 = r2[6];
        int i2 = r1.charAt(4);
        if (i2 == r10.charAt(4)) goto L14;
        A02[1] = "GmDFLtMXmPbGQOJzrAUGcq8JFdShu0kr";
        System.arraycopy(r5, r6, r5, r4, r3);
        r8 = r8 - 1;
        goto L12
    L14:
        throw new RuntimeException();
    L12:
        r9 = r9 + 1;
        goto L4
    L15:
        return r8;
    }

    public static int A02(byte[] r1, int r2) {
    L2:
        int i = r1.length;
        if (r2 >= i) goto L8;
        int i2 = r1[r2];
        if (i2 == 0) goto L6;
        r2 = r2 + 1;
        goto L2
    L6:
        return r2;
    L8:
        int i3 = r1.length;
        return i3;
    }

    public static int A03(byte[] r2, int r3, int r4) {
        int r1 = A02(r2, r3);
        if (r4 != 0) goto L5;
    L6:
        return r1;
    L5:
        if (r4 == 3) goto L6;
    L7:
        int terminationPos = r2.length;
        if (r1 >= (terminationPos - 1)) goto L15;
        int terminationPos2 = r1 % 2;
        if (terminationPos2 != 0) goto L14;
        int terminationPos3 = r1 + 1;
        if (r2[terminationPos3] != 0) goto L14;
        return r1;
    L14:
        int terminationPos4 = r1 + 1;
        r1 = A02(r2, terminationPos4);
        goto L7
    L15:
        int terminationPos5 = r2.length;
        return terminationPos5;
    }

    public static ApicFrame A04(C3361Hz r9, int r10, int r11) throws UnsupportedEncodingException {
        int descriptionStartIndex = r9.A0E();
        String r5 = A0H(descriptionStartIndex);
        int encoding = r10 - 1;
        byte[] r4 = new byte[encoding];
        int encoding2 = r10 - 1;
        r9.A0c(r4, 0, encoding2);
        String r3 = A0I(458, 6, 45);
        String r7 = A0I(169, 10, 32);
        if (r11 != 2) goto L9;
        int r2 = 2;
        String r8 = r3 + IF.A0M(new String(r4, 0, 3, r7));
        if (A0I(474, 9, 58).equals(r8) == false) goto L7;
        r8 = A0I(464, 10, 126);
    L7:
        int encoding3 = r2 + 1;
        int r12 = r4[encoding3] & 255;
        int r1 = r2 + 2;
        int mimeTypeEndIndex = A03(r4, r1, descriptionStartIndex);
        int encoding4 = mimeTypeEndIndex - r1;
        String r6 = new String(r4, r1, encoding4, r5);
        int r13 = A00(descriptionStartIndex) + mimeTypeEndIndex;
        int encoding5 = r4.length;
        return new ApicFrame(r8, r6, r12, A0N(r4, r13, encoding5));
    L9:
        r2 = A02(r4, 0);
        r8 = IF.A0M(new String(r4, 0, r2, r7));
        if (r8.indexOf(47) != (-1)) goto L7;
        r8 = r3 + r8;
        goto L7
    }

    public static BinaryFrame A05(C3361Hz r2, int r3, String r4) {
        byte[] r1 = new byte[r3];
        r2.A0c(r1, 0, r3);
        return new BinaryFrame(r4, r1);
    }

    public static ChapterTocFrame A07(C3361Hz r13, int r14, int r15, boolean r16, int framePosition, InterfaceC3251Di r18) throws UnsupportedEncodingException {
        int r4 = r13.A06();
        int r6 = A02(r13.A00, r4);
        String r7 = A0I(169, 10, 32);
        String r9 = new String(r13.A00, r4, r6 - r4, r7);
        r13.A0Y(r6 + 1);
        int framePosition2 = r13.A0E();
        boolean r11 = false;
        if ((framePosition2 & 2) == 0) goto L11;
        boolean r10 = true;
    L6:
        if ((framePosition2 & 1) == 0) goto L8;
        r11 = true;
    L8:
        int r8 = r13.A0E();
        String[] r12 = new String[r8];
        int r5 = 0;
    L9:
        if (r5 >= r8) goto L12;
        int startIndex = r13.A06();
        int i = A02(r13.A00, startIndex);
        int framePosition3 = i - startIndex;
        r12[r5] = new String(r13.A00, startIndex, framePosition3, r7);
        r13.A0Y(i + 1);
        r5 = r5 + 1;
        goto L9
    L12:
        ArrayList r3 = new ArrayList();
        int r17 = r4 + r14;
    L14:
        if (r13.A06() >= r17) goto L22;
        String[] r2 = A02;
        String r1 = r2[4];
        String r0 = r2[5];
        int framePosition4 = r1.length();
        if (framePosition4 != r0.length()) goto L18;
        String[] r19 = A02;
        r19[4] = "YQsr0udxa6AlS4ZOrNFlw";
        r19[5] = "dBU8ocTiI6WLc8wZTOIXb";
        Id3Frame r20 = A0B(r15, r13, r16, framePosition, r18);
        if (r20 == null) goto L14;
        r3.add(r20);
        goto L14
    L18:
        throw new RuntimeException();
    L22:
        Id3Frame[] r110 = new Id3Frame[r3.size()];
        r3.toArray(r110);
        return new ChapterTocFrame(r9, r10, r11, r12, r110);
    L11:
        r10 = false;
        goto L6
    }

    public static CommentFrame A08(C3361Hz r7, int r8) throws UnsupportedEncodingException {
        if (r8 >= 4) goto L6;
        return null;
    L6:
        int textStartIndex = r7.A0E();
        String r5 = A0H(textStartIndex);
        byte[] r0 = new byte[3];
        r7.A0c(r0, 0, 3);
        String description = new String(r0, 0, 3);
        int encoding = r8 - 4;
        byte[] data = new byte[encoding];
        int encoding2 = r8 - 4;
        r7.A0c(data, 0, encoding2);
        int encoding3 = A03(data, 0, textStartIndex);
        String language = new String(data, 0, encoding3, r5);
        int r1 = A00(textStartIndex) + encoding3;
        int encoding4 = A03(data, r1, textStartIndex);
        String charset = A0K(data, r1, encoding4, r5);
        return new CommentFrame(description, language, charset);
    }

    public static Dj A0A(C3361Hz r9) {
        int r4 = r9.A04();
        String r7 = A0I(179, 10, 19);
        if (r4 >= 10) goto L6;
        Log.w(r7, A0I(26, 31, 29));
        return null;
    L6:
        int r5 = r9.A0G();
        int id = A03;
        if (r5 == id) goto L10;
        Log.w(r7, A0I(376, 48, 19) + r5);
        return null;
    L10:
        int r6 = r9.A0E();
        boolean r3 = true;
        r9.A0Z(1);
        int framesSize = r9.A0E();
        int r2 = r9.A0D();
        if (r6 != 2) goto L20;
        int id2 = framesSize & 64;
        if (id2 == 0) goto L18;
        int id3 = 1;
    L15:
        if (id3 == 0) goto L26;
        Log.w(r7, A0I(189, 68, 48));
        return null;
    L26:
        if (r6 >= 4) goto L31;
        int id4 = framesSize & org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3;
        if (id4 == 0) goto L31;
    L30:
        return new Dj(r6, r3, r2);
    L31:
        r3 = false;
        goto L30
    L18:
        id3 = 0;
        goto L15
    L20:
        if (r6 != 3) goto L33;
        int id5 = framesSize & 64;
        if (id5 == 0) goto L32;
        int id6 = 1;
    L24:
        if (id6 == 0) goto L26;
        int id7 = r9.A08();
        r9.A0Z(id7);
        r2 = r2 - (id7 + 4);
        goto L26
    L32:
        id6 = 0;
        goto L24
    L33:
        if (r6 != 4) goto L46;
        int id8 = framesSize & 64;
        if (id8 == 0) goto L45;
        int id9 = 1;
    L37:
        if (id9 == 0) goto L39;
        int majorVersion = r9.A0D();
        int id10 = majorVersion - 4;
        r9.A0Z(id10);
        r2 = r2 - majorVersion;
    L39:
        int id11 = framesSize & 16;
        if (id11 == 0) goto L44;
        int id12 = 1;
    L42:
        if (id12 == 0) goto L26;
        r2 = r2 - 10;
        goto L26
    L44:
        id12 = 0;
        goto L42
    L45:
        id9 = 0;
        goto L37
    L46:
        Log.w(r7, A0I(257, 46, 37) + r6);
        return null;
    }

    public static Id3Frame A0B(int flags, C3361Hz r26, boolean r27, int r28, InterfaceC3251Di r29) {
        int frameId1 = r26.A0E();
        int frameId0 = r26.A0E();
        int r8 = r26.A0E();
        if (flags < 3) goto L26;
        int r7 = r26.A0E();
    L6:
        if (flags != 4) goto L23;
        int r2 = r26.A0H();
        if (r27 == true) goto L22;
        int flags2 = (((r2 & 255) | (((r2 >> 8) & 255) << 7)) | (((r2 >> 16) & 255) << 14)) | (((r2 >> 24) & 255) << 21);
    L10:
        if (flags < 3) goto L21;
        int frameId3 = r26.A0I();
    L13:
        if (frameId1 != 0) goto L27;
        if (frameId0 != 0) goto L27;
        if (r8 != 0) goto L27;
        if (r7 != 0) goto L27;
        if (flags2 != 0) goto L27;
        if (frameId3 != 0) goto L27;
        r26.A0Y(r26.A07());
        return null;
    L27:
        int nextFramePosition = r26.A06() + flags2;
        int r14 = r26.A07();
        String r4 = A0I(179, 10, 19);
        if (nextFramePosition <= r14) goto L32;
        Log.w(r4, A0I(129, 37, 64));
        r26.A0Y(r26.A07());
        return null;
    L32:
        if (r29 != null) goto L34;
    L37:
        int r17 = 0;
        boolean r16 = false;
        int frameSize = 0;
        int nextFramePosition2 = 0;
        int flags3 = 0;
        if (flags != 3) goto L57;
        if ((frameId3 & org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3) == 0) goto L55;
        nextFramePosition2 = 1;
    L43:
        if ((frameId3 & 64) == 0) goto L54;
        r16 = true;
    L46:
        if ((frameId3 & 32) == 0) goto L53;
        flags3 = 1;
    L48:
        r17 = nextFramePosition2;
    L49:
        if (r17 != 0) goto L51;
        if (r16 == true) goto L51;
        if (flags3 == 0) goto L85;
        flags2 = flags2 - 1;
        r26.A0Z(1);
    L85:
        if (nextFramePosition2 == 0) goto L87;
        flags2 = flags2 - 4;
        r26.A0Z(4);
    L87:
        if (frameSize == 0) goto L183;
        flags2 = A01(r26, flags2);
    L183:
        if (frameId1 != 84) goto L97;
        if (frameId0 != 88) goto L97;
        if (r8 != 88) goto L97;
        if (flags == 2) goto L95;
        if (r7 != 88) goto L97;
    L95:
        Id3Frame r13 = A0D(r26, flags2);     // Catch: UnsupportedEncodingException -> L173 Throwable -> L176
    L165:
        if (r13 != null) goto L167;
        Log.w(r4, A0I(57, 27, 82) + A0J(flags, frameId1, frameId0, r8, r7) + A0I(14, 12, 119) + flags2);     // Catch: UnsupportedEncodingException -> L173 Throwable -> L176
    L167:
        r26.A0Y(nextFramePosition);
        String[] r3 = A02;
        if (r3[0].charAt(4) == r3[6].charAt(4)) goto L172;
        String[] r5 = A02;
        r5[0] = "Dtpy20dKfpjr6GTNw3SVg8ra0l6IUEaG";
        r5[6] = "adhGTkdPtMJ1tGydAzIftpfQfU5S2oNR";
        return r13;
    L172:
        throw new RuntimeException();
    L97:
        if (frameId1 != 84) goto L100;
        String id = A0J(flags, frameId1, frameId0, r8, r7);     // Catch: UnsupportedEncodingException -> L173 Throwable -> L176
        r13 = A0E(r26, flags2, id);     // Catch: UnsupportedEncodingException -> L173 Throwable -> L176
        goto L165
    L100:
        if (frameId1 != 87) goto L106;
        if (frameId0 != 88) goto L106;
        if (r8 != 88) goto L106;
        if (flags == 2) goto L105;
        if (r7 != 88) goto L106;
    L105:
        r13 = A0F(r26, flags2);     // Catch: UnsupportedEncodingException -> L173 Throwable -> L176
    L106:
        if (frameId1 != 87) goto L109;
        String id2 = A0J(flags, frameId1, frameId0, r8, r7);     // Catch: UnsupportedEncodingException -> L173 Throwable -> L176
        r13 = A0G(r26, flags2, id2);     // Catch: UnsupportedEncodingException -> L173 Throwable -> L176
        goto L165
    L109:
        if (frameId1 != 80) goto L121;
        if (frameId0 != 82) goto L121;
        if (r8 != 73) goto L121;
        String[] r15 = A02;
        if (r15[3].charAt(18) == r15[2].charAt(18)) goto L118;
        A02[7] = "TpWBQOHSHz";
        if (r7 != 86) goto L121;
    L119:
        r13 = A0C(r26, flags2);     // Catch: UnsupportedEncodingException -> L173 Throwable -> L176
        goto L165
    L118:
        if (r7 == 86) goto L119;
    L121:
        if (frameId1 == 71) goto L123;
    L129:
        String[] r18 = A02;
        String r19 = r18[3];
        String r110 = r18[2];
        int frameId4 = r19.charAt(18);
        if (frameId4 == r110.charAt(18)) goto L182;
        A02[1] = "1pyFPk3tXqgthrOgLBh9Cc6ujVWwqIgx";
        if (flags != 2) goto L138;
        if (frameId1 != 80) goto L143;
        if (frameId0 != 73) goto L143;
        if (r8 != 67) goto L143;
    L142:
        r13 = A04(r26, flags2, flags);     // Catch: UnsupportedEncodingException -> L173 Throwable -> L176
    L143:
        if (frameId1 != 67) goto L151;
        if (frameId0 != 79) goto L151;
        if (r8 != 77) goto L151;
        if (r7 == 77) goto L149;
        if (flags != 2) goto L151;
    L149:
        r13 = A08(r26, flags2);     // Catch: UnsupportedEncodingException -> L173 Throwable -> L176
    L151:
        if (frameId1 == 67) goto L153;
    L158:
        if (frameId1 == 67) goto L160;
    L164:
        String id3 = A0J(flags, frameId1, frameId0, r8, r7);     // Catch: UnsupportedEncodingException -> L173 Throwable -> L176
        r13 = A05(r26, flags2, id3);     // Catch: UnsupportedEncodingException -> L173 Throwable -> L176
        goto L165
    L160:
        if (frameId0 != 84) goto L164;
        if (r8 != 79) goto L164;
        if (r7 != 67) goto L164;
        r13 = A07(r26, flags2, flags, r27, r28, r29);     // Catch: UnsupportedEncodingException -> L173 Throwable -> L176
        goto L165
    L153:
        if (frameId0 != 72) goto L158;
        if (r8 != 65) goto L158;
        if (r7 != 80) goto L158;
        r13 = A06(r26, flags2, flags, r27, r28, r29);     // Catch: UnsupportedEncodingException -> L173 Throwable -> L176
        goto L165
    L138:
        if (frameId1 != 65) goto L143;
        if (frameId0 != 80) goto L143;
        if (r8 != 73) goto L143;
        if (r7 != 67) goto L143;
    L182:
        throw new RuntimeException();
    L123:
        if (frameId0 != 69) goto L129;
        if (r8 != 79) goto L129;
        if (r7 == 66) goto L128;
        if (flags != 2) goto L129;
    L128:
        r13 = A09(r26, flags2);     // Catch: UnsupportedEncodingException -> L173 Throwable -> L176
    L173:
        Log.w(r4, A0I(424, 30, 68));     // Catch: Throwable -> L176
        r26.A0Y(nextFramePosition);
        return null;
    L176:
        e = move-exception;
        r26.A0Y(nextFramePosition);
        throw e;
    L51:
        Log.w(r4, A0I(303, 50, 77));
        r26.A0Y(nextFramePosition);
        return null;
    L53:
        flags3 = 0;
        goto L48
    L54:
        r16 = false;
        goto L46
    L55:
        nextFramePosition2 = 0;
        goto L43
    L57:
        if (flags != 4) goto L49;
        if ((frameId3 & 64) == 0) goto L82;
        flags3 = 1;
    L61:
        int nextFramePosition3 = frameId3 & 8;
        if (A02[7].length() == 9) goto L182;
        A02[1] = "HxLFBObUGoObUPku8sA9h7LrWEHKW34t";
        if (nextFramePosition3 == 0) goto L81;
        r17 = 1;
    L67:
        if ((frameId3 & 4) == 0) goto L80;
        r16 = true;
    L70:
        if ((frameId3 & 2) == 0) goto L79;
        frameSize = 1;
    L73:
        if ((frameId3 & 1) == 0) goto L78;
        nextFramePosition2 = 1;
    L76:
        if (A02[7].length() == 9) goto L180;
        A02[1] = "76YFuh7tw8gcxzUEh5emTmdExIUmXPMQ";
        goto L49
    L180:
        throw new RuntimeException();
    L78:
        nextFramePosition2 = 0;
        goto L76
    L79:
        frameSize = 0;
        goto L73
    L80:
        r16 = false;
        goto L70
    L81:
        r17 = 0;
        goto L67
    L82:
        flags3 = 0;
        goto L61
    L34:
        if (r29.A5a(flags, frameId1, frameId0, r8, r7) == true) goto L37;
        r26.A0Y(nextFramePosition);
        return null;
    L21:
        frameId3 = 0;
        goto L13
    L22:
        flags2 = r2;
        goto L10
    L23:
        if (flags != 3) goto L25;
        flags2 = r26.A0H();
        goto L10
    L25:
        flags2 = r26.A0G();
        goto L10
    L26:
        r7 = 0;
        goto L6
    }

    public static PrivFrame A0C(C3361Hz r6, int r7) throws UnsupportedEncodingException {
        byte[] r5 = new byte[r7];
        r6.A0c(r5, 0, r7);
        int r3 = A02(r5, 0);
        return new PrivFrame(new String(r5, 0, r3, A0I(169, 10, 32)), A0N(r5, r3 + 1, r5.length));
    }

    public static TextInformationFrame A0D(C3361Hz r6, int r7) throws UnsupportedEncodingException {
        if (r7 >= 1) goto L6;
        return null;
    L6:
        int valueStartIndex = r6.A0E();
        String r3 = A0H(valueStartIndex);
        int encoding = r7 - 1;
        byte[] data = new byte[encoding];
        int encoding2 = r7 - 1;
        r6.A0c(data, 0, encoding2);
        int encoding3 = A03(data, 0, valueStartIndex);
        String description = new String(data, 0, encoding3, r3);
        int r1 = A00(valueStartIndex) + encoding3;
        int encoding4 = A03(data, r1, valueStartIndex);
        String r4 = A0K(data, r1, encoding4, r3);
        String charset = A0I(353, 4, LocationRequest.PRIORITY_LOW_POWER);
        return new TextInformationFrame(charset, description, r4);
    }

    public static TextInformationFrame A0E(C3361Hz r6, int r7, String r8) throws UnsupportedEncodingException {
        if (r7 >= 1) goto L5;
        return null;
    L5:
        int r1 = r6.A0E();
        String r4 = A0H(r1);
        int encoding = r7 - 1;
        byte[] data = new byte[encoding];
        int encoding2 = r7 - 1;
        r6.A0c(data, 0, encoding2);
        int encoding3 = A03(data, 0, r1);
        return new TextInformationFrame(r8, null, new String(data, 0, encoding3, r4));
    }

    public static UrlLinkFrame A0F(C3361Hz r7, int r8) throws UnsupportedEncodingException {
        if (r8 >= 1) goto L6;
        return null;
    L6:
        int descriptionEndIndex = r7.A0E();
        String r2 = A0H(descriptionEndIndex);
        int encoding = r8 - 1;
        byte[] r6 = new byte[encoding];
        int encoding2 = r8 - 1;
        r7.A0c(r6, 0, encoding2);
        int encoding3 = A03(r6, 0, descriptionEndIndex);
        String r5 = new String(r6, 0, encoding3, r2);
        int r4 = A00(descriptionEndIndex) + encoding3;
        String r3 = A0K(r6, r4, A02(r6, r4), A0I(169, 10, 32));
        String charset = A0I(454, 4, 52);
        return new UrlLinkFrame(charset, r5, r3);
    }

    public static UrlLinkFrame A0G(C3361Hz r6, int r7, String r8) throws UnsupportedEncodingException {
        byte[] r5 = new byte[r7];
        r6.A0c(r5, 0, r7);
        return new UrlLinkFrame(r8, null, new String(r5, 0, A02(r5, 0), A0I(169, 10, 32)));
    }

    public static String A0H(int r3) {
        String r0 = A0I(169, 10, 32);
        switch(r3) {
            case 0: goto L15;
            case 1: goto L14;
            case 2: goto L12;
            case 3: goto L5;
            default: goto L4;
        };
    L4:
        return r0;
    L5:
        String r4 = A0I(371, 5, 97);
        String[] r2 = A02;
        String r1 = r2[0];
        String r5 = r2[6];
        if (r1.charAt(4) == r5.charAt(4)) goto L10;
        A02[7] = "WB3CnC";
        return r4;
    L10:
        throw new RuntimeException();
    L15:
        return r0;
    L12:
        return A0I(363, 8, LocationRequest.PRIORITY_NO_POWER);
    L14:
        return A0I(357, 6, 72);
    }

    public static String A0J(int r7, int r8, int r9, int r10, int r11) {
        if (r7 != 2) goto L7;
        return String.format(Locale.US, A0I(0, 6, LocationRequest.PRIORITY_NO_POWER), new Object[]{Integer.valueOf(r8), Integer.valueOf(r9), Integer.valueOf(r10)});
    L7:
        return String.format(Locale.US, A0I(6, 8, 11), new Object[]{Integer.valueOf(r8), Integer.valueOf(r9), Integer.valueOf(r10), Integer.valueOf(r11)});
    }

    public static String A0K(byte[] r1, int r2, int r3, String r4) throws UnsupportedEncodingException {
        if (r3 > r2) goto L4;
    L5:
        String[] r5 = A02;
        String r6 = r5[4];
        String r0 = r5[5];
        if (r6.length() != r0.length()) goto L8;
        String[] r7 = A02;
        r7[0] = "r4Qi0WBzOYfLLA4UC9s9DAK76ksjAQPp";
        r7[6] = "c5jPrSHyFK7RFs6Pjjym9ojkSMFCl1O5";
        return A0I(0, 0, 121);
    L8:
        throw new RuntimeException();
    L4:
        if (r3 > r1.length) goto L5;
        return new String(r1, r2, r3 - r2, r4);
    }

    public static boolean A0M(C3361Hz r16, int r17, int r18, boolean r19) {
        int id = r16.A06();
    L73:
        int r0 = r16.A04();     // Catch: Throwable -> L70
        boolean r110 = true;
        if (r0 < r18) goto L68;
        if (r17 >= 3) goto L75;
        int r1 = r16.A0G();     // Catch: Throwable -> L66
        long r2 = r16.A0G();     // Catch: Throwable -> L66
        int r8 = 0;
    L10:
        if (r1 != 0) goto L17;
        if (r2 != 0) goto L17;
        if (r8 != 0) goto L17;
        r16.A0Y(id);
        return true;
    L17:
        if (r17 != 4) goto L28;
        if (r19 == true) goto L28;
        if ((8421504 & r2) != 0) goto L21;
        long r11 = (r2 & 255) | (((r2 >> 8) & 255) << 7);
        String[] r5 = A02;
        if (r5[4].length() != r5[5].length()) goto L26;
        String[] r6 = A02;
        r6[0] = "WW8harr0n1WVcE671SufvW5i3HFI8G3E";
        r6[6] = "cs8JhXohJ41Zu2keAfctBKv0IiLyHEBA";
        r2 = (((r2 >> 24) & 255) << 21) | (r11 | (((r2 >> 16) & 255) << 14));
        goto L28
    L26:
        throw new RuntimeException();
    L21:
        r16.A0Y(id);
        return false;
    L28:
        boolean hasDataLength = false;
        boolean r12 = false;
        if (r17 == 4) goto L31;
        if (r17 == 3) goto L52;
    L36:
        int r7 = 0;
        String[] r4 = A02;
        if (r4[4].length() == r4[5].length()) goto L46;
        if (hasDataLength == false) goto L40;
    L39:
        r7 = 0 + 1;
    L40:
        if (r12 == false) goto L43;
        r7 = r7 + 4;
    L43:
        if (r2 < r7) goto L44;
        int minimumFrameSize = r16.A04();     // Catch: Throwable -> L66
        if (minimumFrameSize < r2) goto L64;
        int minimumFrameSize2 = (int) r2;     // Catch: Throwable -> L66
        r16.A0Z(minimumFrameSize2);     // Catch: Throwable -> L66
        goto L73
    L64:
        r16.A0Y(id);
        return false;
    L44:
        r16.A0Y(id);
        return false;
    L46:
        String[] r9 = A02;
        r9[3] = "otGI0hsmNkIa4sbMlKQFq5zev1M8Vgvr";
        r9[2] = "hsxwZKJ37TLGlj6U8xTCexdOCMrqimac";
        if (hasDataLength == false) goto L40;
    L52:
        int minimumFrameSize3 = r8 & 32;
        if (minimumFrameSize3 == 0) goto L59;
        hasDataLength = true;
    L55:
        int minimumFrameSize4 = r8 & org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3;
        if (minimumFrameSize4 == 0) goto L58;
    L57:
        r12 = r110;
        goto L36
    L58:
        r110 = false;
        goto L57
    L59:
        hasDataLength = false;
        goto L55
    L31:
        if ((r8 & 64) == 0) goto L50;
        hasDataLength = true;
    L34:
        if ((r8 & 1) == 0) goto L49;
    L35:
        r12 = r110;
        goto L36
    L49:
        r110 = false;
        goto L35
    L50:
        hasDataLength = false;
        goto L34
    L75:
        r1 = r16.A08();     // Catch: Throwable -> L66
        r2 = r16.A0M();     // Catch: Throwable -> L66
        r8 = r16.A0I();     // Catch: Throwable -> L66
    L66:
        th = th;
    L71:
        r16.A0Y(id);
        throw th;
    L68:
        r16.A0Y(id);
        return true;
    L70:
        th = th;
        goto L71
    }

    public static byte[] A0N(byte[] r0, int r1, int r2) {
        if (r2 > r1) goto L6;
        return new byte[0];
    L6:
        return Arrays.copyOfRange(r0, r1, r2);
    }

    public final Metadata A0O(byte[] r9, int r10) {
        ArrayList r2 = new ArrayList();
        C3361Hz r3 = new C3361Hz(r9, r10);
        Dj r7 = A0A(r3);
        if (r7 != null) goto L5;
        return null;
    L5:
        int startPosition = r3.A06();
        if (Dj.A00(r7) != 2) goto L23;
        int frameHeaderSize = 6;
    L8:
        int r1 = Dj.A01(r7);
        if (Dj.A02(r7) == false) goto L11;
        r1 = A01(r3, Dj.A01(r7));
    L11:
        r3.A0X(startPosition + r1);
        boolean r4 = false;
        if (A0M(r3, Dj.A00(r7), frameHeaderSize, false) == true) goto L19;
        if (Dj.A00(r7) == 4) goto L16;
    L26:
        Log.w(A0I(179, 10, 19), A0I(84, 45, 51) + Dj.A00(r7));
        return null;
    L16:
        if (A0M(r3, 4, frameHeaderSize, true) == false) goto L26;
        r4 = true;
    L19:
        if (r3.A04() < frameHeaderSize) goto L25;
        Id3Frame r0 = A0B(Dj.A00(r7), r3, r4, frameHeaderSize, this.A00);
        if (r0 == null) goto L19;
        r2.add(r0);
        goto L19
    L25:
        return new Metadata(r2);
    L23:
        frameHeaderSize = 10;
        goto L8
    }

    @Override // com.facebook.ads.redexgen.X.DW
    public final Metadata A51(E3 r3) {
        ByteBuffer buffer = r3.A01;
        return A0O(buffer.array(), buffer.limit());
    }
}
