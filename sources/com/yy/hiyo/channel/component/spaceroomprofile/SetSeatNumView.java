package com.yy.hiyo.channel.component.spaceroomprofile;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.s8;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.e1;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.h1;
import com.yy.hiyo.channel.databinding.v5;
import com.yy.hiyo.channel.databinding.w5;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.theme3d.ListAllRoomLvCfgReq;
import net.ihago.money.api.theme3d.ListAllRoomLvCfgRes;
import net.ihago.money.api.theme3d.RoomLvMeta;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"NotifyDataSetChanged", "ViewConstructor"})
@SourceDebugExtension
public final class SetSeatNumView extends YYRelativeLayout {

    @NotNull
    public static final b j = null;

    @NotNull
    private final String a;

    @NotNull
    private final com.yy.hiyo.channel.component.spaceroomprofile.c b;

    @NotNull
    private final e1 c;
    private final int d;

    @NotNull
    private final CurrentSelectItem f;

    @NotNull
    private final v5 g;

    @NotNull
    private final com.yy.base.event.kvo.helper.a h;

    @NotNull
    private List<com.yy.hiyo.channel.component.spaceroomprofile.a> i;

    private static final class CurrentSelectItem extends com.yy.base.event.kvo.e {

        @NotNull
        public static final a Companion = null;

        @KvoFieldAnnotation(name = RemoteMessageConst.DATA)
        @Nullable
        private Integer position;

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

        public CurrentSelectItem() {
        }

        @Nullable
        public final Integer getPosition() {
            return this.position;
        }

        public final void setPosition(@Nullable Integer r2) {
            setValue(RemoteMessageConst.DATA, r2);
        }
    }

    public static final class a extends RecyclerView.Adapter<c> {
        final /* synthetic */ Context i;
        final /* synthetic */ SetSeatNumView j;

        a(Context r1, SetSeatNumView r2) {
            this.i = r1;
            this.j = r2;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return SetSeatNumView.Z(this.j).size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.a0 r1, int r2) {
            r((c) r1, r2);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(ViewGroup r1, int r2) {
            return s(r1, r2);
        }

        public void r(@NotNull c r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "holder");
            r2.u((com.yy.hiyo.channel.component.spaceroomprofile.a) SetSeatNumView.Z(this.j).get(r3), r3);
        }

