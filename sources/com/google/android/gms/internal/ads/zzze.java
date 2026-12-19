package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
public final class zzze extends zzzj implements zzmo {
    private static final zzgcn zzb = null;

    @Nullable
    public final Context zza;
    private final Object zzc;
    private final boolean zzd;

    @GuardedBy
    private zzys zze;

    @Nullable
    @GuardedBy
    private zzyx zzf;

    @GuardedBy
    private zzk zzg;
    private final zzxx zzh;

    static {
        zzb = zzgcn.zzb(new zzyb());
    }

    public zzze(Context r4) {
        zzxx r0 = new zzxx();
        zzys r1 = zzys.zzd(r4);
        this.zzc = new Object();
        if (r4 == null) goto L5;
        Context r2 = r4.getApplicationContext();
    L6:
        this.zza = r2;
        this.zzh = r0;
        this.zze = r1;
        this.zzg = zzk.zza;
        boolean r3 = false;
        if (r4 != null) goto L9;
    L11:
        this.zzd = r3;
        if (r3 == true) goto L18;
        if (r4 == null) goto L18;
        if (zzgd.zza < 32) goto L18;
        this.zzf = zzyx.zza(r4);
    L18:
        if (this.zze.zzS == false) goto L22;
        if (r4 != null) goto L23;
        zzfk.zzf("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        return;
    L23:
        return;
    L22:
        return;
    L9:
        if (zzgd.zzN(r4) == false) goto L11;
        r3 = true;
        goto L11
    L5:
        r2 = null;
        goto L6
    }

    static /* bridge */ /* synthetic */ int zzb(int r0, int r1) {
        if (r0 == 0) goto L7;
        if (r0 != r1) goto L7;
        return Integer.MAX_VALUE;
    L7:
        return Integer.bitCount(r0 & r1);
    }

    protected static int zzc(zzan r2, @Nullable String r3, boolean r4) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
    L9:
        String r5 = zzh(r3);
        String r6 = zzh(r2.zze);
        if (r6 == null) goto L24;
        if (r5 == null) goto L24;
        if (r6.startsWith(r5) == false) goto L16;
        return 3;
    L16:
        if (r5.startsWith(r6) == true) goto L29;
        int r7 = zzgd.zza;
        if (r6.split("-", 2)[0].equals(r5.split("-", 2)[0]) == false) goto L21;
        return 2;
    L21:
        return 0;
    L29:
        return 3;
    L24:
        if (r4 == false) goto L28;
        if (r6 != null) goto L28;
        return 1;
    L28:
        return 0;
    L5:
        if (r3.equals(r2.zze) == false) goto L9;
        return 4;
    }

    static /* bridge */ /* synthetic */ zzgcn zzg() {
        return zzb;
    }

    @Nullable
    protected static String zzh(@Nullable String r1) {
        if (TextUtils.isEmpty(r1) == false) goto L5;
        return null;
    L5:
        if (TextUtils.equals(r1, "und") == true) goto L10;
        return r1;
    L10:
        return null;
    }

    static /* bridge */ /* synthetic */ void zzi(zzze r0) {
        r0.zzv();
    }

    public static /* synthetic */ boolean zzm(zzze r8, zzan r9) {
        Object r0 = r8.zzc;
        monitor-enter(r0);
        boolean r2 = false;
        if (r8.zze.zzS == true) goto L7;
    L54:
        r2 = true;
    L55:
        monitor-exit(r0);     // Catch: Throwable -> L57
        return r2;
    L7:
        if (r8.zzd == true) goto L54;
        if (r9.zzA <= 2) goto L54;
        String r1 = r9.zzn;     // Catch: Throwable -> L57
        if (r1 != null) goto L15;
    L43:
        if (zzgd.zza < 32) goto L55;
        zzyx r3 = r8.zzf;     // Catch: Throwable -> L57
        if (r3 == null) goto L55;
        if (r3.zzg() == false) goto L55;
        if (r3.zze() == false) goto L55;
        if (r8.zzf.zzf() == false) goto L55;
        if (r8.zzf.zzd(r8.zzg, r9) == false) goto L55;
    L15:
        switch(r1.hashCode()) {
            case -2123537834: goto L27;
            case 187078296: goto L24;
            case 187078297: goto L21;
            case 1504578661: goto L18;
            default: goto L29;
        };
    L29:
        byte r4 = -1;
    L30:
        if (r4 == 0) goto L36;
        if (r4 == 1) goto L36;
        if (r4 == 2) goto L36;
        if (r4 != 3) goto L43;
    L36:
        if (zzgd.zza < 32) goto L54;
        zzyx r5 = r8.zzf;     // Catch: Throwable -> L57
        if (r5 == null) goto L54;
        if (r5.zzg() == true) goto L43;
    L18:
        if (r1.equals("audio/eac3") == false) goto L29;
        r4 = 1;
        goto L30
    L21:
        if (r1.equals("audio/ac4") == false) goto L29;
        r4 = 3;
        goto L30
    L24:
        if (r1.equals("audio/ac3") == false) goto L29;
        r4 = 0;
        goto L30
    L27:
        if (r1.equals("audio/eac3-joc") == false) goto L29;
        r4 = 2;
    L57:
        th = move-exception;
        throw th;
    }

