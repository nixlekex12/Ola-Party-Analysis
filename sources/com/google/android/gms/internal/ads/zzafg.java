package com.google.android.gms.internal.ads;

import android.util.Base64;
import androidx.annotation.Nullable;
import com.huawei.hms.framework.common.ContainerUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzafg {
    public static int zza(int r1) {
        int r0 = 0;
    L3:
        if (r1 <= 0) goto L5;
        r1 = r1 >>> 1;
        r0 = r0 + 1;
        goto L3
    L5:
        return r0;
    }

    @Nullable
    public static zzcd zzb(List r8) {
        ArrayList r0 = new ArrayList();
        int r2 = 0;
    L4:
        if (r2 >= r8.size()) goto L17;
        String r3 = (String) r8.get(r2);
        int r4 = zzgd.zza;
        String[] r5 = r3.split(ContainerUtils.KEY_VALUE_DELIMITER, 2);
        if (r5.length == 2) goto L9;
        zzfk.zzf("VorbisUtil", "Failed to parse Vorbis comment: ".concat(r3));
    L15:
        r2 = r2 + 1;
        goto L4
    L9:
        if (r5[0].equals("METADATA_BLOCK_PICTURE") == true) goto L22;
        r0.add(new zzaio(r5[0], r5[1]));
        goto L15
    L22:
        r0.add(zzagw.zzb(new zzfu(Base64.decode(r5[1], 0))));     // Catch: RuntimeException -> L12
    L12:
        e = move-exception;
        zzfk.zzg("VorbisUtil", "Failed to parse vorbis picture", e);
        goto L15
    L17:
        if (r0.isEmpty() == false) goto L21;
        return null;
    L21:
        return new zzcd(r0);
    }

    public static zzafd zzc(zzfu r8, boolean r9, boolean r10) throws zzch {
        int r0 = 0;
        if (r9 == false) goto L5;
        zzd(3, r8, false);
    L5:
        String r11 = r8.zzA((int) r8.zzs(), zzfxs.zzc);
        int r1 = r11.length();
        long r2 = r8.zzs();
        String[] r4 = new String[(int) r2];
        int r3 = r1 + 15;
    L7:
        if (r0 >= r2) goto L9;
        String r5 = r8.zzA((int) r8.zzs(), zzfxs.zzc);
        r4[r0] = r5;
        r3 = (r3 + 4) + r5.length();
        r0 = r0 + 1;
        goto L7
    L9:
        if (r10 == false) goto L16;
        if ((r8.zzm() & 1) != 0) goto L16;
        throw zzch.zza("framing bit expected to be set", null);
    L16:
        return new zzafd(r11, r4, r3 + 1);
    }

    public static boolean zzd(int r4, zzfu r5, boolean r6) throws zzch {
        if (r5.zzb() >= 7) goto L9;
        if (r6 == false) goto L7;
        return false;
    L7:
        throw zzch.zza("too short header: " + r5.zzb(), null);
    L9:
        if (r5.zzm() == r4) goto L15;
        if (r6 == false) goto L13;
        return false;
    L13:
        throw zzch.zza("expected header type ".concat(String.valueOf(Integer.toHexString(r4))), null);
    L15:
        if (r5.zzm() == 118) goto L17;
    L29:
        if (r6 == false) goto L32;
        return false;
    L32:
        throw zzch.zza("expected characters 'vorbis'", null);
    L17:
        if (r5.zzm() != 111) goto L29;
        if (r5.zzm() != 114) goto L29;
        if (r5.zzm() != 98) goto L29;
        if (r5.zzm() != 105) goto L29;
        if (r5.zzm() != 115) goto L29;
        return true;
    }
}
