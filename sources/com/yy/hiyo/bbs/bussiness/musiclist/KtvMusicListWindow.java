package com.yy.hiyo.bbs.bussiness.musiclist;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.appbase.util.x;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import com.yy.hiyo.bbs.bussiness.musiclist.ui.KtvMusicBarrageShowView;
import com.yy.hiyo.bbs.databinding.m3;
import com.yy.hiyo.bbs.databinding.z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class KtvMusicListWindow extends DefaultWindow {

    @NotNull
    private Context a;

    @Nullable
    private g0 b;

    @Nullable
    private com.yy.hiyo.bbs.bussiness.musiclist.a c;

    @NotNull
    private KtvMusicBarrageShowView.b d;
    private View f;
    private me.drakeet.multitype.f g;

    @NotNull
    private final ArrayList<com.yy.hiyo.bbs.bussiness.musiclist.data.c> h;

    @NotNull
    private final m3 i;

    @SourceDebugExtension
    public static final class a extends BaseItemBinder<com.yy.hiyo.bbs.bussiness.musiclist.data.c, com.yy.hiyo.bbs.bussiness.musiclist.ui.e> {
        final /* synthetic */ KtvMusicListWindow b;

        a(KtvMusicListWindow r1) {
            this.b = r1;
        }

        public static /* synthetic */ void q(KtvMusicListWindow r0, com.yy.hiyo.bbs.bussiness.musiclist.data.c r1, View r2) {
            s(r0, r1, r2);
        }

        private static final void s(KtvMusicListWindow r0, com.yy.hiyo.bbs.bussiness.musiclist.data.c r1, View r2) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            Intrinsics.checkNotNullParameter(r1, "$item");
            com.yy.hiyo.bbs.bussiness.musiclist.a r3 = r0.getMUiCallback();
            if (r3 == null) goto L6;
            r3.ed(r1.d());
            return;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            r((com.yy.hiyo.bbs.bussiness.musiclist.ui.e) r1, (com.yy.hiyo.bbs.bussiness.musiclist.data.c) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, com.yy.hiyo.bbs.bussiness.musiclist.data.c r2) {
            r((com.yy.hiyo.bbs.bussiness.musiclist.ui.e) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        protected void r(@NotNull com.yy.hiyo.bbs.bussiness.musiclist.ui.e r8, @NotNull final com.yy.hiyo.bbs.bussiness.musiclist.data.c r9) {
            Intrinsics.checkNotNullParameter(r8, "holder");
            Intrinsics.checkNotNullParameter(r9, "item");
            if (r9.e() != 1) goto L7;
            r8.s().f.setVisibility(8);
            r8.s().c.setVisibility(0);
            RecycleImageView r0 = r8.s().c;
            int r1 = R.drawable.icon_ktv_music_first;
        L5:
            com.yy.base.imageloader.g.P(r0, r1);
        L13:
            r8.s().j.setText(x.b(r9.c(), 15));
            com.yy.base.imageloader.g.R(r8.s().b, r9.a(), R.drawable.icon_avatar_default_female);
            r8.s().h.setText(String.valueOf(r9.b()));
            RecycleImageView r2 = r8.s().k;
            Integer r3 = r9.f();
            int r4 = UserInfoKS.FEMALE;
            if (r3 != null) goto L17;
        L19:
            int r5 = R.drawable.ico_male_bbs;
        L20:
            r2.setImageResource(r5);
            View r6 = r8.itemView;
            final KtvMusicListWindow r7 = this.b;
            r6.setOnClickListener(new g(r7, r9));
            super.l(r8, r9);
            return;
        L17:
            if (r3.intValue() != r4) goto L19;
            r5 = R.drawable.ico_female_bbs;
            goto L20
        L7:
            if (r9.e() != 2) goto L9;
            r8.s().f.setVisibility(8);
            r8.s().c.setVisibility(0);
            r0 = r8.s().c;
            r1 = R.drawable.icon_ktv_music_second;
            goto L5
        L9:
            long r10 = r9.e();
            YYTextView r11 = r8.s().f;
            if (r10 != 3) goto L12;
            r11.setVisibility(8);
            r8.s().c.setVisibility(0);
            r0 = r8.s().c;
            r1 = R.drawable.icon_ktv_music_third;
            goto L5
        L12:
            r11.setVisibility(0);
            r8.s().c.setVisibility(8);
            r8.s().f.setText(String.valueOf(r9.e()));
            goto L13
        }

        @NotNull
        protected com.yy.hiyo.bbs.bussiness.musiclist.ui.e t(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
            Intrinsics.checkNotNullParameter(r5, "inflater");
            Intrinsics.checkNotNullParameter(r6, "parent");
            Context r7 = r6.getContext();
            Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
            LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
            Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
            z r8 = z.c(r2, r6, false);     // Catch: Exception -> L5
        L7:
            Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(parent.co…usicListBinding::inflate)");
            return new com.yy.hiyo.bbs.bussiness.musiclist.ui.e(r8);
        L5:
            e = move-exception;
            com.yy.framework.extension.c.b.a(r7, e);
            LayoutInflater r9 = LayoutInflater.from(r7);
            Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
            r8 = z.c(r9, r6, false);
            goto L7
        }
    }

    public KtvMusicListWindow(@NotNull Context r3, @Nullable g0 r4, @Nullable String r5, @Nullable com.yy.hiyo.bbs.bussiness.musiclist.a r6, @NotNull KtvMusicBarrageShowView.b r7) {
        Intrinsics.checkNotNullParameter(r3, "mContext");
        Intrinsics.checkNotNullParameter(r7, "mBarrageListener");
        super(r3, r4, r5);
        this.a = r3;
        this.b = r4;
        this.c = r6;
        this.d = r7;
        this.h = new ArrayList();
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r9 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");     // Catch: Exception -> L5
        m3 r10 = m3.c(r9);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(WindowKtvMusicListBinding::inflate)");
        this.i = r10;
        initView();
        xc();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r11 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r10 = m3.c(r11);
        goto L7
    }

    private static final void Ac(KtvMusicListWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.bbs.bussiness.musiclist.a r2 = r0.c;
        if (r2 == null) goto L6;
        r2.onBack();
        return;
    }

    private static final void Bc(KtvMusicListWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.bbs.bussiness.musiclist.a r2 = r0.c;
        if (r2 == null) goto L6;
        r2.N2();
        return;
    }

    private final void initView() {
        setBackgroundColor(x0.b(R.color.white));
        YYConstraintLayout r0 = this.i.b();
        Intrinsics.checkNotNullExpressionValue(r0, "windowBinding.root");
        this.f = r0;
        me.drakeet.multitype.f r1 = new me.drakeet.multitype.f();
        this.g = r1;
        r1.w(com.yy.hiyo.bbs.bussiness.musiclist.data.c.class, new a(this));
        this.i.l.setLayoutManager(new LinearLayoutManager(getContext()));
        YYRecyclerView r2 = this.i.l;
        me.drakeet.multitype.f r3 = this.g;
        View r4 = null;
        if (r3 != null) goto L5;
        Intrinsics.x("mAdapter");
        r3 = null;
    L5:
        r2.setAdapter(r3);
        this.i.c.Ac(1);
        this.i.c.setListener(this.d);
        ViewGroup r5 = getBaseLayer();
        View r6 = this.f;
        if (r6 != null) goto L8;
        Intrinsics.x("mRootView");
    L9:
        r5.addView(r4);
        return;
    L8:
        r4 = r6;
        goto L9
    }

    public static /* synthetic */ void uc(KtvMusicListWindow r0, View r1) {
        Ac(r0, r1);
    }

    public static /* synthetic */ void wc(KtvMusicListWindow r0, View r1) {
        Bc(r0, r1);
    }

    private final void xc() {
        this.i.g.setOnClickListener(new e(this));
        this.i.f.setOnClickListener(new f(this));
    }

    public final void Cc(@NotNull List<com.yy.hiyo.bbs.bussiness.musiclist.data.a> r4, @NotNull List<com.yy.hiyo.bbs.bussiness.musiclist.data.c> r5) {
        Intrinsics.checkNotNullParameter(r4, "barrageList");
        Intrinsics.checkNotNullParameter(r5, "musicList");
        this.h.clear();
        this.h.addAll(r5);
        me.drakeet.multitype.f r6 = this.g;
        me.drakeet.multitype.f r0 = null;
        if (r6 != null) goto L5;
        Intrinsics.x("mAdapter");
        r6 = null;
    L5:
        r6.y(this.h);
        me.drakeet.multitype.f r7 = this.g;
        if (r7 != null) goto L8;
        Intrinsics.x("mAdapter");
    L9:
        r0.notifyDataSetChanged();
        Iterator<T> r8 = r4.iterator();
    L11:
        if (r8.hasNext() == false) goto L13;
        this.i.c.lc((com.yy.hiyo.bbs.bussiness.musiclist.data.a) r8.next());
        goto L11
    L13:
        this.i.c.Ic();
        return;
    L8:
        r0 = r7;
        goto L9
    }

    public final void Ec(@NotNull com.yy.hiyo.bbs.bussiness.musiclist.data.b r3) {
        Intrinsics.checkNotNullParameter(r3, "ktvMusicData");
        this.i.i.setText(r3.e());
        if (CommonExtensionsKt.k(r3.c()) == false) goto L5;
        this.i.h.setText(r3.c());
    L5:
        com.yy.base.imageloader.g.R(this.i.d, r3.a(), R.drawable.icon_default_photo);
    }

    @NotNull
    public final KtvMusicBarrageShowView.b getMBarrageListener() {
        return this.d;
    }

    @Nullable
    public final g0 getMCallback() {
        return this.b;
    }

    @NotNull
    public final Context getMContext() {
        return this.a;
    }

    @Nullable
    public final com.yy.hiyo.bbs.bussiness.musiclist.a getMUiCallback() {
        return this.c;
    }

    public final void setMBarrageListener(@NotNull KtvMusicBarrageShowView.b r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.d = r2;
    }

    public final void setMCallback(@Nullable g0 r1) {
        this.b = r1;
    }

    public final void setMContext(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }

    public final void setMUiCallback(@Nullable com.yy.hiyo.bbs.bussiness.musiclist.a r1) {
        this.c = r1;
    }
}
