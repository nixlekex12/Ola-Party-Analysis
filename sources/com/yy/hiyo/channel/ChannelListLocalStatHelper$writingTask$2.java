package com.yy.hiyo.channel;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
final class ChannelListLocalStatHelper$writingTask$2 extends Lambda implements Function0<Runnable> {
    public static final ChannelListLocalStatHelper$writingTask$2 INSTANCE = null;

    static {
        INSTANCE = new ChannelListLocalStatHelper$writingTask$2();
    }

    ChannelListLocalStatHelper$writingTask$2() {
        super(0);
    }

    public static /* synthetic */ void a() {
        invoke$lambda$0();
    }

    private static final void invoke$lambda$0() {
        ChannelListLocalStatHelper.b(ChannelListLocalStatHelper.a);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Runnable invoke() {
        return invoke2();
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Runnable invoke2() {
        return new f();
    }
}
