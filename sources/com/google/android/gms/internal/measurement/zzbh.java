package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbh extends zzaw {
    protected zzbh() {
        this.zza.add(zzbl.zzA);
        this.zza.add(zzbl.zzB);
        this.zza.add(zzbl.zzC);
        this.zza.add(zzbl.zzD);
        this.zza.add(zzbl.zzE);
        this.zza.add(zzbl.zzF);
        this.zza.add(zzbl.zzG);
        this.zza.add(zzbl.zzan);
    }

    private static zzap zzc(zzbf r3, Iterator r4, zzap r5) {
        if (r4 == null) goto L15;
    L4:
        if (r4.hasNext() == false) goto L15;
        zzap r0 = r3.zza((zzap) r4.next()).zzc((zzae) r5);
        if ((r0 instanceof zzag) == false) goto L4;
        zzag r1 = (zzag) r0;
        if ("break".equals(r1.zzc()) == true) goto L10;
        if ("return".equals(r1.zzc()) == false) goto L4;
        return r1;
    L10:
        return zzap.zzf;
    L15:
        return zzap.zzf;
    }

    private static zzap zzd(zzbf r0, zzap r1, zzap r2) {
        return zzc(r0, r1.zzl(), r2);
    }

    private static zzap zze(zzbf r1, zzap r2, zzap r3) {
        if ((r2 instanceof Iterable) == false) goto L7;
        return zzc(r1, ((Iterable) r2).iterator(), r3);
    L7:
        throw new IllegalArgumentException("Non-iterable type in for...of loop.");
    }

    @Override // com.google.android.gms.internal.measurement.zzaw
    public final zzap zza(String r11, zzg r12, List r13) {
        zzbl r0 = zzbl.zza;
        int r1 = zzh.zze(r11).ordinal();
        if (r1 == 65) goto L68;
        switch(r1) {
            case 26: goto L62;
            case 27: goto L56;
            case 28: goto L50;
            case 29: goto L25;
            case 30: goto L19;
            case 31: goto L13;
            case 32: goto L7;
            default: goto L6;
        };
    L7:
        zzh.zzh(zzbl.zzG.name(), 3, r13);
        if ((r13.get(0) instanceof zzat) == false) goto L12;
        String r14 = ((zzap) r13.get(0)).zzi();
        zzap r2 = r12.zzb((zzap) r13.get(1));
        zzap r15 = r12.zzb((zzap) r13.get(2));
        return zze(new zzbe(r12, r14), r2, r15);
    L12:
        throw new IllegalArgumentException("Variable name in FOR_OF_LET must be a string");
    L13:
        zzh.zzh(zzbl.zzF.name(), 3, r13);
        if ((r13.get(0) instanceof zzat) == false) goto L18;
        String r16 = ((zzap) r13.get(0)).zzi();
        zzap r3 = r12.zzb((zzap) r13.get(1));
        zzap r17 = r12.zzb((zzap) r13.get(2));
        return zze(new zzbd(r12, r16), r3, r17);
    L18:
        throw new IllegalArgumentException("Variable name in FOR_OF_CONST must be a string");
    L19:
        zzh.zzh(zzbl.zzE.name(), 3, r13);
        if ((r13.get(0) instanceof zzat) == false) goto L24;
        String r18 = ((zzap) r13.get(0)).zzi();
        zzap r4 = r12.zzb((zzap) r13.get(1));
        zzap r19 = r12.zzb((zzap) r13.get(2));
        return zze(new zzbg(r12, r18), r4, r19);
    L24:
        throw new IllegalArgumentException("Variable name in FOR_OF must be a string");
    L25:
        zzh.zzh(zzbl.zzD.name(), 4, r13);
        zzap r110 = r12.zzb((zzap) r13.get(0));
        if ((r110 instanceof zzae) == false) goto L49;
        zzae r111 = (zzae) r110;
        zzap r5 = (zzap) r13.get(1);
        zzap r6 = (zzap) r13.get(2);
        zzap r112 = r12.zzb((zzap) r13.get(3));
        zzg r7 = r12.zza();
        int r8 = 0;
    L29:
        if (r8 >= r111.zzc()) goto L32;
        String r9 = r111.zze(r8).zzi();
        r7.zzg(r9, r12.zzd(r9));
        r8 = r8 + 1;
    L32:
        if (r12.zzb(r5).zzg().booleanValue() == false) goto L47;
        zzap r10 = r12.zzc((zzae) r112);
        if ((r10 instanceof zzag) == false) goto L41;
        zzag r20 = (zzag) r10;
        if ("break".equals(r20.zzc()) == true) goto L47;
        if ("return".equals(r20.zzc()) == false) goto L41;
        return r20;
    L41:
        zzg r21 = r12.zza();
        int r22 = 0;
    L43:
        if (r22 >= r111.zzc()) goto L45;
        String r23 = r111.zze(r22).zzi();
        r21.zzg(r23, r7.zzd(r23));
        r22 = r22 + 1;
        goto L43
    L45:
        r21.zzb(r6);
        r7 = r21;
    L47:
        return zzap.zzf;
    L49:
        throw new IllegalArgumentException("Initializer variables in FOR_LET must be an ArrayList");
    L50:
        zzh.zzh(zzbl.zzC.name(), 3, r13);
        if ((r13.get(0) instanceof zzat) == false) goto L55;
        String r113 = ((zzap) r13.get(0)).zzi();
        zzap r24 = r12.zzb((zzap) r13.get(1));
        zzap r114 = r12.zzb((zzap) r13.get(2));
        return zzd(new zzbe(r12, r113), r24, r114);
    L55:
        throw new IllegalArgumentException("Variable name in FOR_IN_LET must be a string");
    L56:
        zzh.zzh(zzbl.zzB.name(), 3, r13);
        if ((r13.get(0) instanceof zzat) == false) goto L61;
        String r115 = ((zzap) r13.get(0)).zzi();
        zzap r25 = r12.zzb((zzap) r13.get(1));
        zzap r116 = r12.zzb((zzap) r13.get(2));
        return zzd(new zzbd(r12, r115), r25, r116);
    L61:
        throw new IllegalArgumentException("Variable name in FOR_IN_CONST must be a string");
    L62:
        zzh.zzh(zzbl.zzA.name(), 3, r13);
        if ((r13.get(0) instanceof zzat) == false) goto L67;
        String r117 = ((zzap) r13.get(0)).zzi();
        zzap r26 = r12.zzb((zzap) r13.get(1));
        zzap r118 = r12.zzb((zzap) r13.get(2));
        return zzd(new zzbg(r12, r117), r26, r118);
    L67:
        throw new IllegalArgumentException("Variable name in FOR_IN must be a string");
    L6:
        return super.zzb(r11);
    L68:
        zzh.zzh(zzbl.zzan.name(), 4, r13);
        zzap r119 = (zzap) r13.get(0);
        zzap r27 = (zzap) r13.get(1);
        zzap r28 = (zzap) r13.get(2);
        zzap r120 = r12.zzb((zzap) r13.get(3));
        if (r12.zzb(r28).zzg().booleanValue() == false) goto L80;
        zzap r29 = r12.zzc((zzae) r120);
        if ((r29 instanceof zzag) == false) goto L80;
        zzag r30 = (zzag) r29;
        if ("break".equals(r30.zzc()) == true) goto L91;
        if ("return".equals(r30.zzc()) == false) goto L80;
        return r30;
    L91:
        return zzap.zzf;
    L80:
        if (r12.zzb(r119).zzg().booleanValue() == false) goto L91;
        zzap r31 = r12.zzc((zzae) r120);
        if ((r31 instanceof zzag) == false) goto L89;
        zzag r32 = (zzag) r31;
        if ("break".equals(r32.zzc()) == true) goto L91;
        if ("return".equals(r32.zzc()) == false) goto L89;
        return r32;
    L89:
        r12.zzb(r27);
        goto L80
    }
}
