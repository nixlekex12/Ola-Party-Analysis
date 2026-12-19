package com.yy.game.gamemodule.pkgame.gameresult.ui.rank;

import android.content.Context;
import android.graphics.Rect;
import android.os.Message;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.v0;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.game.service.q;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.api.relationchainrrec.GroupInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public class RankGameRecGroupView extends YYConstraintLayout {

    @NotNull
    private String d;
    private boolean f;

    @NotNull
    private final me.drakeet.multitype.f g;

    @Nullable
    private Function2<? super String, ? super Map<String, String>, Unit> h;

    @Nullable
    private RecyclerView i;

    public static final class a extends RecyclerView.l {
        private final int a;
        final /* synthetic */ RankGameRecGroupView b;

        a(RankGameRecGroupView r1) {
            this.b = r1;
            this.a = w0.d(10.0f);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            int r6 = r4.getChildAdapterPosition(r3);
            if (r6 != 0) goto L5;
        L4:
            int r7 = this.a;
            r2.set(r7, r7, r7, 0);
            return;
        L5:
            List<?> r8 = RankGameRecGroupView.s3(this.b).s();
            Intrinsics.checkNotNullExpressionValue(r8, "mAdapter.items");
            if (r6 != r.o(r8)) goto L4;
            int r9 = this.a;
            r2.set(r9, r9, r9, r9);
        }
    }

    @SourceDebugExtension
    public static final class b implements com.yy.appbase.callback.b<Integer> {
        final /* synthetic */ String a;
        final /* synthetic */ RankGameRecGroupView b;
        final /* synthetic */ GroupInfo c;

        public static final class a implements v0.b {
            final /* synthetic */ BaseImMsg a;
            final /* synthetic */ String b;
            final /* synthetic */ boolean c;
            final /* synthetic */ com.yy.hiyo.channel.base.service.j d;
            final /* synthetic */ RankGameRecGroupView f;

            a(BaseImMsg r1, String r2, boolean r3, com.yy.hiyo.channel.base.service.j r4, RankGameRecGroupView r5) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
                this.f = r5;
            }

            @Override // com.yy.hiyo.channel.base.service.v0.b
            public /* synthetic */ void Hb(BaseImMsg r1, long r2, String r4) {
                com.yy.hiyo.channel.base.service.w0.f(this, r1, r2, r4);
            }

            @Override // com.yy.hiyo.channel.base.service.v0.b
            public /* synthetic */ void He(BaseImMsg r1, BaseImMsg r2, int r3) {
                com.yy.hiyo.channel.base.service.w0.e(this, r1, r2, r3);
            }

            @Override // com.yy.hiyo.channel.base.service.v0.b
            public /* synthetic */ void S(boolean r1) {
                com.yy.hiyo.channel.base.service.w0.d(this, r1);
            }

            @Override // com.yy.hiyo.channel.base.service.v0.b
            public /* synthetic */ boolean Ud(String r1, BaseImMsg r2) {
                return com.yy.hiyo.channel.base.service.w0.a(this, r1, r2);
            }

            @Override // com.yy.hiyo.channel.base.service.v0.b
            public void W(@Nullable BaseImMsg r9, int r10) {
                if (Intrinsics.c(this.a, r9) == true) goto L5;
                return;
            L5:
                if (r10 != 1) goto L12;
                Message r11 = Message.obtain();
                r11.what = com.yy.appbase.a.d.f;
                EnterParam r0 = EnterParam.obtain(this.b, EnterParam.e.u);
                if (this.c == false) goto L9;
                this.d.v().forceRePullMsg = true;
            L9:
                r0.entryInfo = new EntryInfo(FirstEntType.GAME, RankGameRecGroupView.r3(this.f), null, 4, null);
                r11.obj = r0;
                v.r().v(r11);
                return;
            }

            @Override // com.yy.hiyo.channel.base.service.v0.b
            public /* synthetic */ void af(String r1, long r2) {
                com.yy.hiyo.channel.base.service.w0.i(this, r1, r2);
            }

            @Override // com.yy.hiyo.channel.base.service.v0.b
            public /* synthetic */ void lg(String r1, String r2) {
                com.yy.hiyo.channel.base.service.w0.c(this, r1, r2);
            }

            @Override // com.yy.hiyo.channel.base.service.v0.b
            public /* synthetic */ boolean y(int r1) {
                return com.yy.hiyo.channel.base.service.w0.b(this, r1);
            }

            @Override // com.yy.hiyo.channel.base.service.v0.b
            public /* synthetic */ void ye(BaseImMsg r1) {
                com.yy.hiyo.channel.base.service.w0.h(this, r1);
            }
        }

        b(String r1, RankGameRecGroupView r2, GroupInfo r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Integer r1, Object[] r2) {
            a(r1.intValue(), r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(int r14, @NotNull Object... r15) {
            Intrinsics.checkNotNullParameter(r15, "ext");
            boolean r5 = p1.m(com.yy.base.env.l.l(), this.a);
            com.yy.hiyo.channel.base.service.j r6 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(this.a);
            ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).T0();
            if (r6 == null) goto L7;
            d1 r16 = r6.t3();
            if (r16 == null) goto L7;
            int r12 = r16.d4();
        L8:
            BaseImMsg r17 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8().t(this.a, RankGameRecGroupView.r3(this.b), r14, (int) this.c.rank_rate.longValue(), r12);
            if (r6 == null) goto L11;
            v0 r18 = r6.u3();
        L12:
            if (r18 == null) goto L14;
            r18.n0(new a(r17, this.a, r5, r6, this.b));
        L14:
            if (r18 == null) goto L17;
            r18.Sd(r17);
            return;
        L17:
            return;
        L11:
            r18 = null;
        L7:
            r12 = 5;
            goto L8
        }
    }

    @JvmOverloads
    public RankGameRecGroupView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public RankGameRecGroupView(@NotNull Context r4, @Nullable AttributeSet r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5, r6);
        this.d = "";
        me.drakeet.multitype.f r7 = new me.drakeet.multitype.f();
        this.g = r7;
        View.inflate(r4, getLayoutId(), this);
        this.i = (RecyclerView) findViewById(R.id.rv_list);
        LinearLayoutManager r8 = new LinearLayoutManager(r4);
        r8.setOrientation(1);
        RecyclerView r9 = this.i;
        if (r9 == null) goto L6;
        r9.setLayoutManager(r8);
    L6:
        RecyclerView r10 = this.i;
        if (r10 == null) goto L9;
        r10.addItemDecoration(new a(this));
    L9:
        r7.w(com.yy.game.gamemodule.pkgame.gameresult.ui.rank.a.class, c.f.a(new AnonymousClass2(this)));
        r7.w(GroupInfo.class, l.i.a(new AnonymousClass3(this), new AnonymousClass4(this), new AnonymousClass5(this)));
        RecyclerView r11 = this.i;
        if (r11 == null) goto L14;
        r11.setAdapter(r7);
        return;
    }

    public /* synthetic */ RankGameRecGroupView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    static /* synthetic */ void B3(RankGameRecGroupView r0, String r1, boolean r2, int r3, Object r4) {
        if (r4 != null) goto L9;
        if ((r3 & 2) == 0) goto L6;
        r2 = false;
    L6:
        r0.z3(r1, r2);
        return;
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: gotoGroup");
    }

    private final void C3() {
        if (CommonExtensionsKt.k(this.d) == false) goto L6;
        ((q) ServiceManagerProxy.getService(q.class)).Sa(this.d, RankGameRecGroupView$jumpToCreateChannel$1.INSTANCE);
        return;
    }

    private final void D3() {
        ((q) ServiceManagerProxy.getService(q.class)).Sa(this.d, new RankGameRecGroupView$reportCreateClick$1(this));
    }

    private final void H3(final String r4, final GroupInfo r5, final int r6) {
        ((q) ServiceManagerProxy.getService(q.class)).Sa(this.d, new RankGameRecGroupView$reportItemEvent$1(r5, r6, this, r4));
    }

    private final void K3(String r6, GroupInfo r7) {
        ((q) ServiceManagerProxy.getService(q.class)).ob(com.yy.appbase.account.b.n(), this.d, new b(r6, this, r7));
    }

    public static final /* synthetic */ String r3(RankGameRecGroupView r0) {
        return r0.d;
    }

    public static final /* synthetic */ me.drakeet.multitype.f s3(RankGameRecGroupView r0) {
        return r0.g;
    }

    public static final /* synthetic */ void t3(RankGameRecGroupView r0, String r1, boolean r2) {
        r0.z3(r1, r2);
    }

    public static final /* synthetic */ void u3(RankGameRecGroupView r0) {
        r0.C3();
    }

    public static final /* synthetic */ void v3(RankGameRecGroupView r0) {
        r0.D3();
    }

    public static final /* synthetic */ void w3(RankGameRecGroupView r0, String r1, GroupInfo r2, int r3) {
        r0.H3(r1, r2, r3);
    }

    public static final /* synthetic */ void y3(RankGameRecGroupView r0, String r1, GroupInfo r2) {
        r0.K3(r1, r2);
    }

    private final void z3(String r8, boolean r9) {
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.f;
        EnterParam r10 = EnterParam.obtain(r8, EnterParam.e.u);
        r10.joinChannel = r9;
        r10.entryInfo = new EntryInfo(FirstEntType.GAME, this.d, null, 4, null);
        r0.obj = r10;
        v.r().v(r0);
    }

    public final void J3(boolean r2, @NotNull String r3, @NotNull List<GroupInfo> r4) {
        Intrinsics.checkNotNullParameter(r3, "gid");
        Intrinsics.checkNotNullParameter(r4, "groupInfos");
        this.f = r2;
        this.d = r3;
        ArrayList r5 = new ArrayList();
        r5.add(new com.yy.game.gamemodule.pkgame.gameresult.ui.rank.a());
        r5.addAll(r4);
        this.g.y(r5);
        this.g.notifyDataSetChanged();
    }

    public int getLayoutId() {
        return R.layout.layout_rank_game_rec_group_normal;
    }

    @Nullable
    public final Function2<String, Map<String, String>, Unit> getReportListener() {
        return this.h;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setReportListener(@Nullable Function2<? super String, ? super Map<String, String>, Unit> r1) {
        this.h = r1;
    }
}
