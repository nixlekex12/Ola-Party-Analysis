package com.yy.hiyo.channel.plugins.audiopk.invite.ui.search.viewholder;

import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.ui.adapter.b;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.plugins.audiopk.databinding.n;
import com.yy.hiyo.channel.plugins.audiopk.invite.data.j;
import com.yy.hiyo.channel.plugins.audiopk.invite.ui.l;
import com.yy.hiyo.search.base.d;
import com.yy.weight.extensions.k;
import com.yy.weight.image.RoundImageView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class SearchRoomItemVH extends b<n, j> {

    @NotNull
    public static final a d = null;

    @NotNull
    private final l c;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.audiopk.invite.ui.search.viewholder.SearchRoomItemVH$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements kotlin.jvm.functions.n<LayoutInflater, ViewGroup, Boolean, n> {
        public static final AnonymousClass1 INSTANCE = null;

        static {
            INSTANCE = new AnonymousClass1();
        }

        AnonymousClass1() {
            super(3, n.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/yy/hiyo/channel/plugins/audiopk/databinding/LayoutPkSearchListItemRoomBinding;", 0);
        }

        @NotNull
        public final n invoke(@NotNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
            Intrinsics.checkNotNullParameter(r2, "p0");
            return n.c(r2, r3, r4);
        }

        @Override // kotlin.jvm.functions.n
        public /* bridge */ /* synthetic */ n invoke(LayoutInflater r1, ViewGroup r2, Boolean r3) {
            return invoke(r1, r2, r3.booleanValue());
        }
    }

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.audiopk.invite.ui.search.viewholder.SearchRoomItemVH$a$a, reason: collision with other inner class name */
        public static final class C1544a extends BaseItemBinder<j, SearchRoomItemVH> {
            final /* synthetic */ l b;

            C1544a(l r1) {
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
            protected SearchRoomItemVH q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                return new SearchRoomItemVH(r3, r4, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<j, SearchRoomItemVH> a(@NotNull l r2) {
            Intrinsics.checkNotNullParameter(r2, "listener");
            return new C1544a(r2);
        }
    }

    static {
        d = new a(null);
    }

    public SearchRoomItemVH(@NotNull LayoutInflater r7, @NotNull ViewGroup r8, @NotNull l r9) {
        Intrinsics.checkNotNullParameter(r7, "inflater");
        Intrinsics.checkNotNullParameter(r8, "parent");
        Intrinsics.checkNotNullParameter(r9, "listener");
        super(r7, r8, AnonymousClass1.INSTANCE);
        this.c = r9;
        k.k(s().g, 0, new AnonymousClass2(this), 1, null);
    }

    public static final /* synthetic */ l t(SearchRoomItemVH r0) {
        return r0.c;
    }

    private final void v(int r2, String r3, int r4) {
        YYTextView r0 = s().g;
        r0.setBackgroundResource(r2);
        r0.setText(r3);
        r0.setTextColor(r4);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        u((j) r1);
    }

    public void u(@NotNull j r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        super.setData(r8);
        RoundImageView r0 = s().b;
        StringBuilder r1 = new StringBuilder();
        r1.append(r8.a());
        boolean r3 = true;
        r1.append(x1.t(75, true));
        g.Q(r0, r1.toString());
        s().c.setText(d.f(r8.c(), this.c.a4(), 0, 4, null));
        if (r8.e().length() == 0) goto L7;
        r3 = false;
    L7:
        if (r3 == false) goto L9;
        YYTextView r2 = s().h;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.userVid");
        k.E(r2);
    L10:
        s().f.setText(String.valueOf(r8.d()));
        String r4 = x0.k(R.string.invite);
        Intrinsics.checkNotNullExpressionValue(r4, "getString(R.string.invite)");
        v(R.drawable.shape_bg_ffb717_16dp, r4, -1);
        return;
    L9:
        SpannableStringBuilder r5 = new SpannableStringBuilder().append("ID: ").append(d.f(r8.e(), this.c.a4(), 0, 4, null));
        s().h.setText(r5);
        YYTextView r6 = s().h;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.userVid");
        k.Y(r6);
        goto L10
    }
}
