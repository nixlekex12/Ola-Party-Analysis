package com.inmobi.media;

import android.graphics.Bitmap;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class t9 extends o8 {
    public boolean A;
    public boolean B;
    public boolean C;
    public int D;
    public int E;

    @Nullable
    public Map<String, Object> F;
    public final boolean x;

    @NotNull
    public final List<o8> y;
    public boolean z;

    public static final class a extends p8 {
        public a(int r17, int r18, int r19, int r20, int r21, int r22, int r23, int r24, @Nullable m9 r25) {
            super(r17, r18, r19, r20, r21, r22, r23, r24, null, "none", "straight", "#ff000000", "#00000000", r25, 256);
        }
    }

    public t9(@NotNull String r10, @NotNull String r11, @NotNull p8 r12, @Nullable ve r13, boolean r14, boolean r15, boolean r16, boolean r17, boolean r18, @Nullable List<? extends p9> r19, @Nullable JSONObject r20, @Nullable Bitmap r21, boolean r22) {
        Intrinsics.checkNotNullParameter(r10, "assetId");
        Intrinsics.checkNotNullParameter(r11, "assetName");
        Intrinsics.checkNotNullParameter(r12, "assetStyle");
        super(r10, r11, "VIDEO", r12, null, 16);
        this.x = r22;
        a(r13);
        a((byte) 2);
        this.z = r14;
        this.A = r15;
        this.B = r16;
        this.C = r17;
        this.y = new ArrayList();
        Map<String, String> r0 = null;
        if (r13 != null) goto L5;
        String r1 = null;
    L6:
        this.p = r1;
        if (r13 != null) goto L9;
        List<p9> r2 = null;
    L11:
        if (r19 == null) goto L26;
        Iterator<T> r3 = r19.iterator();
    L15:
        if (r3.hasNext() == false) goto L26;
        p9 r4 = (p9) r3.next();
        if (Intrinsics.c("OMID_VIEWABILITY", r4.a()) == true) goto L18;
        if (kotlin.jvm.internal.e0.n(r2) == false) goto L15;
    L22:
        r2.add(r4);
        goto L15
    L18:
        r0 = r4.b();
        if (TextUtils.isEmpty(r4.c()) == true) goto L15;
        if (kotlin.jvm.internal.e0.n(r2) == false) goto L15;
    L26:
        if (r2 == null) goto L34;
        Iterator<T> r5 = r2.iterator();
    L30:
        if (r5.hasNext() == false) goto L34;
        p9 r6 = (p9) r5.next();
        if (Intrinsics.c("OMID_VIEWABILITY", r6.a()) == false) goto L30;
        r6.a(r0);
    L34:
        if (r2 != null) goto L37;
    L39:
        a(r18);
        return;
    L37:
        if ((!r2.isEmpty()) == false) goto L39;
        a(r2);
        goto L39
    L9:
        r2 = r13.d();
        goto L11
    L5:
        r1 = r13.c();
        goto L6
    }

    public final void a(@NotNull t9 r3) {
        Intrinsics.checkNotNullParameter(r3, "source");
        this.t.putAll(r3.t);
        Map<String, Object> r0 = r3.F;
        if (r0 == null) goto L9;
        Map<String, Object> r1 = this.F;
        if (r1 == null) goto L9;
        r1.putAll(r0);
    L9:
        a(r3.s);
    }

    public final void a(@Nullable Map<String, ? extends Object> r2) {
        this.F = new HashMap(r2);
    }

    public final void a(boolean r6) {
        HashMap<String, Object> r0 = this.t;
        r0.put("placementType", (byte) 0);
        r0.put("lastVisibleTimestamp", Integer.MIN_VALUE);
        Boolean r1 = Boolean.FALSE;
        r0.put("visible", r1);
        r0.put("seekPosition", 0);
        r0.put("didStartPlaying", r1);
        r0.put("didPause", r1);
        r0.put("didCompleteQ1", r1);
        r0.put("didCompleteQ2", r1);
        r0.put("didCompleteQ3", r1);
        r0.put("didCompleteQ4", r1);
        r0.put("didRequestFullScreen", r1);
        r0.put("isFullScreen", r1);
        r0.put("didImpressionFire", r1);
        r0.put("mapViewabilityParams", new HashMap());
        r0.put("didSignalVideoCompleted", r1);
        r0.put("shouldAutoPlay", Boolean.valueOf(r6));
        r0.put("lastMediaVolume", 0);
        r0.put("currentMediaVolume", 0);
        r0.put("didQ4Fire", r1);
    }

    public final boolean a() {
        if (this.x == false) goto L11;
        if (this.z == true) goto L7;
    L9:
        return false;
    L7:
        if (vc.o() == true) goto L9;
        return true;
    L11:
        return this.z;
    }

    @Nullable
    public final ve b() {
        Object r0 = this.e;
        if ((r0 instanceof ve) == true) goto L7;
        return null;
    L7:
        return (ve) r0;
    }
}
