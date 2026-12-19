package com.yy.hiyo.channel.module.notice.newnotice.holder;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.s1;
import com.yy.framework.extension.c;
import com.yy.hiyo.channel.databinding.g0;
import com.yy.hiyo.im.base.ChannelNoticeMessage;
import com.yy.weight.extensions.k;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class ChannelNoticeMsgItemVH extends BaseVH<ChannelNoticeMessage> {

    @NotNull
    public static final a h = null;

    @NotNull
    private final g0 d;

    @NotNull
    private final Function1<ChannelNoticeMessage, Unit> f;

    @NotNull
    private final Function1<ChannelNoticeMessage, Unit> g;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.notice.newnotice.holder.ChannelNoticeMsgItemVH$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1423a extends BaseItemBinder<ChannelNoticeMessage, ChannelNoticeMsgItemVH> {
            final /* synthetic */ Function1<ChannelNoticeMessage, Unit> b;
            final /* synthetic */ Function1<ChannelNoticeMessage, Unit> c;

            /* JADX WARN: Multi-variable type inference failed */
            C1423a(Function1<? super ChannelNoticeMessage, Unit> r1, Function1<? super ChannelNoticeMessage, Unit> r2) {
                this.b = r1;
                this.c = r2;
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
            protected ChannelNoticeMsgItemVH q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                g0 r8 = g0.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                return new ChannelNoticeMsgItemVH(r8, this.b, this.c);
            L5:
                e = move-exception;
                c.b.a(r7, e);
                LayoutInflater r9 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
                r8 = g0.c(r9, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<ChannelNoticeMessage, ChannelNoticeMsgItemVH> a(@NotNull Function1<? super ChannelNoticeMessage, Unit> r2, @NotNull Function1<? super ChannelNoticeMessage, Unit> r3) {
            Intrinsics.checkNotNullParameter(r2, "cb");
            Intrinsics.checkNotNullParameter(r3, "jumpChannelCb");
            return new C1423a(r2, r3);
        }
    }

    static {
        h = new a(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ChannelNoticeMsgItemVH(@NotNull g0 r10, @NotNull Function1<? super ChannelNoticeMessage, Unit> r11, @NotNull Function1<? super ChannelNoticeMessage, Unit> r12) {
        Intrinsics.checkNotNullParameter(r10, "binding");
        Intrinsics.checkNotNullParameter(r11, "cb");
        Intrinsics.checkNotNullParameter(r12, "jumpChannelCb");
        YYConstraintLayout r0 = r10.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r10;
        this.f = r11;
        this.g = r12;
        k.k(this.itemView, 0, new AnonymousClass1(this), 1, null);
    }

    private final String y(long r3) {
        if (s1.u(r3, s1.k()) == false) goto L5;
        String r0 = "mon/day hour:min";
    L7:
        return s1.g(r3, r0);
    L5:
        r0 = "year/mon/day hour:min";
        goto L7
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        z((ChannelNoticeMessage) r1);
    }

    @NotNull
    public final Function1<ChannelNoticeMessage, Unit> w() {
        return this.f;
    }

    @NotNull
    public final Function1<ChannelNoticeMessage, Unit> x() {
        return this.g;
    }

    public void z(@NotNull ChannelNoticeMessage r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        super.setData(r6);
        g.C(this.d.b, r6.getChannelAvatar(), 48, 48);
        this.d.f.setText(r6.getChannelName());
        YYTextView r0 = this.d.c;
        if (r6.isShowChannelHeader() == false) goto L5;
        String r1 = String.valueOf(r6.getContent());
    L6:
        r0.setText(r1);
        this.d.d.setText(y(r6.getTs() * ((long) 1000)));
        return;
    L5:
        r1 = r6.getFromNick() + r6.getContent();
        goto L6
    }
}
