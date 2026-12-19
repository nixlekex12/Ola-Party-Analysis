package com.yy.hiyo.channel.plugins.audiopk.room;

import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class AudioPkPreparePresenter extends AbsPluginPresenter {

    public static final class a implements com.yy.hiyo.channel.cbase.context.pagelifecycle.b {
        final /* synthetic */ f a;

        a(f r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(f r0) {
            b(r0);
        }

        private static final void b(f r1) {
            Intrinsics.checkNotNullParameter(r1, "$callback");
            r1.a();
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void I4() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.b(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void T7() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.g(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void g6() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.a(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void i3() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.f(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void l() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.c(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void onDetach() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.d(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void onHidden() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.e(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public void onShown() {
            final f r0 = this.a;
            u.W(new e(r0));
        }
    }

    public AudioPkPreparePresenter() {
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.d
    public boolean d8() {
        return false;
    }

    public final void tf(@NotNull com.yy.hiyo.pk.base.audio.d r3, @NotNull final f r4) {
        Intrinsics.checkNotNullParameter(r3, "audioPkModel");
        Intrinsics.checkNotNullParameter(r4, "callback");
        if (bf().t() == true) goto L5;
        ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).E5().G4(new a(r4));
    L6:
        r3.n7(e(), new AudioPkPreparePresenter$init$2(r4));
        return;
    L5:
        r4.a();
        goto L6
    }
}
