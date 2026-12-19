package com.yy.hiyo.channel.component.publicscreen.receiver;

import biz.IMMsgItem;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.taskexecutor.j;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.hiyo.channel.base.service.x0;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.proto.callback.f;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.im.srv.limited.Notify;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends k implements x0 {
    private final j a;

    @Nullable
    private com.yy.hiyo.channel.base.callback.j b;

    @NotNull
    private final a c;

    @SourceDebugExtension
    public static final class a implements f<Notify> {
        final /* synthetic */ d a;

        a(d r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(Notify r0, d r1) {
            d(r0, r1);
        }

        public static /* synthetic */ void b(d r0, BaseImMsg r1) {
            e(r0, r1);
        }

        private static final void d(Notify r5, final d r6) {
            Intrinsics.checkNotNullParameter(r5, "$notify");
            Intrinsics.checkNotNullParameter(r6, "this$0");
            List<IMMsgItem> r0 = r5.msg;
            Intrinsics.checkNotNullExpressionValue(r0, "notify.msg");
            Iterator<T> r1 = r0.iterator();
        L4:
            if (r1.hasNext() == false) goto L11;
            IMMsgItem r2 = (IMMsgItem) r1.next();
            final BaseImMsg r3 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8().b(r2.msgid, r2, null);
            if (r3 == null) goto L4;
            if (p1.E(r3.getCid()) == false) goto L10;
            r3.setCid(r5.group_id);
        L10:
            u.W(new c(r6, r3));
            goto L4
        }

        private static final void e(d r1, BaseImMsg r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullParameter(r2, "$msg");
            com.yy.hiyo.channel.base.callback.j r0 = d.tO(r1);
            if (r0 == null) goto L6;
            r0.d(r1.vO(), r2);
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void c(@NotNull final Notify r6) {
            Intrinsics.checkNotNullParameter(r6, "notify");
            if (r.f(r6.msg) == false) goto L5;
            return;
        L5:
            j r0 = d.uO(this.a);
            final d r1 = this.a;
            r0.execute(new b(r6, r1), 0);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.im.srv.limited";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            c((Notify) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    public d(@Nullable m r1) {
        super(r1);
        this.a = u.k();
        this.c = new a(this);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.base.callback.j tO(d r0) {
        return r0.b;
    }

    public static final /* synthetic */ j uO(d r0) {
        return r0.a;
    }

    @Override // com.yy.hiyo.channel.base.service.x0
    public void g6(@Nullable com.yy.hiyo.channel.base.callback.j r2) {
        this.b = r2;
        com.yy.hiyo.proto.r.o().B(this.c);
    }

    @NotNull
    public String vO() {
        return "game_group_source";
    }
}
