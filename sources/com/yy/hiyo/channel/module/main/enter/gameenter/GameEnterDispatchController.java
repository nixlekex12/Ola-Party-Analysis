package com.yy.hiyo.channel.module.main.enter.gameenter;

import android.os.Bundle;
import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.framework.core.k;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.cbase.d;
import com.yy.hiyo.channel.service.request.join.e;
import com.yy.hiyo.game.base.bean.GameInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class GameEnterDispatchController extends k {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.callback.b<String> {
        final /* synthetic */ String a;
        final /* synthetic */ Function1<String, Unit> b;

        /* JADX WARN: Multi-variable type inference failed */
        b(String r1, Function1<? super String, Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(String r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            m.d("FTVoiceRoomGameEnterDispatchController", "findChannelByGameId gid: " + this.a + " fail, errorCode: " + r2 + ", msg: " + r3, new Object[0]);
            this.b.invoke(null);
        }

        public void a(@Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            this.b.invoke(r2);
        }
    }

    static {
        a = new a(null);
    }

    public GameEnterDispatchController(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
    }

    private final void tO(GameInfo r2, int r3, Bundle r4) {
        if (xO(r3, 1) == false) goto L6;
    L4:
        uO(r2, r4);
        return;
    L6:
        if (Intrinsics.c("micup", r2.gid) == false) goto L4;
        vO(r2, r4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [T, android.os.Parcelable] */
    /* JADX WARN: Type inference failed for: r11v4, types: [T, com.yy.hiyo.channel.base.EntryInfo] */
    private final void uO(final GameInfo r19, final Bundle r20) {
        int r0 = r20.getInt(RemoteMessageConst.FROM, 0);
        final Ref$BooleanRef r3 = new Ref$BooleanRef();
        r3.element = true;
        final int r7 = 5;
        switch(r0) {
            case 1: goto L10;
            case 2: goto L9;
            case 3: goto L8;
            case 4: goto L7;
            case 5: goto L6;
            case 6: goto L5;
            default: goto L11;
        };
    L5:
        r7 = 183;
        goto L11
    L6:
        r7 = 179;
        goto L11
    L7:
        r3.element = false;
        r7 = 158;
        goto L11
    L8:
        r7 = 26;
        goto L11
    L9:
        r3.element = false;
        r7 = 12;
        goto L11
    L10:
        r3.element = false;
    L11:
        r3.element = r20.getBoolean("back_to_list", r3.element);
        final String r9 = r20.getString("back_handle_uri");
        final Ref$ObjectRef r10 = new Ref$ObjectRef();
        ?? r11 = r20.getParcelable("entry_info");
        r10.element = r11;
        if (r11 != 0) goto L14;
        r10.element = new EntryInfo(FirstEntType.UNKNOWN, null, null, 6, null);
    L14:
        if (r7 != 158) goto L17;
        String r12 = r19.gid;
        Intrinsics.checkNotNullExpressionValue(r12, "gameInfo.gid");
        wO(r12, new GameEnterDispatchController$enterRoomDirect$1(r19, r10, r3, r9, r20, this, r7));
        return;
    L17:
        if (r0 == 1) goto L19;
    L21:
        String r1 = "";
    L22:
        EnterParam r2 = EnterParam.of(r19.gid, r19.getRoomTemplate(), r19.getModulerVer()).a0((EntryInfo) r10.element).o0("back_to_module", r1).Z(r7).e0(r3.element).o0("back_handle_uri", r9).V();
        r2.setExtra("first_ent_type", Integer.valueOf(p1.V(r20.getString("first_ent_type", ""))));
        r2.setExtra("second_ent_type", Integer.valueOf(p1.V(r20.getString("second_ent_type", ""))));
        r2.setExtra("third_ent_type", Integer.valueOf(p1.V(r20.getString("third_ent_type", ""))));
        r2.setExtra("comment_field", r20.getString("comment_field", ""));
        Message r4 = Message.obtain();
        r4.what = com.yy.appbase.a.d.f;
        r4.obj = r2;
        sendMessage(r4);
        return;
    L19:
        if (r19.getIsOutterGame() == false) goto L21;
        r1 = "team_up";
        goto L22
    }

    private final void vO(final GameInfo r3, final Bundle r4) {
        if (r4.getInt(RemoteMessageConst.FROM, 0) != 4) goto L5;
        String r0 = r3.gid;
        Intrinsics.checkNotNullExpressionValue(r0, "gameInfo.gid");
        wO(r0, new GameEnterDispatchController$enterSongRepoSelect$1(r4, r3, this));
        return;
    L5:
        Message r1 = Message.obtain();
        r1.what = d.m;
        r1.obj = r3;
        r1.setData(r4);
        sendMessage(r1);
    }

    private final void wO(String r2, Function1<? super String, Unit> r3) {
        e.H(r2, new b(r2, r3));
    }

    private final boolean xO(int r1, int r2) {
        if ((r1 & r2) <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r4) {
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.what != com.yy.appbase.a.d.h) goto L11;
        Object r0 = r4.obj;
        if ((r0 instanceof GameInfo) == false) goto L9;
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.game.base.bean.GameInfo");
        int r1 = r4.arg1;
        Bundle r5 = r4.getData();
        Intrinsics.checkNotNullExpressionValue(r5, "msg.data");
        tO((GameInfo) r0, r1, r5);
        return;
    L9:
        m.d("FTVoiceRoomGameEnterDispatchController", "game info need!", new Object[0]);
        return;
    }
}
