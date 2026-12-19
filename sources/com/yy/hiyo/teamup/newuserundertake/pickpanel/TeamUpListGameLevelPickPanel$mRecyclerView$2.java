package com.yy.hiyo.teamup.newuserundertake.pickpanel;

import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
final class TeamUpListGameLevelPickPanel$mRecyclerView$2 extends Lambda implements Function0<RecyclerView> {
    final /* synthetic */ TeamUpListGameLevelPickPanel this$0;

    TeamUpListGameLevelPickPanel$mRecyclerView$2(TeamUpListGameLevelPickPanel r1) {
        this.this$0 = r1;
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final RecyclerView invoke() {
        return (RecyclerView) this.this$0.findViewById(R.id.recyclerView);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ RecyclerView invoke() {
        return invoke();
    }
}
