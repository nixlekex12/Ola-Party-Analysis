package com.yy.hiyo.im.session.searchfriend;

import android.os.Bundle;
import android.os.Message;
import com.hiyo.grace.g;
import com.hiyo.grace.v1;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.http.INetRespCallback;
import com.yy.appbase.http.f;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.hiyo.im.session.base.interfaces.e;
import com.yy.hiyo.im.session.bean.d;
import com.yy.hiyo.im.session.model.SearchFriend;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends k {

    @NotNull
    private final m a;

    public static final class a implements INetRespCallback<d> {
        final /* synthetic */ com.yy.appbase.callback.b<BaseResponseBean<e>> a;

        a(com.yy.appbase.callback.b<BaseResponseBean<e>> r1) {
            this.a = r1;
        }

        public static /* synthetic */ List a(List r0) {
            return b(r0);
        }

        private static final List b(List r1) {
            ArrayList r0 = new ArrayList();
            if (r1 != null) goto L6;
            r1 = r.m();
        L6:
            r0.addAll(r1);
            return r0;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ long getCacheEffectiveTime() {
            return f.a(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ v1 getRetryStrategy() {
            return f.b(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ boolean needToken() {
            return f.c(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onError(@Nullable g<?> r2, @Nullable Exception r3, int r4) {
            com.yy.appbase.callback.b<BaseResponseBean<e>> r5 = this.a;
            if (r5 != null) goto L5;
            return;
        L5:
            if (r3 == null) goto L8;
            String r6 = r3.getMessage();
            if (r6 == null) goto L8;
        L9:
            r5.W8(-1, r6, new Object[0]);
            return;
        L8:
            r6 = "";
            goto L9
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(@Nullable String r3, @Nullable BaseResponseBean<d> r4, int r5) {
            String r6 = null;
            if (r4 == null) goto L7;
            d r7 = r4.data;
            if (r7 == null) goto L7;
            final List<SearchFriend> r8 = r7.a;
        L9:
            if (r4 != null) goto L11;
        L16:
            com.yy.appbase.callback.b<BaseResponseBean<e>> r9 = this.a;
            if (r9 == null) goto L29;
            if (r4 == null) goto L20;
            int r1 = r4.code;
        L21:
            if (r4 == null) goto L23;
            r6 = r4.message;
        L23:
            if (r6 != null) goto L25;
            r6 = "";
        L25:
            r9.W8(r1, r6, new Object[0]);
            return;
        L20:
            r1 = -1;
            goto L21
        L29:
            return;
        L11:
            if (r4.isSuccess() == false) goto L16;
            BaseResponseBean<e> r10 = BaseResponseBean.buildSuccessResp(new com.yy.hiyo.im.session.searchfriend.a(r8));
            r10.code = r4.code;
            r10.message = r4.message;
            com.yy.appbase.callback.b<BaseResponseBean<e>> r11 = this.a;
            if (r11 == null) goto L27;
            r11.O1(r10, new Object[0]);
            return;
        L27:
            return;
        L7:
            r8 = null;
            goto L9
        }
    }

    public b(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
        this.a = r2;
    }

    private final void tO(String r2, int r3, int r4, com.yy.appbase.callback.b<BaseResponseBean<e>> r5) {
        com.yy.hiyo.im.session.base.service.e.f(r2, r3, r4, new a(r5));
    }

    @Override // com.yy.framework.core.b
    @Nullable
    public Object handleMessageSync(@Nullable Message r7) {
        if (r7 == null) goto L4;
        Integer r0 = Integer.valueOf(r7.what);
    L5:
        int r1 = com.yy.hiyo.im.m.l;
        if (r0 == null) goto L16;
        if (r0.intValue() != r1) goto L16;
        Bundle r2 = r7.getData();
        if (r2 == null) goto L16;
        Object r3 = r7.obj;
        if ((r3 instanceof com.yy.appbase.callback.b) == false) goto L16;
        Intrinsics.f(r3, "null cannot be cast to non-null type com.yy.appbase.callback.ICommonCallback<com.yy.appbase.http.BaseResponseBean<com.yy.hiyo.im.session.base.interfaces.ISearchFriendList>>");
        int r4 = r2.getInt("index", 0);
        int r5 = r2.getInt("plimit", 10);
        String r6 = r2.getString(RemoteMessageConst.Notification.CONTENT, "");
        Intrinsics.checkNotNullExpressionValue(r6, RemoteMessageConst.Notification.CONTENT);
        tO(r6, r4, r5, (com.yy.appbase.callback.b) r3);
    L16:
        return super.handleMessageSync(r7);
    L4:
        r0 = null;
        goto L5
    }
}
