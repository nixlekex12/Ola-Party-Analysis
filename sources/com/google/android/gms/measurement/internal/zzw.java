package com.google.android.gms.measurement.internal;

import android.util.Log;
import androidx.collection.a;
import com.google.android.gms.internal.measurement.zzoi;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
final class zzw extends zzx {
    final /* synthetic */ zzz zza;
    private final com.google.android.gms.internal.measurement.zzej zzh;

    zzw(zzz r1, String r2, int r3, com.google.android.gms.internal.measurement.zzej r4) {
        this.zza = r1;
        super(r2, r3);
        this.zzh = r4;
    }

    @Override // com.google.android.gms.measurement.internal.zzx
    final int zza() {
        return this.zzh.zzb();
    }

    @Override // com.google.android.gms.measurement.internal.zzx
    final boolean zzb() {
        return this.zzh.zzo();
    }

    @Override // com.google.android.gms.measurement.internal.zzx
    final boolean zzc() {
        return false;
    }

    final boolean zzd(Long r16, Long r17, com.google.android.gms.internal.measurement.zzfs r18, long r19, zzar r21, boolean r22) {
        zzoi.zzc();
        boolean r1 = this.zza.zzs.zzf().zzs(this.zzb, zzel.zzX);
        if (this.zzh.zzn() == false) goto L5;
        long r2 = r21.zze;
    L6:
        Integer r5 = null;
        Integer r6 = null;
        Boolean r7 = null;
        r7 = null;
        r7 = null;
        r7 = null;
        r7 = null;
        r7 = null;
        if (Log.isLoggable(this.zza.zzs.zzaz().zzq(), 2) == false) goto L14;
        zzew r4 = this.zza.zzs.zzaz().zzj();
        Integer r8 = Integer.valueOf(this.zzc);
        if (this.zzh.zzp() == false) goto L11;
        Integer r9 = Integer.valueOf(this.zzh.zzb());
    L12:
        r4.zzd("Evaluating filter. audience, filter, event", r8, r9, this.zza.zzs.zzj().zzd(this.zzh.zzg()));
        this.zza.zzs.zzaz().zzj().zzb("Filter definition", this.zza.zzf.zzu().zzo(this.zzh));
        goto L14
    L11:
        r9 = null;
    L14:
        if (this.zzh.zzp() == true) goto L16;
    L154:
        zzew r3 = this.zza.zzs.zzaz().zzk();
        Object r10 = zzey.zzn(this.zzb);
        if (this.zzh.zzp() == false) goto L157;
        r5 = Integer.valueOf(this.zzh.zzb());
    L157:
        r3.zzc("Invalid event filter ID. appId, id", r10, String.valueOf(r5));
        return false;
    L16:
        if (this.zzh.zzb() > 256) goto L154;
        boolean r11 = this.zzh.zzk();
        boolean r12 = this.zzh.zzm();
        boolean r13 = this.zzh.zzn();
        if (r11 == true) goto L24;
        if (r12 == true) goto L24;
        if (r13 == true) goto L24;
        boolean r14 = false;
    L25:
        if (r22 == false) goto L32;
        if (r14 == true) goto L32;
        zzew r15 = this.zza.zzs.zzaz().zzj();
        Integer r20 = Integer.valueOf(this.zzc);
        if (this.zzh.zzp() == false) goto L30;
        r6 = Integer.valueOf(this.zzh.zzb());
    L30:
        r15.zzc("Event filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", r20, r6);
        return true;
    L32:
        com.google.android.gms.internal.measurement.zzej r23 = this.zzh;
        String r24 = r18.zzh();
        if (r23.zzo() == false) goto L40;
        Boolean r25 = zzx.zzh(r2, r23.zzf());
        if (r25 != null) goto L38;
    L126:
        zzew r26 = this.zza.zzs.zzaz().zzj();
        if (r7 != null) goto L129;
        Object r27 = "null";
    L130:
        r26.zzb("Event filter result", r27);
        if (r7 != null) goto L133;
        return false;
    L133:
        Boolean r28 = Boolean.TRUE;
        this.zzd = r28;
        if (r7.booleanValue() == true) goto L136;
        return true;
    L136:
        this.zze = r28;
        if (r14 == true) goto L139;
    L153:
        return true;
    L139:
        if (r18.zzu() == false) goto L153;
        Long r29 = Long.valueOf(r18.zzd());
        if (this.zzh.zzm() == false) goto L148;
        if (r1 == true) goto L144;
    L147:
        this.zzg = r29;
        goto L153
    L144:
        if (this.zzh.zzo() == false) goto L147;
        r29 = r16;
        goto L147
    L148:
        if (r1 == true) goto L150;
    L152:
        this.zzf = r29;
        goto L153
    L150:
        if (this.zzh.zzo() == false) goto L152;
        r29 = r17;
        goto L152
    L129:
        r27 = r7;
        goto L130
    L38:
        if (r25.booleanValue() == true) goto L40;
    L39:
        r7 = Boolean.FALSE;
    L40:
        HashSet r30 = new HashSet();
        Iterator r31 = r23.zzh().iterator();
    L42:
        if (r31.hasNext() == false) goto L48;
        com.google.android.gms.internal.measurement.zzel r110 = (com.google.android.gms.internal.measurement.zzel) r31.next();
        if (r110.zze().isEmpty() == true) goto L45;
        r30.add(r110.zze());
        goto L42
    L45:
        zzew r32 = this.zza.zzs.zzaz().zzk();
        String r33 = this.zza.zzs.zzj().zzd(r24);
        String r34 = "null or empty param name in filter. event";
    L46:
        r32.zzb(r34, r33);
        goto L126
    L48:
        a r35 = new a();
        Iterator r111 = r18.zzi().iterator();
    L50:
        if (r111.hasNext() == false) goto L70;
        com.google.android.gms.internal.measurement.zzfw r112 = (com.google.android.gms.internal.measurement.zzfw) r111.next();
        if (r30.contains(r112.zzg()) == false) goto L50;
        if (r112.zzw() == false) goto L60;
        String r113 = r112.zzg();
        if (r112.zzw() == false) goto L58;
        Object r114 = Long.valueOf(r112.zzd());
    L67:
        r35.put(r113, r114);
    L58:
        r114 = null;
        goto L67
    L60:
        if (r112.zzu() == false) goto L65;
        r113 = r112.zzg();
        if (r112.zzu() == false) goto L58;
        r114 = Double.valueOf(r112.zza());
        goto L67
    L65:
        if (r112.zzy() == false) goto L68;
        r113 = r112.zzg();
        r114 = r112.zzh();
        goto L67
    L68:
        zzew r36 = this.zza.zzs.zzaz().zzk();
        String r37 = this.zza.zzs.zzj().zzd(r24);
        String r38 = this.zza.zzs.zzj().zze(r112.zzg());
        String r39 = "Unknown value for param. event, param";
    L69:
        r36.zzc(r39, r37, r38);
        goto L126
    L70:
        Iterator r40 = r23.zzh().iterator();
    L72:
        if (r40.hasNext() == false) goto L125;
        com.google.android.gms.internal.measurement.zzel r41 = (com.google.android.gms.internal.measurement.zzel) r40.next();
        if (r41.zzh() == true) goto L76;
    L78:
        boolean r115 = false;
    L79:
        String r116 = r41.zze();
        if (r116.isEmpty() == true) goto L81;
        Object r117 = r35.get(r116);
        if ((r117 instanceof Long) == true) goto L85;
        if ((r117 instanceof Double) == true) goto L96;
        if ((r117 instanceof String) == false) goto L121;
        if (r41.zzk() == false) goto L110;
        Boolean r42 = zzx.zzf((String) r117, r41.zzd(), this.zza.zzs.zzaz());
    L114:
        if (r42 == null) goto L126;
        if (r42.booleanValue() != r115) goto L72;
    L110:
        if (r41.zzi() == false) goto L120;
        String r118 = (String) r117;
        if (zzlk.zzx(r118) == false) goto L119;
        r42 = zzx.zzi(r118, r41.zzc());
        goto L114
    L119:
        r36 = this.zza.zzs.zzaz().zzk();
        r37 = this.zza.zzs.zzj().zzd(r24);
        r38 = this.zza.zzs.zzj().zze(r116);
        r39 = "Invalid param value for number filter. event, param";
        goto L69
    L120:
        r36 = this.zza.zzs.zzaz().zzk();
        r37 = this.zza.zzs.zzj().zzd(r24);
        r38 = this.zza.zzs.zzj().zze(r116);
        r39 = "No filter for String param. event, param";
        goto L69
    L121:
        zzey r43 = this.zza.zzs.zzaz();
        if (r117 != null) goto L124;
        r43.zzj().zzc("Missing param for filter. event, param", this.zza.zzs.zzj().zzd(r24), this.zza.zzs.zzj().zze(r116));
        goto L39
    L124:
        r36 = r43.zzk();
        r37 = this.zza.zzs.zzj().zzd(r24);
        r38 = this.zza.zzs.zzj().zze(r116);
        r39 = "Unknown param type. event, param";
        goto L69
    L96:
        if (r41.zzi() == false) goto L97;
        Boolean r44 = zzx.zzg(((Double) r117).doubleValue(), r41.zzc());
        if (r44 == null) goto L126;
        if (r44.booleanValue() != r115) goto L72;
    L97:
        r36 = this.zza.zzs.zzaz().zzk();
        r37 = this.zza.zzs.zzj().zzd(r24);
        r38 = this.zza.zzs.zzj().zze(r116);
        r39 = "No number filter for double param. event, param";
        goto L69
    L85:
        if (r41.zzi() == false) goto L86;
        Boolean r45 = zzx.zzh(((Long) r117).longValue(), r41.zzc());
        if (r45 == null) goto L126;
        if (r45.booleanValue() != r115) goto L72;
    L86:
        r36 = this.zza.zzs.zzaz().zzk();
        r37 = this.zza.zzs.zzj().zzd(r24);
        r38 = this.zza.zzs.zzj().zze(r116);
        r39 = "No number filter for long param. event, param";
        goto L69
    L81:
        r32 = this.zza.zzs.zzaz().zzk();
        r33 = this.zza.zzs.zzj().zzd(r24);
        r34 = "Event has empty param name. event";
        goto L46
    L76:
        if (r41.zzg() == false) goto L78;
        r115 = true;
        goto L79
    L125:
        r7 = Boolean.TRUE;
    L24:
        r14 = true;
        goto L25
    L5:
        r2 = r19;
        goto L6
    }
}
