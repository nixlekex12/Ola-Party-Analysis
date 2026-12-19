package com.opensource.svgaplayer;

import android.media.AudioAttributes;
import android.media.SoundPool;
import java.io.FileDescriptor;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class x {

    @NotNull
    public static final x a = null;
    private static final String b = null;

    @Nullable
    private static SoundPool c;

    @NotNull
    private static final Map<Integer, a> d = null;

    @NotNull
    private static final List<Integer> e = null;

    @NotNull
    private static final Object f = null;
    private static int g;
    private static volatile boolean h;
    private static boolean i;
    private static float j;

    public interface a {
        void onComplete();
    }

    static {
        a = new x();
        b = x.class.getSimpleName();
        d = new LinkedHashMap();
        e = new ArrayList();
        f = new Object();
        g = 8;
        i = true;
        j = 1.0f;
    }

    private x() {
    }

    public static /* synthetic */ void a(SoundPool r0, int r1, int r2) {
        l(r0, r1, r2);
    }

    private final void b() {
        if (i == true) goto L6;
        return;
    L6:
        if (e.isEmpty() == false) goto L9;
        String r0 = b;
        Intrinsics.checkNotNullExpressionValue(r0, "TAG");
        com.opensource.svgaplayer.utils.log.d.e(r0, "auto release");
        j();
        return;
    }

    private final boolean c() {
        boolean r0 = g();
        if (r0 == true) goto L5;
        String r1 = b;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        com.opensource.svgaplayer.utils.log.d.b(r1, "soundPool is null, you need call init() !!!");
    L5:
        return r0;
    }

    private final SoundPool d(int r3) {
        AudioAttributes r0 = new AudioAttributes.Builder().setUsage(1).build();
        return new SoundPool.Builder().setAudioAttributes(r0).setMaxStreams(r3).build();
    }

    private final SoundPool k() {
        SoundPool r0 = c;
        if (r0 == null) goto L7;
        Intrinsics.e(r0);
        return r0;
    L7:
        if (h == false) goto L9;
        Object r1 = f;
        monitor-enter(r1);
        SoundPool r2 = c;     // Catch: Throwable -> L23
        if (r2 == null) goto L17;
        Intrinsics.e(r2);     // Catch: Throwable -> L23
        monitor-exit(r1);
        return r2;
    L17:
        SoundPool r3 = a.d(g);     // Catch: Throwable -> L23
        c = r3;     // Catch: Throwable -> L23
        if (r3 == null) goto L20;
        r3.setOnLoadCompleteListener(new w());     // Catch: Throwable -> L23
    L20:
        SoundPool r4 = c;     // Catch: Throwable -> L23
        monitor-exit(r1);
        return r4;
    L23:
        th = move-exception;
        throw th;
    L9:
        return c;
    }

    private static final void l(SoundPool r2, int r3, int r4) {
        String r5 = b;
        Intrinsics.checkNotNullExpressionValue(r5, "TAG");
        com.opensource.svgaplayer.utils.log.d.a(r5, "SoundPool onLoadComplete soundId=" + r3 + " status=" + r4);
        if (r4 != 0) goto L10;
        Map<Integer, a> r6 = d;
        if (r6.containsKey(Integer.valueOf(r3)) == false) goto L11;
        a r7 = r6.get(Integer.valueOf(r3));
        if (r7 == null) goto L12;
        r7.onComplete();
        return;
    L12:
        return;
    L11:
        return;
    }

    public final void e() {
        f(20);
    }

    public final void f(int r4) {
        String r0 = b;
        Intrinsics.checkNotNullExpressionValue(r0, "TAG");
        com.opensource.svgaplayer.utils.log.d.a(r0, "**************** init **************** " + r4);
        h = true;
        g = r4;
    }

    public final boolean g() {
        return h;
    }

    public final int h(@Nullable a r8, @Nullable FileDescriptor r9, long r10, long r12, int r14) {
        if (c() == true) goto L6;
        return -1;
    L6:
        SoundPool r0 = k();
        Intrinsics.e(r0);
        int r11 = r0.load(r9, r10, r12, r14);
        String r13 = b;
        Intrinsics.checkNotNullExpressionValue(r13, "TAG");
        com.opensource.svgaplayer.utils.log.d.a(r13, "load soundId=" + r11 + " callBack=" + r8);
        if (r8 == null) goto L11;
        Map<Integer, a> r15 = d;
        if (r15.containsKey(Integer.valueOf(r11)) == true) goto L11;
        r15.put(Integer.valueOf(r11), r8);
    L11:
        List<Integer> r16 = e;
        if (r16.contains(Integer.valueOf(r11)) == true) goto L14;
        r16.add(Integer.valueOf(r11));
    L14:
        return r11;
    }

    public final int i(int r10) {
        if (c() == true) goto L6;
        return -1;
    L6:
        String r0 = b;
        Intrinsics.checkNotNullExpressionValue(r0, "TAG");
        com.opensource.svgaplayer.utils.log.d.a(r0, "play soundId=" + r10);
        SoundPool r2 = k();
        Intrinsics.e(r2);
        float r5 = j;
        return r2.play(r10, r5, r5, 1, 0, 1.0f);
    }

    public final void j() {
        String r0 = b;
        Intrinsics.checkNotNullExpressionValue(r0, "TAG");
        com.opensource.svgaplayer.utils.log.d.a(r0, "**************** release ****************");
        Map<Integer, a> r1 = d;
        boolean r2 = true;
        if ((!r1.isEmpty()) == false) goto L5;
        r1.clear();
    L5:
        List<Integer> r3 = e;
        if (r3 != null) goto L8;
    L11:
        if (r2 == false) goto L13;
        r3.clear();
    L13:
        Object r4 = f;
        monitor-enter(r4);
        SoundPool r5 = c;     // Catch: Throwable -> L23
        if (r5 == null) goto L20;
        c = null;     // Catch: Throwable -> L23
        if (r5 == null) goto L20;
        r5.release();     // Catch: Throwable -> L23
    L20:
        Unit r6 = Unit.a;     // Catch: Throwable -> L23
        monitor-exit(r4);
        return;
    L23:
        th = move-exception;
        throw th;
    L8:
        if (r3.isEmpty() == true) goto L11;
        r2 = false;
        goto L11
    }

    public final void m(int r4) {
        if (c() == true) goto L5;
        return;
    L5:
        String r0 = b;
        Intrinsics.checkNotNullExpressionValue(r0, "TAG");
        com.opensource.svgaplayer.utils.log.d.a(r0, "stop soundId=" + r4);
        SoundPool r1 = k();
        Intrinsics.e(r1);
        r1.stop(r4);
    }

    public final void n(int r4) {
        if (c() == true) goto L5;
        return;
    L5:
        String r0 = b;
        Intrinsics.checkNotNullExpressionValue(r0, "TAG");
        com.opensource.svgaplayer.utils.log.d.a(r0, "unload soundId=" + r4);
        SoundPool r1 = k();
        Intrinsics.e(r1);
        r1.unload(r4);
        d.remove(Integer.valueOf(r4));
        e.remove(Integer.valueOf(r4));
        if (i == false) goto L9;
        b();
        return;
    }
}
