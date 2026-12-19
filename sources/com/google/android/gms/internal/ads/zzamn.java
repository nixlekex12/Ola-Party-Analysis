package com.google.android.gms.internal.ads;

import android.graphics.PointF;
import androidx.annotation.Nullable;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
final class zzamn {
    private static final Pattern zzc = null;
    private static final Pattern zzd = null;
    private static final Pattern zze = null;
    private static final Pattern zzf = null;
    public final int zza;

    @Nullable
    public final PointF zzb;

    static {
        zzc = Pattern.compile("\\{([^}]*)\\}");
        Locale r4 = Locale.US;
        zzd = Pattern.compile(String.format(r4, "\\\\pos\\((%1$s),(%1$s)\\)", new Object[]{"\\s*\\d+(?:\\.\\d+)?\\s*"}));
        zze = Pattern.compile(String.format(r4, "\\\\move\\(%1$s,%1$s,(%1$s),(%1$s)(?:,%1$s,%1$s)?\\)", new Object[]{"\\s*\\d+(?:\\.\\d+)?\\s*"}));
        zzf = Pattern.compile("\\\\an(\\d+)");
    }

    private zzamn(int r1, @Nullable PointF r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    public static zzamn zza(String r12) {
        Matcher r13 = zzc.matcher(r12);
        PointF r3 = null;
        int r2 = -1;
    L4:
        if (r13.find() == false) goto L33;
        String r5 = r13.group(1);
        r5.getClass();
        Matcher r6 = zzd.matcher(r5);     // Catch: RuntimeException -> L34
        Matcher r7 = zze.matcher(r5);     // Catch: RuntimeException -> L34
        boolean r8 = r6.find();     // Catch: RuntimeException -> L34
        boolean r9 = r7.find();     // Catch: RuntimeException -> L34
        if (r8 == false) goto L11;
        if (r9 == false) goto L10;
        zzfk.zze("SsaStyle.Overrides", "Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override='" + r5 + "'");     // Catch: RuntimeException -> L34
    L10:
        String r10 = r6.group(1);     // Catch: RuntimeException -> L34
        String r11 = r6.group(2);     // Catch: RuntimeException -> L34
    L14:
        r10.getClass();
        float r14 = Float.parseFloat(r10.trim());     // Catch: RuntimeException -> L34
        r11.getClass();
        PointF r15 = new PointF(r14, Float.parseFloat(r11.trim()));     // Catch: RuntimeException -> L34
    L20:
        if (r15 == null) goto L37;
        r3 = r15;
        goto L37
    L11:
        if (r9 == false) goto L19;
        String r16 = r7.group(1);     // Catch: RuntimeException -> L34
        String r17 = r7.group(2);     // Catch: RuntimeException -> L34
        r10 = r16;
        r11 = r17;
        goto L14
    L19:
        r15 = null;
    L37:
        Matcher r18 = zzf.matcher(r5);     // Catch: RuntimeException -> L31
        if (r18.find() == false) goto L28;
        String r4 = r18.group(1);     // Catch: RuntimeException -> L31
        r4.getClass();
        int r19 = zzamo.zza(r4);     // Catch: RuntimeException -> L31
    L29:
        if (r19 == (-1)) goto L4;
        r2 = r19;
        goto L4
    L28:
        r19 = -1;
        goto L29
    L33:
        return new zzamn(r2, r3);
    }

    public static String zzb(String r1) {
        return zzc.matcher(r1).replaceAll("");
    }
}
