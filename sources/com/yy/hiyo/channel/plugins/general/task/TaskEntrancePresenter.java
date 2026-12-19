package com.yy.hiyo.channel.plugins.general.task;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.hiyo.channel.base.bean.FamilyData;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.g0;
import com.yy.hiyo.channel.base.v;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.context.e;
import com.yy.hiyo.channel.plugins.family.base.n;
import com.yy.hiyo.channel.plugins.family.base.q;
import com.yy.hiyo.proto.p0;
import com.yy.weight.YYPlaceHolderView;
import com.yy.yylite.commonbase.hiido.i;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.j0;
import kotlin.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import kotlin.o;
import net.ihago.money.api.family.IsTodaySignInRes;
import net.ihago.money.api.family.SignInReq;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class TaskEntrancePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements e {

    @NotNull
    public static final a m = null;

    @Nullable
    private Function0<Unit> h;

    @Nullable
    private com.yy.hiyo.channel.plugins.general.task.c i;

    @NotNull
    private String j;

    @NotNull
    private String k;

    @NotNull
    private final j l;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements com.yy.appbase.callback.b<q> {
        final /* synthetic */ TaskEntrancePresenter a;

        b(TaskEntrancePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(q r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@NotNull q r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r4, "ext");
            TaskEntrancePresenter r5 = this.a;
            com.yy.hiyo.channel.plugins.family.base.c r0 = r3.a();
            FamilyData r1 = null;
            if (r0 == null) goto L5;
            String r2 = r0.b();
        L7:
            if (TaskEntrancePresenter.pf(r5, r2) == false) goto L20;
            l r6 = (l) ServiceManagerProxy.getService(l.class);
            com.yy.hiyo.channel.plugins.family.base.c r7 = r3.a();
            if (r7 == null) goto L11;
            String r8 = r7.b();
        L12:
            com.yy.hiyo.channel.base.service.j r9 = r6.tm(r8);
            if (r9 == null) goto L17;
            g0 r10 = r9.E3();
            if (r10 == null) goto L17;
            r1 = r10.k0();
        L17:
            if (r1 == null) goto L21;
            TaskEntrancePresenter.mf(this.a).d(r1);
            return;
        L21:
            return;
        L11:
            r8 = null;
            goto L12
        L20:
            return;
        L5:
            r2 = null;
            goto L7
        }
    }

    public static final class c implements com.yy.appbase.callback.b<com.yy.hiyo.channel.plugins.family.base.c> {
        final /* synthetic */ Function1<String, Unit> a;
        final /* synthetic */ TaskEntrancePresenter b;
        final /* synthetic */ boolean c;

        /* JADX WARN: Multi-variable type inference failed */
        c(Function1<? super String, Unit> r1, TaskEntrancePresenter r2, boolean r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(com.yy.hiyo.channel.plugins.family.base.c r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            Function1<String, Unit> r4 = this.a;
            if (this.c == false) goto L5;
            String r5 = UriProvider.l0();
        L6:
            Intrinsics.checkNotNullExpressionValue(r5, "if (isHalf) UriProvider.…llScreenTaskEntranceUrl()");
            r4.invoke(r5);
            return;
        L5:
            r5 = UriProvider.c0();
            goto L6
        }

        public void a(@NotNull com.yy.hiyo.channel.plugins.family.base.c r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r3, "ext");
            if (r2.m() == false) goto L6;
            Function1<String, Unit> r4 = this.a;
            String r5 = UriProvider.X(TaskEntrancePresenter.kf(this.b));
            String r0 = "getFamilyTaskUrl(getFamilyId())";
        L5:
            Intrinsics.checkNotNullExpressionValue(r5, r0);
            r4.invoke(r5);
            return;
        L6:
            r4 = this.a;
            if (this.c == false) goto L9;
            r5 = UriProvider.l0();
        L10:
            r0 = "if (isHalf) UriProvider.…llScreenTaskEntranceUrl()";
            goto L5
        L9:
            r5 = UriProvider.c0();
            goto L10
        }
    }

    public static final class d implements com.yy.appbase.callback.b<IsTodaySignInRes> {
        final /* synthetic */ String a;
        final /* synthetic */ TaskEntrancePresenter b;

        d(String r1, TaskEntrancePresenter r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(IsTodaySignInRes r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@NotNull IsTodaySignInRes r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r2, "signInRes");
            Intrinsics.checkNotNullParameter(r3, "ext");
            Boolean r4 = r2.sign_not_open;
            Intrinsics.checkNotNullExpressionValue(r4, "signInRes.sign_not_open");
            if (r4.booleanValue() == false) goto L6;
            m.l("TaskEntrancePresenter", "sign not open, not need remind sign", new Object[0]);
            return;
        L6:
            d1.y("key_last_query_sign_time", this.a);
            Boolean r5 = r2.is_sign_in;
            Intrinsics.checkNotNullExpressionValue(r5, "signInRes.is_sign_in");
            d1.u("key_is_today_has_sign", r5.booleanValue());
            if (r2.is_sign_in.booleanValue() == true) goto L12;
            com.yy.hiyo.channel.plugins.general.task.c r6 = TaskEntrancePresenter.nf(this.b);
            if (r6 == null) goto L13;
            r6.u3();
            return;
        L13:
            return;
        }
    }

    static {
        m = new a(null);
    }

    public TaskEntrancePresenter() {
        this.j = "2";
        this.k = "";
        this.l = k.b(new TaskEntrancePresenter$mBinder$2(this));
    }

    private final void Af() {
        String r0 = d1.o("key_last_query_sign_time");
        String r1 = com.yy.base.utils.m.c(new Date(), "yyyy-MM-dd");
        if (Intrinsics.c(r0, r1) == true) goto L6;
        ((v) ServiceManagerProxy.getService(v.class)).wb(new d(r1, this));
        return;
    L6:
        if (d1.g("key_is_today_has_sign", false) == true) goto L12;
        com.yy.hiyo.channel.plugins.general.task.c r2 = this.i;
        if (r2 == null) goto L13;
        r2.u3();
        return;
    L13:
        return;
    }

    private final void Bf(String r3, Map<String, String> r4) {
        com.yy.yylite.commonbase.hiido.a r5 = com.yy.yylite.commonbase.hiido.a.o().d("60080002").p("function_id", r3);
        if (r4 == null) goto L8;
        Iterator<Map.Entry<String, String>> r6 = r4.entrySet().iterator();
    L6:
        if (r6.hasNext() == false) goto L8;
        Map.Entry<String, String> r0 = r6.next();
        r5.p(r0.getKey(), r0.getValue());
    L8:
        i.O(r5);
    }

    private final void Cf(final Function0<Unit> r4) {
        p0.a r0 = p0.a;
        Object r1 = net.ihago.money.api.family.b.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r1, "T::class.java.newInstance()");
        SignInReq r2 = new SignInReq.Builder().build();
        Intrinsics.checkNotNullExpressionValue(r2, "Builder().build()");
        ((net.ihago.money.api.family.b) ((com.yy.hiyo.proto.l) r1)).a(r2).a().a(new TaskEntrancePresenter$requestSignIn$1(r4)).a(new TaskEntrancePresenter$requestSignIn$2(r4));
    }

    private final void Jf() {
        com.yy.hiyo.channel.plugins.general.task.c r0 = this.i;
        if (r0 == null) goto L5;
        com.yy.weight.extensions.k.Y(r0);
    L5:
        Bf("task_entry_show", j0.m(new Pair[]{o.a("pg_location", this.j)}));
        Af();
    }

    public static /* synthetic */ void jf(TaskEntrancePresenter r0) {
        zf(r0);
    }

    public static final /* synthetic */ String kf(TaskEntrancePresenter r0) {
        return r0.sf();
    }

    public static final /* synthetic */ String lf(TaskEntrancePresenter r0) {
        return r0.j;
    }

    public static final /* synthetic */ com.yy.base.event.kvo.helper.a mf(TaskEntrancePresenter r0) {
        return r0.uf();
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.general.task.c nf(TaskEntrancePresenter r0) {
        return r0.i;
    }

    public static final /* synthetic */ boolean pf(TaskEntrancePresenter r0, String r1) {
        return r0.yf(r1);
    }

    public static final /* synthetic */ void qf(TaskEntrancePresenter r0, String r1, Map r2) {
        r0.Bf(r1, r2);
    }

    public static final /* synthetic */ void rf(TaskEntrancePresenter r0, Function0 r1) {
        r0.Cf(r1);
    }

    private final String sf() {
        if (Intrinsics.c(this.j, "2") == false) goto L6;
        return this.k;
    L6:
        return e();
    }

    private final void tf() {
        ((n) ServiceManagerProxy.getService(n.class)).YD(true, new b(this));
    }

    private final com.yy.base.event.kvo.helper.a uf() {
        return (com.yy.base.event.kvo.helper.a) this.l.getValue();
    }

    private final void wf(boolean r4, Function1<? super String, Unit> r5) {
        ((n) ServiceManagerProxy.getService(n.class)).H0(sf(), new c(r5, this, r4));
    }

    private final boolean yf(String r2) {
        return Intrinsics.c(sf(), r2);
    }

    private static final void zf(TaskEntrancePresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.tf();
    }

    public final void Df() {
        com.yy.hiyo.channel.plugins.general.task.c r0 = this.i;
        if (r0 == null) goto L6;
        r0.t3();
        return;
    }

    public final void Ef(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "fid");
        this.k = r2;
    }

    public final void Ff(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.FROM);
        this.j = r2;
    }

    public final void Gf() {
        wf(false, new TaskEntrancePresenter$setFullScreenUrl$1(this));
    }

    public final void Hf() {
        wf(true, new TaskEntrancePresenter$setHalfScreenUrl$1(this));
    }

    public final void If(@Nullable Function0<Unit> r1) {
        this.h = r1;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
    }

    @KvoMethodAnnotation(name = "kvo_family_func_score", sourceClass = FamilyData.class)
    public final void onFamilyFuncChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        if (Intrinsics.c((Boolean) r2.o(), Boolean.TRUE) == false) goto L6;
        Jf();
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.base.service.d1.m
    public void onMyRoleChanged(@Nullable String r3, int r4) {
        m.l("TaskEntrancePresenter", r3 + " onMyRoleChanged " + r4, new Object[0]);
        u.r(new com.yy.hiyo.channel.plugins.general.task.a(this), 1500);
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "container");
        if ((r4 instanceof YYPlaceHolderView) == true) goto L5;
        return;
    L5:
        FragmentActivity r1 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        com.yy.hiyo.channel.plugins.general.task.c r0 = new com.yy.hiyo.channel.plugins.general.task.c(r1, this.j);
        com.yy.weight.extensions.k.E(r0);
        ((YYPlaceHolderView) r4).c(r0);
        this.i = r0;
        tf();
    }

    @Nullable
    public final Function0<Unit> vf() {
        return this.h;
    }

    @Nullable
    public final View xf() {
        return this.i;
    }
}
