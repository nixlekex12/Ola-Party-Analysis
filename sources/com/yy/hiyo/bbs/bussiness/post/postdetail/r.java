package com.yy.hiyo.bbs.bussiness.post.postdetail;

import android.app.Dialog;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.s1;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class r implements com.yy.framework.core.ui.dialog.frame.f {

    @NotNull
    private final BasePostInfo a;

    @Nullable
    private RecyclerView b;

    @NotNull
    private final ArrayList<a> c;

    @NotNull
    private final me.drakeet.multitype.f d;

    public static final class a {

        @NotNull
        private final String a;

        @NotNull
        private final String b;

        public a(@NotNull String r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r2, "key");
            Intrinsics.checkNotNullParameter(r3, "value");
            this.a = r2;
            this.b = r3;
        }

        @NotNull
        public final String a() {
            return this.a;
        }

        @NotNull
        public final String b() {
            return this.b;
        }
    }

    public static final class b extends BaseItemBinder.ViewHolder<a> {

        @Nullable
        private TextView b;

        @Nullable
        private TextView c;

        public b(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "itemView");
            super(r2);
            this.b = (TextView) r2.findViewById(R.id.tvKey);
            this.c = (TextView) r2.findViewById(R.id.tvValue);
        }

        public static /* synthetic */ void s(b r0, View r1) {
            u(r0, r1);
        }

        private static final void u(b r1, View r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            TextView r3 = r1.c;
            if (r3 == null) goto L5;
            CharSequence r4 = r3.getText();
        L6:
            com.yy.base.utils.h.a(String.valueOf(r4));
            ToastUtils.m(r1.itemView.getContext(), R.string.copying_success, 0);
            return;
        L5:
            r4 = null;
            goto L6
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
        public /* bridge */ /* synthetic */ void setData(a r1) {
            t(r1);
        }

        public void t(@NotNull a r3) {
            Intrinsics.checkNotNullParameter(r3, "item");
            super.setData(r3);
            TextView r0 = this.b;
            if (r0 == null) goto L6;
            r0.setText(r3.a());
        L6:
            TextView r1 = this.c;
            if (r1 == null) goto L10;
            r1.setText(r3.b());
        L10:
            TextView r4 = this.c;
            if (r4 == null) goto L14;
            r4.setOnClickListener(new s(this));
            return;
        }
    }

    public static final class c extends BaseItemBinder<a, b> {
        final /* synthetic */ Dialog b;

        c(Dialog r1) {
            this.b = r1;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return q(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return q(r1, r2);
        }

        @NotNull
        protected b q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Dialog r5 = this.b;
            Intrinsics.e(r5);
            View r6 = LayoutInflater.from(r5.getContext()).inflate(R.layout.post_operation_detail_item, r4, false);
            Intrinsics.checkNotNullExpressionValue(r6, "view");
            return new b(r6);
        }
    }

    public r(@NotNull BasePostInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "mPostInfo");
        this.a = r2;
        ArrayList<a> r3 = new ArrayList();
        this.c = r3;
        this.d = new me.drakeet.multitype.f(r3);
    }

    public static /* synthetic */ void a(Dialog r0, View r1) {
        c(r0, r1);
    }

    public static /* synthetic */ void b(r r0, Dialog r1, View r2) {
        d(r0, r1, r2);
    }

    private static final void c(Dialog r0, View r1) {
        r0.cancel();
    }

    private static final void d(r r1, Dialog r2, View r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.base.utils.h.a("PostId:" + r1.a.getPostId() + ",Token:" + r1.a.getToken());
        ToastUtils.m(r2.getContext(), R.string.copying_success, 0);
    }

    private final void e() {
        ArrayList<a> r0 = this.c;
        String r2 = this.a.getPostId();
        Intrinsics.e(r2);
        r0.add(new a("post_id", r2));
        ArrayList<a> r1 = this.c;
        String r3 = this.a.getToken();
        Intrinsics.e(r3);
        r1.add(new a("token", r3));
        this.c.add(new a("发帖人uid", String.valueOf(this.a.getCreatorUid())));
        ArrayList<a> r4 = this.c;
        BasePostInfo.d r5 = this.a.getOptDetail();
        Intrinsics.e(r5);
        r4.add(new a("帖子来源", String.valueOf(r5.e())));
        ArrayList<a> r6 = this.c;
        Long r7 = this.a.getCreateTime();
        Intrinsics.e(r7);
        long r8 = 1000;
        String r9 = s1.n(r7.longValue() * r8);
        Intrinsics.checkNotNullExpressionValue(r9, "getTimeStringFromMillis(…Info.createTime!! * 1000)");
        r6.add(new a("发布时间", r9));
        ArrayList<a> r10 = this.c;
        BasePostInfo.d r11 = this.a.getOptDetail();
        String r12 = null;
        if (r11 == null) goto L5;
        Long r13 = Long.valueOf(r11.c());
    L6:
        Intrinsics.e(r13);
        String r14 = s1.n(r13.longValue() * r8);
        Intrinsics.checkNotNullExpressionValue(r14, "getTimeStringFromMillis(…etail?.markTime!! * 1000)");
        r10.add(new a("标注时间", r14));
        ArrayList<a> r15 = this.c;
        BasePostInfo.d r16 = this.a.getOptDetail();
        if (r16 == null) goto L9;
        String r17 = r16.f();
    L10:
        r15.add(new a("调性", String.valueOf(r17)));
        ArrayList<a> r18 = this.c;
        BasePostInfo.d r19 = this.a.getOptDetail();
        if (r19 == null) goto L13;
        List<String> r20 = r19.b();
    L14:
        String r21 = p1.H(r20, HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        Intrinsics.checkNotNullExpressionValue(r21, "join(mPostInfo.optDetail?.firstCategory, \"|\")");
        r18.add(new a("一级品类", r21));
        ArrayList<a> r22 = this.c;
        BasePostInfo.d r23 = this.a.getOptDetail();
        if (r23 == null) goto L17;
        List<String> r24 = r23.d();
    L18:
        String r25 = p1.H(r24, HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        Intrinsics.checkNotNullExpressionValue(r25, "join(mPostInfo.optDetail?.secondCategory, \"|\")");
        r22.add(new a("二级品类", r25));
        ArrayList<a> r26 = this.c;
        BasePostInfo.d r27 = this.a.getOptDetail();
        if (r27 == null) goto L21;
        r12 = r27.a();
    L21:
        r26.add(new a("分发状态", String.valueOf(r12)));
        this.c.add(new a("累计曝光数", String.valueOf(this.a.getViewCnt())));
        this.c.add(new a("累计点赞数", String.valueOf(this.a.getLikeCnt())));
        this.c.add(new a("累计评论数", String.valueOf(this.a.getReplyCnt())));
        ArrayList<a> r28 = this.c;
        String r29 = ((com.yy.hiyo.videorecord.s) ServiceManagerProxy.getService(com.yy.hiyo.videorecord.s.class)).Jx();
        Intrinsics.checkNotNullExpressionValue(r29, "getService(IVideoPlaySer…e::class.java).playingUrl");
        r28.add(new a("播放url", r29));
        this.d.notifyDataSetChanged();
        return;
    L17:
        r24 = null;
        goto L18
    L13:
        r20 = null;
        goto L14
    L9:
        r17 = null;
        goto L10
    L5:
        r13 = null;
        goto L6
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.D0;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable final Dialog r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        r6.setCancelable(true);
        r6.setCanceledOnTouchOutside(true);
        Window r1 = r6.getWindow();
        Intrinsics.e(r1);
        r1.setContentView(R.layout.dialog_post_operation_detail);
        View r2 = r1.findViewById(R.id.ivClose);
        Intrinsics.checkNotNullExpressionValue(r2, "window.findViewById(R.id.ivClose)");
        r2.setOnClickListener(new p(r6));
        View r3 = r1.findViewById(R.id.tvCopyDetail);
        Intrinsics.checkNotNullExpressionValue(r3, "window.findViewById(R.id.tvCopyDetail)");
        r3.setOnClickListener(new q(this, r6));
        RecyclerView r4 = (RecyclerView) r1.findViewById(R.id.riv_detail);
        this.b = r4;
        if (r4 == null) goto L8;
        r4.setLayoutManager(new LinearLayoutManager(r6.getContext(), 1, false));
    L8:
        me.drakeet.multitype.f r0 = this.d;
        if (r0 == null) goto L11;
        r0.w(a.class, new c(r6));
    L11:
        RecyclerView r7 = this.b;
        if (r7 == null) goto L15;
        r7.setAdapter(this.d);
    L15:
        e();
    }
}
