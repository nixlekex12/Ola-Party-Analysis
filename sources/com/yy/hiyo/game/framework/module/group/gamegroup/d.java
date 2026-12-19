package com.yy.hiyo.game.framework.module.group.gamegroup;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.game.framework.module.group.gamegroup.handlers.i;
import com.yy.hiyo.game.framework.module.group.gamegroup.handlers.k;
import com.yy.hiyo.game.framework.module.group.gamegroup.handlers.n;
import com.yy.hiyo.game.framework.module.group.gamegroup.handlers.p;
import com.yy.hiyo.game.framework.module.group.gamegroup.handlers.q;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends com.yy.hiyo.game.framework.module.group.gamegroup.a {

    @NotNull
    public static final a e = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        e = new a(null);
    }

    public d(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "groupId");
        super(r2);
    }

    @Override // com.yy.hiyo.game.framework.module.group.gamegroup.a
    public void b(@NotNull String r4, @NotNull com.yy.hiyo.game.framework.module.group.gamegroup.interfaces.a r5) {
        Intrinsics.checkNotNullParameter(r4, "groupId");
        Intrinsics.checkNotNullParameter(r5, "notifier");
        super.b(r4, r5);
        j r0 = ((l) ServiceManagerProxy.getService(l.class)).tm(r4);
        k r1 = new k();
        r1.j(r4, r0, r5);
        a().add(r1);
        i r2 = new i();
        r2.j(r4, r0, r5);
        a().add(r2);
        n r3 = new n();
        r3.j(r4, r0, r5);
        a().add(r3);
        p r6 = new p();
        r6.j(r4, r0, r5);
        a().add(r6);
        q r7 = new q();
        r7.j(r4, r0, r5);
        a().add(r7);
    }
}
