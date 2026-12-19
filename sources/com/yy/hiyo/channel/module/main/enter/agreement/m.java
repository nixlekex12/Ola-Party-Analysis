package com.yy.hiyo.channel.module.main.enter.agreement;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.newchannellist.ListTab;
import com.yy.hiyo.newhome.v5.HomeNaviType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class m {

    @NotNull
    public static final a a = null;

    @SourceDebugExtension
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final void a(@NotNull String r4, @NotNull com.yy.yylite.commonbase.hiido.a r5) {
            Intrinsics.checkNotNullParameter(r4, "currentWindowName");
            Intrinsics.checkNotNullParameter(r5, "event");
            boolean r1 = true;
            if (Intrinsics.c(r4, "HomePageNew") == false) goto L20;
            if (((com.yy.hiyo.newhome.v5.d) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.d.class)).M().getCurrentNaviType() != HomeNaviType.CHANNEL) goto L12;
            ListTab r6 = ((com.yy.hiyo.newchannellist.h) ServiceManagerProxy.getService(com.yy.hiyo.newchannellist.h.class)).M().getSelectedItem();
            if (r6 == null) goto L12;
            if (r6.isLiveV5() == false) goto L11;
            String r7 = "live";
        L14:
            if (r7.length() > 0) goto L17;
            r1 = false;
        L17:
            if (r1 == false) goto L36;
            String r0 = "page_id";
        L35:
            r5.p(r0, r7);
        L36:
            com.yy.yylite.commonbase.hiido.i.O(r5);
            return;
        L11:
            r7 = "party";
        L12:
            r7 = "";
            goto L14
        L20:
            if (Intrinsics.c(r4, "ChannelWindow") == false) goto L38;
            com.yy.hiyo.channel.base.service.j r8 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.c().U(com.yy.hiyo.channel.base.l.class)).T0();
            if (r8 == null) goto L36;
            com.yy.hiyo.channel.base.service.plugin.a r9 = r8.R2();
            if (r9 == null) goto L36;
            ChannelPluginData r10 = r9.yf();
            if (r10 == null) goto L36;
            r7 = r10.getId();
            if (r7 == null) goto L36;
            if (r7.length() > 0) goto L33;
            r1 = false;
        L33:
            if (r1 == false) goto L36;
            r0 = "gid";
            goto L35
        }
    }

    static {
        a = new a(null);
    }
}
