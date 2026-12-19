package com.yy.hiyo.channel.component.invite.pvp;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.u;
import com.yy.base.utils.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends com.yy.hiyo.channel.component.invite.friend.data.j {

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.invite.pvp.a$a, reason: collision with other inner class name */
    @SourceDebugExtension
    public static final class C1318a implements u.a {
        final /* synthetic */ com.yy.appbase.common.e<List<com.yy.appbase.invite.a>> a;

        C1318a(com.yy.appbase.common.e<List<com.yy.appbase.invite.a>> r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.u.a
        public void a(@NotNull List<? extends com.yy.appbase.invite.a> r5) {
            Intrinsics.checkNotNullParameter(r5, "list");
            if (r.f(r5) == false) goto L8;
            com.yy.appbase.common.e<List<com.yy.appbase.invite.a>> r6 = this.a;
            if (r6 == null) goto L17;
            r6.onResult(null);
            return;
        L17:
            return;
        L8:
            com.yy.appbase.common.e<List<com.yy.appbase.invite.a>> r0 = this.a;
            if (r0 == null) goto L18;
            ArrayList r1 = new ArrayList(kotlin.collections.r.w(r5, 10));
            Iterator<T> r7 = r5.iterator();
        L12:
            if (r7.hasNext() == false) goto L14;
            com.yy.appbase.invite.a r2 = (com.yy.appbase.invite.a) r7.next();
            r2.d = "";
            r2.c = 19;
            r1.add(r2);
            goto L12
        L14:
            r0.onResult(kotlin.collections.r.X0(r1));
            return;
        }

        @Override // com.yy.appbase.service.u.a
        public void b() {
            com.yy.appbase.common.e<List<com.yy.appbase.invite.a>> r0 = this.a;
            if (r0 == null) goto L6;
            r0.onResult(null);
            return;
        }
    }

    public a() {
        super(null);
    }

    @Override // com.yy.hiyo.channel.component.invite.friend.data.j
    public void d(int r1, @Nullable com.yy.appbase.common.e<List<com.yy.appbase.invite.a>> r2) {
        e(r2);
    }

    public final void e(@Nullable com.yy.appbase.common.e<List<com.yy.appbase.invite.a>> r3) {
        c0 r0 = ServiceManagerProxy.d();
        Intrinsics.e(r0);
        ((u) r0.U(u.class)).Ut(new C1318a(r3));
    }
}
