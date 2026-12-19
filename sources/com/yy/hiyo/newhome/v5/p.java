package com.yy.hiyo.newhome.v5;

import com.yy.appbase.service.ServiceManagerProxy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class p {

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[HomeNaviType.values().length];
            r0[HomeNaviType.CHANNEL.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
        L15:
            r0[HomeNaviType.GAME.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
        L23:
            r0[HomeNaviType.DISCOVER.ordinal()] = 3;     // Catch: NoSuchFieldError -> L12
        L17:
            r0[HomeNaviType.CHAT.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
        L19:
            r0[HomeNaviType.ME.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
        L8:
            a = r0;
        }
    }

    public static final /* synthetic */ IHomeTabModule a(HomeNaviType r0) {
        return b(r0);
    }

    private static final IHomeTabModule b(HomeNaviType r1) {
        int r2 = a.a[r1.ordinal()];
        if (r2 == 1) goto L19;
        if (r2 == 2) goto L23;
        if (r2 == 3) goto L22;
        if (r2 == 4) goto L21;
        if (r2 != 5) goto L14;
        return ((com.yy.hiyo.me.base.a) ServiceManagerProxy.getService(com.yy.hiyo.me.base.a.class)).k();
    L14:
        throw new NoWhenBranchMatchedException();
    L21:
        return ((com.yy.hiyo.im.session.base.a) ServiceManagerProxy.getService(com.yy.hiyo.im.session.base.a.class)).k();
    L22:
        return ((com.yy.hiyo.bbs.base.service.b) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.b.class)).k();
    L23:
        return ((com.yy.hiyo.gamelist.base.service.b) ServiceManagerProxy.getService(com.yy.hiyo.gamelist.base.service.b.class)).k();
    L19:
        return ((com.yy.hiyo.home.base.channeltab.a) ServiceManagerProxy.getService(com.yy.hiyo.home.base.channeltab.a.class)).k();
    }
}
