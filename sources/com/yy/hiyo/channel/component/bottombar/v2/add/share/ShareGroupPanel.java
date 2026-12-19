package com.yy.hiyo.channel.component.bottombar.v2.add.share;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.unifyconfig.config.GroupChatClassificationData;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.channel.base.bean.create.ChannelCreatorControllerEnter;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.channel.databinding.l4;
import com.yy.yylite.commonbase.hiido.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ShareGroupPanel extends YYConstraintLayout {

    @NotNull
    public static final a j = null;

    @NotNull
    private final l4 d;

    @Nullable
    private e0 f;

    @NotNull
    private final com.yy.hiyo.channel.component.bottombar.v2.add.share.b g;

    @Nullable
    private l h;

    @Nullable
    private AbsChannelWindow i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.callback.b<GroupChatClassificationData> {
        final /* synthetic */ com.yy.hiyo.channel.component.bottombar.v2.add.share.c a;
        final /* synthetic */ ShareGroupPanel b;
        final /* synthetic */ int c;

        b(com.yy.hiyo.channel.component.bottombar.v2.add.share.c r1, ShareGroupPanel r2, int r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(GroupChatClassificationData r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@Nullable GroupChatClassificationData r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r5, "ext");
            if (r4 == null) goto L13;
            String r6 = r4.getName();
            if (r6 == null) goto L14;
            com.yy.hiyo.channel.component.bottombar.v2.add.share.c r0 = this.a;
            ShareGroupPanel r1 = this.b;
            int r2 = this.c;
            if (r6.length() <= 0) goto L9;
            boolean r7 = true;
        L10:
            if (r7 == false) goto L15;
            r0.d(r4);
            ShareGroupPanel.u3(r1).r(r2);
            return;
        L15:
            return;
        L9:
            r7 = false;
            goto L10
        L14:
            return;
        }
    }

    @SourceDebugExtension
    public static final class c implements com.yy.hiyo.channel.base.l.f {
        final /* synthetic */ long a;
        final /* synthetic */ ShareGroupPanel b;

        c(long r1, ShareGroupPanel r3) {
            this.a = r1;
            this.b = r3;
        }

        @Override // com.yy.hiyo.channel.base.l.f
        public void a(int r1, @Nullable Exception r2) {
        }

        @Override // com.yy.hiyo.channel.base.l.f
        public void b(@Nullable ArrayList<MyJoinChannelItem> r10) {
            if (r10 == null) goto L26;
            long r0 = this.a;
            ArrayList r2 = new ArrayList();
            Iterator<T> r11 = r10.iterator();
        L5:
            if (r11.hasNext() == false) goto L19;
            Object r3 = r11.next();
            MyJoinChannelItem r4 = (MyJoinChannelItem) r3;
            ChannelPluginData r5 = r4.mPluginData;
            boolean r6 = true;
            if (r5 != null) goto L9;
        L11:
            boolean r7 = false;
        L12:
            if (r7 == true) goto L14;
        L16:
            r6 = false;
        L17:
            if (r6 == false) goto L5;
            r2.add(r3);
            goto L5
        L14:
            if (r4.ownerUid != r0) goto L16;
        L9:
            if (r5.mode != 1) goto L11;
            r7 = true;
            goto L12
        L19:
            ShareGroupPanel.t3(this.b, r2);
            return;
        }
    }

    static {
        j = new a(null);
    }

    public ShareGroupPanel(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "cxt");
        this(r3, null, 0);
    }

    public ShareGroupPanel(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "cxt");
        this(r2, r3, 0);
    }

    public ShareGroupPanel(@NotNull Context r5, @Nullable AttributeSet r6, int r7) {
        Intrinsics.checkNotNullParameter(r5, "cxt");
        super(r5, r6, r7);
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r1 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        l4 r9 = l4.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(this, Lay…oupPanelBinding::inflate)");
        this.d = r9;
        com.yy.hiyo.channel.component.bottombar.v2.add.share.b r0 = new com.yy.hiyo.channel.component.bottombar.v2.add.share.b(r5);
        this.g = r0;
        r9.b.setLayoutManager(new LinearLayoutManager(r5, 1, false));
        r9.b.setAdapter(r0);
        r0.u(new AnonymousClass1(this));
        r9.c.setOnClickListener(new d());
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r10 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r9 = l4.c(r10, this, true);
        goto L7
    }

    public static /* synthetic */ void r3(View r0) {
        s3(r0);
    }

    private static final void s3(View r3) {
        com.yy.hiyo.channel.base.bean.create.a r4 = com.yy.hiyo.channel.base.bean.create.a.b("", com.yy.hiyo.channel.base.bean.create.a.b.l);
        r4.t = 13;
        r4.j = com.yy.hiyo.channel.base.bean.create.a.b.n;
        r4.E = false;
        r4.a = 1;
        Intrinsics.checkNotNullExpressionValue(r4, "params");
        ChannelCreatorControllerEnter.e(r4, false, 2, null);
    }

    public static final /* synthetic */ void t3(ShareGroupPanel r0, List r1) {
        r0.y3(r1);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.component.bottombar.v2.add.share.b u3(ShareGroupPanel r0) {
        return r0.g;
    }

    public static final /* synthetic */ e0 v3(ShareGroupPanel r0) {
        return r0.f;
    }

    public static final /* synthetic */ AbsChannelWindow w3(ShareGroupPanel r0) {
        return r0.i;
    }

    private final void y3(List<? extends MyJoinChannelItem> r8) {
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        ArrayList r1 = new ArrayList();
        Iterator<T> r9 = r8.iterator();
        int r2 = 0;
    L4:
        if (r9.hasNext() == false) goto L15;
        Object r3 = r9.next();
        int r4 = r2 + 1;
        if (r2 >= 0) goto L8;
        r.v();
    L8:
        MyJoinChannelItem r5 = (MyJoinChannelItem) r3;
        com.yy.hiyo.channel.component.bottombar.v2.add.share.c r6 = new com.yy.hiyo.channel.component.bottombar.v2.add.share.c();
        r6.c(r5);
        r1.add(r6);
        int r7 = r5.secondType;
        if (r7 != 0) goto L12;
        r7 = r5.firstType;
    L12:
        if (r7 == 0) goto L14;
        r0.vw(r7, new b(r6, this, r2));
    L14:
        r2 = r4;
        goto L4
    L15:
        this.g.setData(r1);
    }

    private final void z3() {
        e0 r0 = this.f;
        if (r0 == null) goto L5;
        long r3 = r0.getOwnerUid();
    L7:
        if (r3 != 0) goto L10;
        m.d("ShareGroupPanel", "initData fail ownerUid == 0", new Object[0]);
        return;
    L10:
        c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L16;
        com.yy.hiyo.channel.base.l r2 = (com.yy.hiyo.channel.base.l) r1.U(com.yy.hiyo.channel.base.l.class);
        if (r2 == null) goto L17;
        r2.jJ(r3, new c(r3, this));
        return;
    L17:
        return;
    L16:
        return;
    L5:
        r3 = 0;
        goto L7
    }

    public final void a0(@Nullable AbsChannelWindow r4) {
        this.i = r4;
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, -2);
        r0.addRule(12);
        if (this.h != null) goto L5;
        l r1 = new l(getContext());
        r1.setShowAnim(r1.createBottomShowAnimation());
        r1.setHideAnim(r1.createBottomHideAnimation());
        this.h = r1;
    L5:
        l r2 = this.h;
        if (r2 == null) goto L8;
        r2.setContent(this, r0);
    L8:
        if (r4 == null) goto L12;
        com.yy.framework.core.ui.e0 r5 = r4.getPanelLayer();
        if (r5 == null) goto L12;
        r5.xc(this.h, true);
    L12:
        z3();
        com.yy.yylite.commonbase.hiido.a r6 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "share_popover_show");
        e0 r3 = this.f;
        if (r3 == null) goto L15;
        String r7 = r3.l();
    L16:
        i.O(r6.p("room_id", r7));
        return;
    L15:
        r7 = null;
        goto L16
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void n7(@Nullable AbsChannelWindow r3) {
        if (this.h == null) goto L10;
        if (r3 == null) goto L8;
        com.yy.framework.core.ui.e0 r4 = r3.getPanelLayer();
        if (r4 == null) goto L8;
        r4.jc(this.h, true);
    L8:
        this.h = null;
        return;
    }

    public final void setChannel(@Nullable e0 r1) {
        this.f = r1;
    }
}
