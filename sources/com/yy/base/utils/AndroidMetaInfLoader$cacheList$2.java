package com.yy.base.utils;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
final class AndroidMetaInfLoader$cacheList$2 extends Lambda implements Function0<ConcurrentHashMap<String, Set<? extends String>>> {
    public static final AndroidMetaInfLoader$cacheList$2 INSTANCE = null;

    static {
        INSTANCE = new AndroidMetaInfLoader$cacheList$2();
    }

    AndroidMetaInfLoader$cacheList$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ ConcurrentHashMap<String, Set<? extends String>> invoke() {
        return invoke2();
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final ConcurrentHashMap<String, Set<? extends String>> invoke2() {
        return new ConcurrentHashMap();
    }
}
