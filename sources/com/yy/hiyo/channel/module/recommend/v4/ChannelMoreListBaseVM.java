package com.yy.hiyo.channel.module.recommend.v4;

import androidx.lifecycle.LiveData;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.channel.module.recommend.v2.data.DataBeanFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.api.rrec.BBSTag;
import net.ihago.room.api.rrec.PartyMaster;
import net.ihago.room.api.rrec.RoomTabItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public abstract class ChannelMoreListBaseVM {

    @NotNull
    public static final a j = null;
    private long a;
    private boolean b;

    @NotNull
    private final androidx.lifecycle.t<List<com.yy.appbase.recommend.bean.d>> c;

    @NotNull
    private final androidx.lifecycle.t<List<com.yy.appbase.recommend.bean.d>> d;

    @NotNull
    private final androidx.lifecycle.t<Boolean> e;

    @NotNull
    private final androidx.lifecycle.t<Boolean> f;

    @NotNull
    private final androidx.lifecycle.t<List<com.yy.appbase.recommend.bean.n>> g;

    @NotNull
    private final androidx.lifecycle.t<List<com.yy.appbase.recommend.bean.n>> h;

    @NotNull
    private final kotlin.j i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.bbs.base.callback.h {
        final /* synthetic */ ChannelMoreListBaseVM a;

        b(ChannelMoreListBaseVM r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.base.callback.h
        public void a(@NotNull List<TagBean> r1, @Nullable String r2) {
            Intrinsics.checkNotNullParameter(r1, "tagBeanList");
            this.a.i().q(Boolean.TRUE);
        }

        @Override // com.yy.hiyo.bbs.base.callback.h
        public void b(@NotNull List<TagBean> r1) {
            com.yy.hiyo.bbs.base.callback.h.a.a(this, r1);
        }

        @Override // com.yy.hiyo.bbs.base.callback.h
        public void onError() {
        }
    }

    static {
        j = new a(null);
    }

    public ChannelMoreListBaseVM() {
        this.b = true;
        this.c = new androidx.lifecycle.t();
        this.d = new androidx.lifecycle.t();
        this.e = new androidx.lifecycle.t();
        this.f = new androidx.lifecycle.t();
        this.g = new androidx.lifecycle.t();
        this.h = new androidx.lifecycle.t();
        this.i = kotlin.k.a(LazyThreadSafetyMode.NONE, ChannelMoreListBaseVM$tagInfoService$2.INSTANCE);
    }

    private final void f(List<String> r3) {
        com.yy.hiyo.bbs.base.service.j r0 = m();
        if (r0 == null) goto L6;
        r0.QK(r3, new b(this));
        return;
    }

    private final com.yy.hiyo.bbs.base.service.j m() {
        return (com.yy.hiyo.bbs.base.service.j) this.i.getValue();
    }

    protected final void a(boolean r3, long r4, @Nullable String r6) {
        com.yy.base.logger.m.l("ChannelMoreListBaseVM", "fetchChannelByModuleId failed, code: " + r4 + " msg: " + r6, new Object[0]);
        if (r3 == true) goto L5;
        LiveData r5 = this.e;
        Object r7 = Boolean.TRUE;
    L6:
        r5.q(r7);
        return;
    L5:
        this.d.q(kotlin.collections.r.m());
        r5 = this.h;
        r7 = kotlin.collections.r.m();
        goto L6
    }

    protected final void b(@Nullable String r3, int r4, boolean r5) {
        com.yy.base.logger.m.l("ChannelMoreListBaseVM", "fetchChannelByModuleId retryWhenError, code: " + r4 + " reason: " + r3, new Object[0]);
        if (r5 == true) goto L5;
        LiveData r6 = this.e;
        Object r7 = Boolean.TRUE;
    L6:
        r6.n(r7);
        return;
    L5:
        this.d.n(kotlin.collections.r.m());
        r6 = this.h;
        r7 = kotlin.collections.r.m();
        goto L6
    }

    protected final void c(boolean r4) {
        com.yy.base.logger.m.l("ChannelMoreListBaseVM", "fetchChannelByModuleId retryWhenTimeout", new Object[0]);
        if (r4 == true) goto L5;
        LiveData r5 = this.e;
        Object r0 = Boolean.TRUE;
    L6:
        r5.n(r0);
        return;
    L5:
        this.d.n(kotlin.collections.r.m());
        r5 = this.h;
        r0 = kotlin.collections.r.m();
        goto L6
    }

    protected final void d(long r4, boolean r6, @Nullable List<RoomTabItem> r7, @NotNull List<PartyMaster> r8, boolean r9) {
        Intrinsics.checkNotNullParameter(r8, "masters");
        this.a = r4;
        this.b = r6;
        ArrayList r5 = new ArrayList();
        ArrayList r10 = new ArrayList();
        if (r7 == null) goto L19;
        Iterator<T> r11 = r7.iterator();
    L6:
        if (r11.hasNext() == false) goto L19;
        RoomTabItem r0 = (RoomTabItem) r11.next();
        List<BBSTag> r1 = r0.bbs_tag;
        if (r1 != null) goto L10;
    L13:
        boolean r2 = true;
    L14:
        if (r2 == true) goto L18;
        if (r10.contains(r0.bbs_tag.get(0).tid) == true) goto L18;
        String r3 = r0.bbs_tag.get(0).tid;
        Intrinsics.checkNotNullExpressionValue(r3, "it.bbs_tag[0].tid");
        r10.add(r3);
    L18:
        r5.add(com.yy.hiyo.channel.base.utils.b.a.c(r0));
        goto L6
    L10:
        if (r1.isEmpty() == true) goto L13;
        r2 = false;
    L19:
        ArrayList r12 = new ArrayList();
        Iterator<T> r13 = r8.iterator();
    L21:
        if (r13.hasNext() == false) goto L23;
        r12.add(DataBeanFactory.a.n((PartyMaster) r13.next()));
        goto L21
    L23:
        if (r9 == false) goto L25;
        this.d.q(r5);
        androidx.lifecycle.t<List<com.yy.appbase.recommend.bean.n>> r14 = this.h;
    L26:
        r14.q(r12);
        if ((!r10.isEmpty()) == false) goto L35;
        f(r10);
        return;
    L35:
        return;
    L25:
        this.c.q(r5);
        r14 = this.g;
        goto L26
    }

    public final void e() {
        this.a = 0;
        o(0, false);
    }

    @NotNull
    public final androidx.lifecycle.t<List<com.yy.appbase.recommend.bean.d>> g() {
        return this.c;
    }

    @NotNull
    public final androidx.lifecycle.t<Boolean> h() {
        return this.e;
    }

    @NotNull
    public final androidx.lifecycle.t<Boolean> i() {
        return this.f;
    }

    @NotNull
    public final androidx.lifecycle.t<List<com.yy.appbase.recommend.bean.d>> j() {
        return this.d;
    }

    @NotNull
    public final androidx.lifecycle.t<List<com.yy.appbase.recommend.bean.n>> k() {
        return this.h;
    }

    @NotNull
    public final androidx.lifecycle.t<List<com.yy.appbase.recommend.bean.n>> l() {
        return this.g;
    }

    public final void n() {
        if (this.b == false) goto L5;
        o(this.a, true);
        return;
    L5:
        this.d.q(kotlin.collections.r.m());
        this.h.q(kotlin.collections.r.m());
    }

    public abstract void o(long r1, boolean r3);
}
