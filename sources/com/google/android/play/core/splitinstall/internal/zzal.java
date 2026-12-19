package com.google.android.play.core.splitinstall.internal;

import android.content.res.AssetManager;
import androidx.annotation.Nullable;
import java.io.File;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzal {
    private final com.google.android.play.core.splitcompat.zza zza;

    @Nullable
    private XmlPullParser zzb;

    public zzal(com.google.android.play.core.splitcompat.zza r1) {
        this.zza = r1;
    }

    public final long zza() throws IOException, XmlPullParserException {
        if (this.zzb == null) goto L31;
    L4:
        int r0 = this.zzb.next();
        if (r0 == 2) goto L9;
        if (r0 != 1) goto L4;
    L29:
        throw new XmlPullParserException("Couldn't find manifest entry at top-level.");
    L9:
        if (this.zzb.getName().equals("manifest") == false) goto L29;
        String r1 = this.zzb.getAttributeValue("http://schemas.android.com/apk/res/android", "versionCode");
        String r2 = this.zzb.getAttributeValue("http://schemas.android.com/apk/res/android", "versionCodeMajor");
        if (r1 == null) goto L27;
        int r3 = Integer.parseInt(r1);     // Catch: NumberFormatException -> L23
        if (r2 == null) goto L16;
        return (((long) Integer.parseInt(r2)) << 32) | (((long) r3) & 4294967295L);
    L20:
        e = move-exception;
        throw new XmlPullParserException(String.format("Couldn't parse versionCodeMajor to int: %s", new Object[]{e.getMessage()}));
    L16:
        return r3;
    L23:
        e = move-exception;
        throw new XmlPullParserException(String.format("Couldn't parse versionCode to int: %s", new Object[]{e.getMessage()}));
    L27:
        throw new XmlPullParserException("Manifest entry doesn't contain 'versionCode' attribute.");
    L31:
        throw new XmlPullParserException("Manifest file needs to be loaded before parsing.");
    }

    public final void zzb(AssetManager r2, File r3) throws IOException {
        this.zzb = r2.openXmlResourceParser(com.google.android.play.core.splitcompat.zza.zzc(r2, r3), "AndroidManifest.xml");
    }
}
