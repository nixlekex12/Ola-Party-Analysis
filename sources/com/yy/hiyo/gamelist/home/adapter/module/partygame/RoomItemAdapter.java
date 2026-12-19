package com.yy.hiyo.gamelist.home.adapter.module.partygame;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.live.party.R;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.r;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.base.ChannelLabelBox;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.api.rrec.RoomTabItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class RoomItemAdapter extends BaseQuickAdapter<RoomTabItem, GameRoomHolder> {

    @NotNull
    private List<RoomTabItem> i;

    @Nullable
    private List<String> j;
    private boolean k;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[PartyGameStatusType.values().length];
            r0[PartyGameStatusType.MATCH.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L9:
            r0[PartyGameStatusType.PLAYING.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L5:
            a = r0;
        }
    }

    public static final class b extends AnimatorListenerAdapter {
        final /* synthetic */ RoomItemAdapter a;
        final /* synthetic */ RoomTabItem b;
        final /* synthetic */ GameRoomHolder c;

        public static final class a extends AnimatorListenerAdapter {
            a() {
            }
        }

        b(RoomItemAdapter r1, RoomTabItem r2, GameRoomHolder r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r9) {
            Intrinsics.checkNotNullParameter(r9, "animation");
            RoomItemAdapter.s(this.a, this.b, this.c, false, false, 12, null);
            ((YYRelativeLayout) this.c.getView(R.id.content)).animate().alpha(1.0f).setDuration(500).setListener(new a()).start();
        }
    }

    public RoomItemAdapter(@NotNull List<RoomTabItem> r3) {
        Intrinsics.checkNotNullParameter(r3, "datas");
        super(R.layout.item_party_game, r3);
        this.i = r3;
        com.yy.appbase.unifyconfig.config.a r4 = UnifyConfig.INSTANCE.getConfigData(BssCode.PARTY_GAME_CONFIG);
        List<String> r1 = null;
        if ((r4 instanceof com.yy.appbase.unifyconfig.config.data.e) == false) goto L5;
        com.yy.appbase.unifyconfig.config.data.e r5 = (com.yy.appbase.unifyconfig.config.data.e) r4;
    L6:
        if (r5 == null) goto L8;
        r1 = r5.b();
    L8:
        this.j = r1;
        return;
    L5:
        r5 = null;
        goto L6
    }

    private final void r(RoomTabItem r10, GameRoomHolder r11, boolean r12, boolean r13) {
        List<String> r0 = this.j;
        int r1 = 1;
        if (r0 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        r11.itemView.getLayoutParams().height = (int) (getRecyclerView().getWidth() / 3.0f);
        Context r3 = r11.itemView.getContext();
        YYRecyclerView r4 = (YYRecyclerView) r11.getView(R.id.rvAvatars);
        r4.setLayoutManager(new LinearLayoutManager(r3, 0, false));
        ArrayList r5 = new ArrayList();
        if (r2 == false) goto L11;
        List<String> r6 = r10.avatar_on_game_seat;
        Intrinsics.checkNotNullExpressionValue(r6, "item.avatar_on_game_seat");
        r5.addAll(r6);
        ((YYTextView) r11.getView(R.id.tvNum)).setText(r10.on_game_seat_num + " / " + r10.all_game_seat_num);
    L13:
        if (r5.isEmpty() == false) goto L15;
        View r7 = r11.getView(R.id.ivEmpty);
        Intrinsics.checkNotNullExpressionValue(r7, "helper.getView<SmallGame…tySeatView>(R.id.ivEmpty)");
        com.yy.weight.extensions.k.Y(r7);
    L16:
        if (r12 == false) goto L19;
        r4.setAdapter(new AvatarAdapter(r5));
    L19:
        if (r4.getItemDecorationCount() != 0) goto L21;
        r4.addItemDecoration(new com.yy.hiyo.gamelist.home.adapter.module.partygame.a());
    L21:
        ArrayList r14 = new ArrayList();
        ArrayList r8 = new ArrayList();
        if (r.f(r10.messages) == false) goto L24;
        String r9 = r10.name;
        Intrinsics.checkNotNullExpressionValue(r9, "item.name");
        r14.add(r9);
        String r15 = r10.url;
        Intrinsics.checkNotNullExpressionValue(r15, "item.url");
        r8.add(r15);
    L25:
        if (r13 == false) goto L27;
        Intrinsics.checkNotNullExpressionValue(r3, "context");
        com.yy.hiyo.gamelist.home.adapter.module.partygame.b r16 = new com.yy.hiyo.gamelist.home.adapter.module.partygame.b(r3, r14, r8);
        r11.s().setMaxFlipCount(Integer.MAX_VALUE);
        r11.s().setAdapter(r16);
        r16.notifyDataSetChanged();
        r11.s().s();
    L27:
        View r17 = r11.getView(R.id.tvNum);
        Intrinsics.checkNotNullExpressionValue(r17, "helper.getView<YYTextView>(R.id.tvNum)");
        com.yy.weight.extensions.k.H((TextView) r17);
        int r18 = a.a[PartyGameStatusType.Companion.a(r10).ordinal()];
        if (r18 == 1) goto L32;
        if (r18 == 2) goto L31;
        View r19 = r11.getView(R.id.tvStatus);
        Intrinsics.checkNotNullExpressionValue(r19, "helper.getView<YYTextView>(R.id.tvStatus)");
        com.yy.weight.extensions.k.E(r19);
        r1 = 3;
    L33:
        com.yy.hiyo.gamelist.home.adapter.module.partygame.data.c r110 = com.yy.hiyo.gamelist.home.adapter.module.partygame.data.c.a;
        String r111 = r10.id;
        Intrinsics.checkNotNullExpressionValue(r111, "item.id");
        String r20 = r10.gameid;
        Intrinsics.checkNotNullExpressionValue(r20, "item.gameid");
        r110.a("partygame_module_roomlist_show", r111, r20, String.valueOf(r1));
        Integer r112 = r10.new_label;
        Intrinsics.checkNotNullExpressionValue(r112, "item.new_label");
        int r113 = r112.intValue();
        View r114 = r11.getView(R.id.ivTag);
        Intrinsics.checkNotNullExpressionValue(r114, "helper.getView(R.id.ivTag)");
        v(r113, (RecycleImageView) r114);
        return;
    L31:
        View r115 = r11.getView(R.id.tvStatus);
        Intrinsics.checkNotNullExpressionValue(r115, "helper.getView<YYTextView>(R.id.tvStatus)");
        com.yy.weight.extensions.k.Y(r115);
        ((YYTextView) r11.getView(R.id.tvStatus)).setText(R.string.home_party_status_playing);
        r1 = 2;
        goto L33
    L32:
        View r116 = r11.getView(R.id.tvStatus);
        Intrinsics.checkNotNullExpressionValue(r116, "helper.getView<YYTextView>(R.id.tvStatus)");
        com.yy.weight.extensions.k.Y(r116);
        ((YYTextView) r11.getView(R.id.tvStatus)).setText(R.string.home_party_status_matching);
        goto L33
    L24:
        List<String> r21 = r10.messages;
        Intrinsics.checkNotNullExpressionValue(r21, "item.messages");
        r14.addAll(r21);
        List<String> r22 = r10.msg_avatars;
        Intrinsics.checkNotNullExpressionValue(r22, "item.msg_avatars");
        r8.addAll(r22);
        goto L25
    L15:
        View r23 = r11.getView(R.id.ivEmpty);
        Intrinsics.checkNotNullExpressionValue(r23, "helper.getView<SmallGame…tySeatView>(R.id.ivEmpty)");
        com.yy.weight.extensions.k.E(r23);
        goto L16
    L11:
        ((YYTextView) r11.getView(R.id.tvNum)).setText(r10.on_seat_num + " / " + r10.all_seat_num);
        List<String> r24 = r10.boys_avatar_on_seat;
        Intrinsics.checkNotNullExpressionValue(r24, "item.boys_avatar_on_seat");
        r5.addAll(r24);
        List<String> r25 = r10.girls_avatar_on_seat;
        Intrinsics.checkNotNullExpressionValue(r25, "item.girls_avatar_on_seat");
        r5.addAll(r25);
        Collections.shuffle(r5);
        goto L13
    L5:
        if (r0.contains(r10.gameid) != true) goto L7;
        r2 = true;
        goto L8
    }

    static /* synthetic */ void s(RoomItemAdapter r1, RoomTabItem r2, GameRoomHolder r3, boolean r4, boolean r5, int r6, Object r7) {
        if ((r6 & 4) == 0) goto L6;
        r4 = true;
    L6:
        if ((r6 & 8) == 0) goto L8;
        r5 = true;
    L8:
        r1.r(r2, r3, r4, r5);
    }

    private final void v(int r5, RecycleImageView r6) {
        String r0 = ChannelLabelBox.a.g(r5);
        com.yy.base.logger.m.l(BaseQuickAdapter.TAG, "loadLabel newLabel: " + r0 + ' ' + r5, new Object[0]);
        StringBuilder r7 = new StringBuilder();
        r7.append(r0);
        r7.append(x1.q(36, 36));
        com.yy.base.imageloader.g.R(r6, r7.toString(), -1);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public /* bridge */ /* synthetic */ void convert(BaseViewHolder r1, RoomTabItem r2) {
        t((GameRoomHolder) r1, r2);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public /* bridge */ /* synthetic */ void convertPayloads(BaseViewHolder r1, RoomTabItem r2, List r3) {
        u((GameRoomHolder) r1, r2, r3);
    }

    protected void t(@NotNull GameRoomHolder r8, @NotNull RoomTabItem r9) {
        Intrinsics.checkNotNullParameter(r8, "helper");
        Intrinsics.checkNotNullParameter(r9, "item");
        if (this.k == false) goto L5;
        ((YYRelativeLayout) r8.getView(R.id.content)).animate().alpha(0.1f).setDuration(500).setListener(new b(this, r9, r8)).start();
        return;
    L5:
        s(this, r9, r8, false, false, 12, null);
    }

    protected void u(@NotNull GameRoomHolder r3, @NotNull RoomTabItem r4, @NotNull List<Object> r5) {
        Intrinsics.checkNotNullParameter(r3, "helper");
        Intrinsics.checkNotNullParameter(r4, "item");
        Intrinsics.checkNotNullParameter(r5, "payloads");
        Object r6 = r5.get(0);
        Intrinsics.f(r6, "null cannot be cast to non-null type kotlin.Boolean");
        r(r4, r3, !((Boolean) r6).booleanValue(), false);
    }

    public final void w(boolean r1) {
        this.k = r1;
    }
}
