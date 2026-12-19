package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.internal.measurement.zzpa;
import com.google.android.gms.internal.measurement.zzpp;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes3.dex */
public final class zzlk extends zzkw {
    zzlk(zzli r1) {
        super(r1);
    }

    @WorkerThread
    static final boolean zzA(zzav r0, zzp r1) {
        Preconditions.checkNotNull(r0);
        Preconditions.checkNotNull(r1);
        if (TextUtils.isEmpty(r1.zzb) == true) goto L5;
        return true;
    L5:
        if (TextUtils.isEmpty(r1.zzq) == false) goto L10;
        return false;
    L10:
        return true;
    }

    static final com.google.android.gms.internal.measurement.zzfw zzB(com.google.android.gms.internal.measurement.zzfs r2, String r3) {
        Iterator r4 = r2.zzi().iterator();
    L4:
        if (r4.hasNext() == false) goto L8;
        com.google.android.gms.internal.measurement.zzfw r0 = (com.google.android.gms.internal.measurement.zzfw) r4.next();
        if (r0.zzg().equals(r3) == false) goto L4;
        return r0;
    L8:
        return null;
    }

    static final Object zzC(com.google.android.gms.internal.measurement.zzfs r6, String r7) {
        com.google.android.gms.internal.measurement.zzfw r8 = zzB(r6, r7);
        if (r8 != null) goto L5;
        return null;
    L5:
        if (r8.zzy() == false) goto L9;
        return r8.zzh();
    L9:
        if (r8.zzw() == false) goto L13;
        return Long.valueOf(r8.zzd());
    L13:
        if (r8.zzu() == false) goto L17;
        return Double.valueOf(r8.zza());
    L17:
        if (r8.zzc() <= 0) goto L60;
        List r9 = r8.zzi();
        ArrayList r10 = new ArrayList();
        Iterator r11 = r9.iterator();
    L20:
        if (r11.hasNext() == false) goto L39;
        com.google.android.gms.internal.measurement.zzfw r0 = (com.google.android.gms.internal.measurement.zzfw) r11.next();
        if (r0 == null) goto L20;
        Bundle r1 = new Bundle();
        Iterator r2 = r0.zzi().iterator();
    L25:
        if (r2.hasNext() == false) goto L36;
        com.google.android.gms.internal.measurement.zzfw r3 = (com.google.android.gms.internal.measurement.zzfw) r2.next();
        if (r3.zzy() == true) goto L28;
        if (r3.zzw() == true) goto L31;
        if (r3.zzu() == false) goto L25;
        r1.putDouble(r3.zzg(), r3.zza());
        goto L25
    L31:
        r1.putLong(r3.zzg(), r3.zzd());
        goto L25
    L28:
        r1.putString(r3.zzg(), r3.zzh());
        goto L25
    L36:
        if (r1.isEmpty() == true) goto L20;
        r10.add(r1);
        goto L20
    L39:
        return (Bundle[]) r10.toArray(new Bundle[r10.size()]);
    L60:
        return null;
    }

    private final void zzD(StringBuilder r6, int r7, List r8) {
        if (r8 != null) goto L4;
        return;
    L4:
        int r9 = r7 + 1;
        Iterator r10 = r8.iterator();
    L6:
        if (r10.hasNext() == false) goto L28;
        com.google.android.gms.internal.measurement.zzfw r0 = (com.google.android.gms.internal.measurement.zzfw) r10.next();
        if (r0 == null) goto L6;
        zzF(r6, r9);
        r6.append("param {\n");
        Double r2 = null;
        if (r0.zzx() == false) goto L12;
        String r1 = this.zzs.zzj().zze(r0.zzg());
    L13:
        zzI(r6, r9, "name", r1);
        if (r0.zzy() == false) goto L16;
        String r3 = r0.zzh();
    L17:
        zzI(r6, r9, "string_value", r3);
        if (r0.zzw() == false) goto L20;
        Long r4 = Long.valueOf(r0.zzd());
    L21:
        zzI(r6, r9, "int_value", r4);
        if (r0.zzu() == false) goto L24;
        r2 = Double.valueOf(r0.zza());
    L24:
        zzI(r6, r9, "double_value", r2);
        if (r0.zzc() <= 0) goto L27;
        zzD(r6, r9, r0.zzi());
    L27:
        zzF(r6, r9);
        r6.append("}\n");
        goto L6
    L20:
        r4 = null;
        goto L21
    L16:
        r3 = null;
        goto L17
    L12:
        r1 = null;
        goto L13
    }

