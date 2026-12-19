package com.yy.hiyo.relation.base.follow;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.d4;
import com.yy.base.logger.m;
import com.yy.base.utils.r;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.srv.follow.EPath;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class c {

    @NotNull
    public static final c a = null;

    static {
        a = new c();
    }

    private c() {
    }

    @NotNull
    public final String a(int r7) {
        if (r7 != EPath.PATH_OTHER.getValue()) goto L6;
        m.l("FollowerUtils", "ePath2Text epath:" + r7 + " is other , return empty", new Object[0]);
        return "";
    L6:
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.FOLLOW_SOURCE_CONFIG);
        if ((r0 instanceof d4) == false) goto L20;
        HashMap<String, String> r1 = ((d4) r0).a().a();
        if (r.g(r1) == false) goto L13;
        m.l("FollowerUtils", "ePath2Text config source not fetch success, source map is empty", new Object[0]);
        return "";
    L13:
        if (r1.containsKey(String.valueOf(r7)) == false) goto L18;
        String r2 = r1.get(String.valueOf(r7));
        m.l("FollowerUtils", "ePath2Text ePath:" + r7 + " text:" + r2, new Object[0]);
        if (r2 != null) goto L21;
        return "";
    L21:
        return r2;
    L18:
        m.l("FollowerUtils", "ePath2Text the source %s not contains in source map ePath:" + r7, new Object[0]);
        return "";
    L20:
        return "";
    }

    public final int b(@NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "enterType");
        if (r.e(r6) == false) goto L7;
        m.l("FollowerUtils", "enterType2ePath source is empty", new Object[0]);
    L6:
        return EPath.PATH_OTHER.getValue();
    L7:
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.FOLLOW_SOURCE_CONFIG);
        if ((r0 instanceof d4) == false) goto L6;
        HashMap<String, String> r1 = ((d4) r0).a().b();
        if (r.g(r1) == false) goto L13;
        m.l("FollowerUtils", "enterType2ePath config source not fetch success, source map is empty", new Object[0]);
        return EPath.PATH_OTHER.getValue();
    L13:
        if (r1.containsKey(r6) == false) goto L18;
        String r2 = r1.get(r6);
        m.l("FollowerUtils", "enterType2ePath source:" + r6 + " ePath:" + r2, new Object[0]);
        if (r2 != null) goto L17;
        r2 = String.valueOf(EPath.PATH_OTHER.getValue());
    L17:
        Integer r7 = Integer.valueOf(r2);
    L19:
        Intrinsics.checkNotNullExpressionValue(r7, "{\n                if (ma…          }\n            }");
        return r7.intValue();
    L18:
        m.l("FollowerUtils", "enterType2ePath the source %s not contains in source map source" + r6, new Object[0]);
        r7 = Integer.valueOf(EPath.PATH_OTHER.getValue());
        goto L19
    }
}