        @NotNull
        public c s(@NotNull ViewGroup r4, int r5) {
            Intrinsics.checkNotNullParameter(r4, "parent");
            w5 r6 = w5.c(LayoutInflater.from(this.i), r4, false);
            Intrinsics.checkNotNullExpressionValue(r6, "inflate(\n               …  false\n                )");
            return new c(r6, SetSeatNumView.X(this.j), SetSeatNumView.W(this.j), SetSeatNumView.Y(this.j));
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    private static final class c extends RecyclerView.a0 {

        @NotNull
        private final w5 b;

        @NotNull
        private final CurrentSelectItem c;

        @NotNull
        private final e1 d;
        private final int f;

        @NotNull
        private final com.yy.base.event.kvo.helper.a g;

        @Nullable
        private com.yy.hiyo.channel.component.spaceroomprofile.a h;

        @Nullable
        private Integer i;

        public c(@NotNull w5 r2, @NotNull CurrentSelectItem r3, @NotNull e1 r4, int r5) {
            Intrinsics.checkNotNullParameter(r2, "mBinding");
            Intrinsics.checkNotNullParameter(r3, "mCurrentSelectItem");
            Intrinsics.checkNotNullParameter(r4, "mCurRoomLvMeta");
            super(r2.b());
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.f = r5;
            com.yy.base.event.kvo.helper.a r6 = new com.yy.base.event.kvo.helper.a(this);
            this.g = r6;
            r2.b.setOnClickListener(new f(this));
            r6.d(r3);
        }

        public static /* synthetic */ void s(c r0, View r1) {
            t(r0, r1);
        }

        private static final void t(c r3, View r4) {
            Intrinsics.checkNotNullParameter(r3, "this$0");
            com.yy.hiyo.channel.component.spaceroomprofile.a r5 = r3.h;
            if (r5 == null) goto L14;
            Integer r0 = r3.i;
            if (r0 == null) goto L15;
            int r1 = r0.intValue();
            if ((r1 + 1) > r3.f) goto L9;
        L12:
            r3.c.setPosition(Integer.valueOf(r1));
            return;
        L9:
            if (r3.d.b() >= r5.a()) goto L12;
            ToastUtils.n(r3.b.b.getContext(), x0.l(R.string.no_reach_level_set_seat_tips, new Object[]{String.valueOf(r5.a())}));
            return;
        L15:
            return;
        }

        private final void v() {
            YYRelativeLayout r0 = this.b.b;
            if (Intrinsics.c(this.i, this.c.getPosition()) == true) goto L5;
        L7:
            boolean r1 = false;
        L8:
            r0.setSelected(r1);
            return;
        L5:
            if (this.i == null) goto L7;
            r1 = true;
            goto L8
        }

        @KvoMethodAnnotation(name = RemoteMessageConst.DATA, sourceClass = CurrentSelectItem.class, thread = 1)
        public final void onSelectItemChange(@NotNull com.yy.base.event.kvo.b r2) {
            Intrinsics.checkNotNullParameter(r2, "kvoEventIntent");
            v();
        }

        public final void u(@NotNull com.yy.hiyo.channel.component.spaceroomprofile.a r7, int r8) {
            Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
            this.h = r7;
            this.i = Integer.valueOf(r8);
            int r9 = r8 + 1;
            this.b.g.setText(String.valueOf(r9));
            if (r7.a() <= 1) goto L28;
            if (r9 <= 8) goto L28;
            if (this.d.b() < r7.a()) goto L9;
        L12:
            this.b.d.setVisibility(0);
            this.b.h.setVisibility(8);
            this.b.f.setText("Lv." + r7.a());
            List<Integer[]> r10 = s8.b.d();
            if (r7.a() < r10.get(0)[0].intValue()) goto L18;
            if (r7.a() > r10.get(0)[1].intValue()) goto L18;
            this.b.d.getBackground().setLevel(0);
            this.b.c.getBackground().setLevel(0);
        L29:
            v();
            return;
        L18:
            if (r7.a() < r10.get(1)[0].intValue()) goto L23;
            if (r7.a() > r10.get(1)[1].intValue()) goto L23;
            this.b.d.getBackground().setLevel(1);
            this.b.c.getBackground().setLevel(1);
        L23:
            if (r7.a() >= r10.get(2)[0].intValue()) goto L25;
        L27:
            this.b.d.getBackground().setLevel(3);
            this.b.c.getBackground().setLevel(3);
            goto L29
        L25:
            if (r7.a() > r10.get(2)[1].intValue()) goto L27;
            this.b.d.getBackground().setLevel(2);
            this.b.c.getBackground().setLevel(2);
            goto L29
        L9:
            if (r9 <= this.f) goto L12;
            this.b.d.setVisibility(8);
            this.b.h.setVisibility(0);
            this.b.i.setText("Lv." + r7.a());
        L28:
            this.b.d.setVisibility(8);
            this.b.h.setVisibility(8);
            goto L29
        }
    }

    @SourceDebugExtension
    public static final class d extends com.yy.hiyo.proto.callback.k<ListAllRoomLvCfgRes> {
        final /* synthetic */ SetSeatNumView g;

        d(SetSeatNumView r1) {
            this.g = r1;
            super("SetSeatNumView");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((ListAllRoomLvCfgRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "reason");
            super.u(r3, r4);
            com.yy.base.logger.m.d("SetSeatNumView", "refreshRoomLevelConfigs onError code: " + r4 + ", reason: " + r3, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((ListAllRoomLvCfgRes) r1, r2, r4);
        }

        public void x(@NotNull ListAllRoomLvCfgRes r11, long r12, @NotNull String r14) {
            Intrinsics.checkNotNullParameter(r11, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r14, RemoteMessageConst.MessageBody.MSG);
            super.w(r11, r12, r14);
            com.yy.base.logger.m.l("SetSeatNumView", "refreshRoomLevelConfigs onResponse code: " + r12 + ", msg: " + r14, new Object[0]);
            if (com.yy.hiyo.proto.r.u(r12) == true) goto L5;
            return;
        L5:
            if (r11.info.isEmpty() == false) goto L7;
            com.yy.base.logger.m.d("SetSeatNumView", "refreshRoomLevelConfigs onResponse empty", new Object[0]);
            return;
        L7:
            SetSeatNumView.Z(this.g).clear();
            long r13 = 0;
            List<RoomLvMeta> r15 = r11.info;
            Intrinsics.checkNotNullExpressionValue(r15, "message.info");
            SetSeatNumView r16 = this.g;
            Iterator<T> r17 = r15.iterator();
        L9:
            if (r17.hasNext() == false) goto L20;
            RoomLvMeta r1 = (RoomLvMeta) r17.next();
            if (r1.capacity.__isDefaultInstance() == true) goto L9;
            Long r2 = r1.capacity.max_users;
            Intrinsics.checkNotNullExpressionValue(r2, "it.capacity.max_users");
            if (r2.longValue() <= r13) goto L9;
            Long r3 = r1.capacity.max_users;
            Intrinsics.checkNotNullExpressionValue(r3, "it.capacity.max_users");
            long r4 = r3.longValue();
        L16:
            if (r13 >= r4) goto L18;
            List r5 = SetSeatNumView.Z(r16);
            r13 = r13 + 1;
            Integer r8 = r1.lv;
            Intrinsics.checkNotNullExpressionValue(r8, "it.lv");
            r5.add(new com.yy.hiyo.channel.component.spaceroomprofile.a((int) r13, r8.intValue()));
            goto L16
        L18:
            Long r18 = r1.capacity.max_users;
            Intrinsics.checkNotNullExpressionValue(r18, "it.capacity.max_users");
            r13 = r18.longValue();
            goto L9
        L20:
            if (SetSeatNumView.Z(this.g).size() >= SetSeatNumView.Y(this.g)) goto L24;
            int r19 = SetSeatNumView.Z(this.g).size();
            int r110 = SetSeatNumView.Y(this.g);
        L22:
            if (r19 >= r110) goto L24;
            r19 = r19 + 1;
            SetSeatNumView.Z(this.g).add(new com.yy.hiyo.channel.component.spaceroomprofile.a(r19, 0, 2, null));
        L24:
            RecyclerView.Adapter r111 = SetSeatNumView.V(this.g).c.getAdapter();
            if (r111 == null) goto L39;
            r111.notifyDataSetChanged();
            return;
        }
    }

    static {
        j = new b(null);
    }

    public SetSeatNumView(@NotNull final Context r4, @NotNull String r5, @NotNull com.yy.hiyo.channel.component.spaceroomprofile.c r6, @NotNull e1 r7, int r8) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "mCid");
        Intrinsics.checkNotNullParameter(r6, "mListener");
        Intrinsics.checkNotNullParameter(r7, "mCurRoomLvMeta");
        super(r4);
        this.a = r5;
        this.b = r6;
        this.c = r7;
        this.d = r8;
        this.f = new CurrentSelectItem();
        Context r9 = getContext();
        Intrinsics.checkNotNullExpressionValue(r9, "context");
        LayoutInflater r10 = LayoutInflater.from(r9);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");     // Catch: Exception -> L5
        v5 r11 = v5.c(r10, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r11, "bindingInflate(this, Vie…tSeatNumBinding::inflate)");
        this.g = r11;
        com.yy.base.event.kvo.helper.a r12 = new com.yy.base.event.kvo.helper.a(this);
        this.h = r12;
        this.i = new ArrayList();
        com.yy.base.logger.m.l("SetSeatNumView", "mMaxSeatNum: " + this.d, new Object[0]);
        r11.b.setOnClickListener(new com.yy.hiyo.channel.component.spaceroomprofile.d(this, r4));
        r11.c.setAdapter(new a(r4, this));
        r12.d(this.f);
        c0();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r9, e);
        LayoutInflater r13 = LayoutInflater.from(r9);
        Intrinsics.checkNotNullExpressionValue(r13, "from(context)");
        r11 = v5.c(r13, this, true);
        goto L7
    }

