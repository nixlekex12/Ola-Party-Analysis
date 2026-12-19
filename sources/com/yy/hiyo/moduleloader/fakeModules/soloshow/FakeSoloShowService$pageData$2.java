package com.yy.hiyo.moduleloader.fakeModules.soloshow;

import com.duowan.hiyo.soloshow.base.SoloPageData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
final class FakeSoloShowService$pageData$2 extends Lambda implements Function0<SoloPageData> {
    public static final FakeSoloShowService$pageData$2 INSTANCE = null;

    static {
        INSTANCE = new FakeSoloShowService$pageData$2();
    }

    FakeSoloShowService$pageData$2() {
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final SoloPageData invoke() {
        return new SoloPageData();
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ SoloPageData invoke() {
        return invoke();
    }
}
