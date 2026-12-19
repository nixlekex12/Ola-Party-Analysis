package com.ycloud.audio;

import android.text.TextUtils;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public class c {
    private static c c;
    private static String d;
    private File a;
    private int b;

    static {
        c = new c();
        d = ".t";
    }

    private c() {
    }

    public static c d() {
        return c;
    }

    public String a(String r4) {
        String r0 = r4.substring(0, r4.lastIndexOf("."));
        com.ycloud.toolbox.log.c.l("AudioFileCacheMgr", " finishCache " + r0 + " >> " + r4);
        File r1 = new File(r0);
        File r2 = new File(r4);
        if (r1.exists() == false) goto L6;
        r2.delete();
    L8:
        return r0;
    L6:
        if (r2.exists() == false) goto L8;
        r2.renameTo(r1);
        goto L8
    }

    public String b(String r5, int r6, int r7) {
        File r0 = this.a;
        if (r0 != null) goto L5;
        return null;
    L5:
        String[] r2 = r5.split(File.separator);
        if (r2.length <= 0) goto L16;
        String r3 = r2[r2.length - 1];
        if (TextUtils.isEmpty(r3) == false) goto L10;
        return null;
    L10:
        int r4 = r3.lastIndexOf(".");
        if (r4 >= 0) goto L15;
        com.ycloud.toolbox.log.c.e("AudioFileCacheMgr", "getCacheFilePath name:" + r3);
        return null;
    L15:
        return new File(r0, (Integer.toString(r5.hashCode()) + "_" + r3.substring(0, r4)) + (r6 / 1000) + "s" + r7 + "c.wav").getPath();
    L16:
        return null;
    }

    public String c(String r2, int r3, int r4) {
        String r5 = b(r2, r3, r4);
        StringBuilder r6 = new StringBuilder();
        r6.append(r5);
        r6.append(d);
        int r7 = this.b;
        this.b = r7 + 1;
        r6.append(r7);
        return new File(r6.toString()).getPath();
    }

    public void e(String r7) {
        if (this.a != null) goto L25;
        File r1 = new File(r7, "magic_audio_cache");
        this.a = r1;
        if (r1.exists() == true) goto L19;
        this.a.mkdirs();
    L19:
    L17:
        com.ycloud.toolbox.log.c.e("AudioFileCacheMgr", "audio file cache clear error");
        return;
    L8:
        if (this.a.isDirectory() == false) goto L26;
        File[] r8 = this.a.listFiles();     // Catch: Exception -> L17
        int r2 = r8.length;     // Catch: Exception -> L17
        int r3 = 0;
    L10:
        if (r3 >= r2) goto L27;
        File r4 = r8[r3];     // Catch: Exception -> L17
        if (r4.isFile() == false) goto L16;
        if (r4.getName().contains(d) == false) goto L16;
        com.ycloud.toolbox.log.c.l("AudioFileCacheMgr", " clear cache tmp file " + r4.getPath());     // Catch: Exception -> L17
        r4.delete();     // Catch: Exception -> L17
    L16:
        r3 = r3 + 1;
        goto L10
    L27:
        return;
    L26:
        return;
    }
}
