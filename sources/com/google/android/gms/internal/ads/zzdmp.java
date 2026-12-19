package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.BitmapFactory;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdmp extends zzbhy implements ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, zzdnp {
    public static final zzgbc zza = null;
    private final String zzb;
    private Map zzc;
    private FrameLayout zzd;
    private FrameLayout zze;
    private final zzgge zzf;
    private View zzg;
    private final int zzh;
    private zzdlo zzi;
    private zzbao zzj;
    private IObjectWrapper zzk;
    private zzbhs zzl;
    private boolean zzm;
    private boolean zzn;
    private GestureDetector zzo;

    static {
        zza = zzgbc.zzp("2011", "1009", "3010");
    }

    public zzdmp(FrameLayout r2, FrameLayout r3, int r4) {
        this.zzc = new HashMap();
        this.zzk = null;
        this.zzn = false;
        this.zzd = r2;
        this.zze = r3;
        this.zzh = 241806000;
        String r5 = r2.getClass().getCanonicalName();
        String r0 = "3012";
        if ("com.google.android.gms.ads.formats.NativeContentAdView".equals(r5) == false) goto L6;
        r0 = "1007";
    L9:
        this.zzb = r0;
        com.google.android.gms.ads.internal.zzu.zzx();
        zzccv.zza(r2, this);
        com.google.android.gms.ads.internal.zzu.zzx();
        zzccv.zzb(r2, this);
        this.zzf = zzcci.zze;
        this.zzj = new zzbao(this.zzd.getContext(), this.zzd);
        r2.setOnTouchListener(this);
        r2.setOnClickListener(this);
        return;
    L6:
        if ("com.google.android.gms.ads.formats.NativeAppInstallAdView".equals(r5) == false) goto L8;
        r0 = "2009";
        goto L9
    L8:
        "com.google.android.gms.ads.formats.UnifiedNativeAdView".equals(r5);
        goto L9
    }

    private final synchronized void zzt(String r5) {
        monitor-enter(this);
        View r0 = new FrameLayout(this.zze.getContext());     // Catch: Throwable -> L20
        r0.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));     // Catch: Throwable -> L20
        Context r1 = this.zze.getContext();     // Catch: Throwable -> L20
        r0.setClickable(false);     // Catch: Throwable -> L20
        r0.setFocusable(false);     // Catch: Throwable -> L20
        if (TextUtils.isEmpty(r5) == false) goto L7;
    L17:
        this.zze.addView(r0);     // Catch: Throwable -> L20
        monitor-exit(this);
        return;
    L7:
        if (r1.getApplicationContext() == null) goto L9;
        r1 = r1.getApplicationContext();     // Catch: Throwable -> L20
    L9:
        Resources r2 = r1.getResources();     // Catch: Throwable -> L20
        if (r2 == null) goto L17;
        DisplayMetrics r3 = r2.getDisplayMetrics();     // Catch: Throwable -> L20
        if (r3 == null) goto L17;
        byte[] r6 = Base64.decode(r5, 0);     // Catch: IllegalArgumentException -> L15 Throwable -> L20
        BitmapDrawable r4 = new BitmapDrawable(BitmapFactory.decodeByteArray(r6, 0, r6.length));     // Catch: Throwable -> L20
        r4.setTargetDensity(r3.densityDpi);     // Catch: Throwable -> L20
        Shader.TileMode r7 = Shader.TileMode.REPEAT;     // Catch: Throwable -> L20
        r4.setTileModeXY(r7, r7);     // Catch: Throwable -> L20
        r0.setBackground(r4);     // Catch: Throwable -> L20
        goto L17
    L15:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Encountered invalid base64 watermark.", e);     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        throw th;
    }

    private final synchronized void zzu() {
        monitor-enter(this);
        Runnable r0 = new zzdmo(this);     // Catch: Throwable -> L6
        this.zzf.execute(r0);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    private final synchronized void zzv() {
        monitor-enter(this);
        zzbeg r0 = zzbep.zzlA;     // Catch: Throwable -> L12
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L6;
    L10:
        monitor-exit(this);
        return;
    L6:
        if (this.zzi.zza() == 0) goto L10;
        this.zzo = new GestureDetector(this.zzd.getContext(), new zzdmv(this.zzi, this));     // Catch: Throwable -> L12
        monitor-exit(this);
        return;
    L12:
        th = move-exception;
        throw th;
    }

    @Override // android.view.View.OnClickListener
    public final synchronized void onClick(View r8) {
        monitor-enter(this);
        zzdlo r0 = this.zzi;     // Catch: Throwable -> L12
        if (r0 != null) goto L6;
    L10:
        monitor-exit(this);
        return;
    L6:
        if (r0.zzU() == false) goto L10;
        this.zzi.zzv();     // Catch: Throwable -> L12
        this.zzi.zzD(r8, this.zzd, zzl(), zzm(), false);     // Catch: Throwable -> L12
        monitor-exit(this);
        return;
    L12:
        th = move-exception;
        throw th;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final synchronized void onGlobalLayout() {
        monitor-enter(this);
        zzdlo r0 = this.zzi;     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        FrameLayout r1 = this.zzd;     // Catch: Throwable -> L10
        r0.zzB(r1, zzl(), zzm(), zzdlo.zzX(r1));     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final synchronized void onScrollChanged() {
        monitor-enter(this);
        zzdlo r0 = this.zzi;     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        FrameLayout r1 = this.zzd;     // Catch: Throwable -> L10
        r0.zzB(r1, zzl(), zzm(), zzdlo.zzX(r1));     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // android.view.View.OnTouchListener
    public final synchronized boolean onTouch(View r3, MotionEvent r4) {
        monitor-enter(this);
        zzdlo r0 = this.zzi;     // Catch: Throwable -> L16
        if (r0 == null) goto L14;
        r0.zzK(r3, r4, this.zzd);     // Catch: Throwable -> L16
        zzbeg r5 = zzbep.zzlA;     // Catch: Throwable -> L16
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r5)).booleanValue() == false) goto L14;
        if (this.zzo == null) goto L14;
        if (this.zzi.zza() == 0) goto L14;
        this.zzo.onTouchEvent(r4);     // Catch: Throwable -> L16
    L14:
        monitor-exit(this);
        return false;
    L16:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzbhz
    public final synchronized IObjectWrapper zzb(String r1) {
        monitor-enter(this);
        IObjectWrapper r2 = ObjectWrapper.wrap(zzg(r1));     // Catch: Throwable -> L6
        monitor-exit(this);
        return r2;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzbhz
    public final synchronized void zzc() {
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L4:
        if (this.zzn == false) goto L7;
        monitor-exit(this);
        return;
    L7:
        zzdlo r0 = this.zzi;     // Catch: Throwable -> L13
        if (r0 == null) goto L10;
        r0.zzS(this);     // Catch: Throwable -> L13
        this.zzi = null;     // Catch: Throwable -> L13
    L10:
        this.zzc.clear();     // Catch: Throwable -> L13
        this.zzd.removeAllViews();     // Catch: Throwable -> L13
        this.zze.removeAllViews();     // Catch: Throwable -> L13
        this.zzc = null;     // Catch: Throwable -> L13
        this.zzd = null;     // Catch: Throwable -> L13
        this.zze = null;     // Catch: Throwable -> L13
        this.zzg = null;     // Catch: Throwable -> L13
        this.zzj = null;     // Catch: Throwable -> L13
        this.zzn = true;     // Catch: Throwable -> L13
        monitor-exit(this);
    }

    @Override // com.google.android.gms.internal.ads.zzbhz
    public final void zzd(IObjectWrapper r2) {
        MotionEvent r3 = (MotionEvent) ObjectWrapper.unwrap(r2);
        onTouch(this.zzd, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzbhz
    public final synchronized void zzdv(String r2, IObjectWrapper r3) {
        monitor-enter(this);
        zzq(r2, (View) ObjectWrapper.unwrap(r3), true);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzbhz
    public final synchronized void zzdw(IObjectWrapper r2) {
        monitor-enter(this);
        this.zzi.zzM((View) ObjectWrapper.unwrap(r2));     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzbhz
    public final synchronized void zzdx(zzbhs r2) {
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L4:
        if (this.zzn == true) goto L11;
        this.zzm = true;     // Catch: Throwable -> L13
        this.zzl = r2;     // Catch: Throwable -> L13
        zzdlo r0 = this.zzi;     // Catch: Throwable -> L13
        if (r0 == null) goto L11;
        r0.zzc().zzb(r2);     // Catch: Throwable -> L13
        monitor-exit(this);
        return;
    L11:
        monitor-exit(this);
    }

    @Override // com.google.android.gms.internal.ads.zzbhz
    public final synchronized void zzdy(IObjectWrapper r2) {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.zzn == false) goto L7;
        monitor-exit(this);
        return;
    L7:
        this.zzk = r2;     // Catch: Throwable -> L10
        monitor-exit(this);
    }

    @Override // com.google.android.gms.internal.ads.zzbhz
    public final synchronized void zzdz(IObjectWrapper r2) {
        monitor-enter(this);
    L26:
        th = move-exception;
        throw th;
    L4:
        if (this.zzn == false) goto L7;
        monitor-exit(this);
        return;
    L7:
        Object r3 = ObjectWrapper.unwrap(r2);     // Catch: Throwable -> L26
        if ((r3 instanceof zzdlo) == true) goto L12;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Not an instance of native engine. This is most likely a transient error");     // Catch: Throwable -> L26
        monitor-exit(this);
        return;
    L12:
        zzdlo r0 = this.zzi;     // Catch: Throwable -> L26
        if (r0 == null) goto L15;
        r0.zzS(this);     // Catch: Throwable -> L26
    L15:
        zzu();     // Catch: Throwable -> L26
        zzdlo r4 = (zzdlo) r3;     // Catch: Throwable -> L26
        this.zzi = r4;     // Catch: Throwable -> L26
        r4.zzR(this);     // Catch: Throwable -> L26
        this.zzi.zzJ(this.zzd);     // Catch: Throwable -> L26
        this.zzi.zzu(this.zze);     // Catch: Throwable -> L26
        if (this.zzm == false) goto L18;
        this.zzi.zzc().zzb(this.zzl);     // Catch: Throwable -> L26
    L18:
        zzbeg r5 = zzbep.zzdT;     // Catch: Throwable -> L26
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r5)).booleanValue() == true) goto L21;
    L23:
        zzv();     // Catch: Throwable -> L26
        monitor-exit(this);
        return;
    L21:
        if (TextUtils.isEmpty(this.zzi.zzg()) == true) goto L23;
        zzt(this.zzi.zzg());     // Catch: Throwable -> L26
        goto L23
    }

    @Override // com.google.android.gms.internal.ads.zzbhz
    public final synchronized void zze(IObjectWrapper r1, int r2) {
        monitor-enter(this);
        monitor-exit(this);
    }

    @Override // com.google.android.gms.internal.ads.zzdnp
    public final /* synthetic */ View zzf() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzdnp
    @Nullable
    public final synchronized View zzg(String r2) {
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L4:
        if (this.zzn == true) goto L12;
        WeakReference r3 = (WeakReference) this.zzc.get(r2);     // Catch: Throwable -> L14
        if (r3 == null) goto L12;
        View r4 = (View) r3.get();     // Catch: Throwable -> L14
        monitor-exit(this);
        return r4;
    L12:
        monitor-exit(this);
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzdnp
    public final FrameLayout zzh() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzdnp
    public final zzbao zzi() {
        return this.zzj;
    }

    @Override // com.google.android.gms.internal.ads.zzdnp
    @Nullable
    public final IObjectWrapper zzj() {
        return this.zzk;
    }

    @Override // com.google.android.gms.internal.ads.zzdnp
    public final synchronized String zzk() {
        monitor-enter(this);
        String r0 = this.zzb;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzdnp
    public final synchronized Map zzl() {
        monitor-enter(this);
        Map r0 = this.zzc;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzdnp
    public final synchronized Map zzm() {
        monitor-enter(this);
        Map r0 = this.zzc;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzdnp
    @Nullable
    public final synchronized Map zzn() {
        monitor-enter(this);
        monitor-exit(this);
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzdnp
    @Nullable
    public final synchronized JSONObject zzo() {
        monitor-enter(this);
        zzdlo r0 = this.zzi;     // Catch: Throwable -> L11
        if (r0 == null) goto L9;
        JSONObject r1 = r0.zzi(this.zzd, zzl(), zzm());     // Catch: Throwable -> L11
        monitor-exit(this);
        return r1;
    L9:
        monitor-exit(this);
        return null;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzdnp
    @Nullable
    public final synchronized JSONObject zzp() {
        monitor-enter(this);
        zzdlo r0 = this.zzi;     // Catch: Throwable -> L11
        if (r0 == null) goto L9;
        JSONObject r1 = r0.zzk(this.zzd, zzl(), zzm());     // Catch: Throwable -> L11
        monitor-exit(this);
        return r1;
    L9:
        monitor-exit(this);
        return null;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzdnp
    public final synchronized void zzq(String r2, View r3, boolean r4) {
        monitor-enter(this);
    L22:
        th = move-exception;
        throw th;
    L4:
        if (this.zzn == true) goto L20;
        if (r3 != null) goto L10;
        this.zzc.remove(r2);     // Catch: Throwable -> L22
        monitor-exit(this);
        return;
    L10:
        this.zzc.put(r2, new WeakReference(r3));     // Catch: Throwable -> L22
        if ("1098".equals(r2) == true) goto L20;
        if ("3011".equals(r2) == true) goto L20;
        if (com.google.android.gms.ads.internal.util.zzbz.zzi(this.zzh) == false) goto L17;
        r3.setOnTouchListener(this);     // Catch: Throwable -> L22
    L17:
        r3.setClickable(true);     // Catch: Throwable -> L22
        r3.setOnClickListener(this);     // Catch: Throwable -> L22
        monitor-exit(this);
        return;
    L20:
        monitor-exit(this);
    }

    public final FrameLayout zzr() {
        return this.zzd;
    }

    final /* synthetic */ void zzs() {
        if (this.zzg != null) goto L6;
        View r0 = new View(this.zzd.getContext());
        this.zzg = r0;
        r0.setLayoutParams(new FrameLayout.LayoutParams(-1, 0));
    L6:
        if (this.zzd == this.zzg.getParent()) goto L9;
        this.zzd.addView(this.zzg);
        return;
    }
}
