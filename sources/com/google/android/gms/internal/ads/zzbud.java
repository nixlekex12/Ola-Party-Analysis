package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.graphics.Bitmap;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import com.google.android.gms.common.util.CollectionUtils;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbud extends zzbuj {
    static final Set zza = null;
    private String zzb;
    private boolean zzc;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private final Object zzj;
    private final zzchd zzk;
    private final Activity zzl;
    private zzcix zzm;
    private ImageView zzn;
    private LinearLayout zzo;
    private final zzbuk zzp;
    private PopupWindow zzq;
    private RelativeLayout zzr;
    private ViewGroup zzs;

    static {
        zza = CollectionUtils.setOf(new String[]{"top-left", "top-right", "top-center", "center", "bottom-left", "bottom-right", "bottom-center"});
    }

    public zzbud(zzchd r2, zzbuk r3) {
        super(r2, "resize");
        this.zzb = "top-right";
        this.zzc = true;
        this.zzf = -1;
        this.zzi = -1;
        this.zzj = new Object();
        this.zzk = r2;
        this.zzl = r2.zzi();
        this.zzp = r3;
    }

    private final void zzm(boolean r3) {
        this.zzq.dismiss();
        this.zzr.removeView((View) this.zzk);
        ViewGroup r0 = this.zzs;
        if (r0 == null) goto L5;
        r0.removeView(this.zzn);
        this.zzs.addView((View) this.zzk);
        this.zzk.zzaj(this.zzm);
    L5:
        if (r3 == false) goto L9;
        zzl("default");
        zzbuk r4 = this.zzp;
        if (r4 == null) goto L9;
        r4.zzb();
    L9:
        this.zzq = null;
        this.zzr = null;
        this.zzs = null;
        this.zzo = null;
    }

    public final void zza(final boolean r4) {
        Object r0 = this.zzj;
        monitor-enter(r0);
    L14:
        th = move-exception;
        throw th;
    L5:
        if (this.zzq == null) goto L12;
        zzbeg r1 = zzbep.zzkP;     // Catch: Throwable -> L14
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == true) goto L9;
    L11:
        zzm(r4);     // Catch: Throwable -> L14
        goto L12
    L9:
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) goto L11;
        zzcci.zze.zza(new zzbub(this, r4));     // Catch: Throwable -> L14
    L12:
        monitor-exit(r0);     // Catch: Throwable -> L14
    }

    public final void zzb(Map r18) {
        Object r2 = this.zzj;
        monitor-enter(r2);
    L205:
        th = move-exception;
        throw th;
    L5:
        if (this.zzl != null) goto L10;
        zzh("Not an activity context. Cannot resize.");     // Catch: Throwable -> L205
        monitor-exit(r2);     // Catch: Throwable -> L205
        return;
    L10:
        if (this.zzk.zzO() != null) goto L15;
        zzh("Webview is not yet available, size is not set.");     // Catch: Throwable -> L205
        monitor-exit(r2);     // Catch: Throwable -> L205
        return;
    L15:
        if (this.zzk.zzO().zzi() == false) goto L20;
        zzh("Is interstitial. Cannot resize an interstitial.");     // Catch: Throwable -> L205
        monitor-exit(r2);     // Catch: Throwable -> L205
        return;
    L20:
        if (this.zzk.zzaF() == false) goto L25;
        zzh("Cannot resize an expanded banner.");     // Catch: Throwable -> L205
        monitor-exit(r2);     // Catch: Throwable -> L205
        return;
    L25:
        if (TextUtils.isEmpty((CharSequence) r18.get("width")) == true) goto L28;
        com.google.android.gms.ads.internal.zzu.zzp();     // Catch: Throwable -> L205
        this.zzi = com.google.android.gms.ads.internal.util.zzt.zzO((String) r18.get("width"));     // Catch: Throwable -> L205
    L28:
        if (TextUtils.isEmpty((CharSequence) r18.get("height")) == true) goto L31;
        com.google.android.gms.ads.internal.zzu.zzp();     // Catch: Throwable -> L205
        this.zzf = com.google.android.gms.ads.internal.util.zzt.zzO((String) r18.get("height"));     // Catch: Throwable -> L205
    L31:
        if (TextUtils.isEmpty((CharSequence) r18.get("offsetX")) == true) goto L34;
        com.google.android.gms.ads.internal.zzu.zzp();     // Catch: Throwable -> L205
        this.zzg = com.google.android.gms.ads.internal.util.zzt.zzO((String) r18.get("offsetX"));     // Catch: Throwable -> L205
    L34:
        if (TextUtils.isEmpty((CharSequence) r18.get("offsetY")) == true) goto L37;
        com.google.android.gms.ads.internal.zzu.zzp();     // Catch: Throwable -> L205
        this.zzh = com.google.android.gms.ads.internal.util.zzt.zzO((String) r18.get("offsetY"));     // Catch: Throwable -> L205
    L37:
        if (TextUtils.isEmpty((CharSequence) r18.get("allowOffscreen")) == true) goto L39;
        this.zzc = Boolean.parseBoolean((String) r18.get("allowOffscreen"));     // Catch: Throwable -> L205
    L39:
        String r0 = (String) r18.get("customClosePosition");     // Catch: Throwable -> L205
        if (TextUtils.isEmpty(r0) == true) goto L43;
        this.zzb = r0;     // Catch: Throwable -> L205
    L43:
        if (this.zzi >= 0) goto L45;
    L202:
        zzh("Invalid width and height options. Cannot resize.");     // Catch: Throwable -> L205
        monitor-exit(r2);     // Catch: Throwable -> L205
        return;
    L45:
        if (this.zzf < 0) goto L202;
        Window r1 = this.zzl.getWindow();     // Catch: Throwable -> L205
        if (r1 != null) goto L49;
    L199:
        zzh("Activity context is not ready, cannot get window or decor view.");     // Catch: Throwable -> L205
        monitor-exit(r2);     // Catch: Throwable -> L205
        return;
    L49:
        if (r1.getDecorView() == null) goto L199;
        com.google.android.gms.ads.internal.zzu.zzp();     // Catch: Throwable -> L205
        int[] r3 = com.google.android.gms.ads.internal.util.zzt.zzV(this.zzl);     // Catch: Throwable -> L205
        com.google.android.gms.ads.internal.zzu.zzp();     // Catch: Throwable -> L205
        int[] r4 = com.google.android.gms.ads.internal.util.zzt.zzR(this.zzl);     // Catch: Throwable -> L205
        int r6 = r3[0];     // Catch: Throwable -> L205
        int r5 = r3[1];     // Catch: Throwable -> L205
        int r8 = this.zzi;     // Catch: Throwable -> L205
        if (r8 < 50) goto L126;
        if (r8 > r6) goto L126;
        int r15 = this.zzf;     // Catch: Throwable -> L205
        if (r15 < 50) goto L125;
        if (r15 > r5) goto L125;
        if (r15 != r5) goto L63;
        if (r8 != r6) goto L63;
        String r7 = "Cannot resize to a full-screen ad.";
    L127:
        com.google.android.gms.ads.internal.util.client.zzm.zzj(r7);     // Catch: Throwable -> L205
    L128:
        int[] r16 = null;
    L129:
        if (r16 != null) goto L133;
        zzh("Resize location out of screen or close button is not visible.");     // Catch: Throwable -> L205
        monitor-exit(r2);     // Catch: Throwable -> L205
        return;
    L133:
        com.google.android.gms.ads.internal.client.zzay.zzb();     // Catch: Throwable -> L205
        int r9 = com.google.android.gms.ads.internal.util.client.zzf.zzy(this.zzl, this.zzi);     // Catch: Throwable -> L205
        com.google.android.gms.ads.internal.client.zzay.zzb();     // Catch: Throwable -> L205
        int r10 = com.google.android.gms.ads.internal.util.client.zzf.zzy(this.zzl, this.zzf);     // Catch: Throwable -> L205
        ViewParent r11 = ((View) this.zzk).getParent();     // Catch: Throwable -> L205
        if (r11 != null) goto L136;
    L196:
        zzh("Webview is detached, probably in the middle of a resize or expand.");     // Catch: Throwable -> L205
        monitor-exit(r2);     // Catch: Throwable -> L205
        return;
    L136:
        if ((r11 instanceof ViewGroup) == false) goto L196;
        ViewGroup r12 = (ViewGroup) r11;     // Catch: Throwable -> L205
        r12.removeView((View) this.zzk);     // Catch: Throwable -> L205
        PopupWindow r13 = this.zzq;     // Catch: Throwable -> L205
        if (r13 != null) goto L140;
        this.zzs = r12;     // Catch: Throwable -> L205
        com.google.android.gms.ads.internal.zzu.zzp();     // Catch: Throwable -> L205
        Object r14 = this.zzk;     // Catch: Throwable -> L205
        ((View) r14).setDrawingCacheEnabled(true);     // Catch: Throwable -> L205
        Bitmap r17 = Bitmap.createBitmap(((View) r14).getDrawingCache());     // Catch: Throwable -> L205
        ((View) r14).setDrawingCacheEnabled(false);     // Catch: Throwable -> L205
        ImageView r19 = new ImageView(this.zzl);     // Catch: Throwable -> L205
        this.zzn = r19;     // Catch: Throwable -> L205
        r19.setImageBitmap(r17);     // Catch: Throwable -> L205
        this.zzm = this.zzk.zzO();     // Catch: Throwable -> L205
        this.zzs.addView(this.zzn);     // Catch: Throwable -> L205
    L141:
        RelativeLayout r20 = new RelativeLayout(this.zzl);     // Catch: Throwable -> L205
        this.zzr = r20;     // Catch: Throwable -> L205
        r20.setBackgroundColor(0);     // Catch: Throwable -> L205
        this.zzr.setLayoutParams(new ViewGroup.LayoutParams(r9, r10));     // Catch: Throwable -> L205
        com.google.android.gms.ads.internal.zzu.zzp();     // Catch: Throwable -> L205
        PopupWindow r21 = new PopupWindow(this.zzr, r9, r10, false);     // Catch: Throwable -> L205
        this.zzq = r21;     // Catch: Throwable -> L205
        r21.setOutsideTouchable(false);     // Catch: Throwable -> L205
        this.zzq.setTouchable(true);     // Catch: Throwable -> L205
        this.zzq.setClippingEnabled(!this.zzc);     // Catch: Throwable -> L205
        this.zzr.addView((View) this.zzk, -1, -1);     // Catch: Throwable -> L205
        this.zzo = new LinearLayout(this.zzl);     // Catch: Throwable -> L205
        com.google.android.gms.ads.internal.client.zzay.zzb();     // Catch: Throwable -> L205
        int r22 = com.google.android.gms.ads.internal.util.client.zzf.zzy(this.zzl, 50);     // Catch: Throwable -> L205
        com.google.android.gms.ads.internal.client.zzay.zzb();     // Catch: Throwable -> L205
        RelativeLayout.LayoutParams r23 = new RelativeLayout.LayoutParams(r22, com.google.android.gms.ads.internal.util.client.zzf.zzy(this.zzl, 50));     // Catch: Throwable -> L205
        String r24 = this.zzb;     // Catch: Throwable -> L205
        switch(r24.hashCode()) {
            case -1364013995: goto L160;
            case -1012429441: goto L157;
            case -655373719: goto L154;
            case 1163912186: goto L151;
            case 1288627767: goto L148;
            case 1755462605: goto L145;
            default: goto L162;
        };
    L162:
        byte r110 = -1;
    L164:
        if (r110 == 0) goto L181;
        int r25 = 14;
        if (r110 == 1) goto L180;
        if (r110 != 2) goto L169;
        r23.addRule(13);     // Catch: Throwable -> L205
    L182:
        this.zzo.setOnClickListener(new zzbuc(this));     // Catch: Throwable -> L205
        this.zzo.setContentDescription("Close button");     // Catch: Throwable -> L205
        this.zzr.addView(this.zzo, r23);     // Catch: Throwable -> L205
        PopupWindow r26 = this.zzq;     // Catch: RuntimeException -> L190 Throwable -> L205
        View r27 = r1.getDecorView();     // Catch: RuntimeException -> L190 Throwable -> L205
        com.google.android.gms.ads.internal.client.zzay.zzb();     // Catch: RuntimeException -> L190 Throwable -> L205
        int r28 = com.google.android.gms.ads.internal.util.client.zzf.zzy(this.zzl, r16[0]);     // Catch: RuntimeException -> L190 Throwable -> L205
        com.google.android.gms.ads.internal.client.zzay.zzb();     // Catch: RuntimeException -> L190 Throwable -> L205
        r26.showAtLocation(r27, 0, r28, com.google.android.gms.ads.internal.util.client.zzf.zzy(this.zzl, r16[1]));     // Catch: RuntimeException -> L190 Throwable -> L205
        int r29 = r16[0];     // Catch: Throwable -> L205
        int r30 = r16[1];     // Catch: Throwable -> L205
        zzbuk r31 = this.zzp;     // Catch: Throwable -> L205
        if (r31 == null) goto L187;
        r31.zza(r29, r30, this.zzi, this.zzf);     // Catch: Throwable -> L205
    L187:
        this.zzk.zzaj(zzcix.zzb(r9, r10));     // Catch: Throwable -> L205
        int r32 = r16[0];     // Catch: Throwable -> L205
        int r33 = r16[1];     // Catch: Throwable -> L205
        com.google.android.gms.ads.internal.zzu.zzp();     // Catch: Throwable -> L205
        zzk(r32, r33 - com.google.android.gms.ads.internal.util.zzt.zzR(this.zzl)[0], this.zzi, this.zzf);     // Catch: Throwable -> L205
        zzl("resized");     // Catch: Throwable -> L205
        monitor-exit(r2);     // Catch: Throwable -> L205
        return;
    L190:
        e = move-exception;
        zzh("Cannot show popup window: " + e.getMessage());     // Catch: Throwable -> L205
        this.zzr.removeView((View) this.zzk);     // Catch: Throwable -> L205
        ViewGroup r34 = this.zzs;     // Catch: Throwable -> L205
        if (r34 == null) goto L195;
        r34.removeView(this.zzn);     // Catch: Throwable -> L205
        this.zzs.addView((View) this.zzk);     // Catch: Throwable -> L205
        this.zzk.zzaj(this.zzm);     // Catch: Throwable -> L205
    L195:
        return;
    L169:
        if (r110 == 3) goto L177;
        if (r110 == 4) goto L176;
        r25 = 11;
        if (r110 == 5) goto L175;
        r23.addRule(10);     // Catch: Throwable -> L205
    L174:
        r23.addRule(r25);     // Catch: Throwable -> L205
        goto L182
    L175:
        r23.addRule(12);     // Catch: Throwable -> L205
        goto L174
    L176:
        r23.addRule(12);     // Catch: Throwable -> L205
        goto L174
    L177:
        r23.addRule(12);     // Catch: Throwable -> L205
    L178:
        r23.addRule(9);     // Catch: Throwable -> L205
        goto L182
    L180:
        r23.addRule(10);     // Catch: Throwable -> L205
        goto L174
    L181:
        r23.addRule(10);     // Catch: Throwable -> L205
        goto L178
    L145:
        if (r24.equals("top-center") == false) goto L162;
        r110 = 1;
        goto L164
    L148:
        if (r24.equals("bottom-center") == false) goto L162;
        r110 = 4;
        goto L164
    L151:
        if (r24.equals("bottom-right") == false) goto L162;
        r110 = 5;
        goto L164
    L154:
        if (r24.equals("bottom-left") == false) goto L162;
        r110 = 3;
        goto L164
    L157:
        if (r24.equals("top-left") == false) goto L162;
        r110 = 0;
        goto L164
    L160:
        if (r24.equals("center") == false) goto L162;
        r110 = 2;
        goto L164
    L140:
        r13.dismiss();     // Catch: Throwable -> L205
    L63:
        if (this.zzc == false) goto L112;
        String r35 = this.zzb;     // Catch: Throwable -> L205
        switch(r35.hashCode()) {
            case -1364013995: goto L83;
            case -1012429441: goto L80;
            case -655373719: goto L77;
            case 1163912186: goto L74;
            case 1288627767: goto L71;
            case 1755462605: goto L68;
            default: goto L85;
        };
    L85:
        byte r36 = -1;
    L86:
        if (r36 == 0) goto L101;
        if (r36 == 1) goto L99;
        if (r36 == 2) goto L98;
        if (r36 == 3) goto L96;
        if (r36 == 4) goto L94;
        if (r36 == 5) goto L93;
        int r37 = ((this.zzd + this.zzg) + r8) - 50;     // Catch: Throwable -> L205
        int r38 = this.zze;     // Catch: Throwable -> L205
    L102:
        int r39 = r38 + this.zzh;     // Catch: Throwable -> L205
    L103:
        if (r37 < 0) goto L128;
        if ((r37 + 50) > r6) goto L128;
        if (r39 < r4[0]) goto L128;
        if ((r39 + 50) > r4[1]) goto L128;
        r16 = new int[]{this.zzd + this.zzg, this.zze + this.zzh};     // Catch: Throwable -> L205
        goto L129
    L93:
        r37 = ((this.zzd + this.zzg) + r8) - 50;     // Catch: Throwable -> L205
        int r40 = this.zze;     // Catch: Throwable -> L205
    L97:
        r39 = ((r40 + this.zzh) + r15) - 50;     // Catch: Throwable -> L205
        goto L103
    L94:
        r37 = ((this.zzd + this.zzg) + (r8 >> 1)) - 25;     // Catch: Throwable -> L205
        r40 = this.zze;     // Catch: Throwable -> L205
        goto L97
    L96:
        r37 = this.zzd + this.zzg;     // Catch: Throwable -> L205
        r40 = this.zze;     // Catch: Throwable -> L205
        goto L97
    L98:
        r37 = ((this.zzd + this.zzg) + (r8 >> 1)) - 25;     // Catch: Throwable -> L205
        r39 = ((this.zze + this.zzh) + (r15 >> 1)) - 25;     // Catch: Throwable -> L205
        goto L103
    L99:
        r37 = ((this.zzd + this.zzg) + (r8 >> 1)) - 25;     // Catch: Throwable -> L205
        r38 = this.zze;     // Catch: Throwable -> L205
        goto L102
    L101:
        r37 = this.zzd + this.zzg;     // Catch: Throwable -> L205
        r38 = this.zze;     // Catch: Throwable -> L205
        goto L102
    L68:
        if (r35.equals("top-center") == false) goto L85;
        r36 = 1;
        goto L86
    L71:
        if (r35.equals("bottom-center") == false) goto L85;
        r36 = 4;
        goto L86
    L74:
        if (r35.equals("bottom-right") == false) goto L85;
        r36 = 5;
        goto L86
    L77:
        if (r35.equals("bottom-left") == false) goto L85;
        r36 = 3;
        goto L86
    L80:
        if (r35.equals("top-left") == false) goto L85;
        r36 = 0;
        goto L86
    L83:
        if (r35.equals("center") == false) goto L85;
        r36 = 2;
        goto L86
    L112:
        com.google.android.gms.ads.internal.zzu.zzp();     // Catch: Throwable -> L205
        int[] r41 = com.google.android.gms.ads.internal.util.zzt.zzV(this.zzl);     // Catch: Throwable -> L205
        com.google.android.gms.ads.internal.zzu.zzp();     // Catch: Throwable -> L205
        int[] r42 = com.google.android.gms.ads.internal.util.zzt.zzR(this.zzl);     // Catch: Throwable -> L205
        int r43 = r41[0];     // Catch: Throwable -> L205
        int r44 = this.zzd + this.zzg;     // Catch: Throwable -> L205
        int r45 = this.zze + this.zzh;     // Catch: Throwable -> L205
        if (r44 >= 0) goto L115;
        r44 = 0;
    L118:
        int r46 = r42[0];     // Catch: Throwable -> L205
        if (r45 >= r46) goto L121;
        r45 = r46;
    L124:
        r16 = new int[]{r44, r45};     // Catch: Throwable -> L205
        goto L129
    L121:
        int r47 = this.zzf;     // Catch: Throwable -> L205
        int r111 = r45 + r47;     // Catch: Throwable -> L205
        int r48 = r42[1];     // Catch: Throwable -> L205
        if (r111 <= r48) goto L124;
        r45 = r48 - r47;     // Catch: Throwable -> L205
        goto L124
    L115:
        int r112 = this.zzi;     // Catch: Throwable -> L205
        if ((r44 + r112) <= r43) goto L118;
        r44 = r43 - r112;     // Catch: Throwable -> L205
    L125:
        r7 = "Height is too small or too large.";
    L126:
        r7 = "Width is too small or too large.";
        goto L127
    }

    final /* synthetic */ void zzc(boolean r1) {
        zzm(r1);
    }

    public final void zzd(int r1, int r2, boolean r3) {
        Object r4 = this.zzj;
        monitor-enter(r4);
        this.zzd = r1;     // Catch: Throwable -> L7
        this.zze = r2;     // Catch: Throwable -> L7
        monitor-exit(r4);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void zze(int r1, int r2) {
        this.zzd = r1;
        this.zze = r2;
    }

    public final boolean zzf() {
        Object r0 = this.zzj;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.zzq == null) goto L7;
        boolean r1 = true;
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r1;
    L7:
        r1 = false;
        goto L8
    }
}
