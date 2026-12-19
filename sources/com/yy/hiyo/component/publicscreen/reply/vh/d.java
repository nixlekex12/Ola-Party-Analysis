package com.yy.hiyo.component.publicscreen.reply.vh;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.component.publicscreen.msg.ReplyTextMsg;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class d extends BaseVH<ReplyTextMsg> {

    @NotNull
    public static final a j = null;

    @NotNull
    private final CircleImageView d;

    @NotNull
    private final YYTextView f;

    @NotNull
    private final YYTextView g;

    @NotNull
    private final YYTextView h;

    @NotNull
    private final YYTextView i;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.component.publicscreen.reply.vh.d$a$a, reason: collision with other inner class name */
        public static final class C1796a extends BaseItemBinder<ReplyTextMsg, d> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1796a(com.yy.appbase.common.event.c r1) {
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
            protected d q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.layout_reply_detail_reply_vh, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                d r6 = new d(r5);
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
        public final BaseItemBinder<ReplyTextMsg, d> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1796a(r2);
        }
    }

    static {
        j = new a(null);
    }

    public d(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3, null, 2, null);
        View r0 = r3.findViewById(R.id.iv_avatar);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.iv_avatar)");
        this.d = (CircleImageView) r0;
        View r1 = r3.findViewById(R.id.tv_text);
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.tv_text)");
        this.f = (YYTextView) r1;
        View r2 = r3.findViewById(R.id.tv_nick);
        Intrinsics.checkNotNullExpressionValue(r2, "itemView.findViewById(R.id.tv_nick)");
        this.g = (YYTextView) r2;
        View r4 = r3.findViewById(R.id.tv_time);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.tv_time)");
        this.h = (YYTextView) r4;
        View r5 = r3.findViewById(R.id.tv_reply);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.id.tv_reply)");
        YYTextView r6 = (YYTextView) r5;
        this.i = r6;
        r6.setOnClickListener(new c(this));
    }

    public static /* synthetic */ void w(d r0, View r1) {
        x(r0, r1);
    }

    private static final void x(d r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.appbase.common.event.b r4 = r2.u().getEventHandler();
        if (r4 == null) goto L6;
        ReplyTextMsg r5 = r2.getData();
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r4, new com.yy.hiyo.component.publicscreen.reply.event.a(r5), null, 2, null);
        return;
    }

    @KvoMethodAnnotation(name = "avatar", sourceClass = UserInfoKS.class, thread = 1)
    public final void onAvatarChange(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        Object r4 = r3.n("");
        Intrinsics.checkNotNullExpressionValue(r4, "event.caseNewValue(\"\")");
        g.R(this.d, ((String) r4) + x1.s(75), R.drawable.icon_avatar_default_male);
    }

    @KvoMethodAnnotation(name = "nick", sourceClass = UserInfoKS.class, thread = 1)
    public final void onNickChange(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        this.g.setText((CharSequence) r3.n(""));
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        y((ReplyTextMsg) r1);
    }

    public void y(@NotNull ReplyTextMsg r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.setData(r5);
        if (r5.isRevokeMsg() == false) goto L5;
        YYTextView r0 = this.f;
        CharSequence r1 = x0.k(R.string.tip_reply_detail_msg_deleted);
    L6:
        r0.setText(r1);
        this.h.setText(com.yy.hiyo.bbs.base.f.a.b(Long.valueOf(r5.getTs())));
        UserInfoKS r2 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(r5.getFrom());
        Intrinsics.checkNotNullExpressionValue(r2, "serviceOf<IUserInfoServi…().getUserInfo(data.from)");
        com.yy.base.event.kvo.a.h(r2, this, "onAvatarChange");
        com.yy.base.event.kvo.a.a(r2, this, "onAvatarChange");
        com.yy.base.event.kvo.a.h(r2, this, "onNickChange");
        com.yy.base.event.kvo.a.a(r2, this, "onNickChange");
        YYTextView r3 = this.i;
        if ((!r5.isRevokeMsg()) == false) goto L9;
        int r6 = 0;
    L10:
        r3.setVisibility(r6);
        return;
    L9:
        r6 = 8;
        goto L10
    L5:
        r0 = this.f;
        r1 = r5.getMsgText();
        goto L6
    }
}
