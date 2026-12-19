package com.duowan.hiyo.dress.innner.business.page.entrancedialog.avatar;

import android.content.Context;
import android.view.View;
import com.duowan.hiyo.dress.base.bean.e;
import com.duowan.hiyo.dress.innner.business.page.bean.DressPageData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.utils.d1;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.hiyo.channel.cbase.guide.queue.MutualTaskQueue;
import com.yy.hiyo.channel.cbase.guide.queue.d;
import com.yy.yylite.commonbase.hiido.i;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class c extends com.duowan.hiyo.dress.innner.business.page.entrancedialog.a {

    @NotNull
    private final DressPageData d;

    @Nullable
    private h e;

    @NotNull
    private final UserInfoKS f;

    public c(@NotNull DressPageData r2, @Nullable h r3, @NotNull MutualTaskQueue r4, @NotNull d r5) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r4, "taskQueue");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.PARAM);
        super(r4, r5);
        this.d = r2;
        this.e = r3;
        UserInfoKS r6 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r6, "serviceOf<IUserInfoServi…nfo(AccountUtil.getUid())");
        this.f = r6;
    }

    public static /* synthetic */ void e(e r0, c r1, View r2) {
        i(r0, r1, r2);
    }

    public static /* synthetic */ void f(e r0, c r1, View r2) {
        h(r0, r1, r2);
    }

    private final boolean g() {
        if (((this.f.flatBit >> 8) & 1) != 1) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        return false;
    L8:
        int r1 = d1.l("key_set_3d_avatar_dialog_shown_times", 0);
        if (r1 != 0) goto L13;
        d1.r("key_set_3d_avatar_dialog_shown_times");
        return false;
    L13:
        if (r1 < 4) goto L15;
        return false;
    L15:
        h r2 = this.e;
        if (r2 == null) goto L30;
        WeakReference<Context> r3 = r2.b;
        if (r3 == null) goto L30;
        Context r4 = r3.get();
        if (r4 == null) goto L30;
        final e r5 = ((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).ud().a();
        DressSet3DAvatarDialog r6 = new DressSet3DAvatarDialog.a(r4).l(new a(r5, this)).k(new b(r5, this)).i();
        h r7 = this.e;
        if (r7 == null) goto L25;
        r7.x(r6);
    L25:
        com.duowan.hiyo.dress.innner.a.C0267a r8 = com.duowan.hiyo.dress.innner.a.a;
        String r9 = r5.b();
        String r10 = r5.a();
        if (r10 != null) goto L28;
        r10 = "";
    L28:
        r8.o(r9, r10);
        return true;
    L30:
        return false;
    L5:
        r0 = false;
        goto L6
    }

    private static final void h(e r10, c r11, View r12) {
        Intrinsics.checkNotNullParameter(r10, "$hiidoParams");
        Intrinsics.checkNotNullParameter(r11, "this$0");
        Pair[] r13 = new Pair[2];
        r13[0] = o.a("game_id", r10.b());
        String r0 = r10.a();
        String r1 = "";
        if (r0 != null) goto L5;
        r0 = "";
    L5:
        r13[1] = o.a("room_id", r0);
        Map<String, String> r8 = j0.k(r13);
        ((g0) ServiceManagerProxy.getService(g0.class)).mD(r11.f, true, false, r11.d.getGender(), r8, null);
        d1.w("key_set_3d_avatar_dialog_shown_times", 4);
        com.duowan.hiyo.dress.innner.a.C0267a r14 = com.duowan.hiyo.dress.innner.a.a;
        String r2 = r10.b();
        String r15 = r10.a();
        if (r15 == null) goto L9;
        r1 = r15;
    L9:
        r14.f(r2, r1);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "space_all_synchronize").p("switch_click_type", "1").p("sync_image_source", "2").p("group_type", "2"));
        r11.b();
    }

    private static final void i(e r1, c r2, View r3) {
        Intrinsics.checkNotNullParameter(r1, "$hiidoParams");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        d1.r("key_set_3d_avatar_dialog_shown_times");
        com.duowan.hiyo.dress.innner.a.C0267a r4 = com.duowan.hiyo.dress.innner.a.a;
        String r0 = r1.b();
        String r5 = r1.a();
        if (r5 != null) goto L5;
        r5 = "";
    L5:
        r4.e(r0, r5);
        r2.b();
    }

    @Override // com.duowan.hiyo.dress.innner.business.page.entrancedialog.a
    public boolean c() {
        return g();
    }

    @Override // com.duowan.hiyo.dress.innner.business.page.entrancedialog.a
    public void d() {
        a();
    }
}
