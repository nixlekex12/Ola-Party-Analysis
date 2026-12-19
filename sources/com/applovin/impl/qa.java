package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Ascii;
import com.applovin.exoplayer2.common.base.Charsets;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class qa extends ak {
    private static final Pattern c = null;
    private final CharsetDecoder a;
    private final CharsetDecoder b;

    static {
        c = Pattern.compile("(.+?)='(.*?)';", 32);
    }

    public qa() {
        this.a = Charsets.UTF_8.newDecoder();
        this.b = Charsets.ISO_8859_1.newDecoder();
    }

    private String a(ByteBuffer r3) {
        String r0 = this.a.decode(r3).toString();     // Catch: Throwable -> L6 CharacterCodingException -> L9
        CharsetDecoder r1 = this.a;
    L4:
        r1.reset();
        r3.rewind();
        return r0;
    L9:
        this.a.reset();
        r3.rewind();
        r0 = this.b.decode(r3).toString();     // Catch: Throwable -> L12 CharacterCodingException -> L15
        r1 = this.b;
        goto L4
    L15:
        this.b.reset();
        r3.rewind();
        return null;
    L12:
        th = move-exception;
        this.b.reset();
        r3.rewind();
        throw th;
    L6:
        th = move-exception;
        this.a.reset();
        r3.rewind();
        throw th;
    }

    @Override // com.applovin.impl.ak
    protected we a(ze r8, ByteBuffer r9) {
        String r10 = a(r9);
        byte[] r0 = new byte[r9.limit()];
        r9.get(r0);
        String r2 = null;
        if (r10 == null) goto L5;
        Matcher r11 = c.matcher(r10);
        String r3 = null;
        int r4 = 0;
    L8:
        if (r11.find(r4) == false) goto L20;
        String r5 = r11.group(1);
        String r6 = r11.group(2);
        if (r5 == null) goto L18;
        String r7 = Ascii.toLowerCase(r5);
        r7.hashCode();
        if (r7.equals("streamurl") == false) goto L14;
        r3 = r6;
        goto L18
    L14:
        if (r7.equals("streamtitle") == false) goto L18;
        r2 = r6;
    L18:
        r4 = r11.end();
        goto L8
    L20:
        return new we(new we.b[]{new sa(r0, r2, r3)});
    L5:
        return new we(new we.b[]{new sa(r0, null, null)});
    }
}
