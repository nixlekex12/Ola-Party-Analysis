package com.facebook.ads.redexgen.X;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3699Vh implements HU {
    public static byte[] A02;
    public static String[] A03;
    public static final C3699Vh A04 = null;
    public int A00;
    public final Map<String, byte[]> A01;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A02, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 95);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A03() {
        A02 = new byte[]{20, 51, 43, 60, 49, 52, 57, 125, 43, 60, 49, 40, 56, 125, 46, 52, 39, 56, 103, 125, 87, 107, 102, 35, 112, 106, 121, 102, 35, 108, 101, 35, 38, 112, 35, 43, 38, 103, 42, 35, 106, 112, 35, 100, 113, 102, 98, 119, 102, 113, 35, 119, 107, 98, 109, 35, 110, 98, 123, 106, 110, 118, 110, 35, 98, 111, 111, 108, 116, 102, 103, 57, 35, 38, 103, 79, 78, 92, 55, 34};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 8 out of bounds for length 7
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static void A05(HashMap<String, byte[]> r5, Map<String, Object> r6) {
        Iterator<String> r3 = r6.keySet().iterator();
    L4:
        if (r3.hasNext() == false) goto L10;
        String r4 = r3.next();
        byte[] r1 = A07(r6.get(r4));
        if (r1.length > 10485760) goto L9;
        r5.put(r4, r1);
        goto L4
    L9:
        throw new IllegalArgumentException(String.format(A01(20, 55, 92), new Object[]{r4, Integer.valueOf(r1.length), 10485760}));
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 7 out of bounds for length 6
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private boolean A06(Map<String, byte[]> r5) {
        if (this.A01.size() == r5.size()) goto L5;
        return false;
    L5:
        Iterator<Map.Entry<String, byte[]>> r2 = this.A01.entrySet().iterator();
    L7:
        if (r2.hasNext() == false) goto L11;
        Map.Entry<String, byte[]> r0 = r2.next();
        if (Arrays.equals(r0.getValue(), r5.get(r0.getKey())) == true) goto L7;
        return false;
    L11:
        return true;
    }

    static {
        A03 = new String[]{"V9uyJ8pLVYRD0ZldKEQ8Fm6zvmqMDXWy", "Hg71UAiYySRbQdhhlwilCiKnXjev2ePA", "dXXMV49sZASER8PJdu1teXvpuaC", "ItxDGkbDnUyb6oqtSMasVXx46j9iOzYk", "dhSjei0RHB98MxffIoNKZhf7ZhQ", "21gtHhMrMv89rh6v8Px22ucxkmd", "UIi9EoWARjlD8E8YBHi4CxflqQKZlpEG", "jZKVHFEUmyWXIM9jvQw89fwKPj"};
        A03();
        A04 = new C3699Vh(Collections.emptyMap());
    }

    public C3699Vh(Map<String, byte[]> metadata) {
        this.A01 = Collections.unmodifiableMap(metadata);
    }

    public static C3699Vh A00(DataInputStream r9) throws IOException {
        int r8 = r9.readInt();
        HashMap r7 = new HashMap();
        int r6 = 0;
    L3:
        if (r6 >= r8) goto L16;
        String r5 = r9.readUTF();
        int valueSize = r9.readInt();
        if (valueSize < 0) goto L14;
        if (A03[5].length() == 7) goto L12;
        A03[5] = "wIzKKnz4WNrtvGk5MZN9OtyZE";
        if (valueSize > 10485760) goto L14;
        byte[] r0 = new byte[valueSize];
        r9.readFully(r0);
        r7.put(r5, r0);
        r6 = r6 + 1;
        goto L3
    L12:
        throw new RuntimeException();
    L14:
        throw new IOException(A01(0, 20, 2) + valueSize);
    L16:
        return new C3699Vh(r7);
    }

    public static Map<String, byte[]> A02(Map<String, byte[]> otherMetadata, HW r3) {
        HashMap r1 = new HashMap(otherMetadata);
        A04(r1, r3.A04());
        A05(r1, r3.A05());
        return r1;
    }

    public static void A04(HashMap<String, byte[]> metadata, List<String> names) {
        int r1 = 0;
    L3:
        int i = names.size();
        if (r1 >= i) goto L6;
        metadata.remove(names.get(r1));
        r1 = r1 + 1;
        goto L3
    }

    public static byte[] A07(Object r3) {
        if ((r3 instanceof Long) == false) goto L7;
        return ByteBuffer.allocate(8).putLong(((Long) r3).longValue()).array();
    L7:
        if ((r3 instanceof String) == false) goto L11;
        return ((String) r3).getBytes(Charset.forName(A01(75, 5, 69)));
    L11:
        if ((r3 instanceof byte[]) == false) goto L15;
        return (byte[]) r3;
    L15:
        throw new IllegalArgumentException();
    }

    public final C3699Vh A08(HW r3) {
        Map<String, byte[]> r1 = A02(this.A01, r3);
        if (A06(r1) == false) goto L6;
        return this;
    L6:
        return new C3699Vh(r1);
    }

    public final void A09(DataOutputStream r4) throws IOException {
        r4.writeInt(this.A01.size());
        Iterator<Map.Entry<String, byte[]>> r2 = this.A01.entrySet().iterator();
    L4:
        if (r2.hasNext() == false) goto L6;
        Map.Entry<String, byte[]> entry = r2.next();
        r4.writeUTF(entry.getKey());
        byte[] r1 = entry.getValue();
        r4.writeInt(r1.length);
        r4.write(r1);
        goto L4
    }

    @Override // com.facebook.ads.redexgen.X.HU
    public final long A5p(String r3, long r4) {
        if (this.A01.containsKey(r3) == false) goto L6;
        byte[] bytes = this.A01.get(r3);
        return ByteBuffer.wrap(bytes).getLong();
    L6:
        return r4;
    }

    @Override // com.facebook.ads.redexgen.X.HU
    public final String A5r(String r5, String r6) {
        if (this.A01.containsKey(r5) == true) goto L5;
        return r6;
    L5:
        return new String(this.A01.get(r5), Charset.forName(A01(75, 5, 69)));
    }

    public final boolean equals(Object r3) {
        if (this != r3) goto L5;
        return true;
    L5:
        if (r3 != null) goto L7;
        return false;
    L7:
        if (getClass() == r3.getClass()) goto L11;
        return false;
    L11:
        return A06(((C3699Vh) r3).A01);
    }

    public final int hashCode() {
        if (this.A00 != 0) goto L9;
        int r4 = 0;
        Iterator<Map.Entry<String, byte[]>> r3 = this.A01.entrySet().iterator();
    L6:
        if (r3.hasNext() == false) goto L8;
        Map.Entry<String, byte[]> entry = r3.next();
        int r1 = entry.getKey().hashCode();
        int result = Arrays.hashCode(entry.getValue());
        r4 = r4 + (r1 ^ result);
        goto L6
    L8:
        this.A00 = r4;
    L9:
        int result2 = this.A00;
        return result2;
    }
}
