package com.yy.hiyo.me.drawer;

import android.os.Bundle;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.base.utils.w;
import com.yy.hiyo.proto.p0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.share.api.promoter.EntryItem;
import net.ihago.share.api.promoter.GetEntryReq;
import net.ihago.share.api.promoter.GetEntryRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class ShareGiftModel {

    @NotNull
    public static final a e = null;

    @NotNull
    private final q a;
    private boolean b;
    private boolean c;

    @Nullable
    private List<j> d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        e = new a(null);
    }

    public ShareGiftModel(@NotNull q r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.a = r2;
        this.c = true;
    }

    public static final /* synthetic */ void a(ShareGiftModel r0) {
        r0.e();
    }

    public static final /* synthetic */ void b(ShareGiftModel r0, GetEntryRes r1) {
        r0.i(r1);
    }

    public static final /* synthetic */ String c(ShareGiftModel r0, GetEntryRes r1) {
        return r0.p(r1);
    }

    public static final /* synthetic */ void d(ShareGiftModel r0, boolean r1) {
        r0.c = r1;
    }

    private final void e() {
        List<j> r0 = this.d;
        if (r0 == null) goto L6;
        this.a.a(r0);
        return;
    }

    private final j f(int r9, EntryItem r10) {
        String r2 = r10.l_text;
        Intrinsics.checkNotNullExpressionValue(r2, "item.l_text");
        String r3 = r10.r_icon;
        Intrinsics.checkNotNullExpressionValue(r3, "item.r_icon");
        String r4 = r10.r_text;
        Intrinsics.checkNotNullExpressionValue(r4, "item.r_text");
        String r5 = r10.l_url;
        Intrinsics.checkNotNullExpressionValue(r5, "item.l_url");
        String r6 = r10.l_icon;
        Intrinsics.checkNotNullExpressionValue(r6, "item.l_icon");
        j r7 = new j(0, r2, r3, r4, r5, r6);
        String r0 = "sharegift_" + r10.id;
        r7.m(g(r10));
        String r1 = r10.r_url;
        Intrinsics.checkNotNullExpressionValue(r1, "item.r_url");
        r7.r(r1);
        r7.o(Integer.valueOf(r9));
        r7.n(r0);
        Boolean r11 = r10.red;
        Intrinsics.checkNotNullExpressionValue(r11, "item.red");
        if (r11.booleanValue() == false) goto L5;
    L8:
        boolean r12 = true;
    L9:
        r7.q(r12);
        r7.p(true);
        com.yy.hiyo.me.a.a.f(r0, r7.j());
        return r7;
    L5:
        if (com.yy.hiyo.me.a.a.c(r0) == true) goto L8;
        r12 = false;
        goto L9
    }

    private final Bundle g(EntryItem r3) {
        Bundle r0 = new Bundle();
        r0.putString("sg_entry_item_id_", r3.id);
        return r0;
    }

    private final void h(j r6) {
        List<j> r0 = this.d;
        j r1 = null;
        Object r2 = null;
        if (r0 == null) goto L12;
        Iterator<T> r3 = r0.iterator();
    L6:
        if (r3.hasNext() == false) goto L10;
        Object r4 = r3.next();
        if (Intrinsics.c(((j) r4).b(), r6.b()) == false) goto L6;
        r2 = r4;
    L10:
        r1 = (j) r2;
    L12:
        if (r1 == null) goto L15;
        r1.q(false);
    L15:
        com.yy.hiyo.me.a r5 = com.yy.hiyo.me.a.a;
        String r7 = r6.b();
        String r8 = "";
        if (r7 != null) goto L18;
        r7 = "";
    L18:
        r5.f(r7, false);
        w r9 = com.yy.hiyo.me.a.a();
        Bundle r10 = r6.a();
        if (r10 == null) goto L24;
        String r11 = r10.getString("sg_entry_item_id_");
        if (r11 == null) goto L24;
        r8 = r11;
    L24:
        r9.putLong(q(r8), System.currentTimeMillis());
    }

    private final void i(GetEntryRes r5) {
        ArrayList r0 = new ArrayList();
        List<EntryItem> r1 = r5.list;
        Intrinsics.checkNotNullExpressionValue(r1, "res.list");
        EntryItem r2 = (EntryItem) kotlin.collections.r.k0(r1, 0);
        if (r2 == null) goto L7;
        r0.add(f(R.id.drawer_share_gift, r2));
        List<EntryItem> r3 = r5.list;
        Intrinsics.checkNotNullExpressionValue(r3, "res.list");
        EntryItem r4 = (EntryItem) kotlin.collections.r.k0(r3, 1);
        if (r4 == null) goto L7;
        r0.add(f(R.id.drawer_integral_task, r4));
    L7:
        this.d = r0;
        e();
        n(r5);
    }

    private final void n(GetEntryRes r10) {
        List<EntryItem> r11 = r10.list;
        Intrinsics.checkNotNullExpressionValue(r11, "res.list");
        ArrayList r0 = new ArrayList(kotlin.collections.r.w(r11, 10));
        Iterator<T> r12 = r11.iterator();
    L4:
        if (r12.hasNext() == false) goto L6;
        r0.add(((EntryItem) r12.next()).id);
        goto L4
    L6:
        Map<String, ?> r13 = com.yy.hiyo.me.a.a().getAll();
        Intrinsics.checkNotNullExpressionValue(r13, "settingFlag.all");
        LinkedHashMap r1 = new LinkedHashMap();
        Iterator<Map.Entry<String, ?>> r14 = r13.entrySet().iterator();
    L8:
        if (r14.hasNext() == false) goto L18;
        Map.Entry<String, ?> r2 = r14.next();
        String r3 = r2.getKey();
        Intrinsics.checkNotNullExpressionValue(r3, "it.key");
        if (kotlin.text.h.P(r3, "sg_entry_item_id_", false, 2, null) == false) goto L17;
        if ((r2.getValue() instanceof Long) == false) goto L32;
        String r4 = r2.getKey();
        Intrinsics.checkNotNullExpressionValue(r4, "it.key");
        String r5 = r4.substring(17);
        Intrinsics.checkNotNullExpressionValue(r5, "this as java.lang.String).substring(startIndex)");
        if ((!r0.contains(r5)) == false) goto L8;
        r1.put(r2.getKey(), r2.getValue());
        goto L8
    L32:
        return;
    L17:
        return;
    L18:
        Iterator r15 = r1.entrySet().iterator();
    L20:
        if (r15.hasNext() == false) goto L22;
        com.yy.hiyo.me.a.a().remove((String) ((Map.Entry) r15.next()).getKey());
        goto L20
    }

    private final void o() {
        com.yy.base.logger.m.l("ShareGiftModel", "requestData needRequest: " + this.c + ", uid: " + com.yy.appbase.account.b.n(), new Object[0]);
        if (com.yy.appbase.account.b.n() > 0) goto L6;
        return;
    L6:
        if (this.c == true) goto L8;
        return;
    L8:
        this.c = false;
        Map<String, ?> r0 = com.yy.hiyo.me.a.a().getAll();
        Intrinsics.checkNotNullExpressionValue(r0, "settingFlag.all");
        LinkedHashMap r2 = new LinkedHashMap();
        Iterator<Map.Entry<String, ?>> r1 = r0.entrySet().iterator();
    L10:
        if (r1.hasNext() == false) goto L19;
        Map.Entry<String, ?> r3 = r1.next();
        String r5 = r3.getKey();
        Intrinsics.checkNotNullExpressionValue(r5, "it.key");
        if (kotlin.text.h.P(r5, "sg_entry_item_id_", false, 2, null) == true) goto L14;
    L16:
        boolean r4 = false;
    L17:
        if (r4 == false) goto L10;
        r2.put(r3.getKey(), r3.getValue());
        goto L10
    L14:
        if ((r3.getValue() instanceof Long) == false) goto L16;
        r4 = true;
        goto L17
    L19:
        ArrayList r6 = new ArrayList(r2.size());
        Iterator r7 = r2.entrySet().iterator();
    L21:
        if (r7.hasNext() == false) goto L23;
        Map.Entry r8 = (Map.Entry) r7.next();
        Object r9 = r8.getKey();
        Intrinsics.checkNotNullExpressionValue(r9, "it.key");
        String r10 = ((String) r9).substring(17);
        Intrinsics.checkNotNullExpressionValue(r10, "this as java.lang.String).substring(startIndex)");
        GetEntryReq.Item.Builder r11 = new GetEntryReq.Item.Builder().id(r10);
        Object r12 = r8.getValue();
        Intrinsics.f(r12, "null cannot be cast to non-null type kotlin.Long");
        r6.add(r11.last_red_time((Long) r12).build());
        goto L21
    L23:
        GetEntryReq r13 = new GetEntryReq.Builder().list(r6).build();
        net.ihago.share.api.promoter.a r14 = (net.ihago.share.api.promoter.a) p0.a.a(net.ihago.share.api.promoter.a.class);
        Intrinsics.checkNotNullExpressionValue(r13, HiAnalyticsConstant.Direction.REQUEST);
        r14.a(r13).a().a(new ShareGiftModel$requestData$1(this)).a(new ShareGiftModel$requestData$2(this));
    }

    private final String p(GetEntryRes r5) {
        StringBuilder r0 = new StringBuilder();
        r0.append("size: " + r5.list.size());
        List<EntryItem> r6 = r5.list;
        Intrinsics.checkNotNullExpressionValue(r6, "res.list");
        Iterator<T> r7 = r6.iterator();
    L4:
        if (r7.hasNext() == false) goto L6;
        EntryItem r1 = (EntryItem) r7.next();
        r0.append(", id: ");
        r0.append(", red: " + r1.red + ", tips: " + r1.tips_text + "; ");
        goto L4
    L6:
        String r8 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r8, "str.toString()");
        return r8;
    }

    private final String q(String r3) {
        return "sg_entry_item_id_" + r3;
    }

    public final void j() {
        this.b = true;
        e();
        o();
    }

    public final void k(@NotNull j r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        h(r3);
        if (CommonExtensionsKt.k(r3.l()) == false) goto L5;
        String r0 = r3.l();
    L6:
        ((i0) ServiceManagerProxy.getService(i0.class)).nO(r0);
        r3.q(false);
        com.yy.weight.extensions.k.w(this, new ShareGiftModel$onEndItemClick$1(this));
        return;
    L5:
        r0 = r3.g();
        goto L6
    }

    public final void l(@NotNull j r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        h(r3);
        ((i0) ServiceManagerProxy.getService(i0.class)).nO(r3.g());
        r3.q(false);
        com.yy.weight.extensions.k.w(this, new ShareGiftModel$onItemClick$1(this));
    }

    public final void m() {
        o();
    }

    public final void r() {
        if (this.b == true) goto L6;
        o();
        return;
    }
}
