package com.yy.hiyo.channel.ad;

import com.yy.appbase.extensions.e;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.j;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class b {

    @NotNull
    public static final b a = null;

    static {
        a = new b();
    }

    private b() {
    }

    private final void a(String r5, String r6) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o();
        if (r0 == null) goto L28;
        r0.d("20028823");
        r0.e(r5);
        String r7 = "";
        if (r6 != null) goto L7;
        String r1 = "";
    L8:
        r0.p("room_id", r1);
        j r8 = ((l) ServiceManagerProxy.getService(l.class)).tm(r6);
        String r2 = null;
        if (r8 == null) goto L13;
        com.yy.hiyo.channel.base.service.plugin.a r9 = r8.R2();
        if (r9 == null) goto L13;
        ChannelPluginData r10 = r9.yf();
    L14:
        if (r10 == null) goto L16;
        String r3 = r10.getRoomType();
    L17:
        if (r3 != null) goto L19;
        r3 = "1";
    L20:
        r0.p("room_type", r3);
        if (r10 == null) goto L23;
        r2 = r10.getId();
    L23:
        if (r2 == null) goto L26;
        Intrinsics.checkNotNullExpressionValue(r2, "pluginData?.id ?: \"\"");
        r7 = r2;
    L26:
        r0.p("gid", r7);
        e.b(r0);
        return;
    L19:
        Intrinsics.checkNotNullExpressionValue(r3, "pluginData?.roomType ?: \"1\"");
        goto L20
    L16:
        r3 = null;
    L13:
        r10 = null;
        goto L14
    L7:
        r1 = r6;
        goto L8
    }

    @JvmStatic
    public static final void b(@Nullable String r2) {
        a.a("room_quit_click", r2);
    }

    @JvmStatic
    public static final void c(@Nullable String r2) {
        a.a("room_quit_show", r2);
    }

    @JvmStatic
    public static final void d(@Nullable String r2) {
        a.a("room_systemquit_click", r2);
    }
}
