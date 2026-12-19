package com.yy.im.module.room.inchannel;

import biz.PluginInfo;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.util.u;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.callback.l;
import com.yy.hiyo.channel.base.o;
import com.yy.im.ui.widget.PlaceHolderView;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.collections.s0;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import kotlin.text.h;
import net.ihago.channel.srv.mgr.ChannelPlugin;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class InChannelPresenter {

    @NotNull
    public static final a g = null;

    @NotNull
    private final PlaceHolderView a;
    private final long b;

    @NotNull
    private com.yy.im.module.room.lifecycle.b c;
    private boolean d;

    @Nullable
    private InChannelView e;

    @NotNull
    private final j f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements l {
        final /* synthetic */ String a;
        final /* synthetic */ InChannelPresenter b;

        b(String r1, InChannelPresenter r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.callback.l
        public void a(@Nullable List<ChannelPlugin> r7) {
            if (InChannelPresenter.b(this.b) == true) goto L40;
            boolean r0 = false;
            if (r7 != null) goto L7;
        L10:
            boolean r2 = true;
        L11:
            if (r2 == true) goto L41;
            String r3 = this.a;
            Iterator<T> r8 = r7.iterator();
        L14:
            String r4 = null;
            if (r8.hasNext() == false) goto L19;
            Object r5 = r8.next();
            if (Intrinsics.c(((ChannelPlugin) r5).cid, r3) == false) goto L14;
        L20:
            ChannelPlugin r6 = (ChannelPlugin) r5;
            if (r6 != null) goto L23;
            return;
        L23:
            PluginInfo r9 = r6.plugin_info;
            if (r9 == null) goto L26;
            String r10 = r9.pid;
        L28:
            if (Intrinsics.c(r10, "multivideo") == true) goto L34;
            PluginInfo r11 = r6.plugin_info;
            if (r11 == null) goto L33;
            r4 = r11.pid;
        L33:
            if (Intrinsics.c(r4, "radio") == true) goto L34;
        L35:
            InChannelPresenter r12 = this.b;
            String r1 = this.a;
            String r13 = r6.plugin_info.pid;
            Intrinsics.checkNotNullExpressionValue(r13, "plugin.plugin_info.pid");
            InChannelPresenter.e(r12, r0, r1, r13);
            return;
        L34:
            r0 = true;
            goto L35
        L26:
            r10 = null;
            goto L28
        L19:
            r5 = null;
            goto L20
        L41:
            return;
        L7:
            if (r7.isEmpty() == true) goto L10;
            r2 = false;
            goto L11
        }

        @Override // com.yy.hiyo.channel.base.callback.l
        public void onFailed(@Nullable String r3) {
            m.d("InChatRoomPresenter", "queryChannelPluginStatus onFailed msg: " + r3, new Object[0]);
        }
    }

    public static final class c implements com.yy.hiyo.channel.base.l.h {
        final /* synthetic */ InChannelPresenter a;

        c(InChannelPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.l.h
        public void a(int r2, @Nullable String r3, @Nullable Exception r4) {
            m.d("InChatRoomPresenter", "queryUserInWhichChannel onError code: " + r2 + " , tip: " + r3, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.l.h
        public void b(@Nullable HashMap<Long, String> r5) {
            if (InChannelPresenter.b(this.a) == true) goto L21;
            boolean r0 = false;
            if (r5 != null) goto L7;
        L10:
            boolean r2 = true;
        L11:
            if (r2 == true) goto L23;
            String r6 = r5.get(Long.valueOf(this.a.g()));
            if (r6 != null) goto L16;
        L17:
            r0 = true;
        L18:
            if (r0 == true) goto L22;
            InChannelPresenter.c(this.a, r6);
            return;
        L22:
            return;
        L16:
            if (h.C(r6) == false) goto L18;
        L23:
            return;
        L7:
            if (r5.isEmpty() == true) goto L10;
            r2 = false;
            goto L11
        }

        @Override // com.yy.hiyo.channel.base.l.h
        public /* synthetic */ void c(HashMap r1, List r2) {
            o.a(this, r1, r2);
        }
    }

    static {
        g = new a(null);
    }

    public InChannelPresenter(@NotNull PlaceHolderView r2, long r3, @NotNull com.yy.im.module.room.lifecycle.b r5) {
        Intrinsics.checkNotNullParameter(r2, "placeHolderView");
        Intrinsics.checkNotNullParameter(r5, "dispatcher");
        this.a = r2;
        this.b = r3;
        this.c = r5;
        this.f = k.b(new InChannelPresenter$mWindowEventListener$2(this));
        this.c.a(f());
        i();
    }

    public static final /* synthetic */ InChannelView a(InChannelPresenter r0) {
        return r0.e;
    }

    public static final /* synthetic */ boolean b(InChannelPresenter r0) {
        return r0.d;
    }

    public static final /* synthetic */ void c(InChannelPresenter r0, String r1) {
        r0.h(r1);
    }

    public static final /* synthetic */ void d(InChannelPresenter r0, boolean r1) {
        r0.d = r1;
    }

    public static final /* synthetic */ void e(InChannelPresenter r0, boolean r1, String r2, String r3) {
        r0.j(r1, r2, r3);
    }

    private final InChannelPresenter$mWindowEventListener$2.a f() {
        return (InChannelPresenter$mWindowEventListener$2.a) this.f.getValue();
    }

    private final void h(String r4) {
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r0 == null) goto L6;
        r0.ji(s0.e(new String[]{r4}), new b(r4, this));
        return;
    }

    private final void i() {
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r0 == null) goto L6;
        r0.N3(false, true, r.e(Long.valueOf(this.b)), new c(this));
        return;
    }

    private final void j(boolean r9, String r10, String r11) {
        if (u.j(this.a) == false) goto L6;
        return;
    L6:
        if (this.e != null) goto L8;
        InChannelView r0 = new InChannelView(this.a.getContext());
        this.e = r0;
        this.a.b(r0);
    L8:
        InChannelView r2 = this.e;
        if (r2 == null) goto L12;
        r2.C(this.b, r10, r9, r11);
        return;
    }

    public final long g() {
        return this.b;
    }
}
