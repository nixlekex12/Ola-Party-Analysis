package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzahz extends zzahr {
    public static final Parcelable.Creator<zzahz> CREATOR = null;

    @Nullable
    public final String zza;

    @Deprecated
    public final String zzb;
    public final zzgbc zzc;

    static {
        CREATOR = new zzahy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public zzahz(String r1, @Nullable String r2, List r3) {
        super(r1);
        zzeq.zzd(!r3.isEmpty());
        this.zza = r2;
        zzgbc r4 = zzgbc.zzk(r3);
        this.zzc = r4;
        this.zzb = (String) r4.get(0);
    }

    private static List zzb(String r7) {
        ArrayList r0 = new ArrayList();
        if (r7.length() < 10) goto L8;
        r0.add(Integer.valueOf(Integer.parseInt(r7.substring(0, 4))));     // Catch: NumberFormatException -> L15
        r0.add(Integer.valueOf(Integer.parseInt(r7.substring(5, 7))));     // Catch: NumberFormatException -> L15
        int r8 = Integer.parseInt(r7.substring(8, 10));     // Catch: NumberFormatException -> L15
    L6:
        r0.add(Integer.valueOf(r8));     // Catch: NumberFormatException -> L15
    L14:
        return r0;
    L8:
        if (r7.length() < 7) goto L11;
        r0.add(Integer.valueOf(Integer.parseInt(r7.substring(0, 4))));     // Catch: NumberFormatException -> L15
        r8 = Integer.parseInt(r7.substring(5, 7));     // Catch: NumberFormatException -> L15
        goto L6
    L11:
        if (r7.length() < 4) goto L14;
        r8 = Integer.parseInt(r7.substring(0, 4));     // Catch: NumberFormatException -> L15
    L16:
        return new ArrayList();
    }

    public final boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L17:
        return false;
    L8:
        if (zzahz.class != r5.getClass()) goto L17;
        zzahz r6 = (zzahz) r5;
        if (zzgd.zzG(this.zzf, r6.zzf) == false) goto L17;
        if (zzgd.zzG(this.zza, r6.zza) == false) goto L17;
        if (this.zzc.equals(r6.zzc) == false) goto L17;
        return true;
    }

    public final int hashCode() {
        int r0 = this.zzf.hashCode() + 527;
        String r1 = this.zza;
        if (r1 == null) goto L5;
        int r2 = r1.hashCode();
    L7:
        return (((r0 * 31) + r2) * 31) + this.zzc.hashCode();
    L5:
        r2 = 0;
        goto L7
    }

    @Override // com.google.android.gms.internal.ads.zzahr
    public final String toString() {
        return this.zzf + ": description=" + this.zza + ": values=" + String.valueOf(this.zzc);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r2, int r3) {
        r2.writeString(this.zzf);
        r2.writeString(this.zza);
        r2.writeStringArray((String[]) this.zzc.toArray(new String[0]));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzahr, com.google.android.gms.internal.ads.zzcc
    public final void zza(zzby r9) {
        String r0 = this.zzf;
        switch(r0.hashCode()) {
            case 82815: goto L69;
            case 82878: goto L66;
            case 82897: goto L63;
            case 83253: goto L60;
            case 83254: goto L57;
            case 83255: goto L54;
            case 83341: goto L51;
            case 83378: goto L48;
            case 83536: goto L45;
            case 83552: goto L42;
            case 2567331: goto L39;
            case 2569357: goto L36;
            case 2569891: goto L33;
            case 2570401: goto L30;
            case 2570410: goto L27;
            case 2571565: goto L24;
            case 2575251: goto L21;
            case 2581512: goto L18;
            case 2581513: goto L15;
            case 2581514: goto L12;
            case 2583398: goto L9;
            case 2590194: goto L6;
            default: goto L71;
        };
    L71:
        byte r1 = -1;
    L72:
        switch(r1) {
            case 0: goto L115;
            case 1: goto L115;
            case 2: goto L113;
            case 3: goto L113;
            case 4: goto L111;
            case 5: goto L111;
            case 6: goto L109;
            case 7: goto L109;
            case 8: goto L102;
            case 9: goto L102;
            case 10: goto L122;
            case 11: goto L122;
            case 12: goto L124;
            case 13: goto L124;
            case 14: goto L89;
            case 15: goto L80;
            case 16: goto L78;
            case 17: goto L78;
            case 18: goto L76;
            case 19: goto L76;
            case 20: goto L74;
            case 21: goto L74;
            default: goto L129;
        };
    L74:
        r9.zzt((CharSequence) this.zzc.get(0));
        return;
    L76:
        r9.zzg((CharSequence) this.zzc.get(0));
        return;
    L78:
        r9.zzf((CharSequence) this.zzc.get(0));
        return;
    L80:
        List r2 = zzb((String) this.zzc.get(0));
        int r3 = r2.size();
        if (r3 == 1) goto L87;
        if (r3 == 2) goto L86;
        if (r3 != 3) goto L130;
        r9.zzm((Integer) r2.get(2));
        goto L86
    L130:
        return;
    L86:
        r9.zzn((Integer) r2.get(1));
    L87:
        r9.zzo((Integer) r2.get(0));
        return;
    L89:
        List r4 = zzb((String) this.zzc.get(0));
        int r5 = r4.size();
        if (r5 == 1) goto L96;
        if (r5 == 2) goto L95;
        if (r5 != 3) goto L131;
        r9.zzj((Integer) r4.get(2));
        goto L95
    L131:
        return;
    L95:
        r9.zzk((Integer) r4.get(1));
    L96:
        r9.zzl((Integer) r4.get(0));
        return;
    L102:
        String r6 = (String) this.zzc.get(0);
        int r7 = zzgd.zza;
        String[] r8 = r6.split("/", -1);
        int r10 = Integer.parseInt(r8[0]);     // Catch: NumberFormatException -> L117
        if (r8.length <= 1) goto L106;
        Integer r11 = Integer.valueOf(Integer.parseInt(r8[1]));     // Catch: NumberFormatException -> L117
    L107:
        r9.zzs(Integer.valueOf(r10));     // Catch: NumberFormatException -> L117
        r9.zzr(r11);     // Catch: NumberFormatException -> L117
        return;
    L106:
        r11 = null;
    L128:
        return;
    L109:
        r9.zzd((CharSequence) this.zzc.get(0));
        return;
    L111:
        r9.zzc((CharSequence) this.zzc.get(0));
        return;
    L113:
        r9.zze((CharSequence) this.zzc.get(0));
        return;
    L115:
        r9.zzq((CharSequence) this.zzc.get(0));
        return;
    L122:
        r9.zzl(Integer.valueOf(Integer.parseInt((String) this.zzc.get(0))));     // Catch: NumberFormatException -> L119
        return;
    L127:
        return;
    L124:
        String r12 = (String) this.zzc.get(0);     // Catch: Throwable -> L118
        int r13 = Integer.parseInt(r12.substring(2, 4));     // Catch: Throwable -> L118
        int r14 = Integer.parseInt(r12.substring(0, 2));     // Catch: Throwable -> L118
        r9.zzk(Integer.valueOf(r13));     // Catch: Throwable -> L118
        r9.zzj(Integer.valueOf(r14));     // Catch: Throwable -> L118
        return;
    L126:
        return;
    L129:
        return;
    L6:
        if (r0.equals("TYER") == false) goto L71;
        r1 = 11;
        goto L72
    L9:
        if (r0.equals("TRCK") == false) goto L71;
        r1 = 9;
        goto L72
    L12:
        if (r0.equals("TPE3") == false) goto L71;
        r1 = 19;
        goto L72
    L15:
        if (r0.equals("TPE2") == false) goto L71;
        r1 = 5;
        goto L72
    L18:
        if (r0.equals("TPE1") == false) goto L71;
        r1 = 3;
        goto L72
    L21:
        if (r0.equals("TIT2") == false) goto L71;
        r1 = 1;
        goto L72
    L24:
        if (r0.equals("TEXT") == false) goto L71;
        r1 = 21;
        goto L72
    L27:
        if (r0.equals("TDRL") == false) goto L71;
        r1 = 15;
        goto L72
    L30:
        if (r0.equals("TDRC") == false) goto L71;
        r1 = 14;
        goto L72
    L33:
        if (r0.equals("TDAT") == false) goto L71;
        r1 = 13;
        goto L72
    L36:
        if (r0.equals("TCOM") == false) goto L71;
        r1 = 17;
        goto L72
    L39:
        if (r0.equals("TALB") == false) goto L71;
        r1 = 7;
        goto L72
    L42:
        if (r0.equals("TYE") == false) goto L71;
        r1 = 10;
        goto L72
    L45:
        if (r0.equals("TXT") == false) goto L71;
        r1 = 20;
        goto L72
    L48:
        if (r0.equals("TT2") == false) goto L71;
        r1 = 0;
        goto L72
    L51:
        if (r0.equals("TRK") == false) goto L71;
        r1 = 8;
        goto L72
    L54:
        if (r0.equals("TP3") == false) goto L71;
        r1 = 18;
        goto L72
    L57:
        if (r0.equals("TP2") == false) goto L71;
        r1 = 4;
        goto L72
    L60:
        if (r0.equals("TP1") == false) goto L71;
        r1 = 2;
        goto L72
    L63:
        if (r0.equals("TDA") == false) goto L71;
        r1 = 12;
        goto L72
    L66:
        if (r0.equals("TCM") == false) goto L71;
        r1 = 16;
        goto L72
    L69:
        if (r0.equals("TAL") == false) goto L71;
        r1 = 6;
        goto L72
    }
}
