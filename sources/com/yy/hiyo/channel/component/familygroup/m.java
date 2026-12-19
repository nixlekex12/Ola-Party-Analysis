package com.yy.hiyo.channel.component.familygroup;

import android.content.Context;
import android.os.Message;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.p1;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.bean.f1;
import com.yy.hiyo.channel.base.service.g0;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class m extends com.yy.framework.core.l implements k {

    @NotNull
    public static final a f = null;

    @Nullable
    private LivingFamilyChannelWindow a;

    @Nullable
    private String b;

    @NotNull
    private final List<f1> c;
    private boolean d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.callback.b<List<? extends f1>> {
        final /* synthetic */ m a;

        b(m r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(List<? extends f1> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            com.yy.base.logger.m.d("LivingFamilyMemberChannelListWindowController", "onFail code:" + r2 + ", msg:" + r3, new Object[0]);
        }

        public void a(@Nullable List<f1> r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            StringBuilder r5 = new StringBuilder();
            r5.append("onSuccess size:");
            if (r3 == null) goto L5;
            Integer r0 = Integer.valueOf(r3.size());
        L6:
            r5.append(r0);
            com.yy.base.logger.m.l("LivingFamilyMemberChannelListWindowController", r5.toString(), new Object[0]);
            m.tO(this.a).clear();
            if (r3 == null) goto L9;
            m.tO(this.a).addAll(r3);
        L9:
            m.uO(this.a);
            return;
        L5:
            r0 = null;
            goto L6
        }
    }

    static {
        f = new a(null);
    }

    public m(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
        this.c = new ArrayList();
    }

    public static final /* synthetic */ List tO(m r0) {
        return r0.c;
    }

    public static final /* synthetic */ void uO(m r0) {
        r0.wO();
    }

    private final void vO() {
        LivingFamilyChannelWindow r0 = this.a;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(false, r0);
        this.a = null;
        return;
    }

    private final void wO() {
        if (this.d == false) goto L8;
        LivingFamilyChannelWindow r0 = this.a;
        if (r0 == null) goto L9;
        r0.xc(this.c);
        return;
    L9:
        return;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r5) {
        super.handleMessage(r5);
        if (r5 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L20;
        Object r6 = r5.obj;
        if ((r6 instanceof String) == false) goto L12;
        String r7 = (String) r6;
    L13:
        com.yy.base.logger.m.l("LivingFamilyMemberChannelListWindowController", "open window cid:" + r7 + ", curId:" + this.b, new Object[0]);
        if (Intrinsics.c(this.b, r7) == false) goto L16;
        return;
    L16:
        if (p1.E(r7) == true) goto L22;
        this.b = r7;
        vO();
        Context r1 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r1, "mContext");
        LivingFamilyChannelWindow r8 = new LivingFamilyChannelWindow(r1, this);
        this.a = r8;
        this.mWindowMgr.r(r8, true);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20043918").p("function_id", "family_archor_broadcasting_show"));
        g0 r9 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(this.b).E3();
        String r0 = this.b;
        Intrinsics.e(r0);
        r9.F5(r0, new b(this));
        return;
    L22:
        return;
    L12:
        r7 = null;
        goto L13
    L20:
        return;
    L5:
        if (r5.what != com.yy.hiyo.channel.cbase.d.t) goto L7;
        r2 = true;
        goto L8
    }

    @Override // com.yy.hiyo.channel.component.familygroup.k
    public void onBack() {
        com.yy.base.logger.m.l("LivingFamilyMemberChannelListWindowController", "onn back click", new Object[0]);
        vO();
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowAttach(@Nullable AbstractWindow r1) {
        super.onWindowAttach(r1);
        this.d = true;
        wO();
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r1) {
        super.onWindowDetach(r1);
        this.d = false;
        this.c.clear();
        this.a = null;
        this.b = null;
    }

    @Override // com.yy.hiyo.channel.component.familygroup.k
    public void s4(@NotNull f1 r8) {
        Intrinsics.checkNotNullParameter(r8, "channel");
        com.yy.base.logger.m.l("LivingFamilyMemberChannelListWindowController", "onClickChannel channel:" + r8, new Object[0]);
        EnterParam r9 = EnterParam.of(r8.a().getChannelId()).Z(101).a0(new EntryInfo(FirstEntType.INSIDE_CHANNEL, "3", null, 4, null)).V();
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.f;
        r0.obj = r9;
        v.r().v(r0);
    }
}
