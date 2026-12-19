package com.yy.base.utils;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes5.dex */
final class AndroidMetaInfLoader$classLoader$2 extends Lambda implements Function0<ClassLoader> {
    public static final AndroidMetaInfLoader$classLoader$2 INSTANCE = null;

    static {
        INSTANCE = new AndroidMetaInfLoader$classLoader$2();
    }

    AndroidMetaInfLoader$classLoader$2() {
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final ClassLoader invoke() {
        return Thread.currentThread().getContextClassLoader();
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ ClassLoader invoke() {
        return invoke();
    }
}
