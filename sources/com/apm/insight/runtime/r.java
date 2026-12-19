package com.apm.insight.runtime;

import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes.dex */
public class r {
    private static File a;

    public static class a {
        public String a;
        public String b;
        public long c;

        a(String r7) {
            String[] r0 = r7.split("\\s+");
            if (r0.length != 3) goto L9;
            this.a = r0[0];
            this.b = r0[1];
            this.c = Long.parseLong(r0[2]);     // Catch: Throwable -> L7
            return;
        L7:
            th = move-exception;
            com.apm.insight.c.a().a("NPTH_CATCH", new RuntimeException("err ProcessTrack line:" + r7, th));
            return;
        L9:
            com.apm.insight.c.a().a("NPTH_CATCH", new RuntimeException("err ProcessTrack line:" + r7));
        }
    }

    static {
    }

    @Nullable
    private static File a() {
        if (a != null) goto L10;
        String r0 = com.apm.insight.l.a.c(com.apm.insight.i.g());
        if (r0 != null) goto L8;
        return null;
    L8:
        long r1 = System.currentTimeMillis();
        a = new File(com.apm.insight.l.o.j(com.apm.insight.i.g()), "apminsight/ProcessTrack/" + ((r1 - (r1 % 86400000)) / 86400000) + '/' + r0.replace(':', '_') + ".txt");
    L10:
        return a;
    }

    public static File a(long r7) {
        return new File(com.apm.insight.l.o.j(com.apm.insight.i.g()), "apminsight/ProcessTrack/" + ((r7 - (r7 % 86400000)) / 86400000));
    }

    @NonNull
    public static HashMap<String, a> a(long r10, String r12) {
        File r0 = new File(com.apm.insight.l.o.j(com.apm.insight.i.g()), "apminsight/ProcessTrack/" + ((r10 - (r10 % 86400000)) / 86400000));
        String[] r11 = r0.list();
        HashMap<String, a> r13 = new HashMap();
        if (r11 == null) goto L21;
        int r1 = r11.length;
        int r2 = 0;
    L5:
        if (r2 >= r1) goto L21;
        String r3 = r11[r2];
        File r4 = new File(r0, r3);
        long r5 = r4.length();
        if (r5 <= 1048576) goto L9;
        long r6 = r5 - PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED;
    L23:
        JSONArray r7 = com.apm.insight.l.i.a(r4, r6);     // Catch: IOException -> L22
        int r8 = r7.length() - 1;     // Catch: IOException -> L22
    L11:
        if (r8 < 0) goto L20;
        String r9 = r7.optString(r8);     // Catch: IOException -> L22
        if (TextUtils.isEmpty(r9) == false) goto L16;
    L19:
        r8 = r8 - 1;
        goto L11
    L16:
        if (r9.startsWith(r12) == false) goto L19;
        r13.put(r3.replace('_', ':').replace(".txt", ""), new a(r9));     // Catch: IOException -> L22
    L20:
        r2 = r2 + 1;
        goto L5
    L9:
        r6 = 0;
    L21:
        return r13;
    }

    public static void a(String r2, String r3) {
        File r0 = a();     // Catch: Throwable -> L6
        if (r0 == null) goto L9;
        com.apm.insight.l.i.a(r0, r2 + ' ' + r3 + ' ' + System.currentTimeMillis() + '\n', true);     // Catch: Throwable -> L6
        return;
    L9:
        return;
    }
}
