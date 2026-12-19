package com.yy.hiyo.channel.component.channelswipe;

import biz.PluginType;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.callback.n;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.api.rrec.RoomTabItem;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class g implements n {

    @NotNull
    public static final a a = null;
    private static int b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final int a() {
            return g.f();
        }

        @JvmStatic
        public final boolean b() {
            if (com.yy.base.utils.j.f() == false) goto L5;
        L8:
            return true;
        L5:
            if (com.yy.base.utils.j.c() == true) goto L8;
            return false;
        }

        @JvmStatic
        public final boolean c(int r2) {
            if (ChannelDefine.p(r2) == false) goto L5;
        L10:
            return true;
        L5:
            if (r2 == PluginType.PT_MULTIVIDEO.getValue()) goto L10;
            if (r2 == PluginType.PT_RADIO.getValue()) goto L10;
            return false;
        }

        public final void d(int r1) {
            g.g(r1);
        }
    }

    static {
        a = new a(null);
    }

    public g() {
    }

    public static final /* synthetic */ int f() {
        return b;
    }

    public static final /* synthetic */ void g(int r0) {
        b = r0;
    }

    @JvmStatic
    public static final boolean h() {
        return a.b();
    }

    @Override // com.yy.hiyo.channel.base.callback.n
    public boolean a(long r1) {
        return n.a.c(this, r1);
    }

    @Override // com.yy.hiyo.channel.base.callback.n
    public boolean b(@NotNull com.yy.appbase.recommend.bean.c r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        return a.c(r2.getPluginType());
    }

    @Override // com.yy.hiyo.channel.base.callback.n
    public boolean c(@NotNull RoomTabItem r3) {
        Intrinsics.checkNotNullParameter(r3, "item");
        a r0 = a;
        Integer r4 = r3.plugin_type;
        Intrinsics.checkNotNullExpressionValue(r4, "item.plugin_type");
        return r0.c(r4.intValue());
    }

    @Override // com.yy.hiyo.channel.base.callback.n
    public boolean d(@NotNull com.yy.appbase.recommend.bean.c r1) {
        return n.a.b(this, r1);
    }

    @Override // com.yy.hiyo.channel.base.callback.n
    public boolean e(long r1, @NotNull com.yy.appbase.recommend.bean.c r3) {
        return n.a.a(this, r1, r3);
    }
}
