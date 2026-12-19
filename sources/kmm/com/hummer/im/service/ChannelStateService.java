package kmm.com.hummer.im.service;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public interface ChannelStateService {

    @Metadata
    public static final enum ChannelState extends Enum<ChannelState> {
        private static final /* synthetic */ ChannelState[] $VALUES = null;
        public static final ChannelState Connected = null;
        public static final ChannelState Connecting = null;
        public static final ChannelState Disconnected = null;

        private static final /* synthetic */ ChannelState[] $values() {
            return new ChannelState[]{Disconnected, Connecting, Connected};
        }

        static {
            Disconnected = new ChannelState("Disconnected", 0);
            Connecting = new ChannelState("Connecting", 1);
            Connected = new ChannelState("Connected", 2);
            $VALUES = $values();
        }

        private ChannelState(String r1, int r2) {
            super(r1, r2);
        }

        public static ChannelState valueOf(String r1) {
            return (ChannelState) Enum.valueOf(ChannelState.class, r1);
        }

        public static ChannelState[] values() {
            return (ChannelState[]) $VALUES.clone();
        }
    }
}
