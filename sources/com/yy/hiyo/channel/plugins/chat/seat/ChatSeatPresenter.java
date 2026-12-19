package com.yy.hiyo.channel.plugins.chat.seat;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.utils.r;
import com.yy.hiyo.channel.base.bean.SeatData;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.channel.plugins.chat.seat.item.ChatFiveSeatItem;
import com.yy.hiyo.channel.plugins.chat.seat.item.ChatNormalSeatItem;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.normal.VoiceRoomSeatPresenter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.themeroom.ThemeLevel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class ChatSeatPresenter extends VoiceRoomSeatPresenter {

    @NotNull
    public static final a O = null;
    private boolean L;

    @NotNull
    private com.yy.hiyo.channel.component.seat.bean.c M;

    @NotNull
    private final com.yy.base.event.kvo.helper.a N;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.hiyo.channel.component.seat.holder.b<SeatItem, com.yy.hiyo.channel.component.seat.holder.h<SeatItem>> {
        final /* synthetic */ int b;
        final /* synthetic */ ChatSeatPresenter c;

        public static final class a implements h {
            final /* synthetic */ ChatSeatPresenter a;

            a(ChatSeatPresenter r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.channel.plugins.chat.seat.h
            public boolean a() {
                return ((com.yy.hiyo.channel.service.themeroom.e) this.a.getChannel().c3(com.yy.hiyo.channel.service.themeroom.e.class)).Hi();
            }

            @Override // com.yy.hiyo.channel.plugins.chat.seat.h
            @Nullable
            public String b() {
                return ChatSeatPresenter.Xg(this.a, 1);
            }

            @Override // com.yy.hiyo.channel.plugins.chat.seat.h
            @Nullable
            public String c() {
                return ChatSeatPresenter.Xg(this.a, 0);
            }
        }

        b(int r1, ChatSeatPresenter r2) {
            this.b = r1;
            this.c = r2;
        }

        @Override // com.yy.hiyo.channel.component.seat.holder.b, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ long b(Object r3) {
            return q((SeatItem) r3);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            r((com.yy.hiyo.channel.component.seat.holder.h) r1, (SeatItem) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return s(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, Object r2) {
            r((com.yy.hiyo.channel.component.seat.holder.h) r1, (SeatItem) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return s(r1, r2);
        }

        @Override // com.yy.hiyo.channel.component.seat.holder.b
        protected long q(@NotNull SeatItem r3) {
            Intrinsics.checkNotNullParameter(r3, "item");
            return r3.index;
        }

        protected void r(@NotNull com.yy.hiyo.channel.component.seat.holder.h<SeatItem> r2, @NotNull SeatItem r3) {
            Intrinsics.checkNotNullParameter(r2, "holder");
            Intrinsics.checkNotNullParameter(r3, "item");
            super.l(r2, r3);
            r2.d0(this.c.getRoomId());
            r2.c0(this.c);
        }

        @NotNull
        protected d s(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
            Intrinsics.checkNotNullParameter(r4, "inflater");
            Intrinsics.checkNotNullParameter(r5, "parent");
            View r6 = k(r4, r5, this.b);
            Intrinsics.checkNotNullExpressionValue(r6, "createItemView(inflater, parent, layout)");
            T r7 = this.c.getMvpContext();
            Intrinsics.checkNotNullExpressionValue(r7, "mvpContext");
            d r0 = new d(r6, (com.yy.hiyo.channel.cbase.context.c) r7, new a(this.c));
            r0.g0(ChatSeatPresenter.Wg(this.c));
            return r0;
        }
    }

    static {
        O = new a(null);
    }

    public ChatSeatPresenter() {
        this.M = new com.yy.hiyo.channel.component.seat.bean.c();
        this.N = new com.yy.base.event.kvo.helper.a(this);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.component.seat.bean.c Wg(ChatSeatPresenter r0) {
        return r0.M;
    }

    public static final /* synthetic */ String Xg(ChatSeatPresenter r0, int r1) {
        return r0.ah(r1);
    }

    private final SeatItem Yg(int r2) {
        if (r2 == 4) goto L9;
        if (r2 == 5) goto L11;
        return new ChatNormalSeatItem();
    L11:
        return new ChatFiveSeatItem();
    L9:
        return new ChatNormalSeatItem();
    }

    private final BaseItemBinder<SeatItem, com.yy.hiyo.channel.component.seat.holder.h<SeatItem>> Zg(int r2) {
        if (r2 != 5) goto L5;
        int r3 = R.layout.voice_room_five_item_channel;
    L7:
        return new b(r3, this);
    L5:
        r3 = R.layout.voice_room_stage_item_channel_new;
        goto L7
    }

    private final String ah(int r3) {
        ThemeLevel r0 = ((com.yy.hiyo.channel.service.themeroom.e) getChannel().c3(com.yy.hiyo.channel.service.themeroom.e.class)).gi();
        if (r0 != null) goto L5;
        return "";
    L5:
        if (r0.speak_url.size() <= r3) goto L10;
        String r4 = r0.speak_url.get(r3);
        Intrinsics.checkNotNullExpressionValue(r4, "it.speak_url[index]");
        return r4;
    L10:
        return "";
    }

    private final void dh(boolean r4, String r5) {
        List<SeatItem> r0 = U8().f();
        if (r.f(r0) == false) goto L5;
        return;
    L5:
        if (this.w == 0) goto L27;
        this.M.c(r5);
        this.M.d(r4);
        if (r0 == null) goto L26;
        int r6 = 0;
        Iterator<T> r7 = r0.iterator();
    L11:
        if (r7.hasNext() == false) goto L28;
        Object r1 = r7.next();
        int r2 = r6 + 1;
        if (r6 >= 0) goto L15;
        kotlin.collections.r.v();
    L15:
        SeatItem r3 = (SeatItem) r1;
        if ((((com.yy.hiyo.channel.component.seat.seatview.h) this.w).k6() instanceof RecyclerView) == false) goto L20;
        View r8 = ((com.yy.hiyo.channel.component.seat.seatview.h) this.w).k6();
        Intrinsics.f(r8, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        RecyclerView.a0 r9 = ((RecyclerView) r8).findViewHolderForAdapterPosition(r6);
        if ((r9 instanceof d) == false) goto L20;
        ((d) r9).T();
    L20:
        r6 = r2;
        goto L11
    L28:
        return;
    L26:
        return;
    }

    static /* synthetic */ void eh(ChatSeatPresenter r0, boolean r1, String r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        r0.dh(r1, r2);
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == true) goto L6;
        this.N.d(getChannel().T2().g6());
        return;
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter
    @NotNull
    protected List<SeatItem> Hf(@Nullable List<m1> r6) {
        Intrinsics.e(r6);
        ArrayList r0 = new ArrayList(r6.size());
        int r1 = getChannel().T2().qf();
        int r3 = 5;
        if (r1 != 1) goto L5;
    L10:
        r3 = 4;
    L11:
        Iterator<m1> r7 = r6.iterator();
    L13:
        if (r7.hasNext() == false) goto L15;
        m1 r2 = r7.next();
        SeatItem r4 = Yg(r3);
        dg(r4, r2);
        r0.add(r4);
        goto L13
    L15:
        return r0;
    L5:
        if (r1 == 2) goto L11;
        if (r1 == 3) goto L10;
        if (r1 == 4) goto L10;
        if (r1 == 5) goto L11;
        goto L10
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.normal.VoiceRoomSeatPresenter, com.yy.hiyo.channel.component.seat.SeatPresenter
    public /* bridge */ /* synthetic */ com.yy.hiyo.channel.component.seat.b If() {
        return Ug();
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.normal.VoiceRoomSeatPresenter
    @Nullable
    protected com.yy.hiyo.channel.component.seat.seatview.h Ug() {
        T r1 = getMvpContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext");
        g r0 = new g((com.yy.hiyo.channel.cbase.context.c) r1, this);
        me.drakeet.multitype.f r2 = r0.i();
        if (r2 == null) goto L5;
        r2.w(ChatNormalSeatItem.class, Zg(4));
    L5:
        me.drakeet.multitype.f r3 = r0.i();
        if (r3 == null) goto L8;
        r3.w(ChatFiveSeatItem.class, Zg(5));
    L8:
        return r0;
    }

    public final void bh(@Nullable String r2) {
        if (this.L == false) goto L5;
        return;
    L5:
        this.L = true;
        dh(true, r2);
    }

    public final void ch() {
        if (this.L == true) goto L5;
        return;
    L5:
        this.L = false;
        eh(this, false, null, 2, null);
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        this.N.a();
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter, com.yy.hiyo.channel.base.service.j1
    public void onSeatUpdate(@Nullable List<m1> r8) {
        super.onSeatUpdate(r8);
        if (r8 == null) goto L21;
        int r0 = 0;
        Iterator<T> r9 = r8.iterator();
    L6:
        if (r9.hasNext() == false) goto L27;
        Object r1 = r9.next();
        int r2 = r0 + 1;
        if (r0 >= 0) goto L10;
        kotlin.collections.r.v();
    L10:
        m1 r3 = (m1) r1;
        if ((((com.yy.hiyo.channel.component.seat.seatview.h) this.w).k6() instanceof RecyclerView) == false) goto L20;
        View r4 = ((com.yy.hiyo.channel.component.seat.seatview.h) this.w).k6();
        Intrinsics.f(r4, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        RecyclerView.a0 r5 = ((RecyclerView) r4).findViewHolderForAdapterPosition(r0);
        if ((r5 instanceof d) == false) goto L20;
        if (this.L == true) goto L17;
    L19:
        ((d) r5).O0();
        goto L20
    L17:
        if (r3.b <= 0) goto L19;
        ((d) r5).N0(true);
    L20:
        r0 = r2;
        goto L6
    L27:
        return;
    }

    @KvoMethodAnnotation(name = "kvo_seat_pattern", sourceClass = SeatData.class)
    public final void updateSeatChange(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        m.l("ChatSeatPresenter", "onReceive UriSeatPattern", new Object[0]);
        T r4 = this.w;
        if ((r4 instanceof g) == false) goto L8;
        Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.chat.seat.ChatSeatViewWrapper");
        if (((g) r4).r() == true) goto L9;
        T r5 = this.w;
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.chat.seat.ChatSeatViewWrapper");
        ((g) r5).u();
        return;
    L9:
        return;
    }
}
