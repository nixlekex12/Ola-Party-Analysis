package com.yy.hiyo.channel.plugins.audiopk.service;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.callback.b;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.x;
import com.yy.hiyo.channel.plugins.audiopk.invite.data.AudioPkInviteDataModel;
import com.yy.hiyo.channel.plugins.audiopk.invite.data.g;
import com.yy.hiyo.channel.plugins.audiopk.invite.data.h;
import com.yy.hiyo.channel.plugins.audiopk.invite.data.l;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class AudioPkService extends com.yy.hiyo.channel.service.audiopk.a {

    @NotNull
    private final j d;

    @NotNull
    private final j f;

    @NotNull
    private final j g;
    private boolean h;

    public static final class a implements b<Boolean> {
        final /* synthetic */ AudioPkService a;
        final /* synthetic */ Function1<Boolean, Unit> b;

        /* JADX WARN: Multi-variable type inference failed */
        a(AudioPkService r1, Function1<? super Boolean, Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1.booleanValue(), r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            this.b.invoke(Boolean.valueOf(AudioPkService.Th(this.a)));
        }

        public void a(boolean r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            AudioPkService.Wh(this.a, r2);
            this.b.invoke(Boolean.valueOf(r2));
        }
    }

    public AudioPkService(@NotNull final com.yy.hiyo.channel.base.service.j r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        super(r2);
        this.d = k.b(new AudioPkService$dataModel$2(r2));
        this.f = k.b(new AudioPkService$inviteData$2(this));
        this.g = k.b(new AudioPkService$pluginDataListener$2(this));
    }

    public static final /* synthetic */ boolean Th(AudioPkService r0) {
        return r0.h;
    }

    public static final /* synthetic */ void Wh(AudioPkService r0, boolean r1) {
        r0.h = r1;
    }

    private final AudioPkService$pluginDataListener$2.a ci() {
        return (AudioPkService$pluginDataListener$2.a) this.g.getValue();
    }

    private final void gi(Function1<? super Boolean, Unit> r3) {
        Zh().q(new a(this, r3));
    }

    @Override // com.yy.hiyo.channel.service.audiopk.a
    public boolean Nh(@NotNull Function1<? super Boolean, Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        gi(r2);
        return this.h;
    }

    @NotNull
    public final AudioPkInviteDataModel Zh() {
        return (AudioPkInviteDataModel) this.d.getValue();
    }

    @NotNull
    public final h bi() {
        return (h) this.f.getValue();
    }

    @Nullable
    public final String fi(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "id");
        g r0 = bi().a().f();
        if (r0 == null) goto L13;
        List<l> r1 = r0.g();
        if (r1 == null) goto L18;
        Iterator<T> r2 = r1.iterator();
    L8:
        if (r2.hasNext() == false) goto L19;
        l r3 = (l) r2.next();
        if (Intrinsics.c(r3.a(), r4) == false) goto L8;
        return r3.b();
    L19:
        return "";
    L18:
        return "";
    L13:
        return "";
    }

    @Override // com.yy.hiyo.channel.service.a, com.yy.hiyo.channel.base.service.pluginservice.a, com.yy.hiyo.channel.base.service.f
    public void onDestroy() {
        super.onDestroy();
        com.yy.hiyo.channel.base.service.j r0 = this.a;
        if (r0 == null) goto L8;
        com.yy.hiyo.channel.base.service.plugin.a r1 = r0.R2();
        if (r1 == null) goto L9;
        r1.k1(ci());
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.service.a
    public void sh(boolean r3, @NotNull ChannelDetailInfo r4, @NotNull x r5) {
        Intrinsics.checkNotNullParameter(r4, "info");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.sh(r3, r4, r5);
        ChannelPluginData r6 = r5.b;
        if (r6 == null) goto L5;
        int r7 = r6.mode;
    L6:
        Object[] r0 = new Object[2];
        r0[0] = Integer.valueOf(r7);
        ChannelInfo r8 = r4.baseInfo;
        if (r8 == null) goto L9;
        String r9 = r8.getChannelId();
    L10:
        r0[1] = r9;
        m.l("FTAPkService", "onJoined model: %d, channelId: %s", r0);
        if (r7 != 10) goto L13;
        gi(AudioPkService$onJoined$1.INSTANCE);
    L13:
        this.a.R2().Y2(ci());
        return;
    L9:
        r9 = null;
        goto L10
    L5:
        r7 = 0;
        goto L6
    }
}
