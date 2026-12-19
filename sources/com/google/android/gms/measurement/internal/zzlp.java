package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.CollectionUtils;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.common.wrappers.Wrappers;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.inmobi.commons.core.configs.CrashConfig;
import java.io.ByteArrayInputStream;
import java.math.BigInteger;
import java.net.URL;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicLong;
import javax.security.auth.x500.X500Principal;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: loaded from: classes3.dex */
public final class zzlp extends zzhc {
    public static final /* synthetic */ int zza = 0;
    private static final String[] zzb = null;
    private static final String[] zzc = null;
    private SecureRandom zzd;
    private final AtomicLong zze;
    private int zzf;
    private Integer zzg;

    static {
        zzb = new String[]{"firebase_", "google_", "ga_"};
        zzc = new String[]{"_err"};
    }

    zzlp(zzgi r3) {
        super(r3);
        this.zze = new AtomicLong(0);
    }

    static MessageDigest zzF() {
        int r0 = 0;
    L4:
        if (r0 >= 2) goto L10;
        MessageDigest r1 = MessageDigest.getInstance("MD5");     // Catch: NoSuchAlgorithmException -> L12
        if (r1 == null) goto L9;
        return r1;
    L9:
        r0 = r0 + 1;
        goto L4
    L10:
        return null;
    }

    public static ArrayList zzH(List r6) {
        if (r6 == null) goto L4;
        ArrayList r0 = new ArrayList(r6.size());
        Iterator r7 = r6.iterator();
    L7:
        if (r7.hasNext() == false) goto L27;
        zzab r1 = (zzab) r7.next();
        Bundle r2 = new Bundle();
        r2.putString(HiAnalyticsConstant.BI_KEY_APP_ID, r1.zza);
        r2.putString("origin", r1.zzb);
        r2.putLong("creation_timestamp", r1.zzd);
        r2.putString("name", r1.zzc.zzb);
        zzhe.zzb(r2, Preconditions.checkNotNull(r1.zzc.zza()));
        r2.putBoolean("active", r1.zze);
        String r3 = r1.zzf;
        if (r3 == null) goto L11;
        r2.putString("trigger_event_name", r3);
    L11:
        zzav r4 = r1.zzg;
        if (r4 == null) goto L16;
        r2.putString("timed_out_event_name", r4.zza);
        zzat r5 = r4.zzb;
        if (r5 == null) goto L16;
        r2.putBundle("timed_out_event_params", r5.zzc());
    L16:
        r2.putLong("trigger_timeout", r1.zzh);
        zzav r8 = r1.zzi;
        if (r8 == null) goto L21;
        r2.putString("triggered_event_name", r8.zza);
        zzat r9 = r8.zzb;
        if (r9 == null) goto L21;
        r2.putBundle("triggered_event_params", r9.zzc());
    L21:
        r2.putLong("triggered_timestamp", r1.zzc.zzc);
        r2.putLong("time_to_live", r1.zzj);
        zzav r10 = r1.zzk;
        if (r10 == null) goto L26;
        r2.putString("expired_event_name", r10.zza);
        zzat r11 = r10.zzb;
        if (r11 == null) goto L26;
        r2.putBundle("expired_event_params", r11.zzc());
    L26:
        r0.add(r2);
        goto L7
    L27:
        return r0;
    L4:
        return new ArrayList(0);
    }

    @WorkerThread
    public static void zzK(zziu r4, Bundle r5, boolean r6) {
        if (r5 == null) goto L20;
        if (r4 == null) goto L20;
        if (r5.containsKey("_sc") == false) goto L10;
        if (r6 == true) goto L10;
        r6 = false;
    L10:
        String r7 = r4.zza;
        if (r7 == null) goto L13;
        r5.putString("_sn", r7);
    L14:
        String r8 = r4.zzb;
        if (r8 == null) goto L17;
        r5.putString("_sc", r8);
    L18:
        r5.putLong("_si", r4.zzc);
        return;
    L17:
        r5.remove("_sc");
        goto L18
    L13:
        r5.remove("_sn");
    L20:
        if (r5 == null) goto L25;
        if (r4 != null) goto L26;
        if (r6 == false) goto L27;
        r5.remove("_sn");
        r5.remove("_sc");
        r5.remove("_si");
        return;
    L27:
        return;
    L26:
        return;
    }

    static boolean zzah(String r1) {
        if (TextUtils.isEmpty(r1) == false) goto L5;
        return false;
    L5:
        if (r1.startsWith("_") == false) goto L10;
        return true;
    L10:
        return false;
    }

    static boolean zzai(String r3) {
        Preconditions.checkNotEmpty(r3);
        if (r3.charAt(0) == '_') goto L5;
        return true;
    L5:
        if (r3.equals("_ep") == true) goto L10;
        return false;
    L10:
        return true;
    }

    static boolean zzaj(Context r4) {
        Preconditions.checkNotNull(r4);
        PackageManager r1 = r4.getPackageManager();     // Catch: PackageManager.NameNotFoundException -> L13
        if (r1 != null) goto L6;
        return false;
    L6:
        ActivityInfo r5 = r1.getReceiverInfo(new ComponentName(r4, "com.google.android.gms.measurement.AppMeasurementReceiver"), 0);     // Catch: PackageManager.NameNotFoundException -> L13
        if (r5 == null) goto L12;
        if (r5.enabled == false) goto L12;
        return true;
    L12:
        return false;
    }

    static boolean zzak(Context r1, boolean r2) {
        Preconditions.checkNotNull(r1);
        if (Build.VERSION.SDK_INT < 24) goto L7;
        String r3 = "com.google.android.gms.measurement.AppMeasurementJobService";
    L6:
        return zzau(r1, r3);
    L7:
        r3 = "com.google.android.gms.measurement.AppMeasurementService";
        goto L6
    }

    static boolean zzal(String r0, String r1) {
        if (r0 != null) goto L7;
        if (r1 != null) goto L7;
        return true;
    L7:
        if (r0 != null) goto L11;
        return false;
    L11:
        return r0.equals(r1);
    }

