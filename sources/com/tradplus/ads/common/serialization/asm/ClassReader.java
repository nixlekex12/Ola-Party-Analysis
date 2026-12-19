package com.tradplus.ads.common.serialization.asm;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import okio.Segment;
import okio.Utf8;

/* JADX INFO: loaded from: classes4.dex */
public class ClassReader {
    public final byte[] b;
    public final int header;
    private final int[] items;
    private final int maxStringLength;
    private boolean readAnnotations;
    private final String[] strings;

    public ClassReader(InputStream r9, boolean r10) {
        this.readAnnotations = r10;
        ByteArrayOutputStream r11 = new ByteArrayOutputStream();
        byte[] r0 = new byte[Segment.SHARE_MINIMUM];
    L3:
        int r1 = r9.read(r0);
        int r3 = 0;
        if (r1 == (-1)) goto L5;
        if (r1 <= 0) goto L3;
        r11.write(r0, 0, r1);
        goto L3
    L5:
        r9.close();
        this.b = r11.toByteArray();
        int r12 = readUnsignedShort(8);
        this.items = new int[r12];
        this.strings = new String[r12];
        int r13 = 10;
        int r2 = 1;
    L6:
        if (r2 >= r12) goto L26;
        int r4 = r13 + 1;
        this.items[r2] = r4;
        byte r5 = this.b[r13];
        int r6 = 5;
        if (r5 != 1) goto L10;
        r6 = readUnsignedShort(r4) + 3;
        if (r6 <= r3) goto L25;
        r3 = r6;
    L25:
        r13 = r13 + r6;
        r2 = r2 + 1;
        goto L6
    L10:
        if (r5 != 15) goto L12;
        r6 = 4;
        goto L25
    L12:
        if (r5 == 18) goto L25;
        if (r5 == 3) goto L25;
        if (r5 == 4) goto L25;
        if (r5 != 5) goto L17;
    L20:
        r6 = 9;
        r2 = r2 + 1;
        goto L25
    L17:
        if (r5 == 6) goto L20;
        switch(r5) {
            case 9: goto L25;
            case 10: goto L25;
            case 11: goto L25;
            case 12: goto L25;
            default: goto L19;
        };
    L19:
        r6 = 3;
        goto L25
    L26:
        this.maxStringLength = r3;
        this.header = r13;
    }

    private int getAttributes() {
        int r0 = this.header;
        int r1 = (r0 + 8) + (readUnsignedShort(r0 + 6) * 2);
        int r2 = readUnsignedShort(r1);
    L3:
        if (r2 <= 0) goto L8;
        int r3 = readUnsignedShort(r1 + 8);
    L5:
        if (r3 <= 0) goto L7;
        r1 = r1 + (readInt(r1 + 12) + 6);
        r3 = r3 - 1;
        goto L5
    L7:
        r1 = r1 + 8;
        r2 = r2 - 1;
        goto L3
    L8:
        int r4 = r1 + 2;
        int r5 = readUnsignedShort(r4);
    L9:
        if (r5 <= 0) goto L15;
        int r6 = readUnsignedShort(r4 + 8);
    L11:
        if (r6 <= 0) goto L13;
        r4 = r4 + (readInt(r4 + 12) + 6);
        r6 = r6 - 1;
        goto L11
    L13:
        r4 = r4 + 8;
        r5 = r5 - 1;
        goto L9
    L15:
        return r4 + 2;
    }

