package com.yy.hiyo.module.webbussiness.base;

import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.data.ProfileLabel;
import com.yy.appbase.unifyconfig.config.data.ProfileLabelData;
import com.yy.appbase.unifyconfig.config.h9;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class b0 implements JsEvent {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.service.callback.t {
        final /* synthetic */ b0 a;
        final /* synthetic */ IJsEventCallback b;

        b(b0 r1, IJsEventCallback r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r1, long r2) {
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<UserInfoKS> r5) {
            Intrinsics.checkNotNullParameter(r5, "userInfo");
            com.yy.base.logger.m.l("GetUserLabelJsEvent", "onUISuccess", new Object[0]);
            if ((!r5.isEmpty()) == false) goto L6;
            this.a.f(r5.get(0), this.b);
            return;
        }
    }

    static {
        a = new a(null);
    }

    public b0() {
    }

    public static /* synthetic */ void a(UserInfoKS r0, b0 r1, IJsEventCallback r2) {
        g(r0, r1, r2);
    }

    public static /* synthetic */ void b(List r0, b0 r1, UserInfoKS r2, IJsEventCallback r3) {
        h(r0, r1, r2, r3);
    }

    public static /* synthetic */ void c(h9 r0, List r1, ArrayList r2, b0 r3, UserInfoKS r4, IJsEventCallback r5) {
        i(r0, r1, r2, r3, r4, r5);
    }

    public static /* synthetic */ void d(b0 r0, ArrayList r1, UserInfoKS r2, IJsEventCallback r3) {
        j(r0, r1, r2, r3);
    }

    private static final void g(final UserInfoKS r2, final b0 r3, final IJsEventCallback r4) {
        Intrinsics.checkNotNullParameter(r2, "$userInfoKS");
        Intrinsics.checkNotNullParameter(r3, "this$0");
        final List r0 = com.yy.base.utils.json.a.i(r2.label, Integer.TYPE);
        com.yy.base.taskexecutor.u.W(new y(r0, r3, r2, r4));
    }

    private static final void h(final List r8, final b0 r9, final UserInfoKS r10, final IJsEventCallback r11) {
        Intrinsics.checkNotNullParameter(r9, "this$0");
        Intrinsics.checkNotNullParameter(r10, "$userInfoKS");
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.PROFILE_LABEL);
        if (r0 == null) goto L10;
        final h9 r2 = (h9) r0;
        final ArrayList r4 = new ArrayList();
        if (r8.isEmpty() == false) goto L8;
        r9.l(r4, r10, r11);
        return;
    L8:
        com.yy.base.taskexecutor.u.q(new z(r2, r8, r4, r9, r10, r11));
        return;
    }

    private static final void i(h9 r5, List r6, final ArrayList r7, final b0 r8, final UserInfoKS r9, final IJsEventCallback r10) {
        Intrinsics.checkNotNullParameter(r5, "$config");
        Intrinsics.checkNotNullParameter(r7, "$dataList");
        Intrinsics.checkNotNullParameter(r8, "this$0");
        Intrinsics.checkNotNullParameter(r9, "$userInfoKS");
        Iterator<ProfileLabelData> r11 = r5.a().iterator();
    L4:
        if (r11.hasNext() == false) goto L13;
        ProfileLabelData r0 = r11.next();
        if (r0.getItemsArray() == null) goto L4;
        Iterator<ProfileLabel> r1 = r0.getItemsArray().iterator();
    L9:
        if (r1.hasNext() == false) goto L4;
        ProfileLabel r2 = r1.next();
        if (r6.contains(Integer.valueOf(r2.getItemId())) == false) goto L9;
        ProfileLabel r3 = new ProfileLabel();
        r3.setItemId(r2.getItemId());
        r3.setName(r2.getName());
        r3.setColor(r2.getColor());
        r3.setSex(r2.getSex());
        r3.setType(1);
        r3.setCategory(r0.getCateName());
        r7.add(r3);
        goto L9
    L13:
        com.yy.base.taskexecutor.u.W(new a0(r8, r7, r9, r10));
    }

    private static final void j(b0 r1, ArrayList r2, UserInfoKS r3, IJsEventCallback r4) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$dataList");
        Intrinsics.checkNotNullParameter(r3, "$userInfoKS");
        r1.l(r2, r3, r4);
    }

    public final void e(@NotNull String r4, @Nullable IJsEventCallback r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.PARAM);
        com.yy.base.logger.m.d("GetUserLabelJsEvent", "param error:" + r4, new Object[0]);
        BaseJsParam r6 = BaseJsParam.errorParam(0, "param error");
        Intrinsics.e(r5);
        r5.callJs(r6);
    }

    public final void f(@NotNull final UserInfoKS r2, @Nullable final IJsEventCallback r3) {
        Intrinsics.checkNotNullParameter(r2, "userInfoKS");
        String r0 = r2.label;
        com.yy.base.taskexecutor.u.q(new x(r2, this, r3));
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r4, @NotNull String r5, @Nullable IJsEventCallback r6) {
        Intrinsics.checkNotNullParameter(r4, "webHandler");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.PARAM);
        com.yy.base.logger.m.l("GetUserLabelJsEvent", "param:" + r5, new Object[0]);
        if (TextUtils.isEmpty(r5) == false) goto L16;
        e(r5, r6);
        return;
    L16:
        JSONObject r7 = com.yy.base.utils.json.a.f(r5);     // Catch: Exception -> L12
        if (r7 != null) goto L7;
    L10:
        e(r5, r6);     // Catch: Exception -> L12
        return;
    L7:
        if (r7.has("uid") == false) goto L10;
        k(r7.getLong("uid"), r6);     // Catch: Exception -> L12
        return;
    L12:
        e(r5, r6);
    }

    public final void k(long r6, @Nullable IJsEventCallback r8) {
        UserInfoKS r7 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(r6);
        Intrinsics.checkNotNullExpressionValue(r7, "getService(IUserInfoServ…        .getUserInfo(uid)");
        com.yy.base.logger.m.l("GetUserLabelJsEvent", "userInfoKS ver:" + r7.ver + ' ', new Object[0]);
        if (r7.ver <= 0) goto L5;
        f(r7, r8);
        return;
    L5:
        ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).EB(com.yy.appbase.account.b.n(), new b(this, r8));
    }

    public final void l(@NotNull List<? extends ProfileLabel> r5, @NotNull UserInfoKS r6, @Nullable IJsEventCallback r7) {
        Intrinsics.checkNotNullParameter(r5, "profileLabelList");
        Intrinsics.checkNotNullParameter(r6, "userInfoKS");
        String r8 = com.yy.appbase.util.i0.a.a(r6.birthday);
        ArrayList r0 = new ArrayList();
        Iterator<T> r9 = r5.iterator();
    L4:
        if (r9.hasNext() == false) goto L6;
        String r1 = ((ProfileLabel) r9.next()).getName();
        Intrinsics.checkNotNullExpressionValue(r1, "it.name");
        r0.add(r1);
        goto L4
    L6:
        String r10 = new JSONObject(kotlin.collections.j0.k(new Pair[]{kotlin.o.a("zodiac", r8), kotlin.o.a("labelList", r0)})).toString();
        Intrinsics.checkNotNullExpressionValue(r10, "JSONObject(mapOf(\n      …ist\n        )).toString()");
        BaseJsParam r11 = BaseJsParam.dataParam(r10);
        Intrinsics.e(r7);
        r7.callJs(r11);
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.c.R;
        Intrinsics.checkNotNullExpressionValue(r0, "getUserLabel");
        return r0;
    }
}
