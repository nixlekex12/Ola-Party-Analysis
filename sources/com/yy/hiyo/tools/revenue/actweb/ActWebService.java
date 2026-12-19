package com.yy.hiyo.tools.revenue.actweb;

import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.hiyo.channel.cbase.tools.actweb.data.ActWebModuleData;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class ActWebService implements com.yy.hiyo.channel.cbase.tools.actweb.a {

    @NotNull
    public static final a c = null;

    @NotNull
    private final ActWebModuleData a;

    @NotNull
    private final j b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        c = new a(null);
    }

    public ActWebService() {
        ActWebModuleData r0 = new ActWebModuleData();
        this.a = r0;
        this.b = k.b(new ActWebService$mBinder$2(this));
        c().d(r0);
    }

    private final com.yy.base.event.kvo.helper.a c() {
        return (com.yy.base.event.kvo.helper.a) this.b.getValue();
    }

    private final void d() {
        ArrayList r0 = new ArrayList();
        Iterator<com.yy.hiyo.wallet.base.bean.c> r1 = this.a.getScrollActData().iterator();
    L4:
        if (r1.hasNext() == false) goto L8;
        com.yy.hiyo.wallet.base.bean.c r2 = r1.next();
        if (r2.c() == true) goto L4;
        Intrinsics.checkNotNullExpressionValue(r2, "scrollAction");
        r0.add(r2);
        goto L4
    L8:
        com.yy.base.event.kvo.list.a<com.yy.hiyo.wallet.base.bean.c> r3 = this.a.getRoomRightData();
        ArrayList r4 = new ArrayList();
        Iterator<com.yy.hiyo.wallet.base.bean.c> r5 = r3.iterator();
    L10:
        if (r5.hasNext() == false) goto L26;
        com.yy.hiyo.wallet.base.bean.c r6 = r5.next();
        com.yy.hiyo.wallet.base.bean.c r7 = r6;
        Iterator<com.yy.hiyo.wallet.base.bean.c> r8 = this.a.getScrollActData().iterator();
    L13:
        if (r8.hasNext() == false) goto L17;
        com.yy.hiyo.wallet.base.bean.c r9 = r8.next();
        if (r9.b(r7.a()) == false) goto L13;
    L19:
        if (r9 == null) goto L21;
    L23:
        boolean r10 = false;
    L24:
        if (r10 == false) goto L10;
        r4.add(r6);
        goto L10
    L21:
        if (r7.c() == true) goto L23;
        r10 = true;
        goto L24
    L17:
        r9 = null;
        goto L19
    L26:
        r0.addAll(r4);
        this.a.getAllActWebData().clear();
        this.a.getAllActWebData().addAll(r0);
    }

    @KvoMethodAnnotation(name = "kvo_room_right", sourceClass = ActWebModuleData.class)
    private final void updateRoomRightData(com.yy.base.event.kvo.b r2) {
        if (r2.i() == false) goto L6;
        return;
    L6:
        if (((com.yy.base.event.kvo.list.a) r2.o()) == null) goto L9;
        d();
        return;
    }

    @KvoMethodAnnotation(name = "kvo_scroll_act", sourceClass = ActWebModuleData.class)
    private final void updateScrollActData(com.yy.base.event.kvo.b r2) {
        if (r2.i() == false) goto L6;
        return;
    L6:
        if (((com.yy.base.event.kvo.list.a) r2.o()) == null) goto L9;
        d();
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.tools.actweb.a
    public boolean DF(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "id");
        if (b(r2) != null) goto L5;
    L7:
        return false;
    L5:
        if (com.yy.base.g.a() <= 1) goto L7;
        return true;
    }

    @Override // com.yy.hiyo.channel.cbase.tools.actweb.a
    @NotNull
    public ActWebModuleData Fn() {
        return this.a;
    }

    @Nullable
    public com.yy.hiyo.channel.cbase.tools.actweb.data.a b(@NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "id");
        Iterator<com.yy.hiyo.wallet.base.bean.c> r0 = this.a.getAllActWebData().iterator();
    L4:
        if (r0.hasNext() == false) goto L13;
        com.yy.hiyo.wallet.base.bean.c r1 = r0.next();
        com.yy.hiyo.wallet.base.bean.c r3 = r1;
        if ((r3 instanceof com.yy.hiyo.channel.cbase.tools.actweb.data.a) == true) goto L8;
    L10:
        boolean r4 = false;
    L11:
        if (r4 == false) goto L4;
    L14:
        com.yy.hiyo.wallet.base.bean.c r2 = r1;
        if ((r2 instanceof com.yy.hiyo.channel.cbase.tools.actweb.data.a) == true) goto L17;
        return null;
    L17:
        return (com.yy.hiyo.channel.cbase.tools.actweb.data.a) r2;
    L8:
        if (Intrinsics.c(r6, String.valueOf(((com.yy.hiyo.channel.cbase.tools.actweb.data.a) r3).d())) == false) goto L10;
        r4 = true;
        goto L11
    L13:
        r1 = null;
        goto L14
    }
}
