package com.yy.hiyo.share.hagoshare.selectpage.friendlist.ui.viewholder;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.hiyo.share.databinding.e;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class a extends BaseItemBinder.ViewHolder<String> {

    @NotNull
    public static final C2330a c = null;

    @NotNull
    private final e b;

    /* JADX INFO: renamed from: com.yy.hiyo.share.hagoshare.selectpage.friendlist.ui.viewholder.a$a, reason: collision with other inner class name */
    public static final class C2330a {

        /* JADX INFO: renamed from: com.yy.hiyo.share.hagoshare.selectpage.friendlist.ui.viewholder.a$a$a, reason: collision with other inner class name */
        public static final class C2331a extends BaseItemBinder<String, a> {
            C2331a() {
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
            protected a q(@NotNull LayoutInflater r2, @NotNull ViewGroup r3) {
                Intrinsics.checkNotNullParameter(r2, "inflater");
                Intrinsics.checkNotNullParameter(r3, "parent");
                e r4 = e.c(r2, r3, false);
                Intrinsics.checkNotNullExpressionValue(r4, "inflate(inflater, parent, false)");
                return new a(r4);
            }
        }

        private C2330a() {
        }

        public /* synthetic */ C2330a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<String, a> a() {
            return new C2331a();
        }
    }

    static {
        c = new C2330a(null);
    }

    public a(@NotNull e r2) {
        Intrinsics.checkNotNullParameter(r2, "binding");
        super(r2.b());
        this.b = r2;
    }

    public void s(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.setData(r2);
        this.b.b.setText(r2);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(String r1) {
        s(r1);
    }
}
