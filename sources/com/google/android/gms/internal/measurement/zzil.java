package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzik;
import com.google.android.gms.internal.measurement.zzil;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzil<MessageType extends zzil<MessageType, BuilderType>, BuilderType extends zzik<MessageType, BuilderType>> implements zzlj {
    protected int zzb;

    public zzil() {
    }

    protected static void zzbw(Iterable r5, List r6) {
        zzkk.zze(r5);
        if ((r5 instanceof zzkr) == false) goto L20;
        List r7 = ((zzkr) r5).zzh();
        zzkr r0 = (zzkr) r6;
        int r8 = r6.size();
        Iterator r9 = r7.iterator();
    L6:
        if (r9.hasNext() == false) goto L38;
        Object r3 = r9.next();
        if (r3 == null) goto L9;
        if ((r3 instanceof zzjb) == true) goto L17;
        r0.add((String) r3);
        goto L6
    L17:
        r0.zzi((zzjb) r3);
        goto L6
    L9:
        String r10 = "Element at index " + (r0.size() - r8) + " is null.";
        int r1 = r0.size();
    L10:
        r1 = r1 - 1;
        if (r1 < r8) goto L14;
        r0.remove(r1);
        goto L10
    L14:
        throw new NullPointerException(r10);
    L38:
        return;
    L20:
        if ((r5 instanceof zzlq) == false) goto L22;
        r6.addAll((Collection) r5);
        return;
    L22:
        if ((r6 instanceof ArrayList) == true) goto L24;
    L26:
        int r2 = r6.size();
        Iterator r11 = r5.iterator();
    L28:
        if (r11.hasNext() == false) goto L52;
        Object r4 = r11.next();
        if (r4 == null) goto L31;
        r6.add(r4);
        goto L28
    L31:
        String r12 = "Element at index " + (r6.size() - r2) + " is null.";
        int r13 = r6.size();
    L32:
        r13 = r13 - 1;
        if (r13 < r2) goto L36;
        r6.remove(r13);
        goto L32
    L36:
        throw new NullPointerException(r12);
    L52:
        return;
    L24:
        if ((r5 instanceof Collection) == false) goto L26;
        ((ArrayList) r6).ensureCapacity(r6.size() + ((Collection) r5).size());
        goto L26
    }

    int zzbu() {
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzlj
    public final zzjb zzbv() {
        int r0 = zzbz();     // Catch: IOException -> L4
        zzjb r1 = zzjb.zzb;     // Catch: IOException -> L4
        byte[] r2 = new byte[r0];     // Catch: IOException -> L4
        zzjj r3 = zzjj.zzC(r2);     // Catch: IOException -> L4
        zzbN(r3);     // Catch: IOException -> L4
        r3.zzD();     // Catch: IOException -> L4
        return new zziy(r2);
    L4:
        e = move-exception;
        throw new RuntimeException("Serializing " + getClass().getName() + " to a ByteString threw an IOException (should never happen).", e);
    }

    void zzbx(int r1) {
        throw null;
    }

    public final byte[] zzby() {
        byte[] r0 = new byte[zzbz()];     // Catch: IOException -> L4
        zzjj r1 = zzjj.zzC(r0);     // Catch: IOException -> L4
        zzbN(r1);     // Catch: IOException -> L4
        r1.zzD();     // Catch: IOException -> L4
        return r0;
    L4:
        e = move-exception;
        throw new RuntimeException("Serializing " + getClass().getName() + " to a byte array threw an IOException (should never happen).", e);
    }
}
