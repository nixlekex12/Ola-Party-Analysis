package com.yy.hiyo.im.session.ui.window.chattab.channeltemplate;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends BaseItemBinder.ViewHolder<b> {

    @NotNull
    public static final a f = null;

    @NotNull
    private final CircleImageView b;

    @NotNull
    private final YYTextView c;

    @NotNull
    private final YYTextView d;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.im.session.ui.window.chattab.channeltemplate.c$a$a, reason: collision with other inner class name */
        public static final class C1967a extends BaseItemBinder<b, c> {
            C1967a() {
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
            protected c q(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
                Intrinsics.checkNotNullParameter(r4, "inflater");
                Intrinsics.checkNotNullParameter(r5, "parent");
                View r6 = r4.inflate(R.layout.item_party_holder, r5, false);
                Intrinsics.checkNotNullExpressionValue(r6, "inflater.inflate(R.layou…ty_holder, parent, false)");
                return new c(r6);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<b, c> a() {
            return new C1967a();
        }
    }

    static {
        f = new a(null);
    }

    public c(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3);
        View r0 = r3.findViewById(R.id.iv_party_icon);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.iv_party_icon)");
        this.b = (CircleImageView) r0;
        View r1 = r3.findViewById(R.id.tv_party_name);
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.tv_party_name)");
        this.c = (YYTextView) r1;
        View r4 = r3.findViewById(R.id.tv_party_description);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.tv_party_description)");
        this.d = (YYTextView) r4;
    }

    public void s(@NotNull b r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.setData(r5);
        g.D(this.b, r5.a().getIcon(), 20, 20, R.drawable.icon_default_photo);
        this.c.setText(r5.a().getRoomName());
        this.d.setText(r5.a().getDescription());
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(b r1) {
        s(r1);
    }
}
