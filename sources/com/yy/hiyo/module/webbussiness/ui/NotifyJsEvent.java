package com.yy.hiyo.module.webbussiness.ui;

import android.content.Context;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.utils.DontProguardClass;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.IJsEventCallback;
import com.yy.webservice.event.JsEvent;
import com.yy.webservice.event.JsMethod;
import com.yy.webservice.event.parqam.BaseJsParam;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class NotifyJsEvent implements JsEvent {

    @NotNull
    private static final a a = null;

    @DontProguardClass
    public static final class ReqParamsBean {

        @SerializedName("type")
        private int type;

        public ReqParamsBean() {
            this(0, 1, null);
        }

        public ReqParamsBean(int r1) {
            this.type = r1;
        }

        public /* synthetic */ ReqParamsBean(int r1, int r2, DefaultConstructorMarker r3) {
            if ((r2 & 1) == 0) goto L5;
            r1 = 0;
        L5:
            this(r1);
        }

        public static /* synthetic */ ReqParamsBean copy$default(ReqParamsBean r0, int r1, int r2, Object r3) {
            if ((r2 & 1) == 0) goto L6;
            r1 = r0.type;
        L6:
            return r0.copy(r1);
        }

        public final int component1() {
            return this.type;
        }

        @NotNull
        public final ReqParamsBean copy(int r2) {
            return new ReqParamsBean(r2);
        }

        public boolean equals(@Nullable Object r4) {
            if (this != r4) goto L6;
            return true;
        L6:
            if ((r4 instanceof ReqParamsBean) == true) goto L9;
            return false;
        L9:
            if (this.type == ((ReqParamsBean) r4).type) goto L11;
            return false;
        L11:
            return true;
        }

        public final int getType() {
            return this.type;
        }

        public int hashCode() {
            return this.type;
        }

        public final void setType(int r1) {
            this.type = r1;
        }

        @NotNull
        public String toString() {
            return "ReqParamsBean(type=" + this.type + ')';
        }
    }

    @DontProguardClass
    public static final class RespParamsBean {

        @SerializedName(RemoteMessageConst.DATA)
        @Nullable
        private Object data;

        @SerializedName("type")
        private int type;

        public RespParamsBean() {
            DefaultConstructorMarker r1 = null;
            this(0, r1, 3, r1);
        }

        public RespParamsBean(int r1, @Nullable Object r2) {
            this.type = r1;
            this.data = r2;
        }

        public /* synthetic */ RespParamsBean(int r1, Object r2, int r3, DefaultConstructorMarker r4) {
            if ((r3 & 1) == 0) goto L6;
            r1 = -1;
        L6:
            if ((r3 & 2) == 0) goto L8;
            r2 = null;
        L8:
            this(r1, r2);
        }

        public static /* synthetic */ RespParamsBean copy$default(RespParamsBean r0, int r1, Object r2, int r3, Object r4) {
            if ((r3 & 1) == 0) goto L6;
            r1 = r0.type;
        L6:
            if ((r3 & 2) == 0) goto L9;
            r2 = r0.data;
        L9:
            return r0.copy(r1, r2);
        }

        public final int component1() {
            return this.type;
        }

        @Nullable
        public final Object component2() {
            return this.data;
        }

        @NotNull
        public final RespParamsBean copy(int r2, @Nullable Object r3) {
            return new RespParamsBean(r2, r3);
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof RespParamsBean) == true) goto L8;
            return false;
        L8:
            RespParamsBean r6 = (RespParamsBean) r5;
            if (this.type == r6.type) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.data, r6.data) == true) goto L14;
            return false;
        L14:
            return true;
        }

        @Nullable
        public final Object getData() {
            return this.data;
        }

        public final int getType() {
            return this.type;
        }

        public int hashCode() {
            int r0 = this.type * 31;
            Object r1 = this.data;
            if (r1 != null) goto L5;
            int r2 = 0;
        L7:
            return r0 + r2;
        L5:
            r2 = r1.hashCode();
            goto L7
        }

        public final void setData(@Nullable Object r1) {
            this.data = r1;
        }

        public final void setType(int r1) {
            this.type = r1;
        }

        @NotNull
        public String toString() {
            return "RespParamsBean(type=" + this.type + ", data=" + this.data + ')';
        }
    }

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ IWebBusinessHandler b;
        final /* synthetic */ IJsEventCallback c;

        public b(String r1, IWebBusinessHandler r2, IJsEventCallback r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ReqParamsBean r0 = (ReqParamsBean) com.yy.base.utils.json.a.j(this.a, ReqParamsBean.class);
            DefaultConstructorMarker r3 = null;
            RespParamsBean r1 = new RespParamsBean(0, r3, 3, r3);
            int r4 = r0.getType();
            if (r4 != 0) goto L5;
            Context r2 = this.b.getContext();
            if (r2 == null) goto L17;
            r1.setData(Boolean.valueOf(com.yy.base.utils.r0.a(r2)));
        L16:
            r1.setType(r0.getType());
        L17:
            String r5 = com.yy.base.utils.json.a.o(r1);
            com.yy.base.taskexecutor.u.X(new c(r1, this.c, r5), 0);
            return;
        L5:
            if (r4 != 1) goto L7;
            r1.setType(r0.getType());
            com.yy.framework.core.v.r().b(com.yy.hiyo.gamelist.base.constants.b.e, 0);
            goto L17
        L7:
            if (r4 != 2) goto L17;
            Context r6 = this.b.getContext();
            if (r6 == null) goto L17;
            com.yy.base.utils.r0.b(r6);
            goto L16
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ RespParamsBean a;
        final /* synthetic */ IJsEventCallback b;
        final /* synthetic */ String c;

        public c(RespParamsBean r1, IJsEventCallback r2, String r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.a.getType() != (-1)) goto L7;
            BaseJsParam r0 = BaseJsParam.errorParam(0, "unknow type");
            IJsEventCallback r1 = this.b;
            if (r1 == null) goto L11;
            r1.callJs(r0);
            return;
        L11:
            return;
        L7:
            IJsEventCallback r2 = this.b;
            if (r2 == null) goto L13;
            BaseJsParam r3 = BaseJsParam.dataParam(this.c);
            r3.code = 1;
            r2.callJs(r3);
            return;
        }
    }

    static {
        a = new a(null);
    }

    public NotifyJsEvent() {
    }

    @Override // com.yy.webservice.event.JsEvent
    public void jsCall(@NotNull IWebBusinessHandler r5, @NotNull String r6, @Nullable IJsEventCallback r7) {
        Intrinsics.checkNotNullParameter(r5, "webHandler");
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.PARAM);
        if (TextUtils.isEmpty(r6) == false) goto L7;
        if (r7 == null) goto L7;
        r7.callJs(BaseJsParam.errorParam(0, "paramJson is empty"));
        return;
    L7:
        com.yy.weight.extensions.a.C2724a r2 = com.yy.weight.extensions.a.C2724a.b;
        com.yy.base.taskexecutor.u.T(new b(r6, r5, r7), 0, r2.a());
    }

    @Override // com.yy.webservice.event.JsEvent
    @NotNull
    public JsMethod method() {
        JsMethod r0 = com.yy.appbase.web.j.C;
        Intrinsics.checkNotNullExpressionValue(r0, "showNotifyGuideDialog");
        return r0;
    }
}
