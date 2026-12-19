package com.yy.hiyo.channel.plugins.voiceroom.common.GangUp;

import android.app.usage.UsageStatsManager;
import android.content.ActivityNotFoundException;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.kvomodule.d;
import com.yy.appbase.kvomodule.e;
import com.yy.appbase.permission.helper.PermissionGuideDialog;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.callback.a0;
import com.yy.appbase.service.h0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.VoiceRoomTagConfigData;
import com.yy.appbase.unifyconfig.config.sd;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.ChannelTag;
import com.yy.hiyo.channel.base.bean.ChannelTagItem;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.game.base.config.GangupInviteConfig;
import com.yy.hiyo.game.base.config.GangupInviteConfigData;
import com.yy.weight.bubble.BubbleFrameLayout;
import com.yy.weight.bubble.BubbleRelativeLayout;
import com.yy.weight.bubble.g;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class GangUpPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements ClipboardManager.OnPrimaryClipChangedListener, GangUpView.a {

    @NotNull
    private final String h;

    @Nullable
    private GangupInviteConfigData i;

    @Nullable
    private GangUpView j;

    @Nullable
    private BubbleRelativeLayout k;
    private ClipboardManager l;
    private boolean m;

    @Nullable
    private LinkedHashMap<String, VoiceRoomTagConfigData> n;

    @Nullable
    private g o;

    @Nullable
    private PermissionGuideDialog p;

    @Nullable
    private h q;

    @Nullable
    private PermissionGuideDialog r;

    @NotNull
    private Runnable s;

    public static final class a implements a0 {
        final /* synthetic */ GangUpPresenter a;

        a(GangUpPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r1, @NotNull String r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
            Intrinsics.checkNotNullParameter(r3, "response");
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r4, @NotNull List<? extends UserInfoKS> r5) {
            Intrinsics.checkNotNullParameter(r5, "userInfoKSList");
            if (GangUpPresenter.mf(this.a) != null) goto L6;
            m.d(GangUpPresenter.qf(this.a), "click Gangup bug inviteinfo=null", new Object[0]);
            this.a.Cf();
            return;
        L6:
            JSONObject r6 = com.yy.base.utils.json.a.e();
            GangupInviteConfigData r0 = GangUpPresenter.mf(this.a);
            ClipboardManager r1 = null;
            if (r0 == null) goto L9;
            String r2 = r0.getImgurl();
        L10:
            r6.put("contentHead", r2);
            GangupInviteConfigData r3 = GangUpPresenter.mf(this.a);
            if (r3 == null) goto L13;
            String r7 = r3.getTitle();
        L14:
            r6.put("contentTitle", r7);
            GangupInviteConfigData r8 = GangUpPresenter.mf(this.a);
            if (r8 == null) goto L17;
            String r9 = r8.getSubtitle();
        L18:
            r6.put("contentSub", r9);
            GangupInviteConfigData r10 = GangUpPresenter.mf(this.a);
            if (r10 == null) goto L21;
            String r11 = r10.jumpurl;
        L22:
            r6.put("contentUrl", r11);
            GangupInviteConfigData r12 = GangUpPresenter.mf(this.a);
            if (r12 == null) goto L25;
            String r13 = r12.getPackagename();
        L26:
            r6.put("packageName", r13);
            GangupInviteConfigData r14 = GangUpPresenter.mf(this.a);
            if (r14 == null) goto L29;
            String r15 = r14.getExt();
        L30:
            r6.put("ext", r15);
            GangupInviteConfigData r16 = GangUpPresenter.mf(this.a);
            if (r16 == null) goto L33;
            String r17 = r16.getKeyword();
        L34:
            r6.put("keyword", r17);
            GangUpView r18 = GangUpPresenter.nf(this.a);
            if (r18 == null) goto L37;
            r18.T();
        L37:
            GangUpPresenter.sf(this.a, false);
            GangUpPresenter.rf(this.a, null);
            ClipboardManager r19 = GangUpPresenter.pf(this.a);
            if (r19 != null) goto L40;
            Intrinsics.x("manager");
        L41:
            r1.setText("");
            RoomTrack.INSTANCE.reportGangUpInviteClick(this.a.getChannel().e());
            return;
        L40:
            r1 = r19;
            goto L41
        L33:
            r17 = null;
            goto L34
        L29:
            r15 = null;
            goto L30
        L25:
            r13 = null;
            goto L26
        L21:
            r11 = null;
            goto L22
        L17:
            r9 = null;
            goto L18
        L13:
            r7 = null;
            goto L14
        L9:
            r2 = null;
            goto L10
        }

        @Override // com.yy.appbase.service.callback.a0
        public int id() {
            return 0;
        }
    }

    public static final class b implements PermissionGuideDialog.d {
        final /* synthetic */ GangUpPresenter a;

        b(GangUpPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.permission.helper.PermissionGuideDialog.d
        public void a() {
            h r0 = GangUpPresenter.lf(this.a);
            if (r0 == null) goto L5;
            r0.a();
        L5:
            RoomTrack.INSTANCE.reportCourseEnterClick(this.a.Ze().baseInfo.tag.getFirstTag().getTagId());
            c0 r1 = ServiceManagerProxy.d();
            Intrinsics.e(r1);
            ((h0) r1.U(h0.class)).sw(UriProvider.h0(), "");
        }

        @Override // com.yy.appbase.permission.helper.PermissionGuideDialog.d
        public void b() {
            h r0 = GangUpPresenter.lf(this.a);
            if (r0 == null) goto L6;
            r0.a();
            return;
        }
    }

    public static final class c implements PermissionGuideDialog.d {
        final /* synthetic */ GangUpPresenter a;

        c(GangUpPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.permission.helper.PermissionGuideDialog.d
        public void a() {
            h r0 = GangUpPresenter.lf(this.a);
            if (r0 == null) goto L5;
            r0.a();
        L5:
            GangUpPresenter r1 = this.a;
            FragmentActivity r2 = ((com.yy.hiyo.channel.cbase.context.c) r1.getMvpContext()).getContext();
            Intrinsics.checkNotNullExpressionValue(r2, "mvpContext.context");
            r1.Af(r2);
        }

        @Override // com.yy.appbase.permission.helper.PermissionGuideDialog.d
        public void b() {
            h r0 = GangUpPresenter.lf(this.a);
            if (r0 == null) goto L6;
            r0.a();
            return;
        }
    }

    public GangUpPresenter() {
        this.h = "GangUpPresenter";
        this.m = true;
        this.s = new com.yy.hiyo.channel.plugins.voiceroom.common.GangUp.a(this);
    }

    private final void Bf(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L27;
        return;
    L27:
    L17:
        GangUpView r4 = this.j;
        if (r4 == null) goto L21;
        r4.setVisibility(8);
    L21:
        g r5 = this.o;
        if (r5 == null) goto L24;
        r5.dismiss();
    L24:
        xf();
        Ef();
        return;
    L7:
        if (Intrinsics.c(com.yy.base.utils.json.a.f(r3).getString("tagId"), "1006") == false) goto L12;
        GangUpView r6 = this.j;     // Catch: Exception -> L17
        if (r6 == null) goto L26;
        r6.setVisibility(0);     // Catch: Exception -> L17
    L26:
        goto L21
    L12:
        GangUpView r7 = this.j;     // Catch: Exception -> L17
        if (r7 == null) goto L26;
        r7.setVisibility(8);     // Catch: Exception -> L17
        goto L26
    }

    private final void Ef() {
        BubbleRelativeLayout r0 = this.k;
        if (r0 == null) goto L6;
        r0.setVisibility(0);
    L6:
        u.X(this.s, 5000);
    }

    private static final void Ff(GangUpPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        BubbleRelativeLayout r2 = r1.k;
        if (r2 == null) goto L7;
        r2.setVisibility(8);
        return;
    }

    public static /* synthetic */ void jf(GangUpPresenter r0) {
        Ff(r0);
    }

    public static /* synthetic */ void kf(GangUpPresenter r0, LinkedHashMap r1) {
        zf(r0, r1);
    }

    public static final /* synthetic */ h lf(GangUpPresenter r0) {
        return r0.q;
    }

    public static final /* synthetic */ GangupInviteConfigData mf(GangUpPresenter r0) {
        return r0.i;
    }

    public static final /* synthetic */ GangUpView nf(GangUpPresenter r0) {
        return r0.j;
    }

    public static final /* synthetic */ ClipboardManager pf(GangUpPresenter r0) {
        return r0.l;
    }

    public static final /* synthetic */ String qf(GangUpPresenter r0) {
        return r0.h;
    }

    public static final /* synthetic */ void rf(GangUpPresenter r0, GangupInviteConfigData r1) {
        r0.i = r1;
    }

    public static final /* synthetic */ void sf(GangUpPresenter r0, boolean r1) {
        r0.m = r1;
    }

    private final boolean uf() {
        return false;
    }

    private final void wf() {
        ClipboardManager r0 = this.l;
        if (r0 != null) goto L6;
        Intrinsics.x("manager");
        r0 = null;
    L6:
        if (r0.hasPrimaryClip() == false) goto L28;
        ClipboardManager r1 = this.l;
        if (r1 != null) goto L10;
        Intrinsics.x("manager");
        r1 = null;
    L10:
        ClipData r2 = r1.getPrimaryClip();
        Intrinsics.e(r2);
        if (r2.getItemCount() <= 0) goto L28;
        ClipboardManager r3 = this.l;
        if (r3 != null) goto L15;
        Intrinsics.x("manager");
        r3 = null;
    L15:
        ClipData r4 = r3.getPrimaryClip();
        Intrinsics.e(r4);
        CharSequence r5 = r4.getItemAt(0).getText();
        if (r5 == null) goto L28;
        String r6 = r5.toString();
        if (TextUtils.isEmpty(r6) == true) goto L28;
        com.yy.appbase.unifyconfig.config.a r7 = UnifyConfig.INSTANCE.getConfigData(BssCode.GANGUP_INVITE_INFO);
        if ((r7 instanceof GangupInviteConfig) == false) goto L28;
        GangupInviteConfigData r8 = ((GangupInviteConfig) r7).getInviteInfo(r6);
        if (r8 == null) goto L28;
        GangUpView r9 = this.j;
        if (r9 == null) goto L26;
        r9.Z();
    L26:
        this.m = true;
        this.i = r8;
        r8.jumpurl = vf(r6);
        return;
    L28:
        this.m = false;
        this.i = null;
    }

    private final void xf() {
        View r0 = LayoutInflater.from(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext()).inflate(R.layout.layout_speed_up_tip, null);
        View r1 = r0.findViewById(R.id.lsu_root);
        Intrinsics.f(r1, "null cannot be cast to non-null type com.yy.weight.bubble.BubbleFrameLayout");
        BubbleFrameLayout r2 = (BubbleFrameLayout) r1;
        r2.setFillColor(x0.b(R.color.color_24BDF9));
        r2.setCornerRadius(w0.d(3.0f));
        g r3 = new g(r0, r2);
        this.o = r3;
        r3.m(false);
        g r4 = this.o;
        if (r4 == null) goto L5;
        r4.l(false);
    L5:
        g r5 = this.o;
        if (r5 == null) goto L8;
        r5.k(5000);
    L8:
        Df();
    }

    private static final void zf(GangUpPresenter r1, LinkedHashMap r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.n = r2;
    }

    public final void Af(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intent r0 = new Intent("android.settings.USAGE_ACCESS_SETTINGS");
        r0.addFlags(268435456);
        r3.startActivity(r0);     // Catch: ActivityNotFoundException -> L5
        return;
    }

    public final void Cf() {
        if (this.q != null) goto L6;
        this.q = new h(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
    L6:
        if (this.p != null) goto L8;
        this.p = new PermissionGuideDialog(2, new b(this));
    L8:
        h r0 = this.q;
        if (r0 == null) goto L12;
        r0.x(this.p);
        return;
    }

    public final void Df() {
        if (Intrinsics.c(Ze().baseInfo.tag.getFirstTag().getTagId(), "1006") == true) goto L5;
        return;
    L5:
        if (uf() == false) goto L7;
        return;
    L7:
        if (this.r != null) goto L9;
        this.r = new PermissionGuideDialog(4, new c(this));
    L9:
        FragmentActivity r0 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r0, "mvpContext.context");
        if (tf(r0) == true) goto L17;
        h r1 = this.q;
        if (r1 == null) goto L18;
        r1.x(this.r);
        return;
    L18:
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.common.GangUp.GangUpView.a
    public void U1() {
        g r0 = this.o;
        if (r0 == null) goto L6;
        r0.dismiss();
    L6:
        if (this.m == false) goto L8;
        d r1 = e.i(com.yy.appbase.kvomodule.module.c.class);
        Intrinsics.e(r1);
        ((com.yy.appbase.kvomodule.module.c) r1).p(com.yy.appbase.account.b.n(), new a(this));
        return;
    L8:
        RoomTrack.INSTANCE.reportCourseEnterShow(getChannel().e());
        Cf();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.base.service.y.b
    public void g5(@Nullable String r3, @Nullable ChannelDetailInfo r4) {
        super.g5(r3, r4);
        String r5 = null;
        if (r4 == null) goto L11;
        ChannelInfo r0 = r4.baseInfo;
        if (r0 == null) goto L11;
        ChannelTag r1 = r0.tag;
        if (r1 == null) goto L11;
        ChannelTagItem r2 = r1.getFirstTag();
        if (r2 == null) goto L11;
        Boolean r6 = Boolean.valueOf(r2.equals(Ze().baseInfo.tag.getFirstTag().getTagId()));
    L13:
        if (com.yy.appbase.extension.a.a(r6) == false) goto L26;
        if (r4 == null) goto L22;
        ChannelInfo r7 = r4.baseInfo;
        if (r7 == null) goto L22;
        ChannelTag r8 = r7.tag;
        if (r8 == null) goto L22;
        ChannelTagItem r9 = r8.getFirstTag();
        if (r9 == null) goto L22;
        r5 = r9.getTagId();
    L22:
        if (r5 != null) goto L24;
        r5 = "";
    L24:
        Bf(r5);
        return;
    L26:
        return;
    L11:
        r6 = null;
        goto L13
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        yf();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void la(@Nullable com.yy.hiyo.channel.cbase.c r1) {
        super.la(r1);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    @Override // android.content.ClipboardManager.OnPrimaryClipChangedListener
    public void onPrimaryClipChanged() {
        wf();
    }

    public final boolean tf(@NotNull Context r8) {
        Intrinsics.checkNotNullParameter(r8, "context");
        Object r9 = r8.getSystemService("usagestats");
        Intrinsics.f(r9, "null cannot be cast to non-null type android.app.usage.UsageStatsManager");
        long r5 = System.currentTimeMillis();
        if (((UsageStatsManager) r9).queryUsageStats(0, r5 - ((long) 60000), r5).size() == 0) goto L5;
        return true;
    L5:
        return false;
    }

    @NotNull
    public final String vf(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "text");
        Matcher r4 = Pattern.compile("((http|ftp|https)://)(([a-zA-Z0-9\\._-]+\\.[a-zA-Z]{2,6})|([0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3}))(:[0-9]{1,4})*(/[a-zA-Z0-9\\&%_\\./-~-]*)?", 2).matcher(r3);
        r4.find();
        String r5 = r4.group();
        Intrinsics.checkNotNullExpressionValue(r5, "matcher.group()");
        return r5;
    }

    public final void yf() {
        if (this.n != null) goto L11;
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.VOICE_ROOM_TAGS);
        if (r0 != null) goto L7;
    L9:
        new sd().d(new com.yy.hiyo.channel.plugins.voiceroom.common.GangUp.b(this));
        return;
    L7:
        if ((r0 instanceof sd) == false) goto L9;
        this.n = ((sd) r0).e();
        return;
    }
}