    public static boolean zzam(String r2) {
        if (zzc[0].equals(r2) == false) goto L5;
        return false;
    L5:
        return true;
    }

    static final boolean zzap(Bundle r6, int r7) {
        if (r6.getLong("_err") != 0) goto L6;
        r6.putLong("_err", r7);
        return true;
    L6:
        return false;
    }

    @VisibleForTesting
    static final boolean zzaq(String r1) {
        Preconditions.checkNotNull(r1);
        return r1.matches("^(1:\\d+:android:[a-f0-9]+|ca-app-pub-.*)$");
    }

    private final int zzar(String r2) {
        if ("_ldl".equals(r2) == false) goto L7;
        this.zzs.zzf();
        return 2048;
    L7:
        if ("_id".equals(r2) == false) goto L11;
        this.zzs.zzf();
        return 256;
    L11:
        if ("_lgclid".equals(r2) == false) goto L14;
        this.zzs.zzf();
        return 100;
    L14:
        this.zzs.zzf();
        return 36;
    }

    private final Object zzas(int r3, Object r4, boolean r5, boolean r6) {
        if (r4 != null) goto L6;
        return null;
    L6:
        if ((r4 instanceof Long) == false) goto L8;
    L59:
        return r4;
    L8:
        if ((r4 instanceof Double) == true) goto L59;
        if ((r4 instanceof Integer) == false) goto L15;
        return Long.valueOf(((Integer) r4).intValue());
    L15:
        if ((r4 instanceof Byte) == false) goto L19;
        return Long.valueOf(((Byte) r4).byteValue());
    L19:
        if ((r4 instanceof Short) == false) goto L23;
        return Long.valueOf(((Short) r4).shortValue());
    L23:
        if ((r4 instanceof Boolean) == false) goto L31;
        if (true == ((Boolean) r4).booleanValue()) goto L27;
        long r7 = 0;
    L29:
        return Long.valueOf(r7);
    L27:
        r7 = 1;
        goto L29
    L31:
        if ((r4 instanceof Float) == false) goto L35;
        return Double.valueOf(((Float) r4).doubleValue());
    L35:
        if ((r4 instanceof String) == true) goto L58;
        if ((r4 instanceof Character) == true) goto L58;
        if ((r4 instanceof CharSequence) == true) goto L58;
        if (r6 == true) goto L43;
    L56:
        return null;
    L43:
        if ((r4 instanceof Bundle[]) == false) goto L45;
    L46:
        ArrayList r8 = new ArrayList();
        Parcelable[] r9 = (Parcelable[]) r4;
        int r10 = r9.length;
        int r11 = 0;
    L47:
        if (r11 >= r10) goto L55;
        Parcelable r0 = r9[r11];
        if ((r0 instanceof Bundle) == false) goto L53;
        Bundle r1 = zzt((Bundle) r0);
        if (r1.isEmpty() == true) goto L53;
        r8.add(r1);
    L53:
        r11 = r11 + 1;
        goto L47
    L55:
        return r8.toArray(new Bundle[r8.size()]);
    L45:
        if ((r4 instanceof Parcelable[]) == false) goto L56;
    L58:
        return zzD(r4.toString(), r3, r5);
    }