    private final void zzE(StringBuilder r6, int r7, com.google.android.gms.internal.measurement.zzel r8) {
        if (r8 != null) goto L4;
        return;
    L4:
        zzF(r6, r7);
        r6.append("filter {\n");
        if (r8.zzh() == false) goto L8;
        zzI(r6, r7, "complement", Boolean.valueOf(r8.zzg()));
    L8:
        if (r8.zzj() == false) goto L11;
        zzI(r6, r7, "param_name", this.zzs.zzj().zze(r8.zze()));
    L11:
        if (r8.zzk() == false) goto L42;
        int r0 = r7 + 1;
        com.google.android.gms.internal.measurement.zzex r2 = r8.zzd();
        if (r2 == null) goto L42;
        zzF(r6, r0);
        r6.append("string_filter {\n");
        if (r2.zzi() == false) goto L28;
        switch(r2.zzj()) {
            case 1: goto L25;
            case 2: goto L24;
            case 3: goto L23;
            case 4: goto L22;
            case 5: goto L21;
            case 6: goto L20;
            default: goto L19;
        };
    L19:
        String r3 = "IN_LIST";
    L26:
        zzI(r6, r0, "match_type", r3);
        goto L28
    L20:
        r3 = "EXACT";
        goto L26
    L21:
        r3 = "PARTIAL";
        goto L26
    L22:
        r3 = "ENDS_WITH";
        goto L26
    L23:
        r3 = "BEGINS_WITH";
        goto L26
    L24:
        r3 = "REGEXP";
        goto L26
    L25:
        r3 = "UNKNOWN_MATCH_TYPE";
    L28:
        if (r2.zzh() == false) goto L31;
        zzI(r6, r0, "expression", r2.zzd());
    L31:
        if (r2.zzg() == false) goto L34;
        zzI(r6, r0, "case_sensitive", Boolean.valueOf(r2.zzf()));
    L34:
        if (r2.zza() <= 0) goto L40;
        zzF(r6, r0 + 1);
        r6.append("expression_list {\n");
        Iterator r4 = r2.zze().iterator();
    L37:
        if (r4.hasNext() == false) goto L39;
        String r5 = (String) r4.next();
        zzF(r6, r0 + 2);
        r6.append(r5);
        r6.append("\n");
        goto L37
    L39:
        r6.append("}\n");
    L40:
        zzF(r6, r0);
        r6.append("}\n");
    L42:
        if (r8.zzi() == false) goto L44;
        zzJ(r6, r7 + 1, "number_filter", r8.zzc());
    L44:
        zzF(r6, r7);
        r6.append("}\n");
    }

    private static final void zzF(StringBuilder r2, int r3) {
        int r0 = 0;
    L3:
        if (r0 >= r3) goto L5;
        r2.append("  ");
        r0 = r0 + 1;
        goto L3
    }

    private static final String zzG(boolean r1, boolean r2, boolean r3) {
        StringBuilder r0 = new StringBuilder();
        if (r1 == false) goto L5;
        r0.append("Dynamic ");
    L5:
        if (r2 == false) goto L7;
        r0.append("Sequence ");
    L7:
        if (r3 == false) goto L10;
        r0.append("Session-Scoped ");
    L10:
        return r0.toString();
    }

    private static final void zzH(StringBuilder r9, int r10, String r11, com.google.android.gms.internal.measurement.zzgh r12) {
        if (r12 != null) goto L4;
        return;
    L4:
        zzF(r9, 3);
        r9.append(r11);
        r9.append(" {\n");
        if (r12.zzb() == 0) goto L15;
        zzF(r9, 4);
        r9.append("results: ");
        Iterator r13 = r12.zzk().iterator();
        int r4 = 0;
    L8:
        if (r13.hasNext() == false) goto L13;
        Long r5 = (Long) r13.next();
        int r6 = r4 + 1;
        if (r4 == 0) goto L12;
        r9.append(", ");
    L12:
        r9.append(r5);
        r4 = r6;
        goto L8
    L13:
        r9.append('\n');
    L15:
        if (r12.zzd() == 0) goto L25;
        zzF(r9, 4);
        r9.append("status: ");
        Iterator r14 = r12.zzn().iterator();
        int r7 = 0;
    L18:
        if (r14.hasNext() == false) goto L23;
        Long r8 = (Long) r14.next();
        int r15 = r7 + 1;
        if (r7 == 0) goto L22;
        r9.append(", ");
    L22:
        r9.append(r8);
        r7 = r15;
        goto L18
    L23:
        r9.append('\n');
    L25:
        if (r12.zza() == 0) goto L43;
        zzF(r9, 4);
        r9.append("dynamic_filter_timestamps: {");
        Iterator r16 = r12.zzj().iterator();
        int r17 = 0;
    L28:
        if (r16.hasNext() == false) goto L41;
        com.google.android.gms.internal.measurement.zzfq r18 = (com.google.android.gms.internal.measurement.zzfq) r16.next();
        int r19 = r17 + 1;
        if (r17 == 0) goto L33;
        r9.append(", ");
    L33:
        if (r18.zzh() == false) goto L35;
        Integer r20 = Integer.valueOf(r18.zza());
    L36:
        r9.append(r20);
        r9.append(":");
        if (r18.zzg() == false) goto L39;
        Long r21 = Long.valueOf(r18.zzb());
    L40:
        r9.append(r21);
        r17 = r19;
        goto L28
    L39:
        r21 = null;
        goto L40
    L35:
        r20 = null;
        goto L36
    L41:
        r9.append("}\n");
    L43:
        if (r12.zzc() == 0) goto L63;
        zzF(r9, 4);
        r9.append("sequence_filter_timestamps: {");
        Iterator r110 = r12.zzm().iterator();
        int r111 = 0;
    L46:
        if (r110.hasNext() == false) goto L62;
        com.google.android.gms.internal.measurement.zzgj r1 = (com.google.android.gms.internal.measurement.zzgj) r110.next();
        int r22 = r111 + 1;
        if (r111 == 0) goto L51;
        r9.append(", ");
    L51:
        if (r1.zzi() == false) goto L53;
        Integer r112 = Integer.valueOf(r1.zzb());
    L54:
        r9.append(r112);
        r9.append(": [");
        Iterator r113 = r1.zzf().iterator();
        int r2 = 0;
    L56:
        if (r113.hasNext() == false) goto L61;
        long r23 = ((Long) r113.next()).longValue();
        int r24 = r2 + 1;
        if (r2 == 0) goto L60;
        r9.append(", ");
    L60:
        r9.append(r23);
        r2 = r24;
        goto L56
    L61:
        r9.append("]");
        r111 = r22;
        goto L46
    L53:
        r112 = null;
        goto L54
    L62:
        r9.append("}\n");
    L63:
        zzF(r9, 3);
        r9.append("}\n");
    }

