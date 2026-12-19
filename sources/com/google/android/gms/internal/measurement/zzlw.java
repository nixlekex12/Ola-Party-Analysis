package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
final class zzlw {
    private static final Class zza = null;
    private static final zzml zzb = null;
    private static final zzml zzc = null;
    private static final zzml zzd = null;

    static {
        Class<?> r0 = Class.forName("com.google.protobuf.GeneratedMessage");     // Catch: Throwable -> L4
    L5:
        zza = r0;
        zzb = zzab(false);
        zzc = zzab(true);
        zzd = new zzmn();
        return;
    L4:
        r0 = null;
        goto L5
    }

    public static zzml zzA() {
        return zzc;
    }

    public static zzml zzB() {
        return zzd;
    }

    static Object zzC(int r5, List r6, zzkg r7, Object r8, zzml r9) {
        if (r7 != null) goto L5;
        return r8;
    L5:
        if ((r6 instanceof RandomAccess) == false) goto L19;
        int r0 = r6.size();
        int r1 = 0;
        int r2 = 0;
    L7:
        if (r1 >= r0) goto L15;
        int r3 = ((Integer) r6.get(r1)).intValue();
        if (r7.zza(r3) == false) goto L13;
        if (r1 == r2) goto L12;
        r6.set(r2, Integer.valueOf(r3));
    L12:
        r2 = r2 + 1;
    L14:
        r1 = r1 + 1;
        goto L7
    L13:
        r8 = zzD(r5, r3, r8, r9);
        goto L14
    L15:
        if (r2 == r0) goto L25;
        r6.subList(r2, r0).clear();
        return r8;
    L25:
        return r8;
    L19:
        Iterator r10 = r6.iterator();
    L21:
        if (r10.hasNext() == false) goto L25;
        int r4 = ((Integer) r10.next()).intValue();
        if (r7.zza(r4) == true) goto L21;
        r8 = zzD(r5, r4, r8, r9);
        r10.remove();
        goto L21
    }

    static Object zzD(int r2, int r3, Object r4, zzml r5) {
        if (r4 != null) goto L4;
        r4 = r5.zze();
    L4:
        r5.zzf(r4, r2, r3);
        return r4;
    }

    static void zzE(zzjp r0, Object r1, Object r2) {
        r0.zza(r2);
        throw null;
    }

    static void zzF(zzml r1, Object r2, Object r3) {
        r1.zzh(r2, r1.zzd(r1.zzc(r2), r1.zzc(r3)));
    }

    public static void zzG(Class r1) {
        if (zzkc.class.isAssignableFrom(r1) == true) goto L11;
        Class r0 = zza;
        if (r0 != null) goto L7;
        return;
    L7:
        if (r0.isAssignableFrom(r1) == false) goto L10;
        return;
    L10:
        throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
    }

    public static void zzH(int r1, List r2, zznd r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zzc(r1, r2, r4);
        return;
    }

