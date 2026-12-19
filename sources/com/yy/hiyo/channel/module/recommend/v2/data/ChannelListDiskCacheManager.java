package com.yy.hiyo.channel.module.recommend.v2.data;

import com.yy.appbase.recommend.bean.r;
import com.yy.base.utils.w1;
import java.io.File;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.api.rrec.Tab;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class ChannelListDiskCacheManager {

    @NotNull
    public static final ChannelListDiskCacheManager a = null;

    @NotNull
    private static final kotlin.j b = null;

    static {
        a = new ChannelListDiskCacheManager();
        b = kotlin.k.b(ChannelListDiskCacheManager$mTopTabJsonType$2.INSTANCE);
    }

    private ChannelListDiskCacheManager() {
    }

    private final String a(long r3) {
        return com.yy.base.utils.filestorage.b.l().n() + "/channel/channel_" + r3 + ".cache";
    }

    private final Type b() {
        Object r0 = b.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-mTopTabJsonType>(...)");
        return (Type) r0;
    }

    private final String c(long r3) {
        return com.yy.base.utils.filestorage.b.l().n() + "/channel/top_tab_" + r3 + ".cache";
    }

    public final boolean d() {
        long r0 = com.yy.appbase.account.b.n();
        if (r0 > 0) goto L5;
        return false;
    L5:
        return new File(c(r0)).exists();
    }

    @Nullable
    public final List<r> e() {
        long r0 = com.yy.appbase.account.b.n();
        com.yy.base.logger.m.l("ChannelListDiskCacheManager", r0 + " get top tabs disk cache", new Object[0]);
        if (r0 <= 0) goto L8;
        String r1 = c(r0);
        if (new File(r1).exists() == true) goto L7;
        return null;
    L7:
        return (List) com.yy.base.utils.json.a.h(r1, b());
    L8:
        return null;
    }

    public final void f(@NotNull Tab r4) {
        Intrinsics.checkNotNullParameter(r4, "tabData");
        Long r1 = r4.id;
        Intrinsics.checkNotNullExpressionValue(r1, "tabData.id");
        w1.R0(new File(a(r1.longValue())), r4.encode(), false);
    }

    public final void g(@NotNull List<r> r3) {
        Intrinsics.checkNotNullParameter(r3, "topTaps");
        com.yy.base.utils.json.a.q(c(com.yy.appbase.account.b.n()), r3, b());
    }
}
