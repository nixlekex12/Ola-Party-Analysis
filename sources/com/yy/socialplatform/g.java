package com.yy.socialplatform;

import android.app.Activity;
import com.applovin.adview.AppLovinFullscreenActivity;
import com.bytedance.sdk.openadsdk.activity.TTBaseActivity;
import com.google.android.gms.ads.AdActivity;
import com.vungle.ads.internal.ui.VungleActivity;
import com.yy.socialplatformbase.callback.q;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class g implements q {
    public g() {
    }

    @Override // com.yy.socialplatformbase.callback.q
    public boolean fc(@NotNull Activity r2) {
        Intrinsics.checkNotNullParameter(r2, "activity");
        if ((r2 instanceof AdActivity) == false) goto L5;
    L14:
        return true;
    L5:
        if ((r2 instanceof com.bytedance.sdk.openadsdk.activity.AdActivity) == true) goto L14;
        if ((r2 instanceof TTBaseActivity) == true) goto L14;
        if ((r2 instanceof VungleActivity) == true) goto L14;
        if ((r2 instanceof AppLovinFullscreenActivity) == true) goto L14;
        return false;
    }
}
