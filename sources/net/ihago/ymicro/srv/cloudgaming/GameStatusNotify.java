package net.ihago.ymicro.srv.cloudgaming;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GameStatusNotify extends AndroidMessage<GameStatusNotify, Builder> {
    public static final ProtoAdapter<GameStatusNotify> ADAPTER = null;
    public static final Parcelable.Creator<GameStatusNotify> CREATOR = null;
    public static final Long DEFAULT_ANCHOR_UID = null;
    public static final Integer DEFAULT_GAME_STATUS = null;
    public static final Long DEFAULT_GAME_UID = null;
    public static final String DEFAULT_GID = "";
    public static final Long DEFAULT_MIX_STREAM_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long anchor_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer game_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long game_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String gid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long mix_stream_uid;

    public static final class Builder extends Message.Builder<GameStatusNotify, Builder> {
        public long anchor_uid;
        public int game_status;
        public long game_uid;
        public String gid;
        public long mix_stream_uid;

        public Builder() {
        }

        public Builder anchor_uid(Long r3) {
            this.anchor_uid = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GameStatusNotify build() {
            return new GameStatusNotify(this.gid, Integer.valueOf(this.game_status), Long.valueOf(this.anchor_uid), Long.valueOf(this.mix_stream_uid), Long.valueOf(this.game_uid), super.buildUnknownFields());
        }

        public Builder game_status(Integer r1) {
            this.game_status = r1.intValue();
            return this;
        }

        public Builder game_uid(Long r3) {
            this.game_uid = r3.longValue();
            return this;
        }

        public Builder gid(String r1) {
            this.gid = r1;
            return this;
        }

        public Builder mix_stream_uid(Long r3) {
            this.mix_stream_uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GameStatusNotify> r0 = ProtoAdapter.newMessageAdapter(GameStatusNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GAME_STATUS = 0;
        DEFAULT_ANCHOR_UID = 0L;
        DEFAULT_MIX_STREAM_UID = 0L;
        DEFAULT_GAME_UID = 0L;
    }

    public GameStatusNotify(String r8, Integer r9, Long r10, Long r11, Long r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GameStatusNotify(String r2, Integer r3, Long r4, Long r5, Long r6, ByteString r7) {
        super(ADAPTER, r7);
        this.gid = r2;
        this.game_status = r3;
        this.anchor_uid = r4;
        this.mix_stream_uid = r5;
        this.game_uid = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GameStatusNotify) == true) goto L8;
        return false;
    L8:
        GameStatusNotify r6 = (GameStatusNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.gid, r6.gid) == false) goto L21;
        if (Internal.equals(this.game_status, r6.game_status) == false) goto L21;
        if (Internal.equals(this.anchor_uid, r6.anchor_uid) == false) goto L21;
        if (Internal.equals(this.mix_stream_uid, r6.mix_stream_uid) == false) goto L21;
        if (Internal.equals(this.game_uid, r6.game_uid) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.gid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.game_status;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.anchor_uid;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.mix_stream_uid;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.game_uid;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L25:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.gid = this.gid;
        r0.game_status = this.game_status.intValue();
        r0.anchor_uid = this.anchor_uid.longValue();
        r0.mix_stream_uid = this.mix_stream_uid.longValue();
        r0.game_uid = this.game_uid.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