    private int readInt(int r4) {
        byte[] r0 = this.b;
        int r1 = (((r0[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | ((r0[r4 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16)) | ((r0[r4 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
        return (r0[r4 + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | r1;
    }

    private int readMethod(TypeCollector r10, char[] r11, int r12) {
        int r0 = readUnsignedShort(r12);
        String r1 = readUTF8(r12 + 2, r11);
        String r2 = readUTF8(r12 + 4, r11);
        int r3 = readUnsignedShort(r12 + 6);
        int r13 = r12 + 8;
        int r4 = 0;
        int r5 = 0;
    L3:
        if (r3 <= 0) goto L8;
        String r6 = readUTF8(r13, r11);
        int r7 = readInt(r13 + 2);
        int r14 = r13 + 6;
        if (r6.equals("Code") == false) goto L7;
        r5 = r14;
    L7:
        r13 = r14 + r7;
        r3 = r3 - 1;
        goto L3
    L8:
        MethodCollector r15 = r10.visitMethod(r0, r1, r2);
        if (r15 == null) goto L31;
        if (r5 == 0) goto L31;
        int r8 = (r5 + 8) + readInt(r5 + 4);
        int r9 = readUnsignedShort(r8);
        int r16 = r8 + 2;
    L12:
        if (r9 <= 0) goto L14;
        r16 = r16 + 8;
        r9 = r9 - 1;
        goto L12
    L14:
        int r17 = readUnsignedShort(r16);
        int r18 = r16 + 2;
        int r19 = 0;
    L15:
        if (r17 <= 0) goto L23;
        String r20 = readUTF8(r18, r11);
        if (r20.equals("LocalVariableTable") == false) goto L20;
        r4 = r18 + 6;
    L22:
        r18 = r18 + (readInt(r18 + 2) + 6);
        r17 = r17 - 1;
        goto L15
    L20:
        if (r20.equals("LocalVariableTypeTable") == false) goto L22;
        r19 = r18 + 6;
        goto L22
    L23:
        if (r4 == 0) goto L31;
        if (r19 == 0) goto L28;
        int r21 = readUnsignedShort(r19) * 3;
        int r22 = r19 + 2;
        int[] r23 = new int[r21];
    L26:
        if (r21 <= 0) goto L28;
        int r24 = r21 - 1;
        r23[r24] = r22 + 6;
        int r25 = r24 - 1;
        r23[r25] = readUnsignedShort(r22 + 8);
        r21 = r25 - 1;
        r23[r21] = readUnsignedShort(r22);
        r22 = r22 + 10;
    L28:
        int r26 = readUnsignedShort(r4);
        int r27 = r4 + 2;
    L29:
        if (r26 <= 0) goto L31;
        r15.visitLocalVariable(readUTF8(r27 + 4, r11), readUnsignedShort(r27 + 8));
        r27 = r27 + 10;
        r26 = r26 - 1;
    L31:
        return r13;
    }

    private String readUTF(int r10, int r11, char[] r12) {
        int r13 = r11 + r10;
        byte[] r0 = this.b;
        int r2 = 0;
        char r3 = 0;
        char r4 = 0;
    L3:
        if (r10 >= r13) goto L23;
        int r5 = r10 + 1;
        byte r14 = r0[r10];
        if (r3 == 0) goto L12;
        if (r3 == 1) goto L11;
        if (r3 != 2) goto L21;
        int r15 = r14 & Utf8.REPLACEMENT_BYTE;
        int r16 = r15 | (r4 << 6);
    L10:
        r4 = (char) r16;
        r3 = 1;
    L21:
        r10 = r5;
        goto L3
    L11:
        int r17 = r14 & Utf8.REPLACEMENT_BYTE;
        r12[r2] = (char) (r17 | (r4 << 6));
        r2 = r2 + 1;
        r3 = 0;
        goto L21
    L12:
        int r18 = r14 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (r18 >= 128) goto L16;
        r12[r2] = (char) r18;
        r2 = r2 + 1;
        goto L21
    L16:
        if (r18 < 224) goto L18;
    L20:
        r4 = (char) (r18 & 15);
        r3 = 2;
        goto L21
    L18:
        if (r18 <= 191) goto L20;
        r16 = r18 & 31;
        goto L10
    L23:
        return new String(r12, 0, r2);
    }

    private String readUTF8(int r4, char[] r5) {
        int r6 = readUnsignedShort(r4);
        String[] r0 = this.strings;
        String r1 = r0[r6];
        if (r1 == null) goto L5;
        return r1;
    L5:
        int r2 = this.items[r6];
        String r7 = readUTF(r2 + 2, readUnsignedShort(r2), r5);
        r0[r6] = r7;
        return r7;
    }

    private int readUnsignedShort(int r3) {
        byte[] r0 = this.b;
        int r1 = (r0[r3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8;
        return (r0[r3 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | r1;
    }

    public void accept(TypeCollector r9) {
        char[] r0 = new char[this.maxStringLength];
        int r2 = 0;
        if (this.readAnnotations == false) goto L10;
        int r1 = getAttributes();
        int r3 = readUnsignedShort(r1);
    L5:
        if (r3 <= 0) goto L10;
        if ("RuntimeVisibleAnnotations".equals(readUTF8(r1 + 2, r0)) == true) goto L8;
        r1 = r1 + (readInt(r1 + 4) + 6);
        r3 = r3 - 1;
        goto L5
    L8:
        int r4 = r1 + 8;
    L11:
        int r5 = this.header;
        int r6 = this.items[readUnsignedShort(r5 + 4)];
        int r7 = readUnsignedShort(r5 + 6);
        int r8 = r5 + 8;
    L12:
        if (r2 >= r7) goto L14;
        r8 = r8 + 2;
        r2 = r2 + 1;
        goto L12
    L14:
        int r10 = readUnsignedShort(r8);
        int r11 = r8 + 2;
        int r12 = r11;
    L15:
        if (r10 <= 0) goto L20;
        int r13 = readUnsignedShort(r12 + 6);
        r12 = r12 + 8;
    L17:
        if (r13 <= 0) goto L19;
        r12 = r12 + (readInt(r12 + 2) + 6);
        r13 = r13 - 1;
        goto L17
    L19:
        r10 = r10 - 1;
        goto L15
    L20:
        int r14 = readUnsignedShort(r12);
        int r15 = r12 + 2;
    L21:
        if (r14 <= 0) goto L26;
        int r16 = readUnsignedShort(r15 + 6);
        r15 = r15 + 8;
    L23:
        if (r16 <= 0) goto L25;
        r15 = r15 + (readInt(r15 + 2) + 6);
        r16 = r16 - 1;
        goto L23
    L25:
        r14 = r14 - 1;
        goto L21
    L26:
        int r17 = readUnsignedShort(r15);
        int r18 = r15 + 2;
    L27:
        if (r17 <= 0) goto L29;
        r18 = r18 + (readInt(r18 + 2) + 6);
        r17 = r17 - 1;
        goto L27
    L29:
        if (r4 == 0) goto L33;
        int r19 = readUnsignedShort(r4);
        int r20 = r4 + 2;
    L31:
        if (r19 <= 0) goto L33;
        r9.visitAnnotation(readUTF8(r20, r0));
        r19 = r19 - 1;
    L33:
        int r21 = readUnsignedShort(r8);
    L34:
        if (r21 <= 0) goto L39;
        int r22 = readUnsignedShort(r11 + 6);
        r11 = r11 + 8;
    L36:
        if (r22 <= 0) goto L38;
        r11 = r11 + (readInt(r11 + 2) + 6);
        r22 = r22 - 1;
        goto L36
    L38:
        r21 = r21 - 1;
        goto L34
    L39:
        int r23 = readUnsignedShort(r11);
        int r24 = r11 + 2;
    L40:
        if (r23 <= 0) goto L42;
        r24 = readMethod(r9, r0, r24);
        r23 = r23 - 1;
        goto L40
    L42:
        return;
    L10:
        r4 = 0;
        goto L11
    }
}
