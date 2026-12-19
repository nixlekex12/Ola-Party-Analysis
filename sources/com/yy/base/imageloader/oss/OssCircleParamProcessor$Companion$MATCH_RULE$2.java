package com.yy.base.imageloader.oss;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
final class OssCircleParamProcessor$Companion$MATCH_RULE$2 extends Lambda implements Function0<Regex> {
    public static final OssCircleParamProcessor$Companion$MATCH_RULE$2 INSTANCE = null;

    static {
        INSTANCE = new OssCircleParamProcessor$Companion$MATCH_RULE$2();
    }

    OssCircleParamProcessor$Companion$MATCH_RULE$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Regex invoke() {
        return invoke2();
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Regex invoke2() {
        return new Regex("circle,r_([0-9]+)");
    }
}
