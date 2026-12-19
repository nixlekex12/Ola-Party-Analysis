package net.ihago.ymicro.srv.cloudgaming;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetRoomGameStatusRes extends AndroidMessage<GetRoomGameStatusRes, Builder> {
    public static final ProtoAdapter<GetRoomGameStatusRes> ADAPTER = null;
    public static final Parcelable.Creator<GetRoomGameStatusRes> CREATOR = null;
    public static final Long DEFAULT_ANCHOR_UID = null;
    public static final Long DEFAULT_GAME_UID = null;
    public static final String DEFAULT_GID = "";
    public static final Long DEFAULT_MIX_STREAM_UID = null;
    public static final String DEFAULT_SERVER_SESSION = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long anchor_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 14)
    public final Long game_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String gid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long mix_stream_uid;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String server_session;

    public static final class Builder extends Message.Builder<GetRoomGameStatusRes, Builder> {
        public long anchor_uid;
        public long game_uid;
        public String gid;
        public long mix_stream_uid;
        public Result result;
        public String server_session;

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
        public GetRoomGameStatusRes build() {
            return new GetRoomGameStatusRes(this.result, Long.valueOf(this.anchor_uid), this.gid, this.server_session, Long.valueOf(this.mix_stream_uid), Long.valueOf(this.game_uid), super.buildUnknownFields());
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

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder server_session(String r1) {
            this.server_session = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetRoomGameStatusRes> r0 = ProtoAdapter.newMessageAdapter(GetRoomGameStatusRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ANCHOR_UID = 0L;
        DEFAULT_MIX_STREAM_UID = 0L;
        DEFAULT_GAME_UID = 0L;
    }

    public GetRoomGameStatusRes(Result r9, Long r10, String r11, String r12, Long r13, Long r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GetRoomGameStatusRes(Result r2, Long r3, String r4, String r5, Long r6, Long r7, ByteString r8) {
        super(ADAPTER, r8);
        this.result = r2;
        this.anchor_uid = r3;
        this.gid = r4;
        this.server_session = r5;
        this.mix_stream_uid = r6;
        this.game_uid = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetRoomGameStatusRes) == true) goto L8;
        return false;
    L8:
        GetRoomGameStatusRes r6 = (GetRoomGameStatusRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L23;
        if (Internal.equals(this.anchor_uid, r6.anchor_uid) == false) goto L23;
        if (Internal.equals(this.gid, r6.gid) == false) goto L23;
        if (Internal.equals(this.server_session, r6.server_session) == false) goto L23;
        if (Internal.equals(this.mix_stream_uid, r6.mix_stream_uid) == false) goto L23;
        if (Internal.equals(this.game_uid, r6.game_uid) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.anchor_uid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.gid;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.server_session;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.mix_stream_uid;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.game_uid;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
    L23:
        r16 = 0;
        goto L24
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
    L29:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.result = this.result;
        r0.anchor_uid = this.anchor_uid.longValue();
        r0.gid = this.gid;
        r0.server_session = this.server_session;
        r0.mix_stream_uid = this.mix_stream_uid.longValue();
        r0.game_uid = this.game_uid.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
