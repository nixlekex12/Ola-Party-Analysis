package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzgal extends AbstractMap implements Serializable {
    private static final Object zzd = null;

    @CheckForNull
    transient int[] zza;

    @CheckForNull
    transient Object[] zzb;

    @CheckForNull
    transient Object[] zzc;

    @CheckForNull
    private transient Object zze;
    private transient int zzf;
    private transient int zzg;

    @CheckForNull
    private transient Set zzh;

    @CheckForNull
    private transient Set zzi;

    @CheckForNull
    private transient Collection zzj;

    static {
        zzd = new Object();
    }

    zzgal() {
        zzp(3);
    }

    zzgal(int r1) {
        zzp(8);
    }

    private final int[] zzA() {
        int[] r0 = this.zza;
        Objects.requireNonNull(r0);
        return r0;
    }

    private final Object[] zzB() {
        Object[] r0 = this.zzb;
        Objects.requireNonNull(r0);
        return r0;
    }

    private final Object[] zzC() {
        Object[] r0 = this.zzc;
        Objects.requireNonNull(r0);
        return r0;
    }

    static /* bridge */ /* synthetic */ int zza(zzgal r0) {
        return r0.zzf;
    }

    static /* bridge */ /* synthetic */ int zzb(zzgal r0) {
        return r0.zzg;
    }

    static /* bridge */ /* synthetic */ int zzc(zzgal r0) {
        return r0.zzv();
    }

    static /* bridge */ /* synthetic */ int zzd(zzgal r0, Object r1) {
        return r0.zzw(r1);
    }

    static /* synthetic */ Object zzg(zzgal r0, int r1) {
        return r0.zzB()[r1];
    }

    static /* bridge */ /* synthetic */ Object zzh(zzgal r0, Object r1) {
        return r0.zzy(r1);
    }

    static /* synthetic */ Object zzi(zzgal r0) {
        Object r1 = r0.zze;
        Objects.requireNonNull(r1);
        return r1;
    }

    static /* synthetic */ Object zzj(zzgal r0, int r1) {
        return r0.zzC()[r1];
    }

    static /* bridge */ /* synthetic */ Object zzk() {
        return zzd;
    }

    static /* bridge */ /* synthetic */ void zzm(zzgal r0, int r1) {
        r0.zzg = r1;
    }

    static /* synthetic */ void zzn(zzgal r0, int r1, Object r2) {
        r0.zzC()[r1] = r2;
    }

    static /* bridge */ /* synthetic */ int[] zzs(zzgal r0) {
        return r0.zzA();
    }

    static /* bridge */ /* synthetic */ Object[] zzt(zzgal r0) {
        return r0.zzB();
    }

    static /* bridge */ /* synthetic */ Object[] zzu(zzgal r0) {
        return r0.zzC();
    }

    private final int zzv() {
        return (1 << (this.zzf & 31)) - 1;
    }

    private final int zzw(@CheckForNull Object r8) {
        if (zzr() == false) goto L5;
        return -1;
    L5:
        int r0 = zzgau.zzb(r8);
        int r2 = zzv();
        Object r3 = this.zze;
        Objects.requireNonNull(r3);
        int r4 = zzgam.zzc(r3, r0 & r2);
        if (r4 == 0) goto L16;
        int r5 = ~r2;
        int r1 = r0 & r5;
    L8:
        int r6 = r4 - 1;
        int r7 = zzA()[r6];
        if ((r7 & r5) == r1) goto L11;
    L14:
        r4 = r7 & r2;
        if (r4 != 0) goto L8;
    L11:
        if (zzfya.zza(r8, zzB()[r6]) == false) goto L14;
        return r6;
    L16:
        return -1;
    }

    private final int zzx(int r9, int r10, int r11, int r12) {
        int r0 = r10 - 1;
        Object r13 = zzgam.zzd(r10);
        if (r12 == 0) goto L5;
        zzgam.zze(r13, r11 & r0, r12 + 1);
    L5:
        Object r14 = this.zze;
        Objects.requireNonNull(r14);
        int[] r15 = zzA();
        int r1 = 0;
    L6:
        if (r1 > r9) goto L11;
        int r2 = zzgam.zzc(r14, r1);
    L8:
        if (r2 == 0) goto L10;
        int r3 = r2 - 1;
        int r4 = r15[r3];
        int r5 = ((~r9) & r4) | r1;
        int r6 = r5 & r0;
        int r7 = zzgam.zzc(r13, r6);
        zzgam.zze(r13, r6, r2);
        r15[r3] = ((~r0) & r5) | (r7 & r0);
        r2 = r4 & r9;
        goto L8
    L10:
        r1 = r1 + 1;
        goto L6
    L11:
        this.zze = r13;
        zzz(r0);
        return r0;
    }

    private final Object zzy(@CheckForNull Object r9) {
        if (zzr() == true) goto L10;
        int r0 = zzv();
        Object r4 = this.zze;
        Objects.requireNonNull(r4);
        int r10 = zzgam.zzb(r9, null, r0, r4, zzA(), zzB(), null);
        if (r10 == (-1)) goto L10;
        Object r2 = zzC()[r10];
        zzq(r10, r0);
        this.zzg--;
        zzo();
        return r2;
    L10:
        return zzd;
    }

    private final void zzz(int r2) {
        int r3 = 32 - Integer.numberOfLeadingZeros(r2);
        int r4 = r3 & 31;
        this.zzf = r4 | (this.zzf & (-32));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (zzr() == false) goto L5;
        return;
    L5:
        zzo();
        Map r0 = zzl();
        if (r0 == null) goto L10;
        this.zzf = zzgea.zzc(size(), 3, 1073741823);
        r0.clear();
        this.zze = null;
    L8:
        this.zzg = 0;
        return;
    L10:
        Arrays.fill(zzB(), 0, this.zzg, null);
        Arrays.fill(zzC(), 0, this.zzg, null);
        Object r1 = this.zze;
        Objects.requireNonNull(r1);
        if ((r1 instanceof byte[]) == false) goto L14;
        Arrays.fill((byte[]) r1, (byte) 0);
    L17:
        Arrays.fill(zzA(), 0, this.zzg, 0);
        goto L8
    L14:
        if ((r1 instanceof short[]) == false) goto L16;
        Arrays.fill((short[]) r1, 0);
        goto L17
    L16:
        Arrays.fill((int[]) r1, 0);
        goto L17
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(@CheckForNull Object r2) {
        Map r0 = zzl();
        if (r0 == null) goto L6;
        return r0.containsKey(r2);
    L6:
        if (zzw(r2) != (-1)) goto L9;
        return false;
    L9:
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(@CheckForNull Object r4) {
        Map r0 = zzl();
        if (r0 != null) goto L14;
        int r1 = 0;
    L6:
        if (r1 >= this.zzg) goto L12;
        if (zzfya.zza(r4, zzC()[r1]) == true) goto L9;
        r1 = r1 + 1;
        goto L6
    L9:
        return true;
    L12:
        return false;
    L14:
        return r0.containsValue(r4);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        Set r0 = this.zzi;
        if (r0 != null) goto L6;
        zzgaf r1 = new zzgaf(this);
        this.zzi = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CheckForNull
    public final Object get(@CheckForNull Object r2) {
        Map r0 = zzl();
        if (r0 != null) goto L5;
        int r3 = zzw(r2);
        if (r3 != (-1)) goto L11;
        return null;
    L11:
        return zzC()[r3];
    L5:
        return r0.get(r2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        if (size() != 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        Set r0 = this.zzh;
        if (r0 != null) goto L6;
        zzgai r1 = new zzgai(this);
        this.zzh = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CheckForNull
    public final Object put(Object r18, Object r19) {
        if (zzr() == false) goto L10;
        zzfyg.zzk(zzr(), "Arrays already allocated");
        int r3 = this.zzf;
        int r4 = Math.max(r3 + 1, 2);
        int r5 = Integer.highestOneBit(r4);
        if (r4 <= r5) goto L9;
        r5 = r5 + r5;
        if (r5 > 0) goto L9;
        r5 = 1073741824;
    L9:
        int r6 = Math.max(4, r5);
        this.zze = zzgam.zzd(r6);
        zzz(r6 - 1);
        this.zza = new int[r3];
        this.zzb = new Object[r3];
        this.zzc = new Object[r3];
    L10:
        Map r7 = zzl();
        if (r7 != null) goto L13;
        int[] r8 = zzA();
        Object[] r9 = zzB();
        Object[] r10 = zzC();
        int r11 = this.zzg;
        int r12 = r11 + 1;
        int r13 = zzgau.zzb(r18);
        int r14 = zzv();
        int r15 = r13 & r14;
        Object r16 = this.zze;
        Objects.requireNonNull(r16);
        int r17 = zzgam.zzc(r16, r15);
        if (r17 != 0) goto L19;
        if (r12 <= r14) goto L18;
    L17:
        r14 = zzx(r14, zzgam.zza(r14), r13, r11);
    L39:
        int r20 = zzA().length;
        if (r12 <= r20) goto L44;
        int r21 = Math.min(1073741823, (Math.max(1, r20 >>> 1) + r20) | 1);
        if (r21 == r20) goto L44;
        this.zza = Arrays.copyOf(zzA(), r21);
        this.zzb = Arrays.copyOf(zzB(), r21);
        this.zzc = Arrays.copyOf(zzC(), r21);
    L44:
        zzA()[r11] = (~r14) & r13;
        zzB()[r11] = r18;
        zzC()[r11] = r19;
        this.zzg = r12;
        zzo();
        return null;
    L18:
        Object r22 = this.zze;
        Objects.requireNonNull(r22);
        zzgam.zze(r22, r15, r12);
        goto L39
    L19:
        int r110 = ~r14;
        int r111 = r13 & r110;
        int r112 = 0;
    L20:
        int r113 = r17 - 1;
        int r114 = r8[r113];
        int r115 = r114 & r110;
        if (r115 == r111) goto L23;
    L27:
        int r116 = r114 & r14;
        r112 = r112 + 1;
        if (r116 == 0) goto L30;
        r17 = r116;
        goto L20
    L30:
        if (r112 < 9) goto L36;
        LinkedHashMap r23 = new LinkedHashMap(zzv() + 1, 1.0f);
        int r24 = zze();
    L32:
        if (r24 < 0) goto L34;
        r23.put(zzB()[r24], zzC()[r24]);
        r24 = zzf(r24);
        goto L32
    L34:
        this.zze = r23;
        this.zza = null;
        this.zzb = null;
        this.zzc = null;
        zzo();
        return r23.put(r18, r19);
    L36:
        if (r12 > r14) goto L17;
        r8[r113] = (r12 & r14) | r115;
        goto L39
    L23:
        if (zzfya.zza(r18, r9[r113]) == false) goto L27;
        Object r1 = r10[r113];
        r10[r113] = r19;
        return r1;
    L13:
        return r7.put(r18, r19);
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CheckForNull
    public final Object remove(@CheckForNull Object r2) {
        Map r0 = zzl();
        if (r0 != null) goto L5;
        Object r3 = zzy(r2);
        if (r3 != zzd) goto L10;
        return null;
    L10:
        return r3;
    L5:
        return r0.remove(r2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map r0 = zzl();
        if (r0 == null) goto L6;
        return r0.size();
    L6:
        return this.zzg;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        Collection r0 = this.zzj;
        if (r0 != null) goto L6;
        zzgak r1 = new zzgak(this);
        this.zzj = r1;
        return r1;
    L6:
        return r0;
    }

    final int zze() {
        if (isEmpty() == false) goto L6;
        return -1;
    L6:
        return 0;
    }

    final int zzf(int r2) {
        int r3 = r2 + 1;
        if (r3 >= this.zzg) goto L5;
        return r3;
    L5:
        return -1;
    }

    @CheckForNull
    final Map zzl() {
        Object r0 = this.zze;
        if ((r0 instanceof Map) == true) goto L5;
        return null;
    L5:
        return (Map) r0;
    }

    final void zzo() {
        this.zzf += 32;
    }

    final void zzp(int r3) {
        this.zzf = zzgea.zzc(r3, 1, 1073741823);
    }

    final void zzq(int r11, int r12) {
        Object r0 = this.zze;
        Objects.requireNonNull(r0);
        int[] r1 = zzA();
        Object[] r2 = zzB();
        Object[] r3 = zzC();
        int r4 = size() - 1;
        if (r11 >= r4) goto L13;
        int r7 = r11 + 1;
        Object r8 = r2[r4];
        r2[r11] = r8;
        r3[r11] = r3[r4];
        r2[r4] = null;
        r3[r4] = null;
        r1[r11] = r1[r4];
        r1[r4] = 0;
        int r13 = zzgau.zzb(r8) & r12;
        int r5 = zzgam.zzc(r0, r13);
        int r6 = r4 + 1;
        if (r5 == r6) goto L11;
    L6:
        int r9 = r5 - 1;
        int r14 = r1[r9];
        int r10 = r14 & r12;
        if (r10 == r6) goto L9;
        r5 = r10;
        goto L6
    L9:
        r1[r9] = (r14 & (~r12)) | (r12 & r7);
        return;
    L11:
        zzgam.zze(r0, r13, r7);
        return;
    L13:
        r2[r11] = null;
        r3[r11] = null;
        r1[r11] = 0;
    }

    final boolean zzr() {
        if (this.zze != null) goto L6;
        return true;
    L6:
        return false;
    }
}
