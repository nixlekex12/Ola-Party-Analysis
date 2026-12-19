package com.google.android.play.core.splitinstall.testing;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import androidx.activity.result.IntentSenderRequest;
import androidx.activity.result.b;
import androidx.annotation.Nullable;
import com.facebook.internal.u;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.core.common.IntentSenderForResultStarter;
import com.google.android.play.core.splitinstall.SplitInstallException;
import com.google.android.play.core.splitinstall.SplitInstallManager;
import com.google.android.play.core.splitinstall.SplitInstallRequest;
import com.google.android.play.core.splitinstall.SplitInstallSessionState;
import com.google.android.play.core.splitinstall.SplitInstallStateUpdatedListener;
import com.google.android.play.core.splitinstall.internal.zzbs;
import com.google.android.play.core.splitinstall.internal.zzbw;
import com.google.android.play.core.splitinstall.internal.zzbx;
import com.google.android.play.core.splitinstall.internal.zzby;
import com.google.android.play.core.splitinstall.model.SplitInstallErrorCode;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
public class FakeSplitInstallManager implements SplitInstallManager {
    public static final /* synthetic */ int zza = 0;
    private static final long zzb = 0;
    private final Handler zzc;
    private final Context zzd;
    private final com.google.android.play.core.splitinstall.zzs zze;
    private final zzby zzf;
    private final zzbs zzg;
    private final com.google.android.play.core.splitinstall.internal.zzt zzh;
    private final com.google.android.play.core.splitinstall.internal.zzt zzi;
    private final Executor zzj;
    private final com.google.android.play.core.splitinstall.zzg zzk;
    private final File zzl;
    private final AtomicReference zzm;
    private final Set zzn;
    private final Set zzo;
    private final AtomicBoolean zzp;
    private final zzj zzq;

    static {
        zzb = TimeUnit.SECONDS.toMillis(1);
    }

    @Deprecated
    public FakeSplitInstallManager(Context r3, File r4) {
        this(r3, r4, new com.google.android.play.core.splitinstall.zzs(r3, r3.getPackageName()), zze.zza);
    }

    FakeSplitInstallManager(Context r6, @Nullable File r7, com.google.android.play.core.splitinstall.zzs r8, zzby r9) {
        Executor r0 = com.google.android.play.core.splitcompat.zzd.zza();
        zzbs r1 = new zzbs(r6);
        zzj r2 = zzj.zza;
        this.zzc = new Handler(Looper.getMainLooper());
        this.zzm = new AtomicReference();
        this.zzn = Collections.synchronizedSet(new HashSet());
        this.zzo = Collections.synchronizedSet(new HashSet());
        this.zzp = new AtomicBoolean(false);
        this.zzd = r6;
        this.zzl = r7;
        this.zze = r8;
        this.zzf = r9;
        this.zzj = r0;
        this.zzg = r1;
        this.zzq = r2;
        this.zzi = new com.google.android.play.core.splitinstall.internal.zzt();
        this.zzh = new com.google.android.play.core.splitinstall.internal.zzt();
        this.zzk = com.google.android.play.core.splitinstall.zzo.zza;
    }

    static /* bridge */ /* synthetic */ void zzd(FakeSplitInstallManager r7, List r8, List r9, List r10, long r11, boolean r13) {
        r7.zzp(r8, r9, r10, r11, true);
    }

    static /* bridge */ /* synthetic */ void zze(FakeSplitInstallManager r0, List r1, List r2, long r3) {
        r0.zzr(r1, r2, r3);
    }

    static /* synthetic */ boolean zzj(FakeSplitInstallManager r8, int r9, int r10) {
        return r8.zzs(6, r10, null, null, null, null, null);
    }

    private final Task zzk(@SplitInstallErrorCode final int r2) {
        zzn(new zzp(r2));
        return Tasks.forException(new SplitInstallException(r2));
    }

