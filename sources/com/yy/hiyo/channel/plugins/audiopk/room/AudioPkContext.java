package com.yy.hiyo.channel.plugins.audiopk.room;

import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class AudioPkContext extends ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b> {

    @NotNull
    private final com.yy.hiyo.pk.base.audio.a v;

    @NotNull
    private final com.yy.hiyo.pk.base.audio.d w;
    private final int x;

    public static final class a implements com.yy.hiyo.pk.base.audio.e {
        final /* synthetic */ AudioPkContext a;
        final /* synthetic */ e0 b;

        a(AudioPkContext r1, e0 r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.pk.base.audio.e
        public void a(@NotNull String r2, @NotNull String r3, int r4, int r5) {
            Intrinsics.checkNotNullParameter(r2, "lastPkId");
            Intrinsics.checkNotNullParameter(r3, "pkId");
            AudioPkContext.l(this.a, Intrinsics.c(r2, r3), r4, r5);
        }

        @Override // com.yy.hiyo.pk.base.audio.e
        @NotNull
        public String x() {
            String r0 = this.b.e();
            Intrinsics.checkNotNullExpressionValue(r0, "channel.channelId");
            return r0;
        }
    }

    public AudioPkContext(@NotNull e0 r2, @NotNull EnterParam r3, @NotNull ChannelPluginData r4, @NotNull com.yy.hiyo.pk.base.audio.a r5, @NotNull com.yy.hiyo.pk.base.audio.d r6, int r7) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        Intrinsics.checkNotNullParameter(r3, "enterParams");
        Intrinsics.checkNotNullParameter(r4, "pluginData");
        Intrinsics.checkNotNullParameter(r5, "audioPkData");
        Intrinsics.checkNotNullParameter(r6, "audioPkModel");
        super(r2, r3);
        this.v = r5;
        this.w = r6;
        this.x = r7;
        d().c(new com.yy.hiyo.channel.plugins.audiopk.room.a(this));
        r6.he(new a(this, r2));
    }

    public static /* synthetic */ void i(AudioPkContext r0, com.yy.hiyo.mvp.base.e r1) {
        k(r0, r1);
    }

    private static final void k(AudioPkContext r3, com.yy.hiyo.mvp.base.e r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if ((r4 instanceof com.yy.hiyo.channel.plugins.audiopk.pk.a) == false) goto L6;
        r3.t(true, (com.yy.hiyo.channel.plugins.audiopk.pk.a) r4, 0, r3.v.getPkState());
        return;
    }

    public static final /* synthetic */ void l(AudioPkContext r0, boolean r1, int r2, int r3) {
        r0.r(r1, r2, r3);
    }

    private final boolean p(boolean r2, int r3, int r4) {
        if (r2 == false) goto L8;
        if (r3 != r4) goto L5;
    L7:
        return false;
    L5:
        if (this.v.isLegalPkState(r3, r4, r2) == false) goto L7;
    L8:
        return true;
    }

    private final void r(boolean r4, int r5, int r6) {
        if (p(r4, r5, r6) == false) goto L5;
        m.l("FTAPk", "notifyPkStatusLifecycle: isPkIdEquals:" + r4 + ", oldState:" + r5 + " ,newState:" + r6, new Object[0]);
        com.yy.hiyo.channel.plugins.audiopk.a.a.c(r6);
    L5:
        List<com.yy.hiyo.mvp.base.e> r0 = d().g();
        Intrinsics.checkNotNullExpressionValue(r0, "presenterProvider.all");
        Iterator<T> r1 = r0.iterator();
    L7:
        if (r1.hasNext() == false) goto L11;
        com.yy.hiyo.mvp.base.e r2 = (com.yy.hiyo.mvp.base.e) r1.next();
        if ((r2 instanceof com.yy.hiyo.channel.plugins.audiopk.pk.a) == false) goto L7;
        t(r4, (com.yy.hiyo.channel.plugins.audiopk.pk.a) r2, r5, r6);
        goto L7
    }

    private final void t(boolean r1, com.yy.hiyo.channel.plugins.audiopk.pk.a r2, int r3, int r4) {
        if (p(r1, r3, r4) == true) goto L5;
        return;
    L5:
        r2.T5(this.v.getPkId(), r3, r4);
        if (r4 != 99) goto L8;
        r2.onPkStart(this.v.getPkId());
        return;
    L8:
        if (r4 != 100) goto L10;
        r2.onPking(this.v.getPkId());
        return;
    L10:
        if (r4 != 300) goto L12;
        r2.onPkShowResult(this.v.getPkId());
        return;
    L12:
        if (r4 != 301) goto L14;
        r2.onPkPunish(this.v.getPkId());
        return;
    L14:
        if (r4 != 500) goto L26;
        r2.onPkEnd(this.v.getPkId());
        return;
    }

    public final int m() {
        return this.x;
    }

    @NotNull
    public final com.yy.hiyo.pk.base.audio.a n() {
        return this.v;
    }

    @NotNull
    public final com.yy.hiyo.pk.base.audio.d o() {
        return this.w;
    }
}
