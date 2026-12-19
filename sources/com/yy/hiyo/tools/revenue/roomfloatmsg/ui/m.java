package com.yy.hiyo.tools.revenue.roomfloatmsg.ui;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class m extends d {

    @NotNull
    public static final a C = null;

    @NotNull
    private final YYImageView A;

    @NotNull
    private final RecycleImageView B;

    @NotNull
    private final YYTextView y;

    @NotNull
    private final YYTextView z;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements com.yy.hiyo.wallet.base.revenue.gift.event.e<List<? extends GiftItemInfo>> {
        final /* synthetic */ com.yy.weight.utils.f a;
        final /* synthetic */ com.yy.hiyo.tools.revenue.roomfloatmsg.bean.a b;
        final /* synthetic */ SpannableStringBuilder c;
        final /* synthetic */ m d;

        b(com.yy.weight.utils.f r1, com.yy.hiyo.tools.revenue.roomfloatmsg.bean.a r2, SpannableStringBuilder r3, m r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        public void a(@Nullable List<? extends GiftItemInfo> r19) {
            String r3 = null;
            if (r19 == null) goto L17;
            com.yy.hiyo.tools.revenue.roomfloatmsg.bean.a r4 = this.b;
            Iterator<T> r5 = r19.iterator();
        L6:
            if (r5.hasNext() == false) goto L13;
            Object r6 = r5.next();
            if (((GiftItemInfo) r6).getPropsId() != ((int) r4.d())) goto L10;
            boolean r7 = true;
        L11:
            if (r7 == false) goto L6;
        L14:
            GiftItemInfo r8 = (GiftItemInfo) r6;
            if (r8 == null) goto L17;
            String r9 = r8.getStaticIcon();
        L19:
            if (r9 != null) goto L21;
            String r10 = "";
        L22:
            if (r19 == null) goto L36;
            com.yy.hiyo.tools.revenue.roomfloatmsg.bean.a r11 = this.b;
            Iterator<T> r12 = r19.iterator();
        L25:
            if (r12.hasNext() == false) goto L32;
            Object r13 = r12.next();
            if (((GiftItemInfo) r13).getPropsId() != ((int) r11.c())) goto L29;
            boolean r14 = true;
        L30:
            if (r14 == false) goto L25;
        L33:
            GiftItemInfo r15 = (GiftItemInfo) r13;
            if (r15 == null) goto L36;
            r3 = r15.getStaticIcon();
            goto L36
        L29:
            r14 = false;
            goto L30
        L32:
            r13 = null;
        L36:
            if (r3 != null) goto L38;
            r3 = "";
        L38:
            com.yy.weight.utils.f r1 = this.a;
            String r2 = com.yy.appbase.util.z.a(this.b.b());
            Intrinsics.checkNotNullExpressionValue(r2, "parseLongString(cpGiftFloatExpandInfo.nick)");
            r1.r("{{key_nick}}", r2, "#ff58bd", this.c);
            com.yy.weight.utils.f.n(this.a, "{{key_avatar}}", this.c, this.b.a(), m.S3(this.d), false, 16, null);
            com.yy.weight.utils.f.n(this.a, "{{key_gift}}", this.c, r10, m.S3(this.d), false, 16, null);
            com.yy.weight.utils.f.n(this.a, "{{key_rebate}}", this.c, r3, m.S3(this.d), false, 16, null);
            m.S3(this.d).setText(this.c);
            return;
        L21:
            r10 = r9;
            goto L22
        L10:
            r7 = false;
            goto L11
        L13:
            r6 = null;
        L17:
            r9 = null;
            goto L19
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public /* bridge */ /* synthetic */ void b(List<? extends GiftItemInfo> r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.gift.event.e
        public void onFailed(int r1, @Nullable String r2) {
        }
    }

    static {
        C = new a(null);
    }

    public m(@NotNull Context r2, @NotNull com.yy.hiyo.tools.revenue.roomfloatmsg.a r3, @NotNull com.yy.appbase.roomfloat.a r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "callback");
        Intrinsics.checkNotNullParameter(r4, "msgInfo");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.CHANNEL_ID);
        super(r2, r3, r4, r5);
        View.inflate(r2, R.layout.float_msg_cp_view, this);
        View r6 = findViewById(R.id.tv_tittle);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.tv_tittle)");
        this.y = (YYTextView) r6;
        View r7 = findViewById(R.id.send_btn);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.send_btn)");
        YYTextView r8 = (YYTextView) r7;
        this.z = r8;
        setLlContainer((ViewGroup) findViewById(R.id.ll_float));
        View r9 = findViewById(R.id.iconClose);
        Intrinsics.checkNotNullExpressionValue(r9, "findViewById(R.id.iconClose)");
        YYImageView r10 = (YYImageView) r9;
        this.A = r10;
        View r11 = findViewById(R.id.bg_img);
        Intrinsics.checkNotNullExpressionValue(r11, "findViewById(R.id.bg_img)");
        this.B = (RecycleImageView) r11;
        T3();
        r8.setOnClickListener(new k(this));
        if ((getFloatMsgInfo() instanceof com.yy.hiyo.channel.module.recommend.base.bean.r0) == false) goto L12;
        com.yy.appbase.roomfloat.a r12 = getFloatMsgInfo();
        if ((r12 instanceof com.yy.hiyo.channel.module.recommend.base.bean.r0) == false) goto L7;
        com.yy.hiyo.channel.module.recommend.base.bean.r0 r13 = (com.yy.hiyo.channel.module.recommend.base.bean.r0) r12;
    L8:
        if (r13 == null) goto L10;
        long r14 = r13.f();
    L11:
        setMDuration(r14);
        goto L12
    L10:
        r14 = 0;
        goto L11
    L7:
        r13 = null;
    L12:
        L3();
        r10.setOnClickListener(new l(this));
    }

    public static /* synthetic */ void O3(m r0, View r1) {
        R3(r0, r1);
    }

    public static /* synthetic */ void P3(m r0, View r1) {
        Q3(r0, r1);
    }

    private static final void Q3(m r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        r3.getMUiCallback().z9(r3.getFloatMsgInfo());
        com.yy.hiyo.channel.cbase.channelhiido.a r5 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
        String r0 = r3.getFloatMsgInfo().u();
        String r1 = "";
        if (r0 != null) goto L5;
        r0 = "";
    L5:
        String r2 = r3.getFloatMsgInfo().t();
        if (r2 == null) goto L9;
        r1 = r2;
    L9:
        r5.Z(r0, r1);
        r3.exit();
    }

    private static final void R3(m r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.exit();
    }

    public static final /* synthetic */ YYTextView S3(m r0) {
        return r0.y;
    }

    public final void T3() {
        com.yy.hiyo.tools.revenue.roomfloatmsg.bean.a r0 = (com.yy.hiyo.tools.revenue.roomfloatmsg.bean.a) com.yy.base.utils.json.a.j(getFloatMsgInfo().h(), com.yy.hiyo.tools.revenue.roomfloatmsg.bean.a.class);
        if (r0 != null) goto L5;
        return;
    L5:
        getFloatMsgInfo().X(r0.c());
        SpannableStringBuilder r2 = new SpannableStringBuilder(com.yy.base.utils.x0.l(R.string.tips_cp_gift_float, new Object[]{"{{key_avatar}}", "{{key_nick}}", "{{key_gift}}", "{{key_rebate}}"}));
        Context r3 = getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "context");
        Resources r4 = this.y.getResources();
        Intrinsics.checkNotNullExpressionValue(r4, "tvTittle.resources");
        com.yy.weight.utils.f r1 = new com.yy.weight.utils.f(r3, r4);
        ArrayList r5 = new ArrayList();
        r5.add(Integer.valueOf((int) r0.d()));
        r5.add(Integer.valueOf((int) r0.c()));
        ((com.yy.hiyo.wallet.base.k) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.k.class)).PF(r5, new b(r1, r0, r2, this));
    }

    @Override // com.yy.hiyo.tools.revenue.roomfloatmsg.ui.d, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
