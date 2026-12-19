package com.yy.hiyo.plugintools.bomb.ui.playing;

import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.plugintools.base.bomb.BombModuleData;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.uinfo.api.uinfo.ESexType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class SelectSeatVH extends BaseItemBinder.ViewHolder<m1> {

    @NotNull
    public static final a k = null;

    @NotNull
    private final com.yy.hiyo.plugintools.bomb.callback.a b;
    private final RecycleImageView c;
    private final YYTextView d;
    private final YYTextView f;
    private final RecycleImageView g;
    private final RecycleImageView h;

    @NotNull
    private final com.yy.hiyo.plugintools.bomb.d i;

    @NotNull
    private final j j;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.plugintools.bomb.ui.playing.SelectSeatVH$a$a, reason: collision with other inner class name */
        public static final class C2230a extends BaseItemBinder<m1, SelectSeatVH> {
            final /* synthetic */ com.yy.hiyo.plugintools.bomb.callback.a b;

            C2230a(com.yy.hiyo.plugintools.bomb.callback.a r1) {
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
            protected SelectSeatVH q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.layout_vh_select_hit_user, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                return new SelectSeatVH(r5, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<m1, SelectSeatVH> a(@NotNull com.yy.hiyo.plugintools.bomb.callback.a r2) {
            Intrinsics.checkNotNullParameter(r2, "callback");
            return new C2230a(r2);
        }
    }

    static {
        k = new a(null);
    }

    public SelectSeatVH(@NotNull View r2, @NotNull com.yy.hiyo.plugintools.bomb.callback.a r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        Intrinsics.checkNotNullParameter(r3, "callback");
        super(r2);
        this.b = r3;
        this.c = (RecycleImageView) r2.findViewById(R.id.avatarIv);
        this.d = (YYTextView) r2.findViewById(R.id.indexTv);
        this.f = (YYTextView) r2.findViewById(R.id.nickTv);
        this.g = (RecycleImageView) r2.findViewById(R.id.selectRing);
        this.h = (RecycleImageView) r2.findViewById(R.id.selectIcon);
        com.yy.hiyo.plugintools.bomb.d r4 = r3.Z8();
        this.i = r4;
        this.j = k.b(new SelectSeatVH$binder$2(this));
        r2.setOnClickListener(new g(this));
        u().d(r4.Zh());
    }

    public static /* synthetic */ void s(SelectSeatVH r0, View r1) {
        t(r0, r1);
    }

    private static final void t(SelectSeatVH r6, View r7) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        com.yy.hiyo.plugintools.bomb.c.a.l(r6.i.Zh().getType());
        if (r6.getData().b > 0) goto L6;
        ToastUtils.l(com.yy.base.g.b, R.string.tip_empty_seat_user);
        return;
    L6:
        if (r6.i.Zh().getSelectUid() != r6.getData().b) goto L8;
        r6.i.Zh().setSelectUid(0);
        r6.i.Zh().setSelectIndex(-1);
        return;
    L8:
        r6.i.Zh().setSelectIndex(r6.getData().a);
        r6.i.Zh().setSelectUid(r6.getData().b);
    }

    private final com.yy.base.event.kvo.helper.a u() {
        return (com.yy.base.event.kvo.helper.a) this.j.getValue();
    }

    private final void w() {
        if (getData() != null) goto L5;
    L9:
        this.g.setVisibility(8);
        this.h.setVisibility(8);
        return;
    L5:
        if (this.i.Zh().getSelectUid() != getData().b) goto L9;
        if (getData().b <= 0) goto L9;
        this.g.setVisibility(0);
        this.h.setVisibility(0);
        this.i.Zh().setSelectIndex(getData().a);
    }

    @KvoMethodAnnotation(name = "key_select_seat_uid", sourceClass = BombModuleData.class)
    public final void onSelectUidChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        w();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(m1 r1) {
        v(r1);
    }

    public void v(@NotNull m1 r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        super.setData(r6);
        w();
        if (r6.b > 0) goto L6;
        com.yy.base.imageloader.g.P(this.c, R.drawable.icon_publish_seat_empty);
        this.d.setVisibility(8);
        YYTextView r0 = this.f;
        String r7 = "No." + r6.a;
    L5:
        r0.setText(r7);
        return;
    L6:
        UserInfoKS r1 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(r6.b);
        Intrinsics.checkNotNullExpressionValue(r1, "serviceOf<IUserInfoServi…>().getUserInfo(data.uid)");
        com.yy.base.imageloader.g.C(this.c, r1.avatar, 56, 56);
        int r2 = 0;
        this.d.setVisibility(0);
        this.f.setText(r1.nick);
        if (r6.a != 1) goto L16;
        int r8 = this.b.getChannel().t3().H1(r6.b);
        if (r8 != 10) goto L11;
        YYTextView r9 = this.d;
        int r3 = R.drawable.icon_seat_administorter;
    L15:
        r9.setBackgroundResource(r3);
        return;
    L11:
        if (r8 == 15) goto L13;
        r9 = this.d;
        r3 = R.drawable.icon_room_host;
        goto L15
    L13:
        r9 = this.d;
        r3 = R.drawable.icon_seat_host;
        goto L15
    L16:
        this.d.setBackgroundResource(0);
        this.d.setBackgroundResource(R.drawable.room_seat_index);
        Drawable r4 = this.d.getBackground();
        if (r1.sex == ESexType.ESTFemale.getValue()) goto L20;
        r2 = 1;
    L20:
        r4.setLevel(r2);
        r0 = this.d;
        r7 = String.valueOf(r6.a);
        goto L5
    }
}
