package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzhbd {
    private static final zzhbd zzb = null;
    final zzhem zza;
    private boolean zzc;
    private boolean zzd;

    static {
        zzb = new zzhbd(true);
    }

    private zzhbd() {
        this.zza = new zzhec(16);
    }

    private zzhbd(boolean r2) {
        this.zza = new zzhec(0);
        zzi();
        zzi();
    }

    static int zza(zzhfg r2, int r3, Object r4) {
        int r5 = zzhat.zzD(r3 << 3);
        if (r2 != zzhfg.zzj) goto L10;
        zzhde r0 = (zzhde) r4;
        byte[] r1 = zzhcb.zzd;
        if ((r0 instanceof zzgzj) == true) goto L7;
        r5 = r5 + r5;
        goto L10
    L7:
        zzgzj r6 = (zzgzj) r0;
        throw null;
    L10:
        return r5 + zzb(r2, r4);
    }

    static int zzb(zzhfg r3, Object r4) {
        zzhfg r0 = zzhfg.zza;
        zzhfh r1 = zzhfh.zza;
        switch(r3.ordinal()) {
            case 0: goto L51;
            case 1: goto L50;
            case 2: goto L49;
            case 3: goto L47;
            case 4: goto L45;
            case 5: goto L10;
            case 6: goto L13;
            case 7: goto L42;
            case 8: goto L38;
            case 9: goto L35;
            case 10: goto L31;
            case 11: goto L25;
            case 12: goto L23;
            case 13: goto L17;
            case 14: goto L13;
            case 15: goto L10;
            case 16: goto L8;
            case 17: goto L6;
            default: goto L5;
        };
    L6:
        long r5 = ((Long) r4).longValue();
        return zzhat.zzE((r5 >> 63) ^ (r5 + r5));
    L8:
        int r6 = ((Integer) r4).intValue();
        return zzhat.zzD((r6 >> 31) ^ (r6 + r6));
    L10:
        ((Long) r4).longValue();
    L11:
        int r7 = zzhat.zzf;
        return 8;
    L13:
        ((Integer) r4).intValue();
    L14:
        int r8 = zzhat.zzf;
        return 4;
    L35:
        int r9 = zzhat.zzf;
        return ((zzhde) r4).zzaY();
    L42:
        ((Boolean) r4).booleanValue();
        int r10 = zzhat.zzf;
        return 1;
    L50:
        ((Float) r4).floatValue();
        goto L14
    L51:
        ((Double) r4).doubleValue();
        goto L11
    L5:
        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
    L17:
        if ((r4 instanceof zzhbs) == false) goto L21;
        return zzhat.zzE(((zzhbs) r4).zza());
    L21:
        return zzhat.zzE(((Integer) r4).intValue());
    L23:
        return zzhat.zzD(((Integer) r4).intValue());
    L25:
        if ((r4 instanceof zzhac) == false) goto L29;
    L26:
        int r11 = zzhat.zzf;
        int r12 = ((zzhac) r4).zzd();
    L28:
        return zzhat.zzD(r12) + r12;
    L29:
        int r13 = zzhat.zzf;
        r12 = ((byte[]) r4).length;
        goto L28
    L31:
        if ((r4 instanceof zzhcj) == false) goto L34;
        int r14 = zzhat.zzf;
        r12 = ((zzhcj) r4).zza();
        goto L28
    L34:
        return zzhat.zzz((zzhde) r4);
    L38:
        if ((r4 instanceof zzhac) == true) goto L26;
        return zzhat.zzC((String) r4);
    L45:
        return zzhat.zzE(((Integer) r4).intValue());
    L47:
        return zzhat.zzE(((Long) r4).longValue());
    L49:
        return zzhat.zzE(((Long) r4).longValue());
    }

    public static int zzc(zzhbc r3, Object r4) {
        zzhfg r0 = r3.zzd();
        int r1 = r3.zza();
        if (r3.zzg() == false) goto L21;
        List r5 = (List) r4;
        int r2 = 0;
        if (r3.zzf() == true) goto L7;
        Iterator r6 = r5.iterator();
    L17:
        if (r6.hasNext() == false) goto L19;
        r2 = r2 + zza(r0, r1, r6.next());
        goto L17
    L19:
        return r2;
    L7:
        if (r5.isEmpty() == false) goto L9;
        return 0;
    L9:
        Iterator r7 = r5.iterator();
    L11:
        if (r7.hasNext() == false) goto L14;
        r2 = r2 + zzb(r0, r7.next());
        goto L11
    L14:
        return (zzhat.zzD(r1 << 3) + r2) + zzhat.zzD(r2);
    L21:
        return zza(r0, r1, r4);
    }

    public static zzhbd zze() {
        return zzb;
    }

    private static Object zzm(Object r3) {
        if ((r3 instanceof zzhdj) == false) goto L7;
        return ((zzhdj) r3).zzc();
    L7:
        if ((r3 instanceof byte[]) == false) goto L10;
        byte[] r4 = (byte[]) r3;
        int r0 = r4.length;
        byte[] r1 = new byte[r0];
        System.arraycopy(r4, 0, r1, 0, r0);
        return r1;
    L10:
        return r3;
    }

    private final void zzn(Map.Entry r5) {
        zzhbc r0 = (zzhbc) r5.getKey();
        Object r6 = r5.getValue();
        boolean r1 = r6 instanceof zzhcj;
        if (r0.zzg() == false) goto L17;
        if (r1 == true) goto L15;
        Object r2 = zzf(r0);
        if (r2 != null) goto L8;
        r2 = new ArrayList();
    L8:
        Iterator r7 = ((List) r6).iterator();
    L10:
        if (r7.hasNext() == false) goto L12;
        ((List) r2).add(zzm(r7.next()));
        goto L10
    L12:
        this.zza.zze(r0, r2);
        return;
    L15:
        throw new IllegalStateException("Lazy fields can not be repeated");
    L17:
        if (r0.zze() != zzhfh.zzi) goto L33;
        Object r3 = zzf(r0);
        if (r3 != null) goto L24;
        this.zza.zze(r0, zzm(r6));
        if (r1 == false) goto L39;
        this.zzd = true;
        return;
    L39:
        return;
    L24:
        if (r1 == false) goto L26;
        zzhcj r8 = (zzhcj) r6;
        throw null;
    L26:
        if ((r3 instanceof zzhdj) == false) goto L28;
        zzhde r9 = r0.zzc((zzhdj) r3, (zzhdj) r6);
    L29:
        this.zza.zze(r0, r9);
        return;
    L28:
        zzhdd r4 = ((zzhde) r3).zzcZ();
        r0.zzb(r4, (zzhde) r6);
        r9 = r4.zzbr();
        goto L29
    L33:
        if (r1 == true) goto L37;
        this.zza.zze(r0, zzm(r6));
        return;
    L37:
        throw new IllegalStateException("Lazy fields must be message-valued");
    }

    private static boolean zzo(Map.Entry r3) {
        zzhbc r0 = (zzhbc) r3.getKey();
        if (r0.zze() != zzhfh.zzi) goto L15;
        boolean r1 = r0.zzg();
        Object r4 = r3.getValue();
        if (r1 == false) goto L14;
        Iterator r5 = ((List) r4).iterator();
    L8:
        if (r5.hasNext() == false) goto L20;
        if (zzp(r5.next()) == true) goto L8;
        return false;
    L20:
        return true;
    L14:
        return zzp(r4);
    L15:
        return true;
    }

    private static boolean zzp(Object r1) {
        if ((r1 instanceof zzhdf) == false) goto L7;
        return ((zzhdf) r1).zzbw();
    L7:
        if ((r1 instanceof zzhcj) == false) goto L11;
        return true;
    L11:
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    private static final int zzq(Map.Entry r5) {
        zzhbc r0 = (zzhbc) r5.getKey();
        Object r1 = r5.getValue();
        if (r0.zze() != zzhfh.zzi) goto L15;
        if (r0.zzg() == true) goto L15;
        if (r0.zzf() == true) goto L15;
        boolean r2 = r1 instanceof zzhcj;
        int r6 = ((zzhbc) r5.getKey()).zza();
        if (r2 == false) goto L13;
        int r3 = zzhat.zzD(8);
        int r4 = r3 + r3;
        int r7 = zzhat.zzD(16) + zzhat.zzD(r6);
        int r8 = zzhat.zzD(24);
        int r9 = ((zzhcj) r1).zza();
        int r10 = r8 + (zzhat.zzD(r9) + r9);
    L12:
        return (r4 + r7) + r10;
    L13:
        int r11 = zzhat.zzD(8);
        r4 = r11 + r11;
        r7 = zzhat.zzD(16) + zzhat.zzD(r6);
        r10 = zzhat.zzD(24) + zzhat.zzz((zzhde) r1);
    L15:
        return zzc(r0, r1);
    }

    private static final void zzr(zzhbc r4, Object r5) {
        zzhfg r0 = r4.zzd();
        byte[] r1 = zzhcb.zzd;
        r5.getClass();
        zzhfg r2 = zzhfg.zza;
        zzhfh r3 = zzhfh.zza;
        switch(r0.zza().ordinal()) {
            case 0: goto L25;
            case 1: goto L24;
            case 2: goto L23;
            case 3: goto L22;
            case 4: goto L21;
            case 5: goto L20;
            case 6: goto L16;
            case 7: goto L11;
            case 8: goto L6;
            default: goto L29;
        };
    L20:
        boolean r6 = r5 instanceof String;
    L26:
        if (r6 == false) goto L29;
        return;
    L21:
        r6 = r5 instanceof Boolean;
        goto L26
    L22:
        r6 = r5 instanceof Double;
        goto L26
    L23:
        r6 = r5 instanceof Float;
        goto L26
    L24:
        r6 = r5 instanceof Long;
        goto L26
    L25:
        r6 = r5 instanceof Integer;
        goto L26
    L6:
        if ((r5 instanceof zzhde) == false) goto L8;
        return;
    L8:
        if ((r5 instanceof zzhcj) == false) goto L29;
        return;
    L11:
        if ((r5 instanceof Integer) == false) goto L13;
        return;
    L13:
        if ((r5 instanceof zzhbs) == false) goto L29;
        return;
    L16:
        if ((r5 instanceof zzhac) == false) goto L18;
        return;
    L18:
        if ((r5 instanceof byte[]) == false) goto L29;
        return;
    L29:
        throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(r4.zza()), r4.zzd().zza(), r5.getClass().getName()}));
    }

    public final /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        zzhbd r0 = new zzhbd();
        int r1 = 0;
    L4:
        if (r1 >= this.zza.zzb()) goto L6;
        Map.Entry r2 = this.zza.zzg(r1);
        r0.zzk((zzhbc) r2.getKey(), r2.getValue());
        r1 = r1 + 1;
        goto L4
    L6:
        Iterator r3 = this.zza.zzc().iterator();
    L8:
        if (r3.hasNext() == false) goto L10;
        Map.Entry r4 = (Map.Entry) r3.next();
        r0.zzk((zzhbc) r4.getKey(), r4.getValue());
        goto L8
    L10:
        r0.zzd = this.zzd;
        return r0;
    }

    public final boolean equals(Object r2) {
        if (this != r2) goto L6;
        return true;
    L6:
        if ((r2 instanceof zzhbd) == true) goto L10;
        return false;
    L10:
        return this.zza.equals(((zzhbd) r2).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final int zzd() {
        int r0 = 0;
        int r1 = 0;
    L4:
        if (r0 >= this.zza.zzb()) goto L6;
        r1 = r1 + zzq(this.zza.zzg(r0));
        r0 = r0 + 1;
        goto L4
    L6:
        Iterator r2 = this.zza.zzc().iterator();
    L8:
        if (r2.hasNext() == false) goto L10;
        r1 = r1 + zzq((Map.Entry) r2.next());
        goto L8
    L10:
        return r1;
    }

    public final Object zzf(zzhbc r2) {
        Object r3 = this.zza.get(r2);
        if ((r3 instanceof zzhcj) == true) goto L5;
        return r3;
    L5:
        zzhcj r4 = (zzhcj) r3;
        throw null;
    }

    public final Iterator zzg() {
        if (this.zzd == false) goto L7;
        return new zzhci(this.zza.entrySet().iterator());
    L7:
        return this.zza.entrySet().iterator();
    }

    public final void zzh(zzhbc r3, Object r4) {
        if (((zzhbl) r3).zzd == false) goto L11;
        zzr(r3, r4);
        Object r0 = zzf(r3);
        if (r0 != null) goto L7;
        List r1 = new ArrayList();
        this.zza.zze(r3, r1);
    L8:
        r1.add(r4);
        return;
    L7:
        r1 = (List) r0;
        goto L8
    L11:
        throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
    }

    public final void zzi() {
        if (this.zzc == true) goto L16;
        int r0 = 0;
    L6:
        if (r0 >= this.zza.zzb()) goto L11;
        Map.Entry r1 = this.zza.zzg(r0);
        if ((r1.getValue() instanceof zzhbo) == false) goto L10;
        ((zzhbo) r1.getValue()).zzbV();
    L10:
        r0 = r0 + 1;
        goto L6
    L11:
        this.zza.zza();
        this.zzc = true;
        return;
    }

    public final void zzj(zzhbd r3) {
        int r0 = 0;
    L4:
        if (r0 >= r3.zza.zzb()) goto L6;
        zzn(r3.zza.zzg(r0));
        r0 = r0 + 1;
        goto L4
    L6:
        Iterator r4 = r3.zza.zzc().iterator();
    L8:
        if (r4.hasNext() == false) goto L10;
        zzn((Map.Entry) r4.next());
        goto L8
    }

    public final void zzk(zzhbc r4, Object r5) {
        if (r4.zzg() == true) goto L5;
        zzr(r4, r5);
    L14:
        if ((r5 instanceof zzhcj) == false) goto L16;
        this.zzd = true;
    L16:
        this.zza.zze(r4, r5);
        return;
    L5:
        if ((r5 instanceof List) == false) goto L11;
        ArrayList r0 = new ArrayList();
        r0.addAll((List) r5);
        int r6 = r0.size();
        int r1 = 0;
    L7:
        if (r1 >= r6) goto L9;
        zzr(r4, r0.get(r1));
        r1 = r1 + 1;
        goto L7
    L9:
        r5 = r0;
        goto L14
    L11:
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    public final boolean zzl() {
        int r1 = 0;
    L4:
        if (r1 >= this.zza.zzb()) goto L9;
        if (zzo(this.zza.zzg(r1)) == false) goto L7;
        r1 = r1 + 1;
        goto L4
    L7:
        return false;
    L9:
        Iterator r2 = this.zza.zzc().iterator();
    L11:
        if (r2.hasNext() == false) goto L15;
        if (zzo((Map.Entry) r2.next()) == true) goto L11;
        return false;
    L15:
        return true;
    }
}
