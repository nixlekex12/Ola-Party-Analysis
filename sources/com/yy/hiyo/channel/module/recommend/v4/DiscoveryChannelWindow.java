package com.yy.hiyo.channel.module.recommend.v4;

import android.view.View;
import com.yy.architecture.LifecycleWindow2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class DiscoveryChannelWindow extends LifecycleWindow2 {

    public static final enum State extends Enum<State> {
        private static final /* synthetic */ State[] $VALUES = null;
        public static final State DATA = null;
        public static final State ERROR = null;
        public static final State LOADING = null;

        private static final /* synthetic */ State[] $values() {
            return new State[]{LOADING, DATA, ERROR};
        }

        static {
            LOADING = new State("LOADING", 0);
            DATA = new State("DATA", 1);
            ERROR = new State("ERROR", 2);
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

    @Override // com.yy.framework.core.ui.AbstractWindow
    @Nullable
    public View getNeedOffsetView() {
        throw null;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isDarkMode() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }
}
