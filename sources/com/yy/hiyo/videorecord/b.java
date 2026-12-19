package com.yy.hiyo.videorecord;

import com.live.party.R;
import com.yy.hiyo.videorecord.bean.EffectConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public final class b {

    @NotNull
    public static final b a = null;

    static {
        a = new b();
    }

    private b() {
    }

    @NotNull
    public final Map<Integer, Object> a(@NotNull EffectConfig r6) {
        Intrinsics.checkNotNullParameter(r6, "config");
        LinkedHashMap r0 = new LinkedHashMap();
        JSONObject r1 = com.yy.base.utils.json.a.e();
        r1.put("videoPath", r6.c());
        r1.put("startTime", r6.d());
        r1.put("loop", r6.b());
        JSONArray r2 = new JSONArray();
        r2.put(r1);
        String r3 = r2.toString();
        Intrinsics.checkNotNullExpressionValue(r3, "jsonArray.toString()");
        r0.put(64, r3);
        LinkedHashMap r4 = new LinkedHashMap();
        boolean r5 = true;
        r4.put("key_last_frame_mode", 1);
        r0.put(8, r4);
        if (r6.a().length() > 0) goto L6;
        r5 = false;
    L6:
        if (r5 == false) goto L8;
        LinkedHashMap r7 = new LinkedHashMap();
        r7.put("0:Image", r6.a());
        r0.put(2, r7);
    L8:
        return r0;
    }

    public final int b(int r2) {
        if (r2 != 1) goto L5;
        return 26;
    L5:
        if (r2 != 2) goto L7;
        return 20;
    L7:
        if (r2 == 3) goto L9;
        return 8;
    L9:
        return 10;
    }

    @NotNull
    public final Map<Integer, Object> c(@NotNull EffectConfig r6) {
        Intrinsics.checkNotNullParameter(r6, "config");
        LinkedHashMap r0 = new LinkedHashMap();
        LinkedHashMap r1 = new LinkedHashMap();
        r1.put("0:Intensity", Float.valueOf(r6.g()));
        r0.put(1, new String[]{r6.e(), null});
        r0.put(32, Float.valueOf(1.0f));
        r0.put(64, Boolean.FALSE);
        r0.put(2, r1);
        return r0;
    }

    @NotNull
    public final Map<Integer, Object> d(@NotNull EffectConfig r6) {
        Intrinsics.checkNotNullParameter(r6, "config");
        LinkedHashMap r0 = new LinkedHashMap();
        LinkedHashMap r1 = new LinkedHashMap();
        if (com.yy.base.utils.e0.f() == false) goto L5;
        int r2 = 3;
    L6:
        r1.put("0:Location", r2);
        String r7 = com.yy.base.utils.x0.l(R.string.title_id, new Object[]{r6.i()});
        Intrinsics.checkNotNullExpressionValue(r7, "getString(R.string.title_id, config.sloganId)");
        r1.put("0:Text", r7);
        r0.put(2, r1);
        r0.put(512, Boolean.TRUE);
        return r0;
    L5:
        r2 = 0;
        goto L6
    }
}
