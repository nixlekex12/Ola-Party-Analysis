package com.yy.hiyo.bbs.service.js;

import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.web.h;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import com.yy.framework.core.v;
import com.yy.hiyo.bbs.base.PostDefine$PublishType;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.CommonPostItemInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.KtvSectionInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.TextSectionInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.VideoSectionInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.d;
import com.yy.hiyo.bbs.base.bean.sectioninfo.m;
import com.yy.hiyo.bbs.base.callback.g;
import com.yy.hiyo.bbs.base.service.j;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.parqam.BaseJsParam;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.g0;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.o;
import kotlin.ranges.IntRange;
import net.ihago.bbs.srv.entity.SourceType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
final class OpenPublishTask {

    @NotNull
    private final String a;

    @Nullable
    private final IWebBusinessHandler b;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ BasePostInfo a;
        final /* synthetic */ String b;
        final /* synthetic */ OpenPublishTask c;

        public a(BasePostInfo r1, String r2, OpenPublishTask r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            BasePostInfo r0 = this.a;
            Object r1 = null;
            if (r0 == null) goto L5;
            String r2 = r0.getPostId();
        L6:
            String r3 = CommonExtensionsKt.A(r2);
            BasePostInfo r4 = this.a;
            if ((r4 instanceof CommonPostItemInfo) == false) goto L12;
            TextSectionInfo r5 = ((CommonPostItemInfo) r4).getTextSection();
            m r6 = ((CommonPostItemInfo) this.a).getImageSection();
            if (r6 == null) goto L11;
            r1 = r6.a();
        L11:
            VideoSectionInfo r7 = ((CommonPostItemInfo) this.a).getVideoSection();
            KtvSectionInfo r8 = ((CommonPostItemInfo) this.a).getKtvSection();
            d r9 = ((CommonPostItemInfo) this.a).getFamilyPartySection();
            com.yy.hiyo.bbs.base.bean.sectioninfo.c r10 = ((CommonPostItemInfo) this.a).getChannelPartySection();
            Object r11 = r1;
            r1 = r5;
        L13:
            Pair[] r12 = new Pair[8];
            r12[0] = o.a("postId", r3);
            r12[1] = o.a("result", this.b);
            String r13 = "{}";
            if (r1 != null) goto L16;
            String r14 = "{}";
        L17:
            r12[2] = o.a("textSection", r14);
            if (r11 != null) goto L20;
            String r15 = "{}";
        L21:
            r12[3] = o.a("imageSection", r15);
            if (r7 != null) goto L24;
            String r16 = "{}";
        L25:
            r12[4] = o.a("videoSection", r16);
            if (r8 != null) goto L28;
            String r17 = "{}";
        L29:
            r12[5] = o.a("ktvSection", r17);
            if (r9 != null) goto L32;
            String r18 = "{}";
        L33:
            r12[6] = o.a("familyPartySection", r18);
            if (r10 == null) goto L37;
            r13 = com.yy.base.utils.json.a.o(r10);
        L37:
            r12[7] = o.a("channelPartySection", r13);
            String r19 = new JSONObject(j0.k(r12)).toString();
            Intrinsics.checkNotNullExpressionValue(r19, "JSONObject(\n            …\n            ).toString()");
            String r20 = BaseJsParam.dataParam(r19).toString();
            Intrinsics.checkNotNullExpressionValue(r20, "dataParam(post).toString()");
            u.X(new b(this.c, r20), 0);
            return;
        L32:
            r18 = com.yy.base.utils.json.a.o(r9);
            goto L33
        L28:
            r17 = com.yy.base.utils.json.a.o(r8);
            goto L29
        L24:
            r16 = com.yy.base.utils.json.a.o(r7);
            goto L25
        L20:
            r15 = com.yy.base.utils.json.a.o(r11);
            goto L21
        L16:
            r14 = com.yy.base.utils.json.a.o(r1);
            goto L17
        L12:
            r11 = null;
            r7 = null;
            r8 = null;
            r9 = null;
            r10 = null;
            goto L13
        L5:
            r2 = null;
            goto L6
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ OpenPublishTask a;
        final /* synthetic */ String b;

        public b(OpenPublishTask r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            IWebBusinessHandler r0 = this.a.b();
            if (r0 == null) goto L6;
            r0.loadNotifyJs(h.m.notifyName(), this.b);
            return;
        }
    }

    public static final class c implements g {
        final /* synthetic */ String a;
        final /* synthetic */ Map<String, Object> b;
        final /* synthetic */ Message c;

