package com.yy.hiyo.share.hagoshare.selectpage.channellist.domain;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.architecture.c;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class a {

    /* JADX INFO: renamed from: com.yy.hiyo.share.hagoshare.selectpage.channellist.domain.a$a, reason: collision with other inner class name */
    @SourceDebugExtension
    public static final class C2328a implements l.f {
        final /* synthetic */ com.yy.base.callback.a<c<List<com.yy.hiyo.share.hagoshare.selectpage.channellist.data.a>>> a;

        C2328a(com.yy.base.callback.a<c<List<com.yy.hiyo.share.hagoshare.selectpage.channellist.data.a>>> r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.l.f
        public void a(int r3, @Nullable Exception r4) {
            m.d("GetJoinedChannelsUseCase", "loadJoinedChannels onError code: " + r3 + ",error: " + r4, new Object[0]);
            com.yy.base.callback.a<c<List<com.yy.hiyo.share.hagoshare.selectpage.channellist.data.a>>> r5 = this.a;
            if (r4 != null) goto L5;
            r4 = new Exception("load fail.");
        L5:
            r5.onResponse(new c.a(r4));
        }

        @Override // com.yy.hiyo.channel.base.l.f
        public void b(@Nullable ArrayList<MyJoinChannelItem> r11) {
            if (r11 != null) goto L4;
        L22:
            this.a.onResponse(new c.C0796c(r.m()));
            return;
        L4:
            if (r11.isEmpty() == true) goto L22;
            ArrayList r0 = new ArrayList();
            Iterator<T> r12 = r11.iterator();
        L8:
            if (r12.hasNext() == false) goto L17;
            Object r1 = r12.next();
            ChannelPluginData r2 = ((MyJoinChannelItem) r1).mPluginData;
            boolean r3 = true;
            if (r2 != null) goto L12;
        L14:
            r3 = false;
        L15:
            if (r3 == false) goto L8;
            r0.add(r1);
            goto L8
        L12:
            if (1 != r2.mode) goto L14;
        L17:
            ArrayList r13 = new ArrayList();
            Iterator r4 = r0.iterator();
        L19:
            if (r4.hasNext() == false) goto L21;
            MyJoinChannelItem r5 = (MyJoinChannelItem) r4.next();
            String r6 = r5.cid;
            Intrinsics.checkNotNullExpressionValue(r6, "it.cid");
            String r7 = r5.name;
            Intrinsics.checkNotNullExpressionValue(r7, "it.name");
            String r8 = r5.cvid;
            Intrinsics.checkNotNullExpressionValue(r8, "it.cvid");
            long r9 = r5.ownerUid;
            String r10 = r5.channelAvatar;
            Intrinsics.checkNotNullExpressionValue(r10, "it.channelAvatar");
            r.A(r13, r.e(new com.yy.hiyo.share.hagoshare.selectpage.channellist.data.a(r6, r7, r8, r9, r10)));
            goto L19
        L21:
            this.a.onResponse(new c.C0796c(r13));
        }
    }

    public a() {
    }

    public final void a(@NotNull com.yy.base.callback.a<c<List<com.yy.hiyo.share.hagoshare.selectpage.channellist.data.a>>> r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        ((l) ServiceManagerProxy.c().U(l.class)).s7(new C2328a(r3), true);
    }
}
