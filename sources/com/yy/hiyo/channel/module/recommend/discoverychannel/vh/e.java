package com.yy.hiyo.channel.module.recommend.discoverychannel.vh;

import android.graphics.drawable.Drawable;
import android.os.Message;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.load.DataSource;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.util.u;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.e0;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.bean.o;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.module.recommend.base.bean.DiscoveryChannelData;
import com.yy.hiyo.channel.module.recommend.base.n;
import com.yy.weight.image.RoundImageView;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class e extends BaseVH<com.yy.appbase.recommend.bean.c> {

    @NotNull
    public static final a o = null;

    @NotNull
    private final RecommendType d;

    @NotNull
    private RoundImageView f;

    @NotNull
    private YYTextView g;

    @NotNull
    private YYTextView h;

    @NotNull
    private YYTextView i;

    @NotNull
    private YYTextView j;

    @NotNull
    private YYTextView k;

    @NotNull
    private YYTextView l;

    @NotNull
    private final n m;

    @NotNull
    private final com.yy.base.event.kvo.helper.a n;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.discoverychannel.vh.e$a$a, reason: collision with other inner class name */
        public static final class C1433a extends BaseItemBinder<com.yy.appbase.recommend.bean.c, e> {
            final /* synthetic */ RecommendType b;

            C1433a(RecommendType r1) {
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
            protected e q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.item_discovery_recommend_channel, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                return new e(r5, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.appbase.recommend.bean.c, e> a(@NotNull RecommendType r2) {
            Intrinsics.checkNotNullParameter(r2, "type");
            return new C1433a(r2);
        }
    }

    public static final class b implements com.hiyo.hgimage.api.g {
        final /* synthetic */ e a;

        b(e r1) {
            this.a = r1;
        }

        public void a(@Nullable Drawable r1, boolean r2, @Nullable DataSource r3) {
            if (u.j(e.A(this.a)) == false) goto L5;
            return;
        L5:
            e.A(this.a).setBackground(r1);
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Object r1, boolean r2, DataSource r3) {
            a((Drawable) r1, r2, r3);
        }
    }

    public static final class c implements y.a {
        final /* synthetic */ e a;

        c(e r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.y.a
        public void a(long r2, @Nullable String r4) {
            e.B(this.a, r2, r4);
        }

        @Override // com.yy.hiyo.channel.base.service.y.a
        public void onError() {
        }
    }

    static {
        o = new a(null);
    }

    public e(@NotNull View r3, @NotNull RecommendType r4) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        Intrinsics.checkNotNullParameter(r4, "recommendType");
        super(r3, null, 2, null);
        this.d = r4;
        View r5 = r3.findViewById(R.id.channelAvatarIv);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.id.channelAvatarIv)");
        this.f = (RoundImageView) r5;
        View r6 = r3.findViewById(R.id.joinTv);
        Intrinsics.checkNotNullExpressionValue(r6, "itemView.findViewById(R.id.joinTv)");
        this.g = (YYTextView) r6;
        View r7 = r3.findViewById(R.id.channelNameTv);
        Intrinsics.checkNotNullExpressionValue(r7, "itemView.findViewById(R.id.channelNameTv)");
        this.h = (YYTextView) r7;
        View r8 = r3.findViewById(R.id.channelLevelTv);
        Intrinsics.checkNotNullExpressionValue(r8, "itemView.findViewById(R.id.channelLevelTv)");
        this.i = (YYTextView) r8;
        View r9 = r3.findViewById(R.id.channelMemberNumTv);
        Intrinsics.checkNotNullExpressionValue(r9, "itemView.findViewById(R.id.channelMemberNumTv)");
        this.j = (YYTextView) r9;
        View r10 = r3.findViewById(R.id.channelLabelTv);
        Intrinsics.checkNotNullExpressionValue(r10, "itemView.findViewById(R.id.channelLabelTv)");
        this.k = (YYTextView) r10;
        View r11 = r3.findViewById(R.id.summaryTv);
        Intrinsics.checkNotNullExpressionValue(r11, "itemView.findViewById(R.id.summaryTv)");
        this.l = (YYTextView) r11;
        com.hgrouter.service.b r12 = ServiceManagerProxy.getService(n.class);
        Intrinsics.checkNotNullExpressionValue(r12, "getService(IDiscoverChannelService::class.java)");
        this.m = (n) r12;
        this.n = new com.yy.base.event.kvo.helper.a(this);
        r3.setOnClickListener(new com.yy.hiyo.channel.module.recommend.discoverychannel.vh.c(this));
        this.g.setOnClickListener(new d(this));
    }

    public static final /* synthetic */ YYTextView A(e r0) {
        return r0.i;
    }

    public static final /* synthetic */ void B(e r0, long r1, String r3) {
        r0.F(r1, r3);
    }

    private final void C(String r7, boolean r8) {
        EnterParam.b r9 = EnterParam.of(r7);
        r9.Z(0);
        EnterParam r10 = r9.V();
        FirstEntType r1 = FirstEntType.FIND_CHANNEL;
        String r4 = "1";
        if (this.d != RecommendType.Find) goto L5;
        String r2 = "1";
    L6:
        if (r8 == false) goto L8;
        r4 = "2";
    L8:
        r10.entryInfo = new EntryInfo(r1, r2, r4);
        r10.joinChannel = r8;
        r10.joinMemberFrom = "79";
        Message r11 = Message.obtain();
        r11.what = com.yy.appbase.a.d.f;
        r11.obj = r10;
        v.r().v(r11);
        return;
    L5:
        r2 = "2";
        goto L6
    }

    private final void D() {
        this.n.d(this.m.a());
    }

    private final void E() {
        this.n.a();
    }

    private final void F(long r5, String r7) {
        if (u.j(this.i) == false) goto L6;
        return;
    L6:
        if (r5 >= 0) goto L8;
    L10:
        this.i.setVisibility(8);
        return;
    L8:
        if (TextUtils.isEmpty(r7) == true) goto L10;
        this.i.setVisibility(0);
        this.i.setText(x0.l(R.string.tips_channel_level, new Object[]{String.valueOf(r5)}));
        com.yy.base.imageloader.g.a0(this.itemView.getContext(), r7, new b(this));
    }

    private final void H() {
        Iterator<com.yy.hiyo.channel.module.recommend.base.bean.c> r0 = this.m.a().getLabelList().iterator();
    L3:
        int r2 = 0;
        if (r0.hasNext() == false) goto L8;
        com.yy.hiyo.channel.module.recommend.base.bean.c r1 = r0.next();
        if (r1.a() != getData().getActiveLabel()) goto L3;
        this.k.setText(r1.b());
        boolean r3 = true;
    L9:
        YYTextView r4 = this.k;
        if (r3 == true) goto L13;
        r2 = 8;
    L13:
        r4.setVisibility(r2);
        return;
    L8:
        r3 = false;
        goto L9
    }

    public static /* synthetic */ void w(e r0, View r1) {
        y(r0, r1);
    }

    public static /* synthetic */ void x(e r0, View r1) {
        z(r0, r1);
    }

    private static final void y(e r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.C(r2.getData().getId(), false);
        com.yy.hiyo.channel.module.recommend.discoverychannel.c r4 = com.yy.hiyo.channel.module.recommend.discoverychannel.c.a;
        String r0 = r2.getData().getId();
        if (r2.d != RecommendType.Find) goto L5;
        String r5 = "1";
    L6:
        r4.c(r0, r5);
        return;
    L5:
        r5 = "2";
        goto L6
    }

    private static final void z(e r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.C(r2.getData().getId(), true);
        com.yy.hiyo.channel.module.recommend.discoverychannel.c r4 = com.yy.hiyo.channel.module.recommend.discoverychannel.c.a;
        String r0 = r2.getData().getId();
        if (r2.d != RecommendType.Find) goto L5;
        String r5 = "1";
    L6:
        r4.b(r0, r5);
        return;
    L5:
        r5 = "2";
        goto L6
    }

    public void G(@NotNull com.yy.appbase.recommend.bean.c r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        super.setData(r8);
        com.yy.base.imageloader.g.C(this.f, r8.getChannelAvatar(), 50, 50);
        this.j.setText(String.valueOf(r8.getCmemberJoined()));
        this.h.setText(r8.getName());
        YYTextView r0 = this.g;
        RecommendType r1 = this.d;
        RecommendType r2 = RecommendType.Find;
        if (r1 == r2) goto L5;
    L7:
        int r3 = 4;
    L8:
        r0.setVisibility(r3);
        YYTextView r4 = this.l;
        if (TextUtils.isEmpty(r8.getBrief()) == false) goto L11;
        int r5 = 8;
    L12:
        r4.setVisibility(r5);
        this.l.setText(r8.getBrief());
        if (e0.i() == false) goto L16;
        this.l.setGravity(5);
    L16:
        if (r8.getChannelLevel() < 0) goto L29;
        j r6 = ((l) ServiceManagerProxy.getService(l.class)).tm(r8.getId());
        if (r6 == null) goto L22;
        y r7 = r6.x();
        if (r7 == null) goto L22;
        o r9 = r7.A0();
    L23:
        if (r9 != null) goto L28;
        if (r6 == null) goto L29;
        y r10 = r6.x();
        if (r10 == null) goto L29;
        r10.ta(new c(this));
        goto L29
    L28:
        F(r9.b(), r9.a());
    L22:
        r9 = null;
    L29:
        H();
        m.l("RecommendChannelVH", "data:" + r8, new Object[0]);
        com.yy.hiyo.channel.module.recommend.discoverychannel.c r11 = com.yy.hiyo.channel.module.recommend.discoverychannel.c.a;
        String r12 = r8.getId();
        if (this.d != r2) goto L32;
        String r13 = "1";
    L33:
        r11.d(r12, r13);
        return;
    L32:
        r13 = "2";
        goto L33
    L11:
        r5 = 0;
        goto L12
    L5:
        if (r8.isJoined() == true) goto L7;
        r3 = 0;
        goto L8
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewHide() {
        super.onViewHide();
        E();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewShow() {
        super.onViewShow();
        D();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        G((com.yy.appbase.recommend.bean.c) r1);
    }

    @KvoMethodAnnotation(name = "kvo_label_list", sourceClass = DiscoveryChannelData.class)
    public final void updateLabel(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        if (r3.i() == false) goto L5;
        return;
    L5:
        m.l("RecommendChannelVH", "kvo set label list " + getData().getName(), new Object[0]);
        H();
    }
}
