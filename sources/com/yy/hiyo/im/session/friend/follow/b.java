package com.yy.hiyo.im.session.friend.follow;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.d;
import com.yy.base.memoryrecycle.views.e;
import com.yy.hiyo.im.session.friend.base.k;
import com.yy.hiyo.im.session.friend.base.l;
import com.yy.yylite.commonbase.hiido.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class b extends com.yy.hiyo.im.session.friend.base.b {
    private boolean k;
    private d l;

    public b(@NotNull k r2, @Nullable Context r3, int r4, @Nullable l r5, boolean r6) {
        Intrinsics.checkNotNullParameter(r2, "presenter");
        super(r2, r3, r4, r5);
        this.k = r6;
    }

    public /* synthetic */ b(k r7, Context r8, int r9, l r10, boolean r11, int r12, DefaultConstructorMarker r13) {
        if ((r12 & 16) == 0) goto L5;
        boolean r5 = false;
    L6:
        this(r7, r8, r9, r10, r5);
        return;
    L5:
        r5 = r11;
        goto L6
    }

    public static /* synthetic */ void Kc(View r0) {
        Mc(r0);
    }

    private static final void Mc(View r2) {
        com.yy.hiyo.newhome.v5.d r3 = (com.yy.hiyo.newhome.v5.d) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.d.class);
        com.yy.hiyo.newhome.v5.module.me.a r0 = new com.yy.hiyo.newhome.v5.module.me.a();
        r0.a(1);
        r3.NG(r0);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("30002019").p("function_id", "follow_enter_click"));
    }

    private final void Nc(List<com.yy.hiyo.im.session.friend.bean.a> r5) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r6 = r5.iterator();
    L3:
        boolean r2 = true;
        if (r6.hasNext() == false) goto L11;
        Object r1 = r6.next();
        if (((com.yy.hiyo.im.session.friend.bean.a) r1).c() != null) goto L9;
        r2 = false;
    L9:
        if (r2 == false) goto L3;
        r0.add(r1);
        goto L3
    L11:
        ArrayList r7 = new ArrayList();
        Iterator r3 = r0.iterator();
    L13:
        if (r3.hasNext() == false) goto L20;
        com.yy.appbase.recommend.bean.d r4 = ((com.yy.hiyo.im.session.friend.bean.a) r3.next()).c();
        if (r4 == null) goto L13;
        String r8 = r4.getId();
        if (r8 == null) goto L13;
        r7.add(r8);
        goto L13
    L20:
        if ((!r7.isEmpty()) == false) goto L35;
        com.yy.hiyo.channel.follow.room.a.C1391a.c((com.yy.hiyo.channel.follow.room.a) ServiceManagerProxy.getService(com.yy.hiyo.channel.follow.room.a.class), r7, null, 2, null);
        return;
    }

    @Override // com.yy.hiyo.im.session.friend.base.b
    public void Bc() {
        d r0 = this.l;
        d r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("adapter");
        r0 = null;
    L5:
        r0.w(com.yy.hiyo.im.session.friend.bean.a.class, c.x.a(getListener(), getEntryType$im_session_release()));
        d r2 = this.l;
        if (r2 != null) goto L8;
        Intrinsics.x("adapter");
    L9:
        setListAdapter(r1);
        FrameLayout r3 = getMContainer();
        if (r3 == null) goto L12;
        r3.setOnClickListener(new a());
    L12:
        FrameLayout r4 = getMContainer();
        if (r4 == null) goto L17;
        r4.setVisibility(8);
        return;
    L17:
        return;
    L8:
        r1 = r2;
        goto L9
    }

    @Override // com.yy.hiyo.im.session.friend.base.b
    public void Cc() {
        this.l = new d();
    }

    @Override // com.yy.hiyo.im.session.friend.base.b
    public int getContainerLayoutId() {
        if (this.k == true) goto L5;
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("30002019").p("function_id", "follow_enter_show"));
        return R.layout.im_following_top;
    L5:
        return super.getContainerLayoutId();
    }

    @Override // com.yy.hiyo.im.session.friend.base.b, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.hiyo.im.session.friend.base.b
    public void hc(@NotNull List<com.yy.hiyo.im.session.friend.bean.a> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        super.hc(r2);
        Nc(r2);
    }

    @Override // com.yy.hiyo.im.session.friend.base.b
    public void setData(@NotNull List<com.yy.hiyo.im.session.friend.bean.a> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        super.setData(r2);
        Nc(r2);
        FrameLayout r3 = getMContainer();
        if (r3 == null) goto L7;
        r3.setVisibility(0);
        return;
    }

    public final void setShowContainer(boolean r1) {
        this.k = r1;
    }
}
