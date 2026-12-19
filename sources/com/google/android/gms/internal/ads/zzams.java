package com.google.android.gms.internal.ads;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.Base64;
import android.util.Pair;
import androidx.annotation.Nullable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes3.dex */
final class zzams {

    @Nullable
    public final String zza;

    @Nullable
    public final String zzb;
    public final boolean zzc;
    public final long zzd;
    public final long zze;

    @Nullable
    public final zzamy zzf;
    public final String zzg;

    @Nullable
    public final String zzh;

    @Nullable
    public final zzams zzi;

    @Nullable
    private final String[] zzj;
    private final HashMap zzk;
    private final HashMap zzl;
    private List zzm;

    private zzams(@Nullable String r1, @Nullable String r2, long r3, long r5, @Nullable zzamy r7, @Nullable String[] r8, String r9, @Nullable String r10, @Nullable zzams r11) {
        this.zza = r1;
        this.zzb = r2;
        this.zzh = r10;
        this.zzf = r7;
        this.zzj = r8;
        if (r2 == null) goto L5;
        boolean r4 = true;
    L6:
        this.zzc = r4;
        this.zzd = r3;
        this.zze = r5;
        r9.getClass();
        this.zzg = r9;
        this.zzi = r11;
        this.zzk = new HashMap();
        this.zzl = new HashMap();
        return;
    L5:
        r4 = false;
        goto L6
    }

    public static zzams zzb(@Nullable String r13, long r14, long r16, @Nullable zzamy r18, @Nullable String[] r19, String r20, @Nullable String r21, @Nullable zzams r22) {
        return new zzams(r13, null, r14, r16, r18, r19, r20, r21, r22);
    }

    public static zzams zzc(String r13) {
        return new zzams(null, r13.replaceAll("\r\n", "\n").replaceAll(" *\n *", "\n").replaceAll("\n", " ").replaceAll("[ \t\\x0B\f\r]+", " "), -9223372036854775807L, -9223372036854775807L, null, null, "", null, null);
    }

    private static SpannableStringBuilder zzi(String r2, Map r3) {
        if (r3.containsKey(r2) == true) goto L5;
        zzeg r0 = new zzeg();
        r0.zzl(new SpannableStringBuilder());
        r3.put(r2, r0);
    L5:
        CharSequence r4 = ((zzeg) r3.get(r2)).zzq();
        r4.getClass();
        return (SpannableStringBuilder) r4;
    }

    private final void zzj(TreeSet r7, boolean r8) {
        String r0 = this.zza;
        boolean r1 = "p".equals(r0);
        boolean r2 = "div".equals(r0);
        if (r8 == true) goto L8;
        if (r1 == true) goto L8;
        if (r2 == false) goto L15;
        if (this.zzh != null) goto L8;
    L15:
        if (this.zzm == null) goto L25;
        int r3 = 0;
    L18:
        if (r3 >= this.zzm.size()) goto L30;
        zzams r4 = (zzams) this.zzm.get(r3);
        boolean r5 = true;
        if (r8 == true) goto L24;
        if (r1 == true) goto L24;
        r5 = false;
    L24:
        r4.zzj(r7, r5);
        r3 = r3 + 1;
        goto L18
    L30:
        return;
    L25:
        return;
    L8:
        long r6 = this.zzd;
        if (r6 == (-9223372036854775807L)) goto L11;
        r7.add(Long.valueOf(r6));
    L11:
        long r9 = this.zze;
        if (r9 == (-9223372036854775807L)) goto L15;
        r7.add(Long.valueOf(r9));
        goto L15
    }

    private final void zzk(long r4, String r6, List r7) {
        if ("".equals(this.zzg) == true) goto L5;
        r6 = this.zzg;
    L5:
        int r1 = 0;
        if (zzg(r4) == false) goto L15;
        if ("div".equals(this.zza) == false) goto L15;
        String r0 = this.zzh;
        if (r0 == null) goto L15;
        r7.add(new Pair(r6, r0));
        return;
    L15:
        if (r1 >= zza()) goto L17;
        zzd(r1).zzk(r4, r6, r7);
        r1 = r1 + 1;
        goto L15
    }

