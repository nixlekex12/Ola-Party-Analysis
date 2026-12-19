package com.yy.hiyo.component.publicscreen.reply.vh;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.cbase.publicscreen.msg.PureTextMsg;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class e extends BaseVH<PureTextMsg> {

    @NotNull
    public static final a g = null;

    @NotNull
    private final YYTextView d;

    @NotNull
    private final YYTextView f;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.component.publicscreen.reply.vh.e$a$a, reason: collision with other inner class name */
        public static final class C1797a extends BaseItemBinder<PureTextMsg, e> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1797a(com.yy.appbase.common.event.c r1) {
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
            protected e q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.layout_reply_detail_root_vh, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                e r6 = new e(r5);
                r6.v(this.b);
                return r6;
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<PureTextMsg, e> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1797a(r2);
        }
    }

    static {
        g = new a(null);
    }

    public e(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3, null, 2, null);
        View r0 = r3.findViewById(R.id.tv_text);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.tv_text)");
        this.d = (YYTextView) r0;
        View r4 = r3.findViewById(R.id.tv_time);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.tv_time)");
        this.f = (YYTextView) r4;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        w((PureTextMsg) r1);
    }

    public void w(@NotNull PureTextMsg r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.setData(r5);
        if (r5.isRevokeMsg() == false) goto L5;
        YYTextView r0 = this.d;
        CharSequence r1 = x0.k(R.string.tip_reply_detail_msg_deleted);
    L6:
        r0.setText(r1);
        this.f.setText(com.yy.hiyo.bbs.base.f.a.b(Long.valueOf(r5.getTs())));
        return;
    L5:
        r0 = this.d;
        r1 = r5.getMsgText();
        goto L6
    }
}
