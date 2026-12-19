package com.yy.hiyo.ktvtool.panel.view.quality;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.data.g;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.cbase.e;
import com.yy.hiyo.ktvtool.base.bean.d;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.d0;
import me.drakeet.multitype.f;
import net.ihago.ktv.srv.popularity.PopLevelAwardConfig;
import net.ihago.ktv.srv.popularity.ToneQuality;
import net.ihago.ktv.srv.popularity.ToneQualityConf;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class c extends com.yy.framework.core.ui.dialog.frame.YYDialog.b {

    @NotNull
    private final YYTextView a;

    @NotNull
    private f b;

    @NotNull
    private final YYRecyclerView c;

    @NotNull
    private final List<g> d;

    @Nullable
    private g f;

    @Nullable
    private a g;

    public interface a {
        void a(@NotNull g r1);
    }

    public static final class b extends BaseItemBinder<g, com.yy.hiyo.ktvtool.panel.view.quality.b> {
        final /* synthetic */ c b;

        b(c r1) {
            this.b = r1;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            q((com.yy.hiyo.ktvtool.panel.view.quality.b) r1, (g) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return r(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, g r2) {
            q((com.yy.hiyo.ktvtool.panel.view.quality.b) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return r(r1, r2);
        }

        protected void q(@NotNull com.yy.hiyo.ktvtool.panel.view.quality.b r2, @NotNull g r3) {
            Intrinsics.checkNotNullParameter(r2, "holder");
            Intrinsics.checkNotNullParameter(r3, "item");
            super.l(r2, r3);
            r2.y(c.p(this.b));
        }

        @NotNull
        protected com.yy.hiyo.ktvtool.panel.view.quality.b r(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = k(r3, r4, R.layout.layout_ktv_quality_list_item);
            Intrinsics.checkNotNullExpressionValue(r5, "createItemView(inflater,…ut_ktv_quality_list_item)");
            return new com.yy.hiyo.ktvtool.panel.view.quality.b(r5);
        }
    }

    public c(@NotNull Context r3, @NotNull d r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "listInfo");
        super(r3, R.style.normal_yydialog);
        this.b = new f();
        this.d = new ArrayList();
        WindowManager.LayoutParams r1 = null;
        setContentView(View.inflate(r3, R.layout.layout_ktv_quality_list_panel, null));
        Window r5 = getWindow();
        if (r5 == null) goto L5;
        r1 = r5.getAttributes();
    L5:
        if (r1 == null) goto L7;
        r1.gravity = 80;
        r1.width = -1;
        r1.height = w0.d(338.0f);
        r1.dimAmount = 0.6f;
    L7:
        if (r5 == null) goto L9;
        r5.setAttributes(r1);
        r5.getDecorView().setPadding(0, 0, 0, 0);
        r5.setWindowAnimations(R.style.bottom_dialog_anim);
    L9:
        View r6 = findViewById(R.id.tv_level);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.tv_level)");
        this.a = (YYTextView) r6;
        View r7 = findViewById(R.id.ktv_quality_recycle);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.ktv_quality_recycle)");
        this.c = (YYRecyclerView) r7;
        r();
        PopLevelAwardConfig r8 = r4.a();
        if (r8 == null) goto L13;
        s(r8);
        return;
    }

    public static final /* synthetic */ a p(c r0) {
        return r0.g;
    }

    private final void r() {
        this.b.y(this.d);
        this.b.w(g.class, new b(this));
        LinearLayoutManager r0 = new LinearLayoutManager(getContext(), 1, false);
        this.c.setLayoutManager(r0);
        this.c.setAdapter(this.b);
    }

    private final void s(PopLevelAwardConfig r8) {
        this.d.clear();
        ArrayList r0 = new ArrayList();
        List<ToneQualityConf> r1 = r8.tone_quality_list;
        Intrinsics.checkNotNullExpressionValue(r1, "stageConfig.tone_quality_list");
        Iterator<T> r2 = r1.iterator();
    L4:
        if (r2.hasNext() == false) goto L9;
        ToneQualityConf r3 = (ToneQualityConf) r2.next();
        int r4 = e.b.getInt("key_ktv_show_select_quality_config", ToneQuality.TONE_QUALITY_NONE.ordinal());
        g r5 = g.a(r3);
        if (r4 != r3.level.ordinal()) goto L8;
        r5.a = true;
    L8:
        Intrinsics.checkNotNullExpressionValue(r5, "item");
        r0.add(r5);
        goto L4
    L9:
        this.d.addAll(r0);
        this.b.notifyDataSetChanged();
        YYTextView r6 = this.a;
        d0 r7 = d0.a;
        String r9 = x0.k(R.string.user_quality_level_lv_prefix);
        Intrinsics.checkNotNullExpressionValue(r9, "getString(R.string.user_quality_level_lv_prefix)");
        String r10 = String.format(r9, Arrays.copyOf(new Object[]{r8.level}, 1));
        Intrinsics.checkNotNullExpressionValue(r10, "format(format, *args)");
        r6.setText(r10);
    }

    public final void v(@Nullable g r3) {
        if (Intrinsics.c(this.f, r3) == true) goto L15;
        g r0 = this.f;
        if (r0 == null) goto L16;
        if (r0 == null) goto L10;
        r0.a = false;
    L10:
        List<g> r1 = this.d;
        Intrinsics.e(r0);
        int r2 = r1.indexOf(r0);
        if (r2 < 0) goto L13;
        this.b.notifyItemChanged(r2);
    L13:
        this.f = r3;
        return;
    L16:
        return;
    }

    public final void z(@NotNull a r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.g = r2;
    }
}