    private final void zzl(long r17, Map r19, Map r20, String r21, Map r22) {
        if (zzg(r17) == true) goto L6;
        return;
    L6:
        if ("".equals(this.zzg) == true) goto L8;
        String r9 = this.zzg;
    L9:
        Iterator r1 = this.zzl.entrySet().iterator();
    L11:
        if (r1.hasNext() == false) goto L127;
        Map.Entry r2 = (Map.Entry) r1.next();
        String r4 = (String) r2.getKey();
        if (this.zzk.containsKey(r4) == false) goto L15;
        int r5 = ((Integer) this.zzk.get(r4)).intValue();
    L16:
        int r3 = ((Integer) r2.getValue()).intValue();
        if (r5 == r3) goto L11;
        zzeg r6 = (zzeg) r22.get(r4);
        r6.getClass();
        zzamw r7 = (zzamw) r20.get(r9);
        r7.getClass();
        zzamy r8 = zzamx.zza(this.zzf, this.zzj, r19);
        SpannableStringBuilder r12 = (SpannableStringBuilder) r6.zzq();
        if (r12 != null) goto L21;
        r12 = new SpannableStringBuilder();
        r6.zzl(r12);
    L21:
        if (r8 == null) goto L11;
        zzams r13 = this.zzi;
        if (r8.zzh() == (-1)) goto L26;
        r12.setSpan(new StyleSpan(r8.zzh()), r5, r3, 33);
    L26:
        if (r8.zzI() == false) goto L29;
        r12.setSpan(new StrikethroughSpan(), r5, r3, 33);
    L29:
        if (r8.zzJ() == false) goto L32;
        r12.setSpan(new UnderlineSpan(), r5, r3, 33);
    L32:
        if (r8.zzH() == false) goto L35;
        zzeo.zza(r12, new ForegroundColorSpan(r8.zzd()), r5, r3, 33);
    L35:
        if (r8.zzG() == false) goto L38;
        zzeo.zza(r12, new BackgroundColorSpan(r8.zzc()), r5, r3, 33);
    L38:
        if (r8.zzD() == null) goto L41;
        zzeo.zza(r12, new TypefaceSpan(r8.zzD()), r5, r3, 33);
    L41:
        if (r8.zzk() == null) goto L57;
        zzamr r14 = r8.zzk();
        r14.getClass();
        int r10 = r14.zza;
        if (r10 != (-1)) goto L52;
        int r11 = r7.zzj;
        if (r11 != 2) goto L47;
    L50:
        r10 = 3;
    L51:
        int r15 = 1;
    L53:
        int r16 = r14.zzc;
        if (r16 != (-2)) goto L56;
        r16 = 1;
    L56:
        zzeo.zza(r12, new zzep(r10, r15, r16), r5, r3, 33);
        goto L57
    L47:
        if (r11 == 1) goto L50;
        r10 = 1;
        goto L51
    L52:
        r15 = r14.zzb;
    L57:
        int r18 = r8.zzg();
        if (r18 != 2) goto L60;
    L66:
        if (r13 == null) goto L72;
        zzamy r23 = zzamx.zza(r13.zzf, r13.zzj, r19);
        if (r23 == null) goto L71;
        if (r23.zzg() != 1) goto L71;
    L73:
        if (r13 == null) goto L102;
        ArrayDeque r24 = new ArrayDeque();
        r24.push(r13);
    L76:
        if (r24.isEmpty() == true) goto L85;
        zzams r110 = (zzams) r24.pop();
        zzamy r25 = zzamx.zza(r110.zzf, r110.zzj, r19);
        if (r25 != null) goto L80;
    L82:
        int r26 = r110.zza() - 1;
    L83:
        if (r26 < 0) goto L76;
        r24.push(r110.zzd(r26));
        r26 = r26 - 1;
        goto L83
    L80:
        if (r25.zzg() != 3) goto L82;
        zzams r27 = r110;
    L86:
        if (r27 == null) goto L102;
        if (r27.zza() == 1) goto L90;
    L100:
        zzfk.zze("TtmlRenderUtil", "Skipping rubyText node without exactly one text child.");
        goto L102
    L90:
        if (r27.zzd(0).zzb == null) goto L100;
        String r28 = r27.zzd(0).zzb;
        int r111 = zzgd.zza;
        zzamy r29 = zzamx.zza(r27.zzf, r27.zzj, r19);
        if (r29 == null) goto L94;
        int r112 = r29.zzf();
        int r30 = -1;
    L95:
        if (r112 != r30) goto L99;
        zzamy r31 = zzamx.zza(r13.zzf, r13.zzj, r19);
        if (r31 == null) goto L99;
        r112 = r31.zzf();
    L99:
        Object r32 = new zzen(r28, r112);
    L65:
        r12.setSpan(r32, r5, r3, 33);
        goto L102
    L94:
        r30 = -1;
        r112 = -1;
        goto L95
    L85:
        r27 = null;
    L102:
        if (r8.zzF() == false) goto L104;
        zzeo.zza(r12, new zzem(), r5, r3, 33);
    L104:
        int r33 = r8.zze();
        if (r33 != 1) goto L107;
        int r113 = 33;
        Object r34 = new AbsoluteSizeSpan((int) r8.zza(), true);
    L114:
        zzeo.zza(r12, r34, r5, r3, r113);
    L116:
        if ("p".equals(this.zza) == false) goto L11;
        if (r8.zzb() == Float.MAX_VALUE) goto L121;
        r6.zzj((r8.zzb() * (-90.0f)) / 100.0f);
    L121:
        if (r8.zzj() == null) goto L124;
        r6.zzm(r8.zzj());
    L124:
        if (r8.zzi() == null) goto L11;
        r6.zzg(r8.zzi());
        goto L11
    L107:
        if (r33 != 2) goto L109;
        r113 = 33;
        r34 = new RelativeSizeSpan(r8.zza());
        goto L114
    L109:
        if (r33 != 3) goto L116;
        r34 = new RelativeSizeSpan(r8.zza() / 100.0f);
        r113 = 33;
    L71:
        r13 = r13.zzi;
        goto L66
    L72:
        r13 = null;
        goto L73
    L60:
        if (r18 != 3) goto L62;
    L64:
        r32 = new zzamq();
        goto L65
    L62:
        if (r18 == 4) goto L64;
    L15:
        r5 = 0;
        goto L16
    L127:
        int r114 = 0;
    L129:
        if (r114 >= zza()) goto L154;
        zzd(r114).zzl(r17, r19, r20, r9, r22);
        r114 = r114 + 1;
        goto L129
    L154:
        return;
    L8:
        r9 = r21;
        goto L9
    }

