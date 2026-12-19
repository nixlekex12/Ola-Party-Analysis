package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.internal.Preconditions;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.live.party.R;
import java.util.HashMap;
import javax.annotation.ParametersAreNonnullByDefault;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
@ParametersAreNonnullByDefault
public final class zzcds extends FrameLayout implements zzcdj {

    @VisibleForTesting
    final zzceg zza;
    private final zzcee zzb;
    private final FrameLayout zzc;
    private final View zzd;
    private final zzbfe zze;
    private final long zzf;

    @Nullable
    private final zzcdk zzg;
    private boolean zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;
    private long zzl;
    private long zzm;
    private String zzn;
    private String[] zzo;
    private Bitmap zzp;
    private final ImageView zzq;
    private boolean zzr;

    public zzcds(Context r16, zzcee r17, int r18, boolean r19, zzbfe r20, zzced r21) {
        super(r16);
        this.zzb = r17;
        this.zze = r20;
        FrameLayout r10 = new FrameLayout(r16);
        this.zzc = r10;
        addView(r10, new FrameLayout.LayoutParams(-1, -1));
        Preconditions.checkNotNull(r17.zzj());
        zzcdl r1 = r17.zzj().zza;
        zzcef r12 = new zzcef(r16, r17.zzn(), r17.zzdi(), r20, r17.zzk());
        if (r18 != 2) goto L5;
        zzcdk r13 = new zzcew(r16, r12, r17, r19, zzcdl.zza(r17), r21);
    L6:
        this.zzg = r13;
        View r2 = new View(r16);
        this.zzd = r2;
        r2.setBackgroundColor(0);
        r10.addView(r13, new FrameLayout.LayoutParams(-1, -1, 17));
        zzbeg r3 = zzbep.zzF;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r3)).booleanValue() == false) goto L9;
        r10.addView(r2, new FrameLayout.LayoutParams(-1, -1));
        r10.bringChildToFront(r2);
    L9:
        zzbeg r4 = zzbep.zzC;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r4)).booleanValue() == false) goto L12;
        zzn();
    L12:
        this.zzq = new ImageView(r16);
        zzbeg r5 = zzbep.zzH;
        this.zzf = ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r5)).longValue();
        zzbeg r6 = zzbep.zzE;
        boolean r7 = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r6)).booleanValue();
        this.zzk = r7;
        if (r20 != null) goto L15;
    L19:
        this.zza = new zzceg(this);
        r13.zzr(this);
        return;
    L15:
        if (true == r7) goto L17;
        String r8 = "0";
    L18:
        r20.zzd("spinner_used", r8);
        goto L19
    L17:
        r8 = "1";
        goto L18
    L5:
        r13 = new zzcdi(r16, r17, r19, zzcdl.zza(r17), r21, new zzcef(r16, r17.zzn(), r17.zzdi(), r20, r17.zzk()));
        goto L6
    }

    private final void zzJ() {
        if (this.zzb.zzi() != null) goto L6;
        return;
    L6:
        if (this.zzi == true) goto L8;
        return;
    L8:
        if (this.zzj == true) goto L12;
        this.zzb.zzi().getWindow().clearFlags(TJ.FLAG_FORCESSE3);
        this.zzi = false;
        return;
    }

    private final void zzK(String r6, String... r7) {
        HashMap r0 = new HashMap();
        Integer r1 = zzl();
        if (r1 == null) goto L5;
        r0.put("playerId", r1.toString());
    L5:
        r0.put("event", r6);
        int r8 = r7.length;
        int r2 = 0;
        String r3 = null;
    L6:
        if (r2 >= r8) goto L12;
        String r4 = r7[r2];
        if (r3 != null) goto L10;
        r3 = r4;
    L11:
        r2 = r2 + 1;
        goto L6
    L10:
        r0.put(r3, r4);
        r3 = null;
        goto L11
    L12:
        this.zzb.zzd("onVideoEvent", r0);
    }

    private final boolean zzL() {
        if (this.zzq.getParent() == null) goto L6;
        return true;
    L6:
        return false;
    }

    static /* bridge */ /* synthetic */ void zzm(zzcds r0, String r1, String[] r2) {
        r0.zzK(r1, r2);
    }

    public final void finalize() throws Throwable {
        this.zza.zza();     // Catch: Throwable -> L7
        final zzcdk r0 = this.zzg;     // Catch: Throwable -> L7
        if (r0 == null) goto L5;
        zzcci.zze.execute(new zzcdm(r0));     // Catch: Throwable -> L7
    L5:
        super.finalize();
        return;
    L7:
        th = move-exception;
        super.finalize();
        throw th;
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(final boolean r3) {
        super.onWindowFocusChanged(r3);
        zzceg r0 = this.zza;
        if (r3 == false) goto L5;
        r0.zzb();
    L6:
        com.google.android.gms.ads.internal.util.zzt.zza.post(new zzcdo(this, r3));
        return;
    L5:
        r0.zza();
        this.zzm = this.zzl;
        goto L6
    }

    @Override // android.view.View, com.google.android.gms.internal.ads.zzcdj
    public final void onWindowVisibilityChanged(int r3) {
        super.onWindowVisibilityChanged(r3);
        if (r3 != 0) goto L5;
        this.zza.zzb();
        boolean r4 = true;
    L6:
        com.google.android.gms.ads.internal.util.zzt.zza.post(new zzcdr(this, r4));
        return;
    L5:
        this.zza.zza();
        this.zzm = this.zzl;
        r4 = false;
        goto L6
    }

    public final void zzA(int r2) {
        zzcdk r0 = this.zzg;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.zzz(r2);
    }

    public final void zzB(int r2) {
        zzcdk r0 = this.zzg;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.zzA(r2);
    }

    public final void zzC(int r3) {
        zzbeg r0 = zzbep.zzF;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L6;
        this.zzc.setBackgroundColor(r3);
        this.zzd.setBackgroundColor(r3);
        return;
    }

    public final void zzD(int r2) {
        zzcdk r0 = this.zzg;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.zzB(r2);
    }

    public final void zzE(String r1, String[] r2) {
        this.zzn = r1;
        this.zzo = r2;
    }

    public final void zzF(int r3, int r4, int r5, int r6) {
        if (com.google.android.gms.ads.internal.util.zze.zzc() == false) goto L5;
        com.google.android.gms.ads.internal.util.zze.zza("Set video bounds to x:" + r3 + ";y:" + r4 + ";w:" + r5 + ";h:" + r6);
    L5:
        if (r5 == 0) goto L10;
        if (r6 == 0) goto L11;
        FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams(r5, r6);
        r0.setMargins(r3, r4, 0, 0);
        this.zzc.setLayoutParams(r0);
        requestLayout();
        return;
    L11:
        return;
    }

    public final void zzG(float r3) {
        zzcdk r0 = this.zzg;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.zzb.zze(r3);
        r0.zzn();
    }

    public final void zzH(float r2, float r3) {
        zzcdk r0 = this.zzg;
        if (r0 == null) goto L6;
        r0.zzu(r2, r3);
        return;
    }

    public final void zzI() {
        zzcdk r0 = this.zzg;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.zzb.zzd(false);
        r0.zzn();
    }

    @Override // com.google.android.gms.internal.ads.zzcdj
    public final void zza() {
        zzbeg r0 = zzbep.zzbT;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L5;
        this.zza.zza();
    L5:
        zzK("ended", new String[0]);
        zzJ();
    }

    @Override // com.google.android.gms.internal.ads.zzcdj
    public final void zzb(String r4, @Nullable String r5) {
        zzK("error", new String[]{"what", r4, "extra", r5});
    }

    @Override // com.google.android.gms.internal.ads.zzcdj
    public final void zzc(String r3, @Nullable String r4) {
        zzK("exception", new String[]{"what", "ExoPlayerAdapter exception", "extra", r4});
    }

    @Override // com.google.android.gms.internal.ads.zzcdj
    public final void zzd() {
        zzK("pause", new String[0]);
        zzJ();
        this.zzh = false;
    }

    @Override // com.google.android.gms.internal.ads.zzcdj
    public final void zze() {
        zzbeg r0 = zzbep.zzbT;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L6;
        this.zza.zzb();
    L6:
        if (this.zzb.zzi() != null) goto L9;
    L17:
        this.zzh = true;
        return;
    L9:
        if (this.zzi == true) goto L17;
        if ((this.zzb.zzi().getWindow().getAttributes().flags & TJ.FLAG_FORCESSE3) == 0) goto L13;
        boolean r1 = true;
    L14:
        this.zzj = r1;
        if (r1 == true) goto L17;
        this.zzb.zzi().getWindow().addFlags(TJ.FLAG_FORCESSE3);
        this.zzi = true;
        goto L17
    L13:
        r1 = false;
        goto L14
    }

    @Override // com.google.android.gms.internal.ads.zzcdj
    public final void zzf() {
        zzcdk r0 = this.zzg;
        if (r0 != null) goto L6;
        return;
    L6:
        if (this.zzm != 0) goto L9;
        float r1 = r0.zzc();
        zzcdk r2 = this.zzg;
        zzK("canplaythrough", new String[]{"duration", String.valueOf(r1 / 1000.0f), "videoWidth", String.valueOf(r2.zze()), "videoHeight", String.valueOf(r2.zzd())});
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzcdj
    public final void zzg() {
        this.zzd.setVisibility(4);
        com.google.android.gms.ads.internal.util.zzt.zza.post(new zzcdn(this));
    }

    @Override // com.google.android.gms.internal.ads.zzcdj
    public final void zzh() {
        this.zza.zzb();
        com.google.android.gms.ads.internal.util.zzt.zza.post(new zzcdp(this));
    }

    @Override // com.google.android.gms.internal.ads.zzcdj
    public final void zzi() {
        if (this.zzr == true) goto L5;
    L9:
        this.zza.zza();
        this.zzm = this.zzl;
        com.google.android.gms.ads.internal.util.zzt.zza.post(new zzcdq(this));
        return;
    L5:
        if (this.zzp == null) goto L9;
        if (zzL() == true) goto L9;
        this.zzq.setImageBitmap(this.zzp);
        this.zzq.invalidate();
        this.zzc.addView(this.zzq, new FrameLayout.LayoutParams(-1, -1));
        this.zzc.bringChildToFront(this.zzq);
        goto L9
    }

    @Override // com.google.android.gms.internal.ads.zzcdj
    public final void zzj(int r4, int r5) {
        if (this.zzk == false) goto L15;
        zzbeg r0 = zzbep.zzG;
        int r6 = Math.max(r4 / ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).intValue(), 1);
        int r7 = Math.max(r5 / ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).intValue(), 1);
        Bitmap r1 = this.zzp;
        if (r1 != null) goto L8;
    L13:
        this.zzp = Bitmap.createBitmap(r6, r7, Bitmap.Config.ARGB_8888);
        this.zzr = false;
        return;
    L8:
        if (r1.getWidth() != r6) goto L13;
        if (this.zzp.getHeight() != r7) goto L13;
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzcdj
    public final void zzk() {
        if (this.zzh == false) goto L8;
        if (zzL() == false) goto L8;
        this.zzc.removeView(this.zzq);
    L8:
        if (this.zzg != null) goto L11;
        return;
    L11:
        if (this.zzp == null) goto L24;
        long r0 = com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime();
        if (this.zzg.getBitmap(this.zzp) == null) goto L15;
        this.zzr = true;
    L15:
        long r2 = com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime() - r0;
        if (com.google.android.gms.ads.internal.util.zze.zzc() == false) goto L19;
        com.google.android.gms.ads.internal.util.zze.zza("Spinner frame grab took " + r2 + "ms");
    L19:
        if (r2 <= this.zzf) goto L25;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Spinner frame grab crossed jank threshold! Suspending spinner.");
        this.zzk = false;
        this.zzp = null;
        zzbfe r1 = this.zze;
        if (r1 == null) goto L26;
        r1.zzd("spinner_jank", Long.toString(r2));
        return;
    L26:
        return;
    L25:
        return;
    }

    @Nullable
    public final Integer zzl() {
        zzcdk r0 = this.zzg;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.zzw();
    }

    public final void zzn() {
        zzcdk r0 = this.zzg;
        if (r0 != null) goto L5;
        return;
    L5:
        TextView r1 = new TextView(r0.getContext());
        Resources r2 = com.google.android.gms.ads.internal.zzu.zzo().zze();
        if (r2 != null) goto L8;
        String r3 = "AdMob - ";
    L9:
        zzcdk r4 = this.zzg;
        r1.setText(String.valueOf(r3).concat(r4.zzj()));
        r1.setTextColor(-65536);
        r1.setBackgroundColor(-256);
        this.zzc.addView(r1, new FrameLayout.LayoutParams(-2, -2, 17));
        this.zzc.bringChildToFront(r1);
        return;
    L8:
        r3 = r2.getString(R.string.watermark_label_prefix);
        goto L9
    }

    public final void zzo() {
        this.zza.zza();
        zzcdk r0 = this.zzg;
        if (r0 == null) goto L5;
        r0.zzt();
    L5:
        zzJ();
    }

    final /* synthetic */ void zzp() {
        zzK("firstFrameRendered", new String[0]);
    }

    final /* synthetic */ void zzq(boolean r4) {
        zzK("windowFocusChanged", new String[]{"hasWindowFocus", String.valueOf(r4)});
    }

    public final void zzr(Integer r4) {
        if (this.zzg != null) goto L6;
        return;
    L6:
        if (TextUtils.isEmpty(this.zzn) == true) goto L9;
        this.zzg.zzC(this.zzn, this.zzo, r4);
        return;
    L9:
        zzK("no_src", new String[0]);
    }

    public final void zzs() {
        zzcdk r0 = this.zzg;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.zzb.zzd(true);
        r0.zzn();
    }

    final void zzt() {
        zzcdk r0 = this.zzg;
        if (r0 == null) goto L17;
        long r1 = r0.zza();
        if (this.zzl != r1) goto L8;
        return;
    L8:
        if (r1 <= 0) goto L16;
        float r2 = r1 / 1000.0f;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzbR)).booleanValue() == false) goto L12;
        zzK("timeupdate", new String[]{CrashHianalyticsData.TIME, String.valueOf(r2), "totalBytes", String.valueOf(this.zzg.zzh()), "qoeCachedBytes", String.valueOf(this.zzg.zzf()), "qoeLoadedBytes", String.valueOf(this.zzg.zzg()), "droppedFrames", String.valueOf(this.zzg.zzb()), "reportTime", String.valueOf(com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis())});
    L13:
        this.zzl = r1;
        return;
    L12:
        zzK("timeupdate", new String[]{CrashHianalyticsData.TIME, String.valueOf(r2)});
        goto L13
    L16:
        return;
    }

    public final void zzu() {
        zzcdk r0 = this.zzg;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.zzo();
    }

    public final void zzv() {
        zzcdk r0 = this.zzg;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.zzp();
    }

    public final void zzw(int r2) {
        zzcdk r0 = this.zzg;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.zzq(r2);
    }

    public final void zzx(MotionEvent r2) {
        zzcdk r0 = this.zzg;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.dispatchTouchEvent(r2);
    }

    public final void zzy(int r2) {
        zzcdk r0 = this.zzg;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.zzx(r2);
    }

    public final void zzz(int r2) {
        zzcdk r0 = this.zzg;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.zzy(r2);
    }
}
