package com.yy.hiyo.game.base.singlegame.indie;

import androidx.annotation.WorkerThread;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.utils.json.a;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class GameAction {

    @NotNull
    public static final Companion Companion = null;

    @NotNull
    private static final GameAction DEFAULT = null;

    @SerializedName("action")
    private final int actionId;

    @SerializedName(RemoteMessageConst.MessageBody.PARAM)
    @NotNull
    private final String param;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        public static /* synthetic */ void getDEFAULT$annotations() {
        }

        @JvmStatic
        @WorkerThread
        @Nullable
        public final GameAction fromJson(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "json");
            return (GameAction) a.j(r2, GameAction.class);
        }

        @NotNull
        public final GameAction getDEFAULT() {
            return GameAction.access$getDEFAULT$cp();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Companion = new Companion(null);
        Object[] r1 = 0 == true ? 1 : 0;
        DEFAULT = new GameAction(0, r1, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public GameAction() {
        this(0, null, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public GameAction(int r3) {
        this(r3, null, 2, 0 == true ? 1 : 0);
    }

    @JvmOverloads
    public GameAction(int r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.PARAM);
        this.actionId = r2;
        this.param = r3;
    }

    public /* synthetic */ GameAction(int r1, String r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = 0;
    L6:
        if ((r3 & 2) == 0) goto L8;
        r2 = "";
    L8:
        this(r1, r2);
    }

    public static final /* synthetic */ GameAction access$getDEFAULT$cp() {
        return DEFAULT;
    }

    @JvmStatic
    @WorkerThread
    @Nullable
    public static final GameAction fromJson(@NotNull String r1) {
        return Companion.fromJson(r1);
    }

    @NotNull
    public static final GameAction getDEFAULT() {
        return Companion.getDEFAULT();
    }

    public final int getActionId() {
        return this.actionId;
    }

    @NotNull
    public final String getParam() {
        return this.param;
    }

    @WorkerThread
    @NotNull
    public final String toJson() {
        String r0 = a.o(this);
        Intrinsics.checkNotNullExpressionValue(r0, "toJson(this)");
        return r0;
    }
}
