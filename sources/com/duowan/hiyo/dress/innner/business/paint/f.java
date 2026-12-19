package com.duowan.hiyo.dress.innner.business.paint;

import com.duowan.hiyo.dress.innner.service.SelectState;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class f implements d {

    @NotNull
    private final Map<String, SelectState> a;

    public f() {
        this.a = new LinkedHashMap();
    }

    @Override // com.duowan.hiyo.dress.innner.business.paint.d
    @NotNull
    public SelectState a(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.COLOR);
        Map<String, SelectState> r0 = this.a;
        SelectState r1 = r0.get(r3);
        if (r1 != null) goto L6;
        r1 = new SelectState();
        r0.put(r3, r1);
    L6:
        return r1;
    }

    @Override // com.duowan.hiyo.dress.innner.business.paint.d
    @NotNull
    public Map<String, SelectState> b() {
        return this.a;
    }
}