    protected static boolean zzo(int r3, boolean r4) {
        int r5 = r3 & 7;
        if (r5 == 4) goto L9;
        if (r4 == true) goto L6;
        return false;
    L6:
        if (r5 == 3) goto L9;
        return false;
    L9:
        return true;
    }

    private static void zzu(zzxr r2, zzdl r3, Map r4) {
        int r5 = 0;
    L4:
        if (r5 >= r2.zzc) goto L10;
        zzde r0 = r2.zzb(r5);
        if (((zzdg) r3.zzD.get(r0)) != null) goto L9;
        r5 = r5 + 1;
        goto L4
    L9:
        throw null;
    }

    private final void zzv() {
        Object r0 = this.zzc;
        monitor-enter(r0);
        boolean r2 = false;
        if (this.zze.zzS == true) goto L7;
    L15:
        monitor-exit(r0);     // Catch: Throwable -> L19
        if (r2 == false) goto L24;
        zzt();
        return;
    L24:
        return;
    L7:
        if (this.zzd == true) goto L15;
        if (zzgd.zza < 32) goto L15;
        zzyx r1 = this.zzf;     // Catch: Throwable -> L19
        if (r1 == null) goto L15;
        if (r1.zzg() == false) goto L15;
        r2 = true;
    L19:
        th = move-exception;
        throw th;
    }

    @Nullable
    private static final Pair zzw(int r16, zzzi r17, int[][][] r18, zzyz r19, Comparator r20) {
        ArrayList r1 = new ArrayList();
        int r3 = 0;
    L4:
        if (r3 >= 2) goto L36;
        if (r16 != r17.zzc(r3)) goto L34;
        zzxr r5 = r17.zzd(r3);
        int r7 = 0;
    L9:
        if (r7 >= r5.zzc) goto L34;
        zzde r8 = r5.zzb(r7);
        List r9 = r19.zza(r3, r8, r18[r3][r7]);
        boolean[] r11 = new boolean[r8.zzb];
        int r12 = 0;
    L12:
        if (r12 >= r8.zzb) goto L33;
        int r13 = r12 + 1;
        zzza r14 = (zzza) r9.get(r12);
        int r15 = r14.zzb();
        if (r11[r12] == true) goto L32;
        if (r15 == 0) goto L32;
        if (r15 != 1) goto L20;
        RandomAccess r110 = zzgbc.zzn(r14);
    L31:
        r1.add(r110);
        goto L32
    L20:
        ArrayList r111 = new ArrayList();
        r111.add(r14);
        int r2 = r13;
    L22:
        if (r2 >= r8.zzb) goto L30;
        zzza r112 = (zzza) r9.get(r2);
        if (r112.zzb() != 2) goto L29;
        if (r14.zzc(r112) == false) goto L29;
        r111.add(r112);
        r11[r2] = true;
    L29:
        r2 = r2 + 1;
        goto L22
    L30:
        r110 = r111;
    L32:
        r12 = r13;
        goto L12
    L33:
        r7 = r7 + 1;
    L34:
        r3 = r3 + 1;
        goto L4
    L36:
        if (r1.isEmpty() == false) goto L39;
        return null;
    L39:
        List r0 = (List) Collections.max(r1, r20);
        int[] r4 = new int[r0.size()];
        int r6 = 0;
    L41:
        if (r6 >= r0.size()) goto L43;
        r4[r6] = ((zzza) r0.get(r6)).zzc;
        r6 = r6 + 1;
        goto L41
    L43:
        zzza r10 = (zzza) r0.get(0);
        return Pair.create(new zzzf(r10.zzb, r4, 0), Integer.valueOf(r10.zza));
    }

