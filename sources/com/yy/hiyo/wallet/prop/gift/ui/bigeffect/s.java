package com.yy.hiyo.wallet.prop.gift.ui.bigeffect;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.resource.file.ResPersistUtils;
import com.yy.appbase.service.dres.ResDownloadUtils;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import java.util.Iterator;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class s {

    @NotNull
    public static final a b = null;

    @Nullable
    private ResDownloadUtils a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.callback.b<String> {
        final /* synthetic */ Set<String> a;
        final /* synthetic */ String b;
        final /* synthetic */ com.yy.base.callback.a<Boolean> c;

        b(Set<String> r1, String r2, com.yy.base.callback.a<Boolean> r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(String r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @NotNull String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
            Intrinsics.checkNotNullParameter(r4, "ext");
            com.yy.base.logger.m.l("ResExecuteDownLoadManager", "fetchFile onFail  errCode " + r2 + " msg " + r3, new Object[0]);
            this.a.remove(this.b);
            if (this.a.isEmpty() == false) goto L6;
            this.c.onResponse(Boolean.FALSE);
            return;
        }

        public void a(@Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            com.yy.base.logger.m.l("ResExecuteDownLoadManager", "fetchFile onSuccess " + r2, new Object[0]);
            this.a.remove(this.b);
            if (this.a.isEmpty() == false) goto L6;
            this.c.onResponse(Boolean.TRUE);
            return;
        }
    }

    static {
        b = new a(null);
    }

    public s() {
    }

    public static /* synthetic */ void a(Set r0, String r1, com.yy.base.callback.a r2, String r3) {
        i(r0, r1, r2, r3);
    }

    public static /* synthetic */ void b(Function0 r0, Boolean r1) {
        f(r0, r1);
    }

    private final void c(com.yy.base.callback.a<Boolean> r7, String... r8) {
        Set<String> r0 = kotlin.collections.j.m0(r8);
        Iterator r9 = kotlin.collections.j.m0(r8).iterator();
    L4:
        if (r9.hasNext() == false) goto L15;
        String r1 = (String) r9.next();
        if (r1.length() != 0) goto L8;
        boolean r2 = true;
    L9:
        if (r2 == true) goto L10;
        if (kotlin.text.h.y(r1, ".svga", false, 2, null) == true) goto L13;
        g(r1, r0, r7);
        goto L4
    L13:
        h(r1, r0, r7);
        goto L4
    L10:
        r0.remove(r1);
        goto L4
    L8:
        r2 = false;
        goto L9
    }

    private final ResDownloadUtils d() {
        if (this.a != null) goto L5;
        String r0 = ResPersistUtils.h(ResPersistUtils.Dir.GIFT_VIDEO);
        ResDownloadUtils.a r1 = ResDownloadUtils.d;
        Intrinsics.checkNotNullExpressionValue(r0, "path");
        this.a = r1.a(r0);
    L5:
        ResDownloadUtils r2 = this.a;
        Intrinsics.e(r2);
        return r2;
    }

    private static final void f(Function0 r0, Boolean r1) {
        Intrinsics.checkNotNullParameter(r0, "$callback");
        r0.invoke();
    }

    private final void g(String r3, Set<String> r4, com.yy.base.callback.a<Boolean> r5) {
        d().v(r3, new b(r4, r3, r5));
    }

    private final void h(final String r11, final Set<String> r12, final com.yy.base.callback.a<Boolean> r13) {
        com.yy.appbase.resource.file.e r9 = new com.yy.appbase.resource.file.e(r11, "", null, -1, null, 16, null);
        ResPersistUtils.d(ResPersistUtils.Dir.GIFT_SVGA, r9, new r(r12, r11, r13));
    }

    private static final void i(Set r3, String r4, com.yy.base.callback.a r5, String r6) {
        Intrinsics.checkNotNullParameter(r3, "$downloadUrl");
        Intrinsics.checkNotNullParameter(r4, "$it");
        Intrinsics.checkNotNullParameter(r5, "$callback");
        com.yy.base.logger.m.l("ResExecuteDownLoadManager", "fetchFile svga onSuccess " + r6, new Object[0]);
        r3.remove(r4);
        if (r3.isEmpty() == false) goto L6;
        r5.onResponse(Boolean.valueOf(CommonExtensionsKt.k(r6)));
        return;
    }

    public final void e(@Nullable com.yy.hiyo.wallet.prop.gift.ui.bigeffect.a r6, @NotNull final Function0<Unit> r7) {
        Intrinsics.checkNotNullParameter(r7, "callback");
        if (r6 != null) goto L6;
        r7.invoke();
        return;
    L6:
        l r0 = r6.t;
        GiftItemInfo.ReplaceConfig r1 = null;
        if (r0 == null) goto L9;
        String r2 = r0.d();
    L10:
        l r3 = r6.t;
        if (r3 == null) goto L14;
        r1 = r3.c();
    L14:
        if (CommonExtensionsKt.k(r2) == true) goto L16;
    L23:
        r7.invoke();
        return;
    L16:
        if (r1 != null) goto L18;
    L20:
        boolean r4 = false;
    L21:
        if (r4 == false) goto L23;
        com.yy.base.callback.a<Boolean> r5 = new q(r7);
        Intrinsics.e(r2);
        c(r5, new String[]{r2, r6.t.b()});
        return;
    L18:
        if (r1.getReplaceType() != GiftItemInfo.ReplaceConfig.SAME_MP4_REPLACE_TYPE) goto L20;
        r4 = true;
        goto L21
    L9:
        r2 = null;
        goto L10
    }
}