    private static final void zzI(StringBuilder r0, int r1, String r2, Object r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        zzF(r0, r1 + 1);
        r0.append(r2);
        r0.append(": ");
        r0.append(r3);
        r0.append('\n');
    }

    private static final void zzJ(StringBuilder r1, int r2, String r3, com.google.android.gms.internal.measurement.zzeq r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        zzF(r1, r2);
        r1.append(r3);
        r1.append(" {\n");
        if (r4.zzg() == false) goto L21;
        int r5 = r4.zzm();
        if (r5 != 1) goto L9;
        String r6 = "UNKNOWN_COMPARISON_TYPE";
    L19:
        zzI(r1, r2, "comparison_type", r6);
        goto L21
    L9:
        if (r5 != 2) goto L11;
        r6 = "LESS_THAN";
        goto L19
    L11:
        if (r5 != 3) goto L13;
        r6 = "GREATER_THAN";
        goto L19
    L13:
        if (r5 == 4) goto L15;
        r6 = "BETWEEN";
        goto L19
    L15:
        r6 = "EQUAL";
    L21:
        if (r4.zzi() == false) goto L24;
        zzI(r1, r2, "match_as_float", Boolean.valueOf(r4.zzf()));
    L24:
        if (r4.zzh() == false) goto L27;
        zzI(r1, r2, "comparison_value", r4.zzc());
    L27:
        if (r4.zzk() == false) goto L30;
        zzI(r1, r2, "min_comparison_value", r4.zze());
    L30:
        if (r4.zzj() == false) goto L32;
        zzI(r1, r2, "max_comparison_value", r4.zzd());
    L32:
        zzF(r1, r2);
        r1.append("}\n");
    }

    static int zza(com.google.android.gms.internal.measurement.zzgb r3, String r4) {
        if (r3 == null) goto L11;
        int r1 = 0;
    L6:
        if (r1 >= r3.zzb()) goto L11;
        if (r4.equals(r3.zzap(r1).zzf()) == true) goto L9;
        r1 = r1 + 1;
        goto L6
    L9:
        return r1;
    L11:
        return -1;
    }

    static com.google.android.gms.internal.measurement.zzli zzl(com.google.android.gms.internal.measurement.zzli r1, byte[] r2) throws com.google.android.gms.internal.measurement.zzkm {
        com.google.android.gms.internal.measurement.zzjo r0 = com.google.android.gms.internal.measurement.zzjo.zzb();
        if (r0 == null) goto L7;
        return r1.zzaA(r2, r0);
    L7:
        return r1.zzaz(r2);
    }

    static List zzr(BitSet r10) {
        int r0 = (r10.length() + 63) / 64;
        ArrayList r2 = new ArrayList(r0);
        int r4 = 0;
    L3:
        if (r4 >= r0) goto L14;
        long r5 = 0;
        int r7 = 0;
    L5:
        if (r7 >= 64) goto L13;
        int r8 = (r4 * 64) + r7;
        if (r8 >= r10.length()) goto L13;
        if (r10.get(r8) == false) goto L12;
        r5 = r5 | (1 << r7);
    L12:
        r7 = r7 + 1;
    L13:
        r2.add(Long.valueOf(r5));
        r4 = r4 + 1;
        goto L3
    L14:
        return r2;
    }

