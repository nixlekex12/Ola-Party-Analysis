package com.yy.hiyo.channel.plugins.micup;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.plugins.micup.impl.r;
import com.yy.hiyo.game.base.bean.GameInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class i implements com.yy.hiyo.channel.cbase.module.f {

    public static final class a implements com.yy.hiyo.channel.plugins.micup.songrepo.b {
        final /* synthetic */ r a;
        final /* synthetic */ Function1<Boolean, Unit> b;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.micup.i$a$a, reason: collision with other inner class name */
        public static final class C1593a implements com.yy.appbase.common.f<Boolean> {
            final /* synthetic */ Function1<Boolean, Unit> a;

            /* JADX WARN: Multi-variable type inference failed */
            C1593a(Function1<? super Boolean, Unit> r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.common.f
            public void a(long r3, @NotNull String r5) {
                Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
                this.a.invoke(Boolean.TRUE);
                com.yy.base.logger.m.d("MicUpPluginSelector", "requestSwitchSongRepo error, code=" + r3 + ", msg=" + r5, new Object[0]);
            }

            public void b(@Nullable Boolean r2) {
                this.a.invoke(Boolean.TRUE);
            }

            @Override // com.yy.appbase.common.f
            public /* bridge */ /* synthetic */ void onSuccess(Boolean r1) {
                b(r1);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        a(r r1, Function1<? super Boolean, Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.plugins.micup.songrepo.b
        public void Xa(@NotNull com.yy.hiyo.channel.plugins.micup.songrepo.g r4) {
            Intrinsics.checkNotNullParameter(r4, "songRepo");
            this.a.d(r4, new C1593a(this.b));
        }
    }

    public i() {
    }

    @Override // com.yy.hiyo.channel.cbase.module.f
    public boolean a(@NotNull GameInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "info");
        return Intrinsics.c("micup", r2.gid);
    }

    @Override // com.yy.hiyo.channel.cbase.module.f
    public void b(@NotNull BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> r2, @NotNull GameInfo r3, @NotNull Function1<? super Boolean, Unit> r4) {
        Intrinsics.checkNotNullParameter(r2, "presenter");
        Intrinsics.checkNotNullParameter(r3, "info");
        Intrinsics.checkNotNullParameter(r4, "callback");
        r r5 = new r(r2.e());
        r5.e(r2.ef(), new a(r5, r4));
    }
}