    public static /* synthetic */ void S(SetSeatNumView r0, Boolean r1) {
        b0(r0, r1);
    }

    public static /* synthetic */ void T(SetSeatNumView r0, Context r1, View r2) {
        U(r0, r1, r2);
    }

    private static final void U(final SetSeatNumView r3, Context r4, View r5) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$context");
        com.yy.hiyo.channel.base.service.j r6 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(r3.a);
        Integer r0 = r3.f.getPosition();
        if (r0 != null) goto L5;
        ToastUtils.n(r4, r4.getString(R.string.tips_not_set_guests_number));
        return;
    L5:
        if (r6 == null) goto L9;
        h1 r7 = r6.T2();
        if (r7 == null) goto L9;
        r7.tc(r0.intValue() + 1, new e(r3));
    L9:
        com.yy.yylite.commonbase.hiido.a r8 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "set_the_number_of_rooms_click").p("room_id", r3.a).p("room_num", String.valueOf(r0.intValue() + 1));
        String r9 = null;
        if (r6 == null) goto L14;
        d1 r1 = r6.t3();
        if (r1 == null) goto L14;
        String r2 = Integer.valueOf(r1.d4()).toString();
    L15:
        com.yy.yylite.commonbase.hiido.a r10 = r8.p("user_role", r2);
        if (r6 == null) goto L22;
        com.yy.hiyo.channel.base.service.plugin.a r11 = r6.R2();
        if (r11 == null) goto L22;
        ChannelPluginData r12 = r11.yf();
        if (r12 == null) goto L22;
        r9 = r12.getPluginId();
    L22:
        com.yy.yylite.commonbase.hiido.i.O(r10.p("gid", r9));
        return;
    L14:
        r2 = null;
        goto L15
    }

    public static final /* synthetic */ v5 V(SetSeatNumView r0) {
        return r0.g;
    }

    public static final /* synthetic */ e1 W(SetSeatNumView r0) {
        return r0.c;
    }

    public static final /* synthetic */ CurrentSelectItem X(SetSeatNumView r0) {
        return r0.f;
    }

    public static final /* synthetic */ int Y(SetSeatNumView r0) {
        return r0.d;
    }

    public static final /* synthetic */ List Z(SetSeatNumView r0) {
        return r0.i;
    }

    private static final void b0(SetSeatNumView r0, Boolean r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.b.b();
    }

    private final void c0() {
        ListAllRoomLvCfgReq r0 = new ListAllRoomLvCfgReq.Builder().build();
        com.yy.hiyo.proto.r.o().M(r0, new d(this));
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @KvoMethodAnnotation(name = RemoteMessageConst.DATA, sourceClass = CurrentSelectItem.class, thread = 1)
    public final void onSelectItemChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "kvoEventIntent");
        YYTextView r0 = this.g.b;
        if (r2.o() == null) goto L5;
        boolean r3 = true;
    L6:
        r0.setEnabled(r3);
        return;
    L5:
        r3 = false;
        goto L6
    }
}