    static boolean zzv(List r4, int r5) {
        if (r5 >= (r4.size() * 64)) goto L8;
        long r0 = ((Long) r4.get(r5 / 64)).longValue();
        if (((1 << (r5 % 64)) & r0) == 0) goto L10;
        return true;
    L10:
        return false;
    L8:
        return false;
    }

    static boolean zzx(String r1) {
        if (r1 != null) goto L4;
        return false;
    L4:
        if (r1.matches("([+-])?([0-9]+\\.?[0-9]*|[0-9]*\\.?[0-9]+)") == true) goto L6;
        return false;
    L6:
        if (r1.length() > 310) goto L12;
        return true;
    L12:
        return false;
    }

    static final void zzz(com.google.android.gms.internal.measurement.zzfr r3, String r4, Object r5) {
        List r0 = r3.zzp();
        int r1 = 0;
    L4:
        if (r1 >= r0.size()) goto L9;
        if (r4.equals(((com.google.android.gms.internal.measurement.zzfw) r0.get(r1)).zzg()) == true) goto L10;
        r1 = r1 + 1;
    L10:
        com.google.android.gms.internal.measurement.zzfv r2 = com.google.android.gms.internal.measurement.zzfw.zze();
        r2.zzj(r4);
        if ((r5 instanceof Long) == false) goto L13;
        r2.zzi(((Long) r5).longValue());
    L13:
        if (r1 < 0) goto L16;
        r3.zzj(r1, r2);
        return;
    L16:
        r3.zze(r2);
        return;
    L9:
        r1 = -1;
        goto L10
    }

    @Override // com.google.android.gms.measurement.internal.zzkw
    protected final boolean zzb() {
        return false;
    }

    @WorkerThread
    final long zzd(byte[] r3) {
        Preconditions.checkNotNull(r3);
        this.zzs.zzv().zzg();
        MessageDigest r0 = zzlp.zzF();
        if (r0 != null) goto L7;
        this.zzs.zzaz().zzd().zza("Failed to get MD5");
        return 0;
    L7:
        return zzlp.zzp(r0.digest(r3));
    }

    final Bundle zzf(Map r10, boolean r11) {
        Bundle r0 = new Bundle();
        Iterator r1 = r10.keySet().iterator();
    L4:
        if (r1.hasNext() == false) goto L28;
        String r2 = (String) r1.next();
        Object r3 = r10.get(r2);
        if (r3 == null) goto L7;
        if ((r3 instanceof Long) == true) goto L10;
        if ((r3 instanceof Double) == true) goto L13;
        if ((r3 instanceof ArrayList) == true) goto L16;
        r0.putString(r2, r3.toString());
        goto L4
    L16:
        if (r11 == false) goto L4;
        zzpa.zzc();
        ArrayList r4 = (ArrayList) r3;
        if (this.zzs.zzf().zzs(null, zzel.zzam) == true) goto L19;
        ArrayList<? extends Parcelable> r5 = new ArrayList();
        int r6 = r4.size();
        int r7 = 0;
    L24:
        if (r7 >= r6) goto L26;
        r5.add(zzf((Map) r4.get(r7), false));
        r7 = r7 + 1;
        goto L24
    L26:
        r0.putParcelableArrayList(r2, r5);
        goto L4
    L19:
        ArrayList r8 = new ArrayList();
        int r9 = r4.size();
        int r12 = 0;
    L20:
        if (r12 >= r9) goto L22;
        r8.add(zzf((Map) r4.get(r12), false));
        r12 = r12 + 1;
        goto L20
    L22:
        r0.putParcelableArray(r2, (Parcelable[]) r8.toArray(new Parcelable[0]));
        goto L4
    L13:
        r0.putDouble(r2, ((Double) r3).doubleValue());
        goto L4
    L10:
        r0.putLong(r2, ((Long) r3).longValue());
        goto L4
    L7:
        r0.putString(r2, null);
        goto L4
    L28:
        return r0;
    }

    final Parcelable zzh(byte[] r5, Parcelable.Creator r6) {
        if (r5 != null) goto L5;
        return null;
    L5:
        Parcel r1 = Parcel.obtain();
        r1.unmarshall(r5, 0, r5.length);     // Catch: Throwable -> L9 SafeParcelReader.ParseException -> L11
        r1.setDataPosition(0);     // Catch: Throwable -> L9 SafeParcelReader.ParseException -> L11
        Parcelable r7 = (Parcelable) r6.createFromParcel(r1);     // Catch: Throwable -> L9 SafeParcelReader.ParseException -> L11
        r1.recycle();
        return r7;
    L11:
        this.zzs.zzaz().zzd().zza("Failed to load parcelable from buffer");     // Catch: Throwable -> L9
        r1.recycle();
        return null;
    L9:
        th = move-exception;
        r1.recycle();
        throw th;
    }

