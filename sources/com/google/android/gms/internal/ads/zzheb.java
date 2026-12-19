package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
final class zzheb {
    public static final /* synthetic */ int zza = 0;
    private static final Class zzb = null;
    private static final zzheq zzc = null;
    private static final zzheq zzd = null;

    static {
        zzheq r0 = null;
        Class<?> r1 = Class.forName("com.google.protobuf.GeneratedMessage");     // Catch: Throwable -> L5
    L6:
        zzb = r1;
        Class<?> r2 = Class.forName("com.google.protobuf.UnknownFieldSetSchema");     // Catch: Throwable -> L9
    L10:
        if (r2 != null) goto L20;
    L15:
        zzc = r0;
        zzd = new zzhes();
        return;
    L20:
        r0 = (zzheq) r2.getConstructor(new Class[0]).newInstance(new Object[0]);     // Catch: Throwable -> L17
    L9:
        r2 = null;
    L5:
        r1 = null;
        goto L6
    }

    public static void zzA(int r3, List r4, zzhfi r5, zzhdz r6) throws IOException {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r4.isEmpty() == true) goto L11;
        int r0 = 0;
    L7:
        if (r0 >= r4.size()) goto L12;
        zzhau r2 = (zzhau) r5;
        r2.zzq(r3, r4.get(r0), r6);
        r0 = r0 + 1;
        goto L7
    L12:
        return;
    }

    public static void zzB(int r1, List r2, zzhfi r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zzs(r1, r2, r4);
        return;
    }

    public static void zzC(int r1, List r2, zzhfi r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zzu(r1, r2, r4);
        return;
    }

    public static void zzD(int r3, List r4, zzhfi r5, zzhdz r6) throws IOException {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r4.isEmpty() == true) goto L11;
        int r0 = 0;
    L7:
        if (r0 >= r4.size()) goto L12;
        zzhau r2 = (zzhau) r5;
        r2.zzv(r3, r4.get(r0), r6);
        r0 = r0 + 1;
        goto L7
    L12:
        return;
    }

    public static void zzE(int r1, List r2, zzhfi r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zzy(r1, r2, r4);
        return;
    }

    public static void zzF(int r1, List r2, zzhfi r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zzA(r1, r2, r4);
        return;
    }

    public static void zzG(int r1, List r2, zzhfi r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zzC(r1, r2, r4);
        return;
    }

    public static void zzH(int r1, List r2, zzhfi r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zzE(r1, r2, r4);
        return;
    }

    public static void zzI(int r1, List r2, zzhfi r3) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zzH(r1, r2);
        return;
    }

    public static void zzJ(int r1, List r2, zzhfi r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zzJ(r1, r2, r4);
        return;
    }

    public static void zzK(int r1, List r2, zzhfi r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zzL(r1, r2, r4);
        return;
    }

    static boolean zzL(Object r2, Object r3) {
        if (r2 == r3) goto L9;
        if (r2 != null) goto L6;
        return false;
    L6:
        if (r2.equals(r3) == true) goto L9;
        return false;
    L9:
        return true;
    }

    static int zza(List r5) {
        int r0 = r5.size();
        int r1 = 0;
        if (r0 != 0) goto L6;
        return 0;
    L6:
        if ((r5 instanceof zzhbp) == false) goto L10;
        zzhbp r6 = (zzhbp) r5;
        int r2 = 0;
    L8:
        if (r1 >= r0) goto L13;
        r2 = r2 + zzhat.zzE(r6.zzd(r1));
        r1 = r1 + 1;
    L13:
        return r2;
    L10:
        r2 = 0;
    L11:
        if (r1 >= r0) goto L13;
        r2 = r2 + zzhat.zzE(((Integer) r5.get(r1)).intValue());
        r1 = r1 + 1;
        goto L11
    }

    static int zzb(int r0, List r1, boolean r2) {
        int r3 = r1.size();
        if (r3 != 0) goto L7;
        return 0;
    L7:
        return r3 * (zzhat.zzD(r0 << 3) + 4);
    }

    static int zzc(List r0) {
        return r0.size() * 4;
    }

    static int zzd(int r0, List r1, boolean r2) {
        int r3 = r1.size();
        if (r3 != 0) goto L7;
        return 0;
    L7:
        return r3 * (zzhat.zzD(r0 << 3) + 8);
    }

    static int zze(List r0) {
        return r0.size() * 8;
    }

    static int zzf(List r5) {
        int r0 = r5.size();
        int r1 = 0;
        if (r0 != 0) goto L6;
        return 0;
    L6:
        if ((r5 instanceof zzhbp) == false) goto L10;
        zzhbp r6 = (zzhbp) r5;
        int r2 = 0;
    L8:
        if (r1 >= r0) goto L13;
        r2 = r2 + zzhat.zzE(r6.zzd(r1));
        r1 = r1 + 1;
    L13:
        return r2;
    L10:
        r2 = 0;
    L11:
        if (r1 >= r0) goto L13;
        r2 = r2 + zzhat.zzE(((Integer) r5.get(r1)).intValue());
        r1 = r1 + 1;
        goto L11
    }

    static int zzg(List r5) {
        int r0 = r5.size();
        int r1 = 0;
        if (r0 != 0) goto L6;
        return 0;
    L6:
        if ((r5 instanceof zzhct) == false) goto L10;
        zzhct r6 = (zzhct) r5;
        int r2 = 0;
    L8:
        if (r1 >= r0) goto L13;
        r2 = r2 + zzhat.zzE(r6.zza(r1));
        r1 = r1 + 1;
    L13:
        return r2;
    L10:
        r2 = 0;
    L11:
        if (r1 >= r0) goto L13;
        r2 = r2 + zzhat.zzE(((Long) r5.get(r1)).longValue());
        r1 = r1 + 1;
        goto L11
    }

    static int zzh(int r1, Object r2, zzhdz r3) {
        int r4 = r1 << 3;
        if ((r2 instanceof zzhck) == false) goto L7;
        int r5 = zzhat.zzD(r4);
        int r6 = ((zzhck) r2).zza();
        return r5 + (zzhat.zzD(r6) + r6);
    L7:
        return zzhat.zzD(r4) + zzhat.zzA((zzhde) r2, r3);
    }

    static int zzi(List r5) {
        int r0 = r5.size();
        int r1 = 0;
        if (r0 != 0) goto L6;
        return 0;
    L6:
        if ((r5 instanceof zzhbp) == false) goto L10;
        zzhbp r6 = (zzhbp) r5;
        int r2 = 0;
    L8:
        if (r1 >= r0) goto L13;
        int r3 = r6.zzd(r1);
        int r4 = r3 + r3;
        r2 = r2 + zzhat.zzD((r3 >> 31) ^ r4);
        r1 = r1 + 1;
    L13:
        return r2;
    L10:
        r2 = 0;
    L11:
        if (r1 >= r0) goto L13;
        int r7 = ((Integer) r5.get(r1)).intValue();
        int r8 = r7 + r7;
        r2 = r2 + zzhat.zzD((r7 >> 31) ^ r8);
        r1 = r1 + 1;
        goto L11
    }

    static int zzj(List r8) {
        int r0 = r8.size();
        int r1 = 0;
        if (r0 != 0) goto L6;
        return 0;
    L6:
        if ((r8 instanceof zzhct) == false) goto L10;
        zzhct r9 = (zzhct) r8;
        int r2 = 0;
    L8:
        if (r1 >= r0) goto L13;
        long r4 = r9.zza(r1);
        long r6 = r4 + r4;
        r2 = r2 + zzhat.zzE((r4 >> 63) ^ r6);
        r1 = r1 + 1;
    L13:
        return r2;
    L10:
        r2 = 0;
    L11:
        if (r1 >= r0) goto L13;
        long r5 = ((Long) r8.get(r1)).longValue();
        long r7 = r5 + r5;
        r2 = r2 + zzhat.zzE((r5 >> 63) ^ r7);
        r1 = r1 + 1;
        goto L11
    }

    static int zzk(List r4) {
        int r0 = r4.size();
        int r1 = 0;
        if (r0 != 0) goto L6;
        return 0;
    L6:
        if ((r4 instanceof zzhbp) == false) goto L10;
        zzhbp r5 = (zzhbp) r4;
        int r2 = 0;
    L8:
        if (r1 >= r0) goto L13;
        r2 = r2 + zzhat.zzD(r5.zzd(r1));
        r1 = r1 + 1;
    L13:
        return r2;
    L10:
        r2 = 0;
    L11:
        if (r1 >= r0) goto L13;
        r2 = r2 + zzhat.zzD(((Integer) r4.get(r1)).intValue());
        r1 = r1 + 1;
        goto L11
    }

    static int zzl(List r5) {
        int r0 = r5.size();
        int r1 = 0;
        if (r0 != 0) goto L6;
        return 0;
    L6:
        if ((r5 instanceof zzhct) == false) goto L10;
        zzhct r6 = (zzhct) r5;
        int r2 = 0;
    L8:
        if (r1 >= r0) goto L13;
        r2 = r2 + zzhat.zzE(r6.zza(r1));
        r1 = r1 + 1;
    L13:
        return r2;
    L10:
        r2 = 0;
    L11:
        if (r1 >= r0) goto L13;
        r2 = r2 + zzhat.zzE(((Long) r5.get(r1)).longValue());
        r1 = r1 + 1;
        goto L11
    }

    public static zzheq zzm() {
        return zzc;
    }

    public static zzheq zzn() {
        return zzd;
    }

    static Object zzo(Object r5, int r6, List r7, zzhbu r8, Object r9, zzheq r10) {
        if (r8 != null) goto L5;
        return r9;
    L5:
        if ((r7 instanceof RandomAccess) == false) goto L18;
        int r0 = r7.size();
        int r1 = 0;
        int r2 = 0;
    L7:
        if (r1 >= r0) goto L15;
        int r3 = ((Integer) r7.get(r1)).intValue();
        if (r8.zza(r3) == false) goto L13;
        if (r1 == r2) goto L12;
        r7.set(r2, Integer.valueOf(r3));
    L12:
        r2 = r2 + 1;
    L14:
        r1 = r1 + 1;
        goto L7
    L13:
        r9 = zzp(r5, r6, r3, r9, r10);
        goto L14
    L15:
        if (r2 == r0) goto L24;
        r7.subList(r2, r0).clear();
        return r9;
    L24:
        return r9;
    L18:
        Iterator r11 = r7.iterator();
    L20:
        if (r11.hasNext() == false) goto L24;
        int r4 = ((Integer) r11.next()).intValue();
        if (r8.zza(r4) == true) goto L20;
        r9 = zzp(r5, r6, r4, r9, r10);
        r11.remove();
        goto L20
    }

    static Object zzp(Object r2, int r3, int r4, Object r5, zzheq r6) {
        if (r5 != null) goto L4;
        r5 = r6.zzc(r2);
    L4:
        r6.zzl(r5, r3, r4);
        return r5;
    }

    static void zzq(zzhaz r1, Object r2, Object r3) {
        zzhbd r4 = r1.zzb(r3);
        if (r4.zza.isEmpty() == true) goto L6;
        r1.zzc(r2).zzj(r4);
        return;
    }

    static void zzr(zzheq r1, Object r2, Object r3) {
        r1.zzo(r2, r1.zze(r1.zzd(r2), r1.zzd(r3)));
    }

    public static void zzs(Class r1) {
        if (zzhbo.class.isAssignableFrom(r1) == true) goto L11;
        Class r0 = zzb;
        if (r0 != null) goto L7;
        return;
    L7:
        if (r0.isAssignableFrom(r1) == false) goto L10;
        return;
    L10:
        throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
    }

    public static void zzt(int r1, List r2, zzhfi r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zzc(r1, r2, r4);
        return;
    }

    public static void zzu(int r1, List r2, zzhfi r3) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zze(r1, r2);
        return;
    }

    public static void zzv(int r1, List r2, zzhfi r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zzg(r1, r2, r4);
        return;
    }

    public static void zzw(int r1, List r2, zzhfi r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zzj(r1, r2, r4);
        return;
    }

    public static void zzx(int r1, List r2, zzhfi r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zzl(r1, r2, r4);
        return;
    }

    public static void zzy(int r1, List r2, zzhfi r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zzn(r1, r2, r4);
        return;
    }

    public static void zzz(int r1, List r2, zzhfi r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zzp(r1, r2, r4);
        return;
    }
}
