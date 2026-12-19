package com.google.firebase.analytics.connector.internal;

import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.ArrayUtils;
import com.google.android.gms.measurement.internal.zzhe;
import com.google.android.gms.measurement.internal.zzhf;
import com.google.android.gms.measurement.internal.zzhh;
import com.google.android.gms.measurement.internal.zzit;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class zzc {
    private static final Set zza = null;
    private static final List zzb = null;
    private static final List zzc = null;
    private static final List zzd = null;
    private static final List zze = null;
    private static final List zzf = null;

    static {
        zza = new HashSet(Arrays.asList(new String[]{"_in", "_xa", "_xu", "_aq", "_aa", "_ai", "_ac", "campaign_details", "_ug", "_iapx", "_exp_set", "_exp_clear", "_exp_activate", "_exp_timeout", "_exp_expire"}));
        zzb = Arrays.asList(new String[]{"_e", "_f", "_iap", "_s", "_au", "_ui", "_cd"});
        zzc = Arrays.asList(new String[]{"auto", "app", "am"});
        zzd = Arrays.asList(new String[]{"_r", "_dbg"});
        zze = Arrays.asList((String[]) ArrayUtils.concat(new String[][]{zzhh.zza, zzhh.zzb}));
        zzf = Arrays.asList(new String[]{"^_ltv_[A-Z]{3}$", "^_cc[1-5]{1}$"});
    }

    public static Bundle zza(AnalyticsConnector.ConditionalUserProperty r4) {
        Bundle r0 = new Bundle();
        String r1 = r4.origin;
        if (r1 == null) goto L5;
        r0.putString("origin", r1);
    L5:
        String r2 = r4.name;
        if (r2 == null) goto L8;
        r0.putString("name", r2);
    L8:
        Object r3 = r4.value;
        if (r3 == null) goto L11;
        zzhe.zzb(r0, r3);
    L11:
        String r5 = r4.triggerEventName;
        if (r5 == null) goto L14;
        r0.putString("trigger_event_name", r5);
    L14:
        r0.putLong("trigger_timeout", r4.triggerTimeout);
        String r6 = r4.timedOutEventName;
        if (r6 == null) goto L17;
        r0.putString("timed_out_event_name", r6);
    L17:
        Bundle r7 = r4.timedOutEventParams;
        if (r7 == null) goto L20;
        r0.putBundle("timed_out_event_params", r7);
    L20:
        String r8 = r4.triggeredEventName;
        if (r8 == null) goto L23;
        r0.putString("triggered_event_name", r8);
    L23:
        Bundle r9 = r4.triggeredEventParams;
        if (r9 == null) goto L26;
        r0.putBundle("triggered_event_params", r9);
    L26:
        r0.putLong("time_to_live", r4.timeToLive);
        String r10 = r4.expiredEventName;
        if (r10 == null) goto L29;
        r0.putString("expired_event_name", r10);
    L29:
        Bundle r11 = r4.expiredEventParams;
        if (r11 == null) goto L32;
        r0.putBundle("expired_event_params", r11);
    L32:
        r0.putLong("creation_timestamp", r4.creationTimestamp);
        r0.putBoolean("active", r4.active);
        r0.putLong("triggered_timestamp", r4.triggeredTimestamp);
        return r0;
    }

    public static AnalyticsConnector.ConditionalUserProperty zzb(Bundle r7) {
        Preconditions.checkNotNull(r7);
        AnalyticsConnector.ConditionalUserProperty r2 = new AnalyticsConnector.ConditionalUserProperty();
        r2.origin = (String) Preconditions.checkNotNull((String) zzhe.zza(r7, "origin", String.class, null));
        r2.name = (String) Preconditions.checkNotNull((String) zzhe.zza(r7, "name", String.class, null));
        r2.value = zzhe.zza(r7, "value", Object.class, null);
        r2.triggerEventName = (String) zzhe.zza(r7, "trigger_event_name", String.class, null);
        r2.triggerTimeout = ((Long) zzhe.zza(r7, "trigger_timeout", Long.class, 0L)).longValue();
        r2.timedOutEventName = (String) zzhe.zza(r7, "timed_out_event_name", String.class, null);
        r2.timedOutEventParams = (Bundle) zzhe.zza(r7, "timed_out_event_params", Bundle.class, null);
        r2.triggeredEventName = (String) zzhe.zza(r7, "triggered_event_name", String.class, null);
        r2.triggeredEventParams = (Bundle) zzhe.zza(r7, "triggered_event_params", Bundle.class, null);
        r2.timeToLive = ((Long) zzhe.zza(r7, "time_to_live", Long.class, 0L)).longValue();
        r2.expiredEventName = (String) zzhe.zza(r7, "expired_event_name", String.class, null);
        r2.expiredEventParams = (Bundle) zzhe.zza(r7, "expired_event_params", Bundle.class, null);
        r2.active = ((Boolean) zzhe.zza(r7, "active", Boolean.class, Boolean.FALSE)).booleanValue();
        r2.creationTimestamp = ((Long) zzhe.zza(r7, "creation_timestamp", Long.class, 0L)).longValue();
        r2.triggeredTimestamp = ((Long) zzhe.zza(r7, "triggered_timestamp", Long.class, 0L)).longValue();
        return r2;
    }

    public static String zzc(String r1) {
        String r0 = zzhf.zza(r1);
        if (r0 == null) goto L5;
        return r0;
    L5:
        return r1;
    }

    public static String zzd(String r1) {
        String r0 = zzhf.zzb(r1);
        if (r0 == null) goto L5;
        return r0;
    L5:
        return r1;
    }

    public static void zze(String r1, String r2, Bundle r3) {
        if ("clx".equals(r1) == true) goto L5;
        return;
    L5:
        if ("_ae".equals(r2) == false) goto L9;
        r3.putLong("_r", 1);
        return;
    }

    public static boolean zzf(String r6) {
        if (r6 != null) goto L6;
        return false;
    L6:
        if (r6.length() != 0) goto L8;
        return false;
    L8:
        int r1 = r6.codePointAt(0);
        if (Character.isLetter(r1) == true) goto L13;
        if (r1 == 95) goto L13;
        return false;
    L13:
        int r2 = r6.length();
        int r3 = Character.charCount(r1);
    L14:
        if (r3 >= r2) goto L22;
        int r4 = r6.codePointAt(r3);
        if (r4 == 95) goto L21;
        if (Character.isLetterOrDigit(r4) == true) goto L21;
        return false;
    L21:
        r3 = r3 + Character.charCount(r4);
        goto L14
    L22:
        return true;
    }

    public static boolean zzg(String r5) {
        if (r5 != null) goto L6;
        return false;
    L6:
        if (r5.length() != 0) goto L8;
        return false;
    L8:
        int r1 = r5.codePointAt(0);
        if (Character.isLetter(r1) == true) goto L11;
        return false;
    L11:
        int r2 = r5.length();
        int r3 = Character.charCount(r1);
    L12:
        if (r3 >= r2) goto L20;
        int r4 = r5.codePointAt(r3);
        if (r4 == 95) goto L19;
        if (Character.isLetterOrDigit(r4) == true) goto L19;
        return false;
    L19:
        r3 = r3 + Character.charCount(r4);
        goto L12
    L20:
        return true;
    }

    public static boolean zzh(String r4, String r5, Bundle r6) {
        if ("_cmp".equals(r5) == true) goto L6;
        return true;
    L6:
        if (zzl(r4) == true) goto L8;
        return false;
    L8:
        if (r6 != null) goto L10;
        return false;
    L10:
        Iterator r7 = zzd.iterator();
    L12:
        if (r7.hasNext() == false) goto L16;
        if (r6.containsKey((String) r7.next()) == false) goto L12;
        return false;
    L16:
        int r8 = r4.hashCode();
        if (r8 == 101200) goto L30;
        if (r8 == 101230) goto L27;
        if (r8 == 3142703) goto L24;
    L32:
        byte r9 = -1;
    L34:
        if (r9 == 0) goto L42;
        if (r9 == 1) goto L41;
        if (r9 == 2) goto L38;
        return false;
    L38:
        String r10 = "fiam_integration";
    L39:
        r6.putString("_cis", r10);
        return true;
    L41:
        r10 = "fdl_integration";
        goto L39
    L42:
        r10 = "fcm_integration";
        goto L39
    L24:
        if (r4.equals("fiam") == false) goto L32;
        r9 = 2;
        goto L34
    L27:
        if (r4.equals("fdl") == false) goto L32;
        r9 = 1;
        goto L34
    L30:
        if (r4.equals("fcm") == false) goto L32;
        r9 = 0;
        goto L34
    }

    public static boolean zzi(AnalyticsConnector.ConditionalUserProperty r4) {
        if (r4 != null) goto L5;
        return false;
    L5:
        String r1 = r4.origin;
        if (r1 != null) goto L8;
    L50:
        return false;
    L8:
        if (r1.isEmpty() == true) goto L50;
        Object r2 = r4.value;
        if (r2 == null) goto L17;
        if (zzit.zza(r2) != null) goto L17;
        return false;
    L17:
        if (zzl(r1) == true) goto L20;
        return false;
    L20:
        if (zzm(r1, r4.name) == true) goto L22;
        return false;
    L22:
        String r3 = r4.expiredEventName;
        if (r3 != null) goto L25;
    L31:
        String r5 = r4.triggeredEventName;
        if (r5 != null) goto L34;
    L40:
        String r6 = r4.timedOutEventName;
        if (r6 != null) goto L43;
        return true;
    L43:
        if (zzj(r6, r4.timedOutEventParams) == true) goto L46;
        return false;
    L46:
        if (zzh(r1, r4.timedOutEventName, r4.timedOutEventParams) == true) goto L51;
        return false;
    L51:
        return true;
    L34:
        if (zzj(r5, r4.triggeredEventParams) == true) goto L37;
        return false;
    L37:
        if (zzh(r1, r4.triggeredEventName, r4.triggeredEventParams) == true) goto L40;
        return false;
    L25:
        if (zzj(r3, r4.expiredEventParams) == true) goto L28;
        return false;
    L28:
        if (zzh(r1, r4.expiredEventName, r4.expiredEventParams) == true) goto L31;
        return false;
    }

    public static boolean zzj(String r2, Bundle r3) {
        if (zzb.contains(r2) == false) goto L5;
        return false;
    L5:
        if (r3 == null) goto L12;
        Iterator r4 = zzd.iterator();
    L8:
        if (r4.hasNext() == false) goto L17;
        if (r3.containsKey((String) r4.next()) == false) goto L8;
        return false;
    L17:
        return true;
    L12:
        return true;
    }

    public static boolean zzk(String r1) {
        if (zza.contains(r1) == true) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean zzl(String r1) {
        if (zzc.contains(r1) == true) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean zzm(String r4, String r5) {
        if ("_ce1".equals(r5) == true) goto L27;
        if ("_ce2".equals(r5) == true) goto L27;
        if ("_ln".equals(r5) == false) goto L17;
        if (r4.equals("fcm") == false) goto L12;
    L15:
        return true;
    L12:
        if (r4.equals("fiam") == true) goto L15;
        return false;
    L17:
        if (zze.contains(r5) == false) goto L19;
        return false;
    L19:
        Iterator r6 = zzf.iterator();
    L21:
        if (r6.hasNext() == false) goto L25;
        if (r5.matches((String) r6.next()) == false) goto L21;
        return false;
    L25:
        return true;
    L27:
        if (r4.equals("fcm") == false) goto L29;
    L32:
        return true;
    L29:
        if (r4.equals("frc") == true) goto L32;
        return false;
    }
}
