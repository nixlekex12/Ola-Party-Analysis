package com.yy.hiyo.channel.guide.game;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.utils.JsonParam;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class b {

    @NotNull
    private final com.yy.hiyo.channel.guide.game.a a;

    @Nullable
    private com.yy.hiyo.channel.guide.callback.c b;

    public static final class a implements com.yy.hiyo.channel.guide.composequeue.b {
        final /* synthetic */ b a;
        final /* synthetic */ IComGameCallAppCallBack b;

        a(b r1, IComGameCallAppCallBack r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.guide.composequeue.b
        public long a() {
            return this.a.a().a();
        }

        @Override // com.yy.hiyo.channel.cbase.guide.queue.b
        public void b(@NotNull com.yy.hiyo.channel.cbase.guide.queue.a r3) {
            Intrinsics.checkNotNullParameter(r3, "task");
            this.b.callGame(JsonParam.Companion.c("{\"status\": 0}"));
        }

        @Override // com.yy.hiyo.channel.guide.composequeue.b
        public void c() {
            this.b.callGame(JsonParam.Companion.c("{\"status\": 1}"));
        }

        @Override // com.yy.hiyo.channel.guide.composequeue.b
        @NotNull
        public String getId() {
            String r0 = this.a.a().b();
            if (r0 != null) goto L6;
            return "";
        L6:
            return r0;
        }
    }

    public b(@NotNull com.yy.hiyo.channel.guide.game.a r2, @NotNull IComGameCallAppCallBack r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r3, "callback");
        this.a = r2;
        this.b = ((com.yy.hiyo.channel.guide.manager.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.guide.manager.b.class)).e2(new a(this, r3));
    }

    @NotNull
    public final com.yy.hiyo.channel.guide.game.a a() {
        return this.a;
    }

    public final void b() {
        com.yy.hiyo.channel.guide.callback.c r0 = this.b;
        if (r0 == null) goto L5;
        r0.b();
    L5:
        this.b = null;
    }
}
