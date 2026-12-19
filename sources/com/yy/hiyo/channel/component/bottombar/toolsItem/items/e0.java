package com.yy.hiyo.channel.component.bottombar.toolsItem.items;

import android.os.Message;
import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.GroupToolsPlugIn;
import com.yy.appbase.unifyconfig.config.f5;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.ChannelPermissionData;
import com.yy.hiyo.channel.base.bean.ToolsID;
import com.yy.hiyo.channel.base.service.d1;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.mgr.ShowInfo;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class e0 extends com.yy.hiyo.channel.component.bottombar.toolsItem.a {

    @NotNull
    public static final a e = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        e = new a(null);
    }

    public e0() {
    }

    private final void s(int r3) {
        ShowInfo.Builder r0 = new ShowInfo.Builder();
        ChannelInfo r1 = i().t().baseInfo;
        if (r1 == null) goto L5;
        String r2 = r1.pid;
    L6:
        ShowInfo r4 = r0.channel_cid(r2).show_type(2).build();
        if (com.yy.base.g.f == true) goto L9;
    L13:
        com.yy.hiyo.channel.base.bean.create.a r5 = new com.yy.hiyo.channel.base.bean.create.a.C1206a().h(com.yy.hiyo.channel.base.bean.create.a.b.t).c();
        r5.g = i().e();
        r5.M = Integer.valueOf(r3);
        Message r6 = Message.obtain();
        r6.what = com.yy.appbase.a.d.V;
        r6.obj = r5;
        d1 r7 = i().t3();
        if (r7 == null) goto L16;
        int r8 = r7.d4();
    L17:
        r6.arg2 = r8;
        com.yy.framework.core.v.r().v(r6);
        com.yy.hiyo.channel.cbase.channelhiido.a.a.J0(com.yy.appbase.account.b.n());
        return;
    L16:
        r8 = -1;
        goto L17
    L9:
        if (TextUtils.isEmpty(r4.channel_cid) == false) goto L13;
        throw new IllegalStateException("startRoomFromGroup room_cid is null");
    L5:
        r2 = null;
        goto L6
    }

    private final com.yy.hiyo.channel.base.bean.e t(GroupToolsPlugIn r8) {
        com.yy.hiyo.channel.base.bean.e r6 = new com.yy.hiyo.channel.base.bean.e(this, c(), false, 4, null);
        String r0 = r8.getName();
        if (r0 != null) goto L5;
        r0 = "";
    L5:
        r6.C(r0);
        r6.t(r8.getIconUrl());
        Integer r1 = r8.getPluginType();
        if (r1 == null) goto L8;
        int r2 = r1.intValue();
    L9:
        r6.B(r2);
        Map<String, Object> r3 = r6.b();
        Integer r9 = r8.getPluginType();
        if (r9 == null) goto L12;
        int r10 = r9.intValue();
    L13:
        r3.put("party_entry_key", Integer.valueOf(r10));
        return r6;
    L12:
        r10 = 0;
        goto L13
    L8:
        r2 = -1;
        goto L9
    }

    private final void u(com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> r9) {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.GROUP_TOOLS_PLUG_IN);
        if ((r0 instanceof f5) == false) goto L5;
        f5 r1 = (f5) r0;
    L6:
        if (r1 == null) goto L47;
        List<GroupToolsPlugIn> r2 = r1.a();
        if (r2 != null) goto L10;
        return;
    L10:
        if (r2.isEmpty() == false) goto L12;
        return;
    L12:
        int r3 = r2.size() - 1;
    L14:
        if ((-1) >= r3) goto L53;
        com.yy.hiyo.channel.base.l r4 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.c().U(com.yy.hiyo.channel.base.l.class);
        boolean r5 = false;
        if (r4 == null) goto L22;
        LiveData<com.yy.base.utils.y0<ChannelPermissionData>> r6 = r4.HI(false, false, false, "");
        if (r6 == null) goto L22;
        com.yy.base.utils.y0<ChannelPermissionData> r7 = r6.f();
        if (r7 == null) goto L22;
        ChannelPermissionData r8 = r7.a();
    L23:
        Integer r10 = r2.get(r3).getPluginType();
        if (r10 != null) goto L27;
    L34:
        Integer r11 = r2.get(r3).getPluginType();
        if (r11 != null) goto L38;
    L45:
        r9.onSuccess(t(r2.get(r3)));
    L46:
        r3 = r3 - 1;
        goto L14
    L38:
        if (r11.intValue() != 14) goto L45;
        if (r8 != null) goto L41;
    L43:
        if (r5 == true) goto L45;
    L41:
        if (r8.getRadioAudioPermission() != true) goto L43;
        r5 = true;
        goto L43
    L27:
        if (r10.intValue() != 15) goto L34;
        if (r8 != null) goto L30;
    L32:
        if (r5 == true) goto L45;
    L30:
        if (r8.getMultiVideoPermission() != true) goto L32;
        r5 = true;
    L22:
        r8 = null;
        goto L23
    L53:
        return;
    L47:
        return;
    L5:
        r1 = null;
        goto L6
    }

    private final boolean v() {
        ChannelInfo r0 = i().t().baseInfo;
        if (r0 != null) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r1 == true) goto L29;
        d1 r2 = i().t3();
        if (r2 == null) goto L12;
        boolean r3 = r2.O(com.yy.appbase.account.b.n());
    L13:
        if (r3 == true) goto L31;
        d1 r4 = i().t3();
        if (r4 != null) goto L17;
    L19:
        boolean r5 = false;
    L20:
        if (r5 == false) goto L29;
        ChannelInfo r6 = i().t().baseInfo;
        if (r6 != null) goto L24;
    L26:
        boolean r7 = false;
    L27:
        if (r7 == false) goto L29;
        return true;
    L24:
        if (r6.channelShowPermit != 1) goto L26;
        r7 = true;
        goto L27
    L17:
        if (r4.d4() != 5) goto L19;
        r5 = true;
        goto L20
    L31:
        return true;
    L12:
        r3 = false;
    L29:
        return false;
    L5:
        if (r0.isCrawler() != true) goto L7;
        r1 = true;
        goto L8
    }

    @Override // com.yy.hiyo.channel.base.service.r1
    @NotNull
    public ToolsID c() {
        return ToolsID.PARTY_ENTRY;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.service.r1
    public void e(@NotNull com.yy.hiyo.mvp.base.h r2, @NotNull com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> r3) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        Intrinsics.checkNotNullParameter(r3, "callback");
        super.e(r2, r3);
        if (v() == false) goto L6;
        u(r3);
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.bean.j0
    public void f(@NotNull com.yy.hiyo.channel.base.bean.e r2) {
        Intrinsics.checkNotNullParameter(r2, "bottomItemBean");
        super.f(r2);
        l();
        if (v() == false) goto L7;
        Object r3 = r2.b().get("party_entry_key");
        if ((r3 instanceof Integer) == false) goto L9;
        s(((Number) r3).intValue());
        return;
    L9:
        return;
    L7:
        ToastUtils.l(j().getContext(), R.string.title_channel_group_open_party_permission_title);
    }
}
