package com.google.protobuf;

/* JADX INFO: loaded from: classes2.dex */
final class h1 {

    class a implements c {
        final /* synthetic */ ByteString val$input;

        a(ByteString r1) {
            this.val$input = r1;
        }

        @Override // com.google.protobuf.h1.c
        public byte byteAt(int r2) {
            return this.val$input.byteAt(r2);
        }

        @Override // com.google.protobuf.h1.c
        public int size() {
            return this.val$input.size();
        }
    }

    class b implements c {
        final /* synthetic */ byte[] val$input;

        b(byte[] r1) {
            this.val$input = r1;
        }

        @Override // com.google.protobuf.h1.c
        public byte byteAt(int r2) {
            return this.val$input[r2];
        }

        @Override // com.google.protobuf.h1.c
        public int size() {
            return this.val$input.length;
        }
    }

    private interface c {
        byte byteAt(int r1);

        int size();
    }

    private h1() {
    }

    static String escapeBytes(ByteString r1) {
        return escapeBytes(new a(r1));
    }

    static String escapeBytes(c r5) {
        StringBuilder r0 = new StringBuilder(r5.size());
        int r1 = 0;
    L4:
        if (r1 >= r5.size()) goto L32;
        int r2 = r5.byteAt(r1);
        if (r2 != 34) goto L8;
        String r3 = "\\\"";
    L26:
        r0.append(r3);
    L30:
        r1 = r1 + 1;
        goto L4
    L8:
        if (r2 != 39) goto L10;
        r3 = "\\'";
        goto L26
    L10:
        if (r2 == 92) goto L27;
        switch(r2) {
            case 7: goto L25;
            case 8: goto L24;
            case 9: goto L23;
            case 10: goto L22;
            case 11: goto L21;
            case 12: goto L20;
            case 13: goto L19;
            default: goto L13;
        };
    L19:
        r3 = "\\r";
        goto L26
    L20:
        r3 = "\\f";
        goto L26
    L21:
        r3 = "\\v";
        goto L26
    L22:
        r3 = "\\n";
        goto L26
    L23:
        r3 = "\\t";
        goto L26
    L24:
        r3 = "\\b";
        goto L26
    L25:
        r3 = "\\a";
        goto L26
    L13:
        if (r2 >= 32) goto L15;
    L17:
        r0.append('\\');
        r0.append((char) (((r2 >>> 6) & 3) + 48));
        r0.append((char) (((r2 >>> 3) & 7) + 48));
        r2 = (r2 & 7) + 48;
    L18:
        r0.append((char) r2);
        goto L30
    L15:
        if (r2 > 126) goto L17;
    L27:
        r3 = "\\\\";
        goto L26
    L32:
        return r0.toString();
    }

    static String escapeBytes(byte[] r1) {
        return escapeBytes(new b(r1));
    }

    static String escapeDoubleQuotesAndBackslashes(String r2) {
        return r2.replace("\\", "\\\\").replace("\"", "\\\"");
    }

    static String escapeText(String r0) {
        return escapeBytes(ByteString.copyFromUtf8(r0));
    }
}
