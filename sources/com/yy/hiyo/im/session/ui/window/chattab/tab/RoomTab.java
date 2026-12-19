package com.yy.hiyo.im.session.ui.window.chattab.tab;

import android.content.Context;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.im.session.base.data.BaseTab;
import com.yy.hiyo.im.session.base.interfaces.g;
import com.yy.hiyo.im.session.ui.window.chattab.page.room.d;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class RoomTab extends BaseTab {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_compose_room_list")
    @NotNull
    private final com.yy.base.event.kvo.list.a<Object> composeRoomList;
    private final int defaultIconRes;

    @NotNull
    private final BaseTab.Type type;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public RoomTab() {
        this.defaultIconRes = R.drawable.im_icon_tab_item_room;
        this.type = BaseTab.Type.ROOM;
        this.composeRoomList = new com.yy.base.event.kvo.list.a(this, "kvo_compose_room_list");
    }

    @Override // com.yy.hiyo.im.session.base.data.BaseTab
    @NotNull
    public g createPageView(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        return new d(r2, this);
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<Object> getComposeRoomList() {
        return this.composeRoomList;
    }

    @Override // com.yy.hiyo.im.session.base.data.BaseTab
    public int getDefaultIconRes() {
        return this.defaultIconRes;
    }

    @Override // com.yy.hiyo.im.session.base.data.BaseTab
    @NotNull
    public BaseTab.Type getType() {
        return this.type;
    }

    @Override // com.yy.hiyo.im.session.base.data.BaseTab
    public void onDataClear() {
        super.onDataClear();
        this.composeRoomList.clear();
    }

    public final void setComposeRoomList(@NotNull final List<MyJoinChannelItem> r3, @NotNull final List<MyJoinChannelItem> r4) {
        Intrinsics.checkNotNullParameter(r3, "myRoomList");
        Intrinsics.checkNotNullParameter(r4, "manageRoomList");
        this.composeRoomList.clear();
        CommonExtensionsKt.m(Boolean.valueOf(!r3.isEmpty()), new AnonymousClass1(this, r3));
        CommonExtensionsKt.m(Boolean.valueOf(!r4.isEmpty()), new AnonymousClass2(this, r4));
    }
}
