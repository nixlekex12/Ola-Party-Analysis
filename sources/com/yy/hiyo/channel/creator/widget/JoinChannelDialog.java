package com.yy.hiyo.channel.creator.widget;

import android.content.Context;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.utils.q1;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.channel.base.bean.create.ChannelCreatorControllerEnter;
import com.yy.hiyo.channel.base.service.x;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class JoinChannelDialog extends com.yy.framework.core.ui.dialog.frame.YYDialog.b {

    @NotNull
    private final x a;

    @NotNull
    private final kotlin.j b;

    @Nullable
    private View c;
    private YYRecyclerView d;

    @Nullable
    private me.drakeet.multitype.f f;
    private YYConstraintLayout g;

    @Nullable
    private FragmentActivity h;

    public JoinChannelDialog(@NotNull FragmentActivity r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3);
        com.hgrouter.service.b r0 = ServiceManagerProxy.getService(x.class);
        Intrinsics.checkNotNullExpressionValue(r0, "getService(ICreatedChannelService::class.java)");
        this.a = (x) r0;
        this.b = kotlin.k.b(JoinChannelDialog$createService$2.INSTANCE);
        D(r3);
        this.h = r3;
    }

    private static final void B(JoinChannelDialog r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.v();
        RoomTrack.INSTANCE.channelCreateClickReport();
    }

    private final void C() {
        me.drakeet.multitype.f r0 = new me.drakeet.multitype.f();
        this.f = r0;
        r0.w(MyJoinChannelItem.class, new JoinChannelDialog$initListView$1(this));
        YYRecyclerView r1 = this.d;
        YYRecyclerView r2 = null;
        if (r1 != null) goto L5;
        Intrinsics.x("myJoinChannelList");
        r1 = null;
    L5:
        r1.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        YYRecyclerView r3 = this.d;
        if (r3 != null) goto L8;
        Intrinsics.x("myJoinChannelList");
    L9:
        r2.setAdapter(this.f);
        me.drakeet.multitype.f r4 = this.f;
        if (r4 == null) goto L13;
        r4.y(this.a.a().getCreatedChannels());
    L13:
        this.a.a().getCanCreateChannel();
        return;
    L8:
        r2 = r3;
        goto L9
    }

    private final void D(Context r3) {
        View r0 = View.inflate(r3, R.layout.layout_create_select_my_join_channel_dialog, null);
        this.c = r0;
        Intrinsics.e(r0);
        View r1 = r0.findViewById(R.id.channelList);
        Intrinsics.checkNotNullExpressionValue(r1, "mRootView!!.findViewById(R.id.channelList)");
        this.d = (YYRecyclerView) r1;
        View r2 = this.c;
        Intrinsics.e(r2);
        View r4 = r2.findViewById(R.id.createBtn);
        Intrinsics.checkNotNullExpressionValue(r4, "mRootView!!.findViewById(R.id.createBtn)");
        this.g = (YYConstraintLayout) r4;
        View r5 = this.c;
        Intrinsics.e(r5);
        setContentView(r5);
        Window r6 = getWindow();
        Intrinsics.e(r6);
        WindowManager.LayoutParams r7 = r6.getAttributes();
        r7.gravity = 80;
        r7.width = q1.r(r3).getDefaultDisplay().getWidth();
        r7.height = w0.d(416.0f);
        Window r8 = getWindow();
        Intrinsics.e(r8);
        r8.setAttributes(r7);
        Window r9 = getWindow();
        Intrinsics.e(r9);
        r9.setBackgroundDrawableResource(android.R.color.transparent);
        z();
        C();
    }

    private final void E(MyJoinChannelItem r3) {
        dismiss();
        if (this.h == null) goto L5;
        s().q6();
        com.yy.hiyo.channel.creator.service.c r4 = s();
        FragmentActivity r0 = this.h;
        Intrinsics.f(r0, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        r4.W5(r0, true);
    L5:
        RoomTrack.INSTANCE.channelModelItemClickReport();
    }

    public static /* synthetic */ void p(JoinChannelDialog r0, View r1) {
        B(r0, r1);
    }

    public static final /* synthetic */ void r(JoinChannelDialog r0, MyJoinChannelItem r1) {
        r0.E(r1);
    }

    private final com.yy.hiyo.channel.creator.service.c s() {
        return (com.yy.hiyo.channel.creator.service.c) this.b.getValue();
    }

    private final void v() {
        dismiss();
        com.yy.hiyo.channel.base.bean.create.a r0 = new com.yy.hiyo.channel.base.bean.create.a.C1206a().h(com.yy.hiyo.channel.base.bean.create.a.b.w).f(26).c();
        Intrinsics.checkNotNullExpressionValue(r0, "params");
        ChannelCreatorControllerEnter.e(r0, false, 2, null);
    }

    private final void z() {
        YYConstraintLayout r0 = this.g;
        YYConstraintLayout r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("createBtn");
        r0 = null;
    L5:
        r0.setVisibility(0);
        YYConstraintLayout r2 = this.g;
        if (r2 != null) goto L8;
        Intrinsics.x("createBtn");
    L9:
        r1.setOnClickListener(new f(this));
        return;
    L8:
        r1 = r2;
        goto L9
    }
}
