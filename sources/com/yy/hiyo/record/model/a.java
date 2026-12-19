package com.yy.hiyo.record.model;

import com.yy.base.utils.r;
import com.yy.hiyo.record.data.MusicInfo;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class a {

    @NotNull
    public static final a a = null;
    private static int b;

    @NotNull
    private static String c;
    private static long d;

    @NotNull
    private static String e;

    @NotNull
    private static String f;

    @NotNull
    private static String g;

    @NotNull
    private static String h;
    private static boolean i;
    private static boolean j;
    private static boolean k;

    @NotNull
    private static String l;

    static {
        a = new a();
        b = 60;
        c = "";
        d = -1;
        e = "";
        f = "";
        g = "";
        h = "";
        j = true;
        k = true;
        l = "99";
    }

    private a() {
    }

    public final int a() {
        return b;
    }

    public final int b(long r4) {
        if (r4 == d) goto L5;
        return 0;
    L5:
        if (r.e(c) == true) goto L15;
        return Integer.parseInt(c);
    L8:
        e = move-exception;
        e.printStackTrace();
        return 0;
    L15:
        return 0;
    }

    public final boolean c() {
        return k;
    }

    public final boolean d() {
        return Intrinsics.c(l, "6");
    }

    public final boolean e() {
        return Intrinsics.c(l, "11");
    }

    public final boolean f() {
        return i;
    }

    @Nullable
    public final MusicInfo g() {
        long r0 = d;
        if (r0 != 8) goto L7;
        MusicInfo r1 = new MusicInfo();
    L5:
        r1.setLocalLyric(g);
        r1.setLocalPath(f);
        r1.setSongId(e);
        r1.setSongName(h);
        r1.setMCanRecordAudio(j);
        return r1;
    L7:
        if (r0 != 4) goto L9;
        r1 = new MusicInfo();
        goto L5
    L9:
        return null;
    }

    public final void h() {
        c = "";
        d = -1;
        e = "";
        f = "";
        g = "";
    }

    public final void i() {
        c = "";
    }

    public final void j(@Nullable Map<String, ? extends Object> r3, long r4) {
        if (r3 == null) goto L40;
        Object r0 = r3.get("maskId");
        Object r1 = "";
        if (r0 != null) goto L6;
        r0 = "";
    L6:
        c = (String) r0;
        Object r2 = r3.get("songId");
        if (r2 != null) goto L9;
        r2 = "";
    L9:
        e = (String) r2;
        Object r5 = r3.get("MTV_LOCALMUSIC");
        if (r5 != null) goto L12;
        r5 = "";
    L12:
        f = (String) r5;
        Object r6 = r3.get("MTV_LOCALLYRIC");
        if (r6 != null) goto L15;
        r6 = "";
    L15:
        g = (String) r6;
        Object r7 = r3.get("MTV_SONG_NAME");
        if (r7 == null) goto L19;
        r1 = r7;
    L19:
        h = (String) r1;
        Object r8 = r3.get("TOOL_ONE_TAB");
        if (r8 != null) goto L22;
        r8 = "false";
    L22:
        i = Boolean.parseBoolean(r8.toString());
        Object r9 = r3.get("TOOL_RECORD_AUDIO_ENABLE");
        Object r10 = "true";
        if (r9 != null) goto L25;
        r9 = "true";
    L25:
        j = Boolean.parseBoolean(r9.toString());
        Object r11 = r3.get("TOOL_RECORD_EXIT_CHANNEL");
        if (r11 == null) goto L29;
        r10 = r11;
    L29:
        k = Boolean.parseBoolean(r10.toString());
        Object r12 = r3.get("PAGESOURCE");
        if (r12 != null) goto L32;
        r12 = "99";
    L32:
        l = (String) r12;
        Object r13 = r3.get("MAX_RECORD_TIME");
        int r14 = 60;
        if (r13 != null) goto L35;
        r13 = 60;
    L35:
        int r15 = ((Integer) r13).intValue();
        if (r15 <= 0) goto L39;
        r14 = r15;
    L39:
        b = r14;
    L40:
        d = r4;
        if (r3 == null) goto L46;
        Iterator<Map.Entry<String, ? extends Object>> r16 = r3.entrySet().iterator();
    L44:
        if (r16.hasNext() == false) goto L48;
        Map.Entry<String, ? extends Object> r17 = r16.next();
        goto L44
    L48:
        return;
    }

    public final void k(int r1) {
        b = r1;
    }

    public final void l(boolean r1) {
        i = r1;
    }
}
