package com.google.android.gms.internal.ads;

import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.AudioProfile;
import androidx.annotation.DoNotInline;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
@RequiresApi
final class zzpm {
    @DoNotInline
    public static zzpp zza(AudioManager r7, zzk r8) {
        List<AudioProfile> r9 = r7.getDirectProfilesForAttributes(r8.zza().zza);
        HashMap r0 = new HashMap();
        int r6 = 0;
        r0.put(2, new HashSet(zzgea.zzf(new int[]{12})));
    L4:
        if (r6 >= r9.size()) goto L17;
        AudioProfile r1 = r9.get(r6);
        if (m1.a(r1) == 1) goto L16;
        int r2 = n1.a(r1);
        if (zzgd.zzK(r2) == false) goto L11;
    L12:
        Integer r3 = Integer.valueOf(r2);
        if (r0.containsKey(r3) == false) goto L15;
        Set r4 = (Set) r0.get(r3);
        r4.getClass();
        r4.addAll(zzgea.zzf(o1.a(r1)));
        goto L16
    L15:
        r0.put(r3, new HashSet(zzgea.zzf(o1.a(r1))));
        goto L16
    L11:
        if (zzpp.zzb.containsKey(Integer.valueOf(r2)) == true) goto L12;
    L16:
        r6 = r6 + 1;
        goto L4
    L17:
        zzgaz r10 = new zzgaz();
        Iterator r5 = r0.entrySet().iterator();
    L19:
        if (r5.hasNext() == false) goto L22;
        Map.Entry r11 = (Map.Entry) r5.next();
        r10.zzf(new zzpn(((Integer) r11.getKey()).intValue(), (Set) r11.getValue()));
        goto L19
    L22:
        return new zzpp(r10.zzi(), null);
    }

    @Nullable
    @DoNotInline
    public static zzpx zzb(AudioManager r1, zzk r2) {
        r1.getClass();
        List<AudioDeviceInfo> r3 = r1.getAudioDevicesForAttributes(r2.zza().zza);     // Catch: RuntimeException -> L11
        if (r3.isEmpty() == false) goto L8;
        return null;
    L8:
        return new zzpx(r3.get(0));
    L14:
        return null;
    }
}
