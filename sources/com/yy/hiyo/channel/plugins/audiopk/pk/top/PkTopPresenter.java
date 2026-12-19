package com.yy.hiyo.channel.plugins.audiopk.pk.top;

import android.os.Message;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.t;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.h0;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.plugins.audiopk.pk.AbsAudioPkPresenter;
import com.yy.hiyo.channel.plugins.audiopk.pk.media.LinkMicMediaPresenter;
import com.yy.hiyo.channel.plugins.audiopk.pk.surrender.PkSurrenderPresenter;
import com.yy.hiyo.channel.plugins.audiopk.room.AudioPkContext;
import com.yy.hiyo.pk.base.audio.bean.m;
import com.yy.webservice.WebEnvSettings;
import com.yy.weight.YYPlaceHolderView;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.roompk.TeamTheme;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public class PkTopPresenter extends AbsAudioPkPresenter implements com.yy.hiyo.channel.cbase.context.e {
    private LiveData<Boolean> h;
    private LiveData<Boolean> i;

    @Nullable
    private PkTopView j;

    public PkTopPresenter() {
    }

    public final void Af() {
        ((PkSurrenderPresenter) getPresenter(PkSurrenderPresenter.class)).Rf();
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.pk.AbsAudioPkPresenter, com.yy.hiyo.channel.plugins.audiopk.pk.a
    public void T5(@NotNull String r1, int r2, int r3) {
        Intrinsics.checkNotNullParameter(r1, "pkId");
        if (r3 == 100) goto L8;
        PkTopView r4 = this.j;
        if (r4 == null) goto L9;
        r4.J3();
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public /* bridge */ /* synthetic */ void mo751if(com.yy.hiyo.channel.cbase.context.c r1) {
        xf((AudioPkContext) r1);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        PkTopView r0 = this.j;
        if (r0 == null) goto L6;
        r0.destroy();
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        xf((AudioPkContext) r1);
    }

    public final void qf(boolean r2) {
        LinkMicMediaPresenter r0 = (LinkMicMediaPresenter) getPresenter(LinkMicMediaPresenter.class);
        if (r2 == false) goto L5;
        r0.wf();
        return;
    L5:
        r0.vf();
    }

    @Nullable
    protected final PkTopView rf() {
        return this.j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int sf() {
        m r0 = ((AudioPkContext) getMvpContext()).n().getOwnTeam();
        if (r0 == null) goto L6;
        return r0.d();
    L6:
        return TeamTheme.TEAM_THEME_NONE.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [androidx.lifecycle.n, com.yy.hiyo.mvp.base.h] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "container");
        if ((r4 instanceof YYPlaceHolderView) == true) goto L5;
        return;
    L5:
        FragmentActivity r1 = ((AudioPkContext) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        PkTopView r0 = new PkTopView(r1);
        this.j = r0;
        Intrinsics.e(r0);
        ((YYPlaceHolderView) r4).c(r0);
        PkTopView r5 = this.j;
        Intrinsics.e(r5);
        r5.O3(getMvpContext(), this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int tf() {
        m r0 = ((AudioPkContext) getMvpContext()).n().getOtherTeam();
        if (r0 == null) goto L6;
        return r0.d();
    L6:
        return TeamTheme.TEAM_THEME_NONE.getValue();
    }

    @NotNull
    public final LiveData<Boolean> uf() {
        LiveData<Boolean> r0 = this.h;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("viewEnableVoice");
        return null;
    }

    @NotNull
    public final LiveData<Boolean> vf() {
        LiveData<Boolean> r0 = this.i;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("viewVisibleSurrender");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void wf() {
        m r0 = ((AudioPkContext) getMvpContext()).n().getOtherTeam();
        if (r0 == null) goto L9;
        String r1 = r0.b();
        if (r1 == null) goto L10;
        Message r2 = Message.obtain();
        r2.what = com.yy.appbase.a.d.f;
        EnterParam r3 = EnterParam.obtain(r1, 142);
        r3.entryInfo = new EntryInfo(FirstEntType.INSIDE_CHANNEL, "10", null, 4, null);
        r2.obj = r3;
        v.r().v(r2);
        return;
    L10:
        return;
    }

    public void xf(@NotNull AudioPkContext r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        if (getChannel().R2().yf().mode != 16) goto L5;
        LiveData<Boolean> r3 = ((LinkMicMediaPresenter) getPresenter(LinkMicMediaPresenter.class)).Af();
    L6:
        this.h = r3;
        if (getChannel().R2().yf().mode != 16) goto L9;
        t<Boolean> r4 = ((PkSurrenderPresenter) getPresenter(PkSurrenderPresenter.class)).Lf();
    L10:
        this.i = r4;
        return;
    L9:
        r4 = new t(Boolean.FALSE);
        goto L10
    L5:
        r3 = new t();
        goto L6
    }

    protected final void yf(@Nullable PkTopView r1) {
        this.j = r1;
    }

    public void zf() {
        WebEnvSettings r0 = new WebEnvSettings();
        r0.url = UriProvider.s();
        r0.disablePullRefresh = true;
        c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L8;
        h0 r2 = (h0) r1.U(h0.class);
        if (r2 == null) goto L9;
        r2.loadUrl(r0);
        return;
    L9:
        return;
    }
}