        c(String r1, Map<String, Object> r2, Message r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.hiyo.bbs.base.callback.g
        public void a(@NotNull TagBean r4) {
            Intrinsics.checkNotNullParameter(r4, "tagBean");
            com.yy.base.logger.m.l("PostPublishJsEvent", "getTag onSuccess tagId %s, name= %s", new Object[]{this.a, r4.getMText()});
            this.b.put(RemoteMessageConst.Notification.TAG, r4);
            v.r().v(this.c);
            com.yy.hiyo.bbs.base.a r5 = com.yy.hiyo.bbs.base.a.a;
            String r0 = this.a;
            Intrinsics.checkNotNullExpressionValue(r0, "tagId");
            r5.t("24", r0);
        }

        @Override // com.yy.hiyo.bbs.base.callback.g
        public void onError() {
            com.yy.base.logger.m.d("PostPublishJsEvent", "getTag onError, tagId %s", new Object[]{this.a});
            v.r().v(this.c);
            com.yy.hiyo.bbs.base.a r0 = com.yy.hiyo.bbs.base.a.a;
            String r1 = this.a;
            Intrinsics.checkNotNullExpressionValue(r1, "tagId");
            r0.t("24", r1);
        }
    }

    public OpenPublishTask(@NotNull String r2, @Nullable IWebBusinessHandler r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
        this.a = r2;
        this.b = r3;
    }

    public static final /* synthetic */ void a(OpenPublishTask r0, BasePostInfo r1, String r2) {
        r0.c(r1, r2);
    }

    private final void c(BasePostInfo r5, String r6) {
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new a(r5, r6, this), 0, r0.a());
    }

    @Nullable
    public final IWebBusinessHandler b() {
        return this.b;
    }

    public final void d() {
        com.yy.base.logger.m.l("PostPublishJsEvent", "openPublishPage %s", new Object[]{this.a});
        Message r1 = Message.obtain();
        r1.what = com.yy.appbase.a.v;
        JSONObject r4 = com.yy.base.utils.json.a.f(this.a);
        int r5 = r4.optInt("source", -1);
        com.yy.base.logger.m.l("PostPublishJsEvent", "openPublishPage source: " + r5, new Object[0]);
        if (r5 != SourceType.GoldCoid_Activity.getValue()) goto L5;
        int r6 = 31;
    L6:
        r1.arg1 = r6;
        String r7 = r4.optString("tagId");
        JSONArray r8 = r4.optJSONArray("types");
        LinkedHashMap r9 = new LinkedHashMap();
        Object r11 = r4.opt(RemoteMessageConst.Notification.CONTENT);
        if (r11 == null) goto L9;
        r9.put(RemoteMessageConst.Notification.CONTENT, r11.toString());
    L9:
        r9.put("enableChangeTag", Boolean.valueOf(r4.optBoolean("modifyTag", true)));
        String r10 = r4.optString("namespace");
        Intrinsics.checkNotNullExpressionValue(r10, "json.optString(\"namespace\")");
        r9.put("activityId", r10);
        r9.put("callback", new OpenPublishTask$openPublishPage$1(this));
        if (r8 != null) goto L12;
    L25:
        r1.obj = r9;
        if (r.e(r7) == true) goto L32;
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L41;
        j r2 = (j) r0.U(j.class);
        if (r2 == null) goto L42;
        Intrinsics.checkNotNullExpressionValue(r7, "tagId");
        r2.tD(r7, new c(r7, r9, r1));
        return;
    L42:
        return;
    L41:
        return;
    L32:
        v.r().v(r1);
        com.yy.hiyo.bbs.base.a r3 = com.yy.hiyo.bbs.base.a.a;
        Intrinsics.checkNotNullExpressionValue(r7, "tagId");
        r3.t("24", r7);
        return;
    L12:
        if (r8.length() <= 0) goto L25;
        ArrayList r12 = new ArrayList(r8.length());
        r9.put("types", r12);
        Iterator<Integer> r13 = new IntRange(0, r8.length() - 1).iterator();
    L15:
        if (r13.hasNext() == false) goto L25;
        Object r14 = r8.get(((g0) r13).nextInt());
        if ((r14 instanceof String) == false) goto L19;
        String r15 = (String) r14;
    L20:
        if (r15 == null) goto L15;
        r12.add(PostDefine$PublishType.Companion.a(r15));     // Catch: Exception -> L23
    L23:
        e = move-exception;
        com.yy.base.logger.m.e("PostPublishJsEvent", e);
        goto L15
    L19:
        r15 = null;
        goto L20
    L5:
        r6 = 7;
        goto L6
    }
}