    private static boolean zzat(String r4, String[] r5) {
        Preconditions.checkNotNull(r5);
        int r0 = r5.length;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L9;
        if (zzal(r4, r5[r2]) == true) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    private static boolean zzau(Context r3, String r4) {
        PackageManager r1 = r3.getPackageManager();     // Catch: PackageManager.NameNotFoundException -> L13
        if (r1 != null) goto L6;
        return false;
    L6:
        ServiceInfo r5 = r1.getServiceInfo(new ComponentName(r3, r4), 0);     // Catch: PackageManager.NameNotFoundException -> L13
        if (r5 == null) goto L12;
        if (r5.enabled == false) goto L12;
        return true;
    L12:
        return false;
    }

    @VisibleForTesting
    static long zzp(byte[] r8) {
        Preconditions.checkNotNull(r8);
        int r0 = r8.length;
        int r1 = 0;
        if (r0 <= 0) goto L5;
        boolean r2 = true;
    L6:
        Preconditions.checkState(r2);
        int r3 = r0 - 1;
        long r4 = 0;
    L7:
        if (r3 < 0) goto L11;
        if (r3 < (r8.length - 8)) goto L11;
        r4 = r4 + ((((long) r8[r3]) & 255) << r1);
        r1 = r1 + 8;
        r3 = r3 - 1;
    L11:
        return r4;
    L5:
        r2 = false;
        goto L6
    }

    final Object zzA(String r4, Object r5) {
        int r1 = 256;
        if ("_ev".equals(r4) == false) goto L7;
        this.zzs.zzf();
        return zzas(256, r5, true, true);
    L7:
        if (zzah(r4) == false) goto L9;
        this.zzs.zzf();
    L11:
        return zzas(r1, r5, false, true);
    L9:
        this.zzs.zzf();
        r1 = 100;
        goto L11
    }

    final Object zzB(String r3, Object r4) {
        boolean r0 = "_ldl".equals(r3);
        int r5 = zzar(r3);
        if (r0 == false) goto L7;
        return zzas(r5, r4, true, false);
    L7:
        return zzas(r5, r4, false, false);
    }

    final String zzC() {
        byte[] r0 = new byte[16];
        zzG().nextBytes(r0);
        return String.format(Locale.US, "%032x", new Object[]{new BigInteger(1, r0)});
    }

    public final String zzD(String r4, int r5, boolean r6) {
        if (r4 != null) goto L6;
        return null;
    L6:
        if (r4.codePointCount(0, r4.length()) <= r5) goto L11;
        if (r6 == true) goto L9;
        return null;
    L9:
        return String.valueOf(r4.substring(0, r4.offsetByCodePoints(0, r5))).concat("...");
    L11:
        return r4;
    }

    public final URL zzE(long r5, String r7, String r8, long r9) {
        Preconditions.checkNotEmpty(r8);     // Catch: IllegalArgumentException -> L7 Throwable -> L9
        Preconditions.checkNotEmpty(r7);     // Catch: IllegalArgumentException -> L7 Throwable -> L9
        String r6 = String.format("https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version=%s&rdid=%s&bundleid=%s&retry=%s", new Object[]{String.format("v%s.%s", new Object[]{61000L, Integer.valueOf(zzm())}), r8, r7, Long.valueOf(r9)});     // Catch: IllegalArgumentException -> L7 Throwable -> L9
        if (r7.equals(this.zzs.zzf().zzm()) == false) goto L5;
        r6 = r6.concat("&ddl_test=1");     // Catch: IllegalArgumentException -> L7 Throwable -> L9
    L5:
        return new URL(r6);
    L9:
        e = move-exception;
        this.zzs.zzaz().zzd().zzb("Failed to create BOW URL for Deferred Deep Link. exception", e.getMessage());
        return null;
    }

    @EnsuresNonNull
    @WorkerThread
    final SecureRandom zzG() {
        zzg();
        if (this.zzd != null) goto L6;
        this.zzd = new SecureRandom();
    L6:
        return this.zzd;
    }

    @WorkerThread
    final void zzI(Bundle r7, long r8) {
        long r1 = r7.getLong("_et");
        if (r1 == 0) goto L5;
        this.zzs.zzaz().zzk().zzb("Params already contained engagement", Long.valueOf(r1));
    L6:
        r7.putLong("_et", r8 + r1);
        return;
    L5:
        r1 = 0;
        goto L6
    }

    final void zzJ(Bundle r1, int r2, String r3, String r4, Object r5) {
        if (zzap(r1, r2) == false) goto L12;
        this.zzs.zzf();
        r1.putString("_ev", zzD(r3, 40, true));
        if (r5 == null) goto L13;
        Preconditions.checkNotNull(r1);
        if ((r5 instanceof String) == false) goto L9;
    L10:
        r1.putLong("_el", r5.toString().length());
        return;
    L9:
        if ((r5 instanceof CharSequence) == true) goto L10;
        return;
    L13:
        return;
    }

    final void zzL(Bundle r5, Bundle r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        Iterator<String> r0 = r6.keySet().iterator();
    L6:
        if (r0.hasNext() == false) goto L10;
        String r1 = r0.next();
        if (r5.containsKey(r1) == true) goto L6;
        this.zzs.zzv().zzO(r5, r1, r6.get(r1));
        goto L6
    }

    final void zzM(zzez r9, int r10) {
        Iterator r0 = new TreeSet(r9.zzd.keySet()).iterator();
        int r1 = 0;
    L4:
        if (r0.hasNext() == false) goto L10;
        String r2 = (String) r0.next();
        if (zzai(r2) == false) goto L4;
        r1 = r1 + 1;
        if (r1 <= r10) goto L4;
        this.zzs.zzaz().zze().zzc("Event can't contain more than " + r10 + " params", this.zzs.zzj().zzd(r9.zza), this.zzs.zzj().zzb(r9.zzd));
        zzap(r9.zzd, 5);
        r9.zzd.remove(r2);
        goto L4
    }

    final void zzN(zzlo r3, String r4, int r5, String r6, String r7, int r8) {
        Bundle r0 = new Bundle();
        zzap(r0, r5);
        if (TextUtils.isEmpty(r6) == true) goto L8;
        if (TextUtils.isEmpty(r7) == true) goto L8;
        r0.putString(r6, r7);
    L8:
        if (r5 != 6) goto L10;
    L13:
        r0.putLong("_el", r8);
    L14:
        r3.zza(r4, "_err", r0);
        return;
    L10:
        if (r5 == 7) goto L13;
        if (r5 != 2) goto L14;
        goto L13
    }

    final void zzO(Bundle r3, String r4, Object r5) {
        if (r3 != null) goto L5;
        return;
    L5:
        if ((r5 instanceof Long) == false) goto L9;
        r3.putLong(r4, ((Long) r5).longValue());
        return;
    L9:
        if ((r5 instanceof String) == false) goto L13;
        r3.putString(r4, String.valueOf(r5));
        return;
    L13:
        if ((r5 instanceof Double) == false) goto L17;
        r3.putDouble(r4, ((Double) r5).doubleValue());
        return;
    L17:
        if ((r5 instanceof Bundle[]) == false) goto L20;
        r3.putParcelableArray(r4, (Bundle[]) r5);
        return;
    L20:
        if (r4 == null) goto L26;
        if (r5 == null) goto L23;
        String r6 = r5.getClass().getSimpleName();
    L24:
        this.zzs.zzaz().zzl().zzc("Not putting event parameter. Invalid value type. name, type", this.zzs.zzj().zze(r4), r6);
        return;
    L23:
        r6 = null;
        goto L24
    }

    public final void zzP(com.google.android.gms.internal.measurement.zzcf r3, boolean r4) {
        Bundle r0 = new Bundle();
        r0.putBoolean("r", r4);
        r3.zzd(r0);     // Catch: RemoteException -> L5
        return;
    L5:
        e = move-exception;
        this.zzs.zzaz().zzk().zzb("Error returning boolean value to wrapper", e);
    }

    public final void zzQ(com.google.android.gms.internal.measurement.zzcf r3, ArrayList r4) {
        Bundle r0 = new Bundle();
        r0.putParcelableArrayList("r", r4);
        r3.zzd(r0);     // Catch: RemoteException -> L5
        return;
    L5:
        e = move-exception;
        this.zzs.zzaz().zzk().zzb("Error returning bundle list to wrapper", e);
    }

    public final void zzR(com.google.android.gms.internal.measurement.zzcf r2, Bundle r3) {
        r2.zzd(r3);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        this.zzs.zzaz().zzk().zzb("Error returning bundle value to wrapper", e);
    }

    public final void zzS(com.google.android.gms.internal.measurement.zzcf r3, byte[] r4) {
        Bundle r0 = new Bundle();
        r0.putByteArray("r", r4);
        r3.zzd(r0);     // Catch: RemoteException -> L5
        return;
    L5:
        e = move-exception;
        this.zzs.zzaz().zzk().zzb("Error returning byte array to wrapper", e);
    }

    public final void zzT(com.google.android.gms.internal.measurement.zzcf r3, int r4) {
        Bundle r0 = new Bundle();
        r0.putInt("r", r4);
        r3.zzd(r0);     // Catch: RemoteException -> L5
        return;
    L5:
        e = move-exception;
        this.zzs.zzaz().zzk().zzb("Error returning int value to wrapper", e);
    }

    public final void zzU(com.google.android.gms.internal.measurement.zzcf r3, long r4) {
        Bundle r0 = new Bundle();
        r0.putLong("r", r4);
        r3.zzd(r0);     // Catch: RemoteException -> L5
        return;
    L5:
        e = move-exception;
        this.zzs.zzaz().zzk().zzb("Error returning long value to wrapper", e);
    }

    public final void zzV(com.google.android.gms.internal.measurement.zzcf r3, String r4) {
        Bundle r0 = new Bundle();
        r0.putString("r", r4);
        r3.zzd(r0);     // Catch: RemoteException -> L5
        return;
    L5:
        e = move-exception;
        this.zzs.zzaz().zzk().zzb("Error returning string value to wrapper", e);
    }

    final void zzW(String r18, String r19, String r20, Bundle r21, List r22, boolean r23) {
        if (r21 != null) goto L5;
        return;
    L5:
        this.zzs.zzf();
        Iterator r13 = new TreeSet(r21.keySet()).iterator();
        int r15 = 0;
    L7:
        if (r13.hasNext() == false) goto L42;
        String r8 = (String) r13.next();
        if (r22 != null) goto L11;
    L14:
        if (r23 == true) goto L16;
        int r0 = zzj(r8);
    L17:
        if (r0 != 0) goto L19;
        r0 = zzi(r8);
    L19:
        int r2 = r0;
    L20:
        if (r2 != 0) goto L22;
        if (zzaf(r21.get(r8)) == false) goto L29;
        this.zzs.zzaz().zzl().zzd("Nested Bundle parameters are not allowed; discarded. event name, param name, child param name", r19, r20, r8);
        int r3 = 22;
    L30:
        if (r3 == 0) goto L35;
        if ("_ev".equals(r8) == true) goto L35;
        zzJ(r21, r3, r8, r8, r21.get(r8));
    L41:
        r21.remove(r8);
    L35:
        if (zzai(r8) == false) goto L7;
        if (zzat(r8, zzhg.zzd) == true) goto L7;
        r15 = r15 + 1;
        if (r15 <= 0) goto L7;
        this.zzs.zzaz().zze().zzc("Item cannot contain custom parameters", this.zzs.zzj().zzd(r19), this.zzs.zzj().zzb(r21));
        zzap(r21, 23);
        goto L41
    L29:
        r3 = zza(r18, r19, r8, r21.get(r8), r21, r22, r23, false);
        goto L30
    L22:
        if (r2 != 3) goto L24;
        String r5 = r8;
    L25:
        zzJ(r21, r2, r8, r8, r5);
        r21.remove(r8);
        goto L7
    L24:
        r5 = null;
        goto L25
    L16:
        r0 = 0;
        goto L17
    L11:
        if (r22.contains(r8) == false) goto L14;
        r2 = 0;
        goto L20
    }

    final boolean zzX(String r3, String r4) {
        if (TextUtils.isEmpty(r3) == true) goto L11;
        if (zzaq(r3) == false) goto L7;
        return true;
    L7:
        if (this.zzs.zzL() == false) goto L9;
        this.zzs.zzaz().zze().zzb("Invalid google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI. provided id", zzey.zzn(r3));
    L9:
        return false;
    L11:
        if (TextUtils.isEmpty(r4) == true) goto L19;
        if (zzaq(r4) == true) goto L22;
        this.zzs.zzaz().zze().zzb("Invalid admob_app_id. Analytics disabled.", zzey.zzn(r4));
        return false;
    L22:
        return true;
    L19:
        if (this.zzs.zzL() == false) goto L21;
        this.zzs.zzaz().zze().zza("Missing google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI");
    L21:
        return false;
    }

    final boolean zzY(String r4, int r5, String r6) {
        if (r6 != null) goto L7;
        this.zzs.zzaz().zze().zzb("Name is required and can't be null. Type", r4);
        return false;
    L7:
        if (r6.codePointCount(0, r6.length()) <= r5) goto L10;
        this.zzs.zzaz().zze().zzd("Name is too long. Type, maximum supported length, name", r4, Integer.valueOf(r5), r6);
        return false;
    L10:
        return true;
    }

    final boolean zzZ(String r5, String[] r6, String[] r7, String r8) {
        if (r8 != null) goto L6;
        this.zzs.zzaz().zze().zzb("Name is required and can't be null. Type", r5);
        return false;
    L6:
        Preconditions.checkNotNull(r8);
        String[] r1 = zzb;
        int r2 = 0;
    L8:
        if (r2 >= 3) goto L14;
        if (r8.startsWith(r1[r2]) == true) goto L11;
        r2 = r2 + 1;
        goto L8
    L11:
        this.zzs.zzaz().zze().zzc("Name starts with reserved prefix. Type, name", r5, r8);
        return false;
    L14:
        if (r6 != null) goto L16;
        return true;
    L16:
        if (zzat(r8, r6) == false) goto L26;
        if (r7 != null) goto L19;
    L20:
        this.zzs.zzaz().zze().zzc("Name is reserved. Type, name", r5, r8);
        return false;
    L19:
        if (zzat(r8, r7) == false) goto L20;
        return true;
    L26:
        return true;
    }

    @WorkerThread
    final int zza(String r15, String r16, String r17, Object r18, Bundle r19, List r20, boolean r21, boolean r22) {
        zzg();
        if (zzaf(r18) == false) goto L37;
        if (r22 == true) goto L6;
        return 21;
    L6:
        if (zzat(r17, zzhg.zzc) == true) goto L9;
        return 20;
    L9:
        zzkb r2 = this.zzs.zzt();
        r2.zzg();
        r2.zza();
        if (r2.zzN() == true) goto L13;
    L16:
        this.zzs.zzf();
        boolean r3 = r18 instanceof Parcelable[];
        if (r3 == false) goto L20;
        int r6 = ((Parcelable[]) r18).length;
    L23:
        if (r6 <= 200) goto L37;
        this.zzs.zzaz().zzl().zzd("Parameter array is too long; discarded. Value kind, name, array length", RemoteMessageConst.MessageBody.PARAM, r17, Integer.valueOf(r6));
        this.zzs.zzf();
        if (r3 == false) goto L30;
        Parcelable[] r4 = (Parcelable[]) r18;
        if (r4.length <= 200) goto L34;
        r19.putParcelableArray(r17, (Parcelable[]) Arrays.copyOf(r4, CrashConfig.DEFAULT_MAX_NO_OF_LINES));
    L34:
        int r9 = 17;
    L39:
        if (this.zzs.zzf().zzs(r15, zzel.zzS) == false) goto L43;
        if (zzah(r16) == false) goto L43;
    L44:
        this.zzs.zzf();
        int r1 = 256;
    L47:
        if (zzaa(RemoteMessageConst.MessageBody.PARAM, r17, r1, r18) == false) goto L49;
        return r9;
    L49:
        if (r22 == true) goto L51;
        return 4;
    L51:
        if ((r18 instanceof Bundle) == false) goto L54;
        zzW(r15, r16, r17, (Bundle) r18, r20, r21);
    L74:
        return r9;
    L54:
        if ((r18 instanceof Parcelable[]) == false) goto L63;
        Parcelable[] r11 = (Parcelable[]) r18;
        int r12 = r11.length;
        int r13 = 0;
    L56:
        if (r13 >= r12) goto L74;
        Parcelable r0 = r11[r13];
        if ((r0 instanceof Bundle) == false) goto L59;
        zzW(r15, r16, r17, (Bundle) r0, r20, r21);
        r13 = r13 + 1;
        goto L56
    L59:
        zzew r5 = this.zzs.zzaz().zzl();
        Object r7 = r0.getClass();
        String r8 = "All Parcelable[] elements must be of type Bundle. Value type, name";
    L60:
        r5.zzc(r8, r7, r17);
        return 4;
    L63:
        if ((r18 instanceof ArrayList) == false) goto L82;
        ArrayList r14 = (ArrayList) r18;
        int r110 = r14.size();
        int r111 = 0;
    L65:
        if (r111 >= r110) goto L74;
        Object r10 = r14.get(r111);
        if ((r10 instanceof Bundle) == false) goto L68;
        zzW(r15, r16, r17, (Bundle) r10, r20, r21);
        r111 = r111 + 1;
        goto L65
    L68:
        r5 = this.zzs.zzaz().zzl();
        if (r10 == null) goto L71;
        r7 = r10.getClass();
    L72:
        r8 = "All ArrayList elements must be of type Bundle. Value type, name";
        goto L60
    L71:
        r7 = "null";
        goto L72
    L82:
        return 4;
    L43:
        if (zzah(r17) == true) goto L44;
        this.zzs.zzf();
        r1 = 100;
        goto L47
    L30:
        if ((r18 instanceof ArrayList) == false) goto L34;
        ArrayList r23 = (ArrayList) r18;
        if (r23.size() <= 200) goto L34;
        r19.putParcelableArrayList(r17, new ArrayList(r23.subList(0, CrashConfig.DEFAULT_MAX_NO_OF_LINES)));
        goto L34
    L20:
        if ((r18 instanceof ArrayList) == false) goto L37;
        r6 = ((ArrayList) r18).size();
        goto L23
    L13:
        if (r2.zzs.zzv().zzm() >= 200900) goto L16;
        return 25;
    L37:
        r9 = 0;
        goto L39
    }

    @Override // com.google.android.gms.measurement.internal.zzhc
    @WorkerThread
    protected final void zzaB() {
        zzg();
        SecureRandom r0 = new SecureRandom();
        long r1 = r0.nextLong();
        if (r1 != 0) goto L7;
        r1 = r0.nextLong();
        if (r1 != 0) goto L7;
        this.zzs.zzaz().zzk().zza("Utils falling back to Random for random id");
    L7:
        this.zze.set(r1);
    }

    final boolean zzaa(String r4, String r5, int r6, Object r7) {
        if (r7 != null) goto L6;
        return true;
    L6:
        if ((r7 instanceof Long) == false) goto L8;
    L32:
        return true;
    L8:
        if ((r7 instanceof Float) == true) goto L32;
        if ((r7 instanceof Integer) == true) goto L32;
        if ((r7 instanceof Byte) == true) goto L32;
        if ((r7 instanceof Short) == true) goto L32;
        if ((r7 instanceof Boolean) == true) goto L32;
        if ((r7 instanceof Double) == true) goto L32;
        if ((r7 instanceof String) == false) goto L23;
    L28:
        String r8 = r7.toString();
        if (r8.codePointCount(0, r8.length()) <= r6) goto L32;
        this.zzs.zzaz().zzl().zzd("Value is too long; discarded. Value kind, name, value length", r4, r5, Integer.valueOf(r8.length()));
        return false;
    L23:
        if ((r7 instanceof Character) == true) goto L28;
        if ((r7 instanceof CharSequence) == true) goto L28;
        return false;
    }

    final boolean zzab(String r7, String r8) {
        if (r8 != null) goto L7;
        this.zzs.zzaz().zze().zzb("Name is required and can't be null. Type", r7);
        return false;
    L7:
        if (r8.length() != 0) goto L10;
        this.zzs.zzaz().zze().zzb("Name is required and can't be empty. Type", r7);
        return false;
    L10:
        int r1 = r8.codePointAt(0);
        if (Character.isLetter(r1) == true) goto L16;
        if (r1 != 95) goto L14;
        r1 = 95;
        goto L16
    L14:
        this.zzs.zzaz().zze().zzc("Name must start with a letter or _ (underscore). Type, name", r7, r8);
        return false;
    L16:
        int r2 = r8.length();
        int r3 = Character.charCount(r1);
    L17:
        if (r3 >= r2) goto L26;
        int r4 = r8.codePointAt(r3);
        if (r4 == 95) goto L25;
        if (Character.isLetterOrDigit(r4) == true) goto L25;
        this.zzs.zzaz().zze().zzc("Name must consist of letters, digits or _ (underscores). Type, name", r7, r8);
        return false;
    L25:
        r3 = r3 + Character.charCount(r4);
        goto L17
    L26:
        return true;
    }

    final boolean zzac(String r6, String r7) {
        if (r7 != null) goto L7;
        this.zzs.zzaz().zze().zzb("Name is required and can't be null. Type", r6);
        return false;
    L7:
        if (r7.length() != 0) goto L10;
        this.zzs.zzaz().zze().zzb("Name is required and can't be empty. Type", r6);
        return false;
    L10:
        int r1 = r7.codePointAt(0);
        if (Character.isLetter(r1) == true) goto L14;
        this.zzs.zzaz().zze().zzc("Name must start with a letter. Type, name", r6, r7);
        return false;
    L14:
        int r2 = r7.length();
        int r3 = Character.charCount(r1);
    L15:
        if (r3 >= r2) goto L24;
        int r4 = r7.codePointAt(r3);
        if (r4 == 95) goto L23;
        if (Character.isLetterOrDigit(r4) == true) goto L23;
        this.zzs.zzaz().zze().zzc("Name must consist of letters, digits or _ (underscores). Type, name", r6, r7);
        return false;
    L23:
        r3 = r3 + Character.charCount(r4);
        goto L15
    L24:
        return true;
    }

    @WorkerThread
    final boolean zzad(String r3) {
        zzg();
        if (Wrappers.packageManager(this.zzs.zzav()).checkCallingOrSelfPermission(r3) != 0) goto L6;
        return true;
    L6:
        this.zzs.zzaz().zzc().zzb("Permission not granted", r3);
        return false;
    }

    final boolean zzae(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L6;
        return false;
    L6:
        String r0 = this.zzs.zzf().zzl();
        this.zzs.zzax();
        return r0.equals(r3);
    }

    final boolean zzaf(Object r2) {
        if ((r2 instanceof Parcelable[]) == false) goto L5;
        return true;
    L5:
        if ((r2 instanceof ArrayList) == false) goto L7;
        return true;
    L7:
        if ((r2 instanceof Bundle) == true) goto L14;
        return false;
    L14:
        return true;
    }

    @VisibleForTesting
    final boolean zzag(Context r3, String r4) {
        X500Principal r0 = new X500Principal("CN=Android Debug,O=Android,C=US");
        PackageInfo r5 = Wrappers.packageManager(r3).getPackageInfo(r4, 64);     // Catch: PackageManager.NameNotFoundException -> L11 CertificateException -> L13
        if (r5 == null) goto L20;
        Signature[] r6 = r5.signatures;     // Catch: PackageManager.NameNotFoundException -> L11 CertificateException -> L13
        if (r6 != null) goto L8;
        return true;
    L8:
        if (r6.length <= 0) goto L22;
        Signature r7 = r6[0];     // Catch: PackageManager.NameNotFoundException -> L11 CertificateException -> L13
        return ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(r7.toByteArray()))).getSubjectX500Principal().equals(r0);
    L22:
        return true;
    L20:
        return true;
    L11:
        e = e;
        zzew r8 = this.zzs.zzaz().zzd();
        String r1 = "Package name not found";
    L15:
        r8.zzb(r1, e);
        return true;
    L13:
        e = e;
        r8 = this.zzs.zzaz().zzd();
        r1 = "Error obtaining certificate";
        goto L15
    }

    final boolean zzan(String r5, String r6, String r7, String r8) {
        boolean r0 = TextUtils.isEmpty(r5);
        boolean r1 = TextUtils.isEmpty(r6);
        if (r0 == true) goto L9;
        if (r1 == true) goto L9;
        Preconditions.checkNotNull(r5);
        if (r5.equals(r6) == true) goto L8;
        return true;
    L8:
        return false;
    L9:
        if (r0 == false) goto L23;
        if (r1 == false) goto L23;
        if (TextUtils.isEmpty(r7) == true) goto L20;
        if (TextUtils.isEmpty(r8) == true) goto L20;
        if (r7.equals(r8) == true) goto L18;
        return true;
    L18:
        return false;
    L20:
        if (TextUtils.isEmpty(r8) == true) goto L22;
        return true;
    L22:
        return false;
    L23:
        if (r0 == true) goto L35;
        if (TextUtils.isEmpty(r8) == false) goto L28;
        return false;
    L28:
        if (TextUtils.isEmpty(r7) == false) goto L30;
    L33:
        return true;
    L30:
        if (r7.equals(r8) == false) goto L33;
        return false;
    L35:
        if (TextUtils.isEmpty(r7) == false) goto L37;
    L40:
        return true;
    L37:
        if (r7.equals(r8) == false) goto L40;
        return false;
    }

    final byte[] zzao(Parcelable r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        Parcel r0 = Parcel.obtain();
        r3.writeToParcel(r0, 0);     // Catch: Throwable -> L9
        byte[] r4 = r0.marshall();     // Catch: Throwable -> L9
        r0.recycle();
        return r4;
    L9:
        th = move-exception;
        r0.recycle();
        throw th;
    }

    final int zzd(String r3, Object r4) {
        if ("_ldl".equals(r3) == false) goto L5;
        int r0 = zzar(r3);
        String r1 = "user property referrer";
    L7:
        if (zzaa(r1, r3, r0, r4) == false) goto L10;
        return 0;
    L10:
        return 7;
    L5:
        r0 = zzar(r3);
        r1 = "user property";
        goto L7
    }

    @Override // com.google.android.gms.measurement.internal.zzhc
    protected final boolean zzf() {
        return true;
    }

    final int zzh(String r5) {
        if (zzab("event", r5) == true) goto L6;
        return 2;
    L6:
        if (zzZ("event", zzhf.zza, zzhf.zzb, r5) == true) goto L9;
        return 13;
    L9:
        this.zzs.zzf();
        if (zzY("event", 40, r5) == true) goto L12;
        return 2;
    L12:
        return 0;
    }

    final int zzi(String r4) {
        if (zzab("event param", r4) == true) goto L6;
        return 3;
    L6:
        if (zzZ("event param", null, null, r4) == true) goto L9;
        return 14;
    L9:
        this.zzs.zzf();
        if (zzY("event param", 40, r4) == true) goto L12;
        return 3;
    L12:
        return 0;
    }

    final int zzj(String r4) {
        if (zzac("event param", r4) == true) goto L6;
        return 3;
    L6:
        if (zzZ("event param", null, null, r4) == true) goto L9;
        return 14;
    L9:
        this.zzs.zzf();
        if (zzY("event param", 40, r4) == true) goto L12;
        return 3;
    L12:
        return 0;
    }

    final int zzl(String r5) {
        if (zzab("user property", r5) == true) goto L6;
        return 6;
    L6:
        if (zzZ("user property", zzhh.zza, null, r5) == true) goto L9;
        return 15;
    L9:
        this.zzs.zzf();
        if (zzY("user property", 24, r5) == true) goto L12;
        return 6;
    L12:
        return 0;
    }

    @EnsuresNonNull
    public final int zzm() {
        if (this.zzg != null) goto L6;
        this.zzg = Integer.valueOf(GoogleApiAvailabilityLight.getInstance().getApkVersion(this.zzs.zzav()) / 1000);
    L6:
        return this.zzg.intValue();
    }

    public final int zzo(int r3) {
        return GoogleApiAvailabilityLight.getInstance().isGooglePlayServicesAvailable(this.zzs.zzav(), 12451000);
    }

    public final long zzq() {
        long r0 = this.zze.get();
        AtomicLong r1 = this.zze;
        monitor-enter(r1);
        if (r0 != 0) goto L19;
        long r2 = new Random(System.nanoTime() ^ this.zzs.zzaw().currentTimeMillis()).nextLong();     // Catch: Throwable -> L8
        int r3 = this.zzf + 1;     // Catch: Throwable -> L8
        this.zzf = r3;     // Catch: Throwable -> L8
        long r4 = r2 + ((long) r3);     // Catch: Throwable -> L8
        monitor-exit(r1);     // Catch: Throwable -> L8
        return r4;
    L8:
        th = move-exception;
        throw th;
    L19:
        this.zze.compareAndSet(-1, 1);     // Catch: Throwable -> L14
        long r5 = this.zze.getAndIncrement();     // Catch: Throwable -> L14
        monitor-exit(r1);     // Catch: Throwable -> L14
        return r5;
    L14:
        th = move-exception;
        throw th;
    }

    public final long zzr(long r3, long r5) {
        return (r3 + (r5 * 60000)) / 86400000;
    }

    final Bundle zzs(Uri r13, boolean r14, boolean r15) {
        if (r13 != null) goto L85;
    L84:
        return null;
    L85:
    L82:
        e = move-exception;
        this.zzs.zzaz().zzk().zzb("Install referrer url isn't a hierarchical URI", e);
        goto L84
    L6:
        if (r13.isHierarchical() == false) goto L15;
        String r1 = r13.getQueryParameter("utm_campaign");     // Catch: UnsupportedOperationException -> L82
        String r5 = r13.getQueryParameter("utm_source");     // Catch: UnsupportedOperationException -> L82
        String r6 = r13.getQueryParameter("utm_medium");     // Catch: UnsupportedOperationException -> L82
        String r7 = r13.getQueryParameter("gclid");     // Catch: UnsupportedOperationException -> L82
        if (r14 == false) goto L10;
        String r8 = r13.getQueryParameter("utm_id");     // Catch: UnsupportedOperationException -> L82
        String r9 = r13.getQueryParameter("dclid");     // Catch: UnsupportedOperationException -> L82
    L11:
        if (r15 == false) goto L14;
        String r10 = r13.getQueryParameter("srsltid");     // Catch: UnsupportedOperationException -> L82
    L17:
        if (TextUtils.isEmpty(r1) == true) goto L19;
    L34:
        Bundle r0 = new Bundle();
        if (TextUtils.isEmpty(r1) == true) goto L38;
        r0.putString("campaign", r1);
    L38:
        if (TextUtils.isEmpty(r5) == true) goto L41;
        r0.putString("source", r5);
    L41:
        if (TextUtils.isEmpty(r6) == true) goto L44;
        r0.putString("medium", r6);
    L44:
        if (TextUtils.isEmpty(r7) == true) goto L46;
        r0.putString("gclid", r7);
    L46:
        String r2 = r13.getQueryParameter("utm_term");
        if (TextUtils.isEmpty(r2) == true) goto L49;
        r0.putString("term", r2);
    L49:
        String r3 = r13.getQueryParameter("utm_content");
        if (TextUtils.isEmpty(r3) == true) goto L52;
        r0.putString(RemoteMessageConst.Notification.CONTENT, r3);
    L52:
        String r4 = r13.getQueryParameter("aclid");
        if (TextUtils.isEmpty(r4) == true) goto L55;
        r0.putString("aclid", r4);
    L55:
        String r11 = r13.getQueryParameter("cp1");
        if (TextUtils.isEmpty(r11) == true) goto L58;
        r0.putString("cp1", r11);
    L58:
        String r12 = r13.getQueryParameter("anid");
        if (TextUtils.isEmpty(r12) == true) goto L61;
        r0.putString("anid", r12);
    L61:
        if (r14 == true) goto L63;
    L77:
        if (r15 == true) goto L79;
    L81:
        return r0;
    L79:
        if (TextUtils.isEmpty(r10) == true) goto L81;
        r0.putString("srsltid", r10);
        goto L81
    L63:
        if (TextUtils.isEmpty(r8) == true) goto L66;
        r0.putString("campaign_id", r8);
    L66:
        if (TextUtils.isEmpty(r9) == true) goto L68;
        r0.putString("dclid", r9);
    L68:
        String r16 = r13.getQueryParameter("utm_source_platform");
        if (TextUtils.isEmpty(r16) == true) goto L71;
        r0.putString("source_platform", r16);
    L71:
        String r17 = r13.getQueryParameter("utm_creative_format");
        if (TextUtils.isEmpty(r17) == true) goto L74;
        r0.putString("creative_format", r17);
    L74:
        String r18 = r13.getQueryParameter("utm_marketing_tactic");
        if (TextUtils.isEmpty(r18) == true) goto L77;
        r0.putString("marketing_tactic", r18);
        goto L77
    L19:
        if (TextUtils.isEmpty(r5) == false) goto L34;
        if (TextUtils.isEmpty(r6) == false) goto L34;
        if (TextUtils.isEmpty(r7) == false) goto L34;
        if (r14 == true) goto L26;
    L29:
        if (r15 == true) goto L31;
    L33:
        return null;
    L31:
        if (TextUtils.isEmpty(r10) == true) goto L33;
    L26:
        if (TextUtils.isEmpty(r8) == false) goto L34;
        if (TextUtils.isEmpty(r9) == false) goto L34;
    L14:
        r10 = null;
        goto L17
    L10:
        r8 = null;
        r9 = null;
        goto L11
    L15:
        r1 = null;
        r5 = null;
        r6 = null;
        r7 = null;
        r8 = null;
        r9 = null;
        r10 = null;
        goto L17
    }

    final Bundle zzt(Bundle r6) {
        Bundle r0 = new Bundle();
        if (r6 == null) goto L11;
        Iterator<String> r1 = r6.keySet().iterator();
    L6:
        if (r1.hasNext() == false) goto L11;
        String r2 = r1.next();
        Object r3 = zzA(r2, r6.get(r2));
        if (r3 == null) goto L9;
        zzO(r0, r2, r3);
        goto L6
    L9:
        this.zzs.zzaz().zzl().zzb("Param value can't be null", this.zzs.zzj().zze(r2));
    L11:
        return r0;
    }

    final Bundle zzy(String r21, String r22, Bundle r23, List r24, boolean r25) {
        boolean r13 = zzat(r22, zzhf.zzd);
        if (r23 == null) goto L45;
        Bundle r15 = new Bundle(r23);
        int r8 = this.zzs.zzf().zzc();
        Iterator r16 = new TreeSet(r23.keySet()).iterator();
        int r18 = 0;
    L6:
        if (r16.hasNext() == false) goto L52;
        String r7 = (String) r16.next();
        if (r24 != null) goto L10;
    L13:
        if (r25 == true) goto L15;
        int r0 = zzj(r7);
    L16:
        if (r0 != 0) goto L18;
        r0 = zzi(r7);
    L18:
        int r2 = r0;
    L19:
        if (r2 != 0) goto L21;
        int r14 = r8;
        int r3 = zza(r21, r22, r7, r23.get(r7), r15, r24, r25, r13);
        if (r3 != 17) goto L28;
        zzJ(r15, 17, r7, r7, Boolean.FALSE);
    L36:
        String r6 = r7;
    L38:
        if (zzai(r6) == false) goto L43;
        int r1 = r18 + 1;
        if (r1 <= r14) goto L42;
        this.zzs.zzaz().zze().zzc("Event can't contain more than " + r14 + " params", this.zzs.zzj().zzd(r22), this.zzs.zzj().zzb(r23));
        zzap(r15, 5);
        r15.remove(r6);
    L42:
        r18 = r1;
    L43:
        r8 = r14;
        goto L6
    L28:
        if (r3 == 0) goto L36;
        r6 = r7;
        if ("_ev".equals(r6) == true) goto L38;
        if (r3 != 21) goto L34;
        String r4 = r22;
    L35:
        zzJ(r15, r3, r4, r6, r23.get(r6));
        r15.remove(r6);
        goto L43
    L34:
        r4 = r6;
        goto L35
    L21:
        if (r2 != 3) goto L23;
        String r5 = r7;
    L24:
        zzJ(r15, r2, r7, r7, r5);
        r15.remove(r7);
        r14 = r8;
        goto L43
    L23:
        r5 = null;
        goto L24
    L15:
        r0 = 0;
        goto L16
    L10:
        if (r24.contains(r7) == false) goto L13;
        r2 = 0;
        goto L19
    L52:
        return r15;
    L45:
        return null;
    }

    final zzav zzz(String r7, String r8, Bundle r9, String r10, long r11, boolean r13, boolean r14) {
        if (TextUtils.isEmpty(r8) == false) goto L7;
        return null;
    L7:
        if (zzh(r8) == 0) goto L9;
        this.zzs.zzaz().zzd().zzb("Invalid conditional property event name", this.zzs.zzj().zzf(r8));
        throw new IllegalArgumentException();
    L9:
        if (r9 == null) goto L11;
        Bundle r15 = new Bundle(r9);
    L12:
        r15.putString("_o", r10);
        Bundle r12 = zzy(r7, r8, r15, CollectionUtils.listOf("_o"), true);
        if (r13 == false) goto L15;
        r12 = zzt(r12);
    L15:
        Preconditions.checkNotNull(r12);
        return new zzav(r8, new zzat(r12), r10, r11);
    L11:
        r15 = new Bundle();
        goto L12
    }
}
