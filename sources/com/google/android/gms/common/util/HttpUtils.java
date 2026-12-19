package com.google.android.gms.common.util;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.internal.common.zzo;
import com.google.android.gms.internal.common.zzx;
import java.net.URI;
import java.net.URLDecoder;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class HttpUtils {
    private static final Pattern zza = null;
    private static final Pattern zzb = null;
    private static final Pattern zzc = null;

    static {
        zza = Pattern.compile("^(25[0-5]|2[0-4]\\d|[0-1]?\\d?\\d)(\\.(25[0-5]|2[0-4]\\d|[0-1]?\\d?\\d)){3}$");
        zzb = Pattern.compile("^(?:[0-9a-fA-F]{1,4}:){7}[0-9a-fA-F]{1,4}$");
        zzc = Pattern.compile("^((?:[0-9A-Fa-f]{1,4}(?::[0-9A-Fa-f]{1,4})*)?)::((?:[0-9A-Fa-f]{1,4}(?::[0-9A-Fa-f]{1,4})*)?)$");
    }

    private HttpUtils() {
    }

    @NonNull
    @KeepForSdk
    public static Map<String, String> parse(@NonNull URI r6, @NonNull String r7) {
        Map<String, String> r0 = Collections.emptyMap();
        String r8 = r6.getRawQuery();
        if (r8 != null) goto L5;
    L20:
        return r0;
    L5:
        if (r8.length() <= 0) goto L20;
        r0 = new HashMap();
        zzx r1 = zzx.zzc(zzo.zzb('='));
        Iterator r9 = zzx.zzc(zzo.zzb('&')).zzb().zzd(r8).iterator();
    L8:
        if (r9.hasNext() == false) goto L20;
        List r2 = r1.zzf((String) r9.next());
        if (r2.isEmpty() == true) goto L19;
        if (r2.size() > 2) goto L19;
        String r3 = zza((String) r2.get(0), r7);
        if (r2.size() != 2) goto L16;
        String r4 = zza((String) r2.get(1), r7);
    L17:
        r0.put(r3, r4);
        goto L8
    L16:
        r4 = null;
    L19:
        throw new IllegalArgumentException("bad parameter");
    }

    private static String zza(String r0, String r1) {
        if (r1 != null) goto L9;
        r1 = "ISO-8859-1";
    L9:
        return URLDecoder.decode(r0, r1);
    L6:
        e = move-exception;
        throw new IllegalArgumentException(e);
    }
}
