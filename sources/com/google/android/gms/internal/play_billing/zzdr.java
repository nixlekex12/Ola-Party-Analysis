package com.google.android.gms.internal.play_billing;

import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzdr {
    public static final /* synthetic */ int zza = 0;
    private static final Class zzb = null;
    private static final zzeg zzc = null;
    private static final zzeg zzd = null;

    static {
        zzeg r0 = null;
        Class<?> r1 = Class.forName("com.google.protobuf.GeneratedMessage");     // Catch: Throwable -> L5
    L6:
        zzb = r1;
        Class<?> r2 = Class.forName("com.google.protobuf.UnknownFieldSetSchema");     // Catch: Throwable -> L9
    L10:
        if (r2 != null) goto L20;
    L15:
        zzc = r0;
        zzd = new zzei();
        return;
    L20:
        r0 = (zzeg) r2.getConstructor(new Class[0]).newInstance(new Object[0]);     // Catch: Throwable -> L17
    L9:
        r2 = null;
    L5:
        r1 = null;
        goto L6
    }

    static Object zzA(Object r2, int r3, int r4, Object r5, zzeg r6) {
        if (r5 != null) goto L4;
        r5 = r6.zzc(r2);
    L4:
        r6.zzf(r5, r3, r4);
        return r5;
    }

    static void zzB(zzeg r1, Object r2, Object r3) {
        r1.zzh(r2, r1.zze(r1.zzd(r2), r1.zzd(r3)));
    }

    public static void zzC(Class r1) {
        if (zzcb.class.isAssignableFrom(r1) == true) goto L11;
        Class r0 = zzb;
        if (r0 != null) goto L7;
        return;
    L7:
        if (r0.isAssignableFrom(r1) == false) goto L10;
        return;
    L10:
        throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
    }

    public static void zzD(int r1, List r2, zzey r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zzc(r1, r2, r4);
        return;
    }

    public static void zzE(int r1, List r2, zzey r3) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zze(r1, r2);
        return;
    }

    public static void zzF(int r1, List r2, zzey r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zzg(r1, r2, r4);
        return;
    }

    public static void zzG(int r1, List r2, zzey r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zzj(r1, r2, r4);
        return;
    }

    public static void zzH(int r1, List r2, zzey r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zzl(r1, r2, r4);
        return;
    }

    public static void zzI(int r1, List r2, zzey r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zzn(r1, r2, r4);
        return;
    }

    public static void zzJ(int r1, List r2, zzey r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zzp(r1, r2, r4);
        return;
    }

    public static void zzK(int r3, List r4, zzey r5, zzdp r6) throws IOException {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r4.isEmpty() == true) goto L11;
        int r0 = 0;
    L7:
        if (r0 >= r4.size()) goto L12;
        zzbj r2 = (zzbj) r5;
        r2.zzq(r3, r4.get(r0), r6);
        r0 = r0 + 1;
        goto L7
    L12:
        return;
    }

    public static void zzL(int r1, List r2, zzey r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zzs(r1, r2, r4);
        return;
    }

    public static void zzM(int r1, List r2, zzey r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zzu(r1, r2, r4);
        return;
    }

    public static void zzN(int r3, List r4, zzey r5, zzdp r6) throws IOException {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r4.isEmpty() == true) goto L11;
        int r0 = 0;
    L7:
        if (r0 >= r4.size()) goto L12;
        zzbj r2 = (zzbj) r5;
        r2.zzv(r3, r4.get(r0), r6);
        r0 = r0 + 1;
        goto L7
    L12:
        return;
    }

    public static void zzO(int r1, List r2, zzey r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zzx(r1, r2, r4);
        return;
    }

    public static void zzP(int r1, List r2, zzey r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zzz(r1, r2, r4);
        return;
    }

    public static void zzQ(int r1, List r2, zzey r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zzB(r1, r2, r4);
        return;
    }

    public static void zzR(int r1, List r2, zzey r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zzD(r1, r2, r4);
        return;
    }

    public static void zzS(int r1, List r2, zzey r3) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zzG(r1, r2);
        return;
    }

    public static void zzT(int r1, List r2, zzey r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zzI(r1, r2, r4);
        return;
    }

    public static void zzU(int r1, List r2, zzey r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zzK(r1, r2, r4);
        return;
    }

    static boolean zzV(Object r2, Object r3) {
        if (r2 == r3) goto L9;
        if (r2 != null) goto L6;
        return false;
    L6:
        if (r2.equals(r3) == true) goto L9;
        return false;
    L9:
        return true;
    }

    static int zza(int r0, List r1, boolean r2) {
        int r3 = r1.size();
        if (r3 != 0) goto L7;
        return 0;
    L7:
        return r3 * (zzbi.zzx(r0 << 3) + 1);
    }

    static int zzb(int r3, List r4) {
        int r0 = r4.size();
        int r1 = 0;
        if (r0 != 0) goto L5;
        return 0;
    L5:
        int r2 = r0 * zzbi.zzx(r3 << 3);
    L7:
        if (r1 >= r4.size()) goto L9;
        int r5 = ((zzba) r4.get(r1)).zzd();
        r2 = r2 + (zzbi.zzx(r5) + r5);
        r1 = r1 + 1;
        goto L7
    L9:
        return r2;
    }

    static int zzc(int r0, List r1, boolean r2) {
        int r3 = r1.size();
        if (r3 != 0) goto L7;
        return 0;
    L7:
        return zzd(r1) + (r3 * zzbi.zzx(r0 << 3));
    }

    static int zzd(List r4) {
        int r0 = r4.size();
        int r1 = 0;
        if (r0 != 0) goto L6;
        return 0;
    L6:
        if ((r4 instanceof zzcc) == false) goto L10;
        zzcc r5 = (zzcc) r4;
        int r2 = 0;
    L8:
        if (r1 >= r0) goto L13;
        r2 = r2 + zzbi.zzu(r5.zze(r1));
        r1 = r1 + 1;
    L13:
        return r2;
    L10:
        r2 = 0;
    L11:
        if (r1 >= r0) goto L13;
        r2 = r2 + zzbi.zzu(((Integer) r4.get(r1)).intValue());
        r1 = r1 + 1;
        goto L11
    }

    static int zze(int r0, List r1, boolean r2) {
        int r3 = r1.size();
        if (r3 != 0) goto L7;
        return 0;
    L7:
        return r3 * (zzbi.zzx(r0 << 3) + 4);
    }

    static int zzf(List r0) {
        return r0.size() * 4;
    }

    static int zzg(int r0, List r1, boolean r2) {
        int r3 = r1.size();
        if (r3 != 0) goto L7;
        return 0;
    L7:
        return r3 * (zzbi.zzx(r0 << 3) + 8);
    }

    static int zzh(List r0) {
        return r0.size() * 8;
    }

    static int zzi(int r4, List r5, zzdp r6) {
        int r0 = r5.size();
        int r1 = 0;
        if (r0 == 0) goto L8;
        int r2 = 0;
    L5:
        if (r1 >= r0) goto L7;
        r2 = r2 + zzbi.zzt(r4, (zzdf) r5.get(r1), r6);
        r1 = r1 + 1;
        goto L5
    L7:
        return r2;
    L8:
        return 0;
    }

    static int zzj(int r0, List r1, boolean r2) {
        int r3 = r1.size();
        if (r3 != 0) goto L7;
        return 0;
    L7:
        return zzk(r1) + (r3 * zzbi.zzx(r0 << 3));
    }

    static int zzk(List r4) {
        int r0 = r4.size();
        int r1 = 0;
        if (r0 != 0) goto L6;
        return 0;
    L6:
        if ((r4 instanceof zzcc) == false) goto L10;
        zzcc r5 = (zzcc) r4;
        int r2 = 0;
    L8:
        if (r1 >= r0) goto L13;
        r2 = r2 + zzbi.zzu(r5.zze(r1));
        r1 = r1 + 1;
    L13:
        return r2;
    L10:
        r2 = 0;
    L11:
        if (r1 >= r0) goto L13;
        r2 = r2 + zzbi.zzu(((Integer) r4.get(r1)).intValue());
        r1 = r1 + 1;
        goto L11
    }

    static int zzl(int r0, List r1, boolean r2) {
        if (r1.size() != 0) goto L7;
        return 0;
    L7:
        return zzm(r1) + (r1.size() * zzbi.zzx(r0 << 3));
    }

    static int zzm(List r5) {
        int r0 = r5.size();
        int r1 = 0;
        if (r0 != 0) goto L6;
        return 0;
    L6:
        if ((r5 instanceof zzcu) == false) goto L10;
        zzcu r6 = (zzcu) r5;
        int r2 = 0;
    L8:
        if (r1 >= r0) goto L13;
        r2 = r2 + zzbi.zzy(r6.zze(r1));
        r1 = r1 + 1;
    L13:
        return r2;
    L10:
        r2 = 0;
    L11:
        if (r1 >= r0) goto L13;
        r2 = r2 + zzbi.zzy(((Long) r5.get(r1)).longValue());
        r1 = r1 + 1;
        goto L11
    }

    static int zzn(int r1, Object r2, zzdp r3) {
        if ((r2 instanceof zzcl) == false) goto L6;
        int r4 = zzbi.zzb;
        int r5 = ((zzcl) r2).zza();
        int r6 = zzbi.zzx(r5) + r5;
        return zzbi.zzx(r1 << 3) + r6;
    L6:
        int r7 = zzbi.zzv((zzdf) r2, r3);
        return zzbi.zzx(r1 << 3) + r7;
    }

    static int zzo(int r4, List r5, zzdp r6) {
        int r0 = r5.size();
        int r1 = 0;
        if (r0 != 0) goto L5;
        return 0;
    L5:
        int r7 = zzbi.zzx(r4 << 3) * r0;
    L6:
        if (r1 >= r0) goto L12;
        Object r2 = r5.get(r1);
        if ((r2 instanceof zzcl) == false) goto L10;
        int r3 = ((zzcl) r2).zza();
        r7 = r7 + (zzbi.zzx(r3) + r3);
    L11:
        r1 = r1 + 1;
        goto L6
    L10:
        r7 = r7 + zzbi.zzv((zzdf) r2, r6);
        goto L11
    L12:
        return r7;
    }

    static int zzp(int r0, List r1, boolean r2) {
        int r3 = r1.size();
        if (r3 != 0) goto L7;
        return 0;
    L7:
        return zzq(r1) + (r3 * zzbi.zzx(r0 << 3));
    }

    static int zzq(List r5) {
        int r0 = r5.size();
        int r1 = 0;
        if (r0 != 0) goto L6;
        return 0;
    L6:
        if ((r5 instanceof zzcc) == false) goto L10;
        zzcc r6 = (zzcc) r5;
        int r2 = 0;
    L8:
        if (r1 >= r0) goto L13;
        int r3 = r6.zze(r1);
        int r4 = r3 + r3;
        r2 = r2 + zzbi.zzx((r3 >> 31) ^ r4);
        r1 = r1 + 1;
    L13:
        return r2;
    L10:
        r2 = 0;
    L11:
        if (r1 >= r0) goto L13;
        int r7 = ((Integer) r5.get(r1)).intValue();
        int r8 = r7 + r7;
        r2 = r2 + zzbi.zzx((r7 >> 31) ^ r8);
        r1 = r1 + 1;
        goto L11
    }

    static int zzr(int r0, List r1, boolean r2) {
        int r3 = r1.size();
        if (r3 != 0) goto L7;
        return 0;
    L7:
        return zzs(r1) + (r3 * zzbi.zzx(r0 << 3));
    }

    static int zzs(List r8) {
        int r0 = r8.size();
        int r1 = 0;
        if (r0 != 0) goto L6;
        return 0;
    L6:
        if ((r8 instanceof zzcu) == false) goto L10;
        zzcu r9 = (zzcu) r8;
        int r2 = 0;
    L8:
        if (r1 >= r0) goto L13;
        long r4 = r9.zze(r1);
        long r6 = r4 + r4;
        r2 = r2 + zzbi.zzy((r4 >> 63) ^ r6);
        r1 = r1 + 1;
    L13:
        return r2;
    L10:
        r2 = 0;
    L11:
        if (r1 >= r0) goto L13;
        long r5 = ((Long) r8.get(r1)).longValue();
        long r7 = r5 + r5;
        r2 = r2 + zzbi.zzy((r5 >> 63) ^ r7);
        r1 = r1 + 1;
        goto L11
    }

    static int zzt(int r4, List r5) {
        int r0 = r5.size();
        int r1 = 0;
        if (r0 != 0) goto L5;
        return 0;
    L5:
        boolean r2 = r5 instanceof zzcn;
        int r6 = zzbi.zzx(r4 << 3) * r0;
        if (r2 == false) goto L14;
        zzcn r7 = (zzcn) r5;
    L8:
        if (r1 >= r0) goto L20;
        Object r3 = r7.zzf(r1);
        if ((r3 instanceof zzba) == false) goto L12;
        int r8 = ((zzba) r3).zzd();
        r6 = r6 + (zzbi.zzx(r8) + r8);
    L13:
        r1 = r1 + 1;
        goto L8
    L12:
        r6 = r6 + zzbi.zzw((String) r3);
    L20:
        return r6;
    L14:
        if (r1 >= r0) goto L20;
        Object r9 = r5.get(r1);
        if ((r9 instanceof zzba) == false) goto L18;
        int r10 = ((zzba) r9).zzd();
        r6 = r6 + (zzbi.zzx(r10) + r10);
    L19:
        r1 = r1 + 1;
        goto L14
    L18:
        r6 = r6 + zzbi.zzw((String) r9);
        goto L19
    }

    static int zzu(int r0, List r1, boolean r2) {
        int r3 = r1.size();
        if (r3 != 0) goto L7;
        return 0;
    L7:
        return zzv(r1) + (r3 * zzbi.zzx(r0 << 3));
    }

    static int zzv(List r4) {
        int r0 = r4.size();
        int r1 = 0;
        if (r0 != 0) goto L6;
        return 0;
    L6:
        if ((r4 instanceof zzcc) == false) goto L10;
        zzcc r5 = (zzcc) r4;
        int r2 = 0;
    L8:
        if (r1 >= r0) goto L13;
        r2 = r2 + zzbi.zzx(r5.zze(r1));
        r1 = r1 + 1;
    L13:
        return r2;
    L10:
        r2 = 0;
    L11:
        if (r1 >= r0) goto L13;
        r2 = r2 + zzbi.zzx(((Integer) r4.get(r1)).intValue());
        r1 = r1 + 1;
        goto L11
    }

    static int zzw(int r0, List r1, boolean r2) {
        int r3 = r1.size();
        if (r3 != 0) goto L7;
        return 0;
    L7:
        return zzx(r1) + (r3 * zzbi.zzx(r0 << 3));
    }

    static int zzx(List r5) {
        int r0 = r5.size();
        int r1 = 0;
        if (r0 != 0) goto L6;
        return 0;
    L6:
        if ((r5 instanceof zzcu) == false) goto L10;
        zzcu r6 = (zzcu) r5;
        int r2 = 0;
    L8:
        if (r1 >= r0) goto L13;
        r2 = r2 + zzbi.zzy(r6.zze(r1));
        r1 = r1 + 1;
    L13:
        return r2;
    L10:
        r2 = 0;
    L11:
        if (r1 >= r0) goto L13;
        r2 = r2 + zzbi.zzy(((Long) r5.get(r1)).longValue());
        r1 = r1 + 1;
        goto L11
    }

    public static zzeg zzy() {
        return zzc;
    }

    public static zzeg zzz() {
        return zzd;
    }
}
