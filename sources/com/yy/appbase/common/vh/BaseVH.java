package com.yy.appbase.common.vh;

import android.view.View;
import com.yy.appbase.common.event.CommonEventHandlerProvider;
import com.yy.appbase.common.event.c;
import com.yy.appbase.common.event.d;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import java.util.Map;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public abstract class BaseVH<T> extends BaseItemBinder.ViewHolder<T> implements d {

    @Nullable
    private c b;

    @NotNull
    private final j c;

    public BaseVH(@NotNull View r2, @Nullable c r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2);
        this.b = r3;
        this.c = k.b(new BaseVH$thisEventHandlerProvider$2(this));
    }

    public /* synthetic */ BaseVH(View r1, c r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    @Override // com.yy.appbase.common.event.d
    public boolean interceptEvent(@NotNull com.yy.appbase.common.event.a r1, @Nullable Map<String, ? extends Object> r2) {
        Intrinsics.checkNotNullParameter(r1, "event");
        return false;
    }

    @Nullable
    public final c s() {
        return this.b;
    }

    @Nullable
    protected final com.yy.appbase.common.event.b t() {
        c r0 = this.b;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getEventHandler();
    }

    @NotNull
    protected final CommonEventHandlerProvider u() {
        return (CommonEventHandlerProvider) this.c.getValue();
    }

    public final void v(@Nullable c r1) {
        this.b = r1;
    }
}
