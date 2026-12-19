package com.yy.hiyo.im.session.model;

import com.live.party.R;
import com.yy.base.utils.x0;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.act.api.lowactive.VoiceRoom;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class u extends ChatSession<VoiceRoom> {
    public u(@NotNull VoiceRoom r2) {
        Intrinsics.checkNotNullParameter(r2, "mLastMessage");
        super(16, r2);
    }

    public final long E0() {
        if (m() != (-1)) goto L7;
        TimeUnit r0 = TimeUnit.MILLISECONDS;
        long r1 = j();
    L10:
        return r0.toSeconds(r1);
    L7:
        if (m() >= System.currentTimeMillis()) goto L9;
        return 0;
    L9:
        r0 = TimeUnit.MILLISECONDS;
        r1 = m() - System.currentTimeMillis();
        goto L10
    }

    @Override // com.yy.hiyo.im.session.model.ChatSession
    public void I() {
        VoiceRoom r0 = q();
        w0(true);
        T(1);
        kotlin.jvm.internal.d0 r2 = kotlin.jvm.internal.d0.a;
        String r3 = x0.k(R.string.title_someone_secretly_like_you);
        Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string.title…omeone_secretly_like_you)");
        String r1 = String.format(r3, Arrays.copyOf(new Object[]{r0.like_num}, 1));
        Intrinsics.checkNotNullExpressionValue(r1, "format(format, *args)");
        v0(r1);
        o0("-9");
        t0(x0.k(R.string.sub_title_someone_secretly_like_you));
        x0(r0.like_num.intValue());
        long r4 = 1000;
        u0(r0.message_time.longValue() * r4);
        l0(r0.message_time.longValue() * r4);
        W(r0.bubble_exists_time.longValue() * r4);
        a0(-1);
        Z(R.drawable.icon_like_me);
    }
}
