package com.yy.hiyo.channel.module.recommend.v2.viewholder;

import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.ui.widget.imagelistview.ImageListView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.module.recommend.channelhiido.RoomTrack;
import com.yy.weight.image.RoundImageView;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.api.rrec.GangupRoomInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class c0 extends BaseVH<com.yy.hiyo.channel.module.recommend.base.bean.m> {

    @NotNull
    public static final a l = null;
    private final RoundImageView d;
    private final ImageView f;
    private final YYTextView g;
    private final YYTextView h;
    private final YYTextView i;
    private final YYTextView j;
    private final ImageListView k;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v2.viewholder.c0$a$a, reason: collision with other inner class name */
        public static final class C1458a extends BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.m, c0> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1458a(com.yy.appbase.common.event.c r1) {
                this.b = r1;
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
            protected c0 q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.item_channel_list_gangup_room, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                c0 r6 = new c0(r5);
                r6.v(this.b);
                return r6;
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.channel.module.recommend.base.bean.m, c0> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1458a(r2);
        }
    }

    static {
        l = new a(null);
    }

    public c0(@NotNull View r5) {
        Intrinsics.checkNotNullParameter(r5, "itemView");
        super(r5, null, 2, null);
        this.d = (RoundImageView) r5.findViewById(R.id.iv_cover);
        this.f = (ImageView) r5.findViewById(R.id.iv_bg);
        YYTextView r0 = (YYTextView) r5.findViewById(R.id.tv_label);
        this.g = r0;
        this.h = (YYTextView) r5.findViewById(R.id.tv_title);
        YYTextView r1 = (YYTextView) r5.findViewById(R.id.tv_member_count);
        this.i = r1;
        this.j = (YYTextView) r5.findViewById(R.id.tv_team_num);
        this.k = (ImageListView) r5.findViewById(R.id.avatar_list);
        com.yy.weight.press.d.b r2 = new com.yy.weight.press.d.b();
        r2.a = com.yy.hiyo.channel.module.recommend.base.a.a.a();
        Unit r3 = Unit.a;
        com.yy.weight.press.d.e(r5, true, r2);
        Intrinsics.checkNotNullExpressionValue(r1, "tvMember");
        com.yy.weight.extensions.k.H(r1);
        Intrinsics.checkNotNullExpressionValue(r0, "tvLabel");
        com.yy.weight.extensions.k.H(r0);
        r5.setOnClickListener(new b0(this));
    }

    public static /* synthetic */ void w(c0 r0, View r1) {
        x(r0, r1);
    }

    private static final void x(c0 r8, View r9) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        com.yy.appbase.recommend.bean.c r10 = (com.yy.appbase.recommend.bean.c) kotlin.collections.r.j0(r8.getData().a());
        if (r10 == null) goto L6;
        Message r11 = Message.obtain();
        EnterParam r12 = EnterParam.obtain(r10.getId(), EnterParam.e.w);
        r12.setExtra("back_to_module", "team_up");
        r12.entryInfo = new EntryInfo(FirstEntType.PARTY_TAB, null, null, 6, null);
        r11.obj = r12;
        r11.what = com.yy.appbase.a.d.f;
        com.yy.framework.core.v.r().v(r11);
        RoomTrack.INSTANCE.reportGangupRoomClick();
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewAttach() {
        super.onViewAttach();
        RoomTrack r0 = RoomTrack.INSTANCE;
        com.yy.appbase.recommend.bean.c r1 = (com.yy.appbase.recommend.bean.c) kotlin.collections.r.j0(getData().a());
        if (r1 == null) goto L5;
        String r2 = r1.getId();
    L6:
        r0.reportGangupRoomShow(r2);
        return;
    L5:
        r2 = null;
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        y((com.yy.hiyo.channel.module.recommend.base.bean.m) r1);
    }

    public void y(@NotNull com.yy.hiyo.channel.module.recommend.base.bean.m r10) {
        Intrinsics.checkNotNullParameter(r10, RemoteMessageConst.DATA);
        super.setData(r10);
        com.yy.appbase.recommend.bean.c r11 = (com.yy.appbase.recommend.bean.c) kotlin.collections.r.j0(r10.a());
        if (r11 == null) goto L32;
        com.yy.base.imageloader.g.Q(this.d, r11.getChannelAvatar() + com.yy.base.utils.x1.r());
        com.yy.base.imageloader.g.Q(this.f, r11.getChannelAvatar() + com.yy.base.utils.x1.r());
        GangupRoomInfo r0 = r11.getGangupRoomInfo();
        String r1 = null;
        if (r0 == null) goto L7;
        String r2 = r0.title;
    L9:
        if (CommonExtensionsKt.k(r2) == false) goto L14;
        YYTextView r3 = this.g;
        GangupRoomInfo r4 = r11.getGangupRoomInfo();
        if (r4 == null) goto L13;
        r1 = r4.title;
    L13:
        r3.setText(r1);
        YYTextView r5 = this.g;
        Intrinsics.checkNotNullExpressionValue(r5, "tvLabel");
        com.yy.weight.extensions.k.Y(r5);
    L15:
        GangupRoomInfo r6 = r11.getGangupRoomInfo();
        int r7 = 0;
        if (r6 == null) goto L24;
        Long r8 = r6.group_num;
        if (r8 == null) goto L24;
        Intrinsics.checkNotNullExpressionValue(r8, "group_num");
        long r9 = r8.longValue();
        if (r9 <= 0) goto L22;
        YYTextView r12 = this.j;
        String r13 = com.yy.base.utils.x0.l(R.string.team_up_hall_tip_gaming, new Object[]{Long.valueOf(r9)});
    L23:
        r12.setText(r13);
        goto L24
    L22:
        r12 = this.j;
        r13 = com.yy.base.utils.x0.k(R.string.team_up_hall_tip_waiting);
    L24:
        this.h.setText(r11.getName());
        this.i.setText(String.valueOf(r11.getCmemberJoined()));
        if (r11.getAvatarList().isEmpty() == false) goto L29;
        com.yy.hiyo.channel.common.b r14 = (com.yy.hiyo.channel.common.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.common.b.class);
    L27:
        if (r7 >= 3) goto L29;
        r11.getAvatarList().add(r14.zz());
        r7 = r7 + 1;
    L29:
        ImageListView r15 = this.k;
        Intrinsics.checkNotNullExpressionValue(r15, "avatarListView");
        ImageListView.i(r15, r11.getAvatarList(), null, 0, 6, null);
        return;
    L14:
        YYTextView r16 = this.g;
        Intrinsics.checkNotNullExpressionValue(r16, "tvLabel");
        com.yy.weight.extensions.k.E(r16);
        goto L15
    L7:
        r2 = null;
        goto L9
    }
}
