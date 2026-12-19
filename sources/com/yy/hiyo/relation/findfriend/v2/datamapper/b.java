package com.yy.hiyo.relation.findfriend.v2.datamapper;

import com.live.party.R;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.l;
import net.ihago.base.srv.apigateway.Friend;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class b implements com.yy.base.datamapper.d<Friend, com.yy.hiyo.relation.findfriend.v2.data.d> {

    @NotNull
    private final List<Integer> a;

    public b() {
        this.a = r.p(new Integer[]{Integer.valueOf(R.drawable.shape_3ea7f7_oval), Integer.valueOf(R.drawable.shape_3dc172_oval), Integer.valueOf(R.drawable.shape_dc526a_oval), Integer.valueOf(R.drawable.shape_f28239_oval), Integer.valueOf(R.drawable.shape_b362e6_oval)});
    }

    @Override // com.yy.base.datamapper.d
    public /* bridge */ /* synthetic */ com.yy.hiyo.relation.findfriend.v2.data.d a(Friend r1) {
        return b(r1);
    }

    @NotNull
    public com.yy.hiyo.relation.findfriend.v2.data.d b(@NotNull Friend r6) {
        Intrinsics.checkNotNullParameter(r6, "input");
        int r1 = this.a.get(l.l(new IntRange(0, 4), Random.Default)).intValue();
        String r2 = r6.phone;
        String r3 = "";
        if (r2 != null) goto L5;
        r2 = "";
    L5:
        String r7 = r6.nick_name;
        if (r7 == null) goto L10;
        r3 = r7;
    L10:
        return new com.yy.hiyo.relation.findfriend.v2.data.d(r1, r2, r3);
    }
}
