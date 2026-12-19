package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.inmobi.commons.core.configs.AdConfig;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
public final class zzahq {
    public static final zzaho zza = null;

    static {
        zza = new zzahn();
    }

    @Nullable
    public static final zzcd zza(byte[] r11, int r12, zzaho r13, zzagr r14) {
        ArrayList r15 = new ArrayList();
        zzfu r0 = new zzfu(r11, r12);
        int r1 = 10;
        boolean r3 = false;
        if (r0.zzb() >= 10) goto L6;
        String r16 = "Data too short to be an ID3 tag";
    L5:
        zzfk.zzf("Id3Decoder", r16);
        zzahp r9 = null;
    L33:
        if (r9 != null) goto L35;
        return null;
    L35:
        int r17 = r0.zzd();
        if (zzahp.zzb(r9) != 2) goto L38;
        r1 = 6;
    L38:
        int r18 = zzahp.zza(r9);
        if (zzahp.zzc(r9) == false) goto L41;
        r18 = zze(r0, zzahp.zza(r9));
    L41:
        r0.zzJ(r17 + r18);
        if (zzk(r0, zzahp.zzb(r9), r1, false) == true) goto L51;
        if (zzahp.zzb(r9) == 4) goto L46;
    L48:
        zzfk.zzf("Id3Decoder", "Failed to validate ID3 tag with majorVersion=" + zzahp.zzb(r9));
        return null;
    L46:
        if (zzk(r0, 4, r1, true) == false) goto L48;
        r3 = true;
    L51:
        if (r0.zzb() < r1) goto L56;
        zzahr r19 = zzf(zzahp.zzb(r9), r0, r3, r1, r13);
        if (r19 == null) goto L51;
        r15.add(r19);
        goto L51
    L56:
        return new zzcd(r15);
    L6:
        int r110 = r0.zzo();
        if (r110 == 4801587) goto L9;
        r16 = "Unexpected first three bytes of ID3 tag header: 0x".concat(String.valueOf(String.format("%06X", new Object[]{Integer.valueOf(r110)})));
        goto L5
    L9:
        int r111 = r0.zzm();
        r0.zzL(1);
        int r7 = r0.zzm();
        int r8 = r0.zzl();
        if (r111 != 2) goto L15;
        if ((r7 & 64) == 0) goto L26;
        r16 = "Skipped ID3 tag with majorVersion=2 and undefined compression scheme";
    L26:
        if (r111 < 4) goto L28;
    L30:
        boolean r10 = false;
    L31:
        r9 = new zzahp(r111, r10, r8);
        goto L33
    L28:
        if ((r7 & TJ.FLAG_FORCESSE3) == 0) goto L30;
        r10 = true;
        goto L31
    L15:
        if (r111 == 3) goto L17;
        if (r111 == 4) goto L21;
        r16 = "Skipped ID3 tag with unsupported majorVersion=" + r111;
        goto L5
    L21:
        if ((r7 & 64) == 0) goto L24;
        int r20 = r0.zzl();
        r0.zzL(r20 - 4);
        r8 = r8 - r20;
    L24:
        if ((r7 & 16) == 0) goto L26;
        r8 = r8 - 10;
        goto L26
    L17:
        if ((r7 & 64) == 0) goto L26;
        int r21 = r0.zzg();
        r0.zzL(r21);
        r8 = r8 - (r21 + 4);
        goto L26
    }

    private static int zzb(int r1) {
        if (r1 != 0) goto L4;
        return 1;
    L4:
        if (r1 == 3) goto L10;
        return 2;
    L10:
        return 1;
    }

    private static int zzc(byte[] r2, int r3, int r4) {
        int r0 = zzd(r2, r3);
        if (r4 != 0) goto L5;
    L16:
        return r0;
    L5:
        if (r4 == 3) goto L16;
    L6:
        int r5 = r2.length;
        if (r0 >= (r5 - 1)) goto L15;
        int r6 = r0 + 1;
        if (((r0 - r3) % 2) != 0) goto L14;
        if (r2[r6] != 0) goto L14;
        return r0;
    L14:
        r0 = zzd(r2, r6);
        goto L6
    L15:
        return r5;
    }

    private static int zzd(byte[] r1, int r2) {
    L2:
        int r0 = r1.length;
        if (r2 >= r0) goto L8;
        if (r1[r2] == 0) goto L6;
        r2 = r2 + 1;
        goto L2
    L6:
        return r2;
    L8:
        return r0;
    }

