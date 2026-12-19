package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzahu {
    public static final /* synthetic */ int zza = 0;
    private static final Class zzb = null;
    private static final zzaij zzc = null;
    private static final zzaij zzd = null;
    private static final zzaij zze = null;

    static {
        Class<?> r0 = Class.forName("com.google.protobuf.GeneratedMessage");     // Catch: Throwable -> L4
    L5:
        zzb = r0;
        zzc = zzW(false);
        zzd = zzW(true);
        zze = new zzail();
        return;
    L4:
        r0 = null;
        goto L5
    }

    public static zzaij zzA() {
        return zze;
    }

    static void zzB(zzaij r1, Object r2, Object r3) {
        r1.zzf(r2, r1.zzd(r1.zzc(r2), r1.zzc(r3)));
    }

    public static void zzC(Class r1) {
        if (zzafz.class.isAssignableFrom(r1) == true) goto L11;
        Class r0 = zzb;
        if (r0 != null) goto L7;
        return;
    L7:
        if (r0.isAssignableFrom(r1) == false) goto L10;
        return;
    L10:
        throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
    }

    public static void zzD(int r1, List r2, zzaja r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zzc(r1, r2, r4);
        return;
    }

    public static void zzE(int r1, List r2, zzaja r3) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zze(r1, r2);
        return;
    }

    public static void zzF(int r1, List r2, zzaja r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zzg(r1, r2, r4);
        return;
    }

    public static void zzG(int r1, List r2, zzaja r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zzi(r1, r2, r4);
        return;
    }

    public static void zzH(int r1, List r2, zzaja r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zzk(r1, r2, r4);
        return;
    }

    public static void zzI(int r1, List r2, zzaja r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zzm(r1, r2, r4);
        return;
    }

    public static void zzJ(int r1, List r2, zzaja r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zzo(r1, r2, r4);
        return;
    }

    public static void zzK(int r3, List r4, zzaja r5, zzahs r6) throws IOException {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r4.isEmpty() == true) goto L11;
        int r0 = 0;
    L7:
        if (r0 >= r4.size()) goto L12;
        zzafn r2 = (zzafn) r5;
        r2.zzp(r3, r4.get(r0), r6);
        r0 = r0 + 1;
        goto L7
    L12:
        return;
    }

    public static void zzL(int r1, List r2, zzaja r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zzr(r1, r2, r4);
        return;
    }

    public static void zzM(int r1, List r2, zzaja r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zzt(r1, r2, r4);
        return;
    }

    public static void zzN(int r3, List r4, zzaja r5, zzahs r6) throws IOException {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r4.isEmpty() == true) goto L11;
        int r0 = 0;
    L7:
        if (r0 >= r4.size()) goto L12;
        zzafn r2 = (zzafn) r5;
        r2.zzu(r3, r4.get(r0), r6);
        r0 = r0 + 1;
        goto L7
    L12:
        return;
    }

    public static void zzO(int r1, List r2, zzaja r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zzw(r1, r2, r4);
        return;
    }

    public static void zzP(int r1, List r2, zzaja r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zzy(r1, r2, r4);
        return;
    }

    public static void zzQ(int r1, List r2, zzaja r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zzA(r1, r2, r4);
        return;
    }

    public static void zzR(int r1, List r2, zzaja r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zzC(r1, r2, r4);
        return;
    }

    public static void zzS(int r1, List r2, zzaja r3) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zzE(r1, r2);
        return;
    }

    public static void zzT(int r1, List r2, zzaja r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zzG(r1, r2, r4);
        return;
    }

    public static void zzU(int r1, List r2, zzaja r3, boolean r4) throws IOException {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isEmpty() == true) goto L8;
        r3.zzI(r1, r2, r4);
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

    private static zzaij zzW(boolean r6) {
        Class<?> r1 = Class.forName("com.google.protobuf.UnknownFieldSetSchema");     // Catch: Throwable -> L5
    L6:
        if (r1 != null) goto L12;
        return null;
    L12:
        return (zzaij) r1.getConstructor(new Class[]{Boolean.TYPE}).newInstance(new Object[]{Boolean.valueOf(r6)});
    L11:
        return null;
    L5:
        r1 = null;
        goto L6
    }

    static int zza(int r0, List r1, boolean r2) {
        int r3 = r1.size();
        if (r3 != 0) goto L7;
        return 0;
    L7:
        return r3 * (zzafm.zzx(r0 << 3) + 1);
    }

    static int zzb(int r3, List r4) {
        int r0 = r4.size();
        int r1 = 0;
        if (r0 != 0) goto L5;
        return 0;
    L5:
        int r2 = r0 * zzafm.zzx(r3 << 3);
    L7:
        if (r1 >= r4.size()) goto L9;
        int r5 = ((zzafe) r4.get(r1)).zzd();
        r2 = r2 + (zzafm.zzx(r5) + r5);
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
        return zzd(r1) + (r3 * zzafm.zzx(r0 << 3));
    }

    static int zzd(List r4) {
        int r0 = r4.size();
        int r1 = 0;
        if (r0 != 0) goto L6;
        return 0;
    L6:
        if ((r4 instanceof zzaga) == false) goto L10;
        zzaga r5 = (zzaga) r4;
        int r2 = 0;
    L8:
        if (r1 >= r0) goto L13;
        r2 = r2 + zzafm.zzu(r5.zzd(r1));
        r1 = r1 + 1;
    L13:
        return r2;
    L10:
        r2 = 0;
    L11:
        if (r1 >= r0) goto L13;
        r2 = r2 + zzafm.zzu(((Integer) r4.get(r1)).intValue());
        r1 = r1 + 1;
        goto L11
    }

    static int zze(int r0, List r1, boolean r2) {
        int r3 = r1.size();
        if (r3 != 0) goto L7;
        return 0;
    L7:
        return r3 * (zzafm.zzx(r0 << 3) + 4);
    }

    static int zzf(List r0) {
        return r0.size() * 4;
    }

    static int zzg(int r0, List r1, boolean r2) {
        int r3 = r1.size();
        if (r3 != 0) goto L7;
        return 0;
    L7:
        return r3 * (zzafm.zzx(r0 << 3) + 8);
    }

    static int zzh(List r0) {
        return r0.size() * 8;
    }

    static int zzi(int r4, List r5, zzahs r6) {
        int r0 = r5.size();
        int r1 = 0;
        if (r0 == 0) goto L8;
        int r2 = 0;
    L5:
        if (r1 >= r0) goto L7;
        r2 = r2 + zzafm.zzt(r4, (zzahh) r5.get(r1), r6);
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
        return zzk(r1) + (r3 * zzafm.zzx(r0 << 3));
    }

    static int zzk(List r4) {
        int r0 = r4.size();
        int r1 = 0;
        if (r0 != 0) goto L6;
        return 0;
    L6:
        if ((r4 instanceof zzaga) == false) goto L10;
        zzaga r5 = (zzaga) r4;
        int r2 = 0;
    L8:
        if (r1 >= r0) goto L13;
        r2 = r2 + zzafm.zzu(r5.zzd(r1));
        r1 = r1 + 1;
    L13:
        return r2;
    L10:
        r2 = 0;
    L11:
        if (r1 >= r0) goto L13;
        r2 = r2 + zzafm.zzu(((Integer) r4.get(r1)).intValue());
        r1 = r1 + 1;
        goto L11
    }

    static int zzl(int r0, List r1, boolean r2) {
        if (r1.size() != 0) goto L7;
        return 0;
    L7:
        return zzm(r1) + (r1.size() * zzafm.zzx(r0 << 3));
    }

    static int zzm(List r5) {
        int r0 = r5.size();
        int r1 = 0;
        if (r0 != 0) goto L6;
        return 0;
    L6:
        if ((r5 instanceof zzagw) == false) goto L10;
        zzagw r6 = (zzagw) r5;
        int r2 = 0;
    L8:
        if (r1 >= r0) goto L13;
        r2 = r2 + zzafm.zzy(r6.zzd(r1));
        r1 = r1 + 1;
    L13:
        return r2;
    L10:
        r2 = 0;
    L11:
        if (r1 >= r0) goto L13;
        r2 = r2 + zzafm.zzy(((Long) r5.get(r1)).longValue());
        r1 = r1 + 1;
        goto L11
    }

    static int zzn(int r1, Object r2, zzahs r3) {
        if ((r2 instanceof zzagn) == false) goto L6;
        int r4 = zzafm.zzb;
        int r5 = ((zzagn) r2).zza();
        int r6 = zzafm.zzx(r5) + r5;
        return zzafm.zzx(r1 << 3) + r6;
    L6:
        int r7 = zzafm.zzv((zzahh) r2, r3);
        return zzafm.zzx(r1 << 3) + r7;
    }

    static int zzo(int r4, List r5, zzahs r6) {
        int r0 = r5.size();
        int r1 = 0;
        if (r0 != 0) goto L5;
        return 0;
    L5:
        int r7 = zzafm.zzx(r4 << 3) * r0;
    L6:
        if (r1 >= r0) goto L12;
        Object r2 = r5.get(r1);
        if ((r2 instanceof zzagn) == false) goto L10;
        int r3 = ((zzagn) r2).zza();
        r7 = r7 + (zzafm.zzx(r3) + r3);
    L11:
        r1 = r1 + 1;
        goto L6
    L10:
        r7 = r7 + zzafm.zzv((zzahh) r2, r6);
        goto L11
    L12:
        return r7;
    }

    static int zzp(int r0, List r1, boolean r2) {
        int r3 = r1.size();
        if (r3 != 0) goto L7;
        return 0;
    L7:
        return zzq(r1) + (r3 * zzafm.zzx(r0 << 3));
    }

    static int zzq(List r5) {
        int r0 = r5.size();
        int r1 = 0;
        if (r0 != 0) goto L6;
        return 0;
    L6:
        if ((r5 instanceof zzaga) == false) goto L10;
        zzaga r6 = (zzaga) r5;
        int r2 = 0;
    L8:
        if (r1 >= r0) goto L13;
        int r3 = r6.zzd(r1);
        int r4 = r3 + r3;
        r2 = r2 + zzafm.zzx((r3 >> 31) ^ r4);
        r1 = r1 + 1;
    L13:
        return r2;
    L10:
        r2 = 0;
    L11:
        if (r1 >= r0) goto L13;
        int r7 = ((Integer) r5.get(r1)).intValue();
        int r8 = r7 + r7;
        r2 = r2 + zzafm.zzx((r7 >> 31) ^ r8);
        r1 = r1 + 1;
        goto L11
    }

    static int zzr(int r0, List r1, boolean r2) {
        int r3 = r1.size();
        if (r3 != 0) goto L7;
        return 0;
    L7:
        return zzs(r1) + (r3 * zzafm.zzx(r0 << 3));
    }

    static int zzs(List r8) {
        int r0 = r8.size();
        int r1 = 0;
        if (r0 != 0) goto L6;
        return 0;
    L6:
        if ((r8 instanceof zzagw) == false) goto L10;
        zzagw r9 = (zzagw) r8;
        int r2 = 0;
    L8:
        if (r1 >= r0) goto L13;
        long r4 = r9.zzd(r1);
        long r6 = r4 + r4;
        r2 = r2 + zzafm.zzy((r4 >> 63) ^ r6);
        r1 = r1 + 1;
    L13:
        return r2;
    L10:
        r2 = 0;
    L11:
        if (r1 >= r0) goto L13;
        long r5 = ((Long) r8.get(r1)).longValue();
        long r7 = r5 + r5;
        r2 = r2 + zzafm.zzy((r5 >> 63) ^ r7);
        r1 = r1 + 1;
        goto L11
    }

    static int zzt(int r4, List r5) {
        int r0 = r5.size();
        int r1 = 0;
        if (r0 != 0) goto L5;
        return 0;
    L5:
        int r2 = zzafm.zzb;
        boolean r3 = r5 instanceof zzagp;
        int r6 = zzafm.zzx(r4 << 3) * r0;
        if (r3 == false) goto L14;
        zzagp r7 = (zzagp) r5;
    L8:
        if (r1 >= r0) goto L20;
        Object r8 = r7.zze(r1);
        if ((r8 instanceof zzafe) == false) goto L12;
        int r9 = ((zzafe) r8).zzd();
        r6 = r6 + (zzafm.zzx(r9) + r9);
    L13:
        r1 = r1 + 1;
        goto L8
    L12:
        r6 = r6 + zzafm.zzw((String) r8);
    L20:
        return r6;
    L14:
        if (r1 >= r0) goto L20;
        Object r10 = r5.get(r1);
        if ((r10 instanceof zzafe) == false) goto L18;
        int r11 = ((zzafe) r10).zzd();
        r6 = r6 + (zzafm.zzx(r11) + r11);
    L19:
        r1 = r1 + 1;
        goto L14
    L18:
        r6 = r6 + zzafm.zzw((String) r10);
        goto L19
    }

    static int zzu(int r0, List r1, boolean r2) {
        int r3 = r1.size();
        if (r3 != 0) goto L7;
        return 0;
    L7:
        return zzv(r1) + (r3 * zzafm.zzx(r0 << 3));
    }

    static int zzv(List r4) {
        int r0 = r4.size();
        int r1 = 0;
        if (r0 != 0) goto L6;
        return 0;
    L6:
        if ((r4 instanceof zzaga) == false) goto L10;
        zzaga r5 = (zzaga) r4;
        int r2 = 0;
    L8:
        if (r1 >= r0) goto L13;
        r2 = r2 + zzafm.zzx(r5.zzd(r1));
        r1 = r1 + 1;
    L13:
        return r2;
    L10:
        r2 = 0;
    L11:
        if (r1 >= r0) goto L13;
        r2 = r2 + zzafm.zzx(((Integer) r4.get(r1)).intValue());
        r1 = r1 + 1;
        goto L11
    }

    static int zzw(int r0, List r1, boolean r2) {
        int r3 = r1.size();
        if (r3 != 0) goto L7;
        return 0;
    L7:
        return zzx(r1) + (r3 * zzafm.zzx(r0 << 3));
    }

    static int zzx(List r5) {
        int r0 = r5.size();
        int r1 = 0;
        if (r0 != 0) goto L6;
        return 0;
    L6:
        if ((r5 instanceof zzagw) == false) goto L10;
        zzagw r6 = (zzagw) r5;
        int r2 = 0;
    L8:
        if (r1 >= r0) goto L13;
        r2 = r2 + zzafm.zzy(r6.zzd(r1));
        r1 = r1 + 1;
    L13:
        return r2;
    L10:
        r2 = 0;
    L11:
        if (r1 >= r0) goto L13;
        r2 = r2 + zzafm.zzy(((Long) r5.get(r1)).longValue());
        r1 = r1 + 1;
        goto L11
    }

    public static zzaij zzy() {
        return zzc;
    }

    public static zzaij zzz() {
        return zzd;
    }
}
