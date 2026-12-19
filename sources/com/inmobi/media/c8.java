package com.inmobi.media;

import android.view.MotionEvent;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes4.dex */
public final class c8 {

    @NotNull
    public final a a;
    public final String b;
    public float c;
    public float d;
    public float e;
    public float f;
    public int g;
    public int h;
    public float i;

    @Nullable
    public JSONArray j;

    @Nullable
    public MotionEvent k;
    public int l;

    public interface a {
        void a(@NotNull c8 r1);

        void a(@NotNull c8 r1, @NotNull MotionEvent r2, @NotNull MotionEvent r3);

        void b(@NotNull c8 r1, @NotNull MotionEvent r2, @NotNull MotionEvent r3);
    }

    public c8(@NotNull a r2) {
        Intrinsics.checkNotNullParameter(r2, "mListener");
        this.a = r2;
        this.b = c8.class.getSimpleName();
        this.l = Integer.MAX_VALUE;
        this.g = -1;
        this.h = -1;
    }

    public final int a(float r1, float r2, float r3, float r4) {
        float r5 = r1 - r2;
        float r6 = r3 - r4;
        return (int) Math.sqrt((r5 * r5) + (r6 * r6));
    }
}
