package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetCurrentRoomInfoRes extends AndroidMessage<GetCurrentRoomInfoRes, Builder> {
    public static final ProtoAdapter<GetCurrentRoomInfoRes> ADAPTER = null;
    public static final Parcelable.Creator<GetCurrentRoomInfoRes> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final Boolean DEFAULT_IS_VIDEO = null;
    public static final Integer DEFAULT_ON_LINES = null;
    public static final Long DEFAULT_OWNER = null;
    public static final String DEFAULT_ROOM_NAME = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean is_video;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer on_lines;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long owner;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String room_name;

    public static final class Builder extends Message.Builder<GetCurrentRoomInfoRes, Builder> {
        public String cid;
        public boolean is_video;
        public int on_lines;
        public long owner;
        public Result result;
        public String room_name;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetCurrentRoomInfoRes build() {
            return new GetCurrentRoomInfoRes(this.result, this.cid, this.room_name, Boolean.valueOf(this.is_video), Integer.valueOf(this.on_lines), Long.valueOf(this.owner), super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder is_video(Boolean r1) {
            this.is_video = r1.booleanValue();
            return this;
        }

        public Builder on_lines(Integer r1) {
            this.on_lines = r1.intValue();
            return this;
        }

        public Builder owner(Long r3) {
            this.owner = r3.longValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder room_name(String r1) {
            this.room_name = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetCurrentRoomInfoRes> r0 = ProtoAdapter.newMessageAdapter(GetCurrentRoomInfoRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_IS_VIDEO = Boolean.FALSE;
        DEFAULT_ON_LINES = 0;
        DEFAULT_OWNER = 0L;
    }

    public GetCurrentRoomInfoRes(Result r9, String r10, String r11, Boolean r12, Integer r13, Long r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GetCurrentRoomInfoRes(Result r2, String r3, String r4, Boolean r5, Integer r6, Long r7, ByteString r8) {
        super(ADAPTER, r8);
        this.result = r2;
        this.cid = r3;
        this.room_name = r4;
        this.is_video = r5;
        this.on_lines = r6;
        this.owner = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetCurrentRoomInfoRes) == true) goto L8;
        return false;
    L8:
        GetCurrentRoomInfoRes r6 = (GetCurrentRoomInfoRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L23;
        if (Internal.equals(this.cid, r6.cid) == false) goto L23;
        if (Internal.equals(this.room_name, r6.room_name) == false) goto L23;
        if (Internal.equals(this.is_video, r6.is_video) == false) goto L23;
        if (Internal.equals(this.on_lines, r6.on_lines) == false) goto L23;
        if (Internal.equals(this.owner, r6.owner) == false) goto L23;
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
        String r6 = this.cid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.room_name;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.is_video;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.on_lines;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.owner;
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
        r0.cid = this.cid;
        r0.room_name = this.room_name;
        r0.is_video = this.is_video.booleanValue();
        r0.on_lines = this.on_lines.intValue();
        r0.owner = this.owner.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
