package com.google.android.gms.ads.internal.util;

import android.annotation.TargetApi;
import android.app.Activity;
import android.graphics.Rect;
import android.media.AudioManager;
import android.text.TextUtils;
import android.view.DisplayCutout;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import androidx.core.view.k;
import androidx.core.view.p3;
import com.applovin.impl.gx;
import com.google.android.gms.internal.ads.zzbeg;
import com.google.android.gms.internal.ads.zzbep;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.Iterator;
import java.util.Locale;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes2.dex */
@ParametersAreNonnullByDefault
@TargetApi(AvailableCode.APP_IS_BACKGROUND_OR_LOCKED)
public class zzy extends zzw {
    public zzy() {
    }

    static final /* synthetic */ WindowInsets zzl(Activity r9, View r10, WindowInsets r11) {
        if (com.google.android.gms.ads.internal.zzu.zzo().zzi().zzm() != null) goto L15;
        DisplayCutout r0 = p3.a(r11);
        String r2 = "";
        if (r0 == null) goto L14;
        zzg r3 = com.google.android.gms.ads.internal.zzu.zzo().zzi();
        Iterator r1 = k.a(r0).iterator();
    L8:
        if (r1.hasNext() == false) goto L13;
        Rect r4 = (Rect) r1.next();
        String r5 = String.format(Locale.US, "%d,%d,%d,%d", new Object[]{Integer.valueOf(r4.left), Integer.valueOf(r4.top), Integer.valueOf(r4.right), Integer.valueOf(r4.bottom)});
        if (TextUtils.isEmpty(r2) == true) goto L12;
        r2 = r2.concat(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
    L12:
        r2 = r2.concat(String.valueOf(r5));
        goto L8
    L13:
        r3.zzD(r2);
        goto L15
    L14:
        com.google.android.gms.ads.internal.zzu.zzo().zzi().zzD("");
    L15:
        zzn(false, r9);
        return r10.onApplyWindowInsets(r11);
    }

    private static final void zzn(boolean r3, Activity r4) {
        Window r5 = r4.getWindow();
        WindowManager.LayoutParams r0 = r5.getAttributes();
        int r1 = r0.layoutInDisplayCutoutMode;
        int r2 = 1;
        if (true == r3) goto L5;
        r2 = 2;
    L5:
        if (r2 == r1) goto L8;
        r0.layoutInDisplayCutoutMode = r2;
        r5.setAttributes(r0);
        return;
    }

    @Override // com.google.android.gms.ads.internal.util.zzab
    public final int zzj(AudioManager r2) {
        return gx.a(r2, 3);
    }

    @Override // com.google.android.gms.ads.internal.util.zzab
    public final void zzk(final Activity r3) {
        zzbeg r0 = zzbep.zzbg;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L5;
        return;
    L5:
        if (com.google.android.gms.ads.internal.zzu.zzo().zzi().zzm() == null) goto L7;
        return;
    L7:
        if (d.a(r3) == true) goto L12;
        zzn(true, r3);
        r3.getWindow().getDecorView().setOnApplyWindowInsetsListener(new zzx(this, r3));
        return;
    }
}