    private final com.google.android.play.core.splitinstall.zzk zzl() {
        PackageInfo r0 = this.zzd.getPackageManager().getPackageInfo(this.zzd.getPackageName(), TJ.FLAG_FORCESSE3);     // Catch: PackageManager.NameNotFoundException -> L8
        com.google.android.play.core.splitinstall.zzk r1 = this.zze.zza(r0.applicationInfo.metaData);
        if (r1 == null) goto L7;
        return r1;
    L7:
        throw new IllegalStateException("Language information could not be found. Make sure you are using the target application context, not the tests context, and the app is built as a bundle.");
    L8:
        e = move-exception;
        throw new IllegalStateException("App is not found in PackageManager", e);
    }

    @Nullable
    private final SplitInstallSessionState zzm() {
        return (SplitInstallSessionState) this.zzm.get();
    }

    @Nullable
    private final synchronized SplitInstallSessionState zzn(zzr r4) {
        monitor-enter(this);
        SplitInstallSessionState r0 = zzm();     // Catch: Throwable -> L13
        SplitInstallSessionState r5 = r4.zza(r0);     // Catch: Throwable -> L13
        AtomicReference r1 = this.zzm;     // Catch: Throwable -> L13
    L5:
        if (u.a(r1, r0, r5) == true) goto L6;
        if (r1.get() == r0) goto L5;
        monitor-exit(this);
        return null;
    L6:
        monitor-exit(this);
        return r5;
    L13:
        th = move-exception;
        throw th;
    }

    private static String zzo(String r2) {
        return r2.split("\\.config\\.", 2)[0];
    }

    private final void zzp(List r12, List r13, List r14, long r15, boolean r17) {
        this.zzk.zza().zzd(r12, new zzq(this, r13, r14, r15, r17, r12));
    }

    private final void zzq(final SplitInstallSessionState r3) {
        this.zzc.post(new zzf(this, r3));
    }

    private final void zzr(List r9, List r10, long r11) {
        this.zzn.addAll(r9);
        this.zzo.addAll(r10);
        Long r4 = Long.valueOf(r11);
        zzs(5, 0, r4, r4, null, null, null);
    }