    final zzav zzi(com.google.android.gms.internal.measurement.zzaa r9) {
        Bundle r0 = zzf(r9.zze(), true);
        if (r0.containsKey("_o") == false) goto L7;
        Object r1 = r0.get("_o");
        if (r1 == null) goto L7;
        String r2 = r1.toString();
    L8:
        String r5 = r2;
        String r3 = zzhf.zzb(r9.zzd());
        if (r3 != null) goto L12;
        r3 = r9.zzd();
    L12:
        return new zzav(r3, new zzat(r0), r5, r9.zza());
    L7:
        r2 = "app";
        goto L8
    }

    final com.google.android.gms.internal.measurement.zzfs zzj(zzaq r6) {
        com.google.android.gms.internal.measurement.zzfr r0 = com.google.android.gms.internal.measurement.zzfs.zze();
        r0.zzl(r6.zze);
        zzas r2 = new zzas(r6.zzf);
    L4:
        if (r2.hasNext() == false) goto L7;
        String r1 = r2.zza();
        com.google.android.gms.internal.measurement.zzfv r3 = com.google.android.gms.internal.measurement.zzfw.zze();
        r3.zzj(r1);
        Object r4 = r6.zzf.zzf(r1);
        Preconditions.checkNotNull(r4);
        zzt(r3, r4);
        r0.zze(r3);
        goto L4
    L7:
        return (com.google.android.gms.internal.measurement.zzfs) r0.zzaE();
    }

