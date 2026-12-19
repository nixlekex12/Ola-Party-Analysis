package com.applovin.impl.sdk.nativeAd;

import android.net.Uri;
import com.applovin.impl.s2;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.t;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.xl;
import java.io.File;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public class a extends xl {
    private final s2 h;
    private final AppLovinNativeAdImpl i;
    private final InterfaceC0140a j;

    /* JADX INFO: renamed from: com.applovin.impl.sdk.nativeAd.a$a, reason: collision with other inner class name */
    public interface InterfaceC0140a {
        void a(AppLovinNativeAdImpl r1);
    }

    public a(AppLovinNativeAdImpl r2, k r3, InterfaceC0140a r4) {
        super("TaskCacheNativeAd", r3);
        this.h = new s2();
        this.i = r2;
        this.j = r4;
    }

    private Uri a(Uri r11) {
        if (r11 != null) goto L6;
        return null;
    L6:
        if (t.a() == false) goto L8;
        this.c.a(this.b, "Attempting to cache resource: " + r11);
    L8:
        String r12 = this.a.D().a(a(), r11.toString(), this.i.getCachePrefix(), Collections.emptyList(), false, false, this.h);
        if (StringUtils.isValidString(r12) == false) goto L21;
        File r1 = this.a.D().a(r12, a());
        if (r1 == null) goto L19;
        Uri r13 = Uri.fromFile(r1);
        if (r13 == null) goto L16;
        return r13;
    L16:
        if (t.a() == false) goto L21;
        this.c.b(this.b, "Unable to extract Uri from image file");
        goto L21
    L19:
        if (t.a() == false) goto L21;
        this.c.b(this.b, "Unable to retrieve File from cached image filename = " + r12);
    L21:
        return null;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (t.a() == false) goto L5;
        this.c.a(this.b, "Begin caching ad #" + this.i.getAdIdNumber() + "...");
    L5:
        Uri r0 = a(this.i.getIconUri());
        if (r0 == null) goto L8;
        this.i.setIconUri(r0);
    L8:
        Uri r1 = a(this.i.getMainImageUri());
        if (r1 == null) goto L11;
        this.i.setMainImageUri(r1);
    L11:
        Uri r2 = a(this.i.getPrivacyIconUri());
        if (r2 == null) goto L15;
        this.i.setPrivacyIconUri(r2);
    L15:
        if (t.a() == false) goto L17;
        this.c.a(this.b, "Finished caching ad #" + this.i.getAdIdNumber());
    L17:
        this.j.a(this.i);
    }
}
