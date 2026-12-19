package com.snapchat.kit.sdk.creative.media;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class SnapSticker {
    private final File a;
    private float b;
    private float c;
    private float d;
    private float e;
    private float f;
    private float g;
    private float h;
    private boolean i;

    SnapSticker(@NonNull File r2) {
        this.c = 0.5f;
        this.d = 0.5f;
        this.a = r2;
    }

    public JSONObject getJsonForm(@NonNull Uri r7, Context r8) {
        float r9 = r8.getResources().getDisplayMetrics().density;
        JSONObject r0 = new JSONObject();
        r0.put("uri", r7);     // Catch: JSONException -> L15
        r0.put("posX", this.c);     // Catch: JSONException -> L15
        r0.put("posY", this.d);     // Catch: JSONException -> L15
        r0.put("rotation", this.b);     // Catch: JSONException -> L15
        float r10 = this.g;     // Catch: JSONException -> L15
        if (r10 == 0.0f) goto L7;
        r0.put("widthDp", r10);     // Catch: JSONException -> L15
        r0.put("width", this.g * r9);     // Catch: JSONException -> L15
    L8:
        float r11 = this.h;     // Catch: JSONException -> L15
        if (r11 == 0.0f) goto L12;
        r0.put("heightDp", r11);     // Catch: JSONException -> L15
        r0.put("height", this.h * r9);     // Catch: JSONException -> L15
    L13:
        r0.put("isAnimated", this.i);     // Catch: JSONException -> L15
        goto L14
    L12:
        r0.put("height", this.f);     // Catch: JSONException -> L15
        goto L13
    L7:
        r0.put("width", this.e);     // Catch: JSONException -> L15
    L14:
        return r0;
    }

    @NonNull
    public File getStickerFile() {
        return this.a;
    }

    @Deprecated
    public void setHeight(@FloatRange float r1) {
        this.f = r1;
    }

    public void setHeightDp(@FloatRange float r1) {
        this.h = r1;
    }

    public void setPosX(@FloatRange float r1) {
        this.c = r1;
    }

    public void setPosY(@FloatRange float r1) {
        this.d = r1;
    }

    public void setRotationDegreesClockwise(@FloatRange float r1) {
        this.b = r1;
    }

    @Deprecated
    public void setWidth(@FloatRange float r1) {
        this.e = r1;
    }

    public void setWidthDp(@FloatRange float r1) {
        this.g = r1;
    }
}