    private final void zzm(long r11, boolean r13, String r14, Map r15) {
        this.zzk.clear();
        this.zzl.clear();
        if ("metadata".equals(this.zza) == false) goto L6;
        return;
    L6:
        if ("".equals(this.zzg) == true) goto L9;
        r14 = this.zzg;
    L9:
        if (this.zzc == false) goto L14;
        if (r13 == false) goto L14;
        SpannableStringBuilder r12 = zzi(r14, r15);
        String r16 = this.zzb;
        r16.getClass();
        r12.append(r16);
        return;
    L14:
        if ("br".equals(this.zza) == false) goto L20;
        if (r13 == false) goto L20;
        zzi(r14, r15).append('\n');
        return;
    L20:
        if (zzg(r11) == false) goto L50;
        Iterator r0 = r15.entrySet().iterator();
    L23:
        if (r0.hasNext() == false) goto L25;
        Map.Entry r1 = (Map.Entry) r0.next();
        HashMap r2 = this.zzk;
        String r3 = (String) r1.getKey();
        CharSequence r4 = ((zzeg) r1.getValue()).zzq();
        r4.getClass();
        r2.put(r3, Integer.valueOf(r4.length()));
        goto L23
    L25:
        boolean r7 = "p".equals(this.zza);
        int r9 = 0;
    L27:
        if (r9 >= zza()) goto L35;
        zzams r5 = zzd(r9);
        if (r13 == true) goto L33;
        if (r7 == true) goto L33;
        boolean r6 = false;
    L34:
        r5.zzm(r11, r6, r14, r15);
        r9 = r9 + 1;
    L33:
        r6 = true;
        goto L34
    L35:
        if (r7 == false) goto L46;
        SpannableStringBuilder r17 = zzi(r14, r15);
        int r18 = r17.length();
    L37:
        r18 = r18 - 1;
        if (r18 < 0) goto L42;
        if (r17.charAt(r18) == ' ') goto L37;
    L42:
        if (r18 < 0) goto L46;
        if (r17.charAt(r18) == '\n') goto L46;
        r17.append('\n');
    L46:
        Iterator r19 = r15.entrySet().iterator();
    L48:
        if (r19.hasNext() == false) goto L60;
        Map.Entry r110 = (Map.Entry) r19.next();
        HashMap r111 = this.zzl;
        String r112 = (String) r110.getKey();
        CharSequence r113 = ((zzeg) r110.getValue()).zzq();
        r113.getClass();
        r111.put(r112, Integer.valueOf(r113.length()));
        goto L48
    L60:
        return;
    }

    public final int zza() {
        List r0 = this.zzm;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.size();
    }

    public final zzams zzd(int r2) {
        List r0 = this.zzm;
        if (r0 == null) goto L7;
        return (zzams) r0.get(r2);
    L7:
        throw new IndexOutOfBoundsException();
    }

