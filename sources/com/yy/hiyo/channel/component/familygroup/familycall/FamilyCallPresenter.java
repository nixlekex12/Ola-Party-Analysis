package com.yy.hiyo.channel.component.familygroup.familycall;

import android.os.Message;
import androidx.fragment.app.FragmentActivity;
import biz.PluginType;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.g0;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.bean.z;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.mgr.HistoryChannel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class FamilyCallPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements j {

    @NotNull
    private final String h;

    @Nullable
    private FamilyCallPanel i;

    @NotNull
    private final kotlin.j j;

    @NotNull
    private final b k;

    @NotNull
    private final c l;

    public static final class a implements com.yy.appbase.common.e<List<? extends Object>> {
        final /* synthetic */ FamilyCallPresenter a;

        a(FamilyCallPresenter r1) {
            this.a = r1;
        }

        public void a(@Nullable List<? extends Object> r14) {
            if (FamilyCallPresenter.jf(this.a) != null) goto L5;
            return;
        L5:
            if (r14 != null) goto L7;
        L28:
            FamilyCallPanel r15 = FamilyCallPresenter.jf(this.a);
            if (r15 == null) goto L40;
            r15.p0(r.m());
            return;
        L40:
            return;
        L7:
            if (r14.isEmpty() == true) goto L28;
            List<l> r0 = new ArrayList();
            Iterator<? extends Object> r16 = r14.iterator();
        L11:
            if (r16.hasNext() == false) goto L18;
            Object r1 = r16.next();
            if ((r1 instanceof HistoryChannel) == false) goto L11;
            HistoryChannel r2 = (HistoryChannel) r1;
            if (FamilyCallPresenter.lf(this.a, r2) == true) goto L11;
            String r4 = r2.cid;
            Intrinsics.checkNotNullExpressionValue(r4, "item.cid");
            String r5 = r2.url;
            Intrinsics.checkNotNullExpressionValue(r5, "item.url");
            String r6 = r2.nick;
            Intrinsics.checkNotNullExpressionValue(r6, "item.nick");
            String r7 = r2.vcid;
            Intrinsics.checkNotNullExpressionValue(r7, "item.vcid");
            r0.add(new l(r4, r5, r6, r7, false, false, false, 112, null));
            goto L11
        L18:
            if (r0.size() <= 6) goto L22;
            r0 = r0.subList(0, 6);
        L22:
            if (r0.size() <= 2) goto L24;
            r0.add(new l("", "", "", "", false, false, false, 112, null));
        L24:
            FamilyCallPanel r17 = FamilyCallPresenter.jf(this.a);
            if (r17 == null) goto L39;
            r17.p0(r0);
            return;
        }

        @Override // com.yy.appbase.common.e
        public /* bridge */ /* synthetic */ void onResult(List<? extends Object> r1) {
            a(r1);
        }
    }

    public static final class b extends com.yy.framework.core.ui.l.f {
        final /* synthetic */ FamilyCallPresenter a;

        b(FamilyCallPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void N8(@Nullable com.yy.framework.core.ui.l r1, boolean r2) {
            super.N8(r1, r2);
            FamilyCallPresenter.nf(this.a, null);
        }
    }

    public static final class c implements com.yy.hiyo.channel.component.familygroup.familycall.serarch.h {
        final /* synthetic */ FamilyCallPresenter a;

        c(FamilyCallPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.familygroup.familycall.serarch.h
        public void a(@NotNull com.yy.hiyo.channel.component.familygroup.familycall.serarch.a r12) {
            Intrinsics.checkNotNullParameter(r12, "searchItemInfo");
            if (FamilyCallPresenter.jf(this.a) == null) goto L8;
            l r0 = new l(r12.c(), r12.a(), r12.b(), r12.d(), true, false, false, 96, null);
            FamilyCallPanel r13 = FamilyCallPresenter.jf(this.a);
            if (r13 == null) goto L9;
            r13.p0(r.e(r0));
            return;
        L9:
            return;
        }
    }

    public static final class d implements com.yy.appbase.callback.b<z> {
        final /* synthetic */ FamilyCallPresenter a;
        final /* synthetic */ long b;
        final /* synthetic */ l c;
        final /* synthetic */ String d;

        public static final class a implements com.yy.appbase.common.e<Long> {
            final /* synthetic */ FamilyCallPresenter a;

            a(FamilyCallPresenter r1) {
                this.a = r1;
            }

            public void a(@Nullable Long r4) {
                m.l(FamilyCallPresenter.kf(this.a), "sendFamilyCall code: " + r4, new Object[0]);
                FamilyCallPresenter.mf(this.a, r4);
            }

            @Override // com.yy.appbase.common.e
            public /* bridge */ /* synthetic */ void onResult(Long r1) {
                a(r1);
            }
        }

        d(FamilyCallPresenter r1, long r2, l r4, String r5) {
            this.a = r1;
            this.b = r2;
            this.c = r4;
            this.d = r5;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(z r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r3, @Nullable String r4, @NotNull Object... r5) {
            Intrinsics.checkNotNullParameter(r5, "ext");
            m.d(FamilyCallPresenter.kf(this.a), "sendFamilyCall failed code: " + r3 + " , msg: " + r4, new Object[0]);
        }

        public void a(@Nullable z r10, @NotNull Object... r11) {
            Intrinsics.checkNotNullParameter(r11, "ext");
            if (r10 != null) goto L5;
            return;
        L5:
            UserInfoKS r12 = ((g0) ((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).getServiceManager().U(g0.class)).u3(this.b);
            Intrinsics.checkNotNullExpressionValue(r12, "mvpContext.serviceManage….java).getUserInfo(myUid)");
            String r2 = r10.d();
            String r3 = this.c.e();
            String r4 = this.c.b();
            String r5 = this.c.c();
            String r6 = this.d;
            String r7 = r12.avatar;
            Intrinsics.checkNotNullExpressionValue(r7, "myUserInfo.avatar");
            String r8 = r12.nick;
            Intrinsics.checkNotNullExpressionValue(r8, "myUserInfo.nick");
            com.yy.hiyo.channel.base.bean.family.a r0 = new com.yy.hiyo.channel.base.bean.family.a(r2, r3, r4, r5, r6, r7, r8);
            this.a.getChannel().E3().ja(r0, new a(this.a));
        }
    }

    public FamilyCallPresenter() {
        this.h = "FamilyCallPresenter";
        this.j = kotlin.k.a(LazyThreadSafetyMode.NONE, new FamilyCallPresenter$roomHistoryModel$2(this));
        this.k = new b(this);
        this.l = new c(this);
    }

    public static final /* synthetic */ FamilyCallPanel jf(FamilyCallPresenter r0) {
        return r0.i;
    }

    public static final /* synthetic */ String kf(FamilyCallPresenter r0) {
        return r0.h;
    }

    public static final /* synthetic */ boolean lf(FamilyCallPresenter r0, HistoryChannel r1) {
        return r0.sf(r1);
    }

    public static final /* synthetic */ void mf(FamilyCallPresenter r0, Long r1) {
        r0.tf(r1);
    }

    public static final /* synthetic */ void nf(FamilyCallPresenter r0, FamilyCallPanel r1) {
        r0.i = r1;
    }

    private final void pf() {
        rf().l(new a(this));
    }

    private final void qf() {
        long r0 = Ze().baseInfo.ownerUid;
        UserInfoKS r2 = ((g0) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getServiceManager().U(g0.class)).u3(r0);
        Intrinsics.checkNotNullExpressionValue(r2, "mvpContext.serviceManage…UserInfo(channelOwnerUid)");
        if (r2.ver > 0) goto L7;
        m.d(this.h, "fillInCurrentRoomInfo channel owner uid: " + r0, new Object[0]);
        FamilyCallPanel r1 = this.i;
        if (r1 == null) goto L11;
        r1.p0(r.m());
        return;
    L11:
        return;
    L7:
        String r3 = e();
        String r4 = r2.avatar;
        Intrinsics.checkNotNullExpressionValue(r4, "userInfo.avatar");
        String r5 = r2.nick;
        Intrinsics.checkNotNullExpressionValue(r5, "userInfo.nick");
        String r6 = Ze().baseInfo.cvid;
        Intrinsics.checkNotNullExpressionValue(r6, "channelDetailInfo.baseInfo.cvid");
        l r7 = new l(r3, r4, r5, r6, false, false, true, 48, null);
        FamilyCallPanel r8 = this.i;
        if (r8 == null) goto L13;
        r8.p0(r.e(r7));
        return;
    }

    private final com.yy.hiyo.channel.module.roomrecordpage.historyrecord.model.f rf() {
        return (com.yy.hiyo.channel.module.roomrecordpage.historyrecord.model.f) this.j.getValue();
    }

    private final boolean sf(HistoryChannel r3) {
        Boolean r0 = r3.is_private;
        Intrinsics.checkNotNullExpressionValue(r0, "historyChannel.is_private");
        if (r0.booleanValue() == false) goto L5;
        return true;
    L5:
        Integer r4 = r3.plugin_info.type;
        int r1 = PluginType.PT_BASE.getValue();
        if (r4 != null) goto L9;
        return false;
    L9:
        if (r4.intValue() != r1) goto L11;
        return true;
    L11:
        return false;
    }

    private final void tf(Long r6) {
        if (r6 == null) goto L9;
        if (r6.longValue() != 1200) goto L9;
        int r7 = R.string.tips_family_call_sensitive_words;
    L7:
        String r8 = x0.k(r7);
    L27:
        Intrinsics.checkNotNullExpressionValue(r8, "tips");
        if ((!kotlin.text.h.C(r8)) == false) goto L31;
        ToastUtils.q(com.yy.base.g.b, r8, 0);
        return;
    L31:
        return;
    L9:
        if (r6 == null) goto L15;
        if (r6.longValue() != 1939) goto L15;
        r7 = R.string.tips_family_call_reach_limit;
    L15:
        if (r6 == null) goto L21;
        if (r6.longValue() != 1940) goto L21;
        r7 = R.string.tips_send_family_call_interval_limit;
    L21:
        if (r6 != null) goto L24;
    L26:
        r8 = "";
        goto L27
    L24:
        if (r6.longValue() != (-10000)) goto L26;
        r7 = R.string.tips_send_family_call_failed;
        goto L7
    }

    @Override // com.yy.hiyo.channel.component.familygroup.familycall.j
    public void Ue(@NotNull String r11, @NotNull l r12) {
        Intrinsics.checkNotNullParameter(r11, "familyCallDesc");
        Intrinsics.checkNotNullParameter(r12, "roomInfo");
        long r7 = com.yy.appbase.account.b.n();
        getChannel().E3().t6(r7, new d(this, r7, r12, r11));
    }

    @Override // com.yy.hiyo.channel.component.familygroup.familycall.j
    public void n8() {
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.w0;
        r0.obj = this.l;
        v.r().v(r0);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60080028").p("function_id", "search_room_click"));
    }

    @Override // com.yy.hiyo.channel.component.familygroup.familycall.j
    public void u2(@NotNull l r5, @NotNull List<l> r6) {
        Intrinsics.checkNotNullParameter(r5, "roomInfo");
        Intrinsics.checkNotNullParameter(r6, "originRoomInfoList");
        if (r5.d() == false) goto L5;
        pf();
        return;
    L5:
        ArrayList r0 = new ArrayList();
        Iterator<l> r7 = r6.iterator();
    L7:
        if (r7.hasNext() == false) goto L9;
        l r1 = r7.next();
        r1.h(Intrinsics.c(r1.e(), r5.e()));
        r0.add(r1);
        goto L7
    L9:
        FamilyCallPanel r8 = this.i;
        if (r8 == null) goto L15;
        r8.p0(r0);
        return;
    }

    public final void uf(int r4) {
        if (this.i != null) goto L6;
        FragmentActivity r1 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        FamilyCallPanel r0 = new FamilyCallPanel(r1, B(), r4);
        r0.setListener(this.k);
        r0.setUiCallback(this);
        this.i = r0;
    L6:
        if (B() != 1) goto L8;
        pf();
    L9:
        ef().getPanelLayer().xc(this.i, true);
        return;
    L8:
        qf();
        goto L9
    }
}
