package com.yy.hiyo.component.publicscreen.collapsed;

import android.os.Message;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.n;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.scwang.smartrefresh.layout.api.i;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.bean.fansgroup.FansBadgeBean;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.context.e;
import com.yy.hiyo.channel.cbase.publicscreen.callback.h;
import com.yy.hiyo.channel.cbase.publicscreen.msg.EnterRoomMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.GrabCusPacketMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.PureTextMsg;
import com.yy.hiyo.channel.component.bigface.FacePresenter;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.PublicScreenPresenter;
import com.yy.hiyo.component.publicscreen.SimpleMsgPresenter;
import com.yy.hiyo.component.publicscreen.callback.d;
import com.yy.hiyo.component.publicscreen.callback.f;
import com.yy.hiyo.component.publicscreen.msg.DressPropReceiveMsg;
import com.yy.hiyo.component.publicscreen.msg.LocalSystemTipMsg;
import com.yy.hiyo.component.publicscreen.msg.Party3dSceneExpireMsg;
import com.yy.hiyo.component.publicscreen.msg.Party3dVerUpgradeMsg;
import com.yy.hiyo.component.publicscreen.theme.themepack.j;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.extensions.k;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class CollapsedPbPresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> implements e, com.yy.hiyo.channel.cbase.publicscreen.callback.a, f, h {

    @NotNull
    public static final a j = null;
    private CollapsedPbView h;

    @Nullable
    private com.yy.hiyo.channel.cbase.publicscreen.callback.a.InterfaceC1235a i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.component.publicscreen.callback.e {
        final /* synthetic */ CollapsedPbPresenter a;

        b(CollapsedPbPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.component.publicscreen.callback.e
        public /* synthetic */ void a(BaseImMsg r1, int r2) {
            d.b(this, r1, r2);
        }

        @Override // com.yy.hiyo.component.publicscreen.callback.e
        public boolean b(@Nullable Message r1) {
            return false;
        }

        @Override // com.yy.hiyo.component.publicscreen.callback.e
        @Nullable
        public Object c(@Nullable String r10, @NotNull Object... r11) {
            Intrinsics.checkNotNullParameter(r11, "config");
            if (r10 == null) goto L85;
            BaseImMsg r1 = null;
            boolean r2 = false;
            switch(r10.hashCode()) {
                case -1859618898: goto L80;
                case -1060090814: goto L75;
                case -739265409: goto L65;
                case -387232906: goto L60;
                case -41840293: goto L51;
                case 2539596: goto L47;
                case 558056312: goto L42;
                case 982921465: goto L38;
                case 1499751455: goto L33;
                case 1766048712: goto L28;
                case 1778568099: goto L15;
                case 2121976363: goto L8;
                default: goto L85;
            };
        L8:
            if (r10.equals("FaceDbBean") == false) goto L85;
            if ((r11[0] instanceof String) == false) goto L85;
            FacePresenter r12 = (FacePresenter) this.a.getPresenter(FacePresenter.class);
            Object r13 = r11[0];
            Intrinsics.f(r13, "null cannot be cast to non-null type kotlin.String");
            return r12.xf((String) r13);
        L15:
            if (r10.equals("FansBadge") == false) goto L85;
            Object r0 = r11[0];
            if ((r0 instanceof BaseImMsg) == false) goto L20;
            BaseImMsg r3 = (BaseImMsg) r0;
        L21:
            if (r3 == null) goto L85;
            if (r3.getFansBadge() != null) goto L26;
            return null;
        L26:
            return new FansBadgeBean(r3.getFansBadge().a(), r3.getFansBadge().c(), r3.getFansBadge().b(), r3.getFansBadge().d(), true);
        L20:
            r3 = null;
            goto L21
        L28:
            if (r10.equals("mvpContext") == false) goto L85;
            return this.a.getMvpContext();
        L33:
            if (r10.equals("singleLineMode") == false) goto L85;
            return Boolean.TRUE;
        L38:
            if (r10.equals("MedalConfig") == false) goto L85;
            return null;
        L42:
            if (r10.equals("isNewComer") == false) goto L85;
            return Boolean.valueOf(((SimpleMsgPresenter) this.a.getPresenter(SimpleMsgPresenter.class)).yf());
        L47:
            if (r10.equals("Rank") == false) goto L85;
            return null;
        L51:
            if (r10.equals("anchorUid") == false) goto L85;
            long r14 = this.a.getChannel().t3().K();
            e0 r15 = this.a.getChannel();
            if (r14 == 0) goto L56;
            long r16 = r15.t3().K();
        L58:
            return Long.valueOf(r16);
        L56:
            r16 = r15.getOwnerUid();
            goto L58
        L60:
            if (r10.equals("pluginMode") == false) goto L85;
            return Integer.valueOf(this.a.L9());
        L65:
            if (r10.equals("isAnchor") == false) goto L85;
            Object r17 = r11[0];
            if ((r17 instanceof BaseImMsg) == false) goto L70;
            r1 = (BaseImMsg) r17;
        L70:
            if (r1 == null) goto L73;
            r2 = this.a.getChannel().t3().ig(r1.getFrom());
        L73:
            return Boolean.valueOf(r2);
        L75:
            if (r10.equals("myRole") == false) goto L85;
            return Integer.valueOf(this.a.getChannel().t3().d4());
        L80:
            if (r10.equals("pluginId") == false) goto L85;
            return Integer.valueOf(this.a.L9());
        L85:
            return d.a(this, r10, Arrays.copyOf(r11, r11.length));
        }
    }

    static {
        j = new a(null);
    }

    public CollapsedPbPresenter() {
    }

    private final void jf(BaseImMsg r5) {
        if (r5 != null) goto L5;
        return;
    L5:
        if (kf(r5) == true) goto L10;
        m.l("CollapsedPublicScreenPresenter", "onReceiveMsg msgId: " + r5.getMsgId(), new Object[0]);
        CollapsedPbView r0 = this.h;
        if (r0 != null) goto L9;
        Intrinsics.x("collapsedPbView");
        r0 = null;
    L9:
        r0.pc(r5);
        return;
    L10:
        m.l("CollapsedPublicScreenPresenter", "onReceive unSupport msgType = " + r5.getMsgType(), new Object[0]);
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.a
    public void Dd(@NotNull com.yy.hiyo.channel.cbase.publicscreen.callback.a.InterfaceC1235a r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.i = r2;
    }

    @Override // com.yy.hiyo.component.publicscreen.callback.f
    @NotNull
    public n G2() {
        return ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).G2();
    }

    @Override // com.yy.hiyo.component.publicscreen.callback.f
    public boolean J2() {
        return false;
    }

    @Override // com.yy.hiyo.component.publicscreen.callback.f
    public int L9() {
        return getChannel().R2().yf().getMode();
    }

    @Override // com.yy.hiyo.component.publicscreen.callback.f
    @NotNull
    public com.yy.hiyo.component.publicscreen.theme.c V5(boolean r8) {
        return j.a.b(L9(), r8, false, false, false, true);
    }

    @Override // com.yy.hiyo.component.publicscreen.callback.f
    public void Wd(@NotNull int[] r2) {
        Intrinsics.checkNotNullParameter(r2, "location");
    }

    @Override // com.yy.hiyo.component.publicscreen.callback.f
    @NotNull
    public Map<String, Object> getExtendInfo() {
        return new LinkedHashMap();
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.a
    public void hide() {
        CollapsedPbView r0 = this.h;
        if (r0 != null) goto L5;
        Intrinsics.x("collapsedPbView");
        r0 = null;
    L5:
        k.E(r0);
        com.yy.hiyo.channel.cbase.publicscreen.callback.a.InterfaceC1235a r1 = this.i;
        if (r1 == null) goto L9;
        r1.onHide();
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.h
    public void ja(@NotNull List<? extends BaseImMsg> r2) {
        Intrinsics.checkNotNullParameter(r2, "msgs");
        jf((BaseImMsg) r.v0(r2));
    }

    protected final boolean kf(@NotNull BaseImMsg r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
        if (com.yy.hiyo.channel.component.textgroup.a.a(r4.getFlags(), 2) == false) goto L6;
        return true;
    L6:
        if ((r4 instanceof PureTextMsg) == false) goto L8;
        return false;
    L8:
        if ((r4 instanceof EnterRoomMsg) == false) goto L10;
        return false;
    L10:
        if ((r4 instanceof GrabCusPacketMsg) == false) goto L12;
        return false;
    L12:
        if ((r4 instanceof Party3dSceneExpireMsg) == false) goto L14;
        return false;
    L14:
        if ((r4 instanceof DressPropReceiveMsg) == false) goto L16;
        return false;
    L16:
        if ((r4 instanceof LocalSystemTipMsg) == false) goto L18;
        return false;
    L18:
        if ((r4 instanceof Party3dVerUpgradeMsg) == true) goto L28;
        return true;
    L28:
        return false;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        ((PublicScreenPresenter) getPresenter(PublicScreenPresenter.class)).ih(null);
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.h
    public void pd(@NotNull BaseImMsg r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        jf(r2);
    }

    @Override // com.yy.hiyo.component.publicscreen.callback.f
    @NotNull
    public com.yy.hiyo.component.publicscreen.callback.e pe() {
        return new b(this);
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.a
    public void show() {
        CollapsedPbView r0 = this.h;
        if (r0 != null) goto L5;
        Intrinsics.x("collapsedPbView");
        r0 = null;
    L5:
        k.Y(r0);
        com.yy.hiyo.channel.cbase.publicscreen.callback.a.InterfaceC1235a r1 = this.i;
        if (r1 == null) goto L9;
        r1.onShow();
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r9) {
        Intrinsics.checkNotNullParameter(r9, "container");
        if ((r9 instanceof YYPlaceHolderView) == true) goto L5;
        return;
    L5:
        FragmentActivity r3 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "mvpContext.context");
        CollapsedPbView r1 = new CollapsedPbView(r3, null, 0, 6, null);
        this.h = r1;
        ((YYPlaceHolderView) r9).c(r1);
        ArrayList r10 = new ArrayList();
        List<BaseImMsg> r2 = ((PublicScreenPresenter) getPresenter(PublicScreenPresenter.class)).sg();
        if ((!r2.isEmpty()) == false) goto L8;
        r10.add(r.t0(r2));
    L8:
        CollapsedPbView r4 = this.h;
        CollapsedPbView r5 = null;
        if (r4 != null) goto L11;
        Intrinsics.x("collapsedPbView");
        r4 = null;
    L11:
        r4.mc(r10, this);
        ((PublicScreenPresenter) getPresenter(PublicScreenPresenter.class)).ih(this);
        CollapsedPbView r11 = this.h;
        if (r11 != null) goto L14;
        Intrinsics.x("collapsedPbView");
    L15:
        r5.setExpandCallback(new CollapsedPbPresenter$setContainer$1(this));
        return;
    L14:
        r5 = r11;
        goto L15
    }

    @Override // com.yy.hiyo.component.publicscreen.callback.f
    public void v0(@NotNull i r2) {
        Intrinsics.checkNotNullParameter(r2, "layout");
    }
}
