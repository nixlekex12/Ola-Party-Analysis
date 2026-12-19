package com.yy.hiyo.channel.component.setting.page;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.component.setting.adapter.GroupItemListAdapter;
import com.yy.hiyo.channel.component.setting.callback.IGroupItem;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.family.FamilyLevel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class t extends YYFrameLayout {

    @NotNull
    private final com.yy.hiyo.channel.component.setting.callback.e a;

    @NotNull
    private final com.yy.hiyo.channel.databinding.y1 b;

    @Nullable
    private GroupItemListAdapter<IGroupItem<?>> c;
    private boolean d;
    private boolean f;
    private boolean g;
    private boolean h;

    @Nullable
    private ChannelInfo i;

    public static final class a implements com.yy.appbase.callback.b<com.yy.hiyo.channel.plugins.family.base.c> {
        final /* synthetic */ t a;

        a(t r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(View r0) {
            c(r0);
        }

        private static final void c(View r0) {
            ToastUtils.r(com.yy.base.utils.x0.k(R.string.family_member_setting_desc));
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(com.yy.hiyo.channel.plugins.family.base.c r1, Object[] r2) {
            b(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void b(@NotNull com.yy.hiyo.channel.plugins.family.base.c r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r5, "ext");
            if (r4.m() == false) goto L8;
            YYTextView r6 = t.Ac(this.a).v;
            Intrinsics.checkNotNullExpressionValue(r6, "binding.memberLvSetting");
            com.yy.weight.extensions.k.Y(r6);
            YYRelativeLayout r7 = t.Ac(this.a).w;
            Intrinsics.checkNotNullExpressionValue(r7, "binding.memberLvSettingRl");
            com.yy.weight.extensions.k.Y(r7);
            if (((int) r4.e()) >= FamilyLevel.FAMILY_LEVEL_SILVER.getValue()) goto L9;
            t.Ac(this.a).A.setTextColor(com.yy.base.utils.i.e("#C8CCD1"));
            t.Ac(this.a).B.setTextColor(com.yy.base.utils.i.e("#C8CCD1"));
            YYImageView r8 = t.Ac(this.a).l;
            com.yy.hiyo.channel.utils.d r0 = com.yy.hiyo.channel.utils.d.a;
            Drawable r1 = com.yy.base.utils.x0.e(R.drawable.icon_arrow_right_1);
            Intrinsics.checkNotNullExpressionValue(r1, "getDrawable(R.drawable.icon_arrow_right_1)");
            r8.setImageDrawable(r0.a(r1, com.yy.base.utils.i.e("#C8CCD1")));
            t.Ac(this.a).w.setOnClickListener(new s());
            return;
        L9:
            return;
        }
    }

    public t(@NotNull Context r5, @NotNull com.yy.hiyo.channel.component.setting.callback.e r6) {
        Intrinsics.checkNotNullParameter(r5, "context");
        Intrinsics.checkNotNullParameter(r6, "uiCallback");
        super(r5);
        this.a = r6;
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.databinding.y1 r8 = com.yy.hiyo.channel.databinding.y1.c(r2, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…elManageBinding::inflate)");
        this.b = r8;
        this.g = true;
        this.h = true;
        LinearLayoutManager r0 = new LinearLayoutManager(r5);
        r0.setReverseLayout(true);
        r0.setOrientation(0);
        r8.c.setLayoutManager(r0);
        GroupItemListAdapter<IGroupItem<?>> r9 = new GroupItemListAdapter(null);
        this.c = r9;
        r8.c.setAdapter(r9);
        Bc();
        Sc();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r10 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r8 = com.yy.hiyo.channel.databinding.y1.c(r10, this, true);
        goto L7
    }

    public static final /* synthetic */ com.yy.hiyo.channel.databinding.y1 Ac(t r0) {
        return r0.b;
    }

    private final void Bc() {
        this.b.d.setOnClickListener(new i(this));
        this.b.b.setOnClickListener(new j(this));
        this.b.x.setOnClickListener(new k(this));
        this.b.n.setOnClickListener(new l(this));
        this.b.o.setOnClickListener(new m(this));
        this.b.k.setOnClickListener(new n(this));
        this.b.C.setOnClickListener(new o(this));
        this.b.w.setOnClickListener(new p(this));
    }

    private static final void Cc(t r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.A2();
    }

    private static final void Ec(t r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.pl();
    }

    private static final void Fc(t r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.pK();
    }

    private static final void Ic(t r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.Uc(!r0.d);
        r0.a.nr(r0.d);
    }

    private static final void Jc(t r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.I3(!r0.f);
    }

    private static final void Kc(t r5, View r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        boolean r7 = r5.g;
        if (r7 == false) goto L13;
        ChannelInfo r4 = r5.i;
        if (r4 != null) goto L7;
    L9:
        boolean r8 = false;
    L10:
        if (r8 == false) goto L13;
        com.yy.framework.core.ui.dialog.frame.h r9 = new com.yy.framework.core.ui.dialog.frame.h(r5.getContext());
        com.yy.appbase.ui.dialog.k0 r10 = new com.yy.appbase.ui.dialog.k0(com.yy.base.utils.x0.k(R.string.tips_channel_voice_enter_mode_close_ban), true, null);
        r10.f(false);
        r9.x(r10);
        return;
    L7:
        if (r4.voiceEnterMode != 2) goto L9;
        r8 = true;
    L13:
        id(r5, !r7, false, 2, null);
        r5.a.RL(r5.g);
    }

    private static final void Mc(t r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.hM();
    }

    private static final void Nc(t r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.yy();
    }

    private final void Sc() {
        SimpleTitleBar r0 = this.b.z;
        r0.setLeftTitle(com.yy.base.utils.x0.k(R.string.title_channel_group_manage));
        r0.C3(R.drawable.icon_nav_back, new q(this));
    }

    private static final void Tc(t r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.onBack();
    }

    private static final void cd(t r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        boolean r3 = !r1.h;
        r1.h = r3;
        YYImageView r0 = r1.b.t;
        if (r3 == false) goto L5;
        int r4 = R.drawable.icon_on;
    L6:
        r0.setImageDrawable(com.yy.base.utils.x0.e(r4));
        r1.a.af(r1.h);
        return;
    L5:
        r4 = R.drawable.icon_off;
        goto L6
    }

    private final void dd(ChannelInfo r3) {
        if (r3.isFamily() == false) goto L6;
        com.yy.hiyo.channel.plugins.family.base.n r0 = (com.yy.hiyo.channel.plugins.family.base.n) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.family.base.n.class);
        String r4 = r3.pid;
        Intrinsics.checkNotNullExpressionValue(r4, "info.pid");
        r0.H0(r4, new a(this));
        return;
    }

    public static /* synthetic */ void gc(t r0, View r1) {
        Mc(r0, r1);
    }

    public static /* synthetic */ void hc(t r0, View r1) {
        Fc(r0, r1);
    }

    private final void hd(boolean r5, boolean r6) {
        this.g = r5;
        ChannelInfo r7 = this.i;
        if (r7 != null) goto L5;
    L7:
        boolean r3 = false;
    L8:
        if (r3 == false) goto L10;
    L9:
        this.g = true;
    L24:
        YYImageView r8 = this.b.k;
        if (this.g == false) goto L27;
        int r9 = R.drawable.icon_on;
    L28:
        r8.setImageDrawable(com.yy.base.utils.x0.e(r9));
        return;
    L27:
        r9 = R.drawable.icon_off;
        goto L28
    L10:
        if (r6 == false) goto L24;
        if (r7 == null) goto L13;
        Integer r10 = Integer.valueOf(r7.openVoiceChatMode);
    L14:
        if (r10 != null) goto L17;
    L19:
        if (r10 == null) goto L24;
        if (r10.intValue() != 2) goto L24;
    L17:
        if (r10.intValue() != 1) goto L19;
        this.g = false;
        goto L24
    L13:
        r10 = null;
        goto L14
    L5:
        if (r7.voiceEnterMode != 2) goto L7;
        r3 = true;
        goto L8
    }

    static /* synthetic */ void id(t r0, boolean r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = false;
    L5:
        r0.hd(r1, r2);
    }

    public static /* synthetic */ void jc(t r0, View r1) {
        Cc(r0, r1);
    }

    public static /* synthetic */ void lc(t r0, View r1) {
        Ec(r0, r1);
    }

    public static /* synthetic */ void mc(t r0, View r1) {
        Jc(r0, r1);
    }

    public static /* synthetic */ void pc(t r0, View r1) {
        Tc(r0, r1);
    }

    public static /* synthetic */ void qc(t r0, View r1) {
        Ic(r0, r1);
    }

    public static /* synthetic */ void uc(t r0, View r1) {
        Nc(r0, r1);
    }

    public static /* synthetic */ void wc(t r0, View r1) {
        Kc(r0, r1);
    }

    public static /* synthetic */ void xc(t r0, View r1) {
        cd(r0, r1);
    }

    public final void Oc(@NotNull ChannelInfo r8, int r9, int r10, boolean r11) {
        Intrinsics.checkNotNullParameter(r8, "info");
        this.i = r8;
        if (r10 != 1) goto L5;
        boolean r12 = true;
    L6:
        SimpleTitleBar r2 = this.b.z;
        if (r12 == false) goto L9;
        int r3 = R.string.title_channel_group_manage;
    L10:
        r2.setLeftTitle(com.yy.base.utils.x0.k(r3));
        int r4 = 8;
        com.yy.hiyo.channel.databinding.y1 r5 = this.b;
        if (r9 != 15) goto L52;
        YYTextView r6 = r5.f;
        if (r12 == true) goto L15;
    L17:
        if (r12 == false) goto L19;
        int r7 = R.string.btn_new_profile_disband_channel;
    L20:
        r6.setText(r7);
        if (r12 == true) goto L23;
        this.b.d.setVisibility(0);
    L33:
        YYRelativeLayout r13 = this.b.b;
        if (r12 == true) goto L36;
    L38:
        int r14 = 8;
    L39:
        r13.setVisibility(r14);
        YYRelativeLayout r15 = this.b.u;
        if (r12 == false) goto L42;
        int r16 = 0;
    L43:
        r15.setVisibility(r16);
        YYTextView r17 = this.b.E;
        if (r12 == false) goto L46;
        int r18 = 0;
    L47:
        r17.setVisibility(r18);
        YYRelativeLayout r19 = this.b.C;
        if (r12 == false) goto L50;
        int r20 = 0;
    L51:
        r19.setVisibility(r20);
    L53:
        YYRelativeLayout r21 = this.b.s;
        Intrinsics.checkNotNullExpressionValue(r21, "binding.managerPlayBgm");
        if (r12 == false) goto L58;
        if (r9 != 15) goto L57;
        r11 = true;
        goto L58
    L57:
        r11 = false;
    L58:
        if (r11 == false) goto L63;
        if (r21.getVisibility() == 0) goto L66;
        r21.setVisibility(0);
    L66:
        if (r9 < 10) goto L80;
        YYTextView r22 = this.b.E;
        if (r12 == false) goto L70;
        int r110 = 0;
    L71:
        r22.setVisibility(r110);
        YYRelativeLayout r23 = this.b.u;
        if (r12 == false) goto L74;
        int r111 = 0;
    L75:
        r23.setVisibility(r111);
        YYRelativeLayout r24 = this.b.C;
        if (r12 == false) goto L78;
        int r112 = 0;
    L79:
        r24.setVisibility(r112);
    L81:
        YYRelativeLayout r25 = this.b.m;
        if (r12 == true) goto L84;
    L86:
        int r113 = 8;
    L87:
        r25.setVisibility(r113);
        YYRelativeLayout r26 = this.b.x;
        if (Intrinsics.c(r8.source, "hago.game") == true) goto L91;
        r4 = 0;
    L91:
        r26.setVisibility(r4);
        ed(r8.speakMode);
        gd(r8.voiceEnterMode);
        Yc(r8.isSameCity);
        dd(r8);
        int r27 = r8.openVoiceChatMode;
        if (r27 == 1) goto L96;
        if (r27 != 2) goto L97;
        id(this, true, false, 2, null);
    L97:
        int r28 = r8.joinMode;
        if (r28 == 1) goto L102;
        if (r28 != 2) goto L102;
        Uc(true);
        return;
    L102:
        Uc(false);
        return;
    L96:
        id(this, false, false, 2, null);
        goto L97
    L84:
        if (Intrinsics.c(r8.source, "hago.game") == true) goto L86;
        r113 = 0;
        goto L87
    L78:
        r112 = 8;
        goto L79
    L74:
        r111 = 8;
        goto L75
    L70:
        r110 = 8;
        goto L71
    L80:
        this.b.E.setVisibility(8);
        this.b.C.setVisibility(8);
        goto L81
    L63:
        if (r21.getVisibility() == 8) goto L66;
        r21.setVisibility(8);
        goto L66
    L50:
        r20 = 8;
        goto L51
    L46:
        r18 = 8;
        goto L47
    L42:
        r16 = 8;
        goto L43
    L36:
        if (Intrinsics.c(r8.source, "hago.game") == true) goto L38;
        r14 = 0;
        goto L39
    L23:
        if (r8.isFamily() == false) goto L27;
        boolean r29 = com.yy.base.utils.d1.g("family_channel_delete_show", false);
        YYRelativeLayout r30 = this.b.d;
        if (r29 == true) goto L29;
    L30:
        int r31 = 8;
    L31:
        r30.setVisibility(r31);
    L29:
        r31 = 0;
        goto L31
    L27:
        boolean r32 = com.yy.base.utils.d1.g("normal_channel_delete_show", false);
        r30 = this.b.d;
        if (r32 == false) goto L30;
    L19:
        r7 = R.string.btn_new_profile_disband_room;
        goto L20
    L15:
        if (r8.isFamily() == false) goto L17;
        r7 = R.string.btn_disband_family;
        goto L20
    L52:
        r5.d.setVisibility(8);
        goto L53
    L9:
        r3 = R.string.title_manage_room;
        goto L10
    L5:
        r12 = false;
        goto L6
    }

    public final void Uc(boolean r2) {
        this.d = r2;
        YYImageView r0 = this.b.n;
        if (r2 == false) goto L5;
        int r3 = R.drawable.icon_on;
    L6:
        r0.setImageDrawable(com.yy.base.utils.x0.e(r3));
        return;
    L5:
        r3 = R.drawable.icon_off;
        goto L6
    }

    public final void Vc(boolean r2) {
        RecycleImageView r0 = this.b.p;
        if (r2 == false) goto L5;
        int r3 = 0;
    L6:
        r0.setVisibility(r3);
        return;
    L5:
        r3 = 8;
        goto L6
    }

    public final void Yc(boolean r2) {
        this.f = r2;
        YYImageView r0 = this.b.o;
        if (r0 == null) goto L9;
        if (r2 == false) goto L6;
        int r3 = R.drawable.icon_on;
    L7:
        r0.setImageDrawable(com.yy.base.utils.x0.e(r3));
        return;
    L6:
        r3 = R.drawable.icon_off;
        goto L7
    }

    public final void ad(boolean r2) {
        YYRelativeLayout r0 = this.b.q;
        if (r2 == false) goto L5;
        int r3 = 0;
    L6:
        r0.setVisibility(r3);
        return;
    L5:
        r3 = 8;
        goto L6
    }

    public final void bd(int r4) {
        if (r4 != 2) goto L7;
        YYRelativeLayout r5 = this.b.s;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.managerPlayBgm");
        if (r5.getVisibility() == 8) goto L18;
        r5.setVisibility(8);
        return;
    L18:
        return;
    L7:
        YYRelativeLayout r1 = this.b.s;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.managerPlayBgm");
        boolean r2 = false;
        if (r1.getVisibility() == 0) goto L10;
        r1.setVisibility(0);
    L10:
        if (r4 != 0) goto L12;
        r2 = true;
    L12:
        this.h = r2;
        YYImageView r6 = this.b.t;
        if (r2 == false) goto L15;
        int r0 = R.drawable.icon_on;
    L16:
        r6.setImageDrawable(com.yy.base.utils.x0.e(r0));
        this.b.t.setOnClickListener(new r(this));
        return;
    L15:
        r0 = R.drawable.icon_off;
        goto L16
    }

    public final void ed(int r3) {
        if (r3 != 1) goto L5;
    L12:
        YYTextView r4 = this.b.y;
        String r0 = com.yy.base.utils.x0.k(R.string.summary_group_free_speech);
    L13:
        r4.setText(r0);
        return;
    L5:
        if (r3 != 2) goto L7;
        r4 = this.b.y;
        int r1 = R.string.summary_group_guest_ban_speak;
    L11:
        r0 = com.yy.base.utils.x0.k(r1);
        goto L13
    L7:
        if (r3 != 3) goto L12;
        r4 = this.b.y;
        r1 = R.string.summary_group_all_ban_speak;
        goto L11
    }

    public final void gd(int r5) {
        int r0 = R.string.summary_channel_voice_chat_free;
        if (r5 == 0) goto L10;
        if (r5 != 1) goto L6;
        YYTextView r6 = this.b.D;
        r0 = R.string.summary_channel_group_voice_chat_members;
    L11:
        r6.setText(com.yy.base.utils.x0.k(r0));
        hd(false, true);
        return;
    L6:
        if (r5 != 2) goto L10;
        this.b.D.setText(com.yy.base.utils.x0.k(R.string.summary_channel_group_voice_chat_master));
        id(this, true, false, 2, null);
        return;
    L10:
        r6 = this.b.D;
        goto L11
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setMasterPreviewData(@NotNull List<? extends IGroupItem<?>> r2) {
        Intrinsics.checkNotNullParameter(r2, "items");
        GroupItemListAdapter<IGroupItem<?>> r0 = this.c;
        if (r0 == null) goto L6;
        r0.setData(r2);
        return;
    }
}
