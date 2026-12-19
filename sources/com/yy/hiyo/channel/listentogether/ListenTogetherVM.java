package com.yy.hiyo.channel.listentogether;

import androidx.lifecycle.d0;
import androidx.lifecycle.t;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.l;
import java.util.List;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import net.ihago.room.api.rrec.SongChannel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class ListenTogetherVM extends d0 {

    @NotNull
    public static final a c = null;

    @NotNull
    private final j a;

    @NotNull
    private final t<ListenTogetherWindow.b> b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements l.g {
        final /* synthetic */ ListenTogetherVM a;

        b(ListenTogetherVM r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.l.g
        public void onFail(int r3, @Nullable String r4) {
            m.l("ListenTogetherVM", "requestGroup error. code:" + r3 + "  msg:" + r4, new Object[0]);
            this.a.Ye().n(ListenTogetherWindow.b.c.a);
        }

        @Override // com.yy.hiyo.channel.base.l.g
        public void onSuccess(@Nullable List<SongChannel> r5) {
            boolean r1 = false;
            m.l("ListenTogetherVM", "data: " + r5, new Object[0]);
            if (r5 != null) goto L5;
        L7:
            if (r1 == false) goto L9;
            this.a.Ye().n(new ListenTogetherWindow.b.a(r5));
            return;
        L9:
            this.a.Ye().n(ListenTogetherWindow.b.C1393b.a);
            return;
        L5:
            if ((!r5.isEmpty()) != true) goto L7;
            r1 = true;
            goto L7
        }
    }

    static {
        c = new a(null);
    }

    public ListenTogetherVM() {
        this.a = k.b(ListenTogetherVM$channelService$2.INSTANCE);
        this.b = new t();
        Ze();
    }

    private final l Xe() {
        Object r0 = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-channelService>(...)");
        return (l) r0;
    }

    @NotNull
    public final t<ListenTogetherWindow.b> Ye() {
        return this.b;
    }

    public final void Ze() {
        ListenTogetherWindow.b r0 = this.b.f();
        ListenTogetherWindow.b.d r1 = ListenTogetherWindow.b.d.a;
        if (Intrinsics.c(r0, r1) == false) goto L5;
        return;
    L5:
        this.b.q(r1);
        Xe().Sy(0, new b(this));
    }
}
