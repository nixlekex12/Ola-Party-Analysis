package com.yy.hiyo.channel.plugins.party3d.ktv;

import android.os.Message;
import androidx.lifecycle.d0;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.MediaRoomConfig;
import com.yy.framework.core.m;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.cbase.i;
import com.yy.hiyo.channel.component.action.VirtualGameActionPresenter;
import com.yy.hiyo.channel.component.guide.Channel3dPartyGuidePresenter;
import com.yy.hiyo.channel.component.guide.ChannelKtv3dPartyGuidePresenter;
import com.yy.hiyo.channel.component.ktv.IKTV3dGamePresenter;
import com.yy.hiyo.channel.plugins.base.CommonStylePage;
import com.yy.hiyo.channel.plugins.party3d.bottombar.KTV3dBottomPresenter;
import com.yy.hiyo.channel.plugins.party3d.bottombar.Party3dBottomPresenter;
import com.yy.hiyo.channel.plugins.party3d.j;
import com.yy.hiyo.channel.plugins.party3d.ktv.popular.KTVPopularPresenter;
import com.yy.hiyo.channel.plugins.party3d.ktv.rank.KTVRoomRankPresenter;
import com.yy.hiyo.channel.plugins.party3d.n;
import com.yy.hiyo.voice.base.SceneAudioConfig;
import com.yy.mediaservice.x;
import com.yy.weight.YYPlaceHolderView;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.o;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class c extends n {

    public static final class a extends j {
        public a(@NotNull AbsChannelWindow r2, @NotNull i r3) {
            Intrinsics.checkNotNullParameter(r2, "window");
            Intrinsics.checkNotNullParameter(r3, "callBack");
            super(r2, r3);
        }

        @Override // com.yy.hiyo.channel.plugins.party3d.j, com.yy.hiyo.channel.plugins.voiceroom.b
        public int L() {
            return R.layout.layout_ktv3d_page;
        }
    }

    public c(@NotNull com.yy.hiyo.channel.base.service.j r2, @NotNull EnterParam r3, @NotNull ChannelPluginData r4, @NotNull m r5, @NotNull com.yy.hiyo.channel.cbase.j r6) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        Intrinsics.checkNotNullParameter(r3, "enterParam");
        Intrinsics.checkNotNullParameter(r4, "pluginData");
        Intrinsics.checkNotNullParameter(r5, "env");
        Intrinsics.checkNotNullParameter(r6, "pluginCallback");
        super(r2, r3, r4, r5, r6);
    }

    @Override // com.yy.hiyo.channel.plugins.party3d.n, com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin, com.yy.hiyo.channel.cbase.AbsPlugin
    public void P() {
        super.P();
        com.duowan.hiyo.virtualscene.base.d r1 = (com.duowan.hiyo.virtualscene.base.d) ServiceManagerProxy.getService(com.duowan.hiyo.virtualscene.base.d.class);
        String r2 = Nd().getPluginId();
        if (r2 != null) goto L6;
        r2 = "";
    L6:
        if (r1.hm(r2) == false) goto L33;
        int r3 = MediaRoomConfig.b.a();
        if (r3 >= 0) goto L10;
    L13:
        JSONObject r7 = com.yy.base.utils.json.a.e();
        r7.put("CustomAudioBitRate", 128000);
        String r8 = r7.toString();
        Intrinsics.checkNotNullExpressionValue(r8, "obtainJSONObject().apply…             }.toString()");
        com.yy.mediaservice.room.a r9 = x.a.a((x) ServiceManagerProxy.getService(x.class), e(), false, 2, null);
        if (r9 == null) goto L17;
        r9.setParameters(r8);
    L17:
        if (r3 != 3) goto L19;
    L21:
        JSONObject r10 = com.yy.base.utils.json.a.e();
        r10.put("CustomAudioBitRate", 40000);
        String r11 = r10.toString();
        Intrinsics.checkNotNullExpressionValue(r11, "obtainJSONObject().apply…             }.toString()");
        com.yy.mediaservice.room.a r12 = x.a.a((x) ServiceManagerProxy.getService(x.class), e(), false, 2, null);
        if (r12 == null) goto L25;
        r12.setParameters(r11);
    L25:
        if (r3 != 5) goto L27;
    L29:
        JSONObject r4 = com.yy.base.utils.json.a.e();
        r4.put("CustomAudioBitRate", 192000);
        String r5 = r4.toString();
        Intrinsics.checkNotNullExpressionValue(r5, "obtainJSONObject().apply…             }.toString()");
        com.yy.mediaservice.room.a r0 = x.a.a((x) ServiceManagerProxy.getService(x.class), e(), false, 2, null);
        if (r0 == null) goto L34;
        r0.setParameters(r5);
        return;
    L34:
        return;
    L27:
        if (r3 == 9) goto L29;
        return;
    L19:
        if (r3 == 7) goto L21;
    L10:
        if (r3 == 4) goto L13;
        if (r3 != 8) goto L17;
    }

    @Override // com.yy.hiyo.channel.plugins.party3d.n
    @NotNull
    protected com.yy.hiyo.channel.plugins.voiceroom.b V0(@NotNull AbsChannelWindow r2) {
        Intrinsics.checkNotNullParameter(r2, "window");
        return new a(r2, this);
    }

    @Override // com.yy.hiyo.channel.plugins.party3d.n
    protected void e1(@NotNull com.yy.hiyo.channel.plugins.voiceroom.b r3, @NotNull ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b> r4) {
        Intrinsics.checkNotNullParameter(r3, "page");
        Intrinsics.checkNotNullParameter(r4, "mvpContext");
        super.e1(r3, r4);
        YYPlaceHolderView r0 = r3.l(R.id.ktvHolder);
        if (r0 == null) goto L5;
        ((KTV3dPresenter) r4.getPresenter(KTV3dPresenter.class)).ta(r0);
    L5:
        r4.getPresenter(VirtualGameActionPresenter.class);
        YYPlaceHolderView r1 = r3.l(R.id.roomRankHolder);
        if (r1 == null) goto L8;
        ((KTVRoomRankPresenter) r4.getPresenter(KTVRoomRankPresenter.class)).ta(r1);
    L8:
        YYPlaceHolderView r5 = r3.l(R.id.popularHolder);
        if (r5 == null) goto L12;
        ((KTVPopularPresenter) r4.getPresenter(KTVPopularPresenter.class)).ta(r5);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.party3d.n, com.yy.hiyo.channel.cbase.AbsPlugin
    public /* bridge */ /* synthetic */ com.yy.hiyo.channel.cbase.c h(AbsChannelWindow r1) {
        return V0(r1);
    }

    @Override // com.yy.hiyo.channel.plugins.party3d.n, com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.cbase.AbsPlugin
    @NotNull
    protected Map<Class<? extends d0>, Class<? extends d0>> k() {
        return j0.o(super.k(), j0.k(new Pair[]{o.a(Party3dBottomPresenter.class, KTV3dBottomPresenter.class), o.a(Channel3dPartyGuidePresenter.class, ChannelKtv3dPartyGuidePresenter.class), o.a(IKTV3dGamePresenter.class, KTV3dGamePresenter.class)}));
    }

    @Override // com.yy.hiyo.channel.plugins.party3d.n, com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin
    public /* bridge */ /* synthetic */ void m0(CommonStylePage r1, com.yy.hiyo.channel.cbase.context.c r2) {
        e1((com.yy.hiyo.channel.plugins.voiceroom.b) r1, (ChannelPageContext) r2);
    }

    @Override // com.yy.hiyo.channel.plugins.party3d.n, com.yy.hiyo.channel.cbase.AbsPlugin
    @NotNull
    public SceneAudioConfig u() {
        com.duowan.hiyo.virtualscene.base.d r0 = (com.duowan.hiyo.virtualscene.base.d) ServiceManagerProxy.getService(com.duowan.hiyo.virtualscene.base.d.class);
        String r1 = Nd().getPluginId();
        if (r1 != null) goto L6;
        r1 = "";
    L6:
        if (r0.hm(r1) == false) goto L9;
        return SceneAudioConfig.Companion.d();
    L9:
        return SceneAudioConfig.Companion.e();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.plugins.party3d.n, com.yy.hiyo.channel.plugins.voiceroom.a, com.yy.hiyo.channel.plugins.base.CommonPageStylePlugin, com.yy.hiyo.channel.cbase.AbsPlugin
    public void y(@NotNull Message r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        super.y(r2);
        if (r2.what != com.yy.hiyo.channel.cbase.d.P) goto L6;
        ((KTVGuidePresenter) ((ChannelPageContext) r()).getPresenter(KTVGuidePresenter.class)).vf();
        return;
    }
}
