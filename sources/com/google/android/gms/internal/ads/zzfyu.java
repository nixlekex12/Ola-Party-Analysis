package com.google.android.gms.internal.ads;

import com.huawei.hms.framework.common.ContainerUtils;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzfyu extends Enum {
    public static final zzfyu zzA = null;
    public static final zzfyu zzB = null;
    private static final /* synthetic */ zzfyu[] zzC = null;
    public static final zzfyu zza = null;
    public static final zzfyu zzb = null;
    public static final zzfyu zzc = null;
    public static final zzfyu zzd = null;
    public static final zzfyu zze = null;
    public static final zzfyu zzf = null;
    public static final zzfyu zzg = null;
    public static final zzfyu zzh = null;
    public static final zzfyu zzi = null;
    public static final zzfyu zzj = null;
    public static final zzfyu zzk = null;
    public static final zzfyu zzl = null;
    public static final zzfyu zzm = null;
    public static final zzfyu zzn = null;
    public static final zzfyu zzo = null;
    public static final zzfyu zzp = null;
    public static final zzfyu zzq = null;
    public static final zzfyu zzr = null;

    @Deprecated
    public static final zzfyu zzs = null;
    public static final zzfyu zzt = null;
    public static final zzfyu zzu = null;
    public static final zzfyu zzv = null;
    public static final zzfyu zzw = null;
    public static final zzfyu zzx = null;
    public static final zzfyu zzy = null;
    public static final zzfyu zzz = null;
    private final String zzD;

    static {
        zzfyu r0 = new zzfyu("JAVA_VERSION", 0, "java.version");
        zza = r0;
        zzfyu r1 = new zzfyu("JAVA_VENDOR", 1, "java.vendor");
        zzb = r1;
        zzfyu r3 = new zzfyu("JAVA_VENDOR_URL", 2, "java.vendor.url");
        zzc = r3;
        zzfyu r5 = new zzfyu("JAVA_HOME", 3, "java.home");
        zzd = r5;
        zzfyu r7 = new zzfyu("JAVA_VM_SPECIFICATION_VERSION", 4, "java.vm.specification.version");
        zze = r7;
        zzfyu r9 = new zzfyu("JAVA_VM_SPECIFICATION_VENDOR", 5, "java.vm.specification.vendor");
        zzf = r9;
        zzfyu r11 = new zzfyu("JAVA_VM_SPECIFICATION_NAME", 6, "java.vm.specification.name");
        zzg = r11;
        zzfyu r13 = new zzfyu("JAVA_VM_VERSION", 7, "java.vm.version");
        zzh = r13;
        zzfyu r12 = new zzfyu("JAVA_VM_VENDOR", 8, "java.vm.vendor");
        zzi = r12;
        zzfyu r10 = new zzfyu("JAVA_VM_NAME", 9, "java.vm.name");
        zzj = r10;
        zzfyu r8 = new zzfyu("JAVA_SPECIFICATION_VERSION", 10, "java.specification.version");
        zzk = r8;
        zzfyu r6 = new zzfyu("JAVA_SPECIFICATION_VENDOR", 11, "java.specification.vendor");
        zzl = r6;
        zzfyu r4 = new zzfyu("JAVA_SPECIFICATION_NAME", 12, "java.specification.name");
        zzm = r4;
        zzfyu r2 = new zzfyu("JAVA_CLASS_VERSION", 13, "java.class.version");
        zzn = r2;
        zzfyu r14 = new zzfyu("JAVA_CLASS_PATH", 14, "java.class.path");
        zzo = r14;
        zzfyu r15 = new zzfyu("JAVA_LIBRARY_PATH", 15, "java.library.path");
        zzp = r15;
        zzfyu r16 = new zzfyu("JAVA_IO_TMPDIR", 16, "java.io.tmpdir");
        zzq = r16;
        zzfyu r17 = new zzfyu("JAVA_COMPILER", 17, "java.compiler");
        zzr = r17;
        zzfyu r18 = new zzfyu("JAVA_EXT_DIRS", 18, "java.ext.dirs");
        zzs = r18;
        zzfyu r19 = new zzfyu("OS_NAME", 19, "os.name");
        zzt = r19;
        zzfyu r20 = new zzfyu("OS_ARCH", 20, "os.arch");
        zzu = r20;
        zzfyu r21 = new zzfyu("OS_VERSION", 21, "os.version");
        zzv = r21;
        zzfyu r22 = new zzfyu("FILE_SEPARATOR", 22, "file.separator");
        zzw = r22;
        zzfyu r23 = new zzfyu("PATH_SEPARATOR", 23, "path.separator");
        zzx = r23;
        zzfyu r24 = new zzfyu("LINE_SEPARATOR", 24, "line.separator");
        zzy = r24;
        zzfyu r25 = new zzfyu("USER_NAME", 25, "user.name");
        zzz = r25;
        zzfyu r26 = new zzfyu("USER_HOME", 26, "user.home");
        zzA = r26;
        zzfyu r27 = new zzfyu("USER_DIR", 27, "user.dir");
        zzB = r27;
        zzC = new zzfyu[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8, r6, r4, r2, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27};
    }

    private zzfyu(String r1, int r2, String r3) {
        super(r1, r2);
        this.zzD = r3;
    }

    public static zzfyu[] values() {
        return (zzfyu[]) zzC.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.zzD + ContainerUtils.KEY_VALUE_DELIMITER + System.getProperty(this.zzD);
    }

    @CheckForNull
    public final String zza() {
        return System.getProperty(this.zzD);
    }
}