    public final List zze(long r10, Map r12, Map r13, Map r14) {
        List r0 = new ArrayList();
        zzk(r10, this.zzg, r0);
        TreeMap r1 = new TreeMap();
        zzm(r10, false, this.zzg, r1);
        zzl(r10, r12, r13, this.zzg, r1);
        ArrayList r11 = new ArrayList();
        int r15 = r0.size();
        int r2 = 0;
    L3:
        if (r2 >= r15) goto L9;
        Pair r3 = (Pair) r0.get(r2);
        String r4 = (String) r14.get(r3.second);
        if (r4 == null) goto L8;
        byte[] r5 = Base64.decode(r4, 0);
        Bitmap r6 = BitmapFactory.decodeByteArray(r5, 0, r5.length);
        zzamw r7 = (zzamw) r13.get(r3.first);
        r7.getClass();
        zzeg r8 = new zzeg();
        r8.zzc(r6);
        r8.zzh(r7.zzb);
        r8.zzi(0);
        r8.zze(r7.zzc, 0);
        r8.zzf(r7.zze);
        r8.zzk(r7.zzf);
        r8.zzd(r7.zzg);
        r8.zzo(r7.zzj);
        r11.add(r8.zzp());
    L8:
        r2 = r2 + 1;
        goto L3
    L9:
        Iterator r16 = r1.entrySet().iterator();
    L11:
        if (r16.hasNext() == false) goto L64;
        Map.Entry r17 = (Map.Entry) r16.next();
        zzamw r9 = (zzamw) r13.get(r17.getKey());
        r9.getClass();
        zzeg r18 = (zzeg) r17.getValue();
        CharSequence r19 = r18.zzq();
        r19.getClass();
        SpannableStringBuilder r20 = (SpannableStringBuilder) r19;
        zzamq[] r21 = (zzamq[]) r20.getSpans(0, r20.length(), zzamq.class);
        int r22 = r21.length;
        int r23 = 0;
    L13:
        if (r23 >= r22) goto L15;
        zzamq r24 = r21[r23];
        r20.replace(r20.getSpanStart(r24), r20.getSpanEnd(r24), "");
        r23 = r23 + 1;
        goto L13
    L15:
        int r25 = 0;
    L17:
        if (r25 >= r20.length()) goto L31;
        int r26 = r25 + 1;
        if (r20.charAt(r25) != ' ') goto L29;
        int r27 = r26;
    L22:
        if (r27 >= r20.length()) goto L26;
        if (r20.charAt(r27) != ' ') goto L26;
        r27 = r27 + 1;
    L26:
        int r28 = r27 - r26;
        if (r28 <= 0) goto L29;
        r20.delete(r25, r28 + r25);
    L29:
        r25 = r26;
        goto L17
    L31:
        if (r20.length() > 0) goto L33;
    L35:
        int r29 = 0;
    L37:
        if (r29 >= (r20.length() - 1)) goto L45;
        int r30 = r29 + 1;
        if (r20.charAt(r29) != '\n') goto L43;
        if (r20.charAt(r30) != ' ') goto L43;
        r20.delete(r30, r29 + 2);
    L43:
        r29 = r30;
        goto L37
    L45:
        if (r20.length() > 0) goto L47;
    L49:
        int r31 = 0;
    L51:
        if (r31 >= (r20.length() - 1)) goto L59;
        int r32 = r31 + 1;
        if (r20.charAt(r31) != ' ') goto L57;
        if (r20.charAt(r32) != '\n') goto L57;
        r20.delete(r31, r32);
    L57:
        r31 = r32;
        goto L51
    L59:
        if (r20.length() <= 0) goto L63;
        if (r20.charAt(r20.length() - 1) != '\n') goto L63;
        r20.delete(r20.length() - 1, r20.length());
    L63:
        r18.zze(r9.zzc, r9.zzd);
        r18.zzf(r9.zze);
        r18.zzh(r9.zzb);
        r18.zzk(r9.zzf);
        r18.zzn(r9.zzi, r9.zzh);
        r18.zzo(r9.zzj);
        r11.add(r18.zzp());
        goto L11
    L47:
        if (r20.charAt(r20.length() - 1) != ' ') goto L49;
        r20.delete(r20.length() - 1, r20.length());
        goto L49
    L33:
        if (r20.charAt(0) != ' ') goto L35;
        r20.delete(0, 1);
        goto L35
    L64:
        return r11;
    }

    public final void zzf(zzams r2) {
        if (this.zzm != null) goto L5;
        this.zzm = new ArrayList();
    L5:
        this.zzm.add(r2);
    }

    public final boolean zzg(long r11) {
        long r0 = this.zzd;
        if (r0 != (-9223372036854775807L)) goto L9;
        if (this.zze == (-9223372036854775807L)) goto L7;
        r0 = -9223372036854775807L;
    L7:
        return true;
    L9:
        if (r0 > r11) goto L13;
        if (this.zze == (-9223372036854775807L)) goto L7;
    L13:
        if (r0 == (-9223372036854775807L)) goto L15;
    L16:
        if (r0 <= r11) goto L18;
        return false;
    L18:
        if (r11 < this.zze) goto L7;
        return false;
    L15:
        if (r11 < this.zze) goto L7;
        goto L7
    }

    public final long[] zzh() {
        TreeSet r0 = new TreeSet();
        int r1 = 0;
        zzj(r0, false);
        long[] r2 = new long[r0.size()];
        Iterator r3 = r0.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        r2[r1] = ((Long) r3.next()).longValue();
        r1 = r1 + 1;
        goto L4
    L6:
        return r2;
    }
}
