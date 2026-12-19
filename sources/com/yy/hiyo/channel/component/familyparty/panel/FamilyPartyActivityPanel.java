package com.yy.hiyo.channel.component.familyparty.panel;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.a0;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.base.service.familypartyactivity.FamilyPartyModuleData;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.channel.component.familyparty.panel.widget.FamilyPartyActivityConfigureLayout;
import com.yy.hiyo.channel.component.familyparty.panel.widget.FamilyPartyActivityConfirmLayout;
import com.yy.hiyo.channel.databinding.d0;
import com.yy.weight.extensions.k;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.familyparty.Act;
import net.ihago.money.api.familyparty.FamilyPartyConfigRes;
import net.ihago.money.api.familyparty.GetWeeklyPartyTimesRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class FamilyPartyActivityPanel extends YYConstraintLayout {

    @NotNull
    private static final a k = null;

    @NotNull
    private final d0 d;

    @Nullable
    private b f;

    @NotNull
    private final j g;

    @Nullable
    private AbsChannelWindow h;
    private int i;

    @NotNull
    private final j j;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface b {
        void a(@NotNull String r1);

        void b(@NotNull com.yy.hiyo.channel.component.familyparty.panel.a r1);
    }

    public static final class c implements FamilyPartyActivityConfigureLayout.b {
        final /* synthetic */ FamilyPartyActivityPanel a;

        c(FamilyPartyActivityPanel r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.familyparty.panel.widget.FamilyPartyActivityConfigureLayout.b
        public void a(@NotNull com.yy.hiyo.channel.component.familyparty.panel.a r3) {
            Intrinsics.checkNotNullParameter(r3, "info");
            FamilyPartyActivityConfigureLayout r0 = FamilyPartyActivityPanel.v3(this.a).f;
            Intrinsics.checkNotNullExpressionValue(r0, "binding.mLayoutConfigure");
            k.E(r0);
            FamilyPartyActivityPanel.v3(this.a).g.z3(r3, true);
            com.yy.hiyo.channel.base.service.familypartyactivity.b.a.f(r3.g(), r3.b());
        }
    }

    public static final class d implements FamilyPartyActivityConfirmLayout.a {
        final /* synthetic */ FamilyPartyActivityPanel a;

        public static final class a implements h0 {
            final /* synthetic */ FamilyPartyActivityPanel a;
            final /* synthetic */ Act b;

            a(FamilyPartyActivityPanel r1, Act r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // com.yy.appbase.ui.dialog.h0
            public void onCancel() {
            }

            @Override // com.yy.appbase.ui.dialog.h0
            public /* synthetic */ void onClose() {
                g0.a(this);
            }

            @Override // com.yy.appbase.ui.dialog.h0
            public /* synthetic */ void onDismiss() {
                g0.b(this);
            }

            @Override // com.yy.appbase.ui.dialog.h0
            public void onOk() {
                b r0 = this.a.getMActivityListener();
                if (r0 == null) goto L6;
                String r1 = this.b.act_id;
                Intrinsics.checkNotNullExpressionValue(r1, "act.act_id");
                r0.a(r1);
                return;
            }
        }

        d(FamilyPartyActivityPanel r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.familyparty.panel.widget.FamilyPartyActivityConfirmLayout.a
        public void a() {
            com.yy.hiyo.channel.base.service.familypartyactivity.d r0 = (com.yy.hiyo.channel.base.service.familypartyactivity.d) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.service.familypartyactivity.d.class);
            if (r0 == null) goto L7;
            FamilyPartyModuleData r1 = r0.N6();
            if (r1 == null) goto L7;
            Act r2 = r1.getActivity();
        L8:
            if (r2 == null) goto L10;
            f0 r3 = f0.b().e(x0.k(R.string.cancel_activity_message)).c(true).g(true).h(x0.k(R.string.cancel_activity_btn_no)).f(x0.k(R.string.cancel_activity_btn_yes)).d(new a(this.a, r2)).a();
            FamilyPartyActivityPanel.w3(this.a).x(r3);
            return;
        L10:
            FamilyPartyActivityConfigureLayout r4 = FamilyPartyActivityPanel.v3(this.a).f;
            Intrinsics.checkNotNullExpressionValue(r4, "binding.mLayoutConfigure");
            k.Y(r4);
            FamilyPartyActivityConfirmLayout r5 = FamilyPartyActivityPanel.v3(this.a).g;
            Intrinsics.checkNotNullExpressionValue(r5, "binding.mLayoutConfirm");
            k.E(r5);
            return;
        L7:
            r2 = null;
            goto L8
        }

        @Override // com.yy.hiyo.channel.component.familyparty.panel.widget.FamilyPartyActivityConfirmLayout.a
        public void b() {
            FamilyPartyActivityPanel r0 = this.a;
            r0.n7(FamilyPartyActivityPanel.y3(r0));
        }

        @Override // com.yy.hiyo.channel.component.familyparty.panel.widget.FamilyPartyActivityConfirmLayout.a
        public void c(@NotNull com.yy.hiyo.channel.component.familyparty.panel.a r2) {
            Intrinsics.checkNotNullParameter(r2, "configureInfo");
            com.yy.hiyo.channel.base.service.familypartyactivity.d r0 = (com.yy.hiyo.channel.base.service.familypartyactivity.d) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.service.familypartyactivity.d.class);
            if (r0 == null) goto L7;
            FamilyPartyModuleData r1 = r0.N6();
            if (r1 == null) goto L7;
            Act r3 = r1.getActivity();
        L8:
            if (r3 == null) goto L10;
            FamilyPartyActivityPanel r4 = this.a;
            r4.n7(FamilyPartyActivityPanel.y3(r4));
            return;
        L10:
            b r5 = this.a.getMActivityListener();
            if (r5 == null) goto L15;
            r5.b(r2);
            return;
        L15:
            return;
        L7:
            r3 = null;
            goto L8
        }
    }

    @SourceDebugExtension
    public static final class e implements y.c {
        final /* synthetic */ FamilyPartyActivityPanel a;
        final /* synthetic */ Act b;

        e(FamilyPartyActivityPanel r1, Act r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
            FamilyPartyActivityPanel.v3(this.a).g.B3(this.b, "", "");
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void b(@Nullable String r3, @Nullable ChannelDetailInfo r4) {
            com.yy.appbase.service.g0 r5 = (com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class);
            if (r4 == null) goto L7;
            ChannelInfo r0 = r4.baseInfo;
            if (r0 == null) goto L7;
            long r1 = r0.ownerUid;
        L8:
            UserInfoKS r6 = r5.u3(r1);
            Intrinsics.checkNotNullExpressionValue(r6, "serviceOf<IUserInfoServi…baseInfo?.ownerUid ?: 0L)");
            FamilyPartyActivityConfirmLayout r2 = FamilyPartyActivityPanel.v3(this.a).g;
            Act r7 = this.b;
            String r8 = r6.avatar;
            if (r4 == null) goto L13;
            ChannelInfo r9 = r4.baseInfo;
            if (r9 == null) goto L13;
            String r10 = r9.name;
        L14:
            r2.B3(r7, r8, r10);
            return;
        L13:
            r10 = null;
        L7:
            r1 = 0;
            goto L8
        }
    }

    static {
        k = new a(null);
    }

    public FamilyPartyActivityPanel(@Nullable final Context r5) {
        super(r5);
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        LayoutInflater r2 = LayoutInflater.from(r1);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        d0 r0 = d0.b(r2, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r0, "bindingInflate(this, Fam…ityPanelBinding::inflate)");
        this.d = r0;
        this.g = kotlin.k.b(new FamilyPartyActivityPanel$mPanel$2(r5));
        this.j = kotlin.k.b(new FamilyPartyActivityPanel$mDialogLinkManager$2(r5));
        B3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r1, e);
        LayoutInflater r3 = LayoutInflater.from(r1);
        Intrinsics.checkNotNullExpressionValue(r3, "from(context)");
        r0 = d0.b(r3, this);
        goto L7
    }

    private final void B3() {
        setOnClickListener(new com.yy.hiyo.channel.component.familyparty.panel.c());
        setBackgroundColor(-657673);
        getMPanel().setShowAnim(getMPanel().createBottomShowAnimation());
        getMPanel().setHideAnim(getMPanel().createBottomHideAnimation());
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, -2);
        r0.addRule(12);
        getMPanel().setContent(this, r0);
        getMPanel().setCanHideOutside(false);
        getMPanel().showBlackMask(true);
        this.d.c.setOnClickListener(new com.yy.hiyo.channel.component.familyparty.panel.d(this));
        this.d.d.setOnClickListener(new com.yy.hiyo.channel.component.familyparty.panel.e(this));
        this.d.f.setMConfigureListener(new c(this));
        this.d.g.setMConfirmListener(new d(this));
    }

    private static final void C3(View r0) {
    }

    private static final void D3(FamilyPartyActivityPanel r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.n7(r0.h);
    }

    private static final void H3(FamilyPartyActivityPanel r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.z3();
    }

    private static final void J3(FamilyPartyActivityPanel r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.d.f.hide();
    }

    private final h getMDialogLinkManager() {
        return (h) this.j.getValue();
    }

    private final l getMPanel() {
        return (l) this.g.getValue();
    }

    public static /* synthetic */ void r3(FamilyPartyActivityPanel r0, View r1) {
        D3(r0, r1);
    }

    public static /* synthetic */ void s3(View r0) {
        C3(r0);
    }

    public static /* synthetic */ void t3(FamilyPartyActivityPanel r0) {
        J3(r0);
    }

    public static /* synthetic */ void u3(FamilyPartyActivityPanel r0, View r1) {
        H3(r0, r1);
    }

    public static final /* synthetic */ d0 v3(FamilyPartyActivityPanel r0) {
        return r0.d;
    }

    public static final /* synthetic */ h w3(FamilyPartyActivityPanel r0) {
        return r0.getMDialogLinkManager();
    }

    public static final /* synthetic */ AbsChannelWindow y3(FamilyPartyActivityPanel r0) {
        return r0.h;
    }

    private final void z3() {
        String r0 = UriProvider.U();
        ((i0) ServiceManagerProxy.getService(i0.class)).nO(r0);
    }

    public final void K3(@Nullable AbsChannelWindow r6, @Nullable ArrayList<MyJoinChannelItem> r7, @NotNull e0 r8, @Nullable FamilyPartyConfigRes r9) {
        Intrinsics.checkNotNullParameter(r8, "channel");
        Context r0 = getContext();
        MyJoinChannelItem r2 = null;
        Object r3 = null;
        if ((r0 instanceof FragmentActivity) == false) goto L5;
        FragmentActivity r1 = (FragmentActivity) r0;
    L6:
        if (r1 == null) goto L10;
        Window r4 = r1.getWindow();
        if (r4 == null) goto L10;
        r4.setSoftInputMode(48);
    L10:
        this.d.g.setFamilyChannel(r8);
        this.h = r6;
        com.yy.hiyo.channel.base.service.familypartyactivity.d r5 = (com.yy.hiyo.channel.base.service.familypartyactivity.d) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.service.familypartyactivity.d.class);
        if (r5 == null) goto L15;
        FamilyPartyModuleData r10 = r5.N6();
        if (r10 == null) goto L15;
        Act r11 = r10.getActivity();
    L17:
        if (r11 != null) goto L19;
        int r12 = 0;
    L20:
        this.i = r12;
        if (r12 == 0) goto L40;
        if (r12 != 1) goto L42;
        if (r7 == null) goto L36;
        Iterator<T> r13 = r7.iterator();
    L27:
        if (r13.hasNext() == false) goto L35;
        Object r14 = r13.next();
        String r15 = ((MyJoinChannelItem) r14).cid;
        if (r11 == null) goto L31;
        String r16 = r11.cid;
    L33:
        if (Intrinsics.c(r15, r16) == false) goto L27;
        r3 = r14;
        goto L35
    L31:
        r16 = null;
    L35:
        r2 = (MyJoinChannelItem) r3;
    L36:
        if (r2 != null) goto L38;
        com.yy.hiyo.channel.base.l r17 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        Intrinsics.e(r11);
        r17.tm(r11.cid).x().zb(new e(this, r11));
    L39:
        View r18 = this.d.f;
        String r19 = "binding.mLayoutConfigure";
    L41:
        Intrinsics.checkNotNullExpressionValue(r18, r19);
        k.E(r18);
        goto L42
    L38:
        this.d.g.B3(r11, r2.channelAvatar, r2.name);
    L42:
        if (r6 == null) goto L50;
        com.yy.framework.core.ui.e0 r20 = r6.getPanelLayer();
        if (r20 == null) goto L51;
        r20.xc(getMPanel(), false);
        return;
    L51:
        return;
    L50:
        return;
    L40:
        this.d.f.J3(r7, r8, r9);
        r18 = this.d.g;
        r19 = "binding.mLayoutConfirm";
        goto L41
    L19:
        r12 = 1;
    L15:
        r11 = null;
        goto L17
    L5:
        r1 = null;
        goto L6
    }

    @Nullable
    public final b getMActivityListener() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void n7(@Nullable AbsChannelWindow r3) {
        if (r3 == null) goto L6;
        com.yy.framework.core.ui.e0 r4 = r3.getPanelLayer();
        if (r4 == null) goto L6;
        r4.jc(getMPanel(), true);
    L6:
        Context r5 = getContext();
        Intrinsics.f(r5, "null cannot be cast to non-null type android.app.Activity");
        a0.a((Activity) r5);
        this.d.g.hide();
        u.X(new f(this), 300);
    }

    public final void setMActivityListener(@Nullable b r1) {
        this.f = r1;
    }

    public final void setWeeklyPartyTime(@NotNull GetWeeklyPartyTimesRes r4) {
        Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
        YYTextView r0 = this.d.h;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.mTvTimeRemain");
        k.Y(r0);
        this.d.h.setText(p1.q(x0.l(R.string.family_party_activity_modify_count_remain_tips, new Object[]{r4.times})));
    }
}
