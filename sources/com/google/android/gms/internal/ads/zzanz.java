package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
public final class zzanz implements zzapn {
    private final List zza;

    public zzanz() {
        this(0);
    }

    public zzanz(int r1) {
        this.zza = zzgbc.zzm();
    }

    public zzanz(int r1, List r2) {
        this.zza = r2;
    }

    private final zzapd zzb(zzapm r2) {
        return new zzapd(zzd(r2));
    }

    private final zzapr zzc(zzapm r2) {
        return new zzapr(zzd(r2));
    }

    private final List zzd(zzapm r12) {
        zzfu r0 = new zzfu(r12.zze);
        List r13 = this.zza;
    L4:
        if (r0.zzb() <= 0) goto L26;
        int r1 = r0.zzm();
        int r3 = r0.zzd() + r0.zzm();
        if (r1 != 134) goto L25;
        r13 = new ArrayList();
        int r2 = r0.zzm() & 31;
        int r4 = 0;
    L8:
        if (r4 >= r2) goto L25;
        String r5 = r0.zzA(3, zzfxs.zzc);
        int r6 = r0.zzm();
        if ((r6 & TJ.FLAG_FORCESSE3) == 0) goto L12;
        boolean r7 = true;
    L13:
        if (r7 == false) goto L15;
        int r8 = r6 & 63;
        String r9 = "application/cea-708";
    L16:
        byte r10 = (byte) r0.zzm();
        r0.zzL(1);
        if (r7 == false) goto L23;
        int r11 = r10 & 64;
        int r14 = zzes.zza;
        if (r11 == 0) goto L21;
        byte[] r15 = {1};
    L22:
        List r16 = Collections.singletonList(r15);
    L24:
        zzal r17 = new zzal();
        r17.zzX(r9);
        r17.zzO(r5);
        r17.zzw(r8);
        r17.zzL(r16);
        r13.add(r17.zzad());
        r4 = r4 + 1;
        goto L8
    L21:
        r15 = new byte[]{0};
        goto L22
    L23:
        r16 = null;
        goto L24
    L15:
        r9 = "application/cea-608";
        r8 = 1;
        goto L16
    L12:
        r7 = false;
    L25:
        r0.zzK(r3);
        goto L4
    L26:
        return r13;
    }

    @Override // com.google.android.gms.internal.ads.zzapn
    @Nullable
    public final zzapp zza(int r4, zzapm r5) {
        if (r4 == 2) goto L61;
        if (r4 == 3) goto L59;
        if (r4 == 4) goto L59;
        if (r4 == 21) goto L57;
        if (r4 == 27) goto L55;
        if (r4 == 36) goto L53;
        if (r4 == 89) goto L51;
        if (r4 == 172) goto L49;
        if (r4 == 257) goto L47;
        if (r4 == 128) goto L61;
        if (r4 == 129) goto L45;
        if (r4 == 138) goto L43;
        if (r4 == 139) goto L41;
        switch(r4) {
            case 15: goto L39;
            case 16: goto L37;
            case 17: goto L35;
            default: goto L29;
        };
    L29:
        switch(r4) {
            case 134: goto L33;
            case 135: goto L45;
            case 136: goto L43;
            default: goto L30;
        };
    L30:
        return null;
    L33:
        return new zzapc(new zzaos("application/x-scte35"));
    L35:
        return new zzaot(new zzaop(r5.zzb, r5.zza()));
    L37:
        return new zzaot(new zzaoh(zzc(r5)));
    L39:
        return new zzaot(new zzany(false, r5.zzb, r5.zza()));
    L41:
        return new zzaot(new zzaoa(r5.zzb, r5.zza(), 5408));
    L43:
        return new zzaot(new zzaoa(r5.zzb, r5.zza(), 4096));
    L45:
        return new zzaot(new zzans(r5.zzb, r5.zza()));
    L47:
        return new zzapc(new zzaos("application/vnd.dvb.ait"));
    L49:
        return new zzaot(new zzanv(r5.zzb, r5.zza()));
    L51:
        return new zzaot(new zzaob(r5.zzd));
    L53:
        return new zzaot(new zzaon(zzb(r5)));
    L55:
        return new zzaot(new zzaol(zzb(r5), false, false));
    L57:
        return new zzaot(new zzaoo());
    L59:
        return new zzaot(new zzaoq(r5.zzb, r5.zza()));
    L61:
        return new zzaot(new zzaoe(zzc(r5)));
    }
}
