package com.yy.hiyo.bbs.bussiness.discovery.holder;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.hiyo.bbs.f1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class k {

    @NotNull
    public static final k a = null;

    /* JADX INFO: Add missing generic type declarations: [U] */
    public static final class a<U> extends BaseItemBinder<U, BaseDiscoverHolder<U>> {
        final /* synthetic */ Class<U> b;
        final /* synthetic */ int c;

        a(Class<U> r1, int r2) {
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
        protected BaseDiscoverHolder<U> q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            boolean r5 = f1.a();
            Class<U> r0 = this.b;
            if (Intrinsics.c(r0, com.yy.hiyo.bbs.bussiness.discovery.bean.b.class) == false) goto L8;
            if (r5 == false) goto L49;
            return new DiscoverNewBBSUserHolder(r4, this.c);
        L49:
            return new DiscoverBBSUserHolder(r4, this.c);
        L8:
            if (Intrinsics.c(r0, com.yy.hiyo.bbs.bussiness.discovery.bean.e.class) == false) goto L13;
            if (r5 == false) goto L51;
            return new DiscoverNewGameUserHolder(r4, this.c);
        L51:
            return new DiscoverGameUserHolder(r4, this.c);
        L13:
            if (Intrinsics.c(r0, com.yy.hiyo.bbs.bussiness.discovery.bean.i.class) == false) goto L16;
            return new DiscoverMedalUserHolder(r4, this.c);
        L16:
            if (Intrinsics.c(r0, com.yy.hiyo.bbs.bussiness.discovery.bean.c.class) == false) goto L21;
            if (r5 == false) goto L54;
            return new DiscoverNewPartyUserHolder(r4, this.c);
        L54:
            return new DiscoverChannelUserHolderV2(r4, this.c);
        L21:
            if (Intrinsics.c(r0, com.yy.hiyo.bbs.bussiness.discovery.bean.k.class) == false) goto L26;
            if (r5 == false) goto L56;
            return new DiscoverNewLiveUserHolder(r4, this.c);
        L56:
            return new DiscoverRadioUserHolder(r4, this.c);
        L26:
            if (Intrinsics.c(r0, com.yy.hiyo.bbs.bussiness.discovery.bean.h.class) == false) goto L29;
            return new DiscoverNewKaiheiUserHolder(r4, this.c);
        L29:
            if (Intrinsics.c(r0, com.yy.hiyo.bbs.bussiness.discovery.bean.n.class) == false) goto L34;
            if (r5 == false) goto L59;
            return new i(r4, this.c);
        L59:
            return new j(r4, this.c);
        L34:
            if (Intrinsics.c(r0, com.yy.hiyo.bbs.bussiness.discovery.bean.f.class) == false) goto L37;
            return new DiscoverGroupUserHolder(r4, this.c);
        L37:
            if (Intrinsics.c(r0, com.yy.hiyo.bbs.bussiness.discovery.bean.j.class) == false) goto L40;
            return new DiscoverPartyGroupUserHolder(r4, this.c);
        L40:
            if (Intrinsics.c(r0, com.yy.hiyo.bbs.bussiness.discovery.bean.o.class) == false) goto L43;
            return new DiscoverVoiceCallGroupUserHolder(r4, this.c);
        L43:
            if (Intrinsics.c(r0, com.yy.hiyo.bbs.bussiness.discovery.bean.a.class) == false) goto L47;
            return new DiscoverActivityGroupUserHolder(r4, this.c);
        L47:
            throw new IllegalArgumentException("Not Support Class Type " + this.b);
        }
    }

    static {
        a = new k();
    }

    private k() {
    }

    private final <U extends com.yy.hiyo.bbs.base.bean.c> BaseItemBinder<U, BaseDiscoverHolder<U>> a(Class<U> r2, int r3) {
        return new a(r2, r3);
    }

    public final <U extends com.yy.hiyo.bbs.base.bean.c> void b(int r2, @NotNull me.drakeet.multitype.f r3, @NotNull Class<U> r4) {
        Intrinsics.checkNotNullParameter(r3, "adapter");
        Intrinsics.checkNotNullParameter(r4, "clazz");
        r3.w(r4, a(r4, r2));
    }
}
