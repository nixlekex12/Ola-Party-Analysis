package com.yy.hiyo.wallet.ai.ui.vh;

import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.x0;
import com.yy.hiyo.wallet.base.ai.data.AiCimPackItemInfo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public class c extends BaseItemBinder.ViewHolder<AiCimPackItemInfo> {

    @NotNull
    public static final a i = null;

    @NotNull
    private final View b;

    @NotNull
    private final com.yy.hiyo.wallet.ai.c c;
    private final YYView d;
    private final YYTextView f;
    private final YYImageView g;

    @NotNull
    private final com.yy.base.event.kvo.helper.a h;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.wallet.ai.ui.vh.c$a$a, reason: collision with other inner class name */
        public static final class C2453a extends BaseItemBinder<AiCimPackItemInfo, c> {
            final /* synthetic */ com.yy.hiyo.wallet.ai.c b;

            C2453a(com.yy.hiyo.wallet.ai.c r1) {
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
            protected c q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.layout_ai_pack_vh_item, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                return new c(r5, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<AiCimPackItemInfo, c> a(@NotNull com.yy.hiyo.wallet.ai.c r2) {
            Intrinsics.checkNotNullParameter(r2, "clickListener");
            return new C2453a(r2);
        }
    }

    static {
        i = new a(null);
    }

    public c(@NotNull View r2, @NotNull com.yy.hiyo.wallet.ai.c r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        Intrinsics.checkNotNullParameter(r3, "callback");
        super(r2);
        this.b = r2;
        this.c = r3;
        this.d = (YYView) r2.findViewById(R.id.bgView);
        this.f = (YYTextView) r2.findViewById(R.id.tvContent);
        this.g = (YYImageView) r2.findViewById(R.id.selectImg);
        this.h = new com.yy.base.event.kvo.helper.a(this);
        r2.setOnClickListener(new b(this));
    }

    public static /* synthetic */ void s(c r0, View r1) {
        t(r0, r1);
    }

    private static final void t(c r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.hiyo.wallet.ai.c r3 = r1.c;
        AiCimPackItemInfo r4 = r1.getData();
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.DATA);
        r3.c2(r4);
    }

    private final String u(int r3) {
        if (r3 != 1) goto L5;
        return "/";
    L5:
        StringBuilder r0 = new StringBuilder();
        r0.append('/');
        r0.append(r3);
        return r0.toString();
    }

    @KvoMethodAnnotation(name = "kvo_ai_cim_pack_is_select", sourceClass = AiCimPackItemInfo.class)
    public final void isSelected(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        Boolean r3 = (Boolean) r2.o();
        if (r3 != null) goto L5;
        return;
    L5:
        boolean r4 = r3.booleanValue();
        this.d.setSelected(r4);
        this.g.setSelected(r4);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(AiCimPackItemInfo r1) {
        v(r1);
    }

    public void v(@NotNull AiCimPackItemInfo r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        super.setData(r6);
        this.h.a();
        this.h.d(r6);
        this.d.setSelected(r6.isSelected());
        this.g.setSelected(r6.isSelected());
        int r1 = (int) (r6.getData().pack_reward.expire_seconds.longValue() / ((long) 86400));
        Float r0 = r6.getData().pack_reward.reward_price;
        if (r1 > 0) goto L5;
        return;
    L5:
        String r7 = r6.getPack().price.currency_symbol + r6.getPack().price.price;
        if (r1 != 7) goto L8;
        String r2 = x0.l(R.string.tips_upgrade_ai_data_week, new Object[]{r7});
    L12:
        SpannableStringBuilder r3 = new SpannableStringBuilder(r2);
        w(r3, r7);
        this.f.setText(r3);
        return;
    L8:
        if (r1 == 30) goto L10;
        r2 = x0.l(R.string.tips_upgrade_ai_dat_day_new, new Object[]{r7, u(r1)});
        goto L12
    L10:
        r2 = x0.l(R.string.tips_upgrade_ai_data_month, new Object[]{r7});
        goto L12
    }

    public void w(@NotNull SpannableStringBuilder r8, @NotNull String r9) {
        Intrinsics.checkNotNullParameter(r8, "spannableString");
        Intrinsics.checkNotNullParameter(r9, "price");
        int r0 = h.h0(r8, r9, 0, false, 6, null);
        r8.setSpan(new AbsoluteSizeSpan(18, true), r0, r9.length() + r0, 17);
    }
}
