package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbk extends zzaw {
    protected zzbk() {
        this.zza.add(zzbl.zzd);
        this.zza.add(zzbl.zzo);
        this.zza.add(zzbl.zzr);
        this.zza.add(zzbl.zzs);
        this.zza.add(zzbl.zzy);
        this.zza.add(zzbl.zzH);
        this.zza.add(zzbl.zzJ);
        this.zza.add(zzbl.zzK);
        this.zza.add(zzbl.zzX);
        this.zza.add(zzbl.zzag);
        this.zza.add(zzbl.zzak);
        this.zza.add(zzbl.zzal);
        this.zza.add(zzbl.zzam);
    }

    @Override // com.google.android.gms.internal.measurement.zzaw
    public final zzap zza(String r7, zzg r8, List r9) {
        zzbl r0 = zzbl.zza;
        int r1 = zzh.zze(r7).ordinal();
        int r4 = 0;
        if (r1 != 3) goto L5;
        zzh.zzh(zzbl.zzd.name(), 2, r9);
        zzap r10 = r8.zzb((zzap) r9.get(0));
        if ((r10 instanceof zzat) == false) goto L166;
        if (r8.zzh(r10.zzi()) == false) goto L164;
        zzap r11 = r8.zzb((zzap) r9.get(1));
        r8.zzg(r10.zzi(), r11);
        return r11;
    L164:
        throw new IllegalArgumentException(String.format("Attempting to assign undefined value %s", new Object[]{r10.zzi()}));
    L166:
        throw new IllegalArgumentException(String.format("Expected string for assign var. got %s", new Object[]{r10.getClass().getCanonicalName()}));
    L5:
        if (r1 != 14) goto L7;
        zzh.zzi(zzbl.zzo.name(), 2, r9);
        if ((r9.size() % 2) != 0) goto L156;
        int r12 = 0;
    L147:
        if (r12 >= (r9.size() - 1)) goto L154;
        zzap r2 = r8.zzb((zzap) r9.get(r12));
        if ((r2 instanceof zzat) == false) goto L152;
        r8.zzf(r2.zzi(), r8.zzb((zzap) r9.get(r12 + 1)));
        r12 = r12 + 2;
        goto L147
    L152:
        throw new IllegalArgumentException(String.format("Expected string for const name. got %s", new Object[]{r2.getClass().getCanonicalName()}));
    L154:
        return zzap.zzf;
    L156:
        throw new IllegalArgumentException(String.format("CONST requires an even number of arguments, found %s", new Object[]{Integer.valueOf(r9.size())}));
    L7:
        if (r1 != 24) goto L9;
        zzh.zzi(zzbl.zzy.name(), 1, r9);
        zzap r13 = zzap.zzf;
    L136:
        if (r4 >= r9.size()) goto L142;
        r13 = r8.zzb((zzap) r9.get(r4));
        if ((r13 instanceof zzag) == true) goto L141;
        r4 = r4 + 1;
        goto L136
    L141:
        throw new IllegalStateException("ControlValue cannot be in an expression list");
    L142:
        return r13;
    L9:
        if (r1 != 33) goto L11;
        zzh.zzh(zzbl.zzH.name(), 1, r9);
        zzap r14 = r8.zzb((zzap) r9.get(0));
        if ((r14 instanceof zzat) == false) goto L133;
        return r8.zzd(r14.zzi());
    L133:
        throw new IllegalArgumentException(String.format("Expected string for get var. got %s", new Object[]{r14.getClass().getCanonicalName()}));
    L11:
        if (r1 != 49) goto L13;
        zzh.zzh(zzbl.zzX.name(), 0, r9);
        return zzap.zzg;
    L13:
        if (r1 != 58) goto L15;
        zzh.zzh(zzbl.zzag.name(), 3, r9);
        zzap r15 = r8.zzb((zzap) r9.get(0));
        zzap r3 = r8.zzb((zzap) r9.get(1));
        zzap r16 = r8.zzb((zzap) r9.get(2));
        if (r15 == zzap.zzf) goto L125;
        if (r15 == zzap.zzg) goto L125;
        if ((r15 instanceof zzae) == false) goto L121;
        if ((r3 instanceof zzah) == false) goto L121;
        ((zzae) r15).zzq(r3.zzh().intValue(), r16);
    L123:
        return r16;
    L121:
        if ((r15 instanceof zzal) == false) goto L123;
        ((zzal) r15).zzr(r3.zzi(), r16);
    L125:
        throw new IllegalStateException(String.format("Can't set property %s of %s", new Object[]{r3.zzi(), r15.zzi()}));
    L15:
        if (r1 == 17) goto L100;
        if (r1 == 18) goto L82;
        if (r1 != 35) goto L21;
    L61:
        zzh.zzh(zzbl.zzK.name(), 2, r9);
        zzap r17 = r8.zzb((zzap) r9.get(0));
        zzap r18 = r8.zzb((zzap) r9.get(1));
        if ((r17 instanceof zzae) == false) goto L67;
        if (zzh.zzk(r18) == false) goto L67;
        return ((zzae) r17).zze(r18.zzh().intValue());
    L67:
        if ((r17 instanceof zzal) == false) goto L70;
        return ((zzal) r17).zzf(r18.zzi());
    L70:
        if ((r17 instanceof zzat) == false) goto L80;
        if ("length".equals(r18.zzi()) == false) goto L75;
        return new zzah(Double.valueOf(r17.zzi().length()));
    L75:
        if (zzh.zzk(r18) == false) goto L80;
        if (r18.zzh().doubleValue() >= r17.zzi().length()) goto L80;
        return new zzat(String.valueOf(r17.zzi().charAt(r18.zzh().intValue())));
    L80:
        return zzap.zzf;
    L21:
        if (r1 == 36) goto L61;
        switch(r1) {
            case 62: goto L37;
            case 63: goto L35;
            case 64: goto L25;
            default: goto L24;
        };
    L25:
        zzh.zzi(zzbl.zzam.name(), 1, r9);
        Iterator r19 = r9.iterator();
    L27:
        if (r19.hasNext() == false) goto L34;
        zzap r20 = r8.zzb((zzap) r19.next());
        if ((r20 instanceof zzat) == false) goto L32;
        r8.zze(r20.zzi(), zzap.zzf);
        goto L27
    L32:
        throw new IllegalArgumentException(String.format("Expected string for var name. got %s", new Object[]{r20.getClass().getCanonicalName()}));
    L34:
        return zzap.zzf;
    L35:
        zzh.zzh(zzbl.zzal.name(), 0, r9);
        return zzap.zzf;
    L37:
        zzh.zzh(zzbl.zzak.name(), 1, r9);
        zzap r21 = r8.zzb((zzap) r9.get(0));
        if ((r21 instanceof zzau) == false) goto L41;
        String r22 = "undefined";
    L58:
        return new zzat(r22);
    L41:
        if ((r21 instanceof zzaf) == false) goto L44;
        r22 = "boolean";
        goto L58
    L44:
        if ((r21 instanceof zzah) == false) goto L47;
        r22 = "number";
        goto L58
    L47:
        if ((r21 instanceof zzat) == false) goto L50;
        r22 = "string";
        goto L58
    L50:
        if ((r21 instanceof zzao) == false) goto L53;
        r22 = "function";
        goto L58
    L53:
        if ((r21 instanceof zzaq) == true) goto L60;
        if ((r21 instanceof zzag) == true) goto L60;
        r22 = "object";
    L60:
        throw new IllegalArgumentException(String.format("Unsupported value type %s in typeof", new Object[]{r21}));
    L24:
        return super.zzb(r7);
    L82:
        if (r9.isEmpty() == false) goto L85;
        return new zzam();
    L85:
        if ((r9.size() % 2) != 0) goto L98;
        zzam r23 = new zzam();
    L88:
        if (r4 >= (r9.size() - 1)) goto L182;
        zzap r5 = r8.zzb((zzap) r9.get(r4));
        zzap r6 = r8.zzb((zzap) r9.get(r4 + 1));
        if ((r5 instanceof zzag) == true) goto L95;
        if ((r6 instanceof zzag) == true) goto L95;
        r23.zzr(r5.zzi(), r6);
        r4 = r4 + 2;
    L95:
        throw new IllegalStateException("Failed to evaluate map entry");
    L182:
        return r23;
    L98:
        throw new IllegalArgumentException(String.format("CREATE_OBJECT requires an even number of arguments, found %s", new Object[]{Integer.valueOf(r9.size())}));
    L100:
        if (r9.isEmpty() == true) goto L110;
        zzae r24 = new zzae();
        Iterator r25 = r9.iterator();
    L104:
        if (r25.hasNext() == false) goto L183;
        zzap r26 = r8.zzb((zzap) r25.next());
        if ((r26 instanceof zzag) == true) goto L109;
        r24.zzq(r4, r26);
        r4 = r4 + 1;
        goto L104
    L109:
        throw new IllegalStateException("Failed to evaluate array element");
    L183:
        return r24;
    L110:
        return new zzae();
    }
}