    final String zzm(com.google.android.gms.internal.measurement.zzga r12) {
        if (r12 != null) goto L5;
        return "";
    L5:
        StringBuilder r0 = new StringBuilder();
        r0.append("\nbatch {\n");
        Iterator r13 = r12.zzd().iterator();
    L7:
        if (r13.hasNext() == false) goto L137;
        com.google.android.gms.internal.measurement.zzgc r1 = (com.google.android.gms.internal.measurement.zzgc) r13.next();
        if (r1 == null) goto L7;
        zzF(r0, 1);
        r0.append("bundle {\n");
        if (r1.zzbm() == false) goto L13;
        zzI(r0, 1, "protocol_version", Integer.valueOf(r1.zzd()));
    L13:
        zzpp.zzc();
        if (this.zzs.zzf().zzs(null, zzel.zzaH) == true) goto L16;
    L18:
        zzI(r0, 1, "platform", r1.zzJ());
        if (r1.zzbi() == false) goto L22;
        zzI(r0, 1, "gmp_version", Long.valueOf(r1.zzn()));
    L22:
        if (r1.zzbt() == false) goto L25;
        zzI(r0, 1, "uploading_gmp_version", Long.valueOf(r1.zzs()));
    L25:
        if (r1.zzbg() == false) goto L28;
        zzI(r0, 1, "dynamite_version", Long.valueOf(r1.zzk()));
    L28:
        if (r1.zzbd() == false) goto L30;
        zzI(r0, 1, "config_version", Long.valueOf(r1.zzi()));
    L30:
        zzI(r0, 1, "gmp_app_id", r1.zzG());
        zzI(r0, 1, "admob_app_id", r1.zzx());
        zzI(r0, 1, HiAnalyticsConstant.BI_KEY_APP_ID, r1.zzy());
        zzI(r0, 1, "app_version", r1.zzB());
        if (r1.zzbb() == false) goto L33;
        zzI(r0, 1, "app_version_major", Integer.valueOf(r1.zza()));
    L33:
        zzI(r0, 1, "firebase_instance_id", r1.zzF());
        if (r1.zzbf() == false) goto L36;
        zzI(r0, 1, "dev_cert_hash", Long.valueOf(r1.zzj()));
    L36:
        zzI(r0, 1, "app_store", r1.zzA());
        if (r1.zzbs() == false) goto L40;
        zzI(r0, 1, "upload_timestamp_millis", Long.valueOf(r1.zzr()));
    L40:
        if (r1.zzbq() == false) goto L43;
        zzI(r0, 1, "start_timestamp_millis", Long.valueOf(r1.zzq()));
    L43:
        if (r1.zzbh() == false) goto L46;
        zzI(r0, 1, "end_timestamp_millis", Long.valueOf(r1.zzm()));
    L46:
        if (r1.zzbl() == false) goto L49;
        zzI(r0, 1, "previous_bundle_start_timestamp_millis", Long.valueOf(r1.zzp()));
    L49:
        if (r1.zzbk() == false) goto L51;
        zzI(r0, 1, "previous_bundle_end_timestamp_millis", Long.valueOf(r1.zzo()));
    L51:
        zzI(r0, 1, "app_instance_id", r1.zzz());
        zzI(r0, 1, "resettable_device_id", r1.zzK());
        zzI(r0, 1, "ds_id", r1.zzE());
        if (r1.zzbj() == false) goto L54;
        zzI(r0, 1, "limited_ad_tracking", Boolean.valueOf(r1.zzaY()));
    L54:
        zzI(r0, 1, "os_version", r1.zzI());
        zzI(r0, 1, "device_model", r1.zzD());
        zzI(r0, 1, "user_default_language", r1.zzM());
        if (r1.zzbr() == false) goto L58;
        zzI(r0, 1, "time_zone_offset_minutes", Integer.valueOf(r1.zzf()));
    L58:
        if (r1.zzbc() == false) goto L61;
        zzI(r0, 1, "bundle_sequential_index", Integer.valueOf(r1.zzb()));
    L61:
        if (r1.zzbo() == false) goto L63;
        zzI(r0, 1, "service_upload", Boolean.valueOf(r1.zzaZ()));
    L63:
        zzI(r0, 1, "health_monitor", r1.zzH());
        if (this.zzs.zzf().zzs(null, zzel.zzah) == true) goto L71;
        if (r1.zzba() == false) goto L71;
        if (r1.zzh() == 0) goto L71;
        zzI(r0, 1, "android_id", Long.valueOf(r1.zzh()));
    L71:
        if (r1.zzbn() == false) goto L74;
        zzI(r0, 1, "retry_counter", Integer.valueOf(r1.zze()));
    L74:
        if (r1.zzbe() == false) goto L76;
        zzI(r0, 1, "consent_signals", r1.zzC());
    L76:
        List r4 = r1.zzP();
        if (r4 == null) goto L97;
        Iterator r5 = r4.iterator();
    L81:
        if (r5.hasNext() == false) goto L97;
        com.google.android.gms.internal.measurement.zzgl r8 = (com.google.android.gms.internal.measurement.zzgl) r5.next();
        if (r8 == null) goto L81;
        zzF(r0, 2);
        r0.append("user_property {\n");
        if (r8.zzs() == false) goto L87;
        Long r9 = Long.valueOf(r8.zzc());
    L88:
        zzI(r0, 2, "set_timestamp_millis", r9);
        zzI(r0, 2, "name", this.zzs.zzj().zzf(r8.zzf()));
        zzI(r0, 2, "string_value", r8.zzg());
        if (r8.zzr() == false) goto L91;
        Long r10 = Long.valueOf(r8.zzb());
    L92:
        zzI(r0, 2, "int_value", r10);
        if (r8.zzq() == false) goto L95;
        Double r11 = Double.valueOf(r8.zza());
    L96:
        zzI(r0, 2, "double_value", r11);
        zzF(r0, 2);
        r0.append("}\n");
        goto L81
    L95:
        r11 = null;
        goto L96
    L91:
        r10 = null;
        goto L92
    L87:
        r9 = null;
    L97:
        List r6 = r1.zzN();
        if (r6 == null) goto L115;
        Iterator r7 = r6.iterator();
    L102:
        if (r7.hasNext() == false) goto L115;
        com.google.android.gms.internal.measurement.zzfo r14 = (com.google.android.gms.internal.measurement.zzfo) r7.next();
        if (r14 == null) goto L102;
        zzF(r0, 2);
        r0.append("audience_membership {\n");
        if (r14.zzk() == false) goto L109;
        zzI(r0, 2, "audience_id", Integer.valueOf(r14.zza()));
    L109:
        if (r14.zzm() == false) goto L111;
        zzI(r0, 2, "new_audience", Boolean.valueOf(r14.zzj()));
    L111:
        zzH(r0, 2, "current_data", r14.zzd());
        if (r14.zzn() == false) goto L114;
        zzH(r0, 2, "previous_data", r14.zze());
    L114:
        zzF(r0, 2);
        r0.append("}\n");
    L115:
        List r2 = r1.zzO();
        if (r2 == null) goto L136;
        Iterator r3 = r2.iterator();
    L120:
        if (r3.hasNext() == false) goto L136;
        com.google.android.gms.internal.measurement.zzfs r15 = (com.google.android.gms.internal.measurement.zzfs) r3.next();
        if (r15 == null) goto L120;
        zzF(r0, 2);
        r0.append("event {\n");
        zzI(r0, 2, "name", this.zzs.zzj().zzd(r15.zzh()));
        if (r15.zzu() == false) goto L127;
        zzI(r0, 2, "timestamp_millis", Long.valueOf(r15.zzd()));
    L127:
        if (r15.zzt() == false) goto L130;
        zzI(r0, 2, "previous_timestamp_millis", Long.valueOf(r15.zzc()));
    L130:
        if (r15.zzs() == false) goto L133;
        zzI(r0, 2, "count", Integer.valueOf(r15.zza()));
    L133:
        if (r15.zzb() == 0) goto L135;
        zzD(r0, 2, r15.zzi());
    L135:
        zzF(r0, 2);
        r0.append("}\n");
    L136:
        zzF(r0, 1);
        r0.append("}\n");
        goto L7
    L16:
        if (r1.zzbp() == false) goto L18;
        zzI(r0, 1, "session_stitching_token", r1.zzL());
        goto L18
    L137:
        r0.append("}\n");
        return r0.toString();
    }

