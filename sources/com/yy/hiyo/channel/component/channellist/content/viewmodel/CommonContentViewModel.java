package com.yy.hiyo.channel.component.channellist.content.viewmodel;

import androidx.lifecycle.t;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.architecture.b;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.p;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.component.channellist.ChannelDrawerContext;
import com.yy.hiyo.mvp.base.BasePresenter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public class CommonContentViewModel extends BasePresenter<ChannelDrawerContext> {

    @NotNull
    public static final a b = null;

    @NotNull
    private final t<b<List<com.yy.hiyo.channel.module.selectgroup.data.a>>> a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new a(null);
    }

    public CommonContentViewModel() {
        this.a = new t();
    }

    public static final /* synthetic */ void Xe(CommonContentViewModel r0, p r1, List r2, List r3) {
        r0.Ye(r1, r2, r3);
    }

    private final void Ye(p r9, List<Integer> r10, List<Integer> r11) {
        t<b<List<com.yy.hiyo.channel.module.selectgroup.data.a>>> r0 = this.a;
        if (r9 != null) goto L5;
        b<List<com.yy.hiyo.channel.module.selectgroup.data.a>> r12 = b.a("no response", null);
    L34:
        r0.q(r12);
        return;
    L5:
        ArrayList<ChannelDetailInfo> r1 = r9.a;
        if (r1 != null) goto L9;
    L7:
        r12 = b.c(r.m());
        goto L34
    L9:
        if (r1.isEmpty() == true) goto L7;
        ArrayList r2 = new ArrayList();
        ArrayList<ChannelDetailInfo> r13 = r9.a;
        Intrinsics.checkNotNullExpressionValue(r13, "data.channels");
        Iterator<T> r14 = r13.iterator();
        int r3 = 0;
    L13:
        if (r14.hasNext() == false) goto L33;
        Object r4 = r14.next();
        int r5 = r3 + 1;
        if (r3 >= 0) goto L17;
        r.v();
    L17:
        ChannelDetailInfo r6 = (ChannelDetailInfo) r4;
        com.yy.hiyo.channel.module.selectgroup.data.a r7 = new com.yy.hiyo.channel.module.selectgroup.data.a();
        if (r10 != null) goto L20;
    L22:
        if (r11 != null) goto L24;
    L26:
        ChannelInfo r8 = r6.baseInfo;
        int r15 = r8.firstType;
        if (r15 == 0) goto L29;
        r7.t(r15);
    L32:
        r7.h();
        r7.s(((l) ServiceManagerProxy.getService(l.class)).Lg(r7.h()));
        String r16 = r6.baseInfo.name;
        Intrinsics.checkNotNullExpressionValue(r16, "channelDetailInfo.baseInfo.name");
        r7.n(r16);
        String r17 = r6.baseInfo.avatar;
        Intrinsics.checkNotNullExpressionValue(r17, "channelDetailInfo.baseInfo.avatar");
        r7.k(r17);
        String r18 = r6.baseInfo.getChannelId();
        Intrinsics.checkNotNullExpressionValue(r18, "channelDetailInfo.baseInfo.channelId");
        r7.l(r18);
        String r19 = r6.baseInfo.password;
        Intrinsics.checkNotNullExpressionValue(r19, "channelDetailInfo.baseInfo.password");
        r7.o(r19);
        r7.r(false);
        r7.v(r6.baseInfo.version);
        String r20 = r6.baseInfo.pid;
        Intrinsics.checkNotNullExpressionValue(r20, "channelDetailInfo.baseInfo.pid");
        r7.p(r20);
        r2.add(r7);
        r3 = r5;
        goto L13
    L29:
        int r21 = r8.secondType;
        if (r21 == 0) goto L32;
        r7.t(r21);
        goto L32
    L24:
        if (r11.size() <= r3) goto L26;
        r7.m(r11.get(r3).intValue());
        goto L26
    L20:
        if (r10.size() <= r3) goto L22;
        r7.u(r10.get(r3).intValue());
        goto L22
    L33:
        r12 = b.c(r2);
        goto L34
    }
}
