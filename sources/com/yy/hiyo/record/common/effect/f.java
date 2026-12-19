package com.yy.hiyo.record.common.effect;

import android.os.Build;
import android.text.TextUtils;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.http.DefaultNullCall;
import com.yy.appbase.http.INetRespCallback;
import com.yy.appbase.http.SimpleNetRespCallback;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.VersionUtils;
import com.yy.base.utils.w1;
import com.yy.hiyo.proto.r;
import com.yy.hiyo.videorecord.s;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.mask.ExpressionClassify;
import net.ihago.money.api.mask.GetMasksReq;
import net.ihago.money.api.mask.GetMasksRes;
import net.ihago.money.api.mask.MaskGroupInfo;
import net.ihago.money.api.mask.MaskIconInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class f {

    @NotNull
    public static final f a = null;

    @NotNull
    private static String b;

    @NotNull
    private static final HashMap<Integer, com.yy.hiyo.record.data.c> c = null;

    @SourceDebugExtension
    public static final class a extends SimpleNetRespCallback<GetMasksRes> {
        final /* synthetic */ int a;
        final /* synthetic */ ExpressionClassify b;
        final /* synthetic */ INetRespCallback<List<com.yy.hiyo.record.data.e>> c;

        a(int r1, ExpressionClassify r2, INetRespCallback<List<com.yy.hiyo.record.data.e>> r3, String r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            super(r4);
        }

        public static /* synthetic */ void a(INetRespCallback r0, com.yy.hiyo.record.data.c r1) {
            d(r0, r1);
        }

        public static /* synthetic */ void b(int r0, ExpressionClassify r1, INetRespCallback r2, com.hiyo.grace.g r3, Exception r4, int r5, a r6) {
            e(r0, r1, r2, r3, r4, r5, r6);
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [T, java.util.ArrayList] */
        private final void c(GetMasksRes r13, boolean r14) {
            ?? r0 = new ArrayList(r13.infos.size());
            List<MaskGroupInfo> r1 = r13.infos;
            Intrinsics.checkNotNullExpressionValue(r1, "masksRes.infos");
            Iterator<T> r2 = r1.iterator();
        L4:
            if (r2.hasNext() == false) goto L10;
            MaskGroupInfo r3 = (MaskGroupInfo) r2.next();
            ArrayList r4 = new ArrayList(r3.icons.size());
            List<MaskIconInfo> r5 = r3.icons;
            Intrinsics.checkNotNullExpressionValue(r5, "it.icons");
            Iterator<T> r6 = r5.iterator();
        L7:
            if (r6.hasNext() == false) goto L9;
            MaskIconInfo r7 = (MaskIconInfo) r6.next();
            Intrinsics.checkNotNullExpressionValue(r7, "iconInfo");
            r4.add(new com.yy.hiyo.record.data.d(r7, 0, 0, 6, null));
            goto L7
        L9:
            Integer r8 = r3.id;
            Intrinsics.checkNotNullExpressionValue(r8, "it.id");
            int r9 = r8.intValue();
            String r10 = r3.name;
            Intrinsics.checkNotNullExpressionValue(r10, "it.name");
            r0.add(new com.yy.hiyo.record.data.e(r9, r10, r4));
            goto L4
        L10:
            final com.yy.hiyo.record.data.c r11 = new com.yy.hiyo.record.data.c(r14);
            r11.data = r0;
            r11.code = (int) r13.result.errcode.longValue();
            r11.message = r13.result.errmsg;
            final INetRespCallback<List<com.yy.hiyo.record.data.e>> r15 = this.c;
            u.W(new e(r15, r11));
        }

        private static final void d(INetRespCallback r2, com.yy.hiyo.record.data.c r3) {
            Intrinsics.checkNotNullParameter(r2, "$callback");
            Intrinsics.checkNotNullParameter(r3, "$respData");
            r2.onResponse("", r3, 0);
        }

        private static final void e(int r1, ExpressionClassify r2, INetRespCallback r3, com.hiyo.grace.g r4, Exception r5, int r6, a r7) {
            Intrinsics.checkNotNullParameter(r2, "$classify");
            Intrinsics.checkNotNullParameter(r3, "$callback");
            Intrinsics.checkNotNullParameter(r7, "this$0");
            GetMasksRes r8 = f.b(f.a, r1, r2);
            if (r8 != null) goto L5;
            r3.onError(r4, r5, r6);
            return;
        L5:
            r7.c(r8, false);
        }

        @Override // com.yy.appbase.http.SimpleNetRespCallback, com.yy.appbase.http.INetRespCallback
        public void onError(@Nullable final com.hiyo.grace.g<?> r10, @Nullable final Exception r11, final int r12) {
            super.onError(r10, r11, r12);
            final int r1 = this.a;
            final ExpressionClassify r2 = this.b;
            final INetRespCallback<List<com.yy.hiyo.record.data.e>> r3 = this.c;
            u.q(new d(r1, r2, r3, r10, r11, r12, this));
        }

        @Override // com.yy.appbase.http.SimpleNetRespCallback, com.yy.appbase.http.INetRespCallback
        public void onResponse(@Nullable String r4, @NotNull BaseResponseBean<GetMasksRes> r5, int r6) {
            Intrinsics.checkNotNullParameter(r5, "res");
            super.onResponse(r4, r5, r6);
            f r7 = f.a;
            int r8 = this.a;
            ExpressionClassify r0 = this.b;
            GetMasksRes r1 = r5.data;
            Intrinsics.checkNotNullExpressionValue(r1, "res.data");
            f.c(r7, r8, r0, r1);
            GetMasksRes r9 = r5.data;
            Intrinsics.checkNotNullExpressionValue(r9, "res.data");
            c(r9, true);
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.k<GetMasksRes> {
        final /* synthetic */ INetRespCallback<GetMasksRes> g;

        b(INetRespCallback<GetMasksRes> r1) {
            this.g = r1;
            super("Moneyapimask.GetMasksRes");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetMasksRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r6, int r7) {
            super.u(r6, r7);
            this.g.onError(new DefaultNullCall("Moneyapimask.GetMasksRes"), new RuntimeException("Invalid Code :" + r7 + " Message: " + r6), -2);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetMasksRes) r1, r2, r4);
        }

        public void x(@NotNull GetMasksRes r5, long r6, @Nullable String r8) {
            Intrinsics.checkNotNullParameter(r5, CrashHianalyticsData.MESSAGE);
            if (r.u(r6) == false) goto L5;
            this.g.onResponse("", BaseResponseBean.buildSuccessResp(r5), 0);
            return;
        L5:
            this.g.onError(new DefaultNullCall("Moneyapimask.GetMasksRes"), new IllegalStateException("Invalid Code :" + r6 + " Message: " + r8), -1);
        }
    }

    static {
        a = new f();
        b = "";
        c = new HashMap(2);
    }

    private f() {
    }

    public static /* synthetic */ void a(GetMasksRes r0, int r1, ExpressionClassify r2) {
        j(r0, r1, r2);
    }

    public static final /* synthetic */ GetMasksRes b(f r0, int r1, ExpressionClassify r2) {
        return r0.f(r1, r2);
    }

    public static final /* synthetic */ void c(f r0, int r1, ExpressionClassify r2, GetMasksRes r3) {
        r0.i(r1, r2, r3);
    }

    private final String d(int r5, ExpressionClassify r6) {
        File r0 = new File(com.yy.base.g.b.getCacheDir(), "expression");
        if (r0.exists() == true) goto L10;
        if (r0.mkdirs() == false) goto L10;
        if (com.yy.base.g.f == false) goto L10;
        com.yy.base.logger.m.d("ExpressionDataMgr", "mkdirs error", new Object[0]);
    L10:
        return r0.getAbsolutePath() + File.separator + "expression_data_" + r5 + '_' + r6.getValue() + ".dat";
    }

    private final String e() {
        if (TextUtils.isEmpty(b) == false) goto L5;
        String r0 = ((s) ServiceManagerProxy.getService(s.class)).Yn();
        Intrinsics.checkNotNullExpressionValue(r0, "getService(IVideoPlaySer…          .textureSupport");
        b = r0;
        return r0;
    L5:
        return b;
    }

    private final GetMasksRes f(int r1, ExpressionClassify r2) {
        byte[] r3 = w1.p0(w1.z(d(r1, r2), false));
        if (r3 != null) goto L7;
        return null;
    L7:
        return GetMasksRes.ADAPTER.decode(r3);
    }

    private final void h(int r5, ExpressionClassify r6, INetRespCallback<GetMasksRes> r7) {
        String r0 = VersionUtils.a.f();
        GetMasksReq.Builder r8 = new GetMasksReq.Builder().sequence(Long.valueOf(System.nanoTime())).request_version("").type(4).uid(Long.valueOf(com.yy.appbase.account.b.n())).texture_support(e()).version(r0).os("2").categoryId(String.valueOf(r5));
        String r1 = Build.MODEL;
        GetMasksReq r9 = r8.machine(r1).model(r1).classify(Integer.valueOf(r6.getValue())).build();
        r.o().M(r9, new b(r7));
    }

    private final void i(final int r2, final ExpressionClassify r3, final GetMasksRes r4) {
        u.q(new c(r4, r2, r3));
    }

    private static final void j(GetMasksRes r1, int r2, ExpressionClassify r3) {
        Intrinsics.checkNotNullParameter(r1, "$res");
        Intrinsics.checkNotNullParameter(r3, "$classify");
        byte[] r4 = GetMasksRes.ADAPTER.encode(r1);
        w1.R0(w1.z(a.d(r2, r3), false), r4, false);
    }

    public final void g(int r5, @NotNull ExpressionClassify r6, @NotNull INetRespCallback<List<com.yy.hiyo.record.data.e>> r7) {
        Intrinsics.checkNotNullParameter(r6, "classify");
        Intrinsics.checkNotNullParameter(r7, "callback");
        com.yy.hiyo.record.data.c r0 = c.get(Integer.valueOf(r5));
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        boolean r3 = false;
    L8:
        if (r3 == false) goto L18;
        List r4 = (List) r0.data;
        if (r4 != null) goto L12;
    L14:
        r1 = false;
    L15:
        if (r1 == false) goto L18;
        r7.onResponse("", r0, 0);
        return;
    L12:
        if ((!r4.isEmpty()) != true) goto L14;
    L18:
        h(r5, r6, new a(r5, r6, r7, "Express_" + r5));
        return;
    L5:
        if (r0.a() != true) goto L7;
        r3 = true;
        goto L8
    }
}
