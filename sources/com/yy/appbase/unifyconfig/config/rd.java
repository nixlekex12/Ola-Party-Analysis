package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class rd extends a {
    public rd() {
    }

    public final int a() {
        return getIntValue("daily_tip_count", 0);
    }

    public final boolean b() {
        return getBoolValue("is_open", false);
    }

    @NotNull
    public final com.yy.appbase.util.p<Integer> c() {
        Result.a r1 = Result.Companion;     // Catch: Throwable -> L5
        Object r2 = Result.m826constructorimpl(new com.yy.appbase.util.p(Integer.valueOf(getIntValue("room_people_range_lower", 0)), Integer.valueOf(getIntValue("room_people_range_upper", 0))));     // Catch: Throwable -> L5
    L8:
        if (Result.m829exceptionOrNullimpl(r2) == null) goto L12;
        r2 = new com.yy.appbase.util.p(0, 0);
    L12:
        return (com.yy.appbase.util.p) r2;
    L5:
        th = move-exception;
        Result.a r3 = Result.Companion;
        r2 = Result.m826constructorimpl(kotlin.n.a(th));
        goto L8
    }

    public final int d() {
        return (getIntValue("show_delay_time", 1) * 60) * 1000;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.VOICE_ROOM_SHARE_STRATEGY_TIP;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r2) {
        if (r2 != null) goto L4;
    L7:
        boolean r0 = true;
    L8:
        if (r0 == false) goto L10;
        return;
    L10:
        JSONObject r3 = com.yy.base.utils.json.a.f(r2);
        parseBoolValueToKeysAndValues(r3, "is_open");
        parseIntValueToKeysAndValues(r3, "room_people_range_lower");
        parseIntValueToKeysAndValues(r3, "room_people_range_upper");
        parseIntValueToKeysAndValues(r3, "daily_tip_count");
        parseIntValueToKeysAndValues(r3, "show_delay_time");
        return;
    L4:
        if (kotlin.text.h.C(r2) == true) goto L7;
        r0 = false;
        goto L8
    }
}
