package com.yy.hiyo.game.service.bean;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class b {
    @NotNull
    public static final Map<String, String> a(@Nullable a r7) {
        if (r7 == null) goto L4;
        Map r8 = j0.k(new Pair[]{kotlin.o.a("game_open_source", r7.getExtendValue("game_open_source", "").toString()), kotlin.o.a("new_algo_token", r7.getExtendValue("new_algo_token", "").toString()), kotlin.o.a("session_id", "" + r7.getExtendValue("session_id", 0L))});
        LinkedHashMap r0 = new LinkedHashMap();
        Iterator r9 = r8.entrySet().iterator();
    L7:
        if (r9.hasNext() == false) goto L11;
        Map.Entry r1 = (Map.Entry) r9.next();
        if ((!kotlin.text.h.C((CharSequence) r1.getValue())) == false) goto L7;
        r0.put(r1.getKey(), r1.getValue());
        goto L7
    L11:
        return r0;
    L4:
        return j0.h();
    }
}