    final String zzo(com.google.android.gms.internal.measurement.zzej r6) {
        if (r6 != null) goto L5;
        return "null";
    L5:
        StringBuilder r0 = new StringBuilder();
        r0.append("\nevent_filter {\n");
        if (r6.zzp() == false) goto L8;
        zzI(r0, 0, "filter_id", Integer.valueOf(r6.zzb()));
    L8:
        zzI(r0, 0, "event_name", this.zzs.zzj().zzd(r6.zzg()));
        String r1 = zzG(r6.zzk(), r6.zzm(), r6.zzn());
        if (r1.isEmpty() == true) goto L12;
        zzI(r0, 0, "filter_type", r1);
    L12:
        if (r6.zzo() == false) goto L15;
        zzJ(r0, 1, "event_count_filter", r6.zzf());
    L15:
        if (r6.zza() <= 0) goto L20;
        r0.append("  filters {\n");
        Iterator r7 = r6.zzh().iterator();
    L18:
        if (r7.hasNext() == false) goto L20;
        zzE(r0, 2, (com.google.android.gms.internal.measurement.zzel) r7.next());
    L20:
        zzF(r0, 1);
        r0.append("}\n}\n");
        return r0.toString();
    }

    final String zzp(com.google.android.gms.internal.measurement.zzes r6) {
        if (r6 != null) goto L5;
        return "null";
    L5:
        StringBuilder r0 = new StringBuilder();
        r0.append("\nproperty_filter {\n");
        if (r6.zzj() == false) goto L8;
        zzI(r0, 0, "filter_id", Integer.valueOf(r6.zza()));
    L8:
        zzI(r0, 0, "property_name", this.zzs.zzj().zzf(r6.zze()));
        String r1 = zzG(r6.zzg(), r6.zzh(), r6.zzi());
        if (r1.isEmpty() == true) goto L11;
        zzI(r0, 0, "filter_type", r1);
    L11:
        zzE(r0, 1, r6.zzb());
        r0.append("}\n");
        return r0.toString();
    }

    final List zzq(List r8, List r9) {
        ArrayList r0 = new ArrayList(r8);
        Iterator r10 = r9.iterator();
    L4:
        if (r10.hasNext() == false) goto L12;
        Integer r11 = (Integer) r10.next();
        if (r11.intValue() < 0) goto L7;
        int r1 = r11.intValue() / 64;
        if (r1 >= r0.size()) goto L10;
        r0.set(r1, Long.valueOf(((Long) r0.get(r1)).longValue() & (~(1 << (r11.intValue() % 64)))));
        goto L4
    L10:
        this.zzs.zzaz().zzk().zzc("Ignoring bit index greater than bitSet size", r11, Integer.valueOf(r0.size()));
        goto L4
    L7:
        this.zzs.zzaz().zzk().zzb("Ignoring negative bit index to be cleared", r11);
        goto L4
    L12:
        int r12 = r0.size();
        int r13 = r0.size() - 1;
    L13:
        int r6 = r13;
        int r14 = r12;
        r12 = r6;
        if (r12 < 0) goto L20;
        if (((Long) r0.get(r12)).longValue() != 0) goto L20;
        r13 = r12 - 1;
    L20:
        return r0.subList(0, r14);
    }

    final Map zzs(Bundle r11, boolean r12) {
        HashMap r0 = new HashMap();
        Iterator<String> r1 = r11.keySet().iterator();
    L4:
        if (r1.hasNext() == false) goto L44;
        String r2 = r1.next();
        Object r3 = r11.get(r2);
        zzpa.zzc();
        if (this.zzs.zzf().zzs(null, zzel.zzam) == false) goto L15;
        if ((r3 instanceof Parcelable[]) == true) goto L23;
        if ((r3 instanceof ArrayList) == true) goto L23;
        if ((r3 instanceof Bundle) == true) goto L23;
    L21:
        if (r3 == null) goto L4;
        r0.put(r2, r3);
    L23:
        if (r12 == false) goto L4;
        ArrayList r4 = new ArrayList();
        if ((r3 instanceof Parcelable[]) == false) goto L33;
        Parcelable[] r5 = (Parcelable[]) r3;
        int r6 = r5.length;
        int r7 = 0;
    L27:
        if (r7 >= r6) goto L43;
        Parcelable r8 = r5[r7];
        if ((r8 instanceof Bundle) == false) goto L31;
        r4.add(zzs((Bundle) r8, false));
    L31:
        r7 = r7 + 1;
    L43:
        r0.put(r2, r4);
        goto L4
    L33:
        if ((r3 instanceof ArrayList) == false) goto L41;
        ArrayList r9 = (ArrayList) r3;
        int r10 = r9.size();
        int r13 = 0;
    L35:
        if (r13 >= r10) goto L43;
        Object r14 = r9.get(r13);
        if ((r14 instanceof Bundle) == false) goto L39;
        r4.add(zzs((Bundle) r14, false));
    L39:
        r13 = r13 + 1;
        goto L35
    L41:
        if ((r3 instanceof Bundle) == false) goto L43;
        r4.add(zzs((Bundle) r3, false));
        goto L43
    L15:
        if ((r3 instanceof Bundle[]) == true) goto L23;
        if ((r3 instanceof ArrayList) == true) goto L23;
        if ((r3 instanceof Bundle) == false) goto L21;
    L44:
        return r0;
    }

