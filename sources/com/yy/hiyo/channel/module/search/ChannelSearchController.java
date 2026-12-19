package com.yy.hiyo.channel.module.search;

import android.os.Message;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.ui.dialog.m0;
import com.yy.base.utils.a0;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.mvp.base.r;
import java.util.Iterator;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.channel.srv.csearch.EFilterType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class ChannelSearchController extends r implements h {

    @Nullable
    private ChannelSearchWindow b;

    @NotNull
    private final j c;

    @Nullable
    private ChannelSearchVM d;

    @Nullable
    private com.yy.hiyo.channel.module.search.data.a f;

    @NotNull
    private String g;

    @NotNull
    private final j h;

    public static final class a implements View.OnClickListener {
        final /* synthetic */ ChannelSearchController a;

        a(ChannelSearchController r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(@Nullable View r2) {
            if (ChannelSearchController.BO(this.a).length() != 0) goto L5;
            boolean r3 = true;
        L6:
            if (r3 == false) goto L8;
            return;
        L8:
            ChannelSearchController.CO(this.a).x(ChannelSearchController.EO(this.a));
            ChannelSearchVM r4 = ChannelSearchController.DO(this.a);
            if (r4 == null) goto L12;
            r4.g(ChannelSearchController.BO(this.a));
            return;
        L12:
            return;
        L5:
            r3 = false;
            goto L6
        }
    }

    public ChannelSearchController(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "environment");
        super(r2);
        this.c = k.b(ChannelSearchController$progressDialog$2.INSTANCE);
        this.g = "";
        this.h = k.b(ChannelSearchController$channelService$2.INSTANCE);
    }

    public static /* synthetic */ void AO(ChannelSearchController r0, List r1) {
        JO(r0, r1);
    }

    public static final /* synthetic */ String BO(ChannelSearchController r0) {
        return r0.g;
    }

    public static final /* synthetic */ com.yy.framework.core.ui.dialog.frame.h CO(ChannelSearchController r0) {
        return r0.mDialogLinkManager;
    }

    public static final /* synthetic */ ChannelSearchVM DO(ChannelSearchController r0) {
        return r0.d;
    }

    public static final /* synthetic */ m0 EO(ChannelSearchController r0) {
        return r0.HO();
    }

    private final void FO() {
        if (this.f == null) goto L29;
        long r0 = com.yy.appbase.account.b.n();
        l r2 = GO();
        com.yy.hiyo.channel.module.search.data.a r3 = this.f;
        Intrinsics.e(r3);
        boolean r1 = r2.tm(r3.b()).t3().x4(r0);
        ChannelSearchWindow r4 = this.b;
        if (r4 == null) goto L7;
        List<com.yy.hiyo.channel.module.search.data.a> r5 = r4.getData();
    L9:
        if (com.yy.base.utils.r.f(r5) == true) goto L23;
        if (r5 == null) goto L23;
        int r6 = 0;
        Iterator<T> r7 = r5.iterator();
    L13:
        if (r7.hasNext() == false) goto L23;
        Object r8 = r7.next();
        int r9 = r6 + 1;
        if (r6 >= 0) goto L17;
        kotlin.collections.r.v();
    L17:
        String r10 = ((com.yy.hiyo.channel.module.search.data.a) r8).b();
        com.yy.hiyo.channel.module.search.data.a r11 = this.f;
        Intrinsics.e(r11);
        if (Intrinsics.c(r10, r11.b()) == false) goto L22;
        ChannelSearchWindow r12 = this.b;
        if (r12 == null) goto L22;
        r12.Jc(r6, r1);
    L22:
        r6 = r9;
    L23:
        this.f = null;
        return;
    L7:
        r5 = null;
        goto L9
    }

    private final l GO() {
        Object r0 = this.h.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-channelService>(...)");
        return (l) r0;
    }

    private final m0 HO() {
        return (m0) this.c.getValue();
    }

    private final void IO(EFilterType r4) {
        ChannelSearchVM r0 = new ChannelSearchVM(r4);
        r0.h().j(vO().G2(), new com.yy.hiyo.channel.module.search.a(this));
        r0.j().j(vO().G2(), new b(this));
        r0.l().j(vO().G2(), new c(this));
        r0.k().j(vO().G2(), new d(this));
        this.d = r0;
    }

    private static final void JO(ChannelSearchController r1, List r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r2 == null) goto L11;
        ChannelSearchWindow r0 = r1.b;
        if (r0 == null) goto L7;
        r0.hideAllStatus();
    L7:
        a0.a(r1.getActivity());
        r1.mDialogLinkManager.a();
        ChannelSearchWindow r3 = r1.b;
        if (r3 == null) goto L12;
        r3.Ic(r2);
        return;
    L12:
        return;
    }

    private static final void KO(ChannelSearchController r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.mDialogLinkManager.a();
        a0.a(r1.getActivity());
        if (Intrinsics.c(r2, Boolean.TRUE) == false) goto L8;
        ChannelSearchWindow r3 = r1.b;
        if (r3 == null) goto L9;
        r3.Fc(new a(r1));
        return;
    L9:
        return;
    }

    private static final void LO(ChannelSearchController r1, Boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.mDialogLinkManager.a();
        a0.a(r1.getActivity());
        if (Intrinsics.c(r2, Boolean.TRUE) == false) goto L8;
        ChannelSearchWindow r3 = r1.b;
        if (r3 == null) goto L9;
        r3.showNoData();
        return;
    L9:
        return;
    }

    private static final void MO(ChannelSearchController r0, Boolean r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        a0.a(r0.getActivity());
        r0.mDialogLinkManager.a();
    }

    public static /* synthetic */ void xO(ChannelSearchController r0, Boolean r1) {
        MO(r0, r1);
    }

    public static /* synthetic */ void yO(ChannelSearchController r0, Boolean r1) {
        KO(r0, r1);
    }

    public static /* synthetic */ void zO(ChannelSearchController r0, Boolean r1) {
        LO(r0, r1);
    }

    @Override // com.yy.hiyo.channel.module.search.h
    public void M2(@NotNull com.yy.hiyo.channel.module.search.data.a r9, boolean r10) {
        Intrinsics.checkNotNullParameter(r9, "item");
        this.f = r9;
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.f;
        EnterParam r11 = EnterParam.obtain(r9.b(), 31);
        r11.entryInfo = new EntryInfo(FirstEntType.FAMILY, null, null, 6, null);
        r11.joinChannel = r10;
        r0.obj = r11;
        v.r().v(r0);
    }

    @Override // com.yy.hiyo.channel.module.search.h
    public void T8(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.CONTENT);
        if (r3.length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        return;
    L8:
        this.g = r3;
        this.mDialogLinkManager.x(HO());
        ChannelSearchVM r1 = this.d;
        if (r1 == null) goto L12;
        r1.g(r3);
        return;
    L12:
        return;
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r5) {
        super.handleMessage(r5);
        if (r5 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L15;
        int r6 = r5.getData().getInt("bundle_search_type", 0);
        com.yy.hiyo.mvp.base.h r3 = vO();
        Intrinsics.checkNotNullExpressionValue(r3, "mvpContext");
        ChannelSearchWindow r1 = new ChannelSearchWindow(r3, this, r6, this);
        this.b = r1;
        this.mWindowMgr.r(r1, true);
        if (r6 != 1) goto L12;
        EFilterType r7 = EFilterType.FT_FAMILY;
    L13:
        IO(r7);
        return;
    L12:
        r7 = EFilterType.FT_BASE;
        goto L13
    L15:
        return;
    L5:
        if (r5.what != com.yy.hiyo.channel.b.i) goto L7;
        r2 = true;
        goto L8
    }

    @Override // com.yy.hiyo.mvp.base.r, com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r2) {
        super.onWindowDetach(r2);
        if (Intrinsics.c(this.b, r2) == false) goto L6;
        this.b = null;
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(@Nullable AbstractWindow r1) {
        super.onWindowShown(r1);
        FO();
    }
}
