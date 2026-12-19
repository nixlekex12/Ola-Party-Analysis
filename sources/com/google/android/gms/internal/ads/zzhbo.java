package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzhbi;
import com.google.android.gms.internal.ads.zzhbo;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzhbo<MessageType extends zzhbo<MessageType, BuilderType>, BuilderType extends zzhbi<MessageType, BuilderType>> extends zzgzi<MessageType, BuilderType> {
    private static Map<Object, zzhbo<?, ?>> zzc;
    private int zzd;
    protected zzher zzt;

    static {
        zzc = new ConcurrentHashMap();
    }

    public zzhbo() {
        this.zzd = -1;
        this.zzt = zzher.zzc();
    }

    protected static zzhbq zzbA() {
        return zzgzp.zzd();
    }

    protected static zzhbq zzbB(zzhbq r1) {
        int r0 = r1.size();
        if (r0 != 0) goto L5;
        int r2 = 10;
    L7:
        return r1.zze(r2);
    L5:
        r2 = r0 + r0;
        goto L7
    }

    protected static zzhbr zzbC() {
        return zzhav.zze();
    }

    protected static zzhbr zzbD(zzhbr r1) {
        int r0 = r1.size();
        if (r0 != 0) goto L5;
        int r2 = 10;
    L7:
        return r1.zzg(r2);
    L5:
        r2 = r0 + r0;
        goto L7
    }

    protected static zzhbv zzbE() {
        return zzhbf.zze();
    }

    protected static zzhbv zzbF(zzhbv r1) {
        int r0 = r1.size();
        if (r0 != 0) goto L5;
        int r2 = 10;
    L7:
        return r1.zzg(r2);
    L5:
        r2 = r0 + r0;
        goto L7
    }

    protected static zzhbw zzbG() {
        return zzhbp.zzg();
    }

    protected static zzhbw zzbH(zzhbw r1) {
        int r0 = r1.size();
        if (r0 != 0) goto L5;
        int r2 = 10;
    L7:
        return r1.zzh(r2);
    L5:
        r2 = r0 + r0;
        goto L7
    }

    protected static zzhbz zzbI() {
        return zzhct.zzh();
    }

    protected static zzhbz zzbJ(zzhbz r1) {
        int r0 = r1.size();
        if (r0 != 0) goto L5;
        int r2 = 10;
    L7:
        return r1.zze(r2);
    L5:
        r2 = r0 + r0;
        goto L7
    }

    protected static <E> zzhca<E> zzbK() {
        return zzhdp.zzd();
    }

    protected static <E> zzhca<E> zzbL(zzhca<E> r1) {
        int r0 = r1.size();
        if (r0 != 0) goto L5;
        int r2 = 10;
    L7:
        return r1.zzf(r2);
    L5:
        r2 = r0 + r0;
        goto L7
    }

    static Object zzbQ(Method r0, Object r1, Object... r2) {
        return r0.invoke(r1, r2);
    L15:
        e = move-exception;
        throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e);
    L4:
        e = move-exception;
        Throwable r3 = e.getCause();
        if ((r3 instanceof RuntimeException) == true) goto L14;
        if ((r3 instanceof Error) == false) goto L12;
        throw ((Error) r3);
    L12:
        throw new RuntimeException("Unexpected exception thrown by generated accessor method.", r3);
    L14:
        throw ((RuntimeException) r3);
    }

    protected static Object zzbR(zzhde r1, String r2, Object[] r3) {
        return new zzhdq(r1, r2, r3);
    }

    static Method zzbS(Class r3, String r4, Class... r5) {
        return r3.getMethod(r4, r5);
    L4:
        e = move-exception;
        throw new RuntimeException("Generated message class \"" + r3.getName() + "\" missing method \"" + r4 + "\".", e);
    }

    static /* bridge */ /* synthetic */ zzhbm zzbd(zzhaw r0) {
        return zze(r0);
    }

    public static <ContainingType extends zzhde, Type> zzhbm<ContainingType, Type> zzbe(ContainingType r13, zzhde r14, zzhbt r15, int r16, zzhfg r17, boolean r18, Class r19) {
        return new zzhbm(r13, Collections.emptyList(), r14, new zzhbl(r15, r16, r17, true, r18), r19);
    }

    public static <ContainingType extends zzhde, Type> zzhbm<ContainingType, Type> zzbf(ContainingType r8, Type r9, zzhde r10, zzhbt r11, int r12, zzhfg r13, Class r14) {
        return new zzhbm(r8, r9, r10, new zzhbl(r11, r12, r13, false, false), r14);
    }

    static /* bridge */ /* synthetic */ zzhbo zzbg(zzhbo r0, byte[] r1, int r2, int r3, zzhay r4) {
        return zzi(r0, r1, r2, r3, r4);
    }

    static <T extends zzhbo> T zzbh(Class<T> r3) {
        zzhbo<?, ?> r0 = zzc.get(r3);
        if (r0 == null) goto L16;
    L9:
        if (r0 != null) goto L15;
        r0 = ((zzhbo) zzhfa.zzg(r3)).zzbi();
        if (r0 == null) goto L14;
        zzc.put(r3, r0);
        goto L15
    L14:
        throw new IllegalStateException();
    L15:
        return r0;
    L16:
        Class.forName(r3.getName(), true, r3.getClassLoader());     // Catch: ClassNotFoundException -> L6
        r0 = zzc.get(r3);
    L6:
        e = move-exception;
        throw new IllegalStateException("Class initialization cannot fail.", e);
    }

    protected static <T extends zzhbo<T, ?>> T zzbk(T r1, InputStream r2) throws zzhcd {
        T r3 = (T) zzg(r1, r2, zzhay.zza);
        zzf(r3);
        return r3;
    }

    protected static <T extends zzhbo<T, ?>> T zzbl(T r0, InputStream r1, zzhay r2) throws zzhcd {
        T r3 = (T) zzg(r0, r1, r2);
        zzf(r3);
        return r3;
    }

    protected static <T extends zzhbo<T, ?>> T zzbm(T r1, zzhac r2) throws zzhcd {
        T r3 = (T) zzbr(r1, r2, zzhay.zza);
        zzf(r3);
        return r3;
    }

    protected static <T extends zzhbo<T, ?>> T zzbn(T r1, zzham r2) throws zzhcd {
        return (T) zzbs(r1, r2, zzhay.zza);
    }

    protected static <T extends zzhbo<T, ?>> T zzbo(T r1, InputStream r2) throws zzhcd {
        T r3 = (T) zzbz(r1, zzham.zzI(r2, 4096), zzhay.zza);
        zzf(r3);
        return r3;
    }

    protected static <T extends zzhbo<T, ?>> T zzbp(T r1, ByteBuffer r2) throws zzhcd {
        return (T) zzbv(r1, r2, zzhay.zza);
    }

    protected static <T extends zzhbo<T, ?>> T zzbq(T r3, byte[] r4) throws zzhcd {
        T r5 = (T) zzi(r3, r4, 0, r4.length, zzhay.zza);
        zzf(r5);
        return r5;
    }

    protected static <T extends zzhbo<T, ?>> T zzbr(T r0, zzhac r1, zzhay r2) throws zzhcd {
        T r3 = (T) zzh(r0, r1, r2);
        zzf(r3);
        return r3;
    }

    protected static <T extends zzhbo<T, ?>> T zzbs(T r0, zzham r1, zzhay r2) throws zzhcd {
        T r3 = (T) zzbz(r0, r1, r2);
        zzf(r3);
        return r3;
    }

    protected static <T extends zzhbo<T, ?>> T zzbu(T r1, InputStream r2, zzhay r3) throws zzhcd {
        T r4 = (T) zzbz(r1, zzham.zzI(r2, 4096), r3);
        zzf(r4);
        return r4;
    }

    protected static <T extends zzhbo<T, ?>> T zzbv(T r4, ByteBuffer r5, zzhay r6) throws zzhcd {
        int r0 = zzham.zzd;
        boolean r1 = false;
        if (r5.hasArray() == false) goto L6;
        zzham r7 = zzham.zzJ(r5.array(), r5.arrayOffset() + r5.position(), r5.remaining(), false);
    L11:
        T r8 = (T) zzbs(r4, r7, r6);
        zzf(r8);
        return r8;
    L6:
        if (r5.isDirect() == true) goto L8;
    L10:
        int r2 = r5.remaining();
        byte[] r3 = new byte[r2];
        r5.duplicate().get(r3);
        r7 = zzham.zzJ(r3, 0, r2, true);
        goto L11
    L8:
        if (zzhfa.zzB() == false) goto L10;
        r7 = new zzhak(r5, r1, null);
        goto L11
    }

    protected static <T extends zzhbo<T, ?>> T zzbx(T r2, byte[] r3, zzhay r4) throws zzhcd {
        T r5 = (T) zzi(r2, r3, 0, r3.length, r4);
        zzf(r5);
        return r5;
    }

    protected static <T extends zzhbo<T, ?>> T zzby(T r1, zzham r2) throws zzhcd {
        return (T) zzbz(r1, r2, zzhay.zza);
    }

    static <T extends zzhbo<T, ?>> T zzbz(T r2, zzham r3, zzhay r4) throws zzhcd {
        T r5 = (T) r2.zzbj();
        zzhdz r0 = zzhdo.zza().zzb(r5.getClass());     // Catch: RuntimeException -> L5 IOException -> L11 zzhep -> L18 zzhcd -> L21
        r0.zzh(r5, zzhan.zzq(r3), r4);     // Catch: RuntimeException -> L5 IOException -> L11 zzhep -> L18 zzhcd -> L21
        r0.zzf(r5);     // Catch: RuntimeException -> L5 IOException -> L11 zzhep -> L18 zzhcd -> L21
        return r5;
    L21:
        e = e;
        if (e.zzl() == false) goto L25;
        e = new zzhcd(e);
    L25:
        e.zzh(r5);
        throw e;
    L18:
        e = move-exception;
        zzhcd r6 = e.zza();
        r6.zzh(r5);
        throw r6;
    L11:
        e = move-exception;
        if ((e.getCause() instanceof zzhcd) == true) goto L15;
        zzhcd r7 = new zzhcd(e);
        r7.zzh(r5);
        throw r7;
    L15:
        throw ((zzhcd) e.getCause());
    L5:
        e = move-exception;
        if ((e.getCause() instanceof zzhcd) == true) goto L9;
        throw e;
    L9:
        throw ((zzhcd) e.getCause());
    }

    private int zzc(zzhdz<?> r2) {
        if (r2 != null) goto L6;
        Class<?> r3 = getClass();
        return zzhdo.zza().zzb(r3).zza(this);
    L6:
        return r2.zza(this);
    }

    protected static <T extends zzhbo> void zzca(Class<T> r1, T r2) {
        r2.zzbW();
        zzc.put(r1, r2);
    }

    protected static final <T extends zzhbo<T, ?>> boolean zzcd(T r3, boolean r4) {
        byte r0 = ((Byte) r3.zzbO(zzhbn.zza)).byteValue();
        if (r0 != 1) goto L5;
        return true;
    L5:
        if (r0 != 0) goto L8;
        return false;
    L8:
        boolean r1 = zzhdo.zza().zzb(r3.getClass()).zzl(r3);
        if (r4 == false) goto L14;
        if (true == r1) goto L12;
        T r5 = null;
    L13:
        r3.zzbP(zzhbn.zzb, r5);
        goto L14
    L12:
        r5 = r3;
    L14:
        return r1;
    }

    private static <MessageType extends zzhbk<MessageType, BuilderType>, BuilderType, T> zzhbm<MessageType, T> zze(zzhaw<MessageType, T> r0) {
        return (zzhbm) r0;
    }

    private static <T extends zzhbo<T, ?>> T zzf(T r1) throws zzhcd {
        if (r1 != null) goto L4;
    L8:
        return r1;
    L4:
        if (r1.zzbw() == true) goto L8;
        zzhcd r0 = r1.zzaP().zza();
        r0.zzh(r1);
        throw r0;
    }

    private static <T extends zzhbo<T, ?>> T zzg(T r2, InputStream r3, zzhay r4) throws zzhcd {
        int r0 = r3.read();     // Catch: IOException -> L13 zzhcd -> L16
        if (r0 != (-1)) goto L6;
        return null;
    L6:
        zzham r5 = zzham.zzI(new zzgzg(r3, zzham.zzG(r0, r3)), 4096);
        T r6 = (T) zzbz(r2, r5, r4);
        r5.zzz(0);     // Catch: zzhcd -> L10
        return r6;
    L10:
        e = move-exception;
        e.zzh(r6);
        throw e;
    L16:
        e = move-exception;
        if (e.zzl() == true) goto L20;
        throw e;
    L20:
        throw new zzhcd(e);
    L13:
        e = move-exception;
        throw new zzhcd(e);
    }

    private static <T extends zzhbo<T, ?>> T zzh(T r0, zzhac r1, zzhay r2) throws zzhcd {
        zzham r3 = r1.zzl();
        T r4 = (T) zzbz(r0, r3, r2);
        r3.zzz(0);     // Catch: zzhcd -> L5
        return r4;
    L5:
        e = move-exception;
        e.zzh(r4);
        throw e;
    }

    private static <T extends zzhbo<T, ?>> T zzi(T r7, byte[] r8, int r9, int r10, zzhay r11) throws zzhcd {
        T r12 = (T) r7.zzbj();
        zzhdz r6 = zzhdo.zza().zzb(r12.getClass());     // Catch: IndexOutOfBoundsException -> L5 IOException -> L7 zzhep -> L14 zzhcd -> L17
        r6.zzi(r12, r8, r9, r9 + r10, new zzgzn(r11));     // Catch: IndexOutOfBoundsException -> L5 IOException -> L7 zzhep -> L14 zzhcd -> L17
        r6.zzf(r12);     // Catch: IndexOutOfBoundsException -> L5 IOException -> L7 zzhep -> L14 zzhcd -> L17
        return r12;
    L17:
        e = e;
        if (e.zzl() == false) goto L21;
        e = new zzhcd(e);
    L21:
        e.zzh(r12);
        throw e;
    L14:
        e = move-exception;
        zzhcd r13 = e.zza();
        r13.zzh(r12);
        throw r13;
    L7:
        e = move-exception;
        if ((e.getCause() instanceof zzhcd) == true) goto L11;
        zzhcd r14 = new zzhcd(e);
        r14.zzh(r12);
        throw r14;
    L11:
        throw ((zzhcd) e.getCause());
    L5:
        zzhcd r15 = zzhcd.zzj();
        r15.zzh(r12);
        throw r15;
    }

    private void zzj() {
        if (this.zzt != zzher.zzc()) goto L6;
        this.zzt = zzher.zzf();
        return;
    }

    public boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if (r4 != null) goto L9;
        return false;
    L9:
        if (getClass() == r4.getClass()) goto L11;
        return false;
    L11:
        Class<?> r0 = getClass();
        return zzhdo.zza().zzb(r0).zzk(this, (zzhbo) r4);
    }

    public int hashCode() {
        if (zzce() == false) goto L7;
        return zzaW();
    L7:
        if (zzcc() == false) goto L10;
        zzcb(zzaW());
    L10:
        return zzaX();
    }

    public String toString() {
        return zzhdg.zza(this, super.toString());
    }

    @Override // com.google.android.gms.internal.ads.zzgzi
    int zzaL() {
        return this.zzd & Integer.MAX_VALUE;
    }

    @Override // com.google.android.gms.internal.ads.zzgzi
    int zzaM(zzhdz r4) {
        if (zzce() == false) goto L10;
        int r5 = zzc(r4);
        if (r5 < 0) goto L8;
        return r5;
    L8:
        throw new IllegalStateException("serialized size must be non-negative, was " + r5);
    L10:
        if (zzaL() != Integer.MAX_VALUE) goto L12;
        int r6 = zzc(r4);
        zzaS(r6);
        return r6;
    L12:
        return zzaL();
    }

    @Override // com.google.android.gms.internal.ads.zzgzi
    public zzhdj zzaO() {
        throw new UnsupportedOperationException("Lite does not support the mutable API.");
    }

    @Override // com.google.android.gms.internal.ads.zzgzi
    void zzaS(int r4) {
        if (r4 < 0) goto L6;
        this.zzd = r4 | (this.zzd & Integer.MIN_VALUE);
        return;
    L6:
        throw new IllegalStateException("serialized size must be non-negative, was " + r4);
    }

    int zzaW() {
        return zzhdo.zza().zzb(getClass()).zzb(this);
    }

    int zzaX() {
        return this.zzq;
    }

    @Override // com.google.android.gms.internal.ads.zzhde
    public int zzaY() {
        return zzaM(null);
    }

    protected final <MessageType extends zzhbo<MessageType, BuilderType>, BuilderType extends zzhbi<MessageType, BuilderType>> BuilderType zzaZ() {
        return (BuilderType) zzbO(zzhbn.zze);
    }

    public final zzhdm<MessageType> zzbM() {
        return (zzhdm) zzbO(zzhbn.zzg);
    }

    Object zzbN() throws Exception {
        return zzbO(zzhbn.zzc);
    }

    protected Object zzbO(zzhbn r2) {
        return zzde(r2, null, null);
    }

    protected Object zzbP(zzhbn r2, Object r3) {
        return zzde(r2, r3, null);
    }

    void zzbT() {
        this.zzq = 0;
    }

    void zzbU() {
        zzaS(Integer.MAX_VALUE);
    }

    protected void zzbV() {
        zzhdo.zza().zzb(getClass()).zzf(this);
        zzbW();
    }

    void zzbW() {
        this.zzd &= Integer.MAX_VALUE;
    }

    protected void zzbX(int r2, zzhac r3) {
        zzj();
        zzher r0 = this.zzt;
        r0.zzg();
        if (r2 == 0) goto L7;
        r0.zzj((r2 << 3) | 2, r3);
        return;
    L7:
        throw new IllegalArgumentException("Zero is not a valid field number.");
    }

    protected final void zzbY(zzher r2) {
        this.zzt = zzher.zze(this.zzt, r2);
    }

    protected void zzbZ(int r4, int r5) {
        zzj();
        zzher r0 = this.zzt;
        r0.zzg();
        if (r4 == 0) goto L7;
        r0.zzj(r4 << 3, Long.valueOf(r5));
        return;
    L7:
        throw new IllegalArgumentException("Zero is not a valid field number.");
    }

    protected final <MessageType extends zzhbo<MessageType, BuilderType>, BuilderType extends zzhbi<MessageType, BuilderType>> BuilderType zzba(MessageType r2) {
        BuilderType r0 = (BuilderType) zzaZ();
        r0.zzbj(r2);
        return r0;
    }

    public final BuilderType zzbb() {
        return (BuilderType) zzbO(zzhbn.zze);
    }

    public final BuilderType zzbc() {
        BuilderType r0 = (BuilderType) zzbO(zzhbn.zze);
        r0.zzbj(this);
        return r0;
    }

    public final MessageType zzbi() {
        return (MessageType) zzbO(zzhbn.zzf);
    }

    MessageType zzbj() {
        return (MessageType) zzbO(zzhbn.zzd);
    }

    @Override // com.google.android.gms.internal.ads.zzhdf
    public /* bridge */ /* synthetic */ zzhde zzbt() {
        return zzbi();
    }

    @Override // com.google.android.gms.internal.ads.zzhdf
    public final boolean zzbw() {
        return zzcd(this, true);
    }

    @Override // com.google.android.gms.internal.ads.zzhde
    public /* bridge */ /* synthetic */ zzhdd zzcY() {
        return zzbb();
    }

    @Override // com.google.android.gms.internal.ads.zzhde
    public /* bridge */ /* synthetic */ zzhdd zzcZ() {
        return zzbc();
    }

    void zzcb(int r1) {
        this.zzq = r1;
    }

    boolean zzcc() {
        if (zzaX() != 0) goto L6;
        return true;
    L6:
        return false;
    }

    boolean zzce() {
        if ((this.zzd & Integer.MIN_VALUE) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    protected boolean zzcf(int r3, zzham r4) throws IOException {
        if ((r3 & 7) != 4) goto L6;
        return false;
    L6:
        zzj();
        return this.zzt.zzm(r3, r4);
    }

    @Override // com.google.android.gms.internal.ads.zzhde
    public void zzda(zzhat r3) throws IOException {
        zzhdo.zza().zzb(getClass()).zzj(this, zzhau.zza(r3));
    }

    protected abstract Object zzde(zzhbn r1, Object r2, Object r3);
}
