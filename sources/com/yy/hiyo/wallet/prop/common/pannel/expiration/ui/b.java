package com.yy.hiyo.wallet.prop.common.pannel.expiration.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.w0;
import com.yy.hiyo.wallet.base.expiration.bean.ChangeFaceGiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.databinding.x;
import com.yy.pushsvc.BuildConfig;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class b extends BaseItemBinder.ViewHolder<ChangeFaceGiftItemInfo> {

    @NotNull
    public static final a f = null;

    @NotNull
    private final Context b;

    @NotNull
    private final x c;

    @NotNull
    private final com.yy.base.event.kvo.helper.a d;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.wallet.prop.common.pannel.expiration.ui.b$a$a, reason: collision with other inner class name */
        public static final class C2508a extends BaseItemBinder<ChangeFaceGiftItemInfo, b> {
            final /* synthetic */ Context b;

            C2508a(Context r1) {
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

            /* JADX WARN: Multi-variable type inference failed */
            @NotNull
            protected b q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                return new b(this.b, null, 2, 0 == true ? 1 : 0);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<ChangeFaceGiftItemInfo, b> a(@NotNull Context r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            return new C2508a(r2);
        }
    }

    static {
        f = new a(null);
    }

    public b(@NotNull Context r2, @NotNull x r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "binding");
        super(r3.b());
        this.b = r2;
        this.c = r3;
        this.d = new com.yy.base.event.kvo.helper.a(this);
        FontUtils.d(r3.b, FontUtils.b(FontUtils.FontType.HagoNumber));
        r3.b().setOnClickListener(new com.yy.hiyo.wallet.prop.common.pannel.expiration.ui.a());
    }

    public /* synthetic */ b(Context r1, x r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = x.c(LayoutInflater.from(r1));
        Intrinsics.checkNotNullExpressionValue(r2, "inflate(\n        LayoutI…later.from(context)\n    )");
    L5:
        this(r1, r2);
    }

    private static final void _init_$lambda$0(View r1) {
        ((i0) ServiceManagerProxy.getService(i0.class)).nO(((com.yy.hiyo.wallet.base.expiration.a) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.expiration.a.class)).getData().getJumpUrl());
    }

    public static /* synthetic */ void s(View r0) {
        _init_$lambda$0(r0);
    }

    private final String t(long r7) {
        long r0 = BuildConfig.VERSION_CODE;
        long r2 = r7 / r0;
        long r8 = r7 - (r0 * r2);
        long r1 = 60;
        long r4 = r8 / r1;
        long r9 = (r8 - (r1 * r4)) / ((long) 1);
        StringBuffer r3 = new StringBuffer();
        r3.append(u(r2) + ':');
        r3.append(u(r4) + ':');
        r3.append(u(r9));
        String r10 = r3.toString();
        Intrinsics.checkNotNullExpressionValue(r10, "sb.toString()");
        return r10;
    }

    private final String u(long r4) {
        if (r4 > 9) goto L7;
        StringBuilder r0 = new StringBuilder();
        r0.append('0');
        r0.append(r4);
        return r0.toString();
    L7:
        return String.valueOf(r4);
    }

    @KvoMethodAnnotation(name = "key_expiration_second", sourceClass = ChangeFaceGiftItemInfo.class, thread = 1)
    private final void updateExpiration(com.yy.base.event.kvo.b r3) {
        this.c.b.setText(t(getData().getExpirationSecond()));
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewDetach() {
        super.onViewDetach();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(ChangeFaceGiftItemInfo r1) {
        v(r1);
    }

    public void v(@NotNull ChangeFaceGiftItemInfo r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        this.d.d(r4);
        RecycleImageView r0 = this.c.c;
        GiftItemInfo r5 = r4.getGiftInfo();
        if (r5 == null) goto L5;
        String r6 = r5.getStaticIcon();
    L6:
        float r1 = 20;
        g.C(r0, r6, w0.d(r1), w0.d(r1));
        return;
    L5:
        r6 = null;
        goto L6
    }
}
