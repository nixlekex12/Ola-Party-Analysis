package com.yy.hiyo.channel.plugins.voiceroom.base.partytips;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.i1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.channel.base.bean.create.ChannelCreatorControllerEnter;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.component.bottombar.ChannelToolsPresenter;
import com.yy.hiyo.channel.component.bottombar.v2.add.share.ShareGroupPresenter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.z;
import kotlin.reflect.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class PartyTipsPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {

    @NotNull
    public static final a q = null;
    static final /* synthetic */ l<Object>[] r = null;
    private long h;
    private boolean i;
    private boolean j;

    @Nullable
    private View k;

    @NotNull
    private final com.yy.hiyo.channel.module.selectgroup.e l;

    @Nullable
    private com.yy.hiyo.channel.cbase.c m;

    @NotNull
    private final t n;

    @NotNull
    private final com.yy.base.ref.a o;

    @NotNull
    private final com.yy.base.ref.a p;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.channel.module.selectgroup.callback.d {
        b() {
        }

        @Override // com.yy.hiyo.channel.module.selectgroup.callback.d
        public void b(long r1, @Nullable String r3) {
        }

        @Override // com.yy.hiyo.channel.module.selectgroup.callback.d
        public void onSuccess(@NotNull List<com.yy.hiyo.channel.module.selectgroup.data.a> r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
            if ((!r3.isEmpty()) == false) goto L6;
            i1.b.a("SP_TIPS_SHOW").getBoolean("HAS_SHOW_TIPS", true);
            return;
        }
    }

    @SourceDebugExtension
    public static final class c implements com.yy.hiyo.channel.base.l.f {
        final /* synthetic */ PartyTipsPresenter a;

        c(PartyTipsPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.l.f
        public void a(int r3, @Nullable Exception r4) {
            m.d("PartyTipsPresenter", "getMyJoinedChannels fail errorCode " + r3 + ", err: " + r4, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.l.f
        public void b(@Nullable ArrayList<MyJoinChannelItem> r10) {
            StringBuilder r0 = new StringBuilder();
            r0.append("getMyJoinedChannels success group size: ");
            if (r10 == null) goto L5;
            Integer r1 = Integer.valueOf(r10.size());
        L6:
            r0.append(r1);
            m.l("PartyTipsPresenter", r0.toString(), new Object[0]);
            if (r10 == null) goto L31;
            ArrayList r2 = new ArrayList();
            Iterator<T> r11 = r10.iterator();
        L9:
            boolean r3 = true;
            if (r11.hasNext() == false) goto L24;
            Object r4 = r11.next();
            MyJoinChannelItem r5 = (MyJoinChannelItem) r4;
            ChannelPluginData r6 = r5.mPluginData;
            if (r6 != null) goto L14;
        L16:
            boolean r7 = false;
        L17:
            if (r7 == true) goto L19;
        L21:
            r3 = false;
        L22:
            if (r3 == false) goto L9;
            r2.add(r4);
            goto L9
        L19:
            if (r5.ownerUid != com.yy.appbase.account.b.n()) goto L21;
        L14:
            if (r6.mode != 1) goto L16;
            r7 = true;
            goto L17
        L24:
            PartyTipsPresenter r12 = this.a;
            PartyTipsPresenter.pf(r12, !r2.isEmpty());
            PartyTipsPresenter.qf(r12);
            return;
        L31:
            return;
        L5:
            r1 = null;
            goto L6
        }
    }

    static {
        r = new l[]{z.i(new PropertyReference1Impl(PartyTipsPresenter.class, "delayTask", "getDelayTask()Ljava/lang/Runnable;", 0)), z.i(new PropertyReference1Impl(PartyTipsPresenter.class, "hideTask", "getHideTask()Ljava/lang/Runnable;", 0))};
        q = new a(null);
    }

    public PartyTipsPresenter() {
        this.l = new com.yy.hiyo.channel.module.selectgroup.e();
        this.n = new com.yy.hiyo.channel.plugins.voiceroom.base.partytips.a(this);
        this.o = new com.yy.base.ref.a(new PartyTipsPresenter$delayTask$2(this));
        this.p = new com.yy.base.ref.a(new PartyTipsPresenter$hideTask$2(this));
    }

    private static final void Af(boolean r2, PartyTipsPresenter r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r2 == false) goto L5;
        com.yy.hiyo.channel.base.bean.create.a r5 = com.yy.hiyo.channel.base.bean.create.a.b("", com.yy.hiyo.channel.base.bean.create.a.b.l);
        r5.t = 14;
        r5.j = com.yy.hiyo.channel.base.bean.create.a.b.n;
        r5.E = false;
        r5.a = 1;
        Intrinsics.checkNotNullExpressionValue(r5, "params");
        ChannelCreatorControllerEnter.e(r5, false, 2, null);
    L6:
        r3.hideView();
        return;
    L5:
        ((ShareGroupPresenter) r3.getPresenter(ShareGroupPresenter.class)).lf();
        goto L6
    }

    private final boolean Bf() {
        if (getChannel().t3().d4() == 1) goto L7;
        return false;
    L7:
        return true;
    }

    private final boolean C8() {
        if (getChannel().t3().d4() != 15) goto L5;
        return true;
    L5:
        return false;
    }

    private final int Df() {
        com.yy.hiyo.channel.base.service.plugin.a r0 = getChannel().R2();
        boolean r1 = false;
        if (r0 == null) goto L9;
        ChannelPluginData r2 = r0.yf();
        if (r2 == null) goto L9;
        if (r2.mode != 14) goto L9;
        r1 = true;
    L9:
        if (r1 == false) goto L11;
        return 100;
    L11:
        return 10;
    }

    private final boolean Ef() {
        i1.a r0 = i1.b;
        if (r0.a("SP_TIPS_SHOW").getBoolean(this.i + "_HAS_SHOW_TIPS", false) == false) goto L5;
    L16:
        return false;
    L5:
        if (this.h < Df()) goto L16;
        if (ChannelDefine.a(B()) == false) goto L10;
        return false;
    L10:
        StringBuilder r2 = new StringBuilder();
        r2.append("showTips hasGroup: ");
        r2.append(this.i);
        r2.append(", ");
        if (this.k == null) goto L13;
        boolean r3 = true;
    L14:
        r2.append(r3);
        m.l("PartyTipsPresenter", r2.toString(), new Object[0]);
        Ff(!this.i);
        this.j = true;
        r0.a("SP_TIPS_SHOW").putBoolean(this.i + "_HAS_SHOW_TIPS", true);
        return true;
    L13:
        r3 = false;
        goto L14
    }

    private final void Ff(boolean r2) {
        if (this.k != null) goto L5;
        yf(r2);
    L5:
        View r3 = this.k;
        if (r3 == null) goto L9;
        r3.setVisibility(0);
    L9:
        uf();
    }

    private final void Gf() {
        getChannel().x().c5(this);
    }

    private final void Hf() {
        getChannel().x().U3(this);
    }

    private final void clear() {
        u.Y(sf());
        u.Y(tf());
        Hf();
    }

    private final void hideView() {
        View r0 = this.k;
        if (r0 == null) goto L6;
        r0.setVisibility(8);
    L6:
        this.j = false;
    }

    public static /* synthetic */ void jf(boolean r0, PartyTipsPresenter r1, View r2) {
        Af(r0, r1, r2);
    }

    public static /* synthetic */ void kf(PartyTipsPresenter r0, View r1) {
        zf(r0, r1);
    }

    public static /* synthetic */ void lf(PartyTipsPresenter r0, y r1) {
        wf(r0, r1);
    }

    public static final /* synthetic */ void mf(PartyTipsPresenter r0) {
        r0.rf();
    }

    public static final /* synthetic */ void nf(PartyTipsPresenter r0) {
        r0.hideView();
    }

    public static final /* synthetic */ void pf(PartyTipsPresenter r0, boolean r1) {
        r0.i = r1;
    }

    public static final /* synthetic */ boolean qf(PartyTipsPresenter r0) {
        return r0.Ef();
    }

    private final void rf() {
        if (C8() == false) goto L9;
        long r0 = Ze().dynamicInfo.onlines;
        this.h = r0;
        if (r0 >= Df()) goto L7;
        Gf();
    L7:
        xf();
        return;
    L9:
        if (Bf() == true) goto L11;
        return;
    L11:
        if (i1.b.a("SP_TIPS_SHOW").getBoolean("HAS_SHOW_TIPS", false) == false) goto L16;
        com.yy.hiyo.channel.module.selectgroup.e r1 = this.l;
        long r2 = Ze().baseInfo.ownerUid;
        String r4 = Ze().baseInfo.getChannelId();
        Intrinsics.checkNotNullExpressionValue(r4, "channelDetailInfo.baseIn…               .channelId");
        r1.b(r2, r4, false, new b());
        return;
    }

    private final Runnable sf() {
        return (Runnable) this.o.a(this, r[0]);
    }

    private final Runnable tf() {
        return (Runnable) this.p.a(this, r[1]);
    }

    private final void uf() {
        u.X(tf(), 10000);
    }

    private final void vf() {
        View r0 = this.k;
        if (r0 == null) goto L6;
        r0.setVisibility(8);
    L6:
        u.Y(tf());
    }

    private static final void wf(PartyTipsPresenter r7, y r8) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        if (r8.a != com.yy.appbase.notify.a.x0) goto L12;
        Object r9 = r8.b;
        if ((r9 instanceof com.yy.appbase.notify.notifyobj.a) == false) goto L13;
        Intrinsics.f(r9, "null cannot be cast to non-null type com.yy.appbase.notify.notifyobj.ChannelCreateSuccessObj");
        if (((com.yy.appbase.notify.notifyobj.a) r9).c() != 14) goto L14;
        ChannelToolsPresenter r0 = (ChannelToolsPresenter) r7.getPresenter(ChannelToolsPresenter.class);
        if (r0 == null) goto L15;
        com.yy.hiyo.channel.component.bottombar.add.a.C1262a.a(r0, 0, 0, 0, 0, 15, null);
        return;
    L15:
        return;
    L14:
        return;
    L13:
        return;
    }

    private final void xf() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L8;
        com.yy.hiyo.channel.base.l r1 = (com.yy.hiyo.channel.base.l) r0.U(com.yy.hiyo.channel.base.l.class);
        if (r1 == null) goto L9;
        r1.s7(new c(this), true);
        return;
    L9:
        return;
    }

    private final void yf(final boolean r9) {
        View r2 = null;
        View r0 = LayoutInflater.from(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext()).inflate(R.layout.layout_party_tips_view, null);
        TextView r4 = (TextView) r0.findViewById(R.id.tv_tips);
        if (r9 == false) goto L5;
        r4.setText(x0.l(R.string.tips_party_create_room_guide, new Object[]{Integer.valueOf(Df())}));
        TextView r1 = (TextView) r0.findViewById(R.id.tv_action);
        int r3 = R.string.btn_party_create_room;
    L6:
        r1.setText(x0.k(r3));
        ((ImageView) r0.findViewById(R.id.img_close)).setOnClickListener(new com.yy.hiyo.channel.plugins.voiceroom.base.partytips.b(this));
        r0.setOnClickListener(new com.yy.hiyo.channel.plugins.voiceroom.base.partytips.c(r9, this));
        this.k = r0;
        com.yy.hiyo.channel.cbase.c r10 = this.m;
        if (r10 == null) goto L16;
        View r11 = r10.o();
        if (r11 != null) goto L11;
        return;
    L11:
        if ((r11 instanceof ConstraintLayout) == false) goto L13;
        r2 = r11;
    L13:
        if (r2 == null) goto L18;
        ConstraintLayout.LayoutParams r12 = new ConstraintLayout.LayoutParams(w0.d(340.0f), w0.d(70.0f));
        r12.q = 0;
        r12.s = 0;
        r12.k = 0;
        ((ViewGroup.MarginLayoutParams) r12).bottomMargin = w0.d(55.0f);
        ((ConstraintLayout) r2).addView(this.k, r12);
        return;
    L18:
        return;
    L16:
        return;
    L5:
        r4.setText(x0.l(R.string.tips_party_share_room_guide, new Object[]{Integer.valueOf(Df())}));
        r1 = (TextView) r0.findViewById(R.id.tv_action);
        r3 = R.string.btn_party_share_room;
        goto L6
    }

    private static final void zf(PartyTipsPresenter r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.vf();
    }

    public final boolean Cf() {
        return this.j;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "page");
        super.Fc(r3, r4);
        this.m = r3;
        if (ChannelDefine.a(B()) == false) goto L6;
        return;
    L6:
        if (C8() == false) goto L10;
        Runnable r5 = sf();
        long r0 = 3000;
    L8:
        u.X(r5, r0);
    L12:
        com.yy.framework.core.z.i().p(com.yy.appbase.notify.a.x0, this.n);
        return;
    L10:
        if (Bf() == false) goto L12;
        r5 = sf();
        r0 = 300000;
        goto L8
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.base.service.y.b
    public void Hc(@Nullable String r3, long r4) {
        this.h = r4;
        if (r4 >= Df()) goto L5;
        return;
    L5:
        if (C8() == false) goto L9;
        Ef();
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void la(@Nullable com.yy.hiyo.channel.cbase.c r3) {
        super.la(r3);
        com.yy.framework.core.z.i().t(com.yy.appbase.notify.a.x0, this.n);
        this.m = null;
        clear();
    }
}
