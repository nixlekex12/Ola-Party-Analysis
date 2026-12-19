package com.yy.hiyo.newchannellist.v5.itemtab;

import android.content.Context;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.hiyo.newchannellist.ListTab;
import com.yy.hiyo.newchannellist.NewChannelListData;
import com.yy.hiyo.newchannellist.h;
import com.yy.hiyo.newchannellist.v5.listui.p;
import com.yy.hiyo.teamup.list.bean.TeamUpFilter;
import com.yy.weight.tablayout.AdaptiveSlidingTabLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class TabClickListener implements AdaptiveSlidingTabLayout.c, com.yy.hiyo.channel.module.recommend.base.covermedia.d {

    @NotNull
    public static final a h = null;

    @NotNull
    private final AdaptiveSlidingTabLayout a;

    @NotNull
    private final p b;

    @NotNull
    private final com.yy.base.event.kvo.helper.a c;
    private boolean d;
    private int e;

    @NotNull
    private final h f;

    @NotNull
    private final j g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.teamup.list.d {
        final /* synthetic */ TabClickListener a;
        final /* synthetic */ int b;

        b(TabClickListener r1, int r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.teamup.list.d
        public void a(@NotNull TeamUpFilter r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
            p.a.a(this.a.h(), this.b, null, 2, null);
            com.yy.hiyo.newchannellist.hiido.a.a.q();
        }
    }

    static {
        h = new a(null);
    }

    public TabClickListener(@NotNull Context r2, @NotNull AdaptiveSlidingTabLayout r3, @NotNull p r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "channelSlidingTabs");
        Intrinsics.checkNotNullParameter(r4, "tabCallback");
        this.a = r3;
        this.b = r4;
        com.yy.base.event.kvo.helper.a r5 = new com.yy.base.event.kvo.helper.a(this);
        this.c = r5;
        this.e = -1;
        h r6 = (h) ServiceManagerProxy.getService(h.class);
        this.f = r6;
        this.g = k.b(new TabClickListener$globalFlagsListWindow$2(r2, this));
        r5.d(r6.M());
    }

    public static /* synthetic */ void d(int r0, TabClickListener r1) {
        k(r0, r1);
    }

    public static final /* synthetic */ int e(TabClickListener r0) {
        return r0.e;
    }

    public static final /* synthetic */ h f(TabClickListener r0) {
        return r0.f;
    }

    private final com.yy.hiyo.channel.module.recommend.base.covermedia.a g() {
        return (com.yy.hiyo.channel.module.recommend.base.covermedia.a) this.g.getValue();
    }

    private final void i(int r25) {
        ListTab r2 = this.f.M().getTabs().get(r25);
        ArrayList r4 = new ArrayList();
        ArrayList r6 = new ArrayList();
        Iterator<T> r3 = this.f.M().getCountries().iterator();
        boolean r11 = false;
        int r5 = 0;
    L4:
        if (r3.hasNext() == false) goto L13;
        Object r7 = r3.next();
        int r8 = r5 + 1;
        if (r5 >= 0) goto L8;
        r.v();
    L8:
        com.yy.hiyo.newchannellist.d r9 = (com.yy.hiyo.newchannellist.d) r7;
        if (r5 < 11) goto L11;
        r6.add(new com.yy.appbase.nation.a(r9.a(), r9.c(), r9.b(), "", j0.h()));
    L12:
        r5 = r8;
        goto L4
    L11:
        r4.add(new com.yy.appbase.nation.a(r9.a(), r9.c(), r9.b(), "", j0.h()));
        goto L12
    L13:
        g().f(r4, "", r6, r2.getTabId(), true, false);
        this.e = r25;
        g().showAsDropDown(this.a);
        if (r25 >= 0) goto L16;
    L18:
        if (r11 == false) goto L20;
        this.f.M().getSlidingTabInfoList().get(r25).setExpand(true);
    L20:
        com.yy.hiyo.newchannellist.hiido.a.a.f();
        return;
    L16:
        if (r25 >= this.f.M().getSlidingTabInfoList().size()) goto L18;
        r11 = true;
        goto L18
    }

    private final void j(final int r5) {
        this.f.T1(this.a, new b(this, r5), new c(r5, this));
        boolean r1 = false;
        if (r5 >= 0) goto L5;
    L7:
        if (r1 == false) goto L9;
        this.f.M().getSlidingTabInfoList().get(r5).setExpand(true);
    L9:
        com.yy.hiyo.newchannellist.hiido.a.a.r();
        return;
    L5:
        if (r5 >= this.f.M().getSlidingTabInfoList().size()) goto L7;
        r1 = true;
        goto L7
    }

    private static final void k(int r2, TabClickListener r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r2 >= 0) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r1 == false) goto L11;
        r3.f.M().getSlidingTabInfoList().get(r2).setExpand(false);
        return;
    L11:
        return;
    L5:
        if (r2 >= r3.f.M().getSlidingTabInfoList().size()) goto L7;
        r1 = true;
        goto L8
    }

    @KvoMethodAnnotation(name = "countries", sourceClass = NewChannelListData.class)
    private final void onCountryChange(com.yy.base.event.kvo.b r7) {
        if (this.d == false) goto L5;
        return;
    L5:
        if (this.f.M().getCountries().isEmpty() == true) goto L36;
        List<com.yy.hiyo.newchannellist.d> r8 = this.f.M().getCountries();
        String r1 = "";
        String r0 = d1.p("global_select_country", "");
        Intrinsics.checkNotNullExpressionValue(r0, "country");
        if (r0.length() != 0) goto L10;
        boolean r2 = true;
    L11:
        Object r5 = null;
        if (r2 == false) goto L21;
        com.yy.hiyo.newchannellist.d r3 = (com.yy.hiyo.newchannellist.d) r.j0(r8);
        if (r3 == null) goto L16;
        String r4 = r3.a();
    L17:
        if (r4 == null) goto L20;
        r1 = r4;
    L20:
        r0 = r1;
        goto L21
    L16:
        r4 = null;
    L21:
        Iterator<T> r9 = r8.iterator();
    L23:
        if (r9.hasNext() == false) goto L27;
        Object r6 = r9.next();
        if (Intrinsics.c(((com.yy.hiyo.newchannellist.d) r6).a(), r0) == false) goto L23;
        r5 = r6;
    L27:
        com.yy.hiyo.newchannellist.d r10 = (com.yy.hiyo.newchannellist.d) r5;
        if (r10 == null) goto L35;
        m.l("ChannelListTabClickListener", "onCountryChange updateNearByCountry " + r10, new Object[0]);
        this.d = true;
        this.f.mw(r10);
        return;
    L35:
        return;
    L10:
        r2 = false;
        goto L11
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.covermedia.d
    public void a(@NotNull com.yy.appbase.nation.a r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        if (Intrinsics.c("more_btn", r6.a()) == false) goto L5;
        g().a();
        return;
    L5:
        Iterator<T> r0 = this.f.M().getCountries().iterator();
    L7:
        if (r0.hasNext() == false) goto L11;
        Object r1 = r0.next();
        if (Intrinsics.c(((com.yy.hiyo.newchannellist.d) r1).a(), r6.a()) == false) goto L7;
    L12:
        com.yy.hiyo.newchannellist.d r2 = (com.yy.hiyo.newchannellist.d) r1;
        if (r2 == null) goto L15;
        d1.y("global_select_country", r2.a());
        this.f.mw(r2);
        p.a.a(this.b, this.e, null, 2, null);
    L15:
        g().dismiss();
        com.yy.hiyo.newchannellist.hiido.a.a.e(r6.a());
        return;
    L11:
        r1 = null;
        goto L12
    }

    @Override // com.yy.weight.tablayout.AdaptiveSlidingTabLayout.c
    public void b(int r3) {
        boolean r0 = false;
        if (r3 >= 0) goto L5;
    L7:
        if (r0 == true) goto L10;
        return;
    L10:
        if (this.f.M().getTabs().get(r3).isNearByV5() == false) goto L13;
        i(r3);
        return;
    L13:
        if (this.f.M().getTabs().get(r3).isGangUpV5() == false) goto L17;
        j(r3);
        return;
    L17:
        return;
    L5:
        if (r3 >= this.f.M().getTabs().size()) goto L7;
        r0 = true;
        goto L7
    }

    @Override // com.yy.weight.tablayout.AdaptiveSlidingTabLayout.c
    public void c(int r4) {
        boolean r0 = false;
        if (r4 >= 0) goto L5;
    L7:
        if (r0 == true) goto L9;
        return;
    L9:
        com.yy.hiyo.newchannellist.hiido.a.a.o(this.f.M().getTabs().get(r4).getTabId());
        com.yy.appbase.useractionstat.b.n("Channel", "" + this.f.M().getTabs().get(r4).getTabId(), "userclick");
        return;
    L5:
        if (r4 >= this.f.M().getTabs().size()) goto L7;
        r0 = true;
        goto L7
    }

    @NotNull
    public final p h() {
        return this.b;
    }
}
