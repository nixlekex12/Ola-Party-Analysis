package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class zzalo implements zzalt {
    public zzalo() {
    }

    @Override // com.google.android.gms.internal.ads.zzalt
    public final int zza(zzan r4) {
        String r5 = r4.zzn;
        if (r5 == null) goto L40;
        switch(r5.hashCode()) {
            case -1351681404: goto L29;
            case -1248334819: goto L26;
            case -1026075066: goto L23;
            case -1004728940: goto L20;
            case 691401887: goto L17;
            case 822864842: goto L14;
            case 1668750253: goto L11;
            case 1693976202: goto L8;
            default: goto L31;
        };
    L31:
        byte r0 = -1;
    L32:
        switch(r0) {
            case 0: goto L38;
            case 1: goto L38;
            case 2: goto L37;
            case 3: goto L36;
            case 4: goto L35;
            case 5: goto L35;
            case 6: goto L35;
            case 7: goto L34;
            default: goto L40;
        };
    L34:
        return 1;
    L35:
        return 2;
    L36:
        return 1;
    L37:
        return 2;
    L38:
        return 1;
    L8:
        if (r5.equals("application/ttml+xml") == false) goto L31;
        r0 = 7;
        goto L32
    L11:
        if (r5.equals("application/x-subrip") == false) goto L31;
        r0 = 3;
        goto L32
    L14:
        if (r5.equals("text/x-ssa") == false) goto L31;
        r0 = 0;
        goto L32
    L17:
        if (r5.equals("application/x-quicktime-tx3g") == false) goto L31;
        r0 = 4;
        goto L32
    L20:
        if (r5.equals("text/vtt") == false) goto L31;
        r0 = 1;
        goto L32
    L23:
        if (r5.equals("application/x-mp4-vtt") == false) goto L31;
        r0 = 2;
        goto L32
    L26:
        if (r5.equals("application/pgs") == false) goto L31;
        r0 = 5;
        goto L32
    L29:
        if (r5.equals("application/dvbsubs") == false) goto L31;
        r0 = 6;
    L40:
        throw new IllegalArgumentException("Unsupported MIME type: ".concat(String.valueOf(r5)));
    }

    @Override // com.google.android.gms.internal.ads.zzalt
    public final zzalv zzb(zzan r3) {
        String r0 = r3.zzn;
        if (r0 == null) goto L51;
        switch(r0.hashCode()) {
            case -1351681404: goto L29;
            case -1248334819: goto L26;
            case -1026075066: goto L23;
            case -1004728940: goto L20;
            case 691401887: goto L17;
            case 822864842: goto L14;
            case 1668750253: goto L11;
            case 1693976202: goto L8;
            default: goto L31;
        };
    L31:
        byte r1 = -1;
    L32:
        switch(r1) {
            case 0: goto L49;
            case 1: goto L47;
            case 2: goto L45;
            case 3: goto L43;
            case 4: goto L41;
            case 5: goto L39;
            case 6: goto L37;
            case 7: goto L35;
            default: goto L51;
        };
    L35:
        return new zzamv();
    L37:
        return new zzamh(r3.zzp);
    L39:
        return new zzamj();
    L41:
        return new zzana(r3.zzp);
    L43:
        return new zzamp();
    L45:
        return new zzanb();
    L47:
        return new zzanm();
    L49:
        return new zzaml(r3.zzp);
    L8:
        if (r0.equals("application/ttml+xml") == false) goto L31;
        r1 = 7;
        goto L32
    L11:
        if (r0.equals("application/x-subrip") == false) goto L31;
        r1 = 3;
        goto L32
    L14:
        if (r0.equals("text/x-ssa") == false) goto L31;
        r1 = 0;
        goto L32
    L17:
        if (r0.equals("application/x-quicktime-tx3g") == false) goto L31;
        r1 = 4;
        goto L32
    L20:
        if (r0.equals("text/vtt") == false) goto L31;
        r1 = 1;
        goto L32
    L23:
        if (r0.equals("application/x-mp4-vtt") == false) goto L31;
        r1 = 2;
        goto L32
    L26:
        if (r0.equals("application/pgs") == false) goto L31;
        r1 = 5;
        goto L32
    L29:
        if (r0.equals("application/dvbsubs") == false) goto L31;
        r1 = 6;
    L51:
        throw new IllegalArgumentException("Unsupported MIME type: ".concat(String.valueOf(r0)));
    }

    @Override // com.google.android.gms.internal.ads.zzalt
    public final boolean zzc(zzan r2) {
        String r3 = r2.zzn;
        if (Objects.equals(r3, "text/x-ssa") == false) goto L5;
        return true;
    L5:
        if (Objects.equals(r3, "text/vtt") == false) goto L7;
        return true;
    L7:
        if (Objects.equals(r3, "application/x-mp4-vtt") == false) goto L9;
        return true;
    L9:
        if (Objects.equals(r3, "application/x-subrip") == false) goto L11;
        return true;
    L11:
        if (Objects.equals(r3, "application/x-quicktime-tx3g") == false) goto L13;
        return true;
    L13:
        if (Objects.equals(r3, "application/pgs") == false) goto L15;
        return true;
    L15:
        if (Objects.equals(r3, "application/dvbsubs") == false) goto L17;
        return true;
    L17:
        if (Objects.equals(r3, "application/ttml+xml") == true) goto L29;
        return false;
    L29:
        return true;
    }
}
