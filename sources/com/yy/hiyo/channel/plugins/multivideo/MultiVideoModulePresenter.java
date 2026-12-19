package com.yy.hiyo.channel.plugins.multivideo;

import com.yy.hiyo.channel.base.service.z0;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.cbase.module.multivideo.IMultiVideoModulePresenter;
import com.yy.hiyo.channel.plugins.multivideo.bottombar.MultiVideoBottomAddPresenter;
import com.yy.hiyo.channel.plugins.multivideo.light.LightPanelPresenter;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class MultiVideoModulePresenter extends IMultiVideoModulePresenter<com.yy.hiyo.channel.plugins.voiceroom.b, ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b>> {

    public static final class a implements com.yy.appbase.callback.b<y> {
        final /* synthetic */ Function0<Unit> a;

        a(Function0<Unit> r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(y r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@Nullable y r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            boolean r4 = true;
            if (r2 != null) goto L5;
        L7:
            r4 = false;
        L8:
            if (r4 == false) goto L11;
            this.a.invoke();
            return;
        L11:
            return;
        L5:
            if (r2.e() != true) goto L7;
            goto L7
        }
    }

    public MultiVideoModulePresenter() {
    }

    @Override // com.yy.hiyo.channel.cbase.module.multivideo.IMultiVideoModulePresenter
    public boolean jf() {
        return LightPanelPresenter.l.b();
    }

    @Override // com.yy.hiyo.channel.cbase.module.multivideo.IMultiVideoModulePresenter
    public void kf(@NotNull Function0<Unit> r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        ((MultiVideoKtvPresenter) getPresenter(MultiVideoKtvPresenter.class)).yf(new a(r3));
    }

    @Override // com.yy.hiyo.channel.cbase.module.multivideo.IMultiVideoModulePresenter
    public void lf(boolean r2) {
        ((MultiVideoPresenter) getPresenter(MultiVideoPresenter.class)).ag(r2);
    }

    @Override // com.yy.hiyo.channel.cbase.module.multivideo.IMultiVideoModulePresenter
    public void mf() {
        ((LightPanelPresenter) getPresenter(LightPanelPresenter.class)).nf();
    }

    @Override // com.yy.hiyo.channel.cbase.module.multivideo.IMultiVideoModulePresenter
    public void nf(int r9, long r10, boolean r12, boolean r13, @Nullable z0 r14) {
        ((MultiVideoPresenter) getPresenter(MultiVideoPresenter.class)).Cf(r9, r10, r12, r13, r14);
    }

    @Override // com.yy.hiyo.channel.cbase.module.multivideo.IMultiVideoModulePresenter
    public void pf() {
        ((MultiVideoBottomAddPresenter) getPresenter(MultiVideoBottomAddPresenter.class)).tf();
    }

    @Override // com.yy.hiyo.channel.cbase.module.multivideo.IMultiVideoModulePresenter
    public void qf() {
        ((MultiVideoBottomAddPresenter) getPresenter(MultiVideoBottomAddPresenter.class)).uf();
    }

    @Override // com.yy.hiyo.channel.cbase.module.multivideo.IMultiVideoModulePresenter
    public boolean rf() {
        return ((MultiVideoPresenter) getPresenter(MultiVideoPresenter.class)).Ef();
    }

    @Override // com.yy.hiyo.channel.cbase.module.multivideo.IMultiVideoModulePresenter
    public void sf(boolean r2) {
        ((MultiVideoKtvPresenter) getPresenter(MultiVideoKtvPresenter.class)).Ef(true);
    }
}