    final void zzt(com.google.android.gms.internal.measurement.zzfv r11, Object r12) {
        Preconditions.checkNotNull(r12);
        r11.zzg();
        r11.zze();
        r11.zzd();
        r11.zzf();
        if ((r12 instanceof String) == false) goto L7;
        r11.zzk((String) r12);
        return;
    L7:
        if ((r12 instanceof Long) == false) goto L11;
        r11.zzi(((Long) r12).longValue());
        return;
    L11:
        if ((r12 instanceof Double) == false) goto L15;
        r11.zzh(((Double) r12).doubleValue());
        return;
    L15:
        if ((r12 instanceof Bundle[]) == false) goto L40;
        Bundle[] r13 = (Bundle[]) r12;
        ArrayList r0 = new ArrayList();
        int r1 = r13.length;
        int r2 = 0;
    L17:
        if (r2 >= r1) goto L38;
        Bundle r3 = r13[r2];
        if (r3 == null) goto L37;
        com.google.android.gms.internal.measurement.zzfv r4 = com.google.android.gms.internal.measurement.zzfw.zze();
        Iterator<String> r5 = r3.keySet().iterator();
    L23:
        if (r5.hasNext() == false) goto L35;
        String r6 = r5.next();
        com.google.android.gms.internal.measurement.zzfv r7 = com.google.android.gms.internal.measurement.zzfw.zze();
        r7.zzj(r6);
        Object r8 = r3.get(r6);
        if ((r8 instanceof Long) == true) goto L26;
        if ((r8 instanceof String) == true) goto L29;
        if ((r8 instanceof Double) == false) goto L23;
        r7.zzh(((Double) r8).doubleValue());
    L33:
        r4.zzc(r7);
        goto L23
    L29:
        r7.zzk((String) r8);
        goto L33
    L26:
        r7.zzi(((Long) r8).longValue());
        goto L33
    L35:
        if (r4.zza() <= 0) goto L37;
        r0.add((com.google.android.gms.internal.measurement.zzfw) r4.zzaE());
    L37:
        r2 = r2 + 1;
        goto L17
    L38:
        r11.zzb(r0);
        return;
    L40:
        this.zzs.zzaz().zzd().zzb("Ignoring invalid (type) event param value", r12);
    }

    final void zzu(com.google.android.gms.internal.measurement.zzgk r3, Object r4) {
        Preconditions.checkNotNull(r4);
        r3.zzc();
        r3.zzb();
        r3.zza();
        if ((r4 instanceof String) == false) goto L7;
        r3.zzh((String) r4);
        return;
    L7:
        if ((r4 instanceof Long) == false) goto L11;
        r3.zze(((Long) r4).longValue());
        return;
    L11:
        if ((r4 instanceof Double) == false) goto L14;
        r3.zzd(((Double) r4).doubleValue());
        return;
    L14:
        this.zzs.zzaz().zzd().zzb("Ignoring invalid (type) user attribute value", r4);
    }

    final boolean zzw(long r4, long r6) {
        if (r4 != 0) goto L5;
        return true;
    L5:
        if (r6 > 0) goto L7;
        return true;
    L7:
        if (Math.abs(this.zzs.zzaw().currentTimeMillis() - r4) > r6) goto L14;
        return false;
    L14:
        return true;
    }

    final byte[] zzy(byte[] r3) throws IOException {
        ByteArrayOutputStream r0 = new ByteArrayOutputStream();     // Catch: IOException -> L4
        GZIPOutputStream r1 = new GZIPOutputStream(r0);     // Catch: IOException -> L4
        r1.write(r3);     // Catch: IOException -> L4
        r1.close();     // Catch: IOException -> L4
        r0.close();     // Catch: IOException -> L4
        return r0.toByteArray();
    L4:
        e = move-exception;
        this.zzs.zzaz().zzd().zzb("Failed to gzip content", e);
        throw e;
    }
}
