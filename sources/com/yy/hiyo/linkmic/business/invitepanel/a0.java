package com.yy.hiyo.linkmic.business.invitepanel;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LiveData;
import com.yy.hiyo.mvp.base.PageMvpContext;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class a0 {

    @NotNull
    private final Map<String, LinkMicInviteTab> a;

    public static final class a implements com.yy.appbase.callback.e {
        final /* synthetic */ a0 a;
        final /* synthetic */ String b;
        final /* synthetic */ Context c;
        final /* synthetic */ c d;
        final /* synthetic */ PageMvpContext e;
        final /* synthetic */ List<com.yy.hiyo.linkmic.data.entity.f> f;
        final /* synthetic */ LiveData<com.yy.hiyo.linkmic.data.entity.e> g;

        a(a0 r1, String r2, Context r3, c r4, PageMvpContext r5, List<com.yy.hiyo.linkmic.data.entity.f> r6, LiveData<com.yy.hiyo.linkmic.data.entity.e> r7) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
            this.f = r6;
            this.g = r7;
        }

        @Override // com.yy.appbase.callback.e
        @NotNull
        public View a(@NotNull ViewGroup r8, int r9) {
            Intrinsics.checkNotNullParameter(r8, "container");
            com.yy.base.logger.m.l("FTLinkMic.LinkMicTabHelper", "preViewlList size = " + this.a.c().size(), new Object[0]);
            if (this.a.c().containsKey(this.b) == false) goto L6;
            LinkMicInviteTab r10 = this.a.c().get(this.b);
            Intrinsics.e(r10);
            return r10;
        L6:
            LinkMicInviteTab r11 = new LinkMicInviteTab(this.c, this.d, this.e, this.b, this.f, this.g);
            this.a.c().put(this.b, r11);
            return r11;
        }
    }

    public a0() {
        this.a = new LinkedHashMap();
    }

    @NotNull
    public final com.yy.appbase.data.o a(@NotNull Context r11, @NotNull String r12, @NotNull String r13, @NotNull c r14, @NotNull PageMvpContext r15, @NotNull List<com.yy.hiyo.linkmic.data.entity.f> r16, @NotNull LiveData<com.yy.hiyo.linkmic.data.entity.e> r17) {
        Intrinsics.checkNotNullParameter(r11, "context");
        Intrinsics.checkNotNullParameter(r12, "type");
        Intrinsics.checkNotNullParameter(r13, "tittle");
        Intrinsics.checkNotNullParameter(r14, "uiCallback");
        Intrinsics.checkNotNullParameter(r15, "lifeContext");
        Intrinsics.checkNotNullParameter(r16, "list");
        Intrinsics.checkNotNullParameter(r17, "linkMicStatus");
        return new com.yy.appbase.data.o.a().c(r13).b(r12).d(new a(this, r12, r11, r14, r15, r16, r17)).a();
    }

    public final void b() {
        this.a.clear();
    }

    @NotNull
    public final Map<String, LinkMicInviteTab> c() {
        return this.a;
    }
}
