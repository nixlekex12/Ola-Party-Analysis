package com.applovin.impl;

import android.graphics.BitmapFactory;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Base64;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ca {
    private final Map a;
    private final com.applovin.impl.sdk.k b;

    public ca(Map r1, com.applovin.impl.sdk.k r2) {
        this.a = r1;
        this.b = r2;
    }

    private boolean a(Object r2) {
        if ((r2 instanceof String) == true) goto L5;
    L7:
        return false;
    L5:
        if (StringUtils.isValidString((String) r2) == false) goto L7;
        return true;
    }

    public Drawable a() {
        Object r0 = this.a.get("google_watermark");
        if (a(r0) == true) goto L15;
        this.b.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L7;
        this.b.L().b("GoogleWatermarkGenerator", "Unable to render invalid watermark: " + r0);
    L7:
        return null;
    L15:
        byte[] r1 = Base64.decode((String) r0, 0);     // Catch: Throwable -> L10
        BitmapDrawable r2 = new BitmapDrawable(com.applovin.impl.sdk.k.k().getResources(), BitmapFactory.decodeByteArray(r1, 0, r1.length));     // Catch: Throwable -> L10
        Shader.TileMode r3 = Shader.TileMode.REPEAT;     // Catch: Throwable -> L10
        r2.setTileModeXY(r3, r3);     // Catch: Throwable -> L10
        return r2;
    L10:
        th = move-exception;
        this.b.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L14;
        this.b.L().a("GoogleWatermarkGenerator", "Failed to render watermark", th);
    L14:
        return null;
    }

    public String b() {
        return "google watermark";
    }

    public boolean c() {
        return a(this.a.get("google_watermark"));
    }
}
