package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes3.dex */
public final class zzasb {
    public static long zza(String r5) {
        return zzd("EEE, dd MMM yyyy HH:mm:ss zzz").parse(r5).getTime();
    L4:
        e = move-exception;
        if ("0".equals(r5) == false) goto L8;
    L11:
        zzarq.zzd("Unable to parse dateStr: %s, falling back to 0", new Object[]{r5});
        return 0;
    L8:
        if ("-1".equals(r5) == true) goto L11;
        zzarq.zzc(e, "Unable to parse dateStr: %s, falling back to 0", new Object[]{r5});
        return 0;
    }

    @Nullable
    public static zzaqn zzb(zzara r20) {
        long r1 = System.currentTimeMillis();
        Map r3 = r20.zzc;
        if (r3 == null) goto L34;
        String r4 = (String) r3.get("Date");
        if (r4 == null) goto L8;
        long r7 = zza(r4);
    L9:
        String r5 = (String) r3.get("Cache-Control");
        int r10 = 0;
        if (r5 == null) goto L37;
        String[] r6 = r5.split(",", 0);
        int r11 = 0;
        long r12 = 0;
        long r14 = 0;
    L13:
        if (r10 >= r6.length) goto L36;
        String r9 = r6[r10].trim();
        if (r9.equals("no-cache") == true) goto L71;
        if (r9.equals("no-store") == true) goto L72;
        if (r9.startsWith("max-age=") == false) goto L24;
        r14 = Long.parseLong(r9.substring(8));     // Catch: Exception -> L61
    L33:
        r10 = r10 + 1;
        goto L13
    L24:
        if (r9.startsWith("stale-while-revalidate=") == false) goto L29;
        r12 = Long.parseLong(r9.substring(23));     // Catch: Exception -> L61
        goto L33
    L29:
        if (r9.equals("must-revalidate") == false) goto L31;
    L32:
        r11 = 1;
        goto L33
    L31:
        if (r9.equals("proxy-revalidate") == false) goto L33;
    L72:
        return null;
    L71:
        return null;
    L36:
        r10 = r11;
        boolean r13 = true;
    L38:
        String r8 = (String) r3.get("Expires");
        if (r8 == null) goto L41;
        long r15 = zza(r8);
    L42:
        String r16 = (String) r3.get("Last-Modified");
        if (r16 == null) goto L45;
        long r18 = zza(r16);
    L46:
        String r17 = (String) r3.get("ETag");
        if (r13 == false) goto L53;
        long r2 = r1 + (r14 * 1000);
        if (r10 == 0) goto L51;
        long r19 = r2;
    L52:
        long r21 = r19;
    L59:
        zzaqn r22 = new zzaqn();
        r22.zza = r20.zzb;
        r22.zzb = r17;
        r22.zzf = r2;
        r22.zze = r21;
        r22.zzc = r7;
        r22.zzd = r18;
        r22.zzg = r3;
        r22.zzh = r20.zzd;
        return r22;
    L51:
        Long.signum(r12);
        r19 = (r12 * 1000) + r2;
        goto L52
    L53:
        r21 = 0;
        if (r7 > 0) goto L56;
    L58:
        r2 = 0;
        goto L59
    L56:
        if (r15 < r7) goto L58;
        r2 = r1 + (r15 - r7);
        r21 = r2;
        goto L59
    L45:
        r18 = 0;
        goto L46
    L41:
        r15 = 0;
        goto L42
    L37:
        r13 = false;
        r12 = 0;
        r14 = 0;
        goto L38
    L8:
        r7 = 0;
        goto L9
    L34:
        return null;
    }

    static String zzc(long r2) {
        return zzd("EEE, dd MMM yyyy HH:mm:ss 'GMT'").format(new Date(r2));
    }

    private static SimpleDateFormat zzd(String r2) {
        SimpleDateFormat r0 = new SimpleDateFormat(r2, Locale.US);
        r0.setTimeZone(TimeZone.getTimeZone("GMT"));
        return r0;
    }
}
