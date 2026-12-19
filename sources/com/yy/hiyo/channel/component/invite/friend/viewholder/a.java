package com.yy.hiyo.channel.component.invite.friend.viewholder;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.hiyo.channel.databinding.u0;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends BaseItemBinder.ViewHolder<com.yy.hiyo.channel.component.invite.friend.data.i> {

    @NotNull
    public static final C1301a c = null;

    @NotNull
    private final u0 b;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.invite.friend.viewholder.a$a, reason: collision with other inner class name */
    public static final class C1301a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.component.invite.friend.viewholder.a$a$a, reason: collision with other inner class name */
        public static final class C1302a extends BaseItemBinder<com.yy.hiyo.channel.component.invite.friend.data.i, a> {
            C1302a() {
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
            protected a q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                u0 r5 = u0.c(r3, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "inflate(inflater, parent, false)");
                return new a(r5, null);
            }
        }

        private C1301a() {
        }

        public /* synthetic */ C1301a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @NotNull
        public final BaseItemBinder<com.yy.hiyo.channel.component.invite.friend.data.i, a> a() {
            return new C1302a();
        }
    }

    static {
        c = new C1301a(null);
    }

    private a(u0 r2) {
        super(r2.b());
        this.b = r2;
    }

    public /* synthetic */ a(u0 r1, DefaultConstructorMarker r2) {
        this(r1);
    }

    @JvmStatic
    @NotNull
    public static final BaseItemBinder<com.yy.hiyo.channel.component.invite.friend.data.i, a> s() {
        return c.a();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.yy.hiyo.channel.component.invite.friend.data.i r1) {
        t(r1);
    }

    public void t(@NotNull com.yy.hiyo.channel.component.invite.friend.data.i r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.setData(r2);
        this.b.b().showNoData();
    }
}
