package com.opensource.svgaplayer.trace;

import android.graphics.Bitmap;
import com.opensource.svgaplayer.utils.log.e;
import com.opensource.svgaplayer.z;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.d0;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    @NotNull
    public static final a e = null;

    @NotNull
    private final z a;

    @NotNull
    private final Set<b> b;

    @NotNull
    private final Map<String, com.opensource.svgaplayer.trace.b> c;

    @NotNull
    private final Comparator<Pair<String, Float>> d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface b {
        void a(@NotNull String r1, @NotNull String r2, float r3);
    }

    static {
        e = new a(null);
    }

    public d(@NotNull z r2) {
        Intrinsics.checkNotNullParameter(r2, "videoItem");
        this.a = r2;
        this.b = new LinkedHashSet();
        this.c = new LinkedHashMap();
        this.d = new c();
    }

    public static /* synthetic */ int a(Pair r0, Pair r1) {
        return b(r0, r1);
    }

    private static final int b(Pair r1, Pair r2) {
        float r3 = ((Number) r1.getSecond()).floatValue();
        float r4 = ((Number) r2.getSecond()).floatValue();
        if (r4 <= r3) goto L7;
        return 1;
    L7:
        if (r3 <= r4) goto L10;
        return -1;
    L10:
        return 0;
    }

    @NotNull
    public final List<Pair<String, Float>> c() {
        if (com.opensource.svgaplayer.d.a.p() == false) goto L5;
        ArrayList r0 = new ArrayList(this.c.size());
        Iterator<Map.Entry<String, com.opensource.svgaplayer.trace.b>> r1 = this.c.entrySet().iterator();
    L8:
        if (r1.hasNext() == false) goto L10;
        Map.Entry<String, com.opensource.svgaplayer.trace.b> r2 = r1.next();
        r0.add(new Pair(r2.getKey(), Float.valueOf(r2.getValue().b())));
        goto L8
    L10:
        Collections.sort(r0, this.d);
        return r0;
    L5:
        return r.m();
    }

    public final void d() {
        if (com.opensource.svgaplayer.d.a.p() == true) goto L5;
        return;
    L5:
        List<Pair<String, Float>> r0 = c();
        com.opensource.svgaplayer.utils.log.d.a("PerformanceTracker", "Render times for " + this.a.A() + ':');
        int r1 = r0.size();
        int r4 = 0;
    L6:
        if (r4 >= r1) goto L8;
        Pair<String, Float> r5 = r0.get(r4);
        d0 r6 = d0.a;
        String r7 = String.format("\t\t%30s:%.2f", Arrays.copyOf(new Object[]{r5.getFirst(), r5.getSecond()}, 2));
        Intrinsics.checkNotNullExpressionValue(r7, "format(format, *args)");
        com.opensource.svgaplayer.utils.log.d.a("PerformanceTracker", r7);
        r4 = r4 + 1;
        goto L6
    }

    public final void e(@NotNull String r8, @Nullable Bitmap r9, long r10, int r12) {
        Intrinsics.checkNotNullParameter(r8, "uri");
        com.opensource.svgaplayer.d.a r1 = com.opensource.svgaplayer.d.a.f();
        if (r1 == null) goto L6;
        r1.a(r8, r9, r10, r12);
    L6:
        if (e.c() == false) goto L9;
        com.opensource.svgaplayer.utils.log.d.e("PerformanceTracker", "isMemoryCacheEnabled: " + com.opensource.svgaplayer.d.n() + " parserImages from JSONObject: imageMap size: " + r12 + ", total mem size: " + (r10 / ((long) Segment.SHARE_MINIMUM)) + " KB");
        return;
    }

    public final void f(@NotNull String r4, float r5) {
        Intrinsics.checkNotNullParameter(r4, "layerName");
        if (com.opensource.svgaplayer.d.a.p() == true) goto L5;
        return;
    L5:
        com.opensource.svgaplayer.trace.b r0 = this.c.get(r4);
        if (r0 != null) goto L8;
        r0 = new com.opensource.svgaplayer.trace.b();
        this.c.put(r4, r0);
    L8:
        r0.a(r5);
        Iterator<b> r1 = this.b.iterator();
    L10:
        if (r1.hasNext() == false) goto L12;
        r1.next().a(this.a.A(), r4, r5);
        goto L10
    }
}
