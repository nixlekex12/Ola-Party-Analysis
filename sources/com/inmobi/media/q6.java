package com.inmobi.media;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Base64;
import com.inmobi.adquality.models.AdQualityResult;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class q6 extends ea {

    @NotNull
    public final AdQualityResult y;

    @NotNull
    public final AdConfig.AdQualityConfig z;

    public q6(@NotNull AdQualityResult r11, @NotNull ce r12, @NotNull AdConfig.AdQualityConfig r13) {
        Intrinsics.checkNotNullParameter(r11, "result");
        Intrinsics.checkNotNullParameter(r12, "uidMap");
        Intrinsics.checkNotNullParameter(r13, "config");
        super("POST", r11.getBeaconUrl(), r12, false, null, "application/json", false, 64);
        this.y = r11;
        this.z = r13;
    }

    @Override // com.inmobi.media.ea
    public void f() {
        h0.a("JsonBeaconRequest", "preparing beacon request");
        this.t = false;
        this.u = false;
        this.x = false;
        this.v = false;
        super.f();
        h0.a("JsonBeaconRequest", "getScreenshot");
        if (this.y.getImageLocation().length() <= 0) goto L5;
        boolean r2 = true;
    L6:
        if (r2 == false) goto L25;
        h0.a("JsonBeaconRequest", "screen shot image found in DB");
        Bitmap r3 = BitmapFactory.decodeFile(this.y.getImageLocation());     // Catch: FileNotFoundException -> L23
        ByteArrayOutputStream r4 = new ByteArrayOutputStream();     // Catch: FileNotFoundException -> L23
        if (r3 == null) goto L12;
        r3.compress(Bitmap.CompressFormat.JPEG, 100, r4);     // Catch: FileNotFoundException -> L23
    L12:
        byte[] r5 = r4.toByteArray();     // Catch: FileNotFoundException -> L23
        Intrinsics.checkNotNullExpressionValue(r5, "bos.toByteArray()");     // Catch: FileNotFoundException -> L23
        if (r5.length != 0) goto L15;
        boolean r6 = true;
    L17:
        if ((true ^ r6) == false) goto L26;
        JSONObject r7 = this.l;     // Catch: FileNotFoundException -> L23
        if (r7 == null) goto L26;
        r7.put("screenshotImageByte", Base64.encodeToString(r5, 0));     // Catch: FileNotFoundException -> L23
    L26:
        h0.a("JsonBeaconRequest", "getExtras");
    L37:
        e = move-exception;
        h0.a("JsonBeaconRequest", "error while adding extras", e);
    L39:
        h0.a("JsonBeaconRequest", "result has no extras");
    L40:
        h0.a("JsonBeaconRequest", "getExtras");
        if (r2.a(this.y.getSdkModelResult()) == false) goto L46;
        JSONObject r0 = this.l;
        if (r0 == null) goto L53;
        r0.put("sdkModelInfo", this.y.getSdkModelResult());
        return;
    L53:
        return;
    L46:
        h0.a("JsonBeaconRequest", "result has no model info");
        return;
    L28:
        if (r2.a(this.y.getExtras()) == false) goto L39;
        String r8 = this.y.getExtras();     // Catch: JSONException -> L37
        if (r8 == null) goto L40;
        JSONObject r9 = this.l;     // Catch: JSONException -> L37
        if (r9 == null) goto L40;
        r9.put("templateInfo", new JSONObject(r8));     // Catch: JSONException -> L37
        goto L40
    L15:
        r6 = false;
    L23:
        e = move-exception;
        h0.a("JsonBeaconRequest", "image file not found...", e);
    L25:
        h0.a("JsonBeaconRequest", "result produced no screenshot");
        goto L26
    L5:
        r2 = false;
        goto L6
    }
}