    public static void zzI(int r1, List r2, zznd r3) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zze(r1, r2);
        return;
    }

    public static void zzJ(int r1, List r2, zznd r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zzg(r1, r2, r4);
        return;
    }

    public static void zzK(int r1, List r2, zznd r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zzj(r1, r2, r4);
        return;
    }

    public static void zzL(int r1, List r2, zznd r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zzl(r1, r2, r4);
        return;
    }

    public static void zzM(int r1, List r2, zznd r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zzn(r1, r2, r4);
        return;
    }

    public static void zzN(int r1, List r2, zznd r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zzp(r1, r2, r4);
        return;
    }

    public static void zzO(int r3, List r4, zznd r5, zzlu r6) throws IOException {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r4.isEmpty() == true) goto L11;
        int r0 = 0;
    L7:
        if (r0 >= r4.size()) goto L12;
        zzjk r2 = (zzjk) r5;
        r2.zzq(r3, r4.get(r0), r6);
        r0 = r0 + 1;
        goto L7
    L12:
        return;
    }

    public static void zzP(int r1, List r2, zznd r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zzs(r1, r2, r4);
        return;
    }

    public static void zzQ(int r1, List r2, zznd r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zzu(r1, r2, r4);
        return;
    }

    public static void zzR(int r3, List r4, zznd r5, zzlu r6) throws IOException {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r4.isEmpty() == true) goto L11;
        int r0 = 0;
    L7:
        if (r0 >= r4.size()) goto L12;
        zzjk r2 = (zzjk) r5;
        r2.zzv(r3, r4.get(r0), r6);
        r0 = r0 + 1;
        goto L7
    L12:
        return;
    }

    public static void zzS(int r1, List r2, zznd r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zzx(r1, r2, r4);
        return;
    }

    public static void zzT(int r1, List r2, zznd r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zzz(r1, r2, r4);
        return;
    }

    public static void zzU(int r1, List r2, zznd r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zzB(r1, r2, r4);
        return;
    }

    public static void zzV(int r1, List r2, zznd r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zzD(r1, r2, r4);
        return;
    }

    public static void zzW(int r1, List r2, zznd r3) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zzG(r1, r2);
        return;
    }

    public static void zzX(int r1, List r2, zznd r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zzI(r1, r2, r4);
        return;
    }

    public static void zzY(int r1, List r2, zznd r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zzK(r1, r2, r4);
        return;
    }

    static boolean zzZ(Object r2, Object r3) {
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
        return r3 * (zzjj.zzA(r0 << 3) + 1);
    }

    static void zzaa(zzle r0, Object r1, Object r2, long r3) {
        zzmv.zzs(r1, r3, zzle.zzb(zzmv.zzf(r1, r3), zzmv.zzf(r2, r3)));
    }

    private static zzml zzab(boolean r6) {
        Class<?> r1 = Class.forName("com.google.protobuf.UnknownFieldSetSchema");     // Catch: Throwable -> L5
    L6:
        if (r1 != null) goto L12;
        return null;
    L12:
        return (zzml) r1.getConstructor(new Class[]{Boolean.TYPE}).newInstance(new Object[]{Boolean.valueOf(r6)});
    L11:
        return null;
    L5:
        r1 = null;
        goto L6
    }

    static int zzb(List r0) {
        return r0.size();
    }

    static int zzc(int r2, List r3) {
        int r0 = r3.size();
        int r1 = 0;
        if (r0 != 0) goto L5;
        return 0;
    L5:
        int r4 = r0 * zzjj.zzz(r2);
    L7:
        if (r1 >= r3.size()) goto L9;
        r4 = r4 + zzjj.zzt((zzjb) r3.get(r1));
        r1 = r1 + 1;
        goto L7
    L9:
        return r4;
    }

    static int zzd(int r0, List r1, boolean r2) {
        int r3 = r1.size();
        if (r3 != 0) goto L7;
        return 0;
    L7:
        return zze(r1) + (r3 * zzjj.zzz(r0));
    }

    static int zze(List r4) {
        int r0 = r4.size();
        int r1 = 0;
        if (r0 != 0) goto L6;
        return 0;
    L6:
        if ((r4 instanceof zzkd) == false) goto L10;
        zzkd r5 = (zzkd) r4;
        int r2 = 0;
    L8:
        if (r1 >= r0) goto L13;
        r2 = r2 + zzjj.zzv(r5.zze(r1));
        r1 = r1 + 1;
    L13:
        return r2;
    L10:
        r2 = 0;
    L11:
        if (r1 >= r0) goto L13;
        r2 = r2 + zzjj.zzv(((Integer) r4.get(r1)).intValue());
        r1 = r1 + 1;
        goto L11
    }

    static int zzf(int r0, List r1, boolean r2) {
        int r3 = r1.size();
        if (r3 != 0) goto L7;
        return 0;
    L7:
        return r3 * (zzjj.zzA(r0 << 3) + 4);
    }

    static int zzg(List r0) {
        return r0.size() * 4;
    }

    static int zzh(int r0, List r1, boolean r2) {
        int r3 = r1.size();
        if (r3 != 0) goto L7;
        return 0;
    L7:
        return r3 * (zzjj.zzA(r0 << 3) + 8);
    }

    static int zzi(List r0) {
        return r0.size() * 8;
    }

    static int zzj(int r4, List r5, zzlu r6) {
        int r0 = r5.size();
        int r1 = 0;
        if (r0 == 0) goto L8;
        int r2 = 0;
    L5:
        if (r1 >= r0) goto L7;
        r2 = r2 + zzjj.zzu(r4, (zzlj) r5.get(r1), r6);
        r1 = r1 + 1;
        goto L5
    L7:
        return r2;
    L8:
        return 0;
    }

    static int zzk(int r0, List r1, boolean r2) {
        int r3 = r1.size();
        if (r3 != 0) goto L7;
        return 0;
    L7:
        return zzl(r1) + (r3 * zzjj.zzz(r0));
    }

    static int zzl(List r4) {
        int r0 = r4.size();
        int r1 = 0;
        if (r0 != 0) goto L6;
        return 0;
    L6:
        if ((r4 instanceof zzkd) == false) goto L10;
        zzkd r5 = (zzkd) r4;
        int r2 = 0;
    L8:
        if (r1 >= r0) goto L13;
        r2 = r2 + zzjj.zzv(r5.zze(r1));
        r1 = r1 + 1;
    L13:
        return r2;
    L10:
        r2 = 0;
    L11:
        if (r1 >= r0) goto L13;
        r2 = r2 + zzjj.zzv(((Integer) r4.get(r1)).intValue());
        r1 = r1 + 1;
        goto L11
    }

    static int zzm(int r0, List r1, boolean r2) {
        if (r1.size() != 0) goto L7;
        return 0;
    L7:
        return zzn(r1) + (r1.size() * zzjj.zzz(r0));
    }

    static int zzn(List r5) {
        int r0 = r5.size();
        int r1 = 0;
        if (r0 != 0) goto L6;
        return 0;
    L6:
        if ((r5 instanceof zzky) == false) goto L10;
        zzky r6 = (zzky) r5;
        int r2 = 0;
    L8:
        if (r1 >= r0) goto L13;
        r2 = r2 + zzjj.zzB(r6.zza(r1));
        r1 = r1 + 1;
    L13:
        return r2;
    L10:
        r2 = 0;
    L11:
        if (r1 >= r0) goto L13;
        r2 = r2 + zzjj.zzB(((Long) r5.get(r1)).longValue());
        r1 = r1 + 1;
        goto L11
    }

    static int zzo(int r1, Object r2, zzlu r3) {
        if ((r2 instanceof zzkp) == false) goto L7;
        int r4 = zzjj.zzA(r1 << 3);
        int r5 = ((zzkp) r2).zza();
        return r4 + (zzjj.zzA(r5) + r5);
    L7:
        return zzjj.zzA(r1 << 3) + zzjj.zzx((zzlj) r2, r3);
    }

    static int zzp(int r4, List r5, zzlu r6) {
        int r0 = r5.size();
        int r1 = 0;
        if (r0 != 0) goto L5;
        return 0;
    L5:
        int r7 = zzjj.zzz(r4) * r0;
    L6:
        if (r1 >= r0) goto L12;
        Object r2 = r5.get(r1);
        if ((r2 instanceof zzkp) == false) goto L10;
        int r3 = zzjj.zzw((zzkp) r2);
    L11:
        r7 = r7 + r3;
        r1 = r1 + 1;
        goto L6
    L10:
        r3 = zzjj.zzx((zzlj) r2, r6);
        goto L11
    L12:
        return r7;
    }

    static int zzq(int r0, List r1, boolean r2) {
        int r3 = r1.size();
        if (r3 != 0) goto L7;
        return 0;
    L7:
        return zzr(r1) + (r3 * zzjj.zzz(r0));
    }

    static int zzr(List r5) {
        int r0 = r5.size();
        int r1 = 0;
        if (r0 != 0) goto L6;
        return 0;
    L6:
        if ((r5 instanceof zzkd) == false) goto L10;
        zzkd r6 = (zzkd) r5;
        int r2 = 0;
    L8:
        if (r1 >= r0) goto L13;
        int r3 = r6.zze(r1);
        int r4 = r3 + r3;
        r2 = r2 + zzjj.zzA((r3 >> 31) ^ r4);
        r1 = r1 + 1;
    L13:
        return r2;
    L10:
        r2 = 0;
    L11:
        if (r1 >= r0) goto L13;
        int r7 = ((Integer) r5.get(r1)).intValue();
        int r8 = r7 + r7;
        r2 = r2 + zzjj.zzA((r7 >> 31) ^ r8);
        r1 = r1 + 1;
        goto L11
    }

    static int zzs(int r0, List r1, boolean r2) {
        int r3 = r1.size();
        if (r3 != 0) goto L7;
        return 0;
    L7:
        return zzt(r1) + (r3 * zzjj.zzz(r0));
    }

    static int zzt(List r8) {
        int r0 = r8.size();
        int r1 = 0;
        if (r0 != 0) goto L6;
        return 0;
    L6:
        if ((r8 instanceof zzky) == false) goto L10;
        zzky r9 = (zzky) r8;
        int r2 = 0;
    L8:
        if (r1 >= r0) goto L13;
        long r4 = r9.zza(r1);
        long r6 = r4 + r4;
        r2 = r2 + zzjj.zzB((r4 >> 63) ^ r6);
        r1 = r1 + 1;
    L13:
        return r2;
    L10:
        r2 = 0;
    L11:
        if (r1 >= r0) goto L13;
        long r5 = ((Long) r8.get(r1)).longValue();
        long r7 = r5 + r5;
        r2 = r2 + zzjj.zzB((r5 >> 63) ^ r7);
        r1 = r1 + 1;
        goto L11
    }

    static int zzu(int r4, List r5) {
        int r0 = r5.size();
        int r1 = 0;
        if (r0 != 0) goto L5;
        return 0;
    L5:
        int r6 = zzjj.zzz(r4) * r0;
        if ((r5 instanceof zzkr) == false) goto L14;
        zzkr r7 = (zzkr) r5;
    L8:
        if (r1 >= r0) goto L20;
        Object r2 = r7.zzf(r1);
        if ((r2 instanceof zzjb) == false) goto L12;
        int r3 = zzjj.zzt((zzjb) r2);
    L13:
        r6 = r6 + r3;
        r1 = r1 + 1;
        goto L8
    L12:
        r3 = zzjj.zzy((String) r2);
    L20:
        return r6;
    L14:
        if (r1 >= r0) goto L20;
        Object r8 = r5.get(r1);
        if ((r8 instanceof zzjb) == false) goto L18;
        int r9 = zzjj.zzt((zzjb) r8);
    L19:
        r6 = r6 + r9;
        r1 = r1 + 1;
        goto L14
    L18:
        r9 = zzjj.zzy((String) r8);
        goto L19
    }

    static int zzv(int r0, List r1, boolean r2) {
        int r3 = r1.size();
        if (r3 != 0) goto L7;
        return 0;
    L7:
        return zzw(r1) + (r3 * zzjj.zzz(r0));
    }

    static int zzw(List r4) {
        int r0 = r4.size();
        int r1 = 0;
        if (r0 != 0) goto L6;
        return 0;
    L6:
        if ((r4 instanceof zzkd) == false) goto L10;
        zzkd r5 = (zzkd) r4;
        int r2 = 0;
    L8:
        if (r1 >= r0) goto L13;
        r2 = r2 + zzjj.zzA(r5.zze(r1));
        r1 = r1 + 1;
    L13:
        return r2;
    L10:
        r2 = 0;
    L11:
        if (r1 >= r0) goto L13;
        r2 = r2 + zzjj.zzA(((Integer) r4.get(r1)).intValue());
        r1 = r1 + 1;
        goto L11
    }

    static int zzx(int r0, List r1, boolean r2) {
        int r3 = r1.size();
        if (r3 != 0) goto L7;
        return 0;
    L7:
        return zzy(r1) + (r3 * zzjj.zzz(r0));
    }

    static int zzy(List r5) {
        int r0 = r5.size();
        int r1 = 0;
        if (r0 != 0) goto L6;
        return 0;
    L6:
        if ((r5 instanceof zzky) == false) goto L10;
        zzky r6 = (zzky) r5;
        int r2 = 0;
    L8:
        if (r1 >= r0) goto L13;
        r2 = r2 + zzjj.zzB(r6.zza(r1));
        r1 = r1 + 1;
    L13:
        return r2;
    L10:
        r2 = 0;
    L11:
        if (r1 >= r0) goto L13;
        r2 = r2 + zzjj.zzB(((Long) r5.get(r1)).longValue());
        r1 = r1 + 1;
        goto L11
    }

    public static zzml zzz() {
        return zzb;
    }
}
