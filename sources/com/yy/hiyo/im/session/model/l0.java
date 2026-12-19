package com.yy.hiyo.im.session.model;

import com.live.party.R;
import com.yy.base.utils.x0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.base.api.accessrecords.AccessInfo;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class l0 extends ChatSession<List<? extends AccessInfo>> {

    @NotNull
    private final List<AccessInfo> V;

    @NotNull
    private final String W;

    public l0(@NotNull List<AccessInfo> r2) {
        Intrinsics.checkNotNullParameter(r2, "initMessage");
        super(17, r2);
        this.V = r2;
        this.W = "WhoHasSeenMeSession";
    }

    public final void E0(long r1) {
        u0(r1);
        l0(r1);
    }

    @Override // com.yy.hiyo.im.session.model.ChatSession
    public void I() {
        w0(true);
        T(1);
        v0(x0.k(R.string.title_who_has_seen_me));
        o0("10");
        t0(x0.k(R.string.sub_title_who_has_seen_me));
        x0(E() + q().size());
        u0(System.currentTimeMillis());
        l0(System.currentTimeMillis());
        Z(R.drawable.icon_who_has_seen_me);
    }
}
