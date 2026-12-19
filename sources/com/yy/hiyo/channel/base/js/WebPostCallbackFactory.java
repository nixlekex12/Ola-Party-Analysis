package com.yy.hiyo.channel.base.js;

import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.web.h;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.CommonPostItemInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.KtvSectionInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.TextSectionInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.VideoSectionInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.d;
import com.yy.hiyo.bbs.base.bean.sectioninfo.m;
import com.yy.hiyo.bbs.h1;
import com.yy.webservice.client.IWebBusinessHandler;
import com.yy.webservice.event.parqam.BaseJsParam;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.j0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class WebPostCallbackFactory {

    @NotNull
    public static final WebPostCallbackFactory a = null;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ BasePostInfo a;
        final /* synthetic */ String b;
        final /* synthetic */ IWebBusinessHandler c;

        public a(BasePostInfo r1, String r2, IWebBusinessHandler r3) {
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
            Object r10 = r1;
            r1 = r5;
        L13:
            Pair[] r11 = new Pair[7];
            r11[0] = o.a("postId", r3);
            r11[1] = o.a("result", this.b);
            String r12 = "{}";
            if (r1 != null) goto L16;
            String r13 = "{}";
        L17:
            r11[2] = o.a("textSection", r13);
            if (r10 != null) goto L20;
            String r14 = "{}";
        L21:
            r11[3] = o.a("imageSection", r14);
            if (r7 != null) goto L24;
            String r15 = "{}";
        L25:
            r11[4] = o.a("videoSection", r15);
            if (r8 != null) goto L28;
            String r16 = "{}";
        L29:
            r11[5] = o.a("ktvSection", r16);
            if (r9 == null) goto L33;
            r12 = com.yy.base.utils.json.a.o(r9);
        L33:
            r11[6] = o.a("familyPartySection", r12);
            String r17 = new JSONObject(j0.k(r11)).toString();
            Intrinsics.checkNotNullExpressionValue(r17, "JSONObject(mapOf(\n      …            )).toString()");
            String r18 = BaseJsParam.dataParam(r17).toString();
            Intrinsics.checkNotNullExpressionValue(r18, "dataParam(post).toString()");
            u.X(new b(this.c, r18), 0);
            return;
        L28:
            r16 = com.yy.base.utils.json.a.o(r8);
            goto L29
        L24:
            r15 = com.yy.base.utils.json.a.o(r7);
            goto L25
        L20:
            r14 = com.yy.base.utils.json.a.o(r10);
            goto L21
        L16:
            r13 = com.yy.base.utils.json.a.o(r1);
            goto L17
        L12:
            r10 = null;
            r7 = null;
            r8 = null;
            r9 = null;
            goto L13
        L5:
            r2 = null;
            goto L6
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ IWebBusinessHandler a;
        final /* synthetic */ String b;

        public b(IWebBusinessHandler r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            IWebBusinessHandler r0 = this.a;
            if (r0 == null) goto L6;
            r0.loadNotifyJs(h.m.notifyName(), this.b);
            return;
        }
    }

    static {
        a = new WebPostCallbackFactory();
    }

    private WebPostCallbackFactory() {
    }

    public static final /* synthetic */ void a(WebPostCallbackFactory r0, BasePostInfo r1, String r2, IWebBusinessHandler r3) {
        r0.c(r1, r2, r3);
    }

    private final void c(BasePostInfo r3, String r4, IWebBusinessHandler r5) {
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new a(r3, r4, r5), 0, r0.a());
    }

    @NotNull
    public final Function1<h1, Unit> b(@Nullable final IWebBusinessHandler r2) {
        return new WebPostCallbackFactory$buildCallback$1(r2);
    }
}
