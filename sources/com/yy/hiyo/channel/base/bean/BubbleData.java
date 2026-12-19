package com.yy.hiyo.channel.base.bean;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class BubbleData extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_bubble_msg")
    @Nullable
    private BaseImMsg curMsg;

    @KvoFieldAnnotation(name = "kvo_bubble_state")
    @NotNull
    private State state;

    public static final enum State extends Enum<State> {
        private static final /* synthetic */ State[] $VALUES = null;
        public static final State HIDE = null;
        public static final State SHOW = null;

        private static final /* synthetic */ State[] $values() {
            return new State[]{SHOW, HIDE};
        }

        static {
            SHOW = new State("SHOW", 0);
            HIDE = new State("HIDE", 1);
            $VALUES = $values();
        }

        private State(String r1, int r2) {
            super(r1, r2);
        }

        public static State valueOf(String r1) {
            return (State) Enum.valueOf(State.class, r1);
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public BubbleData() {
        this.state = State.HIDE;
    }

    @Nullable
    public final BaseImMsg getCurMsg() {
        return this.curMsg;
    }

    @NotNull
    public final State getState() {
        return this.state;
    }

    public final void setCurMsg(@Nullable BaseImMsg r1) {
        this.curMsg = r1;
    }

    public final void setState(@NotNull State r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.state = r2;
    }
}
