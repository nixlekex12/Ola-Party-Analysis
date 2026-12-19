package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetMultiVideoMainPageRes extends AndroidMessage<GetMultiVideoMainPageRes, Builder> {
    public static final ProtoAdapter<GetMultiVideoMainPageRes> ADAPTER = null;
    public static final Parcelable.Creator<GetMultiVideoMainPageRes> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final String DEFAULT_MIDDLEWARE_INFO = "";
    public static final Integer DEFAULT_TOTAL_PLAYER_NUM = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String cid;

    @WireField(adapter = "net.ihago.room.api.rrec.RoomTabItem#ADAPTER", tag = 5)
    public final RoomTabItem cid_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String middleware_info;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer total_player_num;

    public static final class Builder extends Message.Builder<GetMultiVideoMainPageRes, Builder> {
        public String cid;
        public RoomTabItem cid_info;
        public String middleware_info;
        public Result result;
        public int total_player_num;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetMultiVideoMainPageRes build() {
            return new GetMultiVideoMainPageRes(this.result, this.cid, Integer.valueOf(this.total_player_num), this.middleware_info, this.cid_info, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder cid_info(RoomTabItem r1) {
            this.cid_info = r1;
            return this;
        }

        public Builder middleware_info(String r1) {
            this.middleware_info = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder total_player_num(Integer r1) {
            this.total_player_num = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetMultiVideoMainPageRes> r0 = ProtoAdapter.newMessageAdapter(GetMultiVideoMainPageRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TOTAL_PLAYER_NUM = 0;
    }

    public GetMultiVideoMainPageRes(Result r8, String r9, Integer r10, String r11, RoomTabItem r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetMultiVideoMainPageRes(Result r2, String r3, Integer r4, String r5, RoomTabItem r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.cid = r3;
        this.total_player_num = r4;
        this.middleware_info = r5;
        this.cid_info = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetMultiVideoMainPageRes) == true) goto L8;
        return false;
    L8:
        GetMultiVideoMainPageRes r6 = (GetMultiVideoMainPageRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (Internal.equals(this.cid, r6.cid) == false) goto L21;
        if (Internal.equals(this.total_player_num, r6.total_player_num) == false) goto L21;
        if (Internal.equals(this.middleware_info, r6.middleware_info) == false) goto L21;
        if (Internal.equals(this.cid_info, r6.cid_info) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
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
        Integer r9 = this.total_player_num;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.middleware_info;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        RoomTabItem r15 = this.cid_info;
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
        r0.result = this.result;
        r0.cid = this.cid;
        r0.total_player_num = this.total_player_num.intValue();
        r0.middleware_info = this.middleware_info;
        r0.cid_info = this.cid_info;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
