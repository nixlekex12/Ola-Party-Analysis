package com.google.android.libraries.places.internal;

import android.text.TextUtils;
import com.google.android.libraries.places.api.model.TypeFilter;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzet extends zzfc {
    zzet(FindAutocompletePredictionsRequest r7, Locale r8, String r9, boolean r10, zzgx r11) {
        super(r7, r8, r9, false, r11);
    }

    @Override // com.google.android.libraries.places.internal.zzfc
    protected final String zze() {
        return "autocomplete/json";
    }

    @Override // com.google.android.libraries.places.internal.zzfc
    public final Map zzf() {
        HashMap r0 = new HashMap();
        FindAutocompletePredictionsRequest r1 = (FindAutocompletePredictionsRequest) zzb();
        TypeFilter r2 = r1.getTypeFilter();
        List<String> r3 = r1.getTypesFilter();
        String r4 = r1.getQuery();
        if (r4 != null) goto L5;
        String r5 = null;
    L6:
        zzfc.zzg(r0, "input", r5, null);
        if (r3.isEmpty() == true) goto L10;
        String r6 = TextUtils.join(HiAnalyticsConstant.REPORT_VAL_SEPARATOR, r3);
    L9:
        zzfc.zzg(r0, "types", r6, null);
        zzfc.zzg(r0, "sessiontoken", r1.getSessionToken(), null);
        zzfc.zzg(r0, "origin", zzfu.zzb(r1.getOrigin()), null);
        zzfc.zzg(r0, "locationbias", zzfu.zzc(r1.getLocationBias()), null);
        zzfc.zzg(r0, "locationrestriction", zzfu.zzd(r1.getLocationRestriction()), null);
        List<String> r7 = r1.getCountries();
        StringBuilder r8 = new StringBuilder();
        Iterator<String> r9 = r7.iterator();
    L15:
        if (r9.hasNext() == false) goto L26;
        String r10 = r9.next();
        if (TextUtils.isEmpty(r10) == false) goto L19;
        String r11 = null;
    L20:
        if (r11 == null) goto L15;
        if (r8.length() == 0) goto L24;
        r8.append('|');
    L24:
        r8.append(r11);
        goto L15
    L19:
        r11 = "country:".concat(String.valueOf(r10.toLowerCase(Locale.US)));
        goto L20
    L26:
        if (r8.length() != 0) goto L28;
        String r12 = null;
    L29:
        zzfc.zzg(r0, "components", r12, null);
        return r0;
    L28:
        r12 = r8.toString();
        goto L29
    L10:
        if (r2 == null) goto L12;
        r6 = zzfw.zza(r2);
        goto L9
    L12:
        r6 = null;
        goto L9
    L5:
        r5 = r4.replaceFirst("^\\s+", "").replaceFirst("\\s+$", " ");
        goto L6
    }
}
