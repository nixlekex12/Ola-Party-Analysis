package com.yy.hiyo.channel.component.setting.controller;

import android.content.Context;
import android.os.Message;
import com.live.party.R;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.FamilyGateInfo;
import com.yy.hiyo.channel.component.setting.page.x1;
import com.yy.hiyo.channel.component.setting.viewmodel.GroupSettingViewModel;
import com.yy.hiyo.channel.component.setting.window.FamilySettingWindow;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends com.yy.framework.core.k implements com.yy.hiyo.channel.component.setting.callback.o {

    @Nullable
    private FamilySettingWindow a;

    @Nullable
    private GroupSettingViewModel b;

    @NotNull
    private String c;

    @NotNull
    private final FamilyGateInfo d;
    private int f;

    public static final class a implements com.yy.hiyo.channel.base.service.y.c {
        final /* synthetic */ j a;

        a(j r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
            com.yy.base.logger.m.d(com.yy.appbase.extensions.b.a(this), "familySetting initData error errorCode" + r2, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void b(@Nullable String r4, @Nullable ChannelDetailInfo r5) {
            if (r5 == null) goto L7;
            ChannelInfo r6 = r5.baseInfo;
            if (r6 == null) goto L8;
            j r7 = this.a;
            j.tO(r7).setDuration(r6.joinActiveTime);
            j.tO(r7).setWealth(r6.joinPayLevel);
            j.tO(r7).setActiveDay(r6.joinActiveDays);
            j.tO(r7).setActiveMic(r6.joinActiveMic);
            j.tO(r7).setOpen(Boolean.valueOf(!r6.joinConditionOr.booleanValue()));
            j.wO(r7);
            return;
        L8:
            return;
        }
    }

    public static final class b implements com.yy.hiyo.channel.creator.widget.j.a {
        final /* synthetic */ List<Long> a;
        final /* synthetic */ j b;

        public static final class a implements com.yy.hiyo.channel.base.service.y.k {
            final /* synthetic */ j a;
            final /* synthetic */ long b;

            a(j r1, long r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // com.yy.hiyo.channel.base.service.y.k
            public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
                com.yy.base.logger.m.d(com.yy.appbase.extensions.b.a(this), "changeFamilyGate weath", new Object[0]);
            }

            @Override // com.yy.hiyo.channel.base.service.y.k
            public void b(@Nullable com.yy.hiyo.channel.base.service.j r3) {
                j.tO(this.a).setActiveDay(this.b);
                if (j.vO(this.a) == null) goto L10;
                FamilySettingWindow r4 = j.vO(this.a);
                if (r4 == null) goto L11;
                x1 r5 = r4.getPage();
                if (r5 == null) goto L12;
                r5.setActiveDays(this.b);
                return;
            L12:
                return;
            L11:
                return;
            }
        }

        b(List<Long> r1, j r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.creator.widget.j.a
        public void a(int r15) {
            long r12 = this.a.get(r15).longValue();
            FamilyGateInfo r16 = new FamilyGateInfo(0, 0, r12, 0, null, 27, null);
            GroupSettingViewModel r0 = j.uO(this.b);
            if (r0 == null) goto L6;
            r0.g(r16, new a(this.b, r12));
            return;
        }
    }

    public static final class c implements com.yy.hiyo.channel.creator.widget.j.a {
        final /* synthetic */ List<Long> a;
        final /* synthetic */ j b;

        public static final class a implements com.yy.hiyo.channel.base.service.y.k {
            final /* synthetic */ j a;
            final /* synthetic */ long b;

            a(j r1, long r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // com.yy.hiyo.channel.base.service.y.k
            public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
                com.yy.base.logger.m.d(com.yy.appbase.extensions.b.a(this), "changeFamilyGate weath", new Object[0]);
            }

            @Override // com.yy.hiyo.channel.base.service.y.k
            public void b(@Nullable com.yy.hiyo.channel.base.service.j r3) {
                j.tO(this.a).setActiveMic(this.b);
                if (j.vO(this.a) == null) goto L10;
                FamilySettingWindow r4 = j.vO(this.a);
                if (r4 == null) goto L11;
                x1 r5 = r4.getPage();
                if (r5 == null) goto L12;
                r5.setActiveMic(this.b);
                return;
            L12:
                return;
            L11:
                return;
            }
        }

        c(List<Long> r1, j r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.creator.widget.j.a
        public void a(int r15) {
            long r12 = this.a.get(r15).longValue();
            FamilyGateInfo r16 = new FamilyGateInfo(0, 0, 0, r12, null, 23, null);
            GroupSettingViewModel r0 = j.uO(this.b);
            if (r0 == null) goto L6;
            r0.g(r16, new a(this.b, r12));
            return;
        }
    }

    public static final class d implements com.yy.hiyo.channel.creator.widget.j.a {
        final /* synthetic */ List<Long> a;
        final /* synthetic */ j b;

        public static final class a implements com.yy.hiyo.channel.base.service.y.k {
            final /* synthetic */ j a;
            final /* synthetic */ long b;

            a(j r1, long r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // com.yy.hiyo.channel.base.service.y.k
            public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
                com.yy.base.logger.m.d(com.yy.appbase.extensions.b.a(this), "changeFamilyGate weath", new Object[0]);
            }

            @Override // com.yy.hiyo.channel.base.service.y.k
            public void b(@Nullable com.yy.hiyo.channel.base.service.j r3) {
                j.tO(this.a).setDuration(this.b);
                if (j.vO(this.a) == null) goto L10;
                com.yy.hiyo.channel.cbase.channelhiido.a.a.b5(String.valueOf(this.b));
                FamilySettingWindow r4 = j.vO(this.a);
                if (r4 == null) goto L11;
                x1 r5 = r4.getPage();
                if (r5 == null) goto L12;
                r5.setDurationLv(this.b);
                return;
            L12:
                return;
            L11:
                return;
            }
        }

        d(List<Long> r1, j r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.creator.widget.j.a
        public void a(int r15) {
            long r12 = this.a.get(r15).longValue();
            FamilyGateInfo r16 = new FamilyGateInfo(0, r12, 0, 0, j.tO(this.b).isOpen(), 13, null);
            GroupSettingViewModel r0 = j.uO(this.b);
            if (r0 == null) goto L6;
            r0.g(r16, new a(this.b, r12));
            return;
        }
    }

    public static final class e implements com.yy.hiyo.channel.base.service.y.k {
        final /* synthetic */ j a;
        final /* synthetic */ boolean b;

        e(j r1, boolean r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.y.k
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
            FamilySettingWindow r5 = j.vO(this.a);
            if (r5 == null) goto L7;
            x1 r6 = r5.getPage();
            if (r6 == null) goto L7;
            r6.Bc(true);
        L7:
            com.yy.base.logger.m.d(com.yy.appbase.extensions.b.a(this), "changeFamilyGate weath", new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.y.k
        public void b(@Nullable com.yy.hiyo.channel.base.service.j r2) {
            j.tO(this.a).setOpen(Boolean.valueOf(this.b));
            FamilySettingWindow r3 = j.vO(this.a);
            if (r3 == null) goto L8;
            x1 r4 = r3.getPage();
            if (r4 == null) goto L8;
            r4.Bc(true);
        L8:
            if (j.vO(this.a) == null) goto L15;
            FamilySettingWindow r5 = j.vO(this.a);
            if (r5 == null) goto L16;
            x1 r6 = r5.getPage();
            if (r6 == null) goto L17;
            r6.Ic(this.b);
            return;
        L17:
            return;
        L16:
            return;
        }
    }

    public static final class f implements com.yy.hiyo.channel.creator.widget.j.a {
        final /* synthetic */ List<Long> a;
        final /* synthetic */ j b;

        public static final class a implements com.yy.hiyo.channel.base.service.y.k {
            final /* synthetic */ j a;
            final /* synthetic */ long b;

            a(j r1, long r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // com.yy.hiyo.channel.base.service.y.k
            public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
                com.yy.base.logger.m.d(com.yy.appbase.extensions.b.a(this), "changeFamilyGate weath", new Object[0]);
            }

            @Override // com.yy.hiyo.channel.base.service.y.k
            public void b(@Nullable com.yy.hiyo.channel.base.service.j r3) {
                j.tO(this.a).setWealth(this.b);
                com.yy.hiyo.channel.cbase.channelhiido.a.a.G4(String.valueOf(this.b));
                if (j.vO(this.a) == null) goto L10;
                FamilySettingWindow r4 = j.vO(this.a);
                if (r4 == null) goto L11;
                x1 r5 = r4.getPage();
                if (r5 == null) goto L12;
                r5.setWeathLv(this.b);
                return;
            L12:
                return;
            L11:
                return;
            }
        }

        f(List<Long> r1, j r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.creator.widget.j.a
        public void a(int r15) {
            long r12 = this.a.get(r15).longValue();
            FamilyGateInfo r16 = new FamilyGateInfo(r12, 0, 0, 0, j.tO(this.b).isOpen(), 14, null);
            GroupSettingViewModel r0 = j.uO(this.b);
            if (r0 == null) goto L6;
            r0.g(r16, new a(this.b, r12));
            return;
        }
    }

    public j(@NotNull com.yy.framework.core.m r13) {
        Intrinsics.checkNotNullParameter(r13, "env");
        super(r13);
        this.c = "";
        this.d = new FamilyGateInfo(0, 0, 0, 0, Boolean.FALSE, 15, null);
        this.f = -1;
    }

    private final void initView() {
        FamilySettingWindow r0 = this.a;
        if (r0 == null) goto L7;
        x1 r1 = r0.getPage();
        if (r1 == null) goto L7;
        r1.Fc();
    L7:
        FamilySettingWindow r2 = this.a;
        if (r2 == null) goto L12;
        x1 r3 = r2.getPage();
        if (r3 == null) goto L12;
        r3.shouldDelayChildPressedState();
    L12:
        FamilySettingWindow r4 = this.a;
        if (r4 == null) goto L17;
        x1 r5 = r4.getPage();
        if (r5 == null) goto L17;
        r5.setDurationLv(this.d.getDuration());
    L17:
        FamilySettingWindow r6 = this.a;
        if (r6 == null) goto L22;
        x1 r7 = r6.getPage();
        if (r7 == null) goto L22;
        r7.setWeathLv(this.d.getWealth());
    L22:
        FamilySettingWindow r8 = this.a;
        if (r8 == null) goto L27;
        x1 r9 = r8.getPage();
        if (r9 == null) goto L27;
        r9.setActiveDays(this.d.getActiveDay());
    L27:
        FamilySettingWindow r10 = this.a;
        if (r10 == null) goto L32;
        x1 r11 = r10.getPage();
        if (r11 == null) goto L32;
        r11.setActiveMic(this.d.getActiveMic());
    L32:
        FamilySettingWindow r12 = this.a;
        if (r12 == null) goto L41;
        x1 r13 = r12.getPage();
        if (r13 == null) goto L41;
        Boolean r14 = this.d.isOpen();
        if (r14 == null) goto L39;
        boolean r15 = r14.booleanValue();
    L40:
        r13.Ic(r15);
        goto L41
    L39:
        r15 = false;
    L41:
        int r16 = this.f;
        if (r16 != 10) goto L44;
        return;
    L44:
        if (r16 == 15) goto L52;
        FamilySettingWindow r17 = this.a;
        if (r17 == null) goto L53;
        x1 r18 = r17.getPage();
        if (r18 == null) goto L54;
        r18.Jc();
        return;
    L54:
        return;
    L53:
        return;
    }

    public static final /* synthetic */ FamilyGateInfo tO(j r0) {
        return r0.d;
    }

    public static final /* synthetic */ GroupSettingViewModel uO(j r0) {
        return r0.b;
    }

    public static final /* synthetic */ FamilySettingWindow vO(j r0) {
        return r0.a;
    }

    public static final /* synthetic */ void wO(j r0) {
        r0.initView();
    }

    private final void xO(Message r4) {
        FamilySettingWindow r0 = this.a;
        if (r0 == null) goto L5;
        this.mWindowMgr.p(false, r0);
    L5:
        Object r1 = r4.obj;
        Intrinsics.f(r1, "null cannot be cast to non-null type kotlin.String");
        this.c = (String) r1;
        this.f = r4.arg1;
        Context r2 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r2, "mContext");
        FamilySettingWindow r5 = new FamilySettingWindow(r2, this);
        this.a = r5;
        this.mWindowMgr.r(r5, true);
        com.yy.hiyo.channel.cbase.channelhiido.a.a.K4();
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.o
    public void Bh(boolean r14) {
        FamilyGateInfo r12 = new FamilyGateInfo(0, 0, 0, 0, Boolean.valueOf(r14), 15, null);
        FamilySettingWindow r0 = this.a;
        if (r0 == null) goto L7;
        x1 r1 = r0.getPage();
        if (r1 == null) goto L7;
        r1.Bc(false);
    L7:
        GroupSettingViewModel r2 = this.b;
        if (r2 == null) goto L11;
        r2.g(r12, new e(this, r14));
        return;
    }

    public final void G() {
        GroupSettingViewModel r0 = new GroupSettingViewModel(this.c);
        this.b = r0;
        r0.z(new a(this));
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.o
    public void XD() {
        com.yy.hiyo.channel.cbase.channelhiido.a.a.a5();
        Context r1 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r1, "mContext");
        com.yy.hiyo.channel.creator.widget.j r0 = new com.yy.hiyo.channel.creator.widget.j(r1);
        r0.showBlackMask(true);
        List<Long> r2 = com.yy.hiyo.channel.base.config.a.a.c();
        r0.setMCallback(new f(r2, this));
        String r3 = x0.k(R.string.tips_vip_msg);
        Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string.tips_vip_msg)");
        r0.setTitle(r3);
        r0.setData(r2);
        r0.setSelection(this.d.getWealth());
        FamilySettingWindow r4 = this.a;
        if (r4 == null) goto L8;
        com.yy.framework.core.ui.e0 r5 = r4.getPanelLayer();
        if (r5 == null) goto L9;
        r5.xc(r0, false);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.o
    public void cj() {
        Context r1 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r1, "mContext");
        com.yy.hiyo.channel.creator.widget.j r0 = new com.yy.hiyo.channel.creator.widget.j(r1);
        r0.showBlackMask(true);
        List<Long> r2 = com.yy.hiyo.channel.base.config.a.a.b();
        r0.setMCallback(new c(r2, this));
        String r3 = x0.k(R.string.tips_mic_duration);
        Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string.tips_mic_duration)");
        r0.setTitle(r3);
        r0.setData(r2);
        r0.setSelection(this.d.getActiveMic());
        FamilySettingWindow r4 = this.a;
        if (r4 == null) goto L8;
        com.yy.framework.core.ui.e0 r5 = r4.getPanelLayer();
        if (r5 == null) goto L9;
        r5.xc(r0, false);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.o
    public void gM() {
        Context r1 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r1, "mContext");
        com.yy.hiyo.channel.creator.widget.j r0 = new com.yy.hiyo.channel.creator.widget.j(r1);
        r0.showBlackMask(true);
        List<Long> r2 = com.yy.hiyo.channel.base.config.a.a.a();
        r0.setMCallback(new b(r2, this));
        String r3 = x0.k(R.string.tips_active_day);
        Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string.tips_active_day)");
        r0.setTitle(r3);
        r0.setData(r2);
        r0.setSelection(this.d.getActiveDay());
        FamilySettingWindow r4 = this.a;
        if (r4 == null) goto L8;
        com.yy.framework.core.ui.e0 r5 = r4.getPanelLayer();
        if (r5 == null) goto L9;
        r5.xc(r0, false);
        return;
    L9:
        return;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r3) {
        super.handleMessage(r3);
        if (r3 == null) goto L5;
        Integer r0 = Integer.valueOf(r3.what);
    L6:
        int r1 = com.yy.appbase.a.d.r;
        if (r0 != null) goto L10;
        return;
    L10:
        if (r0.intValue() != r1) goto L13;
        xO(r3);
        G();
        return;
    L13:
        return;
    L5:
        r0 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.o
    public void ih() {
        com.yy.hiyo.channel.cbase.channelhiido.a.a.j4();
        Context r1 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r1, "mContext");
        com.yy.hiyo.channel.creator.widget.j r0 = new com.yy.hiyo.channel.creator.widget.j(r1);
        r0.showBlackMask(true);
        List<Long> r2 = com.yy.hiyo.channel.base.config.a.a.b();
        r0.setMCallback(new d(r2, this));
        String r3 = x0.k(R.string.tips_duration_level);
        Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string.tips_duration_level)");
        r0.setTitle(r3);
        r0.setData(r2);
        r0.setSelection(this.d.getDuration());
        FamilySettingWindow r4 = this.a;
        if (r4 == null) goto L8;
        com.yy.framework.core.ui.e0 r5 = r4.getPanelLayer();
        if (r5 == null) goto L9;
        r5.xc(r0, false);
        return;
    L9:
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(@Nullable com.yy.framework.core.y r4) {
        super.notify(r4);
        String r0 = null;
        if (r4 == null) goto L5;
        Integer r1 = Integer.valueOf(r4.a);
    L6:
        int r2 = com.yy.appbase.notify.a.I;
        if (r1 != null) goto L10;
        return;
    L10:
        if (r1.intValue() == r2) goto L12;
        return;
    L12:
        if (this.c.length() <= 0) goto L14;
        boolean r3 = true;
    L15:
        if (r3 == false) goto L26;
        Object r5 = r4.b;
        if ((r5 instanceof String) == false) goto L20;
        r0 = (String) r5;
    L20:
        if (Intrinsics.c(r0, this.c) == false) goto L27;
        FamilySettingWindow r6 = this.a;
        if (r6 == null) goto L28;
        this.mWindowMgr.p(false, r6);
        return;
    L28:
        return;
    L27:
        return;
    L26:
        return;
    L14:
        r3 = false;
        goto L15
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.setting.callback.o
    public void onBack() {
        this.mWindowMgr.o(true);
        this.a = null;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r1) {
        super.onWindowDetach(r1);
        this.a = null;
    }
}
