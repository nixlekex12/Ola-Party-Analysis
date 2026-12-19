package com.yy.hiyo.channel.module.recommend.v2.main;

import biz.PluginType;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.module.recommend.base.bean.d1;
import com.yy.hiyo.channel.module.recommend.base.bean.g0;
import com.yy.hiyo.channel.module.recommend.base.bean.i0;
import com.yy.hiyo.channel.module.recommend.base.bean.i1;
import com.yy.hiyo.channel.module.recommend.base.bean.j0;
import com.yy.hiyo.channel.module.recommend.base.bean.o0;
import com.yy.hiyo.channel.module.recommend.base.bean.s0;
import com.yy.hiyo.channel.module.recommend.base.bean.t0;
import com.yy.hiyo.channel.module.recommend.base.bean.u0;
import com.yy.hiyo.channel.module.recommend.base.bean.x0;
import com.yy.hiyo.channel.module.recommend.base.bean.z0;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class b0 {

    @NotNull
    public static final b0 a = null;

    static {
        a = new b0();
    }

    private b0() {
    }

    @NotNull
    public final String a(@NotNull com.yy.appbase.recommend.bean.c r3) {
        Intrinsics.checkNotNullParameter(r3, "channel");
        int r0 = r3.getPluginType();
        if (r0 != PluginType.PLUGIN_TYPE_NONE.getValue()) goto L6;
        return "chatroom";
    L6:
        if (r0 != PluginType.PT_BASE.getValue()) goto L9;
        return "base";
    L9:
        if (r0 != PluginType.PT_CHAT.getValue()) goto L12;
        return "chat";
    L12:
        if ((r3 instanceof com.yy.appbase.recommend.bean.g) == false) goto L14;
        com.yy.appbase.recommend.bean.g r4 = (com.yy.appbase.recommend.bean.g) r3;
    L15:
        if (r4 == null) goto L18;
        String r5 = r4.getGid();
        if (r5 == null) goto L18;
        return r5;
    L18:
        return "";
    L14:
        r4 = null;
        goto L15
    }

    @NotNull
    public final String b(@NotNull List<com.yy.hiyo.channel.module.recommend.base.bean.i> r4) {
        Intrinsics.checkNotNullParameter(r4, "items");
        Iterator<T> r5 = r4.iterator();
        int r0 = 0;
        int r1 = 0;
    L4:
        if (r5.hasNext() == false) goto L10;
        if (((com.yy.hiyo.channel.module.recommend.base.bean.i) r5.next()).j() == true) goto L7;
        r0 = r0 + 1;
        goto L4
    L7:
        r1 = r1 + 1;
        goto L4
    L10:
        return "1#" + r0 + "$2#" + r1;
    }

    @NotNull
    public final String c(@NotNull com.yy.hiyo.channel.module.recommend.base.bean.i r2) {
        Intrinsics.checkNotNullParameter(r2, "item");
        if (r2.j() == false) goto L5;
        return "2";
    L5:
        return "1";
    }

    @NotNull
    public final String d(@Nullable Object r4) {
        if ((r4 instanceof com.yy.hiyo.channel.module.recommend.base.bean.h) == false) goto L6;
        return "2";
    L6:
        if ((r4 instanceof u0) == false) goto L9;
        return "3";
    L9:
        if ((r4 instanceof com.yy.appbase.recommend.bean.a) == false) goto L12;
        return "4";
    L12:
        if ((r4 instanceof com.yy.hiyo.channel.module.recommend.base.bean.q) == false) goto L16;
        StringBuilder r0 = new StringBuilder();
        r0.append("7_");
        long r1 = ((com.yy.hiyo.channel.module.recommend.base.bean.q) r4).c();
    L14:
        r0.append(r1);
        return r0.toString();
    L16:
        if ((r4 instanceof com.yy.hiyo.channel.module.recommend.base.bean.r) == false) goto L19;
        r0 = new StringBuilder();
        r0.append("7_");
        r1 = ((com.yy.hiyo.channel.module.recommend.base.bean.r) r4).c();
        goto L14
    L19:
        if ((r4 instanceof com.yy.hiyo.channel.module.recommend.base.bean.s) == false) goto L22;
        r0 = new StringBuilder();
        r0.append("7_");
        r1 = ((com.yy.hiyo.channel.module.recommend.base.bean.s) r4).c();
        goto L14
    L22:
        if ((r4 instanceof com.yy.hiyo.channel.module.recommend.base.bean.t) == false) goto L25;
        r0 = new StringBuilder();
        r0.append("7_");
        r1 = ((com.yy.hiyo.channel.module.recommend.base.bean.t) r4).c();
        goto L14
    L25:
        if ((r4 instanceof com.yy.hiyo.channel.module.recommend.base.bean.u) == false) goto L28;
        r0 = new StringBuilder();
        r0.append("7_");
        r1 = ((com.yy.hiyo.channel.module.recommend.base.bean.u) r4).c();
        goto L14
    L28:
        if ((r4 instanceof z0) == false) goto L31;
        return "8";
    L31:
        if ((r4 instanceof com.yy.hiyo.channel.module.recommend.base.bean.k) == false) goto L34;
        return "10";
    L34:
        if ((r4 instanceof d1) == false) goto L37;
        return "11";
    L37:
        if ((r4 instanceof x0) == false) goto L40;
        return "22";
    L40:
        if ((r4 instanceof o0) == false) goto L43;
        return "13";
    L43:
        if ((r4 instanceof t0) == false) goto L46;
        return "21";
    L46:
        if ((r4 instanceof com.yy.hiyo.channel.module.recommend.base.bean.w) == false) goto L49;
        return "18";
    L49:
        if ((r4 instanceof com.yy.hiyo.channel.module.recommend.base.bean.x) == false) goto L58;
        int r5 = ((com.yy.hiyo.channel.module.recommend.base.bean.x) r4).f();
        if (r5 != 9) goto L53;
        return "15";
    L53:
        if (r5 == 10) goto L55;
        return "0";
    L55:
        return "16";
    L58:
        if ((r4 instanceof g0) == false) goto L60;
        return "23";
    L60:
        return "1";
    }

    @NotNull
    public final String e(@Nullable Object r5) {
        if ((r5 instanceof o0) == false) goto L6;
    L63:
        return "2";
    L6:
        if ((r5 instanceof com.yy.hiyo.channel.module.recommend.base.bean.h) == true) goto L63;
        if ((r5 instanceof u0) == false) goto L12;
        return "3";
    L12:
        if ((r5 instanceof i0) == false) goto L15;
        return "4";
    L15:
        if ((r5 instanceof com.yy.appbase.recommend.bean.a) == false) goto L18;
        return "5";
    L18:
        if ((r5 instanceof com.yy.hiyo.channel.module.recommend.base.bean.y) == false) goto L21;
        return "6";
    L21:
        if ((r5 instanceof s0) == false) goto L24;
        return "7";
    L24:
        if ((r5 instanceof j0) == false) goto L27;
        return "9";
    L27:
        if ((r5 instanceof com.yy.hiyo.channel.module.recommend.base.bean.w) == false) goto L30;
        return "10";
    L30:
        if ((r5 instanceof com.yy.hiyo.channel.module.recommend.base.bean.v) == false) goto L33;
        return "11";
    L33:
        if ((r5 instanceof com.yy.hiyo.channel.module.recommend.base.bean.d0) == false) goto L36;
        return "12";
    L36:
        if ((r5 instanceof com.yy.appbase.recommend.bean.d) == false) goto L39;
        return "13";
    L39:
        if ((r5 instanceof i1) == false) goto L42;
        return "14";
    L42:
        if ((r5 instanceof com.yy.hiyo.channel.module.recommend.base.bean.e) == false) goto L45;
        return "15";
    L45:
        if ((r5 instanceof com.yy.hiyo.newchannellist.l) == true) goto L47;
        if (r5 != null) goto L79;
        return "1";
    L79:
        return "-1";
    L47:
        if (ServiceManagerProxy.e() == true) goto L49;
    L51:
        com.hgrouter.service.b r0 = null;
    L52:
        com.yy.hiyo.newchannellist.h r1 = (com.yy.hiyo.newchannellist.h) r0;
        if (r1 == null) goto L76;
        com.yy.hiyo.newchannellist.g r2 = r1.cf();
        if (r2 == null) goto L77;
        String r6 = r2.b((com.yy.hiyo.newchannellist.l) r5);
        if (r6 != null) goto L78;
        return "-1";
    L78:
        return r6;
    L77:
        return "-1";
    L76:
        return "-1";
    L49:
        if (ServiceManagerProxy.c().b(com.yy.hiyo.newchannellist.h.class) == false) goto L51;
        r0 = ServiceManagerProxy.getService(com.yy.hiyo.newchannellist.h.class);
        goto L52
    }

    @NotNull
    public final String f(int r1) {
        return String.valueOf(r1);
    }

    @NotNull
    public final String g(int r2) {
        if (r2 != 2) goto L5;
        return "game";
    L5:
        if (r2 != 5) goto L7;
        return "radio";
    L7:
        if (r2 == 12) goto L13;
        switch(r2) {
            case 8: goto L12;
            case 9: goto L11;
            case 10: goto L10;
            default: goto L9;
        };
    L9:
        return "";
    L10:
        return "ktv";
    L11:
        return "pickme";
    L12:
        return "chat";
    L13:
        return "multivideo";
    }
}