    private static int zze(zzfu r5, int r6) {
        byte[] r0 = r5.zzM();
        int r7 = r5.zzd();
        int r1 = r7;
    L3:
        int r2 = r1 + 1;
        if (r2 >= (r7 + r6)) goto L11;
        if ((r0[r1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) != 255) goto L10;
        if (r0[r2] != 0) goto L10;
        System.arraycopy(r0, r1 + 2, r0, r2, (r6 - (r1 - r7)) - 2);
        r6 = r6 - 1;
    L10:
        r1 = r2;
        goto L3
    L11:
        return r6;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 15031. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @androidx.annotation.Nullable
    private static com.google.android.gms.internal.ads.zzahr zzf(int r35, com.google.android.gms.internal.ads.zzfu r36, boolean r37, int r38, @androidx.annotation.Nullable com.google.android.gms.internal.ads.zzaho r39) {
        /*  JADX ERROR: Simple mode code generation failed
            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0002: MOVE (r2v0 ?? I:??[OBJECT, ARRAY]) = (r36v0 ?? I:??[OBJECT, ARRAY]) A[DECLARE_VAR] in method: com.google.android.gms.internal.ads.zzahq.zzf(int, com.google.android.gms.internal.ads.zzfu, boolean, int, com.google.android.gms.internal.ads.zzaho):com.google.android.gms.internal.ads.zzahr, file: classes3.dex
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
            	at jadx.core.codegen.MethodGen.generateSimpleCode(MethodGen.java:348)
            	at jadx.core.codegen.MethodGen.addSimpleMethodCode(MethodGen.java:316)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:279)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
            	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
            	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
            	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
            	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
            	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
            	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
            	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
            	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
            	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
            	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
            	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
            	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
            	at jadx.core.ProcessClass.process(ProcessClass.java:89)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.ArgType.getPrimitiveType()" because "type" is null
            	at jadx.core.codegen.ClassGen.useType(ClassGen.java:564)
            	at jadx.core.codegen.InsnGen.useType(InsnGen.java:269)
            	at jadx.core.codegen.InsnGen.declareVar(InsnGen.java:166)
            	at jadx.core.codegen.InsnGen.declareVar(InsnGen.java:159)
            	at jadx.core.codegen.InsnGen.assignVar(InsnGen.java:152)
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:299)
            	... 31 more
            */
        /*
            Method dump skipped, instruction units count: 1503
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzahq.zzf(int, com.google.android.gms.internal.ads.zzfu, boolean, int, com.google.android.gms.internal.ads.zzaho):com.google.android.gms.internal.ads.zzahr");
    }

    private static zzgbc zzg(byte[] r6, int r7, int r8) {
        if (r8 >= r6.length) goto L5;
        zzgaz r0 = new zzgaz();
    L7:
        int r2 = zzc(r6, r8, r7);
        if (r8 >= r2) goto L10;
        int r5 = r2 - r8;
        r0.zzf(new String(r6, r8, r5, zzj(r7)));
        r8 = zzb(r7) + r2;
        goto L7
    L10:
        zzgbc r9 = r0.zzi();
        if (r9.isEmpty() == true) goto L13;
        return r9;
    L13:
        return zzgbc.zzn("");
    L5:
        return zzgbc.zzn("");
    }

    private static String zzh(byte[] r1, int r2, int r3, Charset r4) {
        if (r3 > r2) goto L4;
        return "";
    L4:
        if (r3 <= r1.length) goto L7;
        return "";
    L7:
        return new String(r1, r2, r3 - r2, r4);
    }

    private static String zzi(int r5, int r6, int r7, int r8, int r9) {
        if (r5 != 2) goto L6;
        return String.format(Locale.US, "%c%c%c", new Object[]{Integer.valueOf(r6), Integer.valueOf(r7), Integer.valueOf(r8)});
    L6:
        return String.format(Locale.US, "%c%c%c%c", new Object[]{Integer.valueOf(r6), Integer.valueOf(r7), Integer.valueOf(r8), Integer.valueOf(r9)});
    }

    private static Charset zzj(int r1) {
        if (r1 == 1) goto L15;
        if (r1 == 2) goto L13;
        if (r1 == 3) goto L11;
        return zzfxs.zzb;
    L11:
        return zzfxs.zzc;
    L13:
        return zzfxs.zzd;
    L15:
        return zzfxs.zzf;
    }

    private static boolean zzk(zzfu r21, int r22, int r23, boolean r24) {
        int r2 = r21.zzd();
    L53:
        boolean r4 = true;
        r4 = true;
        int r5 = 1;
        int r6 = 1;
        if (r21.zzb() < r23) goto L48;
        if (r22 < 3) goto L8;
        int r7 = r21.zzg();     // Catch: Throwable -> L50
        long r8 = r21.zzu();     // Catch: Throwable -> L50
        int r10 = r21.zzq();     // Catch: Throwable -> L50
    L10:
        if (r7 != 0) goto L16;
        if (r8 != 0) goto L16;
        if (r10 == 0) goto L48;
    L16:
        if (r22 != 4) goto L22;
        if (r24 == true) goto L22;
        if ((8421504 & r8) != 0) goto L20;
        long r13 = r8 & 255;     // Catch: Throwable -> L50
        long r15 = r8 >> 8;     // Catch: Throwable -> L50
        long r11 = ((r8 >> 16) & 255) << 14;     // Catch: Throwable -> L50
        r8 = ((r8 >> 24) << 21) | (r11 | (r13 | ((r15 & 255) << 7)));     // Catch: Throwable -> L50
    L20:
        r4 = false;
    L22:
        if (r22 == 4) goto L24;
        if (r22 == 3) goto L30;
        int r3 = 0;
    L37:
        r6 = 0;
    L38:
        if (r6 == 0) goto L41;
        r3 = r3 + 4;     // Catch: Throwable -> L50
    L41:
        if (r8 < r3) goto L20;
        if (r21.zzb() < r8) goto L20;
        r21.zzL((int) r8);     // Catch: Throwable -> L50
        goto L53
    L30:
        if ((r10 & 32) == 0) goto L32;
        r3 = 1;
    L34:
        if ((r10 & TJ.FLAG_FORCESSE3) == 0) goto L37;
    L32:
        r3 = 0;
        goto L34
    L24:
        if ((r10 & 64) != 0) goto L27;
        r5 = 0;
    L27:
        int r20 = r5;
        r6 = r10 & 1;     // Catch: Throwable -> L50
        r3 = r20;
        goto L38
    L8:
        r7 = r21.zzo();     // Catch: Throwable -> L50
        r8 = r21.zzo();     // Catch: Throwable -> L50
        r10 = 0;
    L48:
        r21.zzK(r2);
        return r4;
    L50:
        th = move-exception;
        r21.zzK(r2);
        throw th;
    }

    private static byte[] zzl(byte[] r0, int r1, int r2) {
        if (r2 > r1) goto L6;
        return zzgd.zzf;
    L6:
        return Arrays.copyOfRange(r0, r1, r2);
    }
}
