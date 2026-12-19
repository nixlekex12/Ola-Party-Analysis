package com.google.android.gms.ads.internal.overlay;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;

/* JADX INFO: loaded from: classes2.dex */
final class zzl extends com.google.android.gms.ads.internal.util.zzb {
    final /* synthetic */ zzm zza;

    /* synthetic */ zzl(zzm r1, zzk r2) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.ads.internal.util.zzb
    public final void zza() {
        zzm r0 = this.zza;
        Bitmap r1 = com.google.android.gms.ads.internal.zzu.zzu().zza(Integer.valueOf(r0.zzc.zzo.zzf));
        if (r1 == null) goto L19;
        com.google.android.gms.ads.internal.zzu.zzp();
        zzm r2 = this.zza;
        com.google.android.gms.ads.internal.zzk r3 = r2.zzc.zzo;
        boolean r4 = r3.zzd;
        float r5 = r3.zze;
        Activity r6 = r2.zzb;
        if (r4 == true) goto L7;
    L14:
        final BitmapDrawable r7 = new BitmapDrawable(r6.getResources(), r1);
    L15:
        com.google.android.gms.ads.internal.util.zzt.zza.post(new zzj(this, r7));
        return;
    L7:
        if (r5 <= 0.0f) goto L14;
        if (r5 > 25.0f) goto L14;
        Bitmap r8 = Bitmap.createScaledBitmap(r1, r1.getWidth(), r1.getHeight(), false);     // Catch: RuntimeException -> L13
        Bitmap r9 = Bitmap.createBitmap(r8);     // Catch: RuntimeException -> L13
        RenderScript r10 = RenderScript.create(r6);     // Catch: RuntimeException -> L13
        ScriptIntrinsicBlur r11 = ScriptIntrinsicBlur.create(r10, Element.U8_4(r10));     // Catch: RuntimeException -> L13
        Allocation r12 = Allocation.createFromBitmap(r10, r8);     // Catch: RuntimeException -> L13
        Allocation r13 = Allocation.createFromBitmap(r10, r9);     // Catch: RuntimeException -> L13
        r11.setRadius(r5);     // Catch: RuntimeException -> L13
        r11.setInput(r12);     // Catch: RuntimeException -> L13
        r11.forEach(r13);     // Catch: RuntimeException -> L13
        r13.copyTo(r9);     // Catch: RuntimeException -> L13
        r7 = new BitmapDrawable(r6.getResources(), r9);     // Catch: RuntimeException -> L13
    L13:
        r7 = new BitmapDrawable(r6.getResources(), r1);
        goto L15
    }
}