    private final boolean zzs(final int r11, final int r12, @Nullable final Long r13, @Nullable final Long r14, @Nullable final List r15, @Nullable final Integer r16, @Nullable final List r17) {
        SplitInstallSessionState r1 = zzn(new zzg(r16, r11, r12, r13, r14, r15, r17));
        if (r1 == null) goto L6;
        zzq(r1);
        return true;
    L6:
        return false;
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final Task<Void> cancelInstall(final int r2) {
        SplitInstallSessionState r3 = zzn(new zzh(r2));     // Catch: zzbx -> L7
        if (r3 == null) goto L5;
        zzq(r3);     // Catch: zzbx -> L7
    L5:
        return Tasks.forResult(null);
    L7:
        e = move-exception;
        return Tasks.forException(e.zzb(SplitInstallException.class));
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final Task<Void> deferredInstall(List<String> r2) {
        return Tasks.forException(new SplitInstallException(-5));
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final Task<Void> deferredLanguageInstall(List<Locale> r2) {
        return Tasks.forException(new SplitInstallException(-5));
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final Task<Void> deferredLanguageUninstall(List<Locale> r2) {
        return Tasks.forException(new SplitInstallException(-5));
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final Task<Void> deferredUninstall(List<String> r2) {
        return Tasks.forException(new SplitInstallException(-5));
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final Set<String> getInstalledLanguages() {
        HashSet r0 = new HashSet();
        if (this.zze.zzd() == null) goto L5;
        r0.addAll(this.zze.zzd());
    L5:
        r0.addAll(this.zzo);
        return r0;
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final Set<String> getInstalledModules() {
        HashSet r0 = new HashSet();
        r0.addAll(this.zze.zzc());
        r0.addAll(this.zzn);
        return r0;
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final Task<SplitInstallSessionState> getSessionState(int r3) {
        SplitInstallSessionState r0 = zzm();
        if (r0 == null) goto L10;
        if (r0.sessionId() != r3) goto L10;
        return Tasks.forResult(r0);
    L10:
        return Tasks.forException(new SplitInstallException(-4));
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final Task<List<SplitInstallSessionState>> getSessionStates() {
        SplitInstallSessionState r0 = zzm();
        if (r0 == null) goto L5;
        List r1 = Collections.singletonList(r0);
    L7:
        return Tasks.forResult(r1);
    L5:
        r1 = Collections.emptyList();
        goto L7
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final void registerListener(SplitInstallStateUpdatedListener r2) {
        this.zzi.zza(r2);
    }

    public void setShouldNetworkError(boolean r2) {
        this.zzp.set(r2);
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final boolean startConfirmationDialogForResult(SplitInstallSessionState r1, Activity r2, int r3) throws IntentSender.SendIntentException {
        return false;
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final boolean startConfirmationDialogForResult(SplitInstallSessionState r1, b<IntentSenderRequest> r2) {
        return false;
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final boolean startConfirmationDialogForResult(SplitInstallSessionState r1, IntentSenderForResultStarter r2, int r3) throws IntentSender.SendIntentException {
        return false;
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final Task<Integer> startInstall(final SplitInstallRequest r21) {
        SplitInstallSessionState r0 = zzn(new zzk(r21));     // Catch: zzbx -> L69
        if (r0 == null) goto L68;
        int r1 = r0.sessionId();     // Catch: zzbx -> L69
        final ArrayList r10 = new ArrayList();
        Iterator<Locale> r2 = r21.getLanguages().iterator();
    L8:
        if (r2.hasNext() == false) goto L10;
        r10.add(r2.next().getLanguage());
        goto L8
    L10:
        HashSet r3 = new HashSet();
        final ArrayList r11 = new ArrayList();
        File[] r4 = this.zzl.listFiles(zzl.zza);
        if (r4 == null) goto L64;
        int r8 = 0;
        long r12 = 0;
    L14:
        if (r8 >= r4.length) goto L50;
        File r14 = r4[r8];
        String r5 = zzbw.zza(r14);
        String r6 = zzo(r5);
        r3.add(r5);
        if (r21.getModuleNames().contains(r6) == false) goto L40;
        String r7 = zzo(r5);
        HashSet r9 = new HashSet(this.zzg.zza());
        Map r13 = zzl().zza(Arrays.asList(new String[]{r7}));
        HashSet r15 = new HashSet();
        Iterator r16 = r13.values().iterator();
    L19:
        if (r16.hasNext() == false) goto L21;
        r15.addAll((Set) r16.next());
        r4 = r4;
        goto L19
    L21:
        File[] r18 = r4;
        HashSet r17 = new HashSet();
        Iterator r19 = r9.iterator();
    L23:
        if (r19.hasNext() == false) goto L29;
        String r110 = (String) r19.next();
        Iterator r111 = r19;
        if (r110.contains("_") == false) goto L28;
        r110 = r110.split("_", -1)[0];
    L28:
        r17.add(r110);
        r19 = r111;
        r1 = r1;
        goto L23
    L29:
        int r112 = r1;
        r17.addAll(this.zzo);
        r17.addAll(r10);
        HashSet r20 = new HashSet();
        Iterator r22 = r13.entrySet().iterator();
    L31:
        if (r22.hasNext() == false) goto L36;
        Map.Entry r23 = (Map.Entry) r22.next();
        if (r17.contains(r23.getKey()) == false) goto L31;
        r20.addAll((Collection) r23.getValue());
        goto L31
    L36:
        if (r15.contains(r5) == true) goto L38;
    L48:
        r12 = r12 + r14.length();
        r11.add(r14);
    L49:
        r8 = r8 + 1;
        r4 = r18;
        r1 = r112;
        goto L14
    L38:
        if (r20.contains(r5) == true) goto L48;
    L41:
        List<Locale> r24 = r21.getLanguages();
        ArrayList r25 = new ArrayList(this.zzn);
        r25.addAll(Arrays.asList(new String[]{"", "base"}));
        Map r26 = zzl().zza(r25);
        Iterator<Locale> r27 = r24.iterator();
    L43:
        if (r27.hasNext() == false) goto L49;
        Locale r28 = r27.next();
        if (r26.containsKey(r28.getLanguage()) == false) goto L43;
        if (((Set) r26.get(r28.getLanguage())).contains(r5) == false) goto L43;
    L40:
        r112 = r1;
        r18 = r4;
        goto L41
    L50:
        int r113 = r1;
        Log.i("FakeSplitInstallManager", "availableSplits " + r3.toString() + " want " + String.valueOf(r21.getModuleNames()));
        if (r21.getModuleNames().size() != 1) goto L54;
        Integer r29 = (Integer) ((zzv) this.zzf.zza()).zzb().get(r21.getModuleNames().get(0));
        if (r29 == null) goto L54;
    L55:
        if (r29 == null) goto L59;
        return zzk(r29.intValue());
    L59:
        if (r3.containsAll(new HashSet(r21.getModuleNames())) == false) goto L61;
        Long r30 = Long.valueOf(r12);
        List<String> r31 = r21.getModuleNames();
        Integer r32 = Integer.valueOf(r113);
        zzs(1, 0, 0L, r30, r31, r32, r10);
        this.zzj.execute(new zzm(this, r11, r10));
        return Tasks.forResult(r32);
    L61:
        return zzk(-2);
    L54:
        r29 = ((zzv) this.zzf.zza()).zza();
        goto L55
    L64:
        Log.w("FakeSplitInstallManager", "Specified splits directory does not exist.");
        return zzk(-5);
    L68:
        return zzk(-100);
    L69:
        e = move-exception;
        return zzk(((SplitInstallException) e.zzb(SplitInstallException.class)).getErrorCode());
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final void unregisterListener(SplitInstallStateUpdatedListener r2) {
        this.zzi.zzb(r2);
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final void zza(SplitInstallStateUpdatedListener r2) {
        this.zzh.zza(r2);
    }

    @Override // com.google.android.play.core.splitinstall.SplitInstallManager
    public final void zzb(SplitInstallStateUpdatedListener r2) {
        this.zzh.zzb(r2);
    }

    final File zzc() {
        return this.zzl;
    }

    final /* synthetic */ void zzf(final long r16, final List r18, final List r19, final List r20) {
        int r0 = 0;
        long r1 = 0;
    L4:
        if (r0 >= 3) goto L14;
        r1 = Math.min(r16, r1 + (r16 / 3));
        zzs(2, 0, Long.valueOf(r1), Long.valueOf(r16), null, null, null);
        SystemClock.sleep(zzb);
        SplitInstallSessionState r3 = zzm();
        if (r3.status() == 9) goto L13;
        if (r3.status() == 7) goto L20;
        if (r3.status() == 6) goto L21;
        r0 = r0 + 1;
        goto L4
    L21:
        return;
    L20:
        return;
    L13:
        return;
    L14:
        this.zzj.execute(new zzd(this, r18, r19, r20, r16));
    }

    final /* synthetic */ void zzg(SplitInstallSessionState r2) {
        this.zzh.zzc(r2);
        this.zzi.zzc(r2);
    }

    final /* synthetic */ void zzh(List r10, List r11, List r12, long r13) {
        if (this.zzp.get() == false) goto L7;
        zzs(6, -6, null, null, null, null, null);
        return;
    L7:
        if (this.zzk.zza() == null) goto L10;
        zzp(r10, r11, r12, r13, false);
        return;
    L10:
        zzr(r11, r12, r13);
    }

    final /* synthetic */ void zzi(List r9, final List r10) {
        final ArrayList r4 = new ArrayList();
        final ArrayList r5 = new ArrayList();
        Iterator r11 = r9.iterator();
    L4:
        if (r11.hasNext() == false) goto L6;
        File r0 = (File) r11.next();
        String r1 = zzbw.zza(r0);
        Uri r2 = Uri.fromFile(r0);
        Intent r3 = new Intent("android.intent.action.VIEW");
        r3.setDataAndType(r2, this.zzd.getContentResolver().getType(r2));
        r3.addFlags(1);
        r3.putExtra("module_name", zzo(r1));
        r3.putExtra("split_id", r1);
        r4.add(r3);
        r5.add(zzo(zzbw.zza(r0)));
        goto L4
    L6:
        SplitInstallSessionState r12 = zzm();
        if (r12 != null) goto L9;
        return;
    L9:
        final long r6 = r12.totalBytesToDownload();
        this.zzj.execute(new zzi(this, r6, r4, r5, r10));
    }
}
