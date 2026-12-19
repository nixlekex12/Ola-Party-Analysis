package com.yy.hiyo.channel.cbase.context;

import android.annotation.SuppressLint;
import androidx.annotation.CallSuper;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.o9;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ThemeItemBean;
import com.yy.hiyo.channel.base.bean.p;
import com.yy.hiyo.channel.base.bean.q;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.base.service.f1;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.base.service.z;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.c;
import com.yy.hiyo.channel.cbase.model.bean.RoomData;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.mvp.base.h;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nonnull;
import kotlin.Deprecated;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseChannelPresenter<PAGE extends com.yy.hiyo.channel.cbase.c, T extends c<PAGE>> extends BasePresenter<T> implements d<PAGE>, y.b, d1.m {

    @NotNull
    public static final a f = null;

    @Nullable
    private static WeakReference<h> g;

    @Nullable
    private WeakReference<com.yy.hiyo.channel.cbase.c> a;
    private boolean b;
    private boolean c;
    private boolean d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final void a(@Nullable WeakReference<h> r1) {
            BaseChannelPresenter.Xe(r1);
        }
    }

    static {
        f = new a(null);
    }

    public BaseChannelPresenter() {
    }

    public static final /* synthetic */ void Xe(WeakReference r0) {
        g = r0;
    }

    private final boolean gf() {
        o9 r0 = (o9) UnifyConfig.INSTANCE.getConfigData(BssCode.RADIO_ENABLE_CONFIG);
        if (this.b == false) goto L14;
        WeakReference<h> r1 = g;
        Boolean r2 = null;
        if (r1 == null) goto L7;
        h r3 = r1.get();
    L8:
        if (r3 == null) goto L14;
        if (r0 == null) goto L12;
        r2 = Boolean.valueOf(r0.a());
    L12:
        if (com.yy.appbase.extension.a.a(r2) == false) goto L14;
        return true;
    L7:
        r3 = null;
    L14:
        return false;
    }

    public final int B() {
        return getChannel().R2().yf().getMode();
    }

    @Override // com.yy.hiyo.channel.cbase.context.d
    @CallSuper
    public void Fc(@NotNull PAGE r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        this.c = r3;
        this.a = new WeakReference(r2);
        this.b = r2.u();
        this.d = true;
    }

    @Override // com.yy.hiyo.channel.base.service.y.b
    public /* synthetic */ void Hc(String r1, long r2) {
        z.b(this, r1, r2);
    }

    @NotNull
    protected final com.yy.hiyo.mvp.base.b<q> L2() {
        com.yy.hiyo.mvp.base.b<q> r0 = getMvpContext().L2();
        Intrinsics.checkNotNullExpressionValue(r0, "mvpContext.notifyDispatcher");
        return r0;
    }

    @Deprecated
    @SuppressLint({"NoChineseForFile"})
    protected final void Ye() {
        this.a = null;
    }

    @NotNull
    public final ChannelDetailInfo Ze() {
        ChannelDetailInfo r0 = getChannel().x().a1();
        if (r0 != null) goto L6;
        ChannelDetailInfo r1 = new ChannelDetailInfo();
        r1.baseInfo.gid = e();
        m.e("BaseChannelPresenter", new IllegalStateException("channelDetailInfo null, " + e()));
        return r1;
    L6:
        return r0;
    }

    @Override // com.yy.hiyo.channel.base.service.y.b
    public /* synthetic */ void aa(String r1, String r2) {
        z.d(this, r1, r2);
    }

    @NotNull
    public final String af() {
        String r0 = Ze().baseInfo.name;
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0;
    }

    @NotNull
    protected final com.yy.hiyo.channel.cbase.c bf() {
        WeakReference<com.yy.hiyo.channel.cbase.c> r0 = this.a;
        if (r0 == null) goto L5;
        com.yy.hiyo.channel.cbase.c r1 = r0.get();
    L6:
        Intrinsics.f(r1, "null cannot be cast to non-null type com.yy.hiyo.channel.cbase.AbsPage");
        return r1;
    L5:
        r1 = null;
        goto L6
    }

    @NotNull
    public final String cf() {
        String r0 = getChannel().R2().yf().getPluginId();
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0;
    }

    @Nullable
    public RoomData df() {
        T r0 = getMvpContext();
        if ((r0 instanceof ChannelPageContext) == false) goto L5;
        ChannelPageContext r1 = (ChannelPageContext) r0;
    L6:
        if (r1 != null) goto L8;
        return null;
    L8:
        return r1.h();
    L5:
        r1 = null;
        goto L6
    }

    @NotNull
    public String e() {
        String r0 = getChannel().e();
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0;
    }

    @Override // com.yy.hiyo.channel.base.service.y.b
    public /* synthetic */ void e4(String r1, List r2) {
        z.c(this, r1, r2);
    }

    @NotNull
    public AbsChannelWindow ef() {
        return bf().r();
    }

    protected final boolean ff() {
        return this.b;
    }

    @Override // com.yy.hiyo.channel.base.service.y.b
    public /* synthetic */ void g5(String r1, ChannelDetailInfo r2) {
        z.a(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.base.service.y.b
    public /* synthetic */ void g9(String r1, p r2, List r3, List r4, ThemeItemBean r5) {
        z.e(this, r1, r2, r3, r4, r5);
    }

    @NotNull
    public e0 getChannel() {
        e0 r0 = getMvpContext().getChannel();
        Intrinsics.checkNotNullExpressionValue(r0, "mvpContext.channel");
        return r0;
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter, com.yy.hiyo.mvp.base.e
    @NotNull
    public h getPresenterContext() {
        if (getMvpContext().isDestroy() == false) goto L23;
        if (gf() == false) goto L23;
        if (g.f == true) goto L9;
    L13:
        WeakReference<h> r0 = g;
        if (r0 == null) goto L16;
        h r1 = r0.get();
    L17:
        if (r1 == null) goto L23;
        if (r1.isDestroy() == true) goto L23;
        m.d("BaseChannelPresenter", "getPresenterContext error!", new Object[0]);
        return r1;
    L16:
        r1 = null;
        goto L17
    L9:
        if (com.yy.base.utils.g.e() == false) goto L13;
        throw new IllegalStateException("复用AbsPage异常，getPresenter context is destroy，请检查具体业务!");
    L23:
        return super.getMvpContext();
    }

    public final boolean hf() {
        return this.d;
    }

    /* JADX INFO: renamed from: if */
    public void mo751if(@Nonnull @NotNull T r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.onInit(r2);
        r2.getChannel().x().c5(this);
        r2.getChannel().t3().Na(this);
    }

    @Override // com.yy.hiyo.channel.cbase.context.d
    public void la(@Nullable PAGE r1) {
        this.d = false;
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        getChannel().x().U3(this);
        getChannel().t3().n2(this);
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        mo751if((c) r1);
    }

    @Override // com.yy.hiyo.channel.base.service.d1.m
    public /* synthetic */ void onMemberListChanged(String r1, ArrayList r2) {
        f1.a(this, r1, r2);
    }

    public /* synthetic */ void onMyRoleChanged(String r1, int r2) {
        f1.b(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.base.service.d1.m
    public /* synthetic */ void onRoleChanged(String r1, long r2, int r4) {
        f1.c(this, r1, r2, r4);
    }

    @Override // com.yy.hiyo.channel.base.service.d1.m
    public /* synthetic */ void onSpeakBanned(long r1, boolean r3) {
        f1.d(this, r1, r3);
    }
}
