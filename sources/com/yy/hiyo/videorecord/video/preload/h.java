package com.yy.hiyo.videorecord.video.preload;

import android.util.LruCache;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.hiyo.videorecord.VideoRateInfo;
import com.yy.hiyo.videorecord.w;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class h {

    @NotNull
    public static final h a = null;

    @NotNull
    private static final com.google.gson.e b = null;

    @NotNull
    private static List<com.yy.hiyo.videorecord.video.preload.a> c;

    @NotNull
    private static List<com.yy.hiyo.videorecord.video.preload.a> d;

    @NotNull
    private static final LruCache<String, String> e = null;

    @SourceDebugExtension
    public static final class a<T> implements Comparator {
        public a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T r4, T r5) {
            String r6 = ((VideoRateInfo) r4).getRate();
            Long r0 = null;
            if (r6 == null) goto L5;
            Long r7 = Long.valueOf(Long.parseLong(r6));
        L6:
            String r8 = ((VideoRateInfo) r5).getRate();
            if (r8 == null) goto L10;
            r0 = Long.valueOf(Long.parseLong(r8));
        L10:
            return kotlin.comparisons.a.d(r7, r0);
        L5:
            r7 = null;
            goto L6
        }
    }

    static {
        a = new h();
        com.google.gson.e r0 = new com.google.gson.e();
        b = r0;
        c = r.p(new com.yy.hiyo.videorecord.video.preload.a[]{new com.yy.hiyo.videorecord.video.preload.a(0, 400), new com.yy.hiyo.videorecord.video.preload.a(300, 750)});
        d = r.p(new com.yy.hiyo.videorecord.video.preload.a[]{new com.yy.hiyo.videorecord.video.preload.a(0, 500), new com.yy.hiyo.videorecord.video.preload.a(350, 1000)});
        e = new LruCache(100);
        String r1 = d1.o("key_video_rate_map");
        if (CommonExtensionsKt.k(r1) == false) goto L12;
        VideoRateConfig r2 = (VideoRateConfig) r0.l(r1, VideoRateConfig.class);
        if (r2 == null) goto L12;
        List<com.yy.hiyo.videorecord.video.preload.a> r3 = r2.getRateListH264();
        if (r3 == null) goto L9;
        d = r3;
    L9:
        List<com.yy.hiyo.videorecord.video.preload.a> r4 = r2.getRateListH265();
        if (r4 == null) goto L12;
        c = r4;
    L12:
        m.l("VideoBitrateSelector", "init: video rate config: H264 = " + d + ", H265 = " + c, new Object[0]);
    }

    private h() {
    }

    private final long a(long r7) {
        if (Intrinsics.c(f(), "h264") == false) goto L5;
        List<com.yy.hiyo.videorecord.video.preload.a> r0 = d;
    L7:
        if (r7 == 0) goto L9;
    L11:
        Iterator<T> r1 = r0.iterator();
        com.yy.hiyo.videorecord.video.preload.a r2 = null;
    L13:
        if (r1.hasNext() == false) goto L17;
        com.yy.hiyo.videorecord.video.preload.a r3 = (com.yy.hiyo.videorecord.video.preload.a) r1.next();
        if (r7 < r3.a()) goto L13;
        r2 = r3;
        goto L13
    L17:
        Object r8 = r2;
    L18:
        com.yy.hiyo.videorecord.video.preload.a r9 = (com.yy.hiyo.videorecord.video.preload.a) r8;
        if (r9 != null) goto L28;
        return 750;
    L28:
        return r9.b();
    L9:
        if (com.yy.base.utils.network.g.Q(com.yy.base.g.b) == false) goto L11;
        r8 = r.t0(r0);
        goto L18
    L5:
        r0 = c;
        goto L7
    }

    @JvmStatic
    @Nullable
    public static final String c(@NotNull String r1) {
        Intrinsics.checkNotNullParameter(r1, "originUrl");
        if (a.g() == true) goto L5;
        return r1;
    L5:
        return e.get(r1);
    }

    private final List<VideoRateInfo> d(List<VideoRateInfo> r5) {
        String r0 = f();
        ArrayList r1 = new ArrayList();
        Iterator<T> r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L8;
        Object r2 = r6.next();
        if (Intrinsics.c(((VideoRateInfo) r2).getEncodeType(), r0) == false) goto L4;
        r1.add(r2);
        goto L4
    L8:
        ArrayList r7 = new ArrayList();
        Iterator r3 = r1.iterator();
    L10:
        if (r3.hasNext() == false) goto L15;
        Object r4 = r3.next();
        if (CommonExtensionsKt.k(((VideoRateInfo) r4).getRate()) == false) goto L10;
        r7.add(r4);
        goto L10
    L15:
        return r.J0(r7, new a());
    }

    private final String f() {
        if (com.yy.base.g.a() == 1) goto L5;
    L7:
        return "h265";
    L5:
        if (f.a.c() == false) goto L7;
        return "h264";
    }

    private final boolean g() {
        return f.a.d();
    }

    @Nullable
    public final String b(@NotNull w r17) {
        Intrinsics.checkNotNullParameter(r17, "videoInfo");
        if (g() == true) goto L7;
        return r17.c();
    L7:
        if (f.a.b() == true) goto L9;
    L12:
        List<VideoRateInfo> r1 = r17.b();
        boolean r3 = true;
        if (r1 != null) goto L15;
    L18:
        boolean r5 = true;
    L19:
        String r6 = null;
        if (r5 == false) goto L22;
        return null;
    L22:
        List<VideoRateInfo> r2 = d(r1);
        if (r2 != null) goto L25;
    L28:
        if (r3 == false) goto L30;
        return null;
    L30:
        long r7 = 0;
        long r9 = com.yy.hiyo.videorecord.video.preload.bandwidth.a.a.b();
        long r11 = a(r9);
        m.l("VideoBitrateSelector", "current bandWidth = " + r9 + " , expectedRate = " + r11, new Object[0]);
        Iterator<VideoRateInfo> r4 = r2.iterator();
    L32:
        if (r4.hasNext() == false) goto L40;
        VideoRateInfo r8 = r4.next();
        String r10 = r8.getRate();
        if (r10 == null) goto L32;
        long r13 = Long.parseLong(r10) / ((long) 1000);
        if (r11 < r13) goto L32;
        r6 = r8.getUrl();
        r7 = r13;
        goto L32
    L40:
        if (CommonExtensionsKt.k(r6) == false) goto L42;
        e.put(r17.c(), r6);
    L42:
        m.l("VideoBitrateSelector", f() + "： optimalBitrate = " + r7 + ", optimalBitrateUrl = " + r6 + ", " + r2 + ' ', new Object[0]);
        return r6;
    L25:
        if (r2.isEmpty() == true) goto L28;
        r3 = false;
        goto L28
    L15:
        if (r1.isEmpty() == true) goto L18;
        r5 = false;
        goto L19
    L9:
        if (p1.G(r17.a()) == false) goto L12;
        e.put(r17.c(), r17.a());
        return r17.a();
    }

    @NotNull
    public final String e(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "originUrl");
        String r0 = c(r2);
        if (r0 != null) goto L6;
        return r2;
    L6:
        return r0;
    }
}