    @Override // com.google.android.gms.internal.ads.zzmo
    public final void zza(zzmn r2) {
        Object r3 = this.zzc;
        monitor-enter(r3);
        boolean r0 = this.zze.zzW;     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzzj
    protected final Pair zzd(zzzi r27, int[][][] r28, final int[] r29, zzvo r30, zzdc r31) throws zzjh {
        Object r4 = this.zzc;
        monitor-enter(r4);
        final zzys r5 = this.zze;     // Catch: Throwable -> L127
        if (r5.zzS == true) goto L7;
    L11:
        monitor-exit(r4);     // Catch: Throwable -> L127
        int r6 = 2;
        zzzf[] r7 = new zzzf[2];
        Pair r8 = zzw(2, r27, r28, new zzyh(r5, r29), new zzyi());
        int r9 = 4;
        if (r8 != null) goto L15;
        Pair r10 = zzw(4, r27, r28, new zzyd(r5), new zzye());
    L17:
        if (r10 == null) goto L20;
        r7[((Integer) r10.second).intValue()] = (zzzf) r10.first;
    L19:
        int r11 = 0;
    L22:
        int r12 = 1;
        if (r11 >= 2) goto L30;
        if (r27.zzc(r11) != 2) goto L29;
        if (r27.zzd(r11).zzc <= 0) goto L29;
        final boolean r13 = true;
    L31:
        Pair r3 = zzw(1, r27, r28, new zzyf(this, r5, r13, r29), new zzyg());
        if (r3 == null) goto L34;
        r7[((Integer) r3.second).intValue()] = (zzzf) r3.first;
    L34:
        if (r3 != null) goto L36;
        final String r14 = null;
    L37:
        int r15 = 3;
        Pair r16 = zzw(3, r27, r28, new zzyj(r5, r14), new zzyk());
        if (r16 == null) goto L40;
        r7[((Integer) r16.second).intValue()] = (zzzf) r16.first;
    L40:
        int r17 = 0;
    L41:
        if (r17 >= r6) goto L67;
        int r18 = r27.zzc(r17);
        if (r18 == r6) goto L66;
        if (r18 == r12) goto L66;
        if (r18 == r15) goto L66;
        if (r18 == r9) goto L66;
        zzxr r19 = r27.zzd(r17);
        int[][] r110 = r28[r17];
        int r111 = 0;
        zzde r112 = null;
        int r113 = 0;
        zzyn r114 = null;
    L49:
        if (r111 >= r19.zzc) goto L62;
        zzde r20 = r19.zzb(r111);
        int[] r115 = r110[r111];
        zzyn r116 = r114;
        int r21 = 0;
    L52:
        if (r21 >= r20.zzb) goto L61;
        if (zzo(r115[r21], r5.zzT) == false) goto L60;
        zzyn r117 = new zzyn(r20.zzb(r21), r115[r21]);
        if (r116 != null) goto L58;
    L59:
        r112 = r20;
        r113 = r21;
        r116 = r117;
        goto L60
    L58:
        if (r117.zza(r116) > 0) goto L59;
    L60:
        r21 = r21 + 1;
        goto L52
    L61:
        r111 = r111 + 1;
        r114 = r116;
        goto L49
    L62:
        if (r112 != null) goto L64;
        zzzf r22 = null;
    L65:
        r7[r17] = r22;
        goto L66
    L64:
        r22 = new zzzf(r112, new int[]{r113}, 0);
    L66:
        r17 = r17 + 1;
        r6 = 2;
        r9 = 4;
        r12 = 1;
        r15 = 3;
        goto L41
    L67:
        HashMap r2 = new HashMap();
        int r23 = 2;
        int r24 = 0;
    L68:
        if (r24 >= 2) goto L70;
        zzu(r27.zzd(r24), r5, r2);
        r24 = r24 + 1;
        goto L68
    L70:
        zzu(r27.zze(), r5, r2);
        int r25 = 0;
    L71:
        if (r25 >= 2) goto L77;
        if (((zzdg) r2.get(Integer.valueOf(r27.zzc(r25)))) != null) goto L76;
        r25 = r25 + 1;
        goto L71
    L76:
        throw null;
    L77:
        int r26 = 0;
    L78:
        if (r26 >= r23) goto L87;
        zzxr r32 = r27.zzd(r26);
        if (r5.zzg(r26, r32) == false) goto L85;
        if (r5.zze(r26, r32) != null) goto L86;
        r7[r26] = null;
        goto L85
    L86:
        throw null;
    L85:
        r26 = r26 + 1;
        r23 = 2;
        goto L78
    L87:
        int r33 = 2;
        int r34 = 0;
    L88:
        if (r34 >= r33) goto L97;
        int r35 = r27.zzc(r34);
        if (r5.zzf(r34) == false) goto L92;
    L95:
        r7[r34] = null;
    L96:
        r34 = r34 + 1;
        r33 = 2;
        goto L88
    L92:
        if (r5.zzE.contains(Integer.valueOf(r35)) == false) goto L96;
    L97:
        zzxx r36 = this.zzh;
        zzzu r37 = zzr();
        zzgbc r38 = zzxy.zzf(r7);
        int r39 = 2;
        zzzg[] r118 = new zzzg[2];
        int r119 = 0;
    L98:
        if (r119 >= r39) goto L111;
        zzzf r40 = r7[r119];
        if (r40 == null) goto L110;
        int[] r120 = r40.zzb;
        int r41 = r120.length;
        if (r41 == 0) goto L110;
        if (r41 != 1) goto L107;
        zzzg r42 = new zzzh(r40.zza, r120[0], 0, 0, null);
    L108:
        r118[r119] = r42;
        goto L110
    L107:
        r42 = r36.zza(r40.zza, r120, 0, r37, (zzgbc) r38.get(r119));
    L110:
        r119 = r119 + 1;
        r39 = 2;
        goto L98
    L111:
        zzmq[] r43 = new zzmq[r39];
        int r121 = 0;
    L112:
        if (r121 >= r39) goto L126;
        int r44 = r27.zzc(r121);
        if (r5.zzf(r121) == false) goto L116;
    L123:
        zzmq r45 = null;
    L124:
        r43[r121] = r45;
        r121 = r121 + 1;
        goto L112
    L116:
        if (r5.zzE.contains(Integer.valueOf(r44)) == true) goto L123;
        if (r27.zzc(r121) != (-2)) goto L121;
    L122:
        r45 = zzmq.zza;
        goto L124
    L121:
        if (r118[r121] == null) goto L123;
    L126:
        return Pair.create(r43, r118);
    L36:
        Object r46 = r3.first;
        r14 = ((zzzf) r46).zza.zzb(((zzzf) r46).zzb[0]).zze;
    L29:
        r11 = r11 + 1;
        goto L22
    L30:
        r13 = false;
        goto L31
    L20:
        if (r8 == null) goto L19;
        r7[((Integer) r8.second).intValue()] = (zzzf) r8.first;
        goto L19
    L15:
        r10 = null;
        goto L17
    L7:
        if (zzgd.zza < 32) goto L11;
        zzyx r47 = this.zzf;     // Catch: Throwable -> L127
        if (r47 == null) goto L11;
        Looper r48 = Looper.myLooper();     // Catch: Throwable -> L127
        zzeq.zzb(r48);     // Catch: Throwable -> L127
        r47.zzb(this, r48);     // Catch: Throwable -> L127
    L127:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzzm
    @Nullable
    public final zzmo zze() {
        return this;
    }

    public final zzys zzf() {
        Object r0 = this.zzc;
        monitor-enter(r0);
        zzys r1 = this.zze;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzzm
    public final void zzj() {
        Object r0 = this.zzc;
        monitor-enter(r0);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (zzgd.zza < 32) goto L9;
        zzyx r1 = this.zzf;     // Catch: Throwable -> L12
        if (r1 == null) goto L9;
        r1.zzc();     // Catch: Throwable -> L12
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L12
        super.zzj();
    }

    @Override // com.google.android.gms.internal.ads.zzzm
    public final void zzk(zzk r3) {
        Object r0 = this.zzc;
        monitor-enter(r0);
        boolean r1 = !this.zzg.equals(r3);     // Catch: Throwable -> L9
        this.zzg = r3;     // Catch: Throwable -> L9
        monitor-exit(r0);     // Catch: Throwable -> L9
        if (r1 == false) goto L14;
        zzv();
        return;
    L14:
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public final void zzl(zzyq r3) {
        zzys r0 = new zzys(r3, null);
        Object r4 = this.zzc;
        monitor-enter(r4);
        boolean r1 = !this.zze.equals(r0);     // Catch: Throwable -> L14
        this.zze = r0;     // Catch: Throwable -> L14
        monitor-exit(r4);     // Catch: Throwable -> L14
        if (r1 == true) goto L8;
        return;
    L8:
        if (r0.zzS == true) goto L10;
    L12:
        zzt();
        return;
    L10:
        if (this.zza != null) goto L12;
        zzfk.zzf("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
    L14:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzzm
    public final boolean zzn() {
        return true;
    }
}
