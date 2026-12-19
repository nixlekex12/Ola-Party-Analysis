package com.yy.hiyo.search.ui.page;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.hiyo.newchannellist.TabType;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import me.drakeet.multitype.f;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class c extends YYConstraintLayout {

    @NotNull
    private final List<Object> d;

    @NotNull
    private final f f;

    @NotNull
    private final com.yy.hiyo.search.databinding.e g;

    public c(@NotNull Context r5) {
        Intrinsics.checkNotNullParameter(r5, "context");
        super(r5);
        ArrayList r2 = new ArrayList();
        this.d = r2;
        this.f = new f(r2);
        Context r3 = getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "context");
        LayoutInflater r1 = LayoutInflater.from(r3);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.search.databinding.e r0 = com.yy.hiyo.search.databinding.e.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r0, "bindingInflate(this, Lay…oiceRoomBinding::inflate)");
        this.g = r0;
        r0.c.setLayoutManager(new LinearLayoutManager(r5, 0, false));
        r0.c.addItemDecoration(new e());
        this.f.w(com.yy.hiyo.search.base.data.bean.b.class, com.yy.hiyo.search.ui.viewholder.d.f.a());
        this.f.w(com.yy.hiyo.search.base.data.bean.a.class, com.yy.hiyo.search.ui.viewholder.f.d.a());
        r0.c.setAdapter(this.f);
        r0.b.setOnClickListener(new b());
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r3, e);
        LayoutInflater r4 = LayoutInflater.from(r3);
        Intrinsics.checkNotNullExpressionValue(r4, "from(context)");
        r0 = com.yy.hiyo.search.databinding.e.b(r4, this);
        goto L7
    }

    public static /* synthetic */ void r3(View r0) {
        s3(r0);
    }

    private static final void s3(View r3) {
        com.yy.hiyo.newhome.v5.d.a.b((com.yy.hiyo.newhome.v5.d) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.d.class), TabType.HOT, null, 2, null);
        com.yy.hiyo.channel.base.hiido.a.a.k("6");
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setData(@NotNull List<Object> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        this.d.clear();
        this.d.addAll(r2);
        this.f.notifyDataSetChanged();
    }
}
