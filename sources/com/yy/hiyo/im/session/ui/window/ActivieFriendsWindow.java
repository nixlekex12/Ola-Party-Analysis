package com.yy.hiyo.im.session.ui.window;

import android.content.Context;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.architecture.LifecycleWindow2;
import com.yy.framework.core.ui.g0;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.im.session.databinding.e1;
import com.yy.hiyo.proto.p0;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.GetChannelOnlineCountsReq;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class ActivieFriendsWindow extends LifecycleWindow2 {

    @NotNull
    public static final a i = null;

    @NotNull
    private final b f;

    @NotNull
    private final me.drakeet.multitype.f g;

    @NotNull
    private final e1 h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface b extends g0 {
        @NotNull
        com.yy.base.event.kvo.list.a<com.yy.hiyo.im.session.viewmodel.a> Wm();

        void onBack();
    }

    static {
        i = new a(null);
    }

    public ActivieFriendsWindow(@NotNull Context r5, @NotNull b r6) {
        Intrinsics.checkNotNullParameter(r5, "context");
        Intrinsics.checkNotNullParameter(r6, "uiCallBack");
        super(r5, r6, "ActivieFriendsWindow");
        this.f = r6;
        this.g = new me.drakeet.multitype.f(r6.Wm());
        ViewGroup r7 = getBaseLayer();
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r2 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        e1 r9 = e1.c(r2, r7, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(baseLayer…eFriendsBinding::inflate)");
        this.h = r9;
        initView();
        Jc();
        Ic();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r10 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r9 = e1.c(r10, r7, true);
        goto L7
    }

    public static final /* synthetic */ void Ac(ActivieFriendsWindow r0, com.yy.hiyo.im.session.viewmodel.a r1) {
        r0.Fc(r1);
    }

    public static final /* synthetic */ me.drakeet.multitype.f Bc(ActivieFriendsWindow r0) {
        return r0.g;
    }

    public static final /* synthetic */ b Cc(ActivieFriendsWindow r0) {
        return r0.f;
    }

    public static final /* synthetic */ void Ec(ActivieFriendsWindow r0, Function0 r1) {
        r0.Mc(r1);
    }

    private final void Fc(com.yy.hiyo.im.session.viewmodel.a r6) {
        if (r6.b().length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        return;
    L8:
        EnterParam r7 = EnterParam.of(r6.b()).Z(EnterParam.e.A).a0(new EntryInfo(FirstEntType.IM, "6", "4")).o0("follow_uid", String.valueOf(r6.k())).V();
        Intrinsics.checkNotNullExpressionValue(r7, "of(channelId)\n          …g())\n            .build()");
        Message r1 = Message.obtain();
        r1.what = com.yy.appbase.a.d.f;
        r1.obj = r7;
        v.r().v(r1);
        return;
    L5:
        r0 = false;
        goto L6
    }

    private final void Ic() {
        HashSet<String> r0 = new HashSet();
        Iterator<com.yy.hiyo.im.session.viewmodel.a> r1 = this.f.Wm().iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        r0.add(r1.next().b());
        goto L4
    L6:
        ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).ji(r0, new ActivieFriendsWindow$fetchPluginInfos$2(this));
    }

    private final void Jc() {
        this.g.w(com.yy.hiyo.im.session.viewmodel.a.class, c.c.a(new ActivieFriendsWindow$initAdapter$1(this)));
        this.h.c.setAdapter(this.g);
        this.h.c.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
    }

    private static final void Kc(ActivieFriendsWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.f.onBack();
    }

    private final void Mc(final Function0<Unit> r4) {
        HashSet r0 = new HashSet();
        Iterator<com.yy.hiyo.im.session.viewmodel.a> r1 = this.f.Wm().iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        r0.add(r1.next().b());
        goto L4
    L6:
        GetChannelOnlineCountsReq r2 = new GetChannelOnlineCountsReq.Builder().cids(r.U0(r0)).build();
        p0.a r3 = p0.a;
        Object r5 = net.ihago.channel.srv.mgr.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r5, "T::class.java.newInstance()");
        Intrinsics.checkNotNullExpressionValue(r2, HiAnalyticsConstant.Direction.REQUEST);
        ((net.ihago.channel.srv.mgr.a) ((com.yy.hiyo.proto.l) r5)).e(r2).a().a(new ActivieFriendsWindow$queryOnlineNum$2(this, r4)).a(new ActivieFriendsWindow$queryOnlineNum$3(r4));
    }

    private final void initView() {
        this.h.d.setNavOnClickListener(new d(this));
    }

    public static /* synthetic */ void xc(ActivieFriendsWindow r0, View r1) {
        Kc(r0, r1);
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @Nullable
    public View getNeedOffsetView() {
        return this.h.d;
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
    protected void onDestroy() {
        super.onDestroy();
    }
}
