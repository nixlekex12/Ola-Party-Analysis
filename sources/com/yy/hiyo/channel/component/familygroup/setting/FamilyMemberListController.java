package com.yy.hiyo.channel.component.familygroup.setting;

import android.content.Context;
import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.n;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.framework.core.ui.f;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.component.familygroup.setting.ui.FamilyMemberWindow;
import com.yy.hiyo.channel.component.familygroup.setting.ui.InActivityWindow;
import com.yy.hiyo.channel.component.familygroup.setting.ui.edit.FamilyEditMemberWindow;
import com.yy.hiyo.channel.family.FamilyMemberItemData;
import com.yy.hiyo.proto.r;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.family.ScoreType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class FamilyMemberListController extends k implements com.yy.hiyo.channel.component.familygroup.setting.callback.a {

    @Nullable
    private FamilyMemberWindow a;

    @Nullable
    private InActivityWindow b;

    @Nullable
    private FamilyEditMemberWindow c;

    @NotNull
    private final com.yy.hiyo.channel.family.b d;

    @NotNull
    private String f;

    @NotNull
    private final j g;

    public static final class a implements h0 {
        final /* synthetic */ FamilyMemberListController a;
        final /* synthetic */ com.yy.appbase.callback.b<Boolean> b;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.component.familygroup.setting.FamilyMemberListController$a$a, reason: collision with other inner class name */
        public static final class C1284a implements com.yy.appbase.callback.b<HashMap<Long, d1.r>> {
            final /* synthetic */ FamilyMemberListController a;
            final /* synthetic */ com.yy.appbase.callback.b<Boolean> b;

            C1284a(FamilyMemberListController r1, com.yy.appbase.callback.b<Boolean> r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // com.yy.appbase.callback.b
            public /* bridge */ /* synthetic */ void O1(HashMap<Long, d1.r> r1, Object[] r2) {
                a(r1, r2);
            }

            @Override // com.yy.appbase.callback.b
            public void W8(int r4, @Nullable String r5, @NotNull Object... r6) {
                Intrinsics.checkNotNullParameter(r6, "ext");
                FamilyMemberListController.yO(this.a).a();
                com.yy.appbase.callback.b<Boolean> r0 = this.b;
                if (r0 == null) goto L6;
                r0.W8(r4, r5, new Object[]{r6});
                return;
            }

            public void a(@Nullable HashMap<Long, d1.r> r2, @NotNull Object... r3) {
                Intrinsics.checkNotNullParameter(r3, "ext");
                FamilyMemberListController.yO(this.a).a();
                this.a.onBack();
                com.yy.appbase.callback.b<Boolean> r4 = this.b;
                if (r4 == null) goto L6;
                r4.O1(Boolean.TRUE, new Object[0]);
                return;
            }
        }

        a(FamilyMemberListController r1, com.yy.appbase.callback.b<Boolean> r2) {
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
            com.yy.hiyo.channel.family.b r0 = FamilyMemberListController.zO(this.a);
            String r1 = FamilyMemberListController.wO(this.a);
            Context r2 = FamilyMemberListController.xO(this.a);
            Intrinsics.checkNotNullExpressionValue(r2, "mContext");
            String r3 = x0.k(R.string.tips_set_failed);
            Intrinsics.checkNotNullExpressionValue(r3, "getString(\n             …_failed\n                )");
            r0.tC(r1, r2, r3, new C1284a(this.a, this.b));
        }
    }

    public static final class b implements h0 {
        final /* synthetic */ FamilyMemberListController a;
        final /* synthetic */ com.yy.appbase.callback.b<Boolean> b;

        public static final class a implements com.yy.appbase.callback.b<HashMap<Long, d1.r>> {
            final /* synthetic */ FamilyMemberListController a;
            final /* synthetic */ com.yy.appbase.callback.b<Boolean> b;

            a(FamilyMemberListController r1, com.yy.appbase.callback.b<Boolean> r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // com.yy.appbase.callback.b
            public /* bridge */ /* synthetic */ void O1(HashMap<Long, d1.r> r1, Object[] r2) {
                a(r1, r2);
            }

            @Override // com.yy.appbase.callback.b
            public void W8(int r4, @Nullable String r5, @NotNull Object... r6) {
                Intrinsics.checkNotNullParameter(r6, "ext");
                com.yy.appbase.callback.b<Boolean> r0 = this.b;
                if (r0 == null) goto L6;
                r0.W8(r4, r5, new Object[]{r6});
                return;
            }

            public void a(@Nullable HashMap<Long, d1.r> r2, @NotNull Object... r3) {
                Intrinsics.checkNotNullParameter(r3, "ext");
                ToastUtils.l(FamilyMemberListController.xO(this.a), R.string.tips_role_remove_success);
                com.yy.appbase.callback.b<Boolean> r4 = this.b;
                if (r4 == null) goto L6;
                r4.O1(Boolean.TRUE, new Object[0]);
                return;
            }
        }

        b(FamilyMemberListController r1, com.yy.appbase.callback.b<Boolean> r2) {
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
            com.yy.hiyo.channel.family.b r0 = FamilyMemberListController.zO(this.a);
            String r1 = FamilyMemberListController.wO(this.a);
            Context r2 = FamilyMemberListController.xO(this.a);
            Intrinsics.checkNotNullExpressionValue(r2, "mContext");
            String r3 = x0.k(R.string.tips_channel_remove_role_failed);
            Intrinsics.checkNotNullExpressionValue(r3, "getString(\n             …                        )");
            r0.Ft(r1, r2, r3, new a(this.a, this.b));
        }
    }

    public FamilyMemberListController(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "environment");
        super(r2);
        this.d = (com.yy.hiyo.channel.family.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.family.b.class);
        this.f = "";
        this.g = kotlin.k.b(FamilyMemberListController$page$2.INSTANCE);
    }

    private final void AO() {
        FamilyEditMemberWindow r0 = this.c;
        if (r0 == null) goto L6;
        f r1 = this.mWindowMgr;
        Intrinsics.e(r0);
        r1.p(true, r0);
        this.c = null;
        this.d.getData().cleanCacheData();
        return;
    }

    private final void BO() {
        InActivityWindow r0 = this.b;
        if (r0 == null) goto L6;
        f r1 = this.mWindowMgr;
        Intrinsics.e(r0);
        r1.p(true, r0);
        this.b = null;
        this.d.getData().cleanCacheData();
        return;
    }

    private final void CO() {
        FamilyMemberWindow r0 = this.a;
        if (r0 == null) goto L6;
        f r1 = this.mWindowMgr;
        Intrinsics.e(r0);
        r1.p(true, r0);
        this.a = null;
        return;
    }

    private final com.yy.hiyo.channel.component.familygroup.setting.data.a DO(final int r4, String r5) {
        return new com.yy.hiyo.channel.component.familygroup.setting.data.a(r4, r5, 3, new c(this, r4));
    }

    private static final void EO(FamilyMemberListController r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.d.getData().setSortType(r3);
        d.a.k(String.valueOf(r2.d.getData().getRole()), String.valueOf(r3));
        FamilyMemberWindow r4 = r2.a;
        if (r4 == null) goto L6;
        r4.wc();
        return;
    }

    private static final void FO(FamilyMemberListController r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        d.a.b(String.valueOf(r2.d.getData().getRole()), true);
        v.r().b(com.yy.appbase.a.d.l1, 1);
    }

    private static final void GO(FamilyMemberListController r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        d.a.b(String.valueOf(r2.d.getData().getRole()), false);
        v.r().b(com.yy.appbase.a.d.l1, 2);
    }

    private final void HO() {
        InActivityWindow r0 = this.b;
        boolean r1 = true;
        if (r0 == null) goto L12;
        if (r0 != null) goto L6;
    L8:
        r1 = false;
    L9:
        if (r1 == false) goto L11;
        return;
    L11:
        BO();
        return;
    L6:
        if (r0.uc() != true) goto L8;
    L12:
        FamilyEditMemberWindow r2 = this.c;
        if (r2 == null) goto L22;
        if (r2 != null) goto L16;
    L18:
        r1 = false;
    L19:
        if (r1 == false) goto L21;
        return;
    L21:
        AO();
        return;
    L16:
        if (r2.uc() != true) goto L18;
    L22:
        FamilyMemberWindow r3 = this.a;
        if (r3 == null) goto L35;
        if (r3 != null) goto L26;
    L28:
        r1 = false;
    L29:
        if (r1 == false) goto L31;
        return;
    L31:
        CO();
        return;
    L26:
        if (r3.uc() != true) goto L28;
    }

    private final void IO(com.yy.appbase.callback.b<Boolean> r9) {
        this.mDialogLinkManager.x(new f0(x0.l(R.string.tips_set_manager_dialog_content, new Object[]{Integer.valueOf(this.d.getData().getAddList().size())}), x0.k(R.string.dialog_btn_yes), x0.k(R.string.dialog_btn_no), true, true, new a(this, r9)));
    }

    private final void JO(boolean r8, com.yy.appbase.callback.b<Boolean> r9) {
        if (r8 == false) goto L5;
        String r10 = x0.l(R.string.title_family_remove_member, new Object[]{Integer.valueOf(this.d.getData().getDelList().size())});
    L6:
        this.mDialogLinkManager.x(new f0(r10, x0.k(R.string.dialog_btn_yes), x0.k(R.string.dialog_btn_no), true, true, new b(this, r9)));
        return;
    L5:
        r10 = x0.l(R.string.tips_del_act_dialog_content, new Object[]{Integer.valueOf(this.d.getData().getDelList().size())});
        goto L6
    }

    public static /* synthetic */ void tO(FamilyMemberListController r0) {
        FO(r0);
    }

    public static /* synthetic */ void uO(FamilyMemberListController r0) {
        GO(r0);
    }

    public static /* synthetic */ void vO(FamilyMemberListController r0, int r1) {
        EO(r0, r1);
    }

    public static final /* synthetic */ String wO(FamilyMemberListController r0) {
        return r0.f;
    }

    public static final /* synthetic */ Context xO(FamilyMemberListController r0) {
        return r0.mContext;
    }

    public static final /* synthetic */ h yO(FamilyMemberListController r0) {
        return r0.mDialogLinkManager;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.family.b zO(FamilyMemberListController r0) {
        return r0.d;
    }

    @Override // com.yy.hiyo.channel.component.familygroup.setting.callback.a
    public void M7(long r2) {
        ProfileReportBean r0 = new ProfileReportBean();
        r0.setUid(Long.valueOf(r2));
        r0.setChannelId(this.f);
        r0.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.h()));
        r0.setSource(33);
        sendMessage(com.yy.framework.core.d.MSG_OPEN_PROFILE_NEW_WINDOW, -1, -1, r0);
    }

    @Override // com.yy.hiyo.channel.component.familygroup.setting.callback.a
    public void Om(boolean r10, @NotNull r.d r11, int r12, @Nullable com.yy.base.callback.a<n<com.yy.hiyo.channel.family.a>> r13) {
        Intrinsics.checkNotNullParameter(r11, "page");
        com.yy.hiyo.channel.family.b r1 = this.d;
        r1.Qa(this.f, r11, r12, r1.getData().getSortType(), r10, false, r13);
    }

    @Override // com.yy.hiyo.channel.component.familygroup.setting.callback.a
    public void Z() {
        d.a.a(String.valueOf(this.d.getData().getRole()));
        ArrayList r0 = new ArrayList();
        if (this.d.getData().getRole() != 15) goto L5;
        r0.add(new com.yy.framework.core.ui.dialog.popmenu.a(x0.k(R.string.tips_family_set_manager), 3, new com.yy.hiyo.channel.component.familygroup.setting.a(this)));
    L5:
        r0.add(new com.yy.framework.core.ui.dialog.popmenu.a(x0.k(R.string.tips_family_remove_member), 3, new com.yy.hiyo.channel.component.familygroup.setting.b(this)));
        com.yy.hiyo.channel.component.familygroup.setting.ui.c r1 = new com.yy.hiyo.channel.component.familygroup.setting.ui.c(r0);
        this.mDialogLinkManager.x(r1);
    }

    @Override // com.yy.hiyo.channel.component.familygroup.setting.callback.a
    public void aw(int r3, boolean r4, @Nullable com.yy.appbase.callback.b<Boolean> r5) {
        if (r3 != 1) goto L5;
        com.yy.base.event.kvo.list.a<Long> r6 = this.d.getData().getAddList();
        ArrayList r7 = new ArrayList(kotlin.collections.r.w(r6, 10));
        Iterator<Long> r8 = r6.iterator();
    L17:
        if (r8.hasNext() == false) goto L19;
        r7.add(r8.next());
        goto L17
    L19:
        String r9 = r7.toString();
        d.a.c(String.valueOf(this.d.getData().getRole()), r9, true);
        IO(r5);
        return;
    L5:
        if (r3 != 2) goto L24;
        com.yy.base.event.kvo.list.a<Long> r10 = this.d.getData().getDelList();
        ArrayList r1 = new ArrayList(kotlin.collections.r.w(r10, 10));
        Iterator<Long> r11 = r10.iterator();
    L9:
        if (r11.hasNext() == false) goto L11;
        r1.add(r11.next());
        goto L9
    L11:
        String r12 = r1.toString();
        d.a.h(r12, String.valueOf(this.d.getData().getRole()));
        if (this.d.getData().getDelList().isEmpty() == false) goto L14;
        return;
    L14:
        JO(r4, r5);
        return;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r7) {
        super.handleMessage(r7);
        String r0 = null;
        if (r7 == null) goto L5;
        Integer r1 = Integer.valueOf(r7.what);
    L6:
        int r2 = com.yy.appbase.a.d.j1;
        if (r1 != null) goto L10;
    L20:
        int r3 = com.yy.appbase.a.d.l1;
        if (r1 != null) goto L24;
    L30:
        int r8 = com.yy.appbase.a.d.k1;
        if (r1 != null) goto L34;
    L36:
        int r9 = com.yy.appbase.a.d.m1;
        if (r1 != null) goto L40;
    L42:
        int r10 = com.yy.appbase.a.d.n1;
        if (r1 != null) goto L46;
    L51:
        int r11 = com.yy.appbase.a.d.o1;
        if (r1 != null) goto L55;
        return;
    L55:
        if (r1.intValue() != r11) goto L61;
        BO();
        return;
    L61:
        return;
    L46:
        if (r1.intValue() != r10) goto L51;
        if (this.b != null) goto L50;
        Context r4 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r4, "mContext");
        this.b = new InActivityWindow(r4, this);
    L50:
        f r12 = this.mWindowMgr;
        AbstractWindow r5 = this.b;
    L29:
        r12.r(r5, true);
        return;
    L40:
        if (r1.intValue() != r9) goto L42;
        AO();
        return;
    L34:
        if (r1.intValue() != r8) goto L36;
        CO();
        return;
    L24:
        if (r1.intValue() != r3) goto L30;
        if (this.c != null) goto L28;
        Context r6 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r6, "mContext");
        this.c = new FamilyEditMemberWindow(r6, r7.arg1, this);
    L28:
        r12 = this.mWindowMgr;
        r5 = this.c;
        goto L29
    L10:
        if (r1.intValue() != r2) goto L20;
        Object r13 = r7.obj;
        if ((r13 instanceof String) == false) goto L14;
        r0 = (String) r13;
    L14:
        if (r0 != null) goto L16;
        r0 = "";
    L16:
        this.f = r0;
        this.d.Xp(r0);
        if (this.a != null) goto L19;
        Context r14 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r14, "mContext");
        this.a = new FamilyMemberWindow(r14, this);
    L19:
        r12 = this.mWindowMgr;
        r5 = this.a;
        goto L29
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.familygroup.setting.callback.a
    public void lM(boolean r10, @NotNull r.d r11, int r12, @Nullable com.yy.base.callback.a<n<com.yy.hiyo.channel.family.a>> r13) {
        Intrinsics.checkNotNullParameter(r11, "page");
        com.yy.hiyo.channel.family.b r1 = this.d;
        r1.Qa(this.f, r11, r12, r1.getData().getSortType(), r10, true, r13);
    }

    @Override // com.yy.hiyo.channel.component.familygroup.setting.callback.a
    public void onBack() {
        HO();
    }

    @Override // com.yy.framework.core.b
    protected boolean onWindowBackKeyEvent() {
        HO();
        return true;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r3) {
        super.onWindowDetach(r3);
        if (Intrinsics.c(r3, this.c) == false) goto L6;
        this.c = null;
    L6:
        if (Intrinsics.c(r3, this.a) == false) goto L9;
        this.a = null;
    L9:
        if (Intrinsics.c(r3, this.b) == false) goto L12;
        this.b = null;
        return;
    }

    @Override // com.yy.hiyo.channel.component.familygroup.setting.callback.a
    public void p2(int r2, boolean r3, @NotNull FamilyMemberItemData r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        this.d.p2(r2, r3, r4);
    }

    @Override // com.yy.hiyo.channel.component.familygroup.setting.callback.a
    public void rI() {
        d.a.i(String.valueOf(this.d.getData().getRole()));
        ArrayList r0 = new ArrayList();
        this.d.getData().getSortType();
        int r1 = ScoreType.SCORE_TYPE_CONTRIBUTE.getValue();
        String r2 = x0.k(R.string.tips_family_default_sort);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.tips_family_default_sort)");
        r0.add(DO(r1, r2));
        int r3 = ScoreType.SCORE_TYPE_ACC_CONTRIBUTE.getValue();
        String r4 = x0.k(R.string.tips_family_cal_sort);
        Intrinsics.checkNotNullExpressionValue(r4, "getString(R.string.tips_family_cal_sort)");
        r0.add(DO(r3, r4));
        int r5 = ScoreType.SCORE_TYPE_ACC_SIGNIN.getValue();
        String r6 = x0.k(R.string.tips_family_days_sort);
        Intrinsics.checkNotNullExpressionValue(r6, "getString(R.string.tips_family_days_sort)");
        r0.add(DO(r5, r6));
        int r7 = ScoreType.SCORE_TYPE_ACC_GIFT.getValue();
        String r8 = x0.k(R.string.tips_family_gift_sort);
        Intrinsics.checkNotNullExpressionValue(r8, "getString(R.string.tips_family_gift_sort)");
        r0.add(DO(r7, r8));
        com.yy.hiyo.channel.component.familygroup.setting.ui.c r9 = new com.yy.hiyo.channel.component.familygroup.setting.ui.c(r0);
        this.mDialogLinkManager.x(r9);
    }

    @Override // com.yy.hiyo.channel.component.familygroup.setting.callback.a
    @NotNull
    public String x() {
        return this.f;
    }
}
