package com.yy.hiyo.teamup.list.viewholder;

import android.os.Message;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class m extends BaseVH<com.yy.hiyo.teamup.list.bean.e> {

    @NotNull
    public static final a k = null;

    @NotNull
    private CircleImageView d;

    @NotNull
    private YYTextView f;

    @NotNull
    private YYTextView g;

    @NotNull
    private YYTextView h;

    @NotNull
    private String i;

    @NotNull
    private String j;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.teamup.list.viewholder.m$a$a, reason: collision with other inner class name */
        public static final class C2359a extends BaseItemBinder<com.yy.hiyo.teamup.list.bean.e, m> {
            C2359a() {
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
            protected m q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.teamup_item_follow_online_layout, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                return new m(r5);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.teamup.list.bean.e, m> a() {
            return new C2359a();
        }
    }

    static {
        k = new a(null);
    }

    public m(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3, null, 2, null);
        View r0 = r3.findViewById(R.id.iv_avatar);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.iv_avatar)");
        this.d = (CircleImageView) r0;
        View r1 = r3.findViewById(R.id.tv_people_count);
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.tv_people_count)");
        this.f = (YYTextView) r1;
        View r2 = r3.findViewById(R.id.tv_nick);
        Intrinsics.checkNotNullExpressionValue(r2, "itemView.findViewById(R.id.tv_nick)");
        this.g = (YYTextView) r2;
        View r4 = r3.findViewById(R.id.tv_room_name);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.tv_room_name)");
        this.h = (YYTextView) r4;
        this.i = "";
        this.j = "";
        r3.setOnClickListener(new l(this));
    }

    public static /* synthetic */ void w(m r0, View r1) {
        x(r0, r1);
    }

    private static final void x(m r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.y(r1.i);
        com.yy.hiyo.teamup.list.o.a.x(r1.i, r1.j);
    }

    private final void y(String r5) {
        if (TextUtils.isEmpty(r5) == false) goto L5;
        return;
    L5:
        EnterParam.b r6 = EnterParam.of(r5);
        r6.Z(181);
        EnterParam r7 = r6.V();
        r7.entryInfo = new EntryInfo(FirstEntType.SUB_WINDOW, "2", "4");
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.f;
        r0.obj = r7;
        v.r().v(r0);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        z((com.yy.hiyo.teamup.list.bean.e) r1);
    }

    public void z(@NotNull com.yy.hiyo.teamup.list.bean.e r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        com.yy.base.imageloader.g.Q(this.d, r4.a());
        this.f.setText(String.valueOf(r4.f()));
        this.g.setText(r4.e());
        this.h.setText(r4.b());
        this.i = r4.c();
        this.j = r4.d();
    }
}
