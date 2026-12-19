package com.yy.hiyo.bbs.bussiness.family;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.architecture.LifecycleWindow2;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.MemberWithStatus;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class MyFamilyOnlineWindow extends LifecycleWindow2 {

    @NotNull
    private final com.yy.hiyo.mvp.base.h f;

    @NotNull
    private final com.yy.hiyo.bbs.databinding.a g;
    private final f h;

    public static final enum WindowStatus extends Enum<WindowStatus> {
        private static final /* synthetic */ WindowStatus[] $VALUES = null;
        public static final WindowStatus DATA = null;
        public static final WindowStatus ERROR = null;
        public static final WindowStatus LOADING = null;
        public static final WindowStatus NONE = null;

        private static final /* synthetic */ WindowStatus[] $values() {
            return new WindowStatus[]{NONE, LOADING, ERROR, DATA};
        }

        static {
            NONE = new WindowStatus("NONE", 0);
            LOADING = new WindowStatus("LOADING", 1);
            ERROR = new WindowStatus("ERROR", 2);
            DATA = new WindowStatus("DATA", 3);
            $VALUES = $values();
        }

        private WindowStatus(String r1, int r2) {
            super(r1, r2);
        }

        public static WindowStatus valueOf(String r1) {
            return (WindowStatus) Enum.valueOf(WindowStatus.class, r1);
        }

        public static WindowStatus[] values() {
            return (WindowStatus[]) $VALUES.clone();
        }
    }

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[WindowStatus.values().length];
            r0[WindowStatus.NONE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
        L13:
            r0[WindowStatus.LOADING.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
        L19:
            r0[WindowStatus.ERROR.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
        L15:
            r0[WindowStatus.DATA.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
        L7:
            a = r0;
        }
    }

    public static final class b extends BaseItemBinder<MemberWithStatus, com.yy.hiyo.bbs.bussiness.family.vh.a> {
        b() {
        }

        public static /* synthetic */ void q(com.yy.hiyo.bbs.bussiness.family.vh.a r0, View r1) {
            t(r0, r1);
        }

        private static final void t(com.yy.hiyo.bbs.bussiness.family.vh.a r9, View r10) {
            Intrinsics.checkNotNullParameter(r9, "$this_apply");
            MemberWithStatus r11 = r9.getData();
            Boolean r0 = r9.getData().party_status.inroom;
            Intrinsics.checkNotNullExpressionValue(r0, "data.party_status.inroom");
            if (r0.booleanValue() == false) goto L5;
            Message r1 = Message.obtain();
            r1.what = com.yy.appbase.a.d.f;
            EnterParam r12 = EnterParam.obtain(r11.party_status.cid, 147);
            r12.entryInfo = new EntryInfo(FirstEntType.FAMILY, null, null, 6, null);
            r1.obj = r12;
            com.yy.framework.core.v.r().v(r1);
        L6:
            Boolean r13 = r9.getData().party_status.inroom;
            Intrinsics.checkNotNullExpressionValue(r13, "data.party_status.inroom");
            if (r13.booleanValue() == true) goto L9;
            Boolean r14 = r9.getData().party_status.ingame;
            Intrinsics.checkNotNullExpressionValue(r14, "data.party_status.ingame");
            if (r14.booleanValue() == false) goto L18;
            String r15 = "3";
        L22:
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60080002").p("function_id", "family_member_head_click").p(" head_state", r15).p("click_source ", "2"));
            return;
        L18:
            Boolean r16 = r9.getData().party_status.online;
            Intrinsics.checkNotNullExpressionValue(r16, "data.party_status.online");
            if (r16.booleanValue() == false) goto L21;
            r15 = "4";
            goto L22
        L21:
            r15 = "0";
            goto L22
        L9:
            if (Intrinsics.c("radio_video", r9.getData().party_status.plugin) == false) goto L11;
        L14:
            r15 = "2";
            goto L22
        L11:
            if (Intrinsics.c("multivideo", r9.getData().party_status.plugin) == true) goto L14;
            r15 = "1";
            goto L22
        L5:
            Message r17 = Message.obtain();
            r17.what = com.yy.framework.core.d.IM_ROOM_SHOW;
            Bundle r2 = new Bundle();
            Long r3 = r9.getData().member.uid;
            Intrinsics.checkNotNullExpressionValue(r3, "data.member.uid");
            r2.putLong("target_uid", r3.longValue());
            r2.putInt("im_page_source", 17);
            r17.setData(r2);
            com.yy.framework.core.v.r().n(r17);
            goto L6
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            r((com.yy.hiyo.bbs.bussiness.family.vh.a) r1, (MemberWithStatus) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return s(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, MemberWithStatus r2) {
            r((com.yy.hiyo.bbs.bussiness.family.vh.a) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return s(r1, r2);
        }

        protected void r(@NotNull com.yy.hiyo.bbs.bussiness.family.vh.a r2, @NotNull MemberWithStatus r3) {
            Intrinsics.checkNotNullParameter(r2, "vh");
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
            r2.x(r3);
        }

        @NotNull
        protected com.yy.hiyo.bbs.bussiness.family.vh.a s(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = r3.inflate(R.layout.item_my_family_user_online_detail, r4, false);
            Intrinsics.checkNotNullExpressionValue(r5, "view");
            final com.yy.hiyo.bbs.bussiness.family.vh.a r6 = new com.yy.hiyo.bbs.bussiness.family.vh.a(r5);
            r6.itemView.setOnClickListener(new o(r6));
            return r6;
        }
    }

    public MyFamilyOnlineWindow(@NotNull com.yy.hiyo.mvp.base.h r6, @NotNull e r7, @NotNull e.a r8) {
        Intrinsics.checkNotNullParameter(r6, "mvpContext");
        Intrinsics.checkNotNullParameter(r7, "controller");
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.MessageBody.PARAM);
        super(r6, r7, "MyFamilyOnlineWindow");
        this.f = r6;
        ViewGroup r9 = getBaseLayer();
        Context r10 = getContext();
        Intrinsics.checkNotNullExpressionValue(r10, "context");
        boolean r1 = true;
        LayoutInflater r3 = LayoutInflater.from(r10);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r3, "from(context)");     // Catch: Exception -> L9
        if (r9 == null) goto L6;
        boolean r4 = true;
    L7:
        com.yy.hiyo.bbs.databinding.a r11 = com.yy.hiyo.bbs.databinding.a.c(r3, r9, r4);     // Catch: Exception -> L9
    L15:
        Intrinsics.checkNotNullExpressionValue(r11, "bindingInflate(\n        …inding::inflate\n        )");
        this.g = r11;
        f r12 = (f) wc(f.class);
        r12.m710if(r8.a());
        this.h = r12;
        return;
    L6:
        r4 = false;
    L9:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r10, e);
        LayoutInflater r13 = LayoutInflater.from(r10);
        Intrinsics.checkNotNullExpressionValue(r13, "from(context)");
        if (r9 != null) goto L14;
        r1 = false;
    L14:
        r11 = com.yy.hiyo.bbs.databinding.a.c(r13, r9, r1);
        goto L15
    }

    public static /* synthetic */ void Ac(MyFamilyOnlineWindow r0, com.scwang.smartrefresh.layout.api.i r1) {
        Vc(r0, r1);
    }

    public static /* synthetic */ void Bc(MyFamilyOnlineWindow r0, int r1) {
        Nc(r0, r1);
    }

    public static /* synthetic */ void Cc(me.drakeet.multitype.f r0, MyFamilyOnlineWindow r1, List r2) {
        Tc(r0, r1, r2);
    }

    public static /* synthetic */ void Ec(MyFamilyOnlineWindow r0, Boolean r1) {
        Yc(r0, r1);
    }

    public static /* synthetic */ void Fc(MyFamilyOnlineWindow r0, Integer r1) {
        Mc(r0, r1);
    }

    public static /* synthetic */ void Ic(MyFamilyOnlineWindow r0, com.scwang.smartrefresh.layout.api.i r1) {
        Uc(r0, r1);
    }

    public static /* synthetic */ void Jc(MyFamilyOnlineWindow r0, WindowStatus r1) {
        Oc(r0, r1);
    }

    private static final void Kc(MyFamilyOnlineWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Activity r2 = com.yy.weight.extensions.k.n(r0);
        Intrinsics.e(r2);
        r2.onBackPressed();
    }

    private static final void Mc(MyFamilyOnlineWindow r2, Integer r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.g.g.setLeftTitle(x0.l(R.string.title_family_in_room2, new Object[]{r3}));
    }

    private static final void Nc(MyFamilyOnlineWindow r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 != 1) goto L6;
        r1.h.jf();
        return;
    }

    private static final void Oc(MyFamilyOnlineWindow r1, WindowStatus r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 != null) goto L5;
        return;
    L5:
        int r3 = a.a[r2.ordinal()];
        if (r3 != 1) goto L8;
        Sc(r1);
        return;
    L8:
        if (r3 != 2) goto L10;
        Sc(r1);
        r1.g.d.showLoading();
        return;
    L10:
        if (r3 != 3) goto L12;
        Sc(r1);
        r1.g.d.showError();
        return;
    L12:
        if (r3 != 4) goto L22;
        Sc(r1);
        r1.g.d.showContent();
        return;
    }

    private static final void Sc(MyFamilyOnlineWindow r1) {
        r1.g.d.hideAllStatus();
        r1.g.c.w();
        r1.g.c.r();
    }

    private static final void Tc(me.drakeet.multitype.f r1, MyFamilyOnlineWindow r2, List r3) {
        Intrinsics.checkNotNullParameter(r1, "$adapter");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r3 != null) goto L5;
    L8:
        boolean r0 = true;
    L9:
        if (r0 == false) goto L13;
        r1.s().clear();
        if (r2.h.hf().f() != WindowStatus.DATA) goto L14;
        r2.g.d.showNoData();
    L14:
        r1.notifyDataSetChanged();
        r2.g.c.r();
        r2.g.c.w();
        return;
    L13:
        r1.y(r3);
        goto L14
    L5:
        if (r3.isEmpty() == true) goto L8;
        r0 = false;
        goto L9
    }

    private static final void Uc(MyFamilyOnlineWindow r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.h.jf();
    }

    private static final void Vc(MyFamilyOnlineWindow r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.h.loadMore();
    }

    private static final void Yc(MyFamilyOnlineWindow r2, Boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        SmartRefreshLayout r0 = r2.g.c;
        Intrinsics.checkNotNullExpressionValue(r3, "enable");
        r0.K(r3.booleanValue());
        if (Intrinsics.c(r3, Boolean.FALSE) == false) goto L6;
        r2.g.c.r();
        return;
    }

    public static /* synthetic */ void xc(MyFamilyOnlineWindow r0, View r1) {
        Kc(r0, r1);
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @NotNull
    public View getNeedOffsetView() {
        SimpleTitleBar r0 = this.g.g;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.toolBar");
        return r0;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isDarkMode() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    @Override // com.yy.architecture.LifecycleWindow2
    protected void onCreate() {
        super.onCreate();
        this.g.g.setNavOnClickListener(new g(this));
        this.h.gf().j(this.f, new h(this));
        this.g.d.setRequestCallback(new i(this));
        this.h.hf().j(this.f, new j(this));
        final me.drakeet.multitype.f r0 = new me.drakeet.multitype.f();
        r0.w(MemberWithStatus.class, new b());
        this.g.f.setAdapter(r0);
        this.g.f.setLayoutManager(new LinearLayoutManager(getContext()));
        this.h.ff().j(this.f, new k(r0, this));
        this.g.c.T(new l(this));
        this.g.c.R(new m(this));
        this.h.ef().j(this.f, new n(this));
    }
}
