package com.duowan.hiyo.soloshow.data;

import com.duowan.hiyo.soloshow.base.ProfileSetData;
import com.duowan.hiyo.soloshow.base.SoloPageData;
import java.util.Map;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class SoloDataService implements a {

    @NotNull
    private final j a;

    public SoloDataService() {
        this.a = k.b(SoloDataService$mData$2.INSTANCE);
    }

    private final b b() {
        return (b) this.a.getValue();
    }

    @Override // com.duowan.hiyo.soloshow.data.a
    @NotNull
    public Map<String, SoloPageData> Lb() {
        return b().b();
    }

    @Override // com.duowan.hiyo.soloshow.data.a
    @NotNull
    public Map<String, com.duowan.hiyo.soloshow.base.a> Nt() {
        return b().a();
    }

    @Override // com.duowan.hiyo.soloshow.data.a
    @NotNull
    public ProfileSetData Y1(long r4) {
        if (b().d().get(Long.valueOf(r4)) != null) goto L5;
        Long r0 = Long.valueOf(r4);
        b().d().put(r0, new ProfileSetData(r4));
    L5:
        ProfileSetData r5 = b().d().get(Long.valueOf(r4));
        Intrinsics.e(r5);
        return r5;
    }

    @Override // com.duowan.hiyo.soloshow.data.a
    @NotNull
    public Map<String, c> f8() {
        return b().c();
    }

    @Override // com.duowan.hiyo.soloshow.data.a
    @NotNull
    public SoloPageData l1(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "sessionId");
        if (b().b().get(r3) != null) goto L5;
        b().b().put(r3, new SoloPageData());
    L5:
        SoloPageData r4 = b().b().get(r3);
        Intrinsics.e(r4);
        return r4;
    }
}
