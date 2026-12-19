package com.yy.hiyo.newchannellist.v5.widget;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.g;
import com.yy.hiyo.newchannellist.NewChannelListData;
import com.yy.hiyo.newchannellist.h;
import com.yy.weight.YYPlaceHolderView;
import java.util.List;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class LazyFollowInRoomFloatView {

    @NotNull
    private final YYPlaceHolderView a;

    @NotNull
    private final com.yy.base.event.kvo.helper.a b;

    @NotNull
    private final j c;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ LazyFollowInRoomFloatView a;

        public a(LazyFollowInRoomFloatView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            LazyFollowInRoomFloatView.c(this.a).d(((h) ServiceManagerProxy.getService(h.class)).M());
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ LazyFollowInRoomFloatView a;

        public b(LazyFollowInRoomFloatView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (LazyFollowInRoomFloatView.b(this.a).f() == true) goto L5;
            return;
        L5:
            if (LazyFollowInRoomFloatView.b(this.a).getVisibility() != 0) goto L7;
            boolean r0 = true;
        L8:
            if (r0 == false) goto L12;
            LazyFollowInRoomFloatView.a(this.a).N3();
            return;
        L12:
            return;
        L7:
            r0 = false;
            goto L8
        }
    }

    public LazyFollowInRoomFloatView(@NotNull YYPlaceHolderView r2) {
        Intrinsics.checkNotNullParameter(r2, "holder");
        this.a = r2;
        this.b = new com.yy.base.event.kvo.helper.a(this);
        this.c = k.b(new LazyFollowInRoomFloatView$firfvFollowRemind$2(this));
    }

    public static final /* synthetic */ FollowInRoomFloatView a(LazyFollowInRoomFloatView r0) {
        return r0.d();
    }

    public static final /* synthetic */ YYPlaceHolderView b(LazyFollowInRoomFloatView r0) {
        return r0.a;
    }

    public static final /* synthetic */ com.yy.base.event.kvo.helper.a c(LazyFollowInRoomFloatView r0) {
        return r0.b;
    }

    private final FollowInRoomFloatView d() {
        return (FollowInRoomFloatView) this.c.getValue();
    }

    @KvoMethodAnnotation(name = "kvo_follow_in_room_user", sourceClass = NewChannelListData.class)
    private final void onFollowInRoomChanged(com.yy.base.event.kvo.b r5) {
        List<com.yy.hiyo.newchannellist.data.a> r6 = (List) r5.o();
        if (r6 != null) goto L5;
        r6 = r.m();
    L5:
        boolean r1 = false;
        m.l("LazyFollowInRoomFloatView", "onFollowInRoomChanged users " + r6.size(), new Object[0]);
        if (g.e() == false) goto L12;
        if (d1.g("key_home_follow_switch", true) == true) goto L12;
        com.yy.weight.extensions.k.E(this.a);
        return;
    L12:
        if ((!r6.isEmpty()) == true) goto L14;
        com.yy.weight.extensions.k.E(this.a);
        return;
    L14:
        if (this.a.f() == true) goto L16;
    L19:
        com.yy.hiyo.newchannellist.hiido.a.a.d();
    L20:
        d().Q3(r6, ((h) ServiceManagerProxy.getService(h.class)).M().getAllFollowCount());
        this.a.c(d());
        com.yy.weight.extensions.k.Y(this.a);
        return;
    L16:
        if (this.a.getVisibility() != 8) goto L18;
        r1 = true;
    L18:
        if (r1 == false) goto L20;
        goto L19
    }

    public final void e() {
        u.X(new a(this), 4000);
    }

    public final void f() {
        this.b.a();
    }

    public final void g() {
        if (this.a.f() == false) goto L6;
        d().O3();
        return;
    }

    public final void h() {
        u.X(new b(this), 4000);
    }
}
