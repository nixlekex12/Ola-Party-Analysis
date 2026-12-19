package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import okio.Segment;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbdv {

    /* JADX INFO: renamed from: com.google.android.gms.internal.ads.zzbdv$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] zza = null;

        static {
            int[] r0 = new int[zzhbn.values().length];
            zza = r0;
            r0[zzhbn.zzd.ordinal()] = 1;     // Catch: NoSuchFieldError -> L11
        L18:
            zza[zzhbn.zze.ordinal()] = 2;     // Catch: NoSuchFieldError -> L12
        L22:
            zza[zzhbn.zzc.ordinal()] = 3;     // Catch: NoSuchFieldError -> L13
        L30:
            zza[zzhbn.zzf.ordinal()] = 4;     // Catch: NoSuchFieldError -> L14
        L20:
            zza[zzhbn.zzg.ordinal()] = 5;     // Catch: NoSuchFieldError -> L15
        L24:
            zza[zzhbn.zza.ordinal()] = 6;     // Catch: NoSuchFieldError -> L16
        L26:
            zza[zzhbn.zzb.ordinal()] = 7;     // Catch: NoSuchFieldError -> L17
            return;
        }
    }

    public final class zza extends zzhbo<zza, zzb> implements zzf {
        private static final zza zzl = null;
        private static volatile zzhdm<zza> zzm;
        private zzx zzA;
        private zzz zzB;
        private zzhca<zzat> zzC;
        private int zzn;
        private int zzo;
        private int zzp;
        private zzg zzu;
        private zzi zzv;
        private zzhca<zzd> zzw;
        private zzk zzx;
        private zzah zzy;
        private zzac zzz;

        /* JADX INFO: renamed from: com.google.android.gms.internal.ads.zzbdv$zza$zza, reason: collision with other inner class name */
        public final enum EnumC0351zza extends Enum<EnumC0351zza> implements zzhbs {
            public static final EnumC0351zza zza = null;
            public static final EnumC0351zza zzb = null;
            public static final EnumC0351zza zzc = null;
            public static final EnumC0351zza zzd = null;
            public static final EnumC0351zza zze = null;
            public static final EnumC0351zza zzf = null;
            public static final EnumC0351zza zzg = null;
            public static final EnumC0351zza zzh = null;
            public static final EnumC0351zza zzi = null;
            public static final EnumC0351zza zzj = null;
            public static final EnumC0351zza zzk = null;
            public static final EnumC0351zza zzl = null;
            private static final zzhbt<EnumC0351zza> zzy = null;
            private static final /* synthetic */ EnumC0351zza[] zzz = null;
            private final int zzA;

            /* JADX INFO: renamed from: com.google.android.gms.internal.ads.zzbdv$zza$zza$zza, reason: collision with other inner class name */
            final class C0352zza implements zzhbu {
                static final zzhbu zza = null;

                static {
                    zza = new C0352zza();
                }

                private C0352zza() {
                }

                @Override // com.google.android.gms.internal.ads.zzhbu
                public boolean zza(int r1) {
                    if (EnumC0351zza.zzb(r1) == null) goto L6;
                    return true;
                L6:
                    return false;
                }
            }

            static {
                zza = new EnumC0351zza("AD_INITIATER_UNSPECIFIED", 0, 0);
                zzb = new EnumC0351zza("BANNER", 1, 1);
                zzc = new EnumC0351zza("DFP_BANNER", 2, 2);
                zzd = new EnumC0351zza("INTERSTITIAL", 3, 3);
                zze = new EnumC0351zza("DFP_INTERSTITIAL", 4, 4);
                zzf = new EnumC0351zza("NATIVE_EXPRESS", 5, 5);
                zzg = new EnumC0351zza("AD_LOADER", 6, 6);
                zzh = new EnumC0351zza("REWARD_BASED_VIDEO_AD", 7, 7);
                zzi = new EnumC0351zza("BANNER_SEARCH_ADS", 8, 8);
                zzj = new EnumC0351zza("GOOGLE_MOBILE_ADS_SDK_ADAPTER", 9, 9);
                zzk = new EnumC0351zza("APP_OPEN", 10, 10);
                zzl = new EnumC0351zza("REWARDED_INTERSTITIAL", 11, 11);
                zzz = zzf();
                zzy = new AnonymousClass1();
            }

            private EnumC0351zza(String r1, int r2, int r3) {
                super(r1, r2);
                this.zzA = r3;
            }

            public static EnumC0351zza[] values() {
                return (EnumC0351zza[]) zzz.clone();
            }

            public static EnumC0351zza zzb(int r0) {
                switch(r0) {
                    case 0: goto L28;
                    case 1: goto L26;
                    case 2: goto L24;
                    case 3: goto L22;
                    case 4: goto L20;
                    case 5: goto L18;
                    case 6: goto L16;
                    case 7: goto L14;
                    case 8: goto L12;
                    case 9: goto L10;
                    case 10: goto L8;
                    case 11: goto L6;
                    default: goto L3;
                };
            L3:
                return null;
            L6:
                return zzl;
            L8:
                return zzk;
            L10:
                return zzj;
            L12:
                return zzi;
            L14:
                return zzh;
            L16:
                return zzg;
            L18:
                return zzf;
            L20:
                return zze;
            L22:
                return zzd;
            L24:
                return zzc;
            L26:
                return zzb;
            L28:
                return zza;
            }

            public static EnumC0351zza zzc(String r1) {
                return (EnumC0351zza) Enum.valueOf(EnumC0351zza.class, r1);
            }

            public static zzhbt<EnumC0351zza> zzd() {
                return zzy;
            }

            public static zzhbu zze() {
                return C0352zza.zza;
            }

            private static /* synthetic */ EnumC0351zza[] zzf() {
                return new EnumC0351zza[]{zza, zzb, zzc, zzd, zze, zzf, zzg, zzh, zzi, zzj, zzk, zzl};
            }

            @Override // java.lang.Enum
            public final String toString() {
                return Integer.toString(zza());
            }

            @Override // com.google.android.gms.internal.ads.zzhbs
            public final int zza() {
                return this.zzA;
            }
        }

        public final class zzb extends zzhbi<zza, zzb> implements zzf {
            private zzb() {
                super(zza.zzf());
            }

            /* synthetic */ zzb(AnonymousClass1 r1) {
                this();
            }

            public zzb zzA(zzac r2) {
                zzbu();
                zza.zzV((zza) this.zza, r2);
                return this;
            }

            public zzb zzB(zzg r2) {
                zzbu();
                zza.zzD((zza) this.zza, r2);
                return this;
            }

            public zzb zzC(zzi r2) {
                zzbu();
                zza.zzG((zza) this.zza, r2);
                return this;
            }

            public zzb zzD(zzah r2) {
                zzbu();
                zza.zzS((zza) this.zza, r2);
                return this;
            }

            public zzb zzE(zzk r2) {
                zzbu();
                zza.zzP((zza) this.zza, r2);
                return this;
            }

            public zzb zzF(int r2) {
                zzbu();
                zza.zzN((zza) this.zza, r2);
                return this;
            }

            public zzb zzG(int r2) {
                zzbu();
                zza.zzaD((zza) this.zza, r2);
                return this;
            }

            public zzb zzH(EnumC0351zza r2) {
                zzbu();
                zza.zzy((zza) this.zza, r2);
                return this;
            }

            public zzb zzI(zzx.zza r2) {
                zzbu();
                zza.zzX((zza) this.zza, r2.zzbn());
                return this;
            }

            public zzb zzJ(zzx r2) {
                zzbu();
                zza.zzX((zza) this.zza, r2);
                return this;
            }

            public zzb zzK(zzq r2) {
                zzbu();
                zza.zzA((zza) this.zza, r2);
                return this;
            }

            public zzb zzL(zzz.zza r2) {
                zzbu();
                zza.zzaa((zza) this.zza, r2.zzbn());
                return this;
            }

            public zzb zzM(zzz r2) {
                zzbu();
                zza.zzaa((zza) this.zza, r2);
                return this;
            }

            public zzb zzN(zzac.zza r2) {
                zzbu();
                zza.zzU((zza) this.zza, r2.zzbn());
                return this;
            }

            public zzb zzO(zzac r2) {
                zzbu();
                zza.zzU((zza) this.zza, r2);
                return this;
            }

            public zzb zzP(int r2, zzd.zzb r3) {
                zzbu();
                zza.zzI((zza) this.zza, r2, r3.zzbn());
                return this;
            }

            public zzb zzQ(int r2, zzd r3) {
                zzbu();
                zza.zzI((zza) this.zza, r2, r3);
                return this;
            }

            public zzb zzR(zzg.zza r2) {
                zzbu();
                zza.zzC((zza) this.zza, r2.zzbn());
                return this;
            }

            public zzb zzS(zzg r2) {
                zzbu();
                zza.zzC((zza) this.zza, r2);
                return this;
            }

            public zzb zzT(zzi.zza r2) {
                zzbu();
                zza.zzF((zza) this.zza, r2.zzbn());
                return this;
            }

            public zzb zzU(zzi r2) {
                zzbu();
                zza.zzF((zza) this.zza, r2);
                return this;
            }

            public zzb zzV(zzah.zza r2) {
                zzbu();
                zza.zzR((zza) this.zza, r2.zzbn());
                return this;
            }

            public zzb zzW(zzah r2) {
                zzbu();
                zza.zzR((zza) this.zza, r2);
                return this;
            }

            public zzb zzX(zzk.zza r2) {
                zzbu();
                zza.zzO((zza) this.zza, r2.zzbn());
                return this;
            }

            public zzb zzY(zzk r2) {
                zzbu();
                zza.zzO((zza) this.zza, r2);
                return this;
            }

            public zzb zzZ(int r2, zzat.zza r3) {
                zzbu();
                zza.zzay((zza) this.zza, r2, r3.zzbn());
                return this;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzf
            public int zza() {
                return ((zza) this.zza).zza();
            }

            public zzb zzaa(int r2, zzat r3) {
                zzbu();
                zza.zzay((zza) this.zza, r2, r3);
                return this;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzf
            public zzd zzab(int r2) {
                return ((zza) this.zza).zzab(r2);
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzf
            public zzg zzac() {
                return ((zza) this.zza).zzac();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzf
            public zzi zzad() {
                return ((zza) this.zza).zzad();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzf
            public zzk zzae() {
                return ((zza) this.zza).zzae();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzf
            public zzq zzaf() {
                return ((zza) this.zza).zzaf();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzf
            public zzx zzag() {
                return ((zza) this.zza).zzag();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzf
            public zzz zzah() {
                return ((zza) this.zza).zzah();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzf
            public zzac zzai() {
                return ((zza) this.zza).zzai();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzf
            public zzah zzaj() {
                return ((zza) this.zza).zzaj();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzf
            public zzat zzak(int r2) {
                return ((zza) this.zza).zzak(r2);
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzf
            public List<zzd> zzal() {
                return Collections.unmodifiableList(((zza) this.zza).zzal());
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzf
            public List<zzat> zzam() {
                return Collections.unmodifiableList(((zza) this.zza).zzam());
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzf
            public boolean zzan() {
                return ((zza) this.zza).zzan();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzf
            public boolean zzao() {
                return ((zza) this.zza).zzao();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzf
            public boolean zzap() {
                return ((zza) this.zza).zzap();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzf
            public boolean zzaq() {
                return ((zza) this.zza).zzaq();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzf
            public boolean zzar() {
                return ((zza) this.zza).zzar();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzf
            public boolean zzas() {
                return ((zza) this.zza).zzas();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzf
            public boolean zzat() {
                return ((zza) this.zza).zzat();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzf
            public boolean zzau() {
                return ((zza) this.zza).zzau();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzf
            public boolean zzav() {
                return ((zza) this.zza).zzav();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzf
            public int zzb() {
                return ((zza) this.zza).zzb();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzf
            public EnumC0351zza zzc() {
                return ((zza) this.zza).zzc();
            }

            public zzb zzd(Iterable<? extends zzd> r2) {
                zzbu();
                zza.zzL((zza) this.zza, r2);
                return this;
            }

            public zzb zze(Iterable<? extends zzat> r2) {
                zzbu();
                zza.zzaB((zza) this.zza, r2);
                return this;
            }

            public zzb zzf(zzd.zzb r2) {
                zzbu();
                zza.zzJ((zza) this.zza, r2.zzbn());
                return this;
            }

            public zzb zzg(zzd r2) {
                zzbu();
                zza.zzJ((zza) this.zza, r2);
                return this;
            }

            public zzb zzh(int r2, zzd.zzb r3) {
                zzbu();
                zza.zzK((zza) this.zza, r2, r3.zzbn());
                return this;
            }

            public zzb zzi(int r2, zzd r3) {
                zzbu();
                zza.zzK((zza) this.zza, r2, r3);
                return this;
            }

            public zzb zzj(zzat.zza r2) {
                zzbu();
                zza.zzaz((zza) this.zza, r2.zzbn());
                return this;
            }

            public zzb zzk(zzat r2) {
                zzbu();
                zza.zzaz((zza) this.zza, r2);
                return this;
            }

            public zzb zzl(int r2, zzat.zza r3) {
                zzbu();
                zza.zzaA((zza) this.zza, r2, r3.zzbn());
                return this;
            }

            public zzb zzm(int r2, zzat r3) {
                zzbu();
                zza.zzaA((zza) this.zza, r2, r3);
                return this;
            }

            public zzb zzn() {
                zzbu();
                zza.zzz((zza) this.zza);
                return this;
            }

            public zzb zzo() {
                zzbu();
                zza.zzZ((zza) this.zza);
                return this;
            }

            public zzb zzp() {
                zzbu();
                zza.zzB((zza) this.zza);
                return this;
            }

            public zzb zzq() {
                zzbu();
                zza.zzax((zza) this.zza);
                return this;
            }

            public zzb zzr() {
                zzbu();
                zza.zzW((zza) this.zza);
                return this;
            }

            public zzb zzs() {
                zzbu();
                zza.zzM((zza) this.zza);
                return this;
            }

            public zzb zzt() {
                zzbu();
                zza.zzE((zza) this.zza);
                return this;
            }

            public zzb zzu() {
                zzbu();
                zza.zzH((zza) this.zza);
                return this;
            }

            public zzb zzv() {
                zzbu();
                zza.zzT((zza) this.zza);
                return this;
            }

            public zzb zzw() {
                zzbu();
                zza.zzQ((zza) this.zza);
                return this;
            }

            public zzb zzx() {
                zzbu();
                zza.zzaC((zza) this.zza);
                return this;
            }

            public zzb zzy(zzx r2) {
                zzbu();
                zza.zzY((zza) this.zza, r2);
                return this;
            }

            public zzb zzz(zzz r2) {
                zzbu();
                zza.zzaw((zza) this.zza, r2);
                return this;
            }
        }

        static {
            zza r0 = new zza();
            zzl = r0;
            zzhbo.zzca(zza.class, r0);
        }

        private zza() {
            this.zzp = 1000;
            this.zzw = zzhbo.zzbK();
            this.zzC = zzhbo.zzbK();
        }

        static /* synthetic */ void zzA(zza r0, zzq r1) {
            r0.zzcD(r1);
        }

        static /* synthetic */ void zzB(zza r0) {
            r0.zzch();
        }

        static /* synthetic */ void zzC(zza r0, zzg r1) {
            r0.zzcH(r1);
        }

        static /* synthetic */ void zzD(zza r0, zzg r1) {
            r0.zzcv(r1);
        }

        static /* synthetic */ void zzE(zza r0) {
            r0.zzcl();
        }

        static /* synthetic */ void zzF(zza r0, zzi r1) {
            r0.zzcI(r1);
        }

        static /* synthetic */ void zzG(zza r0, zzi r1) {
            r0.zzcw(r1);
        }

        static /* synthetic */ void zzH(zza r0) {
            r0.zzcm();
        }

        static /* synthetic */ void zzI(zza r0, int r1, zzd r2) {
            r0.zzcG(r1, r2);
        }

        static /* synthetic */ void zzJ(zza r0, zzd r1) {
            r0.zzaG(r1);
        }

        static /* synthetic */ void zzK(zza r0, int r1, zzd r2) {
            r0.zzaH(r1, r2);
        }

        static /* synthetic */ void zzL(zza r0, Iterable r1) {
            r0.zzaE(r1);
        }

        static /* synthetic */ void zzM(zza r0) {
            r0.zzck();
        }

        static /* synthetic */ void zzN(zza r0, int r1) {
            r0.zzcz(r1);
        }

        static /* synthetic */ void zzO(zza r0, zzk r1) {
            r0.zzcK(r1);
        }

        static /* synthetic */ void zzP(zza r0, zzk r1) {
            r0.zzcy(r1);
        }

        static /* synthetic */ void zzQ(zza r0) {
            r0.zzco();
        }

        static /* synthetic */ void zzR(zza r0, zzah r1) {
            r0.zzcJ(r1);
        }

        static /* synthetic */ void zzS(zza r0, zzah r1) {
            r0.zzcx(r1);
        }

        static /* synthetic */ void zzT(zza r0) {
            r0.zzcn();
        }

        static /* synthetic */ void zzU(zza r0, zzac r1) {
            r0.zzcF(r1);
        }

        static /* synthetic */ void zzV(zza r0, zzac r1) {
            r0.zzcu(r1);
        }

        static /* synthetic */ void zzW(zza r0) {
            r0.zzcj();
        }

        static /* synthetic */ void zzX(zza r0, zzx r1) {
            r0.zzcC(r1);
        }

        static /* synthetic */ void zzY(zza r0, zzx r1) {
            r0.zzcs(r1);
        }

        static /* synthetic */ void zzZ(zza r0) {
            r0.zzcg();
        }

        static /* synthetic */ void zzaA(zza r0, int r1, zzat r2) {
            r0.zzaJ(r1, r2);
        }

        static /* synthetic */ void zzaB(zza r0, Iterable r1) {
            r0.zzaF(r1);
        }

        static /* synthetic */ void zzaC(zza r0) {
            r0.zzcp();
        }

        static /* synthetic */ void zzaD(zza r0, int r1) {
            r0.zzcA(r1);
        }

        private void zzaE(Iterable<? extends zzd> r2) {
            zzcq();
            zzgzi.zzaQ(r2, this.zzw);
        }

        private void zzaF(Iterable<? extends zzat> r2) {
            zzcr();
            zzgzi.zzaQ(r2, this.zzC);
        }

        private void zzaG(zzd r2) {
            r2.getClass();
            zzcq();
            this.zzw.add(r2);
        }

        private void zzaH(int r2, zzd r3) {
            r3.getClass();
            zzcq();
            this.zzw.add(r2, r3);
        }

        private void zzaI(zzat r2) {
            r2.getClass();
            zzcr();
            this.zzC.add(r2);
        }

        private void zzaJ(int r2, zzat r3) {
            r3.getClass();
            zzcr();
            this.zzC.add(r2, r3);
        }

        private void zzaK() {
            this.zzn &= -2;
            this.zzo = 0;
        }

        static /* synthetic */ void zzaa(zza r0, zzz r1) {
            r0.zzcE(r1);
        }

        static /* synthetic */ void zzaw(zza r0, zzz r1) {
            r0.zzct(r1);
        }

        static /* synthetic */ void zzax(zza r0) {
            r0.zzci();
        }

        static /* synthetic */ void zzay(zza r0, int r1, zzat r2) {
            r0.zzcL(r1, r2);
        }

        static /* synthetic */ void zzaz(zza r0, zzat r1) {
            r0.zzaI(r1);
        }

        private void zzcA(int r2) {
            zzcr();
            this.zzC.remove(r2);
        }

        private void zzcB(EnumC0351zza r1) {
            this.zzo = r1.zza();
            this.zzn |= 1;
        }

        private void zzcC(zzx r1) {
            r1.getClass();
            this.zzA = r1;
            this.zzn |= TJ.FLAG_FORCESSE3;
        }

        private void zzcD(zzq r1) {
            this.zzp = r1.zza();
            this.zzn |= 2;
        }

        private void zzcE(zzz r1) {
            r1.getClass();
            this.zzB = r1;
            this.zzn |= 256;
        }

        private void zzcF(zzac r1) {
            r1.getClass();
            this.zzz = r1;
            this.zzn |= 64;
        }

        private void zzcG(int r2, zzd r3) {
            r3.getClass();
            zzcq();
            this.zzw.set(r2, r3);
        }

        private void zzcH(zzg r1) {
            r1.getClass();
            this.zzu = r1;
            this.zzn |= 4;
        }

        private void zzcI(zzi r1) {
            r1.getClass();
            this.zzv = r1;
            this.zzn |= 8;
        }

        private void zzcJ(zzah r1) {
            r1.getClass();
            this.zzy = r1;
            this.zzn |= 32;
        }

        private void zzcK(zzk r1) {
            r1.getClass();
            this.zzx = r1;
            this.zzn |= 16;
        }

        private void zzcL(int r2, zzat r3) {
            r3.getClass();
            zzcr();
            this.zzC.set(r2, r3);
        }

        private void zzcg() {
            this.zzA = null;
            this.zzn &= -129;
        }

        private void zzch() {
            this.zzn &= -3;
            this.zzp = 1000;
        }

        private void zzci() {
            this.zzB = null;
            this.zzn &= -257;
        }

        private void zzcj() {
            this.zzz = null;
            this.zzn &= -65;
        }

        private void zzck() {
            this.zzw = zzhbo.zzbK();
        }

        private void zzcl() {
            this.zzu = null;
            this.zzn &= -5;
        }

        private void zzcm() {
            this.zzv = null;
            this.zzn &= -9;
        }

        private void zzcn() {
            this.zzy = null;
            this.zzn &= -33;
        }

        private void zzco() {
            this.zzx = null;
            this.zzn &= -17;
        }

        private void zzcp() {
            this.zzC = zzhbo.zzbK();
        }

        private void zzcq() {
            zzhca<zzd> r0 = this.zzw;
            if (r0.zzc() == true) goto L6;
            this.zzw = zzhbo.zzbL(r0);
            return;
        }

        private void zzcr() {
            zzhca<zzat> r0 = this.zzC;
            if (r0.zzc() == true) goto L6;
            this.zzC = zzhbo.zzbL(r0);
            return;
        }

        private void zzcs(zzx r3) {
            r3.getClass();
            zzx r0 = this.zzA;
            if (r0 != null) goto L5;
        L7:
            this.zzA = r3;
            this.zzn |= TJ.FLAG_FORCESSE3;
            return;
        L5:
            if (r0 == zzx.zzg()) goto L7;
            zzx.zza r1 = zzx.zze(r0);
            r1.zzbj(r3);
            r3 = r1.zzbo();
            goto L7
        }

        private void zzct(zzz r3) {
            r3.getClass();
            zzz r0 = this.zzB;
            if (r0 != null) goto L5;
        L7:
            this.zzB = r3;
            this.zzn |= 256;
            return;
        L5:
            if (r0 == zzz.zzg()) goto L7;
            zzz.zza r1 = zzz.zze(r0);
            r1.zzbj(r3);
            r3 = r1.zzbo();
            goto L7
        }

        private void zzcu(zzac r3) {
            r3.getClass();
            zzac r0 = this.zzz;
            if (r0 != null) goto L5;
        L7:
            this.zzz = r3;
            this.zzn |= 64;
            return;
        L5:
            if (r0 == zzac.zzf()) goto L7;
            zzac.zza r1 = zzac.zzd(r0);
            r1.zzbj(r3);
            r3 = r1.zzbo();
            goto L7
        }

        private void zzcv(zzg r3) {
            r3.getClass();
            zzg r0 = this.zzu;
            if (r0 != null) goto L5;
        L7:
            this.zzu = r3;
            this.zzn |= 4;
            return;
        L5:
            if (r0 == zzg.zzg()) goto L7;
            zzg.zza r1 = zzg.zze(r0);
            r1.zzbj(r3);
            r3 = r1.zzbo();
            goto L7
        }

        private void zzcw(zzi r3) {
            r3.getClass();
            zzi r0 = this.zzv;
            if (r0 != null) goto L5;
        L7:
            this.zzv = r3;
            this.zzn |= 8;
            return;
        L5:
            if (r0 == zzi.zzg()) goto L7;
            zzi.zza r1 = zzi.zze(r0);
            r1.zzbj(r3);
            r3 = r1.zzbo();
            goto L7
        }

        private void zzcx(zzah r3) {
            r3.getClass();
            zzah r0 = this.zzy;
            if (r0 != null) goto L5;
        L7:
            this.zzy = r3;
            this.zzn |= 32;
            return;
        L5:
            if (r0 == zzah.zzn()) goto L7;
            zzah.zza r1 = zzah.zzl(r0);
            r1.zzbj(r3);
            r3 = r1.zzbo();
            goto L7
        }

        private void zzcy(zzk r3) {
            r3.getClass();
            zzk r0 = this.zzx;
            if (r0 != null) goto L5;
        L7:
            this.zzx = r3;
            this.zzn |= 16;
            return;
        L5:
            if (r0 == zzk.zzg()) goto L7;
            zzk.zza r1 = zzk.zze(r0);
            r1.zzbj(r3);
            r3 = r1.zzbo();
            goto L7
        }

        private void zzcz(int r2) {
            zzcq();
            this.zzw.remove(r2);
        }

        public static zzb zzd() {
            return zzl.zzaZ();
        }

        public static zzb zze(zza r1) {
            return zzl.zzba(r1);
        }

        static /* synthetic */ zza zzf() {
            return zzl;
        }

        public static zza zzg() {
            return zzl;
        }

        public static zza zzh(InputStream r1) throws IOException {
            return (zza) zzhbo.zzbk(zzl, r1);
        }

        public static zza zzi(InputStream r1, zzhay r2) throws IOException {
            return (zza) zzhbo.zzbl(zzl, r1, r2);
        }

        public static zza zzj(zzhac r1) throws zzhcd {
            return (zza) zzhbo.zzbm(zzl, r1);
        }

        public static zza zzk(zzham r1) throws IOException {
            return (zza) zzhbo.zzbn(zzl, r1);
        }

        public static zza zzl(InputStream r1) throws IOException {
            return (zza) zzhbo.zzbo(zzl, r1);
        }

        public static zza zzm(ByteBuffer r1) throws zzhcd {
            return (zza) zzhbo.zzbp(zzl, r1);
        }

        public static zza zzn(byte[] r1) throws zzhcd {
            return (zza) zzhbo.zzbq(zzl, r1);
        }

        public static zza zzo(zzhac r1, zzhay r2) throws zzhcd {
            return (zza) zzhbo.zzbr(zzl, r1, r2);
        }

        public static zza zzp(zzham r1, zzhay r2) throws IOException {
            return (zza) zzhbo.zzbs(zzl, r1, r2);
        }

        public static zza zzq(InputStream r1, zzhay r2) throws IOException {
            return (zza) zzhbo.zzbu(zzl, r1, r2);
        }

        public static zza zzr(ByteBuffer r1, zzhay r2) throws zzhcd {
            return (zza) zzhbo.zzbv(zzl, r1, r2);
        }

        public static zza zzs(byte[] r1, zzhay r2) throws zzhcd {
            return (zza) zzhbo.zzbx(zzl, r1, r2);
        }

        public static zzhdm<zza> zzv() {
            return zzl.zzbM();
        }

        static /* synthetic */ void zzy(zza r0, EnumC0351zza r1) {
            r0.zzcB(r1);
        }

        static /* synthetic */ void zzz(zza r0) {
            r0.zzaK();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzf
        public int zza() {
            return this.zzw.size();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzf
        public zzd zzab(int r2) {
            return this.zzw.get(r2);
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzf
        public zzg zzac() {
            zzg r0 = this.zzu;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzg.zzg();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzf
        public zzi zzad() {
            zzi r0 = this.zzv;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzi.zzg();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzf
        public zzk zzae() {
            zzk r0 = this.zzx;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzk.zzg();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzf
        public zzq zzaf() {
            zzq r0 = zzq.zzb(this.zzp);
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzq.zzc;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzf
        public zzx zzag() {
            zzx r0 = this.zzA;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzx.zzg();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzf
        public zzz zzah() {
            zzz r0 = this.zzB;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzz.zzg();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzf
        public zzac zzai() {
            zzac r0 = this.zzz;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzac.zzf();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzf
        public zzah zzaj() {
            zzah r0 = this.zzy;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzah.zzn();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzf
        public zzat zzak(int r2) {
            return this.zzC.get(r2);
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzf
        public List<zzd> zzal() {
            return this.zzw;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzf
        public List<zzat> zzam() {
            return this.zzC;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzf
        public boolean zzan() {
            if ((this.zzn & 1) == 0) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzf
        public boolean zzao() {
            if ((this.zzn & TJ.FLAG_FORCESSE3) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzf
        public boolean zzap() {
            if ((this.zzn & 2) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzf
        public boolean zzaq() {
            if ((this.zzn & 256) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzf
        public boolean zzar() {
            if ((this.zzn & 64) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzf
        public boolean zzas() {
            if ((this.zzn & 4) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzf
        public boolean zzat() {
            if ((this.zzn & 8) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzf
        public boolean zzau() {
            if ((this.zzn & 32) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzf
        public boolean zzav() {
            if ((this.zzn & 16) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzf
        public int zzb() {
            return this.zzC.size();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzf
        public EnumC0351zza zzc() {
            EnumC0351zza r0 = EnumC0351zza.zzb(this.zzo);
            if (r0 == null) goto L5;
            return r0;
        L5:
            return EnumC0351zza.zza;
        }

        @Override // com.google.android.gms.internal.ads.zzhbo
        protected final Object zzde(zzhbn r2, Object r3, Object r4) {
            zzhbn r5 = zzhbn.zza;
            AnonymousClass1 r6 = null;
            switch(r2.ordinal()) {
                case 0: goto L29;
                case 1: goto L27;
                case 2: goto L26;
                case 3: goto L24;
                case 4: goto L22;
                case 5: goto L20;
                case 6: goto L6;
                default: goto L5;
            };
        L6:
            zzhdm<zza> r7 = zzm;
            if (r7 == null) goto L9;
        L18:
            return r7;
        L9:
            monitor-enter(zza.class);
            r7 = zzm;     // Catch: Throwable -> L15
            if (r7 != null) goto L13;
            r7 = new zzhbj(zzl);     // Catch: Throwable -> L15
            zzm = r7;     // Catch: Throwable -> L15
        L13:
            monitor-exit(zza.class);     // Catch: Throwable -> L15
        L15:
            th = move-exception;
            throw th;
        L27:
            return null;
        L5:
            throw new UnsupportedOperationException();
        L20:
            return zzl;
        L22:
            return new zzb(r6);
        L24:
            return new zza();
        L26:
            return zzhbo.zzbR(zzl, "\u0001\u000b\u0000\u0001\u0007\u0011\u000b\u0000\u0002\u0000\u0007᠌\u0000\b᠌\u0001\tဉ\u0002\nဉ\u0003\u000b\u001b\fဉ\u0004\rဉ\u0005\u000eဉ\u0006\u000fဉ\u0007\u0010ဉ\b\u0011\u001b", new Object[]{"zzn", "zzo", EnumC0351zza.zze(), "zzp", zzq.zze(), "zzu", "zzv", "zzw", zzd.class, "zzx", "zzy", "zzz", "zzA", "zzB", "zzC", zzat.class});
        L29:
            return (byte) 1;
        }

        public zze zzt(int r2) {
            return this.zzw.get(r2);
        }

        public zzbi zzu(int r2) {
            return this.zzC.get(r2);
        }

        public List<? extends zze> zzw() {
            return this.zzw;
        }

        public List<? extends zzbi> zzx() {
            return this.zzC;
        }
    }

    public interface zzaa extends zzhdf {
        boolean zzA();

        boolean zzB();

        int zza();

        zzq zzb();

        zzv zzc();

        zzan zzw(int r1);

        zzap zzx();

        List<zzan> zzy();

        boolean zzz();
    }

    public final class zzab extends zzhbo<zzab, zza> implements zzae {
        private static final zzab zzc = null;
        private static volatile zzhdm<zzab> zzd;
        private int zze;
        private int zzf;
        private int zzg;

        public final class zza extends zzhbi<zzab, zza> implements zzae {
            private zza() {
                super(zzab.zzd());
            }

            /* synthetic */ zza(AnonymousClass1 r1) {
                this();
            }

            public zza zza() {
                zzbu();
                zzab.zzz((zzab) this.zza);
                return this;
            }

            public zza zzb() {
                zzbu();
                zzab.zzx((zzab) this.zza);
                return this;
            }

            public zza zzc(zzb r2) {
                zzbu();
                zzab.zzy((zzab) this.zza, r2);
                return this;
            }

            public zza zzd(zzc r2) {
                zzbu();
                zzab.zzw((zzab) this.zza, r2);
                return this;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzae
            public zzb zze() {
                return ((zzab) this.zza).zze();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzae
            public zzc zzf() {
                return ((zzab) this.zza).zzf();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzae
            public boolean zzg() {
                return ((zzab) this.zza).zzg();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzae
            public boolean zzh() {
                return ((zzab) this.zza).zzh();
            }
        }

        public final enum zzb extends Enum<zzb> implements zzhbs {
            public static final zzb zza = null;
            public static final zzb zzb = null;
            public static final zzb zzc = null;
            public static final zzb zzd = null;
            private static final zzhbt<zzb> zzi = null;
            private static final /* synthetic */ zzb[] zzj = null;
            private final int zzk;

            final class zza implements zzhbu {
                static final zzhbu zza = null;

                static {
                    zza = new zza();
                }

                private zza() {
                }

                @Override // com.google.android.gms.internal.ads.zzhbu
                public boolean zza(int r1) {
                    if (zzb.zzb(r1) == null) goto L6;
                    return true;
                L6:
                    return false;
                }
            }

            static {
                zza = new zzb("CELLULAR_NETWORK_TYPE_UNSPECIFIED", 0, 0);
                zzb = new zzb("TWO_G", 1, 1);
                zzc = new zzb("THREE_G", 2, 2);
                zzd = new zzb("LTE", 3, 4);
                zzj = zzf();
                zzi = new AnonymousClass1();
            }

            private zzb(String r1, int r2, int r3) {
                super(r1, r2);
                this.zzk = r3;
            }

            public static zzb[] values() {
                return (zzb[]) zzj.clone();
            }

            public static zzb zzb(int r1) {
                if (r1 == 0) goto L18;
                if (r1 == 1) goto L16;
                if (r1 == 2) goto L14;
                if (r1 == 4) goto L12;
                return null;
            L12:
                return zzd;
            L14:
                return zzc;
            L16:
                return zzb;
            L18:
                return zza;
            }

            public static zzb zzc(String r1) {
                return (zzb) Enum.valueOf(zzb.class, r1);
            }

            public static zzhbt<zzb> zzd() {
                return zzi;
            }

            public static zzhbu zze() {
                return zza.zza;
            }

            private static /* synthetic */ zzb[] zzf() {
                return new zzb[]{zza, zzb, zzc, zzd};
            }

            @Override // java.lang.Enum
            public final String toString() {
                return Integer.toString(zza());
            }

            @Override // com.google.android.gms.internal.ads.zzhbs
            public final int zza() {
                return this.zzk;
            }
        }

        public final enum zzc extends Enum<zzc> implements zzhbs {
            public static final zzc zza = null;
            public static final zzc zzb = null;
            public static final zzc zzc = null;
            private static final zzhbt<zzc> zzg = null;
            private static final /* synthetic */ zzc[] zzh = null;
            private final int zzi;

            final class zza implements zzhbu {
                static final zzhbu zza = null;

                static {
                    zza = new zza();
                }

                private zza() {
                }

                @Override // com.google.android.gms.internal.ads.zzhbu
                public boolean zza(int r1) {
                    if (zzc.zzb(r1) == null) goto L6;
                    return true;
                L6:
                    return false;
                }
            }

            static {
                zza = new zzc("NETWORKTYPE_UNSPECIFIED", 0, 0);
                zzb = new zzc("CELL", 1, 1);
                zzc = new zzc("WIFI", 2, 2);
                zzh = zzf();
                zzg = new AnonymousClass1();
            }

            private zzc(String r1, int r2, int r3) {
                super(r1, r2);
                this.zzi = r3;
            }

            public static zzc[] values() {
                return (zzc[]) zzh.clone();
            }

            public static zzc zzb(int r1) {
                if (r1 == 0) goto L14;
                if (r1 == 1) goto L12;
                if (r1 == 2) goto L10;
                return null;
            L10:
                return zzc;
            L12:
                return zzb;
            L14:
                return zza;
            }

            public static zzc zzc(String r1) {
                return (zzc) Enum.valueOf(zzc.class, r1);
            }

            public static zzhbt<zzc> zzd() {
                return zzg;
            }

            public static zzhbu zze() {
                return zza.zza;
            }

            private static /* synthetic */ zzc[] zzf() {
                return new zzc[]{zza, zzb, zzc};
            }

            @Override // java.lang.Enum
            public final String toString() {
                return Integer.toString(zza());
            }

            @Override // com.google.android.gms.internal.ads.zzhbs
            public final int zza() {
                return this.zzi;
            }
        }

        static {
            zzab r0 = new zzab();
            zzc = r0;
            zzhbo.zzca(zzab.class, r0);
        }

        private zzab() {
        }

        private void zzA() {
            this.zze &= -3;
            this.zzg = 0;
        }

        private void zzB() {
            this.zze &= -2;
            this.zzf = 0;
        }

        private void zzC(zzb r1) {
            this.zzg = r1.zza();
            this.zze |= 2;
        }

        private void zzD(zzc r1) {
            this.zzf = r1.zza();
            this.zze |= 1;
        }

        public static zza zza() {
            return zzc.zzaZ();
        }

        public static zza zzc(zzab r1) {
            return zzc.zzba(r1);
        }

        static /* synthetic */ zzab zzd() {
            return zzc;
        }

        public static zzab zzi() {
            return zzc;
        }

        public static zzab zzj(InputStream r1) throws IOException {
            return (zzab) zzhbo.zzbk(zzc, r1);
        }

        public static zzab zzk(InputStream r1, zzhay r2) throws IOException {
            return (zzab) zzhbo.zzbl(zzc, r1, r2);
        }

        public static zzab zzl(zzhac r1) throws zzhcd {
            return (zzab) zzhbo.zzbm(zzc, r1);
        }

        public static zzab zzm(zzham r1) throws IOException {
            return (zzab) zzhbo.zzbn(zzc, r1);
        }

        public static zzab zzn(InputStream r1) throws IOException {
            return (zzab) zzhbo.zzbo(zzc, r1);
        }

        public static zzab zzo(ByteBuffer r1) throws zzhcd {
            return (zzab) zzhbo.zzbp(zzc, r1);
        }

        public static zzab zzp(byte[] r1) throws zzhcd {
            return (zzab) zzhbo.zzbq(zzc, r1);
        }

        public static zzab zzq(zzhac r1, zzhay r2) throws zzhcd {
            return (zzab) zzhbo.zzbr(zzc, r1, r2);
        }

        public static zzab zzr(zzham r1, zzhay r2) throws IOException {
            return (zzab) zzhbo.zzbs(zzc, r1, r2);
        }

        public static zzab zzs(InputStream r1, zzhay r2) throws IOException {
            return (zzab) zzhbo.zzbu(zzc, r1, r2);
        }

        public static zzab zzt(ByteBuffer r1, zzhay r2) throws zzhcd {
            return (zzab) zzhbo.zzbv(zzc, r1, r2);
        }

        public static zzab zzu(byte[] r1, zzhay r2) throws zzhcd {
            return (zzab) zzhbo.zzbx(zzc, r1, r2);
        }

        public static zzhdm<zzab> zzv() {
            return zzc.zzbM();
        }

        static /* synthetic */ void zzw(zzab r0, zzc r1) {
            r0.zzD(r1);
        }

        static /* synthetic */ void zzx(zzab r0) {
            r0.zzB();
        }

        static /* synthetic */ void zzy(zzab r0, zzb r1) {
            r0.zzC(r1);
        }

        static /* synthetic */ void zzz(zzab r0) {
            r0.zzA();
        }

        @Override // com.google.android.gms.internal.ads.zzhbo
        protected final Object zzde(zzhbn r2, Object r3, Object r4) {
            zzhbn r5 = zzhbn.zza;
            AnonymousClass1 r6 = null;
            switch(r2.ordinal()) {
                case 0: goto L29;
                case 1: goto L27;
                case 2: goto L26;
                case 3: goto L24;
                case 4: goto L22;
                case 5: goto L20;
                case 6: goto L6;
                default: goto L5;
            };
        L6:
            zzhdm<zzab> r7 = zzd;
            if (r7 == null) goto L9;
        L18:
            return r7;
        L9:
            monitor-enter(zzab.class);
            r7 = zzd;     // Catch: Throwable -> L15
            if (r7 != null) goto L13;
            r7 = new zzhbj(zzc);     // Catch: Throwable -> L15
            zzd = r7;     // Catch: Throwable -> L15
        L13:
            monitor-exit(zzab.class);     // Catch: Throwable -> L15
        L15:
            th = move-exception;
            throw th;
        L27:
            return null;
        L5:
            throw new UnsupportedOperationException();
        L20:
            return zzc;
        L22:
            return new zza(r6);
        L24:
            return new zzab();
        L26:
            return zzhbo.zzbR(zzc, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zze", "zzf", zzc.zze(), "zzg", zzb.zze()});
        L29:
            return (byte) 1;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzae
        public zzb zze() {
            zzb r0 = zzb.zzb(this.zzg);
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzb.zza;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzae
        public zzc zzf() {
            zzc r0 = zzc.zzb(this.zzf);
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzc.zza;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzae
        public boolean zzg() {
            if ((this.zze & 2) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzae
        public boolean zzh() {
            if ((this.zze & 1) == 0) goto L5;
            return true;
        L5:
            return false;
        }
    }

    public final class zzac extends zzhbo<zzac, zza> implements zzad {
        private static final zzac zzc = null;
        private static volatile zzhdm<zzac> zzd;
        private int zze;
        private int zzf;
        private zzap zzg;

        public final class zza extends zzhbi<zzac, zza> implements zzad {
            private zza() {
                super(zzac.zze());
            }

            /* synthetic */ zza(AnonymousClass1 r1) {
                this();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzad
            public zzq zza() {
                return ((zzac) this.zza).zza();
            }

            public zza zzb() {
                zzbu();
                zzac.zzA((zzac) this.zza);
                return this;
            }

            public zza zzc() {
                zzbu();
                zzac.zzx((zzac) this.zza);
                return this;
            }

            public zza zzd(zzap r2) {
                zzbu();
                zzac.zzz((zzac) this.zza, r2);
                return this;
            }

            public zza zze(zzap.zza r2) {
                zzbu();
                zzac.zzy((zzac) this.zza, r2.zzbn());
                return this;
            }

            public zza zzf(zzap r2) {
                zzbu();
                zzac.zzy((zzac) this.zza, r2);
                return this;
            }

            public zza zzg(zzq r2) {
                zzbu();
                zzac.zzw((zzac) this.zza, r2);
                return this;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzad
            public zzap zzh() {
                return ((zzac) this.zza).zzh();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzad
            public boolean zzi() {
                return ((zzac) this.zza).zzi();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzad
            public boolean zzj() {
                return ((zzac) this.zza).zzj();
            }
        }

        static {
            zzac r0 = new zzac();
            zzc = r0;
            zzhbo.zzca(zzac.class, r0);
        }

        private zzac() {
        }

        static /* synthetic */ void zzA(zzac r0) {
            r0.zzB();
        }

        private void zzB() {
            this.zzg = null;
            this.zze &= -3;
        }

        private void zzC() {
            this.zze &= -2;
            this.zzf = 0;
        }

        private void zzD(zzap r3) {
            r3.getClass();
            zzap r0 = this.zzg;
            if (r0 != null) goto L5;
        L7:
            this.zzg = r3;
            this.zze |= 2;
            return;
        L5:
            if (r0 == zzap.zzf()) goto L7;
            zzap.zza r1 = zzap.zzd(r0);
            r1.zzbj(r3);
            r3 = r1.zzbo();
            goto L7
        }

        private void zzE(zzap r1) {
            r1.getClass();
            this.zzg = r1;
            this.zze |= 2;
        }

        private void zzF(zzq r1) {
            this.zzf = r1.zza();
            this.zze |= 1;
        }

        public static zza zzc() {
            return zzc.zzaZ();
        }

        public static zza zzd(zzac r1) {
            return zzc.zzba(r1);
        }

        static /* synthetic */ zzac zze() {
            return zzc;
        }

        public static zzac zzf() {
            return zzc;
        }

        public static zzac zzg(InputStream r1) throws IOException {
            return (zzac) zzhbo.zzbk(zzc, r1);
        }

        public static zzac zzk(InputStream r1, zzhay r2) throws IOException {
            return (zzac) zzhbo.zzbl(zzc, r1, r2);
        }

        public static zzac zzl(zzhac r1) throws zzhcd {
            return (zzac) zzhbo.zzbm(zzc, r1);
        }

        public static zzac zzm(zzham r1) throws IOException {
            return (zzac) zzhbo.zzbn(zzc, r1);
        }

        public static zzac zzn(InputStream r1) throws IOException {
            return (zzac) zzhbo.zzbo(zzc, r1);
        }

        public static zzac zzo(ByteBuffer r1) throws zzhcd {
            return (zzac) zzhbo.zzbp(zzc, r1);
        }

        public static zzac zzp(byte[] r1) throws zzhcd {
            return (zzac) zzhbo.zzbq(zzc, r1);
        }

        public static zzac zzq(zzhac r1, zzhay r2) throws zzhcd {
            return (zzac) zzhbo.zzbr(zzc, r1, r2);
        }

        public static zzac zzr(zzham r1, zzhay r2) throws IOException {
            return (zzac) zzhbo.zzbs(zzc, r1, r2);
        }

        public static zzac zzs(InputStream r1, zzhay r2) throws IOException {
            return (zzac) zzhbo.zzbu(zzc, r1, r2);
        }

        public static zzac zzt(ByteBuffer r1, zzhay r2) throws zzhcd {
            return (zzac) zzhbo.zzbv(zzc, r1, r2);
        }

        public static zzac zzu(byte[] r1, zzhay r2) throws zzhcd {
            return (zzac) zzhbo.zzbx(zzc, r1, r2);
        }

        public static zzhdm<zzac> zzv() {
            return zzc.zzbM();
        }

        static /* synthetic */ void zzw(zzac r0, zzq r1) {
            r0.zzF(r1);
        }

        static /* synthetic */ void zzx(zzac r0) {
            r0.zzC();
        }

        static /* synthetic */ void zzy(zzac r0, zzap r1) {
            r0.zzE(r1);
        }

        static /* synthetic */ void zzz(zzac r0, zzap r1) {
            r0.zzD(r1);
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzad
        public zzq zza() {
            zzq r0 = zzq.zzb(this.zzf);
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzq.zza;
        }

        @Override // com.google.android.gms.internal.ads.zzhbo
        protected final Object zzde(zzhbn r2, Object r3, Object r4) {
            zzhbn r5 = zzhbn.zza;
            AnonymousClass1 r6 = null;
            switch(r2.ordinal()) {
                case 0: goto L29;
                case 1: goto L27;
                case 2: goto L26;
                case 3: goto L24;
                case 4: goto L22;
                case 5: goto L20;
                case 6: goto L6;
                default: goto L5;
            };
        L6:
            zzhdm<zzac> r7 = zzd;
            if (r7 == null) goto L9;
        L18:
            return r7;
        L9:
            monitor-enter(zzac.class);
            r7 = zzd;     // Catch: Throwable -> L15
            if (r7 != null) goto L13;
            r7 = new zzhbj(zzc);     // Catch: Throwable -> L15
            zzd = r7;     // Catch: Throwable -> L15
        L13:
            monitor-exit(zzac.class);     // Catch: Throwable -> L15
        L15:
            th = move-exception;
            throw th;
        L27:
            return null;
        L5:
            throw new UnsupportedOperationException();
        L20:
            return zzc;
        L22:
            return new zza(r6);
        L24:
            return new zzac();
        L26:
            return zzhbo.zzbR(zzc, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001", new Object[]{"zze", "zzf", zzq.zze(), "zzg"});
        L29:
            return (byte) 1;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzad
        public zzap zzh() {
            zzap r0 = this.zzg;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzap.zzf();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzad
        public boolean zzi() {
            if ((this.zze & 2) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzad
        public boolean zzj() {
            if ((this.zze & 1) == 0) goto L5;
            return true;
        L5:
            return false;
        }
    }

    public interface zzad extends zzhdf {
        zzq zza();

        zzap zzh();

        boolean zzi();

        boolean zzj();
    }

    public interface zzae extends zzhdf {
        zzab.zzb zze();

        zzab.zzc zzf();

        boolean zzg();

        boolean zzh();
    }

    public final class zzaf extends zzhbo<zzaf, zzc> implements zzag {
        private static final zzaf zzi = null;
        private static volatile zzhdm<zzaf> zzj;
        private int zzk;
        private zzhca<zza> zzl;
        private int zzm;
        private int zzn;
        private long zzo;
        private String zzp;
        private String zzu;
        private long zzv;
        private int zzw;

        public final class zza extends zzhbo<zza, C0353zza> implements zzb {
            private static final zzhbx<Integer, zzd.zza> zzn = null;
            private static final zza zzo = null;
            private static volatile zzhdm<zza> zzp;
            private zzab zzA;
            private int zzB;
            private int zzC;
            private int zzD;
            private int zzE;
            private int zzF;
            private int zzG;
            private long zzH;
            private int zzu;
            private long zzv;
            private int zzw;
            private long zzx;
            private long zzy;
            private zzhbw zzz;

            /* JADX INFO: renamed from: com.google.android.gms.internal.ads.zzbdv$zzaf$zza$zza, reason: collision with other inner class name */
            public final class C0353zza extends zzhbi<zza, C0353zza> implements zzb {
                private C0353zza() {
                    super(zza.zzp());
                }

                /* synthetic */ C0353zza(AnonymousClass1 r1) {
                    this();
                }

                public C0353zza zzA() {
                    zzbu();
                    zza.zzau((zza) this.zza);
                    return this;
                }

                public C0353zza zzB() {
                    zzbu();
                    zza.zzai((zza) this.zza);
                    return this;
                }

                public C0353zza zzC(zzab r2) {
                    zzbu();
                    zza.zzaf((zza) this.zza, r2);
                    return this;
                }

                public C0353zza zzD(zzq r2) {
                    zzbu();
                    zza.zzaj((zza) this.zza, r2);
                    return this;
                }

                public C0353zza zzE(zzq r2) {
                    zzbu();
                    zza.zzal((zza) this.zza, r2);
                    return this;
                }

                public C0353zza zzF(int r2, zzd.zza r3) {
                    zzbu();
                    zza.zzM((zza) this.zza, r2, r3);
                    return this;
                }

                public C0353zza zzG(int r2) {
                    zzbu();
                    zza.zzan((zza) this.zza, r2);
                    return this;
                }

                public C0353zza zzH(zzd r2) {
                    zzbu();
                    zza.zzar((zza) this.zza, r2);
                    return this;
                }

                public C0353zza zzI(zzab.zza r2) {
                    zzbu();
                    zza.zzQ((zza) this.zza, r2.zzbn());
                    return this;
                }

                public C0353zza zzJ(zzab r2) {
                    zzbu();
                    zza.zzQ((zza) this.zza, r2);
                    return this;
                }

                public C0353zza zzK(zzq r2) {
                    zzbu();
                    zza.zzap((zza) this.zza, r2);
                    return this;
                }

                public C0353zza zzL(long r2) {
                    zzbu();
                    zza.zzK((zza) this.zza, r2);
                    return this;
                }

                public C0353zza zzM(long r2) {
                    zzbu();
                    zza.zzI((zza) this.zza, r2);
                    return this;
                }

                public C0353zza zzN(zzq r2) {
                    zzbu();
                    zza.zzG((zza) this.zza, r2);
                    return this;
                }

                public C0353zza zzO(long r2) {
                    zzbu();
                    zza.zzE((zza) this.zza, r2);
                    return this;
                }

                public C0353zza zzP(long r2) {
                    zzbu();
                    zza.zzat((zza) this.zza, r2);
                    return this;
                }

                public C0353zza zzQ(zzq r2) {
                    zzbu();
                    zza.zzah((zza) this.zza, r2);
                    return this;
                }

                @Override // com.google.android.gms.internal.ads.zzbdv.zzaf.zzb
                public zzd zzR() {
                    return ((zza) this.zza).zzR();
                }

                @Override // com.google.android.gms.internal.ads.zzbdv.zzaf.zzb
                public List<zzd.zza> zzS() {
                    return ((zza) this.zza).zzS();
                }

                @Override // com.google.android.gms.internal.ads.zzbdv.zzaf.zzb
                public boolean zzT() {
                    return ((zza) this.zza).zzT();
                }

                @Override // com.google.android.gms.internal.ads.zzbdv.zzaf.zzb
                public boolean zzU() {
                    return ((zza) this.zza).zzU();
                }

                @Override // com.google.android.gms.internal.ads.zzbdv.zzaf.zzb
                public boolean zzV() {
                    return ((zza) this.zza).zzV();
                }

                @Override // com.google.android.gms.internal.ads.zzbdv.zzaf.zzb
                public boolean zzW() {
                    return ((zza) this.zza).zzW();
                }

                @Override // com.google.android.gms.internal.ads.zzbdv.zzaf.zzb
                public boolean zzX() {
                    return ((zza) this.zza).zzX();
                }

                @Override // com.google.android.gms.internal.ads.zzbdv.zzaf.zzb
                public boolean zzY() {
                    return ((zza) this.zza).zzY();
                }

                @Override // com.google.android.gms.internal.ads.zzbdv.zzaf.zzb
                public boolean zzZ() {
                    return ((zza) this.zza).zzZ();
                }

                @Override // com.google.android.gms.internal.ads.zzbdv.zzaf.zzb
                public int zza() {
                    return ((zza) this.zza).zza();
                }

                @Override // com.google.android.gms.internal.ads.zzbdv.zzaf.zzb
                public boolean zzaa() {
                    return ((zza) this.zza).zzaa();
                }

                @Override // com.google.android.gms.internal.ads.zzbdv.zzaf.zzb
                public boolean zzab() {
                    return ((zza) this.zza).zzab();
                }

                @Override // com.google.android.gms.internal.ads.zzbdv.zzaf.zzb
                public boolean zzac() {
                    return ((zza) this.zza).zzac();
                }

                @Override // com.google.android.gms.internal.ads.zzbdv.zzaf.zzb
                public boolean zzad() {
                    return ((zza) this.zza).zzad();
                }

                @Override // com.google.android.gms.internal.ads.zzbdv.zzaf.zzb
                public boolean zzae() {
                    return ((zza) this.zza).zzae();
                }

                @Override // com.google.android.gms.internal.ads.zzbdv.zzaf.zzb
                public int zzb() {
                    return ((zza) this.zza).zzb();
                }

                @Override // com.google.android.gms.internal.ads.zzbdv.zzaf.zzb
                public long zzc() {
                    return ((zza) this.zza).zzc();
                }

                @Override // com.google.android.gms.internal.ads.zzbdv.zzaf.zzb
                public long zzd() {
                    return ((zza) this.zza).zzd();
                }

                @Override // com.google.android.gms.internal.ads.zzbdv.zzaf.zzb
                public long zze() {
                    return ((zza) this.zza).zze();
                }

                @Override // com.google.android.gms.internal.ads.zzbdv.zzaf.zzb
                public long zzf() {
                    return ((zza) this.zza).zzf();
                }

                @Override // com.google.android.gms.internal.ads.zzbdv.zzaf.zzb
                public zzd.zza zzg(int r2) {
                    return ((zza) this.zza).zzg(r2);
                }

                @Override // com.google.android.gms.internal.ads.zzbdv.zzaf.zzb
                public zzq zzh() {
                    return ((zza) this.zza).zzh();
                }

                @Override // com.google.android.gms.internal.ads.zzbdv.zzaf.zzb
                public zzq zzi() {
                    return ((zza) this.zza).zzi();
                }

                @Override // com.google.android.gms.internal.ads.zzbdv.zzaf.zzb
                public zzq zzj() {
                    return ((zza) this.zza).zzj();
                }

                @Override // com.google.android.gms.internal.ads.zzbdv.zzaf.zzb
                public zzq zzk() {
                    return ((zza) this.zza).zzk();
                }

                @Override // com.google.android.gms.internal.ads.zzbdv.zzaf.zzb
                public zzq zzl() {
                    return ((zza) this.zza).zzl();
                }

                @Override // com.google.android.gms.internal.ads.zzbdv.zzaf.zzb
                public zzab zzm() {
                    return ((zza) this.zza).zzm();
                }

                public C0353zza zzn(Iterable<? extends zzd.zza> r2) {
                    zzbu();
                    zza.zzO((zza) this.zza, r2);
                    return this;
                }

                public C0353zza zzo(zzd.zza r2) {
                    zzbu();
                    zza.zzN((zza) this.zza, r2);
                    return this;
                }

                public C0353zza zzp() {
                    zzbu();
                    zza.zzak((zza) this.zza);
                    return this;
                }

                public C0353zza zzq() {
                    zzbu();
                    zza.zzam((zza) this.zza);
                    return this;
                }

                public C0353zza zzr() {
                    zzbu();
                    zza.zzP((zza) this.zza);
                    return this;
                }

                public C0353zza zzs() {
                    zzbu();
                    zza.zzao((zza) this.zza);
                    return this;
                }

                public C0353zza zzt() {
                    zzbu();
                    zza.zzas((zza) this.zza);
                    return this;
                }

                public C0353zza zzu() {
                    zzbu();
                    zza.zzag((zza) this.zza);
                    return this;
                }

                public C0353zza zzv() {
                    zzbu();
                    zza.zzaq((zza) this.zza);
                    return this;
                }

                public C0353zza zzw() {
                    zzbu();
                    zza.zzL((zza) this.zza);
                    return this;
                }

                public C0353zza zzx() {
                    zzbu();
                    zza.zzJ((zza) this.zza);
                    return this;
                }

                public C0353zza zzy() {
                    zzbu();
                    zza.zzH((zza) this.zza);
                    return this;
                }

                public C0353zza zzz() {
                    zzbu();
                    zza.zzF((zza) this.zza);
                    return this;
                }
            }

            static {
                zzn = new AnonymousClass1();
                zza r0 = new zza();
                zzo = r0;
                zzhbo.zzca(zza.class, r0);
            }

            private zza() {
                this.zzz = zzhbo.zzbG();
            }

            public static zza zzA(InputStream r1, zzhay r2) throws IOException {
                return (zza) zzhbo.zzbu(zzo, r1, r2);
            }

            public static zza zzB(ByteBuffer r1, zzhay r2) throws zzhcd {
                return (zza) zzhbo.zzbv(zzo, r1, r2);
            }

            public static zza zzC(byte[] r1, zzhay r2) throws zzhcd {
                return (zza) zzhbo.zzbx(zzo, r1, r2);
            }

            public static zzhdm<zza> zzD() {
                return zzo.zzbM();
            }

            static /* synthetic */ void zzE(zza r0, long r1) {
                r0.zzcr(r1);
            }

            static /* synthetic */ void zzF(zza r0) {
                r0.zzaH();
            }

            static /* synthetic */ void zzG(zza r0, zzq r1) {
                r0.zzcq(r1);
            }

            static /* synthetic */ void zzH(zza r0) {
                r0.zzaG();
            }

            static /* synthetic */ void zzI(zza r0, long r1) {
                r0.zzcp(r1);
            }

            static /* synthetic */ void zzJ(zza r0) {
                r0.zzaF();
            }

            static /* synthetic */ void zzK(zza r0, long r1) {
                r0.zzco(r1);
            }

            static /* synthetic */ void zzL(zza r0) {
                r0.zzaE();
            }

            static /* synthetic */ void zzM(zza r0, int r1, zzd.zza r2) {
                r0.zzcj(r1, r2);
            }

            static /* synthetic */ void zzN(zza r0, zzd.zza r1) {
                r0.zzaw(r1);
            }

            static /* synthetic */ void zzO(zza r0, Iterable r1) {
                r0.zzav(r1);
            }

            static /* synthetic */ void zzP(zza r0) {
                r0.zzaz();
            }

            static /* synthetic */ void zzQ(zza r0, zzab r1) {
                r0.zzcm(r1);
            }

            private void zzaA() {
                this.zzu &= -257;
                this.zzE = 0;
            }

            private void zzaB() {
                this.zzu &= -1025;
                this.zzG = 0;
            }

            private void zzaC() {
                this.zzA = null;
                this.zzu &= -17;
            }

            private void zzaD() {
                this.zzu &= -513;
                this.zzF = 0;
            }

            private void zzaE() {
                this.zzu &= -9;
                this.zzy = 0;
            }

            private void zzaF() {
                this.zzu &= -5;
                this.zzx = 0;
            }

            private void zzaG() {
                this.zzu &= -3;
                this.zzw = 0;
            }

            private void zzaH() {
                this.zzu &= -2;
                this.zzv = 0;
            }

            private void zzaI() {
                this.zzu &= -2049;
                this.zzH = 0;
            }

            private void zzaJ() {
                this.zzu &= -33;
                this.zzB = 0;
            }

            private void zzaK() {
                zzhbw r0 = this.zzz;
                if (r0.zzc() == true) goto L6;
                this.zzz = zzhbo.zzbH(r0);
                return;
            }

            static /* synthetic */ void zzaf(zza r0, zzab r1) {
                r0.zzcg(r1);
            }

            static /* synthetic */ void zzag(zza r0) {
                r0.zzaC();
            }

            static /* synthetic */ void zzah(zza r0, zzq r1) {
                r0.zzct(r1);
            }

            static /* synthetic */ void zzai(zza r0) {
                r0.zzaJ();
            }

            static /* synthetic */ void zzaj(zza r0, zzq r1) {
                r0.zzch(r1);
            }

            static /* synthetic */ void zzak(zza r0) {
                r0.zzax();
            }

            static /* synthetic */ void zzal(zza r0, zzq r1) {
                r0.zzci(r1);
            }

            static /* synthetic */ void zzam(zza r0) {
                r0.zzay();
            }

            static /* synthetic */ void zzan(zza r0, int r1) {
                r0.zzck(r1);
            }

            static /* synthetic */ void zzao(zza r0) {
                r0.zzaA();
            }

            static /* synthetic */ void zzap(zza r0, zzq r1) {
                r0.zzcn(r1);
            }

            static /* synthetic */ void zzaq(zza r0) {
                r0.zzaD();
            }

            static /* synthetic */ void zzar(zza r0, zzd r1) {
                r0.zzcl(r1);
            }

            static /* synthetic */ void zzas(zza r0) {
                r0.zzaB();
            }

            static /* synthetic */ void zzat(zza r0, long r1) {
                r0.zzcs(r1);
            }

            static /* synthetic */ void zzau(zza r0) {
                r0.zzaI();
            }

            private void zzav(Iterable<? extends zzd.zza> r3) {
                zzaK();
                Iterator<? extends zzd.zza> r4 = r3.iterator();
            L4:
                if (r4.hasNext() == false) goto L6;
                zzd.zza r0 = r4.next();
                this.zzz.zzi(r0.zza());
                goto L4
            }

            private void zzaw(zzd.zza r2) {
                r2.getClass();
                zzaK();
                this.zzz.zzi(r2.zza());
            }

            private void zzax() {
                this.zzu &= -65;
                this.zzC = 0;
            }

            private void zzay() {
                this.zzu &= -129;
                this.zzD = 0;
            }

            private void zzaz() {
                this.zzz = zzhbo.zzbG();
            }

            private void zzcg(zzab r3) {
                r3.getClass();
                zzab r0 = this.zzA;
                if (r0 != null) goto L5;
            L7:
                this.zzA = r3;
                this.zzu |= 16;
                return;
            L5:
                if (r0 == zzab.zzi()) goto L7;
                zzab.zza r1 = zzab.zzc(r0);
                r1.zzbj(r3);
                r3 = r1.zzbo();
                goto L7
            }

            private void zzch(zzq r1) {
                this.zzC = r1.zza();
                this.zzu |= 64;
            }

            private void zzci(zzq r1) {
                this.zzD = r1.zza();
                this.zzu |= TJ.FLAG_FORCESSE3;
            }

            private void zzcj(int r2, zzd.zza r3) {
                r3.getClass();
                zzaK();
                this.zzz.zze(r2, r3.zza());
            }

            private void zzck(int r2) {
                this.zzu |= 256;
                this.zzE = r2;
            }

            private void zzcl(zzd r1) {
                this.zzG = r1.zza();
                this.zzu |= Segment.SHARE_MINIMUM;
            }

            private void zzcm(zzab r1) {
                r1.getClass();
                this.zzA = r1;
                this.zzu |= 16;
            }

            private void zzcn(zzq r1) {
                this.zzF = r1.zza();
                this.zzu |= 512;
            }

            private void zzco(long r2) {
                this.zzu |= 8;
                this.zzy = r2;
            }

            private void zzcp(long r2) {
                this.zzu |= 4;
                this.zzx = r2;
            }

            private void zzcq(zzq r1) {
                this.zzw = r1.zza();
                this.zzu |= 2;
            }

            private void zzcr(long r2) {
                this.zzu |= 1;
                this.zzv = r2;
            }

            private void zzcs(long r2) {
                this.zzu |= 2048;
                this.zzH = r2;
            }

            private void zzct(zzq r1) {
                this.zzB = r1.zza();
                this.zzu |= 32;
            }

            public static C0353zza zzn() {
                return zzo.zzaZ();
            }

            public static C0353zza zzo(zza r1) {
                return zzo.zzba(r1);
            }

            static /* synthetic */ zza zzp() {
                return zzo;
            }

            public static zza zzq() {
                return zzo;
            }

            public static zza zzr(InputStream r1) throws IOException {
                return (zza) zzhbo.zzbk(zzo, r1);
            }

            public static zza zzs(InputStream r1, zzhay r2) throws IOException {
                return (zza) zzhbo.zzbl(zzo, r1, r2);
            }

            public static zza zzt(zzhac r1) throws zzhcd {
                return (zza) zzhbo.zzbm(zzo, r1);
            }

            public static zza zzu(zzham r1) throws IOException {
                return (zza) zzhbo.zzbn(zzo, r1);
            }

            public static zza zzv(InputStream r1) throws IOException {
                return (zza) zzhbo.zzbo(zzo, r1);
            }

            public static zza zzw(ByteBuffer r1) throws zzhcd {
                return (zza) zzhbo.zzbp(zzo, r1);
            }

            public static zza zzx(byte[] r1) throws zzhcd {
                return (zza) zzhbo.zzbq(zzo, r1);
            }

            public static zza zzy(zzhac r1, zzhay r2) throws zzhcd {
                return (zza) zzhbo.zzbr(zzo, r1, r2);
            }

            public static zza zzz(zzham r1, zzhay r2) throws IOException {
                return (zza) zzhbo.zzbs(zzo, r1, r2);
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzaf.zzb
            public zzd zzR() {
                zzd r0 = zzd.zzb(this.zzG);
                if (r0 == null) goto L5;
                return r0;
            L5:
                return zzd.zza;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzaf.zzb
            public List<zzd.zza> zzS() {
                return new zzhby(this.zzz, zzn);
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzaf.zzb
            public boolean zzT() {
                if ((this.zzu & 64) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzaf.zzb
            public boolean zzU() {
                if ((this.zzu & TJ.FLAG_FORCESSE3) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzaf.zzb
            public boolean zzV() {
                if ((this.zzu & 256) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzaf.zzb
            public boolean zzW() {
                if ((this.zzu & Segment.SHARE_MINIMUM) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzaf.zzb
            public boolean zzX() {
                if ((this.zzu & 16) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzaf.zzb
            public boolean zzY() {
                if ((this.zzu & 512) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzaf.zzb
            public boolean zzZ() {
                if ((this.zzu & 8) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzaf.zzb
            public int zza() {
                return this.zzz.size();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzaf.zzb
            public boolean zzaa() {
                if ((this.zzu & 4) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzaf.zzb
            public boolean zzab() {
                if ((this.zzu & 2) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzaf.zzb
            public boolean zzac() {
                if ((this.zzu & 1) == 0) goto L5;
                return true;
            L5:
                return false;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzaf.zzb
            public boolean zzad() {
                if ((this.zzu & 2048) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzaf.zzb
            public boolean zzae() {
                if ((this.zzu & 32) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzaf.zzb
            public int zzb() {
                return this.zzE;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzaf.zzb
            public long zzc() {
                return this.zzy;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzaf.zzb
            public long zzd() {
                return this.zzx;
            }

            @Override // com.google.android.gms.internal.ads.zzhbo
            protected final Object zzde(zzhbn r2, Object r3, Object r4) {
                zzhbn r5 = zzhbn.zza;
                AnonymousClass1 r6 = null;
                switch(r2.ordinal()) {
                    case 0: goto L29;
                    case 1: goto L27;
                    case 2: goto L26;
                    case 3: goto L24;
                    case 4: goto L22;
                    case 5: goto L20;
                    case 6: goto L6;
                    default: goto L5;
                };
            L6:
                zzhdm<zza> r7 = zzp;
                if (r7 == null) goto L9;
            L18:
                return r7;
            L9:
                monitor-enter(zza.class);
                r7 = zzp;     // Catch: Throwable -> L15
                if (r7 != null) goto L13;
                r7 = new zzhbj(zzo);     // Catch: Throwable -> L15
                zzp = r7;     // Catch: Throwable -> L15
            L13:
                monitor-exit(zza.class);     // Catch: Throwable -> L15
            L15:
                th = move-exception;
                throw th;
            L27:
                return null;
            L5:
                throw new UnsupportedOperationException();
            L20:
                return zzo;
            L22:
                return new C0353zza(r6);
            L24:
                return new zza();
            L26:
                return zzhbo.zzbR(zzo, "\u0001\r\u0000\u0001\u0001\r\r\u0000\u0001\u0000\u0001ဂ\u0000\u0002᠌\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005ࠞ\u0006ဉ\u0004\u0007᠌\u0005\b᠌\u0006\t᠌\u0007\nင\b\u000b᠌\t\f᠌\n\rဂ\u000b", new Object[]{"zzu", "zzv", "zzw", zzq.zze(), "zzx", "zzy", "zzz", zzd.zza.zze(), "zzA", "zzB", zzq.zze(), "zzC", zzq.zze(), "zzD", zzq.zze(), "zzE", "zzF", zzq.zze(), "zzG", zzd.zze(), "zzH"});
            L29:
                return (byte) 1;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzaf.zzb
            public long zze() {
                return this.zzv;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzaf.zzb
            public long zzf() {
                return this.zzH;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzaf.zzb
            public zzd.zza zzg(int r2) {
                zzd.zza r3 = zzd.zza.zzb(this.zzz.zzd(r2));
                if (r3 == null) goto L5;
                return r3;
            L5:
                return zzd.zza.zza;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzaf.zzb
            public zzq zzh() {
                zzq r0 = zzq.zzb(this.zzC);
                if (r0 == null) goto L5;
                return r0;
            L5:
                return zzq.zza;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzaf.zzb
            public zzq zzi() {
                zzq r0 = zzq.zzb(this.zzD);
                if (r0 == null) goto L5;
                return r0;
            L5:
                return zzq.zza;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzaf.zzb
            public zzq zzj() {
                zzq r0 = zzq.zzb(this.zzF);
                if (r0 == null) goto L5;
                return r0;
            L5:
                return zzq.zza;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzaf.zzb
            public zzq zzk() {
                zzq r0 = zzq.zzb(this.zzw);
                if (r0 == null) goto L5;
                return r0;
            L5:
                return zzq.zza;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzaf.zzb
            public zzq zzl() {
                zzq r0 = zzq.zzb(this.zzB);
                if (r0 == null) goto L5;
                return r0;
            L5:
                return zzq.zza;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzaf.zzb
            public zzab zzm() {
                zzab r0 = this.zzA;
                if (r0 == null) goto L5;
                return r0;
            L5:
                return zzab.zzi();
            }
        }

        public interface zzb extends zzhdf {
            zzd zzR();

            List<zzd.zza> zzS();

            boolean zzT();

            boolean zzU();

            boolean zzV();

            boolean zzW();

            boolean zzX();

            boolean zzY();

            boolean zzZ();

            int zza();

            boolean zzaa();

            boolean zzab();

            boolean zzac();

            boolean zzad();

            boolean zzae();

            int zzb();

            long zzc();

            long zzd();

            long zze();

            long zzf();

            zzd.zza zzg(int r1);

            zzq zzh();

            zzq zzi();

            zzq zzj();

            zzq zzk();

            zzq zzl();

            zzab zzm();
        }

        public final class zzc extends zzhbi<zzaf, zzc> implements zzag {
            private zzc() {
                super(zzaf.zzk());
            }

            /* synthetic */ zzc(AnonymousClass1 r1) {
                this();
            }

            public zzc zzA(int r2) {
                zzbu();
                zzaf.zzS((zzaf) this.zza, r2);
                return this;
            }

            public zzc zzB(long r2) {
                zzbu();
                zzaf.zzae((zzaf) this.zza, r2);
                return this;
            }

            public zzc zzC(int r2, zza.C0353zza r3) {
                zzbu();
                zzaf.zzA((zzaf) this.zza, r2, r3.zzbn());
                return this;
            }

            public zzc zzD(int r2, zza r3) {
                zzbu();
                zzaf.zzA((zzaf) this.zza, r2, r3);
                return this;
            }

            public zzc zzE(int r2) {
                zzbu();
                zzaf.zzU((zzaf) this.zza, r2);
                return this;
            }

            public zzc zzF(long r2) {
                zzbu();
                zzaf.zzW((zzaf) this.zza, r2);
                return this;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzag
            public zzhac zzG() {
                return ((zzaf) this.zza).zzG();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzag
            public zzhac zzH() {
                return ((zzaf) this.zza).zzH();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzag
            public String zzI() {
                return ((zzaf) this.zza).zzI();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzag
            public String zzJ() {
                return ((zzaf) this.zza).zzJ();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzag
            public List<zza> zzK() {
                return Collections.unmodifiableList(((zzaf) this.zza).zzK());
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzag
            public boolean zzL() {
                return ((zzaf) this.zza).zzL();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzag
            public boolean zzM() {
                return ((zzaf) this.zza).zzM();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzag
            public boolean zzN() {
                return ((zzaf) this.zza).zzN();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzag
            public boolean zzO() {
                return ((zzaf) this.zza).zzO();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzag
            public boolean zzP() {
                return ((zzaf) this.zza).zzP();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzag
            public boolean zzQ() {
                return ((zzaf) this.zza).zzQ();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzag
            public boolean zzR() {
                return ((zzaf) this.zza).zzR();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzag
            public int zza() {
                return ((zzaf) this.zza).zza();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzag
            public int zzb() {
                return ((zzaf) this.zza).zzb();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzag
            public int zzc() {
                return ((zzaf) this.zza).zzc();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzag
            public int zzd() {
                return ((zzaf) this.zza).zzd();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzag
            public long zze() {
                return ((zzaf) this.zza).zze();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzag
            public long zzf() {
                return ((zzaf) this.zza).zzf();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzag
            public zza zzg(int r2) {
                return ((zzaf) this.zza).zzg(r2);
            }

            public zzc zzh(Iterable<? extends zza> r2) {
                zzbu();
                zzaf.zzD((zzaf) this.zza, r2);
                return this;
            }

            public zzc zzi(zza.C0353zza r2) {
                zzbu();
                zzaf.zzB((zzaf) this.zza, r2.zzbn());
                return this;
            }

            public zzc zzj(zza r2) {
                zzbu();
                zzaf.zzB((zzaf) this.zza, r2);
                return this;
            }

            public zzc zzk(int r2, zza.C0353zza r3) {
                zzbu();
                zzaf.zzC((zzaf) this.zza, r2, r3.zzbn());
                return this;
            }

            public zzc zzl(int r2, zza r3) {
                zzbu();
                zzaf.zzC((zzaf) this.zza, r2, r3);
                return this;
            }

            public zzc zzm() {
                zzbu();
                zzaf.zzZ((zzaf) this.zza);
                return this;
            }

            public zzc zzn() {
                zzbu();
                zzaf.zzah((zzaf) this.zza);
                return this;
            }

            public zzc zzo() {
                zzbu();
                zzaf.zzac((zzaf) this.zza);
                return this;
            }

            public zzc zzp() {
                zzbu();
                zzaf.zzT((zzaf) this.zza);
                return this;
            }

            public zzc zzq() {
                zzbu();
                zzaf.zzaf((zzaf) this.zza);
                return this;
            }

            public zzc zzr() {
                zzbu();
                zzaf.zzE((zzaf) this.zza);
                return this;
            }

            public zzc zzs() {
                zzbu();
                zzaf.zzV((zzaf) this.zza);
                return this;
            }

            public zzc zzt() {
                zzbu();
                zzaf.zzX((zzaf) this.zza);
                return this;
            }

            public zzc zzu(int r2) {
                zzbu();
                zzaf.zzF((zzaf) this.zza, r2);
                return this;
            }

            public zzc zzv(String r2) {
                zzbu();
                zzaf.zzY((zzaf) this.zza, r2);
                return this;
            }

            public zzc zzw(zzhac r2) {
                zzbu();
                zzaf.zzaa((zzaf) this.zza, r2);
                return this;
            }

            public zzc zzx(int r2) {
                zzbu();
                zzaf.zzag((zzaf) this.zza, r2);
                return this;
            }

            public zzc zzy(String r2) {
                zzbu();
                zzaf.zzab((zzaf) this.zza, r2);
                return this;
            }

            public zzc zzz(zzhac r2) {
                zzbu();
                zzaf.zzad((zzaf) this.zza, r2);
                return this;
            }
        }

        public final enum zzd extends Enum<zzd> implements zzhbs {
            public static final zzd zza = null;
            public static final zzd zzb = null;
            public static final zzd zzc = null;
            public static final zzd zzd = null;
            public static final zzd zze = null;
            public static final zzd zzf = null;
            private static final zzhbt<zzd> zzm = null;
            private static final /* synthetic */ zzd[] zzn = null;
            private final int zzo;

            final class zza implements zzhbu {
                static final zzhbu zza = null;

                static {
                    zza = new zza();
                }

                private zza() {
                }

                @Override // com.google.android.gms.internal.ads.zzhbu
                public boolean zza(int r1) {
                    if (zzd.zzb(r1) == null) goto L6;
                    return true;
                L6:
                    return false;
                }
            }

            static {
                zza = new zzd("UNSPECIFIED", 0, 0);
                zzb = new zzd("CONNECTING", 1, 1);
                zzc = new zzd("CONNECTED", 2, 2);
                zzd = new zzd("DISCONNECTING", 3, 3);
                zze = new zzd("DISCONNECTED", 4, 4);
                zzf = new zzd("SUSPENDED", 5, 5);
                zzn = zzf();
                zzm = new AnonymousClass1();
            }

            private zzd(String r1, int r2, int r3) {
                super(r1, r2);
                this.zzo = r3;
            }

            public static zzd[] values() {
                return (zzd[]) zzn.clone();
            }

            public static zzd zzb(int r1) {
                if (r1 == 0) goto L26;
                if (r1 == 1) goto L24;
                if (r1 == 2) goto L22;
                if (r1 == 3) goto L20;
                if (r1 == 4) goto L18;
                if (r1 == 5) goto L16;
                return null;
            L16:
                return zzf;
            L18:
                return zze;
            L20:
                return zzd;
            L22:
                return zzc;
            L24:
                return zzb;
            L26:
                return zza;
            }

            public static zzd zzc(String r1) {
                return (zzd) Enum.valueOf(zzd.class, r1);
            }

            public static zzhbt<zzd> zzd() {
                return zzm;
            }

            public static zzhbu zze() {
                return zza.zza;
            }

            private static /* synthetic */ zzd[] zzf() {
                return new zzd[]{zza, zzb, zzc, zzd, zze, zzf};
            }

            @Override // java.lang.Enum
            public final String toString() {
                return Integer.toString(zza());
            }

            @Override // com.google.android.gms.internal.ads.zzhbs
            public final int zza() {
                return this.zzo;
            }
        }

        static {
            zzaf r0 = new zzaf();
            zzi = r0;
            zzhbo.zzca(zzaf.class, r0);
        }

        private zzaf() {
            this.zzl = zzhbo.zzbK();
            this.zzp = "";
            this.zzu = "";
        }

        static /* synthetic */ void zzA(zzaf r0, int r1, zza r2) {
            r0.zzaC(r1, r2);
        }

        static /* synthetic */ void zzB(zzaf r0, zza r1) {
            r0.zzaj(r1);
        }

        static /* synthetic */ void zzC(zzaf r0, int r1, zza r2) {
            r0.zzak(r1, r2);
        }

        static /* synthetic */ void zzD(zzaf r0, Iterable r1) {
            r0.zzai(r1);
        }

        static /* synthetic */ void zzE(zzaf r0) {
            r0.zzaq();
        }

        static /* synthetic */ void zzF(zzaf r0, int r1) {
            r0.zzau(r1);
        }

        static /* synthetic */ void zzS(zzaf r0, int r1) {
            r0.zzaA(r1);
        }

        static /* synthetic */ void zzT(zzaf r0) {
            r0.zzao();
        }

        static /* synthetic */ void zzU(zzaf r0, int r1) {
            r0.zzaD(r1);
        }

        static /* synthetic */ void zzV(zzaf r0) {
            r0.zzar();
        }

        static /* synthetic */ void zzW(zzaf r0, long r1) {
            r0.zzaE(r1);
        }

        static /* synthetic */ void zzX(zzaf r0) {
            r0.zzas();
        }

        static /* synthetic */ void zzY(zzaf r0, String r1) {
            r0.zzav(r1);
        }

        static /* synthetic */ void zzZ(zzaf r0) {
            r0.zzal();
        }

        private void zzaA(int r2) {
            this.zzk |= 1;
            this.zzm = r2;
        }

        private void zzaB(long r2) {
            this.zzk |= 32;
            this.zzv = r2;
        }

        private void zzaC(int r2, zza r3) {
            r3.getClass();
            zzat();
            this.zzl.set(r2, r3);
        }

        private void zzaD(int r2) {
            this.zzk |= 2;
            this.zzn = r2;
        }

        private void zzaE(long r2) {
            this.zzk |= 4;
            this.zzo = r2;
        }

        static /* synthetic */ void zzaa(zzaf r0, zzhac r1) {
            r0.zzaw(r1);
        }

        static /* synthetic */ void zzab(zzaf r0, String r1) {
            r0.zzay(r1);
        }

        static /* synthetic */ void zzac(zzaf r0) {
            r0.zzan();
        }

        static /* synthetic */ void zzad(zzaf r0, zzhac r1) {
            r0.zzaz(r1);
        }

        static /* synthetic */ void zzae(zzaf r0, long r1) {
            r0.zzaB(r1);
        }

        static /* synthetic */ void zzaf(zzaf r0) {
            r0.zzap();
        }

        static /* synthetic */ void zzag(zzaf r0, int r1) {
            r0.zzax(r1);
        }

        static /* synthetic */ void zzah(zzaf r0) {
            r0.zzam();
        }

        private void zzai(Iterable<? extends zza> r2) {
            zzat();
            zzgzi.zzaQ(r2, this.zzl);
        }

        private void zzaj(zza r2) {
            r2.getClass();
            zzat();
            this.zzl.add(r2);
        }

        private void zzak(int r2, zza r3) {
            r3.getClass();
            zzat();
            this.zzl.add(r2, r3);
        }

        private void zzal() {
            this.zzk &= -9;
            this.zzp = zzl().zzI();
        }

        private void zzam() {
            this.zzk &= -65;
            this.zzw = 0;
        }

        private void zzan() {
            this.zzk &= -17;
            this.zzu = zzl().zzJ();
        }

        private void zzao() {
            this.zzk &= -2;
            this.zzm = 0;
        }

        private void zzap() {
            this.zzk &= -33;
            this.zzv = 0;
        }

        private void zzaq() {
            this.zzl = zzhbo.zzbK();
        }

        private void zzar() {
            this.zzk &= -3;
            this.zzn = 0;
        }

        private void zzas() {
            this.zzk &= -5;
            this.zzo = 0;
        }

        private void zzat() {
            zzhca<zza> r0 = this.zzl;
            if (r0.zzc() == true) goto L6;
            this.zzl = zzhbo.zzbL(r0);
            return;
        }

        private void zzau(int r2) {
            zzat();
            this.zzl.remove(r2);
        }

        private void zzav(String r2) {
            r2.getClass();
            this.zzk |= 8;
            this.zzp = r2;
        }

        private void zzaw(zzhac r1) {
            this.zzp = r1.zzy();
            this.zzk |= 8;
        }

        private void zzax(int r2) {
            this.zzk |= 64;
            this.zzw = r2;
        }

        private void zzay(String r2) {
            r2.getClass();
            this.zzk |= 16;
            this.zzu = r2;
        }

        private void zzaz(zzhac r1) {
            this.zzu = r1.zzy();
            this.zzk |= 16;
        }

        public static zzc zzi() {
            return zzi.zzaZ();
        }

        public static zzc zzj(zzaf r1) {
            return zzi.zzba(r1);
        }

        static /* synthetic */ zzaf zzk() {
            return zzi;
        }

        public static zzaf zzl() {
            return zzi;
        }

        public static zzaf zzm(InputStream r1) throws IOException {
            return (zzaf) zzhbo.zzbk(zzi, r1);
        }

        public static zzaf zzn(InputStream r1, zzhay r2) throws IOException {
            return (zzaf) zzhbo.zzbl(zzi, r1, r2);
        }

        public static zzaf zzo(zzhac r1) throws zzhcd {
            return (zzaf) zzhbo.zzbm(zzi, r1);
        }

        public static zzaf zzp(zzham r1) throws IOException {
            return (zzaf) zzhbo.zzbn(zzi, r1);
        }

        public static zzaf zzq(InputStream r1) throws IOException {
            return (zzaf) zzhbo.zzbo(zzi, r1);
        }

        public static zzaf zzr(ByteBuffer r1) throws zzhcd {
            return (zzaf) zzhbo.zzbp(zzi, r1);
        }

        public static zzaf zzs(byte[] r1) throws zzhcd {
            return (zzaf) zzhbo.zzbq(zzi, r1);
        }

        public static zzaf zzt(zzhac r1, zzhay r2) throws zzhcd {
            return (zzaf) zzhbo.zzbr(zzi, r1, r2);
        }

        public static zzaf zzu(zzham r1, zzhay r2) throws IOException {
            return (zzaf) zzhbo.zzbs(zzi, r1, r2);
        }

        public static zzaf zzv(InputStream r1, zzhay r2) throws IOException {
            return (zzaf) zzhbo.zzbu(zzi, r1, r2);
        }

        public static zzaf zzw(ByteBuffer r1, zzhay r2) throws zzhcd {
            return (zzaf) zzhbo.zzbv(zzi, r1, r2);
        }

        public static zzaf zzx(byte[] r1, zzhay r2) throws zzhcd {
            return (zzaf) zzhbo.zzbx(zzi, r1, r2);
        }

        public static zzhdm<zzaf> zzy() {
            return zzi.zzbM();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzag
        public zzhac zzG() {
            return zzhac.zzw(this.zzp);
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzag
        public zzhac zzH() {
            return zzhac.zzw(this.zzu);
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzag
        public String zzI() {
            return this.zzp;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzag
        public String zzJ() {
            return this.zzu;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzag
        public List<zza> zzK() {
            return this.zzl;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzag
        public boolean zzL() {
            if ((this.zzk & 8) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzag
        public boolean zzM() {
            if ((this.zzk & 64) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzag
        public boolean zzN() {
            if ((this.zzk & 16) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzag
        public boolean zzO() {
            if ((this.zzk & 1) == 0) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzag
        public boolean zzP() {
            if ((this.zzk & 32) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzag
        public boolean zzQ() {
            if ((this.zzk & 2) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzag
        public boolean zzR() {
            if ((this.zzk & 4) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzag
        public int zza() {
            return this.zzw;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzag
        public int zzb() {
            return this.zzm;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzag
        public int zzc() {
            return this.zzl.size();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzag
        public int zzd() {
            return this.zzn;
        }

        @Override // com.google.android.gms.internal.ads.zzhbo
        protected final Object zzde(zzhbn r2, Object r3, Object r4) {
            zzhbn r5 = zzhbn.zza;
            AnonymousClass1 r6 = null;
            switch(r2.ordinal()) {
                case 0: goto L29;
                case 1: goto L27;
                case 2: goto L26;
                case 3: goto L24;
                case 4: goto L22;
                case 5: goto L20;
                case 6: goto L6;
                default: goto L5;
            };
        L6:
            zzhdm<zzaf> r7 = zzj;
            if (r7 == null) goto L9;
        L18:
            return r7;
        L9:
            monitor-enter(zzaf.class);
            r7 = zzj;     // Catch: Throwable -> L15
            if (r7 != null) goto L13;
            r7 = new zzhbj(zzi);     // Catch: Throwable -> L15
            zzj = r7;     // Catch: Throwable -> L15
        L13:
            monitor-exit(zzaf.class);     // Catch: Throwable -> L15
        L15:
            th = move-exception;
            throw th;
        L27:
            return null;
        L5:
            throw new UnsupportedOperationException();
        L20:
            return zzi;
        L22:
            return new zzc(r6);
        L24:
            return new zzaf();
        L26:
            return zzhbo.zzbR(zzi, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001\u001b\u0002င\u0000\u0003င\u0001\u0004ဂ\u0002\u0005ဈ\u0003\u0006ဈ\u0004\u0007ဂ\u0005\bင\u0006", new Object[]{"zzk", "zzl", zza.class, "zzm", "zzn", "zzo", "zzp", "zzu", "zzv", "zzw"});
        L29:
            return (byte) 1;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzag
        public long zze() {
            return this.zzv;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzag
        public long zzf() {
            return this.zzo;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzag
        public zza zzg(int r2) {
            return this.zzl.get(r2);
        }

        public zzb zzh(int r2) {
            return this.zzl.get(r2);
        }

        public List<? extends zzb> zzz() {
            return this.zzl;
        }
    }

    public interface zzag extends zzhdf {
        zzhac zzG();

        zzhac zzH();

        String zzI();

        String zzJ();

        List<zzaf.zza> zzK();

        boolean zzL();

        boolean zzM();

        boolean zzN();

        boolean zzO();

        boolean zzP();

        boolean zzQ();

        boolean zzR();

        int zza();

        int zzb();

        int zzc();

        int zzd();

        long zze();

        long zzf();

        zzaf.zza zzg(int r1);
    }

    public final class zzah extends zzhbo<zzah, zza> implements zzak {
        private static final zzah zzl = null;
        private static volatile zzhdm<zzah> zzm;
        private int zzA;
        private int zzB;
        private zzai zzC;
        private int zzn;
        private int zzo;
        private int zzp;
        private int zzu;
        private int zzv;
        private int zzw;
        private int zzx;
        private int zzy;
        private int zzz;

        public final class zza extends zzhbi<zzah, zza> implements zzak {
            private zza() {
                super(zzah.zzm());
            }

            /* synthetic */ zza(AnonymousClass1 r1) {
                this();
            }

            public zza zzA(int r2) {
                zzbu();
                zzah.zzH((zzah) this.zza, r2);
                return this;
            }

            public zza zzB(int r2) {
                zzbu();
                zzah.zzaf((zzah) this.zza, r2);
                return this;
            }

            public zza zzC(int r2) {
                zzbu();
                zzah.zzad((zzah) this.zza, r2);
                return this;
            }

            public zza zzD(zzai.zza r2) {
                zzbu();
                zzah.zzah((zzah) this.zza, r2.zzbn());
                return this;
            }

            public zza zzE(zzai r2) {
                zzbu();
                zzah.zzah((zzah) this.zza, r2);
                return this;
            }

            public zza zzF(int r2) {
                zzbu();
                zzah.zzF((zzah) this.zza, r2);
                return this;
            }

            public zza zzG(int r2) {
                zzbu();
                zzah.zzX((zzah) this.zza, r2);
                return this;
            }

            public zza zzH(int r2) {
                zzbu();
                zzah.zzV((zzah) this.zza, r2);
                return this;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzak
            public zzai zzI() {
                return ((zzah) this.zza).zzI();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzak
            public boolean zzJ() {
                return ((zzah) this.zza).zzJ();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzak
            public boolean zzK() {
                return ((zzah) this.zza).zzK();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzak
            public boolean zzL() {
                return ((zzah) this.zza).zzL();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzak
            public boolean zzM() {
                return ((zzah) this.zza).zzM();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzak
            public boolean zzN() {
                return ((zzah) this.zza).zzN();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzak
            public boolean zzO() {
                return ((zzah) this.zza).zzO();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzak
            public boolean zzP() {
                return ((zzah) this.zza).zzP();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzak
            public boolean zzQ() {
                return ((zzah) this.zza).zzQ();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzak
            public boolean zzR() {
                return ((zzah) this.zza).zzR();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzak
            public boolean zzS() {
                return ((zzah) this.zza).zzS();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzak
            public boolean zzT() {
                return ((zzah) this.zza).zzT();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzak
            public int zza() {
                return ((zzah) this.zza).zza();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzak
            public int zzb() {
                return ((zzah) this.zza).zzb();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzak
            public int zzc() {
                return ((zzah) this.zza).zzc();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzak
            public int zzd() {
                return ((zzah) this.zza).zzd();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzak
            public int zze() {
                return ((zzah) this.zza).zze();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzak
            public int zzf() {
                return ((zzah) this.zza).zzf();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzak
            public int zzg() {
                return ((zzah) this.zza).zzg();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzak
            public int zzh() {
                return ((zzah) this.zza).zzh();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzak
            public zzq zzi() {
                return ((zzah) this.zza).zzi();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzak
            public zzq zzj() {
                return ((zzah) this.zza).zzj();
            }

            public zza zzk() {
                zzbu();
                zzah.zzE((zzah) this.zza);
                return this;
            }

            public zza zzl() {
                zzbu();
                zzah.zzC((zzah) this.zza);
                return this;
            }

            public zza zzm() {
                zzbu();
                zzah.zzaa((zzah) this.zza);
                return this;
            }

            public zza zzn() {
                zzbu();
                zzah.zzac((zzah) this.zza);
                return this;
            }

            public zza zzo() {
                zzbu();
                zzah.zzU((zzah) this.zza);
                return this;
            }

            public zza zzp() {
                zzbu();
                zzah.zzag((zzah) this.zza);
                return this;
            }

            public zza zzq() {
                zzbu();
                zzah.zzae((zzah) this.zza);
                return this;
            }

            public zza zzr() {
                zzbu();
                zzah.zzaj((zzah) this.zza);
                return this;
            }

            public zza zzs() {
                zzbu();
                zzah.zzG((zzah) this.zza);
                return this;
            }

            public zza zzt() {
                zzbu();
                zzah.zzY((zzah) this.zza);
                return this;
            }

            public zza zzu() {
                zzbu();
                zzah.zzW((zzah) this.zza);
                return this;
            }

            public zza zzv(zzai r2) {
                zzbu();
                zzah.zzai((zzah) this.zza, r2);
                return this;
            }

            public zza zzw(zzq r2) {
                zzbu();
                zzah.zzD((zzah) this.zza, r2);
                return this;
            }

            public zza zzx(zzq r2) {
                zzbu();
                zzah.zzB((zzah) this.zza, r2);
                return this;
            }

            public zza zzy(int r2) {
                zzbu();
                zzah.zzZ((zzah) this.zza, r2);
                return this;
            }

            public zza zzz(int r2) {
                zzbu();
                zzah.zzab((zzah) this.zza, r2);
                return this;
            }
        }

        static {
            zzah r0 = new zzah();
            zzl = r0;
            zzhbo.zzca(zzah.class, r0);
        }

        private zzah() {
            this.zzo = 1000;
            this.zzp = 1000;
        }

        public static zzhdm<zzah> zzA() {
            return zzl.zzbM();
        }

        static /* synthetic */ void zzB(zzah r0, zzq r1) {
            r0.zzax(r1);
        }

        static /* synthetic */ void zzC(zzah r0) {
            r0.zzal();
        }

        static /* synthetic */ void zzD(zzah r0, zzq r1) {
            r0.zzaw(r1);
        }

        static /* synthetic */ void zzE(zzah r0) {
            r0.zzak();
        }

        static /* synthetic */ void zzF(zzah r0, int r1) {
            r0.zzaE(r1);
        }

        static /* synthetic */ void zzG(zzah r0) {
            r0.zzas();
        }

        static /* synthetic */ void zzH(zzah r0, int r1) {
            r0.zzaA(r1);
        }

        static /* synthetic */ void zzU(zzah r0) {
            r0.zzao();
        }

        static /* synthetic */ void zzV(zzah r0, int r1) {
            r0.zzaG(r1);
        }

        static /* synthetic */ void zzW(zzah r0) {
            r0.zzau();
        }

        static /* synthetic */ void zzX(zzah r0, int r1) {
            r0.zzaF(r1);
        }

        static /* synthetic */ void zzY(zzah r0) {
            r0.zzat();
        }

        static /* synthetic */ void zzZ(zzah r0, int r1) {
            r0.zzay(r1);
        }

        private void zzaA(int r2) {
            this.zzn |= 8;
            this.zzv = r2;
        }

        private void zzaB(int r2) {
            this.zzn |= 512;
            this.zzB = r2;
        }

        private void zzaC(int r2) {
            this.zzn |= 256;
            this.zzA = r2;
        }

        private void zzaD(zzai r1) {
            r1.getClass();
            this.zzC = r1;
            this.zzn |= Segment.SHARE_MINIMUM;
        }

        private void zzaE(int r2) {
            this.zzn |= 4;
            this.zzu = r2;
        }

        private void zzaF(int r2) {
            this.zzn |= 32;
            this.zzx = r2;
        }

        private void zzaG(int r2) {
            this.zzn |= 16;
            this.zzw = r2;
        }

        static /* synthetic */ void zzaa(zzah r0) {
            r0.zzam();
        }

        static /* synthetic */ void zzab(zzah r0, int r1) {
            r0.zzaz(r1);
        }

        static /* synthetic */ void zzac(zzah r0) {
            r0.zzan();
        }

        static /* synthetic */ void zzad(zzah r0, int r1) {
            r0.zzaC(r1);
        }

        static /* synthetic */ void zzae(zzah r0) {
            r0.zzaq();
        }

        static /* synthetic */ void zzaf(zzah r0, int r1) {
            r0.zzaB(r1);
        }

        static /* synthetic */ void zzag(zzah r0) {
            r0.zzap();
        }

        static /* synthetic */ void zzah(zzah r0, zzai r1) {
            r0.zzaD(r1);
        }

        static /* synthetic */ void zzai(zzah r0, zzai r1) {
            r0.zzav(r1);
        }

        static /* synthetic */ void zzaj(zzah r0) {
            r0.zzar();
        }

        private void zzak() {
            this.zzn &= -3;
            this.zzp = 1000;
        }

        private void zzal() {
            this.zzn &= -2;
            this.zzo = 1000;
        }

        private void zzam() {
            this.zzn &= -65;
            this.zzy = 0;
        }

        private void zzan() {
            this.zzn &= -129;
            this.zzz = 0;
        }

        private void zzao() {
            this.zzn &= -9;
            this.zzv = 0;
        }

        private void zzap() {
            this.zzn &= -513;
            this.zzB = 0;
        }

        private void zzaq() {
            this.zzn &= -257;
            this.zzA = 0;
        }

        private void zzar() {
            this.zzC = null;
            this.zzn &= -1025;
        }

        private void zzas() {
            this.zzn &= -5;
            this.zzu = 0;
        }

        private void zzat() {
            this.zzn &= -33;
            this.zzx = 0;
        }

        private void zzau() {
            this.zzn &= -17;
            this.zzw = 0;
        }

        private void zzav(zzai r3) {
            r3.getClass();
            zzai r0 = this.zzC;
            if (r0 != null) goto L5;
        L7:
            this.zzC = r3;
            this.zzn |= Segment.SHARE_MINIMUM;
            return;
        L5:
            if (r0 == zzai.zzf()) goto L7;
            zzai.zza r1 = zzai.zzd(r0);
            r1.zzbj(r3);
            r3 = r1.zzbo();
            goto L7
        }

        private void zzaw(zzq r1) {
            this.zzp = r1.zza();
            this.zzn |= 2;
        }

        private void zzax(zzq r1) {
            this.zzo = r1.zza();
            this.zzn |= 1;
        }

        private void zzay(int r2) {
            this.zzn |= 64;
            this.zzy = r2;
        }

        private void zzaz(int r2) {
            this.zzn |= TJ.FLAG_FORCESSE3;
            this.zzz = r2;
        }

        public static zza zzk() {
            return zzl.zzaZ();
        }

        public static zza zzl(zzah r1) {
            return zzl.zzba(r1);
        }

        static /* synthetic */ zzah zzm() {
            return zzl;
        }

        public static zzah zzn() {
            return zzl;
        }

        public static zzah zzo(InputStream r1) throws IOException {
            return (zzah) zzhbo.zzbk(zzl, r1);
        }

        public static zzah zzp(InputStream r1, zzhay r2) throws IOException {
            return (zzah) zzhbo.zzbl(zzl, r1, r2);
        }

        public static zzah zzq(zzhac r1) throws zzhcd {
            return (zzah) zzhbo.zzbm(zzl, r1);
        }

        public static zzah zzr(zzham r1) throws IOException {
            return (zzah) zzhbo.zzbn(zzl, r1);
        }

        public static zzah zzs(InputStream r1) throws IOException {
            return (zzah) zzhbo.zzbo(zzl, r1);
        }

        public static zzah zzt(ByteBuffer r1) throws zzhcd {
            return (zzah) zzhbo.zzbp(zzl, r1);
        }

        public static zzah zzu(byte[] r1) throws zzhcd {
            return (zzah) zzhbo.zzbq(zzl, r1);
        }

        public static zzah zzv(zzhac r1, zzhay r2) throws zzhcd {
            return (zzah) zzhbo.zzbr(zzl, r1, r2);
        }

        public static zzah zzw(zzham r1, zzhay r2) throws IOException {
            return (zzah) zzhbo.zzbs(zzl, r1, r2);
        }

        public static zzah zzx(InputStream r1, zzhay r2) throws IOException {
            return (zzah) zzhbo.zzbu(zzl, r1, r2);
        }

        public static zzah zzy(ByteBuffer r1, zzhay r2) throws zzhcd {
            return (zzah) zzhbo.zzbv(zzl, r1, r2);
        }

        public static zzah zzz(byte[] r1, zzhay r2) throws zzhcd {
            return (zzah) zzhbo.zzbx(zzl, r1, r2);
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzak
        public zzai zzI() {
            zzai r0 = this.zzC;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzai.zzf();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzak
        public boolean zzJ() {
            if ((this.zzn & 2) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzak
        public boolean zzK() {
            if ((this.zzn & 1) == 0) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzak
        public boolean zzL() {
            if ((this.zzn & 64) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzak
        public boolean zzM() {
            if ((this.zzn & TJ.FLAG_FORCESSE3) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzak
        public boolean zzN() {
            if ((this.zzn & 8) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzak
        public boolean zzO() {
            if ((this.zzn & 512) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzak
        public boolean zzP() {
            if ((this.zzn & 256) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzak
        public boolean zzQ() {
            if ((this.zzn & Segment.SHARE_MINIMUM) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzak
        public boolean zzR() {
            if ((this.zzn & 4) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzak
        public boolean zzS() {
            if ((this.zzn & 32) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzak
        public boolean zzT() {
            if ((this.zzn & 16) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzak
        public int zza() {
            return this.zzy;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzak
        public int zzb() {
            return this.zzz;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzak
        public int zzc() {
            return this.zzv;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzak
        public int zzd() {
            return this.zzB;
        }

        @Override // com.google.android.gms.internal.ads.zzhbo
        protected final Object zzde(zzhbn r2, Object r3, Object r4) {
            zzhbn r5 = zzhbn.zza;
            AnonymousClass1 r6 = null;
            switch(r2.ordinal()) {
                case 0: goto L29;
                case 1: goto L27;
                case 2: goto L26;
                case 3: goto L24;
                case 4: goto L22;
                case 5: goto L20;
                case 6: goto L6;
                default: goto L5;
            };
        L6:
            zzhdm<zzah> r7 = zzm;
            if (r7 == null) goto L9;
        L18:
            return r7;
        L9:
            monitor-enter(zzah.class);
            r7 = zzm;     // Catch: Throwable -> L15
            if (r7 != null) goto L13;
            r7 = new zzhbj(zzl);     // Catch: Throwable -> L15
            zzm = r7;     // Catch: Throwable -> L15
        L13:
            monitor-exit(zzah.class);     // Catch: Throwable -> L15
        L15:
            th = move-exception;
            throw th;
        L27:
            return null;
        L5:
            throw new UnsupportedOperationException();
        L20:
            return zzl;
        L22:
            return new zza(r6);
        L24:
            return new zzah();
        L26:
            return zzhbo.zzbR(zzl, "\u0001\u000b\u0000\u0001\u0001\u000b\u000b\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004\u0006င\u0005\u0007င\u0006\bင\u0007\tင\b\nင\t\u000bဉ\n", new Object[]{"zzn", "zzo", zzq.zze(), "zzp", zzq.zze(), "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzA", "zzB", "zzC"});
        L29:
            return (byte) 1;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzak
        public int zze() {
            return this.zzA;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzak
        public int zzf() {
            return this.zzu;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzak
        public int zzg() {
            return this.zzx;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzak
        public int zzh() {
            return this.zzw;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzak
        public zzq zzi() {
            zzq r0 = zzq.zzb(this.zzp);
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzq.zzc;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzak
        public zzq zzj() {
            zzq r0 = zzq.zzb(this.zzo);
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzq.zzc;
        }
    }

    public final class zzai extends zzhbo<zzai, zza> implements zzaj {
        private static final zzai zzc = null;
        private static volatile zzhdm<zzai> zzd;
        private int zze;
        private int zzf;
        private int zzg;

        public final class zza extends zzhbi<zzai, zza> implements zzaj {
            private zza() {
                super(zzai.zze());
            }

            /* synthetic */ zza(AnonymousClass1 r1) {
                this();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzaj
            public int zza() {
                return ((zzai) this.zza).zza();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzaj
            public int zzb() {
                return ((zzai) this.zza).zzb();
            }

            public zza zzc() {
                zzbu();
                zzai.zzw((zzai) this.zza);
                return this;
            }

            public zza zzd() {
                zzbu();
                zzai.zzy((zzai) this.zza);
                return this;
            }

            public zza zze(int r2) {
                zzbu();
                zzai.zzv((zzai) this.zza, r2);
                return this;
            }

            public zza zzf(int r2) {
                zzbu();
                zzai.zzx((zzai) this.zza, r2);
                return this;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzaj
            public boolean zzg() {
                return ((zzai) this.zza).zzg();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzaj
            public boolean zzh() {
                return ((zzai) this.zza).zzh();
            }
        }

        static {
            zzai r0 = new zzai();
            zzc = r0;
            zzhbo.zzca(zzai.class, r0);
        }

        private zzai() {
        }

        private void zzA() {
            this.zze &= -3;
            this.zzg = 0;
        }

        private void zzB(int r2) {
            this.zze |= 1;
            this.zzf = r2;
        }

        private void zzC(int r2) {
            this.zze |= 2;
            this.zzg = r2;
        }

        public static zza zzc() {
            return zzc.zzaZ();
        }

        public static zza zzd(zzai r1) {
            return zzc.zzba(r1);
        }

        static /* synthetic */ zzai zze() {
            return zzc;
        }

        public static zzai zzf() {
            return zzc;
        }

        public static zzai zzi(InputStream r1) throws IOException {
            return (zzai) zzhbo.zzbk(zzc, r1);
        }

        public static zzai zzj(InputStream r1, zzhay r2) throws IOException {
            return (zzai) zzhbo.zzbl(zzc, r1, r2);
        }

        public static zzai zzk(zzhac r1) throws zzhcd {
            return (zzai) zzhbo.zzbm(zzc, r1);
        }

        public static zzai zzl(zzham r1) throws IOException {
            return (zzai) zzhbo.zzbn(zzc, r1);
        }

        public static zzai zzm(InputStream r1) throws IOException {
            return (zzai) zzhbo.zzbo(zzc, r1);
        }

        public static zzai zzn(ByteBuffer r1) throws zzhcd {
            return (zzai) zzhbo.zzbp(zzc, r1);
        }

        public static zzai zzo(byte[] r1) throws zzhcd {
            return (zzai) zzhbo.zzbq(zzc, r1);
        }

        public static zzai zzp(zzhac r1, zzhay r2) throws zzhcd {
            return (zzai) zzhbo.zzbr(zzc, r1, r2);
        }

        public static zzai zzq(zzham r1, zzhay r2) throws IOException {
            return (zzai) zzhbo.zzbs(zzc, r1, r2);
        }

        public static zzai zzr(InputStream r1, zzhay r2) throws IOException {
            return (zzai) zzhbo.zzbu(zzc, r1, r2);
        }

        public static zzai zzs(ByteBuffer r1, zzhay r2) throws zzhcd {
            return (zzai) zzhbo.zzbv(zzc, r1, r2);
        }

        public static zzai zzt(byte[] r1, zzhay r2) throws zzhcd {
            return (zzai) zzhbo.zzbx(zzc, r1, r2);
        }

        public static zzhdm<zzai> zzu() {
            return zzc.zzbM();
        }

        static /* synthetic */ void zzv(zzai r0, int r1) {
            r0.zzB(r1);
        }

        static /* synthetic */ void zzw(zzai r0) {
            r0.zzz();
        }

        static /* synthetic */ void zzx(zzai r0, int r1) {
            r0.zzC(r1);
        }

        static /* synthetic */ void zzy(zzai r0) {
            r0.zzA();
        }

        private void zzz() {
            this.zze &= -2;
            this.zzf = 0;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzaj
        public int zza() {
            return this.zzf;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzaj
        public int zzb() {
            return this.zzg;
        }

        @Override // com.google.android.gms.internal.ads.zzhbo
        protected final Object zzde(zzhbn r2, Object r3, Object r4) {
            zzhbn r5 = zzhbn.zza;
            AnonymousClass1 r6 = null;
            switch(r2.ordinal()) {
                case 0: goto L29;
                case 1: goto L27;
                case 2: goto L26;
                case 3: goto L24;
                case 4: goto L22;
                case 5: goto L20;
                case 6: goto L6;
                default: goto L5;
            };
        L6:
            zzhdm<zzai> r7 = zzd;
            if (r7 == null) goto L9;
        L18:
            return r7;
        L9:
            monitor-enter(zzai.class);
            r7 = zzd;     // Catch: Throwable -> L15
            if (r7 != null) goto L13;
            r7 = new zzhbj(zzc);     // Catch: Throwable -> L15
            zzd = r7;     // Catch: Throwable -> L15
        L13:
            monitor-exit(zzai.class);     // Catch: Throwable -> L15
        L15:
            th = move-exception;
            throw th;
        L27:
            return null;
        L5:
            throw new UnsupportedOperationException();
        L20:
            return zzc;
        L22:
            return new zza(r6);
        L24:
            return new zzai();
        L26:
            return zzhbo.zzbR(zzc, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"zze", "zzf", "zzg"});
        L29:
            return (byte) 1;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzaj
        public boolean zzg() {
            if ((this.zze & 1) == 0) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzaj
        public boolean zzh() {
            if ((this.zze & 2) == 0) goto L6;
            return true;
        L6:
            return false;
        }
    }

    public interface zzaj extends zzhdf {
        int zza();

        int zzb();

        boolean zzg();

        boolean zzh();
    }

    public interface zzak extends zzhdf {
        zzai zzI();

        boolean zzJ();

        boolean zzK();

        boolean zzL();

        boolean zzM();

        boolean zzN();

        boolean zzO();

        boolean zzP();

        boolean zzQ();

        boolean zzR();

        boolean zzS();

        boolean zzT();

        int zza();

        int zzb();

        int zzc();

        int zzd();

        int zze();

        int zzf();

        int zzg();

        int zzh();

        zzq zzi();

        zzq zzj();
    }

    public final class zzal extends zzhbo<zzal, zza> implements zzam {
        private static final zzal zzc = null;
        private static volatile zzhdm<zzal> zzd;
        private int zze;
        private int zzf;
        private int zzg;

        public final class zza extends zzhbi<zzal, zza> implements zzam {
            private zza() {
                super(zzal.zze());
            }

            /* synthetic */ zza(AnonymousClass1 r1) {
                this();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzam
            public int zza() {
                return ((zzal) this.zza).zza();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzam
            public int zzb() {
                return ((zzal) this.zza).zzb();
            }

            public zza zzc() {
                zzbu();
                zzal.zzy((zzal) this.zza);
                return this;
            }

            public zza zzd() {
                zzbu();
                zzal.zzw((zzal) this.zza);
                return this;
            }

            public zza zze(int r2) {
                zzbu();
                zzal.zzx((zzal) this.zza, r2);
                return this;
            }

            public zza zzf(int r2) {
                zzbu();
                zzal.zzv((zzal) this.zza, r2);
                return this;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzam
            public boolean zzg() {
                return ((zzal) this.zza).zzg();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzam
            public boolean zzh() {
                return ((zzal) this.zza).zzh();
            }
        }

        static {
            zzal r0 = new zzal();
            zzc = r0;
            zzhbo.zzca(zzal.class, r0);
        }

        private zzal() {
        }

        private void zzA() {
            this.zze &= -2;
            this.zzf = 0;
        }

        private void zzB(int r2) {
            this.zze |= 2;
            this.zzg = r2;
        }

        private void zzC(int r2) {
            this.zze |= 1;
            this.zzf = r2;
        }

        public static zza zzc() {
            return zzc.zzaZ();
        }

        public static zza zzd(zzal r1) {
            return zzc.zzba(r1);
        }

        static /* synthetic */ zzal zze() {
            return zzc;
        }

        public static zzal zzf() {
            return zzc;
        }

        public static zzal zzi(InputStream r1) throws IOException {
            return (zzal) zzhbo.zzbk(zzc, r1);
        }

        public static zzal zzj(InputStream r1, zzhay r2) throws IOException {
            return (zzal) zzhbo.zzbl(zzc, r1, r2);
        }

        public static zzal zzk(zzhac r1) throws zzhcd {
            return (zzal) zzhbo.zzbm(zzc, r1);
        }

        public static zzal zzl(zzham r1) throws IOException {
            return (zzal) zzhbo.zzbn(zzc, r1);
        }

        public static zzal zzm(InputStream r1) throws IOException {
            return (zzal) zzhbo.zzbo(zzc, r1);
        }

        public static zzal zzn(ByteBuffer r1) throws zzhcd {
            return (zzal) zzhbo.zzbp(zzc, r1);
        }

        public static zzal zzo(byte[] r1) throws zzhcd {
            return (zzal) zzhbo.zzbq(zzc, r1);
        }

        public static zzal zzp(zzhac r1, zzhay r2) throws zzhcd {
            return (zzal) zzhbo.zzbr(zzc, r1, r2);
        }

        public static zzal zzq(zzham r1, zzhay r2) throws IOException {
            return (zzal) zzhbo.zzbs(zzc, r1, r2);
        }

        public static zzal zzr(InputStream r1, zzhay r2) throws IOException {
            return (zzal) zzhbo.zzbu(zzc, r1, r2);
        }

        public static zzal zzs(ByteBuffer r1, zzhay r2) throws zzhcd {
            return (zzal) zzhbo.zzbv(zzc, r1, r2);
        }

        public static zzal zzt(byte[] r1, zzhay r2) throws zzhcd {
            return (zzal) zzhbo.zzbx(zzc, r1, r2);
        }

        public static zzhdm<zzal> zzu() {
            return zzc.zzbM();
        }

        static /* synthetic */ void zzv(zzal r0, int r1) {
            r0.zzC(r1);
        }

        static /* synthetic */ void zzw(zzal r0) {
            r0.zzA();
        }

        static /* synthetic */ void zzx(zzal r0, int r1) {
            r0.zzB(r1);
        }

        static /* synthetic */ void zzy(zzal r0) {
            r0.zzz();
        }

        private void zzz() {
            this.zze &= -3;
            this.zzg = 0;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzam
        public int zza() {
            return this.zzg;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzam
        public int zzb() {
            return this.zzf;
        }

        @Override // com.google.android.gms.internal.ads.zzhbo
        protected final Object zzde(zzhbn r2, Object r3, Object r4) {
            zzhbn r5 = zzhbn.zza;
            AnonymousClass1 r6 = null;
            switch(r2.ordinal()) {
                case 0: goto L29;
                case 1: goto L27;
                case 2: goto L26;
                case 3: goto L24;
                case 4: goto L22;
                case 5: goto L20;
                case 6: goto L6;
                default: goto L5;
            };
        L6:
            zzhdm<zzal> r7 = zzd;
            if (r7 == null) goto L9;
        L18:
            return r7;
        L9:
            monitor-enter(zzal.class);
            r7 = zzd;     // Catch: Throwable -> L15
            if (r7 != null) goto L13;
            r7 = new zzhbj(zzc);     // Catch: Throwable -> L15
            zzd = r7;     // Catch: Throwable -> L15
        L13:
            monitor-exit(zzal.class);     // Catch: Throwable -> L15
        L15:
            th = move-exception;
            throw th;
        L27:
            return null;
        L5:
            throw new UnsupportedOperationException();
        L20:
            return zzc;
        L22:
            return new zza(r6);
        L24:
            return new zzal();
        L26:
            return zzhbo.zzbR(zzc, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"zze", "zzf", "zzg"});
        L29:
            return (byte) 1;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzam
        public boolean zzg() {
            if ((this.zze & 2) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzam
        public boolean zzh() {
            if ((this.zze & 1) == 0) goto L5;
            return true;
        L5:
            return false;
        }
    }

    public interface zzam extends zzhdf {
        int zza();

        int zzb();

        boolean zzg();

        boolean zzh();
    }

    public final class zzan extends zzhbo<zzan, zza> implements zzao {
        private static final zzan zzd = null;
        private static volatile zzhdm<zzan> zze;
        private int zzf;
        private String zzg;
        private int zzh;
        private zzap zzi;

        public final class zza extends zzhbi<zzan, zza> implements zzao {
            private zza() {
                super(zzan.zze());
            }

            /* synthetic */ zza(AnonymousClass1 r1) {
                this();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzao
            public zzq zza() {
                return ((zzan) this.zza).zza();
            }

            public zza zzb() {
                zzbu();
                zzan.zzA((zzan) this.zza);
                return this;
            }

            public zza zzc() {
                zzbu();
                zzan.zzG((zzan) this.zza);
                return this;
            }

            public zza zzd() {
                zzbu();
                zzan.zzD((zzan) this.zza);
                return this;
            }

            public zza zze(zzap r2) {
                zzbu();
                zzan.zzF((zzan) this.zza, r2);
                return this;
            }

            public zza zzf(String r2) {
                zzbu();
                zzan.zzz((zzan) this.zza, r2);
                return this;
            }

            public zza zzg(zzhac r2) {
                zzbu();
                zzan.zzB((zzan) this.zza, r2);
                return this;
            }

            public zza zzh(zzap.zza r2) {
                zzbu();
                zzan.zzE((zzan) this.zza, r2.zzbn());
                return this;
            }

            public zza zzi(zzap r2) {
                zzbu();
                zzan.zzE((zzan) this.zza, r2);
                return this;
            }

            public zza zzj(zzq r2) {
                zzbu();
                zzan.zzC((zzan) this.zza, r2);
                return this;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzao
            public zzap zzk() {
                return ((zzan) this.zza).zzk();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzao
            public zzhac zzl() {
                return ((zzan) this.zza).zzl();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzao
            public String zzm() {
                return ((zzan) this.zza).zzm();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzao
            public boolean zzn() {
                return ((zzan) this.zza).zzn();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzao
            public boolean zzo() {
                return ((zzan) this.zza).zzo();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzao
            public boolean zzp() {
                return ((zzan) this.zza).zzp();
            }
        }

        static {
            zzan r0 = new zzan();
            zzd = r0;
            zzhbo.zzca(zzan.class, r0);
        }

        private zzan() {
            this.zzg = "";
        }

        static /* synthetic */ void zzA(zzan r0) {
            r0.zzH();
        }

        static /* synthetic */ void zzB(zzan r0, zzhac r1) {
            r0.zzM(r1);
        }

        static /* synthetic */ void zzC(zzan r0, zzq r1) {
            r0.zzO(r1);
        }

        static /* synthetic */ void zzD(zzan r0) {
            r0.zzJ();
        }

        static /* synthetic */ void zzE(zzan r0, zzap r1) {
            r0.zzN(r1);
        }

        static /* synthetic */ void zzF(zzan r0, zzap r1) {
            r0.zzK(r1);
        }

        static /* synthetic */ void zzG(zzan r0) {
            r0.zzI();
        }

        private void zzH() {
            this.zzf &= -2;
            this.zzg = zzf().zzm();
        }

        private void zzI() {
            this.zzi = null;
            this.zzf &= -5;
        }

        private void zzJ() {
            this.zzf &= -3;
            this.zzh = 0;
        }

        private void zzK(zzap r3) {
            r3.getClass();
            zzap r0 = this.zzi;
            if (r0 != null) goto L5;
        L7:
            this.zzi = r3;
            this.zzf |= 4;
            return;
        L5:
            if (r0 == zzap.zzf()) goto L7;
            zzap.zza r1 = zzap.zzd(r0);
            r1.zzbj(r3);
            r3 = r1.zzbo();
            goto L7
        }

        private void zzL(String r2) {
            r2.getClass();
            this.zzf |= 1;
            this.zzg = r2;
        }

        private void zzM(zzhac r1) {
            this.zzg = r1.zzy();
            this.zzf |= 1;
        }

        private void zzN(zzap r1) {
            r1.getClass();
            this.zzi = r1;
            this.zzf |= 4;
        }

        private void zzO(zzq r1) {
            this.zzh = r1.zza();
            this.zzf |= 2;
        }

        public static zza zzc() {
            return zzd.zzaZ();
        }

        public static zza zzd(zzan r1) {
            return zzd.zzba(r1);
        }

        static /* synthetic */ zzan zze() {
            return zzd;
        }

        public static zzan zzf() {
            return zzd;
        }

        public static zzan zzg(InputStream r1) throws IOException {
            return (zzan) zzhbo.zzbk(zzd, r1);
        }

        public static zzan zzh(InputStream r1, zzhay r2) throws IOException {
            return (zzan) zzhbo.zzbl(zzd, r1, r2);
        }

        public static zzan zzi(zzhac r1) throws zzhcd {
            return (zzan) zzhbo.zzbm(zzd, r1);
        }

        public static zzan zzj(zzham r1) throws IOException {
            return (zzan) zzhbo.zzbn(zzd, r1);
        }

        public static zzan zzq(InputStream r1) throws IOException {
            return (zzan) zzhbo.zzbo(zzd, r1);
        }

        public static zzan zzr(ByteBuffer r1) throws zzhcd {
            return (zzan) zzhbo.zzbp(zzd, r1);
        }

        public static zzan zzs(byte[] r1) throws zzhcd {
            return (zzan) zzhbo.zzbq(zzd, r1);
        }

        public static zzan zzt(zzhac r1, zzhay r2) throws zzhcd {
            return (zzan) zzhbo.zzbr(zzd, r1, r2);
        }

        public static zzan zzu(zzham r1, zzhay r2) throws IOException {
            return (zzan) zzhbo.zzbs(zzd, r1, r2);
        }

        public static zzan zzv(InputStream r1, zzhay r2) throws IOException {
            return (zzan) zzhbo.zzbu(zzd, r1, r2);
        }

        public static zzan zzw(ByteBuffer r1, zzhay r2) throws zzhcd {
            return (zzan) zzhbo.zzbv(zzd, r1, r2);
        }

        public static zzan zzx(byte[] r1, zzhay r2) throws zzhcd {
            return (zzan) zzhbo.zzbx(zzd, r1, r2);
        }

        public static zzhdm<zzan> zzy() {
            return zzd.zzbM();
        }

        static /* synthetic */ void zzz(zzan r0, String r1) {
            r0.zzL(r1);
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzao
        public zzq zza() {
            zzq r0 = zzq.zzb(this.zzh);
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzq.zza;
        }

        @Override // com.google.android.gms.internal.ads.zzhbo
        protected final Object zzde(zzhbn r2, Object r3, Object r4) {
            zzhbn r5 = zzhbn.zza;
            AnonymousClass1 r6 = null;
            switch(r2.ordinal()) {
                case 0: goto L29;
                case 1: goto L27;
                case 2: goto L26;
                case 3: goto L24;
                case 4: goto L22;
                case 5: goto L20;
                case 6: goto L6;
                default: goto L5;
            };
        L6:
            zzhdm<zzan> r7 = zze;
            if (r7 == null) goto L9;
        L18:
            return r7;
        L9:
            monitor-enter(zzan.class);
            r7 = zze;     // Catch: Throwable -> L15
            if (r7 != null) goto L13;
            r7 = new zzhbj(zzd);     // Catch: Throwable -> L15
            zze = r7;     // Catch: Throwable -> L15
        L13:
            monitor-exit(zzan.class);     // Catch: Throwable -> L15
        L15:
            th = move-exception;
            throw th;
        L27:
            return null;
        L5:
            throw new UnsupportedOperationException();
        L20:
            return zzd;
        L22:
            return new zza(r6);
        L24:
            return new zzan();
        L26:
            return zzhbo.zzbR(zzd, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003ဉ\u0002", new Object[]{"zzf", "zzg", "zzh", zzq.zze(), "zzi"});
        L29:
            return (byte) 1;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzao
        public zzap zzk() {
            zzap r0 = this.zzi;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzap.zzf();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzao
        public zzhac zzl() {
            return zzhac.zzw(this.zzg);
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzao
        public String zzm() {
            return this.zzg;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzao
        public boolean zzn() {
            if ((this.zzf & 1) == 0) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzao
        public boolean zzo() {
            if ((this.zzf & 4) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzao
        public boolean zzp() {
            if ((this.zzf & 2) == 0) goto L6;
            return true;
        L6:
            return false;
        }
    }

    public interface zzao extends zzhdf {
        zzq zza();

        zzap zzk();

        zzhac zzl();

        String zzm();

        boolean zzn();

        boolean zzo();

        boolean zzp();
    }

    public final class zzap extends zzhbo<zzap, zza> implements zzaq {
        private static final zzap zzc = null;
        private static volatile zzhdm<zzap> zzd;
        private int zze;
        private int zzf;
        private int zzg;

        public final class zza extends zzhbi<zzap, zza> implements zzaq {
            private zza() {
                super(zzap.zze());
            }

            /* synthetic */ zza(AnonymousClass1 r1) {
                this();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzaq
            public int zza() {
                return ((zzap) this.zza).zza();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzaq
            public int zzb() {
                return ((zzap) this.zza).zzb();
            }

            public zza zzc() {
                zzbu();
                zzap.zzx((zzap) this.zza);
                return this;
            }

            public zza zzd() {
                zzbu();
                zzap.zzv((zzap) this.zza);
                return this;
            }

            public zza zze(int r2) {
                zzbu();
                zzap.zzw((zzap) this.zza, r2);
                return this;
            }

            public zza zzf(int r2) {
                zzbu();
                zzap.zzy((zzap) this.zza, r2);
                return this;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzaq
            public boolean zzg() {
                return ((zzap) this.zza).zzg();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzaq
            public boolean zzh() {
                return ((zzap) this.zza).zzh();
            }
        }

        static {
            zzap r0 = new zzap();
            zzc = r0;
            zzhbo.zzca(zzap.class, r0);
        }

        private zzap() {
        }

        private void zzA() {
            this.zze &= -2;
            this.zzf = 0;
        }

        private void zzB(int r2) {
            this.zze |= 2;
            this.zzg = r2;
        }

        private void zzC(int r2) {
            this.zze |= 1;
            this.zzf = r2;
        }

        public static zza zzc() {
            return zzc.zzaZ();
        }

        public static zza zzd(zzap r1) {
            return zzc.zzba(r1);
        }

        static /* synthetic */ zzap zze() {
            return zzc;
        }

        public static zzap zzf() {
            return zzc;
        }

        public static zzap zzi(InputStream r1) throws IOException {
            return (zzap) zzhbo.zzbk(zzc, r1);
        }

        public static zzap zzj(InputStream r1, zzhay r2) throws IOException {
            return (zzap) zzhbo.zzbl(zzc, r1, r2);
        }

        public static zzap zzk(zzhac r1) throws zzhcd {
            return (zzap) zzhbo.zzbm(zzc, r1);
        }

        public static zzap zzl(zzham r1) throws IOException {
            return (zzap) zzhbo.zzbn(zzc, r1);
        }

        public static zzap zzm(InputStream r1) throws IOException {
            return (zzap) zzhbo.zzbo(zzc, r1);
        }

        public static zzap zzn(ByteBuffer r1) throws zzhcd {
            return (zzap) zzhbo.zzbp(zzc, r1);
        }

        public static zzap zzo(byte[] r1) throws zzhcd {
            return (zzap) zzhbo.zzbq(zzc, r1);
        }

        public static zzap zzp(zzhac r1, zzhay r2) throws zzhcd {
            return (zzap) zzhbo.zzbr(zzc, r1, r2);
        }

        public static zzap zzq(zzham r1, zzhay r2) throws IOException {
            return (zzap) zzhbo.zzbs(zzc, r1, r2);
        }

        public static zzap zzr(InputStream r1, zzhay r2) throws IOException {
            return (zzap) zzhbo.zzbu(zzc, r1, r2);
        }

        public static zzap zzs(ByteBuffer r1, zzhay r2) throws zzhcd {
            return (zzap) zzhbo.zzbv(zzc, r1, r2);
        }

        public static zzap zzt(byte[] r1, zzhay r2) throws zzhcd {
            return (zzap) zzhbo.zzbx(zzc, r1, r2);
        }

        public static zzhdm<zzap> zzu() {
            return zzc.zzbM();
        }

        static /* synthetic */ void zzv(zzap r0) {
            r0.zzA();
        }

        static /* synthetic */ void zzw(zzap r0, int r1) {
            r0.zzB(r1);
        }

        static /* synthetic */ void zzx(zzap r0) {
            r0.zzz();
        }

        static /* synthetic */ void zzy(zzap r0, int r1) {
            r0.zzC(r1);
        }

        private void zzz() {
            this.zze &= -3;
            this.zzg = 0;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzaq
        public int zza() {
            return this.zzg;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzaq
        public int zzb() {
            return this.zzf;
        }

        @Override // com.google.android.gms.internal.ads.zzhbo
        protected final Object zzde(zzhbn r2, Object r3, Object r4) {
            zzhbn r5 = zzhbn.zza;
            AnonymousClass1 r6 = null;
            switch(r2.ordinal()) {
                case 0: goto L29;
                case 1: goto L27;
                case 2: goto L26;
                case 3: goto L24;
                case 4: goto L22;
                case 5: goto L20;
                case 6: goto L6;
                default: goto L5;
            };
        L6:
            zzhdm<zzap> r7 = zzd;
            if (r7 == null) goto L9;
        L18:
            return r7;
        L9:
            monitor-enter(zzap.class);
            r7 = zzd;     // Catch: Throwable -> L15
            if (r7 != null) goto L13;
            r7 = new zzhbj(zzc);     // Catch: Throwable -> L15
            zzd = r7;     // Catch: Throwable -> L15
        L13:
            monitor-exit(zzap.class);     // Catch: Throwable -> L15
        L15:
            th = move-exception;
            throw th;
        L27:
            return null;
        L5:
            throw new UnsupportedOperationException();
        L20:
            return zzc;
        L22:
            return new zza(r6);
        L24:
            return new zzap();
        L26:
            return zzhbo.zzbR(zzc, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"zze", "zzf", "zzg"});
        L29:
            return (byte) 1;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzaq
        public boolean zzg() {
            if ((this.zze & 2) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzaq
        public boolean zzh() {
            if ((this.zze & 1) == 0) goto L5;
            return true;
        L5:
            return false;
        }
    }

    public interface zzaq extends zzhdf {
        int zza();

        int zzb();

        boolean zzg();

        boolean zzh();
    }

    public final class zzar extends zzhbo<zzar, zza> implements zzas {
        private static final zzar zzd = null;
        private static volatile zzhdm<zzar> zze;
        private int zzf;
        private int zzg;
        private int zzh;
        private int zzi;

        public final class zza extends zzhbi<zzar, zza> implements zzas {
            private zza() {
                super(zzar.zzf());
            }

            /* synthetic */ zza(AnonymousClass1 r1) {
                this();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzas
            public int zza() {
                return ((zzar) this.zza).zza();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzas
            public int zzb() {
                return ((zzar) this.zza).zzb();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzas
            public int zzc() {
                return ((zzar) this.zza).zzc();
            }

            public zza zzd() {
                zzbu();
                zzar.zzy((zzar) this.zza);
                return this;
            }

            public zza zze() {
                zzbu();
                zzar.zzC((zzar) this.zza);
                return this;
            }

            public zza zzf() {
                zzbu();
                zzar.zzA((zzar) this.zza);
                return this;
            }

            public zza zzg(int r2) {
                zzbu();
                zzar.zzx((zzar) this.zza, r2);
                return this;
            }

            public zza zzh(int r2) {
                zzbu();
                zzar.zzB((zzar) this.zza, r2);
                return this;
            }

            public zza zzi(int r2) {
                zzbu();
                zzar.zzz((zzar) this.zza, r2);
                return this;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzas
            public boolean zzj() {
                return ((zzar) this.zza).zzj();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzas
            public boolean zzk() {
                return ((zzar) this.zza).zzk();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzas
            public boolean zzl() {
                return ((zzar) this.zza).zzl();
            }
        }

        static {
            zzar r0 = new zzar();
            zzd = r0;
            zzhbo.zzca(zzar.class, r0);
        }

        private zzar() {
        }

        static /* synthetic */ void zzA(zzar r0) {
            r0.zzF();
        }

        static /* synthetic */ void zzB(zzar r0, int r1) {
            r0.zzH(r1);
        }

        static /* synthetic */ void zzC(zzar r0) {
            r0.zzE();
        }

        private void zzD() {
            this.zzf &= -2;
            this.zzg = 0;
        }

        private void zzE() {
            this.zzf &= -5;
            this.zzi = 0;
        }

        private void zzF() {
            this.zzf &= -3;
            this.zzh = 0;
        }

        private void zzG(int r2) {
            this.zzf |= 1;
            this.zzg = r2;
        }

        private void zzH(int r2) {
            this.zzf |= 4;
            this.zzi = r2;
        }

        private void zzI(int r2) {
            this.zzf |= 2;
            this.zzh = r2;
        }

        public static zza zzd() {
            return zzd.zzaZ();
        }

        public static zza zze(zzar r1) {
            return zzd.zzba(r1);
        }

        static /* synthetic */ zzar zzf() {
            return zzd;
        }

        public static zzar zzg() {
            return zzd;
        }

        public static zzar zzh(InputStream r1) throws IOException {
            return (zzar) zzhbo.zzbk(zzd, r1);
        }

        public static zzar zzi(InputStream r1, zzhay r2) throws IOException {
            return (zzar) zzhbo.zzbl(zzd, r1, r2);
        }

        public static zzar zzm(zzhac r1) throws zzhcd {
            return (zzar) zzhbo.zzbm(zzd, r1);
        }

        public static zzar zzn(zzham r1) throws IOException {
            return (zzar) zzhbo.zzbn(zzd, r1);
        }

        public static zzar zzo(InputStream r1) throws IOException {
            return (zzar) zzhbo.zzbo(zzd, r1);
        }

        public static zzar zzp(ByteBuffer r1) throws zzhcd {
            return (zzar) zzhbo.zzbp(zzd, r1);
        }

        public static zzar zzq(byte[] r1) throws zzhcd {
            return (zzar) zzhbo.zzbq(zzd, r1);
        }

        public static zzar zzr(zzhac r1, zzhay r2) throws zzhcd {
            return (zzar) zzhbo.zzbr(zzd, r1, r2);
        }

        public static zzar zzs(zzham r1, zzhay r2) throws IOException {
            return (zzar) zzhbo.zzbs(zzd, r1, r2);
        }

        public static zzar zzt(InputStream r1, zzhay r2) throws IOException {
            return (zzar) zzhbo.zzbu(zzd, r1, r2);
        }

        public static zzar zzu(ByteBuffer r1, zzhay r2) throws zzhcd {
            return (zzar) zzhbo.zzbv(zzd, r1, r2);
        }

        public static zzar zzv(byte[] r1, zzhay r2) throws zzhcd {
            return (zzar) zzhbo.zzbx(zzd, r1, r2);
        }

        public static zzhdm<zzar> zzw() {
            return zzd.zzbM();
        }

        static /* synthetic */ void zzx(zzar r0, int r1) {
            r0.zzG(r1);
        }

        static /* synthetic */ void zzy(zzar r0) {
            r0.zzD();
        }

        static /* synthetic */ void zzz(zzar r0, int r1) {
            r0.zzI(r1);
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzas
        public int zza() {
            return this.zzg;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzas
        public int zzb() {
            return this.zzi;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzas
        public int zzc() {
            return this.zzh;
        }

        @Override // com.google.android.gms.internal.ads.zzhbo
        protected final Object zzde(zzhbn r2, Object r3, Object r4) {
            zzhbn r5 = zzhbn.zza;
            AnonymousClass1 r6 = null;
            switch(r2.ordinal()) {
                case 0: goto L29;
                case 1: goto L27;
                case 2: goto L26;
                case 3: goto L24;
                case 4: goto L22;
                case 5: goto L20;
                case 6: goto L6;
                default: goto L5;
            };
        L6:
            zzhdm<zzar> r7 = zze;
            if (r7 == null) goto L9;
        L18:
            return r7;
        L9:
            monitor-enter(zzar.class);
            r7 = zze;     // Catch: Throwable -> L15
            if (r7 != null) goto L13;
            r7 = new zzhbj(zzd);     // Catch: Throwable -> L15
            zze = r7;     // Catch: Throwable -> L15
        L13:
            monitor-exit(zzar.class);     // Catch: Throwable -> L15
        L15:
            th = move-exception;
            throw th;
        L27:
            return null;
        L5:
            throw new UnsupportedOperationException();
        L20:
            return zzd;
        L22:
            return new zza(r6);
        L24:
            return new zzar();
        L26:
            return zzhbo.zzbR(zzd, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002", new Object[]{"zzf", "zzg", "zzh", "zzi"});
        L29:
            return (byte) 1;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzas
        public boolean zzj() {
            if ((this.zzf & 1) == 0) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzas
        public boolean zzk() {
            if ((this.zzf & 4) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzas
        public boolean zzl() {
            if ((this.zzf & 2) == 0) goto L6;
            return true;
        L6:
            return false;
        }
    }

    public interface zzas extends zzhdf {
        int zza();

        int zzb();

        int zzc();

        boolean zzj();

        boolean zzk();

        boolean zzl();
    }

    public final class zzat extends zzhbo<zzat, zza> implements zzbi {
        private static final zzat zzu = null;
        private static volatile zzhdm<zzat> zzv;
        private zzbj zzA;
        private zzau zzB;
        private zzbc zzC;
        private zzay zzD;
        private int zzE;
        private int zzF;
        private zzap zzG;
        private int zzH;
        private int zzI;
        private int zzJ;
        private int zzK;
        private int zzL;
        private long zzM;
        private int zzw;
        private zzba zzx;
        private zzbe zzy;
        private zzbg zzz;

        public final class zza extends zzhbi<zzat, zza> implements zzbi {
            private zza() {
                super(zzat.zzl());
            }

            /* synthetic */ zza(AnonymousClass1 r1) {
                this();
            }

            public zza zzA(zzay r2) {
                zzbu();
                zzat.zzT((zzat) this.zza, r2);
                return this;
            }

            public zza zzB(zzba r2) {
                zzbu();
                zzat.zzB((zzat) this.zza, r2);
                return this;
            }

            public zza zzC(zzbc r2) {
                zzbu();
                zzat.zzQ((zzat) this.zza, r2);
                return this;
            }

            public zza zzD(zzbe r2) {
                zzbu();
                zzat.zzE((zzat) this.zza, r2);
                return this;
            }

            public zza zzE(zzbg r2) {
                zzbu();
                zzat.zzH((zzat) this.zza, r2);
                return this;
            }

            public zza zzF(zzap r2) {
                zzbu();
                zzat.zzaa((zzat) this.zza, r2);
                return this;
            }

            public zza zzG(zzbj r2) {
                zzbu();
                zzat.zzK((zzat) this.zza, r2);
                return this;
            }

            public zza zzH(zzau.zza r2) {
                zzbu();
                zzat.zzM((zzat) this.zza, r2.zzbn());
                return this;
            }

            public zza zzI(zzau r2) {
                zzbu();
                zzat.zzM((zzat) this.zza, r2);
                return this;
            }

            public zza zzJ(zzay.zza r2) {
                zzbu();
                zzat.zzS((zzat) this.zza, r2.zzbn());
                return this;
            }

            public zza zzK(zzay r2) {
                zzbu();
                zzat.zzS((zzat) this.zza, r2);
                return this;
            }

            public zza zzL(zzba.zza r2) {
                zzbu();
                zzat.zzA((zzat) this.zza, r2.zzbn());
                return this;
            }

            public zza zzM(zzba r2) {
                zzbu();
                zzat.zzA((zzat) this.zza, r2);
                return this;
            }

            public zza zzN(zzbc.zza r2) {
                zzbu();
                zzat.zzP((zzat) this.zza, r2.zzbn());
                return this;
            }

            public zza zzO(zzbc r2) {
                zzbu();
                zzat.zzP((zzat) this.zza, r2);
                return this;
            }

            public zza zzP(zzbe.zza r2) {
                zzbu();
                zzat.zzD((zzat) this.zza, r2.zzbn());
                return this;
            }

            public zza zzQ(zzbe r2) {
                zzbu();
                zzat.zzD((zzat) this.zza, r2);
                return this;
            }

            public zza zzR(zzbg.zza r2) {
                zzbu();
                zzat.zzG((zzat) this.zza, r2.zzbn());
                return this;
            }

            public zza zzS(zzbg r2) {
                zzbu();
                zzat.zzG((zzat) this.zza, r2);
                return this;
            }

            public zza zzT(int r2) {
                zzbu();
                zzat.zzaF((zzat) this.zza, r2);
                return this;
            }

            public zza zzU(int r2) {
                zzbu();
                zzat.zzaH((zzat) this.zza, r2);
                return this;
            }

            public zza zzV(int r2) {
                zzbu();
                zzat.zzac((zzat) this.zza, r2);
                return this;
            }

            public zza zzW(int r2) {
                zzbu();
                zzat.zzV((zzat) this.zza, r2);
                return this;
            }

            public zza zzX(int r2) {
                zzbu();
                zzat.zzX((zzat) this.zza, r2);
                return this;
            }

            public zza zzY(int r2) {
                zzbu();
                zzat.zzae((zzat) this.zza, r2);
                return this;
            }

            public zza zzZ(int r2) {
                zzbu();
                zzat.zzaD((zzat) this.zza, r2);
                return this;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
            public int zza() {
                return ((zzat) this.zza).zza();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
            public boolean zzaA() {
                return ((zzat) this.zza).zzaA();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
            public boolean zzaB() {
                return ((zzat) this.zza).zzaB();
            }

            public zza zzaa(zzap.zza r2) {
                zzbu();
                zzat.zzZ((zzat) this.zza, r2.zzbn());
                return this;
            }

            public zza zzab(zzap r2) {
                zzbu();
                zzat.zzZ((zzat) this.zza, r2);
                return this;
            }

            public zza zzac(long r2) {
                zzbu();
                zzat.zzaJ((zzat) this.zza, r2);
                return this;
            }

            public zza zzad(zzbj.zza r2) {
                zzbu();
                zzat.zzJ((zzat) this.zza, r2.zzbn());
                return this;
            }

            public zza zzae(zzbj r2) {
                zzbu();
                zzat.zzJ((zzat) this.zza, r2);
                return this;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
            public zzau zzaf() {
                return ((zzat) this.zza).zzaf();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
            public zzay zzag() {
                return ((zzat) this.zza).zzag();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
            public zzba zzah() {
                return ((zzat) this.zza).zzah();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
            public zzbc zzai() {
                return ((zzat) this.zza).zzai();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
            public zzbe zzaj() {
                return ((zzat) this.zza).zzaj();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
            public zzbg zzak() {
                return ((zzat) this.zza).zzak();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
            public zzbj zzal() {
                return ((zzat) this.zza).zzal();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
            public boolean zzam() {
                return ((zzat) this.zza).zzam();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
            public boolean zzan() {
                return ((zzat) this.zza).zzan();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
            public boolean zzao() {
                return ((zzat) this.zza).zzao();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
            public boolean zzap() {
                return ((zzat) this.zza).zzap();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
            public boolean zzaq() {
                return ((zzat) this.zza).zzaq();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
            public boolean zzar() {
                return ((zzat) this.zza).zzar();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
            public boolean zzas() {
                return ((zzat) this.zza).zzas();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
            public boolean zzat() {
                return ((zzat) this.zza).zzat();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
            public boolean zzau() {
                return ((zzat) this.zza).zzau();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
            public boolean zzav() {
                return ((zzat) this.zza).zzav();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
            public boolean zzaw() {
                return ((zzat) this.zza).zzaw();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
            public boolean zzax() {
                return ((zzat) this.zza).zzax();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
            public boolean zzay() {
                return ((zzat) this.zza).zzay();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
            public boolean zzaz() {
                return ((zzat) this.zza).zzaz();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
            public int zzb() {
                return ((zzat) this.zza).zzb();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
            public int zzc() {
                return ((zzat) this.zza).zzc();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
            public int zzd() {
                return ((zzat) this.zza).zzd();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
            public int zze() {
                return ((zzat) this.zza).zze();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
            public int zzf() {
                return ((zzat) this.zza).zzf();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
            public int zzg() {
                return ((zzat) this.zza).zzg();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
            public long zzh() {
                return ((zzat) this.zza).zzh();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
            public zzap zzi() {
                return ((zzat) this.zza).zzi();
            }

            public zza zzj() {
                zzbu();
                zzat.zzO((zzat) this.zza);
                return this;
            }

            public zza zzk() {
                zzbu();
                zzat.zzU((zzat) this.zza);
                return this;
            }

            public zza zzl() {
                zzbu();
                zzat.zzC((zzat) this.zza);
                return this;
            }

            public zza zzm() {
                zzbu();
                zzat.zzR((zzat) this.zza);
                return this;
            }

            public zza zzn() {
                zzbu();
                zzat.zzF((zzat) this.zza);
                return this;
            }

            public zza zzo() {
                zzbu();
                zzat.zzI((zzat) this.zza);
                return this;
            }

            public zza zzp() {
                zzbu();
                zzat.zzaG((zzat) this.zza);
                return this;
            }

            public zza zzq() {
                zzbu();
                zzat.zzaI((zzat) this.zza);
                return this;
            }

            public zza zzr() {
                zzbu();
                zzat.zzad((zzat) this.zza);
                return this;
            }

            public zza zzs() {
                zzbu();
                zzat.zzW((zzat) this.zza);
                return this;
            }

            public zza zzt() {
                zzbu();
                zzat.zzY((zzat) this.zza);
                return this;
            }

            public zza zzu() {
                zzbu();
                zzat.zzaC((zzat) this.zza);
                return this;
            }

            public zza zzv() {
                zzbu();
                zzat.zzaE((zzat) this.zza);
                return this;
            }

            public zza zzw() {
                zzbu();
                zzat.zzab((zzat) this.zza);
                return this;
            }

            public zza zzx() {
                zzbu();
                zzat.zzaK((zzat) this.zza);
                return this;
            }

            public zza zzy() {
                zzbu();
                zzat.zzL((zzat) this.zza);
                return this;
            }

            public zza zzz(zzau r2) {
                zzbu();
                zzat.zzN((zzat) this.zza, r2);
                return this;
            }
        }

        static {
            zzat r0 = new zzat();
            zzu = r0;
            zzhbo.zzca(zzat.class, r0);
        }

        private zzat() {
        }

        static /* synthetic */ void zzA(zzat r0, zzba r1) {
            r0.zzcG(r1);
        }

        static /* synthetic */ void zzB(zzat r0, zzba r1) {
            r0.zzcy(r1);
        }

        static /* synthetic */ void zzC(zzat r0) {
            r0.zzci();
        }

        static /* synthetic */ void zzD(zzat r0, zzbe r1) {
            r0.zzcI(r1);
        }

        static /* synthetic */ void zzE(zzat r0, zzbe r1) {
            r0.zzcA(r1);
        }

        static /* synthetic */ void zzF(zzat r0) {
            r0.zzck();
        }

        static /* synthetic */ void zzG(zzat r0, zzbg r1) {
            r0.zzcJ(r1);
        }

        static /* synthetic */ void zzH(zzat r0, zzbg r1) {
            r0.zzcB(r1);
        }

        static /* synthetic */ void zzI(zzat r0) {
            r0.zzcl();
        }

        static /* synthetic */ void zzJ(zzat r0, zzbj r1) {
            r0.zzcT(r1);
        }

        static /* synthetic */ void zzK(zzat r0, zzbj r1) {
            r0.zzcD(r1);
        }

        static /* synthetic */ void zzL(zzat r0) {
            r0.zzcv();
        }

        static /* synthetic */ void zzM(zzat r0, zzau r1) {
            r0.zzcE(r1);
        }

        static /* synthetic */ void zzN(zzat r0, zzau r1) {
            r0.zzcw(r1);
        }

        static /* synthetic */ void zzO(zzat r0) {
            r0.zzcg();
        }

        static /* synthetic */ void zzP(zzat r0, zzbc r1) {
            r0.zzcH(r1);
        }

        static /* synthetic */ void zzQ(zzat r0, zzbc r1) {
            r0.zzcz(r1);
        }

        static /* synthetic */ void zzR(zzat r0) {
            r0.zzcj();
        }

        static /* synthetic */ void zzS(zzat r0, zzay r1) {
            r0.zzcF(r1);
        }

        static /* synthetic */ void zzT(zzat r0, zzay r1) {
            r0.zzcx(r1);
        }

        static /* synthetic */ void zzU(zzat r0) {
            r0.zzch();
        }

        static /* synthetic */ void zzV(zzat r0, int r1) {
            r0.zzcN(r1);
        }

        static /* synthetic */ void zzW(zzat r0) {
            r0.zzcp();
        }

        static /* synthetic */ void zzX(zzat r0, int r1) {
            r0.zzcO(r1);
        }

        static /* synthetic */ void zzY(zzat r0) {
            r0.zzcq();
        }

        static /* synthetic */ void zzZ(zzat r0, zzap r1) {
            r0.zzcR(r1);
        }

        static /* synthetic */ void zzaC(zzat r0) {
            r0.zzcr();
        }

        static /* synthetic */ void zzaD(zzat r0, int r1) {
            r0.zzcQ(r1);
        }

        static /* synthetic */ void zzaE(zzat r0) {
            r0.zzcs();
        }

        static /* synthetic */ void zzaF(zzat r0, int r1) {
            r0.zzcK(r1);
        }

        static /* synthetic */ void zzaG(zzat r0) {
            r0.zzcm();
        }

        static /* synthetic */ void zzaH(zzat r0, int r1) {
            r0.zzcL(r1);
        }

        static /* synthetic */ void zzaI(zzat r0) {
            r0.zzcn();
        }

        static /* synthetic */ void zzaJ(zzat r0, long r1) {
            r0.zzcS(r1);
        }

        static /* synthetic */ void zzaK(zzat r0) {
            r0.zzcu();
        }

        static /* synthetic */ void zzaa(zzat r0, zzap r1) {
            r0.zzcC(r1);
        }

        static /* synthetic */ void zzab(zzat r0) {
            r0.zzct();
        }

        static /* synthetic */ void zzac(zzat r0, int r1) {
            r0.zzcM(r1);
        }

        static /* synthetic */ void zzad(zzat r0) {
            r0.zzco();
        }

        static /* synthetic */ void zzae(zzat r0, int r1) {
            r0.zzcP(r1);
        }

        private void zzcA(zzbe r3) {
            r3.getClass();
            zzbe r0 = this.zzy;
            if (r0 != null) goto L5;
        L7:
            this.zzy = r3;
            this.zzw |= 2;
            return;
        L5:
            if (r0 == zzbe.zzj()) goto L7;
            zzbe.zza r1 = zzbe.zzh(r0);
            r1.zzbj(r3);
            r3 = r1.zzbo();
            goto L7
        }

        private void zzcB(zzbg r3) {
            r3.getClass();
            zzbg r0 = this.zzz;
            if (r0 != null) goto L5;
        L7:
            this.zzz = r3;
            this.zzw |= 4;
            return;
        L5:
            if (r0 == zzbg.zzg()) goto L7;
            zzbg.zza r1 = zzbg.zze(r0);
            r1.zzbj(r3);
            r3 = r1.zzbo();
            goto L7
        }

        private void zzcC(zzap r3) {
            r3.getClass();
            zzap r0 = this.zzG;
            if (r0 != null) goto L5;
        L7:
            this.zzG = r3;
            this.zzw |= 512;
            return;
        L5:
            if (r0 == zzap.zzf()) goto L7;
            zzap.zza r1 = zzap.zzd(r0);
            r1.zzbj(r3);
            r3 = r1.zzbo();
            goto L7
        }

        private void zzcD(zzbj r3) {
            r3.getClass();
            zzbj r0 = this.zzA;
            if (r0 != null) goto L5;
        L7:
            this.zzA = r3;
            this.zzw |= 8;
            return;
        L5:
            if (r0 == zzbj.zzf()) goto L7;
            zzbj.zza r1 = zzbj.zzd(r0);
            r1.zzbj(r3);
            r3 = r1.zzbo();
            goto L7
        }

        private void zzcE(zzau r1) {
            r1.getClass();
            this.zzB = r1;
            this.zzw |= 16;
        }

        private void zzcF(zzay r1) {
            r1.getClass();
            this.zzD = r1;
            this.zzw |= 64;
        }

        private void zzcG(zzba r1) {
            r1.getClass();
            this.zzx = r1;
            this.zzw |= 1;
        }

        private void zzcH(zzbc r1) {
            r1.getClass();
            this.zzC = r1;
            this.zzw |= 32;
        }

        private void zzcI(zzbe r1) {
            r1.getClass();
            this.zzy = r1;
            this.zzw |= 2;
        }

        private void zzcJ(zzbg r1) {
            r1.getClass();
            this.zzz = r1;
            this.zzw |= 4;
        }

        private void zzcK(int r2) {
            this.zzw |= Segment.SIZE;
            this.zzK = r2;
        }

        private void zzcL(int r2) {
            this.zzw |= 16384;
            this.zzL = r2;
        }

        private void zzcM(int r2) {
            this.zzw |= Segment.SHARE_MINIMUM;
            this.zzH = r2;
        }

        private void zzcN(int r2) {
            this.zzw |= TJ.FLAG_FORCESSE3;
            this.zzE = r2;
        }

        private void zzcO(int r2) {
            this.zzw |= 256;
            this.zzF = r2;
        }

        private void zzcP(int r2) {
            this.zzw |= 2048;
            this.zzI = r2;
        }

        private void zzcQ(int r2) {
            this.zzw |= 4096;
            this.zzJ = r2;
        }

        private void zzcR(zzap r1) {
            r1.getClass();
            this.zzG = r1;
            this.zzw |= 512;
        }

        private void zzcS(long r3) {
            this.zzw |= 32768;
            this.zzM = r3;
        }

        private void zzcT(zzbj r1) {
            r1.getClass();
            this.zzA = r1;
            this.zzw |= 8;
        }

        private void zzcg() {
            this.zzB = null;
            this.zzw &= -17;
        }

        private void zzch() {
            this.zzD = null;
            this.zzw &= -65;
        }

        private void zzci() {
            this.zzx = null;
            this.zzw &= -2;
        }

        private void zzcj() {
            this.zzC = null;
            this.zzw &= -33;
        }

        private void zzck() {
            this.zzy = null;
            this.zzw &= -3;
        }

        private void zzcl() {
            this.zzz = null;
            this.zzw &= -5;
        }

        private void zzcm() {
            this.zzw &= -8193;
            this.zzK = 0;
        }

        private void zzcn() {
            this.zzw &= -16385;
            this.zzL = 0;
        }

        private void zzco() {
            this.zzw &= -1025;
            this.zzH = 0;
        }

        private void zzcp() {
            this.zzw &= -129;
            this.zzE = 0;
        }

        private void zzcq() {
            this.zzw &= -257;
            this.zzF = 0;
        }

        private void zzcr() {
            this.zzw &= -2049;
            this.zzI = 0;
        }

        private void zzcs() {
            this.zzw &= -4097;
            this.zzJ = 0;
        }

        private void zzct() {
            this.zzG = null;
            this.zzw &= -513;
        }

        private void zzcu() {
            this.zzw &= -32769;
            this.zzM = 0;
        }

        private void zzcv() {
            this.zzA = null;
            this.zzw &= -9;
        }

        private void zzcw(zzau r3) {
            r3.getClass();
            zzau r0 = this.zzB;
            if (r0 != null) goto L5;
        L7:
            this.zzB = r3;
            this.zzw |= 16;
            return;
        L5:
            if (r0 == zzau.zzf()) goto L7;
            zzau.zza r1 = zzau.zzd(r0);
            r1.zzbj(r3);
            r3 = r1.zzbo();
            goto L7
        }

        private void zzcx(zzay r3) {
            r3.getClass();
            zzay r0 = this.zzD;
            if (r0 != null) goto L5;
        L7:
            this.zzD = r3;
            this.zzw |= 64;
            return;
        L5:
            if (r0 == zzay.zzh()) goto L7;
            zzay.zza r1 = zzay.zzf(r0);
            r1.zzbj(r3);
            r3 = r1.zzbo();
            goto L7
        }

        private void zzcy(zzba r3) {
            r3.getClass();
            zzba r0 = this.zzx;
            if (r0 != null) goto L5;
        L7:
            this.zzx = r3;
            this.zzw |= 1;
            return;
        L5:
            if (r0 == zzba.zzi()) goto L7;
            zzba.zza r1 = zzba.zzg(r0);
            r1.zzbj(r3);
            r3 = r1.zzbo();
            goto L7
        }

        private void zzcz(zzbc r3) {
            r3.getClass();
            zzbc r0 = this.zzC;
            if (r0 != null) goto L5;
        L7:
            this.zzC = r3;
            this.zzw |= 32;
            return;
        L5:
            if (r0 == zzbc.zzg()) goto L7;
            zzbc.zza r1 = zzbc.zze(r0);
            r1.zzbj(r3);
            r3 = r1.zzbo();
            goto L7
        }

        public static zza zzj() {
            return zzu.zzaZ();
        }

        public static zza zzk(zzat r1) {
            return zzu.zzba(r1);
        }

        static /* synthetic */ zzat zzl() {
            return zzu;
        }

        public static zzat zzm() {
            return zzu;
        }

        public static zzat zzn(InputStream r1) throws IOException {
            return (zzat) zzhbo.zzbk(zzu, r1);
        }

        public static zzat zzo(InputStream r1, zzhay r2) throws IOException {
            return (zzat) zzhbo.zzbl(zzu, r1, r2);
        }

        public static zzat zzp(zzhac r1) throws zzhcd {
            return (zzat) zzhbo.zzbm(zzu, r1);
        }

        public static zzat zzq(zzham r1) throws IOException {
            return (zzat) zzhbo.zzbn(zzu, r1);
        }

        public static zzat zzr(InputStream r1) throws IOException {
            return (zzat) zzhbo.zzbo(zzu, r1);
        }

        public static zzat zzs(ByteBuffer r1) throws zzhcd {
            return (zzat) zzhbo.zzbp(zzu, r1);
        }

        public static zzat zzt(byte[] r1) throws zzhcd {
            return (zzat) zzhbo.zzbq(zzu, r1);
        }

        public static zzat zzu(zzhac r1, zzhay r2) throws zzhcd {
            return (zzat) zzhbo.zzbr(zzu, r1, r2);
        }

        public static zzat zzv(zzham r1, zzhay r2) throws IOException {
            return (zzat) zzhbo.zzbs(zzu, r1, r2);
        }

        public static zzat zzw(InputStream r1, zzhay r2) throws IOException {
            return (zzat) zzhbo.zzbu(zzu, r1, r2);
        }

        public static zzat zzx(ByteBuffer r1, zzhay r2) throws zzhcd {
            return (zzat) zzhbo.zzbv(zzu, r1, r2);
        }

        public static zzat zzy(byte[] r1, zzhay r2) throws zzhcd {
            return (zzat) zzhbo.zzbx(zzu, r1, r2);
        }

        public static zzhdm<zzat> zzz() {
            return zzu.zzbM();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
        public int zza() {
            return this.zzK;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
        public boolean zzaA() {
            if ((this.zzw & 32768) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
        public boolean zzaB() {
            if ((this.zzw & 8) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
        public zzau zzaf() {
            zzau r0 = this.zzB;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzau.zzf();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
        public zzay zzag() {
            zzay r0 = this.zzD;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzay.zzh();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
        public zzba zzah() {
            zzba r0 = this.zzx;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzba.zzi();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
        public zzbc zzai() {
            zzbc r0 = this.zzC;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzbc.zzg();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
        public zzbe zzaj() {
            zzbe r0 = this.zzy;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzbe.zzj();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
        public zzbg zzak() {
            zzbg r0 = this.zzz;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzbg.zzg();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
        public zzbj zzal() {
            zzbj r0 = this.zzA;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzbj.zzf();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
        public boolean zzam() {
            if ((this.zzw & 16) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
        public boolean zzan() {
            if ((this.zzw & 64) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
        public boolean zzao() {
            if ((this.zzw & 1) == 0) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
        public boolean zzap() {
            if ((this.zzw & 32) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
        public boolean zzaq() {
            if ((this.zzw & 2) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
        public boolean zzar() {
            if ((this.zzw & 4) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
        public boolean zzas() {
            if ((this.zzw & Segment.SIZE) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
        public boolean zzat() {
            if ((this.zzw & 16384) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
        public boolean zzau() {
            if ((this.zzw & Segment.SHARE_MINIMUM) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
        public boolean zzav() {
            if ((this.zzw & TJ.FLAG_FORCESSE3) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
        public boolean zzaw() {
            if ((this.zzw & 256) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
        public boolean zzax() {
            if ((this.zzw & 2048) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
        public boolean zzay() {
            if ((this.zzw & 4096) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
        public boolean zzaz() {
            if ((this.zzw & 512) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
        public int zzb() {
            return this.zzL;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
        public int zzc() {
            return this.zzH;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
        public int zzd() {
            return this.zzE;
        }

        @Override // com.google.android.gms.internal.ads.zzhbo
        protected final Object zzde(zzhbn r2, Object r3, Object r4) {
            zzhbn r5 = zzhbn.zza;
            AnonymousClass1 r6 = null;
            switch(r2.ordinal()) {
                case 0: goto L29;
                case 1: goto L27;
                case 2: goto L26;
                case 3: goto L24;
                case 4: goto L22;
                case 5: goto L20;
                case 6: goto L6;
                default: goto L5;
            };
        L6:
            zzhdm<zzat> r7 = zzv;
            if (r7 == null) goto L9;
        L18:
            return r7;
        L9:
            monitor-enter(zzat.class);
            r7 = zzv;     // Catch: Throwable -> L15
            if (r7 != null) goto L13;
            r7 = new zzhbj(zzu);     // Catch: Throwable -> L15
            zzv = r7;     // Catch: Throwable -> L15
        L13:
            monitor-exit(zzat.class);     // Catch: Throwable -> L15
        L15:
            th = move-exception;
            throw th;
        L27:
            return null;
        L5:
            throw new UnsupportedOperationException();
        L20:
            return zzu;
        L22:
            return new zza(r6);
        L24:
            return new zzat();
        L26:
            return zzhbo.zzbR(zzu, "\u0001\u0010\u0000\u0001\u0005\u0014\u0010\u0000\u0000\u0000\u0005ဉ\u0000\u0006ဉ\u0001\u0007ဉ\u0002\bဉ\u0003\tဉ\u0004\nဉ\u0005\u000bဉ\u0006\fင\u0007\rင\b\u000eဉ\t\u000fင\n\u0010င\u000b\u0011င\f\u0012င\r\u0013င\u000e\u0014ဃ\u000f", new Object[]{"zzw", "zzx", "zzy", "zzz", "zzA", "zzB", "zzC", "zzD", "zzE", "zzF", "zzG", "zzH", "zzI", "zzJ", "zzK", "zzL", "zzM"});
        L29:
            return (byte) 1;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
        public int zze() {
            return this.zzF;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
        public int zzf() {
            return this.zzI;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
        public int zzg() {
            return this.zzJ;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
        public long zzh() {
            return this.zzM;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbi
        public zzap zzi() {
            zzap r0 = this.zzG;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzap.zzf();
        }
    }

    public final class zzau extends zzhbo<zzau, zza> implements zzav {
        private static final zzau zzd = null;
        private static volatile zzhdm<zzau> zze;
        private int zzf;
        private int zzg;
        private zzaw zzh;
        private zzap zzi;

        public final class zza extends zzhbi<zzau, zza> implements zzav {
            private zza() {
                super(zzau.zze());
            }

            /* synthetic */ zza(AnonymousClass1 r1) {
                this();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzav
            public zzq zza() {
                return ((zzau) this.zza).zza();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzav
            public zzap zzb() {
                return ((zzau) this.zza).zzb();
            }

            public zza zzc() {
                zzbu();
                zzau.zzB((zzau) this.zza);
                return this;
            }

            public zza zzd() {
                zzbu();
                zzau.zzE((zzau) this.zza);
                return this;
            }

            public zza zze() {
                zzbu();
                zzau.zzy((zzau) this.zza);
                return this;
            }

            public zza zzf(zzaw r2) {
                zzbu();
                zzau.zzA((zzau) this.zza, r2);
                return this;
            }

            public zza zzg(zzap r2) {
                zzbu();
                zzau.zzD((zzau) this.zza, r2);
                return this;
            }

            public zza zzh(zzaw.zza r2) {
                zzbu();
                zzau.zzz((zzau) this.zza, r2.zzbn());
                return this;
            }

            public zza zzi(zzaw r2) {
                zzbu();
                zzau.zzz((zzau) this.zza, r2);
                return this;
            }

            public zza zzj(zzap.zza r2) {
                zzbu();
                zzau.zzC((zzau) this.zza, r2.zzbn());
                return this;
            }

            public zza zzk(zzap r2) {
                zzbu();
                zzau.zzC((zzau) this.zza, r2);
                return this;
            }

            public zza zzl(zzq r2) {
                zzbu();
                zzau.zzx((zzau) this.zza, r2);
                return this;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzav
            public zzaw zzm() {
                return ((zzau) this.zza).zzm();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzav
            public boolean zzn() {
                return ((zzau) this.zza).zzn();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzav
            public boolean zzo() {
                return ((zzau) this.zza).zzo();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzav
            public boolean zzp() {
                return ((zzau) this.zza).zzp();
            }
        }

        static {
            zzau r0 = new zzau();
            zzd = r0;
            zzhbo.zzca(zzau.class, r0);
        }

        private zzau() {
            this.zzg = 1000;
        }

        static /* synthetic */ void zzA(zzau r0, zzaw r1) {
            r0.zzI(r1);
        }

        static /* synthetic */ void zzB(zzau r0) {
            r0.zzF();
        }

        static /* synthetic */ void zzC(zzau r0, zzap r1) {
            r0.zzL(r1);
        }

        static /* synthetic */ void zzD(zzau r0, zzap r1) {
            r0.zzJ(r1);
        }

        static /* synthetic */ void zzE(zzau r0) {
            r0.zzG();
        }

        private void zzF() {
            this.zzh = null;
            this.zzf &= -3;
        }

        private void zzG() {
            this.zzi = null;
            this.zzf &= -5;
        }

        private void zzH() {
            this.zzf &= -2;
            this.zzg = 1000;
        }

        private void zzI(zzaw r3) {
            r3.getClass();
            zzaw r0 = this.zzh;
            if (r0 != null) goto L5;
        L7:
            this.zzh = r3;
            this.zzf |= 2;
            return;
        L5:
            if (r0 == zzaw.zzg()) goto L7;
            zzaw.zza r1 = zzaw.zze(r0);
            r1.zzbj(r3);
            r3 = r1.zzbo();
            goto L7
        }

        private void zzJ(zzap r3) {
            r3.getClass();
            zzap r0 = this.zzi;
            if (r0 != null) goto L5;
        L7:
            this.zzi = r3;
            this.zzf |= 4;
            return;
        L5:
            if (r0 == zzap.zzf()) goto L7;
            zzap.zza r1 = zzap.zzd(r0);
            r1.zzbj(r3);
            r3 = r1.zzbo();
            goto L7
        }

        private void zzK(zzaw r1) {
            r1.getClass();
            this.zzh = r1;
            this.zzf |= 2;
        }

        private void zzL(zzap r1) {
            r1.getClass();
            this.zzi = r1;
            this.zzf |= 4;
        }

        private void zzM(zzq r1) {
            this.zzg = r1.zza();
            this.zzf |= 1;
        }

        public static zza zzc() {
            return zzd.zzaZ();
        }

        public static zza zzd(zzau r1) {
            return zzd.zzba(r1);
        }

        static /* synthetic */ zzau zze() {
            return zzd;
        }

        public static zzau zzf() {
            return zzd;
        }

        public static zzau zzg(InputStream r1) throws IOException {
            return (zzau) zzhbo.zzbk(zzd, r1);
        }

        public static zzau zzh(InputStream r1, zzhay r2) throws IOException {
            return (zzau) zzhbo.zzbl(zzd, r1, r2);
        }

        public static zzau zzi(zzhac r1) throws zzhcd {
            return (zzau) zzhbo.zzbm(zzd, r1);
        }

        public static zzau zzj(zzham r1) throws IOException {
            return (zzau) zzhbo.zzbn(zzd, r1);
        }

        public static zzau zzk(InputStream r1) throws IOException {
            return (zzau) zzhbo.zzbo(zzd, r1);
        }

        public static zzau zzl(ByteBuffer r1) throws zzhcd {
            return (zzau) zzhbo.zzbp(zzd, r1);
        }

        public static zzau zzq(byte[] r1) throws zzhcd {
            return (zzau) zzhbo.zzbq(zzd, r1);
        }

        public static zzau zzr(zzhac r1, zzhay r2) throws zzhcd {
            return (zzau) zzhbo.zzbr(zzd, r1, r2);
        }

        public static zzau zzs(zzham r1, zzhay r2) throws IOException {
            return (zzau) zzhbo.zzbs(zzd, r1, r2);
        }

        public static zzau zzt(InputStream r1, zzhay r2) throws IOException {
            return (zzau) zzhbo.zzbu(zzd, r1, r2);
        }

        public static zzau zzu(ByteBuffer r1, zzhay r2) throws zzhcd {
            return (zzau) zzhbo.zzbv(zzd, r1, r2);
        }

        public static zzau zzv(byte[] r1, zzhay r2) throws zzhcd {
            return (zzau) zzhbo.zzbx(zzd, r1, r2);
        }

        public static zzhdm<zzau> zzw() {
            return zzd.zzbM();
        }

        static /* synthetic */ void zzx(zzau r0, zzq r1) {
            r0.zzM(r1);
        }

        static /* synthetic */ void zzy(zzau r0) {
            r0.zzH();
        }

        static /* synthetic */ void zzz(zzau r0, zzaw r1) {
            r0.zzK(r1);
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzav
        public zzq zza() {
            zzq r0 = zzq.zzb(this.zzg);
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzq.zzc;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzav
        public zzap zzb() {
            zzap r0 = this.zzi;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzap.zzf();
        }

        @Override // com.google.android.gms.internal.ads.zzhbo
        protected final Object zzde(zzhbn r2, Object r3, Object r4) {
            zzhbn r5 = zzhbn.zza;
            AnonymousClass1 r6 = null;
            switch(r2.ordinal()) {
                case 0: goto L29;
                case 1: goto L27;
                case 2: goto L26;
                case 3: goto L24;
                case 4: goto L22;
                case 5: goto L20;
                case 6: goto L6;
                default: goto L5;
            };
        L6:
            zzhdm<zzau> r7 = zze;
            if (r7 == null) goto L9;
        L18:
            return r7;
        L9:
            monitor-enter(zzau.class);
            r7 = zze;     // Catch: Throwable -> L15
            if (r7 != null) goto L13;
            r7 = new zzhbj(zzd);     // Catch: Throwable -> L15
            zze = r7;     // Catch: Throwable -> L15
        L13:
            monitor-exit(zzau.class);     // Catch: Throwable -> L15
        L15:
            th = move-exception;
            throw th;
        L27:
            return null;
        L5:
            throw new UnsupportedOperationException();
        L20:
            return zzd;
        L22:
            return new zza(r6);
        L24:
            return new zzau();
        L26:
            return zzhbo.zzbR(zzd, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zzf", "zzg", zzq.zze(), "zzh", "zzi"});
        L29:
            return (byte) 1;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzav
        public zzaw zzm() {
            zzaw r0 = this.zzh;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzaw.zzg();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzav
        public boolean zzn() {
            if ((this.zzf & 2) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzav
        public boolean zzo() {
            if ((this.zzf & 4) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzav
        public boolean zzp() {
            if ((this.zzf & 1) == 0) goto L5;
            return true;
        L5:
            return false;
        }
    }

    public interface zzav extends zzhdf {
        zzq zza();

        zzap zzb();

        zzaw zzm();

        boolean zzn();

        boolean zzo();

        boolean zzp();
    }

    public final class zzaw extends zzhbo<zzaw, zza> implements zzax {
        private static final zzaw zzb = null;
        private static volatile zzhdm<zzaw> zzc;
        private int zzd;
        private int zze;

        public final class zza extends zzhbi<zzaw, zza> implements zzax {
            private zza() {
                super(zzaw.zzf());
            }

            /* synthetic */ zza(AnonymousClass1 r1) {
                this();
            }

            public zza zza() {
                zzbu();
                zzaw.zzv((zzaw) this.zza);
                return this;
            }

            public zza zzb(zzb r2) {
                zzbu();
                zzaw.zzu((zzaw) this.zza, r2);
                return this;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzax
            public zzb zzc() {
                return ((zzaw) this.zza).zzc();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzax
            public boolean zzd() {
                return ((zzaw) this.zza).zzd();
            }
        }

        public final enum zzb extends Enum<zzb> implements zzhbs {
            public static final zzb zza = null;
            public static final zzb zzb = null;
            public static final zzb zzc = null;
            public static final zzb zzd = null;
            private static final zzhbt<zzb> zzi = null;
            private static final /* synthetic */ zzb[] zzj = null;
            private final int zzk;

            final class zza implements zzhbu {
                static final zzhbu zza = null;

                static {
                    zza = new zza();
                }

                private zza() {
                }

                @Override // com.google.android.gms.internal.ads.zzhbu
                public boolean zza(int r1) {
                    if (zzb.zzb(r1) == null) goto L6;
                    return true;
                L6:
                    return false;
                }
            }

            static {
                zza = new zzb("VIDEO_ERROR_CODE_UNSPECIFIED", 0, 0);
                zzb = new zzb("OPENGL_RENDERING_FAILED", 1, 1);
                zzc = new zzb("CACHE_LOAD_FAILED", 2, 2);
                zzd = new zzb("ANDROID_TARGET_API_TOO_LOW", 3, 3);
                zzj = zzf();
                zzi = new AnonymousClass1();
            }

            private zzb(String r1, int r2, int r3) {
                super(r1, r2);
                this.zzk = r3;
            }

            public static zzb[] values() {
                return (zzb[]) zzj.clone();
            }

            public static zzb zzb(int r1) {
                if (r1 == 0) goto L18;
                if (r1 == 1) goto L16;
                if (r1 == 2) goto L14;
                if (r1 == 3) goto L12;
                return null;
            L12:
                return zzd;
            L14:
                return zzc;
            L16:
                return zzb;
            L18:
                return zza;
            }

            public static zzb zzc(String r1) {
                return (zzb) Enum.valueOf(zzb.class, r1);
            }

            public static zzhbt<zzb> zzd() {
                return zzi;
            }

            public static zzhbu zze() {
                return zza.zza;
            }

            private static /* synthetic */ zzb[] zzf() {
                return new zzb[]{zza, zzb, zzc, zzd};
            }

            @Override // java.lang.Enum
            public final String toString() {
                return Integer.toString(zza());
            }

            @Override // com.google.android.gms.internal.ads.zzhbs
            public final int zza() {
                return this.zzk;
            }
        }

        static {
            zzaw r0 = new zzaw();
            zzb = r0;
            zzhbo.zzca(zzaw.class, r0);
        }

        private zzaw() {
        }

        public static zza zza() {
            return zzb.zzaZ();
        }

        public static zza zze(zzaw r1) {
            return zzb.zzba(r1);
        }

        static /* synthetic */ zzaw zzf() {
            return zzb;
        }

        public static zzaw zzg() {
            return zzb;
        }

        public static zzaw zzh(InputStream r1) throws IOException {
            return (zzaw) zzhbo.zzbk(zzb, r1);
        }

        public static zzaw zzi(InputStream r1, zzhay r2) throws IOException {
            return (zzaw) zzhbo.zzbl(zzb, r1, r2);
        }

        public static zzaw zzj(zzhac r1) throws zzhcd {
            return (zzaw) zzhbo.zzbm(zzb, r1);
        }

        public static zzaw zzk(zzham r1) throws IOException {
            return (zzaw) zzhbo.zzbn(zzb, r1);
        }

        public static zzaw zzl(InputStream r1) throws IOException {
            return (zzaw) zzhbo.zzbo(zzb, r1);
        }

        public static zzaw zzm(ByteBuffer r1) throws zzhcd {
            return (zzaw) zzhbo.zzbp(zzb, r1);
        }

        public static zzaw zzn(byte[] r1) throws zzhcd {
            return (zzaw) zzhbo.zzbq(zzb, r1);
        }

        public static zzaw zzo(zzhac r1, zzhay r2) throws zzhcd {
            return (zzaw) zzhbo.zzbr(zzb, r1, r2);
        }

        public static zzaw zzp(zzham r1, zzhay r2) throws IOException {
            return (zzaw) zzhbo.zzbs(zzb, r1, r2);
        }

        public static zzaw zzq(InputStream r1, zzhay r2) throws IOException {
            return (zzaw) zzhbo.zzbu(zzb, r1, r2);
        }

        public static zzaw zzr(ByteBuffer r1, zzhay r2) throws zzhcd {
            return (zzaw) zzhbo.zzbv(zzb, r1, r2);
        }

        public static zzaw zzs(byte[] r1, zzhay r2) throws zzhcd {
            return (zzaw) zzhbo.zzbx(zzb, r1, r2);
        }

        public static zzhdm<zzaw> zzt() {
            return zzb.zzbM();
        }

        static /* synthetic */ void zzu(zzaw r0, zzb r1) {
            r0.zzx(r1);
        }

        static /* synthetic */ void zzv(zzaw r0) {
            r0.zzw();
        }

        private void zzw() {
            this.zzd &= -2;
            this.zze = 0;
        }

        private void zzx(zzb r1) {
            this.zze = r1.zza();
            this.zzd |= 1;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzax
        public zzb zzc() {
            zzb r0 = zzb.zzb(this.zze);
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzb.zza;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzax
        public boolean zzd() {
            if ((this.zzd & 1) == 0) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzhbo
        protected final Object zzde(zzhbn r2, Object r3, Object r4) {
            zzhbn r5 = zzhbn.zza;
            AnonymousClass1 r6 = null;
            switch(r2.ordinal()) {
                case 0: goto L29;
                case 1: goto L27;
                case 2: goto L26;
                case 3: goto L24;
                case 4: goto L22;
                case 5: goto L20;
                case 6: goto L6;
                default: goto L5;
            };
        L6:
            zzhdm<zzaw> r7 = zzc;
            if (r7 == null) goto L9;
        L18:
            return r7;
        L9:
            monitor-enter(zzaw.class);
            r7 = zzc;     // Catch: Throwable -> L15
            if (r7 != null) goto L13;
            r7 = new zzhbj(zzb);     // Catch: Throwable -> L15
            zzc = r7;     // Catch: Throwable -> L15
        L13:
            monitor-exit(zzaw.class);     // Catch: Throwable -> L15
        L15:
            th = move-exception;
            throw th;
        L27:
            return null;
        L5:
            throw new UnsupportedOperationException();
        L20:
            return zzb;
        L22:
            return new zza(r6);
        L24:
            return new zzaw();
        L26:
            return zzhbo.zzbR(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", zzb.zze()});
        L29:
            return (byte) 1;
        }
    }

    public interface zzax extends zzhdf {
        zzaw.zzb zzc();

        boolean zzd();
    }

    public final class zzay extends zzhbo<zzay, zza> implements zzaz {
        private static final zzay zze = null;
        private static volatile zzhdm<zzay> zzf;
        private int zzg;
        private zzar zzh;
        private int zzi;
        private zzaw zzj;
        private zzap zzk;

        public final class zza extends zzhbi<zzay, zza> implements zzaz {
            private zza() {
                super(zzay.zzg());
            }

            /* synthetic */ zza(AnonymousClass1 r1) {
                this();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzaz
            public zzq zza() {
                return ((zzay) this.zza).zza();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzaz
            public zzap zzb() {
                return ((zzay) this.zza).zzb();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzaz
            public zzar zzc() {
                return ((zzay) this.zza).zzc();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzaz
            public zzaw zzd() {
                return ((zzay) this.zza).zzd();
            }

            public zza zze() {
                zzbu();
                zzay.zzG((zzay) this.zza);
                return this;
            }

            public zza zzf() {
                zzbu();
                zzay.zzJ((zzay) this.zza);
                return this;
            }

            public zza zzg() {
                zzbu();
                zzay.zzD((zzay) this.zza);
                return this;
            }

            public zza zzh() {
                zzbu();
                zzay.zzB((zzay) this.zza);
                return this;
            }

            public zza zzi(zzaw r2) {
                zzbu();
                zzay.zzF((zzay) this.zza, r2);
                return this;
            }

            public zza zzj(zzap r2) {
                zzbu();
                zzay.zzI((zzay) this.zza, r2);
                return this;
            }

            public zza zzk(zzar r2) {
                zzbu();
                zzay.zzA((zzay) this.zza, r2);
                return this;
            }

            public zza zzl(zzaw.zza r2) {
                zzbu();
                zzay.zzE((zzay) this.zza, r2.zzbn());
                return this;
            }

            public zza zzm(zzaw r2) {
                zzbu();
                zzay.zzE((zzay) this.zza, r2);
                return this;
            }

            public zza zzn(zzap.zza r2) {
                zzbu();
                zzay.zzH((zzay) this.zza, r2.zzbn());
                return this;
            }

            public zza zzo(zzap r2) {
                zzbu();
                zzay.zzH((zzay) this.zza, r2);
                return this;
            }

            public zza zzp(zzq r2) {
                zzbu();
                zzay.zzC((zzay) this.zza, r2);
                return this;
            }

            public zza zzq(zzar.zza r2) {
                zzbu();
                zzay.zzz((zzay) this.zza, r2.zzbn());
                return this;
            }

            public zza zzr(zzar r2) {
                zzbu();
                zzay.zzz((zzay) this.zza, r2);
                return this;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzaz
            public boolean zzs() {
                return ((zzay) this.zza).zzs();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzaz
            public boolean zzt() {
                return ((zzay) this.zza).zzt();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzaz
            public boolean zzu() {
                return ((zzay) this.zza).zzu();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzaz
            public boolean zzv() {
                return ((zzay) this.zza).zzv();
            }
        }

        static {
            zzay r0 = new zzay();
            zze = r0;
            zzhbo.zzca(zzay.class, r0);
        }

        private zzay() {
            this.zzi = 1000;
        }

        static /* synthetic */ void zzA(zzay r0, zzar r1) {
            r0.zzQ(r1);
        }

        static /* synthetic */ void zzB(zzay r0) {
            r0.zzN();
        }

        static /* synthetic */ void zzC(zzay r0, zzq r1) {
            r0.zzT(r1);
        }

        static /* synthetic */ void zzD(zzay r0) {
            r0.zzM();
        }

        static /* synthetic */ void zzE(zzay r0, zzaw r1) {
            r0.zzR(r1);
        }

        static /* synthetic */ void zzF(zzay r0, zzaw r1) {
            r0.zzO(r1);
        }

        static /* synthetic */ void zzG(zzay r0) {
            r0.zzK();
        }

        static /* synthetic */ void zzH(zzay r0, zzap r1) {
            r0.zzS(r1);
        }

        static /* synthetic */ void zzI(zzay r0, zzap r1) {
            r0.zzP(r1);
        }

        static /* synthetic */ void zzJ(zzay r0) {
            r0.zzL();
        }

        private void zzK() {
            this.zzj = null;
            this.zzg &= -5;
        }

        private void zzL() {
            this.zzk = null;
            this.zzg &= -9;
        }

        private void zzM() {
            this.zzg &= -3;
            this.zzi = 1000;
        }

        private void zzN() {
            this.zzh = null;
            this.zzg &= -2;
        }

        private void zzO(zzaw r3) {
            r3.getClass();
            zzaw r0 = this.zzj;
            if (r0 != null) goto L5;
        L7:
            this.zzj = r3;
            this.zzg |= 4;
            return;
        L5:
            if (r0 == zzaw.zzg()) goto L7;
            zzaw.zza r1 = zzaw.zze(r0);
            r1.zzbj(r3);
            r3 = r1.zzbo();
            goto L7
        }

        private void zzP(zzap r3) {
            r3.getClass();
            zzap r0 = this.zzk;
            if (r0 != null) goto L5;
        L7:
            this.zzk = r3;
            this.zzg |= 8;
            return;
        L5:
            if (r0 == zzap.zzf()) goto L7;
            zzap.zza r1 = zzap.zzd(r0);
            r1.zzbj(r3);
            r3 = r1.zzbo();
            goto L7
        }

        private void zzQ(zzar r3) {
            r3.getClass();
            zzar r0 = this.zzh;
            if (r0 != null) goto L5;
        L7:
            this.zzh = r3;
            this.zzg |= 1;
            return;
        L5:
            if (r0 == zzar.zzg()) goto L7;
            zzar.zza r1 = zzar.zze(r0);
            r1.zzbj(r3);
            r3 = r1.zzbo();
            goto L7
        }

        private void zzR(zzaw r1) {
            r1.getClass();
            this.zzj = r1;
            this.zzg |= 4;
        }

        private void zzS(zzap r1) {
            r1.getClass();
            this.zzk = r1;
            this.zzg |= 8;
        }

        private void zzT(zzq r1) {
            this.zzi = r1.zza();
            this.zzg |= 2;
        }

        private void zzU(zzar r1) {
            r1.getClass();
            this.zzh = r1;
            this.zzg |= 1;
        }

        public static zza zze() {
            return zze.zzaZ();
        }

        public static zza zzf(zzay r1) {
            return zze.zzba(r1);
        }

        static /* synthetic */ zzay zzg() {
            return zze;
        }

        public static zzay zzh() {
            return zze;
        }

        public static zzay zzi(InputStream r1) throws IOException {
            return (zzay) zzhbo.zzbk(zze, r1);
        }

        public static zzay zzj(InputStream r1, zzhay r2) throws IOException {
            return (zzay) zzhbo.zzbl(zze, r1, r2);
        }

        public static zzay zzk(zzhac r1) throws zzhcd {
            return (zzay) zzhbo.zzbm(zze, r1);
        }

        public static zzay zzl(zzham r1) throws IOException {
            return (zzay) zzhbo.zzbn(zze, r1);
        }

        public static zzay zzm(InputStream r1) throws IOException {
            return (zzay) zzhbo.zzbo(zze, r1);
        }

        public static zzay zzn(ByteBuffer r1) throws zzhcd {
            return (zzay) zzhbo.zzbp(zze, r1);
        }

        public static zzay zzo(byte[] r1) throws zzhcd {
            return (zzay) zzhbo.zzbq(zze, r1);
        }

        public static zzay zzp(zzhac r1, zzhay r2) throws zzhcd {
            return (zzay) zzhbo.zzbr(zze, r1, r2);
        }

        public static zzay zzq(zzham r1, zzhay r2) throws IOException {
            return (zzay) zzhbo.zzbs(zze, r1, r2);
        }

        public static zzay zzr(InputStream r1, zzhay r2) throws IOException {
            return (zzay) zzhbo.zzbu(zze, r1, r2);
        }

        public static zzay zzw(ByteBuffer r1, zzhay r2) throws zzhcd {
            return (zzay) zzhbo.zzbv(zze, r1, r2);
        }

        public static zzay zzx(byte[] r1, zzhay r2) throws zzhcd {
            return (zzay) zzhbo.zzbx(zze, r1, r2);
        }

        public static zzhdm<zzay> zzy() {
            return zze.zzbM();
        }

        static /* synthetic */ void zzz(zzay r0, zzar r1) {
            r0.zzU(r1);
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzaz
        public zzq zza() {
            zzq r0 = zzq.zzb(this.zzi);
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzq.zzc;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzaz
        public zzap zzb() {
            zzap r0 = this.zzk;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzap.zzf();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzaz
        public zzar zzc() {
            zzar r0 = this.zzh;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzar.zzg();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzaz
        public zzaw zzd() {
            zzaw r0 = this.zzj;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzaw.zzg();
        }

        @Override // com.google.android.gms.internal.ads.zzhbo
        protected final Object zzde(zzhbn r2, Object r3, Object r4) {
            zzhbn r5 = zzhbn.zza;
            AnonymousClass1 r6 = null;
            switch(r2.ordinal()) {
                case 0: goto L29;
                case 1: goto L27;
                case 2: goto L26;
                case 3: goto L24;
                case 4: goto L22;
                case 5: goto L20;
                case 6: goto L6;
                default: goto L5;
            };
        L6:
            zzhdm<zzay> r7 = zzf;
            if (r7 == null) goto L9;
        L18:
            return r7;
        L9:
            monitor-enter(zzay.class);
            r7 = zzf;     // Catch: Throwable -> L15
            if (r7 != null) goto L13;
            r7 = new zzhbj(zze);     // Catch: Throwable -> L15
            zzf = r7;     // Catch: Throwable -> L15
        L13:
            monitor-exit(zzay.class);     // Catch: Throwable -> L15
        L15:
            th = move-exception;
            throw th;
        L27:
            return null;
        L5:
            throw new UnsupportedOperationException();
        L20:
            return zze;
        L22:
            return new zza(r6);
        L24:
            return new zzay();
        L26:
            return zzhbo.zzbR(zze, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002᠌\u0001\u0003ဉ\u0002\u0004ဉ\u0003", new Object[]{"zzg", "zzh", "zzi", zzq.zze(), "zzj", "zzk"});
        L29:
            return (byte) 1;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzaz
        public boolean zzs() {
            if ((this.zzg & 4) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzaz
        public boolean zzt() {
            if ((this.zzg & 8) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzaz
        public boolean zzu() {
            if ((this.zzg & 2) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzaz
        public boolean zzv() {
            if ((this.zzg & 1) == 0) goto L5;
            return true;
        L5:
            return false;
        }
    }

    public interface zzaz extends zzhdf {
        zzq zza();

        zzap zzb();

        zzar zzc();

        zzaw zzd();

        boolean zzs();

        boolean zzt();

        boolean zzu();

        boolean zzv();
    }

    public final class zzb extends zzhbo<zzb, zzc> implements zzc {
        private static final zzb zzb = null;
        private static volatile zzhdm<zzb> zzc;
        private zzhca<zza> zzd;

        public final class zza extends zzhbo<zza, C0354zza> implements InterfaceC0355zzb {
            private static final zza zzd = null;
            private static volatile zzhdm<zza> zze;
            private int zzf;
            private int zzg;
            private zze zzh;
            private zzg zzi;

            /* JADX INFO: renamed from: com.google.android.gms.internal.ads.zzbdv$zzb$zza$zza, reason: collision with other inner class name */
            public final class C0354zza extends zzhbi<zza, C0354zza> implements InterfaceC0355zzb {
                private C0354zza() {
                    super(zza.zzd());
                }

                /* synthetic */ C0354zza(AnonymousClass1 r1) {
                    this();
                }

                public C0354zza zza() {
                    zzbu();
                    zza.zzz((zza) this.zza);
                    return this;
                }

                public C0354zza zzb() {
                    zzbu();
                    zza.zzC((zza) this.zza);
                    return this;
                }

                public C0354zza zzc() {
                    zzbu();
                    zza.zzF((zza) this.zza);
                    return this;
                }

                public C0354zza zzd(zze r2) {
                    zzbu();
                    zza.zzB((zza) this.zza, r2);
                    return this;
                }

                public C0354zza zze(zzg r2) {
                    zzbu();
                    zza.zzE((zza) this.zza, r2);
                    return this;
                }

                public C0354zza zzf(zzd r2) {
                    zzbu();
                    zza.zzy((zza) this.zza, r2);
                    return this;
                }

                public C0354zza zzg(zze.zza r2) {
                    zzbu();
                    zza.zzA((zza) this.zza, r2.zzbn());
                    return this;
                }

                public C0354zza zzh(zze r2) {
                    zzbu();
                    zza.zzA((zza) this.zza, r2);
                    return this;
                }

                public C0354zza zzi(zzg.zza r2) {
                    zzbu();
                    zza.zzD((zza) this.zza, r2.zzbn());
                    return this;
                }

                public C0354zza zzj(zzg r2) {
                    zzbu();
                    zza.zzD((zza) this.zza, r2);
                    return this;
                }

                @Override // com.google.android.gms.internal.ads.zzbdv.zzb.InterfaceC0355zzb
                public zzd zzk() {
                    return ((zza) this.zza).zzk();
                }

                @Override // com.google.android.gms.internal.ads.zzbdv.zzb.InterfaceC0355zzb
                public zze zzl() {
                    return ((zza) this.zza).zzl();
                }

                @Override // com.google.android.gms.internal.ads.zzbdv.zzb.InterfaceC0355zzb
                public zzg zzm() {
                    return ((zza) this.zza).zzm();
                }

                @Override // com.google.android.gms.internal.ads.zzbdv.zzb.InterfaceC0355zzb
                public boolean zzn() {
                    return ((zza) this.zza).zzn();
                }

                @Override // com.google.android.gms.internal.ads.zzbdv.zzb.InterfaceC0355zzb
                public boolean zzo() {
                    return ((zza) this.zza).zzo();
                }

                @Override // com.google.android.gms.internal.ads.zzbdv.zzb.InterfaceC0355zzb
                public boolean zzp() {
                    return ((zza) this.zza).zzp();
                }
            }

            static {
                zza r0 = new zza();
                zzd = r0;
                zzhbo.zzca(zza.class, r0);
            }

            private zza() {
            }

            static /* synthetic */ void zzA(zza r0, zze r1) {
                r0.zzM(r1);
            }

            static /* synthetic */ void zzB(zza r0, zze r1) {
                r0.zzJ(r1);
            }

            static /* synthetic */ void zzC(zza r0) {
                r0.zzH();
            }

            static /* synthetic */ void zzD(zza r0, zzg r1) {
                r0.zzN(r1);
            }

            static /* synthetic */ void zzE(zza r0, zzg r1) {
                r0.zzK(r1);
            }

            static /* synthetic */ void zzF(zza r0) {
                r0.zzI();
            }

            private void zzG() {
                this.zzf &= -2;
                this.zzg = 0;
            }

            private void zzH() {
                this.zzh = null;
                this.zzf &= -3;
            }

            private void zzI() {
                this.zzi = null;
                this.zzf &= -5;
            }

            private void zzJ(zze r3) {
                r3.getClass();
                zze r0 = this.zzh;
                if (r0 != null) goto L5;
            L7:
                this.zzh = r3;
                this.zzf |= 2;
                return;
            L5:
                if (r0 == zze.zzi()) goto L7;
                zze.zza r1 = zze.zzd(r0);
                r1.zzbj(r3);
                r3 = r1.zzbo();
                goto L7
            }

            private void zzK(zzg r3) {
                r3.getClass();
                zzg r0 = this.zzi;
                if (r0 != null) goto L5;
            L7:
                this.zzi = r3;
                this.zzf |= 4;
                return;
            L5:
                if (r0 == zzg.zzf()) goto L7;
                zzg.zza r1 = zzg.zzd(r0);
                r1.zzbj(r3);
                r3 = r1.zzbo();
                goto L7
            }

            private void zzL(zzd r1) {
                this.zzg = r1.zza();
                this.zzf |= 1;
            }

            private void zzM(zze r1) {
                r1.getClass();
                this.zzh = r1;
                this.zzf |= 2;
            }

            private void zzN(zzg r1) {
                r1.getClass();
                this.zzi = r1;
                this.zzf |= 4;
            }

            public static C0354zza zza() {
                return zzd.zzaZ();
            }

            public static C0354zza zzc(zza r1) {
                return zzd.zzba(r1);
            }

            static /* synthetic */ zza zzd() {
                return zzd;
            }

            public static zza zze() {
                return zzd;
            }

            public static zza zzf(InputStream r1) throws IOException {
                return (zza) zzhbo.zzbk(zzd, r1);
            }

            public static zza zzg(InputStream r1, zzhay r2) throws IOException {
                return (zza) zzhbo.zzbl(zzd, r1, r2);
            }

            public static zza zzh(zzhac r1) throws zzhcd {
                return (zza) zzhbo.zzbm(zzd, r1);
            }

            public static zza zzi(zzham r1) throws IOException {
                return (zza) zzhbo.zzbn(zzd, r1);
            }

            public static zza zzj(InputStream r1) throws IOException {
                return (zza) zzhbo.zzbo(zzd, r1);
            }

            public static zza zzq(ByteBuffer r1) throws zzhcd {
                return (zza) zzhbo.zzbp(zzd, r1);
            }

            public static zza zzr(byte[] r1) throws zzhcd {
                return (zza) zzhbo.zzbq(zzd, r1);
            }

            public static zza zzs(zzhac r1, zzhay r2) throws zzhcd {
                return (zza) zzhbo.zzbr(zzd, r1, r2);
            }

            public static zza zzt(zzham r1, zzhay r2) throws IOException {
                return (zza) zzhbo.zzbs(zzd, r1, r2);
            }

            public static zza zzu(InputStream r1, zzhay r2) throws IOException {
                return (zza) zzhbo.zzbu(zzd, r1, r2);
            }

            public static zza zzv(ByteBuffer r1, zzhay r2) throws zzhcd {
                return (zza) zzhbo.zzbv(zzd, r1, r2);
            }

            public static zza zzw(byte[] r1, zzhay r2) throws zzhcd {
                return (zza) zzhbo.zzbx(zzd, r1, r2);
            }

            public static zzhdm<zza> zzx() {
                return zzd.zzbM();
            }

            static /* synthetic */ void zzy(zza r0, zzd r1) {
                r0.zzL(r1);
            }

            static /* synthetic */ void zzz(zza r0) {
                r0.zzG();
            }

            @Override // com.google.android.gms.internal.ads.zzhbo
            protected final Object zzde(zzhbn r2, Object r3, Object r4) {
                zzhbn r5 = zzhbn.zza;
                AnonymousClass1 r6 = null;
                switch(r2.ordinal()) {
                    case 0: goto L29;
                    case 1: goto L27;
                    case 2: goto L26;
                    case 3: goto L24;
                    case 4: goto L22;
                    case 5: goto L20;
                    case 6: goto L6;
                    default: goto L5;
                };
            L6:
                zzhdm<zza> r7 = zze;
                if (r7 == null) goto L9;
            L18:
                return r7;
            L9:
                monitor-enter(zza.class);
                r7 = zze;     // Catch: Throwable -> L15
                if (r7 != null) goto L13;
                r7 = new zzhbj(zzd);     // Catch: Throwable -> L15
                zze = r7;     // Catch: Throwable -> L15
            L13:
                monitor-exit(zza.class);     // Catch: Throwable -> L15
            L15:
                th = move-exception;
                throw th;
            L27:
                return null;
            L5:
                throw new UnsupportedOperationException();
            L20:
                return zzd;
            L22:
                return new C0354zza(r6);
            L24:
                return new zza();
            L26:
                return zzhbo.zzbR(zzd, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zzf", "zzg", zzd.zze(), "zzh", "zzi"});
            L29:
                return (byte) 1;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzb.InterfaceC0355zzb
            public zzd zzk() {
                zzd r0 = zzd.zzb(this.zzg);
                if (r0 == null) goto L5;
                return r0;
            L5:
                return zzd.zza;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzb.InterfaceC0355zzb
            public zze zzl() {
                zze r0 = this.zzh;
                if (r0 == null) goto L5;
                return r0;
            L5:
                return zze.zzi();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzb.InterfaceC0355zzb
            public zzg zzm() {
                zzg r0 = this.zzi;
                if (r0 == null) goto L5;
                return r0;
            L5:
                return zzg.zzf();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzb.InterfaceC0355zzb
            public boolean zzn() {
                if ((this.zzf & 1) == 0) goto L5;
                return true;
            L5:
                return false;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzb.InterfaceC0355zzb
            public boolean zzo() {
                if ((this.zzf & 2) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzb.InterfaceC0355zzb
            public boolean zzp() {
                if ((this.zzf & 4) == 0) goto L6;
                return true;
            L6:
                return false;
            }
        }

        /* JADX INFO: renamed from: com.google.android.gms.internal.ads.zzbdv$zzb$zzb, reason: collision with other inner class name */
        public interface InterfaceC0355zzb extends zzhdf {
            zzd zzk();

            zze zzl();

            zzg zzm();

            boolean zzn();

            boolean zzo();

            boolean zzp();
        }

        public final class zzc extends zzhbi<zzb, zzc> implements zzc {
            private zzc() {
                super(zzb.zzf());
            }

            /* synthetic */ zzc(AnonymousClass1 r1) {
                this();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzc
            public int zza() {
                return ((zzb) this.zza).zza();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzc
            public zza zzb(int r2) {
                return ((zzb) this.zza).zzb(r2);
            }

            public zzc zzc(Iterable<? extends zza> r2) {
                zzbu();
                zzb.zzz((zzb) this.zza, r2);
                return this;
            }

            public zzc zzd(zza.C0354zza r2) {
                zzbu();
                zzb.zzx((zzb) this.zza, r2.zzbn());
                return this;
            }

            public zzc zze(zza r2) {
                zzbu();
                zzb.zzx((zzb) this.zza, r2);
                return this;
            }

            public zzc zzf(int r2, zza.C0354zza r3) {
                zzbu();
                zzb.zzy((zzb) this.zza, r2, r3.zzbn());
                return this;
            }

            public zzc zzg(int r2, zza r3) {
                zzbu();
                zzb.zzy((zzb) this.zza, r2, r3);
                return this;
            }

            public zzc zzh() {
                zzbu();
                zzb.zzA((zzb) this.zza);
                return this;
            }

            public zzc zzi(int r2) {
                zzbu();
                zzb.zzB((zzb) this.zza, r2);
                return this;
            }

            public zzc zzj(int r2, zza.C0354zza r3) {
                zzbu();
                zzb.zzw((zzb) this.zza, r2, r3.zzbn());
                return this;
            }

            public zzc zzk(int r2, zza r3) {
                zzbu();
                zzb.zzw((zzb) this.zza, r2, r3);
                return this;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzc
            public List<zza> zzl() {
                return Collections.unmodifiableList(((zzb) this.zza).zzl());
            }
        }

        public final enum zzd extends Enum<zzd> implements zzhbs {
            public static final zzd zza = null;
            public static final zzd zzb = null;
            private static final zzhbt<zzd> zze = null;
            private static final /* synthetic */ zzd[] zzf = null;
            private final int zzg;

            final class zza implements zzhbu {
                static final zzhbu zza = null;

                static {
                    zza = new zza();
                }

                private zza() {
                }

                @Override // com.google.android.gms.internal.ads.zzhbu
                public boolean zza(int r1) {
                    if (zzd.zzb(r1) == null) goto L6;
                    return true;
                L6:
                    return false;
                }
            }

            static {
                zza = new zzd("UNSPECIFIED", 0, 0);
                zzb = new zzd("IN_MEMORY", 1, 1);
                zzf = zzf();
                zze = new AnonymousClass1();
            }

            private zzd(String r1, int r2, int r3) {
                super(r1, r2);
                this.zzg = r3;
            }

            public static zzd[] values() {
                return (zzd[]) zzf.clone();
            }

            public static zzd zzb(int r1) {
                if (r1 == 0) goto L10;
                if (r1 == 1) goto L8;
                return null;
            L8:
                return zzb;
            L10:
                return zza;
            }

            public static zzd zzc(String r1) {
                return (zzd) Enum.valueOf(zzd.class, r1);
            }

            public static zzhbt<zzd> zzd() {
                return zze;
            }

            public static zzhbu zze() {
                return zza.zza;
            }

            private static /* synthetic */ zzd[] zzf() {
                return new zzd[]{zza, zzb};
            }

            @Override // java.lang.Enum
            public final String toString() {
                return Integer.toString(zza());
            }

            @Override // com.google.android.gms.internal.ads.zzhbs
            public final int zza() {
                return this.zzg;
            }
        }

        public final class zze extends zzhbo<zze, zza> implements zzf {
            private static final zze zzc = null;
            private static volatile zzhdm<zze> zzd;
            private int zze;
            private boolean zzf;
            private int zzg;

            public final class zza extends zzhbi<zze, zza> implements zzf {
                private zza() {
                    super(zze.zze());
                }

                /* synthetic */ zza(AnonymousClass1 r1) {
                    this();
                }

                @Override // com.google.android.gms.internal.ads.zzbdv.zzb.zzf
                public int zza() {
                    return ((zze) this.zza).zza();
                }

                public zza zzb() {
                    zzbu();
                    zze.zzx((zze) this.zza);
                    return this;
                }

                public zza zzc() {
                    zzbu();
                    zze.zzz((zze) this.zza);
                    return this;
                }

                public zza zzd(boolean r2) {
                    zzbu();
                    zze.zzw((zze) this.zza, r2);
                    return this;
                }

                public zza zze(int r2) {
                    zzbu();
                    zze.zzy((zze) this.zza, r2);
                    return this;
                }

                @Override // com.google.android.gms.internal.ads.zzbdv.zzb.zzf
                public boolean zzf() {
                    return ((zze) this.zza).zzf();
                }

                @Override // com.google.android.gms.internal.ads.zzbdv.zzb.zzf
                public boolean zzg() {
                    return ((zze) this.zza).zzg();
                }

                @Override // com.google.android.gms.internal.ads.zzbdv.zzb.zzf
                public boolean zzh() {
                    return ((zze) this.zza).zzh();
                }
            }

            static {
                zze r0 = new zze();
                zzc = r0;
                zzhbo.zzca(zze.class, r0);
            }

            private zze() {
            }

            private void zzA() {
                this.zze &= -2;
                this.zzf = false;
            }

            private void zzB() {
                this.zze &= -3;
                this.zzg = 0;
            }

            private void zzC(boolean r2) {
                this.zze |= 1;
                this.zzf = r2;
            }

            private void zzD(int r2) {
                this.zze |= 2;
                this.zzg = r2;
            }

            public static zza zzc() {
                return zzc.zzaZ();
            }

            public static zza zzd(zze r1) {
                return zzc.zzba(r1);
            }

            static /* synthetic */ zze zze() {
                return zzc;
            }

            public static zze zzi() {
                return zzc;
            }

            public static zze zzj(InputStream r1) throws IOException {
                return (zze) zzhbo.zzbk(zzc, r1);
            }

            public static zze zzk(InputStream r1, zzhay r2) throws IOException {
                return (zze) zzhbo.zzbl(zzc, r1, r2);
            }

            public static zze zzl(zzhac r1) throws zzhcd {
                return (zze) zzhbo.zzbm(zzc, r1);
            }

            public static zze zzm(zzham r1) throws IOException {
                return (zze) zzhbo.zzbn(zzc, r1);
            }

            public static zze zzn(InputStream r1) throws IOException {
                return (zze) zzhbo.zzbo(zzc, r1);
            }

            public static zze zzo(ByteBuffer r1) throws zzhcd {
                return (zze) zzhbo.zzbp(zzc, r1);
            }

            public static zze zzp(byte[] r1) throws zzhcd {
                return (zze) zzhbo.zzbq(zzc, r1);
            }

            public static zze zzq(zzhac r1, zzhay r2) throws zzhcd {
                return (zze) zzhbo.zzbr(zzc, r1, r2);
            }

            public static zze zzr(zzham r1, zzhay r2) throws IOException {
                return (zze) zzhbo.zzbs(zzc, r1, r2);
            }

            public static zze zzs(InputStream r1, zzhay r2) throws IOException {
                return (zze) zzhbo.zzbu(zzc, r1, r2);
            }

            public static zze zzt(ByteBuffer r1, zzhay r2) throws zzhcd {
                return (zze) zzhbo.zzbv(zzc, r1, r2);
            }

            public static zze zzu(byte[] r1, zzhay r2) throws zzhcd {
                return (zze) zzhbo.zzbx(zzc, r1, r2);
            }

            public static zzhdm<zze> zzv() {
                return zzc.zzbM();
            }

            static /* synthetic */ void zzw(zze r0, boolean r1) {
                r0.zzC(r1);
            }

            static /* synthetic */ void zzx(zze r0) {
                r0.zzA();
            }

            static /* synthetic */ void zzy(zze r0, int r1) {
                r0.zzD(r1);
            }

            static /* synthetic */ void zzz(zze r0) {
                r0.zzB();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzb.zzf
            public int zza() {
                return this.zzg;
            }

            @Override // com.google.android.gms.internal.ads.zzhbo
            protected final Object zzde(zzhbn r2, Object r3, Object r4) {
                zzhbn r5 = zzhbn.zza;
                AnonymousClass1 r6 = null;
                switch(r2.ordinal()) {
                    case 0: goto L29;
                    case 1: goto L27;
                    case 2: goto L26;
                    case 3: goto L24;
                    case 4: goto L22;
                    case 5: goto L20;
                    case 6: goto L6;
                    default: goto L5;
                };
            L6:
                zzhdm<zze> r7 = zzd;
                if (r7 == null) goto L9;
            L18:
                return r7;
            L9:
                monitor-enter(zze.class);
                r7 = zzd;     // Catch: Throwable -> L15
                if (r7 != null) goto L13;
                r7 = new zzhbj(zzc);     // Catch: Throwable -> L15
                zzd = r7;     // Catch: Throwable -> L15
            L13:
                monitor-exit(zze.class);     // Catch: Throwable -> L15
            L15:
                th = move-exception;
                throw th;
            L27:
                return null;
            L5:
                throw new UnsupportedOperationException();
            L20:
                return zzc;
            L22:
                return new zza(r6);
            L24:
                return new zze();
            L26:
                return zzhbo.zzbR(zzc, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဋ\u0001", new Object[]{"zze", "zzf", "zzg"});
            L29:
                return (byte) 1;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzb.zzf
            public boolean zzf() {
                return this.zzf;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzb.zzf
            public boolean zzg() {
                if ((this.zze & 1) == 0) goto L5;
                return true;
            L5:
                return false;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzb.zzf
            public boolean zzh() {
                if ((this.zze & 2) == 0) goto L6;
                return true;
            L6:
                return false;
            }
        }

        public interface zzf extends zzhdf {
            int zza();

            boolean zzf();

            boolean zzg();

            boolean zzh();
        }

        public final class zzg extends zzhbo<zzg, zza> implements zzh {
            private static final zzg zzd = null;
            private static volatile zzhdm<zzg> zze;
            private int zzf;
            private boolean zzg;
            private boolean zzh;
            private int zzi;

            public final class zza extends zzhbi<zzg, zza> implements zzh {
                private zza() {
                    super(zzg.zze());
                }

                /* synthetic */ zza(AnonymousClass1 r1) {
                    this();
                }

                @Override // com.google.android.gms.internal.ads.zzbdv.zzb.zzh
                public int zza() {
                    return ((zzg) this.zza).zza();
                }

                public zza zzb() {
                    zzbu();
                    zzg.zzz((zzg) this.zza);
                    return this;
                }

                public zza zzc() {
                    zzbu();
                    zzg.zzB((zzg) this.zza);
                    return this;
                }

                public zza zzd() {
                    zzbu();
                    zzg.zzD((zzg) this.zza);
                    return this;
                }

                public zza zze(boolean r2) {
                    zzbu();
                    zzg.zzy((zzg) this.zza, r2);
                    return this;
                }

                public zza zzf(boolean r2) {
                    zzbu();
                    zzg.zzA((zzg) this.zza, r2);
                    return this;
                }

                public zza zzg(int r2) {
                    zzbu();
                    zzg.zzC((zzg) this.zza, r2);
                    return this;
                }

                @Override // com.google.android.gms.internal.ads.zzbdv.zzb.zzh
                public boolean zzh() {
                    return ((zzg) this.zza).zzh();
                }

                @Override // com.google.android.gms.internal.ads.zzbdv.zzb.zzh
                public boolean zzi() {
                    return ((zzg) this.zza).zzi();
                }

                @Override // com.google.android.gms.internal.ads.zzbdv.zzb.zzh
                public boolean zzj() {
                    return ((zzg) this.zza).zzj();
                }

                @Override // com.google.android.gms.internal.ads.zzbdv.zzb.zzh
                public boolean zzk() {
                    return ((zzg) this.zza).zzk();
                }

                @Override // com.google.android.gms.internal.ads.zzbdv.zzb.zzh
                public boolean zzl() {
                    return ((zzg) this.zza).zzl();
                }
            }

            static {
                zzg r0 = new zzg();
                zzd = r0;
                zzhbo.zzca(zzg.class, r0);
            }

            private zzg() {
            }

            static /* synthetic */ void zzA(zzg r0, boolean r1) {
                r0.zzI(r1);
            }

            static /* synthetic */ void zzB(zzg r0) {
                r0.zzF();
            }

            static /* synthetic */ void zzC(zzg r0, int r1) {
                r0.zzJ(r1);
            }

            static /* synthetic */ void zzD(zzg r0) {
                r0.zzG();
            }

            private void zzE() {
                this.zzf &= -2;
                this.zzg = false;
            }

            private void zzF() {
                this.zzf &= -3;
                this.zzh = false;
            }

            private void zzG() {
                this.zzf &= -5;
                this.zzi = 0;
            }

            private void zzH(boolean r2) {
                this.zzf |= 1;
                this.zzg = r2;
            }

            private void zzI(boolean r2) {
                this.zzf |= 2;
                this.zzh = r2;
            }

            private void zzJ(int r2) {
                this.zzf |= 4;
                this.zzi = r2;
            }

            public static zza zzc() {
                return zzd.zzaZ();
            }

            public static zza zzd(zzg r1) {
                return zzd.zzba(r1);
            }

            static /* synthetic */ zzg zze() {
                return zzd;
            }

            public static zzg zzf() {
                return zzd;
            }

            public static zzg zzg(InputStream r1) throws IOException {
                return (zzg) zzhbo.zzbk(zzd, r1);
            }

            public static zzg zzm(InputStream r1, zzhay r2) throws IOException {
                return (zzg) zzhbo.zzbl(zzd, r1, r2);
            }

            public static zzg zzn(zzhac r1) throws zzhcd {
                return (zzg) zzhbo.zzbm(zzd, r1);
            }

            public static zzg zzo(zzham r1) throws IOException {
                return (zzg) zzhbo.zzbn(zzd, r1);
            }

            public static zzg zzp(InputStream r1) throws IOException {
                return (zzg) zzhbo.zzbo(zzd, r1);
            }

            public static zzg zzq(ByteBuffer r1) throws zzhcd {
                return (zzg) zzhbo.zzbp(zzd, r1);
            }

            public static zzg zzr(byte[] r1) throws zzhcd {
                return (zzg) zzhbo.zzbq(zzd, r1);
            }

            public static zzg zzs(zzhac r1, zzhay r2) throws zzhcd {
                return (zzg) zzhbo.zzbr(zzd, r1, r2);
            }

            public static zzg zzt(zzham r1, zzhay r2) throws IOException {
                return (zzg) zzhbo.zzbs(zzd, r1, r2);
            }

            public static zzg zzu(InputStream r1, zzhay r2) throws IOException {
                return (zzg) zzhbo.zzbu(zzd, r1, r2);
            }

            public static zzg zzv(ByteBuffer r1, zzhay r2) throws zzhcd {
                return (zzg) zzhbo.zzbv(zzd, r1, r2);
            }

            public static zzg zzw(byte[] r1, zzhay r2) throws zzhcd {
                return (zzg) zzhbo.zzbx(zzd, r1, r2);
            }

            public static zzhdm<zzg> zzx() {
                return zzd.zzbM();
            }

            static /* synthetic */ void zzy(zzg r0, boolean r1) {
                r0.zzH(r1);
            }

            static /* synthetic */ void zzz(zzg r0) {
                r0.zzE();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzb.zzh
            public int zza() {
                return this.zzi;
            }

            @Override // com.google.android.gms.internal.ads.zzhbo
            protected final Object zzde(zzhbn r2, Object r3, Object r4) {
                zzhbn r5 = zzhbn.zza;
                AnonymousClass1 r6 = null;
                switch(r2.ordinal()) {
                    case 0: goto L29;
                    case 1: goto L27;
                    case 2: goto L26;
                    case 3: goto L24;
                    case 4: goto L22;
                    case 5: goto L20;
                    case 6: goto L6;
                    default: goto L5;
                };
            L6:
                zzhdm<zzg> r7 = zze;
                if (r7 == null) goto L9;
            L18:
                return r7;
            L9:
                monitor-enter(zzg.class);
                r7 = zze;     // Catch: Throwable -> L15
                if (r7 != null) goto L13;
                r7 = new zzhbj(zzd);     // Catch: Throwable -> L15
                zze = r7;     // Catch: Throwable -> L15
            L13:
                monitor-exit(zzg.class);     // Catch: Throwable -> L15
            L15:
                th = move-exception;
                throw th;
            L27:
                return null;
            L5:
                throw new UnsupportedOperationException();
            L20:
                return zzd;
            L22:
                return new zza(r6);
            L24:
                return new zzg();
            L26:
                return zzhbo.zzbR(zzd, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဋ\u0002", new Object[]{"zzf", "zzg", "zzh", "zzi"});
            L29:
                return (byte) 1;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzb.zzh
            public boolean zzh() {
                return this.zzg;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzb.zzh
            public boolean zzi() {
                return this.zzh;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzb.zzh
            public boolean zzj() {
                if ((this.zzf & 1) == 0) goto L5;
                return true;
            L5:
                return false;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzb.zzh
            public boolean zzk() {
                if ((this.zzf & 2) == 0) goto L6;
                return true;
            L6:
                return false;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzb.zzh
            public boolean zzl() {
                if ((this.zzf & 4) == 0) goto L6;
                return true;
            L6:
                return false;
            }
        }

        public interface zzh extends zzhdf {
            int zza();

            boolean zzh();

            boolean zzi();

            boolean zzj();

            boolean zzk();

            boolean zzl();
        }

        static {
            zzb r0 = new zzb();
            zzb = r0;
            zzhbo.zzca(zzb.class, r0);
        }

        private zzb() {
            this.zzd = zzhbo.zzbK();
        }

        static /* synthetic */ void zzA(zzb r0) {
            r0.zzF();
        }

        static /* synthetic */ void zzB(zzb r0, int r1) {
            r0.zzH(r1);
        }

        private void zzC(Iterable<? extends zza> r2) {
            zzG();
            zzgzi.zzaQ(r2, this.zzd);
        }

        private void zzD(zza r2) {
            r2.getClass();
            zzG();
            this.zzd.add(r2);
        }

        private void zzE(int r2, zza r3) {
            r3.getClass();
            zzG();
            this.zzd.add(r2, r3);
        }

        private void zzF() {
            this.zzd = zzhbo.zzbK();
        }

        private void zzG() {
            zzhca<zza> r0 = this.zzd;
            if (r0.zzc() == true) goto L6;
            this.zzd = zzhbo.zzbL(r0);
            return;
        }

        private void zzH(int r2) {
            zzG();
            this.zzd.remove(r2);
        }

        private void zzI(int r2, zza r3) {
            r3.getClass();
            zzG();
            this.zzd.set(r2, r3);
        }

        public static zzc zzd() {
            return zzb.zzaZ();
        }

        public static zzc zze(zzb r1) {
            return zzb.zzba(r1);
        }

        static /* synthetic */ zzb zzf() {
            return zzb;
        }

        public static zzb zzg() {
            return zzb;
        }

        public static zzb zzh(InputStream r1) throws IOException {
            return (zzb) zzhbo.zzbk(zzb, r1);
        }

        public static zzb zzi(InputStream r1, zzhay r2) throws IOException {
            return (zzb) zzhbo.zzbl(zzb, r1, r2);
        }

        public static zzb zzj(zzhac r1) throws zzhcd {
            return (zzb) zzhbo.zzbm(zzb, r1);
        }

        public static zzb zzk(zzham r1) throws IOException {
            return (zzb) zzhbo.zzbn(zzb, r1);
        }

        public static zzb zzm(InputStream r1) throws IOException {
            return (zzb) zzhbo.zzbo(zzb, r1);
        }

        public static zzb zzn(ByteBuffer r1) throws zzhcd {
            return (zzb) zzhbo.zzbp(zzb, r1);
        }

        public static zzb zzo(byte[] r1) throws zzhcd {
            return (zzb) zzhbo.zzbq(zzb, r1);
        }

        public static zzb zzp(zzhac r1, zzhay r2) throws zzhcd {
            return (zzb) zzhbo.zzbr(zzb, r1, r2);
        }

        public static zzb zzq(zzham r1, zzhay r2) throws IOException {
            return (zzb) zzhbo.zzbs(zzb, r1, r2);
        }

        public static zzb zzr(InputStream r1, zzhay r2) throws IOException {
            return (zzb) zzhbo.zzbu(zzb, r1, r2);
        }

        public static zzb zzs(ByteBuffer r1, zzhay r2) throws zzhcd {
            return (zzb) zzhbo.zzbv(zzb, r1, r2);
        }

        public static zzb zzt(byte[] r1, zzhay r2) throws zzhcd {
            return (zzb) zzhbo.zzbx(zzb, r1, r2);
        }

        public static zzhdm<zzb> zzu() {
            return zzb.zzbM();
        }

        static /* synthetic */ void zzw(zzb r0, int r1, zza r2) {
            r0.zzI(r1, r2);
        }

        static /* synthetic */ void zzx(zzb r0, zza r1) {
            r0.zzD(r1);
        }

        static /* synthetic */ void zzy(zzb r0, int r1, zza r2) {
            r0.zzE(r1, r2);
        }

        static /* synthetic */ void zzz(zzb r0, Iterable r1) {
            r0.zzC(r1);
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzc
        public int zza() {
            return this.zzd.size();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzc
        public zza zzb(int r2) {
            return this.zzd.get(r2);
        }

        public InterfaceC0355zzb zzc(int r2) {
            return this.zzd.get(r2);
        }

        @Override // com.google.android.gms.internal.ads.zzhbo
        protected final Object zzde(zzhbn r2, Object r3, Object r4) {
            zzhbn r5 = zzhbn.zza;
            AnonymousClass1 r6 = null;
            switch(r2.ordinal()) {
                case 0: goto L29;
                case 1: goto L27;
                case 2: goto L26;
                case 3: goto L24;
                case 4: goto L22;
                case 5: goto L20;
                case 6: goto L6;
                default: goto L5;
            };
        L6:
            zzhdm<zzb> r7 = zzc;
            if (r7 == null) goto L9;
        L18:
            return r7;
        L9:
            monitor-enter(zzb.class);
            r7 = zzc;     // Catch: Throwable -> L15
            if (r7 != null) goto L13;
            r7 = new zzhbj(zzb);     // Catch: Throwable -> L15
            zzc = r7;     // Catch: Throwable -> L15
        L13:
            monitor-exit(zzb.class);     // Catch: Throwable -> L15
        L15:
            th = move-exception;
            throw th;
        L27:
            return null;
        L5:
            throw new UnsupportedOperationException();
        L20:
            return zzb;
        L22:
            return new zzc(r6);
        L24:
            return new zzb();
        L26:
            return zzhbo.zzbR(zzb, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", zza.class});
        L29:
            return (byte) 1;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzc
        public List<zza> zzl() {
            return this.zzd;
        }

        public List<? extends InterfaceC0355zzb> zzv() {
            return this.zzd;
        }
    }

    public final class zzba extends zzhbo<zzba, zza> implements zzbb {
        private static final zzba zzf = null;
        private static volatile zzhdm<zzba> zzg;
        private int zzh;
        private int zzi;
        private zzaw zzj;
        private int zzk;
        private int zzl;
        private int zzm;

        public final class zza extends zzhbi<zzba, zza> implements zzbb {
            private zza() {
                super(zzba.zzh());
            }

            /* synthetic */ zza(AnonymousClass1 r1) {
                this();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbb
            public int zza() {
                return ((zzba) this.zza).zza();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbb
            public int zzb() {
                return ((zzba) this.zza).zzb();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbb
            public int zzc() {
                return ((zzba) this.zza).zzc();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbb
            public zzq zzd() {
                return ((zzba) this.zza).zzd();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbb
            public zzaw zze() {
                return ((zzba) this.zza).zze();
            }

            public zza zzf() {
                zzbu();
                zzba.zzF((zzba) this.zza);
                return this;
            }

            public zza zzg() {
                zzbu();
                zzba.zzC((zzba) this.zza);
                return this;
            }

            public zza zzh() {
                zzbu();
                zzba.zzL((zzba) this.zza);
                return this;
            }

            public zza zzi() {
                zzbu();
                zzba.zzH((zzba) this.zza);
                return this;
            }

            public zza zzj() {
                zzbu();
                zzba.zzJ((zzba) this.zza);
                return this;
            }

            public zza zzk(zzaw r2) {
                zzbu();
                zzba.zzE((zzba) this.zza, r2);
                return this;
            }

            public zza zzl(zzaw.zza r2) {
                zzbu();
                zzba.zzD((zzba) this.zza, r2.zzbn());
                return this;
            }

            public zza zzm(zzaw r2) {
                zzbu();
                zzba.zzD((zzba) this.zza, r2);
                return this;
            }

            public zza zzn(zzq r2) {
                zzbu();
                zzba.zzB((zzba) this.zza, r2);
                return this;
            }

            public zza zzo(int r2) {
                zzbu();
                zzba.zzK((zzba) this.zza, r2);
                return this;
            }

            public zza zzp(int r2) {
                zzbu();
                zzba.zzG((zzba) this.zza, r2);
                return this;
            }

            public zza zzq(int r2) {
                zzbu();
                zzba.zzI((zzba) this.zza, r2);
                return this;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbb
            public boolean zzr() {
                return ((zzba) this.zza).zzr();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbb
            public boolean zzs() {
                return ((zzba) this.zza).zzs();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbb
            public boolean zzt() {
                return ((zzba) this.zza).zzt();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbb
            public boolean zzu() {
                return ((zzba) this.zza).zzu();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbb
            public boolean zzv() {
                return ((zzba) this.zza).zzv();
            }
        }

        static {
            zzba r0 = new zzba();
            zzf = r0;
            zzhbo.zzca(zzba.class, r0);
        }

        private zzba() {
            this.zzi = 1000;
        }

        public static zzhdm<zzba> zzA() {
            return zzf.zzbM();
        }

        static /* synthetic */ void zzB(zzba r0, zzq r1) {
            r0.zzT(r1);
        }

        static /* synthetic */ void zzC(zzba r0) {
            r0.zzN();
        }

        static /* synthetic */ void zzD(zzba r0, zzaw r1) {
            r0.zzS(r1);
        }

        static /* synthetic */ void zzE(zzba r0, zzaw r1) {
            r0.zzR(r1);
        }

        static /* synthetic */ void zzF(zzba r0) {
            r0.zzM();
        }

        static /* synthetic */ void zzG(zzba r0, int r1) {
            r0.zzV(r1);
        }

        static /* synthetic */ void zzH(zzba r0) {
            r0.zzP();
        }

        static /* synthetic */ void zzI(zzba r0, int r1) {
            r0.zzW(r1);
        }

        static /* synthetic */ void zzJ(zzba r0) {
            r0.zzQ();
        }

        static /* synthetic */ void zzK(zzba r0, int r1) {
            r0.zzU(r1);
        }

        static /* synthetic */ void zzL(zzba r0) {
            r0.zzO();
        }

        private void zzM() {
            this.zzj = null;
            this.zzh &= -3;
        }

        private void zzN() {
            this.zzh &= -2;
            this.zzi = 1000;
        }

        private void zzO() {
            this.zzh &= -17;
            this.zzm = 0;
        }

        private void zzP() {
            this.zzh &= -5;
            this.zzk = 0;
        }

        private void zzQ() {
            this.zzh &= -9;
            this.zzl = 0;
        }

        private void zzR(zzaw r3) {
            r3.getClass();
            zzaw r0 = this.zzj;
            if (r0 != null) goto L5;
        L7:
            this.zzj = r3;
            this.zzh |= 2;
            return;
        L5:
            if (r0 == zzaw.zzg()) goto L7;
            zzaw.zza r1 = zzaw.zze(r0);
            r1.zzbj(r3);
            r3 = r1.zzbo();
            goto L7
        }

        private void zzS(zzaw r1) {
            r1.getClass();
            this.zzj = r1;
            this.zzh |= 2;
        }

        private void zzT(zzq r1) {
            this.zzi = r1.zza();
            this.zzh |= 1;
        }

        private void zzU(int r2) {
            this.zzh |= 16;
            this.zzm = r2;
        }

        private void zzV(int r2) {
            this.zzh |= 4;
            this.zzk = r2;
        }

        private void zzW(int r2) {
            this.zzh |= 8;
            this.zzl = r2;
        }

        public static zza zzf() {
            return zzf.zzaZ();
        }

        public static zza zzg(zzba r1) {
            return zzf.zzba(r1);
        }

        static /* synthetic */ zzba zzh() {
            return zzf;
        }

        public static zzba zzi() {
            return zzf;
        }

        public static zzba zzj(InputStream r1) throws IOException {
            return (zzba) zzhbo.zzbk(zzf, r1);
        }

        public static zzba zzk(InputStream r1, zzhay r2) throws IOException {
            return (zzba) zzhbo.zzbl(zzf, r1, r2);
        }

        public static zzba zzl(zzhac r1) throws zzhcd {
            return (zzba) zzhbo.zzbm(zzf, r1);
        }

        public static zzba zzm(zzham r1) throws IOException {
            return (zzba) zzhbo.zzbn(zzf, r1);
        }

        public static zzba zzn(InputStream r1) throws IOException {
            return (zzba) zzhbo.zzbo(zzf, r1);
        }

        public static zzba zzo(ByteBuffer r1) throws zzhcd {
            return (zzba) zzhbo.zzbp(zzf, r1);
        }

        public static zzba zzp(byte[] r1) throws zzhcd {
            return (zzba) zzhbo.zzbq(zzf, r1);
        }

        public static zzba zzq(zzhac r1, zzhay r2) throws zzhcd {
            return (zzba) zzhbo.zzbr(zzf, r1, r2);
        }

        public static zzba zzw(zzham r1, zzhay r2) throws IOException {
            return (zzba) zzhbo.zzbs(zzf, r1, r2);
        }

        public static zzba zzx(InputStream r1, zzhay r2) throws IOException {
            return (zzba) zzhbo.zzbu(zzf, r1, r2);
        }

        public static zzba zzy(ByteBuffer r1, zzhay r2) throws zzhcd {
            return (zzba) zzhbo.zzbv(zzf, r1, r2);
        }

        public static zzba zzz(byte[] r1, zzhay r2) throws zzhcd {
            return (zzba) zzhbo.zzbx(zzf, r1, r2);
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbb
        public int zza() {
            return this.zzm;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbb
        public int zzb() {
            return this.zzk;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbb
        public int zzc() {
            return this.zzl;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbb
        public zzq zzd() {
            zzq r0 = zzq.zzb(this.zzi);
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzq.zzc;
        }

        @Override // com.google.android.gms.internal.ads.zzhbo
        protected final Object zzde(zzhbn r2, Object r3, Object r4) {
            zzhbn r5 = zzhbn.zza;
            AnonymousClass1 r6 = null;
            switch(r2.ordinal()) {
                case 0: goto L29;
                case 1: goto L27;
                case 2: goto L26;
                case 3: goto L24;
                case 4: goto L22;
                case 5: goto L20;
                case 6: goto L6;
                default: goto L5;
            };
        L6:
            zzhdm<zzba> r7 = zzg;
            if (r7 == null) goto L9;
        L18:
            return r7;
        L9:
            monitor-enter(zzba.class);
            r7 = zzg;     // Catch: Throwable -> L15
            if (r7 != null) goto L13;
            r7 = new zzhbj(zzf);     // Catch: Throwable -> L15
            zzg = r7;     // Catch: Throwable -> L15
        L13:
            monitor-exit(zzba.class);     // Catch: Throwable -> L15
        L15:
            th = move-exception;
            throw th;
        L27:
            return null;
        L5:
            throw new UnsupportedOperationException();
        L20:
            return zzf;
        L22:
            return new zza(r6);
        L24:
            return new zzba();
        L26:
            return zzhbo.zzbR(zzf, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004", new Object[]{"zzh", "zzi", zzq.zze(), "zzj", "zzk", "zzl", "zzm"});
        L29:
            return (byte) 1;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbb
        public zzaw zze() {
            zzaw r0 = this.zzj;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzaw.zzg();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbb
        public boolean zzr() {
            if ((this.zzh & 2) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbb
        public boolean zzs() {
            if ((this.zzh & 1) == 0) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbb
        public boolean zzt() {
            if ((this.zzh & 16) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbb
        public boolean zzu() {
            if ((this.zzh & 4) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbb
        public boolean zzv() {
            if ((this.zzh & 8) == 0) goto L6;
            return true;
        L6:
            return false;
        }
    }

    public interface zzbb extends zzhdf {
        int zza();

        int zzb();

        int zzc();

        zzq zzd();

        zzaw zze();

        boolean zzr();

        boolean zzs();

        boolean zzt();

        boolean zzu();

        boolean zzv();
    }

    public final class zzbc extends zzhbo<zzbc, zza> implements zzbd {
        private static final zzbc zzd = null;
        private static volatile zzhdm<zzbc> zze;
        private int zzf;
        private int zzg;
        private zzaw zzh;
        private zzap zzi;

        public final class zza extends zzhbi<zzbc, zza> implements zzbd {
            private zza() {
                super(zzbc.zzf());
            }

            /* synthetic */ zza(AnonymousClass1 r1) {
                this();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbd
            public zzq zza() {
                return ((zzbc) this.zza).zza();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbd
            public zzap zzb() {
                return ((zzbc) this.zza).zzb();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbd
            public zzaw zzc() {
                return ((zzbc) this.zza).zzc();
            }

            public zza zzd() {
                zzbu();
                zzbc.zzB((zzbc) this.zza);
                return this;
            }

            public zza zze() {
                zzbu();
                zzbc.zzE((zzbc) this.zza);
                return this;
            }

            public zza zzf() {
                zzbu();
                zzbc.zzy((zzbc) this.zza);
                return this;
            }

            public zza zzg(zzaw r2) {
                zzbu();
                zzbc.zzA((zzbc) this.zza, r2);
                return this;
            }

            public zza zzh(zzap r2) {
                zzbu();
                zzbc.zzD((zzbc) this.zza, r2);
                return this;
            }

            public zza zzi(zzaw.zza r2) {
                zzbu();
                zzbc.zzz((zzbc) this.zza, r2.zzbn());
                return this;
            }

            public zza zzj(zzaw r2) {
                zzbu();
                zzbc.zzz((zzbc) this.zza, r2);
                return this;
            }

            public zza zzk(zzap.zza r2) {
                zzbu();
                zzbc.zzC((zzbc) this.zza, r2.zzbn());
                return this;
            }

            public zza zzl(zzap r2) {
                zzbu();
                zzbc.zzC((zzbc) this.zza, r2);
                return this;
            }

            public zza zzm(zzq r2) {
                zzbu();
                zzbc.zzx((zzbc) this.zza, r2);
                return this;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbd
            public boolean zzn() {
                return ((zzbc) this.zza).zzn();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbd
            public boolean zzo() {
                return ((zzbc) this.zza).zzo();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbd
            public boolean zzp() {
                return ((zzbc) this.zza).zzp();
            }
        }

        static {
            zzbc r0 = new zzbc();
            zzd = r0;
            zzhbo.zzca(zzbc.class, r0);
        }

        private zzbc() {
            this.zzg = 1000;
        }

        static /* synthetic */ void zzA(zzbc r0, zzaw r1) {
            r0.zzI(r1);
        }

        static /* synthetic */ void zzB(zzbc r0) {
            r0.zzF();
        }

        static /* synthetic */ void zzC(zzbc r0, zzap r1) {
            r0.zzL(r1);
        }

        static /* synthetic */ void zzD(zzbc r0, zzap r1) {
            r0.zzJ(r1);
        }

        static /* synthetic */ void zzE(zzbc r0) {
            r0.zzG();
        }

        private void zzF() {
            this.zzh = null;
            this.zzf &= -3;
        }

        private void zzG() {
            this.zzi = null;
            this.zzf &= -5;
        }

        private void zzH() {
            this.zzf &= -2;
            this.zzg = 1000;
        }

        private void zzI(zzaw r3) {
            r3.getClass();
            zzaw r0 = this.zzh;
            if (r0 != null) goto L5;
        L7:
            this.zzh = r3;
            this.zzf |= 2;
            return;
        L5:
            if (r0 == zzaw.zzg()) goto L7;
            zzaw.zza r1 = zzaw.zze(r0);
            r1.zzbj(r3);
            r3 = r1.zzbo();
            goto L7
        }

        private void zzJ(zzap r3) {
            r3.getClass();
            zzap r0 = this.zzi;
            if (r0 != null) goto L5;
        L7:
            this.zzi = r3;
            this.zzf |= 4;
            return;
        L5:
            if (r0 == zzap.zzf()) goto L7;
            zzap.zza r1 = zzap.zzd(r0);
            r1.zzbj(r3);
            r3 = r1.zzbo();
            goto L7
        }

        private void zzK(zzaw r1) {
            r1.getClass();
            this.zzh = r1;
            this.zzf |= 2;
        }

        private void zzL(zzap r1) {
            r1.getClass();
            this.zzi = r1;
            this.zzf |= 4;
        }

        private void zzM(zzq r1) {
            this.zzg = r1.zza();
            this.zzf |= 1;
        }

        public static zza zzd() {
            return zzd.zzaZ();
        }

        public static zza zze(zzbc r1) {
            return zzd.zzba(r1);
        }

        static /* synthetic */ zzbc zzf() {
            return zzd;
        }

        public static zzbc zzg() {
            return zzd;
        }

        public static zzbc zzh(InputStream r1) throws IOException {
            return (zzbc) zzhbo.zzbk(zzd, r1);
        }

        public static zzbc zzi(InputStream r1, zzhay r2) throws IOException {
            return (zzbc) zzhbo.zzbl(zzd, r1, r2);
        }

        public static zzbc zzj(zzhac r1) throws zzhcd {
            return (zzbc) zzhbo.zzbm(zzd, r1);
        }

        public static zzbc zzk(zzham r1) throws IOException {
            return (zzbc) zzhbo.zzbn(zzd, r1);
        }

        public static zzbc zzl(InputStream r1) throws IOException {
            return (zzbc) zzhbo.zzbo(zzd, r1);
        }

        public static zzbc zzm(ByteBuffer r1) throws zzhcd {
            return (zzbc) zzhbo.zzbp(zzd, r1);
        }

        public static zzbc zzq(byte[] r1) throws zzhcd {
            return (zzbc) zzhbo.zzbq(zzd, r1);
        }

        public static zzbc zzr(zzhac r1, zzhay r2) throws zzhcd {
            return (zzbc) zzhbo.zzbr(zzd, r1, r2);
        }

        public static zzbc zzs(zzham r1, zzhay r2) throws IOException {
            return (zzbc) zzhbo.zzbs(zzd, r1, r2);
        }

        public static zzbc zzt(InputStream r1, zzhay r2) throws IOException {
            return (zzbc) zzhbo.zzbu(zzd, r1, r2);
        }

        public static zzbc zzu(ByteBuffer r1, zzhay r2) throws zzhcd {
            return (zzbc) zzhbo.zzbv(zzd, r1, r2);
        }

        public static zzbc zzv(byte[] r1, zzhay r2) throws zzhcd {
            return (zzbc) zzhbo.zzbx(zzd, r1, r2);
        }

        public static zzhdm<zzbc> zzw() {
            return zzd.zzbM();
        }

        static /* synthetic */ void zzx(zzbc r0, zzq r1) {
            r0.zzM(r1);
        }

        static /* synthetic */ void zzy(zzbc r0) {
            r0.zzH();
        }

        static /* synthetic */ void zzz(zzbc r0, zzaw r1) {
            r0.zzK(r1);
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbd
        public zzq zza() {
            zzq r0 = zzq.zzb(this.zzg);
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzq.zzc;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbd
        public zzap zzb() {
            zzap r0 = this.zzi;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzap.zzf();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbd
        public zzaw zzc() {
            zzaw r0 = this.zzh;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzaw.zzg();
        }

        @Override // com.google.android.gms.internal.ads.zzhbo
        protected final Object zzde(zzhbn r2, Object r3, Object r4) {
            zzhbn r5 = zzhbn.zza;
            AnonymousClass1 r6 = null;
            switch(r2.ordinal()) {
                case 0: goto L29;
                case 1: goto L27;
                case 2: goto L26;
                case 3: goto L24;
                case 4: goto L22;
                case 5: goto L20;
                case 6: goto L6;
                default: goto L5;
            };
        L6:
            zzhdm<zzbc> r7 = zze;
            if (r7 == null) goto L9;
        L18:
            return r7;
        L9:
            monitor-enter(zzbc.class);
            r7 = zze;     // Catch: Throwable -> L15
            if (r7 != null) goto L13;
            r7 = new zzhbj(zzd);     // Catch: Throwable -> L15
            zze = r7;     // Catch: Throwable -> L15
        L13:
            monitor-exit(zzbc.class);     // Catch: Throwable -> L15
        L15:
            th = move-exception;
            throw th;
        L27:
            return null;
        L5:
            throw new UnsupportedOperationException();
        L20:
            return zzd;
        L22:
            return new zza(r6);
        L24:
            return new zzbc();
        L26:
            return zzhbo.zzbR(zzd, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zzf", "zzg", zzq.zze(), "zzh", "zzi"});
        L29:
            return (byte) 1;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbd
        public boolean zzn() {
            if ((this.zzf & 2) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbd
        public boolean zzo() {
            if ((this.zzf & 4) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbd
        public boolean zzp() {
            if ((this.zzf & 1) == 0) goto L5;
            return true;
        L5:
            return false;
        }
    }

    public interface zzbd extends zzhdf {
        zzq zza();

        zzap zzb();

        zzaw zzc();

        boolean zzn();

        boolean zzo();

        boolean zzp();
    }

    public final class zzbe extends zzhbo<zzbe, zza> implements zzbf {
        private static final zzbe zzg = null;
        private static volatile zzhdm<zzbe> zzh;
        private int zzi;
        private int zzj;
        private zzaw zzk;
        private int zzl;
        private int zzm;
        private int zzn;
        private long zzo;

        public final class zza extends zzhbi<zzbe, zza> implements zzbf {
            private zza() {
                super(zzbe.zzi());
            }

            /* synthetic */ zza(AnonymousClass1 r1) {
                this();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbf
            public int zza() {
                return ((zzbe) this.zza).zza();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbf
            public int zzb() {
                return ((zzbe) this.zza).zzb();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbf
            public int zzc() {
                return ((zzbe) this.zza).zzc();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbf
            public long zzd() {
                return ((zzbe) this.zza).zzd();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbf
            public zzq zze() {
                return ((zzbe) this.zza).zze();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbf
            public zzaw zzf() {
                return ((zzbe) this.zza).zzf();
            }

            public zza zzg() {
                zzbu();
                zzbe.zzP((zzbe) this.zza);
                return this;
            }

            public zza zzh() {
                zzbu();
                zzbe.zzH((zzbe) this.zza);
                return this;
            }

            public zza zzi() {
                zzbu();
                zzbe.zzE((zzbe) this.zza);
                return this;
            }

            public zza zzj() {
                zzbu();
                zzbe.zzN((zzbe) this.zza);
                return this;
            }

            public zza zzk() {
                zzbu();
                zzbe.zzJ((zzbe) this.zza);
                return this;
            }

            public zza zzl() {
                zzbu();
                zzbe.zzL((zzbe) this.zza);
                return this;
            }

            public zza zzm(zzaw r2) {
                zzbu();
                zzbe.zzG((zzbe) this.zza, r2);
                return this;
            }

            public zza zzn(long r2) {
                zzbu();
                zzbe.zzO((zzbe) this.zza, r2);
                return this;
            }

            public zza zzo(zzaw.zza r2) {
                zzbu();
                zzbe.zzF((zzbe) this.zza, r2.zzbn());
                return this;
            }

            public zza zzp(zzaw r2) {
                zzbu();
                zzbe.zzF((zzbe) this.zza, r2);
                return this;
            }

            public zza zzq(zzq r2) {
                zzbu();
                zzbe.zzD((zzbe) this.zza, r2);
                return this;
            }

            public zza zzr(int r2) {
                zzbu();
                zzbe.zzM((zzbe) this.zza, r2);
                return this;
            }

            public zza zzs(int r2) {
                zzbu();
                zzbe.zzI((zzbe) this.zza, r2);
                return this;
            }

            public zza zzt(int r2) {
                zzbu();
                zzbe.zzK((zzbe) this.zza, r2);
                return this;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbf
            public boolean zzu() {
                return ((zzbe) this.zza).zzu();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbf
            public boolean zzv() {
                return ((zzbe) this.zza).zzv();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbf
            public boolean zzw() {
                return ((zzbe) this.zza).zzw();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbf
            public boolean zzx() {
                return ((zzbe) this.zza).zzx();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbf
            public boolean zzy() {
                return ((zzbe) this.zza).zzy();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbf
            public boolean zzz() {
                return ((zzbe) this.zza).zzz();
            }
        }

        static {
            zzbe r0 = new zzbe();
            zzg = r0;
            zzhbo.zzca(zzbe.class, r0);
        }

        private zzbe() {
            this.zzj = 1000;
        }

        public static zzbe zzA(ByteBuffer r1, zzhay r2) throws zzhcd {
            return (zzbe) zzhbo.zzbv(zzg, r1, r2);
        }

        public static zzbe zzB(byte[] r1, zzhay r2) throws zzhcd {
            return (zzbe) zzhbo.zzbx(zzg, r1, r2);
        }

        public static zzhdm<zzbe> zzC() {
            return zzg.zzbM();
        }

        static /* synthetic */ void zzD(zzbe r0, zzq r1) {
            r0.zzZ(r1);
        }

        static /* synthetic */ void zzE(zzbe r0) {
            r0.zzS();
        }

        static /* synthetic */ void zzF(zzbe r0, zzaw r1) {
            r0.zzY(r1);
        }

        static /* synthetic */ void zzG(zzbe r0, zzaw r1) {
            r0.zzW(r1);
        }

        static /* synthetic */ void zzH(zzbe r0) {
            r0.zzR();
        }

        static /* synthetic */ void zzI(zzbe r0, int r1) {
            r0.zzab(r1);
        }

        static /* synthetic */ void zzJ(zzbe r0) {
            r0.zzU();
        }

        static /* synthetic */ void zzK(zzbe r0, int r1) {
            r0.zzac(r1);
        }

        static /* synthetic */ void zzL(zzbe r0) {
            r0.zzV();
        }

        static /* synthetic */ void zzM(zzbe r0, int r1) {
            r0.zzaa(r1);
        }

        static /* synthetic */ void zzN(zzbe r0) {
            r0.zzT();
        }

        static /* synthetic */ void zzO(zzbe r0, long r1) {
            r0.zzX(r1);
        }

        static /* synthetic */ void zzP(zzbe r0) {
            r0.zzQ();
        }

        private void zzQ() {
            this.zzi &= -33;
            this.zzo = 0;
        }

        private void zzR() {
            this.zzk = null;
            this.zzi &= -3;
        }

        private void zzS() {
            this.zzi &= -2;
            this.zzj = 1000;
        }

        private void zzT() {
            this.zzi &= -17;
            this.zzn = 0;
        }

        private void zzU() {
            this.zzi &= -5;
            this.zzl = 0;
        }

        private void zzV() {
            this.zzi &= -9;
            this.zzm = 0;
        }

        private void zzW(zzaw r3) {
            r3.getClass();
            zzaw r0 = this.zzk;
            if (r0 != null) goto L5;
        L7:
            this.zzk = r3;
            this.zzi |= 2;
            return;
        L5:
            if (r0 == zzaw.zzg()) goto L7;
            zzaw.zza r1 = zzaw.zze(r0);
            r1.zzbj(r3);
            r3 = r1.zzbo();
            goto L7
        }

        private void zzX(long r2) {
            this.zzi |= 32;
            this.zzo = r2;
        }

        private void zzY(zzaw r1) {
            r1.getClass();
            this.zzk = r1;
            this.zzi |= 2;
        }

        private void zzZ(zzq r1) {
            this.zzj = r1.zza();
            this.zzi |= 1;
        }

        private void zzaa(int r2) {
            this.zzi |= 16;
            this.zzn = r2;
        }

        private void zzab(int r2) {
            this.zzi |= 4;
            this.zzl = r2;
        }

        private void zzac(int r2) {
            this.zzi |= 8;
            this.zzm = r2;
        }

        public static zza zzg() {
            return zzg.zzaZ();
        }

        public static zza zzh(zzbe r1) {
            return zzg.zzba(r1);
        }

        static /* synthetic */ zzbe zzi() {
            return zzg;
        }

        public static zzbe zzj() {
            return zzg;
        }

        public static zzbe zzk(InputStream r1) throws IOException {
            return (zzbe) zzhbo.zzbk(zzg, r1);
        }

        public static zzbe zzl(InputStream r1, zzhay r2) throws IOException {
            return (zzbe) zzhbo.zzbl(zzg, r1, r2);
        }

        public static zzbe zzm(zzhac r1) throws zzhcd {
            return (zzbe) zzhbo.zzbm(zzg, r1);
        }

        public static zzbe zzn(zzham r1) throws IOException {
            return (zzbe) zzhbo.zzbn(zzg, r1);
        }

        public static zzbe zzo(InputStream r1) throws IOException {
            return (zzbe) zzhbo.zzbo(zzg, r1);
        }

        public static zzbe zzp(ByteBuffer r1) throws zzhcd {
            return (zzbe) zzhbo.zzbp(zzg, r1);
        }

        public static zzbe zzq(byte[] r1) throws zzhcd {
            return (zzbe) zzhbo.zzbq(zzg, r1);
        }

        public static zzbe zzr(zzhac r1, zzhay r2) throws zzhcd {
            return (zzbe) zzhbo.zzbr(zzg, r1, r2);
        }

        public static zzbe zzs(zzham r1, zzhay r2) throws IOException {
            return (zzbe) zzhbo.zzbs(zzg, r1, r2);
        }

        public static zzbe zzt(InputStream r1, zzhay r2) throws IOException {
            return (zzbe) zzhbo.zzbu(zzg, r1, r2);
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbf
        public int zza() {
            return this.zzn;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbf
        public int zzb() {
            return this.zzl;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbf
        public int zzc() {
            return this.zzm;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbf
        public long zzd() {
            return this.zzo;
        }

        @Override // com.google.android.gms.internal.ads.zzhbo
        protected final Object zzde(zzhbn r2, Object r3, Object r4) {
            zzhbn r5 = zzhbn.zza;
            AnonymousClass1 r6 = null;
            switch(r2.ordinal()) {
                case 0: goto L29;
                case 1: goto L27;
                case 2: goto L26;
                case 3: goto L24;
                case 4: goto L22;
                case 5: goto L20;
                case 6: goto L6;
                default: goto L5;
            };
        L6:
            zzhdm<zzbe> r7 = zzh;
            if (r7 == null) goto L9;
        L18:
            return r7;
        L9:
            monitor-enter(zzbe.class);
            r7 = zzh;     // Catch: Throwable -> L15
            if (r7 != null) goto L13;
            r7 = new zzhbj(zzg);     // Catch: Throwable -> L15
            zzh = r7;     // Catch: Throwable -> L15
        L13:
            monitor-exit(zzbe.class);     // Catch: Throwable -> L15
        L15:
            th = move-exception;
            throw th;
        L27:
            return null;
        L5:
            throw new UnsupportedOperationException();
        L20:
            return zzg;
        L22:
            return new zza(r6);
        L24:
            return new zzbe();
        L26:
            return zzhbo.zzbR(zzg, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004\u0006ဃ\u0005", new Object[]{"zzi", "zzj", zzq.zze(), "zzk", "zzl", "zzm", "zzn", "zzo"});
        L29:
            return (byte) 1;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbf
        public zzq zze() {
            zzq r0 = zzq.zzb(this.zzj);
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzq.zzc;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbf
        public zzaw zzf() {
            zzaw r0 = this.zzk;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzaw.zzg();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbf
        public boolean zzu() {
            if ((this.zzi & 32) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbf
        public boolean zzv() {
            if ((this.zzi & 2) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbf
        public boolean zzw() {
            if ((this.zzi & 1) == 0) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbf
        public boolean zzx() {
            if ((this.zzi & 16) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbf
        public boolean zzy() {
            if ((this.zzi & 4) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbf
        public boolean zzz() {
            if ((this.zzi & 8) == 0) goto L6;
            return true;
        L6:
            return false;
        }
    }

    public interface zzbf extends zzhdf {
        int zza();

        int zzb();

        int zzc();

        long zzd();

        zzq zze();

        zzaw zzf();

        boolean zzu();

        boolean zzv();

        boolean zzw();

        boolean zzx();

        boolean zzy();

        boolean zzz();
    }

    public final class zzbg extends zzhbo<zzbg, zza> implements zzbh {
        private static final zzbg zzd = null;
        private static volatile zzhdm<zzbg> zze;
        private int zzf;
        private int zzg;
        private zzaw zzh;
        private zzap zzi;

        public final class zza extends zzhbi<zzbg, zza> implements zzbh {
            private zza() {
                super(zzbg.zzf());
            }

            /* synthetic */ zza(AnonymousClass1 r1) {
                this();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbh
            public zzq zza() {
                return ((zzbg) this.zza).zza();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbh
            public zzap zzb() {
                return ((zzbg) this.zza).zzb();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbh
            public zzaw zzc() {
                return ((zzbg) this.zza).zzc();
            }

            public zza zzd() {
                zzbu();
                zzbg.zzB((zzbg) this.zza);
                return this;
            }

            public zza zze() {
                zzbu();
                zzbg.zzE((zzbg) this.zza);
                return this;
            }

            public zza zzf() {
                zzbu();
                zzbg.zzy((zzbg) this.zza);
                return this;
            }

            public zza zzg(zzaw r2) {
                zzbu();
                zzbg.zzA((zzbg) this.zza, r2);
                return this;
            }

            public zza zzh(zzap r2) {
                zzbu();
                zzbg.zzD((zzbg) this.zza, r2);
                return this;
            }

            public zza zzi(zzaw.zza r2) {
                zzbu();
                zzbg.zzz((zzbg) this.zza, r2.zzbn());
                return this;
            }

            public zza zzj(zzaw r2) {
                zzbu();
                zzbg.zzz((zzbg) this.zza, r2);
                return this;
            }

            public zza zzk(zzap.zza r2) {
                zzbu();
                zzbg.zzC((zzbg) this.zza, r2.zzbn());
                return this;
            }

            public zza zzl(zzap r2) {
                zzbu();
                zzbg.zzC((zzbg) this.zza, r2);
                return this;
            }

            public zza zzm(zzq r2) {
                zzbu();
                zzbg.zzx((zzbg) this.zza, r2);
                return this;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbh
            public boolean zzn() {
                return ((zzbg) this.zza).zzn();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbh
            public boolean zzo() {
                return ((zzbg) this.zza).zzo();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbh
            public boolean zzp() {
                return ((zzbg) this.zza).zzp();
            }
        }

        static {
            zzbg r0 = new zzbg();
            zzd = r0;
            zzhbo.zzca(zzbg.class, r0);
        }

        private zzbg() {
            this.zzg = 1000;
        }

        static /* synthetic */ void zzA(zzbg r0, zzaw r1) {
            r0.zzI(r1);
        }

        static /* synthetic */ void zzB(zzbg r0) {
            r0.zzF();
        }

        static /* synthetic */ void zzC(zzbg r0, zzap r1) {
            r0.zzL(r1);
        }

        static /* synthetic */ void zzD(zzbg r0, zzap r1) {
            r0.zzJ(r1);
        }

        static /* synthetic */ void zzE(zzbg r0) {
            r0.zzG();
        }

        private void zzF() {
            this.zzh = null;
            this.zzf &= -3;
        }

        private void zzG() {
            this.zzi = null;
            this.zzf &= -5;
        }

        private void zzH() {
            this.zzf &= -2;
            this.zzg = 1000;
        }

        private void zzI(zzaw r3) {
            r3.getClass();
            zzaw r0 = this.zzh;
            if (r0 != null) goto L5;
        L7:
            this.zzh = r3;
            this.zzf |= 2;
            return;
        L5:
            if (r0 == zzaw.zzg()) goto L7;
            zzaw.zza r1 = zzaw.zze(r0);
            r1.zzbj(r3);
            r3 = r1.zzbo();
            goto L7
        }

        private void zzJ(zzap r3) {
            r3.getClass();
            zzap r0 = this.zzi;
            if (r0 != null) goto L5;
        L7:
            this.zzi = r3;
            this.zzf |= 4;
            return;
        L5:
            if (r0 == zzap.zzf()) goto L7;
            zzap.zza r1 = zzap.zzd(r0);
            r1.zzbj(r3);
            r3 = r1.zzbo();
            goto L7
        }

        private void zzK(zzaw r1) {
            r1.getClass();
            this.zzh = r1;
            this.zzf |= 2;
        }

        private void zzL(zzap r1) {
            r1.getClass();
            this.zzi = r1;
            this.zzf |= 4;
        }

        private void zzM(zzq r1) {
            this.zzg = r1.zza();
            this.zzf |= 1;
        }

        public static zza zzd() {
            return zzd.zzaZ();
        }

        public static zza zze(zzbg r1) {
            return zzd.zzba(r1);
        }

        static /* synthetic */ zzbg zzf() {
            return zzd;
        }

        public static zzbg zzg() {
            return zzd;
        }

        public static zzbg zzh(InputStream r1) throws IOException {
            return (zzbg) zzhbo.zzbk(zzd, r1);
        }

        public static zzbg zzi(InputStream r1, zzhay r2) throws IOException {
            return (zzbg) zzhbo.zzbl(zzd, r1, r2);
        }

        public static zzbg zzj(zzhac r1) throws zzhcd {
            return (zzbg) zzhbo.zzbm(zzd, r1);
        }

        public static zzbg zzk(zzham r1) throws IOException {
            return (zzbg) zzhbo.zzbn(zzd, r1);
        }

        public static zzbg zzl(InputStream r1) throws IOException {
            return (zzbg) zzhbo.zzbo(zzd, r1);
        }

        public static zzbg zzm(ByteBuffer r1) throws zzhcd {
            return (zzbg) zzhbo.zzbp(zzd, r1);
        }

        public static zzbg zzq(byte[] r1) throws zzhcd {
            return (zzbg) zzhbo.zzbq(zzd, r1);
        }

        public static zzbg zzr(zzhac r1, zzhay r2) throws zzhcd {
            return (zzbg) zzhbo.zzbr(zzd, r1, r2);
        }

        public static zzbg zzs(zzham r1, zzhay r2) throws IOException {
            return (zzbg) zzhbo.zzbs(zzd, r1, r2);
        }

        public static zzbg zzt(InputStream r1, zzhay r2) throws IOException {
            return (zzbg) zzhbo.zzbu(zzd, r1, r2);
        }

        public static zzbg zzu(ByteBuffer r1, zzhay r2) throws zzhcd {
            return (zzbg) zzhbo.zzbv(zzd, r1, r2);
        }

        public static zzbg zzv(byte[] r1, zzhay r2) throws zzhcd {
            return (zzbg) zzhbo.zzbx(zzd, r1, r2);
        }

        public static zzhdm<zzbg> zzw() {
            return zzd.zzbM();
        }

        static /* synthetic */ void zzx(zzbg r0, zzq r1) {
            r0.zzM(r1);
        }

        static /* synthetic */ void zzy(zzbg r0) {
            r0.zzH();
        }

        static /* synthetic */ void zzz(zzbg r0, zzaw r1) {
            r0.zzK(r1);
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbh
        public zzq zza() {
            zzq r0 = zzq.zzb(this.zzg);
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzq.zzc;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbh
        public zzap zzb() {
            zzap r0 = this.zzi;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzap.zzf();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbh
        public zzaw zzc() {
            zzaw r0 = this.zzh;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzaw.zzg();
        }

        @Override // com.google.android.gms.internal.ads.zzhbo
        protected final Object zzde(zzhbn r2, Object r3, Object r4) {
            zzhbn r5 = zzhbn.zza;
            AnonymousClass1 r6 = null;
            switch(r2.ordinal()) {
                case 0: goto L29;
                case 1: goto L27;
                case 2: goto L26;
                case 3: goto L24;
                case 4: goto L22;
                case 5: goto L20;
                case 6: goto L6;
                default: goto L5;
            };
        L6:
            zzhdm<zzbg> r7 = zze;
            if (r7 == null) goto L9;
        L18:
            return r7;
        L9:
            monitor-enter(zzbg.class);
            r7 = zze;     // Catch: Throwable -> L15
            if (r7 != null) goto L13;
            r7 = new zzhbj(zzd);     // Catch: Throwable -> L15
            zze = r7;     // Catch: Throwable -> L15
        L13:
            monitor-exit(zzbg.class);     // Catch: Throwable -> L15
        L15:
            th = move-exception;
            throw th;
        L27:
            return null;
        L5:
            throw new UnsupportedOperationException();
        L20:
            return zzd;
        L22:
            return new zza(r6);
        L24:
            return new zzbg();
        L26:
            return zzhbo.zzbR(zzd, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zzf", "zzg", zzq.zze(), "zzh", "zzi"});
        L29:
            return (byte) 1;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbh
        public boolean zzn() {
            if ((this.zzf & 2) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbh
        public boolean zzo() {
            if ((this.zzf & 4) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbh
        public boolean zzp() {
            if ((this.zzf & 1) == 0) goto L5;
            return true;
        L5:
            return false;
        }
    }

    public interface zzbh extends zzhdf {
        zzq zza();

        zzap zzb();

        zzaw zzc();

        boolean zzn();

        boolean zzo();

        boolean zzp();
    }

    public interface zzbi extends zzhdf {
        int zza();

        boolean zzaA();

        boolean zzaB();

        zzau zzaf();

        zzay zzag();

        zzba zzah();

        zzbc zzai();

        zzbe zzaj();

        zzbg zzak();

        zzbj zzal();

        boolean zzam();

        boolean zzan();

        boolean zzao();

        boolean zzap();

        boolean zzaq();

        boolean zzar();

        boolean zzas();

        boolean zzat();

        boolean zzau();

        boolean zzav();

        boolean zzaw();

        boolean zzax();

        boolean zzay();

        boolean zzaz();

        int zzb();

        int zzc();

        int zzd();

        int zze();

        int zzf();

        int zzg();

        long zzh();

        zzap zzi();
    }

    public final class zzbj extends zzhbo<zzbj, zza> implements zzbk {
        private static final zzbj zzc = null;
        private static volatile zzhdm<zzbj> zzd;
        private int zze;
        private int zzf;
        private zzaw zzg;

        public final class zza extends zzhbi<zzbj, zza> implements zzbk {
            private zza() {
                super(zzbj.zze());
            }

            /* synthetic */ zza(AnonymousClass1 r1) {
                this();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbk
            public zzq zza() {
                return ((zzbj) this.zza).zza();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbk
            public zzaw zzb() {
                return ((zzbj) this.zza).zzb();
            }

            public zza zzc() {
                zzbu();
                zzbj.zzw((zzbj) this.zza);
                return this;
            }

            public zza zzd() {
                zzbu();
                zzbj.zzy((zzbj) this.zza);
                return this;
            }

            public zza zze(zzaw r2) {
                zzbu();
                zzbj.zzv((zzbj) this.zza, r2);
                return this;
            }

            public zza zzf(zzaw.zza r2) {
                zzbu();
                zzbj.zzz((zzbj) this.zza, r2.zzbn());
                return this;
            }

            public zza zzg(zzaw r2) {
                zzbu();
                zzbj.zzz((zzbj) this.zza, r2);
                return this;
            }

            public zza zzh(zzq r2) {
                zzbu();
                zzbj.zzx((zzbj) this.zza, r2);
                return this;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbk
            public boolean zzi() {
                return ((zzbj) this.zza).zzi();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbk
            public boolean zzj() {
                return ((zzbj) this.zza).zzj();
            }
        }

        static {
            zzbj r0 = new zzbj();
            zzc = r0;
            zzhbo.zzca(zzbj.class, r0);
        }

        private zzbj() {
            this.zzf = 1000;
        }

        private void zzA() {
            this.zzg = null;
            this.zze &= -3;
        }

        private void zzB() {
            this.zze &= -2;
            this.zzf = 1000;
        }

        private void zzC(zzaw r3) {
            r3.getClass();
            zzaw r0 = this.zzg;
            if (r0 != null) goto L5;
        L7:
            this.zzg = r3;
            this.zze |= 2;
            return;
        L5:
            if (r0 == zzaw.zzg()) goto L7;
            zzaw.zza r1 = zzaw.zze(r0);
            r1.zzbj(r3);
            r3 = r1.zzbo();
            goto L7
        }

        private void zzD(zzaw r1) {
            r1.getClass();
            this.zzg = r1;
            this.zze |= 2;
        }

        private void zzE(zzq r1) {
            this.zzf = r1.zza();
            this.zze |= 1;
        }

        public static zza zzc() {
            return zzc.zzaZ();
        }

        public static zza zzd(zzbj r1) {
            return zzc.zzba(r1);
        }

        static /* synthetic */ zzbj zze() {
            return zzc;
        }

        public static zzbj zzf() {
            return zzc;
        }

        public static zzbj zzg(InputStream r1) throws IOException {
            return (zzbj) zzhbo.zzbk(zzc, r1);
        }

        public static zzbj zzh(InputStream r1, zzhay r2) throws IOException {
            return (zzbj) zzhbo.zzbl(zzc, r1, r2);
        }

        public static zzbj zzk(zzhac r1) throws zzhcd {
            return (zzbj) zzhbo.zzbm(zzc, r1);
        }

        public static zzbj zzl(zzham r1) throws IOException {
            return (zzbj) zzhbo.zzbn(zzc, r1);
        }

        public static zzbj zzm(InputStream r1) throws IOException {
            return (zzbj) zzhbo.zzbo(zzc, r1);
        }

        public static zzbj zzn(ByteBuffer r1) throws zzhcd {
            return (zzbj) zzhbo.zzbp(zzc, r1);
        }

        public static zzbj zzo(byte[] r1) throws zzhcd {
            return (zzbj) zzhbo.zzbq(zzc, r1);
        }

        public static zzbj zzp(zzhac r1, zzhay r2) throws zzhcd {
            return (zzbj) zzhbo.zzbr(zzc, r1, r2);
        }

        public static zzbj zzq(zzham r1, zzhay r2) throws IOException {
            return (zzbj) zzhbo.zzbs(zzc, r1, r2);
        }

        public static zzbj zzr(InputStream r1, zzhay r2) throws IOException {
            return (zzbj) zzhbo.zzbu(zzc, r1, r2);
        }

        public static zzbj zzs(ByteBuffer r1, zzhay r2) throws zzhcd {
            return (zzbj) zzhbo.zzbv(zzc, r1, r2);
        }

        public static zzbj zzt(byte[] r1, zzhay r2) throws zzhcd {
            return (zzbj) zzhbo.zzbx(zzc, r1, r2);
        }

        public static zzhdm<zzbj> zzu() {
            return zzc.zzbM();
        }

        static /* synthetic */ void zzv(zzbj r0, zzaw r1) {
            r0.zzC(r1);
        }

        static /* synthetic */ void zzw(zzbj r0) {
            r0.zzA();
        }

        static /* synthetic */ void zzx(zzbj r0, zzq r1) {
            r0.zzE(r1);
        }

        static /* synthetic */ void zzy(zzbj r0) {
            r0.zzB();
        }

        static /* synthetic */ void zzz(zzbj r0, zzaw r1) {
            r0.zzD(r1);
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbk
        public zzq zza() {
            zzq r0 = zzq.zzb(this.zzf);
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzq.zzc;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbk
        public zzaw zzb() {
            zzaw r0 = this.zzg;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzaw.zzg();
        }

        @Override // com.google.android.gms.internal.ads.zzhbo
        protected final Object zzde(zzhbn r2, Object r3, Object r4) {
            zzhbn r5 = zzhbn.zza;
            AnonymousClass1 r6 = null;
            switch(r2.ordinal()) {
                case 0: goto L29;
                case 1: goto L27;
                case 2: goto L26;
                case 3: goto L24;
                case 4: goto L22;
                case 5: goto L20;
                case 6: goto L6;
                default: goto L5;
            };
        L6:
            zzhdm<zzbj> r7 = zzd;
            if (r7 == null) goto L9;
        L18:
            return r7;
        L9:
            monitor-enter(zzbj.class);
            r7 = zzd;     // Catch: Throwable -> L15
            if (r7 != null) goto L13;
            r7 = new zzhbj(zzc);     // Catch: Throwable -> L15
            zzd = r7;     // Catch: Throwable -> L15
        L13:
            monitor-exit(zzbj.class);     // Catch: Throwable -> L15
        L15:
            th = move-exception;
            throw th;
        L27:
            return null;
        L5:
            throw new UnsupportedOperationException();
        L20:
            return zzc;
        L22:
            return new zza(r6);
        L24:
            return new zzbj();
        L26:
            return zzhbo.zzbR(zzc, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001", new Object[]{"zze", "zzf", zzq.zze(), "zzg"});
        L29:
            return (byte) 1;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbk
        public boolean zzi() {
            if ((this.zze & 2) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbk
        public boolean zzj() {
            if ((this.zze & 1) == 0) goto L5;
            return true;
        L5:
            return false;
        }
    }

    public interface zzbk extends zzhdf {
        zzq zza();

        zzaw zzb();

        boolean zzi();

        boolean zzj();
    }

    public final class zzbl extends zzhbo<zzbl, zza> implements zzbm {
        private static final zzbl zzc = null;
        private static volatile zzhdm<zzbl> zzd;
        private int zze;
        private boolean zzf;
        private int zzg;

        public final class zza extends zzhbi<zzbl, zza> implements zzbm {
            private zza() {
                super(zzbl.zze());
            }

            /* synthetic */ zza(AnonymousClass1 r1) {
                this();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbm
            public int zza() {
                return ((zzbl) this.zza).zza();
            }

            public zza zzb() {
                zzbu();
                zzbl.zzx((zzbl) this.zza);
                return this;
            }

            public zza zzc() {
                zzbu();
                zzbl.zzz((zzbl) this.zza);
                return this;
            }

            public zza zzd(boolean r2) {
                zzbu();
                zzbl.zzw((zzbl) this.zza, r2);
                return this;
            }

            public zza zze(int r2) {
                zzbu();
                zzbl.zzy((zzbl) this.zza, r2);
                return this;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbm
            public boolean zzf() {
                return ((zzbl) this.zza).zzf();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbm
            public boolean zzg() {
                return ((zzbl) this.zza).zzg();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzbm
            public boolean zzh() {
                return ((zzbl) this.zza).zzh();
            }
        }

        static {
            zzbl r0 = new zzbl();
            zzc = r0;
            zzhbo.zzca(zzbl.class, r0);
        }

        private zzbl() {
        }

        private void zzA() {
            this.zze &= -2;
            this.zzf = false;
        }

        private void zzB() {
            this.zze &= -3;
            this.zzg = 0;
        }

        private void zzC(boolean r2) {
            this.zze |= 1;
            this.zzf = r2;
        }

        private void zzD(int r2) {
            this.zze |= 2;
            this.zzg = r2;
        }

        public static zza zzc() {
            return zzc.zzaZ();
        }

        public static zza zzd(zzbl r1) {
            return zzc.zzba(r1);
        }

        static /* synthetic */ zzbl zze() {
            return zzc;
        }

        public static zzbl zzi() {
            return zzc;
        }

        public static zzbl zzj(InputStream r1) throws IOException {
            return (zzbl) zzhbo.zzbk(zzc, r1);
        }

        public static zzbl zzk(InputStream r1, zzhay r2) throws IOException {
            return (zzbl) zzhbo.zzbl(zzc, r1, r2);
        }

        public static zzbl zzl(zzhac r1) throws zzhcd {
            return (zzbl) zzhbo.zzbm(zzc, r1);
        }

        public static zzbl zzm(zzham r1) throws IOException {
            return (zzbl) zzhbo.zzbn(zzc, r1);
        }

        public static zzbl zzn(InputStream r1) throws IOException {
            return (zzbl) zzhbo.zzbo(zzc, r1);
        }

        public static zzbl zzo(ByteBuffer r1) throws zzhcd {
            return (zzbl) zzhbo.zzbp(zzc, r1);
        }

        public static zzbl zzp(byte[] r1) throws zzhcd {
            return (zzbl) zzhbo.zzbq(zzc, r1);
        }

        public static zzbl zzq(zzhac r1, zzhay r2) throws zzhcd {
            return (zzbl) zzhbo.zzbr(zzc, r1, r2);
        }

        public static zzbl zzr(zzham r1, zzhay r2) throws IOException {
            return (zzbl) zzhbo.zzbs(zzc, r1, r2);
        }

        public static zzbl zzs(InputStream r1, zzhay r2) throws IOException {
            return (zzbl) zzhbo.zzbu(zzc, r1, r2);
        }

        public static zzbl zzt(ByteBuffer r1, zzhay r2) throws zzhcd {
            return (zzbl) zzhbo.zzbv(zzc, r1, r2);
        }

        public static zzbl zzu(byte[] r1, zzhay r2) throws zzhcd {
            return (zzbl) zzhbo.zzbx(zzc, r1, r2);
        }

        public static zzhdm<zzbl> zzv() {
            return zzc.zzbM();
        }

        static /* synthetic */ void zzw(zzbl r0, boolean r1) {
            r0.zzC(r1);
        }

        static /* synthetic */ void zzx(zzbl r0) {
            r0.zzA();
        }

        static /* synthetic */ void zzy(zzbl r0, int r1) {
            r0.zzD(r1);
        }

        static /* synthetic */ void zzz(zzbl r0) {
            r0.zzB();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbm
        public int zza() {
            return this.zzg;
        }

        @Override // com.google.android.gms.internal.ads.zzhbo
        protected final Object zzde(zzhbn r2, Object r3, Object r4) {
            zzhbn r5 = zzhbn.zza;
            AnonymousClass1 r6 = null;
            switch(r2.ordinal()) {
                case 0: goto L29;
                case 1: goto L27;
                case 2: goto L26;
                case 3: goto L24;
                case 4: goto L22;
                case 5: goto L20;
                case 6: goto L6;
                default: goto L5;
            };
        L6:
            zzhdm<zzbl> r7 = zzd;
            if (r7 == null) goto L9;
        L18:
            return r7;
        L9:
            monitor-enter(zzbl.class);
            r7 = zzd;     // Catch: Throwable -> L15
            if (r7 != null) goto L13;
            r7 = new zzhbj(zzc);     // Catch: Throwable -> L15
            zzd = r7;     // Catch: Throwable -> L15
        L13:
            monitor-exit(zzbl.class);     // Catch: Throwable -> L15
        L15:
            th = move-exception;
            throw th;
        L27:
            return null;
        L5:
            throw new UnsupportedOperationException();
        L20:
            return zzc;
        L22:
            return new zza(r6);
        L24:
            return new zzbl();
        L26:
            return zzhbo.zzbR(zzc, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002င\u0001", new Object[]{"zze", "zzf", "zzg"});
        L29:
            return (byte) 1;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbm
        public boolean zzf() {
            return this.zzf;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbm
        public boolean zzg() {
            if ((this.zze & 1) == 0) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzbm
        public boolean zzh() {
            if ((this.zze & 2) == 0) goto L6;
            return true;
        L6:
            return false;
        }
    }

    public interface zzbm extends zzhdf {
        int zza();

        boolean zzf();

        boolean zzg();

        boolean zzh();
    }

    public interface zzc extends zzhdf {
        int zza();

        zzb.zza zzb(int r1);

        List<zzb.zza> zzl();
    }

    public final class zzd extends zzhbo<zzd, zzb> implements zze {
        private static final zzd zzc = null;
        private static volatile zzhdm<zzd> zzd;
        private int zze;
        private int zzf;
        private zzal zzg;

        public final enum zza extends Enum<zza> implements zzhbs {
            public static final zza zza = null;
            public static final zza zzb = null;
            public static final zza zzc = null;
            public static final zza zzd = null;
            public static final zza zze = null;
            public static final zza zzf = null;
            public static final zza zzg = null;
            public static final zza zzh = null;
            public static final zza zzi = null;
            public static final zza zzj = null;
            public static final zza zzk = null;
            private static final zzhbt<zza> zzw = null;
            private static final /* synthetic */ zza[] zzx = null;
            private final int zzy;

            /* JADX INFO: renamed from: com.google.android.gms.internal.ads.zzbdv$zzd$zza$zza, reason: collision with other inner class name */
            final class C0356zza implements zzhbu {
                static final zzhbu zza = null;

                static {
                    zza = new C0356zza();
                }

                private C0356zza() {
                }

                @Override // com.google.android.gms.internal.ads.zzhbu
                public boolean zza(int r1) {
                    if (zza.zzb(r1) == null) goto L6;
                    return true;
                L6:
                    return false;
                }
            }

            static {
                zza = new zza("AD_FORMAT_TYPE_UNSPECIFIED", 0, 0);
                zzb = new zza("BANNER", 1, 1);
                zzc = new zza("INTERSTITIAL", 2, 2);
                zzd = new zza("NATIVE_EXPRESS", 3, 3);
                zze = new zza("NATIVE_CONTENT", 4, 4);
                zzf = new zza("NATIVE_APP_INSTALL", 5, 5);
                zzg = new zza("NATIVE_CUSTOM_TEMPLATE", 6, 6);
                zzh = new zza("DFP_BANNER", 7, 7);
                zzi = new zza("DFP_INTERSTITIAL", 8, 8);
                zzj = new zza("REWARD_BASED_VIDEO_AD", 9, 9);
                zzk = new zza("BANNER_SEARCH_ADS", 10, 10);
                zzx = zzf();
                zzw = new AnonymousClass1();
            }

            private zza(String r1, int r2, int r3) {
                super(r1, r2);
                this.zzy = r3;
            }

            public static zza[] values() {
                return (zza[]) zzx.clone();
            }

            public static zza zzb(int r0) {
                switch(r0) {
                    case 0: goto L26;
                    case 1: goto L24;
                    case 2: goto L22;
                    case 3: goto L20;
                    case 4: goto L18;
                    case 5: goto L16;
                    case 6: goto L14;
                    case 7: goto L12;
                    case 8: goto L10;
                    case 9: goto L8;
                    case 10: goto L6;
                    default: goto L3;
                };
            L3:
                return null;
            L6:
                return zzk;
            L8:
                return zzj;
            L10:
                return zzi;
            L12:
                return zzh;
            L14:
                return zzg;
            L16:
                return zzf;
            L18:
                return zze;
            L20:
                return zzd;
            L22:
                return zzc;
            L24:
                return zzb;
            L26:
                return zza;
            }

            public static zza zzc(String r1) {
                return (zza) Enum.valueOf(zza.class, r1);
            }

            public static zzhbt<zza> zzd() {
                return zzw;
            }

            public static zzhbu zze() {
                return C0356zza.zza;
            }

            private static /* synthetic */ zza[] zzf() {
                return new zza[]{zza, zzb, zzc, zzd, zze, zzf, zzg, zzh, zzi, zzj, zzk};
            }

            @Override // java.lang.Enum
            public final String toString() {
                return Integer.toString(zza());
            }

            @Override // com.google.android.gms.internal.ads.zzhbs
            public final int zza() {
                return this.zzy;
            }
        }

        public final class zzb extends zzhbi<zzd, zzb> implements zze {
            private zzb() {
                super(zzd.zze());
            }

            /* synthetic */ zzb(AnonymousClass1 r1) {
                this();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zze
            public zza zza() {
                return ((zzd) this.zza).zza();
            }

            public zzb zzb() {
                zzbu();
                zzd.zzA((zzd) this.zza);
                return this;
            }

            public zzb zzc() {
                zzbu();
                zzd.zzx((zzd) this.zza);
                return this;
            }

            public zzb zzd(zzal r2) {
                zzbu();
                zzd.zzz((zzd) this.zza, r2);
                return this;
            }

            public zzb zze(zzal.zza r2) {
                zzbu();
                zzd.zzy((zzd) this.zza, r2.zzbn());
                return this;
            }

            public zzb zzf(zzal r2) {
                zzbu();
                zzd.zzy((zzd) this.zza, r2);
                return this;
            }

            public zzb zzg(zza r2) {
                zzbu();
                zzd.zzw((zzd) this.zza, r2);
                return this;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zze
            public zzal zzh() {
                return ((zzd) this.zza).zzh();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zze
            public boolean zzi() {
                return ((zzd) this.zza).zzi();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zze
            public boolean zzj() {
                return ((zzd) this.zza).zzj();
            }
        }

        static {
            zzd r0 = new zzd();
            zzc = r0;
            zzhbo.zzca(zzd.class, r0);
        }

        private zzd() {
        }

        static /* synthetic */ void zzA(zzd r0) {
            r0.zzB();
        }

        private void zzB() {
            this.zzg = null;
            this.zze &= -3;
        }

        private void zzC() {
            this.zze &= -2;
            this.zzf = 0;
        }

        private void zzD(zzal r3) {
            r3.getClass();
            zzal r0 = this.zzg;
            if (r0 != null) goto L5;
        L7:
            this.zzg = r3;
            this.zze |= 2;
            return;
        L5:
            if (r0 == zzal.zzf()) goto L7;
            zzal.zza r1 = zzal.zzd(r0);
            r1.zzbj(r3);
            r3 = r1.zzbo();
            goto L7
        }

        private void zzE(zzal r1) {
            r1.getClass();
            this.zzg = r1;
            this.zze |= 2;
        }

        private void zzF(zza r1) {
            this.zzf = r1.zza();
            this.zze |= 1;
        }

        public static zzb zzc() {
            return zzc.zzaZ();
        }

        public static zzb zzd(zzd r1) {
            return zzc.zzba(r1);
        }

        static /* synthetic */ zzd zze() {
            return zzc;
        }

        public static zzd zzf() {
            return zzc;
        }

        public static zzd zzg(InputStream r1) throws IOException {
            return (zzd) zzhbo.zzbk(zzc, r1);
        }

        public static zzd zzk(InputStream r1, zzhay r2) throws IOException {
            return (zzd) zzhbo.zzbl(zzc, r1, r2);
        }

        public static zzd zzl(zzhac r1) throws zzhcd {
            return (zzd) zzhbo.zzbm(zzc, r1);
        }

        public static zzd zzm(zzham r1) throws IOException {
            return (zzd) zzhbo.zzbn(zzc, r1);
        }

        public static zzd zzn(InputStream r1) throws IOException {
            return (zzd) zzhbo.zzbo(zzc, r1);
        }

        public static zzd zzo(ByteBuffer r1) throws zzhcd {
            return (zzd) zzhbo.zzbp(zzc, r1);
        }

        public static zzd zzp(byte[] r1) throws zzhcd {
            return (zzd) zzhbo.zzbq(zzc, r1);
        }

        public static zzd zzq(zzhac r1, zzhay r2) throws zzhcd {
            return (zzd) zzhbo.zzbr(zzc, r1, r2);
        }

        public static zzd zzr(zzham r1, zzhay r2) throws IOException {
            return (zzd) zzhbo.zzbs(zzc, r1, r2);
        }

        public static zzd zzs(InputStream r1, zzhay r2) throws IOException {
            return (zzd) zzhbo.zzbu(zzc, r1, r2);
        }

        public static zzd zzt(ByteBuffer r1, zzhay r2) throws zzhcd {
            return (zzd) zzhbo.zzbv(zzc, r1, r2);
        }

        public static zzd zzu(byte[] r1, zzhay r2) throws zzhcd {
            return (zzd) zzhbo.zzbx(zzc, r1, r2);
        }

        public static zzhdm<zzd> zzv() {
            return zzc.zzbM();
        }

        static /* synthetic */ void zzw(zzd r0, zza r1) {
            r0.zzF(r1);
        }

        static /* synthetic */ void zzx(zzd r0) {
            r0.zzC();
        }

        static /* synthetic */ void zzy(zzd r0, zzal r1) {
            r0.zzE(r1);
        }

        static /* synthetic */ void zzz(zzd r0, zzal r1) {
            r0.zzD(r1);
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zze
        public zza zza() {
            zza r0 = zza.zzb(this.zzf);
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zza.zza;
        }

        @Override // com.google.android.gms.internal.ads.zzhbo
        protected final Object zzde(zzhbn r2, Object r3, Object r4) {
            zzhbn r5 = zzhbn.zza;
            AnonymousClass1 r6 = null;
            switch(r2.ordinal()) {
                case 0: goto L29;
                case 1: goto L27;
                case 2: goto L26;
                case 3: goto L24;
                case 4: goto L22;
                case 5: goto L20;
                case 6: goto L6;
                default: goto L5;
            };
        L6:
            zzhdm<zzd> r7 = zzd;
            if (r7 == null) goto L9;
        L18:
            return r7;
        L9:
            monitor-enter(zzd.class);
            r7 = zzd;     // Catch: Throwable -> L15
            if (r7 != null) goto L13;
            r7 = new zzhbj(zzc);     // Catch: Throwable -> L15
            zzd = r7;     // Catch: Throwable -> L15
        L13:
            monitor-exit(zzd.class);     // Catch: Throwable -> L15
        L15:
            th = move-exception;
            throw th;
        L27:
            return null;
        L5:
            throw new UnsupportedOperationException();
        L20:
            return zzc;
        L22:
            return new zzb(r6);
        L24:
            return new zzd();
        L26:
            return zzhbo.zzbR(zzc, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001", new Object[]{"zze", "zzf", zza.zze(), "zzg"});
        L29:
            return (byte) 1;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zze
        public zzal zzh() {
            zzal r0 = this.zzg;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzal.zzf();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zze
        public boolean zzi() {
            if ((this.zze & 2) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zze
        public boolean zzj() {
            if ((this.zze & 1) == 0) goto L5;
            return true;
        L5:
            return false;
        }
    }

    public interface zze extends zzhdf {
        zzd.zza zza();

        zzal zzh();

        boolean zzi();

        boolean zzj();
    }

    public interface zzf extends zzhdf {
        int zza();

        zzd zzab(int r1);

        zzg zzac();

        zzi zzad();

        zzk zzae();

        zzq zzaf();

        zzx zzag();

        zzz zzah();

        zzac zzai();

        zzah zzaj();

        zzat zzak(int r1);

        List<zzd> zzal();

        List<zzat> zzam();

        boolean zzan();

        boolean zzao();

        boolean zzap();

        boolean zzaq();

        boolean zzar();

        boolean zzas();

        boolean zzat();

        boolean zzau();

        boolean zzav();

        int zzb();

        zza.EnumC0351zza zzc();
    }

    public final class zzg extends zzhbo<zzg, zza> implements zzh {
        private static final zzg zzd = null;
        private static volatile zzhdm<zzg> zze;
        private int zzf;
        private String zzg;
        private zzhca<zzd> zzh;
        private int zzi;

        public final class zza extends zzhbi<zzg, zza> implements zzh {
            private zza() {
                super(zzg.zzf());
            }

            /* synthetic */ zza(AnonymousClass1 r1) {
                this();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzh
            public int zza() {
                return ((zzg) this.zza).zza();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzh
            public zzd zzb(int r2) {
                return ((zzg) this.zza).zzb(r2);
            }

            public zza zzc(Iterable<? extends zzd> r2) {
                zzbu();
                zzg.zzH((zzg) this.zza, r2);
                return this;
            }

            public zza zzd(zzd.zzb r2) {
                zzbu();
                zzg.zzF((zzg) this.zza, r2.zzbn());
                return this;
            }

            public zza zze(zzd r2) {
                zzbu();
                zzg.zzF((zzg) this.zza, r2);
                return this;
            }

            public zza zzf(int r2, zzd.zzb r3) {
                zzbu();
                zzg.zzG((zzg) this.zza, r2, r3.zzbn());
                return this;
            }

            public zza zzg(int r2, zzd r3) {
                zzbu();
                zzg.zzG((zzg) this.zza, r2, r3);
                return this;
            }

            public zza zzh() {
                zzbu();
                zzg.zzC((zzg) this.zza);
                return this;
            }

            public zza zzi() {
                zzbu();
                zzg.zzL((zzg) this.zza);
                return this;
            }

            public zza zzj() {
                zzbu();
                zzg.zzI((zzg) this.zza);
                return this;
            }

            public zza zzk(int r2) {
                zzbu();
                zzg.zzJ((zzg) this.zza, r2);
                return this;
            }

            public zza zzl(String r2) {
                zzbu();
                zzg.zzB((zzg) this.zza, r2);
                return this;
            }

            public zza zzm(zzhac r2) {
                zzbu();
                zzg.zzD((zzg) this.zza, r2);
                return this;
            }

            public zza zzn(zzq r2) {
                zzbu();
                zzg.zzK((zzg) this.zza, r2);
                return this;
            }

            public zza zzo(int r2, zzd.zzb r3) {
                zzbu();
                zzg.zzE((zzg) this.zza, r2, r3.zzbn());
                return this;
            }

            public zza zzp(int r2, zzd r3) {
                zzbu();
                zzg.zzE((zzg) this.zza, r2, r3);
                return this;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzh
            public zzq zzq() {
                return ((zzg) this.zza).zzq();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzh
            public zzhac zzr() {
                return ((zzg) this.zza).zzr();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzh
            public String zzs() {
                return ((zzg) this.zza).zzs();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzh
            public List<zzd> zzt() {
                return Collections.unmodifiableList(((zzg) this.zza).zzt());
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzh
            public boolean zzu() {
                return ((zzg) this.zza).zzu();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzh
            public boolean zzv() {
                return ((zzg) this.zza).zzv();
            }
        }

        static {
            zzg r0 = new zzg();
            zzd = r0;
            zzhbo.zzca(zzg.class, r0);
        }

        private zzg() {
            this.zzg = "";
            this.zzh = zzhbo.zzbK();
        }

        static /* synthetic */ void zzB(zzg r0, String r1) {
            r0.zzU(r1);
        }

        static /* synthetic */ void zzC(zzg r0) {
            r0.zzP();
        }

        static /* synthetic */ void zzD(zzg r0, zzhac r1) {
            r0.zzV(r1);
        }

        static /* synthetic */ void zzE(zzg r0, int r1, zzd r2) {
            r0.zzX(r1, r2);
        }

        static /* synthetic */ void zzF(zzg r0, zzd r1) {
            r0.zzN(r1);
        }

        static /* synthetic */ void zzG(zzg r0, int r1, zzd r2) {
            r0.zzO(r1, r2);
        }

        static /* synthetic */ void zzH(zzg r0, Iterable r1) {
            r0.zzM(r1);
        }

        static /* synthetic */ void zzI(zzg r0) {
            r0.zzR();
        }

        static /* synthetic */ void zzJ(zzg r0, int r1) {
            r0.zzT(r1);
        }

        static /* synthetic */ void zzK(zzg r0, zzq r1) {
            r0.zzW(r1);
        }

        static /* synthetic */ void zzL(zzg r0) {
            r0.zzQ();
        }

        private void zzM(Iterable<? extends zzd> r2) {
            zzS();
            zzgzi.zzaQ(r2, this.zzh);
        }

        private void zzN(zzd r2) {
            r2.getClass();
            zzS();
            this.zzh.add(r2);
        }

        private void zzO(int r2, zzd r3) {
            r3.getClass();
            zzS();
            this.zzh.add(r2, r3);
        }

        private void zzP() {
            this.zzf &= -2;
            this.zzg = zzg().zzs();
        }

        private void zzQ() {
            this.zzf &= -3;
            this.zzi = 0;
        }

        private void zzR() {
            this.zzh = zzhbo.zzbK();
        }

        private void zzS() {
            zzhca<zzd> r0 = this.zzh;
            if (r0.zzc() == true) goto L6;
            this.zzh = zzhbo.zzbL(r0);
            return;
        }

        private void zzT(int r2) {
            zzS();
            this.zzh.remove(r2);
        }

        private void zzU(String r2) {
            r2.getClass();
            this.zzf |= 1;
            this.zzg = r2;
        }

        private void zzV(zzhac r1) {
            this.zzg = r1.zzy();
            this.zzf |= 1;
        }

        private void zzW(zzq r1) {
            this.zzi = r1.zza();
            this.zzf |= 2;
        }

        private void zzX(int r2, zzd r3) {
            r3.getClass();
            zzS();
            this.zzh.set(r2, r3);
        }

        public static zza zzd() {
            return zzd.zzaZ();
        }

        public static zza zze(zzg r1) {
            return zzd.zzba(r1);
        }

        static /* synthetic */ zzg zzf() {
            return zzd;
        }

        public static zzg zzg() {
            return zzd;
        }

        public static zzg zzh(InputStream r1) throws IOException {
            return (zzg) zzhbo.zzbk(zzd, r1);
        }

        public static zzg zzi(InputStream r1, zzhay r2) throws IOException {
            return (zzg) zzhbo.zzbl(zzd, r1, r2);
        }

        public static zzg zzj(zzhac r1) throws zzhcd {
            return (zzg) zzhbo.zzbm(zzd, r1);
        }

        public static zzg zzk(zzham r1) throws IOException {
            return (zzg) zzhbo.zzbn(zzd, r1);
        }

        public static zzg zzl(InputStream r1) throws IOException {
            return (zzg) zzhbo.zzbo(zzd, r1);
        }

        public static zzg zzm(ByteBuffer r1) throws zzhcd {
            return (zzg) zzhbo.zzbp(zzd, r1);
        }

        public static zzg zzn(byte[] r1) throws zzhcd {
            return (zzg) zzhbo.zzbq(zzd, r1);
        }

        public static zzg zzo(zzhac r1, zzhay r2) throws zzhcd {
            return (zzg) zzhbo.zzbr(zzd, r1, r2);
        }

        public static zzg zzp(zzham r1, zzhay r2) throws IOException {
            return (zzg) zzhbo.zzbs(zzd, r1, r2);
        }

        public static zzg zzw(InputStream r1, zzhay r2) throws IOException {
            return (zzg) zzhbo.zzbu(zzd, r1, r2);
        }

        public static zzg zzx(ByteBuffer r1, zzhay r2) throws zzhcd {
            return (zzg) zzhbo.zzbv(zzd, r1, r2);
        }

        public static zzg zzy(byte[] r1, zzhay r2) throws zzhcd {
            return (zzg) zzhbo.zzbx(zzd, r1, r2);
        }

        public static zzhdm<zzg> zzz() {
            return zzd.zzbM();
        }

        public List<? extends zze> zzA() {
            return this.zzh;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzh
        public int zza() {
            return this.zzh.size();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzh
        public zzd zzb(int r2) {
            return this.zzh.get(r2);
        }

        public zze zzc(int r2) {
            return this.zzh.get(r2);
        }

        @Override // com.google.android.gms.internal.ads.zzhbo
        protected final Object zzde(zzhbn r2, Object r3, Object r4) {
            zzhbn r5 = zzhbn.zza;
            AnonymousClass1 r6 = null;
            switch(r2.ordinal()) {
                case 0: goto L29;
                case 1: goto L27;
                case 2: goto L26;
                case 3: goto L24;
                case 4: goto L22;
                case 5: goto L20;
                case 6: goto L6;
                default: goto L5;
            };
        L6:
            zzhdm<zzg> r7 = zze;
            if (r7 == null) goto L9;
        L18:
            return r7;
        L9:
            monitor-enter(zzg.class);
            r7 = zze;     // Catch: Throwable -> L15
            if (r7 != null) goto L13;
            r7 = new zzhbj(zzd);     // Catch: Throwable -> L15
            zze = r7;     // Catch: Throwable -> L15
        L13:
            monitor-exit(zzg.class);     // Catch: Throwable -> L15
        L15:
            th = move-exception;
            throw th;
        L27:
            return null;
        L5:
            throw new UnsupportedOperationException();
        L20:
            return zzd;
        L22:
            return new zza(r6);
        L24:
            return new zzg();
        L26:
            return zzhbo.zzbR(zzd, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b\u0003᠌\u0001", new Object[]{"zzf", "zzg", "zzh", zzd.class, "zzi", zzq.zze()});
        L29:
            return (byte) 1;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzh
        public zzq zzq() {
            zzq r0 = zzq.zzb(this.zzi);
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzq.zza;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzh
        public zzhac zzr() {
            return zzhac.zzw(this.zzg);
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzh
        public String zzs() {
            return this.zzg;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzh
        public List<zzd> zzt() {
            return this.zzh;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzh
        public boolean zzu() {
            if ((this.zzf & 1) == 0) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzh
        public boolean zzv() {
            if ((this.zzf & 2) == 0) goto L6;
            return true;
        L6:
            return false;
        }
    }

    public interface zzh extends zzhdf {
        int zza();

        zzd zzb(int r1);

        zzq zzq();

        zzhac zzr();

        String zzs();

        List<zzd> zzt();

        boolean zzu();

        boolean zzv();
    }

    public final class zzi extends zzhbo<zzi, zza> implements zzj {
        private static final zzi zzf = null;
        private static volatile zzhdm<zzi> zzg;
        private int zzh;
        private String zzi;
        private zzhca<zzd> zzj;
        private int zzk;
        private int zzl;
        private int zzm;

        public final class zza extends zzhbi<zzi, zza> implements zzj {
            private zza() {
                super(zzi.zzf());
            }

            /* synthetic */ zza(AnonymousClass1 r1) {
                this();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzj
            public boolean zzA() {
                return ((zzi) this.zza).zzA();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzj
            public boolean zzB() {
                return ((zzi) this.zza).zzB();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzj
            public boolean zzC() {
                return ((zzi) this.zza).zzC();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzj
            public boolean zzD() {
                return ((zzi) this.zza).zzD();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzj
            public int zza() {
                return ((zzi) this.zza).zza();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzj
            public zzd zzb(int r2) {
                return ((zzi) this.zza).zzb(r2);
            }

            public zza zzc(Iterable<? extends zzd> r2) {
                zzbu();
                zzi.zzL((zzi) this.zza, r2);
                return this;
            }

            public zza zzd(zzd.zzb r2) {
                zzbu();
                zzi.zzJ((zzi) this.zza, r2.zzbn());
                return this;
            }

            public zza zze(zzd r2) {
                zzbu();
                zzi.zzJ((zzi) this.zza, r2);
                return this;
            }

            public zza zzf(int r2, zzd.zzb r3) {
                zzbu();
                zzi.zzK((zzi) this.zza, r2, r3.zzbn());
                return this;
            }

            public zza zzg(int r2, zzd r3) {
                zzbu();
                zzi.zzK((zzi) this.zza, r2, r3);
                return this;
            }

            public zza zzh() {
                zzbu();
                zzi.zzT((zzi) this.zza);
                return this;
            }

            public zza zzi() {
                zzbu();
                zzi.zzG((zzi) this.zza);
                return this;
            }

            public zza zzj() {
                zzbu();
                zzi.zzR((zzi) this.zza);
                return this;
            }

            public zza zzk() {
                zzbu();
                zzi.zzP((zzi) this.zza);
                return this;
            }

            public zza zzl() {
                zzbu();
                zzi.zzM((zzi) this.zza);
                return this;
            }

            public zza zzm(int r2) {
                zzbu();
                zzi.zzN((zzi) this.zza, r2);
                return this;
            }

            public zza zzn(zzq r2) {
                zzbu();
                zzi.zzS((zzi) this.zza, r2);
                return this;
            }

            public zza zzo(String r2) {
                zzbu();
                zzi.zzF((zzi) this.zza, r2);
                return this;
            }

            public zza zzp(zzhac r2) {
                zzbu();
                zzi.zzH((zzi) this.zza, r2);
                return this;
            }

            public zza zzq(zzq r2) {
                zzbu();
                zzi.zzQ((zzi) this.zza, r2);
                return this;
            }

            public zza zzr(zzq r2) {
                zzbu();
                zzi.zzO((zzi) this.zza, r2);
                return this;
            }

            public zza zzs(int r2, zzd.zzb r3) {
                zzbu();
                zzi.zzI((zzi) this.zza, r2, r3.zzbn());
                return this;
            }

            public zza zzt(int r2, zzd r3) {
                zzbu();
                zzi.zzI((zzi) this.zza, r2, r3);
                return this;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzj
            public zzq zzu() {
                return ((zzi) this.zza).zzu();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzj
            public zzq zzv() {
                return ((zzi) this.zza).zzv();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzj
            public zzq zzw() {
                return ((zzi) this.zza).zzw();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzj
            public zzhac zzx() {
                return ((zzi) this.zza).zzx();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzj
            public String zzy() {
                return ((zzi) this.zza).zzy();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzj
            public List<zzd> zzz() {
                return Collections.unmodifiableList(((zzi) this.zza).zzz());
            }
        }

        static {
            zzi r0 = new zzi();
            zzf = r0;
            zzhbo.zzca(zzi.class, r0);
        }

        private zzi() {
            this.zzi = "";
            this.zzj = zzhbo.zzbK();
            this.zzk = 1000;
            this.zzl = 1000;
            this.zzm = 1000;
        }

        static /* synthetic */ void zzF(zzi r0, String r1) {
            r0.zzaf(r1);
        }

        static /* synthetic */ void zzG(zzi r0) {
            r0.zzY();
        }

        static /* synthetic */ void zzH(zzi r0, zzhac r1) {
            r0.zzag(r1);
        }

        static /* synthetic */ void zzI(zzi r0, int r1, zzd r2) {
            r0.zzaj(r1, r2);
        }

        static /* synthetic */ void zzJ(zzi r0, zzd r1) {
            r0.zzV(r1);
        }

        static /* synthetic */ void zzK(zzi r0, int r1, zzd r2) {
            r0.zzW(r1, r2);
        }

        static /* synthetic */ void zzL(zzi r0, Iterable r1) {
            r0.zzU(r1);
        }

        static /* synthetic */ void zzM(zzi r0) {
            r0.zzab();
        }

        static /* synthetic */ void zzN(zzi r0, int r1) {
            r0.zzad(r1);
        }

        static /* synthetic */ void zzO(zzi r0, zzq r1) {
            r0.zzai(r1);
        }

        static /* synthetic */ void zzP(zzi r0) {
            r0.zzaa();
        }

        static /* synthetic */ void zzQ(zzi r0, zzq r1) {
            r0.zzah(r1);
        }

        static /* synthetic */ void zzR(zzi r0) {
            r0.zzZ();
        }

        static /* synthetic */ void zzS(zzi r0, zzq r1) {
            r0.zzae(r1);
        }

        static /* synthetic */ void zzT(zzi r0) {
            r0.zzX();
        }

        private void zzU(Iterable<? extends zzd> r2) {
            zzac();
            zzgzi.zzaQ(r2, this.zzj);
        }

        private void zzV(zzd r2) {
            r2.getClass();
            zzac();
            this.zzj.add(r2);
        }

        private void zzW(int r2, zzd r3) {
            r3.getClass();
            zzac();
            this.zzj.add(r2, r3);
        }

        private void zzX() {
            this.zzh &= -9;
            this.zzm = 1000;
        }

        private void zzY() {
            this.zzh &= -2;
            this.zzi = zzg().zzy();
        }

        private void zzZ() {
            this.zzh &= -5;
            this.zzl = 1000;
        }

        private void zzaa() {
            this.zzh &= -3;
            this.zzk = 1000;
        }

        private void zzab() {
            this.zzj = zzhbo.zzbK();
        }

        private void zzac() {
            zzhca<zzd> r0 = this.zzj;
            if (r0.zzc() == true) goto L6;
            this.zzj = zzhbo.zzbL(r0);
            return;
        }

        private void zzad(int r2) {
            zzac();
            this.zzj.remove(r2);
        }

        private void zzae(zzq r1) {
            this.zzm = r1.zza();
            this.zzh |= 8;
        }

        private void zzaf(String r2) {
            r2.getClass();
            this.zzh |= 1;
            this.zzi = r2;
        }

        private void zzag(zzhac r1) {
            this.zzi = r1.zzy();
            this.zzh |= 1;
        }

        private void zzah(zzq r1) {
            this.zzl = r1.zza();
            this.zzh |= 4;
        }

        private void zzai(zzq r1) {
            this.zzk = r1.zza();
            this.zzh |= 2;
        }

        private void zzaj(int r2, zzd r3) {
            r3.getClass();
            zzac();
            this.zzj.set(r2, r3);
        }

        public static zza zzd() {
            return zzf.zzaZ();
        }

        public static zza zze(zzi r1) {
            return zzf.zzba(r1);
        }

        static /* synthetic */ zzi zzf() {
            return zzf;
        }

        public static zzi zzg() {
            return zzf;
        }

        public static zzi zzh(InputStream r1) throws IOException {
            return (zzi) zzhbo.zzbk(zzf, r1);
        }

        public static zzi zzi(InputStream r1, zzhay r2) throws IOException {
            return (zzi) zzhbo.zzbl(zzf, r1, r2);
        }

        public static zzi zzj(zzhac r1) throws zzhcd {
            return (zzi) zzhbo.zzbm(zzf, r1);
        }

        public static zzi zzk(zzham r1) throws IOException {
            return (zzi) zzhbo.zzbn(zzf, r1);
        }

        public static zzi zzl(InputStream r1) throws IOException {
            return (zzi) zzhbo.zzbo(zzf, r1);
        }

        public static zzi zzm(ByteBuffer r1) throws zzhcd {
            return (zzi) zzhbo.zzbp(zzf, r1);
        }

        public static zzi zzn(byte[] r1) throws zzhcd {
            return (zzi) zzhbo.zzbq(zzf, r1);
        }

        public static zzi zzo(zzhac r1, zzhay r2) throws zzhcd {
            return (zzi) zzhbo.zzbr(zzf, r1, r2);
        }

        public static zzi zzp(zzham r1, zzhay r2) throws IOException {
            return (zzi) zzhbo.zzbs(zzf, r1, r2);
        }

        public static zzi zzq(InputStream r1, zzhay r2) throws IOException {
            return (zzi) zzhbo.zzbu(zzf, r1, r2);
        }

        public static zzi zzr(ByteBuffer r1, zzhay r2) throws zzhcd {
            return (zzi) zzhbo.zzbv(zzf, r1, r2);
        }

        public static zzi zzs(byte[] r1, zzhay r2) throws zzhcd {
            return (zzi) zzhbo.zzbx(zzf, r1, r2);
        }

        public static zzhdm<zzi> zzt() {
            return zzf.zzbM();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzj
        public boolean zzA() {
            if ((this.zzh & 8) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzj
        public boolean zzB() {
            if ((this.zzh & 1) == 0) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzj
        public boolean zzC() {
            if ((this.zzh & 4) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzj
        public boolean zzD() {
            if ((this.zzh & 2) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        public List<? extends zze> zzE() {
            return this.zzj;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzj
        public int zza() {
            return this.zzj.size();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzj
        public zzd zzb(int r2) {
            return this.zzj.get(r2);
        }

        public zze zzc(int r2) {
            return this.zzj.get(r2);
        }

        @Override // com.google.android.gms.internal.ads.zzhbo
        protected final Object zzde(zzhbn r2, Object r3, Object r4) {
            zzhbn r5 = zzhbn.zza;
            AnonymousClass1 r6 = null;
            switch(r2.ordinal()) {
                case 0: goto L29;
                case 1: goto L27;
                case 2: goto L26;
                case 3: goto L24;
                case 4: goto L22;
                case 5: goto L20;
                case 6: goto L6;
                default: goto L5;
            };
        L6:
            zzhdm<zzi> r7 = zzg;
            if (r7 == null) goto L9;
        L18:
            return r7;
        L9:
            monitor-enter(zzi.class);
            r7 = zzg;     // Catch: Throwable -> L15
            if (r7 != null) goto L13;
            r7 = new zzhbj(zzf);     // Catch: Throwable -> L15
            zzg = r7;     // Catch: Throwable -> L15
        L13:
            monitor-exit(zzi.class);     // Catch: Throwable -> L15
        L15:
            th = move-exception;
            throw th;
        L27:
            return null;
        L5:
            throw new UnsupportedOperationException();
        L20:
            return zzf;
        L22:
            return new zza(r6);
        L24:
            return new zzi();
        L26:
            return zzhbo.zzbR(zzf, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b\u0003᠌\u0001\u0004᠌\u0002\u0005᠌\u0003", new Object[]{"zzh", "zzi", "zzj", zzd.class, "zzk", zzq.zze(), "zzl", zzq.zze(), "zzm", zzq.zze()});
        L29:
            return (byte) 1;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzj
        public zzq zzu() {
            zzq r0 = zzq.zzb(this.zzm);
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzq.zzc;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzj
        public zzq zzv() {
            zzq r0 = zzq.zzb(this.zzl);
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzq.zzc;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzj
        public zzq zzw() {
            zzq r0 = zzq.zzb(this.zzk);
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzq.zzc;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzj
        public zzhac zzx() {
            return zzhac.zzw(this.zzi);
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzj
        public String zzy() {
            return this.zzi;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzj
        public List<zzd> zzz() {
            return this.zzj;
        }
    }

    public interface zzj extends zzhdf {
        boolean zzA();

        boolean zzB();

        boolean zzC();

        boolean zzD();

        int zza();

        zzd zzb(int r1);

        zzq zzu();

        zzq zzv();

        zzq zzw();

        zzhac zzx();

        String zzy();

        List<zzd> zzz();
    }

    public final class zzk extends zzhbo<zzk, zza> implements zzl {
        private static final zzk zzg = null;
        private static volatile zzhdm<zzk> zzh;
        private int zzi;
        private int zzj;
        private zzap zzk;
        private zzap zzl;
        private zzap zzm;
        private zzhca<zzap> zzn;
        private int zzo;

        public final class zza extends zzhbi<zzk, zza> implements zzl {
            private zza() {
                super(zzk.zzf());
            }

            /* synthetic */ zza(AnonymousClass1 r1) {
                this();
            }

            public zza zzA(zzap r2) {
                zzbu();
                zzk.zzO((zzk) this.zza, r2);
                return this;
            }

            public zza zzB(int r2) {
                zzbu();
                zzk.zzX((zzk) this.zza, r2);
                return this;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzl
            public zzap zzC() {
                return ((zzk) this.zza).zzC();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzl
            public zzap zzD() {
                return ((zzk) this.zza).zzD();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzl
            public zzap zzE(int r2) {
                return ((zzk) this.zza).zzE(r2);
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzl
            public zzap zzF() {
                return ((zzk) this.zza).zzF();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzl
            public List<zzap> zzG() {
                return Collections.unmodifiableList(((zzk) this.zza).zzG());
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzl
            public boolean zzH() {
                return ((zzk) this.zza).zzH();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzl
            public boolean zzI() {
                return ((zzk) this.zza).zzI();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzl
            public boolean zzJ() {
                return ((zzk) this.zza).zzJ();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzl
            public boolean zzK() {
                return ((zzk) this.zza).zzK();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzl
            public boolean zzL() {
                return ((zzk) this.zza).zzL();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzl
            public int zza() {
                return ((zzk) this.zza).zza();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzl
            public int zzb() {
                return ((zzk) this.zza).zzb();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzl
            public int zzc() {
                return ((zzk) this.zza).zzc();
            }

            public zza zzd(zzap.zza r2) {
                zzbu();
                zzk.zzS((zzk) this.zza, r2.zzbn());
                return this;
            }

            public zza zze(zzap r2) {
                zzbu();
                zzk.zzS((zzk) this.zza, r2);
                return this;
            }

            public zza zzf(int r2, zzap.zza r3) {
                zzbu();
                zzk.zzT((zzk) this.zza, r2, r3.zzbn());
                return this;
            }

            public zza zzg(int r2, zzap r3) {
                zzbu();
                zzk.zzT((zzk) this.zza, r2, r3);
                return this;
            }

            public zza zzh(Iterable<? extends zzap> r2) {
                zzbu();
                zzk.zzU((zzk) this.zza, r2);
                return this;
            }

            public zza zzi() {
                zzbu();
                zzk.zzx((zzk) this.zza);
                return this;
            }

            public zza zzj() {
                zzbu();
                zzk.zzN((zzk) this.zza);
                return this;
            }

            public zza zzk() {
                zzbu();
                zzk.zzA((zzk) this.zza);
                return this;
            }

            public zza zzl() {
                zzbu();
                zzk.zzV((zzk) this.zza);
                return this;
            }

            public zza zzm() {
                zzbu();
                zzk.zzQ((zzk) this.zza);
                return this;
            }

            public zza zzn() {
                zzbu();
                zzk.zzY((zzk) this.zza);
                return this;
            }

            public zza zzo(zzap r2) {
                zzbu();
                zzk.zzM((zzk) this.zza, r2);
                return this;
            }

            public zza zzp(zzap r2) {
                zzbu();
                zzk.zzz((zzk) this.zza, r2);
                return this;
            }

            public zza zzq(zzap r2) {
                zzbu();
                zzk.zzP((zzk) this.zza, r2);
                return this;
            }

            public zza zzr(int r2) {
                zzbu();
                zzk.zzW((zzk) this.zza, r2);
                return this;
            }

            public zza zzs(int r2) {
                zzbu();
                zzk.zzw((zzk) this.zza, r2);
                return this;
            }

            public zza zzt(zzap.zza r2) {
                zzbu();
                zzk.zzB((zzk) this.zza, r2.zzbn());
                return this;
            }

            public zza zzu(zzap r2) {
                zzbu();
                zzk.zzB((zzk) this.zza, r2);
                return this;
            }

            public zza zzv(zzap.zza r2) {
                zzbu();
                zzk.zzy((zzk) this.zza, r2.zzbn());
                return this;
            }

            public zza zzw(zzap r2) {
                zzbu();
                zzk.zzy((zzk) this.zza, r2);
                return this;
            }

            public zza zzx(int r2, zzap.zza r3) {
                zzbu();
                zzk.zzR((zzk) this.zza, r2, r3.zzbn());
                return this;
            }

            public zza zzy(int r2, zzap r3) {
                zzbu();
                zzk.zzR((zzk) this.zza, r2, r3);
                return this;
            }

            public zza zzz(zzap.zza r2) {
                zzbu();
                zzk.zzO((zzk) this.zza, r2.zzbn());
                return this;
            }
        }

        static {
            zzk r0 = new zzk();
            zzg = r0;
            zzhbo.zzca(zzk.class, r0);
        }

        private zzk() {
            this.zzn = zzhbo.zzbK();
        }

        static /* synthetic */ void zzA(zzk r0) {
            r0.zzae();
        }

        static /* synthetic */ void zzB(zzk r0, zzap r1) {
            r0.zzao(r1);
        }

        static /* synthetic */ void zzM(zzk r0, zzap r1) {
            r0.zzaj(r1);
        }

        static /* synthetic */ void zzN(zzk r0) {
            r0.zzad();
        }

        static /* synthetic */ void zzO(zzk r0, zzap r1) {
            r0.zzar(r1);
        }

        static /* synthetic */ void zzP(zzk r0, zzap r1) {
            r0.zzal(r1);
        }

        static /* synthetic */ void zzQ(zzk r0) {
            r0.zzag();
        }

        static /* synthetic */ void zzR(zzk r0, int r1, zzap r2) {
            r0.zzaq(r1, r2);
        }

        static /* synthetic */ void zzS(zzk r0, zzap r1) {
            r0.zzZ(r1);
        }

        static /* synthetic */ void zzT(zzk r0, int r1, zzap r2) {
            r0.zzaa(r1, r2);
        }

        static /* synthetic */ void zzU(zzk r0, Iterable r1) {
            r0.zzab(r1);
        }

        static /* synthetic */ void zzV(zzk r0) {
            r0.zzaf();
        }

        static /* synthetic */ void zzW(zzk r0, int r1) {
            r0.zzam(r1);
        }

        static /* synthetic */ void zzX(zzk r0, int r1) {
            r0.zzas(r1);
        }

        static /* synthetic */ void zzY(zzk r0) {
            r0.zzah();
        }

        private void zzZ(zzap r2) {
            r2.getClass();
            zzai();
            this.zzn.add(r2);
        }

        private void zzaa(int r2, zzap r3) {
            r3.getClass();
            zzai();
            this.zzn.add(r2, r3);
        }

        private void zzab(Iterable<? extends zzap> r2) {
            zzai();
            zzgzi.zzaQ(r2, this.zzn);
        }

        private void zzac() {
            this.zzi &= -2;
            this.zzj = 0;
        }

        private void zzad() {
            this.zzl = null;
            this.zzi &= -5;
        }

        private void zzae() {
            this.zzk = null;
            this.zzi &= -3;
        }

        private void zzaf() {
            this.zzn = zzhbo.zzbK();
        }

        private void zzag() {
            this.zzm = null;
            this.zzi &= -9;
        }

        private void zzah() {
            this.zzi &= -17;
            this.zzo = 0;
        }

        private void zzai() {
            zzhca<zzap> r0 = this.zzn;
            if (r0.zzc() == true) goto L6;
            this.zzn = zzhbo.zzbL(r0);
            return;
        }

        private void zzaj(zzap r3) {
            r3.getClass();
            zzap r0 = this.zzl;
            if (r0 != null) goto L5;
        L7:
            this.zzl = r3;
            this.zzi |= 4;
            return;
        L5:
            if (r0 == zzap.zzf()) goto L7;
            zzap.zza r1 = zzap.zzd(r0);
            r1.zzbj(r3);
            r3 = r1.zzbo();
            goto L7
        }

        private void zzak(zzap r3) {
            r3.getClass();
            zzap r0 = this.zzk;
            if (r0 != null) goto L5;
        L7:
            this.zzk = r3;
            this.zzi |= 2;
            return;
        L5:
            if (r0 == zzap.zzf()) goto L7;
            zzap.zza r1 = zzap.zzd(r0);
            r1.zzbj(r3);
            r3 = r1.zzbo();
            goto L7
        }

        private void zzal(zzap r3) {
            r3.getClass();
            zzap r0 = this.zzm;
            if (r0 != null) goto L5;
        L7:
            this.zzm = r3;
            this.zzi |= 8;
            return;
        L5:
            if (r0 == zzap.zzf()) goto L7;
            zzap.zza r1 = zzap.zzd(r0);
            r1.zzbj(r3);
            r3 = r1.zzbo();
            goto L7
        }

        private void zzam(int r2) {
            zzai();
            this.zzn.remove(r2);
        }

        private void zzan(int r2) {
            this.zzi |= 1;
            this.zzj = r2;
        }

        private void zzao(zzap r1) {
            r1.getClass();
            this.zzl = r1;
            this.zzi |= 4;
        }

        private void zzap(zzap r1) {
            r1.getClass();
            this.zzk = r1;
            this.zzi |= 2;
        }

        private void zzaq(int r2, zzap r3) {
            r3.getClass();
            zzai();
            this.zzn.set(r2, r3);
        }

        private void zzar(zzap r1) {
            r1.getClass();
            this.zzm = r1;
            this.zzi |= 8;
        }

        private void zzas(int r2) {
            this.zzi |= 16;
            this.zzo = r2;
        }

        public static zza zzd() {
            return zzg.zzaZ();
        }

        public static zza zze(zzk r1) {
            return zzg.zzba(r1);
        }

        static /* synthetic */ zzk zzf() {
            return zzg;
        }

        public static zzk zzg() {
            return zzg;
        }

        public static zzk zzh(InputStream r1) throws IOException {
            return (zzk) zzhbo.zzbk(zzg, r1);
        }

        public static zzk zzi(InputStream r1, zzhay r2) throws IOException {
            return (zzk) zzhbo.zzbl(zzg, r1, r2);
        }

        public static zzk zzj(zzhac r1) throws zzhcd {
            return (zzk) zzhbo.zzbm(zzg, r1);
        }

        public static zzk zzk(zzham r1) throws IOException {
            return (zzk) zzhbo.zzbn(zzg, r1);
        }

        public static zzk zzl(InputStream r1) throws IOException {
            return (zzk) zzhbo.zzbo(zzg, r1);
        }

        public static zzk zzm(ByteBuffer r1) throws zzhcd {
            return (zzk) zzhbo.zzbp(zzg, r1);
        }

        public static zzk zzn(byte[] r1) throws zzhcd {
            return (zzk) zzhbo.zzbq(zzg, r1);
        }

        public static zzk zzo(zzhac r1, zzhay r2) throws zzhcd {
            return (zzk) zzhbo.zzbr(zzg, r1, r2);
        }

        public static zzk zzp(zzham r1, zzhay r2) throws IOException {
            return (zzk) zzhbo.zzbs(zzg, r1, r2);
        }

        public static zzk zzq(InputStream r1, zzhay r2) throws IOException {
            return (zzk) zzhbo.zzbu(zzg, r1, r2);
        }

        public static zzk zzr(ByteBuffer r1, zzhay r2) throws zzhcd {
            return (zzk) zzhbo.zzbv(zzg, r1, r2);
        }

        public static zzk zzs(byte[] r1, zzhay r2) throws zzhcd {
            return (zzk) zzhbo.zzbx(zzg, r1, r2);
        }

        public static zzhdm<zzk> zzu() {
            return zzg.zzbM();
        }

        static /* synthetic */ void zzw(zzk r0, int r1) {
            r0.zzan(r1);
        }

        static /* synthetic */ void zzx(zzk r0) {
            r0.zzac();
        }

        static /* synthetic */ void zzy(zzk r0, zzap r1) {
            r0.zzap(r1);
        }

        static /* synthetic */ void zzz(zzk r0, zzap r1) {
            r0.zzak(r1);
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzl
        public zzap zzC() {
            zzap r0 = this.zzl;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzap.zzf();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzl
        public zzap zzD() {
            zzap r0 = this.zzk;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzap.zzf();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzl
        public zzap zzE(int r2) {
            return this.zzn.get(r2);
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzl
        public zzap zzF() {
            zzap r0 = this.zzm;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzap.zzf();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzl
        public List<zzap> zzG() {
            return this.zzn;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzl
        public boolean zzH() {
            if ((this.zzi & 1) == 0) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzl
        public boolean zzI() {
            if ((this.zzi & 4) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzl
        public boolean zzJ() {
            if ((this.zzi & 2) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzl
        public boolean zzK() {
            if ((this.zzi & 8) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzl
        public boolean zzL() {
            if ((this.zzi & 16) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzl
        public int zza() {
            return this.zzj;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzl
        public int zzb() {
            return this.zzn.size();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzl
        public int zzc() {
            return this.zzo;
        }

        @Override // com.google.android.gms.internal.ads.zzhbo
        protected final Object zzde(zzhbn r2, Object r3, Object r4) {
            zzhbn r5 = zzhbn.zza;
            AnonymousClass1 r6 = null;
            switch(r2.ordinal()) {
                case 0: goto L29;
                case 1: goto L27;
                case 2: goto L26;
                case 3: goto L24;
                case 4: goto L22;
                case 5: goto L20;
                case 6: goto L6;
                default: goto L5;
            };
        L6:
            zzhdm<zzk> r7 = zzh;
            if (r7 == null) goto L9;
        L18:
            return r7;
        L9:
            monitor-enter(zzk.class);
            r7 = zzh;     // Catch: Throwable -> L15
            if (r7 != null) goto L13;
            r7 = new zzhbj(zzg);     // Catch: Throwable -> L15
            zzh = r7;     // Catch: Throwable -> L15
        L13:
            monitor-exit(zzk.class);     // Catch: Throwable -> L15
        L15:
            th = move-exception;
            throw th;
        L27:
            return null;
        L5:
            throw new UnsupportedOperationException();
        L20:
            return zzg;
        L22:
            return new zza(r6);
        L24:
            return new zzk();
        L26:
            return zzhbo.zzbR(zzg, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001င\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003\u0005\u001b\u0006င\u0004", new Object[]{"zzi", "zzj", "zzk", "zzl", "zzm", "zzn", zzap.class, "zzo"});
        L29:
            return (byte) 1;
        }

        public zzaq zzt(int r2) {
            return this.zzn.get(r2);
        }

        public List<? extends zzaq> zzv() {
            return this.zzn;
        }
    }

    public interface zzl extends zzhdf {
        zzap zzC();

        zzap zzD();

        zzap zzE(int r1);

        zzap zzF();

        List<zzap> zzG();

        boolean zzH();

        boolean zzI();

        boolean zzJ();

        boolean zzK();

        boolean zzL();

        int zza();

        int zzb();

        int zzc();
    }

    public final class zzm extends zzhbo<zzm, zza> implements zzn {
        private static final zzm zzi = null;
        private static volatile zzhdm<zzm> zzj;
        private int zzk;
        private String zzl;
        private zzap zzm;
        private int zzn;
        private zzar zzo;
        private int zzp;
        private int zzu;
        private int zzv;
        private int zzw;

        public final class zza extends zzhbi<zzm, zza> implements zzn {
            private zza() {
                super(zzm.zze());
            }

            /* synthetic */ zza(AnonymousClass1 r1) {
                this();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzn
            public zzap zzA() {
                return ((zzm) this.zza).zzA();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzn
            public zzar zzB() {
                return ((zzm) this.zza).zzB();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzn
            public zzhac zzC() {
                return ((zzm) this.zza).zzC();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzn
            public String zzD() {
                return ((zzm) this.zza).zzD();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzn
            public boolean zzE() {
                return ((zzm) this.zza).zzE();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzn
            public boolean zzF() {
                return ((zzm) this.zza).zzF();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzn
            public boolean zzG() {
                return ((zzm) this.zza).zzG();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzn
            public boolean zzH() {
                return ((zzm) this.zza).zzH();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzn
            public boolean zzI() {
                return ((zzm) this.zza).zzI();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzn
            public boolean zzJ() {
                return ((zzm) this.zza).zzJ();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzn
            public boolean zzK() {
                return ((zzm) this.zza).zzK();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzn
            public boolean zzL() {
                return ((zzm) this.zza).zzL();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzn
            public int zza() {
                return ((zzm) this.zza).zza();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzn
            public int zzb() {
                return ((zzm) this.zza).zzb();
            }

            public zza zzc() {
                zzbu();
                zzm.zzu((zzm) this.zza);
                return this;
            }

            public zza zzd() {
                zzbu();
                zzm.zzW((zzm) this.zza);
                return this;
            }

            public zza zze() {
                zzbu();
                zzm.zzY((zzm) this.zza);
                return this;
            }

            public zza zzf() {
                zzbu();
                zzm.zzaa((zzm) this.zza);
                return this;
            }

            public zza zzg() {
                zzbu();
                zzm.zzN((zzm) this.zza);
                return this;
            }

            public zza zzh() {
                zzbu();
                zzm.zzU((zzm) this.zza);
                return this;
            }

            public zza zzi() {
                zzbu();
                zzm.zzP((zzm) this.zza);
                return this;
            }

            public zza zzj() {
                zzbu();
                zzm.zzS((zzm) this.zza);
                return this;
            }

            public zza zzk(zzap r2) {
                zzbu();
                zzm.zzM((zzm) this.zza, r2);
                return this;
            }

            public zza zzl(zzar r2) {
                zzbu();
                zzm.zzR((zzm) this.zza, r2);
                return this;
            }

            public zza zzm(String r2) {
                zzbu();
                zzm.zzt((zzm) this.zza, r2);
                return this;
            }

            public zza zzn(zzhac r2) {
                zzbu();
                zzm.zzv((zzm) this.zza, r2);
                return this;
            }

            public zza zzo(zzq r2) {
                zzbu();
                zzm.zzV((zzm) this.zza, r2);
                return this;
            }

            public zza zzp(zzq r2) {
                zzbu();
                zzm.zzX((zzm) this.zza, r2);
                return this;
            }

            public zza zzq(zzq r2) {
                zzbu();
                zzm.zzZ((zzm) this.zza, r2);
                return this;
            }

            public zza zzr(zzap.zza r2) {
                zzbu();
                zzm.zzw((zzm) this.zza, r2.zzbn());
                return this;
            }

            public zza zzs(zzap r2) {
                zzbu();
                zzm.zzw((zzm) this.zza, r2);
                return this;
            }

            public zza zzt(int r2) {
                zzbu();
                zzm.zzT((zzm) this.zza, r2);
                return this;
            }

            public zza zzu(int r2) {
                zzbu();
                zzm.zzO((zzm) this.zza, r2);
                return this;
            }

            public zza zzv(zzar.zza r2) {
                zzbu();
                zzm.zzQ((zzm) this.zza, r2.zzbn());
                return this;
            }

            public zza zzw(zzar r2) {
                zzbu();
                zzm.zzQ((zzm) this.zza, r2);
                return this;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzn
            public zzq zzx() {
                return ((zzm) this.zza).zzx();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzn
            public zzq zzy() {
                return ((zzm) this.zza).zzy();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzn
            public zzq zzz() {
                return ((zzm) this.zza).zzz();
            }
        }

        static {
            zzm r0 = new zzm();
            zzi = r0;
            zzhbo.zzca(zzm.class, r0);
        }

        private zzm() {
            this.zzl = "";
            this.zzu = 1000;
            this.zzv = 1000;
            this.zzw = 1000;
        }

        static /* synthetic */ void zzM(zzm r0, zzap r1) {
            r0.zzaj(r1);
        }

        static /* synthetic */ void zzN(zzm r0) {
            r0.zzaf();
        }

        static /* synthetic */ void zzO(zzm r0, int r1) {
            r0.zzas(r1);
        }

        static /* synthetic */ void zzP(zzm r0) {
            r0.zzah();
        }

        static /* synthetic */ void zzQ(zzm r0, zzar r1) {
            r0.zzat(r1);
        }

        static /* synthetic */ void zzR(zzm r0, zzar r1) {
            r0.zzak(r1);
        }

        static /* synthetic */ void zzS(zzm r0) {
            r0.zzai();
        }

        static /* synthetic */ void zzT(zzm r0, int r1) {
            r0.zzar(r1);
        }

        static /* synthetic */ void zzU(zzm r0) {
            r0.zzag();
        }

        static /* synthetic */ void zzV(zzm r0, zzq r1) {
            r0.zzan(r1);
        }

        static /* synthetic */ void zzW(zzm r0) {
            r0.zzac();
        }

        static /* synthetic */ void zzX(zzm r0, zzq r1) {
            r0.zzao(r1);
        }

        static /* synthetic */ void zzY(zzm r0) {
            r0.zzad();
        }

        static /* synthetic */ void zzZ(zzm r0, zzq r1) {
            r0.zzap(r1);
        }

        static /* synthetic */ void zzaa(zzm r0) {
            r0.zzae();
        }

        private void zzab() {
            this.zzk &= -2;
            this.zzl = zzf().zzD();
        }

        private void zzac() {
            this.zzk &= -33;
            this.zzu = 1000;
        }

        private void zzad() {
            this.zzk &= -65;
            this.zzv = 1000;
        }

        private void zzae() {
            this.zzk &= -129;
            this.zzw = 1000;
        }

        private void zzaf() {
            this.zzm = null;
            this.zzk &= -3;
        }

        private void zzag() {
            this.zzk &= -17;
            this.zzp = 0;
        }

        private void zzah() {
            this.zzk &= -5;
            this.zzn = 0;
        }

        private void zzai() {
            this.zzo = null;
            this.zzk &= -9;
        }

        private void zzaj(zzap r3) {
            r3.getClass();
            zzap r0 = this.zzm;
            if (r0 != null) goto L5;
        L7:
            this.zzm = r3;
            this.zzk |= 2;
            return;
        L5:
            if (r0 == zzap.zzf()) goto L7;
            zzap.zza r1 = zzap.zzd(r0);
            r1.zzbj(r3);
            r3 = r1.zzbo();
            goto L7
        }

        private void zzak(zzar r3) {
            r3.getClass();
            zzar r0 = this.zzo;
            if (r0 != null) goto L5;
        L7:
            this.zzo = r3;
            this.zzk |= 8;
            return;
        L5:
            if (r0 == zzar.zzg()) goto L7;
            zzar.zza r1 = zzar.zze(r0);
            r1.zzbj(r3);
            r3 = r1.zzbo();
            goto L7
        }

        private void zzal(String r2) {
            r2.getClass();
            this.zzk |= 1;
            this.zzl = r2;
        }

        private void zzam(zzhac r1) {
            this.zzl = r1.zzy();
            this.zzk |= 1;
        }

        private void zzan(zzq r1) {
            this.zzu = r1.zza();
            this.zzk |= 32;
        }

        private void zzao(zzq r1) {
            this.zzv = r1.zza();
            this.zzk |= 64;
        }

        private void zzap(zzq r1) {
            this.zzw = r1.zza();
            this.zzk |= TJ.FLAG_FORCESSE3;
        }

        private void zzaq(zzap r1) {
            r1.getClass();
            this.zzm = r1;
            this.zzk |= 2;
        }

        private void zzar(int r2) {
            this.zzk |= 16;
            this.zzp = r2;
        }

        private void zzas(int r2) {
            this.zzk |= 4;
            this.zzn = r2;
        }

        private void zzat(zzar r1) {
            r1.getClass();
            this.zzo = r1;
            this.zzk |= 8;
        }

        public static zza zzc() {
            return zzi.zzaZ();
        }

        public static zza zzd(zzm r1) {
            return zzi.zzba(r1);
        }

        static /* synthetic */ zzm zze() {
            return zzi;
        }

        public static zzm zzf() {
            return zzi;
        }

        public static zzm zzg(InputStream r1) throws IOException {
            return (zzm) zzhbo.zzbk(zzi, r1);
        }

        public static zzm zzh(InputStream r1, zzhay r2) throws IOException {
            return (zzm) zzhbo.zzbl(zzi, r1, r2);
        }

        public static zzm zzi(zzhac r1) throws zzhcd {
            return (zzm) zzhbo.zzbm(zzi, r1);
        }

        public static zzm zzj(zzham r1) throws IOException {
            return (zzm) zzhbo.zzbn(zzi, r1);
        }

        public static zzm zzk(InputStream r1) throws IOException {
            return (zzm) zzhbo.zzbo(zzi, r1);
        }

        public static zzm zzl(ByteBuffer r1) throws zzhcd {
            return (zzm) zzhbo.zzbp(zzi, r1);
        }

        public static zzm zzm(byte[] r1) throws zzhcd {
            return (zzm) zzhbo.zzbq(zzi, r1);
        }

        public static zzm zzn(zzhac r1, zzhay r2) throws zzhcd {
            return (zzm) zzhbo.zzbr(zzi, r1, r2);
        }

        public static zzm zzo(zzham r1, zzhay r2) throws IOException {
            return (zzm) zzhbo.zzbs(zzi, r1, r2);
        }

        public static zzm zzp(InputStream r1, zzhay r2) throws IOException {
            return (zzm) zzhbo.zzbu(zzi, r1, r2);
        }

        public static zzm zzq(ByteBuffer r1, zzhay r2) throws zzhcd {
            return (zzm) zzhbo.zzbv(zzi, r1, r2);
        }

        public static zzm zzr(byte[] r1, zzhay r2) throws zzhcd {
            return (zzm) zzhbo.zzbx(zzi, r1, r2);
        }

        public static zzhdm<zzm> zzs() {
            return zzi.zzbM();
        }

        static /* synthetic */ void zzt(zzm r0, String r1) {
            r0.zzal(r1);
        }

        static /* synthetic */ void zzu(zzm r0) {
            r0.zzab();
        }

        static /* synthetic */ void zzv(zzm r0, zzhac r1) {
            r0.zzam(r1);
        }

        static /* synthetic */ void zzw(zzm r0, zzap r1) {
            r0.zzaq(r1);
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzn
        public zzap zzA() {
            zzap r0 = this.zzm;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzap.zzf();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzn
        public zzar zzB() {
            zzar r0 = this.zzo;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzar.zzg();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzn
        public zzhac zzC() {
            return zzhac.zzw(this.zzl);
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzn
        public String zzD() {
            return this.zzl;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzn
        public boolean zzE() {
            if ((this.zzk & 1) == 0) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzn
        public boolean zzF() {
            if ((this.zzk & 32) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzn
        public boolean zzG() {
            if ((this.zzk & 64) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzn
        public boolean zzH() {
            if ((this.zzk & TJ.FLAG_FORCESSE3) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzn
        public boolean zzI() {
            if ((this.zzk & 2) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzn
        public boolean zzJ() {
            if ((this.zzk & 16) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzn
        public boolean zzK() {
            if ((this.zzk & 4) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzn
        public boolean zzL() {
            if ((this.zzk & 8) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzn
        public int zza() {
            return this.zzp;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzn
        public int zzb() {
            return this.zzn;
        }

        @Override // com.google.android.gms.internal.ads.zzhbo
        protected final Object zzde(zzhbn r2, Object r3, Object r4) {
            zzhbn r5 = zzhbn.zza;
            AnonymousClass1 r6 = null;
            switch(r2.ordinal()) {
                case 0: goto L29;
                case 1: goto L27;
                case 2: goto L26;
                case 3: goto L24;
                case 4: goto L22;
                case 5: goto L20;
                case 6: goto L6;
                default: goto L5;
            };
        L6:
            zzhdm<zzm> r7 = zzj;
            if (r7 == null) goto L9;
        L18:
            return r7;
        L9:
            monitor-enter(zzm.class);
            r7 = zzj;     // Catch: Throwable -> L15
            if (r7 != null) goto L13;
            r7 = new zzhbj(zzi);     // Catch: Throwable -> L15
            zzj = r7;     // Catch: Throwable -> L15
        L13:
            monitor-exit(zzm.class);     // Catch: Throwable -> L15
        L15:
            th = move-exception;
            throw th;
        L27:
            return null;
        L5:
            throw new UnsupportedOperationException();
        L20:
            return zzi;
        L22:
            return new zza(r6);
        L24:
            return new zzm();
        L26:
            return zzhbo.zzbR(zzi, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဉ\u0001\u0003င\u0002\u0004ဉ\u0003\u0005င\u0004\u0006᠌\u0005\u0007᠌\u0006\b᠌\u0007", new Object[]{"zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzu", zzq.zze(), "zzv", zzq.zze(), "zzw", zzq.zze()});
        L29:
            return (byte) 1;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzn
        public zzq zzx() {
            zzq r0 = zzq.zzb(this.zzu);
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzq.zzc;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzn
        public zzq zzy() {
            zzq r0 = zzq.zzb(this.zzv);
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzq.zzc;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzn
        public zzq zzz() {
            zzq r0 = zzq.zzb(this.zzw);
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzq.zzc;
        }
    }

    public interface zzn extends zzhdf {
        zzap zzA();

        zzar zzB();

        zzhac zzC();

        String zzD();

        boolean zzE();

        boolean zzF();

        boolean zzG();

        boolean zzH();

        boolean zzI();

        boolean zzJ();

        boolean zzK();

        boolean zzL();

        int zza();

        int zzb();

        zzq zzx();

        zzq zzy();

        zzq zzz();
    }

    public final class zzo extends zzhbo<zzo, zza> implements zzp {
        private static final zzo zze = null;
        private static volatile zzhdm<zzo> zzf;
        private int zzg;
        private int zzh;
        private zzar zzi;
        private String zzj;
        private String zzk;

        public final class zza extends zzhbi<zzo, zza> implements zzp {
            private zza() {
                super(zzo.zzd());
            }

            /* synthetic */ zza(AnonymousClass1 r1) {
                this();
            }

            public zza zza() {
                zzbu();
                zzo.zzI((zzo) this.zza);
                return this;
            }

            public zza zzb() {
                zzbu();
                zzo.zzG((zzo) this.zza);
                return this;
            }

            public zza zzc() {
                zzbu();
                zzo.zzD((zzo) this.zza);
                return this;
            }

            public zza zzd() {
                zzbu();
                zzo.zzL((zzo) this.zza);
                return this;
            }

            public zza zze(zzar r2) {
                zzbu();
                zzo.zzF((zzo) this.zza, r2);
                return this;
            }

            public zza zzf(String r2) {
                zzbu();
                zzo.zzH((zzo) this.zza, r2);
                return this;
            }

            public zza zzg(zzhac r2) {
                zzbu();
                zzo.zzJ((zzo) this.zza, r2);
                return this;
            }

            public zza zzh(zzar.zza r2) {
                zzbu();
                zzo.zzE((zzo) this.zza, r2.zzbn());
                return this;
            }

            public zza zzi(zzar r2) {
                zzbu();
                zzo.zzE((zzo) this.zza, r2);
                return this;
            }

            public zza zzj(zzb r2) {
                zzbu();
                zzo.zzC((zzo) this.zza, r2);
                return this;
            }

            public zza zzk(String r2) {
                zzbu();
                zzo.zzK((zzo) this.zza, r2);
                return this;
            }

            public zza zzl(zzhac r2) {
                zzbu();
                zzo.zzM((zzo) this.zza, r2);
                return this;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzp
            public zzb zzm() {
                return ((zzo) this.zza).zzm();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzp
            public zzar zzn() {
                return ((zzo) this.zza).zzn();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzp
            public zzhac zzo() {
                return ((zzo) this.zza).zzo();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzp
            public zzhac zzp() {
                return ((zzo) this.zza).zzp();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzp
            public String zzq() {
                return ((zzo) this.zza).zzq();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzp
            public String zzr() {
                return ((zzo) this.zza).zzr();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzp
            public boolean zzs() {
                return ((zzo) this.zza).zzs();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzp
            public boolean zzt() {
                return ((zzo) this.zza).zzt();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzp
            public boolean zzu() {
                return ((zzo) this.zza).zzu();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzp
            public boolean zzv() {
                return ((zzo) this.zza).zzv();
            }
        }

        public final enum zzb extends Enum<zzb> implements zzhbs {
            public static final zzb zza = null;
            public static final zzb zzb = null;
            public static final zzb zzc = null;
            private static final zzhbt<zzb> zzg = null;
            private static final /* synthetic */ zzb[] zzh = null;
            private final int zzi;

            final class zza implements zzhbu {
                static final zzhbu zza = null;

                static {
                    zza = new zza();
                }

                private zza() {
                }

                @Override // com.google.android.gms.internal.ads.zzhbu
                public boolean zza(int r1) {
                    if (zzb.zzb(r1) == null) goto L6;
                    return true;
                L6:
                    return false;
                }
            }

            static {
                zza = new zzb("PLATFORM_UNSPECIFIED", 0, 0);
                zzb = new zzb("IOS", 1, 1);
                zzc = new zzb("ANDROID", 2, 2);
                zzh = zzf();
                zzg = new AnonymousClass1();
            }

            private zzb(String r1, int r2, int r3) {
                super(r1, r2);
                this.zzi = r3;
            }

            public static zzb[] values() {
                return (zzb[]) zzh.clone();
            }

            public static zzb zzb(int r1) {
                if (r1 == 0) goto L14;
                if (r1 == 1) goto L12;
                if (r1 == 2) goto L10;
                return null;
            L10:
                return zzc;
            L12:
                return zzb;
            L14:
                return zza;
            }

            public static zzb zzc(String r1) {
                return (zzb) Enum.valueOf(zzb.class, r1);
            }

            public static zzhbt<zzb> zzd() {
                return zzg;
            }

            public static zzhbu zze() {
                return zza.zza;
            }

            private static /* synthetic */ zzb[] zzf() {
                return new zzb[]{zza, zzb, zzc};
            }

            @Override // java.lang.Enum
            public final String toString() {
                return Integer.toString(zza());
            }

            @Override // com.google.android.gms.internal.ads.zzhbs
            public final int zza() {
                return this.zzi;
            }
        }

        static {
            zzo r0 = new zzo();
            zze = r0;
            zzhbo.zzca(zzo.class, r0);
        }

        private zzo() {
            this.zzj = "";
            this.zzk = "";
        }

        public static zzo zzA(byte[] r1, zzhay r2) throws zzhcd {
            return (zzo) zzhbo.zzbx(zze, r1, r2);
        }

        public static zzhdm<zzo> zzB() {
            return zze.zzbM();
        }

        static /* synthetic */ void zzC(zzo r0, zzb r1) {
            r0.zzV(r1);
        }

        static /* synthetic */ void zzD(zzo r0) {
            r0.zzP();
        }

        static /* synthetic */ void zzE(zzo r0, zzar r1) {
            r0.zzU(r1);
        }

        static /* synthetic */ void zzF(zzo r0, zzar r1) {
            r0.zzR(r1);
        }

        static /* synthetic */ void zzG(zzo r0) {
            r0.zzO();
        }

        static /* synthetic */ void zzH(zzo r0, String r1) {
            r0.zzS(r1);
        }

        static /* synthetic */ void zzI(zzo r0) {
            r0.zzN();
        }

        static /* synthetic */ void zzJ(zzo r0, zzhac r1) {
            r0.zzT(r1);
        }

        static /* synthetic */ void zzK(zzo r0, String r1) {
            r0.zzW(r1);
        }

        static /* synthetic */ void zzL(zzo r0) {
            r0.zzQ();
        }

        static /* synthetic */ void zzM(zzo r0, zzhac r1) {
            r0.zzX(r1);
        }

        private void zzN() {
            this.zzg &= -5;
            this.zzj = zze().zzq();
        }

        private void zzO() {
            this.zzi = null;
            this.zzg &= -3;
        }

        private void zzP() {
            this.zzg &= -2;
            this.zzh = 0;
        }

        private void zzQ() {
            this.zzg &= -9;
            this.zzk = zze().zzr();
        }

        private void zzR(zzar r3) {
            r3.getClass();
            zzar r0 = this.zzi;
            if (r0 != null) goto L5;
        L7:
            this.zzi = r3;
            this.zzg |= 2;
            return;
        L5:
            if (r0 == zzar.zzg()) goto L7;
            zzar.zza r1 = zzar.zze(r0);
            r1.zzbj(r3);
            r3 = r1.zzbo();
            goto L7
        }

        private void zzS(String r2) {
            r2.getClass();
            this.zzg |= 4;
            this.zzj = r2;
        }

        private void zzT(zzhac r1) {
            this.zzj = r1.zzy();
            this.zzg |= 4;
        }

        private void zzU(zzar r1) {
            r1.getClass();
            this.zzi = r1;
            this.zzg |= 2;
        }

        private void zzV(zzb r1) {
            this.zzh = r1.zza();
            this.zzg |= 1;
        }

        private void zzW(String r2) {
            r2.getClass();
            this.zzg |= 8;
            this.zzk = r2;
        }

        private void zzX(zzhac r1) {
            this.zzk = r1.zzy();
            this.zzg |= 8;
        }

        public static zza zza() {
            return zze.zzaZ();
        }

        public static zza zzc(zzo r1) {
            return zze.zzba(r1);
        }

        static /* synthetic */ zzo zzd() {
            return zze;
        }

        public static zzo zze() {
            return zze;
        }

        public static zzo zzf(InputStream r1) throws IOException {
            return (zzo) zzhbo.zzbk(zze, r1);
        }

        public static zzo zzg(InputStream r1, zzhay r2) throws IOException {
            return (zzo) zzhbo.zzbl(zze, r1, r2);
        }

        public static zzo zzh(zzhac r1) throws zzhcd {
            return (zzo) zzhbo.zzbm(zze, r1);
        }

        public static zzo zzi(zzham r1) throws IOException {
            return (zzo) zzhbo.zzbn(zze, r1);
        }

        public static zzo zzj(InputStream r1) throws IOException {
            return (zzo) zzhbo.zzbo(zze, r1);
        }

        public static zzo zzk(ByteBuffer r1) throws zzhcd {
            return (zzo) zzhbo.zzbp(zze, r1);
        }

        public static zzo zzl(byte[] r1) throws zzhcd {
            return (zzo) zzhbo.zzbq(zze, r1);
        }

        public static zzo zzw(zzhac r1, zzhay r2) throws zzhcd {
            return (zzo) zzhbo.zzbr(zze, r1, r2);
        }

        public static zzo zzx(zzham r1, zzhay r2) throws IOException {
            return (zzo) zzhbo.zzbs(zze, r1, r2);
        }

        public static zzo zzy(InputStream r1, zzhay r2) throws IOException {
            return (zzo) zzhbo.zzbu(zze, r1, r2);
        }

        public static zzo zzz(ByteBuffer r1, zzhay r2) throws zzhcd {
            return (zzo) zzhbo.zzbv(zze, r1, r2);
        }

        @Override // com.google.android.gms.internal.ads.zzhbo
        protected final Object zzde(zzhbn r2, Object r3, Object r4) {
            zzhbn r5 = zzhbn.zza;
            AnonymousClass1 r6 = null;
            switch(r2.ordinal()) {
                case 0: goto L29;
                case 1: goto L27;
                case 2: goto L26;
                case 3: goto L24;
                case 4: goto L22;
                case 5: goto L20;
                case 6: goto L6;
                default: goto L5;
            };
        L6:
            zzhdm<zzo> r7 = zzf;
            if (r7 == null) goto L9;
        L18:
            return r7;
        L9:
            monitor-enter(zzo.class);
            r7 = zzf;     // Catch: Throwable -> L15
            if (r7 != null) goto L13;
            r7 = new zzhbj(zze);     // Catch: Throwable -> L15
            zzf = r7;     // Catch: Throwable -> L15
        L13:
            monitor-exit(zzo.class);     // Catch: Throwable -> L15
        L15:
            th = move-exception;
            throw th;
        L27:
            return null;
        L5:
            throw new UnsupportedOperationException();
        L20:
            return zze;
        L22:
            return new zza(r6);
        L24:
            return new zzo();
        L26:
            return zzhbo.zzbR(zze, "\u0001\u0004\u0000\u0001\u0005\b\u0004\u0000\u0000\u0000\u0005᠌\u0000\u0006ဉ\u0001\u0007ဈ\u0002\bဈ\u0003", new Object[]{"zzg", "zzh", zzb.zze(), "zzi", "zzj", "zzk"});
        L29:
            return (byte) 1;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzp
        public zzb zzm() {
            zzb r0 = zzb.zzb(this.zzh);
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzb.zza;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzp
        public zzar zzn() {
            zzar r0 = this.zzi;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzar.zzg();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzp
        public zzhac zzo() {
            return zzhac.zzw(this.zzj);
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzp
        public zzhac zzp() {
            return zzhac.zzw(this.zzk);
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzp
        public String zzq() {
            return this.zzj;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzp
        public String zzr() {
            return this.zzk;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzp
        public boolean zzs() {
            if ((this.zzg & 4) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzp
        public boolean zzt() {
            if ((this.zzg & 2) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzp
        public boolean zzu() {
            if ((this.zzg & 1) == 0) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzp
        public boolean zzv() {
            if ((this.zzg & 8) == 0) goto L6;
            return true;
        L6:
            return false;
        }
    }

    public interface zzp extends zzhdf {
        zzo.zzb zzm();

        zzar zzn();

        zzhac zzo();

        zzhac zzp();

        String zzq();

        String zzr();

        boolean zzs();

        boolean zzt();

        boolean zzu();

        boolean zzv();
    }

    public final enum zzq extends Enum<zzq> implements zzhbs {
        public static final zzq zza = null;
        public static final zzq zzb = null;
        public static final zzq zzc = null;
        private static final zzhbt<zzq> zzg = null;
        private static final /* synthetic */ zzq[] zzh = null;
        private final int zzi;

        final class zza implements zzhbu {
            static final zzhbu zza = null;

            static {
                zza = new zza();
            }

            private zza() {
            }

            @Override // com.google.android.gms.internal.ads.zzhbu
            public boolean zza(int r1) {
                if (zzq.zzb(r1) == null) goto L6;
                return true;
            L6:
                return false;
            }
        }

        static {
            zza = new zzq("ENUM_FALSE", 0, 0);
            zzb = new zzq("ENUM_TRUE", 1, 1);
            zzc = new zzq("ENUM_UNKNOWN", 2, 1000);
            zzh = zzf();
            zzg = new AnonymousClass1();
        }

        private zzq(String r1, int r2, int r3) {
            super(r1, r2);
            this.zzi = r3;
        }

        public static zzq[] values() {
            return (zzq[]) zzh.clone();
        }

        public static zzq zzb(int r1) {
            if (r1 == 0) goto L14;
            if (r1 == 1) goto L12;
            if (r1 == 1000) goto L10;
            return null;
        L10:
            return zzc;
        L12:
            return zzb;
        L14:
            return zza;
        }

        public static zzq zzc(String r1) {
            return (zzq) Enum.valueOf(zzq.class, r1);
        }

        public static zzhbt<zzq> zzd() {
            return zzg;
        }

        public static zzhbu zze() {
            return zza.zza;
        }

        private static /* synthetic */ zzq[] zzf() {
            return new zzq[]{zza, zzb, zzc};
        }

        @Override // java.lang.Enum
        public final String toString() {
            return Integer.toString(zza());
        }

        @Override // com.google.android.gms.internal.ads.zzhbs
        public final int zza() {
            return this.zzi;
        }
    }

    public final class zzr extends zzhbo<zzr, zza> implements zzs {
        private static final zzhbx<Integer, zzd.zza> zzk = null;
        private static final zzhbx<Integer, zzd.zza> zzl = null;
        private static final zzr zzm = null;
        private static volatile zzhdm<zzr> zzn;
        private int zzA;
        private zzhbw zzB;
        private zzhbw zzC;
        private int zzo;
        private int zzp;
        private String zzu;
        private zzar zzv;
        private int zzw;
        private String zzx;
        private String zzy;
        private int zzz;

        public final class zza extends zzhbi<zzr, zza> implements zzs {
            private zza() {
                super(zzr.zzj());
            }

            /* synthetic */ zza(AnonymousClass1 r1) {
                this();
            }

            public zza zzA(String r2) {
                zzbu();
                zzr.zzad((zzr) this.zza, r2);
                return this;
            }

            public zza zzB(zzhac r2) {
                zzbu();
                zzr.zzaf((zzr) this.zza, r2);
                return this;
            }

            public zza zzC(String r2) {
                zzbu();
                zzr.zzA((zzr) this.zza, r2);
                return this;
            }

            public zza zzD(zzhac r2) {
                zzbu();
                zzr.zzC((zzr) this.zza, r2);
                return this;
            }

            public zza zzE(int r2) {
                zzbu();
                zzr.zzy((zzr) this.zza, r2);
                return this;
            }

            public zza zzF(zzar.zza r2) {
                zzbu();
                zzr.zzD((zzr) this.zza, r2.zzbn());
                return this;
            }

            public zza zzG(zzar r2) {
                zzbu();
                zzr.zzD((zzr) this.zza, r2);
                return this;
            }

            public zza zzH(zzo.zzb r2) {
                zzbu();
                zzr.zzG((zzr) this.zza, r2);
                return this;
            }

            public zza zzI(int r2, zzd.zza r3) {
                zzbu();
                zzr.zzao((zzr) this.zza, r2, r3);
                return this;
            }

            public zza zzJ(int r2, zzd.zza r3) {
                zzbu();
                zzr.zzak((zzr) this.zza, r2, r3);
                return this;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzs
            public zzab.zzc zzK() {
                return ((zzr) this.zza).zzK();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzs
            public zzar zzL() {
                return ((zzr) this.zza).zzL();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzs
            public zzhac zzM() {
                return ((zzr) this.zza).zzM();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzs
            public zzhac zzN() {
                return ((zzr) this.zza).zzN();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzs
            public zzhac zzO() {
                return ((zzr) this.zza).zzO();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzs
            public String zzP() {
                return ((zzr) this.zza).zzP();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzs
            public String zzQ() {
                return ((zzr) this.zza).zzQ();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzs
            public String zzR() {
                return ((zzr) this.zza).zzR();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzs
            public List<zzd.zza> zzS() {
                return ((zzr) this.zza).zzS();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzs
            public List<zzd.zza> zzT() {
                return ((zzr) this.zza).zzT();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzs
            public boolean zzU() {
                return ((zzr) this.zza).zzU();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzs
            public boolean zzV() {
                return ((zzr) this.zza).zzV();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzs
            public boolean zzW() {
                return ((zzr) this.zza).zzW();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzs
            public boolean zzX() {
                return ((zzr) this.zza).zzX();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzs
            public boolean zzY() {
                return ((zzr) this.zza).zzY();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzs
            public boolean zzZ() {
                return ((zzr) this.zza).zzZ();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzs
            public int zza() {
                return ((zzr) this.zza).zza();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzs
            public boolean zzaa() {
                return ((zzr) this.zza).zzaa();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzs
            public boolean zzab() {
                return ((zzr) this.zza).zzab();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzs
            public int zzb() {
                return ((zzr) this.zza).zzb();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzs
            public int zzc() {
                return ((zzr) this.zza).zzc();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzs
            public zza.EnumC0351zza zzd() {
                return ((zzr) this.zza).zzd();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzs
            public zzd.zza zze(int r2) {
                return ((zzr) this.zza).zze(r2);
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzs
            public zzd.zza zzf(int r2) {
                return ((zzr) this.zza).zzf(r2);
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzs
            public zzo.zzb zzg() {
                return ((zzr) this.zza).zzg();
            }

            public zza zzh(Iterable<? extends zzd.zza> r2) {
                zzbu();
                zzr.zzaq((zzr) this.zza, r2);
                return this;
            }

            public zza zzi(Iterable<? extends zzd.zza> r2) {
                zzbu();
                zzr.zzam((zzr) this.zza, r2);
                return this;
            }

            public zza zzj(zzd.zza r2) {
                zzbu();
                zzr.zzap((zzr) this.zza, r2);
                return this;
            }

            public zza zzk(zzd.zza r2) {
                zzbu();
                zzr.zzal((zzr) this.zza, r2);
                return this;
            }

            public zza zzl() {
                zzbu();
                zzr.zzaj((zzr) this.zza);
                return this;
            }

            public zza zzm() {
                zzbu();
                zzr.zzJ((zzr) this.zza);
                return this;
            }

            public zza zzn() {
                zzbu();
                zzr.zzah((zzr) this.zza);
                return this;
            }

            public zza zzo() {
                zzbu();
                zzr.zzae((zzr) this.zza);
                return this;
            }

            public zza zzp() {
                zzbu();
                zzr.zzB((zzr) this.zza);
                return this;
            }

            public zza zzq() {
                zzbu();
                zzr.zzz((zzr) this.zza);
                return this;
            }

            public zza zzr() {
                zzbu();
                zzr.zzF((zzr) this.zza);
                return this;
            }

            public zza zzs() {
                zzbu();
                zzr.zzH((zzr) this.zza);
                return this;
            }

            public zza zzt() {
                zzbu();
                zzr.zzar((zzr) this.zza);
                return this;
            }

            public zza zzu() {
                zzbu();
                zzr.zzan((zzr) this.zza);
                return this;
            }

            public zza zzv(zzar r2) {
                zzbu();
                zzr.zzE((zzr) this.zza, r2);
                return this;
            }

            public zza zzw(zza.EnumC0351zza r2) {
                zzbu();
                zzr.zzai((zzr) this.zza, r2);
                return this;
            }

            public zza zzx(String r2) {
                zzbu();
                zzr.zzI((zzr) this.zza, r2);
                return this;
            }

            public zza zzy(zzhac r2) {
                zzbu();
                zzr.zzac((zzr) this.zza, r2);
                return this;
            }

            public zza zzz(zzab.zzc r2) {
                zzbu();
                zzr.zzag((zzr) this.zza, r2);
                return this;
            }
        }

        static {
            zzk = new AnonymousClass1();
            zzl = new AnonymousClass2();
            zzr r0 = new zzr();
            zzm = r0;
            zzhbo.zzca(zzr.class, r0);
        }

        private zzr() {
            this.zzu = "";
            this.zzx = "";
            this.zzy = "";
            this.zzB = zzhbo.zzbG();
            this.zzC = zzhbo.zzbG();
        }

        static /* synthetic */ void zzA(zzr r0, String r1) {
            r0.zzck(r1);
        }

        static /* synthetic */ void zzB(zzr r0) {
            r0.zzaA();
        }

        static /* synthetic */ void zzC(zzr r0, zzhac r1) {
            r0.zzcl(r1);
        }

        static /* synthetic */ void zzD(zzr r0, zzar r1) {
            r0.zzcn(r1);
        }

        static /* synthetic */ void zzE(zzr r0, zzar r1) {
            r0.zzaI(r1);
        }

        static /* synthetic */ void zzF(zzr r0) {
            r0.zzaC();
        }

        static /* synthetic */ void zzG(zzr r0, zzo.zzb r1) {
            r0.zzco(r1);
        }

        static /* synthetic */ void zzH(zzr r0) {
            r0.zzaD();
        }

        static /* synthetic */ void zzI(zzr r0, String r1) {
            r0.zzaK(r1);
        }

        static /* synthetic */ void zzJ(zzr r0) {
            r0.zzax();
        }

        private void zzaA() {
            this.zzo &= -3;
            this.zzu = zzk().zzR();
        }

        private void zzaB() {
            this.zzo &= -2;
            this.zzp = 0;
        }

        private void zzaC() {
            this.zzv = null;
            this.zzo &= -5;
        }

        private void zzaD() {
            this.zzo &= -9;
            this.zzw = 0;
        }

        private void zzaE() {
            this.zzC = zzhbo.zzbG();
        }

        private void zzaF() {
            this.zzB = zzhbo.zzbG();
        }

        private void zzaG() {
            zzhbw r0 = this.zzC;
            if (r0.zzc() == true) goto L6;
            this.zzC = zzhbo.zzbH(r0);
            return;
        }

        private void zzaH() {
            zzhbw r0 = this.zzB;
            if (r0.zzc() == true) goto L6;
            this.zzB = zzhbo.zzbH(r0);
            return;
        }

        private void zzaI(zzar r3) {
            r3.getClass();
            zzar r0 = this.zzv;
            if (r0 != null) goto L5;
        L7:
            this.zzv = r3;
            this.zzo |= 4;
            return;
        L5:
            if (r0 == zzar.zzg()) goto L7;
            zzar.zza r1 = zzar.zze(r0);
            r1.zzbj(r3);
            r3 = r1.zzbo();
            goto L7
        }

        private void zzaJ(zza.EnumC0351zza r1) {
            this.zzA = r1.zza();
            this.zzo |= TJ.FLAG_FORCESSE3;
        }

        private void zzaK(String r2) {
            r2.getClass();
            this.zzo |= 16;
            this.zzx = r2;
        }

        static /* synthetic */ void zzac(zzr r0, zzhac r1) {
            r0.zzcg(r1);
        }

        static /* synthetic */ void zzad(zzr r0, String r1) {
            r0.zzci(r1);
        }

        static /* synthetic */ void zzae(zzr r0) {
            r0.zzaz();
        }

        static /* synthetic */ void zzaf(zzr r0, zzhac r1) {
            r0.zzcj(r1);
        }

        static /* synthetic */ void zzag(zzr r0, zzab.zzc r1) {
            r0.zzch(r1);
        }

        static /* synthetic */ void zzah(zzr r0) {
            r0.zzay();
        }

        static /* synthetic */ void zzai(zzr r0, zza.EnumC0351zza r1) {
            r0.zzaJ(r1);
        }

        static /* synthetic */ void zzaj(zzr r0) {
            r0.zzaw();
        }

        static /* synthetic */ void zzak(zzr r0, int r1, zzd.zza r2) {
            r0.zzcq(r1, r2);
        }

        static /* synthetic */ void zzal(zzr r0, zzd.zza r1) {
            r0.zzav(r1);
        }

        static /* synthetic */ void zzam(zzr r0, Iterable r1) {
            r0.zzat(r1);
        }

        static /* synthetic */ void zzan(zzr r0) {
            r0.zzaF();
        }

        static /* synthetic */ void zzao(zzr r0, int r1, zzd.zza r2) {
            r0.zzcp(r1, r2);
        }

        static /* synthetic */ void zzap(zzr r0, zzd.zza r1) {
            r0.zzau(r1);
        }

        static /* synthetic */ void zzaq(zzr r0, Iterable r1) {
            r0.zzas(r1);
        }

        static /* synthetic */ void zzar(zzr r0) {
            r0.zzaE();
        }

        private void zzas(Iterable<? extends zzd.zza> r3) {
            zzaG();
            Iterator<? extends zzd.zza> r4 = r3.iterator();
        L4:
            if (r4.hasNext() == false) goto L6;
            zzd.zza r0 = r4.next();
            this.zzC.zzi(r0.zza());
            goto L4
        }

        private void zzat(Iterable<? extends zzd.zza> r3) {
            zzaH();
            Iterator<? extends zzd.zza> r4 = r3.iterator();
        L4:
            if (r4.hasNext() == false) goto L6;
            zzd.zza r0 = r4.next();
            this.zzB.zzi(r0.zza());
            goto L4
        }

        private void zzau(zzd.zza r2) {
            r2.getClass();
            zzaG();
            this.zzC.zzi(r2.zza());
        }

        private void zzav(zzd.zza r2) {
            r2.getClass();
            zzaH();
            this.zzB.zzi(r2.zza());
        }

        private void zzaw() {
            this.zzo &= -129;
            this.zzA = 0;
        }

        private void zzax() {
            this.zzo &= -17;
            this.zzx = zzk().zzP();
        }

        private void zzay() {
            this.zzo &= -65;
            this.zzz = 0;
        }

        private void zzaz() {
            this.zzo &= -33;
            this.zzy = zzk().zzQ();
        }

        private void zzcg(zzhac r1) {
            this.zzx = r1.zzy();
            this.zzo |= 16;
        }

        private void zzch(zzab.zzc r1) {
            this.zzz = r1.zza();
            this.zzo |= 64;
        }

        private void zzci(String r2) {
            r2.getClass();
            this.zzo |= 32;
            this.zzy = r2;
        }

        private void zzcj(zzhac r1) {
            this.zzy = r1.zzy();
            this.zzo |= 32;
        }

        private void zzck(String r2) {
            r2.getClass();
            this.zzo |= 2;
            this.zzu = r2;
        }

        private void zzcl(zzhac r1) {
            this.zzu = r1.zzy();
            this.zzo |= 2;
        }

        private void zzcm(int r2) {
            this.zzo |= 1;
            this.zzp = r2;
        }

        private void zzcn(zzar r1) {
            r1.getClass();
            this.zzv = r1;
            this.zzo |= 4;
        }

        private void zzco(zzo.zzb r1) {
            this.zzw = r1.zza();
            this.zzo |= 8;
        }

        private void zzcp(int r2, zzd.zza r3) {
            r3.getClass();
            zzaG();
            this.zzC.zze(r2, r3.zza());
        }

        private void zzcq(int r2, zzd.zza r3) {
            r3.getClass();
            zzaH();
            this.zzB.zze(r2, r3.zza());
        }

        public static zza zzh() {
            return zzm.zzaZ();
        }

        public static zza zzi(zzr r1) {
            return zzm.zzba(r1);
        }

        static /* synthetic */ zzr zzj() {
            return zzm;
        }

        public static zzr zzk() {
            return zzm;
        }

        public static zzr zzl(InputStream r1) throws IOException {
            return (zzr) zzhbo.zzbk(zzm, r1);
        }

        public static zzr zzm(InputStream r1, zzhay r2) throws IOException {
            return (zzr) zzhbo.zzbl(zzm, r1, r2);
        }

        public static zzr zzn(zzhac r1) throws zzhcd {
            return (zzr) zzhbo.zzbm(zzm, r1);
        }

        public static zzr zzo(zzham r1) throws IOException {
            return (zzr) zzhbo.zzbn(zzm, r1);
        }

        public static zzr zzp(InputStream r1) throws IOException {
            return (zzr) zzhbo.zzbo(zzm, r1);
        }

        public static zzr zzq(ByteBuffer r1) throws zzhcd {
            return (zzr) zzhbo.zzbp(zzm, r1);
        }

        public static zzr zzr(byte[] r1) throws zzhcd {
            return (zzr) zzhbo.zzbq(zzm, r1);
        }

        public static zzr zzs(zzhac r1, zzhay r2) throws zzhcd {
            return (zzr) zzhbo.zzbr(zzm, r1, r2);
        }

        public static zzr zzt(zzham r1, zzhay r2) throws IOException {
            return (zzr) zzhbo.zzbs(zzm, r1, r2);
        }

        public static zzr zzu(InputStream r1, zzhay r2) throws IOException {
            return (zzr) zzhbo.zzbu(zzm, r1, r2);
        }

        public static zzr zzv(ByteBuffer r1, zzhay r2) throws zzhcd {
            return (zzr) zzhbo.zzbv(zzm, r1, r2);
        }

        public static zzr zzw(byte[] r1, zzhay r2) throws zzhcd {
            return (zzr) zzhbo.zzbx(zzm, r1, r2);
        }

        public static zzhdm<zzr> zzx() {
            return zzm.zzbM();
        }

        static /* synthetic */ void zzy(zzr r0, int r1) {
            r0.zzcm(r1);
        }

        static /* synthetic */ void zzz(zzr r0) {
            r0.zzaB();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzs
        public zzab.zzc zzK() {
            zzab.zzc r0 = zzab.zzc.zzb(this.zzz);
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzab.zzc.zza;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzs
        public zzar zzL() {
            zzar r0 = this.zzv;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzar.zzg();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzs
        public zzhac zzM() {
            return zzhac.zzw(this.zzx);
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzs
        public zzhac zzN() {
            return zzhac.zzw(this.zzy);
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzs
        public zzhac zzO() {
            return zzhac.zzw(this.zzu);
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzs
        public String zzP() {
            return this.zzx;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzs
        public String zzQ() {
            return this.zzy;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzs
        public String zzR() {
            return this.zzu;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzs
        public List<zzd.zza> zzS() {
            return new zzhby(this.zzC, zzl);
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzs
        public List<zzd.zza> zzT() {
            return new zzhby(this.zzB, zzk);
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzs
        public boolean zzU() {
            if ((this.zzo & TJ.FLAG_FORCESSE3) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzs
        public boolean zzV() {
            if ((this.zzo & 16) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzs
        public boolean zzW() {
            if ((this.zzo & 64) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzs
        public boolean zzX() {
            if ((this.zzo & 32) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzs
        public boolean zzY() {
            if ((this.zzo & 2) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzs
        public boolean zzZ() {
            if ((this.zzo & 1) == 0) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzs
        public int zza() {
            return this.zzp;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzs
        public boolean zzaa() {
            if ((this.zzo & 4) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzs
        public boolean zzab() {
            if ((this.zzo & 8) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzs
        public int zzb() {
            return this.zzC.size();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzs
        public int zzc() {
            return this.zzB.size();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzs
        public zza.EnumC0351zza zzd() {
            zza.EnumC0351zza r0 = zza.EnumC0351zza.zzb(this.zzA);
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zza.EnumC0351zza.zza;
        }

        @Override // com.google.android.gms.internal.ads.zzhbo
        protected final Object zzde(zzhbn r2, Object r3, Object r4) {
            zzhbn r5 = zzhbn.zza;
            AnonymousClass1 r6 = null;
            switch(r2.ordinal()) {
                case 0: goto L29;
                case 1: goto L27;
                case 2: goto L26;
                case 3: goto L24;
                case 4: goto L22;
                case 5: goto L20;
                case 6: goto L6;
                default: goto L5;
            };
        L6:
            zzhdm<zzr> r7 = zzn;
            if (r7 == null) goto L9;
        L18:
            return r7;
        L9:
            monitor-enter(zzr.class);
            r7 = zzn;     // Catch: Throwable -> L15
            if (r7 != null) goto L13;
            r7 = new zzhbj(zzm);     // Catch: Throwable -> L15
            zzn = r7;     // Catch: Throwable -> L15
        L13:
            monitor-exit(zzr.class);     // Catch: Throwable -> L15
        L15:
            th = move-exception;
            throw th;
        L27:
            return null;
        L5:
            throw new UnsupportedOperationException();
        L20:
            return zzm;
        L22:
            return new zza(r6);
        L24:
            return new zzr();
        L26:
            return zzhbo.zzbR(zzm, "\u0001\n\u0000\u0001\u0007\u0010\n\u0000\u0002\u0000\u0007င\u0000\bဈ\u0001\tဉ\u0002\n᠌\u0003\u000bဈ\u0004\fဈ\u0005\r᠌\u0006\u000e᠌\u0007\u000fࠞ\u0010ࠞ", new Object[]{"zzo", "zzp", "zzu", "zzv", "zzw", zzo.zzb.zze(), "zzx", "zzy", "zzz", zzab.zzc.zze(), "zzA", zza.EnumC0351zza.zze(), "zzB", zzd.zza.zze(), "zzC", zzd.zza.zze()});
        L29:
            return (byte) 1;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzs
        public zzd.zza zze(int r2) {
            zzd.zza r3 = zzd.zza.zzb(this.zzC.zzd(r2));
            if (r3 == null) goto L5;
            return r3;
        L5:
            return zzd.zza.zza;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzs
        public zzd.zza zzf(int r2) {
            zzd.zza r3 = zzd.zza.zzb(this.zzB.zzd(r2));
            if (r3 == null) goto L5;
            return r3;
        L5:
            return zzd.zza.zza;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzs
        public zzo.zzb zzg() {
            zzo.zzb r0 = zzo.zzb.zzb(this.zzw);
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzo.zzb.zza;
        }
    }

    public interface zzs extends zzhdf {
        zzab.zzc zzK();

        zzar zzL();

        zzhac zzM();

        zzhac zzN();

        zzhac zzO();

        String zzP();

        String zzQ();

        String zzR();

        List<zzd.zza> zzS();

        List<zzd.zza> zzT();

        boolean zzU();

        boolean zzV();

        boolean zzW();

        boolean zzX();

        boolean zzY();

        boolean zzZ();

        int zza();

        boolean zzaa();

        boolean zzab();

        int zzb();

        int zzc();

        zza.EnumC0351zza zzd();

        zzd.zza zze(int r1);

        zzd.zza zzf(int r1);

        zzo.zzb zzg();
    }

    public final class zzt extends zzhbo<zzt, zza> implements zzu {
        private static final zzt zzn = null;
        private static volatile zzhdm<zzt> zzo;
        private zzm zzA;
        private zzo zzB;
        private zzab zzC;
        private zza zzD;
        private zzaf zzE;
        private zzbl zzF;
        private zzb zzG;
        private int zzp;
        private int zzu;
        private String zzv;
        private int zzw;
        private int zzx;
        private zzar zzy;
        private zzhbz zzz;

        public final class zza extends zzhbi<zzt, zza> implements zzu {
            private zza() {
                super(zzt.zzl());
            }

            /* synthetic */ zza(AnonymousClass1 r1) {
                this();
            }

            public zza zzA(zzm r2) {
                zzbu();
                zzt.zzR((zzt) this.zza, r2);
                return this;
            }

            public zza zzB(zzo r2) {
                zzbu();
                zzt.zzU((zzt) this.zza, r2);
                return this;
            }

            public zza zzC(zzab r2) {
                zzbu();
                zzt.zzX((zzt) this.zza, r2);
                return this;
            }

            public zza zzD(zzaf r2) {
                zzbu();
                zzt.zzaw((zzt) this.zza, r2);
                return this;
            }

            public zza zzE(zzar r2) {
                zzbu();
                zzt.zzK((zzt) this.zza, r2);
                return this;
            }

            public zza zzF(zzbl r2) {
                zzbu();
                zzt.zzaz((zzt) this.zza, r2);
                return this;
            }

            public zza zzG(zza.zzb r2) {
                zzbu();
                zzt.zzZ((zzt) this.zza, r2.zzbn());
                return this;
            }

            public zza zzH(zza r2) {
                zzbu();
                zzt.zzZ((zzt) this.zza, r2);
                return this;
            }

            public zza zzI(zzb.zzc r2) {
                zzbu();
                zzt.zzaB((zzt) this.zza, r2.zzbn());
                return this;
            }

            public zza zzJ(zzb r2) {
                zzbu();
                zzt.zzaB((zzt) this.zza, r2);
                return this;
            }

            public zza zzK(zzm.zza r2) {
                zzbu();
                zzt.zzQ((zzt) this.zza, r2.zzbn());
                return this;
            }

            public zza zzL(zzm r2) {
                zzbu();
                zzt.zzQ((zzt) this.zza, r2);
                return this;
            }

            public zza zzM(zzo.zza r2) {
                zzbu();
                zzt.zzT((zzt) this.zza, r2.zzbn());
                return this;
            }

            public zza zzN(zzo r2) {
                zzbu();
                zzt.zzT((zzt) this.zza, r2);
                return this;
            }

            public zza zzO(String r2) {
                zzbu();
                zzt.zzC((zzt) this.zza, r2);
                return this;
            }

            public zza zzP(zzhac r2) {
                zzbu();
                zzt.zzE((zzt) this.zza, r2);
                return this;
            }

            public zza zzQ(int r2, long r3) {
                zzbu();
                zzt.zzM((zzt) this.zza, r2, r3);
                return this;
            }

            public zza zzR(zzq r2) {
                zzbu();
                zzt.zzH((zzt) this.zza, r2);
                return this;
            }

            public zza zzS(int r2) {
                zzbu();
                zzt.zzA((zzt) this.zza, r2);
                return this;
            }

            public zza zzT(zzab.zza r2) {
                zzbu();
                zzt.zzW((zzt) this.zza, r2.zzbn());
                return this;
            }

            public zza zzU(zzab r2) {
                zzbu();
                zzt.zzW((zzt) this.zza, r2);
                return this;
            }

            public zza zzV(zzaf.zzc r2) {
                zzbu();
                zzt.zzav((zzt) this.zza, r2.zzbn());
                return this;
            }

            public zza zzW(zzaf r2) {
                zzbu();
                zzt.zzav((zzt) this.zza, r2);
                return this;
            }

            public zza zzX(zzar.zza r2) {
                zzbu();
                zzt.zzJ((zzt) this.zza, r2.zzbn());
                return this;
            }

            public zza zzY(zzar r2) {
                zzbu();
                zzt.zzJ((zzt) this.zza, r2);
                return this;
            }

            public zza zzZ(int r2) {
                zzbu();
                zzt.zzF((zzt) this.zza, r2);
                return this;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzu
            public int zza() {
                return ((zzt) this.zza).zza();
            }

            public zza zzaa(zzbl.zza r2) {
                zzbu();
                zzt.zzay((zzt) this.zza, r2.zzbn());
                return this;
            }

            public zza zzab(zzbl r2) {
                zzbu();
                zzt.zzay((zzt) this.zza, r2);
                return this;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzu
            public zzab zzac() {
                return ((zzt) this.zza).zzac();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzu
            public zzaf zzad() {
                return ((zzt) this.zza).zzad();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzu
            public zzar zzae() {
                return ((zzt) this.zza).zzae();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzu
            public zzbl zzaf() {
                return ((zzt) this.zza).zzaf();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzu
            public zzhac zzag() {
                return ((zzt) this.zza).zzag();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzu
            public String zzah() {
                return ((zzt) this.zza).zzah();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzu
            public List<Long> zzai() {
                return Collections.unmodifiableList(((zzt) this.zza).zzai());
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzu
            public boolean zzaj() {
                return ((zzt) this.zza).zzaj();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzu
            public boolean zzak() {
                return ((zzt) this.zza).zzak();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzu
            public boolean zzal() {
                return ((zzt) this.zza).zzal();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzu
            public boolean zzam() {
                return ((zzt) this.zza).zzam();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzu
            public boolean zzan() {
                return ((zzt) this.zza).zzan();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzu
            public boolean zzao() {
                return ((zzt) this.zza).zzao();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzu
            public boolean zzap() {
                return ((zzt) this.zza).zzap();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzu
            public boolean zzaq() {
                return ((zzt) this.zza).zzaq();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzu
            public boolean zzar() {
                return ((zzt) this.zza).zzar();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzu
            public boolean zzas() {
                return ((zzt) this.zza).zzas();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzu
            public boolean zzat() {
                return ((zzt) this.zza).zzat();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzu
            public boolean zzau() {
                return ((zzt) this.zza).zzau();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzu
            public int zzb() {
                return ((zzt) this.zza).zzb();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzu
            public int zzc() {
                return ((zzt) this.zza).zzc();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzu
            public long zzd(int r3) {
                return ((zzt) this.zza).zzd(r3);
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzu
            public zza zze() {
                return ((zzt) this.zza).zze();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzu
            public zzb zzf() {
                return ((zzt) this.zza).zzf();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzu
            public zzm zzg() {
                return ((zzt) this.zza).zzg();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzu
            public zzo zzh() {
                return ((zzt) this.zza).zzh();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzu
            public zzq zzi() {
                return ((zzt) this.zza).zzi();
            }

            public zza zzj(Iterable<? extends Long> r2) {
                zzbu();
                zzt.zzO((zzt) this.zza, r2);
                return this;
            }

            public zza zzk(long r2) {
                zzbu();
                zzt.zzN((zzt) this.zza, r2);
                return this;
            }

            public zza zzl() {
                zzbu();
                zzt.zzab((zzt) this.zza);
                return this;
            }

            public zza zzm() {
                zzbu();
                zzt.zzaD((zzt) this.zza);
                return this;
            }

            public zza zzn() {
                zzbu();
                zzt.zzS((zzt) this.zza);
                return this;
            }

            public zza zzo() {
                zzbu();
                zzt.zzV((zzt) this.zza);
                return this;
            }

            public zza zzp() {
                zzbu();
                zzt.zzD((zzt) this.zza);
                return this;
            }

            public zza zzq() {
                zzbu();
                zzt.zzP((zzt) this.zza);
                return this;
            }

            public zza zzr() {
                zzbu();
                zzt.zzI((zzt) this.zza);
                return this;
            }

            public zza zzs() {
                zzbu();
                zzt.zzB((zzt) this.zza);
                return this;
            }

            public zza zzt() {
                zzbu();
                zzt.zzY((zzt) this.zza);
                return this;
            }

            public zza zzu() {
                zzbu();
                zzt.zzax((zzt) this.zza);
                return this;
            }

            public zza zzv() {
                zzbu();
                zzt.zzL((zzt) this.zza);
                return this;
            }

            public zza zzw() {
                zzbu();
                zzt.zzG((zzt) this.zza);
                return this;
            }

            public zza zzx() {
                zzbu();
                zzt.zzaA((zzt) this.zza);
                return this;
            }

            public zza zzy(zza r2) {
                zzbu();
                zzt.zzaa((zzt) this.zza, r2);
                return this;
            }

            public zza zzz(zzb r2) {
                zzbu();
                zzt.zzaC((zzt) this.zza, r2);
                return this;
            }
        }

        static {
            zzt r0 = new zzt();
            zzn = r0;
            zzhbo.zzca(zzt.class, r0);
        }

        private zzt() {
            this.zzv = "";
            this.zzx = 1000;
            this.zzz = zzhbo.zzbI();
        }

        static /* synthetic */ void zzA(zzt r0, int r1) {
            r0.zzcF(r1);
        }

        static /* synthetic */ void zzB(zzt r0) {
            r0.zzci();
        }

        static /* synthetic */ void zzC(zzt r0, String r1) {
            r0.zzcB(r1);
        }

        static /* synthetic */ void zzD(zzt r0) {
            r0.zzaK();
        }

        static /* synthetic */ void zzE(zzt r0, zzhac r1) {
            r0.zzcC(r1);
        }

        static /* synthetic */ void zzF(zzt r0, int r1) {
            r0.zzcJ(r1);
        }

        static /* synthetic */ void zzG(zzt r0) {
            r0.zzcm();
        }

        static /* synthetic */ void zzH(zzt r0, zzq r1) {
            r0.zzcE(r1);
        }

        static /* synthetic */ void zzI(zzt r0) {
            r0.zzch();
        }

        static /* synthetic */ void zzJ(zzt r0, zzar r1) {
            r0.zzcI(r1);
        }

        static /* synthetic */ void zzK(zzt r0, zzar r1) {
            r0.zzcv(r1);
        }

        static /* synthetic */ void zzL(zzt r0) {
            r0.zzcl();
        }

        static /* synthetic */ void zzM(zzt r0, int r1, long r2) {
            r0.zzcD(r1, r2);
        }

        static /* synthetic */ void zzN(zzt r0, long r1) {
            r0.zzaF(r1);
        }

        static /* synthetic */ void zzO(zzt r0, Iterable r1) {
            r0.zzaE(r1);
        }

        static /* synthetic */ void zzP(zzt r0) {
            r0.zzcg();
        }

        static /* synthetic */ void zzQ(zzt r0, zzm r1) {
            r0.zzcz(r1);
        }

        static /* synthetic */ void zzR(zzt r0, zzm r1) {
            r0.zzcr(r1);
        }

        static /* synthetic */ void zzS(zzt r0) {
            r0.zzaI();
        }

        static /* synthetic */ void zzT(zzt r0, zzo r1) {
            r0.zzcA(r1);
        }

        static /* synthetic */ void zzU(zzt r0, zzo r1) {
            r0.zzcs(r1);
        }

        static /* synthetic */ void zzV(zzt r0) {
            r0.zzaJ();
        }

        static /* synthetic */ void zzW(zzt r0, zzab r1) {
            r0.zzcG(r1);
        }

        static /* synthetic */ void zzX(zzt r0, zzab r1) {
            r0.zzct(r1);
        }

        static /* synthetic */ void zzY(zzt r0) {
            r0.zzcj();
        }

        static /* synthetic */ void zzZ(zzt r0, zza r1) {
            r0.zzcx(r1);
        }

        static /* synthetic */ void zzaA(zzt r0) {
            r0.zzcn();
        }

        static /* synthetic */ void zzaB(zzt r0, zzb r1) {
            r0.zzcy(r1);
        }

        static /* synthetic */ void zzaC(zzt r0, zzb r1) {
            r0.zzcq(r1);
        }

        static /* synthetic */ void zzaD(zzt r0) {
            r0.zzaH();
        }

        private void zzaE(Iterable<? extends Long> r2) {
            zzco();
            zzgzi.zzaQ(r2, this.zzz);
        }

        private void zzaF(long r2) {
            zzco();
            this.zzz.zzg(r2);
        }

        private void zzaG() {
            this.zzD = null;
            this.zzp &= -257;
        }

        private void zzaH() {
            this.zzG = null;
            this.zzp &= -2049;
        }

        private void zzaI() {
            this.zzA = null;
            this.zzp &= -33;
        }

        private void zzaJ() {
            this.zzB = null;
            this.zzp &= -65;
        }

        private void zzaK() {
            this.zzp &= -3;
            this.zzv = zzm().zzah();
        }

        static /* synthetic */ void zzaa(zzt r0, zza r1) {
            r0.zzcp(r1);
        }

        static /* synthetic */ void zzab(zzt r0) {
            r0.zzaG();
        }

        static /* synthetic */ void zzav(zzt r0, zzaf r1) {
            r0.zzcH(r1);
        }

        static /* synthetic */ void zzaw(zzt r0, zzaf r1) {
            r0.zzcu(r1);
        }

        static /* synthetic */ void zzax(zzt r0) {
            r0.zzck();
        }

        static /* synthetic */ void zzay(zzt r0, zzbl r1) {
            r0.zzcK(r1);
        }

        static /* synthetic */ void zzaz(zzt r0, zzbl r1) {
            r0.zzcw(r1);
        }

        private void zzcA(zzo r1) {
            r1.getClass();
            this.zzB = r1;
            this.zzp |= 64;
        }

        private void zzcB(String r2) {
            r2.getClass();
            this.zzp |= 2;
            this.zzv = r2;
        }

        private void zzcC(zzhac r1) {
            this.zzv = r1.zzy();
            this.zzp |= 2;
        }

        private void zzcD(int r2, long r3) {
            zzco();
            this.zzz.zzd(r2, r3);
        }

        private void zzcE(zzq r1) {
            this.zzx = r1.zza();
            this.zzp |= 8;
        }

        private void zzcF(int r2) {
            this.zzp |= 1;
            this.zzu = r2;
        }

        private void zzcG(zzab r1) {
            r1.getClass();
            this.zzC = r1;
            this.zzp |= TJ.FLAG_FORCESSE3;
        }

        private void zzcH(zzaf r1) {
            r1.getClass();
            this.zzE = r1;
            this.zzp |= 512;
        }

        private void zzcI(zzar r1) {
            r1.getClass();
            this.zzy = r1;
            this.zzp |= 16;
        }

        private void zzcJ(int r2) {
            this.zzp |= 4;
            this.zzw = r2;
        }

        private void zzcK(zzbl r1) {
            r1.getClass();
            this.zzF = r1;
            this.zzp |= Segment.SHARE_MINIMUM;
        }

        private void zzcg() {
            this.zzz = zzhbo.zzbI();
        }

        private void zzch() {
            this.zzp &= -9;
            this.zzx = 1000;
        }

        private void zzci() {
            this.zzp &= -2;
            this.zzu = 0;
        }

        private void zzcj() {
            this.zzC = null;
            this.zzp &= -129;
        }

        private void zzck() {
            this.zzE = null;
            this.zzp &= -513;
        }

        private void zzcl() {
            this.zzy = null;
            this.zzp &= -17;
        }

        private void zzcm() {
            this.zzp &= -5;
            this.zzw = 0;
        }

        private void zzcn() {
            this.zzF = null;
            this.zzp &= -1025;
        }

        private void zzco() {
            zzhbz r0 = this.zzz;
            if (r0.zzc() == true) goto L6;
            this.zzz = zzhbo.zzbJ(r0);
            return;
        }

        private void zzcp(zza r3) {
            r3.getClass();
            zza r0 = this.zzD;
            if (r0 != null) goto L5;
        L7:
            this.zzD = r3;
            this.zzp |= 256;
            return;
        L5:
            if (r0 == zza.zzg()) goto L7;
            zza.zzb r1 = zza.zze(r0);
            r1.zzbj(r3);
            r3 = r1.zzbo();
            goto L7
        }

        private void zzcq(zzb r3) {
            r3.getClass();
            zzb r0 = this.zzG;
            if (r0 != null) goto L5;
        L7:
            this.zzG = r3;
            this.zzp |= 2048;
            return;
        L5:
            if (r0 == zzb.zzg()) goto L7;
            zzb.zzc r1 = zzb.zze(r0);
            r1.zzbj(r3);
            r3 = r1.zzbo();
            goto L7
        }

        private void zzcr(zzm r3) {
            r3.getClass();
            zzm r0 = this.zzA;
            if (r0 != null) goto L5;
        L7:
            this.zzA = r3;
            this.zzp |= 32;
            return;
        L5:
            if (r0 == zzm.zzf()) goto L7;
            zzm.zza r1 = zzm.zzd(r0);
            r1.zzbj(r3);
            r3 = r1.zzbo();
            goto L7
        }

        private void zzcs(zzo r3) {
            r3.getClass();
            zzo r0 = this.zzB;
            if (r0 != null) goto L5;
        L7:
            this.zzB = r3;
            this.zzp |= 64;
            return;
        L5:
            if (r0 == zzo.zze()) goto L7;
            zzo.zza r1 = zzo.zzc(r0);
            r1.zzbj(r3);
            r3 = r1.zzbo();
            goto L7
        }

        private void zzct(zzab r3) {
            r3.getClass();
            zzab r0 = this.zzC;
            if (r0 != null) goto L5;
        L7:
            this.zzC = r3;
            this.zzp |= TJ.FLAG_FORCESSE3;
            return;
        L5:
            if (r0 == zzab.zzi()) goto L7;
            zzab.zza r1 = zzab.zzc(r0);
            r1.zzbj(r3);
            r3 = r1.zzbo();
            goto L7
        }

        private void zzcu(zzaf r3) {
            r3.getClass();
            zzaf r0 = this.zzE;
            if (r0 != null) goto L5;
        L7:
            this.zzE = r3;
            this.zzp |= 512;
            return;
        L5:
            if (r0 == zzaf.zzl()) goto L7;
            zzaf.zzc r1 = zzaf.zzj(r0);
            r1.zzbj(r3);
            r3 = r1.zzbo();
            goto L7
        }

        private void zzcv(zzar r3) {
            r3.getClass();
            zzar r0 = this.zzy;
            if (r0 != null) goto L5;
        L7:
            this.zzy = r3;
            this.zzp |= 16;
            return;
        L5:
            if (r0 == zzar.zzg()) goto L7;
            zzar.zza r1 = zzar.zze(r0);
            r1.zzbj(r3);
            r3 = r1.zzbo();
            goto L7
        }

        private void zzcw(zzbl r3) {
            r3.getClass();
            zzbl r0 = this.zzF;
            if (r0 != null) goto L5;
        L7:
            this.zzF = r3;
            this.zzp |= Segment.SHARE_MINIMUM;
            return;
        L5:
            if (r0 == zzbl.zzi()) goto L7;
            zzbl.zza r1 = zzbl.zzd(r0);
            r1.zzbj(r3);
            r3 = r1.zzbo();
            goto L7
        }

        private void zzcx(zza r1) {
            r1.getClass();
            this.zzD = r1;
            this.zzp |= 256;
        }

        private void zzcy(zzb r1) {
            r1.getClass();
            this.zzG = r1;
            this.zzp |= 2048;
        }

        private void zzcz(zzm r1) {
            r1.getClass();
            this.zzA = r1;
            this.zzp |= 32;
        }

        public static zza zzj() {
            return zzn.zzaZ();
        }

        public static zza zzk(zzt r1) {
            return zzn.zzba(r1);
        }

        static /* synthetic */ zzt zzl() {
            return zzn;
        }

        public static zzt zzm() {
            return zzn;
        }

        public static zzt zzn(InputStream r1) throws IOException {
            return (zzt) zzhbo.zzbk(zzn, r1);
        }

        public static zzt zzo(InputStream r1, zzhay r2) throws IOException {
            return (zzt) zzhbo.zzbl(zzn, r1, r2);
        }

        public static zzt zzp(zzhac r1) throws zzhcd {
            return (zzt) zzhbo.zzbm(zzn, r1);
        }

        public static zzt zzq(zzham r1) throws IOException {
            return (zzt) zzhbo.zzbn(zzn, r1);
        }

        public static zzt zzr(InputStream r1) throws IOException {
            return (zzt) zzhbo.zzbo(zzn, r1);
        }

        public static zzt zzs(ByteBuffer r1) throws zzhcd {
            return (zzt) zzhbo.zzbp(zzn, r1);
        }

        public static zzt zzt(byte[] r1) throws zzhcd {
            return (zzt) zzhbo.zzbq(zzn, r1);
        }

        public static zzt zzu(zzhac r1, zzhay r2) throws zzhcd {
            return (zzt) zzhbo.zzbr(zzn, r1, r2);
        }

        public static zzt zzv(zzham r1, zzhay r2) throws IOException {
            return (zzt) zzhbo.zzbs(zzn, r1, r2);
        }

        public static zzt zzw(InputStream r1, zzhay r2) throws IOException {
            return (zzt) zzhbo.zzbu(zzn, r1, r2);
        }

        public static zzt zzx(ByteBuffer r1, zzhay r2) throws zzhcd {
            return (zzt) zzhbo.zzbv(zzn, r1, r2);
        }

        public static zzt zzy(byte[] r1, zzhay r2) throws zzhcd {
            return (zzt) zzhbo.zzbx(zzn, r1, r2);
        }

        public static zzhdm<zzt> zzz() {
            return zzn.zzbM();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzu
        public int zza() {
            return this.zzz.size();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzu
        public zzab zzac() {
            zzab r0 = this.zzC;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzab.zzi();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzu
        public zzaf zzad() {
            zzaf r0 = this.zzE;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzaf.zzl();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzu
        public zzar zzae() {
            zzar r0 = this.zzy;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzar.zzg();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzu
        public zzbl zzaf() {
            zzbl r0 = this.zzF;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzbl.zzi();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzu
        public zzhac zzag() {
            return zzhac.zzw(this.zzv);
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzu
        public String zzah() {
            return this.zzv;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzu
        public List<Long> zzai() {
            return this.zzz;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzu
        public boolean zzaj() {
            if ((this.zzp & 256) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzu
        public boolean zzak() {
            if ((this.zzp & 2048) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzu
        public boolean zzal() {
            if ((this.zzp & 32) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzu
        public boolean zzam() {
            if ((this.zzp & 64) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzu
        public boolean zzan() {
            if ((this.zzp & 2) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzu
        public boolean zzao() {
            if ((this.zzp & 8) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzu
        public boolean zzap() {
            if ((this.zzp & 1) == 0) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzu
        public boolean zzaq() {
            if ((this.zzp & TJ.FLAG_FORCESSE3) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzu
        public boolean zzar() {
            if ((this.zzp & 512) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzu
        public boolean zzas() {
            if ((this.zzp & 16) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzu
        public boolean zzat() {
            if ((this.zzp & 4) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzu
        public boolean zzau() {
            if ((this.zzp & Segment.SHARE_MINIMUM) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzu
        public int zzb() {
            return this.zzu;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzu
        public int zzc() {
            return this.zzw;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzu
        public long zzd(int r3) {
            return this.zzz.zza(r3);
        }

        @Override // com.google.android.gms.internal.ads.zzhbo
        protected final Object zzde(zzhbn r2, Object r3, Object r4) {
            zzhbn r5 = zzhbn.zza;
            AnonymousClass1 r6 = null;
            switch(r2.ordinal()) {
                case 0: goto L29;
                case 1: goto L27;
                case 2: goto L26;
                case 3: goto L24;
                case 4: goto L22;
                case 5: goto L20;
                case 6: goto L6;
                default: goto L5;
            };
        L6:
            zzhdm<zzt> r7 = zzo;
            if (r7 == null) goto L9;
        L18:
            return r7;
        L9:
            monitor-enter(zzt.class);
            r7 = zzo;     // Catch: Throwable -> L15
            if (r7 != null) goto L13;
            r7 = new zzhbj(zzn);     // Catch: Throwable -> L15
            zzo = r7;     // Catch: Throwable -> L15
        L13:
            monitor-exit(zzt.class);     // Catch: Throwable -> L15
        L15:
            th = move-exception;
            throw th;
        L27:
            return null;
        L5:
            throw new UnsupportedOperationException();
        L20:
            return zzn;
        L22:
            return new zza(r6);
        L24:
            return new zzt();
        L26:
            return zzhbo.zzbR(zzn, "\u0001\r\u0000\u0001\t\u0015\r\u0000\u0001\u0000\tင\u0000\nဈ\u0001\u000bဋ\u0002\f᠌\u0003\rဉ\u0004\u000e\u0015\u000fဉ\u0005\u0010ဉ\u0006\u0011ဉ\u0007\u0012ဉ\b\u0013ဉ\t\u0014ဉ\n\u0015ဉ\u000b", new Object[]{"zzp", "zzu", "zzv", "zzw", "zzx", zzq.zze(), "zzy", "zzz", "zzA", "zzB", "zzC", "zzD", "zzE", "zzF", "zzG"});
        L29:
            return (byte) 1;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzu
        public zza zze() {
            zza r0 = this.zzD;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zza.zzg();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzu
        public zzb zzf() {
            zzb r0 = this.zzG;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzb.zzg();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzu
        public zzm zzg() {
            zzm r0 = this.zzA;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzm.zzf();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzu
        public zzo zzh() {
            zzo r0 = this.zzB;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzo.zze();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzu
        public zzq zzi() {
            zzq r0 = zzq.zzb(this.zzx);
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzq.zzc;
        }
    }

    public interface zzu extends zzhdf {
        int zza();

        zzab zzac();

        zzaf zzad();

        zzar zzae();

        zzbl zzaf();

        zzhac zzag();

        String zzah();

        List<Long> zzai();

        boolean zzaj();

        boolean zzak();

        boolean zzal();

        boolean zzam();

        boolean zzan();

        boolean zzao();

        boolean zzap();

        boolean zzaq();

        boolean zzar();

        boolean zzas();

        boolean zzat();

        boolean zzau();

        int zzb();

        int zzc();

        long zzd(int r1);

        zza zze();

        zzb zzf();

        zzm zzg();

        zzo zzh();

        zzq zzi();
    }

    public final class zzv extends zzhbo<zzv, zza> implements zzw {
        private static final zzv zze = null;
        private static volatile zzhdm<zzv> zzf;
        private int zzg;
        private String zzh;
        private int zzi;
        private zzhbw zzj;
        private zzap zzk;

        public final class zza extends zzhbi<zzv, zza> implements zzw {
            private zza() {
                super(zzv.zzf());
            }

            /* synthetic */ zza(AnonymousClass1 r1) {
                this();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzw
            public int zza(int r2) {
                return ((zzv) this.zza).zza(r2);
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzw
            public int zzb() {
                return ((zzv) this.zza).zzb();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzw
            public zzq zzc() {
                return ((zzv) this.zza).zzc();
            }

            public zza zzd(Iterable<? extends Integer> r2) {
                zzbu();
                zzv.zzI((zzv) this.zza, r2);
                return this;
            }

            public zza zze(int r2) {
                zzbu();
                zzv.zzH((zzv) this.zza, r2);
                return this;
            }

            public zza zzf() {
                zzbu();
                zzv.zzC((zzv) this.zza);
                return this;
            }

            public zza zzg() {
                zzbu();
                zzv.zzM((zzv) this.zza);
                return this;
            }

            public zza zzh() {
                zzbu();
                zzv.zzF((zzv) this.zza);
                return this;
            }

            public zza zzi() {
                zzbu();
                zzv.zzJ((zzv) this.zza);
                return this;
            }

            public zza zzj(zzap r2) {
                zzbu();
                zzv.zzL((zzv) this.zza, r2);
                return this;
            }

            public zza zzk(String r2) {
                zzbu();
                zzv.zzB((zzv) this.zza, r2);
                return this;
            }

            public zza zzl(zzhac r2) {
                zzbu();
                zzv.zzD((zzv) this.zza, r2);
                return this;
            }

            public zza zzm(zzap.zza r2) {
                zzbu();
                zzv.zzK((zzv) this.zza, r2.zzbn());
                return this;
            }

            public zza zzn(zzap r2) {
                zzbu();
                zzv.zzK((zzv) this.zza, r2);
                return this;
            }

            public zza zzo(zzq r2) {
                zzbu();
                zzv.zzE((zzv) this.zza, r2);
                return this;
            }

            public zza zzp(int r2, int r3) {
                zzbu();
                zzv.zzG((zzv) this.zza, r2, r3);
                return this;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzw
            public zzap zzq() {
                return ((zzv) this.zza).zzq();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzw
            public zzhac zzr() {
                return ((zzv) this.zza).zzr();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzw
            public String zzs() {
                return ((zzv) this.zza).zzs();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzw
            public List<Integer> zzt() {
                return Collections.unmodifiableList(((zzv) this.zza).zzt());
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzw
            public boolean zzu() {
                return ((zzv) this.zza).zzu();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzw
            public boolean zzv() {
                return ((zzv) this.zza).zzv();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzw
            public boolean zzw() {
                return ((zzv) this.zza).zzw();
            }
        }

        static {
            zzv r0 = new zzv();
            zze = r0;
            zzhbo.zzca(zzv.class, r0);
        }

        private zzv() {
            this.zzh = "";
            this.zzj = zzhbo.zzbG();
        }

        public static zzhdm<zzv> zzA() {
            return zze.zzbM();
        }

        static /* synthetic */ void zzB(zzv r0, String r1) {
            r0.zzV(r1);
        }

        static /* synthetic */ void zzC(zzv r0) {
            r0.zzP();
        }

        static /* synthetic */ void zzD(zzv r0, zzhac r1) {
            r0.zzW(r1);
        }

        static /* synthetic */ void zzE(zzv r0, zzq r1) {
            r0.zzY(r1);
        }

        static /* synthetic */ void zzF(zzv r0) {
            r0.zzR();
        }

        static /* synthetic */ void zzG(zzv r0, int r1, int r2) {
            r0.zzZ(r1, r2);
        }

        static /* synthetic */ void zzH(zzv r0, int r1) {
            r0.zzO(r1);
        }

        static /* synthetic */ void zzI(zzv r0, Iterable r1) {
            r0.zzN(r1);
        }

        static /* synthetic */ void zzJ(zzv r0) {
            r0.zzS();
        }

        static /* synthetic */ void zzK(zzv r0, zzap r1) {
            r0.zzX(r1);
        }

        static /* synthetic */ void zzL(zzv r0, zzap r1) {
            r0.zzU(r1);
        }

        static /* synthetic */ void zzM(zzv r0) {
            r0.zzQ();
        }

        private void zzN(Iterable<? extends Integer> r2) {
            zzT();
            zzgzi.zzaQ(r2, this.zzj);
        }

        private void zzO(int r2) {
            zzT();
            this.zzj.zzi(r2);
        }

        private void zzP() {
            this.zzg &= -2;
            this.zzh = zzg().zzs();
        }

        private void zzQ() {
            this.zzk = null;
            this.zzg &= -5;
        }

        private void zzR() {
            this.zzg &= -3;
            this.zzi = 0;
        }

        private void zzS() {
            this.zzj = zzhbo.zzbG();
        }

        private void zzT() {
            zzhbw r0 = this.zzj;
            if (r0.zzc() == true) goto L6;
            this.zzj = zzhbo.zzbH(r0);
            return;
        }

        private void zzU(zzap r3) {
            r3.getClass();
            zzap r0 = this.zzk;
            if (r0 != null) goto L5;
        L7:
            this.zzk = r3;
            this.zzg |= 4;
            return;
        L5:
            if (r0 == zzap.zzf()) goto L7;
            zzap.zza r1 = zzap.zzd(r0);
            r1.zzbj(r3);
            r3 = r1.zzbo();
            goto L7
        }

        private void zzV(String r2) {
            r2.getClass();
            this.zzg |= 1;
            this.zzh = r2;
        }

        private void zzW(zzhac r1) {
            this.zzh = r1.zzy();
            this.zzg |= 1;
        }

        private void zzX(zzap r1) {
            r1.getClass();
            this.zzk = r1;
            this.zzg |= 4;
        }

        private void zzY(zzq r1) {
            this.zzi = r1.zza();
            this.zzg |= 2;
        }

        private void zzZ(int r2, int r3) {
            zzT();
            this.zzj.zze(r2, r3);
        }

        public static zza zzd() {
            return zze.zzaZ();
        }

        public static zza zze(zzv r1) {
            return zze.zzba(r1);
        }

        static /* synthetic */ zzv zzf() {
            return zze;
        }

        public static zzv zzg() {
            return zze;
        }

        public static zzv zzh(InputStream r1) throws IOException {
            return (zzv) zzhbo.zzbk(zze, r1);
        }

        public static zzv zzi(InputStream r1, zzhay r2) throws IOException {
            return (zzv) zzhbo.zzbl(zze, r1, r2);
        }

        public static zzv zzj(zzhac r1) throws zzhcd {
            return (zzv) zzhbo.zzbm(zze, r1);
        }

        public static zzv zzk(zzham r1) throws IOException {
            return (zzv) zzhbo.zzbn(zze, r1);
        }

        public static zzv zzl(InputStream r1) throws IOException {
            return (zzv) zzhbo.zzbo(zze, r1);
        }

        public static zzv zzm(ByteBuffer r1) throws zzhcd {
            return (zzv) zzhbo.zzbp(zze, r1);
        }

        public static zzv zzn(byte[] r1) throws zzhcd {
            return (zzv) zzhbo.zzbq(zze, r1);
        }

        public static zzv zzo(zzhac r1, zzhay r2) throws zzhcd {
            return (zzv) zzhbo.zzbr(zze, r1, r2);
        }

        public static zzv zzp(zzham r1, zzhay r2) throws IOException {
            return (zzv) zzhbo.zzbs(zze, r1, r2);
        }

        public static zzv zzx(InputStream r1, zzhay r2) throws IOException {
            return (zzv) zzhbo.zzbu(zze, r1, r2);
        }

        public static zzv zzy(ByteBuffer r1, zzhay r2) throws zzhcd {
            return (zzv) zzhbo.zzbv(zze, r1, r2);
        }

        public static zzv zzz(byte[] r1, zzhay r2) throws zzhcd {
            return (zzv) zzhbo.zzbx(zze, r1, r2);
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzw
        public int zza(int r2) {
            return this.zzj.zzd(r2);
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzw
        public int zzb() {
            return this.zzj.size();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzw
        public zzq zzc() {
            zzq r0 = zzq.zzb(this.zzi);
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzq.zza;
        }

        @Override // com.google.android.gms.internal.ads.zzhbo
        protected final Object zzde(zzhbn r2, Object r3, Object r4) {
            zzhbn r5 = zzhbn.zza;
            AnonymousClass1 r6 = null;
            switch(r2.ordinal()) {
                case 0: goto L29;
                case 1: goto L27;
                case 2: goto L26;
                case 3: goto L24;
                case 4: goto L22;
                case 5: goto L20;
                case 6: goto L6;
                default: goto L5;
            };
        L6:
            zzhdm<zzv> r7 = zzf;
            if (r7 == null) goto L9;
        L18:
            return r7;
        L9:
            monitor-enter(zzv.class);
            r7 = zzf;     // Catch: Throwable -> L15
            if (r7 != null) goto L13;
            r7 = new zzhbj(zze);     // Catch: Throwable -> L15
            zzf = r7;     // Catch: Throwable -> L15
        L13:
            monitor-exit(zzv.class);     // Catch: Throwable -> L15
        L15:
            th = move-exception;
            throw th;
        L27:
            return null;
        L5:
            throw new UnsupportedOperationException();
        L20:
            return zze;
        L22:
            return new zza(r6);
        L24:
            return new zzv();
        L26:
            return zzhbo.zzbR(zze, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003\u0016\u0004ဉ\u0002", new Object[]{"zzg", "zzh", "zzi", zzq.zze(), "zzj", "zzk"});
        L29:
            return (byte) 1;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzw
        public zzap zzq() {
            zzap r0 = this.zzk;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzap.zzf();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzw
        public zzhac zzr() {
            return zzhac.zzw(this.zzh);
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzw
        public String zzs() {
            return this.zzh;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzw
        public List<Integer> zzt() {
            return this.zzj;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzw
        public boolean zzu() {
            if ((this.zzg & 1) == 0) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzw
        public boolean zzv() {
            if ((this.zzg & 4) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzw
        public boolean zzw() {
            if ((this.zzg & 2) == 0) goto L6;
            return true;
        L6:
            return false;
        }
    }

    public interface zzw extends zzhdf {
        int zza(int r1);

        int zzb();

        zzq zzc();

        zzap zzq();

        zzhac zzr();

        String zzs();

        List<Integer> zzt();

        boolean zzu();

        boolean zzv();

        boolean zzw();
    }

    public final class zzx extends zzhbo<zzx, zza> implements zzy {
        private static final zzx zzc = null;
        private static volatile zzhdm<zzx> zzd;
        private int zze;
        private int zzf;
        private zzhbw zzg;

        public final class zza extends zzhbi<zzx, zza> implements zzy {
            private zza() {
                super(zzx.zzf());
            }

            /* synthetic */ zza(AnonymousClass1 r1) {
                this();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzy
            public int zza(int r2) {
                return ((zzx) this.zza).zza(r2);
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzy
            public int zzb() {
                return ((zzx) this.zza).zzb();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzy
            public zzq zzc() {
                return ((zzx) this.zza).zzc();
            }

            public zza zzd(Iterable<? extends Integer> r2) {
                zzbu();
                zzx.zzA((zzx) this.zza, r2);
                return this;
            }

            public zza zze(int r2) {
                zzbu();
                zzx.zzz((zzx) this.zza, r2);
                return this;
            }

            public zza zzf() {
                zzbu();
                zzx.zzB((zzx) this.zza);
                return this;
            }

            public zza zzg() {
                zzbu();
                zzx.zzx((zzx) this.zza);
                return this;
            }

            public zza zzh(int r2, int r3) {
                zzbu();
                zzx.zzy((zzx) this.zza, r2, r3);
                return this;
            }

            public zza zzi(zzq r2) {
                zzbu();
                zzx.zzw((zzx) this.zza, r2);
                return this;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzy
            public List<Integer> zzj() {
                return Collections.unmodifiableList(((zzx) this.zza).zzj());
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzy
            public boolean zzk() {
                return ((zzx) this.zza).zzk();
            }
        }

        static {
            zzx r0 = new zzx();
            zzc = r0;
            zzhbo.zzca(zzx.class, r0);
        }

        private zzx() {
            this.zzg = zzhbo.zzbG();
        }

        static /* synthetic */ void zzA(zzx r0, Iterable r1) {
            r0.zzC(r1);
        }

        static /* synthetic */ void zzB(zzx r0) {
            r0.zzE();
        }

        private void zzC(Iterable<? extends Integer> r2) {
            zzG();
            zzgzi.zzaQ(r2, this.zzg);
        }

        private void zzD(int r2) {
            zzG();
            this.zzg.zzi(r2);
        }

        private void zzE() {
            this.zzg = zzhbo.zzbG();
        }

        private void zzF() {
            this.zze &= -2;
            this.zzf = 0;
        }

        private void zzG() {
            zzhbw r0 = this.zzg;
            if (r0.zzc() == true) goto L6;
            this.zzg = zzhbo.zzbH(r0);
            return;
        }

        private void zzH(int r2, int r3) {
            zzG();
            this.zzg.zze(r2, r3);
        }

        private void zzI(zzq r1) {
            this.zzf = r1.zza();
            this.zze |= 1;
        }

        public static zza zzd() {
            return zzc.zzaZ();
        }

        public static zza zze(zzx r1) {
            return zzc.zzba(r1);
        }

        static /* synthetic */ zzx zzf() {
            return zzc;
        }

        public static zzx zzg() {
            return zzc;
        }

        public static zzx zzh(InputStream r1) throws IOException {
            return (zzx) zzhbo.zzbk(zzc, r1);
        }

        public static zzx zzi(InputStream r1, zzhay r2) throws IOException {
            return (zzx) zzhbo.zzbl(zzc, r1, r2);
        }

        public static zzx zzl(zzhac r1) throws zzhcd {
            return (zzx) zzhbo.zzbm(zzc, r1);
        }

        public static zzx zzm(zzham r1) throws IOException {
            return (zzx) zzhbo.zzbn(zzc, r1);
        }

        public static zzx zzn(InputStream r1) throws IOException {
            return (zzx) zzhbo.zzbo(zzc, r1);
        }

        public static zzx zzo(ByteBuffer r1) throws zzhcd {
            return (zzx) zzhbo.zzbp(zzc, r1);
        }

        public static zzx zzp(byte[] r1) throws zzhcd {
            return (zzx) zzhbo.zzbq(zzc, r1);
        }

        public static zzx zzq(zzhac r1, zzhay r2) throws zzhcd {
            return (zzx) zzhbo.zzbr(zzc, r1, r2);
        }

        public static zzx zzr(zzham r1, zzhay r2) throws IOException {
            return (zzx) zzhbo.zzbs(zzc, r1, r2);
        }

        public static zzx zzs(InputStream r1, zzhay r2) throws IOException {
            return (zzx) zzhbo.zzbu(zzc, r1, r2);
        }

        public static zzx zzt(ByteBuffer r1, zzhay r2) throws zzhcd {
            return (zzx) zzhbo.zzbv(zzc, r1, r2);
        }

        public static zzx zzu(byte[] r1, zzhay r2) throws zzhcd {
            return (zzx) zzhbo.zzbx(zzc, r1, r2);
        }

        public static zzhdm<zzx> zzv() {
            return zzc.zzbM();
        }

        static /* synthetic */ void zzw(zzx r0, zzq r1) {
            r0.zzI(r1);
        }

        static /* synthetic */ void zzx(zzx r0) {
            r0.zzF();
        }

        static /* synthetic */ void zzy(zzx r0, int r1, int r2) {
            r0.zzH(r1, r2);
        }

        static /* synthetic */ void zzz(zzx r0, int r1) {
            r0.zzD(r1);
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzy
        public int zza(int r2) {
            return this.zzg.zzd(r2);
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzy
        public int zzb() {
            return this.zzg.size();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzy
        public zzq zzc() {
            zzq r0 = zzq.zzb(this.zzf);
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzq.zza;
        }

        @Override // com.google.android.gms.internal.ads.zzhbo
        protected final Object zzde(zzhbn r2, Object r3, Object r4) {
            zzhbn r5 = zzhbn.zza;
            AnonymousClass1 r6 = null;
            switch(r2.ordinal()) {
                case 0: goto L29;
                case 1: goto L27;
                case 2: goto L26;
                case 3: goto L24;
                case 4: goto L22;
                case 5: goto L20;
                case 6: goto L6;
                default: goto L5;
            };
        L6:
            zzhdm<zzx> r7 = zzd;
            if (r7 == null) goto L9;
        L18:
            return r7;
        L9:
            monitor-enter(zzx.class);
            r7 = zzd;     // Catch: Throwable -> L15
            if (r7 != null) goto L13;
            r7 = new zzhbj(zzc);     // Catch: Throwable -> L15
            zzd = r7;     // Catch: Throwable -> L15
        L13:
            monitor-exit(zzx.class);     // Catch: Throwable -> L15
        L15:
            th = move-exception;
            throw th;
        L27:
            return null;
        L5:
            throw new UnsupportedOperationException();
        L20:
            return zzc;
        L22:
            return new zza(r6);
        L24:
            return new zzx();
        L26:
            return zzhbo.zzbR(zzc, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001᠌\u0000\u0002\u0016", new Object[]{"zze", "zzf", zzq.zze(), "zzg"});
        L29:
            return (byte) 1;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzy
        public List<Integer> zzj() {
            return this.zzg;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzy
        public boolean zzk() {
            if ((this.zze & 1) == 0) goto L5;
            return true;
        L5:
            return false;
        }
    }

    public interface zzy extends zzhdf {
        int zza(int r1);

        int zzb();

        zzq zzc();

        List<Integer> zzj();

        boolean zzk();
    }

    public final class zzz extends zzhbo<zzz, zza> implements zzaa {
        private static final zzz zze = null;
        private static volatile zzhdm<zzz> zzf;
        private int zzg;
        private zzv zzh;
        private zzhca<zzan> zzi;
        private int zzj;
        private zzap zzk;

        public final class zza extends zzhbi<zzz, zza> implements zzaa {
            private zza() {
                super(zzz.zzf());
            }

            /* synthetic */ zza(AnonymousClass1 r1) {
                this();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzaa
            public boolean zzA() {
                return ((zzz) this.zza).zzA();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzaa
            public boolean zzB() {
                return ((zzz) this.zza).zzB();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzaa
            public int zza() {
                return ((zzz) this.zza).zza();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzaa
            public zzq zzb() {
                return ((zzz) this.zza).zzb();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzaa
            public zzv zzc() {
                return ((zzz) this.zza).zzc();
            }

            public zza zzd(Iterable<? extends zzan> r2) {
                zzbu();
                zzz.zzI((zzz) this.zza, r2);
                return this;
            }

            public zza zze(zzan.zza r2) {
                zzbu();
                zzz.zzG((zzz) this.zza, r2.zzbn());
                return this;
            }

            public zza zzf(zzan r2) {
                zzbu();
                zzz.zzG((zzz) this.zza, r2);
                return this;
            }

            public zza zzg(int r2, zzan.zza r3) {
                zzbu();
                zzz.zzH((zzz) this.zza, r2, r3.zzbn());
                return this;
            }

            public zza zzh(int r2, zzan r3) {
                zzbu();
                zzz.zzH((zzz) this.zza, r2, r3);
                return this;
            }

            public zza zzi() {
                zzbu();
                zzz.zzE((zzz) this.zza);
                return this;
            }

            public zza zzj() {
                zzbu();
                zzz.zzP((zzz) this.zza);
                return this;
            }

            public zza zzk() {
                zzbu();
                zzz.zzM((zzz) this.zza);
                return this;
            }

            public zza zzl() {
                zzbu();
                zzz.zzJ((zzz) this.zza);
                return this;
            }

            public zza zzm(zzv r2) {
                zzbu();
                zzz.zzD((zzz) this.zza, r2);
                return this;
            }

            public zza zzn(zzap r2) {
                zzbu();
                zzz.zzO((zzz) this.zza, r2);
                return this;
            }

            public zza zzo(int r2) {
                zzbu();
                zzz.zzK((zzz) this.zza, r2);
                return this;
            }

            public zza zzp(zzv.zza r2) {
                zzbu();
                zzz.zzC((zzz) this.zza, r2.zzbn());
                return this;
            }

            public zza zzq(zzv r2) {
                zzbu();
                zzz.zzC((zzz) this.zza, r2);
                return this;
            }

            public zza zzr(zzap.zza r2) {
                zzbu();
                zzz.zzN((zzz) this.zza, r2.zzbn());
                return this;
            }

            public zza zzs(zzap r2) {
                zzbu();
                zzz.zzN((zzz) this.zza, r2);
                return this;
            }

            public zza zzt(zzq r2) {
                zzbu();
                zzz.zzL((zzz) this.zza, r2);
                return this;
            }

            public zza zzu(int r2, zzan.zza r3) {
                zzbu();
                zzz.zzF((zzz) this.zza, r2, r3.zzbn());
                return this;
            }

            public zza zzv(int r2, zzan r3) {
                zzbu();
                zzz.zzF((zzz) this.zza, r2, r3);
                return this;
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzaa
            public zzan zzw(int r2) {
                return ((zzz) this.zza).zzw(r2);
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzaa
            public zzap zzx() {
                return ((zzz) this.zza).zzx();
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzaa
            public List<zzan> zzy() {
                return Collections.unmodifiableList(((zzz) this.zza).zzy());
            }

            @Override // com.google.android.gms.internal.ads.zzbdv.zzaa
            public boolean zzz() {
                return ((zzz) this.zza).zzz();
            }
        }

        static {
            zzz r0 = new zzz();
            zze = r0;
            zzhbo.zzca(zzz.class, r0);
        }

        private zzz() {
            this.zzi = zzhbo.zzbK();
        }

        static /* synthetic */ void zzC(zzz r0, zzv r1) {
            r0.zzab(r1);
        }

        static /* synthetic */ void zzD(zzz r0, zzv r1) {
            r0.zzY(r1);
        }

        static /* synthetic */ void zzE(zzz r0) {
            r0.zzT();
        }

        static /* synthetic */ void zzF(zzz r0, int r1, zzan r2) {
            r0.zzae(r1, r2);
        }

        static /* synthetic */ void zzG(zzz r0, zzan r1) {
            r0.zzR(r1);
        }

        static /* synthetic */ void zzH(zzz r0, int r1, zzan r2) {
            r0.zzS(r1, r2);
        }

        static /* synthetic */ void zzI(zzz r0, Iterable r1) {
            r0.zzQ(r1);
        }

        static /* synthetic */ void zzJ(zzz r0) {
            r0.zzW();
        }

        static /* synthetic */ void zzK(zzz r0, int r1) {
            r0.zzaa(r1);
        }

        static /* synthetic */ void zzL(zzz r0, zzq r1) {
            r0.zzad(r1);
        }

        static /* synthetic */ void zzM(zzz r0) {
            r0.zzV();
        }

        static /* synthetic */ void zzN(zzz r0, zzap r1) {
            r0.zzac(r1);
        }

        static /* synthetic */ void zzO(zzz r0, zzap r1) {
            r0.zzZ(r1);
        }

        static /* synthetic */ void zzP(zzz r0) {
            r0.zzU();
        }

        private void zzQ(Iterable<? extends zzan> r2) {
            zzX();
            zzgzi.zzaQ(r2, this.zzi);
        }

        private void zzR(zzan r2) {
            r2.getClass();
            zzX();
            this.zzi.add(r2);
        }

        private void zzS(int r2, zzan r3) {
            r3.getClass();
            zzX();
            this.zzi.add(r2, r3);
        }

        private void zzT() {
            this.zzh = null;
            this.zzg &= -2;
        }

        private void zzU() {
            this.zzk = null;
            this.zzg &= -5;
        }

        private void zzV() {
            this.zzg &= -3;
            this.zzj = 0;
        }

        private void zzW() {
            this.zzi = zzhbo.zzbK();
        }

        private void zzX() {
            zzhca<zzan> r0 = this.zzi;
            if (r0.zzc() == true) goto L6;
            this.zzi = zzhbo.zzbL(r0);
            return;
        }

        private void zzY(zzv r3) {
            r3.getClass();
            zzv r0 = this.zzh;
            if (r0 != null) goto L5;
        L7:
            this.zzh = r3;
            this.zzg |= 1;
            return;
        L5:
            if (r0 == zzv.zzg()) goto L7;
            zzv.zza r1 = zzv.zze(r0);
            r1.zzbj(r3);
            r3 = r1.zzbo();
            goto L7
        }

        private void zzZ(zzap r3) {
            r3.getClass();
            zzap r0 = this.zzk;
            if (r0 != null) goto L5;
        L7:
            this.zzk = r3;
            this.zzg |= 4;
            return;
        L5:
            if (r0 == zzap.zzf()) goto L7;
            zzap.zza r1 = zzap.zzd(r0);
            r1.zzbj(r3);
            r3 = r1.zzbo();
            goto L7
        }

        private void zzaa(int r2) {
            zzX();
            this.zzi.remove(r2);
        }

        private void zzab(zzv r1) {
            r1.getClass();
            this.zzh = r1;
            this.zzg |= 1;
        }

        private void zzac(zzap r1) {
            r1.getClass();
            this.zzk = r1;
            this.zzg |= 4;
        }

        private void zzad(zzq r1) {
            this.zzj = r1.zza();
            this.zzg |= 2;
        }

        private void zzae(int r2, zzan r3) {
            r3.getClass();
            zzX();
            this.zzi.set(r2, r3);
        }

        public static zza zzd() {
            return zze.zzaZ();
        }

        public static zza zze(zzz r1) {
            return zze.zzba(r1);
        }

        static /* synthetic */ zzz zzf() {
            return zze;
        }

        public static zzz zzg() {
            return zze;
        }

        public static zzz zzh(InputStream r1) throws IOException {
            return (zzz) zzhbo.zzbk(zze, r1);
        }

        public static zzz zzi(InputStream r1, zzhay r2) throws IOException {
            return (zzz) zzhbo.zzbl(zze, r1, r2);
        }

        public static zzz zzj(zzhac r1) throws zzhcd {
            return (zzz) zzhbo.zzbm(zze, r1);
        }

        public static zzz zzk(zzham r1) throws IOException {
            return (zzz) zzhbo.zzbn(zze, r1);
        }

        public static zzz zzl(InputStream r1) throws IOException {
            return (zzz) zzhbo.zzbo(zze, r1);
        }

        public static zzz zzm(ByteBuffer r1) throws zzhcd {
            return (zzz) zzhbo.zzbp(zze, r1);
        }

        public static zzz zzn(byte[] r1) throws zzhcd {
            return (zzz) zzhbo.zzbq(zze, r1);
        }

        public static zzz zzo(zzhac r1, zzhay r2) throws zzhcd {
            return (zzz) zzhbo.zzbr(zze, r1, r2);
        }

        public static zzz zzp(zzham r1, zzhay r2) throws IOException {
            return (zzz) zzhbo.zzbs(zze, r1, r2);
        }

        public static zzz zzq(InputStream r1, zzhay r2) throws IOException {
            return (zzz) zzhbo.zzbu(zze, r1, r2);
        }

        public static zzz zzr(ByteBuffer r1, zzhay r2) throws zzhcd {
            return (zzz) zzhbo.zzbv(zze, r1, r2);
        }

        public static zzz zzs(byte[] r1, zzhay r2) throws zzhcd {
            return (zzz) zzhbo.zzbx(zze, r1, r2);
        }

        public static zzhdm<zzz> zzu() {
            return zze.zzbM();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzaa
        public boolean zzA() {
            if ((this.zzg & 4) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzaa
        public boolean zzB() {
            if ((this.zzg & 2) == 0) goto L6;
            return true;
        L6:
            return false;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzaa
        public int zza() {
            return this.zzi.size();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzaa
        public zzq zzb() {
            zzq r0 = zzq.zzb(this.zzj);
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzq.zza;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzaa
        public zzv zzc() {
            zzv r0 = this.zzh;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzv.zzg();
        }

        @Override // com.google.android.gms.internal.ads.zzhbo
        protected final Object zzde(zzhbn r2, Object r3, Object r4) {
            zzhbn r5 = zzhbn.zza;
            AnonymousClass1 r6 = null;
            switch(r2.ordinal()) {
                case 0: goto L29;
                case 1: goto L27;
                case 2: goto L26;
                case 3: goto L24;
                case 4: goto L22;
                case 5: goto L20;
                case 6: goto L6;
                default: goto L5;
            };
        L6:
            zzhdm<zzz> r7 = zzf;
            if (r7 == null) goto L9;
        L18:
            return r7;
        L9:
            monitor-enter(zzz.class);
            r7 = zzf;     // Catch: Throwable -> L15
            if (r7 != null) goto L13;
            r7 = new zzhbj(zze);     // Catch: Throwable -> L15
            zzf = r7;     // Catch: Throwable -> L15
        L13:
            monitor-exit(zzz.class);     // Catch: Throwable -> L15
        L15:
            th = move-exception;
            throw th;
        L27:
            return null;
        L5:
            throw new UnsupportedOperationException();
        L20:
            return zze;
        L22:
            return new zza(r6);
        L24:
            return new zzz();
        L26:
            return zzhbo.zzbR(zze, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ဉ\u0000\u0002\u001b\u0003᠌\u0001\u0004ဉ\u0002", new Object[]{"zzg", "zzh", "zzi", zzan.class, "zzj", zzq.zze(), "zzk"});
        L29:
            return (byte) 1;
        }

        public zzao zzt(int r2) {
            return this.zzi.get(r2);
        }

        public List<? extends zzao> zzv() {
            return this.zzi;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzaa
        public zzan zzw(int r2) {
            return this.zzi.get(r2);
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzaa
        public zzap zzx() {
            zzap r0 = this.zzk;
            if (r0 == null) goto L5;
            return r0;
        L5:
            return zzap.zzf();
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzaa
        public List<zzan> zzy() {
            return this.zzi;
        }

        @Override // com.google.android.gms.internal.ads.zzbdv.zzaa
        public boolean zzz() {
            if ((this.zzg & 1) == 0) goto L5;
            return true;
        L5:
            return false;
        }
    }

    static {
    }

    private zzbdv() {
    }

    public static void zza(zzhay r0) {
    }
}
