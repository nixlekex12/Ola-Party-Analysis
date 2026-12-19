package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaz extends zzaw {
    protected zzaz() {
        this.zza.add(zzbl.zzc);
        this.zza.add(zzbl.zzl);
        this.zza.add(zzbl.zzm);
        this.zza.add(zzbl.zzn);
        this.zza.add(zzbl.zzt);
        this.zza.add(zzbl.zzp);
        this.zza.add(zzbl.zzu);
        this.zza.add(zzbl.zzz);
        this.zza.add(zzbl.zzP);
        this.zza.add(zzbl.zzac);
        this.zza.add(zzbl.zzaf);
        this.zza.add(zzbl.zzai);
        this.zza.add(zzbl.zzaj);
    }

    private static zzap zzc(zzg r6, List r7) {
        zzh.zzi(zzbl.zzz.name(), 2, r7);
        zzap r2 = r6.zzb((zzap) r7.get(0));
        zzap r4 = r6.zzb((zzap) r7.get(1));
        if ((r4 instanceof zzae) == false) goto L10;
        List r0 = ((zzae) r4).zzm();
        List r3 = new ArrayList();
        if (r7.size() <= 2) goto L8;
        r3 = r7.subList(2, r7.size());
    L8:
        return new zzao(r2.zzi(), r0, r3, r6);
    L10:
        throw new IllegalArgumentException(String.format("FN requires an ArrayValue of parameter names found %s", new Object[]{r4.getClass().getCanonicalName()}));
    }

    @Override // com.google.android.gms.internal.measurement.zzaw
    public final zzap zza(String r8, zzg r9, List r10) {
        zzbl r0 = zzbl.zza;
        int r1 = zzh.zze(r8).ordinal();
        if (r1 != 2) goto L5;
        zzh.zzh(zzbl.zzc.name(), 3, r10);
        zzap r11 = r9.zzb((zzap) r10.get(0));
        String r2 = r9.zzb((zzap) r10.get(1)).zzi();
        zzap r12 = r9.zzb((zzap) r10.get(2));
        if ((r12 instanceof zzae) == false) goto L118;
        if (r2.isEmpty() == true) goto L116;
        return r11.zzbQ(r2, r9, ((zzae) r12).zzm());
    L116:
        throw new IllegalArgumentException("Function name for apply is undefined");
    L118:
        throw new IllegalArgumentException(String.format("Function arguments for Apply are not a list found %s", new Object[]{r12.getClass().getCanonicalName()}));
    L5:
        if (r1 != 15) goto L7;
        zzh.zzh(zzbl.zzm.name(), 0, r10);
        return zzap.zzh;
    L7:
        if (r1 == 25) goto L106;
        if (r1 != 41) goto L11;
        zzh.zzi(zzbl.zzP.name(), 2, r10);
        zzap r13 = r9.zzb((zzap) r10.get(0));
        zzap r3 = r9.zzb((zzap) r10.get(1));
        if (r10.size() <= 2) goto L94;
        zzap r14 = r9.zzb((zzap) r10.get(2));
    L95:
        zzap r4 = zzap.zzf;
        if (r13.zzg().booleanValue() == false) goto L98;
        zzap r15 = r9.zzc((zzae) r3);
    L102:
        if ((r15 instanceof zzag) == false) goto L104;
        return r15;
    L104:
        return r4;
    L98:
        if (r14 == null) goto L100;
        r15 = r9.zzc((zzae) r14);
        goto L102
    L100:
        r15 = r4;
        goto L102
    L94:
        r14 = null;
        goto L95
    L11:
        if (r1 == 54) goto L90;
        if (r1 == 57) goto L85;
        if (r1 == 19) goto L78;
        if (r1 != 20) goto L19;
        zzh.zzi(zzbl.zzu.name(), 2, r10);
        zzap r16 = zzc(r9, r10);
        zzai r17 = (zzai) r16;
        if (r17.zzc() != null) goto L74;
        String r18 = "";
    L75:
        r9.zzg(r18, r16);
        return r16;
    L74:
        r18 = r17.zzc();
        goto L75
    L19:
        if (r1 != 60) goto L21;
        zzh.zzh(zzbl.zzai.name(), 3, r10);
        zzap r19 = r9.zzb((zzap) r10.get(0));
        zzap r5 = r9.zzb((zzap) r10.get(1));
        zzap r110 = r9.zzb((zzap) r10.get(2));
        if ((r5 instanceof zzae) == false) goto L70;
        if ((r110 instanceof zzae) == false) goto L68;
        zzae r6 = (zzae) r5;
        zzae r111 = (zzae) r110;
        int r7 = 0;
        boolean r20 = false;
    L41:
        if (r7 >= r6.zzc()) goto L56;
        if (r20 == false) goto L44;
    L47:
        zzap r21 = r9.zzb(r111.zze(r7));
        if ((r21 instanceof zzag) == true) goto L50;
        r20 = true;
    L54:
        r7 = r7 + 1;
        goto L41
    L50:
        if (((zzag) r21).zzc().equals("break") == true) goto L52;
    L64:
        return r21;
    L52:
        return zzap.zzf;
    L44:
        if (r19.equals(r9.zzb(r6.zze(r7))) == true) goto L47;
        r20 = false;
        goto L54
    L56:
        if ((r6.zzc() + 1) != r111.zzc()) goto L66;
        r21 = r9.zzb(r111.zze(r6.zzc()));
        if ((r21 instanceof zzag) == false) goto L66;
        String r22 = ((zzag) r21).zzc();
        if (r22.equals("return") == true) goto L64;
        if (r22.equals("continue") == true) goto L64;
    L66:
        return zzap.zzf;
    L68:
        throw new IllegalArgumentException("Malformed SWITCH statement, case statements are not a list");
    L70:
        throw new IllegalArgumentException("Malformed SWITCH statement, cases are not a list");
    L21:
        if (r1 == 61) goto L29;
        switch(r1) {
            case 11: goto L28;
            case 12: goto L25;
            case 13: goto L78;
            default: goto L24;
        };
    L25:
        zzh.zzh(zzbl.zzm.name(), 0, r10);
        return zzap.zzi;
    L24:
        return super.zzb(r8);
    L28:
        return r9.zza().zzc(new zzae(r10));
    L29:
        zzh.zzh(zzbl.zzaj.name(), 3, r10);
        if (r9.zzb((zzap) r10.get(0)).zzg().booleanValue() == false) goto L32;
        Object r23 = r10.get(1);
    L34:
        return r9.zzb((zzap) r23);
    L32:
        r23 = r10.get(2);
    L78:
        if (r10.isEmpty() == true) goto L123;
        zzap r24 = r9.zzb((zzap) r10.get(0));
        if ((r24 instanceof zzae) == false) goto L123;
        return r9.zzc((zzae) r24);
    L123:
        return zzap.zzf;
    L85:
        if (r10.isEmpty() == true) goto L124;
        zzh.zzh(zzbl.zzaf.name(), 1, r10);
        return new zzag("return", r9.zzb((zzap) r10.get(0)));
    L124:
        return zzap.zzj;
    L90:
        return new zzae(r10);
    L106:
        return zzc(r9, r10);
    }
}
