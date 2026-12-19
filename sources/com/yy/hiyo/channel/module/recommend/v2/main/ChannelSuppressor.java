package com.yy.hiyo.channel.module.recommend.v2.main;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class ChannelSuppressor {

    @NotNull
    public static final ChannelSuppressor a = null;

    @NotNull
    private static final kotlin.j b = null;

    @NotNull
    private static final kotlin.j c = null;

    static {
        a = new ChannelSuppressor();
        b = kotlin.k.b(ChannelSuppressor$channelExposeMap$2.INSTANCE);
        c = kotlin.k.a(LazyThreadSafetyMode.NONE, ChannelSuppressor$threshold$2.INSTANCE);
    }

    private ChannelSuppressor() {
    }

    public static /* synthetic */ int a(Ref$ObjectRef r0, com.yy.appbase.recommend.bean.c r1, com.yy.appbase.recommend.bean.c r2) {
        return g(r0, r1, r2);
    }

    private final ConcurrentHashMap<Integer, ConcurrentHashMap<String, Integer>> c() {
        return (ConcurrentHashMap) b.getValue();
    }

    private final int d() {
        return ((Number) c.getValue()).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final int g(Ref$ObjectRef r2, com.yy.appbase.recommend.bean.c r3, com.yy.appbase.recommend.bean.c r4) {
        Intrinsics.checkNotNullParameter(r2, "$countMap");
        Integer r5 = (Integer) ((ConcurrentHashMap) r2.element).get(r3.getId());
        Integer r1 = 0;
        if (r5 != null) goto L5;
        r5 = r1;
    L5:
        int r6 = r5.intValue();
        Integer r7 = (Integer) ((ConcurrentHashMap) r2.element).get(r4.getId());
        if (r7 == null) goto L9;
        r1 = r7;
    L9:
        int r8 = r1.intValue();
        ChannelSuppressor r9 = a;
        if (r6 >= r9.d()) goto L15;
        if (r8 >= r9.d()) goto L15;
        return 0;
    L15:
        return r6 - r8;
    }

    public final void b(int r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CHANNEL_ID);
        if (Intrinsics.c(com.yy.appbase.abtest.newab.d.s().getTest(), com.yy.appbase.abtest.newab.a.f) == true) goto L5;
        return;
    L5:
        if (d() < 0) goto L13;
        ConcurrentHashMap<String, Integer> r5 = c().get(Integer.valueOf(r3));
        if (r5 == null) goto L12;
        Integer r6 = r5.remove(r4);
        return;
    L12:
        return;
    }

    public final void e(int r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CHANNEL_ID);
        if (Intrinsics.c(com.yy.appbase.abtest.newab.d.s().getTest(), com.yy.appbase.abtest.newab.a.f) == true) goto L5;
        return;
    L5:
        if (d() < 0) goto L16;
        ConcurrentHashMap<String, Integer> r0 = c().get(Integer.valueOf(r3));
        if (r0 != null) goto L10;
        r0 = new ConcurrentHashMap();
        Integer r5 = Integer.valueOf(r3);
        c().put(r5, r0);
    L10:
        Integer r6 = r0.get(r4);
        if (r6 != null) goto L13;
        r6 = 0;
    L13:
        r0.put(r4, Integer.valueOf(r6.intValue() + 1));
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [T, java.lang.Object] */
    @NotNull
    public final List<com.yy.appbase.recommend.bean.c> f(@NotNull List<? extends com.yy.appbase.recommend.bean.c> r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "channels");
        if (Intrinsics.c(com.yy.appbase.abtest.newab.d.s().getTest(), com.yy.appbase.abtest.newab.a.f) == true) goto L5;
        return r3;
    L5:
        if (d() < 0) goto L13;
        final Ref$ObjectRef r0 = new Ref$ObjectRef();
        ?? r5 = c().get(Integer.valueOf(r4));
        r0.element = r5;
        if (r5 != 0) goto L11;
        return r3;
    L11:
        return kotlin.collections.r.J0(r3, new w(r0));
    L13:
        return r3;
    }
}
