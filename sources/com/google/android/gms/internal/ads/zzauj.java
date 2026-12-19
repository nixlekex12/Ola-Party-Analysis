package com.google.android.gms.internal.ads;

import okio.Segment;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzauj extends Enum implements zzhbs {
    private static final zzhbt zzA = null;
    private static final /* synthetic */ zzauj[] zzB = null;
    public static final zzauj zza = null;
    public static final zzauj zzb = null;
    public static final zzauj zzc = null;
    public static final zzauj zzd = null;
    public static final zzauj zze = null;
    public static final zzauj zzf = null;
    public static final zzauj zzg = null;
    public static final zzauj zzh = null;
    public static final zzauj zzi = null;
    public static final zzauj zzj = null;
    public static final zzauj zzk = null;
    public static final zzauj zzl = null;
    public static final zzauj zzm = null;
    public static final zzauj zzn = null;
    public static final zzauj zzo = null;
    public static final zzauj zzp = null;
    public static final zzauj zzq = null;
    public static final zzauj zzr = null;
    public static final zzauj zzs = null;
    public static final zzauj zzt = null;
    public static final zzauj zzu = null;
    public static final zzauj zzv = null;
    public static final zzauj zzw = null;
    public static final zzauj zzx = null;
    public static final zzauj zzy = null;
    public static final zzauj zzz = null;
    private final int zzC;

    static {
        zzauj r0 = new zzauj("ERROR_ENCODE_SIZE_FAIL", 0, 1);
        zza = r0;
        zzauj r1 = new zzauj("ERROR_UNKNOWN", 1, 3);
        zzb = r1;
        zzauj r4 = new zzauj("ERROR_NO_SIGNALS", 2, 5);
        zzc = r4;
        zzauj r6 = new zzauj("ERROR_ENCRYPTION", 3, 7);
        zzd = r6;
        zzauj r9 = new zzauj("ERROR_MEMORY", 4, 9);
        zze = r9;
        zzauj r11 = new zzauj("ERROR_SIMULATOR", 5, 11);
        zzf = r11;
        zzauj r14 = new zzauj("ERROR_SERVICE", 6, 13);
        zzg = r14;
        zzauj r8 = new zzauj("ERROR_THREAD", 7, 15);
        zzh = r8;
        zzauj r5 = new zzauj("ERROR_COLLECTION_TIMEOUT", 8, 17);
        zzi = r5;
        zzauj r10 = new zzauj("PSN_WEB64_FAIL", 9, 2);
        zzj = r10;
        zzauj r3 = new zzauj("PSN_DECRYPT_SIZE_FAIL", 10, 4);
        zzk = r3;
        zzauj r13 = new zzauj("PSN_MD5_CHECK_FAIL", 11, 8);
        zzl = r13;
        zzauj r7 = new zzauj("PSN_MD5_SIZE_FAIL", 12, 16);
        zzm = r7;
        zzauj r15 = new zzauj("PSN_MD5_FAIL", 13, 32);
        zzn = r15;
        zzauj r2 = new zzauj("PSN_DECODE_FAIL", 14, 64);
        zzo = r2;
        zzauj r12 = new zzauj("PSN_SALT_FAIL", 15, TJ.FLAG_FORCESSE3);
        zzp = r12;
        zzauj r16 = new zzauj("PSN_BITSLICER_FAIL", 16, 256);
        zzq = r16;
        zzauj r17 = new zzauj("PSN_REQUEST_TYPE_FAIL", 17, 512);
        zzr = r17;
        zzauj r18 = new zzauj("PSN_INVALID_ERROR_CODE", 18, Segment.SHARE_MINIMUM);
        zzs = r18;
        zzauj r19 = new zzauj("PSN_TIMESTAMP_EXPIRED", 19, 2048);
        zzt = r19;
        zzauj r20 = new zzauj("PSN_ENCODE_SIZE_FAIL", 20, 4096);
        zzu = r20;
        zzauj r21 = new zzauj("PSN_BLANK_VALUE", 21, Segment.SIZE);
        zzv = r21;
        zzauj r22 = new zzauj("PSN_INITIALIZATION_FAIL", 22, 16384);
        zzw = r22;
        zzauj r23 = new zzauj("PSN_GASS_CLIENT_FAIL", 23, 32768);
        zzx = r23;
        zzauj r24 = new zzauj("PSN_SIGNALS_TIMEOUT", 24, 65536);
        zzy = r24;
        zzauj r25 = new zzauj("PSN_TINK_FAIL", 25, 131072);
        zzz = r25;
        zzB = new zzauj[]{r0, r1, r4, r6, r9, r11, r14, r8, r5, r10, r3, r13, r7, r15, r2, r12, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25};
        zzA = new zzaui();
    }

    private zzauj(String r1, int r2, int r3) {
        super(r1, r2);
        this.zzC = r3;
    }

    public static zzauj[] values() {
        return (zzauj[]) zzB.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzC);
    }

    @Override // com.google.android.gms.internal.ads.zzhbs
    public final int zza() {
        return this.zzC;
    }
}
