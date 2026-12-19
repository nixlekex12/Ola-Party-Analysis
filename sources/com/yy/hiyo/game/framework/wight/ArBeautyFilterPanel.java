package com.yy.hiyo.game.framework.wight;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.widget.status.LoadingStatusLayout;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.sticker.StickerData;
import com.yy.hiyo.videorecord.t;
import java.util.ArrayList;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class ArBeautyFilterPanel extends YYFrameLayout {

    @NotNull
    public static final b k = null;

    @NotNull
    private final t a;

    @Nullable
    private l b;

    @Nullable
    private DefaultWindow c;

    @NotNull
    private ArrayList<StickerData> d;

    @Nullable
    private BaseQuickAdapter<StickerData, BaseViewHolder> f;

    @Nullable
    private Integer g;

    @Nullable
    private Integer h;

    @NotNull
    private final j i;

    @NotNull
    private final com.yy.hiyo.game.framework.databinding.c j;

    public static final class a implements BaseQuickAdapter.OnItemClickListener {
        final /* synthetic */ ArBeautyFilterPanel a;

        /* JADX INFO: renamed from: com.yy.hiyo.game.framework.wight.ArBeautyFilterPanel$a$a, reason: collision with other inner class name */
        public static final class C1866a implements com.yy.hiyo.sticker.d {
            final /* synthetic */ ArBeautyFilterPanel a;

            /* JADX INFO: renamed from: com.yy.hiyo.game.framework.wight.ArBeautyFilterPanel$a$a$a, reason: collision with other inner class name */
            public static final class C1867a implements t.b {
                final /* synthetic */ ArBeautyFilterPanel a;

                C1867a(ArBeautyFilterPanel r1) {
                    this.a = r1;
                }

                @Override // com.yy.hiyo.videorecord.t.b
                public void a(int r3) {
                    m.d("ArBeautyFilterPanel", String.valueOf(r3), new Object[0]);
                }

                @Override // com.yy.hiyo.videorecord.t.b
                public void onSuccess(int r2) {
                    ArBeautyFilterPanel.uc(this.a, Integer.valueOf(r2));
                }
            }

            C1866a(ArBeautyFilterPanel r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.sticker.d
            public void a() {
            }

            @Override // com.yy.hiyo.sticker.d
            public void success(@NotNull String r4) {
                Intrinsics.checkNotNullParameter(r4, "path");
                this.a.getRecord().qG(r4, new C1867a(this.a));
            }
        }

        a(ArBeautyFilterPanel r1) {
            this.a = r1;
        }

        @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(@Nullable BaseQuickAdapter<?, ?> r2, @Nullable View r3, int r4) {
            if (((StickerData) ArBeautyFilterPanel.mc(this.a).get(r4)).getIsChecked() != null) goto L5;
        L6:
            ((StickerData) ArBeautyFilterPanel.mc(this.a).get(r4)).setIsChecked(Boolean.TRUE);
            BaseQuickAdapter r5 = ArBeautyFilterPanel.lc(this.a);
            if (r5 == null) goto L10;
            r5.notifyItemChanged(r4);
        L10:
            if (ArBeautyFilterPanel.qc(this.a) == null) goto L14;
            ArrayList r6 = ArBeautyFilterPanel.mc(this.a);
            Integer r7 = ArBeautyFilterPanel.qc(this.a);
            Intrinsics.e(r7);
            ((StickerData) r6.get(r7.intValue())).setIsChecked(Boolean.FALSE);
            BaseQuickAdapter r8 = ArBeautyFilterPanel.lc(this.a);
            if (r8 == null) goto L14;
            Integer r9 = ArBeautyFilterPanel.qc(this.a);
            Intrinsics.e(r9);
            r8.notifyItemChanged(r9.intValue());
        L14:
            this.a.xc();
            ArBeautyFilterPanel.wc(this.a, Integer.valueOf(r4));
            if (r4 != 0) goto L17;
            return;
        L17:
            ((com.yy.hiyo.sticker.a) ServiceManagerProxy.c().U(com.yy.hiyo.sticker.a.class)).gq(((StickerData) ArBeautyFilterPanel.mc(this.a).get(r4)).getId(), new C1866a(this.a));
            return;
        L5:
            if (((StickerData) ArBeautyFilterPanel.mc(this.a).get(r4)).getIsChecked().booleanValue() == false) goto L6;
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class c implements com.yy.hiyo.sticker.c {
        final /* synthetic */ ArBeautyFilterPanel a;

        c(ArBeautyFilterPanel r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.sticker.c
        public void a(int r3) {
            ArBeautyFilterPanel.pc(this.a).setVisibility(8);
            ArBeautyFilterPanel.jc(this.a).b.b().setVisibility(0);
            m.d("ArBeautyFilterPanel", String.valueOf(r3), new Object[0]);
        }

        @Override // com.yy.hiyo.sticker.c
        public void b(@NotNull List<StickerData> r3) {
            Intrinsics.checkNotNullParameter(r3, "dataList");
            ArBeautyFilterPanel.pc(this.a).setVisibility(8);
            ArBeautyFilterPanel.mc(this.a).clear();
            ArBeautyFilterPanel.mc(this.a).add(new StickerData());
            ArBeautyFilterPanel.mc(this.a).addAll(r3);
            BaseQuickAdapter r4 = ArBeautyFilterPanel.lc(this.a);
            if (r4 == null) goto L6;
            r4.notifyDataSetChanged();
            return;
        }
    }

    static {
        k = new b(null);
    }

    public ArBeautyFilterPanel(@NotNull final Context r5, @NotNull t r6) {
        Intrinsics.checkNotNullParameter(r5, "mContext");
        Intrinsics.checkNotNullParameter(r6, "record");
        super(r5);
        this.a = r6;
        this.d = new ArrayList();
        this.i = k.b(new ArBeautyFilterPanel$mLoadingStatusLayout$2(r5));
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.game.framework.databinding.c r8 = com.yy.hiyo.game.framework.databinding.c.c(r2, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Gam…ycleviewBinding::inflate)");
        this.j = r8;
        r8.c.setLayoutManager(new LinearLayoutManager(r5, 0, false));
        addView(getMLoadingStatusLayout());
        final int r9 = R.layout.item_game_beautyfilter;
        final ArrayList<StickerData> r0 = this.d;
        BaseQuickAdapter<StickerData, BaseViewHolder> r1 = new AnonymousClass1(r9, r0);
        this.f = r1;
        r1.setOnItemClickListener(new a(this));
        r8.c.setAdapter(this.f);
        r8.b.b().setOnClickListener(new com.yy.hiyo.game.framework.wight.a(this));
        Ac();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r10 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r8 = com.yy.hiyo.game.framework.databinding.c.c(r10, this, true);
        goto L7
    }

    private final void Ac() {
        getMLoadingStatusLayout().setVisibility(0);
        this.j.b.b().setVisibility(8);
        ((com.yy.hiyo.sticker.a) ServiceManagerProxy.c().U(com.yy.hiyo.sticker.a.class)).v6(new c(this));
    }

    public static /* synthetic */ void gc(ArBeautyFilterPanel r0, View r1) {
        hc(r0, r1);
    }

    private final LoadingStatusLayout getMLoadingStatusLayout() {
        return (LoadingStatusLayout) this.i.getValue();
    }

    private static final void hc(ArBeautyFilterPanel r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.Ac();
    }

    public static final /* synthetic */ com.yy.hiyo.game.framework.databinding.c jc(ArBeautyFilterPanel r0) {
        return r0.j;
    }

    public static final /* synthetic */ BaseQuickAdapter lc(ArBeautyFilterPanel r0) {
        return r0.f;
    }

    public static final /* synthetic */ ArrayList mc(ArBeautyFilterPanel r0) {
        return r0.d;
    }

    public static final /* synthetic */ LoadingStatusLayout pc(ArBeautyFilterPanel r0) {
        return r0.getMLoadingStatusLayout();
    }

    public static final /* synthetic */ Integer qc(ArBeautyFilterPanel r0) {
        return r0.g;
    }

    public static final /* synthetic */ void uc(ArBeautyFilterPanel r0, Integer r1) {
        r0.h = r1;
    }

    public static final /* synthetic */ void wc(ArBeautyFilterPanel r0, Integer r1) {
        r0.g = r1;
    }

    public final void Bc() {
        Integer r0 = this.g;
        if (r0 == null) goto L7;
        ArrayList<StickerData> r1 = this.d;
        Intrinsics.e(r0);
        r1.get(r0.intValue()).setIsChecked(Boolean.FALSE);
        BaseQuickAdapter<StickerData, BaseViewHolder> r2 = this.f;
        if (r2 == null) goto L7;
        r2.notifyDataSetChanged();
    L7:
        xc();
    }

    public final void Cc(@Nullable DefaultWindow r4) {
        this.c = r4;
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, -2);
        r0.addRule(12);
        if (this.b != null) goto L5;
        l r1 = new l(getContext());
        this.b = r1;
        Intrinsics.e(r1);
        l r2 = this.b;
        Intrinsics.e(r2);
        r1.setShowAnim(r2.createBottomShowAnimation());
        l r3 = this.b;
        Intrinsics.e(r3);
        l r5 = this.b;
        Intrinsics.e(r5);
        r3.setHideAnim(r5.createBottomHideAnimation());
    L5:
        l r6 = this.b;
        Intrinsics.e(r6);
        r6.setContent(this, r0);
        if (r4 == null) goto L11;
        e0 r7 = r4.getPanelLayer();
        if (r7 == null) goto L12;
        r7.xc(this.b, true);
        return;
    L12:
        return;
    }

    @NotNull
    public final t getRecord() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void t(@Nullable DefaultWindow r3) {
        if (this.b == null) goto L10;
        if (r3 == null) goto L8;
        e0 r4 = r3.getPanelLayer();
        if (r4 == null) goto L8;
        r4.jc(this.b, true);
    L8:
        this.b = null;
        return;
    }

    public final void xc() {
        Integer r0 = this.h;
        if (r0 == null) goto L6;
        t r1 = this.a;
        Intrinsics.e(r0);
        r1.qn(r0.intValue());
        this.h = null;
        return;
    }
}
