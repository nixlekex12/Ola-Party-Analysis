package com.google.android.gms.internal.ads;

import java.io.EOFException;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzasn implements zzaso {
    private static final Logger zzb = null;
    final ThreadLocal zza;

    static {
        zzb = Logger.getLogger(zzasn.class.getName());
    }

    public zzasn() {
        this.zza = new zzasm(this);
    }

    public abstract zzasr zza(String r1, byte[] r2, String r3);

    @Override // com.google.android.gms.internal.ads.zzaso
    public final zzasr zzb(zzhkb r12, zzass r13) throws IOException {
        long r0 = r12.zzb();
        ((ByteBuffer) this.zza.get()).rewind().limit(8);
    L3:
        int r2 = r12.zza((ByteBuffer) this.zza.get());
        if (r2 == 8) goto L9;
        if (r2 >= 0) goto L3;
        r12.zze(r0);
        throw new EOFException();
    L9:
        ((ByteBuffer) this.zza.get()).rewind();
        long r1 = zzasq.zze((ByteBuffer) this.zza.get());
        byte[] r3 = null;
        if (r1 < 8) goto L12;
    L16:
        byte[] r5 = new byte[4];
        ((ByteBuffer) this.zza.get()).get(r5);
        String r4 = new String(r5, "ISO-8859-1");     // Catch: UnsupportedEncodingException -> L38
        if (r1 != 1) goto L22;
        ((ByteBuffer) this.zza.get()).limit(16);
        r12.zza((ByteBuffer) this.zza.get());
        ((ByteBuffer) this.zza.get()).position(8);
        long r6 = zzasq.zzf((ByteBuffer) this.zza.get()) - 16;
    L26:
        if ("uuid".equals(r4) == false) goto L32;
        ((ByteBuffer) this.zza.get()).limit(((ByteBuffer) this.zza.get()).limit() + 16);
        r12.zza((ByteBuffer) this.zza.get());
        r3 = new byte[16];
        int r7 = ((ByteBuffer) this.zza.get()).position() - 16;
    L29:
        if (r7 >= ((ByteBuffer) this.zza.get()).position()) goto L31;
        r3[r7 - (((ByteBuffer) this.zza.get()).position() - 16)] = ((ByteBuffer) this.zza.get()).get(r7);
        r7 = r7 + 1;
        goto L29
    L31:
        r6 = r6 - 16;
    L32:
        long r8 = r6;
        if ((r13 instanceof zzasr) == false) goto L35;
        String r9 = ((zzasr) r13).zza();
    L36:
        zzasr r10 = zza(r4, r3, r9);
        r10.zzc(r13);
        ((ByteBuffer) this.zza.get()).rewind();
        r10.zzb(r12, (ByteBuffer) this.zza.get(), r8, this);
        return r10;
    L35:
        r9 = "";
        goto L36
    L22:
        if (r1 != 0) goto L24;
        r6 = r12.zzc() - r12.zzb();
        goto L26
    L24:
        r6 = r1 - 8;
    L38:
        e = move-exception;
        throw new RuntimeException(e);
    L12:
        if (r1 <= 1) goto L16;
        Logger r14 = zzb;
        Level r15 = Level.SEVERE;
        StringBuilder r11 = new StringBuilder(80);
        r11.append("Plausibility check failed: size < 8 (size = ");
        r11.append(r1);
        r11.append("). Stop parsing!");
        r14.logp(r15, "com.coremedia.iso.AbstractBoxParser", "parseBox", r11.toString());
        return null;
    }
}
