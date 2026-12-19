package com.yy.hiyo.im.session.base.service;

import com.yy.hiyo.im.session.base.data.BaseTab;
import com.yy.hiyo.im.session.base.data.ChatPageModuleData;
import com.yy.hiyo.im.session.base.data.PartyResResultBean;
import com.yy.hiyo.im.session.base.data.RoomKtvInfo;
import com.yy.hiyo.im.session.base.data.WhiteBlackBean;
import com.yy.hiyo.im.session.base.view.PartySource;
import com.yy.hiyo.mvp.base.PageMvpContext;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface a extends com.hgrouter.service.b {

    /* JADX INFO: renamed from: com.yy.hiyo.im.session.base.service.a$a, reason: collision with other inner class name */
    public static final class C1948a {
        public static /* synthetic */ com.yy.hiyo.im.session.base.view.a a(a r0, PageMvpContext r1, String r2, PartySource r3, boolean r4, int r5, Object r6) {
            if (r6 != null) goto L9;
            if ((r5 & 8) == 0) goto L7;
            r4 = false;
        L7:
            return r0.qi(r1, r2, r3, r4);
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getChannelPartyListView");
        }
    }

    void Di();

    void Ir();

    @NotNull
    BaseTab JM();

    @NotNull
    BaseTab Lw();

    void O7(@NotNull String r1);

    void OH();

    void OM(@NotNull RoomKtvInfo r1);

    @NotNull
    PartyResResultBean Pd(@Nullable String r1);

    void RI(@NotNull BaseTab r1);

    void V2();

    void VC(@Nullable String r1);

    @NotNull
    ChatPageModuleData a();

    @NotNull
    RoomKtvInfo fl(@NotNull String r1);

    boolean fy();

    void ia(@NotNull PageMvpContext r1);

    @NotNull
    WhiteBlackBean km(@Nullable String r1);

    void onDestroyView();

    @NotNull
    com.yy.hiyo.im.session.base.view.a qi(@NotNull PageMvpContext r1, @NotNull String r2, @NotNull PartySource r3, boolean r4);

    @NotNull
    BaseTab sg();

    boolean t8();

    void wM();

    void yk(@NotNull String r1, boolean r2);
}
