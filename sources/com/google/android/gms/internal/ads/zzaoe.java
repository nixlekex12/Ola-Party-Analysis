package com.google.android.gms.internal.ads;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.Arrays;
import java.util.Collections;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaoe implements zzaoc {
    private static final double[] zza = null;
    private String zzb;
    private zzafa zzc;

    @Nullable
    private final zzapr zzd;

    @Nullable
    private final zzfu zze;

    @Nullable
    private final zzaor zzf;
    private final boolean[] zzg;
    private final zzaod zzh;
    private long zzi;
    private boolean zzj;
    private boolean zzk;
    private long zzl;
    private long zzm;
    private long zzn;
    private long zzo;
    private boolean zzp;
    private boolean zzq;

    static {
        zza = new double[]{23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    }

    public zzaoe() {
        throw null;
    }

    zzaoe(@Nullable zzapr r3) {
        this.zzd = r3;
        this.zzg = new boolean[4];
        this.zzh = new zzaod(TJ.FLAG_FORCESSE3);
        if (r3 == null) goto L5;
        this.zzf = new zzaor(178, TJ.FLAG_FORCESSE3);
        zzfu r4 = new zzfu();
    L6:
        this.zze = r4;
        this.zzm = -9223372036854775807L;
        this.zzo = -9223372036854775807L;
        return;
    L5:
        r4 = null;
        this.zzf = null;
        goto L6
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.ads.zzaoc
    public final void zza(zzfu r21) {
        zzeq.zzb(this.zzc);
        int r1 = r21.zzd();
        int r2 = r21.zze();
        byte[] r3 = r21.zzM();
        this.zzi += (long) r21.zzb();
        this.zzc.zzq(r21, r21.zzb());
    L3:
        int r4 = zzgr.zza(r3, r1, r2, this.zzg);
        if (r4 == r2) goto L6;
        int r7 = r4 + 3;
        int r5 = r21.zzM()[r7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r8 = r4 - r1;
        if (this.zzk == true) goto L40;
        if (r8 <= 0) goto L16;
        this.zzh.zza(r3, r1, r4);
    L16:
        if (r8 >= 0) goto L18;
        int r9 = -r8;
    L20:
        if (this.zzh.zzc(r5, r9) == false) goto L40;
        zzaod r10 = this.zzh;
        String r12 = this.zzb;
        r12.getClass();
        byte[] r13 = Arrays.copyOf(r10.zzc, r10.zza);
        int r15 = r13[4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r11 = r13[5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r14 = r13[6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r19 = r11 & 15;
        int r16 = (r11 >> 4) | (r15 << 4);
        int r17 = (r13[7] & 240) >> 4;
        int r18 = (r19 << 8) | r14;
        if (r17 != 2) goto L24;
        int r6 = r18 * 4;
        int r110 = r16 * 3;
    L30:
        float r20 = r6 / r110;
    L31:
        zzal r111 = new zzal();
        r111.zzK(r12);
        r111.zzX("video/mpeg2");
        r111.zzac(r16);
        r111.zzI(r18);
        r111.zzT(r20);
        r111.zzL(Collections.singletonList(r13));
        zzan r22 = r111.zzad();
        int r112 = (r13[7] & 15) - 1;
        long r113 = 0;
        if (r112 >= 0) goto L34;
    L39:
        Pair r23 = Pair.create(r22, Long.valueOf(r113));
        this.zzc.zzl((zzan) r23.first);
        this.zzl = ((Long) r23.second).longValue();
        this.zzk = true;
        goto L40
    L34:
        if (r112 >= 8) goto L39;
        double r114 = zza[r112];
        byte r24 = r13[r10.zzb + 9];
        int r115 = (r24 & 96) >> 5;
        int r25 = r24 & 31;
        if (r115 == r25) goto L38;
        r114 = r114 * ((((double) r115) + 1.0d) / ((double) (r25 + 1)));
    L38:
        r113 = (long) (1000000.0d / r114);
        goto L39
    L24:
        if (r17 == 3) goto L28;
        if (r17 == 4) goto L27;
        r20 = 1.0f;
        goto L31
    L27:
        r6 = r18 * 121;
        r110 = r16 * 100;
        goto L30
    L28:
        r6 = r18 * 16;
        r110 = r16 * 9;
        goto L30
    L18:
        r9 = 0;
    L40:
        zzaor r26 = this.zzf;
        if (r26 == null) goto L53;
        if (r8 <= 0) goto L44;
        r26.zza(r3, r1, r4);
        int r27 = 0;
    L46:
        if (this.zzf.zzd(r27) == false) goto L48;
        zzaor r28 = this.zzf;
        int r29 = zzgr.zzb(r28.zza, r28.zzb);
        zzfu r30 = this.zze;
        int r31 = zzgd.zza;
        r30.zzI(this.zzf.zza, r29);
        this.zzd.zza(this.zzo, this.zze);
    L48:
        if (r5 != 178) goto L53;
        if (r21.zzM()[r4 + 2] != 1) goto L52;
        this.zzf.zzc(178);
    L52:
        r5 = 178;
        goto L53
    L44:
        r27 = -r8;
    L53:
        if (r5 != 0) goto L55;
    L61:
        int r32 = r2 - r4;
        if (this.zzq == true) goto L64;
    L68:
        long r33 = -9223372036854775807L;
    L70:
        if (this.zzj == true) goto L72;
    L75:
        this.zzn = this.zzi - ((long) r32);
        long r116 = this.zzm;
        if (r116 != r33) goto L82;
        long r34 = this.zzo;
        if (r34 == r33) goto L81;
        r116 = r34 + this.zzl;
        goto L82
    L81:
        r116 = r33;
    L82:
        this.zzo = r116;
        this.zzp = false;
        this.zzm = r33;
        this.zzj = true;
    L83:
        if (r5 != 0) goto L85;
        boolean r117 = true;
    L86:
        this.zzq = r117;
    L87:
        r2 = r2;
        r3 = r3;
        r1 = r7;
        goto L3
    L85:
        r117 = false;
        goto L86
    L72:
        if (this.zzq == false) goto L83;
    L64:
        if (this.zzk == false) goto L68;
        long r35 = this.zzo;
        if (r35 == (-9223372036854775807L)) goto L68;
        boolean r118 = this.zzp;
        r33 = -9223372036854775807L;
        this.zzc.zzs(r35, r118 ? 1 : 0, ((int) (this.zzi - this.zzn)) - r32, r32, null);
        goto L70
    L55:
        if (r5 == 179) goto L61;
        if (r5 != 184) goto L60;
        this.zzp = true;
    L60:
        r2 = r2;
        r3 = r3;
        goto L87
    L6:
        if (this.zzk == true) goto L8;
        this.zzh.zza(r3, r1, r2);
    L8:
        zzaor r36 = this.zzf;
        if (r36 == null) goto L91;
        r36.zza(r3, r1, r2);
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzaoc
    public final void zzb(zzadx r3, zzapo r4) {
        r4.zzc();
        this.zzb = r4.zzb();
        this.zzc = r3.zzw(r4.zza(), 2);
        zzapr r0 = this.zzd;
        if (r0 == null) goto L6;
        r0.zzb(r3, r4);
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzaoc
    public final void zzc() {
    }

    @Override // com.google.android.gms.internal.ads.zzaoc
    public final void zzd(long r1, int r3) {
        this.zzm = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzaoc
    public final void zze() {
        zzgr.zzf(this.zzg);
        this.zzh.zzb();
        zzaor r0 = this.zzf;
        if (r0 == null) goto L5;
        r0.zzb();
    L5:
        this.zzi = 0;
        this.zzj = false;
        this.zzm = -9223372036854775807L;
        this.zzo = -9223372036854775807L;
    }
}
