package com.yy.hiyo.gamelist.home.adapter.item.room;

import android.util.Pair;
import biz.PluginType;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.ECode;
import net.ihago.room.api.rrec.ChatRoomList;
import net.ihago.room.api.rrec.GetBatchChannelList4ChatRoomReq;
import net.ihago.room.api.rrec.GetBatchChannelList4ChatRoomRes;
import net.ihago.room.api.rrec.RoomTabItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class o implements com.yy.framework.core.t {

    @NotNull
    private final String a;

    @Nullable
    private Runnable b;

    @Nullable
    private RoomCategoryModuleData c;

    @Nullable
    private Boolean d;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ o a;
        final /* synthetic */ RoomCategoryModuleData b;

        public a(o r1, RoomCategoryModuleData r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            o.d(this.a, this.b);
            o.f(this.a);
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.k<GetBatchChannelList4ChatRoomRes> {
        final /* synthetic */ o g;
        final /* synthetic */ RoomCategoryModuleData h;

        b(o r1, RoomCategoryModuleData r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetBatchChannelList4ChatRoomRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            com.yy.base.logger.m.d(o.b(this.g), "requestRoomCategoryData error: " + r5 + ", reason: " + r4, new Object[0]);
            o.c(this.g, Boolean.FALSE);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetBatchChannelList4ChatRoomRes) r1, r2, r4);
        }

        public void x(@NotNull GetBatchChannelList4ChatRoomRes r1, long r2, @Nullable String r4) {
            Intrinsics.checkNotNullParameter(r1, "res");
            if (q(r2) == false) goto L5;
            o.c(this.g, Boolean.TRUE);
            o r3 = this.g;
            RoomCategoryModuleData r5 = this.h;
            Map<Integer, ChatRoomList> r6 = r1.channels;
            Intrinsics.checkNotNullExpressionValue(r6, "res.channels");
            o.e(r3, r5, r6);
            return;
        L5:
            o.c(this.g, Boolean.FALSE);
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ o a;

        public c(o r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            z.i().p(v2.i, this.a);
            z.i().p(com.yy.framework.core.e.p, this.a);
        }
    }

    public o() {
        this.a = "RoomCategoryModuleDataCenter";
        com.yy.base.taskexecutor.u.X(new c(this), 0);
    }

    public static /* synthetic */ void a(o r0) {
        k(r0);
    }

    public static final /* synthetic */ String b(o r0) {
        return r0.a;
    }

    public static final /* synthetic */ void c(o r0, Boolean r1) {
        r0.d = r1;
    }

    public static final /* synthetic */ void d(o r0, RoomCategoryModuleData r1) {
        r0.c = r1;
    }

    public static final /* synthetic */ void e(o r0, RoomCategoryModuleData r1, Map r2) {
        r0.i(r1, r2);
    }

    public static final /* synthetic */ void f(o r0) {
        r0.j();
    }

    private final void h(RoomCategoryModuleData r4) {
        List<Integer> r0 = r4.getCategoryList();
        boolean r1 = true;
        if (r0 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == true) goto L20;
        Map<Integer, RoomCategoryPartData> r3 = r4.getCategoryMap();
        if (r3 != null) goto L13;
    L16:
        if (r1 == true) goto L20;
        com.yy.hiyo.proto.r.o().H(new GetBatchChannelList4ChatRoomReq.Builder().categorys(r4.getCategoryList()).count(Long.valueOf(r4.getMaxCount())).build(), new b(this, r4));
        return;
    L13:
        if (r3.isEmpty() == true) goto L16;
        r1 = false;
    L20:
        com.yy.base.logger.m.d(this.a, "requestRoomCategoryData request ignore, categoryMap is empty", new Object[0]);
        return;
    L5:
        if (r0.isEmpty() == true) goto L8;
        r2 = false;
        goto L9
    }

    private final void i(RoomCategoryModuleData r14, Map<Integer, ChatRoomList> r15) {
        if (r15 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == false) goto L12;
        com.yy.base.logger.m.w(this.a, "updateCategory responseMap is empty", new Object[0]);
        return;
    L12:
        Iterator<Map.Entry<Integer, ChatRoomList>> r16 = r15.entrySet().iterator();
    L14:
        if (r16.hasNext() == false) goto L108;
        Map.Entry<Integer, ChatRoomList> r3 = r16.next();
        int r4 = r3.getKey().intValue();
        ChatRoomList r5 = r3.getValue();
        RoomCategoryPartData r6 = r14.getCategoryMap().get(Integer.valueOf(r4));
        if (r6 != null) goto L17;
        com.yy.base.logger.m.w(this.a, "updateCategory pass category: " + r4 + " has no serverList", new Object[0]);
        goto L14
    L17:
        ArrayList r7 = new ArrayList();
        r6.setRoomList(r7);
        Integer r8 = null;
        List<RoomTabItem> r9 = r5.chs;
        if (r9 != null) goto L20;
        r9 = kotlin.collections.r.m();
    L20:
        Iterator<RoomTabItem> r10 = r9.iterator();
        int r11 = 0;
    L22:
        if (r10.hasNext() == false) goto L103;
        int r12 = r11 + 1;
        RoomTabItem r13 = r10.next();
        RoomCategoryItemData r17 = new RoomCategoryItemData();
        r7.add(r17);
        r17.moduleData = r6;
        r17.roomId = r13.id;
        Long r18 = r13.owner;
        Intrinsics.checkNotNullExpressionValue(r18, "sourceItem.owner");
        r17.ownerUid = r18.longValue();
        r17.setOwnerSex((int) r13.sex.longValue());
        r17.tagId = String.valueOf(r13.content_tag_id);
        Long r19 = r13.player_num;
        Intrinsics.checkNotNullExpressionValue(r19, "sourceItem.player_num");
        r17.playNum = r19.longValue();
        r17.name = r13.name;
        r17.setOnSeatNum((int) r13.on_seat_num.longValue());
        r17.setAllSeatNum((int) r13.all_seat_num.longValue());
        List<String> r110 = r13.girls_avatar_on_seat;
        if (r110 != null) goto L26;
        r110 = kotlin.collections.r.m();
    L26:
        List<String> r111 = r13.boys_avatar_on_seat;
        if (r111 != null) goto L29;
        r111 = kotlin.collections.r.m();
    L29:
        r17.avatarList = kotlin.collections.r.A0(r110, r111);
        String r112 = r13.anchor_avatar;
        if (r112 != null) goto L32;
    L35:
        boolean r113 = true;
    L36:
        if (r113 == true) goto L41;
        Boolean r114 = r13.pking;
        Intrinsics.checkNotNullExpressionValue(r114, "sourceItem.pking");
        if (r114.booleanValue() == true) goto L41;
        String r115 = r13.anchor_avatar;
    L42:
        r17.avatar = r115;
        List<String> r116 = r17.avatarList;
        if (r116 != null) goto L45;
    L48:
        boolean r117 = true;
    L49:
        if (r117 == false) goto L54;
        String r118 = r17.avatar;
        if (r118 != null) goto L53;
        r118 = "";
    L53:
        r17.avatarList = kotlin.collections.r.e(r118);
    L54:
        r17.pluginType = r13.plugin_type.intValue();
        Boolean r119 = r13.is_followed;
        Intrinsics.checkNotNullExpressionValue(r119, "sourceItem.is_followed");
        r17.isFollow = r119.booleanValue();
        r17.entranceIconText = r13.entrance_icon_msg;
        r17.entranceIconUrl = r13.entrance_icon_url;
        r17.contentId = r13.id;
        int r120 = (int) r17.pluginType;
        if (r120 != PluginType.PT_CHAT.getValue()) goto L61;
        r17.setViewType(20057);
        if (r8 != null) goto L102;
        int r20 = 8;
    L59:
        r8 = Integer.valueOf(r20);
    L102:
        r17.moduleRow = 0;
        r17.moduleColumn = r11;
        r11 = r12;
        goto L22
    L61:
        if (r120 != PluginType.PT_KTV.getValue()) goto L66;
        r17.setViewType(20057);
        if (r8 != null) goto L102;
        r20 = 10;
        goto L59
    L66:
        if (r120 != PluginType.PT_MAKEFRIENDS.getValue()) goto L71;
        r17.setViewType(20057);
        if (r8 != null) goto L102;
        r20 = 9;
        goto L59
    L71:
        if (r120 != PluginType.PT_MULTIVIDEO.getValue()) goto L76;
        r17.setViewType(20058);
        if (r8 != null) goto L102;
        r20 = 12;
        goto L59
    L76:
        if (r120 != PluginType.PT_RADIO.getValue()) goto L80;
        r17.setViewType(20057);
        if (r8 != null) goto L102;
        r20 = 5;
        goto L59
    L80:
        String r121 = r13.game_item_background_pic;
        if (r121 != null) goto L83;
    L86:
        boolean r122 = true;
    L87:
        if (r122 == true) goto L90;
        String r21 = r13.game_item_background_pic;
    L89:
        r17.avatar = r21;
    L99:
        r17.setViewType(20059);
        if (r8 != null) goto L102;
        r20 = 2;
        goto L59
    L90:
        String r123 = r13.game_channel_background_pic;
        if (r123 != null) goto L93;
    L96:
        boolean r124 = true;
    L97:
        if (r124 == true) goto L99;
        r21 = r13.game_channel_background_pic;
        goto L89
    L93:
        if (r123.length() == 0) goto L96;
        r124 = false;
        goto L97
    L83:
        if (r121.length() == 0) goto L86;
        r122 = false;
        goto L87
    L45:
        if (r116.isEmpty() == true) goto L48;
        r117 = false;
    L41:
        r115 = r13.url;
        goto L42
    L32:
        if (r112.length() == 0) goto L35;
        r113 = false;
        goto L36
    L103:
        if (r8 == null) goto L105;
        int r22 = r8.intValue();
    L106:
        r6.setToTab(r22);
        r6.hasMore = !r7.isEmpty();
        goto L14
    L105:
        r22 = 1;
        goto L106
    L108:
        r14.finishCategoryList();
        return;
    L5:
        if (r15.isEmpty() == true) goto L8;
        r2 = false;
        goto L9
    }

    private final void j() {
        if (this.b == null) goto L5;
        return;
    L5:
        Runnable r0 = new n(this);
        this.b = r0;
        com.yy.base.taskexecutor.u.X(r0, 2000);
    }

    private static final void k(o r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.b = null;
        RoomCategoryModuleData r0 = r1.c;
        if (r0 == null) goto L6;
        r1.h(r0);
        return;
    }

    public final void g(@NotNull RoomCategoryModuleData r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        com.yy.base.taskexecutor.u.X(new a(this, r4), 0);
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r7) {
        Map<Integer, RoomCategoryPartData> r0 = null;
        if (r7 == null) goto L5;
        Integer r1 = Integer.valueOf(r7.a);
    L6:
        int r2 = v2.i;
        if (r1 != null) goto L10;
    L76:
        int r8 = com.yy.framework.core.e.p;
        if (r1 != null) goto L80;
        return;
    L80:
        if (r1.intValue() == r8) goto L82;
        return;
    L82:
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L84;
        return;
    L84:
        if (Intrinsics.c(this.d, Boolean.FALSE) == false) goto L99;
    L85:
        j();
        return;
    L99:
        return;
    L10:
        if (r1.intValue() != r2) goto L76;
        Object r9 = r7.b;
        if ((r9 instanceof Pair) == false) goto L94;
        Pair r10 = (Pair) r9;
        Object r3 = r10.first;
        if ((r3 instanceof String) == false) goto L16;
        String r4 = (String) r3;
    L17:
        Object r11 = r10.second;
        if ((r11 instanceof Long) == false) goto L20;
        Long r12 = (Long) r11;
    L21:
        if (r12 == null) goto L23;
        long r5 = r12.longValue();
    L24:
        int r13 = (int) r5;
        com.yy.base.logger.m.l(this.a, "onNotify REQUEST_ENTER_CHANNEL_RESULT code: " + r13 + ", roomId: " + r4, new Object[0]);
        if (r4 != null) goto L27;
    L30:
        boolean r6 = true;
    L31:
        if (r6 == false) goto L34;
        return;
    L34:
        if (r13 != ECode.ONLINE_LIMIT.getValue()) goto L36;
    L47:
        RoomCategoryModuleData r14 = this.c;
        if (r14 == null) goto L50;
        r0 = r14.getCategoryMap();
    L50:
        if (r0 != null) goto L52;
    L55:
        boolean r15 = true;
    L56:
        if (r15 == true) goto L96;
        Iterator<Map.Entry<Integer, RoomCategoryPartData>> r16 = r0.entrySet().iterator();
    L59:
        if (r16.hasNext() == false) goto L101;
        Map.Entry<Integer, RoomCategoryPartData> r17 = r16.next();
        r17.getKey().intValue();
        RoomCategoryPartData r18 = r17.getValue();
        List<RoomCategoryItemData> r19 = r18.getRoomList();
        if (r19 != null) goto L63;
    L65:
        boolean r20 = false;
    L66:
        if (r20 == false) goto L59;
        List<RoomCategoryItemData> r21 = r18.getRoomList();
        if (r21 != null) goto L70;
        r21 = kotlin.collections.r.m();
    L70:
        Iterator<RoomCategoryItemData> r22 = r21.iterator();
    L72:
        if (r22.hasNext() == false) goto L59;
        if (Intrinsics.c(r22.next().roomId, r4) == false) goto L72;
    L63:
        if ((!r19.isEmpty()) != true) goto L65;
        r20 = true;
        goto L66
    L101:
        return;
    L96:
        return;
    L52:
        if (r0.isEmpty() == true) goto L55;
        r15 = false;
        goto L56
    L36:
        if (r13 == ECode.LOCKED.getValue()) goto L47;
        if (r13 == ECode.KICK_OFF_FROZE.getValue()) goto L47;
        if (r13 == ECode.CHANNEL_NOT_EXISTS.getValue()) goto L47;
        if (r13 == ECode.OWNER_NO_IN_ROOM.getValue()) goto L47;
        if (r13 == ECode.ONLY_ARROW_MEMBER_ENTER.getValue()) goto L47;
        if (r13 == ECode.BLACK_LIST_NOT_ALLOW.getValue()) goto L47;
        return;
    L27:
        if (r4.length() == 0) goto L30;
        r6 = false;
        goto L31
    L23:
        r5 = 0;
        goto L24
    L20:
        r12 = null;
        goto L21
    L16:
        r4 = null;
        goto L17
    L94:
        return;
    L5:
        r1 = null;
        goto L6
    }
}
