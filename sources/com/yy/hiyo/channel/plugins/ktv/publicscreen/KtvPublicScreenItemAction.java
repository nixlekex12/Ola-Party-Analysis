package com.yy.hiyo.channel.plugins.ktv.publicscreen;

import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.featurelog.d;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.network.g;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVMusicInfo;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.j;
import com.yy.hiyo.channel.cbase.publicscreen.msg.RecommendSongMsg;
import com.yy.hiyo.channel.plugins.ktv.KTVPresenter;
import com.yy.hiyo.mvp.base.h;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.ktv.api.search.ErrCode;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class KtvPublicScreenItemAction {

    public static final class a implements com.yy.hiyo.channel.cbase.module.ktv.a<Object> {
        final /* synthetic */ h a;
        final /* synthetic */ RecommendSongMsg b;
        final /* synthetic */ String c;

        a(h r1, RecommendSongMsg r2, String r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.hiyo.channel.cbase.module.ktv.a
        public void onFail(int r4, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, "errorMessage");
            d.b("FTKTVBase", "onSong fail, code:%s, errorMessage:%s", new Object[]{Integer.valueOf(r4), r5});
            if (r4 != ErrCode.kErrNotFound.getValue()) goto L7;
            com.yy.hiyo.channel.plugins.ktv.utils.a r6 = com.yy.hiyo.channel.plugins.ktv.utils.a.a;
            String r7 = this.c;
            String r2 = "5";
        L5:
            r6.b(r7, "13", "1", r2);
            return;
        L7:
            if (r4 != ErrCode.kErrSongStatusDiscontinued.getValue()) goto L10;
            r6 = com.yy.hiyo.channel.plugins.ktv.utils.a.a;
            r7 = this.c;
            r2 = "6";
            goto L5
        }

        @Override // com.yy.hiyo.channel.cbase.module.ktv.a
        public void onSuccess(@NotNull Object r5) {
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
            d.b("FTKTVBase", "onSong success:%s", new Object[]{r5});
            j r6 = ((IPublicScreenModulePresenter) this.a.getPresenter(IPublicScreenModulePresenter.class)).pf();
            if (r6 == null) goto L5;
            r6.l0(this.b);
        L5:
            com.yy.hiyo.channel.plugins.ktv.utils.a.a.b(this.c, "13", "1", "");
        }
    }

    public KtvPublicScreenItemAction() {
    }

    public static /* synthetic */ void a(h r0) {
        e(r0);
    }

    public static final /* synthetic */ boolean b(KtvPublicScreenItemAction r0, h r1, Message r2) {
        return r0.d(r1, r2);
    }

    private final boolean d(final h r5, Message r6) {
        Object r7 = r6.obj;
        Intrinsics.f(r7, "null cannot be cast to non-null type com.yy.hiyo.channel.cbase.publicscreen.msg.RecommendSongMsg");
        RecommendSongMsg r8 = (RecommendSongMsg) r7;
        if (g.N(r5.getContext()) == true) goto L6;
        d.b("FTKTVBase", "onSong not network", new Object[0]);
        u.W(new b(r5));
        return true;
    L6:
        KTVMusicInfo r0 = r8.getInfo();
        if (r0 == null) goto L9;
        String r1 = r0.getSongId();
    L10:
        ((KTVPresenter) r5.getPresenter(KTVPresenter.class)).Q0(r1, new a(r5, r8, r1));
        return false;
    L9:
        r1 = null;
        goto L10
    }

    private static final void e(h r1) {
        Intrinsics.checkNotNullParameter(r1, "$mvpContext");
        ToastUtils.l(r1.getContext(), R.string.check_network_and_retry);
    }

    @NotNull
    public final Function1<Message, Unit> c(@NotNull final h r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        return new KtvPublicScreenItemAction$action$1(this, r2);
    }
}
