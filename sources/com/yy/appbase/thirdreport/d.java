package com.yy.appbase.thirdreport;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.data.AfAndFirebaseStatConfig;
import com.yy.yylite.commonbase.hiido.i;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class d implements i.n {

    @NotNull
    private final c a;

    public d() {
        this.a = new c();
    }

    @Override // com.yy.yylite.commonbase.hiido.i.n
    public boolean a(@NotNull com.yy.yylite.commonbase.hiido.a r5) {
        Intrinsics.checkNotNullParameter(r5, "event");
        boolean r0 = this.a.a(r5);
        com.yy.appbase.unifyconfig.config.a r1 = UnifyConfig.INSTANCE.getConfigData(BssCode.AF_FIREBASE_STAT_CONFIG);
        if (r1 != null) goto L5;
    L21:
        return r0;
    L5:
        if ((r1 instanceof AfAndFirebaseStatConfig) == false) goto L21;
        Map<String, String> r6 = r5.i();
        if (r6 == null) goto L21;
        String r2 = r6.get("function_id");
        if (r2 != null) goto L11;
        r2 = "";
    L11:
        List<AfAndFirebaseStatConfig.b> r3 = ((AfAndFirebaseStatConfig) r1).a(r2);
        if (r3 != null) goto L14;
    L17:
        boolean r4 = true;
    L18:
        if (r4 == true) goto L21;
        h.a.f(new ThirdTrackEvent(r2, r6));
        return true;
    L14:
        if (r3.isEmpty() == true) goto L17;
        r4 = false;
        goto L18
    }
}
