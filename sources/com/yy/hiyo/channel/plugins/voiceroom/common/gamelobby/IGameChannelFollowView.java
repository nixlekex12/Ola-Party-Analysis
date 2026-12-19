package com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby;

import android.view.View;
import com.yy.hiyo.channel.base.bean.x1;
import com.yy.hiyo.game.base.bean.GameInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public interface IGameChannelFollowView {

    public static final enum EntryType extends Enum<EntryType> {
        private static final /* synthetic */ EntryType[] $VALUES = null;
        public static final EntryType GAME = null;
        public static final EntryType NONE = null;
        public static final EntryType ROOM = null;

        private static final /* synthetic */ EntryType[] $values() {
            return new EntryType[]{NONE, GAME, ROOM};
        }

        static {
            NONE = new EntryType("NONE", 0);
            GAME = new EntryType("GAME", 1);
            ROOM = new EntryType("ROOM", 2);
            $VALUES = $values();
        }

        private EntryType(String r1, int r2) {
            super(r1, r2);
        }

        public static EntryType valueOf(String r1) {
            return (EntryType) Enum.valueOf(EntryType.class, r1);
        }

        public static EntryType[] values() {
            return (EntryType[]) $VALUES.clone();
        }
    }

    public static final enum ViewType extends Enum<ViewType> {
        private static final /* synthetic */ ViewType[] $VALUES = null;
        public static final ViewType ONLINE_LIST = null;
        public static final ViewType PROFILE_CARD = null;

        private static final /* synthetic */ ViewType[] $values() {
            return new ViewType[]{PROFILE_CARD, ONLINE_LIST};
        }

        static {
            PROFILE_CARD = new ViewType("PROFILE_CARD", 0);
            ONLINE_LIST = new ViewType("ONLINE_LIST", 1);
            $VALUES = $values();
        }

        private ViewType(String r1, int r2) {
            super(r1, r2);
        }

        public static ViewType valueOf(String r1) {
            return (ViewType) Enum.valueOf(ViewType.class, r1);
        }

        public static ViewType[] values() {
            return (ViewType[]) $VALUES.clone();
        }
    }

    @NotNull
    EntryType a();

    @NotNull
    ViewType b();

    void c(@Nullable x1 r1, boolean r2);

    void d(@NotNull b0 r1);

    void e();

    void f(@Nullable String r1, boolean r2);

    void g(long r1, long r3);

    @NotNull
    View getView();

    void h(@NotNull GameInfo r1);
}
