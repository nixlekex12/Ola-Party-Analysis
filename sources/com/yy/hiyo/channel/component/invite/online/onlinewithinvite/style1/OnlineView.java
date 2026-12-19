package com.yy.hiyo.channel.component.invite.online.onlinewithinvite.style1;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.component.invite.online.data.h;
import com.yy.hiyo.channel.databinding.a4;
import com.yy.weight.extensions.k;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class OnlineView extends YYConstraintLayout implements View.OnClickListener {

    @NotNull
    public static final a l = null;

    @NotNull
    private final a4 d;

    @Nullable
    private b f;

    @Nullable
    private com.yy.hiyo.channel.component.invite.online.onlinewithinvite.style1.b g;

    @NotNull
    private final ArrayList<com.yy.hiyo.channel.component.invite.base.b> h;

    @NotNull
    private final ArrayList<com.yy.hiyo.channel.component.invite.base.b> i;
    private int j;

    @NotNull
    private final d k;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface b {
        void a();

        void b();

        void c(long r1);
    }

    static {
        l = new a(null);
    }

    public OnlineView(@NotNull Context r4, @NotNull AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "attrs");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        a4 r8 = a4.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…tyOnlineBinding::inflate)");
        this.d = r8;
        this.h = new ArrayList();
        this.i = new ArrayList();
        this.k = new d(this);
        w3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = a4.b(r9, this);
        goto L7
    }

    public OnlineView(@NotNull Context r4, @NotNull AttributeSet r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "attrs");
        super(r4, r5, r6);
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        LayoutInflater r8 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");     // Catch: Exception -> L5
        a4 r9 = a4.b(r8, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(this, Lay…tyOnlineBinding::inflate)");
        this.d = r9;
        this.h = new ArrayList();
        this.i = new ArrayList();
        this.k = new d(this);
        w3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r10 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r9 = a4.b(r10, this);
        goto L7
    }

    private final com.yy.hiyo.channel.component.invite.base.b getRandomIndex() {
        if (this.h.isEmpty() == false) goto L6;
        return null;
    L6:
        if (this.h.size() >= 4) goto L8;
    L16:
        Object r0 = this.h.get(0);
    L15:
        return (com.yy.hiyo.channel.component.invite.base.b) r0;
    L8:
        if (this.i.size() >= this.h.size()) goto L16;
        Set r1 = r.K0(this.h, r.Z0(this.i));
        if (r1.isEmpty() == false) goto L13;
        return null;
    L13:
        r0 = r.C0(r1, Random.Default);
        goto L15
    }

    public static final /* synthetic */ com.yy.hiyo.channel.component.invite.online.onlinewithinvite.style1.b r3(OnlineView r0) {
        return r0.g;
    }

    public static final /* synthetic */ ArrayList s3(OnlineView r0) {
        return r0.h;
    }

    public static final /* synthetic */ ArrayList t3(OnlineView r0) {
        return r0.i;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.component.invite.base.b u3(OnlineView r0) {
        return r0.getRandomIndex();
    }

    private final void w3() {
        this.d.c.setOnClickListener(this);
        this.d.d.setOnClickListener(this);
        this.d.f.setOnClickListener(this);
        this.d.g.setOnClickListener(this);
        YYTextView r0 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.onlineNumTv");
        k.H(r0);
        int r1 = w0.d(9.0f);
        this.j = r1;
        this.d.b.addItemDecoration(new c(r1));
        this.d.b.setItemAnimator(new com.yy.appbase.ui.animator.c());
        YYRecyclerView r2 = this.d.b;
        Context r3 = getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "context");
        r2.setLayoutManager(new OnlineLayoutManager(r3, 0, false));
        Context r4 = getContext();
        Intrinsics.checkNotNullExpressionValue(r4, "context");
        com.yy.hiyo.channel.component.invite.online.onlinewithinvite.style1.b r5 = new com.yy.hiyo.channel.component.invite.online.onlinewithinvite.style1.b(r4, this.i);
        this.g = r5;
        this.d.b.setAdapter(r5);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View r5) {
        if (r5 == null) goto L4;
        Integer r6 = Integer.valueOf(r5.getId());
    L5:
        boolean r1 = false;
        if (r6 == null) goto L12;
        if (r6.intValue() != R.id.inviteIv) goto L12;
    L10:
        boolean r0 = true;
    L18:
        if (r0 == false) goto L23;
        b r7 = this.f;
        if (r7 == null) goto L39;
        r7.b();
        return;
    L39:
        return;
    L23:
        if (r6 == null) goto L29;
        if (r6.intValue() != R.id.onlineTv) goto L29;
    L27:
        r1 = true;
    L34:
        if (r1 == false) goto L41;
        b r8 = this.f;
        if (r8 == null) goto L42;
        r8.a();
        return;
    L42:
        return;
    L41:
        return;
    L29:
        if (r6 == null) goto L34;
        if (r6.intValue() != R.id.onlineNumTv) goto L34;
    L12:
        if (r6 != null) goto L15;
    L17:
        r0 = false;
        goto L18
    L15:
        if (r6.intValue() != R.id.inviteTv) goto L17;
    L4:
        r6 = null;
        goto L5
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        m.l("OnlineView", "onDetachedFromWindow", new Object[0]);
        super.onDetachedFromWindow();
        u.Y(this.k);
    }

    public final void setPresenter(@Nullable b r2) {
        this.f = r2;
        com.yy.hiyo.channel.component.invite.online.onlinewithinvite.style1.b r0 = this.g;
        if (r0 == null) goto L6;
        r0.v(r2);
        return;
    }

    public final void v3(boolean r2) {
        if (r2 == false) goto L4;
        int r3 = 0;
    L5:
        this.d.c.setVisibility(r3);
        this.d.d.setVisibility(r3);
        return;
    L4:
        r3 = 8;
        goto L5
    }

    public final void y3(@Nullable h r6) {
        this.h.clear();
        ArrayList r0 = new ArrayList();
        List<com.yy.hiyo.channel.component.invite.base.b> r1 = null;
        if (r6 == null) goto L5;
        List<com.yy.hiyo.channel.component.invite.base.b> r2 = r6.c();
    L6:
        if (r2 == null) goto L8;
        List<com.yy.hiyo.channel.component.invite.base.b> r3 = r6.c();
        Intrinsics.checkNotNullExpressionValue(r3, "data.partyList");
        r0.addAll(r3);
    L8:
        if (r6 == null) goto L10;
        r1 = r6.a();
    L10:
        if (r1 == null) goto L13;
        List<com.yy.hiyo.channel.component.invite.base.b> r4 = r6.a();
        Intrinsics.checkNotNullExpressionValue(r4, "data.onlineList");
        r0.addAll(r4);
    L13:
        if (CommonExtensionsKt.o(Integer.valueOf(r0.size())) <= 0) goto L21;
        this.d.g.setVisibility(0);
        this.d.f.setVisibility(0);
        YYTextView r5 = this.d.f;
        if (r6 == null) goto L19;
        com.yy.hiyo.proto.r.d r7 = r6.b();
        if (r7 == null) goto L19;
        long r8 = r7.d;
    L20:
        r5.setText(String.valueOf(r8));
    L22:
        List<com.yy.hiyo.channel.component.invite.base.b> r9 = new ArrayList();
        if (r0.size() <= 4) goto L25;
        this.h.addAll(r0);
        Collections.shuffle(this.h);
        r9 = this.h.subList(0, 4);
        Intrinsics.checkNotNullExpressionValue(r9, "mOnlineList.subList(0, MAX_SHOW_COUNT)");
    L28:
        if (this.i.size() != 0) goto L32;
        this.i.addAll(r9);
        com.yy.hiyo.channel.component.invite.online.onlinewithinvite.style1.b r10 = this.g;
        if (r10 == null) goto L44;
        r10.notifyDataSetChanged();
    L44:
        if (this.h.size() <= 4) goto L57;
        u.Y(this.k);
        u.X(this.k, 3000);
        return;
    L57:
        return;
    L32:
        Iterator r11 = com.yy.hiyo.channel.utils.c.a(this.i, r9).iterator();
    L34:
        if (r11.hasNext() == false) goto L44;
        Object r12 = r11.next();
        int r13 = r.m0(this.i, r12);
        if (r13 != (-1)) goto L37;
        ArrayList<com.yy.hiyo.channel.component.invite.base.b> r14 = this.i;
        Intrinsics.f(r12, "null cannot be cast to non-null type com.yy.hiyo.channel.component.invite.base.OnlineBean");
        r14.add(0, (com.yy.hiyo.channel.component.invite.base.b) r12);
        com.yy.hiyo.channel.component.invite.online.onlinewithinvite.style1.b r15 = this.g;
        if (r15 == null) goto L34;
        r15.notifyItemInserted(0);
        goto L34
    L37:
        this.i.remove(r13);
        com.yy.hiyo.channel.component.invite.online.onlinewithinvite.style1.b r16 = this.g;
        if (r16 == null) goto L34;
        r16.notifyItemRemoved(r13);
        goto L34
    L25:
        if (r6 == null) goto L28;
        this.h.addAll(r0);
        r9.addAll(this.h);
    L19:
        r8 = 0;
        goto L20
    L21:
        this.d.g.setVisibility(8);
        this.d.f.setVisibility(8);
        goto L22
    L5:
        r2 = null;
        goto L6
    }
}
