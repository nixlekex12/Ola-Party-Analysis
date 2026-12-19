package net.ihago.act.api.lowactive;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import net.ihago.room.api.rrec.RoomTabItem;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetRecommendChannelAfterGameRsp extends AndroidMessage<GetRecommendChannelAfterGameRsp, Builder> {
    public static final ProtoAdapter<GetRecommendChannelAfterGameRsp> ADAPTER = null;
    public static final Parcelable.Creator<GetRecommendChannelAfterGameRsp> CREATOR = null;
    public static final String DEFAULT_COLOR = "";
    public static final ERecommendRoomGroup DEFAULT_GROUP = null;
    public static final String DEFAULT_JUMP_URL = "";
    public static final String DEFAULT_PIC_URL = "";
    public static final String DEFAULT_TXT = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _group_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String color;

    @WireField(adapter = "net.ihago.act.api.lowactive.ERecommendRoomGroup#ADAPTER", tag = 2)
    public final ERecommendRoomGroup group;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String jump_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String pic_url;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.room.api.rrec.RoomTabItem#ADAPTER", tag = 3)
    public final RoomTabItem room_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String txt;

    public static final class Builder extends Message.Builder<GetRecommendChannelAfterGameRsp, Builder> {
        private int _group_value;
        public String color;
        public ERecommendRoomGroup group;
        public String jump_url;
        public String pic_url;
        public Result result;
        public RoomTabItem room_info;
        public String txt;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._group_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetRecommendChannelAfterGameRsp build() {
            return new GetRecommendChannelAfterGameRsp(this.result, this.group, this._group_value, this.room_info, this.jump_url, this.pic_url, this.txt, this.color, super.buildUnknownFields());
        }

        public Builder color(String r1) {
            this.color = r1;
            return this;
        }

        public Builder group(ERecommendRoomGroup r2) {
            this.group = r2;
            if (r2 == ERecommendRoomGroup.UNRECOGNIZED) goto L5;
            this._group_value = r2.getValue();
        L5:
            return this;
        }

        public Builder jump_url(String r1) {
            this.jump_url = r1;
            return this;
        }

        public Builder pic_url(String r1) {
            this.pic_url = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder room_info(RoomTabItem r1) {
            this.room_info = r1;
            return this;
        }

        public Builder txt(String r1) {
            this.txt = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetRecommendChannelAfterGameRsp> r0 = ProtoAdapter.newMessageAdapter(GetRecommendChannelAfterGameRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GROUP = ERecommendRoomGroup.kRRGNone;
    }

    public GetRecommendChannelAfterGameRsp(Result r11, ERecommendRoomGroup r12, int r13, RoomTabItem r14, String r15, String r16, String r17, String r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public GetRecommendChannelAfterGameRsp(Result r2, ERecommendRoomGroup r3, int r4, RoomTabItem r5, String r6, String r7, String r8, String r9, ByteString r10) {
        super(ADAPTER, r10);
        DEFAULT_GROUP.getValue();
        this.result = r2;
        this.group = r3;
        this._group_value = r4;
        this.room_info = r5;
        this.jump_url = r6;
        this.pic_url = r7;
        this.txt = r8;
        this.color = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetRecommendChannelAfterGameRsp) == true) goto L8;
        return false;
    L8:
        GetRecommendChannelAfterGameRsp r6 = (GetRecommendChannelAfterGameRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L27;
        if (Internal.equals(this.group, r6.group) == false) goto L27;
        if (Internal.equals(Integer.valueOf(this._group_value), Integer.valueOf(r6._group_value)) == false) goto L27;
        if (Internal.equals(this.room_info, r6.room_info) == false) goto L27;
        if (Internal.equals(this.jump_url, r6.jump_url) == false) goto L27;
        if (Internal.equals(this.pic_url, r6.pic_url) == false) goto L27;
        if (Internal.equals(this.txt, r6.txt) == false) goto L27;
        if (Internal.equals(this.color, r6.color) == false) goto L27;
        return true;
    }

    public final int getGroupValue() {
        return this._group_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        ERecommendRoomGroup r6 = this.group;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._group_value) * 37;
        RoomTabItem r9 = this.room_info;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.jump_url;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.pic_url;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.txt;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.color;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = r20 + r3;
        this.hashCode = r22;
        return r22;
    L27:
        r19 = 0;
        goto L28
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
    L33:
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
        r0.group = this.group;
        Builder.access$002(r0, this._group_value);
        r0.room_info = this.room_info;
        r0.jump_url = this.jump_url;
        r0.pic_url = this.pic_url;
        r0.txt = this.txt;
        r0.color = this.color;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
