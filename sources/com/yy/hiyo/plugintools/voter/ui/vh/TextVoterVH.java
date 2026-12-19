package com.yy.hiyo.plugintools.voter.ui.vh;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.i;
import com.yy.base.utils.x0;
import com.yy.hiyo.plugintools.voter.data.d;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import net.ihago.money.api.vote.EVoteStatWay;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class TextVoterVH extends BaseVoterVH<d> {

    @NotNull
    public static final a l = null;

    @NotNull
    private final j k;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.plugintools.voter.ui.vh.TextVoterVH$a$a, reason: collision with other inner class name */
        public static final class C2249a extends BaseItemBinder<d, TextVoterVH> {
            final /* synthetic */ com.yy.hiyo.channel.base.service.j b;
            final /* synthetic */ com.yy.hiyo.plugintools.voter.callback.a c;

            C2249a(com.yy.hiyo.channel.base.service.j r1, com.yy.hiyo.plugintools.voter.callback.a r2) {
                this.b = r1;
                this.c = r2;
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @NotNull
            protected TextVoterVH q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.layout_vh_voter_text, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                return new TextVoterVH(r5, this.b, this.c);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<d, TextVoterVH> a(@NotNull com.yy.hiyo.channel.base.service.j r2, @NotNull com.yy.hiyo.plugintools.voter.callback.a r3) {
            Intrinsics.checkNotNullParameter(r2, "channel");
            Intrinsics.checkNotNullParameter(r3, "callback");
            return new C2249a(r2, r3);
        }
    }

    static {
        l = new a(null);
    }

    public TextVoterVH(@NotNull final View r2, @NotNull com.yy.hiyo.channel.base.service.j r3, @NotNull com.yy.hiyo.plugintools.voter.callback.a r4) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        Intrinsics.checkNotNullParameter(r3, "channel");
        Intrinsics.checkNotNullParameter(r4, "callback");
        super(r2, r3, r4);
        this.k = k.b(new TextVoterVH$contentTv$2(r2));
    }

    private final YYTextView N() {
        return (YYTextView) this.k.getValue();
    }

    @Override // com.yy.hiyo.plugintools.voter.ui.vh.BaseVoterVH
    public void J() {
        if (x().getData().getVoteStatWay() != EVoteStatWay.STAT_FREE.getValue()) goto L8;
        if (x().getData().isSelected() == true) goto L8;
    L10:
        N().setTextColor(i.e("#ffffff"));
        YYTextView r0 = N();
        String r1 = getData().f().text;
    L11:
        r0.setText(r1);
        return;
    L8:
        if (x().getData().getPickList().contains(getData().f().id) == false) goto L10;
        N().setTextColor(i.e("#FFEF16"));
        r0 = N();
        r1 = x0.k(R.string.tips_vote_item_selected) + getData().f().text;
        goto L11
    }
}
