package comextend;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class DelayChannelNotify extends AndroidMessage<DelayChannelNotify, Builder> {
    public static final ProtoAdapter<DelayChannelNotify> ADAPTER = null;
    public static final Parcelable.Creator<DelayChannelNotify> CREATOR = null;
    public static final Long DEFAULT_DELAY_AFTER_GAME = null;
    public static final Long DEFAULT_DELAY_FROM_RECEIVE = null;
    public static final Long DEFAULT_DELAY_TIMEOUT = null;
    public static final Boolean DEFAULT_DELAY_TO_GAME_START = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long delay_after_game;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long delay_from_receive;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long delay_timeout;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public final Boolean delay_to_game_start;

    public static final class Builder extends Message.Builder<DelayChannelNotify, Builder> {
        public long delay_after_game;
        public long delay_from_receive;
        public long delay_timeout;
        public boolean delay_to_game_start;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public DelayChannelNotify build() {
            return new DelayChannelNotify(Boolean.valueOf(this.delay_to_game_start), Long.valueOf(this.delay_after_game), Long.valueOf(this.delay_from_receive), Long.valueOf(this.delay_timeout), super.buildUnknownFields());
        }

        public Builder delay_after_game(Long r3) {
            this.delay_after_game = r3.longValue();
            return this;
        }

        public Builder delay_from_receive(Long r3) {
            this.delay_from_receive = r3.longValue();
            return this;
        }

        public Builder delay_timeout(Long r3) {
            this.delay_timeout = r3.longValue();
            return this;
        }

        public Builder delay_to_game_start(Boolean r1) {
            this.delay_to_game_start = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<DelayChannelNotify> r0 = ProtoAdapter.newMessageAdapter(DelayChannelNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_DELAY_TO_GAME_START = Boolean.FALSE;
        DEFAULT_DELAY_AFTER_GAME = 0L;
        DEFAULT_DELAY_FROM_RECEIVE = 0L;
        DEFAULT_DELAY_TIMEOUT = 0L;
    }

    public DelayChannelNotify(Boolean r7, Long r8, Long r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public DelayChannelNotify(Boolean r2, Long r3, Long r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.delay_to_game_start = r2;
        this.delay_after_game = r3;
        this.delay_from_receive = r4;
        this.delay_timeout = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof DelayChannelNotify) == true) goto L8;
        return false;
    L8:
        DelayChannelNotify r6 = (DelayChannelNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.delay_to_game_start, r6.delay_to_game_start) == false) goto L19;
        if (Internal.equals(this.delay_after_game, r6.delay_after_game) == false) goto L19;
        if (Internal.equals(this.delay_from_receive, r6.delay_from_receive) == false) goto L19;
        if (Internal.equals(this.delay_timeout, r6.delay_timeout) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Boolean r2 = this.delay_to_game_start;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.delay_after_game;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.delay_from_receive;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.delay_timeout;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.delay_to_game_start = this.delay_to_game_start.booleanValue();
        r0.delay_after_game = this.delay_after_game.longValue();
        r0.delay_from_receive = this.delay_from_receive.longValue();
        r0.delay_timeout = this.delay_timeout.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
