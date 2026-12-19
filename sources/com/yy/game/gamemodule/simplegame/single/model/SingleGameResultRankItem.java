package com.yy.game.gamemodule.simplegame.single.model;

import androidx.annotation.NonNull;
import com.yy.appbase.account.b;
import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class SingleGameResultRankItem implements Comparable<SingleGameResultRankItem> {
    public String avatar;
    public int changedRank;
    public String name;
    public int rank;
    public int score;
    public long uid;

    public SingleGameResultRankItem() {
    }

    /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(@NonNull SingleGameResultRankItem r2) {
        return this.rank - r2.rank;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(@NonNull SingleGameResultRankItem r1) {
        return compareTo2(r1);
    }

    public boolean isMe() {
        long r0 = this.uid;
        if (r0 > 0) goto L5;
    L7:
        return false;
    L5:
        if (r0 != b.n()) goto L7;
        return true;
    }

    public String toString() {
        return "SingleGameResultRankItem{uid=" + this.uid + ", rank=" + this.rank + ", avatar='" + this.avatar + "', score=" + this.score + ", changedRank=" + this.changedRank + ", name='" + this.name + "'}";
    }
}
