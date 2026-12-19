package com.google.android.play.core.splitinstall.internal;

import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbw {
    public static String zza(File r3) {
        if (r3.getName().endsWith(".apk") == false) goto L17;
        String r1 = "";
        String r4 = r3.getName().replaceFirst("(_\\d+)?\\.apk", "");
        if (r4.equals("base-master") == false) goto L7;
    L15:
        return "";
    L7:
        if (r4.equals("base-main") == true) goto L15;
        String r0 = "base-";
        if (r4.startsWith("base-") == false) goto L14;
        r1 = "config.";
    L13:
        return r4.replace(r0, r1);
    L14:
        r4 = r4.replace("-", ".config.").replace(".config.master", "");
        r0 = ".config.main";
        goto L13
    L17:
        throw new IllegalArgumentException("Non-apk found in splits directory.");
    }
}
