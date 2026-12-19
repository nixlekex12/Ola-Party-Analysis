package com.yy.hiyo.im.session.ui.window.chattab.page.channel;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Message;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.f1;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.im.session.base.data.ChatPageModuleData;
import com.yy.hiyo.im.session.base.data.PartyResResultBean;
import com.yy.hiyo.im.session.base.data.WhiteBlackBean;
import com.yy.hiyo.im.session.base.view.PartySource;
import com.yy.hiyo.mvp.base.PageMvpContext;
import java.util.ArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.mgr.ShowInfo;
import net.ihago.channel.srv.share.ShareStatus;
import net.ihago.channel.srv.share.Status;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class ImChannelPartyViewB implements com.yy.hiyo.im.session.base.view.a {

    @NotNull
    private final PageMvpContext a;

    @NotNull
    private final String b;

    @NotNull
    private final PartySource c;
    private final boolean d;
    private YYRecyclerView e;
    private SmartRefreshLayout f;
    private CreatePartyGroupView g;
    private YYSvgaImageView h;

    @Nullable
    private com.opensource.svgaplayer.z i;

    @Nullable
    private YYView j;

    @Nullable
    private me.drakeet.multitype.f k;
    private boolean l;

    @NotNull
    private final com.yy.base.event.kvo.helper.a m;
    private boolean n;
    private boolean o;

    @NotNull
    private final kotlin.j p;

    public static final class a {
        public a() {
        }
    }

    public final class b extends BaseItemBinder.ViewHolder<a> {
        final /* synthetic */ ImChannelPartyViewB b;

        public b(@NotNull ImChannelPartyViewB r2, View r3) {
            Intrinsics.checkNotNullParameter(r3, "itemView");
            this.b = r2;
            super(r3);
        }
    }

    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[PartySource.values().length];
            r0[PartySource.IM.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r0[PartySource.VOICE_ROOM.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r0[PartySource.CHANNEL.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            a = r0;
        }
    }

    public static final class d extends BaseItemBinder<a, b> {
        final /* synthetic */ ImChannelPartyViewB b;

        d(ImChannelPartyViewB r1) {
            this.b = r1;
        }

        public static /* synthetic */ void q(ImChannelPartyViewB r0, View r1) {
            s(r0, r1);
        }

        private static final void s(ImChannelPartyViewB r0, View r1) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            ImChannelPartyViewB.m(r0);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return r(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return r(r1, r2);
        }

        @NotNull
        protected b r(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
            Intrinsics.checkNotNullParameter(r4, "inflater");
            Intrinsics.checkNotNullParameter(r5, "parent");
            ImChannelPartyViewB r6 = this.b;
            Context r7 = r5.getContext();
            Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
            CreatePartyLongView r0 = new CreatePartyLongView(r7);
            final ImChannelPartyViewB r8 = this.b;
            r0.setOnClickListener(new v(r8));
            r0.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            return new b(r6, r0);
        }
    }

    public static final class e extends RecyclerView.l {
        e() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            r2.set(0, 0, 0, w0.d(10.0f));
        }
    }

    public static final class f implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ ImChannelPartyViewB a;

        f(ImChannelPartyViewB r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable com.opensource.svgaplayer.z r4) {
            ImChannelPartyViewB.r(this.a, r4);
            SVGADynamicEntity r5 = new SVGADynamicEntity();
            com.opensource.svgaplayer.z r1 = ImChannelPartyViewB.n(this.a);
            Intrinsics.e(r1);
            com.opensource.svgaplayer.h r0 = new com.opensource.svgaplayer.h(r1, r5);
            YYSvgaImageView r6 = ImChannelPartyViewB.o(this.a);
            YYSvgaImageView r2 = null;
            if (r6 != null) goto L5;
            Intrinsics.x("partySvga");
            r6 = null;
        L5:
            r6.setImageDrawable(r0);
            YYSvgaImageView r7 = ImChannelPartyViewB.o(this.a);
            if (r7 != null) goto L8;
            Intrinsics.x("partySvga");
        L9:
            r2.A();
            return;
        L8:
            r2 = r7;
            goto L9
        }
    }

    public ImChannelPartyViewB(@NotNull PageMvpContext r2, @NotNull String r3, @NotNull PartySource r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        Intrinsics.checkNotNullParameter(r3, "cid");
        Intrinsics.checkNotNullParameter(r4, "source");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.m = new com.yy.base.event.kvo.helper.a(this);
        this.p = kotlin.k.b(ImChannelPartyViewB$channelPageService$2.INSTANCE);
    }

    private final void B() {
        z().yk(this.b, false);
    }

    private final boolean D() {
        if (z().km(this.b).getPermission() != 2) goto L5;
        return true;
    L5:
        com.yy.hiyo.channel.base.service.j r0 = y();
        if (r0 == null) goto L12;
        d1 r1 = r0.t3();
        if (r1 == null) goto L12;
        if (r1.O(com.yy.appbase.account.b.n()) != true) goto L12;
        boolean r2 = true;
    L13:
        if (r2 == false) goto L15;
        return true;
    L15:
        com.yy.hiyo.channel.base.service.j r3 = y();
        if (r3 == null) goto L22;
        d1 r4 = r3.t3();
        if (r4 == null) goto L22;
        if (r4.d4() != 5) goto L22;
        boolean r5 = true;
    L23:
        if (r5 == false) goto L38;
        com.yy.hiyo.channel.base.service.j r6 = y();
        if (r6 == null) goto L35;
        com.yy.hiyo.channel.base.service.y r7 = r6.x();
        if (r7 == null) goto L35;
        ChannelDetailInfo r8 = r7.a1();
        if (r8 == null) goto L35;
        ChannelInfo r9 = r8.baseInfo;
        if (r9 == null) goto L35;
        if (r9.channelShowPermit != 1) goto L35;
        boolean r10 = true;
    L36:
        if (r10 == false) goto L38;
        return true;
    L35:
        r10 = false;
    L38:
        return false;
    L22:
        r5 = false;
    L12:
        r2 = false;
        goto L13
    }

    private final void E() {
        CreatePartyGroupView r0 = this.g;
        SmartRefreshLayout r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("emptyCreateParty");
        r0 = null;
    L5:
        r0.setClickCreateListener(new k(this));
        SmartRefreshLayout r2 = this.f;
        if (r2 != null) goto L8;
        Intrinsics.x("ly_refresh");
        r2 = null;
    L8:
        r2.R(new l(this));
        SmartRefreshLayout r3 = this.f;
        if (r3 != null) goto L11;
        Intrinsics.x("ly_refresh");
    L12:
        r1.L(false);
        return;
    L11:
        r1 = r3;
        goto L12
    }

    private static final void F(ImChannelPartyViewB r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.w();
    }

    private static final void G(ImChannelPartyViewB r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.z().yk(r1.b, true);
    }

    private final void H() {
        z().ia(this.a);
        me.drakeet.multitype.f r0 = new me.drakeet.multitype.f();
        this.k = r0;
        r0.w(f1.class, new ImChannelPartyViewB$initPartyListView$1(this));
        me.drakeet.multitype.f r1 = this.k;
        if (r1 == null) goto L5;
        r1.w(a.class, new d(this));
    L5:
        YYRecyclerView r2 = this.e;
        YYRecyclerView r3 = null;
        if (r2 != null) goto L8;
        Intrinsics.x("partyListRv");
        r2 = null;
    L8:
        r2.setLayoutManager(new LinearLayoutManager(this.a.getContext(), 1, false));
        YYRecyclerView r4 = this.e;
        if (r4 != null) goto L11;
        Intrinsics.x("partyListRv");
        r4 = null;
    L11:
        r4.addItemDecoration(new e());
        YYRecyclerView r5 = this.e;
        if (r5 != null) goto L14;
        Intrinsics.x("partyListRv");
    L15:
        r3.setAdapter(this.k);
        U();
        return;
    L14:
        r3 = r5;
        goto L15
    }

    private final void I() {
        DyResLoader r0 = DyResLoader.a;
        YYSvgaImageView r1 = this.h;
        if (r1 != null) goto L5;
        Intrinsics.x("partySvga");
        r1 = null;
    L5:
        com.yy.hiyo.dyres.inner.d r2 = com.yy.hiyo.im.session.f.b;
        Intrinsics.checkNotNullExpressionValue(r2, "im_channel_has_party");
        r0.l(r1, r2, new f(this), false);
    }

    private final void J(f1 r6) {
        boolean r1 = false;
        com.yy.base.logger.m.l("ImChannelPartyViewB", "openRoom cid:" + r6.a().getChannelId(), new Object[0]);
        PartySource r0 = this.c;
        if (r0 != PartySource.CHANNEL) goto L6;
        EntryInfo r2 = new EntryInfo(FirstEntType.INSIDE_CHANNEL, "2", "1");
    L9:
        EnterParam r3 = EnterParam.of(r6.a().getChannelId()).Z(45).a0(r2).V();
        ShareStatus r7 = r6.g();
        Boolean r4 = null;
        if (r7 == null) goto L12;
        Integer r8 = r7.status;
    L13:
        if (r8 != null) goto L15;
        int r9 = Status.S_NONE.getValue();
    L17:
        if (r9 != Status.S_PAUSE.getValue()) goto L19;
    L20:
        r1 = true;
    L21:
        r3.setExtra("key_if_screen", Boolean.valueOf(r1));
        Message r10 = Message.obtain();
        r10.what = com.yy.appbase.a.d.f;
        r10.obj = r3;
        com.yy.framework.core.v.r().v(r10);
        com.yy.hiyo.channel.base.service.j r11 = y();
        if (r11 == null) goto L31;
        com.yy.hiyo.channel.base.service.y r12 = r11.x();
        if (r12 == null) goto L31;
        ChannelDetailInfo r13 = r12.a1();
        if (r13 == null) goto L31;
        ChannelInfo r14 = r13.baseInfo;
        if (r14 == null) goto L31;
        r4 = Boolean.valueOf(r14.isFamily());
    L31:
        if (com.yy.appbase.extension.a.a(r4) == false) goto L34;
        com.yy.yylite.commonbase.hiido.a.o().d("60133114").p("function_id", "family_subchannel_click");
        return;
    L34:
        return;
    L19:
        if (r9 != Status.S_SHARING.getValue()) goto L21;
    L15:
        r9 = r8.intValue();
        goto L17
    L12:
        r8 = null;
        goto L13
    L6:
        if (r0 != PartySource.VOICE_ROOM) goto L8;
        r2 = new EntryInfo(FirstEntType.INSIDE_CHANNEL, "2", "2");
        goto L9
    L8:
        r2 = new EntryInfo(FirstEntType.IM, "4", "3");
        goto L9
    }

    private final void K(final f1 r7) {
        com.yy.hiyo.channel.base.service.j r0 = y();
        boolean r1 = false;
        if (r0 == null) goto L9;
        d1 r2 = r0.t3();
        if (r2 == null) goto L9;
        if (r2.O(com.yy.appbase.account.b.n()) != true) goto L9;
        boolean r3 = true;
    L10:
        if (r3 == false) goto L65;
        ArrayList r4 = new ArrayList();
        if (r7.j() == false) goto L14;
        com.yy.framework.core.ui.dialog.popmenu.a r5 = new com.yy.framework.core.ui.dialog.popmenu.a(x0.k(R.string.title_channel_room_cancel_sticky_to_top), new m(this, r7));
    L15:
        r4.add(r5);
        new com.yy.framework.core.ui.dialog.frame.h(this.a.getContext()).t(com.yy.framework.core.ui.dialog.frame.g.c1, r4, true, true);
        com.yy.yylite.commonbase.hiido.a r8 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "party_top_pop_show");
        com.yy.hiyo.channel.base.service.j r6 = y();
        String r9 = null;
        if (r6 == null) goto L24;
        com.yy.hiyo.channel.base.service.y r10 = r6.x();
        if (r10 == null) goto L24;
        ChannelDetailInfo r11 = r10.a1();
        if (r11 == null) goto L24;
        ChannelInfo r12 = r11.baseInfo;
        if (r12 == null) goto L24;
        String r13 = r12.getChannelId();
    L25:
        com.yy.yylite.commonbase.hiido.a r14 = r8.p("room_id", r13);
        com.yy.hiyo.channel.base.service.j r15 = y();
        if (r15 == null) goto L30;
        d1 r16 = r15.t3();
        if (r16 == null) goto L30;
        r9 = Integer.valueOf(r16.d4()).toString();
    L30:
        com.yy.yylite.commonbase.hiido.a r17 = r14.p("user_role", r9);
        int r18 = c.a[this.c.ordinal()];
        if (r18 != 1) goto L33;
        String r19 = "0";
    L63:
        com.yy.yylite.commonbase.hiido.a r20 = r17.p("party_top_pop_source", r19);
        Intrinsics.checkNotNullExpressionValue(r20, "obtain()\n               …      }\n                )");
        com.yy.appbase.extensions.e.b(r20);
        return;
    L33:
        if (r18 != 2) goto L35;
        com.yy.hiyo.channel.base.service.j r21 = y();
        if (r21 == null) goto L48;
        com.yy.hiyo.channel.base.service.plugin.a r22 = r21.R2();
        if (r22 == null) goto L48;
        ChannelPluginData r23 = r22.yf();
        if (r23 == null) goto L48;
        if (r23.isVideoMode() != true) goto L48;
        boolean r24 = true;
    L49:
        if (r24 == false) goto L61;
        com.yy.hiyo.channel.base.service.j r25 = y();
        if (r25 == null) goto L59;
        com.yy.hiyo.channel.base.service.plugin.a r26 = r25.R2();
        if (r26 == null) goto L59;
        ChannelPluginData r27 = r26.yf();
        if (r27 == null) goto L59;
        if (r27.mode != 14) goto L59;
        r1 = true;
    L59:
        if (r1 == false) goto L61;
        r19 = "3";
    L61:
        r19 = "2";
    L48:
        r24 = false;
        goto L49
    L35:
        if (r18 != 3) goto L38;
        r19 = "1";
        goto L63
    L38:
        throw new NoWhenBranchMatchedException();
    L24:
        r13 = null;
        goto L25
    L14:
        r5 = new com.yy.framework.core.ui.dialog.popmenu.a(x0.k(R.string.title_channel_room_sticky_to_top), new n(this, r7));
        goto L15
    L65:
        return;
    L9:
        r3 = false;
        goto L10
    }

    private static final void L(ImChannelPartyViewB r3, f1 r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$bean");
        r3.s(r4);
        com.yy.yylite.commonbase.hiido.a r5 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "party_top_pop_box");
        com.yy.hiyo.channel.base.service.j r0 = r3.y();
        String r1 = null;
        if (r0 == null) goto L11;
        com.yy.hiyo.channel.base.service.y r2 = r0.x();
        if (r2 == null) goto L11;
        ChannelDetailInfo r6 = r2.a1();
        if (r6 == null) goto L11;
        ChannelInfo r7 = r6.baseInfo;
        if (r7 == null) goto L11;
        String r8 = r7.getChannelId();
    L12:
        com.yy.yylite.commonbase.hiido.a r9 = r5.p("room_id", r8);
        com.yy.hiyo.channel.base.service.j r10 = r3.y();
        if (r10 == null) goto L17;
        d1 r11 = r10.t3();
        if (r11 == null) goto L17;
        r1 = Integer.valueOf(r11.d4()).toString();
    L17:
        com.yy.yylite.commonbase.hiido.a r12 = r9.p("user_role", r1);
        int r13 = c.a[r3.c.ordinal()];
        boolean r14 = true;
        if (r13 != 1) goto L20;
        String r15 = "0";
    L51:
        com.yy.yylite.commonbase.hiido.a r16 = r12.p("party_top_pop_source", r15);
        Intrinsics.checkNotNullExpressionValue(r16, "obtain()\n               …                        )");
        com.yy.appbase.extensions.e.b(r16);
        return;
    L20:
        if (r13 != 2) goto L22;
        com.yy.hiyo.channel.base.service.j r17 = r3.y();
        if (r17 == null) goto L35;
        com.yy.hiyo.channel.base.service.plugin.a r18 = r17.R2();
        if (r18 == null) goto L35;
        ChannelPluginData r19 = r18.yf();
        if (r19 == null) goto L35;
        if (r19.isVideoMode() != true) goto L35;
        boolean r20 = true;
    L36:
        if (r20 == false) goto L49;
        com.yy.hiyo.channel.base.service.j r21 = r3.y();
        if (r21 == null) goto L46;
        com.yy.hiyo.channel.base.service.plugin.a r22 = r21.R2();
        if (r22 == null) goto L46;
        ChannelPluginData r23 = r22.yf();
        if (r23 == null) goto L46;
        if (r23.mode != 14) goto L46;
    L47:
        if (r14 == false) goto L49;
        r15 = "3";
    L46:
        r14 = false;
    L49:
        r15 = "2";
    L35:
        r20 = false;
        goto L36
    L22:
        if (r13 != 3) goto L25;
        r15 = "1";
        goto L51
    L25:
        throw new NoWhenBranchMatchedException();
    L11:
        r8 = null;
        goto L12
    }

    private static final void M(ImChannelPartyViewB r3, f1 r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$bean");
        r3.O(r4);
        com.yy.yylite.commonbase.hiido.a r5 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "party_top_pop_box");
        com.yy.hiyo.channel.base.service.j r0 = r3.y();
        String r1 = null;
        if (r0 == null) goto L11;
        com.yy.hiyo.channel.base.service.y r2 = r0.x();
        if (r2 == null) goto L11;
        ChannelDetailInfo r6 = r2.a1();
        if (r6 == null) goto L11;
        ChannelInfo r7 = r6.baseInfo;
        if (r7 == null) goto L11;
        String r8 = r7.getChannelId();
    L12:
        com.yy.yylite.commonbase.hiido.a r9 = r5.p("room_id", r8);
        com.yy.hiyo.channel.base.service.j r10 = r3.y();
        if (r10 == null) goto L17;
        d1 r11 = r10.t3();
        if (r11 == null) goto L17;
        r1 = Integer.valueOf(r11.d4()).toString();
    L17:
        com.yy.yylite.commonbase.hiido.a r12 = r9.p("user_role", r1);
        int r13 = c.a[r3.c.ordinal()];
        boolean r14 = true;
        if (r13 != 1) goto L20;
        String r15 = "0";
    L51:
        com.yy.yylite.commonbase.hiido.a r16 = r12.p("party_top_pop_source", r15);
        Intrinsics.checkNotNullExpressionValue(r16, "obtain()\n               …                        )");
        com.yy.appbase.extensions.e.b(r16);
        return;
    L20:
        if (r13 != 2) goto L22;
        com.yy.hiyo.channel.base.service.j r17 = r3.y();
        if (r17 == null) goto L35;
        com.yy.hiyo.channel.base.service.plugin.a r18 = r17.R2();
        if (r18 == null) goto L35;
        ChannelPluginData r19 = r18.yf();
        if (r19 == null) goto L35;
        if (r19.isVideoMode() != true) goto L35;
        boolean r20 = true;
    L36:
        if (r20 == false) goto L49;
        com.yy.hiyo.channel.base.service.j r21 = r3.y();
        if (r21 == null) goto L46;
        com.yy.hiyo.channel.base.service.plugin.a r22 = r21.R2();
        if (r22 == null) goto L46;
        ChannelPluginData r23 = r22.yf();
        if (r23 == null) goto L46;
        if (r23.mode != 14) goto L46;
    L47:
        if (r14 == false) goto L49;
        r15 = "3";
    L46:
        r14 = false;
    L49:
        r15 = "2";
    L35:
        r20 = false;
        goto L36
    L22:
        if (r13 != 3) goto L25;
        r15 = "1";
        goto L51
    L25:
        throw new NoWhenBranchMatchedException();
    L11:
        r8 = null;
        goto L12
    }

    private final void N() {
        YYSvgaImageView r0 = this.h;
        YYSvgaImageView r1 = null;
        if (r0 != null) goto L6;
        Intrinsics.x("partySvga");
        r0 = null;
    L6:
        if (r0.m() == false) goto L12;
        YYSvgaImageView r2 = this.h;
        if (r2 != null) goto L10;
        Intrinsics.x("partySvga");
        r2 = null;
    L10:
        r2.I();
    L12:
        if (this.i != null) goto L18;
        YYSvgaImageView r3 = this.h;
        if (r3 != null) goto L16;
        Intrinsics.x("partySvga");
    L17:
        r1.setBackground(x0.e(R.drawable.icon_im_channel_empty_party));
        return;
    L16:
        r1 = r3;
        goto L17
    L18:
        SVGADynamicEntity r4 = new SVGADynamicEntity();
        Bitmap r5 = com.yy.weight.image.a.c(x0.e(R.drawable.icon_im_channel_empty_party));
        Intrinsics.checkNotNullExpressionValue(r5, "drawableToBitmap(\n      …      )\n                )");
        r4.n(r5, "img_512");
        com.opensource.svgaplayer.z r6 = this.i;
        Intrinsics.e(r6);
        com.opensource.svgaplayer.h r7 = new com.opensource.svgaplayer.h(r6, r4);
        YYSvgaImageView r8 = this.h;
        if (r8 != null) goto L21;
        Intrinsics.x("partySvga");
    L22:
        r1.setImageDrawable(r7);
        return;
    L21:
        r1 = r8;
        goto L22
    }

    private final void O(final f1 r4) {
        com.yy.base.logger.m.l("ImChannelPartyViewB", "stickOnTop " + r4.a().getChannelId(), new Object[0]);
        com.yy.base.taskexecutor.job.a r0 = com.yy.base.taskexecutor.job.a.e(ServiceManagerProxy.c());
        Intrinsics.checkNotNullExpressionValue(r0, "just(ServiceManagerProxy.getInstance())");
        com.yy.base.taskexecutor.job.d.c(com.yy.base.taskexecutor.job.d.c(r0, ImChannelPartyViewB$stickOnTop$1.INSTANCE), new ImChannelPartyViewB$stickOnTop$2(r4)).f(new r(this)).h(new s(), new t());
    }

    private static final Unit P(ImChannelPartyViewB r0, Unit r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.B();
        return Unit.a;
    }

    private static final void Q(Unit r2) {
        com.yy.base.logger.m.l("ImChannelPartyViewB", "im sticky on top success", new Object[0]);
    }

    private static final void R(Throwable r2) {
        com.yy.base.logger.m.l("ImChannelPartyViewB", "im sticky on top error " + r2, new Object[0]);
    }

    private final void S() {
        if (z().a().getChannelPartyList().size() > 0) goto L5;
        boolean r0 = true;
    L6:
        T(r0);
        return;
    L5:
        r0 = false;
        goto L6
    }

    private final void T(boolean r8) {
        boolean r0 = z().a().getHasRequestPartyListMark();
        boolean r1 = D();
        boolean r2 = z().t8();
        boolean r4 = false;
        com.yy.base.logger.m.l("ImChannelPartyViewB", "updateCreateJoinBtnStatus empty:" + r8 + " hasPermission:" + r1 + " limit:" + r2, new Object[0]);
        CreatePartyGroupView r3 = this.g;
        CreatePartyGroupView r5 = null;
        if (r3 != null) goto L5;
        Intrinsics.x("emptyCreateParty");
        r3 = null;
    L5:
        if (r8 == false) goto L8;
        if (r0 == false) goto L8;
        int r6 = 0;
    L9:
        r3.setVisibility(r6);
        CreatePartyGroupView r7 = this.g;
        if (r7 != null) goto L12;
        Intrinsics.x("emptyCreateParty");
    L14:
        if (r1 == false) goto L17;
        if (r2 == true) goto L17;
        boolean r9 = true;
    L18:
        r5.hc(r9);
        if (r8 == true) goto L24;
        if (r1 == false) goto L24;
        if (r2 == true) goto L24;
        r4 = true;
    L24:
        if (r4 == this.o) goto L27;
        this.o = r4;
        U();
        return;
    L27:
        return;
    L17:
        r9 = false;
        goto L18
    L12:
        r5 = r7;
    L8:
        r6 = 8;
        goto L9
    }

    private final void U() {
        ArrayList r0 = new ArrayList();
        r0.addAll(z().a().getChannelPartyList());
        if (this.o == false) goto L5;
        r0.add(new a());
    L5:
        me.drakeet.multitype.f r1 = this.k;
        if (r1 == null) goto L9;
        r1.y(r0);
    L9:
        me.drakeet.multitype.f r2 = this.k;
        if (r2 == null) goto L12;
        r2.notifyDataSetChanged();
    L12:
        View r3 = null;
        if (z().a().getChannelPartyList().size() <= 0) goto L32;
        YYRecyclerView r4 = this.e;
        if (r4 != null) goto L18;
        Intrinsics.x("partyListRv");
        r4 = null;
    L18:
        if (r4.getVisibility() != 0) goto L20;
    L26:
        YYRecyclerView r5 = this.e;
        if (r5 != null) goto L29;
        Intrinsics.x("partyListRv");
    L30:
        r3.setVisibility(0);
    L31:
        I();
        return;
    L29:
        r3 = r5;
        goto L30
    L20:
        if (this.l == true) goto L26;
        YYRecyclerView r6 = this.e;
        if (r6 != null) goto L24;
        Intrinsics.x("partyListRv");
    L25:
        r3.setVisibility(0);
        x();
        goto L31
    L24:
        r3 = r6;
        goto L25
    L32:
        YYSvgaImageView r7 = this.h;
        if (r7 != null) goto L35;
        Intrinsics.x("partySvga");
    L36:
        r3.setBackground(x0.e(R.drawable.icon_im_channel_empty_party));
        return;
    L35:
        r3 = r7;
        goto L36
    }

    public static /* synthetic */ void c(ImChannelPartyViewB r0, f1 r1) {
        L(r0, r1);
    }

    public static /* synthetic */ void d(ImChannelPartyViewB r0, com.scwang.smartrefresh.layout.api.i r1) {
        G(r0, r1);
    }

    public static /* synthetic */ void e(ImChannelPartyViewB r0, f1 r1) {
        M(r0, r1);
    }

    public static /* synthetic */ Unit f(ImChannelPartyViewB r0, Unit r1) {
        return P(r0, r1);
    }

    public static /* synthetic */ Unit g(ImChannelPartyViewB r0, Unit r1) {
        return t(r0, r1);
    }

    public static /* synthetic */ void h(ImChannelPartyViewB r0, View r1) {
        F(r0, r1);
    }

    public static /* synthetic */ void i(Unit r0) {
        u(r0);
    }

    public static /* synthetic */ void j(Throwable r0) {
        R(r0);
    }

    public static /* synthetic */ void k(Throwable r0) {
        v(r0);
    }

    public static /* synthetic */ void l(Unit r0) {
        Q(r0);
    }

    public static final /* synthetic */ void m(ImChannelPartyViewB r0) {
        r0.w();
    }

    public static final /* synthetic */ com.opensource.svgaplayer.z n(ImChannelPartyViewB r0) {
        return r0.i;
    }

    public static final /* synthetic */ YYSvgaImageView o(ImChannelPartyViewB r0) {
        return r0.h;
    }

    public static final /* synthetic */ void p(ImChannelPartyViewB r0, f1 r1) {
        r0.J(r1);
    }

    public static final /* synthetic */ void q(ImChannelPartyViewB r0, f1 r1) {
        r0.K(r1);
    }

    public static final /* synthetic */ void r(ImChannelPartyViewB r0, com.opensource.svgaplayer.z r1) {
        r0.i = r1;
    }

    private final void s(final f1 r4) {
        com.yy.base.logger.m.l("ImChannelPartyViewB", "cancelStickOnTop " + r4.a().getChannelId(), new Object[0]);
        com.yy.base.taskexecutor.job.a r0 = com.yy.base.taskexecutor.job.a.e(ServiceManagerProxy.c());
        Intrinsics.checkNotNullExpressionValue(r0, "just(ServiceManagerProxy.getInstance())");
        com.yy.base.taskexecutor.job.d.c(com.yy.base.taskexecutor.job.d.c(r0, ImChannelPartyViewB$cancelStickOnTop$1.INSTANCE), new ImChannelPartyViewB$cancelStickOnTop$2(r4)).f(new o(this)).h(new p(), new q());
    }

    private static final Unit t(ImChannelPartyViewB r0, Unit r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.B();
        return Unit.a;
    }

    private static final void u(Unit r2) {
        com.yy.base.logger.m.l("ImChannelPartyViewB", "im cancel sticky on top success", new Object[0]);
    }

    private static final void v(Throwable r2) {
        com.yy.base.logger.m.l("ImChannelPartyViewB", "im cancel sticky on top error " + r2, new Object[0]);
    }

    private final void w() {
        com.yy.base.logger.m.l("ImChannelPage", "createRoom cid:" + this.b, new Object[0]);
        ShowInfo r0 = new ShowInfo.Builder().channel_cid(this.b).show_type(2).build();
        if (com.yy.base.g.f == true) goto L5;
    L9:
        com.yy.hiyo.channel.base.bean.create.a r1 = new com.yy.hiyo.channel.base.bean.create.a.C1206a().h(com.yy.hiyo.channel.base.bean.create.a.b.c).l(true).g("2").j(r0.channel_cid).f(29).c();
        r1.g = this.b;
        Message r2 = Message.obtain();
        r2.what = com.yy.appbase.a.d.V;
        r2.obj = r1;
        com.yy.hiyo.channel.base.service.j r3 = y();
        if (r3 == null) goto L14;
        d1 r4 = r3.t3();
        if (r4 == null) goto L14;
        r2.arg2 = Integer.valueOf(r4.d4()).intValue();
    L14:
        com.yy.framework.core.v.r().v(r2);
        com.yy.hiyo.channel.base.service.j r5 = y();
        if (r5 == null) goto L23;
        com.yy.hiyo.channel.base.service.y r6 = r5.x();
        if (r6 == null) goto L23;
        ChannelDetailInfo r7 = r6.a1();
        if (r7 == null) goto L23;
        ChannelInfo r8 = r7.baseInfo;
        if (r8 == null) goto L23;
        Boolean r9 = Boolean.valueOf(r8.isFamily());
    L24:
        boolean r10 = com.yy.appbase.extension.a.a(r9);
        d0.a.h(this.c, this.b, r10);
        if (this.c != PartySource.IM) goto L27;
        com.yy.hiyo.im.session.ui.window.o.a.l(this.b);
    L27:
        if (r10 == false) goto L37;
        com.yy.yylite.commonbase.hiido.a r11 = com.yy.yylite.commonbase.hiido.a.o().d("60133114").p("function_id", "family_open_subchannel_click");
        com.yy.hiyo.channel.base.service.j r12 = y();
        if (r12 == null) goto L34;
        d1 r13 = r12.t3();
        if (r13 == null) goto L34;
        String r14 = Integer.valueOf(r13.d4()).toString();
        if (r14 == null) goto L34;
    L35:
        r11.p("user_identity", r14);
        return;
    L34:
        r14 = "";
        goto L35
    L37:
        return;
    L23:
        r9 = null;
        goto L24
    L5:
        if (TextUtils.isEmpty(r0.channel_cid) == false) goto L9;
        throw new IllegalStateException("startRoomFromGroup room_cid is null");
    }

    private final void x() {
        AnimatorSet r0 = com.yy.base.ani.f.a();
        YYRecyclerView r1 = this.e;
        YYRecyclerView r2 = null;
        if (r1 != null) goto L5;
        Intrinsics.x("partyListRv");
        r1 = null;
    L5:
        com.yy.base.ani.a.c(r0, r1, "");
        YYRecyclerView r3 = this.e;
        if (r3 != null) goto L8;
        Intrinsics.x("partyListRv");
    L9:
        ObjectAnimator r4 = com.yy.base.ani.g.b(r2, "alpha", new float[]{0.0f, 1.0f});
        r4.setDuration(500);
        r0.play(r4);
        r0.start();
        return;
    L8:
        r2 = r3;
        goto L9
    }

    private final com.yy.hiyo.channel.base.service.j y() {
        return ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(this.b);
    }

    private final com.yy.hiyo.im.session.base.service.a z() {
        return (com.yy.hiyo.im.session.base.service.a) this.p.getValue();
    }

    @NotNull
    public final String A() {
        return this.b;
    }

    @NotNull
    public final PartySource C() {
        return this.c;
    }

    @Override // com.yy.hiyo.im.session.base.view.a
    @NotNull
    public View a(@NotNull ViewStub r5) {
        Intrinsics.checkNotNullParameter(r5, "stub");
        if (this.d == false) goto L5;
        int r0 = R.layout.im_channel_info_party_list_b_adapter_coordinator;
    L6:
        r5.setLayoutResource(r0);
        View r6 = r5.inflate();
        View r1 = r6.findViewById(R.id.partyListRv);
        Intrinsics.checkNotNullExpressionValue(r1, "findViewById(R.id.partyListRv)");
        this.e = (YYRecyclerView) r1;
        View r2 = r6.findViewById(R.id.ly_refresh);
        Intrinsics.checkNotNullExpressionValue(r2, "findViewById(R.id.ly_refresh)");
        this.f = (SmartRefreshLayout) r2;
        View r3 = r6.findViewById(R.id.emptyCreateParty);
        Intrinsics.checkNotNullExpressionValue(r3, "findViewById(R.id.emptyCreateParty)");
        this.g = (CreatePartyGroupView) r3;
        View r4 = r6.findViewById(R.id.partySvga);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.partySvga)");
        this.h = (YYSvgaImageView) r4;
        YYView r7 = (YYView) r6.findViewById(R.id.leftLine);
        this.j = r7;
        if (this.c != PartySource.IM) goto L11;
        if (r7 == null) goto L14;
        r7.setVisibility(0);
    L14:
        r6.setPadding(0, 0, 0, CommonExtensionsKt.d(15).intValue());
        H();
        this.n = true;
        T(true);
        E();
        Intrinsics.checkNotNullExpressionValue(r6, "root");
        return r6;
    L11:
        if (r7 == null) goto L14;
        r7.setVisibility(8);
        goto L14
    L5:
        r0 = R.layout.im_channel_info_party_list_b;
        goto L6
    }

    @Override // com.yy.hiyo.im.session.base.view.a
    @Nullable
    public View b() {
        YYRecyclerView r0 = this.e;
        if (r0 != null) goto L5;
        Intrinsics.x("partyListRv");
        r0 = null;
    L5:
        RecyclerView.m r1 = r0.getLayoutManager();
        if (r1 == null) goto L8;
        int r2 = r1.getChildCount();
    L9:
        if (r2 <= 0) goto L17;
        YYRecyclerView r3 = this.e;
        if (r3 != null) goto L13;
        Intrinsics.x("partyListRv");
        r3 = null;
    L13:
        RecyclerView.m r4 = r3.getLayoutManager();
        if (r4 != null) goto L16;
        return null;
    L16:
        return r4.getChildAt(0);
    L17:
        return null;
    L8:
        r2 = 0;
        goto L9
    }

    @KvoMethodAnnotation(name = "kvo_party_response_result", sourceClass = PartyResResultBean.class)
    public final void notifyPartyListResult(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        if (r3.i() == false) goto L5;
        return;
    L5:
        YYRecyclerView r4 = this.e;
        CreatePartyGroupView r0 = null;
        if (r4 != null) goto L9;
        Intrinsics.x("partyListRv");
        r4 = null;
    L9:
        if (com.yy.appbase.util.u.j(r4) == false) goto L11;
        return;
    L11:
        CreatePartyGroupView r5 = this.g;
        if (r5 != null) goto L14;
        Intrinsics.x("emptyCreateParty");
    L16:
        if (r0.gc() == false) goto L18;
    L19:
        d0.a.i(this.c, this.b);
        return;
    L18:
        if (this.o == true) goto L19;
        return;
    L14:
        r0 = r5;
        goto L16
    }

    @KvoMethodAnnotation(name = "kvo_channel_tab_party_list", sourceClass = ChatPageModuleData.class)
    public final void notifyPartyListUpdate(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        if (r2.i() == false) goto L5;
        return;
    L5:
        S();
        U();
    }

    @KvoMethodAnnotation(name = "kvo_channel_while_black_permission", sourceClass = WhiteBlackBean.class)
    public final void notifyWhiteBlackListResult(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        if (r2.i() == false) goto L5;
        return;
    L5:
        S();
    }

    @Override // com.yy.hiyo.im.session.base.view.a
    public void onHide() {
        z().a().setHasRequestPartyListMark(false);
        z().a().getChannelPartyList().clear();
        z().a().setHasRequestMark(false);
        z().a().getRoomKtvMap().clear();
        this.m.a();
        if (this.n == false) goto L9;
        YYRecyclerView r0 = this.e;
        if (r0 != null) goto L7;
        Intrinsics.x("partyListRv");
        r0 = null;
    L7:
        r0.setVisibility(8);
        this.l = false;
        N();
        return;
    }

    @Override // com.yy.hiyo.im.session.base.view.a
    public void onShow() {
        this.l = false;
        N();
        PartyResResultBean r0 = z().Pd(this.b);
        this.m.d(r0);
        WhiteBlackBean r1 = z().km(this.b);
        this.m.d(r1);
        this.m.d(z().a());
        B();
        z().VC(this.b);
        com.yy.hiyo.channel.base.service.j r2 = y();
        if (r2 == null) goto L11;
        com.yy.hiyo.channel.base.service.y r3 = r2.x();
        if (r3 == null) goto L11;
        ChannelDetailInfo r4 = r3.a1();
        if (r4 == null) goto L11;
        ChannelInfo r5 = r4.baseInfo;
        if (r5 == null) goto L11;
        Boolean r6 = Boolean.valueOf(r5.isFamily());
    L13:
        if (com.yy.appbase.extension.a.a(r6) == false) goto L23;
        com.yy.yylite.commonbase.hiido.a r7 = com.yy.yylite.commonbase.hiido.a.o().d("60133114").p("function_id", "family_open_subchannel_show");
        com.yy.hiyo.channel.base.service.j r8 = y();
        if (r8 == null) goto L20;
        d1 r9 = r8.t3();
        if (r9 == null) goto L20;
        String r10 = Integer.valueOf(r9.d4()).toString();
        if (r10 == null) goto L20;
    L21:
        r7.p("user_identity", r10);
        return;
    L20:
        r10 = "";
        goto L21
    L23:
        return;
    L11:
        r6 = null;
        goto L13
    }

    @KvoMethodAnnotation(name = "kvo_party_has_more", sourceClass = ChatPageModuleData.class)
    public final void updateLoadMore(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "eventIntent");
        boolean r5 = z().a().getPartyHasMore();
        SmartRefreshLayout r0 = this.f;
        SmartRefreshLayout r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("ly_refresh");
        r0 = null;
    L5:
        r0.r();
        SmartRefreshLayout r2 = this.f;
        if (r2 != null) goto L8;
        Intrinsics.x("ly_refresh");
    L9:
        r1.K(r5);
        return;
    L8:
        r1 = r2;
        goto L9
    }
}
