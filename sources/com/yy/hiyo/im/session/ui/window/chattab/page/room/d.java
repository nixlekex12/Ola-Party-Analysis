package com.yy.hiyo.im.session.ui.window.chattab.page.room;

import android.content.Context;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.list.KvoListHelper;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.im.session.base.interfaces.g;
import com.yy.hiyo.im.session.ui.window.chattab.tab.RoomTab;
import com.yy.hiyo.im.session.ui.window.o;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends YYFrameLayout implements g {

    @NotNull
    private final RoomTab a;

    @NotNull
    private final String b;

    @NotNull
    private final com.yy.base.event.kvo.helper.a c;

    @NotNull
    private final me.drakeet.multitype.f d;

    @NotNull
    private final CommonStatusLayout f;

    @NotNull
    private final YYRecyclerView g;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[KvoListHelper.KvoListChangeType.values().length];
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Insert.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
        L15:
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Replace.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
        L23:
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Remove.ordinal()] = 3;     // Catch: NoSuchFieldError -> L12
        L17:
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Reload.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
        L19:
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Move.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
        L8:
            a = r0;
        }
    }

    public static final class b extends BaseItemBinder<e, f> {
        b() {
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return q(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return q(r1, r2);
        }

        @NotNull
        protected f q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = k(r3, r4, R.layout.item_title_view);
            Intrinsics.checkNotNullExpressionValue(r5, "createItemView(inflater,…R.layout.item_title_view)");
            return new f(r5);
        }
    }

    public d(@NotNull Context r4, @NotNull RoomTab r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "roomTab");
        super(r4);
        this.a = r5;
        this.b = "RoomTabPage";
        com.yy.base.event.kvo.helper.a r0 = new com.yy.base.event.kvo.helper.a(this);
        this.c = r0;
        this.d = new me.drakeet.multitype.f();
        LayoutInflater.from(r4).inflate(R.layout.layout_room_tab_page, this, true);
        View r6 = findViewById(R.id.statusLayout);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.statusLayout)");
        this.f = (CommonStatusLayout) r6;
        View r7 = findViewById(R.id.recyclerView);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.recyclerView)");
        this.g = (YYRecyclerView) r7;
        hc();
        r0.d(r5);
    }

    public static /* synthetic */ void gc(View r0) {
        jc(r0);
    }

    private final void hc() {
        this.d.w(MyJoinChannelItem.class, com.yy.hiyo.im.session.ui.window.chattab.page.room.b.h.a(new c()));
        this.d.w(e.class, new b());
        LinearLayoutManager r0 = new LinearLayoutManager(getContext());
        r0.setOrientation(1);
        this.g.setLayoutManager(r0);
        this.g.setAdapter(this.d);
        this.d.y(this.a.getComposeRoomList());
    }

    private static final void jc(View r8) {
        if (r8 != null) goto L4;
        return;
    L4:
        if ((r8.getTag() instanceof MyJoinChannelItem) == false) goto L16;
        Object r9 = r8.getTag();
        Intrinsics.f(r9, "null cannot be cast to non-null type com.yy.hiyo.channel.base.bean.MyJoinChannelItem");
        MyJoinChannelItem r10 = (MyJoinChannelItem) r9;
        if (r10.ownerUid != com.yy.appbase.account.b.n()) goto L8;
        boolean r0 = true;
    L9:
        EnterParam.b r11 = EnterParam.of(r10.cid).Z(145);
        FirstEntType r2 = FirstEntType.MY_CHANNEL;
        if (r0 == false) goto L12;
        String r1 = "1";
    L13:
        EnterParam r12 = r11.a0(new EntryInfo(r2, r1, null, 4, null)).V();
        Message r3 = Message.obtain();
        r3.what = com.yy.appbase.a.d.f;
        r3.obj = r12;
        v.r().v(r3);
        return;
    L12:
        r1 = "2";
        goto L13
    L8:
        r0 = false;
        goto L9
    }

    private final void lc(List<Object> r3) {
        boolean r0 = false;
        if (r3 != null) goto L5;
    L7:
        CommonStatusLayout r4 = this.f;
        if (r0 == false) goto L10;
        r4.showContent();
        return;
    L10:
        r4.showNoData();
        return;
    L5:
        if ((!r3.isEmpty()) != true) goto L7;
        r0 = true;
        goto L7
    }

    @Override // com.yy.hiyo.im.session.base.interfaces.g
    public void H8(int r1) {
        g.a.a(this, r1);
    }

    @Override // com.yy.hiyo.im.session.base.interfaces.g
    public void Q5(boolean r1) {
    }

    @NotNull
    public final RoomTab getRoomTab() {
        return this.a;
    }

    @Override // com.yy.hiyo.im.session.base.interfaces.g
    @NotNull
    public View getView() {
        return this;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.im.session.base.interfaces.g
    public void onDestroy() {
        this.c.a();
    }

    @KvoMethodAnnotation(name = "kvo_compose_room_list", sourceClass = RoomTab.class)
    public final void onListChange(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "kvoEvent");
        com.yy.base.event.kvo.list.a r0 = (com.yy.base.event.kvo.list.a) r4.o();
        if (r0 == null) goto L20;
        KvoListHelper.a r1 = KvoListHelper.a(r4);
        KvoListHelper.KvoListChangeType r5 = KvoListHelper.b(r4);
        int r6 = a.a[r5.ordinal()];
        if (r6 != 1) goto L7;
        this.d.notifyItemRangeInserted(r1.a, r1.b);
        goto L20
    L7:
        if (r6 != 2) goto L9;
        this.d.notifyItemRangeChanged(r1.a, r1.b);
        goto L20
    L9:
        if (r6 != 3) goto L11;
        this.d.notifyItemRangeRemoved(r1.a, r1.b);
        goto L20
    L11:
        if (r6 != 4) goto L13;
        this.d.notifyDataSetChanged();
        goto L20
    L13:
        if (r6 != 5) goto L20;
        me.drakeet.multitype.f r7 = this.d;
        int r2 = r1.a;
        r7.notifyItemMoved(r2, r1.b + r2);
    L20:
        lc(r0);
    }

    @Override // com.yy.hiyo.im.session.base.interfaces.g
    public void y1(boolean r1) {
        o.a.q();
    }
}
