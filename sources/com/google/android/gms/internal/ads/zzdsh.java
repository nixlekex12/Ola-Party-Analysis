package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import androidx.annotation.Nullable;
import com.google.android.gms.common.util.PlatformVersion;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdsh {

    @Nullable
    private Context zza;

    @Nullable
    private PopupWindow zzb;

    public zzdsh() {
    }

    public final void zza(Context r7, View r8) {
        if (PlatformVersion.isAtLeastKitKat() == true) goto L5;
        return;
    L5:
        if (PlatformVersion.isAtLeastLollipop() == false) goto L8;
        return;
    L8:
        if ((r7 instanceof Activity) == false) goto L10;
        Window r0 = ((Activity) r7).getWindow();
    L11:
        if (r0 != null) goto L13;
    L22:
        PopupWindow r9 = null;
    L23:
        this.zzb = r9;
        if (r9 != null) goto L26;
        r7 = null;
    L26:
        this.zza = r7;
        return;
    L13:
        if (r0.getDecorView() == null) goto L22;
        if (((Activity) r7).isDestroyed() == true) goto L22;
        FrameLayout r2 = new FrameLayout(r7);
        r2.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        r2.addView(r8, -1, -1);
        r9 = new PopupWindow(r2, 1, 1, false);
        r9.setOutsideTouchable(true);
        r9.setClippingEnabled(false);
        com.google.android.gms.ads.internal.util.client.zzm.zze("Displaying the 1x1 popup off the screen.");
        r9.showAtLocation(r0.getDecorView(), 0, -1, -1);     // Catch: Exception -> L21
    L10:
        r0 = null;
        goto L11
    }

    public final void zzb() {
        Context r0 = this.zza;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.zzb != null) goto L8;
        return;
    L8:
        if ((r0 instanceof Activity) == false) goto L12;
        if (((Activity) r0).isDestroyed() == false) goto L12;
    L14:
        this.zza = null;
        this.zzb = null;
        return;
    L12:
        if (this.zzb.isShowing() == false) goto L14;
        this.zzb.dismiss();
        goto L14
    }
}
