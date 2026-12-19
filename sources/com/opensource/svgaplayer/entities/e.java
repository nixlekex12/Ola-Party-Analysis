package com.opensource.svgaplayer.entities;

import com.opensource.svgaplayer.proto.FrameEntity;
import com.opensource.svgaplayer.proto.SpriteEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class e {

    @Nullable
    private final String a;

    @Nullable
    private final String b;

    @NotNull
    private final List<f> c;

    public e(@NotNull SpriteEntity r6) {
        Intrinsics.checkNotNullParameter(r6, "obj");
        this.a = r6.imageKey;
        this.b = r6.matteKey;
        List<FrameEntity> r7 = r6.frames;
        if (r7 == null) goto L14;
        List<f> r0 = new ArrayList(r.w(r7, 10));
        Iterator<T> r8 = r7.iterator();
        f r1 = null;
    L6:
        if (r8.hasNext() == false) goto L15;
        FrameEntity r2 = (FrameEntity) r8.next();
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        f r3 = new f(r2);
        if ((!r3.d().isEmpty()) == false) goto L13;
        if (((SVGAVideoShapeEntity) r.h0(r3.d())).i() == false) goto L13;
        if (r1 == null) goto L13;
        r3.f(r1.d());
    L13:
        r0.add(r3);
        r1 = r3;
    L15:
        this.c = r0;
        return;
    L14:
        r0 = r.m();
        goto L15
    }

    public e(@NotNull JSONObject r6) {
        Intrinsics.checkNotNullParameter(r6, "obj");
        this.a = r6.optString("imageKey");
        this.b = r6.optString("matteKey");
        ArrayList r0 = new ArrayList();
        JSONArray r7 = r6.optJSONArray("frames");
        if (r7 == null) goto L17;
        int r1 = 0;
        int r2 = r7.length();
    L5:
        if (r1 >= r2) goto L17;
        JSONObject r3 = r7.optJSONObject(r1);
        if (r3 == null) goto L16;
        Intrinsics.checkNotNullExpressionValue(r3, "optJSONObject(i)");
        f r4 = new f(r3);
        if ((!r4.d().isEmpty()) == true) goto L11;
    L15:
        r0.add(r4);
        goto L16
    L11:
        if (((SVGAVideoShapeEntity) r.h0(r4.d())).i() == false) goto L15;
        if (r0.size() <= 0) goto L15;
        r4.f(((f) r.t0(r0)).d());
    L16:
        r1 = r1 + 1;
    L17:
        this.c = r.U0(r0);
    }

    @NotNull
    public final List<f> a() {
        return this.c;
    }

    @Nullable
    public final String b() {
        return this.a;
    }

    @Nullable
    public final String c() {
        return this.b;
    }
}
