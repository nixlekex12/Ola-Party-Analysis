package com.yy.hiyo.channel.component.play.game.selector;

import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.module.f;
import com.yy.hiyo.game.base.bean.GameInfo;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class PluginSelectorPresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> {

    @NotNull
    public static final a i = null;

    @NotNull
    private final Set<f> h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        i = new a(null);
    }

    public PluginSelectorPresenter() {
        this.h = new LinkedHashSet();
    }

    public final void jf(@NotNull f r2) {
        Intrinsics.checkNotNullParameter(r2, "selector");
        this.h.add(r2);
    }

    public final void kf(@NotNull GameInfo r4, @NotNull Function1<? super Boolean, Unit> r5) {
        Intrinsics.checkNotNullParameter(r4, "gameInfo");
        Intrinsics.checkNotNullParameter(r5, "callback");
        Iterator<T> r0 = this.h.iterator();
    L4:
        if (r0.hasNext() == false) goto L12;
        f r1 = (f) r0.next();
        if (r1.a(r4) == false) goto L4;
        r1.b(this, r4, r5);
        return;
    }
}
