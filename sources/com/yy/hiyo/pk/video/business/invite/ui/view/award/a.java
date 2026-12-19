package com.yy.hiyo.pk.video.business.invite.ui.view.award;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.hiyo.channel.base.alphaplayer.CommonEffectsPlayer;
import com.yy.hiyo.pk.video.data.entity.k;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import me.drakeet.multitype.f;
import net.ihago.money.api.pksys.StageLv;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class a extends YYRecyclerView {

    @NotNull
    private final com.yy.hiyo.pk.video.business.invite.vh.a f;

    @NotNull
    private final String g;

    @NotNull
    private final f h;

    @NotNull
    private final List<k> i;

    @JvmOverloads
    public a(@NotNull Context r3, @NotNull com.yy.hiyo.pk.video.business.invite.vh.a r4, @NotNull List<WeakReference<CommonEffectsPlayer>> r5, @Nullable AttributeSet r6) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "listener");
        Intrinsics.checkNotNullParameter(r5, "cacheViews");
        super(r3, r6);
        this.f = r4;
        this.g = "PkAwardItemPage";
        f r7 = new f();
        this.h = r7;
        ArrayList r0 = new ArrayList();
        this.i = r0;
        setFromSource("VideoPkAwardPage");
        setLayoutManager(new LinearLayoutManager(r3));
        r7.w(k.class, com.yy.hiyo.pk.video.business.invite.vh.c.g.a(r4, r5));
        r7.y(r0);
        setAdapter(r7);
    }

    public /* synthetic */ a(Context r1, com.yy.hiyo.pk.video.business.invite.vh.a r2, List r3, AttributeSet r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 8) == 0) goto L5;
        r4 = null;
    L5:
        this(r1, r2, r3, r4);
    }

    private final void setCurrentStageLvPosition(long r11) {
        StageLv r0 = this.f.a();
        Long r1 = null;
        if (r0 == null) goto L5;
        Long r2 = r0.stage;
    L6:
        long r3 = -1;
        if (r2 != null) goto L9;
        long r4 = -1;
    L10:
        StageLv r5 = this.f.a();
        if (r5 == null) goto L13;
        r1 = r5.lv;
    L13:
        if (r1 == null) goto L17;
        r3 = r1.longValue();
    L17:
        if (r4 == r11) goto L19;
        return;
    L19:
        Iterator<T> r12 = this.i.iterator();
        int r6 = 0;
    L21:
        if (r12.hasNext() == false) goto L31;
        Object r7 = r12.next();
        int r8 = r6 + 1;
        if (r6 >= 0) goto L25;
        r.v();
    L25:
        k r9 = (k) r7;
        if (r9.e() != r4) goto L30;
        if (r9.c() != r3) goto L30;
        scrollToPosition(r6);
        m.l(this.g, "setCurrentStageLvPosition: " + r6, new Object[0]);
    L30:
        r6 = r8;
        goto L21
    L31:
        return;
    L9:
        r4 = r2.longValue();
        goto L10
    L5:
        r2 = null;
        goto L6
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void b(long r2, @NotNull List<k> r4) {
        Intrinsics.checkNotNullParameter(r4, "list");
        this.i.clear();
        this.i.addAll(r4);
        this.h.notifyDataSetChanged();
        setCurrentStageLvPosition(r2);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRecyclerView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }
}
