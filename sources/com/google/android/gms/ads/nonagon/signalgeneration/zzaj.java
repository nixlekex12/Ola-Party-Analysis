package com.google.android.gms.ads.nonagon.signalgeneration;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Point;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.browser.customtabs.c;
import androidx.browser.customtabs.d;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.ads.internal.util.zzbz;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzaxd;
import com.google.android.gms.internal.ads.zzaxe;
import com.google.android.gms.internal.ads.zzbeg;
import com.google.android.gms.internal.ads.zzbep;
import com.google.android.gms.internal.ads.zzbfq;
import com.google.android.gms.internal.ads.zzbgd;
import com.google.android.gms.internal.ads.zzbgp;
import com.google.android.gms.internal.ads.zzbvv;
import com.google.android.gms.internal.ads.zzbwe;
import com.google.android.gms.internal.ads.zzcbd;
import com.google.android.gms.internal.ads.zzcbf;
import com.google.android.gms.internal.ads.zzcbk;
import com.google.android.gms.internal.ads.zzcci;
import com.google.android.gms.internal.ads.zzcjd;
import com.google.android.gms.internal.ads.zzcyt;
import com.google.android.gms.internal.ads.zzdfa;
import com.google.android.gms.internal.ads.zzdqs;
import com.google.android.gms.internal.ads.zzdul;
import com.google.android.gms.internal.ads.zzdvh;
import com.google.android.gms.internal.ads.zzfhm;
import com.google.android.gms.internal.ads.zzfhs;
import com.google.android.gms.internal.ads.zzfin;
import com.google.android.gms.internal.ads.zzfmb;
import com.google.android.gms.internal.ads.zzfmc;
import com.google.android.gms.internal.ads.zzfmn;
import com.google.android.gms.internal.ads.zzfmq;
import com.google.android.gms.internal.ads.zzfmu;
import com.google.android.gms.internal.ads.zzfoe;
import com.google.android.gms.internal.ads.zzfyv;
import com.google.android.gms.internal.ads.zzgfk;
import com.google.android.gms.internal.ads.zzgft;
import com.google.android.gms.internal.ads.zzgge;
import com.google.common.util.concurrent.m;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaj extends zzcbf {
    protected static final List zza = null;
    protected static final List zzb = null;
    protected static final List zzc = null;
    protected static final List zzd = null;
    public static final /* synthetic */ int zze = 0;
    private final String zzA;
    private final List zzB;
    private final List zzC;
    private final List zzD;
    private final List zzE;
    private final AtomicBoolean zzF;
    private final AtomicBoolean zzG;
    private final AtomicInteger zzH;
    private final zzbfq zzI;
    private final zze zzJ;
    private final zzcjd zzf;
    private Context zzg;
    private final zzaxd zzh;
    private final zzfhs zzi;
    private final zzfin zzj;
    private final zzgge zzk;
    private final ScheduledExecutorService zzl;

    @Nullable
    private zzbwe zzm;
    private Point zzn;
    private Point zzo;
    private final zzdvh zzp;
    private final zzfoe zzq;
    private final boolean zzr;
    private final boolean zzs;
    private final boolean zzt;
    private final boolean zzu;
    private final String zzv;
    private final String zzw;
    private final AtomicInteger zzx;
    private final VersionInfoParcel zzy;
    private String zzz;

    static {
        zza = new ArrayList(Arrays.asList(new String[]{"/aclk", "/pcs/click", "/dbm/clk"}));
        zzb = new ArrayList(Arrays.asList(new String[]{".doubleclick.net", ".googleadservices.com"}));
        zzc = new ArrayList(Arrays.asList(new String[]{"/pagead/adview", "/pcs/view", "/pagead/conversion", "/dbm/ad"}));
        zzd = new ArrayList(Arrays.asList(new String[]{".doubleclick.net", ".googleadservices.com", ".googlesyndication.com"}));
    }

    public zzaj(zzcjd r3, Context r4, zzaxd r5, zzfin r6, zzgge r7, ScheduledExecutorService r8, zzdvh r9, zzfoe r10, VersionInfoParcel r11, zzbfq r12, zzfhs r13, zze r14) {
        this.zzn = new Point();
        this.zzo = new Point();
        this.zzx = new AtomicInteger(0);
        this.zzF = new AtomicBoolean(false);
        this.zzG = new AtomicBoolean(false);
        this.zzH = new AtomicInteger(0);
        this.zzf = r3;
        this.zzg = r4;
        this.zzh = r5;
        this.zzi = r13;
        this.zzj = r6;
        this.zzk = r7;
        this.zzl = r8;
        this.zzp = r9;
        this.zzq = r10;
        this.zzy = r11;
        this.zzI = r12;
        zzbeg r15 = zzbep.zzhu;
        this.zzr = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r15)).booleanValue();
        zzbeg r16 = zzbep.zzht;
        this.zzs = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r16)).booleanValue();
        zzbeg r17 = zzbep.zzhw;
        this.zzt = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r17)).booleanValue();
        zzbeg r18 = zzbep.zzhy;
        this.zzu = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r18)).booleanValue();
        zzbeg r19 = zzbep.zzhx;
        this.zzv = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r19);
        zzbeg r20 = zzbep.zzhz;
        this.zzw = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r20);
        zzbeg r21 = zzbep.zzhA;
        this.zzA = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r21);
        this.zzJ = r14;
        zzbeg r22 = zzbep.zzhB;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r22)).booleanValue() == false) goto L7;
        zzbeg r23 = zzbep.zzhC;
        this.zzB = zzaa((String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r23));
        zzbeg r24 = zzbep.zzhD;
        this.zzC = zzaa((String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r24));
        zzbeg r25 = zzbep.zzhE;
        this.zzD = zzaa((String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r25));
        zzbeg r26 = zzbep.zzhF;
        List r27 = zzaa((String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r26));
    L5:
        this.zzE = r27;
        return;
    L7:
        this.zzB = zza;
        this.zzC = zzb;
        this.zzD = zzc;
        r27 = zzd;
        goto L5
    }

    static /* bridge */ /* synthetic */ String zzA(zzaj r0) {
        return r0.zzv;
    }

    static /* bridge */ /* synthetic */ AtomicBoolean zzD(zzaj r0) {
        return r0.zzG;
    }

    static /* bridge */ /* synthetic */ AtomicInteger zzE(zzaj r0) {
        return r0.zzH;
    }

    static /* bridge */ /* synthetic */ AtomicInteger zzF(zzaj r0) {
        return r0.zzx;
    }

    static /* bridge */ /* synthetic */ void zzG(zzaj r0, String r1) {
        r0.zzz = r1;
    }

    static /* bridge */ /* synthetic */ void zzH(zzaj r1, List r2) {
        Iterator r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L12;
        if (r1.zzO((Uri) r3.next()) == false) goto L4;
        r1.zzx.getAndIncrement();
        return;
    }

    static /* bridge */ /* synthetic */ void zzI(zzaj r0) {
        r0.zzT();
    }

    static /* bridge */ /* synthetic */ boolean zzK(zzaj r0) {
        return r0.zzu;
    }

    static /* bridge */ /* synthetic */ boolean zzL(zzaj r0) {
        return r0.zzt;
    }

    static /* bridge */ /* synthetic */ boolean zzM(zzaj r0) {
        return r0.zzs;
    }

    static /* bridge */ /* synthetic */ boolean zzN(zzaj r0) {
        return r0.zzr;
    }

    static final /* synthetic */ Uri zzQ(Uri r1, String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return r1;
    L5:
        return zzZ(r1, "nas", r2);
    }

    private final zzr zzR(Context r8, String r9, String r10, com.google.android.gms.ads.internal.client.zzq r11, com.google.android.gms.ads.internal.client.zzl r12, Bundle r13) {
        zzfhm r0 = new zzfhm();
        if ("REWARDED".equals(r10) == false) goto L6;
        r0.zzp().zza(2);
    L8:
        zzq r2 = this.zzf.zzp();
        zzcyt r6 = new zzcyt();
        r6.zze(r8);
        if (r9 != null) goto L11;
        r9 = "adUnitId";
    L11:
        r0.zzt(r9);
        if (r12 != null) goto L14;
        r12 = new com.google.android.gms.ads.internal.client.zzm().zza();
    L14:
        r0.zzH(r12);
        if (r11 == null) goto L17;
    L45:
        r0.zzs(r11);
        r0.zzz(true);
        r0.zzA(r13);
        r6.zzi(r0.zzJ());
        r2.zza(r6.zzj());
        zzam r14 = new zzam();
        r14.zza(r10);
        r2.zzb(new zzao(r14, null));
        new zzdfa();
        return r2.zzc();
    L17:
        switch(r10.hashCode()) {
            case -1999289321: goto L32;
            case -428325382: goto L29;
            case 543046670: goto L26;
            case 1854800829: goto L23;
            case 1951953708: goto L20;
            default: goto L34;
        };
    L34:
        byte r15 = -1;
    L35:
        if (r15 == 0) goto L44;
        if (r15 == 1) goto L43;
        if (r15 == 2) goto L43;
        if (r15 == 3) goto L42;
        if (r15 == 4) goto L41;
        r11 = new com.google.android.gms.ads.internal.client.zzq();
        goto L45
    L41:
        r11 = com.google.android.gms.ads.internal.client.zzq.zzb();
        goto L45
    L42:
        r11 = com.google.android.gms.ads.internal.client.zzq.zzc();
    L43:
        r11 = com.google.android.gms.ads.internal.client.zzq.zzd();
        goto L45
    L44:
        r11 = new com.google.android.gms.ads.internal.client.zzq(r8, AdSize.BANNER);
        goto L45
    L20:
        if (r10.equals("BANNER") == false) goto L34;
        r15 = 0;
        goto L35
    L23:
        if (r10.equals("REWARDED_INTERSTITIAL") == false) goto L34;
        r15 = 2;
        goto L35
    L26:
        if (r10.equals("REWARDED") == false) goto L34;
        r15 = 1;
        goto L35
    L29:
        if (r10.equals("APP_OPEN_AD") == false) goto L34;
        r15 = 4;
        goto L35
    L32:
        if (r10.equals("NATIVE") == false) goto L34;
        r15 = 3;
        goto L35
    L6:
        if ("REWARDED_INTERSTITIAL".equals(r10) == false) goto L8;
        r0.zzp().zza(3);
        goto L8
    }

    private final m zzS(final String r5) {
        final zzdqs[] r0 = new zzdqs[1];
        m r6 = zzgft.zzn(this.zzj.zza(), new zzu(this, r0, r5), this.zzk);
        r6.addListener(new zzv(this, r0), this.zzk);
        return zzgft.zze(zzgft.zzm((zzgfk) zzgft.zzo(zzgfk.zzu(r6), ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzhL)).intValue(), TimeUnit.MILLISECONDS, this.zzl), new zzab(), this.zzk), Exception.class, new zzac(), this.zzk);
    }

    private final void zzT() {
        if (((Boolean) zzbgp.zza.zze()).booleanValue() == false) goto L6;
        this.zzJ.zzb();
        return;
    L6:
        zzbeg r0 = zzbep.zzlb;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L9;
        m r1 = zzgft.zzk(new zzs(this), zzcci.zza);
    L10:
        zzgft.zzr(r1, new zzai(this), this.zzf.zzB());
        return;
    L9:
        r1 = zzR(this.zzg, null, AdFormat.BANNER.name(), null, null, new Bundle()).zzb();
        goto L10
    }

    private final void zzU() {
        zzbeg r0 = zzbep.zzjB;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L12;
        zzbeg r1 = zzbep.zzjE;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == true) goto L13;
        zzbeg r2 = zzbep.zzjI;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r2)).booleanValue() == true) goto L9;
    L10:
        zzT();
        return;
    L9:
        if (this.zzF.getAndSet(true) == false) goto L10;
        return;
    L13:
        return;
    }

    private final void zzV(List r5, final IObjectWrapper r6, zzbvv r7, boolean r8) {
        zzbeg r0 = zzbep.zzhK;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L10;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("The updating URL feature is not enabled.");
        r7.zze("The updating URL feature is not enabled.");     // Catch: RemoteException -> L7
        return;
    L7:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
        return;
    L10:
        Iterator r1 = r5.iterator();
        int r2 = 0;
    L12:
        if (r1.hasNext() == false) goto L17;
        if (zzO((Uri) r1.next()) == false) goto L12;
        r2 = r2 + 1;
        goto L12
    L17:
        if (r2 <= 1) goto L19;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Multiple google urls found: ".concat(String.valueOf(r5)));
    L19:
        ArrayList r3 = new ArrayList();
        Iterator r9 = r5.iterator();
    L21:
        if (r9.hasNext() == false) goto L30;
        final Uri r4 = (Uri) r9.next();
        if (zzO(r4) == true) goto L25;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Not a Google URL: ".concat(String.valueOf(r4)));
        m r10 = zzgft.zzh(r4);
    L29:
        r3.add(r10);
        goto L21
    L25:
        r10 = this.zzk.zzb(new zzw(this, r4, r6));
        if (zzY() == false) goto L28;
        r10 = zzgft.zzn(r10, new zzx(this), this.zzk);
        goto L29
    L28:
        com.google.android.gms.ads.internal.util.client.zzm.zzi("Asset view map is empty.");
        goto L29
    L30:
        zzgft.zzr(zzgft.zzd(r3), new zzah(this, r7, r8), this.zzf.zzB());
    }

    private final void zzW(final List r3, final IObjectWrapper r4, zzbvv r5, boolean r6) {
        zzbeg r0 = zzbep.zzhK;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L15;
        m r7 = this.zzk.zzb(new zzad(this, r3, r4));
        if (zzY() == false) goto L12;
        r7 = zzgft.zzn(r7, new zzae(this), this.zzk);
    L13:
        zzgft.zzr(r7, new zzag(this, r5, r6), this.zzf.zzB());
        return;
    L12:
        com.google.android.gms.ads.internal.util.client.zzm.zzi("Asset view map is empty.");
        goto L13
    L15:
        r5.zze("The updating URL feature is not enabled.");     // Catch: RemoteException -> L6
        return;
    L6:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("", e);
    }

    private static boolean zzX(@NonNull Uri r4, List r5, List r6) {
        String r0 = r4.getHost();
        String r7 = r4.getPath();
        if (r0 == null) goto L18;
        if (r7 == null) goto L18;
        Iterator r8 = r5.iterator();
    L8:
        if (r8.hasNext() == false) goto L18;
        if (r7.contains((String) r8.next()) == false) goto L8;
        Iterator r2 = r6.iterator();
    L13:
        if (r2.hasNext() == false) goto L8;
        if (r0.endsWith((String) r2.next()) == false) goto L13;
        return true;
    L18:
        return false;
    }

    private final boolean zzY() {
        zzbwe r0 = this.zzm;
        if (r0 == null) goto L10;
        Map r1 = r0.zzb;
        if (r1 != null) goto L7;
        return false;
    L7:
        if (r1.isEmpty() == true) goto L13;
        return true;
    L13:
        return false;
    L10:
        return false;
    }

    private static final Uri zzZ(Uri r3, String r4, String r5) {
        String r0 = r3.toString();
        int r1 = r0.indexOf("&adurl=");
        if (r1 != (-1)) goto L5;
        r1 = r0.indexOf("?adurl=");
    L5:
        if (r1 == (-1)) goto L9;
        int r2 = r1 + 1;
        return Uri.parse(r0.substring(0, r2) + r4 + ContainerUtils.KEY_VALUE_DELIMITER + r5 + ContainerUtils.FIELD_DELIMITER + r0.substring(r2));
    L9:
        return r3.buildUpon().appendQueryParameter(r4, r5).build();
    }

    private static final List zzaa(String r5) {
        String[] r6 = TextUtils.split(r5, ",");
        ArrayList r0 = new ArrayList();
        int r1 = r6.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L8;
        String r3 = r6[r2];
        if (zzfyv.zzd(r3) == true) goto L7;
        r0.add(r3);
    L7:
        r2 = r2 + 1;
        goto L3
    L8:
        return r0;
    }

    static /* bridge */ /* synthetic */ Context zzc(zzaj r0) {
        return r0.zzg;
    }

    static /* bridge */ /* synthetic */ Uri zzd(zzaj r0, Uri r1, String r2, String r3) {
        return zzZ(r1, r2, "1");
    }

    static /* bridge */ /* synthetic */ VersionInfoParcel zzo(zzaj r0) {
        return r0.zzy;
    }

    static /* bridge */ /* synthetic */ zzdvh zzp(zzaj r0) {
        return r0.zzp;
    }

    static /* bridge */ /* synthetic */ zzfmn zzr(m r3, zzcbk r4) {
        if (zzfmq.zza() == true) goto L5;
        return null;
    L5:
        if (((Boolean) zzbgd.zze.zze()).booleanValue() == false) goto L20;
        zzfmn r5 = ((zzr) zzgft.zzp(r3)).zza();     // Catch: ExecutionException -> L13
        r5.zze(new ArrayList(Collections.singletonList(r4.zzb)));     // Catch: ExecutionException -> L13
        com.google.android.gms.ads.internal.client.zzl r0 = r4.zzd;     // Catch: ExecutionException -> L13
        if (r0 != null) goto L10;
        String r1 = "";
    L11:
        r5.zzb(r1);     // Catch: ExecutionException -> L13
        r5.zzg(r4.zzd.zzm);     // Catch: ExecutionException -> L13
        return r5;
    L10:
        r1 = r0.zzp;     // Catch: ExecutionException -> L13
    L13:
        e = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "SignalGeneratorImpl.getConfiguredCriticalUserJourney");
        return null;
    L20:
        return null;
    }

    static /* bridge */ /* synthetic */ zzfoe zzs(zzaj r0) {
        return r0.zzq;
    }

    public static /* synthetic */ m zzt(final zzaj r2, final Uri r3) {
        return zzgft.zzm(r2.zzS("google.afma.nativeAds.getPublisherCustomRenderedClickSignals"), new zzy(r2, r3), r2.zzk);
    }

    static /* bridge */ /* synthetic */ String zzx(zzaj r0) {
        return r0.zzA;
    }

    static /* bridge */ /* synthetic */ String zzy(zzaj r0) {
        return r0.zzw;
    }

    static /* bridge */ /* synthetic */ String zzz(zzaj r0) {
        return r0.zzz;
    }

    final /* synthetic */ ArrayList zzB(List r4, String r5) {
        ArrayList r0 = new ArrayList();
        Iterator r6 = r4.iterator();
    L4:
        if (r6.hasNext() == false) goto L12;
        Uri r1 = (Uri) r6.next();
        if (zzP(r1) == false) goto L11;
        if (TextUtils.isEmpty(r5) == true) goto L11;
        r1 = zzZ(r1, "nas", r5);
    L11:
        r0.add(r1);
        goto L4
    L12:
        return r0;
    }

    final /* synthetic */ ArrayList zzC(List r5, IObjectWrapper r6) throws Exception {
        if (this.zzh.zzc() == null) goto L5;
        String r7 = this.zzh.zzc().zzh(this.zzg, (View) ObjectWrapper.unwrap(r6), null);
    L7:
        if (TextUtils.isEmpty(r7) == true) goto L22;
        ArrayList r0 = new ArrayList();
        Iterator r8 = r5.iterator();
    L10:
        if (r8.hasNext() == false) goto L17;
        Uri r1 = (Uri) r8.next();
        if (zzP(r1) == true) goto L14;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Not a Google URL: ".concat(String.valueOf(r1)));
    L15:
        r0.add(r1);
        goto L10
    L14:
        r1 = zzZ(r1, "ms", r7);
        goto L15
    L17:
        if (r0.isEmpty() == true) goto L20;
        return r0;
    L20:
        throw new Exception("Empty impression URLs result.");
    L22:
        throw new Exception("Failed to get view signals.");
    L5:
        r7 = "";
        goto L7
    }

    final /* synthetic */ void zzJ(zzdqs[] r2) {
        zzdqs r3 = r2[0];
        if (r3 == null) goto L6;
        this.zzj.zzb(zzgft.zzh(r3));
        return;
    }

    @VisibleForTesting
    final boolean zzO(@NonNull Uri r3) {
        return zzX(r3, this.zzB, this.zzC);
    }

    @VisibleForTesting
    final boolean zzP(@NonNull Uri r3) {
        return zzX(r3, this.zzD, this.zzE);
    }

    @Override // com.google.android.gms.internal.ads.zzcbg
    public final IObjectWrapper zze(IObjectWrapper r3, IObjectWrapper r4, String r5, IObjectWrapper r6) {
        zzbeg r0 = zzbep.zzjL;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L7;
        androidx.browser.customtabs.m r7 = null;
    L6:
        return ObjectWrapper.wrap(r7);
    L7:
        Context r8 = (Context) ObjectWrapper.unwrap(r3);
        d r9 = (d) ObjectWrapper.unwrap(r4);
        c r10 = (c) ObjectWrapper.unwrap(r6);
        this.zzI.zzg(r8, r9, r5, r10);
        if (((Boolean) zzbgp.zza.zze()).booleanValue() == false) goto L10;
        this.zzJ.zzb();
    L10:
        r7 = this.zzI.zzb();
        goto L6
    }

    @Override // com.google.android.gms.internal.ads.zzcbg
    public final void zzf(IObjectWrapper r10, final zzcbk r11, zzcbd r12) {
        final Bundle r6 = new Bundle();
        zzbeg r0 = zzbep.zzcd;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L5;
        r6.putLong(zzdul.zza.zza(), r11.zzd.zzz);
        r6.putLong(zzdul.zzb.zza(), com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis());
    L5:
        Context r1 = (Context) ObjectWrapper.unwrap(r10);
        this.zzg = r1;
        zzfmc r7 = zzfmb.zza(r1, zzfmu.zzN);
        r7.zzj();
        if (GrsBaseInfo.CountryCodeSource.UNKNOWN.equals(r11.zzb) == false) goto L13;
        List r2 = new ArrayList();
        zzbeg r3 = zzbep.zzhJ;
        if (((String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r3)).isEmpty() == true) goto L11;
        r2 = Arrays.asList(((String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r3)).split(","));
    L11:
        if (r2.contains(zzp.zzc(r11.zzd)) == false) goto L13;
        m r4 = zzgft.zzg(new IllegalArgumentException("Unknown format is no longer supported."));
        m r5 = zzgft.zzg(new IllegalArgumentException("Unknown format is no longer supported."));
        m r8 = r4;
        m r9 = r5;
    L18:
        zzgft.zzr(r9, new zzaf(this, r8, r11, r12, r7), this.zzf.zzB());
        return;
    L13:
        zzbeg r13 = zzbep.zzlb;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r13)).booleanValue() == false) goto L16;
        zzgge r14 = zzcci.zza;
        m r15 = r14.zzb(new zzz(this, r11, r6));
        m r16 = zzgft.zzn(r15, new zzaa(), r14);
    L17:
        r9 = r16;
        r8 = r15;
        goto L18
    L16:
        zzr r17 = zzR(this.zzg, r11.zza, r11.zzb, r11.zzc, r11.zzd, r6);
        r15 = zzgft.zzh(r17);
        r16 = r17.zzb();
        goto L17
    }

    @Override // com.google.android.gms.internal.ads.zzcbg
    public final void zzg(zzbwe r2) {
        this.zzm = r2;
        this.zzj.zzc(1);
    }

    @Override // com.google.android.gms.internal.ads.zzcbg
    public final void zzh(List r2, IObjectWrapper r3, zzbvv r4) {
        zzV(r2, r3, r4, true);
    }

    @Override // com.google.android.gms.internal.ads.zzcbg
    public final void zzi(List r2, IObjectWrapper r3, zzbvv r4) {
        zzW(r2, r3, r4, true);
    }

    @Override // com.google.android.gms.internal.ads.zzcbg
    @SuppressLint({"AddJavascriptInterface"})
    public final void zzj(IObjectWrapper r10) {
        zzbeg r0 = zzbep.zzjA;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L20;
        zzbeg r1 = zzbep.zzhI;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == true) goto L8;
        zzU();
    L8:
        WebView r11 = (WebView) ObjectWrapper.unwrap(r10);
        if (r11 != null) goto L12;
        com.google.android.gms.ads.internal.util.client.zzm.zzg("The webView cannot be null.");
        return;
    L12:
        r11.addJavascriptInterface(new TaggingLibraryJsInterface(r11, this.zzh, this.zzp, this.zzq, this.zzi, this.zzJ), "gmaSdk");
        zzbeg r12 = zzbep.zzjK;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r12)).booleanValue() == false) goto L16;
        com.google.android.gms.ads.internal.zzu.zzo().zzs();
    L16:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == false) goto L19;
        zzU();
        return;
    L19:
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzcbg
    public final void zzk(IObjectWrapper r3) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzhK)).booleanValue() == true) goto L5;
        return;
    L5:
        MotionEvent r4 = (MotionEvent) ObjectWrapper.unwrap(r3);
        zzbwe r0 = this.zzm;
        if (r0 != null) goto L8;
        View r1 = null;
    L9:
        this.zzn = zzbz.zza(r4, r1);
        if (r4.getAction() != 0) goto L12;
        this.zzo = this.zzn;
    L12:
        MotionEvent r5 = MotionEvent.obtain(r4);
        Point r2 = this.zzn;
        r5.setLocation(r2.x, r2.y);
        this.zzh.zzd(r5);
        r5.recycle();
        return;
    L8:
        r1 = r0.zza;
        goto L9
    }

    @Override // com.google.android.gms.internal.ads.zzcbg
    public final void zzl(List r2, IObjectWrapper r3, zzbvv r4) {
        zzV(r2, r3, r4, false);
    }

    @Override // com.google.android.gms.internal.ads.zzcbg
    public final void zzm(List r2, IObjectWrapper r3, zzbvv r4) {
        zzW(r2, r3, r4, false);
    }

    final /* synthetic */ Uri zzn(Uri r4, IObjectWrapper r5) throws Exception {
        zzbeg r0 = zzbep.zzlW;     // Catch: zzaxe -> L9
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L7;
        zzfhs r1 = this.zzi;     // Catch: zzaxe -> L9
        if (r1 == null) goto L7;
        r4 = r1.zza(r4, this.zzg, (View) ObjectWrapper.unwrap(r5), null);     // Catch: zzaxe -> L9
    L16:
    L12:
        if (r4.getQueryParameter("ms") == null) goto L15;
        return r4;
    L15:
        throw new Exception("Failed to append spam signals to click url.");
    L7:
        r4 = this.zzh.zza(r4, this.zzg, (View) ObjectWrapper.unwrap(r5), null);     // Catch: zzaxe -> L9
    L9:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("", e);
        goto L12
    }

    final /* synthetic */ zzr zzq(zzcbk r8, Bundle r9) throws Exception {
        return zzR(this.zzg, r8.zza, r8.zzb, r8.zzc, r8.zzd, r9);
    }

    final /* synthetic */ m zzu() throws Exception {
        return zzR(this.zzg, null, AdFormat.BANNER.name(), null, null, new Bundle()).zzb();
    }

    final /* synthetic */ m zzv(zzdqs[] r7, String r8, zzdqs r9) throws Exception {
        r7[0] = r9;
        Context r10 = this.zzg;
        zzbwe r0 = this.zzm;
        Map r1 = r0.zzb;
        JSONObject r11 = zzbz.zzd(r10, r1, r1, r0.zza, null);
        JSONObject r2 = zzbz.zzg(this.zzg, this.zzm.zza);
        JSONObject r3 = zzbz.zzf(this.zzm.zza);
        JSONObject r4 = zzbz.zze(this.zzg, this.zzm.zza);
        JSONObject r5 = new JSONObject();
        r5.put("asset_view_signal", r11);
        r5.put("ad_view_signal", r2);
        r5.put("scroll_view_signal", r3);
        r5.put("lock_screen_signal", r4);
        if ("google.afma.nativeAds.getPublisherCustomRenderedClickSignals".equals(r8) == false) goto L6;
        r5.put("click_signal", zzbz.zzc(null, this.zzg, this.zzo, this.zzn));
    L6:
        return r9.zzg(r8, r5);
    }

    final /* synthetic */ m zzw(final ArrayList r3) throws Exception {
        return zzgft.zzm(zzS("google.afma.nativeAds.getPublisherCustomRenderedImpressionSignals"), new zzt(this, r3), this.zzk);
    }
}
